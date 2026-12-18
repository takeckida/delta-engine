package com.deltaengine.memory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.deltaengine.memory.model.StateTransaction;
import java.util.List;
import org.junit.jupiter.api.Test;

class LocalSemanticMemoryTest {
  private final LocalSemanticMemory memory = new LocalSemanticMemory();
  private final StateTransaction boot = StateTransaction.boot();
  private final StateTransaction weather =
      boot.applyDelta("USER_DIRECT_INTERFERENCE: 東京 天気", "状態", "回答");

  @Test
  void rareTermSurvivesWithTwoDocuments() {
    assertEquals(List.of(weather), memory.recallEpisodicMemory("天気", List.of(boot, weather), 3));
  }

  @Test
  void sharedLabelAloneDoesNotMatch() {
    var other = weather.applyDelta("ENVIRONMENT_NOISE: test", "other", "none");
    assertEquals(List.of(), memory.recallEpisodicMemory(
        "USER_DIRECT_INTERFERENCE: 大阪 野球", List.of(boot, weather, other), 3));
  }

  @Test
  void frequencyChangesRanking() {
    var repeated = weather.applyDelta("東京 天気 天気", "状態", "回答");
    for (var history : List.of(List.of(weather, repeated), List.of(repeated, weather))) {
      assertEquals(List.of(repeated), memory.recallEpisodicMemory("天気", history, 1));
    }
  }
}
