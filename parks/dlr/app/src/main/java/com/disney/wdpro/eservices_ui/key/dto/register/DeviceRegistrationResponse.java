package com.disney.wdpro.eservices_ui.key.dto.register;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationResponse;", "", "deviceStatus", "", "applicationName", "device", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "ownerReferences", "", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Item;", CommonNewRelicUtils.INVITATION_CODE_KEY, "deviceRegistrationStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceStatus", "()Ljava/lang/String;", "getApplicationName", "getDevice", "()Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "getOwnerReferences", "()Ljava/util/List;", "getInvitationCode", "getDeviceRegistrationStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DeviceRegistrationResponse {

    @Nullable
    private final String applicationName;

    @Nullable
    private final Device device;

    @Nullable
    private final String deviceRegistrationStatus;

    @Nullable
    private final String deviceStatus;

    @SerializedName(CommonNewRelicUtils.INVITATION_CODE_KEY)
    @Nullable
    private final String invitationCode;

    @Nullable
    private final List<Item> ownerReferences;

    public DeviceRegistrationResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceRegistrationResponse copy$default(DeviceRegistrationResponse deviceRegistrationResponse, String str, String str2, Device device, List list, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = deviceRegistrationResponse.getDeviceStatus();
        }
        if ((i & 2) != 0) {
            str2 = deviceRegistrationResponse.getApplicationName();
        }
        if ((i & 4) != 0) {
            device = deviceRegistrationResponse.getDevice();
        }
        if ((i & 8) != 0) {
            list = deviceRegistrationResponse.getOwnerReferences();
        }
        if ((i & 16) != 0) {
            str3 = deviceRegistrationResponse.getInvitationCode();
        }
        if ((i & 32) != 0) {
            str4 = deviceRegistrationResponse.getDeviceRegistrationStatus();
        }
        String str5 = str3;
        String str6 = str4;
        return deviceRegistrationResponse.copy(str, str2, device, list, str5, str6);
    }

    @Nullable
    public final String component1() {
        return getDeviceStatus();
    }

    @Nullable
    public final String component2() {
        return getApplicationName();
    }

    @Nullable
    public final Device component3() {
        return getDevice();
    }

    @Nullable
    public final List<Item> component4() {
        return getOwnerReferences();
    }

    @Nullable
    public final String component5() {
        return getInvitationCode();
    }

    @Nullable
    public final String component6() {
        return getDeviceRegistrationStatus();
    }

    @NotNull
    public final DeviceRegistrationResponse copy(@Nullable String deviceStatus, @Nullable String applicationName, @Nullable Device device, @Nullable List<Item> ownerReferences, @Nullable String invitationCode, @Nullable String deviceRegistrationStatus) {
        return new DeviceRegistrationResponse(deviceStatus, applicationName, device, ownerReferences, invitationCode, deviceRegistrationStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceRegistrationResponse)) {
            return false;
        }
        DeviceRegistrationResponse deviceRegistrationResponse = (DeviceRegistrationResponse) other;
        return Intrinsics.areEqual(getDeviceStatus(), deviceRegistrationResponse.getDeviceStatus()) && Intrinsics.areEqual(getApplicationName(), deviceRegistrationResponse.getApplicationName()) && Intrinsics.areEqual(getDevice(), deviceRegistrationResponse.getDevice()) && Intrinsics.areEqual(getOwnerReferences(), deviceRegistrationResponse.getOwnerReferences()) && Intrinsics.areEqual(getInvitationCode(), deviceRegistrationResponse.getInvitationCode()) && Intrinsics.areEqual(getDeviceRegistrationStatus(), deviceRegistrationResponse.getDeviceRegistrationStatus());
    }

    @Nullable
    public String getApplicationName() {
        return this.applicationName;
    }

    @Nullable
    public Device getDevice() {
        return this.device;
    }

    @Nullable
    public String getDeviceRegistrationStatus() {
        return this.deviceRegistrationStatus;
    }

    @Nullable
    public String getDeviceStatus() {
        return this.deviceStatus;
    }

    @Nullable
    public String getInvitationCode() {
        return this.invitationCode;
    }

    @Nullable
    public List<Item> getOwnerReferences() {
        return this.ownerReferences;
    }

    public int hashCode() {
        return ((((((((((getDeviceStatus() == null ? 0 : getDeviceStatus().hashCode()) * 31) + (getApplicationName() == null ? 0 : getApplicationName().hashCode())) * 31) + (getDevice() == null ? 0 : getDevice().hashCode())) * 31) + (getOwnerReferences() == null ? 0 : getOwnerReferences().hashCode())) * 31) + (getInvitationCode() == null ? 0 : getInvitationCode().hashCode())) * 31) + (getDeviceRegistrationStatus() != null ? getDeviceRegistrationStatus().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DeviceRegistrationResponse(deviceStatus=" + getDeviceStatus() + ", applicationName=" + getApplicationName() + ", device=" + getDevice() + ", ownerReferences=" + getOwnerReferences() + ", invitationCode=" + getInvitationCode() + ", deviceRegistrationStatus=" + getDeviceRegistrationStatus() + ")";
    }

    public DeviceRegistrationResponse(@Nullable String str, @Nullable String str2, @Nullable Device device, @Nullable List<Item> list, @Nullable String str3, @Nullable String str4) {
        this.deviceStatus = str;
        this.applicationName = str2;
        this.device = device;
        this.ownerReferences = list;
        this.invitationCode = str3;
        this.deviceRegistrationStatus = str4;
    }

    public /* synthetic */ DeviceRegistrationResponse(String str, String str2, Device device, List list, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : device, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }
}
