package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* JADX INFO: compiled from: TypefaceEmojiSpan.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Paint f18471f;

    public o(g gVar) {
        super(gVar);
    }

    private static Paint c() {
        if (f18471f == null) {
            TextPaint textPaint = new TextPaint();
            f18471f = textPaint;
            textPaint.setColor(e.b().c());
            f18471f.setStyle(Paint.Style.FILL);
        }
        return f18471f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        Canvas canvas2;
        float f11;
        if (e.b().i()) {
            canvas2 = canvas;
            f11 = f10;
            canvas2.drawRect(f11, i12, f10 + b(), i14, c());
        } else {
            canvas2 = canvas;
            f11 = f10;
        }
        a().a(canvas2, f11, i13, paint);
    }
}
