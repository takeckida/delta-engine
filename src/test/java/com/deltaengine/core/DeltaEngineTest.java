package com.deltaengine.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.deltaengine.memory.model.StateTransaction;
import com.google.gson.JsonParser;
import java.util.List;
import org.junit.jupiter.api.Test;

class DeltaEngineTest {
  @Test
  void recentAndDuplicateTransactionsAreExcluded() {
    var recent = StateTransaction.boot();
    var keyword = StateTransaction.boot();
    var semantic = StateTransaction.boot();
    assertEquals(List.of(keyword, semantic), DeltaEngine.mergeMemories(
        List.of(recent), List.of(recent, keyword), List.of(recent, semantic, keyword)));
  }

  @Test
  void environmentPayloadIsBareJson() {
    var payload = JsonParser.parseString(DeltaEngine.collectEnvironmentNoise()).getAsJsonObject();
    assertTrue(payload.has("systemLoadAverage"));
  }
}
