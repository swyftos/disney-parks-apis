package com.disney.wdpro.scanner.zxing.client;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.google.zxing.e;
import com.google.zxing.k;
import com.google.zxing.n;
import com.google.zxing.q;
import com.google.zxing.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import ne0.c;
import qe0.m;

/* JADX INFO: loaded from: classes27.dex */
@Instrumented
final class DecodeHandler extends Handler {
    private static final String TAG = "DecodeHandler";
    private final Controller captureFragment;
    private int frameIndex;
    private final k multiFormatReader;
    private boolean running = true;
    private final int FRAME_PROCESSING_RATE = 2;

    DecodeHandler(Controller controller, Map<e, Object> map) {
        k kVar = new k();
        this.multiFormatReader = kVar;
        kVar.e(map);
        this.captureFragment = controller;
    }

    private static void bundleThumbnail(n nVar, Bundle bundle) {
        int[] iArrC = nVar.c();
        int iB = nVar.b();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrC, 0, iB, iB, nVar.a(), Bitmap.Config.ARGB_8888);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat(DecodeThread.BARCODE_SCALED_FACTOR, iB / nVar.getWidth());
    }

    private void decode(byte[] bArr, int i, int i2) {
        r rVarD;
        Handler handler = this.captureFragment.getHandler();
        if (this.frameIndex != 2) {
            if (handler != null) {
                Message.obtain(handler, c.decode_failed).sendToTarget();
            }
            this.frameIndex++;
            return;
        }
        this.frameIndex = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            n nVarBuildLuminanceSource = this.captureFragment.getCameraManager().buildLuminanceSource(bArr, i, i2);
            if (nVarBuildLuminanceSource != null) {
                try {
                    rVarD = this.multiFormatReader.d(new com.google.zxing.c(new m(nVarBuildLuminanceSource)));
                    this.multiFormatReader.reset();
                } catch (q unused) {
                    this.multiFormatReader.reset();
                    rVarD = null;
                } catch (Throwable th) {
                    this.multiFormatReader.reset();
                    throw th;
                }
            } else {
                rVarD = null;
            }
            if (rVarD == null) {
                if (handler != null) {
                    Message.obtain(handler, c.decode_failed).sendToTarget();
                    return;
                }
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LogInstrumentation.d(TAG, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (handler != null) {
                Message messageObtain = Message.obtain(handler, c.decode_succeeded, rVarD);
                Bundle bundle = new Bundle();
                bundleThumbnail(nVarBuildLuminanceSource, bundle);
                messageObtain.setData(bundle);
                messageObtain.sendToTarget();
            }
        } catch (Exception e) {
            LogInstrumentation.e(TAG, "Unknown error! this may be a bug: %s", e);
            exit(e);
        }
    }

    private void exit(Throwable th) {
        Handler handler = this.captureFragment.getHandler();
        if (handler != null) {
            Message messageObtain = Message.obtain(handler, c.bug);
            Bundle bundle = new Bundle();
            bundle.putSerializable(Constants.EXCEPTION, th);
            messageObtain.setData(bundle);
            messageObtain.sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.running) {
            int i = message.what;
            if (i == c.decode) {
                decode((byte[]) message.obj, message.arg1, message.arg2);
            } else if (i == c.quit) {
                this.running = false;
                Looper.myLooper().quit();
            }
        }
    }
}
