package com.disney.wdpro.hawkeye.headless.agt.directive;

import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0017\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0015 !\"#$%&'()*+,-./01234¨\u00065"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", "directiveResponseDescriptor", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", "getDirectiveResponseDescriptor$hawkeye_headless_agt_release", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", "f", "d", "b", "l", "n", "h", "e", "c", "a", "q", "i", "r", "s", "g", "u", "k", "w", "j", "t", "v", "m", "o", "p", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$f;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$h;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$i;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$j;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$k;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$l;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$m;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$n;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$q;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$r;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$s;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$t;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$u;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$v;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$w;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class i {

    @NotNull
    private final j directiveResponseDescriptor;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;", "ack", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Ack extends i {

        @NotNull
        private final Messages.AckEventPayload ack;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ack(@NotNull Messages.AckEventPayload ackEventPayload) {
            super(e.ACK, null);
            Intrinsics.checkNotNullParameter(ackEventPayload, "ack");
            this.ack = ackEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.AckEventPayload getAck() {
            return this.ack;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ack) && Intrinsics.areEqual(this.ack, ((Ack) other).ack);
        }

        public int hashCode() {
            return this.ack.hashCode();
        }

        @NotNull
        public String toString() {
            return "Ack(ack=" + this.ack + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;", "appIDEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AppId extends i {

        @NotNull
        private final Messages.AppIDEventPayload appIDEventPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppId(@NotNull Messages.AppIDEventPayload appIDEventPayload) {
            super(e.APP_ID, null);
            Intrinsics.checkNotNullParameter(appIDEventPayload, "appIDEventPayload");
            this.appIDEventPayload = appIDEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.AppIDEventPayload getAppIDEventPayload() {
            return this.appIDEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppId) && Intrinsics.areEqual(this.appIDEventPayload, ((AppId) other).appIDEventPayload);
        }

        public int hashCode() {
            return this.appIDEventPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppId(appIDEventPayload=" + this.appIDEventPayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;", "versionPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssetsVersion extends i {

        @NotNull
        private final Messages.VersionEventPayload versionPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetsVersion(@NotNull Messages.VersionEventPayload versionEventPayload) {
            super(e.ASSETS_VERSIONS, null);
            Intrinsics.checkNotNullParameter(versionEventPayload, "versionPayload");
            this.versionPayload = versionEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.VersionEventPayload getVersionPayload() {
            return this.versionPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetsVersion) && Intrinsics.areEqual(this.versionPayload, ((AssetsVersion) other).versionPayload);
        }

        public int hashCode() {
            return this.versionPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssetsVersion(versionPayload=" + this.versionPayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;", "batteryStatusEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BatteryStatus extends i {

        @NotNull
        private final Messages.BatteryStatusEventPayload batteryStatusEventPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BatteryStatus(@NotNull Messages.BatteryStatusEventPayload batteryStatusEventPayload) {
            super(e.BATTERY_STATUS, null);
            Intrinsics.checkNotNullParameter(batteryStatusEventPayload, "batteryStatusEventPayload");
            this.batteryStatusEventPayload = batteryStatusEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.BatteryStatusEventPayload getBatteryStatusEventPayload() {
            return this.batteryStatusEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BatteryStatus) && Intrinsics.areEqual(this.batteryStatusEventPayload, ((BatteryStatus) other).batteryStatusEventPayload);
        }

        public int hashCode() {
            return this.batteryStatusEventPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "BatteryStatus(batteryStatusEventPayload=" + this.batteryStatusEventPayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$e, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "getDeviceStatusPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeviceStatus extends i {

        @NotNull
        private final Messages.DeviceStatusEventPayload getDeviceStatusPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceStatus(@NotNull Messages.DeviceStatusEventPayload deviceStatusEventPayload) {
            super(e.DEVICE_STATUS, null);
            Intrinsics.checkNotNullParameter(deviceStatusEventPayload, "getDeviceStatusPayload");
            this.getDeviceStatusPayload = deviceStatusEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.DeviceStatusEventPayload getGetDeviceStatusPayload() {
            return this.getDeviceStatusPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeviceStatus) && Intrinsics.areEqual(this.getDeviceStatusPayload, ((DeviceStatus) other).getDeviceStatusPayload);
        }

        public int hashCode() {
            return this.getDeviceStatusPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeviceStatus(getDeviceStatusPayload=" + this.getDeviceStatusPayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$f, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$f;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;", "discoverResponse", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;", "getDiscoverResponse", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Discovery extends i {

        @NotNull
        private final AlexaDiscovery.DiscoverResponse discoverResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Discovery(@NotNull AlexaDiscovery.DiscoverResponse discoverResponse) {
            super(c.DISCOVERY, null);
            Intrinsics.checkNotNullParameter(discoverResponse, "discoverResponse");
            this.discoverResponse = discoverResponse;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Discovery) && Intrinsics.areEqual(this.discoverResponse, ((Discovery) other).discoverResponse);
        }

        public int hashCode() {
            return this.discoverResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "Discovery(discoverResponse=" + this.discoverResponse + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$g, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", StringUtils.EMPTY, "enabled", "<init>", "(Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GestureAccessibilityStatus extends i {
        private final boolean enabled;

        public GestureAccessibilityStatus(boolean z) {
            super(e.GESTURE_ACCESSIBILITY_STATUS, null);
            this.enabled = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GestureAccessibilityStatus) && this.enabled == ((GestureAccessibilityStatus) other).enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "GestureAccessibilityStatus(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$h, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$h;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;", "gesturePayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GestureDetected extends i {

        @NotNull
        private final Messages.GestureDetectedEventPayload gesturePayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GestureDetected(@NotNull Messages.GestureDetectedEventPayload gestureDetectedEventPayload) {
            super(e.GESTURE_DETECTION, null);
            Intrinsics.checkNotNullParameter(gestureDetectedEventPayload, "gesturePayload");
            this.gesturePayload = gestureDetectedEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.GestureDetectedEventPayload getGesturePayload() {
            return this.gesturePayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GestureDetected) && Intrinsics.areEqual(this.gesturePayload, ((GestureDetected) other).gesturePayload);
        }

        public int hashCode() {
            return this.gesturePayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "GestureDetected(gesturePayload=" + this.gesturePayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$i, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$i;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "tokenStatus", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "getTokenStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetBleTokenStatus extends i {

        @NotNull
        private final Messages.BLETokensStatusEventPayload tokenStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBleTokenStatus(@NotNull Messages.BLETokensStatusEventPayload bLETokensStatusEventPayload) {
            super(e.BLE_TOKEN_STATUS, null);
            Intrinsics.checkNotNullParameter(bLETokensStatusEventPayload, "tokenStatus");
            this.tokenStatus = bLETokensStatusEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetBleTokenStatus) && Intrinsics.areEqual(this.tokenStatus, ((GetBleTokenStatus) other).tokenStatus);
        }

        public int hashCode() {
            return this.tokenStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetBleTokenStatus(tokenStatus=" + this.tokenStatus + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$j, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$j;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", StringUtils.EMPTY, "enabled", "<init>", "(Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetLedsDisabledStatus extends i {
        private final boolean enabled;

        public GetLedsDisabledStatus(boolean z) {
            super(e.GET_LEDS_DISABLED_STATUS, null);
            this.enabled = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetLedsDisabledStatus) && this.enabled == ((GetLedsDisabledStatus) other).enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "GetLedsDisabledStatus(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$k, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$k;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", StringUtils.EMPTY, "enabled", "<init>", "(Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetReducedBrightnessStatus extends i {
        private final boolean enabled;

        public GetReducedBrightnessStatus(boolean z) {
            super(e.GET_REDUCED_BRIGHTNESS, null);
            this.enabled = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetReducedBrightnessStatus) && this.enabled == ((GetReducedBrightnessStatus) other).enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "GetReducedBrightnessStatus(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$l, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$l;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;", "hapticsStatusEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;", "getHapticsStatusEventPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HapticsStatus extends i {

        @NotNull
        private final Messages.HapticsStatusEventPayload hapticsStatusEventPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HapticsStatus(@NotNull Messages.HapticsStatusEventPayload hapticsStatusEventPayload) {
            super(e.HAPTICS_STATUS, null);
            Intrinsics.checkNotNullParameter(hapticsStatusEventPayload, "hapticsStatusEventPayload");
            this.hapticsStatusEventPayload = hapticsStatusEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HapticsStatus) && Intrinsics.areEqual(this.hapticsStatusEventPayload, ((HapticsStatus) other).hapticsStatusEventPayload);
        }

        public int hashCode() {
            return this.hapticsStatusEventPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "HapticsStatus(hapticsStatusEventPayload=" + this.hapticsStatusEventPayload + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$m;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", "interactiveDirectiveResponseDescriptor", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class m extends i {

        @NotNull
        private final j interactiveDirectiveResponseDescriptor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(@NotNull j jVar) {
            super(jVar, null);
            Intrinsics.checkNotNullParameter(jVar, "interactiveDirectiveResponseDescriptor");
            this.interactiveDirectiveResponseDescriptor = jVar;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$n, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$n;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;", "inParkExperiencesEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;", "getInParkExperiencesEventPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InParkExperiencesStatus extends i {

        @NotNull
        private final Messages.InParkExperiencesStatusEventPayload inParkExperiencesEventPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InParkExperiencesStatus(@NotNull Messages.InParkExperiencesStatusEventPayload inParkExperiencesStatusEventPayload) {
            super(e.IN_PARK_EXPERIENCES_STATUS, null);
            Intrinsics.checkNotNullParameter(inParkExperiencesStatusEventPayload, "inParkExperiencesEventPayload");
            this.inParkExperiencesEventPayload = inParkExperiencesStatusEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InParkExperiencesStatus) && Intrinsics.areEqual(this.inParkExperiencesEventPayload, ((InParkExperiencesStatus) other).inParkExperiencesEventPayload);
        }

        public int hashCode() {
            return this.inParkExperiencesEventPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "InParkExperiencesStatus(inParkExperiencesEventPayload=" + this.inParkExperiencesEventPayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$o, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$o;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$m;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasCompletedEventPayload;", "interactivePayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasCompletedEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasCompletedEventPayload;", "getInteractivePayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasCompletedEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InteractiveWasCompleted extends m {

        @Nullable
        private final Messages.InteractiveWasCompletedEventPayload interactivePayload;

        public InteractiveWasCompleted(@Nullable Messages.InteractiveWasCompletedEventPayload interactiveWasCompletedEventPayload) {
            super(e.INTERACTIVE_WAS_COMPLETED);
            this.interactivePayload = interactiveWasCompletedEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InteractiveWasCompleted) && Intrinsics.areEqual(this.interactivePayload, ((InteractiveWasCompleted) other).interactivePayload);
        }

        public int hashCode() {
            Messages.InteractiveWasCompletedEventPayload interactiveWasCompletedEventPayload = this.interactivePayload;
            if (interactiveWasCompletedEventPayload == null) {
                return 0;
            }
            return interactiveWasCompletedEventPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractiveWasCompleted(interactivePayload=" + this.interactivePayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$p, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$p;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$m;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasPromptedEventPayload;", "interactivePayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasPromptedEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasPromptedEventPayload;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InteractiveWasPromptedEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InteractiveWasPrompted extends m {

        @NotNull
        private final Messages.InteractiveWasPromptedEventPayload interactivePayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InteractiveWasPrompted(@NotNull Messages.InteractiveWasPromptedEventPayload interactiveWasPromptedEventPayload) {
            super(e.INTERACTIVE_WAS_PROMPTED);
            Intrinsics.checkNotNullParameter(interactiveWasPromptedEventPayload, "interactivePayload");
            this.interactivePayload = interactiveWasPromptedEventPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Messages.InteractiveWasPromptedEventPayload getInteractivePayload() {
            return this.interactivePayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InteractiveWasPrompted) && Intrinsics.areEqual(this.interactivePayload, ((InteractiveWasPrompted) other).interactivePayload);
        }

        public int hashCode() {
            return this.interactivePayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractiveWasPrompted(interactivePayload=" + this.interactivePayload + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$q, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$q;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;", "partyId", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;", "getPartyId", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartyID extends i {

        @NotNull
        private final Messages.PartyIDEventPayload partyId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyID(@NotNull Messages.PartyIDEventPayload partyIDEventPayload) {
            super(e.PARTY_ID, null);
            Intrinsics.checkNotNullParameter(partyIDEventPayload, "partyId");
            this.partyId = partyIDEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartyID) && Intrinsics.areEqual(this.partyId, ((PartyID) other).partyId);
        }

        public int hashCode() {
            return this.partyId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartyID(partyId=" + this.partyId + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$r, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$r;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;", "personalizedColor", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;", "getPersonalizedColor", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PersonalizedColor extends i {

        @NotNull
        private final Messages.PersonalizedColorEventPayload personalizedColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PersonalizedColor(@NotNull Messages.PersonalizedColorEventPayload personalizedColorEventPayload) {
            super(e.PERSONALIZED_COLOR, null);
            Intrinsics.checkNotNullParameter(personalizedColorEventPayload, "personalizedColor");
            this.personalizedColor = personalizedColorEventPayload;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PersonalizedColor) && Intrinsics.areEqual(this.personalizedColor, ((PersonalizedColor) other).personalizedColor);
        }

        public int hashCode() {
            return this.personalizedColor.hashCode();
        }

        @NotNull
        public String toString() {
            return "PersonalizedColor(personalizedColor=" + this.personalizedColor + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.i$s, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$s;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", StringUtils.EMPTY, "success", "<init>", "(Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetBleTokenAck extends i {
        private final boolean success;

        public SetBleTokenAck(boolean z) {
            super(e.SET_BLE_TOKEN, null);
            this.success = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetBleTokenAck) && this.success == ((SetBleTokenAck) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        @NotNull
        public String toString() {
            return "SetBleTokenAck(success=" + this.success + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$t;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class t extends i {

        @NotNull
        public static final t INSTANCE = new t();

        private t() {
            super(e.SET_DISABLE_LEDS_ACK, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$u;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class u extends i {

        @NotNull
        public static final u INSTANCE = new u();

        private u() {
            super(e.SET_GESTURE_ACCESSIBILITY_ACK, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$v;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class v extends i {

        @NotNull
        public static final v INSTANCE = new v();

        private v() {
            super(e.SET_PERSONALIZED_COLOR, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$w;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class w extends i {

        @NotNull
        public static final w INSTANCE = new w();

        private w() {
            super(e.SET_REDUCED_BRIGHTNESS_ACK, null);
        }
    }

    public /* synthetic */ i(j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar);
    }

    private i(j jVar) {
        this.directiveResponseDescriptor = jVar;
    }
}
