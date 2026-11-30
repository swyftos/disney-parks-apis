package com.disney.wdpro.scanner.zxing.client;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.client.android.R$id;
import com.google.zxing.common.HybridBinarizer;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class DecodeHandler extends Handler {
    private static final String TAG = "DecodeHandler";
    private final Controller captureFragment;
    private int frameIndex;
    private final MultiFormatReader multiFormatReader;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private boolean running = true;
    private final int FRAME_PROCESSING_RATE = 2;

    DecodeHandler(Controller controller, Map<DecodeHintType, Object> map) {
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        this.multiFormatReader = multiFormatReader;
        multiFormatReader.setHints(map);
        this.captureFragment = controller;
    }

    private static void bundleThumbnail(PlanarYUVLuminanceSource planarYUVLuminanceSource, Bundle bundle) {
        int[] iArrRenderThumbnail = planarYUVLuminanceSource.renderThumbnail();
        int thumbnailWidth = planarYUVLuminanceSource.getThumbnailWidth();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrRenderThumbnail, 0, thumbnailWidth, thumbnailWidth, planarYUVLuminanceSource.getThumbnailHeight(), Bitmap.Config.ARGB_8888);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
        bundle.putByteArray(DecodeThread.BARCODE_BITMAP, byteArrayOutputStream.toByteArray());
        bundle.putFloat(DecodeThread.BARCODE_SCALED_FACTOR, thumbnailWidth / planarYUVLuminanceSource.getWidth());
    }

    private void decode(byte[] bArr, int i, int i2) {
        Result resultDecodeWithState;
        Handler handler = this.captureFragment.getHandler();
        if (this.frameIndex != 2) {
            if (handler != null) {
                Message.obtain(handler, R$id.decode_failed).sendToTarget();
            }
            this.frameIndex++;
            return;
        }
        this.frameIndex = 0;
        System.currentTimeMillis();
        try {
            PlanarYUVLuminanceSource planarYUVLuminanceSourceBuildLuminanceSource = this.captureFragment.getCameraManager().buildLuminanceSource(bArr, i, i2);
            if (planarYUVLuminanceSourceBuildLuminanceSource != null) {
                try {
                    resultDecodeWithState = this.multiFormatReader.decodeWithState(new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSourceBuildLuminanceSource)));
                    this.multiFormatReader.reset();
                } catch (ReaderException unused) {
                    this.multiFormatReader.reset();
                    resultDecodeWithState = null;
                } catch (Throwable th) {
                    this.multiFormatReader.reset();
                    throw th;
                }
            } else {
                resultDecodeWithState = null;
            }
            if (resultDecodeWithState == null) {
                if (handler != null) {
                    Message.obtain(handler, R$id.decode_failed).sendToTarget();
                    return;
                }
                return;
            }
            System.currentTimeMillis();
            if (handler != null) {
                Message messageObtain = Message.obtain(handler, R$id.decode_succeeded, resultDecodeWithState);
                Bundle bundle = new Bundle();
                bundleThumbnail(planarYUVLuminanceSourceBuildLuminanceSource, bundle);
                messageObtain.setData(bundle);
                messageObtain.sendToTarget();
            }
        } catch (Exception e) {
            exit(e);
        }
    }

    private void exit(Throwable th) {
        Handler handler = this.captureFragment.getHandler();
        if (handler != null) {
            Message messageObtain = Message.obtain(handler, R$id.bug);
            Bundle bundle = new Bundle();
            bundle.putSerializable(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXCEPTION, th);
            messageObtain.setData(bundle);
            messageObtain.sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!this.running) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        int i = message.what;
        if (i == R$id.decode) {
            decode((byte[]) message.obj, message.arg1, message.arg2);
        } else if (i == R$id.quit) {
            this.running = false;
            Looper.myLooper().quit();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
