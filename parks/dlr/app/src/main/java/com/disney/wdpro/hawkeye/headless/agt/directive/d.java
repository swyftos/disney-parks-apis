package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\"\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/d;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Companion", "c", "GET_BATTERY_STATUS", "PLAY_ANIMATION_BY_ID", "PLAY_CUSTOM_ANIMATION", "GET_HAPTIC_STATUS", "GET_DEVICE_STATUS", "SET_HAPTIC_STATUS", "GET_IN_PARK_EXPERIENCES", "SET_IN_PARK_EXPERIENCES", "START_ASSET_UPDATE", "UPDATE_ASSET", "APPLY_ASSET_UPDATE", "GET_ASSET_VERSION", "ABORT_ASSET_UPDATE", "GESTURE_LISTEN", "SET_PARTY_ID", "GET_PARTY_ID", "GET_BLE_TOKEN_STATUS", "SET_BLE_TOKENS", "SEND_D_BEACON", "SET_PERSONALIZED_COLOR", "GET_PERSONALIZED_COLOR", "INTERACTIVE_WAS_PROMPTED", "INTERACTIVE_WAS_COMPLETED", "GET_GESTURE_ACCESSIBILITY_STATUS", "SET_GESTURE_ACCESSIBILITY_ENABLED", "GET_REDUCED_BRIGHTNESS_STATUS", "SET_REDUCED_BRIGHTNESS_ENABLED", "GET_DISABLE_LEDS_STATUS", "SET_DISABLE_LEDS", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum d implements com.disney.wdpro.hawkeye.headless.agt.directive.a {
    GET_BATTERY_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.f

        @NotNull
        private final String directiveName = "GetBatteryStatus";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    PLAY_ANIMATION_BY_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.r

        @NotNull
        private final String directiveName = "PlayAnimationById";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Animation";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    PLAY_CUSTOM_ANIMATION { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.s

        @NotNull
        private final String directiveName = "PlayCustomAnimation";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Animation";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_HAPTIC_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.k

        @NotNull
        private final String directiveName = "GetHapticsStatus";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_DEVICE_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.h

        @NotNull
        private final String directiveName = "GetDeviceStatus";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_HAPTIC_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.x

        @NotNull
        private final String directiveName = "SetHapticsStatus";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_IN_PARK_EXPERIENCES { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.l

        @NotNull
        private final String directiveName = "GetInParkExperiences";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_IN_PARK_EXPERIENCES { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.y

        @NotNull
        private final String directiveName = "SetInParkExperiences";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    START_ASSET_UPDATE { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.c0

        @NotNull
        private final String directiveName = "BeginUpdate";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    UPDATE_ASSET { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.d0

        @NotNull
        private final String directiveName = "UpdateAsset";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    APPLY_ASSET_UPDATE { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.b

        @NotNull
        private final String directiveName = "ApplyUpdate";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_ASSET_VERSION { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.e

        @NotNull
        private final String directiveName = "GetVersion";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    ABORT_ASSET_UPDATE { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.a

        @NotNull
        private final String directiveName = "AbortUpdate";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GESTURE_LISTEN { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.d

        @NotNull
        private final String directiveName = "Listen";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Gesture";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_PARTY_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.z

        @NotNull
        private final String directiveName = "SetPartyID";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_PARTY_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.m

        @NotNull
        private final String directiveName = "GetPartyID";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_BLE_TOKEN_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.g

        @NotNull
        private final String directiveName = "GetBLETokensStatus";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_BLE_TOKENS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.u

        @NotNull
        private final String directiveName = "SetBLETokens";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SEND_D_BEACON { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.t

        @NotNull
        private final String directiveName = "SendDBeacon";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_PERSONALIZED_COLOR { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.a0

        @NotNull
        private final String directiveName = "SetPersonalizedColor";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_PERSONALIZED_COLOR { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.n

        @NotNull
        private final String directiveName = "GetPersonalizedColor";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    INTERACTIVE_WAS_PROMPTED { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.q

        @NotNull
        private final String directiveName = "InteractiveWasPrompted";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    INTERACTIVE_WAS_COMPLETED { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.p

        @NotNull
        private final String directiveName = "InteractiveWasCompleted";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_GESTURE_ACCESSIBILITY_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.j

        @NotNull
        private final String directiveName = "GetGestureAccessibility";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_GESTURE_ACCESSIBILITY_ENABLED { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.w

        @NotNull
        private final String directiveName = "SetGestureAccessibility";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_REDUCED_BRIGHTNESS_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.o

        @NotNull
        private final String directiveName = "GetReducedBrightness";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_REDUCED_BRIGHTNESS_ENABLED { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.b0

        @NotNull
        private final String directiveName = "SetReducedBrightness";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    GET_DISABLE_LEDS_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.i

        @NotNull
        private final String directiveName = "GetDisabledLEDS";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    },
    SET_DISABLE_LEDS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.d.v

        @NotNull
        private final String directiveName = "SetDisabledLEDS";

        @NotNull
        private final String directiveNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveName() {
            return this.directiveName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.d, com.disney.wdpro.hawkeye.headless.agt.directive.a
        @NotNull
        public String getDirectiveNamespace() {
            return this.directiveNamespace;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<d> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.a
    @NotNull
    public abstract /* synthetic */ String getDirectiveName();

    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.a
    @NotNull
    public abstract /* synthetic */ String getDirectiveNamespace();
}
