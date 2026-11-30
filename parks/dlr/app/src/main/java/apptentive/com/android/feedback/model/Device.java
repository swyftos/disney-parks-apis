package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.model.payloads.DevicePayload;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import apptentive.com.android.feedback.utils.StreamSearcher;
import eb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e¢\u0006\u0002\u0010\u001fJ\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\t\u0010M\u001a\u00020\u001cHÆ\u0003J\t\u0010N\u001a\u00020\u001eHÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\u008d\u0002\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eHÆ\u0001J\u0013\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010Z\u001a\u00020\u0007HÖ\u0001J\r\u0010[\u001a\u00020\\H\u0000¢\u0006\u0002\b]J\b\u0010^\u001a\u00020\u0003H\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0016\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010!R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010!R\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010!¨\u0006_"}, d2 = {"Lapptentive/com/android/feedback/model/Device;", "", "osName", "", "osVersion", "osBuild", "osApiLevel", "", "manufacturer", "model", "board", "product", "brand", "cpu", "device", "uuid", "buildType", "buildId", "carrier", "currentCarrier", "networkType", "bootloaderVersion", "radioVersion", "localeCountryCode", "localeLanguageCode", "localeRaw", "utcOffset", "customData", "Lapptentive/com/android/feedback/model/CustomData;", "integrationConfig", "Lapptentive/com/android/feedback/model/IntegrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILapptentive/com/android/feedback/model/CustomData;Lapptentive/com/android/feedback/model/IntegrationConfig;)V", "getBoard", "()Ljava/lang/String;", "getBootloaderVersion", "getBrand", "getBuildId", "getBuildType", "getCarrier", "getCpu", "getCurrentCarrier", "getCustomData", "()Lapptentive/com/android/feedback/model/CustomData;", "getDevice", "getIntegrationConfig", "()Lapptentive/com/android/feedback/model/IntegrationConfig;", "getLocaleCountryCode", "getLocaleLanguageCode", "getLocaleRaw", "getManufacturer", "getModel", "getNetworkType", "getOsApiLevel", "()I", "getOsBuild", "getOsName", "getOsVersion", "getProduct", "getRadioVersion", "getUtcOffset", "getUuid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toDevicePayload", "Lapptentive/com/android/feedback/model/payloads/DevicePayload;", "toDevicePayload$apptentive_feedback_release", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Device {

    @NotNull
    private final String board;

    @Nullable
    private final String bootloaderVersion;

    @NotNull
    private final String brand;

    @NotNull
    private final String buildId;

    @NotNull
    private final String buildType;

    @Nullable
    private final String carrier;

    @NotNull
    private final String cpu;

    @Nullable
    private final String currentCarrier;

    @SensitiveDataKey
    @NotNull
    private final CustomData customData;

    @NotNull
    private final String device;

    @NotNull
    private final IntegrationConfig integrationConfig;

    @NotNull
    private final String localeCountryCode;

    @NotNull
    private final String localeLanguageCode;

    @NotNull
    private final String localeRaw;

    @NotNull
    private final String manufacturer;

    @NotNull
    private final String model;

    @Nullable
    private final String networkType;
    private final int osApiLevel;

    @NotNull
    private final String osBuild;

    @NotNull
    private final String osName;

    @NotNull
    private final String osVersion;

    @NotNull
    private final String product;

    @Nullable
    private final String radioVersion;
    private final int utcOffset;

    @NotNull
    private final String uuid;

    public Device(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, int i2, @NotNull CustomData customData, @NotNull IntegrationConfig integrationConfig) {
        Intrinsics.checkNotNullParameter(str, "osName");
        Intrinsics.checkNotNullParameter(str2, "osVersion");
        Intrinsics.checkNotNullParameter(str3, "osBuild");
        Intrinsics.checkNotNullParameter(str4, "manufacturer");
        Intrinsics.checkNotNullParameter(str5, "model");
        Intrinsics.checkNotNullParameter(str6, "board");
        Intrinsics.checkNotNullParameter(str7, "product");
        Intrinsics.checkNotNullParameter(str8, "brand");
        Intrinsics.checkNotNullParameter(str9, "cpu");
        Intrinsics.checkNotNullParameter(str10, "device");
        Intrinsics.checkNotNullParameter(str11, "uuid");
        Intrinsics.checkNotNullParameter(str12, "buildType");
        Intrinsics.checkNotNullParameter(str13, "buildId");
        Intrinsics.checkNotNullParameter(str19, "localeCountryCode");
        Intrinsics.checkNotNullParameter(str20, "localeLanguageCode");
        Intrinsics.checkNotNullParameter(str21, "localeRaw");
        Intrinsics.checkNotNullParameter(customData, "customData");
        Intrinsics.checkNotNullParameter(integrationConfig, "integrationConfig");
        this.osName = str;
        this.osVersion = str2;
        this.osBuild = str3;
        this.osApiLevel = i;
        this.manufacturer = str4;
        this.model = str5;
        this.board = str6;
        this.product = str7;
        this.brand = str8;
        this.cpu = str9;
        this.device = str10;
        this.uuid = str11;
        this.buildType = str12;
        this.buildId = str13;
        this.carrier = str14;
        this.currentCarrier = str15;
        this.networkType = str16;
        this.bootloaderVersion = str17;
        this.radioVersion = str18;
        this.localeCountryCode = str19;
        this.localeLanguageCode = str20;
        this.localeRaw = str21;
        this.utcOffset = i2;
        this.customData = customData;
        this.integrationConfig = integrationConfig;
    }

    public static /* synthetic */ Device copy$default(Device device, String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i2, CustomData customData, IntegrationConfig integrationConfig, int i3, Object obj) {
        IntegrationConfig integrationConfig2;
        CustomData customData2;
        String str22 = (i3 & 1) != 0 ? device.osName : str;
        String str23 = (i3 & 2) != 0 ? device.osVersion : str2;
        String str24 = (i3 & 4) != 0 ? device.osBuild : str3;
        int i4 = (i3 & 8) != 0 ? device.osApiLevel : i;
        String str25 = (i3 & 16) != 0 ? device.manufacturer : str4;
        String str26 = (i3 & 32) != 0 ? device.model : str5;
        String str27 = (i3 & 64) != 0 ? device.board : str6;
        String str28 = (i3 & 128) != 0 ? device.product : str7;
        String str29 = (i3 & 256) != 0 ? device.brand : str8;
        String str30 = (i3 & 512) != 0 ? device.cpu : str9;
        String str31 = (i3 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? device.device : str10;
        String str32 = (i3 & 2048) != 0 ? device.uuid : str11;
        String str33 = (i3 & 4096) != 0 ? device.buildType : str12;
        String str34 = (i3 & 8192) != 0 ? device.buildId : str13;
        String str35 = str22;
        String str36 = (i3 & 16384) != 0 ? device.carrier : str14;
        String str37 = (i3 & 32768) != 0 ? device.currentCarrier : str15;
        String str38 = (i3 & 65536) != 0 ? device.networkType : str16;
        String str39 = (i3 & 131072) != 0 ? device.bootloaderVersion : str17;
        String str40 = (i3 & 262144) != 0 ? device.radioVersion : str18;
        String str41 = (i3 & 524288) != 0 ? device.localeCountryCode : str19;
        String str42 = (i3 & 1048576) != 0 ? device.localeLanguageCode : str20;
        String str43 = (i3 & 2097152) != 0 ? device.localeRaw : str21;
        int i5 = (i3 & 4194304) != 0 ? device.utcOffset : i2;
        CustomData customData3 = (i3 & 8388608) != 0 ? device.customData : customData;
        if ((i3 & 16777216) != 0) {
            customData2 = customData3;
            integrationConfig2 = device.integrationConfig;
        } else {
            integrationConfig2 = integrationConfig;
            customData2 = customData3;
        }
        return device.copy(str35, str23, str24, i4, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str36, str37, str38, str39, str40, str41, str42, str43, i5, customData2, integrationConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOsName() {
        return this.osName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCpu() {
        return this.cpu;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBuildType() {
        return this.buildType;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBuildId() {
        return this.buildId;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCurrentCarrier() {
        return this.currentCarrier;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getNetworkType() {
        return this.networkType;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getBootloaderVersion() {
        return this.bootloaderVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRadioVersion() {
        return this.radioVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getLocaleCountryCode() {
        return this.localeCountryCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getLocaleLanguageCode() {
        return this.localeLanguageCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getLocaleRaw() {
        return this.localeRaw;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getUtcOffset() {
        return this.utcOffset;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final CustomData getCustomData() {
        return this.customData;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final IntegrationConfig getIntegrationConfig() {
        return this.integrationConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOsBuild() {
        return this.osBuild;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getOsApiLevel() {
        return this.osApiLevel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBoard() {
        return this.board;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final Device copy(@NotNull String osName, @NotNull String osVersion, @NotNull String osBuild, int osApiLevel, @NotNull String manufacturer, @NotNull String model, @NotNull String board, @NotNull String product, @NotNull String brand, @NotNull String cpu, @NotNull String device, @NotNull String uuid, @NotNull String buildType, @NotNull String buildId, @Nullable String carrier, @Nullable String currentCarrier, @Nullable String networkType, @Nullable String bootloaderVersion, @Nullable String radioVersion, @NotNull String localeCountryCode, @NotNull String localeLanguageCode, @NotNull String localeRaw, int utcOffset, @NotNull CustomData customData, @NotNull IntegrationConfig integrationConfig) {
        Intrinsics.checkNotNullParameter(osName, "osName");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(osBuild, "osBuild");
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(board, "board");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(cpu, "cpu");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildId, "buildId");
        Intrinsics.checkNotNullParameter(localeCountryCode, "localeCountryCode");
        Intrinsics.checkNotNullParameter(localeLanguageCode, "localeLanguageCode");
        Intrinsics.checkNotNullParameter(localeRaw, "localeRaw");
        Intrinsics.checkNotNullParameter(customData, "customData");
        Intrinsics.checkNotNullParameter(integrationConfig, "integrationConfig");
        return new Device(osName, osVersion, osBuild, osApiLevel, manufacturer, model, board, product, brand, cpu, device, uuid, buildType, buildId, carrier, currentCarrier, networkType, bootloaderVersion, radioVersion, localeCountryCode, localeLanguageCode, localeRaw, utcOffset, customData, integrationConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Device.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type apptentive.com.android.feedback.model.Device");
        Device device = (Device) other;
        return Intrinsics.areEqual(this.osName, device.osName) && Intrinsics.areEqual(this.osVersion, device.osVersion) && Intrinsics.areEqual(this.osBuild, device.osBuild) && this.osApiLevel == device.osApiLevel && Intrinsics.areEqual(this.manufacturer, device.manufacturer) && Intrinsics.areEqual(this.model, device.model) && Intrinsics.areEqual(this.board, device.board) && Intrinsics.areEqual(this.product, device.product) && Intrinsics.areEqual(this.brand, device.brand) && Intrinsics.areEqual(this.cpu, device.cpu) && Intrinsics.areEqual(this.device, device.device) && Intrinsics.areEqual(this.buildType, device.buildType) && Intrinsics.areEqual(this.buildId, device.buildId) && Intrinsics.areEqual(this.carrier, device.carrier) && Intrinsics.areEqual(this.currentCarrier, device.currentCarrier) && Intrinsics.areEqual(this.networkType, device.networkType) && Intrinsics.areEqual(this.bootloaderVersion, device.bootloaderVersion) && Intrinsics.areEqual(this.radioVersion, device.radioVersion) && Intrinsics.areEqual(this.localeCountryCode, device.localeCountryCode) && Intrinsics.areEqual(this.localeLanguageCode, device.localeLanguageCode) && Intrinsics.areEqual(this.localeRaw, device.localeRaw) && Intrinsics.areEqual(this.customData, device.customData) && Intrinsics.areEqual(this.integrationConfig, device.integrationConfig);
    }

    @NotNull
    public final String getBoard() {
        return this.board;
    }

    @Nullable
    public final String getBootloaderVersion() {
        return this.bootloaderVersion;
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final String getBuildId() {
        return this.buildId;
    }

    @NotNull
    public final String getBuildType() {
        return this.buildType;
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    @NotNull
    public final String getCpu() {
        return this.cpu;
    }

    @Nullable
    public final String getCurrentCarrier() {
        return this.currentCarrier;
    }

    @NotNull
    public final CustomData getCustomData() {
        return this.customData;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @NotNull
    public final IntegrationConfig getIntegrationConfig() {
        return this.integrationConfig;
    }

    @NotNull
    public final String getLocaleCountryCode() {
        return this.localeCountryCode;
    }

    @NotNull
    public final String getLocaleLanguageCode() {
        return this.localeLanguageCode;
    }

    @NotNull
    public final String getLocaleRaw() {
        return this.localeRaw;
    }

    @NotNull
    public final String getManufacturer() {
        return this.manufacturer;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @Nullable
    public final String getNetworkType() {
        return this.networkType;
    }

    public final int getOsApiLevel() {
        return this.osApiLevel;
    }

    @NotNull
    public final String getOsBuild() {
        return this.osBuild;
    }

    @NotNull
    public final String getOsName() {
        return this.osName;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    public final String getProduct() {
        return this.product;
    }

    @Nullable
    public final String getRadioVersion() {
        return this.radioVersion;
    }

    public final int getUtcOffset() {
        return this.utcOffset;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((this.osName.hashCode() * 31) + this.osVersion.hashCode()) * 31) + this.osBuild.hashCode()) * 31) + Integer.hashCode(this.osApiLevel)) * 31) + this.manufacturer.hashCode()) * 31) + this.model.hashCode()) * 31) + this.board.hashCode()) * 31) + this.product.hashCode()) * 31) + this.brand.hashCode()) * 31) + this.cpu.hashCode()) * 31) + this.device.hashCode()) * 31) + this.uuid.hashCode()) * 31) + this.buildType.hashCode()) * 31) + this.buildId.hashCode()) * 31;
        String str = this.carrier;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currentCarrier;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.networkType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bootloaderVersion;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.radioVersion;
        return ((((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.localeCountryCode.hashCode()) * 31) + this.localeLanguageCode.hashCode()) * 31) + this.localeRaw.hashCode()) * 31) + Integer.hashCode(this.utcOffset)) * 31) + this.customData.hashCode()) * 31) + this.integrationConfig.hashCode();
    }

    @NotNull
    public final DevicePayload toDevicePayload$apptentive_feedback_release() {
        return new DevicePayload(null, this.osName, this.osVersion, this.osBuild, String.valueOf(this.osApiLevel), this.manufacturer, this.model, this.board, this.product, this.brand, this.cpu, this.device, this.uuid, this.buildType, this.buildId, this.carrier, this.currentCarrier, this.networkType, this.bootloaderVersion, this.radioVersion, this.localeCountryCode, this.localeLanguageCode, this.localeRaw, this.customData.getContent(), this.integrationConfig.toPayload(), 1, null);
    }

    @NotNull
    public String toString() {
        return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(Device.class, a.a.d(this));
    }

    public /* synthetic */ Device(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i2, CustomData customData, IntegrationConfig integrationConfig, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, (i3 & 16384) != 0 ? null : str14, (32768 & i3) != 0 ? null : str15, (65536 & i3) != 0 ? null : str16, (131072 & i3) != 0 ? null : str17, (262144 & i3) != 0 ? null : str18, str19, str20, str21, i2, (8388608 & i3) != 0 ? new CustomData(null, 1, null) : customData, (i3 & 16777216) != 0 ? new IntegrationConfig(null, null, null, null, 15, null) : integrationConfig);
    }
}
