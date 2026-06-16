package mx.com.qtx.GestorConcatoPersona;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GestorConcatoPersonaApplication
{

    private static Logger log = LoggerFactory.getLogger(GestorConcatoPersonaApplication.class);

    public static void main(String[] args)
    {
        SpringApplication.run(GestorConcatoPersonaApplication.class, args);
	}

}
