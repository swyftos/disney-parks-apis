package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f18442b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f18441a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f18443c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f18444d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f18445e = 1.0f;

    i(g gVar) {
        p146l0.h.h(gVar, "metadata cannot be null");
        this.f18442b = gVar;
    }

    public final g a() {
        return this.f18442b;
    }

    final int b() {
        return this.f18443c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f18441a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f18441a;
        this.f18445e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f18442b.e();
        this.f18444d = (short) (this.f18442b.e() * this.f18445e);
        short sI = (short) (this.f18442b.i() * this.f18445e);
        this.f18443c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f18441a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
