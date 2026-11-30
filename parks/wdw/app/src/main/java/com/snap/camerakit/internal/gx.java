package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.view.ViewStub;

/* JADX INFO: loaded from: classes31.dex */
public final class gx implements pq2 {
    public static final gx a = new gx();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "viewGroup");
        return (ViewStub) viewGroup.findViewById(wl0.m.camerakit_lenses_viewstub);
    }
}
