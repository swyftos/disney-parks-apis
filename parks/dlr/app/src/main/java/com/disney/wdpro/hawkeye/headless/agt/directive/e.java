package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/j;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Companion", "f", "APP_ID", "BATTERY_STATUS", "HAPTICS_STATUS", "IN_PARK_EXPERIENCES_STATUS", "GESTURE_DETECTION", "ASSETS_VERSIONS", "ACK", "DEVICE_STATUS", "PARTY_ID", "BLE_TOKEN_STATUS", "PERSONALIZED_COLOR", "SET_PERSONALIZED_COLOR", "INTERACTIVE_WAS_PROMPTED", "INTERACTIVE_WAS_COMPLETED", "SET_BLE_TOKEN", "GESTURE_ACCESSIBILITY_STATUS", "SET_GESTURE_ACCESSIBILITY_ACK", "GET_REDUCED_BRIGHTNESS", "SET_REDUCED_BRIGHTNESS_ACK", "GET_LEDS_DISABLED_STATUS", "SET_DISABLE_LEDS_ACK", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum e implements com.disney.wdpro.hawkeye.headless.agt.directive.j {
    APP_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.b

        @NotNull
        private final String responseName = "AppId";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    BATTERY_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.d

        @NotNull
        private final String responseName = "BatteryStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    HAPTICS_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.l

        @NotNull
        private final String responseName = "HapticsStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    IN_PARK_EXPERIENCES_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.o

        @NotNull
        private final String responseName = "InParkExperiencesStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    GESTURE_DETECTION { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.i

        @NotNull
        private final String responseName = "Detected";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Gesture";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    ASSETS_VERSIONS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.c

        @NotNull
        private final String responseName = "Version";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.Asset";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.a

        @NotNull
        private final String responseName = "Ack";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    DEVICE_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.g

        @NotNull
        private final String responseName = "DeviceStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    PARTY_ID { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.p

        @NotNull
        private final String responseName = "PartyIDStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    BLE_TOKEN_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.e

        @NotNull
        private final String responseName = "BLETokensNeedRefresh";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    PERSONALIZED_COLOR { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.q

        @NotNull
        private final String responseName = "PersonalizedColorStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    SET_PERSONALIZED_COLOR { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.u

        @NotNull
        private final String responseName = "SetPersonalizedColor";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    INTERACTIVE_WAS_PROMPTED { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.n

        @NotNull
        private final String responseName = "InteractiveWasPrompted";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    INTERACTIVE_WAS_COMPLETED { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.m

        @NotNull
        private final String responseName = "InteractiveWasCompleted";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    SET_BLE_TOKEN { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.r

        @NotNull
        private final String responseName = "SetBLETokens";

        @NotNull
        private final String responseNamespace = "Custom.DisneyMagicBand.InPark";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    GESTURE_ACCESSIBILITY_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.h

        @NotNull
        private final String responseName = "GestureAccessibilityStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    SET_GESTURE_ACCESSIBILITY_ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.t

        @NotNull
        private final String responseName = "SetGestureAccessibility";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    GET_REDUCED_BRIGHTNESS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.k

        @NotNull
        private final String responseName = "ReducedBrightnessStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    SET_REDUCED_BRIGHTNESS_ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.v

        @NotNull
        private final String responseName = "SetReducedBrightness";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    GET_LEDS_DISABLED_STATUS { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.j

        @NotNull
        private final String responseName = "DisabledLEDSStatus";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    },
    SET_DISABLE_LEDS_ACK { // from class: com.disney.wdpro.hawkeye.headless.agt.directive.e.s

        @NotNull
        private final String responseName = "SetDisabledLEDS";

        @NotNull
        private final String responseNamespace = com.disney.wdpro.hawkeye.headless.agt.directive.k.CUSTOM.getValue() + ".DisneyMagicBand.System";

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseName() {
            return this.responseName;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.directive.e
        @NotNull
        public String getResponseNamespace() {
            return this.responseNamespace;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.e$f, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/e$f;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "directiveName", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/e;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/agt/directive/e;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeAGTDirectiveResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTDirectiveResponse.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTCustomDirectiveResponseDescriptor$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,206:1\n1400#2,2:207\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTDirectiveResponse.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTCustomDirectiveResponseDescriptor$Companion\n*L\n189#1:207,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final e a(@NotNull String directiveName) {
            Intrinsics.checkNotNullParameter(directiveName, "directiveName");
            for (e eVar : e.values()) {
                if (Intrinsics.areEqual(eVar.getResponseName(), directiveName)) {
                    return eVar;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<e> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public abstract /* synthetic */ String getResponseName();

    @NotNull
    public abstract /* synthetic */ String getResponseNamespace();
}
