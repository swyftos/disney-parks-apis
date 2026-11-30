package com.disney.commerce.hkdlcommercelib.features.voucher.camera;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import ce0.m;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import vd0.k;
import vd0.n;
import vd0.q;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/camera/QRCodeImageAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "listener", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/camera/QRCodeFoundListener;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/camera/QRCodeFoundListener;)V", "rotate90ClockWise", C4Constants.LogDomain.DEFAULT, "yuvData", "dataWidth", C4Constants.LogDomain.DEFAULT, "dataHeight", "analyze", C4Constants.LogDomain.DEFAULT, "image", "Landroidx/camera/core/ImageProxy;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class QRCodeImageAnalyzer implements ImageAnalysis.Analyzer {
    public static final double MARGIN_LEFT_PERCENT = 0.152d;
    public static final double MARGIN_TOP_PERCENT = 0.32142857142857145d;
    public static final double WIDTH_PERCENT = 0.696d;
    private final QRCodeFoundListener listener;
    public static final int $stable = 8;

    public QRCodeImageAnalyzer(QRCodeFoundListener qRCodeFoundListener) {
        Intrinsics.checkNotNullParameter(qRCodeFoundListener, "listener");
        this.listener = qRCodeFoundListener;
    }

    private final byte[] rotate90ClockWise(byte[] yuvData, int dataWidth, int dataHeight) {
        byte[] bArr = new byte[yuvData.length];
        for (int i = 0; i < dataHeight; i++) {
            for (int i2 = 0; i2 < dataWidth; i2++) {
                bArr[(((i2 * dataHeight) + dataHeight) - i) - 1] = yuvData[(i * dataWidth) + i2];
            }
        }
        return bArr;
    }

    public void analyze(ImageProxy image) {
        Intrinsics.checkNotNullParameter(image, "image");
        if (image.getFormat() == 35 || image.getFormat() == 39 || image.getFormat() == 40) {
            int width = image.getWidth();
            int height = image.getHeight();
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
            byte[] bArr = new byte[buffer.remaining()];
            buffer.get(bArr);
            double d = height;
            int i = (int) (0.152d * d);
            int i2 = (int) ((d * 0.696d) - ((double) i));
            try {
                q qVarD = new k().d(new vd0.c(new m(new n(rotate90ClockWise(bArr, width, height), height, width, i, (int) (((double) width) * 0.32142857142857145d), i2, i2, false))));
                QRCodeFoundListener qRCodeFoundListener = this.listener;
                String strF = qVarD.f();
                Intrinsics.checkNotNullExpressionValue(strF, "getText(...)");
                qRCodeFoundListener.onQRCodeFound(strF);
            } catch (vd0.m e) {
                this.listener.qrCodeNotFound();
                LogInstrumentation.d("QRCodeImageAnalyzer", "Result not found: " + e.getMessage());
            }
        }
        image.close();
    }
}
