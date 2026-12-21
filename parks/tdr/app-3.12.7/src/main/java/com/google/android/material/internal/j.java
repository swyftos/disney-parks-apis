package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f31239n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f31240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f31241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31242c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31244e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f31251l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31243d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f31245f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31246g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f31247h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f31248i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f31249j = f31239n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f31250k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f31252m = null;

    /* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
    static class a extends Exception {
    }

    private j(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f31240a = charSequence;
        this.f31241b = textPaint;
        this.f31242c = i10;
        this.f31244e = charSequence.length();
    }

    public static j b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new j(charSequence, textPaint, i10);
    }

    public StaticLayout a() throws a {
        if (this.f31240a == null) {
            this.f31240a = "";
        }
        int iMax = Math.max(0, this.f31242c);
        CharSequence charSequenceEllipsize = this.f31240a;
        if (this.f31246g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f31241b, iMax, this.f31252m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f31244e);
        this.f31244e = iMin;
        if (this.f31251l && this.f31246g == 1) {
            this.f31245f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f31243d, iMin, this.f31241b, iMax);
        builderObtain.setAlignment(this.f31245f);
        builderObtain.setIncludePad(this.f31250k);
        builderObtain.setTextDirection(this.f31251l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f31252m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f31246g);
        float f10 = this.f31247h;
        if (f10 != 0.0f || this.f31248i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f31248i);
        }
        if (this.f31246g > 1) {
            builderObtain.setHyphenationFrequency(this.f31249j);
        }
        return builderObtain.build();
    }

    public j c(Layout.Alignment alignment) {
        this.f31245f = alignment;
        return this;
    }

    public j d(TextUtils.TruncateAt truncateAt) {
        this.f31252m = truncateAt;
        return this;
    }

    public j e(int i10) {
        this.f31249j = i10;
        return this;
    }

    public j f(boolean z10) {
        this.f31250k = z10;
        return this;
    }

    public j g(boolean z10) {
        this.f31251l = z10;
        return this;
    }

    public j h(float f10, float f11) {
        this.f31247h = f10;
        this.f31248i = f11;
        return this;
    }

    public j i(int i10) {
        this.f31246g = i10;
        return this;
    }
}
