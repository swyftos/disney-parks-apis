package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.SensitiveDataKey;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import eb.a;
import fb.n;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0000\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a\u0012\u0018\b\u0002\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010$J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u0010$R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010$R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b3\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b4\u0010$R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b5\u0010$R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b6\u0010$R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b7\u0010$R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b8\u0010$R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b9\u0010$R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b:\u0010$R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b;\u0010$R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b<\u0010$R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b=\u0010$R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b>\u0010$R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b?\u0010$R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b@\u0010$R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\bA\u0010$R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\bB\u0010$R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\bC\u0010$R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\bD\u0010$R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\bE\u0010$R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\bF\u0010$R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\bG\u0010$R*\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010H\u001a\u0004\bI\u0010JR*\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010H\u001a\u0004\bK\u0010J¨\u0006L"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/DevicePayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "", "nonce", "osName", "osVersion", "osBuild", "osApiLevel", "manufacturer", "model", "board", "product", "brand", "cpu", "device", "uuid", "buildType", "buildId", "carrier", "currentCarrier", "networkType", "bootloaderVersion", "radioVersion", "localeCountryCode", "localeLanguageCode", "localeRaw", "", "", "customData", "integrationConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "Lapptentive/com/android/feedback/payload/PayloadType;", "getPayloadType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "getJsonContainer", "()Ljava/lang/String;", "Lbb/n;", "getHttpMethod", "()Lbb/n;", "getHttpPath", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOsName", "getOsVersion", "getOsBuild", "getOsApiLevel", "getManufacturer", "getModel", "getBoard", "getProduct", "getBrand", "getCpu", "getDevice", "getUuid", "getBuildType", "getBuildId", "getCarrier", "getCurrentCarrier", "getNetworkType", "getBootloaderVersion", "getRadioVersion", "getLocaleCountryCode", "getLocaleLanguageCode", "getLocaleRaw", "Ljava/util/Map;", "getCustomData", "()Ljava/util/Map;", "getIntegrationConfig", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DevicePayload extends ConversationPayload {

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
    @Nullable
    private final Map<String, Object> customData;

    @NotNull
    private final String device;

    @SensitiveDataKey
    @Nullable
    private final Map<String, Object> integrationConfig;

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

    @NotNull
    private final String osApiLevel;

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

    @NotNull
    private final String uuid;

    public /* synthetic */ DevicePayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? n.a() : str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? null : str17, (i & 131072) != 0 ? null : str18, (i & 262144) != 0 ? null : str19, (i & 524288) != 0 ? null : str20, str21, str22, str23, (i & 8388608) != 0 ? null : map, (i & 16777216) != 0 ? null : map2);
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicePayload)) {
            return false;
        }
        DevicePayload devicePayload = (DevicePayload) other;
        return Intrinsics.areEqual(this.osName, devicePayload.osName) && Intrinsics.areEqual(this.osVersion, devicePayload.osVersion) && Intrinsics.areEqual(this.osBuild, devicePayload.osBuild) && Intrinsics.areEqual(this.osApiLevel, devicePayload.osApiLevel) && Intrinsics.areEqual(this.manufacturer, devicePayload.manufacturer) && Intrinsics.areEqual(this.model, devicePayload.model) && Intrinsics.areEqual(this.board, devicePayload.board) && Intrinsics.areEqual(this.product, devicePayload.product) && Intrinsics.areEqual(this.brand, devicePayload.brand) && Intrinsics.areEqual(this.cpu, devicePayload.cpu) && Intrinsics.areEqual(this.device, devicePayload.device) && Intrinsics.areEqual(this.uuid, devicePayload.uuid) && Intrinsics.areEqual(this.buildType, devicePayload.buildType) && Intrinsics.areEqual(this.buildId, devicePayload.buildId) && Intrinsics.areEqual(this.carrier, devicePayload.carrier) && Intrinsics.areEqual(this.currentCarrier, devicePayload.currentCarrier) && Intrinsics.areEqual(this.networkType, devicePayload.networkType) && Intrinsics.areEqual(this.bootloaderVersion, devicePayload.bootloaderVersion) && Intrinsics.areEqual(this.radioVersion, devicePayload.radioVersion) && Intrinsics.areEqual(this.localeCountryCode, devicePayload.localeCountryCode) && Intrinsics.areEqual(this.localeLanguageCode, devicePayload.localeLanguageCode) && Intrinsics.areEqual(this.localeRaw, devicePayload.localeRaw) && Intrinsics.areEqual(this.customData, devicePayload.customData) && Intrinsics.areEqual(this.integrationConfig, devicePayload.integrationConfig);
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

    @Nullable
    public final Map<String, Object> getCustomData() {
        return this.customData;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected bb.n getHttpMethod() {
        return bb.n.PUT;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("device");
    }

    @Nullable
    public final Map<String, Object> getIntegrationConfig() {
        return this.integrationConfig;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getJsonContainer() {
        return "device";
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

    @NotNull
    public final String getOsApiLevel() {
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

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected PayloadType getPayloadType() {
        return PayloadType.Device;
    }

    @NotNull
    public final String getProduct() {
        return this.product;
    }

    @Nullable
    public final String getRadioVersion() {
        return this.radioVersion;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((super.hashCode() * 31) + this.osName.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.osBuild.hashCode()) * 31) + this.osApiLevel.hashCode()) * 31) + this.manufacturer.hashCode()) * 31) + this.model.hashCode()) * 31) + this.board.hashCode()) * 31) + this.product.hashCode()) * 31) + this.brand.hashCode()) * 31) + this.cpu.hashCode()) * 31) + this.device.hashCode()) * 31) + this.uuid.hashCode()) * 31) + this.buildType.hashCode()) * 31) + this.buildId.hashCode()) * 31;
        String str = this.carrier;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.currentCarrier;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.networkType;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.bootloaderVersion;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.radioVersion;
        int iHashCode6 = (((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.localeCountryCode.hashCode()) * 31) + this.localeLanguageCode.hashCode()) * 31) + this.localeRaw.hashCode()) * 31;
        Map<String, Object> map = this.customData;
        int iHashCode7 = (iHashCode6 + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, Object> map2 = this.integrationConfig;
        return iHashCode7 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(DevicePayload.class, a.a.d(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2) {
        super(str, null, 0.0d, 0, 14, null);
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "osName");
        Intrinsics.checkNotNullParameter(str3, "osVersion");
        Intrinsics.checkNotNullParameter(str4, "osBuild");
        Intrinsics.checkNotNullParameter(str5, "osApiLevel");
        Intrinsics.checkNotNullParameter(str6, "manufacturer");
        Intrinsics.checkNotNullParameter(str7, "model");
        Intrinsics.checkNotNullParameter(str8, "board");
        Intrinsics.checkNotNullParameter(str9, "product");
        Intrinsics.checkNotNullParameter(str10, "brand");
        Intrinsics.checkNotNullParameter(str11, "cpu");
        Intrinsics.checkNotNullParameter(str12, "device");
        Intrinsics.checkNotNullParameter(str13, "uuid");
        Intrinsics.checkNotNullParameter(str14, "buildType");
        Intrinsics.checkNotNullParameter(str15, "buildId");
        Intrinsics.checkNotNullParameter(str21, "localeCountryCode");
        Intrinsics.checkNotNullParameter(str22, "localeLanguageCode");
        Intrinsics.checkNotNullParameter(str23, "localeRaw");
        this.osName = str2;
        this.osVersion = str3;
        this.osBuild = str4;
        this.osApiLevel = str5;
        this.manufacturer = str6;
        this.model = str7;
        this.board = str8;
        this.product = str9;
        this.brand = str10;
        this.cpu = str11;
        this.device = str12;
        this.uuid = str13;
        this.buildType = str14;
        this.buildId = str15;
        this.carrier = str16;
        this.currentCarrier = str17;
        this.networkType = str18;
        this.bootloaderVersion = str19;
        this.radioVersion = str20;
        this.localeCountryCode = str21;
        this.localeLanguageCode = str22;
        this.localeRaw = str23;
        this.customData = map;
        this.integrationConfig = map2;
    }
}
