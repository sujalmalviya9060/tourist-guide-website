package com.touristguide.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AuthenticationFilter implements Filter {

   private static final String[] PUBLIC_PATHS = {
    "/auth/login",
    "/auth/register",
    "/resources",
    "/css",
    "/js",
    "/images",
    "/api"
};

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {

    }

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        HttpSession session =
                httpRequest.getSession(false);

        String requestURI =
                httpRequest.getRequestURI();

        String contextPath =
                httpRequest.getContextPath();

        String path =
                requestURI.substring(contextPath.length());

        if (path.equals("/") || path.equals("")) {

            chain.doFilter(request, response);
            return;
        }

        boolean isPublicPath = false;

        for (String publicPath : PUBLIC_PATHS) {

            if (path.startsWith(publicPath)) {
                isPublicPath = true;
                break;
            }
        }

        if (isPublicPath) {

            chain.doFilter(request, response);
            return;
        }

        boolean isLoggedIn =
                session != null &&
                session.getAttribute("userId") != null;

        if (isLoggedIn) {

            chain.doFilter(request, response);

        } else {

            httpResponse.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            httpResponse.setContentType("application/json");

            httpResponse.getWriter().write(
                    "{\"success\":false,\"message\":\"Unauthorized access. Please login.\"}"
            );
        }
    }

    @Override
    public void destroy() {

    }
}