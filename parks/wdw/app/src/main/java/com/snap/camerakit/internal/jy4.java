package com.snap.camerakit.internal;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes31.dex */
public final class jy4 implements pq2 {
    public static final jy4 a = new jy4();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "it");
        return viewGroup.findViewById(wl0.m.camerakit_lenses_gesture_view);
    }
}
