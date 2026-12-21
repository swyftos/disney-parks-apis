package androidx.media3.ui;

import M0.C1466a;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f20894A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f20895B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f20896C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f20897D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private StaticLayout f20898E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private StaticLayout f20899F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20900G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f20901H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f20902I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Rect f20903J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f20904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f20906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f20907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f20908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f20909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f20910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f20911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f20912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f20913j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f20914k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f20915l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20916m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f20917n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f20918o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f20919p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f20920q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f20921r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20922s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f20923t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f20924u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20925v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20926w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f20927x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f20928y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f20929z;

    public C(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f20908e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f20907d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f20904a = fRound;
        this.f20905b = fRound;
        this.f20906c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f20909f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f20910g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f20911h = paint2;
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
        canvas.drawBitmap(this.f20914k, (Rect) null, this.f20903J, this.f20911h);
    }

    private void d(Canvas canvas, boolean z10) {
        if (z10) {
            e(canvas);
            return;
        }
        C1466a.e(this.f20903J);
        C1466a.e(this.f20914k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f20898E;
        StaticLayout staticLayout2 = this.f20899F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f20900G, this.f20901H);
        if (Color.alpha(this.f20924u) > 0) {
            this.f20910g.setColor(this.f20924u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f20902I, 0.0f, staticLayout.getWidth() + this.f20902I, staticLayout.getHeight(), this.f20910g);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.f20926w;
        if (i10 == 1) {
            this.f20909f.setStrokeJoin(Paint.Join.ROUND);
            this.f20909f.setStrokeWidth(this.f20904a);
            this.f20909f.setColor(this.f20925v);
            this.f20909f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f20909f;
            float f10 = this.f20905b;
            float f11 = this.f20906c;
            textPaint.setShadowLayer(f10, f11, f11, this.f20925v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f20925v;
            int i12 = z10 ? this.f20925v : -1;
            float f12 = this.f20905b / 2.0f;
            this.f20909f.setColor(this.f20922s);
            this.f20909f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f20909f.setShadowLayer(this.f20905b, f13, f13, i11);
            staticLayout2.draw(canvas2);
            this.f20909f.setShadowLayer(this.f20905b, f12, f12, i12);
        }
        this.f20909f.setColor(this.f20922s);
        this.f20909f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f20909f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @RequiresNonNull({"cueBitmap"})
    private void f() {
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.f20914k;
        int i11 = this.f20896C;
        int i12 = this.f20894A;
        int i13 = this.f20897D;
        int i14 = this.f20895B;
        float f12 = i11 - i12;
        float f13 = i12 + (this.f20918o * f12);
        float f14 = i13 - i14;
        float f15 = i14 + (this.f20915l * f14);
        int iRound = Math.round(f12 * this.f20920q);
        float f16 = this.f20921r;
        int iRound2 = f16 != -3.4028235E38f ? Math.round(f14 * f16) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i15 = this.f20919p;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.f20917n;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound2 / 2;
                }
                int iRound4 = Math.round(f15);
                this.f20903J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f11 = iRound2;
            f15 -= f11;
            int iRound5 = Math.round(f15);
            this.f20903J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f10 = iRound;
        f13 -= f10;
        int iRound6 = Math.round(f13);
        i10 = this.f20917n;
        if (i10 == 2) {
            if (i10 == 1) {
                f11 = iRound2 / 2;
            }
            int iRound7 = Math.round(f15);
            this.f20903J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f11 = iRound2;
        f15 -= f11;
        int iRound8 = Math.round(f15);
        this.f20903J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    @RequiresNonNull({"cueText"})
    private void g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.f20912i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f20912i);
        int i10 = this.f20896C - this.f20894A;
        int i11 = this.f20897D - this.f20895B;
        this.f20909f.setTextSize(this.f20927x);
        int i12 = (int) ((this.f20927x * 0.125f) + 0.5f);
        int i13 = i12 * 2;
        int i14 = i10 - i13;
        float f10 = this.f20920q;
        float f11 = -3.4028235E38f;
        if (f10 != -3.4028235E38f) {
            i14 = (int) (i14 * f10);
        }
        int i15 = i14;
        String str = "SubtitlePainter";
        if (i15 <= 0) {
            M0.m.h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f20928y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f20928y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f20926w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i16 = 0;
            while (i16 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i16]);
                i16++;
                f11 = f11;
            }
        }
        float f12 = f11;
        if (Color.alpha(this.f20923t) > 0) {
            int i17 = this.f20926w;
            if (i17 == 0 || i17 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f20923t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f20923t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f20913j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f20909f, i15, alignment2, this.f20907d, this.f20908e, true);
        this.f20898E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f20898E.getLineCount();
        int iMax2 = 0;
        int i18 = 0;
        while (i18 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.f20898E.getLineWidth(i18)), iMax2);
            i18++;
            str = str;
        }
        String str2 = str;
        if (this.f20920q == f12 || iMax2 >= i15) {
            i15 = iMax2;
        }
        int i19 = i15 + i13;
        float f13 = this.f20918o;
        if (f13 != f12) {
            int iRound2 = Math.round(i10 * f13);
            int i20 = this.f20894A;
            int i21 = iRound2 + i20;
            int i22 = this.f20919p;
            if (i22 == 1) {
                i21 = ((i21 * 2) - i19) / 2;
            } else if (i22 == 2) {
                i21 -= i19;
            }
            iMax = Math.max(i21, i20);
            iMin = Math.min(i19 + iMax, this.f20896C);
        } else {
            iMax = ((i10 - i19) / 2) + this.f20894A;
            iMin = iMax + i19;
        }
        int i23 = iMin - iMax;
        if (i23 <= 0) {
            M0.m.h(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f14 = this.f20915l;
        if (f14 != f12) {
            if (this.f20916m == 0) {
                iRound = Math.round(i11 * f14) + this.f20895B;
                int i24 = this.f20917n;
                if (i24 == 2) {
                    iRound -= height;
                } else if (i24 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.f20898E.getLineBottom(0) - this.f20898E.getLineTop(0);
                float f15 = this.f20915l;
                if (f15 >= 0.0f) {
                    iRound = Math.round(f15 * lineBottom) + this.f20895B;
                } else {
                    iRound = Math.round((f15 + 1.0f) * lineBottom) + this.f20897D;
                    iRound -= height;
                }
            }
            int i25 = iRound + height;
            int i26 = this.f20897D;
            if (i25 > i26) {
                iRound = i26 - height;
            } else {
                int i27 = this.f20895B;
                if (iRound < i27) {
                    iRound = i27;
                }
            }
        } else {
            iRound = (this.f20897D - height) - ((int) (i11 * this.f20929z));
        }
        this.f20898E = new StaticLayout(spannableStringBuilder, this.f20909f, i23, alignment2, this.f20907d, this.f20908e, true);
        this.f20899F = new StaticLayout(spannableStringBuilder2, this.f20909f, i23, alignment2, this.f20907d, this.f20908e, true);
        this.f20900G = iMax;
        this.f20901H = iRound;
        this.f20902I = i12;
    }

    public void b(L0.a aVar, M1.a aVar2, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = aVar.f5115d == null;
        if (!z10) {
            i14 = -16777216;
        } else if (TextUtils.isEmpty(aVar.f5112a)) {
            return;
        } else {
            i14 = aVar.f5123l ? aVar.f5124m : aVar2.f7488c;
        }
        if (a(this.f20912i, aVar.f5112a) && M0.G.c(this.f20913j, aVar.f5113b) && this.f20914k == aVar.f5115d && this.f20915l == aVar.f5116e && this.f20916m == aVar.f5117f && M0.G.c(Integer.valueOf(this.f20917n), Integer.valueOf(aVar.f5118g)) && this.f20918o == aVar.f5119h && M0.G.c(Integer.valueOf(this.f20919p), Integer.valueOf(aVar.f5120i)) && this.f20920q == aVar.f5121j && this.f20921r == aVar.f5122k && this.f20922s == aVar2.f7486a && this.f20923t == aVar2.f7487b && this.f20924u == i14 && this.f20926w == aVar2.f7489d && this.f20925v == aVar2.f7490e && M0.G.c(this.f20909f.getTypeface(), aVar2.f7491f) && this.f20927x == f10 && this.f20928y == f11 && this.f20929z == f12 && this.f20894A == i10 && this.f20895B == i11 && this.f20896C == i12 && this.f20897D == i13) {
            d(canvas, z10);
            return;
        }
        this.f20912i = aVar.f5112a;
        this.f20913j = aVar.f5113b;
        this.f20914k = aVar.f5115d;
        this.f20915l = aVar.f5116e;
        this.f20916m = aVar.f5117f;
        this.f20917n = aVar.f5118g;
        this.f20918o = aVar.f5119h;
        this.f20919p = aVar.f5120i;
        this.f20920q = aVar.f5121j;
        this.f20921r = aVar.f5122k;
        this.f20922s = aVar2.f7486a;
        this.f20923t = aVar2.f7487b;
        this.f20924u = i14;
        this.f20926w = aVar2.f7489d;
        this.f20925v = aVar2.f7490e;
        this.f20909f.setTypeface(aVar2.f7491f);
        this.f20927x = f10;
        this.f20928y = f11;
        this.f20929z = f12;
        this.f20894A = i10;
        this.f20895B = i11;
        this.f20896C = i12;
        this.f20897D = i13;
        if (z10) {
            C1466a.e(this.f20912i);
            g();
        } else {
            C1466a.e(this.f20914k);
            f();
        }
        d(canvas, z10);
    }
}
