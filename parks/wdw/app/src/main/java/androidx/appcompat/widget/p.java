package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.r0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f1834l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f1835m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f1843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f1844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f1845j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1836a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1837b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1838c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1839d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1840e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1841f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1842g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f1846k = new c();

    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i6);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i7 == -1) {
                i7 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i7);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    private static class b extends d {
        b() {
        }
    }

    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.p.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.p.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class d {
        d() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        boolean b(TextView textView) {
            throw null;
        }
    }

    p(TextView textView) {
        this.f1844i = textView;
        this.f1845j = textView.getContext();
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr) {
                if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i7 = 0; i7 < size; i7++) {
                    iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f1836a = 0;
        this.f1839d = -1.0f;
        this.f1840e = -1.0f;
        this.f1838c = -1.0f;
        this.f1841f = new int[0];
        this.f1837b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1841f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i6 = 1;
        int i7 = length - 1;
        int i8 = 0;
        while (i6 <= i7) {
            int i9 = (i6 + i7) / 2;
            if (x(this.f1841f[i9], rectF)) {
                int i10 = i9 + 1;
                i8 = i6;
                i6 = i10;
            } else {
                i8 = i9 - 1;
                i7 = i8;
            }
        }
        return this.f1841f[i8];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = f1835m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f1835m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    static <T> T m(Object obj, String str, T t5) {
        try {
            return (T) k(str).invoke(obj, null);
        } catch (Exception unused) {
            return t5;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    private void s(float f6) {
        if (f6 != this.f1844i.getPaint().getTextSize()) {
            this.f1844i.getPaint().setTextSize(f6);
            boolean zIsInLayout = this.f1844i.isInLayout();
            if (this.f1844i.getLayout() != null) {
                this.f1837b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f1844i, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.f1844i.forceLayout();
                } else {
                    this.f1844i.requestLayout();
                }
                this.f1844i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f1836a == 1) {
            if (!this.f1842g || this.f1841f.length == 0) {
                int iFloor = ((int) Math.floor((this.f1840e - this.f1839d) / this.f1838c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i6 = 0; i6 < iFloor; i6++) {
                    iArr[i6] = Math.round(this.f1839d + (i6 * this.f1838c));
                }
                this.f1841f = b(iArr);
            }
            this.f1837b = true;
        } else {
            this.f1837b = false;
        }
        return this.f1837b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                iArr[i6] = typedArray.getDimensionPixelSize(i6, -1);
            }
            this.f1841f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f1841f;
        int length = iArr.length;
        boolean z5 = length > 0;
        this.f1842g = z5;
        if (z5) {
            this.f1836a = 1;
            this.f1839d = iArr[0];
            this.f1840e = iArr[length - 1];
            this.f1838c = -1.0f;
        }
        return z5;
    }

    private boolean x(int i6, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1844i.getText();
        TransformationMethod transformationMethod = this.f1844i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1844i)) != null) {
            text = transformation;
        }
        int maxLines = this.f1844i.getMaxLines();
        l(i6);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f1844i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f1844i instanceof AppCompatEditText);
    }

    private void z(float f6, float f7, float f8) throws IllegalArgumentException {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        }
        if (f7 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
        }
        this.f1836a = 1;
        this.f1839d = f6;
        this.f1840e = f7;
        this.f1838c = f8;
        this.f1842g = false;
    }

    void a() {
        if (n()) {
            if (this.f1837b) {
                if (this.f1844i.getMeasuredHeight() <= 0 || this.f1844i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1846k.b(this.f1844i) ? 1048576 : (this.f1844i.getMeasuredWidth() - this.f1844i.getTotalPaddingLeft()) - this.f1844i.getTotalPaddingRight();
                int height = (this.f1844i.getHeight() - this.f1844i.getCompoundPaddingBottom()) - this.f1844i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1834l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f1844i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f1837b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7) {
        return a.a(charSequence, alignment, i6, i7, this.f1844i, this.f1843h, this.f1846k);
    }

    int f() {
        return Math.round(this.f1840e);
    }

    int g() {
        return Math.round(this.f1839d);
    }

    int h() {
        return Math.round(this.f1838c);
    }

    int[] i() {
        return this.f1841f;
    }

    int j() {
        return this.f1836a;
    }

    void l(int i6) {
        TextPaint textPaint = this.f1843h;
        if (textPaint == null) {
            this.f1843h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1843h.set(this.f1844i.getPaint());
        this.f1843h.setTextSize(i6);
    }

    boolean n() {
        return y() && this.f1836a != 0;
    }

    void o(AttributeSet attributeSet, int i6) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f1845j.obtainStyledAttributes(attributeSet, i.j.AppCompatTextView, i6, 0);
        TextView textView = this.f1844i;
        r0.l0(textView, textView.getContext(), i.j.AppCompatTextView, attributeSet, typedArrayObtainStyledAttributes, i6, 0);
        if (typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_autoSizeTextType)) {
            this.f1836a = typedArrayObtainStyledAttributes.getInt(i.j.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes.getDimension(i.j.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes.getDimension(i.j.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes.getDimension(i.j.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(i.j.AppCompatTextView_autoSizePresetSizes) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i.j.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f1836a = 0;
            return;
        }
        if (this.f1836a == 1) {
            if (!this.f1842g) {
                DisplayMetrics displayMetrics = this.f1845j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i6, int i7, int i8, int i9) throws IllegalArgumentException {
        if (y()) {
            DisplayMetrics displayMetrics = this.f1845j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i6) throws IllegalArgumentException {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i6 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1845j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArrCopyOf[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                this.f1841f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1842g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i6) {
        if (y()) {
            if (i6 == 0) {
                c();
                return;
            }
            if (i6 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i6);
            }
            DisplayMetrics displayMetrics = this.f1845j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i6, float f6) {
        Context context = this.f1845j;
        s(TypedValue.applyDimension(i6, f6, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
