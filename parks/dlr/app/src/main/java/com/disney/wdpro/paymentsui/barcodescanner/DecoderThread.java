package com.disney.wdpro.paymentsui.barcodescanner;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.disney.wdpro.paymentsui.barcodescanner.camera.CameraInstance;
import com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewCallback;
import com.google.zxing.j;
import com.google.zxing.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class DecoderThread {
    private static final String TAG = "DecoderThread";
    private CameraInstance cameraInstance;
    private Rect cropRect;
    private Decoder decoder;
    private Handler handler;
    private Handler resultHandler;
    private HandlerThread thread;
    private boolean running = false;
    private final Object LOCK = new Object();
    private final Handler.Callback callback = new Handler.Callback() { // from class: com.disney.wdpro.paymentsui.barcodescanner.DecoderThread.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == com.disney.wdpro.f.zxing_decode) {
                DecoderThread.this.decode((DpayBarcodeSourceData) message.obj);
                return true;
            }
            if (i != com.disney.wdpro.f.zxing_preview_failed) {
                return true;
            }
            DecoderThread.this.requestNextPreview();
            return true;
        }
    };
    private final PreviewCallback previewCallback = new PreviewCallback() { // from class: com.disney.wdpro.paymentsui.barcodescanner.DecoderThread.2
        @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewCallback
        public void onPreview(DpayBarcodeSourceData dpayBarcodeSourceData) {
            synchronized (DecoderThread.this.LOCK) {
                try {
                    if (DecoderThread.this.running) {
                        DecoderThread.this.handler.obtainMessage(com.disney.wdpro.f.zxing_decode, dpayBarcodeSourceData).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.camera.PreviewCallback
        public void onPreviewError(Exception exc) {
            synchronized (DecoderThread.this.LOCK) {
                try {
                    if (DecoderThread.this.running) {
                        DecoderThread.this.handler.obtainMessage(com.disney.wdpro.f.zxing_preview_failed).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public DecoderThread(CameraInstance cameraInstance, Decoder decoder, Handler handler) {
        DpayBarcodeUtil.validateMainThread();
        this.cameraInstance = cameraInstance;
        this.decoder = decoder;
        this.resultHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decode(DpayBarcodeSourceData dpayBarcodeSourceData) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        dpayBarcodeSourceData.setCropRect(this.cropRect);
        j jVarCreateSource = createSource(dpayBarcodeSourceData);
        r rVarDecode = jVarCreateSource != null ? this.decoder.decode(jVarCreateSource) : null;
        if (rVarDecode != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LogInstrumentation.d(TAG, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.resultHandler != null) {
                Message messageObtain = Message.obtain(this.resultHandler, com.disney.wdpro.f.zxing_decode_succeeded, new BarcodeResult(rVarDecode, dpayBarcodeSourceData));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.resultHandler;
            if (handler != null) {
                Message.obtain(handler, com.disney.wdpro.f.zxing_decode_failed).sendToTarget();
            }
        }
        if (this.resultHandler != null) {
            Message.obtain(this.resultHandler, com.disney.wdpro.f.zxing_possible_result_points, BarcodeResult.transformResultPoints(this.decoder.getPossibleResultPoints(), dpayBarcodeSourceData)).sendToTarget();
        }
        requestNextPreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestNextPreview() {
        this.cameraInstance.requestPreview(this.previewCallback);
    }

    protected j createSource(DpayBarcodeSourceData dpayBarcodeSourceData) {
        if (this.cropRect == null) {
            return null;
        }
        return dpayBarcodeSourceData.createSource();
    }

    public Rect getCropRect() {
        return this.cropRect;
    }

    public Decoder getDecoder() {
        return this.decoder;
    }

    public void setCropRect(Rect rect) {
        this.cropRect = rect;
    }

    public void setDecoder(Decoder decoder) {
        this.decoder = decoder;
    }

    public void start() {
        DpayBarcodeUtil.validateMainThread();
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.thread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(this.thread.getLooper(), this.callback);
        this.running = true;
        requestNextPreview();
    }

    public void stop() {
        DpayBarcodeUtil.validateMainThread();
        synchronized (this.LOCK) {
            this.running = false;
            this.handler.removeCallbacksAndMessages(null);
            this.thread.quit();
        }
    }
}
