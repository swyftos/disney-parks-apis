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
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.metadata.ocr.DisplayableOcrResult;
import com.microblink.blinkcard.results.ocr.CharWithVariants;
import com.microblink.blinkcard.results.ocr.OcrBlock;
import com.microblink.blinkcard.results.ocr.OcrChar;
import com.microblink.blinkcard.results.ocr.OcrLine;
import com.microblink.blinkcard.secured.lIIIllllIl;
import com.microblink.blinkcard.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OcrResultCharsView extends View implements IOcrResultView {
    private final int IIlIIIllIl;
    private int IlIllIlIIl;
    private final ArgbEvaluator IllIIIIllI;
    private int IllIIIllII;
    private int lIIIIIllll;
    private final int lIlIIIIlIl;
    private final Paint llIIIlllll;
    private final int llIIlIIlll;
    private final ConcurrentHashMap llIIlIlIIl;

    public OcrResultCharsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.llIIlIlIIl = new ConcurrentHashMap();
        this.IlIllIlIIl = -1;
        this.IllIIIllII = -1;
        this.llIIIlllll = null;
        this.IllIIIIllI = new ArgbEvaluator();
        this.lIlIIIIlIl = -65536;
        this.llIIlIIlll = -16711936;
        this.IIlIIIllIl = -256;
        this.lIIIIIllll = 1;
        setBackgroundColor(0);
        Paint paint = new Paint(1);
        this.llIIIlllll = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setShadowLayer(10.0f, 2.0f, 2.0f, -16777216);
        Resources resources = context.getResources();
        this.lIlIIIIlIl = resources.getColor(R.color.mb_min_quality_ocr_color);
        this.IIlIIIllIl = resources.getColor(R.color.mb_med_quality_ocr_color);
        this.llIIlIIlll = resources.getColor(R.color.mb_max_quality_ocr_color);
        this.lIIIIIllll = i;
        setLayerType(1, paint);
    }

    @Override // com.microblink.blinkcard.view.ocrResult.IOcrResultView
    public void addOcrResult(DisplayableOcrResult displayableOcrResult) {
        this.llIIlIlIIl.put(displayableOcrResult.getResultName(), displayableOcrResult);
        postInvalidate();
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public void clearDisplayedContent() {
        this.llIIlIlIIl.clear();
        postInvalidate();
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public View getView() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int i = 0;
        if (Log.getCurrentLogLevel().ordinal() >= Log.LogLevel.LOG_DEBUG.ordinal()) {
            lIIIllllIl.llIIlIlIIl.push(Long.valueOf(System.currentTimeMillis()));
            Log.w(this, "OCR result drawing started", new Object[0]);
        }
        if (this.IlIllIlIIl == -1) {
            this.IlIllIlIIl = getWidth();
        }
        if (this.IllIIIllII == -1) {
            this.IllIIIllII = getHeight();
        }
        canvas.save();
        int i2 = this.lIIIIIllll;
        if (i2 == 1) {
            canvas.rotate(90.0f, this.IlIllIlIIl / 2.0f, this.IllIIIllII / 2.0f);
        } else if (i2 == 8) {
            canvas.rotate(180.0f, this.IlIllIlIIl / 2.0f, this.IllIIIllII / 2.0f);
        } else if (i2 == 9) {
            canvas.rotate(270.0f, this.IlIllIlIIl / 2.0f, this.IllIIIllII / 2.0f);
        }
        int i3 = this.lIIIIIllll;
        if (i3 == 1 || i3 == 9) {
            float f = this.IllIIIllII;
            float f2 = this.IlIllIlIIl;
            canvas.scale(f / f2, f2 / f, f2 / 2.0f, f / 2.0f);
        }
        canvas.scale(this.IlIllIlIIl, this.IllIIIllII);
        Iterator it = this.llIIlIlIIl.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Log.d(this, "Drawing OCR result for name {}", entry.getKey());
            DisplayableOcrResult displayableOcrResult = (DisplayableOcrResult) entry.getValue();
            Log.i(this, "Drawing OCR result to canvas. Hardware accelerated: {}", Boolean.valueOf(canvas.isHardwareAccelerated()));
            canvas.save();
            canvas.concat(displayableOcrResult.getTransformMatrix());
            OcrBlock[] blocks = displayableOcrResult.getOcrResult().getBlocks();
            if (blocks != null) {
                int length = blocks.length;
                int i4 = i;
                while (i4 < length) {
                    OcrLine[] lines = blocks[i4].getLines();
                    if (lines != null) {
                        int length2 = lines.length;
                        int i5 = i;
                        while (i5 < length2) {
                            CharWithVariants[] chars = lines[i5].getChars();
                            if (chars != null) {
                                int length3 = chars.length;
                                int i6 = i;
                                while (i6 < length3) {
                                    CharWithVariants charWithVariants = chars[i6];
                                    if (charWithVariants != null) {
                                        OcrChar ocrChar = charWithVariants.getChar();
                                        if (Character.isWhitespace(ocrChar.getValue())) {
                                            blocks = blocks;
                                            length = length;
                                        } else {
                                            Rectangle position = ocrChar.getPosition();
                                            this.llIIIlllll.setTextSize(position.getHeight());
                                            Paint paint = this.llIIIlllll;
                                            int quality = ocrChar.getQuality();
                                            paint.setColor(quality <= 80 ? ((Integer) this.IllIIIIllI.evaluate(quality / 80.0f, Integer.valueOf(this.lIlIIIIlIl), Integer.valueOf(this.IIlIIIllIl))).intValue() : ((Integer) this.IllIIIIllI.evaluate((quality - 80) / 20.0f, Integer.valueOf(this.IIlIIIllIl), Integer.valueOf(this.llIIlIIlll))).intValue());
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(ocrChar.getValue());
                                            canvas.drawText(sb.toString(), position.getX(), position.getHeight() + position.getY(), this.llIIIlllll);
                                        }
                                    } else {
                                        blocks = blocks;
                                        length = length;
                                    }
                                    i6++;
                                    it = it;
                                    blocks = blocks;
                                    length = length;
                                }
                            }
                            i5++;
                            it = it;
                            blocks = blocks;
                            length = length;
                            i = 0;
                        }
                    }
                    i4++;
                    it = it;
                    blocks = blocks;
                    length = length;
                    i = 0;
                }
            }
            canvas.restore();
            it = it;
            i = 0;
        }
        canvas.restore();
        if (Log.getCurrentLogLevel().ordinal() >= Log.LogLevel.LOG_DEBUG.ordinal()) {
            Stack stack = lIIIllllIl.llIIlIlIIl;
            Log.w(this, "OCR result drawing took {} ms", Long.valueOf(!stack.isEmpty() ? System.currentTimeMillis() - ((Long) stack.pop()).longValue() : -1L));
        }
    }

    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.IlIllIlIIl = getWidth();
        this.IllIIIllII = getHeight();
        Log.v(this, "OCR view layouting to size: {}x{}", Integer.valueOf(this.IlIllIlIIl), Integer.valueOf(this.IllIIIllII));
    }

    @Override // com.microblink.blinkcard.view.viewfinder.IDetectionView
    public void setHostActivityOrientation(int i) {
        this.lIIIIIllll = i;
    }

    @Override // com.microblink.blinkcard.view.ocrResult.IOcrResultView
    public void setOcrResult(DisplayableOcrResult displayableOcrResult) {
        this.llIIlIlIIl.clear();
        addOcrResult(displayableOcrResult);
    }
}
