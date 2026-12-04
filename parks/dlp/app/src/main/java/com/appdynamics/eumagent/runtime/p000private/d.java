package com.appdynamics.eumagent.runtime.p000private;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class d {
    private String a;
    private String b;

    public d(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public String toString() {
        return "AppKeyChangedEvent{\"oldAppKey\":\"" + this.a + CoreConstants.DOUBLE_QUOTE_CHAR + CoreConstants.COMMA_CHAR + "\"newAppKey\":\"" + this.b + CoreConstants.DOUBLE_QUOTE_CHAR + CoreConstants.CURLY_RIGHT;
    }
}
