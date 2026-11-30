package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class t82 {
    public t82(String str, int i, byte[] bArr) {
        if (!((i == 0) ^ (bArr == null))) {
            throw new IllegalArgumentException();
        }
        if (str == null) {
            return;
        }
        switch (str) {
            case "cbc1":
            case "cbcs":
            case "cenc":
            case "cens":
                return;
            default:
                LogInstrumentation.w("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                return;
        }
    }
}
