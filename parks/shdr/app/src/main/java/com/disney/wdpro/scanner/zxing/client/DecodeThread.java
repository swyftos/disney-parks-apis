package com.disney.wdpro.scanner.zxing.client;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.managers.DecodeFormatManager;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class DecodeThread extends Thread {
    public static final String BARCODE_BITMAP = "barcode_bitmap";
    public static final String BARCODE_SCALED_FACTOR = "barcode_scaled_factor";
    private final Controller captureFragment;
    private Handler handler;
    private final CountDownLatch handlerInitLatch = new CountDownLatch(1);
    private final Map<DecodeHintType, Object> hints;

    DecodeThread(Controller controller, Map<DecodeHintType, ?> map) {
        this.captureFragment = controller;
        Bundle arguments = controller.getArguments();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        this.hints = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(BarcodeFormat.class);
        if (arguments.getBoolean("preferences_decode_1D_product", false)) {
            enumSetNoneOf.addAll(DecodeFormatManager.PRODUCT_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_1D_industrial", false)) {
            enumSetNoneOf.addAll(DecodeFormatManager.INDUSTRIAL_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_QR", false)) {
            enumSetNoneOf.addAll(DecodeFormatManager.QR_CODE_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_Data_Matrix", false)) {
            enumSetNoneOf.addAll(DecodeFormatManager.DATA_MATRIX_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_Aztec", false)) {
            enumSetNoneOf.addAll(DecodeFormatManager.AZTEC_FORMATS);
        }
        if (arguments.getBoolean("preferences_decode_PDF417", true)) {
            enumSetNoneOf.addAll(DecodeFormatManager.PDF417_FORMATS);
        }
        enumMap.put(DecodeHintType.POSSIBLE_FORMATS, enumSetNoneOf);
        String string = arguments.getString("characterSet");
        if (string != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, string);
        }
        Objects.toString(enumMap);
    }

    Handler getHandler() {
        try {
            this.handlerInitLatch.await();
        } catch (InterruptedException unused) {
        }
        return this.handler;
    }

    Handler getHandlerForQuiting() {
        return this.handler;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.handler = new DecodeHandler(this.captureFragment, this.hints);
        this.handlerInitLatch.countDown();
        Looper.loop();
    }
}
