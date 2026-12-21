package com.disney.wdpro.hawkeye.headless.agt.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyePeripheralDeviceStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0002'(B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJB\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "", "", "vid", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "batteryStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "versions", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBleTokenStatus;", "tokenState", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;", "togglesStatus", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBleTokenStatus;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;)V", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBleTokenStatus;Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;)Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "getBatteryStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "getVersions", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBleTokenStatus;", "getTokenState", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBleTokenStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;", "getTogglesStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;", "DeviceTogglesStatus", "DeviceVersions", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyePeripheralDeviceStatus {
    private final HawkeyePeripheralBatteryStatus batteryStatus;
    private final DeviceTogglesStatus togglesStatus;
    private final HawkeyePeripheralBleTokenStatus tokenState;
    private final DeviceVersions versions;
    private final String vid;

    public static /* synthetic */ HawkeyePeripheralDeviceStatus copy$default(HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus, String str, HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus, DeviceVersions deviceVersions, HawkeyePeripheralBleTokenStatus hawkeyePeripheralBleTokenStatus, DeviceTogglesStatus deviceTogglesStatus, int i, Object obj) {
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
        return hawkeyePeripheralDeviceStatus.copy(str, hawkeyePeripheralBatteryStatus, deviceVersions2, hawkeyePeripheralBleTokenStatus, deviceTogglesStatus2);
    }

    public final HawkeyePeripheralDeviceStatus copy(String vid, HawkeyePeripheralBatteryStatus batteryStatus, DeviceVersions versions, HawkeyePeripheralBleTokenStatus tokenState, DeviceTogglesStatus togglesStatus) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(batteryStatus, "batteryStatus");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(tokenState, "tokenState");
        Intrinsics.checkNotNullParameter(togglesStatus, "togglesStatus");
        return new HawkeyePeripheralDeviceStatus(vid, batteryStatus, versions, tokenState, togglesStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePeripheralDeviceStatus)) {
            return false;
        }
        HawkeyePeripheralDeviceStatus hawkeyePeripheralDeviceStatus = (HawkeyePeripheralDeviceStatus) other;
        return Intrinsics.areEqual(this.vid, hawkeyePeripheralDeviceStatus.vid) && Intrinsics.areEqual(this.batteryStatus, hawkeyePeripheralDeviceStatus.batteryStatus) && Intrinsics.areEqual(this.versions, hawkeyePeripheralDeviceStatus.versions) && Intrinsics.areEqual(this.tokenState, hawkeyePeripheralDeviceStatus.tokenState) && Intrinsics.areEqual(this.togglesStatus, hawkeyePeripheralDeviceStatus.togglesStatus);
    }

    public int hashCode() {
        return (((((((this.vid.hashCode() * 31) + this.batteryStatus.hashCode()) * 31) + this.versions.hashCode()) * 31) + this.tokenState.hashCode()) * 31) + this.togglesStatus.hashCode();
    }

    public String toString() {
        return "HawkeyePeripheralDeviceStatus(vid=" + this.vid + ", batteryStatus=" + this.batteryStatus + ", versions=" + this.versions + ", tokenState=" + this.tokenState + ", togglesStatus=" + this.togglesStatus + ')';
    }

    public HawkeyePeripheralDeviceStatus(String vid, HawkeyePeripheralBatteryStatus batteryStatus, DeviceVersions versions, HawkeyePeripheralBleTokenStatus tokenState, DeviceTogglesStatus togglesStatus) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(batteryStatus, "batteryStatus");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(tokenState, "tokenState");
        Intrinsics.checkNotNullParameter(togglesStatus, "togglesStatus");
        this.vid = vid;
        this.batteryStatus = batteryStatus;
        this.versions = versions;
        this.tokenState = tokenState;
        this.togglesStatus = togglesStatus;
    }

    public final String getVid() {
        return this.vid;
    }

    public final HawkeyePeripheralBatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    public final DeviceVersions getVersions() {
        return this.versions;
    }

    public final HawkeyePeripheralBleTokenStatus getTokenState() {
        return this.tokenState;
    }

    public final DeviceTogglesStatus getTogglesStatus() {
        return this.togglesStatus;
    }

    /* JADX INFO: compiled from: HawkeyePeripheralDeviceStatus.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceVersions;", "", "", "agtSdkVersion", "assetVersion", "firmwareVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAgtSdkVersion", "getAssetVersion", "getFirmwareVersion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DeviceVersions {
        private final String agtSdkVersion;
        private final String assetVersion;
        private final String firmwareVersion;

        public boolean equals(Object other) {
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

        public String toString() {
            return "DeviceVersions(agtSdkVersion=" + this.agtSdkVersion + ", assetVersion=" + this.assetVersion + ", firmwareVersion=" + this.firmwareVersion + ')';
        }

        public DeviceVersions(String agtSdkVersion, String assetVersion, String firmwareVersion) {
            Intrinsics.checkNotNullParameter(agtSdkVersion, "agtSdkVersion");
            Intrinsics.checkNotNullParameter(assetVersion, "assetVersion");
            Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
            this.agtSdkVersion = agtSdkVersion;
            this.assetVersion = assetVersion;
            this.firmwareVersion = firmwareVersion;
        }

        public final String getAgtSdkVersion() {
            return this.agtSdkVersion;
        }

        public final String getAssetVersion() {
            return this.assetVersion;
        }

        public final String getFirmwareVersion() {
            return this.firmwareVersion;
        }
    }

    /* JADX INFO: compiled from: HawkeyePeripheralDeviceStatus.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJL\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0004\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;", "", "", "hapticsEnabled", "isInPark", "inParkExperienceEnabled", "gestureAccessibilityEnabled", "ledsEnabled", "ledBrightnessReduced", "<init>", "(ZZZZZZ)V", "copy", "(ZZZZZZ)Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus$DeviceTogglesStatus;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getHapticsEnabled", "()Z", "getInParkExperienceEnabled", "getGestureAccessibilityEnabled", "getLedsEnabled", "getLedBrightnessReduced", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DeviceTogglesStatus {
        private final boolean gestureAccessibilityEnabled;
        private final boolean hapticsEnabled;
        private final boolean inParkExperienceEnabled;
        private final boolean isInPark;
        private final boolean ledBrightnessReduced;
        private final boolean ledsEnabled;

        public static /* synthetic */ DeviceTogglesStatus copy$default(DeviceTogglesStatus deviceTogglesStatus, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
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
            return deviceTogglesStatus.copy(z, z2, z3, z4, z7, z8);
        }

        public final DeviceTogglesStatus copy(boolean hapticsEnabled, boolean isInPark, boolean inParkExperienceEnabled, boolean gestureAccessibilityEnabled, boolean ledsEnabled, boolean ledBrightnessReduced) {
            return new DeviceTogglesStatus(hapticsEnabled, isInPark, inParkExperienceEnabled, gestureAccessibilityEnabled, ledsEnabled, ledBrightnessReduced);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceTogglesStatus)) {
                return false;
            }
            DeviceTogglesStatus deviceTogglesStatus = (DeviceTogglesStatus) other;
            return this.hapticsEnabled == deviceTogglesStatus.hapticsEnabled && this.isInPark == deviceTogglesStatus.isInPark && this.inParkExperienceEnabled == deviceTogglesStatus.inParkExperienceEnabled && this.gestureAccessibilityEnabled == deviceTogglesStatus.gestureAccessibilityEnabled && this.ledsEnabled == deviceTogglesStatus.ledsEnabled && this.ledBrightnessReduced == deviceTogglesStatus.ledBrightnessReduced;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5, types: [int] */
        /* JADX WARN: Type inference failed for: r2v7, types: [int] */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r2v9 */
        public int hashCode() {
            boolean z = this.hapticsEnabled;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.isInPark;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i2 = (i + r2) * 31;
            boolean z3 = this.inParkExperienceEnabled;
            ?? r3 = z3;
            if (z3) {
                r3 = 1;
            }
            int i3 = (i2 + r3) * 31;
            boolean z4 = this.gestureAccessibilityEnabled;
            ?? r4 = z4;
            if (z4) {
                r4 = 1;
            }
            int i4 = (i3 + r4) * 31;
            boolean z5 = this.ledsEnabled;
            ?? r5 = z5;
            if (z5) {
                r5 = 1;
            }
            int i5 = (i4 + r5) * 31;
            boolean z6 = this.ledBrightnessReduced;
            return i5 + (z6 ? 1 : z6);
        }

        public String toString() {
            return "DeviceTogglesStatus(hapticsEnabled=" + this.hapticsEnabled + ", isInPark=" + this.isInPark + ", inParkExperienceEnabled=" + this.inParkExperienceEnabled + ", gestureAccessibilityEnabled=" + this.gestureAccessibilityEnabled + ", ledsEnabled=" + this.ledsEnabled + ", ledBrightnessReduced=" + this.ledBrightnessReduced + ')';
        }

        public DeviceTogglesStatus(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            this.hapticsEnabled = z;
            this.isInPark = z2;
            this.inParkExperienceEnabled = z3;
            this.gestureAccessibilityEnabled = z4;
            this.ledsEnabled = z5;
            this.ledBrightnessReduced = z6;
        }

        public final boolean getHapticsEnabled() {
            return this.hapticsEnabled;
        }

        public final boolean getInParkExperienceEnabled() {
            return this.inParkExperienceEnabled;
        }

        public final boolean getGestureAccessibilityEnabled() {
            return this.gestureAccessibilityEnabled;
        }

        public final boolean getLedsEnabled() {
            return this.ledsEnabled;
        }

        public final boolean getLedBrightnessReduced() {
            return this.ledBrightnessReduced;
        }
    }
}
