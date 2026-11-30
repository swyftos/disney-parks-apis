package com.microblink.blinkcard.view.ocrResult;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.results.ocr.CharWithVariants;
import com.microblink.blinkcard.results.ocr.OcrBlock;
import com.microblink.blinkcard.results.ocr.OcrChar;
import com.microblink.blinkcard.results.ocr.OcrLine;
import ig0.d;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import xg0.t2;
import zg0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class OcrResultCharsView extends View {
    private final ConcurrentHashMap a;
    private int b;
    private int c;
    private final Paint d;
    private final ArgbEvaluator e;
    private final int f;
    private final int g;
    private final int h;
    private int i;

    public OcrResultCharsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.a = new ConcurrentHashMap();
        this.b = -1;
        this.c = -1;
        this.d = null;
        this.e = new ArgbEvaluator();
        this.f = -65536;
        this.g = -16711936;
        this.h = -256;
        this.i = 1;
        setBackgroundColor(0);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setShadowLayer(10.0f, 2.0f, 2.0f, -16777216);
        Resources resources = context.getResources();
        this.f = resources.getColor(d.c);
        this.h = resources.getColor(d.b);
        this.g = resources.getColor(d.a);
        this.i = i;
        setLayerType(1, paint);
    }

    public void a(qg0.a aVar) {
        this.a.put(aVar.c(), aVar);
        postInvalidate();
    }

    public void b() {
        this.a.clear();
        postInvalidate();
    }

    public View getView() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int i = 0;
        if (e.d().ordinal() >= e.a.LOG_DEBUG.ordinal()) {
            t2.a.push(Long.valueOf(System.currentTimeMillis()));
            e.l(this, "OCR result drawing started", new Object[0]);
        }
        if (this.b == -1) {
            this.b = getWidth();
        }
        if (this.c == -1) {
            this.c = getHeight();
        }
        canvas.save();
        int i2 = this.i;
        if (i2 == 1) {
            canvas.rotate(90.0f, this.b / 2.0f, this.c / 2.0f);
        } else if (i2 == 8) {
            canvas.rotate(180.0f, this.b / 2.0f, this.c / 2.0f);
        } else if (i2 == 9) {
            canvas.rotate(270.0f, this.b / 2.0f, this.c / 2.0f);
        }
        int i3 = this.i;
        if (i3 == 1 || i3 == 9) {
            float f = this.c;
            float f2 = this.b;
            canvas.scale(f / f2, f2 / f, f2 / 2.0f, f / 2.0f);
        }
        canvas.scale(this.b, this.c);
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e.a(this, "Drawing OCR result for name {}", entry.getKey());
            qg0.a aVar = (qg0.a) entry.getValue();
            e.g(this, "Drawing OCR result to canvas. Hardware accelerated: {}", Boolean.valueOf(canvas.isHardwareAccelerated()));
            canvas.save();
            canvas.concat(aVar.a());
            OcrBlock[] ocrBlockArrC = aVar.b().c();
            if (ocrBlockArrC != null) {
                int length = ocrBlockArrC.length;
                int i4 = i;
                while (i4 < length) {
                    OcrLine[] ocrLineArrB = ocrBlockArrC[i4].b();
                    if (ocrLineArrB != null) {
                        int length2 = ocrLineArrB.length;
                        int i5 = i;
                        while (i5 < length2) {
                            CharWithVariants[] charWithVariantsArrB = ocrLineArrB[i5].b();
                            if (charWithVariantsArrB != null) {
                                int length3 = charWithVariantsArrB.length;
                                int i6 = i;
                                while (i6 < length3) {
                                    CharWithVariants charWithVariants = charWithVariantsArrB[i6];
                                    if (charWithVariants != null) {
                                        OcrChar ocrCharB = charWithVariants.b();
                                        if (Character.isWhitespace(ocrCharB.e())) {
                                            ocrBlockArrC = ocrBlockArrC;
                                            length = length;
                                        } else {
                                            Rectangle rectangleC = ocrCharB.c();
                                            this.d.setTextSize(rectangleC.c());
                                            Paint paint = this.d;
                                            int iD = ocrCharB.d();
                                            paint.setColor(iD <= 80 ? ((Integer) this.e.evaluate(iD / 80.0f, Integer.valueOf(this.f), Integer.valueOf(this.h))).intValue() : ((Integer) this.e.evaluate((iD - 80) / 20.0f, Integer.valueOf(this.h), Integer.valueOf(this.g))).intValue());
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(ocrCharB.e());
                                            canvas.drawText(sb.toString(), rectangleC.e(), rectangleC.c() + rectangleC.g(), this.d);
                                        }
                                    } else {
                                        ocrBlockArrC = ocrBlockArrC;
                                        length = length;
                                    }
                                    i6++;
                                    it = it;
                                    ocrBlockArrC = ocrBlockArrC;
                                    length = length;
                                }
                            }
                            i5++;
                            it = it;
                            ocrBlockArrC = ocrBlockArrC;
                            length = length;
                            i = 0;
                        }
                    }
                    i4++;
                    it = it;
                    ocrBlockArrC = ocrBlockArrC;
                    length = length;
                    i = 0;
                }
            }
            canvas.restore();
            it = it;
            i = 0;
        }
        canvas.restore();
        if (e.d().ordinal() >= e.a.LOG_DEBUG.ordinal()) {
            Stack stack = t2.a;
            e.l(this, "OCR result drawing took {} ms", Long.valueOf(!stack.isEmpty() ? System.currentTimeMillis() - ((Long) stack.pop()).longValue() : -1L));
        }
    }

    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.b = getWidth();
        this.c = getHeight();
        e.k(this, "OCR view layouting to size: {}x{}", Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public void setHostActivityOrientation(int i) {
        this.i = i;
    }

    public void setOcrResult(qg0.a aVar) {
        this.a.clear();
        a(aVar);
    }
}
