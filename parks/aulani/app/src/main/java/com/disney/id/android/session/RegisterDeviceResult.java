package com.disney.id.android.session;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentitySession.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/session/RegisterDeviceResult;", "", "registeredDevice", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;Lcom/disney/id/android/error/InternalSDKError;)V", "getRegisteredDevice", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class RegisterDeviceResult {
    public static final int $stable = 8;
    private final InternalSDKError error;
    private final RegisteredDevice registeredDevice;

    public static /* synthetic */ RegisterDeviceResult copy$default(RegisterDeviceResult registerDeviceResult, RegisteredDevice registeredDevice, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            registeredDevice = registerDeviceResult.registeredDevice;
        }
        if ((i & 2) != 0) {
            internalSDKError = registerDeviceResult.error;
        }
        return registerDeviceResult.copy(registeredDevice, internalSDKError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegisteredDevice getRegisteredDevice() {
        return this.registeredDevice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    public final RegisterDeviceResult copy(RegisteredDevice registeredDevice, InternalSDKError error) {
        return new RegisterDeviceResult(registeredDevice, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterDeviceResult)) {
            return false;
        }
        RegisterDeviceResult registerDeviceResult = (RegisterDeviceResult) other;
        return Intrinsics.areEqual(this.registeredDevice, registerDeviceResult.registeredDevice) && Intrinsics.areEqual(this.error, registerDeviceResult.error);
    }

    public int hashCode() {
        RegisteredDevice registeredDevice = this.registeredDevice;
        int iHashCode = (registeredDevice == null ? 0 : registeredDevice.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    public String toString() {
        return "RegisterDeviceResult(registeredDevice=" + this.registeredDevice + ", error=" + this.error + ")";
    }

    public RegisterDeviceResult(RegisteredDevice registeredDevice, InternalSDKError internalSDKError) {
        this.registeredDevice = registeredDevice;
        this.error = internalSDKError;
    }

    public /* synthetic */ RegisterDeviceResult(RegisteredDevice registeredDevice, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(registeredDevice, (i & 2) != 0 ? null : internalSDKError);
    }

    public final InternalSDKError getError() {
        return this.error;
    }

    public final RegisteredDevice getRegisteredDevice() {
        return this.registeredDevice;
    }
}
