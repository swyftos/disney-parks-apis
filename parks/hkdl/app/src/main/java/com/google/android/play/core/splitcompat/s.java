package com.google.android.play.core.splitcompat;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
final class s implements Runnable {
    final /* synthetic */ a a;

    s(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.a.k();
        } catch (Exception e) {
            LogInstrumentation.e("SplitCompat", "Failed to cleanup splitcompat storage", e);
        }
    }
}
