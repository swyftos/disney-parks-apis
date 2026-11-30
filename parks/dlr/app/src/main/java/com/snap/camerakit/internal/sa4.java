package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sa4 implements pq2 {
    public final /* synthetic */ View a;

    public sa4(View view) {
        this.a = view;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        int i = iArr[0];
        return new o00(i, iArr[1], this.a.getMeasuredWidth() + i, this.a.getMeasuredHeight() + iArr[1]);
    }
}
