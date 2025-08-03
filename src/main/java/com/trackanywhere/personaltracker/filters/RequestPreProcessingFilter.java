package com.trackanywhere.personaltracker.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RequestPreProcessingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        if(servletRequest instanceof HttpServletRequest httpServletRequest && servletResponse instanceof HttpServletResponse httpResponse){

            String contentEncoding = httpServletRequest.getHeader("Accept-Encoding")!=null?httpServletRequest.getHeader("Accept-Encoding"):"identity";
            httpResponse.setHeader("Content-Encoding",contentEncoding);
        }
        filterChain.doFilter(servletRequest,servletResponse);
    }
}
