package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class a {
    private final Rect a;
    private final ColorStateList b;
    private final ColorStateList c;
    private final ColorStateList d;
    private final int e;
    private final y90.n f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, y90.n nVar, Rect rect) {
        x4.j.g(rect.left);
        x4.j.g(rect.top);
        x4.j.g(rect.right);
        x4.j.g(rect.bottom);
        this.a = rect;
        this.b = colorStateList2;
        this.c = colorStateList;
        this.d = colorStateList3;
        this.e = i;
        this.f = nVar;
    }

    static a a(Context context, int i) {
        x4.j.b(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, i90.m.t4);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i90.m.u4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(i90.m.w4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(i90.m.v4, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(i90.m.x4, 0));
        ColorStateList colorStateListA = v90.c.a(context, typedArrayObtainStyledAttributes, i90.m.y4);
        ColorStateList colorStateListA2 = v90.c.a(context, typedArrayObtainStyledAttributes, i90.m.D4);
        ColorStateList colorStateListA3 = v90.c.a(context, typedArrayObtainStyledAttributes, i90.m.B4);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i90.m.C4, 0);
        y90.n nVarM = y90.n.b(context, typedArrayObtainStyledAttributes.getResourceId(i90.m.z4, 0), typedArrayObtainStyledAttributes.getResourceId(i90.m.A4, 0)).m();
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
        y90.i iVar = new y90.i();
        y90.i iVar2 = new y90.i();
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
