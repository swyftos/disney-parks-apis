package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTCustomDirectiveResponseDescriptor;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponseDescriptor;", "(Ljava/lang/String;I)V", "APP_ID", "BATTERY_STATUS", "HAPTICS_STATUS", "IN_PARK_EXPERIENCES_STATUS", "GESTURE_DETECTION", "ASSETS_VERSIONS", "ACK", "DEVICE_STATUS", "PARTY_ID", "BLE_TOKEN_STATUS", "PERSONALIZED_COLOR", "SET_PERSONALIZED_COLOR", "SET_BLE_TOKEN", "GESTURE_ACCESSIBILITY_STATUS", "SET_GESTURE_ACCESSIBILITY_ACK", "GET_REDUCED_BRIGHTNESS", "SET_REDUCED_BRIGHTNESS_ACK", "GET_LEDS_DISABLED_STATUS", "SET_DISABLE_LEDS_ACK", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HawkeyeAGTCustomDirectiveResponseDescriptor implements HawkeyeAGTDirectiveResponseDescriptor {
    APP_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.APP_ID
        private final String responseName = "AppId";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    BATTERY_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.BATTERY_STATUS
        private final String responseName = "BatteryStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    HAPTICS_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.HAPTICS_STATUS
        private final String responseName = "HapticsStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    IN_PARK_EXPERIENCES_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.IN_PARK_EXPERIENCES_STATUS
        private final String responseName = "InParkExperiencesStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    GESTURE_DETECTION { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.GESTURE_DETECTION
        private final String responseName = "Detected";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.Gesture";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    ASSETS_VERSIONS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.ASSETS_VERSIONS
        private final String responseName = "Version";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.ACK
        private final String responseName = "Ack";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    DEVICE_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.DEVICE_STATUS
        private final String responseName = "DeviceStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    PARTY_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.PARTY_ID
        private final String responseName = "PartyIDStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    BLE_TOKEN_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.BLE_TOKEN_STATUS
        private final String responseName = "BLETokensNeedRefresh";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    PERSONALIZED_COLOR { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.PERSONALIZED_COLOR
        private final String responseName = "PersonalizedColorStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    SET_PERSONALIZED_COLOR { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.SET_PERSONALIZED_COLOR
        private final String responseName = "SetPersonalizedColor";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    SET_BLE_TOKEN { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.SET_BLE_TOKEN
        private final String responseName = "SetBLETokens";
        private final String responseNamespace = "Custom.DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    GESTURE_ACCESSIBILITY_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.GESTURE_ACCESSIBILITY_STATUS
        private final String responseName = "GestureAccessibilityStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    SET_GESTURE_ACCESSIBILITY_ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.SET_GESTURE_ACCESSIBILITY_ACK
        private final String responseName = "SetGestureAccessibility";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    GET_REDUCED_BRIGHTNESS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.GET_REDUCED_BRIGHTNESS
        private final String responseName = "ReducedBrightnessStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    SET_REDUCED_BRIGHTNESS_ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.SET_REDUCED_BRIGHTNESS_ACK
        private final String responseName = "SetReducedBrightness";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    GET_LEDS_DISABLED_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.GET_LEDS_DISABLED_STATUS
        private final String responseName = "DisabledLEDSStatus";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    },
    SET_DISABLE_LEDS_ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTCustomDirectiveResponseDescriptor.SET_DISABLE_LEDS_ACK
        private final String responseName = "SetDisabledLEDS";
        private final String responseNamespace = HawkeyeAGTDirectivesNamespacePrefix.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponseDescriptor
        public String getResponseName() {
            return this.responseName;
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* synthetic */ HawkeyeAGTCustomDirectiveResponseDescriptor(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTCustomDirectiveResponseDescriptor$Companion;", "", "()V", "matchForName", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTCustomDirectiveResponseDescriptor;", "directiveName", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HawkeyeAGTCustomDirectiveResponseDescriptor matchForName(String directiveName) {
            Intrinsics.checkNotNullParameter(directiveName, "directiveName");
            for (HawkeyeAGTCustomDirectiveResponseDescriptor hawkeyeAGTCustomDirectiveResponseDescriptor : HawkeyeAGTCustomDirectiveResponseDescriptor.values()) {
                if (Intrinsics.areEqual(hawkeyeAGTCustomDirectiveResponseDescriptor.getResponseName(), directiveName)) {
                    return hawkeyeAGTCustomDirectiveResponseDescriptor;
                }
            }
            return null;
        }
    }
}
