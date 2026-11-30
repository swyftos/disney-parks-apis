package com.looksery.sdk;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class Closeables {
    static final Closeable EMPTY = new Closeable() { // from class: com.looksery.sdk.Closeables.1
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    };
    private static final String TAG = "Closeables";

    private Closeables() {
        throw new AssertionError("No instances");
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            LogInstrumentation.e(TAG, "IOException thrown while closing Closeable.", e);
        }
    }
}
