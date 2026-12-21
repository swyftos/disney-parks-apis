package com.disney.wdpro.hawkeye.headless.agt.directive.gesture;

import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponse;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeAGTGestureMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeAGTGestureMapper;", "", "()V", "map", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeGestureType;", "gestureResponse", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse$GestureDetected;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTGestureMapper {

    /* JADX INFO: compiled from: HawkeyeAGTGestureMapper.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeAGTGestureEvent.values().length];
            try {
                iArr[HawkeyeAGTGestureEvent.NO_GESTURE_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.SINGLE_TAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.DOUBLE_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.TRIPLE_TAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.QUICK_PUSH_PUNCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.QUICK_BACKWARD_PULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.WAVE_WASHING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.CIRCLE_FRONT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.PERFECT_CAST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.DIAGONAL_ACROSS_DOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[HawkeyeAGTGestureEvent.SLASH_Z.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final HawkeyeGestureType map(HawkeyeAGTDirectiveResponse.GestureDetected gestureResponse) {
        HawkeyeAGTGestureEvent hawkeyeAGTGestureEvent;
        Intrinsics.checkNotNullParameter(gestureResponse, "gestureResponse");
        HawkeyeAGTGestureEvent[] hawkeyeAGTGestureEventArrValues = HawkeyeAGTGestureEvent.values();
        int length = hawkeyeAGTGestureEventArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                hawkeyeAGTGestureEvent = null;
                break;
            }
            hawkeyeAGTGestureEvent = hawkeyeAGTGestureEventArrValues[i];
            if (hawkeyeAGTGestureEvent.getValue() == gestureResponse.getGesturePayload().getDetectedGestureBitmap()) {
                break;
            }
            i++;
        }
        if (hawkeyeAGTGestureEvent == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[hawkeyeAGTGestureEvent.ordinal()]) {
            case 1:
                return HawkeyeGestureType.NO_GESTURE_DETECTED;
            case 2:
                return HawkeyeGestureType.SINGLE_TAP;
            case 3:
                return HawkeyeGestureType.DOUBLE_TAP;
            case 4:
                return HawkeyeGestureType.TRIPLE_TAP;
            case 5:
                return HawkeyeGestureType.QUICK_PUSH_PUNCH;
            case 6:
                return HawkeyeGestureType.QUICK_BACKWARD_PULL;
            case 7:
                return HawkeyeGestureType.WAVE_WASHING;
            case 8:
                return HawkeyeGestureType.CIRCLE_FRONT;
            case 9:
                return HawkeyeGestureType.PERFECT_CAST;
            case 10:
                return HawkeyeGestureType.DIAGONAL_ACROSS_DOWN;
            case 11:
                return HawkeyeGestureType.SLASH_Z;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
