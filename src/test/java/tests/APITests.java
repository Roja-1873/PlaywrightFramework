package tests;

import com.jayway.jsonpath.JsonPath;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;

public class APITests {

    @Test

    public void e2eAPITest() {

        HashMap<Object, Object> data = new HashMap<>();
        data.put("email", "roja2chinni@gmail.com");
        data.put("password", "Rojasri@1873");


        Playwright pw = Playwright.create();
        APIRequestContext apicontext = pw.request().newContext();

        APIResponse response = apicontext.post("https://api.eventhub.rahulshettyacademy.com/api/auth/login", RequestOptions.create().setData(data));
        Assert.assertTrue(response.ok());
        System.out.println(response.text());

        String token = JsonPath.read(response.text(), "$.token");
        System.out.println("Login Success:" + token);

        //Create Event
        HashMap<Object, Object> eventData = new HashMap<>();
        String Eventtitle = "API Event";
        eventData.put("title", Eventtitle);
        eventData.put("description", "QA Testing");
        eventData.put("category", "Conference");
        eventData.put("venue", "Marathahalli");
        eventData.put("city", "Bangalore");
        eventData.put("eventDate", "2026-12-09T05:17:00.000Z");
        eventData.put("price", "100");
        eventData.put("totalSeats", "200");

        APIResponse eventResponse = apicontext.post("https://api.eventhub.rahulshettyacademy.com/api/events", RequestOptions.create().setHeader("Authorization", "Bearer " + token).setData(eventData));
        Assert.assertTrue(eventResponse.ok(), "Event created successfully");

        int eventId = JsonPath.read(eventResponse.text(), "$.data.id");
        System.out.println("Event Created with Id: " + eventId);

        //Get Events

        APIResponse retriveEvents = apicontext.get("https://api.eventhub.rahulshettyacademy.com/api/events", RequestOptions.create().setQueryParam("page", "1").setQueryParam("limit","12").setHeader("Authorization", "Bearer "+ token));
        Assert.assertTrue(retriveEvents.ok(), "Retrieved all the events");
        System.out.println(retriveEvents.text());

        List<Integer> AllEvents = JsonPath.read(retriveEvents.text(), "$.data[*].id");
        Assert.assertTrue(AllEvents.contains(eventId));

        //Delete Event

        APIResponse deleteID = apicontext.delete("https://api.eventhub.rahulshettyacademy.com/api/events/"+eventId, RequestOptions.create().setHeader("Authorization", "Bearer "+ token));
        Assert.assertTrue(deleteID.ok());

        //Now Deleted event id shouldn't be visible in get events

        APIResponse retriveEventsAfterDeletion = apicontext.get("https://api.eventhub.rahulshettyacademy.com/api/events", RequestOptions.create().setQueryParam("page", "1").setQueryParam("limit","12").setHeader("Authorization", "Bearer "+ token));
        Assert.assertTrue(retriveEventsAfterDeletion.ok(), "Retrieved all the events");
        System.out.println(retriveEventsAfterDeletion.text());

        List<Integer> AllEventsAfterDeletion = JsonPath.read(retriveEventsAfterDeletion.text(), "$.data[*].id");
        Assert.assertFalse(AllEventsAfterDeletion.contains(eventId));




















    }
}
