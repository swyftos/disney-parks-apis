package com.disney.wdpro.eservices_ui.key.dto.status;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/status/DeviceStatusResponse;", "", "deviceStatus", "", "deviceRegistrationStatus", "activationStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceStatus", "()Ljava/lang/String;", "getDeviceRegistrationStatus", "getActivationStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DeviceStatusResponse {

    @Nullable
    private final String activationStatus;

    @Nullable
    private final String deviceRegistrationStatus;

    @Nullable
    private final String deviceStatus;

    public DeviceStatusResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DeviceStatusResponse copy$default(DeviceStatusResponse deviceStatusResponse, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = deviceStatusResponse.getDeviceStatus();
        }
        if ((i & 2) != 0) {
            str2 = deviceStatusResponse.getDeviceRegistrationStatus();
        }
        if ((i & 4) != 0) {
            str3 = deviceStatusResponse.getActivationStatus();
        }
        return deviceStatusResponse.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return getDeviceStatus();
    }

    @Nullable
    public final String component2() {
        return getDeviceRegistrationStatus();
    }

    @Nullable
    public final String component3() {
        return getActivationStatus();
    }

    @NotNull
    public final DeviceStatusResponse copy(@Nullable String deviceStatus, @Nullable String deviceRegistrationStatus, @Nullable String activationStatus) {
        return new DeviceStatusResponse(deviceStatus, deviceRegistrationStatus, activationStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceStatusResponse)) {
            return false;
        }
        DeviceStatusResponse deviceStatusResponse = (DeviceStatusResponse) other;
        return Intrinsics.areEqual(getDeviceStatus(), deviceStatusResponse.getDeviceStatus()) && Intrinsics.areEqual(getDeviceRegistrationStatus(), deviceStatusResponse.getDeviceRegistrationStatus()) && Intrinsics.areEqual(getActivationStatus(), deviceStatusResponse.getActivationStatus());
    }

    @Nullable
    public String getActivationStatus() {
        return this.activationStatus;
    }

    @Nullable
    public String getDeviceRegistrationStatus() {
        return this.deviceRegistrationStatus;
    }

    @Nullable
    public String getDeviceStatus() {
        return this.deviceStatus;
    }

    public int hashCode() {
        return ((((getDeviceStatus() == null ? 0 : getDeviceStatus().hashCode()) * 31) + (getDeviceRegistrationStatus() == null ? 0 : getDeviceRegistrationStatus().hashCode())) * 31) + (getActivationStatus() != null ? getActivationStatus().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DeviceStatusResponse(deviceStatus=" + getDeviceStatus() + ", deviceRegistrationStatus=" + getDeviceRegistrationStatus() + ", activationStatus=" + getActivationStatus() + ")";
    }

    public DeviceStatusResponse(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.deviceStatus = str;
        this.deviceRegistrationStatus = str2;
        this.activationStatus = str3;
    }

    public /* synthetic */ DeviceStatusResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
