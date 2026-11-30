package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hq0 implements b31 {
    public static final hq0 a = new hq0();

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        return !list.isEmpty();
    }
}
