package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ob3 implements b31 {
    public static final ob3 a = new ob3();

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        List list = (List) obj;
        vc0.j(list, "requests");
        return !list.isEmpty();
    }
}
