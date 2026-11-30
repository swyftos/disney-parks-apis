package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegisteredDevice.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toRegisteredDevice", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class RegisteredDeviceKt {
    public static final RegisteredDevice toRegisteredDevice(RegisterIdentityDeviceResponse registerIdentityDeviceResponse) {
        Intrinsics.checkNotNullParameter(registerIdentityDeviceResponse, "<this>");
        return new RegisteredDevice(registerIdentityDeviceResponse.getGrant().getAssertion(), registerIdentityDeviceResponse.getGrant().getGrantType(), registerIdentityDeviceResponse.getIdentityDevice().getCategory(), registerIdentityDeviceResponse.getIdentityDevice().getDeviceId(), registerIdentityDeviceResponse.getIdentityDevice().getExpiresAt(), registerIdentityDeviceResponse.getIdentityDevice().getFingerprintId(), registerIdentityDeviceResponse.getIdentityDevice().getFormFactor(), registerIdentityDeviceResponse.getIdentityDevice().getMetadata().isTest(), registerIdentityDeviceResponse.getIdentityDevice().getMetadata().getTtlInDays(), registerIdentityDeviceResponse.getIdentityDevice().getProfileIds());
    }
}
