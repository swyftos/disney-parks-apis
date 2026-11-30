package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f7757b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f7756a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f7758c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f7759d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7760e = 1.0f;

    i(o oVar) {
        x4.j.k(oVar, "rasterizer cannot be null");
        this.f7757b = oVar;
    }

    public final o a() {
        return this.f7757b;
    }

    final int b() {
        return this.f7758c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f7756a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f7756a;
        this.f7760e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f7757b.e();
        this.f7759d = (short) (this.f7757b.e() * this.f7760e);
        short sI = (short) (this.f7757b.i() * this.f7760e);
        this.f7758c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f7756a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
