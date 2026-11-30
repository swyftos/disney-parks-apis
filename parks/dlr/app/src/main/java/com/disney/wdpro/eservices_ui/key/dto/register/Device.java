package com.disney.wdpro.eservices_ui.key.dto.register;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "", "deviceType", "", "deviceManufacturerName", "version", "deviceIdentifiers", "", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Item;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDeviceType", "()Ljava/lang/String;", "setDeviceType", "(Ljava/lang/String;)V", "getDeviceManufacturerName", "setDeviceManufacturerName", "getVersion", "setVersion", "getDeviceIdentifiers", "()Ljava/util/List;", "setDeviceIdentifiers", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Device {

    @Nullable
    private List<Item> deviceIdentifiers;

    @Nullable
    private String deviceManufacturerName;

    @Nullable
    private String deviceType;

    @Nullable
    private String version;

    public Device(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<Item> list) {
        this.deviceType = str;
        this.deviceManufacturerName = str2;
        this.version = str3;
        this.deviceIdentifiers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Device copy$default(Device device, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = device.deviceType;
        }
        if ((i & 2) != 0) {
            str2 = device.deviceManufacturerName;
        }
        if ((i & 4) != 0) {
            str3 = device.version;
        }
        if ((i & 8) != 0) {
            list = device.deviceIdentifiers;
        }
        return device.copy(str, str2, str3, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceManufacturerName() {
        return this.deviceManufacturerName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    public final List<Item> component4() {
        return this.deviceIdentifiers;
    }

    @NotNull
    public final Device copy(@Nullable String deviceType, @Nullable String deviceManufacturerName, @Nullable String version, @Nullable List<Item> deviceIdentifiers) {
        return new Device(deviceType, deviceManufacturerName, version, deviceIdentifiers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Device)) {
            return false;
        }
        Device device = (Device) other;
        return Intrinsics.areEqual(this.deviceType, device.deviceType) && Intrinsics.areEqual(this.deviceManufacturerName, device.deviceManufacturerName) && Intrinsics.areEqual(this.version, device.version) && Intrinsics.areEqual(this.deviceIdentifiers, device.deviceIdentifiers);
    }

    @Nullable
    public final List<Item> getDeviceIdentifiers() {
        return this.deviceIdentifiers;
    }

    @Nullable
    public final String getDeviceManufacturerName() {
        return this.deviceManufacturerName;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.deviceType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceManufacturerName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Item> list = this.deviceIdentifiers;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setDeviceIdentifiers(@Nullable List<Item> list) {
        this.deviceIdentifiers = list;
    }

    public final void setDeviceManufacturerName(@Nullable String str) {
        this.deviceManufacturerName = str;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    public final void setVersion(@Nullable String str) {
        this.version = str;
    }

    @NotNull
    public String toString() {
        return "Device(deviceType=" + this.deviceType + ", deviceManufacturerName=" + this.deviceManufacturerName + ", version=" + this.version + ", deviceIdentifiers=" + this.deviceIdentifiers + ")";
    }
}
