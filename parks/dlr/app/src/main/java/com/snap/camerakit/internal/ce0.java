package com.snap.camerakit.internal;

import android.content.res.Resources;
import android.view.ViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ce0 implements pq2 {
    public final /* synthetic */ l81 a;

    public ce0(l81 l81Var) {
        this.a = l81Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        o5 o5Var = (o5) obj;
        vc0.j(o5Var, "<name for destructuring parameter 0>");
        ViewGroup viewGroup = (ViewGroup) o5Var.a;
        ViewGroup viewGroup2 = (ViewGroup) o5Var.b;
        Integer num = (Integer) o5Var.c;
        vc0.i(num, "carouselTopPosition");
        if (num.intValue() >= 0) {
            int[] iArr = new int[2];
            viewGroup2.getLocationInWindow(iArr);
            int measuredHeight = (viewGroup2.getMeasuredHeight() + iArr[1]) - num.intValue();
            hx hxVar = this.a.d;
            Resources resources = viewGroup.getResources();
            vc0.i(resources, "viewGroup.resources");
            int iIntValue = ((Number) hxVar.a(resources)).intValue() + measuredHeight;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = iIntValue;
            }
            viewGroup.requestLayout();
        }
        return viewGroup;
    }
}
