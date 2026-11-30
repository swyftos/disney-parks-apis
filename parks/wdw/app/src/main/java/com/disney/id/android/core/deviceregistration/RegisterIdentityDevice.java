package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDevice;", C4Constants.LogDomain.DEFAULT, "identityDevice", "Lcom/disney/id/android/core/deviceregistration/IdentityDevice;", "grant", "Lcom/disney/id/android/core/deviceregistration/DeviceGrant;", "<init>", "(Lcom/disney/id/android/core/deviceregistration/IdentityDevice;Lcom/disney/id/android/core/deviceregistration/DeviceGrant;)V", "getIdentityDevice", "()Lcom/disney/id/android/core/deviceregistration/IdentityDevice;", "getGrant", "()Lcom/disney/id/android/core/deviceregistration/DeviceGrant;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterIdentityDevice {
    public static final int $stable = 8;

    @SerializedName("grant")
    @NotNull
    private final DeviceGrant grant;

    @SerializedName("identityDevice")
    @NotNull
    private final IdentityDevice identityDevice;

    public RegisterIdentityDevice(@NotNull IdentityDevice identityDevice, @NotNull DeviceGrant deviceGrant) {
        Intrinsics.checkNotNullParameter(identityDevice, "identityDevice");
        Intrinsics.checkNotNullParameter(deviceGrant, "grant");
        this.identityDevice = identityDevice;
        this.grant = deviceGrant;
    }

    public static /* synthetic */ RegisterIdentityDevice copy$default(RegisterIdentityDevice registerIdentityDevice, IdentityDevice identityDevice, DeviceGrant deviceGrant, int i, Object obj) {
        if ((i & 1) != 0) {
            identityDevice = registerIdentityDevice.identityDevice;
        }
        if ((i & 2) != 0) {
            deviceGrant = registerIdentityDevice.grant;
        }
        return registerIdentityDevice.copy(identityDevice, deviceGrant);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IdentityDevice getIdentityDevice() {
        return this.identityDevice;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceGrant getGrant() {
        return this.grant;
    }

    @NotNull
    public final RegisterIdentityDevice copy(@NotNull IdentityDevice identityDevice, @NotNull DeviceGrant grant) {
        Intrinsics.checkNotNullParameter(identityDevice, "identityDevice");
        Intrinsics.checkNotNullParameter(grant, "grant");
        return new RegisterIdentityDevice(identityDevice, grant);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterIdentityDevice)) {
            return false;
        }
        RegisterIdentityDevice registerIdentityDevice = (RegisterIdentityDevice) other;
        return Intrinsics.areEqual(this.identityDevice, registerIdentityDevice.identityDevice) && Intrinsics.areEqual(this.grant, registerIdentityDevice.grant);
    }

    @NotNull
    public final DeviceGrant getGrant() {
        return this.grant;
    }

    @NotNull
    public final IdentityDevice getIdentityDevice() {
        return this.identityDevice;
    }

    public int hashCode() {
        return (this.identityDevice.hashCode() * 31) + this.grant.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegisterIdentityDevice(identityDevice=" + this.identityDevice + ", grant=" + this.grant + ")";
    }
}
