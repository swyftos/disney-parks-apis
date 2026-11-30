package com.disney.wdpro.sag.scanner.decoder;

import android.graphics.Bitmap;
import android.os.Handler;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.zxing.r;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/scanner/decoder/DecoderActivity;", "", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "cameraManager", "()Lcom/disney/wdpro/sag/scanner/camera/CameraManager;", "Lcom/google/zxing/r;", "rawResult", "Landroid/graphics/Bitmap;", "barcode", "", "handleDecode", "(Lcom/google/zxing/r;Landroid/graphics/Bitmap;)V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface DecoderActivity {
    @Nullable
    CameraManager cameraManager();

    @Nullable
    Handler getHandler();

    void handleDecode(@Nullable r rawResult, @Nullable Bitmap barcode);
}
