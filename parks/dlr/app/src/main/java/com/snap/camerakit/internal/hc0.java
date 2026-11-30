package com.snap.camerakit.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hc0 {
    public final ArrayList a = new ArrayList();

    public final hc0 a(Object obj, String str) {
        this.a.add(str + "=" + obj);
        return this;
    }

    public final String toString() {
        return this.a.toString();
    }
}
