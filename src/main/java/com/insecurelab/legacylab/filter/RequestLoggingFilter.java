package com.insecurelab.legacylab.filter;

import org.apache.log4j.Logger;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter("/*")
public class RequestLoggingFilter implements Filter {

    private static final Logger LOGGER = Logger.getLogger(RequestLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        LOGGER.debug("Request " + httpRequest.getMethod() + " " + httpRequest.getRequestURI() + " from " + request.getRemoteAddr());
        httpResponse.setHeader("X-Powered-By", "Legacy JSF 2.x");

        chain.doFilter(request, response);
    }
}
