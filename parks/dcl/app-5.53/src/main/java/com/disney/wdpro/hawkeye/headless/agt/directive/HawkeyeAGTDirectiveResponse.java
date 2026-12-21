package com.disney.wdpro.hawkeye.headless.agt.directive;

import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0014\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001cB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0014\u001d\u001e\u001f !\"#$%&'()*+,-./0¨\u00061"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponseDescriptor;", "directiveResponseDescriptor", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponseDescriptor;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponseDescriptor;", "getDirectiveResponseDescriptor$hawkeye_headless_agt_release", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponseDescriptor;", "Ack", "AppId", "AssetsVersion", "BatteryStatus", "DeviceStatus", "Discovery", "GestureAccessibilityStatus", "GestureDetected", "GetBleTokenStatus", "GetLedsDisabledStatus", "GetReducedBrightnessStatus", "HapticsStatus", "InParkExperiencesStatus", "PartyID", "PersonalizedColor", "SetBleTokenAck", "SetDisableLedsAck", "SetGestureAccessibilityAck", "SetPersonalizedColorAck", "SetReducedBrightnessAck", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$Ack;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$AppId;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$AssetsVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$BatteryStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$DeviceStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$Discovery;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GestureAccessibilityStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GestureDetected;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GetBleTokenStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GetLedsDisabledStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GetReducedBrightnessStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$HapticsStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$InParkExperiencesStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$PartyID;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$PersonalizedColor;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetBleTokenAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetDisableLedsAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetGestureAccessibilityAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetPersonalizedColorAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetReducedBrightnessAck;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class HawkeyeAGTDirectiveResponse {
    private final HawkeyeAGTDirectiveResponseDescriptor directiveResponseDescriptor;

    public /* synthetic */ HawkeyeAGTDirectiveResponse(HawkeyeAGTDirectiveResponseDescriptor hawkeyeAGTDirectiveResponseDescriptor, DefaultConstructorMarker defaultConstructorMarker) {
        this(hawkeyeAGTDirectiveResponseDescriptor);
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$Discovery;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;", "discoverResponse", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;", "getDiscoverResponse", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$DiscoverResponse;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Discovery extends HawkeyeAGTDirectiveResponse {
        private final AlexaDiscovery.DiscoverResponse discoverResponse;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Discovery) && Intrinsics.areEqual(this.discoverResponse, ((Discovery) other).discoverResponse);
        }

        public int hashCode() {
            return this.discoverResponse.hashCode();
        }

        public String toString() {
            return "Discovery(discoverResponse=" + this.discoverResponse + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Discovery(AlexaDiscovery.DiscoverResponse discoverResponse) {
            super(HawkeyeAGTAlexaDirectiveResponseDescriptor.DISCOVERY, null);
            Intrinsics.checkNotNullParameter(discoverResponse, "discoverResponse");
            this.discoverResponse = discoverResponse;
        }
    }

    private HawkeyeAGTDirectiveResponse(HawkeyeAGTDirectiveResponseDescriptor hawkeyeAGTDirectiveResponseDescriptor) {
        this.directiveResponseDescriptor = hawkeyeAGTDirectiveResponseDescriptor;
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$BatteryStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;", "batteryStatusEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;", "getBatteryStatusEventPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BatteryStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class BatteryStatus extends HawkeyeAGTDirectiveResponse {
        private final Messages.BatteryStatusEventPayload batteryStatusEventPayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BatteryStatus) && Intrinsics.areEqual(this.batteryStatusEventPayload, ((BatteryStatus) other).batteryStatusEventPayload);
        }

        public int hashCode() {
            return this.batteryStatusEventPayload.hashCode();
        }

        public String toString() {
            return "BatteryStatus(batteryStatusEventPayload=" + this.batteryStatusEventPayload + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BatteryStatus(Messages.BatteryStatusEventPayload batteryStatusEventPayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.BATTERY_STATUS, null);
            Intrinsics.checkNotNullParameter(batteryStatusEventPayload, "batteryStatusEventPayload");
            this.batteryStatusEventPayload = batteryStatusEventPayload;
        }

        public final Messages.BatteryStatusEventPayload getBatteryStatusEventPayload() {
            return this.batteryStatusEventPayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$AppId;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;", "appIDEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;", "getAppIDEventPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AppIDEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AppId extends HawkeyeAGTDirectiveResponse {
        private final Messages.AppIDEventPayload appIDEventPayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppId) && Intrinsics.areEqual(this.appIDEventPayload, ((AppId) other).appIDEventPayload);
        }

        public int hashCode() {
            return this.appIDEventPayload.hashCode();
        }

        public String toString() {
            return "AppId(appIDEventPayload=" + this.appIDEventPayload + ')';
        }

        public final Messages.AppIDEventPayload getAppIDEventPayload() {
            return this.appIDEventPayload;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppId(Messages.AppIDEventPayload appIDEventPayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.APP_ID, null);
            Intrinsics.checkNotNullParameter(appIDEventPayload, "appIDEventPayload");
            this.appIDEventPayload = appIDEventPayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$HapticsStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;", "hapticsStatusEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;", "getHapticsStatusEventPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$HapticsStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class HapticsStatus extends HawkeyeAGTDirectiveResponse {
        private final Messages.HapticsStatusEventPayload hapticsStatusEventPayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HapticsStatus) && Intrinsics.areEqual(this.hapticsStatusEventPayload, ((HapticsStatus) other).hapticsStatusEventPayload);
        }

        public int hashCode() {
            return this.hapticsStatusEventPayload.hashCode();
        }

        public String toString() {
            return "HapticsStatus(hapticsStatusEventPayload=" + this.hapticsStatusEventPayload + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HapticsStatus(Messages.HapticsStatusEventPayload hapticsStatusEventPayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.HAPTICS_STATUS, null);
            Intrinsics.checkNotNullParameter(hapticsStatusEventPayload, "hapticsStatusEventPayload");
            this.hapticsStatusEventPayload = hapticsStatusEventPayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$InParkExperiencesStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;", "inParkExperiencesEventPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;", "getInParkExperiencesEventPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$InParkExperiencesStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class InParkExperiencesStatus extends HawkeyeAGTDirectiveResponse {
        private final Messages.InParkExperiencesStatusEventPayload inParkExperiencesEventPayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InParkExperiencesStatus) && Intrinsics.areEqual(this.inParkExperiencesEventPayload, ((InParkExperiencesStatus) other).inParkExperiencesEventPayload);
        }

        public int hashCode() {
            return this.inParkExperiencesEventPayload.hashCode();
        }

        public String toString() {
            return "InParkExperiencesStatus(inParkExperiencesEventPayload=" + this.inParkExperiencesEventPayload + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InParkExperiencesStatus(Messages.InParkExperiencesStatusEventPayload inParkExperiencesEventPayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.IN_PARK_EXPERIENCES_STATUS, null);
            Intrinsics.checkNotNullParameter(inParkExperiencesEventPayload, "inParkExperiencesEventPayload");
            this.inParkExperiencesEventPayload = inParkExperiencesEventPayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GestureDetected;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;", "gesturePayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;", "getGesturePayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$GestureDetectedEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GestureDetected extends HawkeyeAGTDirectiveResponse {
        private final Messages.GestureDetectedEventPayload gesturePayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GestureDetected) && Intrinsics.areEqual(this.gesturePayload, ((GestureDetected) other).gesturePayload);
        }

        public int hashCode() {
            return this.gesturePayload.hashCode();
        }

        public String toString() {
            return "GestureDetected(gesturePayload=" + this.gesturePayload + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GestureDetected(Messages.GestureDetectedEventPayload gesturePayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.GESTURE_DETECTION, null);
            Intrinsics.checkNotNullParameter(gesturePayload, "gesturePayload");
            this.gesturePayload = gesturePayload;
        }

        public final Messages.GestureDetectedEventPayload getGesturePayload() {
            return this.gesturePayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$DeviceStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "getDeviceStatusPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "getGetDeviceStatusPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DeviceStatus extends HawkeyeAGTDirectiveResponse {
        private final Messages.DeviceStatusEventPayload getDeviceStatusPayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeviceStatus) && Intrinsics.areEqual(this.getDeviceStatusPayload, ((DeviceStatus) other).getDeviceStatusPayload);
        }

        public int hashCode() {
            return this.getDeviceStatusPayload.hashCode();
        }

        public String toString() {
            return "DeviceStatus(getDeviceStatusPayload=" + this.getDeviceStatusPayload + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceStatus(Messages.DeviceStatusEventPayload getDeviceStatusPayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.DEVICE_STATUS, null);
            Intrinsics.checkNotNullParameter(getDeviceStatusPayload, "getDeviceStatusPayload");
            this.getDeviceStatusPayload = getDeviceStatusPayload;
        }

        public final Messages.DeviceStatusEventPayload getGetDeviceStatusPayload() {
            return this.getDeviceStatusPayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$AssetsVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;", "versionPayload", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;", "getVersionPayload", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$VersionEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AssetsVersion extends HawkeyeAGTDirectiveResponse {
        private final Messages.VersionEventPayload versionPayload;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetsVersion) && Intrinsics.areEqual(this.versionPayload, ((AssetsVersion) other).versionPayload);
        }

        public int hashCode() {
            return this.versionPayload.hashCode();
        }

        public String toString() {
            return "AssetsVersion(versionPayload=" + this.versionPayload + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetsVersion(Messages.VersionEventPayload versionPayload) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.ASSETS_VERSIONS, null);
            Intrinsics.checkNotNullParameter(versionPayload, "versionPayload");
            this.versionPayload = versionPayload;
        }

        public final Messages.VersionEventPayload getVersionPayload() {
            return this.versionPayload;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$Ack;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;", "ack", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;", "getAck", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$AckEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Ack extends HawkeyeAGTDirectiveResponse {
        private final Messages.AckEventPayload ack;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ack) && Intrinsics.areEqual(this.ack, ((Ack) other).ack);
        }

        public int hashCode() {
            return this.ack.hashCode();
        }

        public String toString() {
            return "Ack(ack=" + this.ack + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ack(Messages.AckEventPayload ack) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.ACK, null);
            Intrinsics.checkNotNullParameter(ack, "ack");
            this.ack = ack;
        }

        public final Messages.AckEventPayload getAck() {
            return this.ack;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$PartyID;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;", "partyId", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;", "getPartyId", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PartyIDEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PartyID extends HawkeyeAGTDirectiveResponse {
        private final Messages.PartyIDEventPayload partyId;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartyID) && Intrinsics.areEqual(this.partyId, ((PartyID) other).partyId);
        }

        public int hashCode() {
            return this.partyId.hashCode();
        }

        public String toString() {
            return "PartyID(partyId=" + this.partyId + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartyID(Messages.PartyIDEventPayload partyId) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.PARTY_ID, null);
            Intrinsics.checkNotNullParameter(partyId, "partyId");
            this.partyId = partyId;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GetBleTokenStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "tokenStatus", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "getTokenStatus", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$BLETokensStatusEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetBleTokenStatus extends HawkeyeAGTDirectiveResponse {
        private final Messages.BLETokensStatusEventPayload tokenStatus;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetBleTokenStatus) && Intrinsics.areEqual(this.tokenStatus, ((GetBleTokenStatus) other).tokenStatus);
        }

        public int hashCode() {
            return this.tokenStatus.hashCode();
        }

        public String toString() {
            return "GetBleTokenStatus(tokenStatus=" + this.tokenStatus + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBleTokenStatus(Messages.BLETokensStatusEventPayload tokenStatus) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.BLE_TOKEN_STATUS, null);
            Intrinsics.checkNotNullParameter(tokenStatus, "tokenStatus");
            this.tokenStatus = tokenStatus;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$PersonalizedColor;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;", "personalizedColor", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;", "getPersonalizedColor", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$PersonalizedColorEventPayload;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PersonalizedColor extends HawkeyeAGTDirectiveResponse {
        private final Messages.PersonalizedColorEventPayload personalizedColor;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PersonalizedColor) && Intrinsics.areEqual(this.personalizedColor, ((PersonalizedColor) other).personalizedColor);
        }

        public int hashCode() {
            return this.personalizedColor.hashCode();
        }

        public String toString() {
            return "PersonalizedColor(personalizedColor=" + this.personalizedColor + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PersonalizedColor(Messages.PersonalizedColorEventPayload personalizedColor) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.PERSONALIZED_COLOR, null);
            Intrinsics.checkNotNullParameter(personalizedColor, "personalizedColor");
            this.personalizedColor = personalizedColor;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetBleTokenAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetBleTokenAck extends HawkeyeAGTDirectiveResponse {
        private final boolean success;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetBleTokenAck) && this.success == ((SetBleTokenAck) other).success;
        }

        public int hashCode() {
            boolean z = this.success;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "SetBleTokenAck(success=" + this.success + ')';
        }

        public SetBleTokenAck(boolean z) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.SET_BLE_TOKEN, null);
            this.success = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GestureAccessibilityStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "", "enabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GestureAccessibilityStatus extends HawkeyeAGTDirectiveResponse {
        private final boolean enabled;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GestureAccessibilityStatus) && this.enabled == ((GestureAccessibilityStatus) other).enabled;
        }

        public int hashCode() {
            boolean z = this.enabled;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "GestureAccessibilityStatus(enabled=" + this.enabled + ')';
        }

        public GestureAccessibilityStatus(boolean z) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.GESTURE_ACCESSIBILITY_STATUS, null);
            this.enabled = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetGestureAccessibilityAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SetGestureAccessibilityAck extends HawkeyeAGTDirectiveResponse {
        public static final SetGestureAccessibilityAck INSTANCE = new SetGestureAccessibilityAck();

        private SetGestureAccessibilityAck() {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.SET_GESTURE_ACCESSIBILITY_ACK, null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GetReducedBrightnessStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "", "enabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetReducedBrightnessStatus extends HawkeyeAGTDirectiveResponse {
        private final boolean enabled;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetReducedBrightnessStatus) && this.enabled == ((GetReducedBrightnessStatus) other).enabled;
        }

        public int hashCode() {
            boolean z = this.enabled;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "GetReducedBrightnessStatus(enabled=" + this.enabled + ')';
        }

        public GetReducedBrightnessStatus(boolean z) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.GET_REDUCED_BRIGHTNESS, null);
            this.enabled = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetReducedBrightnessAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SetReducedBrightnessAck extends HawkeyeAGTDirectiveResponse {
        public static final SetReducedBrightnessAck INSTANCE = new SetReducedBrightnessAck();

        private SetReducedBrightnessAck() {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.SET_REDUCED_BRIGHTNESS_ACK, null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GetLedsDisabledStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "", "enabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetLedsDisabledStatus extends HawkeyeAGTDirectiveResponse {
        private final boolean enabled;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetLedsDisabledStatus) && this.enabled == ((GetLedsDisabledStatus) other).enabled;
        }

        public int hashCode() {
            boolean z = this.enabled;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "GetLedsDisabledStatus(enabled=" + this.enabled + ')';
        }

        public GetLedsDisabledStatus(boolean z) {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.GET_LEDS_DISABLED_STATUS, null);
            this.enabled = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetDisableLedsAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SetDisableLedsAck extends HawkeyeAGTDirectiveResponse {
        public static final SetDisableLedsAck INSTANCE = new SetDisableLedsAck();

        private SetDisableLedsAck() {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.SET_DISABLE_LEDS_ACK, null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$SetPersonalizedColorAck;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SetPersonalizedColorAck extends HawkeyeAGTDirectiveResponse {
        public static final SetPersonalizedColorAck INSTANCE = new SetPersonalizedColorAck();

        private SetPersonalizedColorAck() {
            super(HawkeyeAGTCustomDirectiveResponseDescriptor.SET_PERSONALIZED_COLOR, null);
        }
    }
}
