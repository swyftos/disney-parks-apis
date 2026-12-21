package com.appdynamics.eumagent.runtime.p000private;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class by {
    public final int a;
    public final String b;
    public final cs c = new cs();

    public by(String str, int i) {
        this.b = str;
        this.a = i;
    }

    public String toString() {
        return "ActivityLifecycleEvent{\"step\":\"" + this.a + CoreConstants.DOUBLE_QUOTE_CHAR + CoreConstants.COMMA_CHAR + "\"className\":\"" + this.b + CoreConstants.DOUBLE_QUOTE_CHAR + CoreConstants.COMMA_CHAR + "\"timestamp\":" + this.c + CoreConstants.CURLY_RIGHT;
    }
}
