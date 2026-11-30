package com.disney.wdpro.sag.scanner.decoder;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.zxing.c;
import com.google.zxing.e;
import com.google.zxing.k;
import com.google.zxing.q;
import com.google.zxing.r;
import id0.m;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/sag/scanner/decoder/DecodeHandler;", "Landroid/os/Handler;", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "activity", "", "Lcom/google/zxing/e;", "", "hints", "<init>", "(Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;Ljava/util/Map;)V", "", "data", "", "width", "height", "", "decode", "([BII)V", "Landroid/os/Message;", "message", "handleMessage", "(Landroid/os/Message;)V", "Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "Lcom/google/zxing/k;", "multiFormatReader", "Lcom/google/zxing/k;", "", "running", "Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DecodeHandler extends Handler {
    public static final int $stable = 8;

    @NotNull
    private final DecoderActivity activity;

    @NotNull
    private final k multiFormatReader;
    private boolean running;

    public DecodeHandler(@NotNull DecoderActivity decoderActivity, @Nullable Map<e, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(decoderActivity, "activity");
        this.activity = decoderActivity;
        k kVar = new k();
        this.multiFormatReader = kVar;
        this.running = true;
        kVar.e(map);
    }

    private final void decode(byte[] data, int width, int height) {
        System.currentTimeMillis();
        byte[] bArr = new byte[data.length];
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                bArr[(((i2 * height) + height) - i) - 1] = data[(i * width) + i2];
            }
        }
        CameraManager cameraManager = this.activity.cameraManager();
        r rVarD = null;
        PlanarYUVLuminanceSource planarYUVLuminanceSourceBuildLuminanceSource = cameraManager != null ? cameraManager.buildLuminanceSource(bArr, height, width) : null;
        if (planarYUVLuminanceSourceBuildLuminanceSource != null) {
            try {
                try {
                    rVarD = this.multiFormatReader.d(new c(new m(planarYUVLuminanceSourceBuildLuminanceSource)));
                } catch (q e) {
                    e.getLocalizedMessage();
                }
                this.multiFormatReader.reset();
            } catch (Throwable th) {
                this.multiFormatReader.reset();
                throw th;
            }
        }
        Handler handler = this.activity.getHandler();
        if (rVarD == null) {
            if (handler != null) {
                Message.obtain(handler, R.id.decode_failed).sendToTarget();
                return;
            }
            return;
        }
        System.currentTimeMillis();
        rVarD.f();
        rVarD.b().name();
        if (handler != null) {
            Message messageObtain = Message.obtain(handler, R.id.decode_succeeded, rVarD);
            Bundle bundle = new Bundle();
            if (planarYUVLuminanceSourceBuildLuminanceSource != null) {
                bundle.putParcelable("barcode_bitmap", planarYUVLuminanceSourceBuildLuminanceSource.renderCroppedGreyscaleBitmap());
            }
            messageObtain.setData(bundle);
            messageObtain.sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(@NotNull Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.running) {
            int i = message.what;
            if (i == R.id.decode) {
                Object obj = message.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                decode((byte[]) obj, message.arg1, message.arg2);
            } else if (i == R.id.quit) {
                this.running = false;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    looperMyLooper.quit();
                }
            }
        }
    }
}
