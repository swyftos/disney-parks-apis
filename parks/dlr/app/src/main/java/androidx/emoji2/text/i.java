package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f7940b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f7939a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f7941c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f7942d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7943e = 1.0f;

    i(o oVar) {
        x4.j.k(oVar, "rasterizer cannot be null");
        this.f7940b = oVar;
    }

    public final o a() {
        return this.f7940b;
    }

    final int b() {
        return this.f7941c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f7939a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f7939a;
        this.f7943e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f7940b.e();
        this.f7942d = (short) (this.f7940b.e() * this.f7943e);
        short sI = (short) (this.f7940b.i() * this.f7943e);
        this.f7941c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f7939a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
