package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f30903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f30904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f30905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f30906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f30907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f30908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final b f30909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f30910h;

    c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p151l5.b.d(context, R$attr.materialCalendarStyle, h.class.getCanonicalName()), R$styleable.MaterialCalendar);
        this.f30903a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayStyle, 0));
        this.f30909g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayInvalidStyle, 0));
        this.f30904b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_daySelectedStyle, 0));
        this.f30905c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListA = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendar_rangeFillColor);
        this.f30906d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearStyle, 0));
        this.f30907e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearSelectedStyle, 0));
        this.f30908f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f30910h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
