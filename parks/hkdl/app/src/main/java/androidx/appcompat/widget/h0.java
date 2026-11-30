package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f1827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f1828c;

    private h0(Context context, TypedArray typedArray) {
        this.f1826a = context;
        this.f1827b = typedArray;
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

    public boolean a(int i6, boolean z6) {
        return this.f1827b.getBoolean(i6, z6);
    }

    public int b(int i6, int i7) {
        return this.f1827b.getColor(i6, i7);
    }

    public ColorStateList c(int i6) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f1827b.hasValue(i6) || (resourceId = this.f1827b.getResourceId(i6, 0)) == 0 || (colorStateListA = j.a.a(this.f1826a, resourceId)) == null) ? this.f1827b.getColorStateList(i6) : colorStateListA;
    }

    public float d(int i6, float f6) {
        return this.f1827b.getDimension(i6, f6);
    }

    public int e(int i6, int i7) {
        return this.f1827b.getDimensionPixelOffset(i6, i7);
    }

    public int f(int i6, int i7) {
        return this.f1827b.getDimensionPixelSize(i6, i7);
    }

    public Drawable g(int i6) {
        int resourceId;
        return (!this.f1827b.hasValue(i6) || (resourceId = this.f1827b.getResourceId(i6, 0)) == 0) ? this.f1827b.getDrawable(i6) : j.a.b(this.f1826a, resourceId);
    }

    public Drawable h(int i6) {
        int resourceId;
        if (!this.f1827b.hasValue(i6) || (resourceId = this.f1827b.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return e.b().d(this.f1826a, resourceId, true);
    }

    public float i(int i6, float f6) {
        return this.f1827b.getFloat(i6, f6);
    }

    public Typeface j(int i6, int i7, h4.h.c cVar) {
        int resourceId = this.f1827b.getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1828c == null) {
            this.f1828c = new TypedValue();
        }
        return h4.h.i(this.f1826a, resourceId, this.f1828c, i7, cVar);
    }

    public int k(int i6, int i7) {
        return this.f1827b.getInt(i6, i7);
    }

    public int l(int i6, int i7) {
        return this.f1827b.getInteger(i6, i7);
    }

    public int m(int i6, int i7) {
        return this.f1827b.getLayoutDimension(i6, i7);
    }

    public int n(int i6, int i7) {
        return this.f1827b.getResourceId(i6, i7);
    }

    public String o(int i6) {
        return this.f1827b.getString(i6);
    }

    public CharSequence p(int i6) {
        return this.f1827b.getText(i6);
    }

    public CharSequence[] q(int i6) {
        return this.f1827b.getTextArray(i6);
    }

    public TypedArray r() {
        return this.f1827b;
    }

    public boolean s(int i6) {
        return this.f1827b.hasValue(i6);
    }

    public TypedValue w(int i6) {
        return this.f1827b.peekValue(i6);
    }

    public void x() {
        this.f1827b.recycle();
    }
}
