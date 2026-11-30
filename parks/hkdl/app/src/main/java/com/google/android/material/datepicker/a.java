package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
final class a {
    private final Rect a;
    private final ColorStateList b;
    private final ColorStateList c;
    private final ColorStateList d;
    private final int e;
    private final pa0.n f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, pa0.n nVar, Rect rect) {
        t4.j.g(rect.left);
        t4.j.g(rect.top);
        t4.j.g(rect.right);
        t4.j.g(rect.bottom);
        this.a = rect;
        this.b = colorStateList2;
        this.c = colorStateList;
        this.d = colorStateList3;
        this.e = i;
        this.f = nVar;
    }

    static a a(Context context, int i) {
        t4.j.b(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, z90.m.z4);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(z90.m.A4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(z90.m.C4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(z90.m.B4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(z90.m.D4, 0));
        ColorStateList colorStateListA = ma0.c.a(context, typedArrayObtainStyledAttributes, z90.m.E4);
        ColorStateList colorStateListA2 = ma0.c.a(context, typedArrayObtainStyledAttributes, z90.m.J4);
        ColorStateList colorStateListA3 = ma0.c.a(context, typedArrayObtainStyledAttributes, z90.m.H4);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(z90.m.I4, 0);
        pa0.n nVarM = pa0.n.b(context, typedArrayObtainStyledAttributes.getResourceId(z90.m.F4, 0), typedArrayObtainStyledAttributes.getResourceId(z90.m.G4, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new a(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, nVarM, rect);
    }

    int b() {
        return this.a.bottom;
    }

    int c() {
        return this.a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        pa0.i iVar = new pa0.i();
        pa0.i iVar2 = new pa0.i();
        iVar.setShapeAppearanceModel(this.f);
        iVar2.setShapeAppearanceModel(this.f);
        if (colorStateList == null) {
            colorStateList = this.c;
        }
        iVar.i0(colorStateList);
        iVar.t0(this.e, this.d);
        if (colorStateList2 == null) {
            colorStateList2 = this.b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.b.withAlpha(30), iVar, iVar2);
        Rect rect = this.a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
