package org.testng.timeout.samples.issue3809;

import java.util.concurrent.atomic.AtomicInteger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** The two invocations stop on different rows that have the same parameter. */
public class PooledDataPercentageSample {
  public final AtomicInteger invocations = new AtomicInteger();
  private final AtomicInteger calls = new AtomicInteger();

  @DataProvider(indices = {0, 2, 3})
  public Object[][] rows() {
    boolean holdFirst = calls.getAndIncrement() == 0;
    return new Object[][] {{holdFirst}, {false}, {!holdFirst}, {false}};
  }

  @Test(
      invocationCount = 2,
      threadPoolSize = 2,
      timeOut = 500,
      successPercentage = 50,
      dataProvider = "rows")
  public void pooled(boolean hold) {
    invocations.incrementAndGet();
    if (hold) {
      PooledHeldSample.hold();
    }
  }
}
