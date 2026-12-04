package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* JADX INFO: compiled from: TypefaceEmojiSpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Paint f9119f;

    public o(g gVar) {
        super(gVar);
    }

    private static Paint c() {
        if (f9119f == null) {
            TextPaint textPaint = new TextPaint();
            f9119f = textPaint;
            textPaint.setColor(e.b().c());
            f9119f.setStyle(Paint.Style.FILL);
        }
        return f9119f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i5, int i6, float f5, int i7, int i8, int i9, Paint paint) {
        Canvas canvas2;
        float f6;
        if (e.b().i()) {
            canvas2 = canvas;
            f6 = f5;
            canvas2.drawRect(f6, i7, f5 + b(), i9, c());
        } else {
            canvas2 = canvas;
            f6 = f5;
        }
        a().a(canvas2, f6, i8, paint);
    }
}
