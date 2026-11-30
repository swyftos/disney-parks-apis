package org.apache.tika.concurrent;

import androidx.activity.m0;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface ConfigurableThreadPoolExecutor extends ExecutorService, AutoCloseable {
    @Override // java.lang.AutoCloseable
    /* synthetic */ default void close() {
        m0.a(this);
    }

    void setCorePoolSize(int i);

    void setMaximumPoolSize(int i);
}
