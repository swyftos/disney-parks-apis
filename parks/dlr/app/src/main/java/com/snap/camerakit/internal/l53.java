package com.snap.camerakit.internal;

import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l53 implements b31 {
    public final /* synthetic */ ViewGroup a;

    public l53(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        vc0.j((u92) obj, "it");
        return this.a.isAttachedToWindow();
    }
}
