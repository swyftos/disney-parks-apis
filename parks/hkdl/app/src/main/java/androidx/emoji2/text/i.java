package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f7978b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f7977a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f7979c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f7980d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7981e = 1.0f;

    i(o oVar) {
        t4.j.k(oVar, "rasterizer cannot be null");
        this.f7978b = oVar;
    }

    public final o a() {
        return this.f7978b;
    }

    final int b() {
        return this.f7979c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f7977a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f7977a;
        this.f7981e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f7978b.e();
        this.f7980d = (short) (this.f7978b.e() * this.f7981e);
        short sI = (short) (this.f7978b.i() * this.f7981e);
        this.f7979c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f7977a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
