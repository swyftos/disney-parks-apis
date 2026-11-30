package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes30.dex */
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(db0.b.f(context, qa0.c.materialCalendarStyle, e.class.getCanonicalName()), qa0.m.MaterialCalendar);
        this.a = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_dayStyle, 0));
        this.g = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_dayInvalidStyle, 0));
        this.b = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_daySelectedStyle, 0));
        this.c = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListA = db0.c.a(context, typedArrayObtainStyledAttributes, qa0.m.MaterialCalendar_rangeFillColor);
        this.d = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_yearStyle, 0));
        this.e = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_yearSelectedStyle, 0));
        this.f = a.a(context, typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
