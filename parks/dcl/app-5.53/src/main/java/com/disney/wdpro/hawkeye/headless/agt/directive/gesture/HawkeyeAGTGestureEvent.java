package com.disney.wdpro.hawkeye.headless.agt.directive.gesture;

import kotlin.Metadata;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: HawkeyeAGTGestureEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeAGTGestureEvent;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NO_GESTURE_DETECTED", "SINGLE_TAP", "DOUBLE_TAP", "TRIPLE_TAP", "QUICK_PUSH_PUNCH", "QUICK_BACKWARD_PULL", "WAVE_WASHING", "CIRCLE_FRONT", "PERFECT_CAST", "DIAGONAL_ACROSS_DOWN", "SLASH_Z", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum HawkeyeAGTGestureEvent {
    NO_GESTURE_DETECTED(0),
    SINGLE_TAP(2),
    DOUBLE_TAP(4),
    TRIPLE_TAP(8),
    QUICK_PUSH_PUNCH(16),
    QUICK_BACKWARD_PULL(32),
    WAVE_WASHING(64),
    CIRCLE_FRONT(128),
    PERFECT_CAST(256),
    DIAGONAL_ACROSS_DOWN(ConstantsKt.MINIMUM_BLOCK_SIZE),
    SLASH_Z(1024);

    private final int value;

    HawkeyeAGTGestureEvent(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
