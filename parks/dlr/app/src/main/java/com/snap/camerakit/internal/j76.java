package com.snap.camerakit.internal;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j76 implements pq2 {
    public static final j76 a = new j76();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vz2 vz2Var;
        ViewGroup viewGroup = (ViewGroup) obj;
        vc0.j(viewGroup, "viewGroup");
        Rect rect = new Rect();
        Context context = viewGroup.getContext();
        vc0.i(context, "viewGroup.context");
        Display displayB = i20.b(context);
        if (displayB != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayB.getMetrics(displayMetrics);
            vz2Var = new vz2(displayMetrics.widthPixels, displayMetrics.heightPixels);
        } else {
            vz2Var = new vz2(0, 0);
        }
        return new pv2(viewGroup).w(bd4.j0(u92.a)).q0(new kn5(viewGroup, rect, vz2Var.b)).e0(new e75(viewGroup, false)).u0(new px5(viewGroup));
    }
}
