
package com.akhilakart;

import com.akhilakart.dao.DatabaseInitializer;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.Context;
import org.apache.catalina.Wrapper;
import org.apache.jasper.servlet.JasperInitializer;

import java.io.File;

public class Main {

    public static void main(String[] args) {
        try {
            System.out.println("Initializing Akhila Mart Database...");
            DatabaseInitializer.initializeDatabase();
            System.out.println("Database initialized successfully!");

            int port = 8085;

            Tomcat tomcat = new Tomcat();
            tomcat.setPort(port);
            tomcat.setBaseDir("tomcat-work");
            tomcat.getConnector();

            File docBase = new File("src/main/webapp")
                    .getAbsoluteFile();

            if (!docBase.exists()) {
                throw new IllegalStateException(
                    "Webapp folder not found: " + docBase.getAbsolutePath()
                );
            }

            Context ctx = tomcat.addWebapp(
                    "",
                    docBase.getAbsolutePath()
            );

            ctx.setParentClassLoader(
                    Main.class.getClassLoader()
            );

            ctx.addServletContainerInitializer(
                    new JasperInitializer(),
                    null
            );

            System.out.println("====================================");
            System.out.println("       AKHILA MART");
            System.out.println("URL: http://localhost:" + port + "/");
            System.out.println("====================================");

            tomcat.start();
            tomcat.getServer().await();

        } catch (Exception e) {
            System.err.println("Failed to start Akhila Mart:");
            e.printStackTrace();
        }
    }
}
