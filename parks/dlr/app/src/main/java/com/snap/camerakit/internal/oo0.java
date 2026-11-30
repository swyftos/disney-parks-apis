package com.snap.camerakit.internal;

import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oo0 implements md {
    public static final oo0 a = new oo0();

    @Override // com.snap.camerakit.internal.md
    public final boolean a(Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        ViewGroup viewGroup2 = (ViewGroup) obj2;
        vc0.j(viewGroup, "previous");
        vc0.j(viewGroup2, "current");
        return viewGroup == viewGroup2;
    }
}
