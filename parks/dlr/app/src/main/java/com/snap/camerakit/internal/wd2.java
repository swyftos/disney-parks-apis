package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wd2 {
    public static final /* synthetic */ boolean c = true;
    public final List a;
    public final List b;

    public wd2(int i, int i2) {
        this.a = i == 0 ? Collections.EMPTY_LIST : new ArrayList(i);
        this.b = i2 == 0 ? Collections.EMPTY_LIST : new ArrayList(i2);
    }

    public final wd2 a(yd1 yd1Var) {
        if (!c && yd1Var == null) {
            throw new AssertionError("Codegen error? Null provider");
        }
        this.a.add(yd1Var);
        return this;
    }
}
