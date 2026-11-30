package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class u32 extends ji0 {
    public u32(ri2 ri2Var, int[] iArr, int i, long j, long j2, u43 u43Var) {
        super(ri2Var, iArr);
        if (j2 < j) {
            LogInstrumentation.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
        }
        u43.g(u43Var);
    }

    public static void b(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            na2 na2Var = (na2) arrayList.get(i);
            if (na2Var != null) {
                na2Var.d(new mj1(j, jArr[i]));
            }
        }
    }
}
