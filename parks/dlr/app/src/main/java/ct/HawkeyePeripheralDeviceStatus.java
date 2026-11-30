package ct;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ct.f, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0002'\u000eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJB\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lct/f;", StringUtils.EMPTY, StringUtils.EMPTY, "vid", "Lct/d;", "batteryStatus", "Lct/f$b;", "versions", "Lct/e;", "tokenState", "Lct/f$a;", "togglesStatus", "<init>", "(Ljava/lang/String;Lct/d;Lct/f$b;Lct/e;Lct/f$a;)V", "a", "(Ljava/lang/String;Lct/d;Lct/f$b;Lct/e;Lct/f$a;)Lct/f;", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "Lct/d;", "c", "()Lct/d;", "Lct/f$b;", "f", "()Lct/f$b;", "Lct/e;", "e", "()Lct/e;", "Lct/f$a;", "d", "()Lct/f$a;", "b", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyePeripheralDeviceStatus {

    @NotNull
    private final HawkeyePeripheralBatteryStatus batteryStatus;

    @NotNull
    private final DeviceTogglesStatus togglesStatus;

    @NotNull
    private final HawkeyePeripheralBleTokenStatus tokenState;

    @NotNull
    private final DeviceVersions versions;

    @NotNull
    private final String vid;

    /* JADX INFO: renamed from: ct.f$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJL\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Lct/f$a;", StringUtils.EMPTY, StringUtils.EMPTY, "hapticsEnabled", "isInPark", "inParkExperienceEnabled", "gestureAccessibilityEnabled", "ledsEnabled", "ledBrightnessReduced", "<init>", "(ZZZZZZ)V", "a", "(ZZZZZZ)Lct/f$a;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "h", "e", "c", "g", "f", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeviceTogglesStatus {
        private final boolean gestureAccessibilityEnabled;
        private final boolean hapticsEnabled;
        private final boolean inParkExperienceEnabled;
        private final boolean isInPark;
        private final boolean ledBrightnessReduced;
        private final boolean ledsEnabled;

        public DeviceTogglesStatus(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            this.hapticsEnabled = z;
            this.isInPark = z2;
            this.inParkExperienceEnabled = z3;
            this.gestureAccessibilityEnabled = z4;
            this.ledsEnabled = z5;
            this.ledBrightnessReduced = z6;
        }

        public static /* synthetic */ DeviceTogglesStatus b(DeviceTogglesStatus deviceTogglesStatus, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
            if ((i & 1) != 0) {
                z = deviceTogglesStatus.hapticsEnabled;
            }
            if ((i & 2) != 0) {
                z2 = deviceTogglesStatus.isInPark;
            }
            if ((i & 4) != 0) {
                z3 = deviceTogglesStatus.inParkExperienceEnabled;
            }
            if ((i & 8) != 0) {
                z4 = deviceTogglesStatus.gestureAccessibilityEnabled;
            }
            if ((i & 16) != 0) {
                z5 = deviceTogglesStatus.ledsEnabled;
            }
            if ((i & 32) != 0) {
                z6 = deviceTogglesStatus.ledBrightnessReduced;
            }
            boolean z7 = z5;
            boolean z8 = z6;
            return deviceTogglesStatus.a(z, z2, z3, z4, z7, z8);
        }

        @NotNull
        public final DeviceTogglesStatus a(boolean hapticsEnabled, boolean isInPark, boolean inParkExperienceEnabled, boolean gestureAccessibilityEnabled, boolean ledsEnabled, boolean ledBrightnessReduced) {
            return new DeviceTogglesStatus(hapticsEnabled, isInPark, inParkExperienceEnabled, gestureAccessibilityEnabled, ledsEnabled, ledBrightnessReduced);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getGestureAccessibilityEnabled() {
            return this.gestureAccessibilityEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getHapticsEnabled() {
            return this.hapticsEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getInParkExperienceEnabled() {
            return this.inParkExperienceEnabled;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceTogglesStatus)) {
                return false;
            }
            DeviceTogglesStatus deviceTogglesStatus = (DeviceTogglesStatus) other;
            return this.hapticsEnabled == deviceTogglesStatus.hapticsEnabled && this.isInPark == deviceTogglesStatus.isInPark && this.inParkExperienceEnabled == deviceTogglesStatus.inParkExperienceEnabled && this.gestureAccessibilityEnabled == deviceTogglesStatus.gestureAccessibilityEnabled && this.ledsEnabled == deviceTogglesStatus.ledsEnabled && this.ledBrightnessReduced == deviceTogglesStatus.ledBrightnessReduced;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getLedBrightnessReduced() {
            return this.ledBrightnessReduced;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getLedsEnabled() {
            return this.ledsEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsInPark() {
            return this.isInPark;
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.hapticsEnabled) * 31) + Boolean.hashCode(this.isInPark)) * 31) + Boolean.hashCode(this.inParkExperienceEnabled)) * 31) + Boolean.hashCode(this.gestureAccessibilityEnabled)) * 31) + Boolean.hashCode(this.ledsEnabled)) * 31) + Boolean.hashCode(this.ledBrightnessReduced);
        }

        @NotNull
        public String toString() {
            return "DeviceTogglesStatus(hapticsEnabled=" + this.hapticsEnabled + ", isInPark=" + this.isInPark + ", inParkExperienceEnabled=" + this.inParkExperienceEnabled + ", gestureAccessibilityEnabled=" + this.gestureAccessibilityEnabled + ", ledsEnabled=" + this.ledsEnabled + ", ledBrightnessReduced=" + this.ledBrightnessReduced + ")";
        }
    }

    /* JADX INFO: renamed from: ct.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lct/f$b;", StringUtils.EMPTY, StringUtils.EMPTY, "agtSdkVersion", "assetVersion", "firmwareVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "c", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeviceVersions {

        @NotNull
        private final String agtSdkVersion;

        @NotNull
        private final String assetVersion;

        @NotNull
        private final String firmwareVersion;

        public DeviceVersions(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "agtSdkVersion");
            Intrinsics.checkNotNullParameter(str2, "assetVersion");
            Intrinsics.checkNotNullParameter(str3, "firmwareVersion");
            this.agtSdkVersion = str;
            this.assetVersion = str2;
            this.firmwareVersion = str3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAgtSdkVersion() {
            return this.agtSdkVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAssetVersion() {
            return this.assetVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getFirmwareVersion() {
            return this.firmwareVersion;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceVersions)) {
                return false;
            }
            DeviceVersions deviceVersions = (DeviceVersions) other;
            return Intrinsics.areEqual(this.agtSdkVersion, deviceVersions.agtSdkVersion) && Intrinsics.areEqual(this.assetVersion, deviceVersions.assetVersion) && Intrinsics.areEqual(this.firmwareVersion, deviceVersions.firmwareVersion);
        }

        public int hashCode() {
            return (((this.agtSdkVersion.hashCode() * 31) + this.assetVersion.hashCode()) * 31) + this.firmwareVersion.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeviceVersions(agtSdkVersion=" + this.agtSdkVersion + ", assetVersion=" + this.assetVersion + ", firmwareVersion=" + this.firmwareVersion + ")";
        }
    }

    public HawkeyePeripheralDeviceStatus(@NotNull String str, @NotNull HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus, @NotNull DeviceVersions deviceVersions, @NotNull HawkeyePeripheralBleTokenStatus hawkeyePeripheralBleTokenStatus, @NotNull DeviceTogglesStatus deviceTogglesStatus) {
        Intrinsics.checkNotNullParameter(str, "vid");
        Intrinsics.checkNotNullParameter(hawkeyePeripheralBatteryStatus, "batteryStatus");
        Intrinsics.checkNotNullParameter(deviceVersions, "versions");
        Intrinsics.checkNotNullParameter(hawkeyePeripheralBleTokenStatus, "tokenState");
        Intrinsics.checkNotNullParameter(deviceTogglesStatus, "togglesStatus");
        this.vid = str;
        this.batteryStatus = hawkeyePeripheralBatteryStatus;
        this.versions = deviceVersions;
        this.tokenState = hawkeyePeripheralBleTokenStatus;
        this.togglesStatus = deviceTogglesStatus;
    }

    public static /* synthetic */ HawkeyePeripheralDeviceStatus b(HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, String str, HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus, DeviceVersions deviceVersions, HawkeyePeripheralBleTokenStatus hawkeyePeripheralBleTokenStatus, DeviceTogglesStatus deviceTogglesStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hawkeyePeripheralDeviceStatus.vid;
        }
        if ((i & 2) != 0) {
            hawkeyePeripheralBatteryStatus = hawkeyePeripheralDeviceStatus.batteryStatus;
        }
        if ((i & 4) != 0) {
            deviceVersions = hawkeyePeripheralDeviceStatus.versions;
        }
        if ((i & 8) != 0) {
            hawkeyePeripheralBleTokenStatus = hawkeyePeripheralDeviceStatus.tokenState;
        }
        if ((i & 16) != 0) {
            deviceTogglesStatus = hawkeyePeripheralDeviceStatus.togglesStatus;
        }
        DeviceTogglesStatus deviceTogglesStatus2 = deviceTogglesStatus;
        DeviceVersions deviceVersions2 = deviceVersions;
        return hawkeyePeripheralDeviceStatus.a(str, hawkeyePeripheralBatteryStatus, deviceVersions2, hawkeyePeripheralBleTokenStatus, deviceTogglesStatus2);
    }

    @NotNull
    public final HawkeyePeripheralDeviceStatus a(@NotNull String vid, @NotNull HawkeyePeripheralBatteryStatus batteryStatus, @NotNull DeviceVersions versions, @NotNull HawkeyePeripheralBleTokenStatus tokenState, @NotNull DeviceTogglesStatus togglesStatus) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(batteryStatus, "batteryStatus");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(tokenState, "tokenState");
        Intrinsics.checkNotNullParameter(togglesStatus, "togglesStatus");
        return new HawkeyePeripheralDeviceStatus(vid, batteryStatus, versions, tokenState, togglesStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyePeripheralBatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final DeviceTogglesStatus getTogglesStatus() {
        return this.togglesStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyePeripheralBleTokenStatus getTokenState() {
        return this.tokenState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePeripheralDeviceStatus)) {
            return false;
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) other;
        return Intrinsics.areEqual(this.vid, hawkeyePeripheralDeviceStatus.vid) && Intrinsics.areEqual(this.batteryStatus, hawkeyePeripheralDeviceStatus.batteryStatus) && Intrinsics.areEqual(this.versions, hawkeyePeripheralDeviceStatus.versions) && Intrinsics.areEqual(this.tokenState, hawkeyePeripheralDeviceStatus.tokenState) && Intrinsics.areEqual(this.togglesStatus, hawkeyePeripheralDeviceStatus.togglesStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final DeviceVersions getVersions() {
        return this.versions;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    public int hashCode() {
        return (((((((this.vid.hashCode() * 31) + this.batteryStatus.hashCode()) * 31) + this.versions.hashCode()) * 31) + this.tokenState.hashCode()) * 31) + this.togglesStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyePeripheralDeviceStatus(vid=" + this.vid + ", batteryStatus=" + this.batteryStatus + ", versions=" + this.versions + ", tokenState=" + this.tokenState + ", togglesStatus=" + this.togglesStatus + ")";
    }
}
