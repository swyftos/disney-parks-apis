package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.view.ViewStub;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oq2 implements pq2 {
    public static final oq2 a = new oq2();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "viewGroup");
        return (ViewStub) viewGroup.findViewById(dk0.m.j);
    }
}
