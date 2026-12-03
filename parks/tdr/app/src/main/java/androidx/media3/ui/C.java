package androidx.media3.ui;

import N0.C0574a;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: SubtitlePainter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f11542A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f11543B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f11544C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f11545D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private StaticLayout f11546E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private StaticLayout f11547F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f11548G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f11549H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f11550I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Rect f11551J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f11552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f11553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f11554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f11555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f11556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f11557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f11558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f11559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f11560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f11561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f11562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f11563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f11566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11567p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f11568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f11569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11570s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11571t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11572u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11573v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11574w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f11575x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f11576y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f11577z;

    public C(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f11556e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f11555d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f11552a = fRound;
        this.f11553b = fRound;
        this.f11554c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f11557f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f11558g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f11559h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    @RequiresNonNull({"cueBitmap", "bitmapRect"})
    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f11562k, (Rect) null, this.f11551J, this.f11559h);
    }

    private void d(Canvas canvas, boolean z4) {
        if (z4) {
            e(canvas);
            return;
        }
        C0574a.e(this.f11551J);
        C0574a.e(this.f11562k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f11546E;
        StaticLayout staticLayout2 = this.f11547F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f11548G, this.f11549H);
        if (Color.alpha(this.f11572u) > 0) {
            this.f11558g.setColor(this.f11572u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f11550I, 0.0f, staticLayout.getWidth() + this.f11550I, staticLayout.getHeight(), this.f11558g);
        } else {
            canvas2 = canvas;
        }
        int i5 = this.f11574w;
        if (i5 == 1) {
            this.f11557f.setStrokeJoin(Paint.Join.ROUND);
            this.f11557f.setStrokeWidth(this.f11552a);
            this.f11557f.setColor(this.f11573v);
            this.f11557f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i5 == 2) {
            TextPaint textPaint = this.f11557f;
            float f5 = this.f11553b;
            float f6 = this.f11554c;
            textPaint.setShadowLayer(f5, f6, f6, this.f11573v);
        } else if (i5 == 3 || i5 == 4) {
            boolean z4 = i5 == 3;
            int i6 = z4 ? -1 : this.f11573v;
            int i7 = z4 ? this.f11573v : -1;
            float f7 = this.f11553b / 2.0f;
            this.f11557f.setColor(this.f11570s);
            this.f11557f.setStyle(Paint.Style.FILL);
            float f8 = -f7;
            this.f11557f.setShadowLayer(this.f11553b, f8, f8, i6);
            staticLayout2.draw(canvas2);
            this.f11557f.setShadowLayer(this.f11553b, f7, f7, i7);
        }
        this.f11557f.setColor(this.f11570s);
        this.f11557f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f11557f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @RequiresNonNull({"cueBitmap"})
    private void f() {
        float f5;
        int i5;
        float f6;
        Bitmap bitmap = this.f11562k;
        int i6 = this.f11544C;
        int i7 = this.f11542A;
        int i8 = this.f11545D;
        int i9 = this.f11543B;
        float f7 = i6 - i7;
        float f8 = i7 + (this.f11566o * f7);
        float f9 = i8 - i9;
        float f10 = i9 + (this.f11563l * f9);
        int iRound = Math.round(f7 * this.f11568q);
        float f11 = this.f11569r;
        int iRound2 = f11 != -3.4028235E38f ? Math.round(f9 * f11) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i10 = this.f11567p;
        if (i10 != 2) {
            if (i10 == 1) {
                f5 = iRound / 2;
            }
            int iRound3 = Math.round(f8);
            i5 = this.f11565n;
            if (i5 == 2) {
                if (i5 == 1) {
                    f6 = iRound2 / 2;
                }
                int iRound4 = Math.round(f10);
                this.f11551J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f6 = iRound2;
            f10 -= f6;
            int iRound5 = Math.round(f10);
            this.f11551J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f5 = iRound;
        f8 -= f5;
        int iRound6 = Math.round(f8);
        i5 = this.f11565n;
        if (i5 == 2) {
            if (i5 == 1) {
                f6 = iRound2 / 2;
            }
            int iRound7 = Math.round(f10);
            this.f11551J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f6 = iRound2;
        f10 -= f6;
        int iRound8 = Math.round(f10);
        this.f11551J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    @RequiresNonNull({"cueText"})
    private void g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.f11560i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f11560i);
        int i5 = this.f11544C - this.f11542A;
        int i6 = this.f11545D - this.f11543B;
        this.f11557f.setTextSize(this.f11575x);
        int i7 = (int) ((this.f11575x * 0.125f) + 0.5f);
        int i8 = i7 * 2;
        int i9 = i5 - i8;
        float f5 = this.f11568q;
        float f6 = -3.4028235E38f;
        if (f5 != -3.4028235E38f) {
            i9 = (int) (i9 * f5);
        }
        int i10 = i9;
        String str = "SubtitlePainter";
        if (i10 <= 0) {
            N0.m.h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f11576y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f11576y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f11574w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i11 = 0;
            while (i11 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i11]);
                i11++;
                f6 = f6;
            }
        }
        float f7 = f6;
        if (Color.alpha(this.f11571t) > 0) {
            int i12 = this.f11574w;
            if (i12 == 0 || i12 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f11571t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f11571t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f11561j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f11557f, i10, alignment2, this.f11555d, this.f11556e, true);
        this.f11546E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f11546E.getLineCount();
        int iMax2 = 0;
        int i13 = 0;
        while (i13 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.f11546E.getLineWidth(i13)), iMax2);
            i13++;
            str = str;
        }
        String str2 = str;
        if (this.f11568q == f7 || iMax2 >= i10) {
            i10 = iMax2;
        }
        int i14 = i10 + i8;
        float f8 = this.f11566o;
        if (f8 != f7) {
            int iRound2 = Math.round(i5 * f8);
            int i15 = this.f11542A;
            int i16 = iRound2 + i15;
            int i17 = this.f11567p;
            if (i17 == 1) {
                i16 = ((i16 * 2) - i14) / 2;
            } else if (i17 == 2) {
                i16 -= i14;
            }
            iMax = Math.max(i16, i15);
            iMin = Math.min(i14 + iMax, this.f11544C);
        } else {
            iMax = ((i5 - i14) / 2) + this.f11542A;
            iMin = iMax + i14;
        }
        int i18 = iMin - iMax;
        if (i18 <= 0) {
            N0.m.h(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f9 = this.f11563l;
        if (f9 != f7) {
            if (this.f11564m == 0) {
                iRound = Math.round(i6 * f9) + this.f11543B;
                int i19 = this.f11565n;
                if (i19 == 2) {
                    iRound -= height;
                } else if (i19 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.f11546E.getLineBottom(0) - this.f11546E.getLineTop(0);
                float f10 = this.f11563l;
                if (f10 >= 0.0f) {
                    iRound = Math.round(f10 * lineBottom) + this.f11543B;
                } else {
                    iRound = Math.round((f10 + 1.0f) * lineBottom) + this.f11545D;
                    iRound -= height;
                }
            }
            int i20 = iRound + height;
            int i21 = this.f11545D;
            if (i20 > i21) {
                iRound = i21 - height;
            } else {
                int i22 = this.f11543B;
                if (iRound < i22) {
                    iRound = i22;
                }
            }
        } else {
            iRound = (this.f11545D - height) - ((int) (i6 * this.f11577z));
        }
        this.f11546E = new StaticLayout(spannableStringBuilder, this.f11557f, i18, alignment2, this.f11555d, this.f11556e, true);
        this.f11547F = new StaticLayout(spannableStringBuilder2, this.f11557f, i18, alignment2, this.f11555d, this.f11556e, true);
        this.f11548G = iMax;
        this.f11549H = iRound;
        this.f11550I = i7;
    }

    public void b(M0.a aVar, N1.a aVar2, float f5, float f6, float f7, Canvas canvas, int i5, int i6, int i7, int i8) {
        int i9;
        boolean z4 = aVar.f2792d == null;
        if (!z4) {
            i9 = -16777216;
        } else if (TextUtils.isEmpty(aVar.f2789a)) {
            return;
        } else {
            i9 = aVar.f2800l ? aVar.f2801m : aVar2.f3141c;
        }
        if (a(this.f11560i, aVar.f2789a) && N0.G.c(this.f11561j, aVar.f2790b) && this.f11562k == aVar.f2792d && this.f11563l == aVar.f2793e && this.f11564m == aVar.f2794f && N0.G.c(Integer.valueOf(this.f11565n), Integer.valueOf(aVar.f2795g)) && this.f11566o == aVar.f2796h && N0.G.c(Integer.valueOf(this.f11567p), Integer.valueOf(aVar.f2797i)) && this.f11568q == aVar.f2798j && this.f11569r == aVar.f2799k && this.f11570s == aVar2.f3139a && this.f11571t == aVar2.f3140b && this.f11572u == i9 && this.f11574w == aVar2.f3142d && this.f11573v == aVar2.f3143e && N0.G.c(this.f11557f.getTypeface(), aVar2.f3144f) && this.f11575x == f5 && this.f11576y == f6 && this.f11577z == f7 && this.f11542A == i5 && this.f11543B == i6 && this.f11544C == i7 && this.f11545D == i8) {
            d(canvas, z4);
            return;
        }
        this.f11560i = aVar.f2789a;
        this.f11561j = aVar.f2790b;
        this.f11562k = aVar.f2792d;
        this.f11563l = aVar.f2793e;
        this.f11564m = aVar.f2794f;
        this.f11565n = aVar.f2795g;
        this.f11566o = aVar.f2796h;
        this.f11567p = aVar.f2797i;
        this.f11568q = aVar.f2798j;
        this.f11569r = aVar.f2799k;
        this.f11570s = aVar2.f3139a;
        this.f11571t = aVar2.f3140b;
        this.f11572u = i9;
        this.f11574w = aVar2.f3142d;
        this.f11573v = aVar2.f3143e;
        this.f11557f.setTypeface(aVar2.f3144f);
        this.f11575x = f5;
        this.f11576y = f6;
        this.f11577z = f7;
        this.f11542A = i5;
        this.f11543B = i6;
        this.f11544C = i7;
        this.f11545D = i8;
        if (z4) {
            C0574a.e(this.f11560i);
            g();
        } else {
            C0574a.e(this.f11562k);
            f();
        }
        d(canvas, z4);
    }
}
