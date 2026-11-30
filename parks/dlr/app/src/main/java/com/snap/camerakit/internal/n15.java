package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class n15 {
    public static final us1 a(Set set) {
        vc0.j(set, "resourceResolvers");
        z04[] z04VarArr = (z04[]) set.toArray(new z04[0]);
        return new us1((z04[]) Arrays.copyOf(z04VarArr, z04VarArr.length));
    }
}
