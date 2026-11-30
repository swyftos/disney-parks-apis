package com.disney.wdpro.sag.common.ext;

import android.hardware.Camera;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"getParametersSafely", "Lcom/disney/wdpro/sag/common/ext/CameraParametersWrapper;", "Landroid/hardware/Camera;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CameraExtKt {
    @NotNull
    public static final CameraParametersWrapper getParametersSafely(@Nullable Camera camera) {
        try {
            return new CameraParametersWrapper(camera != null ? camera.getParameters() : null, null, 2, null);
        } catch (RuntimeException e) {
            return new CameraParametersWrapper(null, e, 1, null);
        }
    }
}
