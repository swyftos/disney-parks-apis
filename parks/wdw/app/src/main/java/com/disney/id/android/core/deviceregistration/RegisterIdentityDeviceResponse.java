package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDeviceResponse;", C4Constants.LogDomain.DEFAULT, "registerIdentityDevice", "Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDevice;", "<init>", "(Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDevice;)V", "getRegisterIdentityDevice", "()Lcom/disney/id/android/core/deviceregistration/RegisterIdentityDevice;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterIdentityDeviceResponse {
    public static final int $stable = 8;

    @SerializedName("registerIdentityDevice")
    @NotNull
    private final RegisterIdentityDevice registerIdentityDevice;

    public RegisterIdentityDeviceResponse(@NotNull RegisterIdentityDevice registerIdentityDevice) {
        Intrinsics.checkNotNullParameter(registerIdentityDevice, "registerIdentityDevice");
        this.registerIdentityDevice = registerIdentityDevice;
    }

    public static /* synthetic */ RegisterIdentityDeviceResponse copy$default(RegisterIdentityDeviceResponse registerIdentityDeviceResponse, RegisterIdentityDevice registerIdentityDevice, int i, Object obj) {
        if ((i & 1) != 0) {
            registerIdentityDevice = registerIdentityDeviceResponse.registerIdentityDevice;
        }
        return registerIdentityDeviceResponse.copy(registerIdentityDevice);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegisterIdentityDevice getRegisterIdentityDevice() {
        return this.registerIdentityDevice;
    }

    @NotNull
    public final RegisterIdentityDeviceResponse copy(@NotNull RegisterIdentityDevice registerIdentityDevice) {
        Intrinsics.checkNotNullParameter(registerIdentityDevice, "registerIdentityDevice");
        return new RegisterIdentityDeviceResponse(registerIdentityDevice);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RegisterIdentityDeviceResponse) && Intrinsics.areEqual(this.registerIdentityDevice, ((RegisterIdentityDeviceResponse) other).registerIdentityDevice);
    }

    @NotNull
    public final RegisterIdentityDevice getRegisterIdentityDevice() {
        return this.registerIdentityDevice;
    }

    public int hashCode() {
        return this.registerIdentityDevice.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegisterIdentityDeviceResponse(registerIdentityDevice=" + this.registerIdentityDevice + ")";
    }
}
