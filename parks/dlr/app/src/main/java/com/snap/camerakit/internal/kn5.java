package com.snap.camerakit.internal;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kn5 implements pq2 {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ int c;

    public kn5(ViewGroup viewGroup, Rect rect, int i) {
        this.a = viewGroup;
        this.b = rect;
        this.c = i;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        this.a.getWindowVisibleDisplayFrame(this.b);
        int i = this.c;
        return Integer.valueOf(((float) (i - this.b.bottom)) / ((float) i) > 0.15f ? (this.a.getBottom() + iArr[1]) - this.b.bottom : -1);
    }
}
