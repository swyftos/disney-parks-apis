package com.disney.id.android.core.deviceregistration;

import android.os.Build;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jß\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001c¨\u0006K"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/Fingerprint;", C4Constants.LogDomain.DEFAULT, "brand", C4Constants.LogDomain.DEFAULT, "browserName", "browserVersion", "buildNumber", "family", "legacyOneIdDeviceId", "manufacturer", "metadata", "Lcom/disney/id/android/core/deviceregistration/Metadata;", "modelName", "modelNumber", "operatingSystem", "operatingSystemVersion", "osDeviceIds", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/deviceregistration/OsDeviceId;", "platform", "profileId", "registeredClientId", "registeredUserAgent", "applicationRuntime", "deviceProfile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/deviceregistration/Metadata;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getBrowserName", "getBrowserVersion", "getBuildNumber", "getFamily", "getLegacyOneIdDeviceId", "getManufacturer", "getMetadata", "()Lcom/disney/id/android/core/deviceregistration/Metadata;", "getModelName", "getModelNumber", "getOperatingSystem", "getOperatingSystemVersion", "getOsDeviceIds", "()Ljava/util/List;", "getPlatform", "getProfileId", "getRegisteredClientId", "getRegisteredUserAgent", "getApplicationRuntime", "getDeviceProfile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Fingerprint {
    public static final int $stable = 8;

    @SerializedName("applicationRuntime")
    @Nullable
    private final String applicationRuntime;

    @SerializedName("brand")
    @NotNull
    private final String brand;

    @SerializedName("browserName")
    @Nullable
    private final String browserName;

    @SerializedName("browserVersion")
    @Nullable
    private final String browserVersion;

    @SerializedName("buildNumber")
    @NotNull
    private final String buildNumber;

    @SerializedName("deviceProfile")
    @Nullable
    private final String deviceProfile;

    @SerializedName("family")
    @NotNull
    private final String family;

    @SerializedName("legacyOneIdDeviceId")
    @Nullable
    private final String legacyOneIdDeviceId;

    @SerializedName("manufacturer")
    @Nullable
    private final String manufacturer;

    @SerializedName("metadata")
    @Nullable
    private final Metadata metadata;

    @SerializedName("modelName")
    @NotNull
    private final String modelName;

    @SerializedName("modelNumber")
    @NotNull
    private final String modelNumber;

    @SerializedName("operatingSystem")
    @NotNull
    private final String operatingSystem;

    @SerializedName("operatingSystemVersion")
    @NotNull
    private final String operatingSystemVersion;

    @SerializedName("osDeviceIds")
    @Nullable
    private final List<OsDeviceId> osDeviceIds;

    @SerializedName("platform")
    @NotNull
    private final String platform;

    @SerializedName("profileId")
    @Nullable
    private final String profileId;

    @SerializedName("registeredClientId")
    @NotNull
    private final String registeredClientId;

    @SerializedName("registeredUserAgent")
    @NotNull
    private final String registeredUserAgent;

    public Fingerprint(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable Metadata metadata, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @Nullable List<OsDeviceId> list, @NotNull String str12, @Nullable String str13, @NotNull String str14, @NotNull String str15, @Nullable String str16, @Nullable String str17) {
        Intrinsics.checkNotNullParameter(str, "brand");
        Intrinsics.checkNotNullParameter(str4, "buildNumber");
        Intrinsics.checkNotNullParameter(str5, "family");
        Intrinsics.checkNotNullParameter(str8, "modelName");
        Intrinsics.checkNotNullParameter(str9, "modelNumber");
        Intrinsics.checkNotNullParameter(str10, "operatingSystem");
        Intrinsics.checkNotNullParameter(str11, "operatingSystemVersion");
        Intrinsics.checkNotNullParameter(str12, "platform");
        Intrinsics.checkNotNullParameter(str14, "registeredClientId");
        Intrinsics.checkNotNullParameter(str15, "registeredUserAgent");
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
        this.applicationRuntime = str16;
        this.deviceProfile = str17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Fingerprint copy$default(Fingerprint fingerprint, String str, String str2, String str3, String str4, String str5, String str6, String str7, Metadata metadata, String str8, String str9, String str10, String str11, List list, String str12, String str13, String str14, String str15, String str16, String str17, int i, Object obj) {
        String str18;
        String str19;
        String str20 = (i & 1) != 0 ? fingerprint.brand : str;
        String str21 = (i & 2) != 0 ? fingerprint.browserName : str2;
        String str22 = (i & 4) != 0 ? fingerprint.browserVersion : str3;
        String str23 = (i & 8) != 0 ? fingerprint.buildNumber : str4;
        String str24 = (i & 16) != 0 ? fingerprint.family : str5;
        String str25 = (i & 32) != 0 ? fingerprint.legacyOneIdDeviceId : str6;
        String str26 = (i & 64) != 0 ? fingerprint.manufacturer : str7;
        Metadata metadata2 = (i & 128) != 0 ? fingerprint.metadata : metadata;
        String str27 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? fingerprint.modelName : str8;
        String str28 = (i & 512) != 0 ? fingerprint.modelNumber : str9;
        String str29 = (i & 1024) != 0 ? fingerprint.operatingSystem : str10;
        String str30 = (i & 2048) != 0 ? fingerprint.operatingSystemVersion : str11;
        List list2 = (i & C4Constants.DocumentFlags.EXISTS) != 0 ? fingerprint.osDeviceIds : list;
        String str31 = (i & 8192) != 0 ? fingerprint.platform : str12;
        String str32 = str20;
        String str33 = (i & 16384) != 0 ? fingerprint.profileId : str13;
        String str34 = (i & 32768) != 0 ? fingerprint.registeredClientId : str14;
        String str35 = (i & 65536) != 0 ? fingerprint.registeredUserAgent : str15;
        String str36 = (i & 131072) != 0 ? fingerprint.applicationRuntime : str16;
        if ((i & 262144) != 0) {
            str19 = str36;
            str18 = fingerprint.deviceProfile;
        } else {
            str18 = str17;
            str19 = str36;
        }
        return fingerprint.copy(str32, str21, str22, str23, str24, str25, str26, metadata2, str27, str28, str29, str30, list2, str31, str33, str34, str35, str19, str18);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getModelNumber() {
        return this.modelNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    @Nullable
    public final List<OsDeviceId> component13() {
        return this.osDeviceIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProfileId() {
        return this.profileId;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRegisteredClientId() {
        return this.registeredClientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getRegisteredUserAgent() {
        return this.registeredUserAgent;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getApplicationRuntime() {
        return this.applicationRuntime;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDeviceProfile() {
        return this.deviceProfile;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrowserName() {
        return this.browserName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrowserVersion() {
        return this.browserVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFamily() {
        return this.family;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLegacyOneIdDeviceId() {
        return this.legacyOneIdDeviceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    @NotNull
    public final Fingerprint copy(@NotNull String brand, @Nullable String browserName, @Nullable String browserVersion, @NotNull String buildNumber, @NotNull String family, @Nullable String legacyOneIdDeviceId, @Nullable String manufacturer, @Nullable Metadata metadata, @NotNull String modelName, @NotNull String modelNumber, @NotNull String operatingSystem, @NotNull String operatingSystemVersion, @Nullable List<OsDeviceId> osDeviceIds, @NotNull String platform, @Nullable String profileId, @NotNull String registeredClientId, @NotNull String registeredUserAgent, @Nullable String applicationRuntime, @Nullable String deviceProfile) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(buildNumber, "buildNumber");
        Intrinsics.checkNotNullParameter(family, "family");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelNumber, "modelNumber");
        Intrinsics.checkNotNullParameter(operatingSystem, "operatingSystem");
        Intrinsics.checkNotNullParameter(operatingSystemVersion, "operatingSystemVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(registeredClientId, "registeredClientId");
        Intrinsics.checkNotNullParameter(registeredUserAgent, "registeredUserAgent");
        return new Fingerprint(brand, browserName, browserVersion, buildNumber, family, legacyOneIdDeviceId, manufacturer, metadata, modelName, modelNumber, operatingSystem, operatingSystemVersion, osDeviceIds, platform, profileId, registeredClientId, registeredUserAgent, applicationRuntime, deviceProfile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fingerprint)) {
            return false;
        }
        Fingerprint fingerprint = (Fingerprint) other;
        return Intrinsics.areEqual(this.brand, fingerprint.brand) && Intrinsics.areEqual(this.browserName, fingerprint.browserName) && Intrinsics.areEqual(this.browserVersion, fingerprint.browserVersion) && Intrinsics.areEqual(this.buildNumber, fingerprint.buildNumber) && Intrinsics.areEqual(this.family, fingerprint.family) && Intrinsics.areEqual(this.legacyOneIdDeviceId, fingerprint.legacyOneIdDeviceId) && Intrinsics.areEqual(this.manufacturer, fingerprint.manufacturer) && Intrinsics.areEqual(this.metadata, fingerprint.metadata) && Intrinsics.areEqual(this.modelName, fingerprint.modelName) && Intrinsics.areEqual(this.modelNumber, fingerprint.modelNumber) && Intrinsics.areEqual(this.operatingSystem, fingerprint.operatingSystem) && Intrinsics.areEqual(this.operatingSystemVersion, fingerprint.operatingSystemVersion) && Intrinsics.areEqual(this.osDeviceIds, fingerprint.osDeviceIds) && Intrinsics.areEqual(this.platform, fingerprint.platform) && Intrinsics.areEqual(this.profileId, fingerprint.profileId) && Intrinsics.areEqual(this.registeredClientId, fingerprint.registeredClientId) && Intrinsics.areEqual(this.registeredUserAgent, fingerprint.registeredUserAgent) && Intrinsics.areEqual(this.applicationRuntime, fingerprint.applicationRuntime) && Intrinsics.areEqual(this.deviceProfile, fingerprint.deviceProfile);
    }

    @Nullable
    public final String getApplicationRuntime() {
        return this.applicationRuntime;
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @Nullable
    public final String getBrowserName() {
        return this.browserName;
    }

    @Nullable
    public final String getBrowserVersion() {
        return this.browserVersion;
    }

    @NotNull
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    @Nullable
    public final String getDeviceProfile() {
        return this.deviceProfile;
    }

    @NotNull
    public final String getFamily() {
        return this.family;
    }

    @Nullable
    public final String getLegacyOneIdDeviceId() {
        return this.legacyOneIdDeviceId;
    }

    @Nullable
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @Nullable
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getModelName() {
        return this.modelName;
    }

    @NotNull
    public final String getModelNumber() {
        return this.modelNumber;
    }

    @NotNull
    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    @NotNull
    public final String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    @Nullable
    public final List<OsDeviceId> getOsDeviceIds() {
        return this.osDeviceIds;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    @NotNull
    public final String getRegisteredClientId() {
        return this.registeredClientId;
    }

    @NotNull
    public final String getRegisteredUserAgent() {
        return this.registeredUserAgent;
    }

    public int hashCode() {
        int iHashCode = this.brand.hashCode() * 31;
        String str = this.browserName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.browserVersion;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.buildNumber.hashCode()) * 31) + this.family.hashCode()) * 31;
        String str3 = this.legacyOneIdDeviceId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.manufacturer;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Metadata metadata = this.metadata;
        int iHashCode6 = (((((((((iHashCode5 + (metadata == null ? 0 : metadata.hashCode())) * 31) + this.modelName.hashCode()) * 31) + this.modelNumber.hashCode()) * 31) + this.operatingSystem.hashCode()) * 31) + this.operatingSystemVersion.hashCode()) * 31;
        List<OsDeviceId> list = this.osDeviceIds;
        int iHashCode7 = (((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.platform.hashCode()) * 31;
        String str5 = this.profileId;
        int iHashCode8 = (((((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.registeredClientId.hashCode()) * 31) + this.registeredUserAgent.hashCode()) * 31;
        String str6 = this.applicationRuntime;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceProfile;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Fingerprint(brand=" + this.brand + ", browserName=" + this.browserName + ", browserVersion=" + this.browserVersion + ", buildNumber=" + this.buildNumber + ", family=" + this.family + ", legacyOneIdDeviceId=" + this.legacyOneIdDeviceId + ", manufacturer=" + this.manufacturer + ", metadata=" + this.metadata + ", modelName=" + this.modelName + ", modelNumber=" + this.modelNumber + ", operatingSystem=" + this.operatingSystem + ", operatingSystemVersion=" + this.operatingSystemVersion + ", osDeviceIds=" + this.osDeviceIds + ", platform=" + this.platform + ", profileId=" + this.profileId + ", registeredClientId=" + this.registeredClientId + ", registeredUserAgent=" + this.registeredUserAgent + ", applicationRuntime=" + this.applicationRuntime + ", deviceProfile=" + this.deviceProfile + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Fingerprint(String str, String str2, String str3, String str4, String str5, String str6, String str7, Metadata metadata, String str8, String str9, String str10, String str11, List list, String str12, String str13, String str14, String str15, String str16, String str17, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str18;
        String lowerCase;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        if ((i & 1) != 0) {
            String str24 = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(str24, "BRAND");
            String lowerCase2 = str24.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            str18 = lowerCase2;
        } else {
            str18 = str;
        }
        String str25 = (i & 2) != 0 ? Defaults.BROWSER_NAME : str2;
        String str26 = (i & 4) != 0 ? null : str3;
        String strValueOf = (i & 8) != 0 ? String.valueOf(Build.VERSION.SDK_INT) : str4;
        if ((i & 16) != 0) {
            lowerCase = Defaults.PLATFORM.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = str5;
        }
        if ((i & 64) != 0) {
            String str27 = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(str27, "MANUFACTURER");
            String lowerCase3 = str27.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            str19 = lowerCase3;
        } else {
            str19 = str7;
        }
        Metadata metadata2 = (i & 128) != 0 ? new Metadata(false, 1, null) : metadata;
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            str20 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str20, "MODEL");
        } else {
            str20 = str8;
        }
        if ((i & 512) != 0) {
            str21 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str21, "MODEL");
        } else {
            str21 = str9;
        }
        if ((i & 1024) != 0) {
            String lowerCase4 = Defaults.PLATFORM.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            str22 = lowerCase4;
        } else {
            str22 = str10;
        }
        if ((i & 2048) != 0) {
            String str28 = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(str28, "RELEASE");
            String lowerCase5 = str28.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            str23 = lowerCase5;
        } else {
            str23 = str11;
        }
        this(str18, str25, str26, strValueOf, lowerCase, str6, str19, metadata2, str20, str21, str22, str23, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? null : list, (i & 8192) != 0 ? Defaults.PLATFORM : str12, (i & 16384) != 0 ? null : str13, str14, (65536 & i) != 0 ? Defaults.PLATFORM : str15, (131072 & i) != 0 ? null : str16, (i & 262144) != 0 ? null : str17);
    }
}
