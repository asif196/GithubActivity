import ResponseSchema.Event;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class EventRetriever {

    private final HttpClient httpClient;
    private final ObjectMapper eventResponseMapper;

    public EventRetriever(){
        httpClient = HttpClient.newHttpClient();
        eventResponseMapper = new ObjectMapper();
    }

    public void retrieveEvents(String userName){
        String baseUrl = "https://api.github.com";
        String url = String.join("/", new String[]{baseUrl, "users", userName, "events", "public"});
        System.out.println("Constructed URL " + url);
        HttpRequest request = HttpRequest.newBuilder(

        ).uri(
                URI.create(url)
        ).header(
                "accept", "application/vnd.github+json"
        ).GET().build();

        try{
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response.statusCode());
            System.out.println(response.body());

            List<Event> eventList = eventResponseMapper.readValue(
                    response.body(), new TypeReference<List<Event>>(){}
            );

            System.out.println("Number of events returned by github " + eventList.size());
            if(!eventList.isEmpty()){
                System.out.println(eventList.get(0).getId());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
