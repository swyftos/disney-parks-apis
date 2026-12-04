package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f6989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f6990c;

    private Y(Context context, TypedArray typedArray) {
        this.f6988a = context;
        this.f6989b = typedArray;
    }

    public static Y t(Context context, int i5, int[] iArr) {
        return new Y(context, context.obtainStyledAttributes(i5, iArr));
    }

    public static Y u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new Y(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static Y v(Context context, AttributeSet attributeSet, int[] iArr, int i5, int i6) {
        return new Y(context, context.obtainStyledAttributes(attributeSet, iArr, i5, i6));
    }

    public boolean a(int i5, boolean z4) {
        return this.f6989b.getBoolean(i5, z4);
    }

    public int b(int i5, int i6) {
        return this.f6989b.getColor(i5, i6);
    }

    public ColorStateList c(int i5) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f6989b.hasValue(i5) || (resourceId = this.f6989b.getResourceId(i5, 0)) == 0 || (colorStateListA = p021e.a.a(this.f6988a, resourceId)) == null) ? this.f6989b.getColorStateList(i5) : colorStateListA;
    }

    public float d(int i5, float f5) {
        return this.f6989b.getDimension(i5, f5);
    }

    public int e(int i5, int i6) {
        return this.f6989b.getDimensionPixelOffset(i5, i6);
    }

    public int f(int i5, int i6) {
        return this.f6989b.getDimensionPixelSize(i5, i6);
    }

    public Drawable g(int i5) {
        int resourceId;
        return (!this.f6989b.hasValue(i5) || (resourceId = this.f6989b.getResourceId(i5, 0)) == 0) ? this.f6989b.getDrawable(i5) : p021e.a.b(this.f6988a, resourceId);
    }

    public Drawable h(int i5) {
        int resourceId;
        if (!this.f6989b.hasValue(i5) || (resourceId = this.f6989b.getResourceId(i5, 0)) == 0) {
            return null;
        }
        return C0784k.b().d(this.f6988a, resourceId, true);
    }

    public float i(int i5, float f5) {
        return this.f6989b.getFloat(i5, f5);
    }

    public Typeface j(int i5, int i6, b0.f.e eVar) {
        int resourceId = this.f6989b.getResourceId(i5, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f6990c == null) {
            this.f6990c = new TypedValue();
        }
        return p007b0.f.i(this.f6988a, resourceId, this.f6990c, i6, eVar);
    }

    public int k(int i5, int i6) {
        return this.f6989b.getInt(i5, i6);
    }

    public int l(int i5, int i6) {
        return this.f6989b.getInteger(i5, i6);
    }

    public int m(int i5, int i6) {
        return this.f6989b.getLayoutDimension(i5, i6);
    }

    public int n(int i5, int i6) {
        return this.f6989b.getResourceId(i5, i6);
    }

    public String o(int i5) {
        return this.f6989b.getString(i5);
    }

    public CharSequence p(int i5) {
        return this.f6989b.getText(i5);
    }

    public CharSequence[] q(int i5) {
        return this.f6989b.getTextArray(i5);
    }

    public TypedArray r() {
        return this.f6989b;
    }

    public boolean s(int i5) {
        return this.f6989b.hasValue(i5);
    }

    public void w() {
        this.f6989b.recycle();
    }
}
