package com.deltaengine.memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.deltaengine.memory.model.StateTransaction;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class DbManagerTest {
  @Test
  void failedInsertKeepsLastCommittedParent(@TempDir Path dir) {
    var db = new DbManager("jdbc:sqlite:" + dir.resolve("memory.db"));
    var boot = StateTransaction.boot();
    db.saveTransaction(boot);
    var invalid = boot.applyDelta("input", "state", null);
    assertThrows(IllegalStateException.class, () -> db.saveTransaction(invalid));
    assertEquals(boot, db.loadLatestTransaction());
  }
}
