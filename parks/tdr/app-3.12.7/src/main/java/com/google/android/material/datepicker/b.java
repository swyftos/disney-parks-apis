package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import com.google.android.material.R$styleable;
import p159m0.Q;

/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f30897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f30898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f30899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f30900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p189o5.k f30902f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, p189o5.k kVar, Rect rect) {
        p146l0.h.d(rect.left);
        p146l0.h.d(rect.top);
        p146l0.h.d(rect.right);
        p146l0.h.d(rect.bottom);
        this.f30897a = rect;
        this.f30898b = colorStateList2;
        this.f30899c = colorStateList;
        this.f30900d = colorStateList3;
        this.f30901e = i10;
        this.f30902f = kVar;
    }

    static b a(Context context, int i10) {
        p146l0.h.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListA = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListA2 = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListA3 = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        p189o5.k kVarM = p189o5.k.b(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    int b() {
        return this.f30897a.bottom;
    }

    int c() {
        return this.f30897a.top;
    }

    void d(TextView textView) {
        p189o5.g gVar = new p189o5.g();
        p189o5.g gVar2 = new p189o5.g();
        gVar.setShapeAppearanceModel(this.f30902f);
        gVar2.setShapeAppearanceModel(this.f30902f);
        gVar.Z(this.f30899c);
        gVar.g0(this.f30901e, this.f30900d);
        textView.setTextColor(this.f30898b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f30898b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f30897a;
        Q.o0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
