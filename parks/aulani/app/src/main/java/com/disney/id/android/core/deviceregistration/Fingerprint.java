package com.disney.id.android.core.deviceregistration;

import android.os.Build;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Fingerprint.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jç\u0001\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Y\u001a\u00020ZHÖ\u0001J\t\u0010[\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001b\"\u0004\b(\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u0010\u001dR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010\u001dR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001b\"\u0004\b<\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010\u001dR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001b\"\u0004\b@\u0010\u001dR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001b\"\u0004\bB\u0010\u001d¨\u0006\\"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "", "brand", "", "browserName", "browserVersion", "buildNumber", "family", "legacyOneIdDeviceId", "manufacturer", "metadata", "Lcom/disney/id/android/core/deviceregistration/Metadata;", "modelName", "modelNumber", "operatingSystem", "operatingSystemVersion", "osDeviceIds", "", "Lcom/disney/id/android/core/deviceregistration/OsDeviceId;", "platform", "profileId", "registeredClientId", "registeredUserAgent", "swid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/deviceregistration/Metadata;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "getBrowserName", "setBrowserName", "getBrowserVersion", "setBrowserVersion", "getBuildNumber", "setBuildNumber", "getFamily", "setFamily", "getLegacyOneIdDeviceId", "getManufacturer", "setManufacturer", "getMetadata", "()Lcom/disney/id/android/core/deviceregistration/Metadata;", "setMetadata", "(Lcom/disney/id/android/core/deviceregistration/Metadata;)V", "getModelName", "setModelName", "getModelNumber", "setModelNumber", "getOperatingSystem", "setOperatingSystem", "getOperatingSystemVersion", "setOperatingSystemVersion", "getOsDeviceIds", "()Ljava/util/List;", "setOsDeviceIds", "(Ljava/util/List;)V", "getPlatform", "setPlatform", "getProfileId", "setProfileId", "getRegisteredClientId", "setRegisteredClientId", "getRegisteredUserAgent", "setRegisteredUserAgent", "getSwid", "setSwid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Fingerprint {
    public static final int $stable = 8;
    private String brand;
    private String browserName;
    private String browserVersion;
    private String buildNumber;
    private String family;
    private final String legacyOneIdDeviceId;
    private String manufacturer;
    private Metadata metadata;
    private String modelName;
    private String modelNumber;
    private String operatingSystem;
    private String operatingSystemVersion;
    private List<OsDeviceId> osDeviceIds;
    private String platform;
    private String profileId;
    private String registeredClientId;
    private String registeredUserAgent;
    private String swid;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Fingerprint copy$default(Fingerprint fingerprint, String str, String str2, String str3, String str4, String str5, String str6, String str7, Metadata metadata, String str8, String str9, String str10, String str11, List list, String str12, String str13, String str14, String str15, String str16, int i, Object obj) {
        String str17;
        String str18;
        String str19 = (i & 1) != 0 ? fingerprint.brand : str;
        String str20 = (i & 2) != 0 ? fingerprint.browserName : str2;
        String str21 = (i & 4) != 0 ? fingerprint.browserVersion : str3;
        String str22 = (i & 8) != 0 ? fingerprint.buildNumber : str4;
        String str23 = (i & 16) != 0 ? fingerprint.family : str5;
        String str24 = (i & 32) != 0 ? fingerprint.legacyOneIdDeviceId : str6;
        String str25 = (i & 64) != 0 ? fingerprint.manufacturer : str7;
        Metadata metadata2 = (i & 128) != 0 ? fingerprint.metadata : metadata;
        String str26 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? fingerprint.modelName : str8;
        String str27 = (i & 512) != 0 ? fingerprint.modelNumber : str9;
        String str28 = (i & 1024) != 0 ? fingerprint.operatingSystem : str10;
        String str29 = (i & 2048) != 0 ? fingerprint.operatingSystemVersion : str11;
        List list2 = (i & 4096) != 0 ? fingerprint.osDeviceIds : list;
        String str30 = (i & 8192) != 0 ? fingerprint.platform : str12;
        String str31 = str19;
        String str32 = (i & 16384) != 0 ? fingerprint.profileId : str13;
        String str33 = (i & 32768) != 0 ? fingerprint.registeredClientId : str14;
        String str34 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? fingerprint.registeredUserAgent : str15;
        if ((i & 131072) != 0) {
            str18 = str34;
            str17 = fingerprint.swid;
        } else {
            str17 = str16;
            str18 = str34;
        }
        return fingerprint.copy(str31, str20, str21, str22, str23, str24, str25, metadata2, str26, str27, str28, str29, list2, str30, str32, str33, str18, str17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModelNumber() {
        return this.modelNumber;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    public final List<OsDeviceId> component13() {
        return this.osDeviceIds;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProfileId() {
        return this.profileId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRegisteredClientId() {
        return this.registeredClientId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getRegisteredUserAgent() {
        return this.registeredUserAgent;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrowserName() {
        return this.browserName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrowserVersion() {
        return this.browserVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFamily() {
        return this.family;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLegacyOneIdDeviceId() {
        return this.legacyOneIdDeviceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    public final Fingerprint copy(String brand, String browserName, String browserVersion, String buildNumber, String family, String legacyOneIdDeviceId, String manufacturer, Metadata metadata, String modelName, String modelNumber, String operatingSystem, String operatingSystemVersion, List<OsDeviceId> osDeviceIds, String platform, String profileId, String registeredClientId, String registeredUserAgent, String swid) {
        return new Fingerprint(brand, browserName, browserVersion, buildNumber, family, legacyOneIdDeviceId, manufacturer, metadata, modelName, modelNumber, operatingSystem, operatingSystemVersion, osDeviceIds, platform, profileId, registeredClientId, registeredUserAgent, swid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fingerprint)) {
            return false;
        }
        Fingerprint fingerprint = (Fingerprint) other;
        return Intrinsics.areEqual(this.brand, fingerprint.brand) && Intrinsics.areEqual(this.browserName, fingerprint.browserName) && Intrinsics.areEqual(this.browserVersion, fingerprint.browserVersion) && Intrinsics.areEqual(this.buildNumber, fingerprint.buildNumber) && Intrinsics.areEqual(this.family, fingerprint.family) && Intrinsics.areEqual(this.legacyOneIdDeviceId, fingerprint.legacyOneIdDeviceId) && Intrinsics.areEqual(this.manufacturer, fingerprint.manufacturer) && Intrinsics.areEqual(this.metadata, fingerprint.metadata) && Intrinsics.areEqual(this.modelName, fingerprint.modelName) && Intrinsics.areEqual(this.modelNumber, fingerprint.modelNumber) && Intrinsics.areEqual(this.operatingSystem, fingerprint.operatingSystem) && Intrinsics.areEqual(this.operatingSystemVersion, fingerprint.operatingSystemVersion) && Intrinsics.areEqual(this.osDeviceIds, fingerprint.osDeviceIds) && Intrinsics.areEqual(this.platform, fingerprint.platform) && Intrinsics.areEqual(this.profileId, fingerprint.profileId) && Intrinsics.areEqual(this.registeredClientId, fingerprint.registeredClientId) && Intrinsics.areEqual(this.registeredUserAgent, fingerprint.registeredUserAgent) && Intrinsics.areEqual(this.swid, fingerprint.swid);
    }

    public int hashCode() {
        String str = this.brand;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.browserName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.browserVersion;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buildNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.family;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.legacyOneIdDeviceId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.manufacturer;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Metadata metadata = this.metadata;
        int iHashCode8 = (iHashCode7 + (metadata == null ? 0 : metadata.hashCode())) * 31;
        String str8 = this.modelName;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.modelNumber;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.operatingSystem;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.operatingSystemVersion;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<OsDeviceId> list = this.osDeviceIds;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        String str12 = this.platform;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.profileId;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.registeredClientId;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.registeredUserAgent;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.swid;
        return iHashCode17 + (str16 != null ? str16.hashCode() : 0);
    }

    public String toString() {
        return "Fingerprint(brand=" + this.brand + ", browserName=" + this.browserName + ", browserVersion=" + this.browserVersion + ", buildNumber=" + this.buildNumber + ", family=" + this.family + ", legacyOneIdDeviceId=" + this.legacyOneIdDeviceId + ", manufacturer=" + this.manufacturer + ", metadata=" + this.metadata + ", modelName=" + this.modelName + ", modelNumber=" + this.modelNumber + ", operatingSystem=" + this.operatingSystem + ", operatingSystemVersion=" + this.operatingSystemVersion + ", osDeviceIds=" + this.osDeviceIds + ", platform=" + this.platform + ", profileId=" + this.profileId + ", registeredClientId=" + this.registeredClientId + ", registeredUserAgent=" + this.registeredUserAgent + ", swid=" + this.swid + ")";
    }

    public Fingerprint(String str, String str2, String str3, String str4, String str5, String str6, String str7, Metadata metadata, String str8, String str9, String str10, String str11, List<OsDeviceId> list, String str12, String str13, String str14, String str15, String str16) {
        this.brand = str;
        this.browserName = str2;
        this.browserVersion = str3;
        this.buildNumber = str4;
        this.family = str5;
        this.legacyOneIdDeviceId = str6;
        this.manufacturer = str7;
        this.metadata = metadata;
        this.modelName = str8;
        this.modelNumber = str9;
        this.operatingSystem = str10;
        this.operatingSystemVersion = str11;
        this.osDeviceIds = list;
        this.platform = str12;
        this.profileId = str13;
        this.registeredClientId = str14;
        this.registeredUserAgent = str15;
        this.swid = str16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Fingerprint(String str, String str2, String str3, String str4, String str5, String str6, String str7, Metadata metadata, String str8, String str9, String str10, String str11, List list, String str12, String str13, String str14, String str15, String str16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str17;
        String lowerCase;
        String str18;
        String str19;
        String str20;
        if ((i & 1) != 0) {
            String str21 = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(str21, "BRAND");
            String lowerCase2 = str21.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            str17 = lowerCase2;
        } else {
            str17 = str;
        }
        String str22 = (i & 2) != 0 ? Defaults.BROWSER_NAME : str2;
        String str23 = (i & 4) != 0 ? null : str3;
        String strValueOf = (i & 8) != 0 ? String.valueOf(Build.VERSION.SDK_INT) : str4;
        if ((i & 16) != 0) {
            lowerCase = Defaults.PLATFORM.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = str5;
        }
        if ((i & 64) != 0) {
            String str24 = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(str24, "MANUFACTURER");
            String lowerCase3 = str24.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            str18 = lowerCase3;
        } else {
            str18 = str7;
        }
        Metadata metadata2 = (i & 128) != 0 ? new Metadata(null, 1, null) : metadata;
        String str25 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? Build.MODEL : str8;
        String str26 = (i & 512) != 0 ? Build.MODEL : str9;
        if ((i & 1024) != 0) {
            String lowerCase4 = Defaults.PLATFORM.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            str19 = lowerCase4;
        } else {
            str19 = str10;
        }
        if ((i & 2048) != 0) {
            String str27 = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(str27, "RELEASE");
            String lowerCase5 = str27.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            str20 = lowerCase5;
        } else {
            str20 = str11;
        }
        this(str17, str22, str23, strValueOf, lowerCase, str6, str18, metadata2, str25, str26, str19, str20, (i & 4096) != 0 ? null : list, (i & 8192) != 0 ? Defaults.PLATFORM : str12, (i & 16384) != 0 ? null : str13, (32768 & i) != 0 ? null : str14, (65536 & i) != 0 ? Defaults.PLATFORM : str15, (i & 131072) != 0 ? null : str16);
    }

    public final String getBrand() {
        return this.brand;
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final String getBrowserName() {
        return this.browserName;
    }

    public final void setBrowserName(String str) {
        this.browserName = str;
    }

    public final String getBrowserVersion() {
        return this.browserVersion;
    }

    public final void setBrowserVersion(String str) {
        this.browserVersion = str;
    }

    public final String getBuildNumber() {
        return this.buildNumber;
    }

    public final void setBuildNumber(String str) {
        this.buildNumber = str;
    }

    public final String getFamily() {
        return this.family;
    }

    public final void setFamily(String str) {
        this.family = str;
    }

    public final String getLegacyOneIdDeviceId() {
        return this.legacyOneIdDeviceId;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final void setMetadata(Metadata metadata) {
        this.metadata = metadata;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final void setModelName(String str) {
        this.modelName = str;
    }

    public final String getModelNumber() {
        return this.modelNumber;
    }

    public final void setModelNumber(String str) {
        this.modelNumber = str;
    }

    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    public final void setOperatingSystem(String str) {
        this.operatingSystem = str;
    }

    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    public final void setOperatingSystemVersion(String str) {
        this.operatingSystemVersion = str;
    }

    public final List<OsDeviceId> getOsDeviceIds() {
        return this.osDeviceIds;
    }

    public final void setOsDeviceIds(List<OsDeviceId> list) {
        this.osDeviceIds = list;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final void setPlatform(String str) {
        this.platform = str;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final void setProfileId(String str) {
        this.profileId = str;
    }

    public final String getRegisteredClientId() {
        return this.registeredClientId;
    }

    public final void setRegisteredClientId(String str) {
        this.registeredClientId = str;
    }

    public final String getRegisteredUserAgent() {
        return this.registeredUserAgent;
    }

    public final void setRegisteredUserAgent(String str) {
        this.registeredUserAgent = str;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final void setSwid(String str) {
        this.swid = str;
    }
}
