package com.google.android.play.core.splitcompat;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Instrumented
final class t implements Runnable {
    final /* synthetic */ Set a;
    final /* synthetic */ a b;

    t(a aVar, Set set) {
        this.b = aVar;
        this.a = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.h(this.a);
        } catch (Exception e) {
            LogInstrumentation.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e);
        }
    }
}
