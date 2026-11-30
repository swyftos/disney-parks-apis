package com.disney.id.android.core.deviceregistration;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityDevice.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0019HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010T\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0003J\u008b\u0002\u0010U\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0001J\u0013\u0010V\u001a\u00020\u00032\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006["}, d2 = {"Lcom/disney/id/android/core/deviceregistration/IdentityDevice;", "", "archived", "", "brand", "", "browserName", "browserVersion", "buildNumber", "category", OneIDRecoveryContext.CREATED_AT, "deviceId", "family", "formFactor", "friendlyDeviceName", "manufacturer", "modelName", "modelNumber", "modifiedAt", "operatingSystem", "operatingSystemVersion", "platform", "registeredClientId", "registeredUserAgent", "metadata", "Lcom/disney/id/android/core/deviceregistration/DeviceMetadata;", "expiresAt", "fingerprintId", "profileIds", "", "Lcom/disney/id/android/core/deviceregistration/ProfileIdList;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/deviceregistration/DeviceMetadata;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getArchived", "()Z", "getBrand", "()Ljava/lang/String;", "getBrowserName", "getBrowserVersion", "getBuildNumber", "getCategory", "getCreatedAt", "getDeviceId", "getFamily", "getFormFactor", "getFriendlyDeviceName", "getManufacturer", "getModelName", "getModelNumber", "getModifiedAt", "getOperatingSystem", "getOperatingSystemVersion", "getPlatform", "getRegisteredClientId", "getRegisteredUserAgent", "getMetadata", "()Lcom/disney/id/android/core/deviceregistration/DeviceMetadata;", "getExpiresAt", "getFingerprintId", "getProfileIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class IdentityDevice {
    public static final int $stable = 8;
    private final boolean archived;
    private final String brand;
    private final String browserName;
    private final String browserVersion;
    private final String buildNumber;
    private final String category;
    private final String createdAt;
    private final String deviceId;
    private final String expiresAt;
    private final String family;
    private final String fingerprintId;
    private final String formFactor;
    private final String friendlyDeviceName;
    private final String manufacturer;
    private final DeviceMetadata metadata;
    private final String modelName;
    private final String modelNumber;
    private final String modifiedAt;
    private final String operatingSystem;
    private final String operatingSystemVersion;
    private final String platform;
    private final List<ProfileIdList> profileIds;
    private final String registeredClientId;
    private final String registeredUserAgent;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IdentityDevice copy$default(IdentityDevice identityDevice, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, DeviceMetadata deviceMetadata, String str20, String str21, List list, int i, Object obj) {
        List list2;
        String str22;
        boolean z2 = (i & 1) != 0 ? identityDevice.archived : z;
        String str23 = (i & 2) != 0 ? identityDevice.brand : str;
        String str24 = (i & 4) != 0 ? identityDevice.browserName : str2;
        String str25 = (i & 8) != 0 ? identityDevice.browserVersion : str3;
        String str26 = (i & 16) != 0 ? identityDevice.buildNumber : str4;
        String str27 = (i & 32) != 0 ? identityDevice.category : str5;
        String str28 = (i & 64) != 0 ? identityDevice.createdAt : str6;
        String str29 = (i & 128) != 0 ? identityDevice.deviceId : str7;
        String str30 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? identityDevice.family : str8;
        String str31 = (i & 512) != 0 ? identityDevice.formFactor : str9;
        String str32 = (i & 1024) != 0 ? identityDevice.friendlyDeviceName : str10;
        String str33 = (i & 2048) != 0 ? identityDevice.manufacturer : str11;
        String str34 = (i & 4096) != 0 ? identityDevice.modelName : str12;
        String str35 = (i & 8192) != 0 ? identityDevice.modelNumber : str13;
        boolean z3 = z2;
        String str36 = (i & 16384) != 0 ? identityDevice.modifiedAt : str14;
        String str37 = (i & 32768) != 0 ? identityDevice.operatingSystem : str15;
        String str38 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? identityDevice.operatingSystemVersion : str16;
        String str39 = (i & 131072) != 0 ? identityDevice.platform : str17;
        String str40 = (i & 262144) != 0 ? identityDevice.registeredClientId : str18;
        String str41 = (i & 524288) != 0 ? identityDevice.registeredUserAgent : str19;
        DeviceMetadata deviceMetadata2 = (i & 1048576) != 0 ? identityDevice.metadata : deviceMetadata;
        String str42 = (i & 2097152) != 0 ? identityDevice.expiresAt : str20;
        String str43 = (i & 4194304) != 0 ? identityDevice.fingerprintId : str21;
        if ((i & 8388608) != 0) {
            str22 = str43;
            list2 = identityDevice.profileIds;
        } else {
            list2 = list;
            str22 = str43;
        }
        return identityDevice.copy(z3, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, deviceMetadata2, str42, str22, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getArchived() {
        return this.archived;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFormFactor() {
        return this.formFactor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFriendlyDeviceName() {
        return this.friendlyDeviceName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getModelNumber() {
        return this.modelNumber;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getModifiedAt() {
        return this.modifiedAt;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRegisteredClientId() {
        return this.registeredClientId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getRegisteredUserAgent() {
        return this.registeredUserAgent;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final DeviceMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getExpiresAt() {
        return this.expiresAt;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getFingerprintId() {
        return this.fingerprintId;
    }

    public final List<ProfileIdList> component24() {
        return this.profileIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrowserName() {
        return this.browserName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBrowserVersion() {
        return this.browserVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFamily() {
        return this.family;
    }

    public final IdentityDevice copy(boolean archived, String brand, String browserName, String browserVersion, String buildNumber, String category, String createdAt, String deviceId, String family, String formFactor, String friendlyDeviceName, String manufacturer, String modelName, String modelNumber, String modifiedAt, String operatingSystem, String operatingSystemVersion, String platform, String registeredClientId, String registeredUserAgent, DeviceMetadata metadata, String expiresAt, String fingerprintId, List<ProfileIdList> profileIds) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(buildNumber, "buildNumber");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(createdAt, OneIDRecoveryContext.CREATED_AT);
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(family, "family");
        Intrinsics.checkNotNullParameter(formFactor, "formFactor");
        Intrinsics.checkNotNullParameter(friendlyDeviceName, "friendlyDeviceName");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelNumber, "modelNumber");
        Intrinsics.checkNotNullParameter(modifiedAt, "modifiedAt");
        Intrinsics.checkNotNullParameter(operatingSystem, "operatingSystem");
        Intrinsics.checkNotNullParameter(operatingSystemVersion, "operatingSystemVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(registeredUserAgent, "registeredUserAgent");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new IdentityDevice(archived, brand, browserName, browserVersion, buildNumber, category, createdAt, deviceId, family, formFactor, friendlyDeviceName, manufacturer, modelName, modelNumber, modifiedAt, operatingSystem, operatingSystemVersion, platform, registeredClientId, registeredUserAgent, metadata, expiresAt, fingerprintId, profileIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityDevice)) {
            return false;
        }
        IdentityDevice identityDevice = (IdentityDevice) other;
        return this.archived == identityDevice.archived && Intrinsics.areEqual(this.brand, identityDevice.brand) && Intrinsics.areEqual(this.browserName, identityDevice.browserName) && Intrinsics.areEqual(this.browserVersion, identityDevice.browserVersion) && Intrinsics.areEqual(this.buildNumber, identityDevice.buildNumber) && Intrinsics.areEqual(this.category, identityDevice.category) && Intrinsics.areEqual(this.createdAt, identityDevice.createdAt) && Intrinsics.areEqual(this.deviceId, identityDevice.deviceId) && Intrinsics.areEqual(this.family, identityDevice.family) && Intrinsics.areEqual(this.formFactor, identityDevice.formFactor) && Intrinsics.areEqual(this.friendlyDeviceName, identityDevice.friendlyDeviceName) && Intrinsics.areEqual(this.manufacturer, identityDevice.manufacturer) && Intrinsics.areEqual(this.modelName, identityDevice.modelName) && Intrinsics.areEqual(this.modelNumber, identityDevice.modelNumber) && Intrinsics.areEqual(this.modifiedAt, identityDevice.modifiedAt) && Intrinsics.areEqual(this.operatingSystem, identityDevice.operatingSystem) && Intrinsics.areEqual(this.operatingSystemVersion, identityDevice.operatingSystemVersion) && Intrinsics.areEqual(this.platform, identityDevice.platform) && Intrinsics.areEqual(this.registeredClientId, identityDevice.registeredClientId) && Intrinsics.areEqual(this.registeredUserAgent, identityDevice.registeredUserAgent) && Intrinsics.areEqual(this.metadata, identityDevice.metadata) && Intrinsics.areEqual(this.expiresAt, identityDevice.expiresAt) && Intrinsics.areEqual(this.fingerprintId, identityDevice.fingerprintId) && Intrinsics.areEqual(this.profileIds, identityDevice.profileIds);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.archived) * 31) + this.brand.hashCode()) * 31;
        String str = this.browserName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.browserVersion;
        int iHashCode3 = (((((((((((((((((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.buildNumber.hashCode()) * 31) + this.category.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.family.hashCode()) * 31) + this.formFactor.hashCode()) * 31) + this.friendlyDeviceName.hashCode()) * 31) + this.manufacturer.hashCode()) * 31) + this.modelName.hashCode()) * 31) + this.modelNumber.hashCode()) * 31) + this.modifiedAt.hashCode()) * 31) + this.operatingSystem.hashCode()) * 31) + this.operatingSystemVersion.hashCode()) * 31) + this.platform.hashCode()) * 31;
        String str3 = this.registeredClientId;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.registeredUserAgent.hashCode()) * 31) + this.metadata.hashCode()) * 31;
        String str4 = this.expiresAt;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fingerprintId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<ProfileIdList> list = this.profileIds;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "IdentityDevice(archived=" + this.archived + ", brand=" + this.brand + ", browserName=" + this.browserName + ", browserVersion=" + this.browserVersion + ", buildNumber=" + this.buildNumber + ", category=" + this.category + ", createdAt=" + this.createdAt + ", deviceId=" + this.deviceId + ", family=" + this.family + ", formFactor=" + this.formFactor + ", friendlyDeviceName=" + this.friendlyDeviceName + ", manufacturer=" + this.manufacturer + ", modelName=" + this.modelName + ", modelNumber=" + this.modelNumber + ", modifiedAt=" + this.modifiedAt + ", operatingSystem=" + this.operatingSystem + ", operatingSystemVersion=" + this.operatingSystemVersion + ", platform=" + this.platform + ", registeredClientId=" + this.registeredClientId + ", registeredUserAgent=" + this.registeredUserAgent + ", metadata=" + this.metadata + ", expiresAt=" + this.expiresAt + ", fingerprintId=" + this.fingerprintId + ", profileIds=" + this.profileIds + ")";
    }

    public IdentityDevice(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, DeviceMetadata deviceMetadata, String str20, String str21, List<ProfileIdList> list) {
        Intrinsics.checkNotNullParameter(str, "brand");
        Intrinsics.checkNotNullParameter(str4, "buildNumber");
        Intrinsics.checkNotNullParameter(str5, "category");
        Intrinsics.checkNotNullParameter(str6, OneIDRecoveryContext.CREATED_AT);
        Intrinsics.checkNotNullParameter(str7, "deviceId");
        Intrinsics.checkNotNullParameter(str8, "family");
        Intrinsics.checkNotNullParameter(str9, "formFactor");
        Intrinsics.checkNotNullParameter(str10, "friendlyDeviceName");
        Intrinsics.checkNotNullParameter(str11, "manufacturer");
        Intrinsics.checkNotNullParameter(str12, "modelName");
        Intrinsics.checkNotNullParameter(str13, "modelNumber");
        Intrinsics.checkNotNullParameter(str14, "modifiedAt");
        Intrinsics.checkNotNullParameter(str15, "operatingSystem");
        Intrinsics.checkNotNullParameter(str16, "operatingSystemVersion");
        Intrinsics.checkNotNullParameter(str17, "platform");
        Intrinsics.checkNotNullParameter(str19, "registeredUserAgent");
        Intrinsics.checkNotNullParameter(deviceMetadata, "metadata");
        this.archived = z;
        this.brand = str;
        this.browserName = str2;
        this.browserVersion = str3;
        this.buildNumber = str4;
        this.category = str5;
        this.createdAt = str6;
        this.deviceId = str7;
        this.family = str8;
        this.formFactor = str9;
        this.friendlyDeviceName = str10;
        this.manufacturer = str11;
        this.modelName = str12;
        this.modelNumber = str13;
        this.modifiedAt = str14;
        this.operatingSystem = str15;
        this.operatingSystemVersion = str16;
        this.platform = str17;
        this.registeredClientId = str18;
        this.registeredUserAgent = str19;
        this.metadata = deviceMetadata;
        this.expiresAt = str20;
        this.fingerprintId = str21;
        this.profileIds = list;
    }

    public final boolean getArchived() {
        return this.archived;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getBrowserName() {
        return this.browserName;
    }

    public final String getBrowserVersion() {
        return this.browserVersion;
    }

    public final String getBuildNumber() {
        return this.buildNumber;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getFamily() {
        return this.family;
    }

    public final String getFormFactor() {
        return this.formFactor;
    }

    public final String getFriendlyDeviceName() {
        return this.friendlyDeviceName;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelNumber() {
        return this.modelNumber;
    }

    public final String getModifiedAt() {
        return this.modifiedAt;
    }

    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getRegisteredClientId() {
        return this.registeredClientId;
    }

    public final String getRegisteredUserAgent() {
        return this.registeredUserAgent;
    }

    public final DeviceMetadata getMetadata() {
        return this.metadata;
    }

    public final String getExpiresAt() {
        return this.expiresAt;
    }

    public final String getFingerprintId() {
        return this.fingerprintId;
    }

    public final List<ProfileIdList> getProfileIds() {
        return this.profileIds;
    }
}
