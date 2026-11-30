package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class p extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Paint f8011g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextPaint f8012f;

    public p(o oVar) {
        super(oVar);
    }

    private TextPaint c(CharSequence charSequence, int i6, int i7, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i6, i7, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f8012f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f8012f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    if (!(characterStyle instanceof MetricAffectingSpan)) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    private static Paint e() {
        if (f8011g == null) {
            TextPaint textPaint = new TextPaint();
            f8011g = textPaint;
            textPaint.setColor(e.c().e());
            f8011g.setStyle(Paint.Style.FILL);
        }
        return f8011g;
    }

    void d(Canvas canvas, TextPaint textPaint, float f6, float f7, float f8, float f9) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f6, f8, f7, f9, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i6, int i7, float f6, int i8, int i9, int i10, Paint paint) {
        TextPaint textPaintC = c(charSequence, i6, i7, paint);
        if (textPaintC != null && textPaintC.bgColor != 0) {
            d(canvas, textPaintC, f6, f6 + b(), i8, i10);
        }
        Paint paint2 = textPaintC;
        if (e.c().l()) {
            canvas.drawRect(f6, i8, f6 + b(), i10, e());
        }
        o oVarA = a();
        float f7 = i9;
        if (paint2 == null) {
            paint2 = paint;
        }
        oVarA.a(canvas, f6, f7, paint2);
    }
}
