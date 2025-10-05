package com.interceptores.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

public class TimeInterceptor implements HandlerInterceptor {
    private static final String START_TIME = "inicio";

    /*Función para preHandle*/
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception{
        long tiempoInicio = System.currentTimeMillis();
        request.setAttribute(START_TIME, tiempoInicio);
        return true;
    }

    /*Función para postHandle*/
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndview) throws Exception{

        //calcular el tiempo transcurrido
        Long tiempoInicio = (long) request.getAttribute(START_TIME);
        Long tiempoFin = System.currentTimeMillis() - tiempoInicio;
        System.out.println("Tiempo de ejecucion : " + tiempoFin + " milisegundos para URL" +
                request.getRequestURI());
    }
}
