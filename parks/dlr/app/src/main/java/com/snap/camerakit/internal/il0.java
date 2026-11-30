package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class il0 implements pq2 {
    public static final il0 a = new il0();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        return list.isEmpty() ? lt5.a : bd4.j0(wy4.o(list));
    }
}
