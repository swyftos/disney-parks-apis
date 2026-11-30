package com.snap.camerakit.internal;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tf3 implements pq2 {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ int c;

    public tf3(ViewGroup viewGroup, Rect rect, int i) {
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
        Rect rect = this.b;
        return new o00(rect.left, rect.bottom - iArr[1], rect.right, this.c);
    }
}
