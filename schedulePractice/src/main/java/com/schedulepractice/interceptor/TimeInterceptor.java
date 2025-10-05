package com.schedulepractice.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.time.*;

public class TimeInterceptor implements HandlerInterceptor {

    /**
     ** Calendario calendar;
     **/
    private final Clock clock = Clock.systemDefaultZone();
    private final ZoneId zoneid = ZoneId.systemDefault();
    private final LocalTime cutoff = LocalTime.of(20,0);

    //prehandle de la petición, aquí hay que comprobar qué hora es
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception{
        //logica pre peticion
        //comprobar la hora


        /** Calendar calendario = Calendar.geInstance();
         ** Integer hora = calendario.get(Calendar.HOUR_OF_DAY);
         **
         * if(hora>= open && hora < close){
         *     StringBuilder mensaje = new StringBuilder("Bienvenido");
         *     mensaje.append("Atendemos desde las : ");
         *     mesnaje.append("AM");
         *     mensaje.append(close);
         *     mensaje.append("PM");
         *     mensaje.append("Gracias por su visita");
         *     request.setAtribute("Mensaje", mensaje.toString());
         *     return true;
         * }
         *
         * return false;
         */

        LocalTime now = LocalTime.now(clock.withZone(zoneid));

        if(now.isBefore(cutoff)){
            Long minutesLeft = Duration.between(now, cutoff).toMinutes();
            request.setAttribute("minutesLeft", minutesLeft);

            return true;
        }


        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write(
                "Acceso denegado: fuera de horario (corte a las " + cutoff + ").");
        response.getWriter().flush();
        return false;
    }


}
