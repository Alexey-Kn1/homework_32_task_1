import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;


import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        try (
                CloseableHttpClient client = HttpClientBuilder.create()
                        .setDefaultRequestConfig(
                                RequestConfig.custom()
                                        .setConnectTimeout(5000)
                                        .setSocketTimeout(30000)
                                        .setRedirectsEnabled(false)
                                        .build()
                        )
                        .build();
                CloseableHttpResponse response = client.execute(
                        new HttpGet("https://raw.githubusercontent.com/netology-code/jd-homeworks/master/http/task1/cats")
                );
        ) {
            List<FactAboutCat> facts = mapper.readValue(
                    response.getEntity().getContent().readAllBytes(),
                    new TypeReference<>() {}
            );

            facts.stream()
                    .filter(
                            (FactAboutCat fact) -> fact.getUpvotes() != null
                    )
                    .forEach(System.out::println);
        }
    }
}
