package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
final class b {
    final a a;
    final a b;
    final a c;
    final a d;
    final a e;
    final a f;
    final a g;
    final Paint h;

    b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(ma0.b.f(context, z90.c.B, e.class.getCanonicalName()), z90.m.p4);
        this.a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.t4, 0));
        this.g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.r4, 0));
        this.b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.s4, 0));
        this.c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.u4, 0));
        ColorStateList colorStateListA = ma0.c.a(context, typedArrayObtainStyledAttributes, z90.m.v4);
        this.d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.x4, 0));
        this.e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.w4, 0));
        this.f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.y4, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
