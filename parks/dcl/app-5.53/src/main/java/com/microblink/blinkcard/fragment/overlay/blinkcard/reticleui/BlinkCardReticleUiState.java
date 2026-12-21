package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import com.inmobile.MMEConstants;
import com.microblink.blinkcard.fragment.overlay.reticle.ReticleView;
import com.microblink.blinkcard.fragment.overlay.reticle.StatusMessageMode;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SENSING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class BlinkCardReticleUiState {
    public static final BlinkCardReticleUiState AFTER_CARD_FLIP;
    public static final BlinkCardReticleUiState CAMERA_ANGLE_TOO_STEEP;
    public static final BlinkCardReticleUiState CAMERA_TOO_CLOSE;
    public static final BlinkCardReticleUiState CAMERA_TOO_HIGH;
    public static final BlinkCardReticleUiState DOCUMENT_NOT_FULLY_VISIBLE;
    public static final BlinkCardReticleUiState DOCUMENT_NOT_IN_HAND;
    public static final BlinkCardReticleUiState DOCUMENT_TOO_CLOSE_TO_EDGE;
    public static final BlinkCardReticleUiState ERROR_DIALOG;
    public static final BlinkCardReticleUiState FLIP_CARD;
    private static final /* synthetic */ BlinkCardReticleUiState[] IlIllIlIIl;
    public static final BlinkCardReticleUiState PROCESSING;
    public static final BlinkCardReticleUiState SCANNING_WRONG_SIDE;
    public static final BlinkCardReticleUiState SENSING;
    public static final BlinkCardReticleUiState SUCCESS;
    public final CardAnimator cardAnimator;
    public final boolean isDetectionError;
    public final boolean isProcessingError;
    final StatusMessageMode llIIlIlIIl;
    public final long minDurationMs;
    public final ReticleView.Type reticleType;
    public final boolean shouldShowInnerReticle;
    public final boolean shouldShowProgress;

    static {
        ReticleView.Type type = ReticleView.Type.DEFAULT;
        StatusMessageMode statusMessageMode = StatusMessageMode.DELAYED;
        CardAnimator cardAnimator = CardAnimator.EMPTY;
        BlinkCardReticleUiState blinkCardReticleUiState = new BlinkCardReticleUiState("SENSING", 0, type, true, false, false, false, statusMessageMode, cardAnimator, 0L);
        SENSING = blinkCardReticleUiState;
        StatusMessageMode statusMessageMode2 = StatusMessageMode.IMMEDIATE;
        BlinkCardReticleUiState blinkCardReticleUiState2 = new BlinkCardReticleUiState("PROCESSING", 1, type, false, true, false, false, statusMessageMode2, cardAnimator, 400L);
        PROCESSING = blinkCardReticleUiState2;
        BlinkCardReticleUiState blinkCardReticleUiState3 = new BlinkCardReticleUiState(MMEConstants.SUCCESS, 2, ReticleView.Type.SUCCESS, false, false, false, false, statusMessageMode2, cardAnimator, 750L);
        SUCCESS = blinkCardReticleUiState3;
        ReticleView.Type type2 = ReticleView.Type.HIDDEN;
        BlinkCardReticleUiState blinkCardReticleUiState4 = new BlinkCardReticleUiState("FLIP_CARD", 3, type2, false, false, false, false, statusMessageMode2, new CardFlipAnimator(), 2300L);
        FLIP_CARD = blinkCardReticleUiState4;
        BlinkCardReticleUiState blinkCardReticleUiState5 = new BlinkCardReticleUiState("AFTER_CARD_FLIP", 4, type, true, false, false, false, statusMessageMode2, cardAnimator, 0L);
        AFTER_CARD_FLIP = blinkCardReticleUiState5;
        BlinkCardReticleUiState blinkCardReticleUiState6 = new BlinkCardReticleUiState("ERROR_DIALOG", 5, type2, false, false, false, false, statusMessageMode2, cardAnimator, 0L);
        ERROR_DIALOG = blinkCardReticleUiState6;
        ReticleView.Type type3 = ReticleView.Type.ERROR;
        BlinkCardReticleUiState blinkCardReticleUiState7 = new BlinkCardReticleUiState("CAMERA_TOO_HIGH", 6, type3, false, false, true, false, statusMessageMode2, cardAnimator, 1000L);
        CAMERA_TOO_HIGH = blinkCardReticleUiState7;
        BlinkCardReticleUiState blinkCardReticleUiState8 = new BlinkCardReticleUiState("CAMERA_TOO_CLOSE", 7, type3, false, false, true, false, statusMessageMode2, cardAnimator, 1000L);
        CAMERA_TOO_CLOSE = blinkCardReticleUiState8;
        BlinkCardReticleUiState blinkCardReticleUiState9 = new BlinkCardReticleUiState("CAMERA_ANGLE_TOO_STEEP", 8, type3, false, false, true, false, statusMessageMode2, cardAnimator, 1000L);
        CAMERA_ANGLE_TOO_STEEP = blinkCardReticleUiState9;
        BlinkCardReticleUiState blinkCardReticleUiState10 = new BlinkCardReticleUiState("DOCUMENT_TOO_CLOSE_TO_EDGE", 9, type3, false, false, true, false, statusMessageMode2, cardAnimator, 1000L);
        DOCUMENT_TOO_CLOSE_TO_EDGE = blinkCardReticleUiState10;
        BlinkCardReticleUiState blinkCardReticleUiState11 = new BlinkCardReticleUiState("DOCUMENT_NOT_FULLY_VISIBLE", 10, type3, false, false, false, true, statusMessageMode2, cardAnimator, 1000L);
        DOCUMENT_NOT_FULLY_VISIBLE = blinkCardReticleUiState11;
        BlinkCardReticleUiState blinkCardReticleUiState12 = new BlinkCardReticleUiState("DOCUMENT_NOT_IN_HAND", 11, type3, false, false, true, false, statusMessageMode2, cardAnimator, 1000L);
        DOCUMENT_NOT_IN_HAND = blinkCardReticleUiState12;
        BlinkCardReticleUiState blinkCardReticleUiState13 = new BlinkCardReticleUiState("SCANNING_WRONG_SIDE", 12, type3, false, false, false, true, statusMessageMode2, cardAnimator, 1000L);
        SCANNING_WRONG_SIDE = blinkCardReticleUiState13;
        IlIllIlIIl = new BlinkCardReticleUiState[]{blinkCardReticleUiState, blinkCardReticleUiState2, blinkCardReticleUiState3, blinkCardReticleUiState4, blinkCardReticleUiState5, blinkCardReticleUiState6, blinkCardReticleUiState7, blinkCardReticleUiState8, blinkCardReticleUiState9, blinkCardReticleUiState10, blinkCardReticleUiState11, blinkCardReticleUiState12, blinkCardReticleUiState13};
    }

    private BlinkCardReticleUiState(String str, int i, ReticleView.Type type, boolean z, boolean z2, boolean z3, boolean z4, StatusMessageMode statusMessageMode, CardAnimator cardAnimator, long j) {
        super(str, i);
        this.reticleType = type;
        this.shouldShowInnerReticle = z;
        this.shouldShowProgress = z2;
        this.isDetectionError = z3;
        this.isProcessingError = z4;
        this.llIIlIlIIl = statusMessageMode;
        this.cardAnimator = cardAnimator;
        this.minDurationMs = j;
    }

    public static BlinkCardReticleUiState valueOf(String str) {
        return (BlinkCardReticleUiState) Enum.valueOf(BlinkCardReticleUiState.class, str);
    }

    public static BlinkCardReticleUiState[] values() {
        return (BlinkCardReticleUiState[]) IlIllIlIIl.clone();
    }
}
