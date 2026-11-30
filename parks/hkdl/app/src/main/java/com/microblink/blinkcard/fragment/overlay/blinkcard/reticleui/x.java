package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import com.coroutines.MMEConstants;
import com.microblink.blinkcard.fragment.overlay.reticle.ReticleView;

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
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class x {
    public static final x AFTER_CARD_FLIP;
    public static final x CAMERA_TOO_CLOSE;
    public static final x CAMERA_TOO_HIGH;
    public static final x DOCUMENT_NOT_FULLY_VISIBLE;
    public static final x DOCUMENT_NOT_IN_HAND;
    public static final x DOCUMENT_TOO_CLOSE_TO_EDGE;
    public static final x ERROR_DIALOG;
    public static final x FLIP_CARD;
    private static final /* synthetic */ x[] IlIllIlIIl;
    public static final x PROCESSING;
    public static final x SCANNING_WRONG_SIDE;
    public static final x SENSING;
    public static final x SUCCESS;
    public final y cardAnimator;
    public final boolean isDetectionError;
    public final boolean isProcessingError;
    final bg0.k llIIlIlIIl;
    public final long minDurationMs;
    public final ReticleView.b reticleType;
    public final boolean shouldShowInnerReticle;
    public final boolean shouldShowProgress;

    static {
        ReticleView.b bVar = ReticleView.b.DEFAULT;
        bg0.k kVar = bg0.k.DELAYED;
        y yVar = y.a;
        x xVar = new x("SENSING", 0, bVar, true, false, false, false, kVar, yVar, 0L);
        SENSING = xVar;
        bg0.k kVar2 = bg0.k.IMMEDIATE;
        x xVar2 = new x("PROCESSING", 1, bVar, false, true, false, false, kVar2, yVar, 400L);
        PROCESSING = xVar2;
        x xVar3 = new x(MMEConstants.SUCCESS, 2, ReticleView.b.SUCCESS, false, false, false, false, kVar2, yVar, 750L);
        SUCCESS = xVar3;
        ReticleView.b bVar2 = ReticleView.b.HIDDEN;
        x xVar4 = new x("FLIP_CARD", 3, bVar2, false, false, false, false, kVar2, new z(), 2300L);
        FLIP_CARD = xVar4;
        x xVar5 = new x("AFTER_CARD_FLIP", 4, bVar, true, false, false, false, kVar2, yVar, 0L);
        AFTER_CARD_FLIP = xVar5;
        x xVar6 = new x("ERROR_DIALOG", 5, bVar2, false, false, false, false, kVar2, yVar, 0L);
        ERROR_DIALOG = xVar6;
        ReticleView.b bVar3 = ReticleView.b.ERROR;
        x xVar7 = new x("CAMERA_TOO_HIGH", 6, bVar3, false, false, true, false, kVar2, yVar, 1000L);
        CAMERA_TOO_HIGH = xVar7;
        x xVar8 = new x("CAMERA_TOO_CLOSE", 7, bVar3, false, false, true, false, kVar2, yVar, 1000L);
        CAMERA_TOO_CLOSE = xVar8;
        x xVar9 = new x("DOCUMENT_TOO_CLOSE_TO_EDGE", 8, bVar3, false, false, true, false, kVar2, yVar, 1000L);
        DOCUMENT_TOO_CLOSE_TO_EDGE = xVar9;
        x xVar10 = new x("DOCUMENT_NOT_FULLY_VISIBLE", 9, bVar3, false, false, false, true, kVar2, yVar, 1000L);
        DOCUMENT_NOT_FULLY_VISIBLE = xVar10;
        x xVar11 = new x("DOCUMENT_NOT_IN_HAND", 10, bVar3, false, false, true, false, kVar2, yVar, 1000L);
        DOCUMENT_NOT_IN_HAND = xVar11;
        x xVar12 = new x("SCANNING_WRONG_SIDE", 11, bVar3, false, false, false, true, kVar2, yVar, 1000L);
        SCANNING_WRONG_SIDE = xVar12;
        IlIllIlIIl = new x[]{xVar, xVar2, xVar3, xVar4, xVar5, xVar6, xVar7, xVar8, xVar9, xVar10, xVar11, xVar12};
    }

    private x(String str, int i, ReticleView.b bVar, boolean z, boolean z2, boolean z3, boolean z4, bg0.k kVar, y yVar, long j) {
        super(str, i);
        this.reticleType = bVar;
        this.shouldShowInnerReticle = z;
        this.shouldShowProgress = z2;
        this.isDetectionError = z3;
        this.isProcessingError = z4;
        this.llIIlIlIIl = kVar;
        this.cardAnimator = yVar;
        this.minDurationMs = j;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) IlIllIlIIl.clone();
    }
}
