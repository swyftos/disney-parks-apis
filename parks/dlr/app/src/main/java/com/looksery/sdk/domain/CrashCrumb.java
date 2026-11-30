package com.looksery.sdk.domain;

import com.snap.camerakit.internal.ej1;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class CrashCrumb {
    public final String activeLensId;
    public final String upcomingLensId;

    public CrashCrumb(String str, String str2) {
        this.upcomingLensId = str;
        this.activeLensId = str2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{upcoming=");
        sb.append(this.upcomingLensId);
        sb.append(", active=");
        return ej1.a(sb, this.activeLensId, "}");
    }
}
