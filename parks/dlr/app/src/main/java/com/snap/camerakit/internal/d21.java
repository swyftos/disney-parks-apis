package com.snap.camerakit.internal;

import com.snap.camerakit.SessionMetadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d21 implements SessionMetadata {
    private final String a;
    private final String b;

    public d21(String str, String str2) {
        vc0.j(str, "sessionId");
        vc0.j(str2, "apiToken");
        this.a = str;
        this.b = str2;
    }
}
