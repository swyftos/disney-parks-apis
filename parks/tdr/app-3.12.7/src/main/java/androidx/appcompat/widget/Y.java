package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f16341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f16342c;

    private Y(Context context, TypedArray typedArray) {
        this.f16340a = context;
        this.f16341b = typedArray;
    }

    public static Y t(Context context, int i10, int[] iArr) {
        return new Y(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static Y u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new Y(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static Y v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new Y(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f16341b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f16341b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f16341b.hasValue(i10) || (resourceId = this.f16341b.getResourceId(i10, 0)) == 0 || (colorStateListA = p053e.a.a(this.f16340a, resourceId)) == null) ? this.f16341b.getColorStateList(i10) : colorStateListA;
    }

    public float d(int i10, float f10) {
        return this.f16341b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f16341b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f16341b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f16341b.hasValue(i10) || (resourceId = this.f16341b.getResourceId(i10, 0)) == 0) ? this.f16341b.getDrawable(i10) : p053e.a.b(this.f16340a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f16341b.hasValue(i10) || (resourceId = this.f16341b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return C2257k.b().d(this.f16340a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f16341b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, a0.f.e eVar) {
        int resourceId = this.f16341b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f16342c == null) {
            this.f16342c = new TypedValue();
        }
        return p001a0.f.i(this.f16340a, resourceId, this.f16342c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f16341b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f16341b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f16341b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f16341b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f16341b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f16341b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f16341b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f16341b;
    }

    public boolean s(int i10) {
        return this.f16341b.hasValue(i10);
    }

    public void w() {
        this.f16341b.recycle();
    }
}
