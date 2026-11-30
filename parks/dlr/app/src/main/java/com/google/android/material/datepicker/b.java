package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(v90.b.f(context, i90.c.A, e.class.getCanonicalName()), i90.m.j4);
        this.a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.n4, 0));
        this.g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.l4, 0));
        this.b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.m4, 0));
        this.c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.o4, 0));
        ColorStateList colorStateListA = v90.c.a(context, typedArrayObtainStyledAttributes, i90.m.p4);
        this.d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.r4, 0));
        this.e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.q4, 0));
        this.f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.s4, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
