package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.error.InternalSDKError;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/session/RegisterDeviceResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.REGISTERED_DEVICE, "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;Lcom/disney/id/android/error/InternalSDKError;)V", "getRegisteredDevice", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterDeviceResult {
    public static final int $stable = 8;

    @SerializedName("error")
    @Nullable
    private final InternalSDKError error;

    @SerializedName(IdentityBridge.REGISTERED_DEVICE)
    @Nullable
    private final RegisteredDevice registeredDevice;

    public RegisterDeviceResult(@Nullable RegisteredDevice registeredDevice, @Nullable InternalSDKError internalSDKError) {
        this.registeredDevice = registeredDevice;
        this.error = internalSDKError;
    }

    public static /* synthetic */ RegisterDeviceResult copy$default(RegisterDeviceResult registerDeviceResult, RegisteredDevice registeredDevice, InternalSDKError internalSDKError, int i, Object obj) {
        if ((i & 1) != 0) {
            registeredDevice = registerDeviceResult.registeredDevice;
        }
        if ((i & 2) != 0) {
            internalSDKError = registerDeviceResult.error;
        }
        return registerDeviceResult.copy(registeredDevice, internalSDKError);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegisteredDevice getRegisteredDevice() {
        return this.registeredDevice;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    @NotNull
    public final RegisterDeviceResult copy(@Nullable RegisteredDevice registeredDevice, @Nullable InternalSDKError error) {
        return new RegisterDeviceResult(registeredDevice, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterDeviceResult)) {
            return false;
        }
        RegisterDeviceResult registerDeviceResult = (RegisterDeviceResult) other;
        return Intrinsics.areEqual(this.registeredDevice, registerDeviceResult.registeredDevice) && Intrinsics.areEqual(this.error, registerDeviceResult.error);
    }

    @Nullable
    public final InternalSDKError getError() {
        return this.error;
    }

    @Nullable
    public final RegisteredDevice getRegisteredDevice() {
        return this.registeredDevice;
    }

    public int hashCode() {
        RegisteredDevice registeredDevice = this.registeredDevice;
        int iHashCode = (registeredDevice == null ? 0 : registeredDevice.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        return iHashCode + (internalSDKError != null ? internalSDKError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RegisterDeviceResult(registeredDevice=" + this.registeredDevice + ", error=" + this.error + ")";
    }

    public /* synthetic */ RegisterDeviceResult(RegisteredDevice registeredDevice, InternalSDKError internalSDKError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(registeredDevice, (i & 2) != 0 ? null : internalSDKError);
    }
}
