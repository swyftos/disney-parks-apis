package com.disney.wdpro.eservices_ui.key.dto.register;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails;", "", "builder", "Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails$Builder;", "<init>", "(Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails$Builder;)V", "applicationName", "", "getApplicationName", "()Ljava/lang/String;", "device", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "getDevice", "()Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "ownerReferences", "", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Item;", "getOwnerReferences", "()Ljava/util/List;", "Builder", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DeviceRegistrationDetails {

    @NotNull
    public static final String APPLICATION_NAME = "WDW-Android";

    @NotNull
    private static final String DEVICE_REGISTRATION_TYPE = "DEVICE_TOKEN";

    @NotNull
    public static final String DEVICE_TYPE_MOBILE = "MOBILE";

    @NotNull
    private static final String OWNER_REFERENCE_TYPE = "SWID";

    @Nullable
    private final String applicationName;

    @NotNull
    private final Device device;

    @NotNull
    private final List<Item> ownerReferences;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u0014\u001a\u00020\u00002\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\u0016\u0010\u001a\u001a\u00020\u00002\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0016J\u0006\u0010\u001c\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails$Builder;", "", "applicationName", "", "<init>", "(Ljava/lang/String;)V", "getApplicationName", "()Ljava/lang/String;", "value", "", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Item;", "ownerReferences", "getOwnerReferences", "()Ljava/util/List;", "deviceIdentifiers", "getDeviceIdentifiers", "Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "device", "getDevice", "()Lcom/disney/wdpro/eservices_ui/key/dto/register/Device;", "setDeviceInfo", "deviceTokens", "", "deviceModel", "systemVersion", "deviceManufactureName", "setOwnerReferences", "swidList", "build", "Lcom/disney/wdpro/eservices_ui/key/dto/register/DeviceRegistrationDetails;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private final String applicationName;

        @NotNull
        private List<Item> ownerReferences = new ArrayList();

        @NotNull
        private List<Item> deviceIdentifiers = new ArrayList();

        @NotNull
        private Device device = new Device(null, null, null, null);

        public Builder(@Nullable String str) {
            this.applicationName = str;
        }

        @NotNull
        public final DeviceRegistrationDetails build() {
            return new DeviceRegistrationDetails(this, null);
        }

        @Nullable
        public final String getApplicationName() {
            return this.applicationName;
        }

        @NotNull
        public final Device getDevice() {
            return this.device;
        }

        @NotNull
        public final List<Item> getDeviceIdentifiers() {
            return this.deviceIdentifiers;
        }

        @NotNull
        public final List<Item> getOwnerReferences() {
            return this.ownerReferences;
        }

        @NotNull
        public final Builder setDeviceInfo(@NotNull List<String> deviceTokens, @Nullable String deviceModel, @Nullable String systemVersion, @Nullable String deviceManufactureName) {
            Intrinsics.checkNotNullParameter(deviceTokens, "deviceTokens");
            this.device.setDeviceType(deviceModel);
            this.device.setVersion(systemVersion);
            this.device.setDeviceManufacturerName(deviceManufactureName);
            Iterator<String> it = deviceTokens.iterator();
            while (it.hasNext()) {
                this.deviceIdentifiers.add(new Item("DEVICE_TOKEN", it.next()));
            }
            this.device.setDeviceIdentifiers(this.deviceIdentifiers);
            return this;
        }

        @NotNull
        public final Builder setOwnerReferences(@NotNull List<String> swidList) {
            Intrinsics.checkNotNullParameter(swidList, "swidList");
            Iterator<String> it = swidList.iterator();
            while (it.hasNext()) {
                this.ownerReferences.add(new Item(DeviceRegistrationDetails.OWNER_REFERENCE_TYPE, it.next()));
            }
            return this;
        }
    }

    public /* synthetic */ DeviceRegistrationDetails(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Nullable
    public final String getApplicationName() {
        return this.applicationName;
    }

    @NotNull
    public final Device getDevice() {
        return this.device;
    }

    @NotNull
    public final List<Item> getOwnerReferences() {
        return this.ownerReferences;
    }

    private DeviceRegistrationDetails(Builder builder) {
        this.applicationName = builder.getApplicationName();
        this.device = builder.getDevice();
        this.ownerReferences = builder.getOwnerReferences();
    }
}
