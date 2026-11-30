package hk0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class s9 {
    static {
        TimeUnit timeUnit;
        Boolean.getBoolean("rx3.scheduler.use-nanotime");
        long jLongValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            timeUnit = TimeUnit.SECONDS;
        } else {
            timeUnit = "milliseconds".equalsIgnoreCase(property) ? TimeUnit.MILLISECONDS : TimeUnit.MINUTES;
        }
        timeUnit.toNanos(jLongValue);
    }

    public p4 a(Runnable runnable) {
        return b(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public p4 b(Runnable runnable, long j, TimeUnit timeUnit) {
        s8 s8VarC = c();
        s7 s7Var = new s7(w.c(runnable), s8VarC);
        s8VarC.a(s7Var, j, timeUnit);
        return s7Var;
    }

    public abstract s8 c();

    public void d() {
    }
}
