package com.deltaengine.llm;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

class LlmClientTest {
  @Test
  void promptSurvivesJsonRoundTrip() {
    String prompt = "C:\\temp\\new\t\"引用\"\r\n次行";
    String body = new LlmClient("unused").buildRequestBody(prompt);
    var content = JsonParser.parseString(body).getAsJsonObject()
        .getAsJsonArray("contents").get(0).getAsJsonObject();
    assertEquals(prompt, content.getAsJsonArray("parts").get(0)
        .getAsJsonObject().get("text").getAsString());
  }
}
