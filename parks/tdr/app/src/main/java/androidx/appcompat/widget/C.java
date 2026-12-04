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
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f6613l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f6614m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Field> f6615n = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f6623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f6624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f6625j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6616a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6617b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6618c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6619d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6620e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f6621f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6622g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f6626k = new e();

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i5, TextView textView, TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i5, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        static int b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static final class b {
        static boolean a(View view) {
            return view.isInLayout();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static final class c {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i5, int i6, TextView textView, TextPaint textPaint, f fVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i5);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i6 == -1) {
                i6 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i6);
            try {
                fVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class d extends f {
        d() {
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class e extends d {
        e() {
        }

        @Override // androidx.appcompat.widget.C.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C.f
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class f {
        f() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        boolean b(TextView textView) {
            throw null;
        }
    }

    C(TextView textView) {
        this.f6624i = textView;
        this.f6625j = textView.getContext();
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr) {
                if (i5 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i5)) < 0) {
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i6 = 0; i6 < size; i6++) {
                    iArr2[i6] = ((Integer) arrayList.get(i6)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f6616a = 0;
        this.f6619d = -1.0f;
        this.f6620e = -1.0f;
        this.f6618c = -1.0f;
        this.f6621f = new int[0];
        this.f6617b = false;
    }

    private int e(RectF rectF) {
        int length = this.f6621f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i5 = 1;
        int i6 = length - 1;
        int i7 = 0;
        while (i5 <= i6) {
            int i8 = (i5 + i6) / 2;
            if (x(this.f6621f[i8], rectF)) {
                int i9 = i8 + 1;
                i7 = i5;
                i5 = i9;
            } else {
                i7 = i8 - 1;
                i6 = i7;
            }
        }
        return this.f6621f[i7];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = f6614m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f6614m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e5);
            return null;
        }
    }

    static <T> T m(Object obj, String str, T t5) {
        try {
            return (T) k(str).invoke(obj, new Object[0]);
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e5);
            return t5;
        }
    }

    private void s(float f5) {
        if (f5 != this.f6624i.getPaint().getTextSize()) {
            this.f6624i.getPaint().setTextSize(f5);
            boolean zA = b.a(this.f6624i);
            if (this.f6624i.getLayout() != null) {
                this.f6617b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f6624i, new Object[0]);
                    }
                } catch (Exception e5) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e5);
                }
                if (zA) {
                    this.f6624i.forceLayout();
                } else {
                    this.f6624i.requestLayout();
                }
                this.f6624i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f6616a == 1) {
            if (!this.f6622g || this.f6621f.length == 0) {
                int iFloor = ((int) Math.floor((this.f6620e - this.f6619d) / this.f6618c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i5 = 0; i5 < iFloor; i5++) {
                    iArr[i5] = Math.round(this.f6619d + (i5 * this.f6618c));
                }
                this.f6621f = b(iArr);
            }
            this.f6617b = true;
        } else {
            this.f6617b = false;
        }
        return this.f6617b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = typedArray.getDimensionPixelSize(i5, -1);
            }
            this.f6621f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f6621f;
        int length = iArr.length;
        boolean z4 = length > 0;
        this.f6622g = z4;
        if (z4) {
            this.f6616a = 1;
            this.f6619d = iArr[0];
            this.f6620e = iArr[length - 1];
            this.f6618c = -1.0f;
        }
        return z4;
    }

    private boolean x(int i5, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f6624i.getText();
        TransformationMethod transformationMethod = this.f6624i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f6624i)) != null) {
            text = transformation;
        }
        int iB = a.b(this.f6624i);
        l(i5);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f6624i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iB);
        return (iB == -1 || (staticLayoutD.getLineCount() <= iB && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f6624i instanceof C0785l);
    }

    private void z(float f5, float f6, float f7) throws IllegalArgumentException {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f5 + "px) is less or equal to (0px)");
        }
        if (f6 <= f5) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f6 + "px) is less or equal to minimum auto-size text size (" + f5 + "px)");
        }
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f7 + "px) is less or equal to (0px)");
        }
        this.f6616a = 1;
        this.f6619d = f5;
        this.f6620e = f6;
        this.f6618c = f7;
        this.f6622g = false;
    }

    void a() {
        if (n()) {
            if (this.f6617b) {
                if (this.f6624i.getMeasuredHeight() <= 0 || this.f6624i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f6626k.b(this.f6624i) ? 1048576 : (this.f6624i.getMeasuredWidth() - this.f6624i.getTotalPaddingLeft()) - this.f6624i.getTotalPaddingRight();
                int height = (this.f6624i.getHeight() - this.f6624i.getCompoundPaddingBottom()) - this.f6624i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f6613l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f6624i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f6617b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i5, int i6) {
        return c.a(charSequence, alignment, i5, i6, this.f6624i, this.f6623h, this.f6626k);
    }

    int f() {
        return Math.round(this.f6620e);
    }

    int g() {
        return Math.round(this.f6619d);
    }

    int h() {
        return Math.round(this.f6618c);
    }

    int[] i() {
        return this.f6621f;
    }

    int j() {
        return this.f6616a;
    }

    void l(int i5) {
        TextPaint textPaint = this.f6623h;
        if (textPaint == null) {
            this.f6623h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f6623h.set(this.f6624i.getPaint());
        this.f6623h.setTextSize(i5);
    }

    boolean n() {
        return y() && this.f6616a != 0;
    }

    void o(AttributeSet attributeSet, int i5) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f6625j.obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i5, 0);
        TextView textView = this.f6624i;
        Ta.Q.i0(textView, textView.getContext(), R$styleable.AppCompatTextView, attributeSet, typedArrayObtainStyledAttributes, i5, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeTextType)) {
            this.f6616a = typedArrayObtainStyledAttributes.getInt(R$styleable.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes.getDimension(R$styleable.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes.getDimension(R$styleable.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes.getDimension(R$styleable.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTextView_autoSizePresetSizes) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f6616a = 0;
            return;
        }
        if (this.f6616a == 1) {
            if (!this.f6622g) {
                DisplayMetrics displayMetrics = this.f6625j.getResources().getDisplayMetrics();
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

    void p(int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        if (y()) {
            DisplayMetrics displayMetrics = this.f6625j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i8, i5, displayMetrics), TypedValue.applyDimension(i8, i6, displayMetrics), TypedValue.applyDimension(i8, i7, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i5) throws IllegalArgumentException {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i5 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f6625j.getResources().getDisplayMetrics();
                    for (int i6 = 0; i6 < length; i6++) {
                        iArrCopyOf[i6] = Math.round(TypedValue.applyDimension(i5, iArr[i6], displayMetrics));
                    }
                }
                this.f6621f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f6622g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i5) {
        if (y()) {
            if (i5 == 0) {
                c();
                return;
            }
            if (i5 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i5);
            }
            DisplayMetrics displayMetrics = this.f6625j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i5, float f5) {
        Context context = this.f6625j;
        s(TypedValue.applyDimension(i5, f5, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
