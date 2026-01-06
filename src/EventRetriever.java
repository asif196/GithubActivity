import ResponseSchema.Event;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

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
            processEvents(eventList);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void processEvents(List<Event> eventList){

        if(eventList.isEmpty()){
            System.out.println("No recent events");
            return;
        }

        for(Event event: eventList){
            String eventType = event.getType();
            String userName = event.getActor().get("login").toString();
            String repoName = event.getRepo().get("name").toString();
            Map<String, Object> payload = event.getPayload();

            switch(eventType) {
                case "CommitCommentEvent":
                    System.out.printf(
                            "%s performed %s on %s\n", userName, payload.get("action"), repoName
                    );
                    break;

                case "CreateEvent":
                    System.out.printf(
                            "%s created a %s %s on %s\n", userName, payload.get("ref_type"), payload.get("ref"), repoName
                    );
                    break;
                case "DeleteEvent":
                    System.out.printf(
                            "%s deleted a %s %s on %s\n", userName, payload.get("ref_type"), payload.get("ref"), repoName
                    );
                    break;
                case "IssuesEvent":
                    System.out.printf(
                            "%s %s an issue on %s\n", userName, payload.get("action"), repoName
                    );
                    break;
                case "PullRequestEvent":
                    System.out.printf(
                            "%s %s a pull request on %s\n", userName, payload.get("action"), repoName
                    );
                    break;
                case "PushEvent":
                    System.out.printf(
                            "%s pushed changes to %s on %s\n", userName, payload.get("ref"), repoName
                    );
                    break;
                default:
                    System.out.printf(
                            "%s performed a %s on %s\n", userName, eventType, repoName
                    );
            }
        }
    }

}
