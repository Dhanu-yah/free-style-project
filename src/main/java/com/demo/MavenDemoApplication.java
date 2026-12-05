@SpringBootApplication
public class MavenDemoApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(
            SpringApplicationBuilder application) {
        return application.sources(MavenDemoApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(MavenDemoApplication.class, args);
    }
}
