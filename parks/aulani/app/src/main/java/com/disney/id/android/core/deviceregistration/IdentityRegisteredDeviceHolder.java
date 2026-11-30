package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RegisteredDeviceHolder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/IdentityRegisteredDeviceHolder;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "<init>", "()V", "registeredDevice", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "get", "set", "", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityRegisteredDeviceHolder implements RegisteredDeviceHolder {
    private static final String TAG = "IdentityRegisteredDeviceHolder";
    private final AtomicReference<RegisteredDevice> registeredDevice = new AtomicReference<>(null);
    public static final int $stable = 8;

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    public RegisteredDevice get() {
        RegisteredDevice registeredDevice = this.registeredDevice.get();
        if (registeredDevice != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Returning RegisteredDevice from Memory", null, null, 12, null);
            return registeredDevice;
        }
        Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "No RegisteredDevice Found", null, null, 12, null);
        return registeredDevice;
    }

    @Override // com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder
    public void set(RegisteredDevice registeredDevice) {
        if (registeredDevice != null) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Storing RegisteredDevice in Memory", null, null, 12, null);
        } else {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Removing RegisteredDevice from Memory", null, null, 12, null);
        }
        this.registeredDevice.set(registeredDevice);
    }
}
