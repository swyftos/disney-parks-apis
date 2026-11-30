package com.disney.wdpro.hawkeye.headless.api.model;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.hawkeye.headless.agt.HandshakeStage;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeDevice.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0005'()*+B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJD\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "", "", "vid", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceType;", "deviceType", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "properties", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "hardwareInfo", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;", "versions", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceType;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;)V", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceType;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;)Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceType;", "getDeviceType", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDeviceType;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "getProperties", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "getHardwareInfo", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;", "getVersions", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;", "BatteryStatus", "ConnectionStatus", "HardwareInfo", "Properties", "Versions", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HawkeyeDevice {
    private final HawkeyeDeviceType deviceType;
    private final HardwareInfo hardwareInfo;
    private final Properties properties;
    private final Versions versions;
    private final String vid;

    /* JADX INFO: compiled from: HawkeyeDevice.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$ConnectionStatus;", "", "(Ljava/lang/String;I)V", "Unknown", "Connecting", AnalyticsConstants.INTERNET_CONNECTED, "Disconnected", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ConnectionStatus {
        Unknown,
        Connecting,
        Connected,
        Disconnected
    }

    public static /* synthetic */ HawkeyeDevice copy$default(HawkeyeDevice hawkeyeDevice, String str, HawkeyeDeviceType hawkeyeDeviceType, Properties properties, HardwareInfo hardwareInfo, Versions versions, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hawkeyeDevice.vid;
        }
        if ((i & 2) != 0) {
            hawkeyeDeviceType = hawkeyeDevice.deviceType;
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
        return hawkeyeDevice.copy(str, hawkeyeDeviceType, properties2, hardwareInfo, versions2);
    }

    public final HawkeyeDevice copy(String vid, HawkeyeDeviceType deviceType, Properties properties, HardwareInfo hardwareInfo, Versions versions) {
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(hardwareInfo, "hardwareInfo");
        Intrinsics.checkNotNullParameter(versions, "versions");
        return new HawkeyeDevice(vid, deviceType, properties, hardwareInfo, versions);
    }

    public boolean equals(Object other) {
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

    public String toString() {
        return "HawkeyeDevice(vid=" + this.vid + ", deviceType=" + this.deviceType + ", properties=" + this.properties + ", hardwareInfo=" + this.hardwareInfo + ", versions=" + this.versions + ')';
    }

    public HawkeyeDevice(String str, HawkeyeDeviceType deviceType, Properties properties, HardwareInfo hardwareInfo, Versions versions) {
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(hardwareInfo, "hardwareInfo");
        Intrinsics.checkNotNullParameter(versions, "versions");
        this.vid = str;
        this.deviceType = deviceType;
        this.properties = properties;
        this.hardwareInfo = hardwareInfo;
        this.versions = versions;
    }

    public final Properties getProperties() {
        return this.properties;
    }

    public final HardwareInfo getHardwareInfo() {
        return this.hardwareInfo;
    }

    public final Versions getVersions() {
        return this.versions;
    }

    /* JADX INFO: compiled from: HawkeyeDevice.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ@\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "", "", "color", "", "hapticFeedback", "respondsToExperiences", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$BatteryStatus;", "batteryStatus", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$BatteryStatus;)V", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$BatteryStatus;)Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Properties;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "getHapticFeedback", "()Ljava/lang/Boolean;", "getRespondsToExperiences", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$BatteryStatus;", "getBatteryStatus", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$BatteryStatus;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Properties {
        private final BatteryStatus batteryStatus;
        private final Integer color;
        private final Boolean hapticFeedback;
        private final Boolean respondsToExperiences;

        public Properties() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Properties copy$default(Properties properties, Integer num, Boolean bool, Boolean bool2, BatteryStatus batteryStatus, int i, Object obj) {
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
            return properties.copy(num, bool, bool2, batteryStatus);
        }

        public final Properties copy(Integer color, Boolean hapticFeedback, Boolean respondsToExperiences, BatteryStatus batteryStatus) {
            return new Properties(color, hapticFeedback, respondsToExperiences, batteryStatus);
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "Properties(color=" + this.color + ", hapticFeedback=" + this.hapticFeedback + ", respondsToExperiences=" + this.respondsToExperiences + ", batteryStatus=" + this.batteryStatus + ')';
        }

        public Properties(Integer num, Boolean bool, Boolean bool2, BatteryStatus batteryStatus) {
            this.color = num;
            this.hapticFeedback = bool;
            this.respondsToExperiences = bool2;
            this.batteryStatus = batteryStatus;
        }

        public /* synthetic */ Properties(Integer num, Boolean bool, Boolean bool2, BatteryStatus batteryStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : batteryStatus);
        }
    }

    /* JADX INFO: compiled from: HawkeyeDevice.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJH\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "", "", AssuranceConstants.QuickConnect.KEY_DEVICE_NAME, "deviceAddress", "", "isBonded", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$ConnectionStatus;", "connectionStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "handshakeStage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$ConnectionStatus;Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$ConnectionStatus;Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;)Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$HardwareInfo;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeviceName", "getDeviceAddress", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$ConnectionStatus;", "getConnectionStatus", "()Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$ConnectionStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "getHandshakeStage", "()Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class HardwareInfo {
        private final ConnectionStatus connectionStatus;
        private final String deviceAddress;
        private final String deviceName;
        private final HandshakeStage handshakeStage;
        private final Boolean isBonded;

        public static /* synthetic */ HardwareInfo copy$default(HardwareInfo hardwareInfo, String str, String str2, Boolean bool, ConnectionStatus connectionStatus, HandshakeStage handshakeStage, int i, Object obj) {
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
                connectionStatus = hardwareInfo.connectionStatus;
            }
            if ((i & 16) != 0) {
                handshakeStage = hardwareInfo.handshakeStage;
            }
            HandshakeStage handshakeStage2 = handshakeStage;
            Boolean bool2 = bool;
            return hardwareInfo.copy(str, str2, bool2, connectionStatus, handshakeStage2);
        }

        public final HardwareInfo copy(String deviceName, String deviceAddress, Boolean isBonded, ConnectionStatus connectionStatus, HandshakeStage handshakeStage) {
            Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
            Intrinsics.checkNotNullParameter(handshakeStage, "handshakeStage");
            return new HardwareInfo(deviceName, deviceAddress, isBonded, connectionStatus, handshakeStage);
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "HardwareInfo(deviceName=" + this.deviceName + ", deviceAddress=" + this.deviceAddress + ", isBonded=" + this.isBonded + ", connectionStatus=" + this.connectionStatus + ", handshakeStage=" + this.handshakeStage + ')';
        }

        public HardwareInfo(String str, String str2, Boolean bool, ConnectionStatus connectionStatus, HandshakeStage handshakeStage) {
            Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
            Intrinsics.checkNotNullParameter(handshakeStage, "handshakeStage");
            this.deviceName = str;
            this.deviceAddress = str2;
            this.isBonded = bool;
            this.connectionStatus = connectionStatus;
            this.handshakeStage = handshakeStage;
        }

        public final String getDeviceName() {
            return this.deviceName;
        }

        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        public /* synthetic */ HardwareInfo(String str, String str2, Boolean bool, ConnectionStatus connectionStatus, HandshakeStage handshakeStage, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, bool, (i & 8) != 0 ? ConnectionStatus.Unknown : connectionStatus, (i & 16) != 0 ? HandshakeStage.EXPECTING_PV_PACKET : handshakeStage);
        }
    }

    /* JADX INFO: compiled from: HawkeyeDevice.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$BatteryStatus;", "", "", "percentageCharged", "", "isCharging", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getPercentageCharged", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class BatteryStatus {
        private final Boolean isCharging;
        private final Integer percentageCharged;

        /* JADX WARN: Multi-variable type inference failed */
        public BatteryStatus() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "BatteryStatus(percentageCharged=" + this.percentageCharged + ", isCharging=" + this.isCharging + ')';
        }

        public BatteryStatus(Integer num, Boolean bool) {
            this.percentageCharged = num;
            this.isCharging = bool;
        }

        public /* synthetic */ BatteryStatus(Integer num, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool);
        }
    }

    /* JADX INFO: compiled from: HawkeyeDevice.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice$Versions;", "", "", "firmwareVersion", "assetLibraryVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirmwareVersion", "getAssetLibraryVersion", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Versions {
        private final String assetLibraryVersion;
        private final String firmwareVersion;

        /* JADX WARN: Multi-variable type inference failed */
        public Versions() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "Versions(firmwareVersion=" + this.firmwareVersion + ", assetLibraryVersion=" + this.assetLibraryVersion + ')';
        }

        public Versions(String str, String str2) {
            this.firmwareVersion = str;
            this.assetLibraryVersion = str2;
        }

        public /* synthetic */ Versions(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }

        public final String getFirmwareVersion() {
            return this.firmwareVersion;
        }

        public final String getAssetLibraryVersion() {
            return this.assetLibraryVersion;
        }
    }
}
