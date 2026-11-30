package com.disney.hkdlreservation.camera;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import ce0.m;
import com.disney.hkdlreservation.camera.listener.QRCodeFoundListener;
import com.disney.hkdlreservation.camera.view.QRCodeScanOverlay;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import vd0.k;
import vd0.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public class QRCodeImageAnalyzer implements ImageAnalysis.Analyzer {
    private QRCodeFoundListener listener;

    public QRCodeImageAnalyzer(QRCodeFoundListener qRCodeFoundListener) {
        this.listener = qRCodeFoundListener;
    }

    private byte[] rotate90ClockWise(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        return bArr2;
    }

    public void analyze(ImageProxy imageProxy) {
        if (imageProxy.getFormat() == 35 || imageProxy.getFormat() == 39 || imageProxy.getFormat() == 40) {
            int width = imageProxy.getWidth();
            int height = imageProxy.getHeight();
            ByteBuffer buffer = imageProxy.getPlanes()[0].getBuffer();
            byte[] bArr = new byte[buffer.remaining()];
            buffer.get(bArr);
            byte[] bArrRotate90ClockWise = rotate90ClockWise(bArr, width, height);
            double d = height;
            int i = (int) (QRCodeScanOverlay.MARGIN_LEFT_PERCENT * d);
            int i2 = (int) (((double) width) * QRCodeScanOverlay.MARGIN_TOP_PERCENT);
            int i3 = (int) ((d * QRCodeScanOverlay.WIDTH_PERCENT) - ((double) i));
            try {
                this.listener.onQRCodeFound(new k().d(new vd0.c(new m(new n(bArrRotate90ClockWise, height, width, i, i2, i3, i3, false)))).f());
            } catch (vd0.m e) {
                this.listener.qrCodeNotFound();
                LogInstrumentation.d("QRCodeImageAnalyzer", "Result not found: " + e.getMessage());
            }
        }
        imageProxy.close();
    }
}
