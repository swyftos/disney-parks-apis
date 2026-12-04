package com.appdynamics.eumagent.runtime.p000private;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class bw {
    public final String a;
    public final boolean b;
    public final cs c;

    public bw(String str, boolean z, cs csVar) {
        this.a = str;
        this.b = z;
        this.c = csVar;
    }

    public String toString() {
        return "TimerCall{\"name\":\"" + this.a + CoreConstants.DOUBLE_QUOTE_CHAR + CoreConstants.COMMA_CHAR + "\"stop\":" + this.b + CoreConstants.CURLY_RIGHT;
    }
}
