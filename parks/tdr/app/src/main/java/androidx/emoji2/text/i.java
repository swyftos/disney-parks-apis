package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f9090b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f9089a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f9091c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f9092d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f9093e = 1.0f;

    i(g gVar) {
        p062m0.h.h(gVar, "metadata cannot be null");
        this.f9090b = gVar;
    }

    public final g a() {
        return this.f9090b;
    }

    final int b() {
        return this.f9091c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f9089a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f9089a;
        this.f9093e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f9090b.e();
        this.f9092d = (short) (this.f9090b.e() * this.f9093e);
        short sI = (short) (this.f9090b.i() * this.f9093e);
        this.f9091c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f9089a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
