package org.testng.timeout.samples.issue3809;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Each invocation makes its second row available when the first one runs. */
public class PooledLazySample {
  @DataProvider
  public Stream<Object[]> rows() {
    AtomicBoolean first = new AtomicBoolean();
    return Stream.of(false, true)
        .map(
            second -> {
              if (second && !first.get()) {
                throw new AssertionError("The first row has not run");
              }
              return new Object[] {first};
            });
  }

  @Test(invocationCount = 2, threadPoolSize = 2, timeOut = 2000, dataProvider = "rows")
  public void pooled(AtomicBoolean first) {
    first.set(true);
  }
}
