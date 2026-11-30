package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityDevice.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", "", "identityDevice", "Lcom/disney/id/android/core/deviceregistration/IdentityDevice;", "grant", "Lcom/disney/id/android/core/deviceregistration/DeviceGrant;", "<init>", "(Lcom/disney/id/android/core/deviceregistration/IdentityDevice;Lcom/disney/id/android/core/deviceregistration/DeviceGrant;)V", "getIdentityDevice", "()Lcom/disney/id/android/core/deviceregistration/IdentityDevice;", "getGrant", "()Lcom/disney/id/android/core/deviceregistration/DeviceGrant;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class RegisterIdentityDeviceResponse {
    public static final int $stable = 8;
    private final DeviceGrant grant;
    private final IdentityDevice identityDevice;

    public static /* synthetic */ RegisterIdentityDeviceResponse copy$default(RegisterIdentityDeviceResponse registerIdentityDeviceResponse, IdentityDevice identityDevice, DeviceGrant deviceGrant, int i, Object obj) {
        if ((i & 1) != 0) {
            identityDevice = registerIdentityDeviceResponse.identityDevice;
        }
        if ((i & 2) != 0) {
            deviceGrant = registerIdentityDeviceResponse.grant;
        }
        return registerIdentityDeviceResponse.copy(identityDevice, deviceGrant);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentityDevice getIdentityDevice() {
        return this.identityDevice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceGrant getGrant() {
        return this.grant;
    }

    public final RegisterIdentityDeviceResponse copy(IdentityDevice identityDevice, DeviceGrant grant) {
        Intrinsics.checkNotNullParameter(identityDevice, "identityDevice");
        Intrinsics.checkNotNullParameter(grant, "grant");
        return new RegisterIdentityDeviceResponse(identityDevice, grant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterIdentityDeviceResponse)) {
            return false;
        }
        RegisterIdentityDeviceResponse registerIdentityDeviceResponse = (RegisterIdentityDeviceResponse) other;
        return Intrinsics.areEqual(this.identityDevice, registerIdentityDeviceResponse.identityDevice) && Intrinsics.areEqual(this.grant, registerIdentityDeviceResponse.grant);
    }

    public int hashCode() {
        return (this.identityDevice.hashCode() * 31) + this.grant.hashCode();
    }

    public String toString() {
        return "RegisterIdentityDeviceResponse(identityDevice=" + this.identityDevice + ", grant=" + this.grant + ")";
    }

    public RegisterIdentityDeviceResponse(IdentityDevice identityDevice, DeviceGrant deviceGrant) {
        Intrinsics.checkNotNullParameter(identityDevice, "identityDevice");
        Intrinsics.checkNotNullParameter(deviceGrant, "grant");
        this.identityDevice = identityDevice;
        this.grant = deviceGrant;
    }

    public final IdentityDevice getIdentityDevice() {
        return this.identityDevice;
    }

    public final DeviceGrant getGrant() {
        return this.grant;
    }
}
