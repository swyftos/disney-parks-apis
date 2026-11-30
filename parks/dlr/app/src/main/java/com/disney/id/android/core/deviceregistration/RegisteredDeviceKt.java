package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toRegisteredDevice", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RegisteredDeviceKt {
    @NotNull
    public static final RegisteredDevice toRegisteredDevice(@NotNull RegisterIdentityDeviceResponse registerIdentityDeviceResponse) {
        Intrinsics.checkNotNullParameter(registerIdentityDeviceResponse, "<this>");
        RegisterIdentityDevice registerIdentityDevice = registerIdentityDeviceResponse.getRegisterIdentityDevice();
        return new RegisteredDevice(registerIdentityDevice.getGrant().getAssertion(), registerIdentityDevice.getGrant().getGrantType(), registerIdentityDevice.getIdentityDevice().getCategory(), registerIdentityDevice.getIdentityDevice().getDeviceId(), registerIdentityDevice.getIdentityDevice().getExpiresAt(), registerIdentityDevice.getIdentityDevice().getFingerprintId(), registerIdentityDevice.getIdentityDevice().getFormFactor(), registerIdentityDevice.getIdentityDevice().getMetadata().isTest(), registerIdentityDevice.getIdentityDevice().getMetadata().getTtlInDays(), registerIdentityDevice.getIdentityDevice().getProfileIds());
    }
}
