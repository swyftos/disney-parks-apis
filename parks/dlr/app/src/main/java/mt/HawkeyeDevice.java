package mt;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: mt.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001f\"\u000e'%B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJD\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lmt/b;", StringUtils.EMPTY, StringUtils.EMPTY, "vid", "Lmt/e;", "deviceType", "Lmt/b$d;", "properties", "Lmt/b$c;", "hardwareInfo", "Lmt/b$e;", "versions", "<init>", "(Ljava/lang/String;Lmt/e;Lmt/b$d;Lmt/b$c;Lmt/b$e;)V", "a", "(Ljava/lang/String;Lmt/e;Lmt/b$d;Lmt/b$c;Lmt/b$e;)Lmt/b;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Lmt/e;", "getDeviceType", "()Lmt/e;", "Lmt/b$d;", "d", "()Lmt/b$d;", "Lmt/b$c;", "c", "()Lmt/b$c;", "Lmt/b$e;", "e", "()Lmt/b$e;", "b", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeDevice {

    @NotNull
    private final e deviceType;

    @NotNull
    private final HardwareInfo hardwareInfo;

    @NotNull
    private final Properties properties;

    @NotNull
    private final Versions versions;

    @Nullable
    private final String vid;

    /* JADX INFO: renamed from: mt.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lmt/b$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Unknown", "Connecting", "Connected", "Disconnected", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0103b {
        Unknown,
        Connecting,
        Connected,
        Disconnected;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0103b> getEntries() {
            return $ENTRIES;
        }
    }

    public HawkeyeDevice(@Nullable String str, @NotNull e eVar, @NotNull Properties properties, @NotNull HardwareInfo hardwareInfo, @NotNull Versions versions) {
        Intrinsics.checkNotNullParameter(eVar, "deviceType");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(hardwareInfo, "hardwareInfo");
        Intrinsics.checkNotNullParameter(versions, "versions");
        this.vid = str;
        this.deviceType = eVar;
        this.properties = properties;
        this.hardwareInfo = hardwareInfo;
        this.versions = versions;
    }

    public static /* synthetic */ HawkeyeDevice b(HawkeyeDevice hawkeyeDevice, String str, e eVar, Properties properties, HardwareInfo hardwareInfo, Versions versions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hawkeyeDevice.vid;
        }
        if ((i & 2) != 0) {
            eVar = hawkeyeDevice.deviceType;
        }
        if ((i & 4) != 0) {
            properties = hawkeyeDevice.properties;
        }
        if ((i & 8) != 0) {
            hardwareInfo = hawkeyeDevice.hardwareInfo;
        }
        if ((i & 16) != 0) {
            versions = hawkeyeDevice.versions;
        }
        Versions versions2 = versions;
        Properties properties2 = properties;
        return hawkeyeDevice.a(str, eVar, properties2, hardwareInfo, versions2);
    }

    @NotNull
    public final HawkeyeDevice a(@Nullable String vid, @NotNull e deviceType, @NotNull Properties properties, @NotNull HardwareInfo hardwareInfo, @NotNull Versions versions) {
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(hardwareInfo, "hardwareInfo");
        Intrinsics.checkNotNullParameter(versions, "versions");
        return new HawkeyeDevice(vid, deviceType, properties, hardwareInfo, versions);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HardwareInfo getHardwareInfo() {
        return this.hardwareInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Properties getProperties() {
        return this.properties;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Versions getVersions() {
        return this.versions;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeDevice)) {
            return false;
        }
        HawkeyeDevice hawkeyeDevice = (HawkeyeDevice) other;
        return Intrinsics.areEqual(this.vid, hawkeyeDevice.vid) && this.deviceType == hawkeyeDevice.deviceType && Intrinsics.areEqual(this.properties, hawkeyeDevice.properties) && Intrinsics.areEqual(this.hardwareInfo, hawkeyeDevice.hardwareInfo) && Intrinsics.areEqual(this.versions, hawkeyeDevice.versions);
    }

    public int hashCode() {
        String str = this.vid;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.hardwareInfo.hashCode()) * 31) + this.versions.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeDevice(vid=" + this.vid + ", deviceType=" + this.deviceType + ", properties=" + this.properties + ", hardwareInfo=" + this.hardwareInfo + ", versions=" + this.versions + ")";
    }

    /* JADX INFO: renamed from: mt.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lmt/b$a;", StringUtils.EMPTY, StringUtils.EMPTY, "percentageCharged", StringUtils.EMPTY, "isCharging", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getPercentageCharged", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BatteryStatus {

        @Nullable
        private final Boolean isCharging;

        @Nullable
        private final Integer percentageCharged;

        public BatteryStatus(@Nullable Integer num, @Nullable Boolean bool) {
            this.percentageCharged = num;
            this.isCharging = bool;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BatteryStatus)) {
                return false;
            }
            BatteryStatus batteryStatus = (BatteryStatus) other;
            return Intrinsics.areEqual(this.percentageCharged, batteryStatus.percentageCharged) && Intrinsics.areEqual(this.isCharging, batteryStatus.isCharging);
        }

        public int hashCode() {
            Integer num = this.percentageCharged;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Boolean bool = this.isCharging;
            return iHashCode + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BatteryStatus(percentageCharged=" + this.percentageCharged + ", isCharging=" + this.isCharging + ")";
        }

        public /* synthetic */ BatteryStatus(Integer num, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool);
        }
    }

    /* JADX INFO: renamed from: mt.b$e, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lmt/b$e;", StringUtils.EMPTY, StringUtils.EMPTY, "firmwareVersion", "assetLibraryVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Versions {

        @Nullable
        private final String assetLibraryVersion;

        @Nullable
        private final String firmwareVersion;

        public Versions(@Nullable String str, @Nullable String str2) {
            this.firmwareVersion = str;
            this.assetLibraryVersion = str2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetLibraryVersion() {
            return this.assetLibraryVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFirmwareVersion() {
            return this.firmwareVersion;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Versions)) {
                return false;
            }
            Versions versions = (Versions) other;
            return Intrinsics.areEqual(this.firmwareVersion, versions.firmwareVersion) && Intrinsics.areEqual(this.assetLibraryVersion, versions.assetLibraryVersion);
        }

        public int hashCode() {
            String str = this.firmwareVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.assetLibraryVersion;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Versions(firmwareVersion=" + this.firmwareVersion + ", assetLibraryVersion=" + this.assetLibraryVersion + ")";
        }

        public /* synthetic */ Versions(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: renamed from: mt.b$d, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ@\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lmt/b$d;", StringUtils.EMPTY, StringUtils.EMPTY, "color", StringUtils.EMPTY, "hapticFeedback", "respondsToExperiences", "Lmt/b$a;", "batteryStatus", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lmt/b$a;)V", "a", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lmt/b$a;)Lmt/b$d;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "getHapticFeedback", "()Ljava/lang/Boolean;", "getRespondsToExperiences", "Lmt/b$a;", "getBatteryStatus", "()Lmt/b$a;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Properties {

        @Nullable
        private final BatteryStatus batteryStatus;

        @Nullable
        private final Integer color;

        @Nullable
        private final Boolean hapticFeedback;

        @Nullable
        private final Boolean respondsToExperiences;

        public Properties(@Nullable Integer num, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable BatteryStatus batteryStatus) {
            this.color = num;
            this.hapticFeedback = bool;
            this.respondsToExperiences = bool2;
            this.batteryStatus = batteryStatus;
        }

        public static /* synthetic */ Properties b(Properties properties, Integer num, Boolean bool, Boolean bool2, BatteryStatus batteryStatus, int i, Object obj) {
            if ((i & 1) != 0) {
                num = properties.color;
            }
            if ((i & 2) != 0) {
                bool = properties.hapticFeedback;
            }
            if ((i & 4) != 0) {
                bool2 = properties.respondsToExperiences;
            }
            if ((i & 8) != 0) {
                batteryStatus = properties.batteryStatus;
            }
            return properties.a(num, bool, bool2, batteryStatus);
        }

        @NotNull
        public final Properties a(@Nullable Integer color, @Nullable Boolean hapticFeedback, @Nullable Boolean respondsToExperiences, @Nullable BatteryStatus batteryStatus) {
            return new Properties(color, hapticFeedback, respondsToExperiences, batteryStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Properties)) {
                return false;
            }
            Properties properties = (Properties) other;
            return Intrinsics.areEqual(this.color, properties.color) && Intrinsics.areEqual(this.hapticFeedback, properties.hapticFeedback) && Intrinsics.areEqual(this.respondsToExperiences, properties.respondsToExperiences) && Intrinsics.areEqual(this.batteryStatus, properties.batteryStatus);
        }

        public int hashCode() {
            Integer num = this.color;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Boolean bool = this.hapticFeedback;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.respondsToExperiences;
            int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            BatteryStatus batteryStatus = this.batteryStatus;
            return iHashCode3 + (batteryStatus != null ? batteryStatus.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Properties(color=" + this.color + ", hapticFeedback=" + this.hapticFeedback + ", respondsToExperiences=" + this.respondsToExperiences + ", batteryStatus=" + this.batteryStatus + ")";
        }

        public /* synthetic */ Properties(Integer num, Boolean bool, Boolean bool2, BatteryStatus batteryStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : batteryStatus);
        }
    }

    /* JADX INFO: renamed from: mt.b$c, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJH\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lmt/b$c;", StringUtils.EMPTY, StringUtils.EMPTY, "deviceName", "deviceAddress", StringUtils.EMPTY, "isBonded", "Lmt/b$b;", "connectionStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lmt/b$b;Lcom/disney/wdpro/hawkeye/headless/agt/c;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lmt/b$b;Lcom/disney/wdpro/hawkeye/headless/agt/c;)Lmt/b$c;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "c", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "Lmt/b$b;", "getConnectionStatus", "()Lmt/b$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "getHandshakeStage", "()Lcom/disney/wdpro/hawkeye/headless/agt/c;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HardwareInfo {

        @NotNull
        private final EnumC0103b connectionStatus;

        @Nullable
        private final String deviceAddress;

        @Nullable
        private final String deviceName;

        @NotNull
        private final com.disney.wdpro.hawkeye.headless.agt.c handshakeStage;

        @Nullable
        private final Boolean isBonded;

        public HardwareInfo(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @NotNull EnumC0103b enumC0103b, @NotNull com.disney.wdpro.hawkeye.headless.agt.c cVar) {
            Intrinsics.checkNotNullParameter(enumC0103b, "connectionStatus");
            Intrinsics.checkNotNullParameter(cVar, "handshakeStage");
            this.deviceName = str;
            this.deviceAddress = str2;
            this.isBonded = bool;
            this.connectionStatus = enumC0103b;
            this.handshakeStage = cVar;
        }

        public static /* synthetic */ HardwareInfo b(HardwareInfo hardwareInfo, String str, String str2, Boolean bool, EnumC0103b enumC0103b, com.disney.wdpro.hawkeye.headless.agt.c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hardwareInfo.deviceName;
            }
            if ((i & 2) != 0) {
                str2 = hardwareInfo.deviceAddress;
            }
            if ((i & 4) != 0) {
                bool = hardwareInfo.isBonded;
            }
            if ((i & 8) != 0) {
                enumC0103b = hardwareInfo.connectionStatus;
            }
            if ((i & 16) != 0) {
                cVar = hardwareInfo.handshakeStage;
            }
            com.disney.wdpro.hawkeye.headless.agt.c cVar2 = cVar;
            Boolean bool2 = bool;
            return hardwareInfo.a(str, str2, bool2, enumC0103b, cVar2);
        }

        @NotNull
        public final HardwareInfo a(@Nullable String deviceName, @Nullable String deviceAddress, @Nullable Boolean isBonded, @NotNull EnumC0103b connectionStatus, @NotNull com.disney.wdpro.hawkeye.headless.agt.c handshakeStage) {
            Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
            Intrinsics.checkNotNullParameter(handshakeStage, "handshakeStage");
            return new HardwareInfo(deviceName, deviceAddress, isBonded, connectionStatus, handshakeStage);
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDeviceName() {
            return this.deviceName;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Boolean getIsBonded() {
            return this.isBonded;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HardwareInfo)) {
                return false;
            }
            HardwareInfo hardwareInfo = (HardwareInfo) other;
            return Intrinsics.areEqual(this.deviceName, hardwareInfo.deviceName) && Intrinsics.areEqual(this.deviceAddress, hardwareInfo.deviceAddress) && Intrinsics.areEqual(this.isBonded, hardwareInfo.isBonded) && this.connectionStatus == hardwareInfo.connectionStatus && this.handshakeStage == hardwareInfo.handshakeStage;
        }

        public int hashCode() {
            String str = this.deviceName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.deviceAddress;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.isBonded;
            return ((((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.connectionStatus.hashCode()) * 31) + this.handshakeStage.hashCode();
        }

        @NotNull
        public String toString() {
            return "HardwareInfo(deviceName=" + this.deviceName + ", deviceAddress=" + this.deviceAddress + ", isBonded=" + this.isBonded + ", connectionStatus=" + this.connectionStatus + ", handshakeStage=" + this.handshakeStage + ")";
        }

        public /* synthetic */ HardwareInfo(String str, String str2, Boolean bool, EnumC0103b enumC0103b, com.disney.wdpro.hawkeye.headless.agt.c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, bool, (i & 8) != 0 ? EnumC0103b.Unknown : enumC0103b, (i & 16) != 0 ? com.disney.wdpro.hawkeye.headless.agt.c.EXPECTING_PV_PACKET : cVar);
        }
    }
}
