package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f1769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f1770c;

    private h0(Context context, TypedArray typedArray) {
        this.f1768a = context;
        this.f1769b = typedArray;
    }

    public static h0 t(Context context, int i6, int[] iArr) {
        return new h0(context, context.obtainStyledAttributes(i6, iArr));
    }

    public static h0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new h0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static h0 v(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7) {
        return new h0(context, context.obtainStyledAttributes(attributeSet, iArr, i6, i7));
    }

    public boolean a(int i6, boolean z5) {
        return this.f1769b.getBoolean(i6, z5);
    }

    public int b(int i6, int i7) {
        return this.f1769b.getColor(i6, i7);
    }

    public ColorStateList c(int i6) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f1769b.hasValue(i6) || (resourceId = this.f1769b.getResourceId(i6, 0)) == 0 || (colorStateListA = j.a.a(this.f1768a, resourceId)) == null) ? this.f1769b.getColorStateList(i6) : colorStateListA;
    }

    public float d(int i6, float f6) {
        return this.f1769b.getDimension(i6, f6);
    }

    public int e(int i6, int i7) {
        return this.f1769b.getDimensionPixelOffset(i6, i7);
    }

    public int f(int i6, int i7) {
        return this.f1769b.getDimensionPixelSize(i6, i7);
    }

    public Drawable g(int i6) {
        int resourceId;
        return (!this.f1769b.hasValue(i6) || (resourceId = this.f1769b.getResourceId(i6, 0)) == 0) ? this.f1769b.getDrawable(i6) : j.a.b(this.f1768a, resourceId);
    }

    public Drawable h(int i6) {
        int resourceId;
        if (!this.f1769b.hasValue(i6) || (resourceId = this.f1769b.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return e.b().d(this.f1768a, resourceId, true);
    }

    public float i(int i6, float f6) {
        return this.f1769b.getFloat(i6, f6);
    }

    public Typeface j(int i6, int i7, l4.h.c cVar) {
        int resourceId = this.f1769b.getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1770c == null) {
            this.f1770c = new TypedValue();
        }
        return l4.h.i(this.f1768a, resourceId, this.f1770c, i7, cVar);
    }

    public int k(int i6, int i7) {
        return this.f1769b.getInt(i6, i7);
    }

    public int l(int i6, int i7) {
        return this.f1769b.getInteger(i6, i7);
    }

    public int m(int i6, int i7) {
        return this.f1769b.getLayoutDimension(i6, i7);
    }

    public int n(int i6, int i7) {
        return this.f1769b.getResourceId(i6, i7);
    }

    public String o(int i6) {
        return this.f1769b.getString(i6);
    }

    public CharSequence p(int i6) {
        return this.f1769b.getText(i6);
    }

    public CharSequence[] q(int i6) {
        return this.f1769b.getTextArray(i6);
    }

    public TypedArray r() {
        return this.f1769b;
    }

    public boolean s(int i6) {
        return this.f1769b.hasValue(i6);
    }

    public TypedValue w(int i6) {
        return this.f1769b.peekValue(i6);
    }

    public void x() {
        this.f1769b.recycle();
    }
}
