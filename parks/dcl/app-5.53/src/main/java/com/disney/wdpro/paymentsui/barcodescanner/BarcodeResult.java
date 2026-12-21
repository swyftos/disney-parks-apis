package com.disney.wdpro.paymentsui.barcodescanner;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class BarcodeResult {
    protected Result mResult;
    private final int mScaleFactor = 2;
    protected DpayBarcodeSourceData sourceData;

    public BarcodeResult(Result result, DpayBarcodeSourceData dpayBarcodeSourceData) {
        this.mResult = result;
        this.sourceData = dpayBarcodeSourceData;
    }

    public Bitmap getBitmap() {
        return this.sourceData.getBitmap(null, 2);
    }

    public byte[] getRawBytes() {
        return this.mResult.getRawBytes();
    }

    public BarcodeFormat getBarcodeFormat() {
        return this.mResult.getBarcodeFormat();
    }

    public Map<ResultMetadataType, Object> getResultMetadata() {
        return this.mResult.getResultMetadata();
    }

    public String toString() {
        return this.mResult.getText();
    }

    public static List<ResultPoint> transformResultPoints(List<ResultPoint> list, DpayBarcodeSourceData dpayBarcodeSourceData) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ResultPoint> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(dpayBarcodeSourceData.translateResultPoint(it.next()));
        }
        return arrayList;
    }
}
