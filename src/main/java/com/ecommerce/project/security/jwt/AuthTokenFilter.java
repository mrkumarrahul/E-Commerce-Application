package com.ecommerce.project.security.jwt;

import com.ecommerce.project.security.services.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    private static final Logger logger= LoggerFactory.getLogger(AuthTokenFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
         logger.debug("AuthTokenFilter called for URI:  {}",request.getRequestURI());
         try{
            String jwt=parseJwt(request);
            if(jwt!=null && jwtUtils.validateJwtToken(jwt)){
                String username=jwtUtils.getUserNameFromJWTToken(jwt);
                UserDetails userDetails= userDetailsService.loadUserByUsername(username);
                UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(
                        userDetails,null,userDetails.getAuthorities()
                );

                authentication.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                SecurityContextHolder.getContext().setAuthentication(authentication);
                logger.debug("Roles from JWT : {}",userDetails.getAuthorities());

            }
         } catch(Exception e){
               logger.error("cannot set user authentication: {}", e);
        }

        var authentication =
                SecurityContextHolder.getContext().getAuthentication();

        logger.info("REQUEST URI: {}", request.getRequestURI());

        logger.info("AUTHENTICATION: {}", authentication);

        logger.info("IS AUTHENTICATED: {}",
                authentication != null && authentication.isAuthenticated());

        logger.info("AUTHORITIES: {}",
                authentication != null ? authentication.getAuthorities() : null);

        filterChain.doFilter(request, response);

        //filterChain.doFilter(request,response);
    }

    private String parseJwt(HttpServletRequest request) {
        String jwt=jwtUtils.getJwtFromCookies(request);
        logger.debug("AuthTokenFilter.java: {}",jwt);
        return jwt;
    }

    public static class LoginRequest {
        public String username;
        public String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    public static class LoginResponse {

        private String JwtToken;
        private String username;
        private List<String> roles;

        // Parameterized constructor
        public LoginResponse(String jwtToken, String username, List<String> roles) {
            this.JwtToken = jwtToken;
            this.username = username;
            this.roles = roles;
        }

        public String getJwtToken() {
            return JwtToken;
        }

        public void setJwtToken(String jwtToken) {
            JwtToken = jwtToken;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public List<String> getRoles() {
            return roles;
        }

        public void setRoles(List<String> roles) {
            this.roles = roles;
        }
    }
}
