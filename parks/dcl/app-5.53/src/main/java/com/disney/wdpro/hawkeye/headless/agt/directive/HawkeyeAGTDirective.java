package com.disney.wdpro.hawkeye.headless.agt.directive;

import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralPersonalizedColor;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAsset;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetType;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u001c\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u001c#$%&'()*+,-./0123456789:;<=>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "descriptor", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/AGTDirectiveRequestDescriptor;", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/AGTDirectiveRequestDescriptor;)V", "getDescriptor$hawkeye_headless_agt_release", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/AGTDirectiveRequestDescriptor;", "AbortAssetUpdate", "ApplyAssetUpdate", "Discover", "GetAssetVersion", "GetBLETokenStatus", "GetBatteryStatus", "GetDeviceStatus", "GetDisableLEDsStatus", "GetGestureAccessibilityStatus", "GetHapticStatus", "GetInParkExperiences", "GetPartyId", "GetPersonalizedColor", "GetReducedBrightnessStatus", "ListenForGestures", "PlayAnimation", "PlayCustomAnimation", "SendDBeacon", "SetBLETokens", "SetDisableLEDs", "SetGestureAccessibility", "SetHapticsStatus", "SetInParkExperiences", "SetPartyId", "SetPersonalizedColor", "SetReducedBrightnessEnabled", "StartAssetUpdate", "UpdateAsset", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$AbortAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$ApplyAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$Discover;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetAssetVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetBLETokenStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetBatteryStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetDeviceStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetDisableLEDsStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetGestureAccessibilityStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetHapticStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetInParkExperiences;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetPartyId;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetPersonalizedColor;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetReducedBrightnessStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$ListenForGestures;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayCustomAnimation;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SendDBeacon;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetBLETokens;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetDisableLEDs;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetGestureAccessibility;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetHapticsStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetInParkExperiences;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetPartyId;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetPersonalizedColor;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetReducedBrightnessEnabled;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$StartAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$UpdateAsset;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class HawkeyeAGTDirective {
    private final AGTDirectiveRequestDescriptor descriptor;

    public /* synthetic */ HawkeyeAGTDirective(AGTDirectiveRequestDescriptor aGTDirectiveRequestDescriptor, DefaultConstructorMarker defaultConstructorMarker) {
        this(aGTDirectiveRequestDescriptor);
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$Discover;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Discover extends HawkeyeAGTDirective {
        public static final Discover INSTANCE = new Discover();

        private Discover() {
            super(HawkeyeAGTAlexaDirectiveDescriptor.DISCOVERY, null);
        }
    }

    private HawkeyeAGTDirective(AGTDirectiveRequestDescriptor aGTDirectiveRequestDescriptor) {
        this.descriptor = aGTDirectiveRequestDescriptor;
    }

    /* JADX INFO: renamed from: getDescriptor$hawkeye_headless_agt_release, reason: from getter */
    public final AGTDirectiveRequestDescriptor getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetBatteryStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetBatteryStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetBatteryStatus) && Intrinsics.areEqual(this.gadget, ((GetBatteryStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetBatteryStatus(gadget=" + this.gadget + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBatteryStatus(Gadget gadget) {
            super(HawkeyeAGTCustomDirectiveDescriptor.GET_BATTERY_STATUS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$Animation;", "animations", "Ljava/util/List;", "getAnimations", "()Ljava/util/List;", "Animation", "AnimationId", "AnimationType", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PlayAnimation extends HawkeyeAGTDirective {
        private final List<Animation> animations;
        private final Gadget gadget;

        /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$Animation;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationId;", "id", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationId;", "getId", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationId;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Animation {
            public final AnimationId getId() {
                return null;
            }
        }

        /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationId;", "", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AnimationId {
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlayAnimation)) {
                return false;
            }
            PlayAnimation playAnimation = (PlayAnimation) other;
            return Intrinsics.areEqual(this.gadget, playAnimation.gadget) && Intrinsics.areEqual(this.animations, playAnimation.animations);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.animations.hashCode();
        }

        public String toString() {
            return "PlayAnimation(gadget=" + this.gadget + ", animations=" + this.animations + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        public final List<Animation> getAnimations() {
            return this.animations;
        }

        /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "LED", "HAPTICS", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum AnimationType {
            LED(0),
            HAPTICS(1);

            private final int type;

            AnimationType(int i) {
                this.type = i;
            }

            public final int getType() {
                return this.type;
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\tR\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\tR\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\tR\u0017\u0010#\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\t¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayCustomAnimation;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationType;", "animationType", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationType;", "getAnimationType", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$PlayAnimation$AnimationType;", "", "animationData", "[B", "getAnimationData", "()[B", "offsetInMilliseconds", "I", "getOffsetInMilliseconds", "layer", "getLayer", "loop", "getLoop", "afterglowTimeoutMs", "getAfterglowTimeoutMs", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PlayCustomAnimation extends HawkeyeAGTDirective {
        private final int afterglowTimeoutMs;
        private final byte[] animationData;
        private final PlayAnimation.AnimationType animationType;
        private final Gadget gadget;
        private final int layer;
        private final int loop;
        private final int offsetInMilliseconds;

        public String toString() {
            return "PlayCustomAnimation(gadget=" + this.gadget + ", animationType=" + this.animationType + ", animationData=" + Arrays.toString(this.animationData) + ", offsetInMilliseconds=" + this.offsetInMilliseconds + ", layer=" + this.layer + ", loop=" + this.loop + ", afterglowTimeoutMs=" + this.afterglowTimeoutMs + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        public final PlayAnimation.AnimationType getAnimationType() {
            return this.animationType;
        }

        public final byte[] getAnimationData() {
            return this.animationData;
        }

        public final int getOffsetInMilliseconds() {
            return this.offsetInMilliseconds;
        }

        public final int getLayer() {
            return this.layer;
        }

        public final int getLoop() {
            return this.loop;
        }

        public final int getAfterglowTimeoutMs() {
            return this.afterglowTimeoutMs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(PlayCustomAnimation.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective.PlayCustomAnimation");
            PlayCustomAnimation playCustomAnimation = (PlayCustomAnimation) other;
            return Intrinsics.areEqual(this.gadget, playCustomAnimation.gadget) && this.animationType == playCustomAnimation.animationType && Arrays.equals(this.animationData, playCustomAnimation.animationData) && this.offsetInMilliseconds == playCustomAnimation.offsetInMilliseconds && this.layer == playCustomAnimation.layer && this.loop == playCustomAnimation.loop && this.afterglowTimeoutMs == playCustomAnimation.afterglowTimeoutMs;
        }

        public int hashCode() {
            return (((((((((((this.gadget.hashCode() * 31) + this.animationType.hashCode()) * 31) + Arrays.hashCode(this.animationData)) * 31) + this.offsetInMilliseconds) * 31) + this.layer) * 31) + this.loop) * 31) + Integer.hashCode(this.afterglowTimeoutMs);
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetHapticStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetHapticStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetHapticStatus) && Intrinsics.areEqual(this.gadget, ((GetHapticStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetHapticStatus(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetHapticsStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "", "enabled", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetHapticsStatus extends HawkeyeAGTDirective {
        private final boolean enabled;
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetHapticsStatus)) {
                return false;
            }
            SetHapticsStatus setHapticsStatus = (SetHapticsStatus) other;
            return Intrinsics.areEqual(this.gadget, setHapticsStatus.gadget) && this.enabled == setHapticsStatus.enabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.gadget.hashCode() * 31;
            boolean z = this.enabled;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "SetHapticsStatus(gadget=" + this.gadget + ", enabled=" + this.enabled + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetHapticsStatus(Gadget gadget, boolean z) {
            super(HawkeyeAGTCustomDirectiveDescriptor.SET_HAPTIC_STATUS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.enabled = z;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetInParkExperiences;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetInParkExperiences extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetInParkExperiences) && Intrinsics.areEqual(this.gadget, ((GetInParkExperiences) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetInParkExperiences(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetInParkExperiences;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "", "enabled", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Z", "getEnabled", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetInParkExperiences extends HawkeyeAGTDirective {
        private final boolean enabled;
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetInParkExperiences)) {
                return false;
            }
            SetInParkExperiences setInParkExperiences = (SetInParkExperiences) other;
            return Intrinsics.areEqual(this.gadget, setInParkExperiences.gadget) && this.enabled == setInParkExperiences.enabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.gadget.hashCode() * 31;
            boolean z = this.enabled;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "SetInParkExperiences(gadget=" + this.gadget + ", enabled=" + this.enabled + ')';
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetInParkExperiences(Gadget gadget, boolean z) {
            super(HawkeyeAGTCustomDirectiveDescriptor.SET_IN_PARK_EXPERIENCES, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.enabled = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetDeviceStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetDeviceStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetDeviceStatus) && Intrinsics.areEqual(this.gadget, ((GetDeviceStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetDeviceStatus(gadget=" + this.gadget + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetDeviceStatus(Gadget gadget) {
            super(HawkeyeAGTCustomDirectiveDescriptor.GET_DEVICE_STATUS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$ListenForGestures;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "", "disableGestures", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Z", "getDisableGestures", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ListenForGestures extends HawkeyeAGTDirective {
        private final boolean disableGestures;
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListenForGestures)) {
                return false;
            }
            ListenForGestures listenForGestures = (ListenForGestures) other;
            return Intrinsics.areEqual(this.gadget, listenForGestures.gadget) && this.disableGestures == listenForGestures.disableGestures;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.gadget.hashCode() * 31;
            boolean z = this.disableGestures;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "ListenForGestures(gadget=" + this.gadget + ", disableGestures=" + this.disableGestures + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        public final boolean getDisableGestures() {
            return this.disableGestures;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListenForGestures(Gadget gadget, boolean z) {
            super(HawkeyeAGTCustomDirectiveDescriptor.GESTURE_LISTEN, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.disableGestures = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$StartAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "endpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "typeOfAsset", "assetSetVersion", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getTypeOfAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getAssetSetVersion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class StartAssetUpdate extends HawkeyeAGTDirective {
        private final String assetSetVersion;
        private final String endpointId;
        private final HawkeyeAGTAssetType typeOfAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartAssetUpdate)) {
                return false;
            }
            StartAssetUpdate startAssetUpdate = (StartAssetUpdate) other;
            return Intrinsics.areEqual(this.endpointId, startAssetUpdate.endpointId) && this.typeOfAsset == startAssetUpdate.typeOfAsset && Intrinsics.areEqual(this.assetSetVersion, startAssetUpdate.assetSetVersion);
        }

        public int hashCode() {
            return (((this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode()) * 31) + this.assetSetVersion.hashCode();
        }

        public String toString() {
            return "StartAssetUpdate(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ", assetSetVersion=" + this.assetSetVersion + ')';
        }

        public final String getEndpointId() {
            return this.endpointId;
        }

        public final HawkeyeAGTAssetType getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public final String getAssetSetVersion() {
            return this.assetSetVersion;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartAssetUpdate(String endpointId, HawkeyeAGTAssetType typeOfAsset, String assetSetVersion) {
            super(HawkeyeAGTCustomDirectiveDescriptor.START_ASSET_UPDATE, null);
            Intrinsics.checkNotNullParameter(endpointId, "endpointId");
            Intrinsics.checkNotNullParameter(typeOfAsset, "typeOfAsset");
            Intrinsics.checkNotNullParameter(assetSetVersion, "assetSetVersion");
            this.endpointId = endpointId;
            this.typeOfAsset = typeOfAsset;
            this.assetSetVersion = assetSetVersion;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$UpdateAsset;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "endpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "typeOfAsset", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAsset;", "asset", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAsset;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getTypeOfAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAsset;", "getAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAsset;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class UpdateAsset extends HawkeyeAGTDirective {
        private final HawkeyeAGTAsset asset;
        private final String endpointId;
        private final HawkeyeAGTAssetType typeOfAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAsset)) {
                return false;
            }
            UpdateAsset updateAsset = (UpdateAsset) other;
            return Intrinsics.areEqual(this.endpointId, updateAsset.endpointId) && this.typeOfAsset == updateAsset.typeOfAsset && Intrinsics.areEqual(this.asset, updateAsset.asset);
        }

        public int hashCode() {
            return (((this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode()) * 31) + this.asset.hashCode();
        }

        public String toString() {
            return "UpdateAsset(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ", asset=" + this.asset + ')';
        }

        public final String getEndpointId() {
            return this.endpointId;
        }

        public final HawkeyeAGTAssetType getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public final HawkeyeAGTAsset getAsset() {
            return this.asset;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateAsset(String endpointId, HawkeyeAGTAssetType typeOfAsset, HawkeyeAGTAsset asset) {
            super(HawkeyeAGTCustomDirectiveDescriptor.UPDATE_ASSET, null);
            Intrinsics.checkNotNullParameter(endpointId, "endpointId");
            Intrinsics.checkNotNullParameter(typeOfAsset, "typeOfAsset");
            Intrinsics.checkNotNullParameter(asset, "asset");
            this.endpointId = endpointId;
            this.typeOfAsset = typeOfAsset;
            this.asset = asset;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$ApplyAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "endpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "typeOfAsset", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getTypeOfAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ApplyAssetUpdate extends HawkeyeAGTDirective {
        private final String endpointId;
        private final HawkeyeAGTAssetType typeOfAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApplyAssetUpdate)) {
                return false;
            }
            ApplyAssetUpdate applyAssetUpdate = (ApplyAssetUpdate) other;
            return Intrinsics.areEqual(this.endpointId, applyAssetUpdate.endpointId) && this.typeOfAsset == applyAssetUpdate.typeOfAsset;
        }

        public int hashCode() {
            return (this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode();
        }

        public String toString() {
            return "ApplyAssetUpdate(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ')';
        }

        public final String getEndpointId() {
            return this.endpointId;
        }

        public final HawkeyeAGTAssetType getTypeOfAsset() {
            return this.typeOfAsset;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplyAssetUpdate(String endpointId, HawkeyeAGTAssetType typeOfAsset) {
            super(HawkeyeAGTCustomDirectiveDescriptor.APPLY_ASSET_UPDATE, null);
            Intrinsics.checkNotNullParameter(endpointId, "endpointId");
            Intrinsics.checkNotNullParameter(typeOfAsset, "typeOfAsset");
            this.endpointId = endpointId;
            this.typeOfAsset = typeOfAsset;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetAssetVersion;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "endpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "typeOfAsset", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEndpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getTypeOfAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetAssetVersion extends HawkeyeAGTDirective {
        private final String endpointId;
        private final HawkeyeAGTAssetType typeOfAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetAssetVersion)) {
                return false;
            }
            GetAssetVersion getAssetVersion = (GetAssetVersion) other;
            return Intrinsics.areEqual(this.endpointId, getAssetVersion.endpointId) && this.typeOfAsset == getAssetVersion.typeOfAsset;
        }

        public int hashCode() {
            return (this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode();
        }

        public String toString() {
            return "GetAssetVersion(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ')';
        }

        public final String getEndpointId() {
            return this.endpointId;
        }

        public final HawkeyeAGTAssetType getTypeOfAsset() {
            return this.typeOfAsset;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetAssetVersion(String endpointId, HawkeyeAGTAssetType typeOfAsset) {
            super(HawkeyeAGTCustomDirectiveDescriptor.GET_ASSET_VERSION, null);
            Intrinsics.checkNotNullParameter(endpointId, "endpointId");
            Intrinsics.checkNotNullParameter(typeOfAsset, "typeOfAsset");
            this.endpointId = endpointId;
            this.typeOfAsset = typeOfAsset;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$AbortAssetUpdate;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "endpointId", "Ljava/lang/String;", "getEndpointId", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "typeOfAsset", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "getTypeOfAsset", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetType;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AbortAssetUpdate extends HawkeyeAGTDirective {
        private final String endpointId;
        private final HawkeyeAGTAssetType typeOfAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AbortAssetUpdate)) {
                return false;
            }
            AbortAssetUpdate abortAssetUpdate = (AbortAssetUpdate) other;
            return Intrinsics.areEqual(this.endpointId, abortAssetUpdate.endpointId) && this.typeOfAsset == abortAssetUpdate.typeOfAsset;
        }

        public int hashCode() {
            return (this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode();
        }

        public String toString() {
            return "AbortAssetUpdate(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ')';
        }

        public final String getEndpointId() {
            return this.endpointId;
        }

        public final HawkeyeAGTAssetType getTypeOfAsset() {
            return this.typeOfAsset;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetPartyId;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetPartyId extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetPartyId) && Intrinsics.areEqual(this.gadget, ((GetPartyId) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetPartyId(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetPartyId;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "partyId", "I", "getPartyId", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetPartyId extends HawkeyeAGTDirective {
        private final Gadget gadget;
        private final int partyId;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetPartyId)) {
                return false;
            }
            SetPartyId setPartyId = (SetPartyId) other;
            return Intrinsics.areEqual(this.gadget, setPartyId.gadget) && this.partyId == setPartyId.partyId;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Integer.hashCode(this.partyId);
        }

        public String toString() {
            return "SetPartyId(gadget=" + this.gadget + ", partyId=" + this.partyId + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        public final int getPartyId() {
            return this.partyId;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetBLETokenStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetBLETokenStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetBLETokenStatus) && Intrinsics.areEqual(this.gadget, ((GetBLETokenStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetBLETokenStatus(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetBLETokens;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "", "tokens", "Ljava/util/List;", "getTokens", "()Ljava/util/List;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetBLETokens extends HawkeyeAGTDirective {
        private final Gadget gadget;
        private final List<String> tokens;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetBLETokens)) {
                return false;
            }
            SetBLETokens setBLETokens = (SetBLETokens) other;
            return Intrinsics.areEqual(this.gadget, setBLETokens.gadget) && Intrinsics.areEqual(this.tokens, setBLETokens.tokens);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.tokens.hashCode();
        }

        public String toString() {
            return "SetBLETokens(gadget=" + this.gadget + ", tokens=" + this.tokens + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        public final List<String> getTokens() {
            return this.tokens;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SendDBeacon;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "beacon", "Ljava/lang/String;", "getBeacon", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SendDBeacon extends HawkeyeAGTDirective {
        private final String beacon;
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SendDBeacon)) {
                return false;
            }
            SendDBeacon sendDBeacon = (SendDBeacon) other;
            return Intrinsics.areEqual(this.gadget, sendDBeacon.gadget) && Intrinsics.areEqual(this.beacon, sendDBeacon.beacon);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.beacon.hashCode();
        }

        public String toString() {
            return "SendDBeacon(gadget=" + this.gadget + ", beacon=" + this.beacon + ')';
        }

        public final String getBeacon() {
            return this.beacon;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetPersonalizedColor;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetPersonalizedColor extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetPersonalizedColor) && Intrinsics.areEqual(this.gadget, ((GetPersonalizedColor) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetPersonalizedColor(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetPersonalizedColor;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralPersonalizedColor;", "colors", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralPersonalizedColor;", "getColors", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralPersonalizedColor;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetPersonalizedColor extends HawkeyeAGTDirective {
        private final HawkeyePeripheralPersonalizedColor colors;
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetPersonalizedColor)) {
                return false;
            }
            SetPersonalizedColor setPersonalizedColor = (SetPersonalizedColor) other;
            return Intrinsics.areEqual(this.gadget, setPersonalizedColor.gadget) && Intrinsics.areEqual(this.colors, setPersonalizedColor.colors);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.colors.hashCode();
        }

        public String toString() {
            return "SetPersonalizedColor(gadget=" + this.gadget + ", colors=" + this.colors + ')';
        }

        public final HawkeyePeripheralPersonalizedColor getColors() {
            return this.colors;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetGestureAccessibilityStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetGestureAccessibilityStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetGestureAccessibilityStatus) && Intrinsics.areEqual(this.gadget, ((GetGestureAccessibilityStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetGestureAccessibilityStatus(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetGestureAccessibility;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "", "isEnabled", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Z", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetGestureAccessibility extends HawkeyeAGTDirective {
        private final Gadget gadget;
        private final boolean isEnabled;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetGestureAccessibility)) {
                return false;
            }
            SetGestureAccessibility setGestureAccessibility = (SetGestureAccessibility) other;
            return Intrinsics.areEqual(this.gadget, setGestureAccessibility.gadget) && this.isEnabled == setGestureAccessibility.isEnabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.gadget.hashCode() * 31;
            boolean z = this.isEnabled;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "SetGestureAccessibility(gadget=" + this.gadget + ", isEnabled=" + this.isEnabled + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX INFO: renamed from: isEnabled, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetGestureAccessibility(Gadget gadget, boolean z) {
            super(HawkeyeAGTCustomDirectiveDescriptor.SET_GESTURE_ACCESSIBILITY_ENABLED, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.isEnabled = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetReducedBrightnessStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetReducedBrightnessStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetReducedBrightnessStatus) && Intrinsics.areEqual(this.gadget, ((GetReducedBrightnessStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetReducedBrightnessStatus(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetReducedBrightnessEnabled;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "", "isEnabled", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Z", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetReducedBrightnessEnabled extends HawkeyeAGTDirective {
        private final Gadget gadget;
        private final boolean isEnabled;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetReducedBrightnessEnabled)) {
                return false;
            }
            SetReducedBrightnessEnabled setReducedBrightnessEnabled = (SetReducedBrightnessEnabled) other;
            return Intrinsics.areEqual(this.gadget, setReducedBrightnessEnabled.gadget) && this.isEnabled == setReducedBrightnessEnabled.isEnabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.gadget.hashCode() * 31;
            boolean z = this.isEnabled;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "SetReducedBrightnessEnabled(gadget=" + this.gadget + ", isEnabled=" + this.isEnabled + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX INFO: renamed from: isEnabled, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetReducedBrightnessEnabled(Gadget gadget, boolean z) {
            super(HawkeyeAGTCustomDirectiveDescriptor.SET_REDUCED_BRIGHTNESS_ENABLED, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.isEnabled = z;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$GetDisableLEDsStatus;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class GetDisableLEDsStatus extends HawkeyeAGTDirective {
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetDisableLEDsStatus) && Intrinsics.areEqual(this.gadget, ((GetDisableLEDsStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        public String toString() {
            return "GetDisableLEDsStatus(gadget=" + this.gadget + ')';
        }

        public final Gadget getGadget() {
            return this.gadget;
        }
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirective.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective$SetDisableLEDs;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "", "disableLeds", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "getGadget", "()Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "Z", "getDisableLeds", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SetDisableLEDs extends HawkeyeAGTDirective {
        private final boolean disableLeds;
        private final Gadget gadget;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetDisableLEDs)) {
                return false;
            }
            SetDisableLEDs setDisableLEDs = (SetDisableLEDs) other;
            return Intrinsics.areEqual(this.gadget, setDisableLEDs.gadget) && this.disableLeds == setDisableLEDs.disableLeds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.gadget.hashCode() * 31;
            boolean z = this.disableLeds;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "SetDisableLEDs(gadget=" + this.gadget + ", disableLeds=" + this.disableLeds + ')';
        }

        public final boolean getDisableLeds() {
            return this.disableLeds;
        }

        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetDisableLEDs(Gadget gadget, boolean z) {
            super(HawkeyeAGTCustomDirectiveDescriptor.SET_DISABLE_LEDS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.disableLeds = z;
        }
    }
}
