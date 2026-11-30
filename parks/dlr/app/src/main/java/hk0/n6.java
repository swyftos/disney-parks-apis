package hk0;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface n6 extends ScheduledExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        androidx.activity.m0.a(this);
    }
}
