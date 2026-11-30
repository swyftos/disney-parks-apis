package com.disney.wdpro.paymentsui.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.google.zxing.r;
import com.google.zxing.s;
import com.google.zxing.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class BarcodeResult {
    private static final float PREVIEW_DOT_WIDTH = 10.0f;
    private static final float PREVIEW_LINE_WIDTH = 4.0f;
    protected r mResult;
    private final int mScaleFactor = 2;
    protected DpayBarcodeSourceData sourceData;

    public BarcodeResult(r rVar, DpayBarcodeSourceData dpayBarcodeSourceData) {
        this.mResult = rVar;
        this.sourceData = dpayBarcodeSourceData;
    }

    private static void drawLine(Canvas canvas, Paint paint, t tVar, t tVar2, int i) {
        if (tVar == null || tVar2 == null) {
            return;
        }
        float f = i;
        canvas.drawLine(tVar.c() / f, tVar.d() / f, tVar2.c() / f, tVar2.d() / f, paint);
    }

    public static List<t> transformResultPoints(List<t> list, DpayBarcodeSourceData dpayBarcodeSourceData) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<t> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(dpayBarcodeSourceData.translateResultPoint(it.next()));
        }
        return arrayList;
    }

    public com.google.zxing.a getBarcodeFormat() {
        return this.mResult.b();
    }

    public Bitmap getBitmap() {
        return this.sourceData.getBitmap(null, 2);
    }

    public int getBitmapScaleFactor() {
        return 2;
    }

    public Bitmap getBitmapWithResultPoints(int i) {
        Bitmap bitmap = getBitmap();
        List<t> transformedResultPoints = getTransformedResultPoints();
        if (transformedResultPoints.isEmpty() || bitmap == null) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, ActionSheetAnimator.FINAL_POSITION_ZERO, ActionSheetAnimator.FINAL_POSITION_ZERO, (Paint) null);
        Paint paint = new Paint();
        paint.setColor(i);
        if (transformedResultPoints.size() == 2) {
            paint.setStrokeWidth(PREVIEW_LINE_WIDTH);
            drawLine(canvas, paint, transformedResultPoints.get(0), transformedResultPoints.get(1), 2);
            return bitmapCreateBitmap;
        }
        if (transformedResultPoints.size() == 4 && (this.mResult.b() == com.google.zxing.a.UPC_A || this.mResult.b() == com.google.zxing.a.EAN_13)) {
            drawLine(canvas, paint, transformedResultPoints.get(0), transformedResultPoints.get(1), 2);
            drawLine(canvas, paint, transformedResultPoints.get(2), transformedResultPoints.get(3), 2);
            return bitmapCreateBitmap;
        }
        paint.setStrokeWidth(PREVIEW_DOT_WIDTH);
        for (t tVar : transformedResultPoints) {
            if (tVar != null) {
                canvas.drawPoint(tVar.c() / 2.0f, tVar.d() / 2.0f, paint);
            }
        }
        return bitmapCreateBitmap;
    }

    public byte[] getRawBytes() {
        return this.mResult.c();
    }

    public r getResult() {
        return this.mResult;
    }

    public Map<s, Object> getResultMetadata() {
        return this.mResult.d();
    }

    public t[] getResultPoints() {
        return this.mResult.e();
    }

    public String getText() {
        return this.mResult.f();
    }

    public long getTimestamp() {
        return this.mResult.g();
    }

    public List<t> getTransformedResultPoints() {
        return this.mResult.e() == null ? Collections.EMPTY_LIST : transformResultPoints(Arrays.asList(this.mResult.e()), this.sourceData);
    }

    public String toString() {
        return this.mResult.f();
    }
}
