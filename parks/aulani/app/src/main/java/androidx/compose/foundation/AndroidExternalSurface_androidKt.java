package androidx.compose.foundation;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001aZ\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001aR\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"rememberAndroidExternalSurfaceState", "Landroidx/compose/foundation/AndroidExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidExternalSurfaceState;", "AndroidExternalSurface", "", "modifier", "Landroidx/compose/ui/Modifier;", "isOpaque", "", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "zOrder", "Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "isSecure", "onInit", "Lkotlin/Function1;", "Landroidx/compose/foundation/AndroidExternalSurfaceScope;", "Lkotlin/ExtensionFunctionType;", "AndroidExternalSurface-58FFMhA", "(Landroidx/compose/ui/Modifier;ZJIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberAndroidEmbeddedExternalSurfaceState", "Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "AndroidEmbeddedExternalSurface", "transform", "Landroidx/compose/ui/graphics/Matrix;", "AndroidEmbeddedExternalSurface-sv6N_fY", "(Landroidx/compose/ui/Modifier;ZJ[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidExternalSurface_androidKt {
    public static /* synthetic */ SurfaceView $r8$lambda$3Yc3pO0m0gg33CC3sCsnqnWHytk(Function1 r0, AndroidExternalSurfaceState r1, Context r2) {
        return AndroidExternalSurface_58FFMhA$lambda$3$lambda$2(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$8hvZGADd2ZvGB_Y_jw9vWCG7Gjc(SurfaceView r0) {
        return AndroidExternalSurface_58FFMhA$lambda$5$lambda$4(r0);
    }

    public static /* synthetic */ TextureView $r8$lambda$AMDemm66Pp6C0TxiGRBxdMef3FA(Context r0) {
        return AndroidEmbeddedExternalSurface_sv6N_fY$lambda$11$lambda$10(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$Po52e376OGEWgUJLWuiPbYzDX6M(long r0, boolean r2, int r3, boolean r4, SurfaceView r5) {
        return AndroidExternalSurface_58FFMhA$lambda$7$lambda$6(r0, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$U2xZZCf0PnA8u_BZ7AiaVS2mkjk(long r0, AndroidEmbeddedExternalSurfaceState r2, Function1 r3, boolean r4, float[] r5, TextureView r6) {
        return AndroidEmbeddedExternalSurface_sv6N_fY$lambda$17$lambda$16(r0, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$ejA5EPOBe8ZNXBDqqOxcL1dvBp0(TextureView r0) {
        return AndroidEmbeddedExternalSurface_sv6N_fY$lambda$13$lambda$12(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$fCMd4P_Z7FEkwm_Ic9XpPRyGFfg(Modifier r0, boolean r1, long r2, int r4, boolean r5, Function1 r6, int r7, int r8, Composer r9, int r10) {
        return AndroidExternalSurface_58FFMhA$lambda$8(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ Unit $r8$lambda$hkCTTiUhlaFQ_1n4LsBF4sPVTSA(Modifier r0, boolean r1, long r2, float[] r4, Function1 r5, int r6, int r7, Composer r8, int r9) {
        return AndroidEmbeddedExternalSurface_sv6N_fY$lambda$18(r0, r1, r2, r4, r5, r6, r7, r8, r9);
    }

    private static final Unit AndroidEmbeddedExternalSurface_sv6N_fY$lambda$18(Modifier r10, boolean r11, long r12, float[] r14, Function1 r15, int r16, int r17, Composer r18, int r19) {
        m342AndroidEmbeddedExternalSurfacesv6N_fY(r10, r11, r12, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final Unit AndroidExternalSurface_58FFMhA$lambda$8(Modifier r11, boolean r12, long r13, int r15, boolean r16, Function1 r17, int r18, int r19, Composer r20, int r21) {
        m343AndroidExternalSurface58FFMhA(r11, r12, r13, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final AndroidExternalSurfaceState rememberAndroidExternalSurfaceState(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -873615933, "C(rememberAndroidExternalSurfaceState)188@7180L24,189@7216L47:AndroidExternalSurface.android.kt#71ulvw");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-873615933, r4, -1, "androidx.compose.foundation.rememberAndroidExternalSurfaceState (AndroidExternalSurface.android.kt:187)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r3, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r5 = r3.rememberedValue();
        if (r5 != Composer.Companion.getEmpty()) goto L8;
        r5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r3);
        r3.updateRememberedValue(r5);
    L8:
        CoroutineScope r6 = (CoroutineScope) r5;
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, -2026284206, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        Object r0 = r3.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L11;
        r0 = new AndroidExternalSurfaceState(r6);
        r3.updateRememberedValue(r0);
    L11:
        AndroidExternalSurfaceState r1 = (AndroidExternalSurfaceState) r0;
        ComposerKt.sourceInformationMarkerEnd(r3);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r1;
    }

    /* JADX INFO: renamed from: AndroidExternalSurface-58FFMhA, reason: not valid java name */
    public static final void m343AndroidExternalSurface58FFMhA(Modifier r21, boolean r22, long r23, int r25, boolean r26, final Function1<? super AndroidExternalSurfaceScope, Unit> r27, Composer r28, final int r29, final int r30) {
        Composer r14 = r28.startRestartGroup(640888974);
        ComposerKt.sourceInformation(r14, "C(AndroidExternalSurface)N(modifier,isOpaque,surfaceSize:c#ui.unit.IntSize,zOrder:c#foundation.AndroidExternalSurfaceZOrder,isSecure,onInit)275@12030L37,278@12104L150,285@12303L2,286@12324L774,277@12073L1032:AndroidExternalSurface.android.kt#71ulvw");
        int r1 = r30 & 1;
        if (r1 == 0) goto L6;
        int r3 = r29 | 6;
        Modifier r2 = r21;
    L13:
        int r4 = r30 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        boolean r6 = r22;
    L25:
        if ((r29 & 384) != 0) goto L33;
        long r11 = r23;
        if ((r30 & 4) == 0) goto L29;
    L31:
        int r9 = 128;
    L32:
        r3 = r3 | r9;
    L34:
        int r10 = r30 & 8;
        if (r10 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        int r15 = r25;
    L45:
        int r16 = r30 & 16;
        if (r16 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        boolean r13 = r26;
    L57:
        if ((r30 & 32) == 0) goto L60;
        r3 = r3 | 196608;
    L66:
        boolean r0 = false;
        if ((r3 & 74899) == 74898) goto L69;
        boolean r5 = true;
    L71:
        if (r14.shouldExecute(r5, r3 & 1) == false) goto L139;
        r14.startDefaults();
        if ((r29 & 1) != 0) goto L75;
    L81:
        if (r1 == 0) goto L83;
        Modifier r7 = (Modifier) Modifier.Companion;
    L84:
        if (r4 == 0) goto L87;
        r6 = true;
    L87:
        if ((r30 & 4) == 0) goto L89;
        r3 = r3 & (-897);
        r11 = IntSize.Companion.getZero-YbymL2g();
    L89:
        if (r10 == 0) goto L91;
        r15 = AndroidExternalSurfaceZOrder.Companion.m339getBehindB_4ceCc();
    L91:
        if (r16 == 0) goto L93;
        r13 = false;
    L93:
        Modifier r12 = r7;
    L94:
        r14.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventStart(640888974, r3, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:274)");
    L97:
        final AndroidExternalSurfaceState r8 = rememberAndroidExternalSurfaceState(r14, 0);
        ComposerKt.sourceInformationMarkerStart(r14, 1713993732, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        if ((458752 & r3) != 131072) goto L100;
        boolean r17 = true;
    L101:
        boolean r18 = r17 | r14.changedInstance(r8);
        Object r19 = r14.rememberedValue();
        if (r18 == false) goto L104;
    L105:
        r19 = new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda0(r27, r8);
        r14.updateRememberedValue(r19);
    L106:
        Function1 r20 = (Function1) r19;
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerStart(r14, 1713999952, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        Object r24 = r14.rememberedValue();
        if (r24 != Composer.Companion.getEmpty()) goto L109;
        r24 = new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda1();
        r14.updateRememberedValue(r24);
    L109:
        Function1 r31 = (Function1) r24;
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerStart(r14, 1714001396, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        if (((r3 & 896) ^ 384) <= 256) goto L114;
        if (r14.changed(r11) == false) goto L114;
    L115:
        boolean r32 = true;
    L118:
        if ((r3 & 112) != 32) goto L120;
        boolean r33 = true;
    L121:
        boolean r34 = r32 | r33;
        if ((r3 & 7168) != 2048) goto L124;
        boolean r35 = true;
    L125:
        boolean r36 = r34 | r35;
        if ((57344 & r3) != 16384) goto L128;
        r0 = true;
    L128:
        boolean r37 = r0 | r36;
        Object r38 = r14.rememberedValue();
        if (r37 == false) goto L131;
    L134:
        final boolean r210 = r6;
        final long r211 = r11;
        final boolean r212 = r13;
        final int r213 = r15;
        r38 = new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda2(r211, r210, r213, r212);
        long r39 = r211;
        int r40 = r213;
        boolean r110 = r212;
        r14.updateRememberedValue(r38);
    L135:
        ComposerKt.sourceInformationMarkerEnd(r14);
        AndroidView_androidKt.AndroidView(r20, r12, r31, null, (Function1) r38, r14, ((r3 << 3) & 112) | 384, 8);
        if (ComposerKt.isTraceInProgress() == false) goto L138;
        ComposerKt.traceEventEnd();
    L138:
        final long r41 = r39;
        final boolean r42 = r6;
        final Modifier r43 = r12;
        final boolean r44 = r110;
        final int r45 = r40;
    L140:
        ScopeUpdateScope r111 = r14.endRestartGroup();
        if (r111 == null) goto L144;
        r111.updateScope(new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda3(r43, r42, r41, r45, r44, r27, r29, r30));
        return;
    L144:
        return;
    L131:
        if (r38 == Composer.Companion.getEmpty()) goto L134;
        r39 = r11;
        r110 = r13;
        r40 = r15;
        goto L135
    L124:
        r35 = false;
        goto L125
    L120:
        r33 = false;
    L114:
        if ((r3 & 384) == 256) goto L115;
        r32 = false;
        goto L118
    L104:
        if (r19 != Composer.Companion.getEmpty()) goto L106;
    L100:
        r17 = false;
        goto L101
    L83:
        r7 = r2;
        goto L84
    L75:
        if (r14.getDefaultsInvalid() == true) goto L81;
        r14.skipToGroupEnd();
        if ((r30 & 4) == 0) goto L80;
        r3 = r3 & (-897);
    L80:
        r12 = r2;
        goto L94
    L139:
        r14.skipToGroupEnd();
        r43 = r2;
        r42 = r6;
        r41 = r11;
        r44 = r13;
        r45 = r15;
        goto L140
    L69:
        r5 = false;
        goto L71
    L60:
        if ((r29 & 196608) != 0) goto L66;
        if (r14.changedInstance(r27) == false) goto L64;
        int r112 = 131072;
    L65:
        r3 = r3 | r112;
        goto L66
    L64:
        r112 = 65536;
        goto L65
    L49:
        if ((r29 & 24576) != 0) goto L55;
        r13 = r26;
        if (r14.changed(r13) == false) goto L53;
        int r113 = 16384;
    L54:
        r3 = r3 | r113;
        goto L57
    L53:
        r113 = 8192;
        goto L54
    L38:
        if ((r29 & 3072) != 0) goto L44;
        r15 = r25;
        if (r14.changed(r15) == false) goto L42;
        int r114 = 2048;
    L43:
        r3 = r3 | r114;
        goto L45
    L42:
        r114 = 1024;
        goto L43
    L29:
        if (r14.changed(r11) == false) goto L31;
        r9 = 256;
        goto L32
    L33:
        r11 = r23;
        goto L34
    L17:
        if ((r29 & 48) != 0) goto L23;
        r6 = r22;
        if (r14.changed(r6) == false) goto L21;
        int r46 = 32;
    L22:
        r3 = r3 | r46;
        goto L25
    L21:
        r46 = 16;
        goto L22
    L6:
        if ((r29 & 6) != 0) goto L12;
        r2 = r21;
        if (r14.changed(r2) == false) goto L10;
        int r47 = 4;
    L11:
        r3 = r47 | r29;
        goto L13
    L10:
        r47 = 2;
        goto L11
    L12:
        r2 = r21;
        r3 = r29;
        goto L13
    }

    private static final SurfaceView AndroidExternalSurface_58FFMhA$lambda$3$lambda$2(Function1 r1, AndroidExternalSurfaceState r2, Context r3) {
        SurfaceView r0 = new SurfaceView(r3);
        r1.invoke(r2);
        r0.getHolder().addCallback(r2);
        return r0;
    }

    private static final Unit AndroidExternalSurface_58FFMhA$lambda$5$lambda$4(SurfaceView r0) {
        return Unit.INSTANCE;
    }

    private static final Unit AndroidExternalSurface_58FFMhA$lambda$7$lambda$6(long r4, boolean r6, int r7, boolean r8, SurfaceView r9) {
        if (IntSize.equals-impl0(r4, IntSize.Companion.getZero-YbymL2g()) == true) goto L5;
        r9.getHolder().setFixedSize((int) (r4 >> 32), (int) (r4 & 4294967295L));
    L6:
        SurfaceHolder r5 = r9.getHolder();
        if (r6 == false) goto L9;
        int r10 = -1;
    L10:
        r5.setFormat(r10);
        if (AndroidExternalSurfaceZOrder.m335equalsimpl0(r7, AndroidExternalSurfaceZOrder.Companion.m339getBehindB_4ceCc()) == false) goto L14;
        r9.setZOrderOnTop(false);
    L19:
        r9.setSecure(r8);
        return Unit.INSTANCE;
    L14:
        if (AndroidExternalSurfaceZOrder.m335equalsimpl0(r7, AndroidExternalSurfaceZOrder.Companion.m340getMediaOverlayB_4ceCc()) == false) goto L17;
        r9.setZOrderMediaOverlay(true);
        goto L19
    L17:
        if (AndroidExternalSurfaceZOrder.m335equalsimpl0(r7, AndroidExternalSurfaceZOrder.Companion.m341getOnTopB_4ceCc()) == false) goto L19;
        r9.setZOrderOnTop(true);
        goto L19
    L9:
        r10 = -3;
        goto L10
    L5:
        r9.getHolder().setSizeFromLayout();
        goto L6
    }

    private static final AndroidEmbeddedExternalSurfaceState rememberAndroidEmbeddedExternalSurfaceState(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -1057437053, "C(rememberAndroidEmbeddedExternalSurfaceState)371@14901L24,372@14937L55:AndroidExternalSurface.android.kt#71ulvw");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1057437053, r4, -1, "androidx.compose.foundation.rememberAndroidEmbeddedExternalSurfaceState (AndroidExternalSurface.android.kt:370)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r3, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r5 = r3.rememberedValue();
        if (r5 != Composer.Companion.getEmpty()) goto L8;
        r5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r3);
        r3.updateRememberedValue(r5);
    L8:
        CoroutineScope r6 = (CoroutineScope) r5;
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, 1710246426, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        Object r0 = r3.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L11;
        r0 = new AndroidEmbeddedExternalSurfaceState(r6);
        r3.updateRememberedValue(r0);
    L11:
        AndroidEmbeddedExternalSurfaceState r1 = (AndroidEmbeddedExternalSurfaceState) r0;
        ComposerKt.sourceInformationMarkerEnd(r3);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r1;
    }

    /* JADX INFO: renamed from: AndroidEmbeddedExternalSurface-sv6N_fY, reason: not valid java name */
    public static final void m342AndroidEmbeddedExternalSurfacesv6N_fY(Modifier r23, boolean r24, long r25, final float[] r27, final Function1<? super AndroidExternalSurfaceScope, Unit> r28, Composer r29, final int r30, final int r31) {
        Composer r13 = r29.startRestartGroup(217541314);
        ComposerKt.sourceInformation(r13, "C(AndroidEmbeddedExternalSurface)N(modifier,isOpaque,surfaceSize:c#ui.unit.IntSize,transform:c#ui.graphics.Matrix,onInit)433@18602L45,436@18684L19,438@18752L2,439@18773L639,435@18653L766:AndroidExternalSurface.android.kt#71ulvw");
        int r1 = r31 & 1;
        if (r1 == 0) goto L6;
        int r3 = r30 | 6;
        Modifier r2 = r23;
    L13:
        int r4 = r31 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        boolean r6 = r24;
    L25:
        if ((r30 & 384) != 0) goto L33;
        long r10 = r25;
        if ((r31 & 4) == 0) goto L29;
    L31:
        int r8 = 128;
    L32:
        r3 = r3 | r8;
    L34:
        int r9 = r31 & 8;
        if (r9 == 0) goto L38;
        r3 = r3 | 3072;
    L48:
        if ((r31 & 16) == 0) goto L51;
        r3 = r3 | 24576;
    L57:
        Function1<? super AndroidExternalSurfaceScope, Unit> r14 = r28;
    L58:
        boolean r15 = false;
        if ((r3 & 9363) == 9362) goto L61;
        boolean r5 = true;
    L63:
        if (r13.shouldExecute(r5, r3 & 1) == false) goto L124;
        r13.startDefaults();
        if ((r30 & 1) != 0) goto L67;
    L74:
        if (r1 == 0) goto L76;
        Modifier r7 = (Modifier) Modifier.Companion;
    L77:
        if (r4 == 0) goto L80;
        r6 = true;
    L80:
        if ((r31 & 4) == 0) goto L82;
        r3 = r3 & (-897);
        r10 = IntSize.Companion.getZero-YbymL2g();
    L82:
        if (r9 == 0) goto L73;
        final boolean r21 = r6;
        r27 = null;
    L85:
        r13.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L88;
        ComposerKt.traceEventStart(217541314, r3, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:432)");
    L88:
        final AndroidEmbeddedExternalSurfaceState r0 = rememberAndroidEmbeddedExternalSurfaceState(r13, 0);
        ComposerKt.sourceInformationMarkerStart(r13, -1396183883, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        Object r11 = r13.rememberedValue();
        if (r11 != Composer.Companion.getEmpty()) goto L91;
        r11 = new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda4();
        r13.updateRememberedValue(r11);
    L91:
        Function1 r12 = (Function1) r11;
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerStart(r13, -1396181724, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        Object r16 = r13.rememberedValue();
        if (r16 != Composer.Companion.getEmpty()) goto L94;
        r16 = new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda5();
        r13.updateRememberedValue(r16);
    L94:
        Function1 r17 = (Function1) r16;
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerStart(r13, -1396180415, "CC(remember):AndroidExternalSurface.android.kt#9igjgp");
        if (((r3 & 896) ^ 384) <= 256) goto L99;
        if (r13.changed(r10) == false) goto L99;
    L100:
        boolean r18 = true;
    L102:
        boolean r19 = r18 | r13.changedInstance(r0);
        if ((57344 & r3) != 16384) goto L105;
        boolean r20 = true;
    L106:
        boolean r22 = r19 | r20;
        if ((r3 & 112) != 32) goto L109;
        r15 = true;
    L109:
        boolean r26 = r22 | r15;
        if (r27 == null) goto L112;
        Matrix r110 = Matrix.box-impl(r27);
    L113:
        boolean r32 = r26 | r13.changedInstance(r110);
        Object r33 = r13.rememberedValue();
        if (r32 == false) goto L116;
    L119:
        final long r111 = r10;
        final Function1<? super AndroidExternalSurfaceScope, Unit> r210 = r14;
        r33 = new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda6(r111, r0, r210, r21, r27);
        r13.updateRememberedValue(r33);
    L120:
        ComposerKt.sourceInformationMarkerEnd(r13);
        Modifier r34 = r7;
        AndroidView_androidKt.AndroidView(r12, r34, r17, null, (Function1) r33, r13, ((r3 << 3) & 112) | 390, 8);
        if (ComposerKt.isTraceInProgress() == false) goto L123;
        ComposerKt.traceEventEnd();
    L123:
        final Modifier r35 = r34;
        final long r36 = r111;
        final boolean r37 = r21;
        final float[] r38 = r27;
    L125:
        ScopeUpdateScope r39 = r13.endRestartGroup();
        if (r39 == null) goto L129;
        r39.updateScope(new AndroidExternalSurface_androidKt$$ExternalSyntheticLambda7(r35, r37, r36, r38, r28, r30, r31));
        return;
    L129:
        return;
    L116:
        if (r33 == Composer.Companion.getEmpty()) goto L119;
        r111 = r10;
        goto L120
    L112:
        r110 = null;
        goto L113
    L105:
        r20 = false;
    L99:
        if ((r3 & 384) == 256) goto L100;
        r18 = false;
    L73:
        r21 = r6;
        goto L85
    L76:
        r7 = r2;
        goto L77
    L67:
        if (r13.getDefaultsInvalid() == true) goto L74;
        r13.skipToGroupEnd();
        if ((r31 & 4) == 0) goto L72;
        r3 = r3 & (-897);
    L72:
        r7 = r2;
        goto L73
    L124:
        r13.skipToGroupEnd();
        r38 = r27;
        r35 = r2;
        r37 = r6;
        r36 = r10;
        goto L125
    L61:
        r5 = false;
        goto L63
    L51:
        if ((r30 & 24576) != 0) goto L57;
        r14 = r28;
        if (r13.changedInstance(r14) == false) goto L55;
        int r112 = 16384;
    L56:
        r3 = r3 | r112;
        goto L58
    L55:
        r112 = 8192;
        goto L56
    L38:
        if ((r30 & 3072) != 0) goto L48;
        if (r27 == null) goto L41;
        Matrix r113 = Matrix.box-impl(r27);
    L43:
        if (r13.changedInstance(r113) == false) goto L45;
        int r114 = 2048;
    L46:
        r3 = r3 | r114;
        goto L48
    L45:
        r114 = 1024;
        goto L46
    L41:
        r113 = null;
        goto L43
    L29:
        if (r13.changed(r10) == false) goto L31;
        r8 = 256;
        goto L32
    L33:
        r10 = r25;
        goto L34
    L17:
        if ((r30 & 48) != 0) goto L23;
        r6 = r24;
        if (r13.changed(r6) == false) goto L21;
        int r40 = 32;
    L22:
        r3 = r3 | r40;
        goto L25
    L21:
        r40 = 16;
        goto L22
    L6:
        if ((r30 & 6) != 0) goto L12;
        r2 = r23;
        if (r13.changed(r2) == false) goto L10;
        int r41 = 4;
    L11:
        r3 = r41 | r30;
        goto L13
    L10:
        r41 = 2;
        goto L11
    L12:
        r2 = r23;
        r3 = r30;
        goto L13
    }

    private static final TextureView AndroidEmbeddedExternalSurface_sv6N_fY$lambda$11$lambda$10(Context r1) {
        return new TextureView(r1);
    }

    private static final Unit AndroidEmbeddedExternalSurface_sv6N_fY$lambda$13$lambda$12(TextureView r0) {
        return Unit.INSTANCE;
    }

    private static final Unit AndroidEmbeddedExternalSurface_sv6N_fY$lambda$17$lambda$16(long r4, AndroidEmbeddedExternalSurfaceState r6, Function1 r7, boolean r8, float[] r9, TextureView r10) {
        if (IntSize.equals-impl0(r4, IntSize.Companion.getZero-YbymL2g()) == true) goto L7;
        SurfaceTexture r0 = r10.getSurfaceTexture();
        if (r0 == null) goto L7;
        r0.setDefaultBufferSize((int) (r4 >> 32), (int) (4294967295L & r4));
    L7:
        r6.m331setSurfaceSizeozmzZPI(r4);
        if (r10.getSurfaceTextureListener() == r6) goto L10;
        r7.invoke(r6);
        r10.setSurfaceTextureListener(r6);
    L10:
        r10.setOpaque(r8);
        if (r9 == null) goto L13;
        android.graphics.Matrix r5 = r6.getMatrix();
        AndroidMatrixConversions_androidKt.setFrom-EL8BTi8(r5, r9);
    L14:
        r10.setTransform(r5);
        return Unit.INSTANCE;
    L13:
        r5 = null;
        goto L14
    }
}
