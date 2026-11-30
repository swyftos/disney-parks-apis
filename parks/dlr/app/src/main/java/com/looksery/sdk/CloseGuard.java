package com.looksery.sdk;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.camerakit.internal.ej1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public class CloseGuard {
    private static final String TAG = "CloseGuard";
    private final String mCloseMethodName;
    private final boolean mFailSoftly;
    private final AtomicReference<Throwable> mOpenedAt = new AtomicReference<>(new Throwable());
    private final String mTag;

    public CloseGuard(String str, String str2, boolean z) {
        this.mTag = str;
        this.mCloseMethodName = str2;
        this.mFailSoftly = z;
    }

    public void close() {
        this.mOpenedAt.set(null);
    }

    public void failIfOpen() {
        Throwable th = this.mOpenedAt.get();
        if (th == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("Resource was acquired in \"");
        sb.append(this.mTag);
        sb.append("\" but \"");
        String strA = ej1.a(sb, this.mCloseMethodName, "\" was never called to release it. Acquisition call site identified in the attached stack trace:");
        if (this.mFailSoftly) {
            LogInstrumentation.e(TAG, strA, th);
        } else {
            SafeThrower.throwSafely(new RuntimeException(strA, th));
        }
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isClosed() {
        return this.mOpenedAt.get() == null;
    }

    public boolean isFailSoftly() {
        return this.mFailSoftly;
    }

    public boolean tryClose() {
        return this.mOpenedAt.getAndSet(null) != null;
    }
}
