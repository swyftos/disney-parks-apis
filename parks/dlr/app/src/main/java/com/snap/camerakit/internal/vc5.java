package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vc5 {
    public abstract o8 a(Map map);

    public abstract y25 b(za3 za3Var);

    public abstract String c();

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        return new lx0(getClass().getSimpleName()).a(c(), "policy").a(String.valueOf(5), "priority").a(String.valueOf(true), "available").toString();
    }
}
