package apptentive.com.android.feedback.backend;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.model.Device;
import fb.n;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0003\u0018\u0000 =2\u00020\u0001:\u0001=Bï\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0002\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R!\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010!R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010!¨\u0006>"}, d2 = {"Lapptentive/com/android/feedback/backend/DeviceRequestData;", "", "nonce", "", "uuid", "osName", "osVersion", "osBuild", "osApiLevel", "manufacturer", "model", "board", "product", "brand", "cpu", "device", "carrier", "currentCarrier", "networkType", "buildType", "buildId", "bootloaderVersion", "radioVersion", "localeCountryCode", "localeLanguageCode", "localeRaw", "utcOffset", "customData", "", "integrationConfig", "Lapptentive/com/android/feedback/backend/IntegrationConfigRequestData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lapptentive/com/android/feedback/backend/IntegrationConfigRequestData;)V", "getBoard", "()Ljava/lang/String;", "getBootloaderVersion", "getBrand", "getBuildId", "getBuildType", "getCarrier", "getCpu", "getCurrentCarrier", "getCustomData", "()Ljava/util/Map;", "getDevice", "getIntegrationConfig", "()Lapptentive/com/android/feedback/backend/IntegrationConfigRequestData;", "getLocaleCountryCode", "getLocaleLanguageCode", "getLocaleRaw", "getManufacturer", "getModel", "getNetworkType", "getNonce", "getOsApiLevel", "getOsBuild", "getOsName", "getOsVersion", "getProduct", "getRadioVersion", "getUtcOffset", "getUuid", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class DeviceRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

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

    @Nullable
    private final Map<String, Object> customData;

    @NotNull
    private final String device;

    @NotNull
    private final IntegrationConfigRequestData integrationConfig;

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
    private final String nonce;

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
    private final String utcOffset;

    @NotNull
    private final String uuid;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/backend/DeviceRequestData$Companion;", "", "()V", "from", "Lapptentive/com/android/feedback/backend/DeviceRequestData;", "device", "Lapptentive/com/android/feedback/model/Device;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceRequestData from(@NotNull Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            return new DeviceRequestData(n.a(), device.getUuid(), device.getOsName(), device.getOsVersion(), device.getOsBuild(), String.valueOf(device.getOsApiLevel()), device.getManufacturer(), device.getModel(), device.getBoard(), device.getProduct(), device.getBrand(), device.getCpu(), device.getDevice(), device.getCarrier(), device.getCurrentCarrier(), device.getNetworkType(), device.getBuildType(), device.getBuildId(), device.getBootloaderVersion(), device.getRadioVersion(), device.getLocaleCountryCode(), device.getLocaleLanguageCode(), device.getLocaleRaw(), String.valueOf(device.getUtcOffset()), device.getCustomData().getContent(), IntegrationConfigRequestData.INSTANCE.from(device.getIntegrationConfig()));
        }

        private Companion() {
        }
    }

    public DeviceRequestData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @NotNull String str17, @NotNull String str18, @Nullable String str19, @Nullable String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @NotNull String str24, @Nullable Map<String, ? extends Object> map, @NotNull IntegrationConfigRequestData integrationConfigRequestData) {
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "uuid");
        Intrinsics.checkNotNullParameter(str3, "osName");
        Intrinsics.checkNotNullParameter(str4, "osVersion");
        Intrinsics.checkNotNullParameter(str5, "osBuild");
        Intrinsics.checkNotNullParameter(str6, "osApiLevel");
        Intrinsics.checkNotNullParameter(str7, "manufacturer");
        Intrinsics.checkNotNullParameter(str8, "model");
        Intrinsics.checkNotNullParameter(str9, "board");
        Intrinsics.checkNotNullParameter(str10, "product");
        Intrinsics.checkNotNullParameter(str11, "brand");
        Intrinsics.checkNotNullParameter(str12, "cpu");
        Intrinsics.checkNotNullParameter(str13, "device");
        Intrinsics.checkNotNullParameter(str17, "buildType");
        Intrinsics.checkNotNullParameter(str18, "buildId");
        Intrinsics.checkNotNullParameter(str21, "localeCountryCode");
        Intrinsics.checkNotNullParameter(str22, "localeLanguageCode");
        Intrinsics.checkNotNullParameter(str23, "localeRaw");
        Intrinsics.checkNotNullParameter(str24, "utcOffset");
        Intrinsics.checkNotNullParameter(integrationConfigRequestData, "integrationConfig");
        this.nonce = str;
        this.uuid = str2;
        this.osName = str3;
        this.osVersion = str4;
        this.osBuild = str5;
        this.osApiLevel = str6;
        this.manufacturer = str7;
        this.model = str8;
        this.board = str9;
        this.product = str10;
        this.brand = str11;
        this.cpu = str12;
        this.device = str13;
        this.carrier = str14;
        this.currentCarrier = str15;
        this.networkType = str16;
        this.buildType = str17;
        this.buildId = str18;
        this.bootloaderVersion = str19;
        this.radioVersion = str20;
        this.localeCountryCode = str21;
        this.localeLanguageCode = str22;
        this.localeRaw = str23;
        this.utcOffset = str24;
        this.customData = map;
        this.integrationConfig = integrationConfigRequestData;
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

    @NotNull
    public final IntegrationConfigRequestData getIntegrationConfig() {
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

    @NotNull
    public final String getNonce() {
        return this.nonce;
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

    @NotNull
    public final String getProduct() {
        return this.product;
    }

    @Nullable
    public final String getRadioVersion() {
        return this.radioVersion;
    }

    @NotNull
    public final String getUtcOffset() {
        return this.utcOffset;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }
}
