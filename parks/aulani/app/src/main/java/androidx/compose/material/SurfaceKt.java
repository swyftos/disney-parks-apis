package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008c\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0092\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00142\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u001e2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001f\u001a5\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#\u001a)\u0010$\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\fH\u0003¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Surface", "", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "color", "Landroidx/compose/ui/graphics/Color;", "contentColor", OutlinedTextFieldKt.BorderId, "Landroidx/compose/foundation/BorderStroke;", "elevation", "Landroidx/compose/ui/unit/Dp;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Surface-F-jzlyU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "onClick", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Surface-LPr_se0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "selected", "Surface-Ny5ogXk", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "checked", "onCheckedChange", "Lkotlin/Function1;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "surface", "backgroundColor", "surface-8ww4TTg", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/BorderStroke;F)Landroidx/compose/ui/Modifier;", "surfaceColorAtElevation", "elevationOverlay", "Landroidx/compose/material/ElevationOverlay;", "absoluteElevation", "surfaceColorAtElevation-cq6XJ1M", "(JLandroidx/compose/material/ElevationOverlay;FLandroidx/compose/runtime/Composer;I)J", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SurfaceKt {
    /* JADX INFO: renamed from: $r8$lambda$0cZJWMguqImo-Paeks8ggCYZ1wE, reason: not valid java name */
    public static /* synthetic */ Unit m2513$r8$lambda$0cZJWMguqImoPaeks8ggCYZ1wE(boolean r0, Function0 r1, Modifier r2, boolean r3, Shape r4, long r5, long r7, BorderStroke r9, float r10, MutableInteractionSource r11, Function2 r12, int r13, int r14, int r15, Composer r16, int r17) {
        return Surface_Ny5ogXk$lambda$2(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public static /* synthetic */ Unit $r8$lambda$1sZRcWZS26J0hnSfP0KxlDUymgo(Modifier r0, Shape r1, long r2, long r4, BorderStroke r6, float r7, Function2 r8, int r9, int r10, Composer r11, int r12) {
        return Surface_F_jzlyU$lambda$0(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$kGuu4WbWU_MBV9ZkKjgB9AfzadU(boolean r0, Function1 r1, Modifier r2, boolean r3, Shape r4, long r5, long r7, BorderStroke r9, float r10, MutableInteractionSource r11, Function2 r12, int r13, int r14, int r15, Composer r16, int r17) {
        return Surface_Ny5ogXk$lambda$3(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public static /* synthetic */ Unit $r8$lambda$te_Rv4_1_9COEdO7WKYYl0r3GLc(Function0 r0, Modifier r1, boolean r2, Shape r3, long r4, long r6, BorderStroke r8, float r9, MutableInteractionSource r10, Function2 r11, int r12, int r13, Composer r14, int r15) {
        return Surface_LPr_se0$lambda$1(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    private static final Unit Surface_F_jzlyU$lambda$0(Modifier r13, Shape r14, long r15, long r17, BorderStroke r19, float r20, Function2 r21, int r22, int r23, Composer r24, int r25) {
        m2514SurfaceFjzlyU(r13, r14, r15, r17, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit Surface_LPr_se0$lambda$1(Function0 r16, Modifier r17, boolean r18, Shape r19, long r20, long r22, BorderStroke r24, float r25, MutableInteractionSource r26, Function2 r27, int r28, int r29, Composer r30, int r31) {
        m2515SurfaceLPr_se0(r16, r17, r18, r19, r20, r22, r24, r25, r26, r27, r30, RecomposeScopeImplKt.updateChangedFlags(r28 | 1), r29);
        return Unit.INSTANCE;
    }

    private static final Unit Surface_Ny5ogXk$lambda$2(boolean r18, Function0 r19, Modifier r20, boolean r21, Shape r22, long r23, long r25, BorderStroke r27, float r28, MutableInteractionSource r29, Function2 r30, int r31, int r32, int r33, Composer r34, int r35) {
        m2516SurfaceNy5ogXk(r18, r19, r20, r21, r22, r23, r25, r27, r28, r29, r30, r34, RecomposeScopeImplKt.updateChangedFlags(r31 | 1), RecomposeScopeImplKt.updateChangedFlags(r32), r33);
        return Unit.INSTANCE;
    }

    private static final Unit Surface_Ny5ogXk$lambda$3(boolean r18, Function1 r19, Modifier r20, boolean r21, Shape r22, long r23, long r25, BorderStroke r27, float r28, MutableInteractionSource r29, Function2 r30, int r31, int r32, int r33, Composer r34, int r35) {
        m2517SurfaceNy5ogXk(r18, r19, r20, r21, r22, r23, r25, r27, r28, r29, r30, r34, RecomposeScopeImplKt.updateChangedFlags(r31 | 1), RecomposeScopeImplKt.updateChangedFlags(r32), r33);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$surface-8ww4TTg, reason: not valid java name */
    public static final /* synthetic */ Modifier m2518access$surface8ww4TTg(Modifier r0, Shape r1, long r2, BorderStroke r4, float r5) {
        return m2520surface8ww4TTg(r0, r1, r2, r4, r5);
    }

    /* JADX INFO: renamed from: access$surfaceColorAtElevation-cq6XJ1M, reason: not valid java name */
    public static final /* synthetic */ long m2519access$surfaceColorAtElevationcq6XJ1M(long r0, ElevationOverlay r2, float r3, Composer r4, int r5) {
        return m2521surfaceColorAtElevationcq6XJ1M(r0, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: Surface-F-jzlyU, reason: not valid java name */
    public static final void m2514SurfaceFjzlyU(Modifier r26, Shape r27, long r28, long r30, BorderStroke r32, float r33, final Function2<? super Composer, ? super Integer, Unit> r34, Composer r35, final int r36, final int r37) {
        Composer r1 = r35.startRestartGroup(174096871);
        ComposerKt.sourceInformation(r1, "C(Surface)N(modifier,shape,color:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,border,elevation:c#ui.unit.Dp,content)102@5257L7,106@5421L878,103@5281L1018:Surface.kt#jmzs0o");
        int r2 = r37 & 1;
        if (r2 == 0) goto L6;
        int r5 = r36 | 6;
        Modifier r4 = r26;
    L13:
        int r6 = r37 & 2;
        if (r6 == 0) goto L17;
        r5 = r5 | 48;
    L23:
        Shape r7 = r27;
    L25:
        if ((r36 & 384) == 0) goto L27;
        long r8 = r28;
    L36:
        if ((r36 & 3072) == 0) goto L38;
        long r11 = r30;
    L46:
        int r13 = r37 & 16;
        if (r13 == 0) goto L50;
        r5 = r5 | 24576;
    L56:
        BorderStroke r14 = r32;
    L57:
        int r15 = r37 & 32;
        if (r15 == 0) goto L61;
        r5 = r5 | 196608;
    L68:
        if ((r37 & 64) == 0) goto L71;
        r5 = r5 | 1572864;
    L78:
        if ((r5 & 599187) == 599186) goto L80;
        boolean r0 = true;
    L82:
        if (r1.shouldExecute(r0, r5 & 1) == false) goto L117;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "96@5039L6,97@5081L22");
        if ((r36 & 1) != 0) goto L86;
    L96:
        if (r2 == 0) goto L98;
        r4 = (Modifier) Modifier.Companion;
    L98:
        if (r6 == 0) goto L101;
        r7 = RectangleShapeKt.getRectangleShape();
    L101:
        if ((r37 & 4) == 0) goto L104;
        r8 = MaterialTheme.INSTANCE.getColors(r1, 6).m2281getSurface0d7_KjU();
        r5 = r5 & (-897);
    L104:
        if ((r37 & 8) == 0) goto L106;
        r11 = ColorsKt.m2295contentColorForek8zF_U(r8, r1, (r5 >> 6) & 14);
        r5 = r5 & (-7169);
    L106:
        if (r13 == 0) goto L108;
        r14 = null;
    L108:
        if (r15 != 0) goto L109;
    L94:
        float r24 = r33;
    L95:
        Shape r19 = r7;
        long r20 = r8;
        BorderStroke r23 = r14;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L113;
        ComposerKt.traceEventStart(174096871, r5, -1, "androidx.compose.material.Surface (Surface.kt:101)");
    L113:
        CompositionLocal r3 = ElevationOverlayKt.getLocalAbsoluteElevation();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r9 = r1.consume(r3);
        ComposerKt.sourceInformationMarkerEnd(r1);
        float r22 = Dp.constructor-impl(((Dp) r9).unbox-impl() + r24);
        Modifier r18 = r4;
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(r11)), ElevationOverlayKt.getLocalAbsoluteElevation().provides(Dp.box-impl(r22))}, ComposableLambdaKt.rememberComposableLambda(-2004281689, true, new SurfaceKt$Surface$1(r18, r19, r20, r22, r23, r24, r34), r1, 54), r1, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L116;
        ComposerKt.traceEventEnd();
    L116:
        r4 = r18;
        final Shape r10 = r19;
        final BorderStroke r12 = r23;
        final float r16 = r24;
    L118:
        final long r17 = r11;
        ScopeUpdateScope r110 = r1.endRestartGroup();
        if (r110 == null) goto L122;
        final Modifier r21 = r4;
        final long r25 = r20;
        r110.updateScope(new SurfaceKt$$ExternalSyntheticLambda0(r21, r10, r25, r17, r12, r16, r34, r36, r37));
        return;
    L122:
        return;
    L109:
        r24 = Dp.constructor-impl(0);
        goto L95
    L86:
        if (r1.getDefaultsInvalid() == true) goto L96;
        r1.skipToGroupEnd();
        if ((r37 & 4) == 0) goto L92;
        r5 = r5 & (-897);
    L92:
        if ((r37 & 8) == 0) goto L94;
        r5 = r5 & (-7169);
        goto L94
    L117:
        r1.skipToGroupEnd();
        r10 = r7;
        r20 = r8;
        r12 = r14;
        r16 = r33;
        goto L118
    L80:
        r0 = false;
        goto L82
    L71:
        if ((r36 & 1572864) != 0) goto L78;
        if (r1.changedInstance(r34) == false) goto L75;
        int r111 = 1048576;
    L76:
        r5 = r5 | r111;
        goto L78
    L75:
        r111 = 524288;
        goto L76
    L61:
        if ((r36 & 196608) != 0) goto L68;
        if (r1.changed(r33) == false) goto L65;
        int r112 = 131072;
    L66:
        r5 = r5 | r112;
        goto L68
    L65:
        r112 = 65536;
        goto L66
    L50:
        if ((r36 & 24576) != 0) goto L56;
        r14 = r32;
        if (r1.changed(r14) == false) goto L54;
        int r113 = 16384;
    L55:
        r5 = r5 | r113;
        goto L57
    L54:
        r113 = 8192;
        goto L55
    L38:
        if ((r37 & 8) != 0) goto L42;
        r11 = r30;
        if (r1.changed(r11) == false) goto L43;
        int r114 = 2048;
    L44:
        r5 = r5 | r114;
    L43:
        r114 = 1024;
        goto L44
    L42:
        r11 = r30;
        goto L43
    L27:
        if ((r37 & 4) != 0) goto L31;
        r8 = r28;
        if (r1.changed(r8) == false) goto L32;
        int r115 = 256;
    L33:
        r5 = r5 | r115;
    L32:
        r115 = 128;
        goto L33
    L31:
        r8 = r28;
        goto L32
    L17:
        if ((r36 & 48) != 0) goto L23;
        r7 = r27;
        if (r1.changed(r7) == false) goto L21;
        int r29 = 32;
    L22:
        r5 = r5 | r29;
        goto L25
    L21:
        r29 = 16;
        goto L22
    L6:
        if ((r36 & 6) != 0) goto L12;
        r4 = r26;
        if (r1.changed(r4) == false) goto L10;
        int r31 = 4;
    L11:
        r5 = r31 | r36;
        goto L13
    L10:
        r31 = 2;
        goto L11
    L12:
        r4 = r26;
        r5 = r36;
        goto L13
    }

    /* JADX INFO: renamed from: Surface-LPr_se0, reason: not valid java name */
    public static final void m2515SurfaceLPr_se0(final Function0<Unit> r27, Modifier r28, boolean r29, Shape r30, long r31, long r33, BorderStroke r35, float r36, MutableInteractionSource r37, final Function2<? super Composer, ? super Integer, Unit> r38, Composer r39, final int r40, final int r41) {
        Composer r1 = r39.startRestartGroup(2141308794);
        ComposerKt.sourceInformation(r1, "C(Surface)N(onClick,modifier,enabled,shape,color:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,border,elevation:c#ui.unit.Dp,interactionSource,content)208@11026L7,212@11190L967,209@11050L1107:Surface.kt#jmzs0o");
        if ((r41 & 1) == 0) goto L6;
        int r4 = r40 | 6;
    L13:
        int r5 = r41 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Modifier r6 = r28;
    L24:
        int r7 = r41 & 4;
        if (r7 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        boolean r8 = r29;
    L35:
        int r9 = r41 & 8;
        if (r9 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        Shape r10 = r30;
    L47:
        if ((r40 & 24576) == 0) goto L49;
        long r11 = r31;
    L58:
        if ((196608 & r40) == 0) goto L60;
        int r15 = r4;
    L68:
        int r16 = r41 & 64;
        if (r16 == 0) goto L72;
        r15 = r15 | 1572864;
    L78:
        int r0 = r41 & 128;
        if (r0 == 0) goto L82;
        r15 = r15 | 12582912;
    L89:
        int r2 = r41 & 256;
        if (r2 == 0) goto L93;
        r15 = r15 | 100663296;
    L101:
        if ((r41 & 512) == 0) goto L104;
        r15 = r15 | 805306368;
    L112:
        if ((r15 & 306783379) == 306783378) goto L114;
        boolean r3 = true;
    L116:
        if (r1.shouldExecute(r3, r15 & 1) == false) goto L160;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "201@10751L6,202@10793L22");
        if ((r40 & 1) != 0) goto L120;
    L129:
        if (r5 == 0) goto L131;
        r6 = (Modifier) Modifier.Companion;
    L131:
        if (r7 == 0) goto L133;
        r8 = true;
    L133:
        if (r9 == 0) goto L136;
        r10 = RectangleShapeKt.getRectangleShape();
    L136:
        if ((r41 & 16) == 0) goto L139;
        r11 = MaterialTheme.INSTANCE.getColors(r1, 6).m2281getSurface0d7_KjU();
        r15 = r15 & (-57345);
    L139:
        if ((r41 & 32) == 0) goto L141;
        long r20 = ColorsKt.m2295contentColorForek8zF_U(r11, r1, (r15 >> 12) & 14);
        r15 = r15 & (-458753);
    L143:
        if (r16 == 0) goto L145;
        BorderStroke r12 = null;
    L146:
        if (r0 == 0) goto L148;
        float r13 = Dp.constructor-impl(0);
    L149:
        if (r2 == 0) goto L151;
        final MutableInteractionSource r23 = null;
    L152:
        final float r22 = r13;
        final Modifier r17 = r6;
        final boolean r24 = r8;
        final Shape r18 = r10;
        final long r19 = r11;
        long r14 = r20;
        int r21 = 2141308794;
        final BorderStroke r25 = r12;
    L153:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L156;
        ComposerKt.traceEventStart(r21, r15, -1, "androidx.compose.material.Surface (Surface.kt:207)");
    L156:
        CompositionLocal r26 = ElevationOverlayKt.getLocalAbsoluteElevation();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r32 = r1.consume(r26);
        ComposerKt.sourceInformationMarkerEnd(r1);
        final float r210 = Dp.constructor-impl(((Dp) r32).unbox-impl() + r22);
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(r14)), ElevationOverlayKt.getLocalAbsoluteElevation().provides(Dp.box-impl(r210))}, ComposableLambdaKt.rememberComposableLambda(-1766606150, true, new SurfaceKt$Surface$3(r17, r18, r19, r210, r25, r22, r23, r24, r27, r38), r1, 54), r1, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L159;
        ComposerKt.traceEventEnd();
    L159:
        final long r34 = r14;
        final Modifier r42 = r17;
        final Shape r43 = r18;
        final long r44 = r19;
        final BorderStroke r45 = r25;
        final float r110 = r22;
        final MutableInteractionSource r111 = r23;
        final boolean r46 = r24;
    L161:
        ScopeUpdateScope r112 = r1.endRestartGroup();
        if (r112 == null) goto L165;
        r112.updateScope(new SurfaceKt$$ExternalSyntheticLambda3(r27, r42, r46, r43, r44, r34, r45, r110, r111, r38, r40, r41));
        return;
    L165:
        return;
    L151:
        r23 = r37;
        goto L152
    L148:
        r13 = r36;
        goto L149
    L145:
        r12 = r35;
        goto L146
    L141:
        r20 = r33;
        goto L143
    L120:
        if (r1.getDefaultsInvalid() == true) goto L129;
        r1.skipToGroupEnd();
        if ((r41 & 16) == 0) goto L126;
        r15 = r15 & (-57345);
    L126:
        if ((r41 & 32) == 0) goto L128;
        r15 = r15 & (-458753);
    L128:
        r25 = r35;
        r22 = r36;
        r23 = r37;
        r17 = r6;
        r24 = r8;
        r18 = r10;
        r19 = r11;
        r21 = 2141308794;
        r14 = r33;
        goto L153
    L160:
        r1.skipToGroupEnd();
        r45 = r35;
        r42 = r6;
        r46 = r8;
        r43 = r10;
        r44 = r11;
        r34 = r33;
        r110 = r36;
        r111 = r37;
        goto L161
    L114:
        r3 = false;
        goto L116
    L104:
        if ((r40 & 805306368) != 0) goto L112;
        if (r1.changedInstance(r38) == false) goto L108;
        int r211 = 536870912;
    L109:
        r15 = r15 | r211;
        goto L112
    L108:
        r211 = 268435456;
        goto L109
    L93:
        if ((r40 & 100663296) != 0) goto L101;
        if (r1.changed(r37) == false) goto L97;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r15 = r15 | r212;
        goto L101
    L97:
        r212 = 33554432;
        goto L98
    L82:
        if ((r40 & 12582912) != 0) goto L89;
        if (r1.changed(r36) == false) goto L86;
        int r113 = 8388608;
    L87:
        r15 = r15 | r113;
        goto L89
    L86:
        r113 = 4194304;
        goto L87
    L72:
        if ((r40 & 1572864) != 0) goto L78;
        if (r1.changed(r35) == false) goto L76;
        int r114 = 1048576;
    L77:
        r15 = r15 | r114;
        goto L78
    L76:
        r114 = 524288;
        goto L77
    L60:
        if ((r41 & 32) != 0) goto L64;
        int r115 = r4;
        if (r1.changed(r33) == false) goto L65;
        int r116 = 131072;
    L66:
        r15 = r115 | r116;
    L65:
        r116 = 65536;
        goto L66
    L64:
        r115 = r4;
        goto L65
    L49:
        if ((r41 & 16) != 0) goto L53;
        r11 = r31;
        if (r1.changed(r11) == false) goto L54;
        int r117 = 16384;
    L55:
        r4 = r4 | r117;
    L54:
        r117 = 8192;
        goto L55
    L53:
        r11 = r31;
        goto L54
    L39:
        if ((r40 & 3072) != 0) goto L45;
        r10 = r30;
        if (r1.changed(r10) == false) goto L43;
        int r118 = 2048;
    L44:
        r4 = r4 | r118;
        goto L47
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r40 & 384) != 0) goto L34;
        r8 = r29;
        if (r1.changed(r8) == false) goto L32;
        int r47 = 256;
    L33:
        r4 = r4 | r47;
        goto L35
    L32:
        r47 = 128;
        goto L33
    L17:
        if ((r40 & 48) != 0) goto L23;
        r6 = r28;
        if (r1.changed(r6) == false) goto L21;
        int r48 = 32;
    L22:
        r4 = r4 | r48;
        goto L24
    L21:
        r48 = 16;
        goto L22
    L6:
        if ((r40 & 6) == 0) goto L8;
        r4 = r40;
        goto L13
    L8:
        if (r1.changedInstance(r27) == false) goto L10;
        int r49 = 4;
    L11:
        r4 = r49 | r40;
        goto L13
    L10:
        r49 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: Surface-Ny5ogXk, reason: not valid java name */
    public static final void m2516SurfaceNy5ogXk(final boolean r29, final Function0<Unit> r30, Modifier r31, boolean r32, Shape r33, long r34, long r36, BorderStroke r38, float r39, MutableInteractionSource r40, final Function2<? super Composer, ? super Integer, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r2 = r42.startRestartGroup(-258978402);
        ComposerKt.sourceInformation(r2, "C(Surface)N(selected,onClick,modifier,enabled,shape,color:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,border,elevation:c#ui.unit.Dp,interactionSource,content)318@16972L7,322@17136L1013,319@16996L1153:Surface.kt#jmzs0o");
        if ((r45 & 1) == 0) goto L6;
        int r6 = r43 | 6;
    L14:
        if ((r45 & 2) == 0) goto L17;
        r6 = r6 | 48;
    L23:
        Function0<Unit> r7 = r30;
    L24:
        int r8 = r45 & 4;
        if (r8 == 0) goto L28;
        r6 = r6 | 384;
    L34:
        Modifier r9 = r31;
    L35:
        int r10 = r45 & 8;
        if (r10 == 0) goto L39;
        r6 = r6 | 3072;
    L45:
        boolean r11 = r32;
    L46:
        int r12 = r45 & 16;
        if (r12 == 0) goto L50;
        r6 = r6 | 24576;
    L56:
        Shape r13 = r33;
    L58:
        if ((196608 & r43) != 0) goto L68;
        if ((r45 & 32) == 0) goto L62;
    L64:
        int r16 = 65536;
    L65:
        r6 = r6 | r16;
        goto L68
    L62:
        if (r2.changed(r34) == false) goto L64;
        r16 = 131072;
    L68:
        if ((r43 & 1572864) != 0) goto L77;
        if ((r45 & 64) == 0) goto L72;
    L74:
        int r5 = 524288;
    L75:
        r6 = r6 | r5;
        goto L77
    L72:
        if (r2.changed(r36) == false) goto L74;
        r5 = 1048576;
    L77:
        int r14 = r45 & 128;
        if (r14 == 0) goto L80;
        r6 = r6 | 12582912;
        BorderStroke r15 = r38;
    L87:
        int r1 = r45 & 256;
        if (r1 == 0) goto L91;
        r6 = r6 | 100663296;
    L98:
        int r3 = r45 & 512;
        if (r3 == 0) goto L102;
        r6 = r6 | 805306368;
    L110:
        if ((r45 & 1024) == 0) goto L113;
        int r0 = r44 | 6;
    L121:
        if ((r6 & 306783379) == 306783378) goto L123;
    L126:
        boolean r4 = true;
    L128:
        if (r2.shouldExecute(r4, r6 & 1) == false) goto L172;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "311@16697L6,312@16739L22");
        if ((r43 & 1) != 0) goto L132;
    L141:
        if (r8 == 0) goto L143;
        Modifier r17 = (Modifier) Modifier.Companion;
    L144:
        if (r10 == 0) goto L146;
        r11 = true;
    L146:
        if (r12 == 0) goto L148;
        Shape r18 = RectangleShapeKt.getRectangleShape();
    L150:
        if ((r45 & 32) == 0) goto L152;
        long r19 = MaterialTheme.INSTANCE.getColors(r2, 6).m2281getSurface0d7_KjU();
        r6 = r6 & (-458753);
    L154:
        if ((r45 & 64) == 0) goto L156;
        long r110 = ColorsKt.m2295contentColorForek8zF_U(r19, r2, (r6 >> 15) & 14);
        r6 = (-3670017) & r6;
    L157:
        if (r14 == 0) goto L159;
        r15 = null;
    L159:
        if (r1 == 0) goto L161;
        float r20 = Dp.constructor-impl(0);
    L162:
        if (r3 == 0) goto L164;
        final float r22 = r20;
        final Shape r111 = r18;
        final long r112 = r19;
        final boolean r25 = r11;
        final BorderStroke r21 = r15;
        int r23 = -258978402;
        final MutableInteractionSource r24 = null;
    L165:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L168;
        ComposerKt.traceEventStart(r23, r6, r0, "androidx.compose.material.Surface (Surface.kt:317)");
    L168:
        CompositionLocal r26 = ElevationOverlayKt.getLocalAbsoluteElevation();
        ComposerKt.sourceInformationMarkerStart(r2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r27 = r2.consume(r26);
        ComposerKt.sourceInformationMarkerEnd(r2);
        final float r28 = Dp.constructor-impl(((Dp) r27).unbox-impl() + r22);
        final Modifier r113 = r17;
        final Function0<Unit> r210 = r7;
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(r110)), ElevationOverlayKt.getLocalAbsoluteElevation().provides(Dp.box-impl(r28))}, ComposableLambdaKt.rememberComposableLambda(1830486238, true, new SurfaceKt$Surface$5(r113, r111, r112, r28, r21, r22, r29, r24, r25, r210, r41), r2, 54), r2, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L171;
        ComposerKt.traceEventEnd();
    L171:
        final long r35 = r110;
        final Modifier r37 = r113;
        final Shape r46 = r111;
        final long r47 = r112;
        final BorderStroke r114 = r21;
        final float r115 = r22;
        final MutableInteractionSource r116 = r24;
        final boolean r48 = r25;
    L173:
        ScopeUpdateScope r49 = r2.endRestartGroup();
        if (r49 == null) goto L177;
        r49.updateScope(new SurfaceKt$$ExternalSyntheticLambda1(r29, r30, r37, r48, r46, r47, r35, r114, r115, r116, r41, r43, r44, r45));
        return;
    L177:
        return;
    L164:
        r24 = r40;
        r22 = r20;
        r111 = r18;
        r112 = r19;
        r25 = r11;
        r21 = r15;
        r23 = -258978402;
        goto L165
    L161:
        r20 = r39;
        goto L162
    L156:
        r110 = r36;
        goto L157
    L152:
        r19 = r34;
        goto L154
    L148:
        r18 = r13;
        goto L150
    L143:
        r17 = r9;
        goto L144
    L132:
        if (r2.getDefaultsInvalid() == true) goto L141;
        r2.skipToGroupEnd();
        if ((r45 & 32) == 0) goto L138;
        r6 = r6 & (-458753);
    L138:
        if ((r45 & 64) == 0) goto L140;
        r6 = r6 & (-3670017);
    L140:
        r112 = r34;
        r22 = r39;
        r24 = r40;
        r17 = r9;
        r25 = r11;
        r111 = r13;
        r21 = r15;
        r23 = -258978402;
        r110 = r36;
        goto L165
    L172:
        r2.skipToGroupEnd();
        r47 = r34;
        r116 = r40;
        r37 = r9;
        r48 = r11;
        r46 = r13;
        r114 = r15;
        r35 = r36;
        r115 = r39;
        goto L173
    L123:
        if ((r0 & 3) != 2) goto L126;
        r4 = false;
        goto L128
    L113:
        if ((r44 & 6) == 0) goto L115;
        r0 = r44;
        goto L121
    L115:
        if (r2.changedInstance(r41) == false) goto L117;
        int r211 = 4;
    L118:
        r0 = r44 | r211;
        goto L121
    L117:
        r211 = 2;
        goto L118
    L102:
        if ((r43 & 805306368) != 0) goto L110;
        if (r2.changed(r40) == false) goto L106;
        int r212 = 536870912;
    L107:
        r6 = r6 | r212;
        goto L110
    L106:
        r212 = 268435456;
        goto L107
    L91:
        if ((r43 & 100663296) != 0) goto L98;
        if (r2.changed(r39) == false) goto L95;
        int r117 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r6 = r6 | r117;
        goto L98
    L95:
        r117 = 33554432;
        goto L96
    L80:
        r15 = r38;
        if ((r43 & 12582912) != 0) goto L87;
        if (r2.changed(r15) == false) goto L85;
        int r118 = 8388608;
    L86:
        r6 = r6 | r118;
        goto L87
    L85:
        r118 = 4194304;
        goto L86
    L50:
        if ((r43 & 24576) != 0) goto L56;
        r13 = r33;
        if (r2.changed(r13) == false) goto L54;
        int r119 = 16384;
    L55:
        r6 = r6 | r119;
        goto L58
    L54:
        r119 = 8192;
        goto L55
    L39:
        if ((r43 & 3072) != 0) goto L45;
        r11 = r32;
        if (r2.changed(r11) == false) goto L43;
        int r120 = 2048;
    L44:
        r6 = r6 | r120;
        goto L46
    L43:
        r120 = 1024;
        goto L44
    L28:
        if ((r43 & 384) != 0) goto L34;
        r9 = r31;
        if (r2.changed(r9) == false) goto L32;
        int r121 = 256;
    L33:
        r6 = r6 | r121;
        goto L35
    L32:
        r121 = 128;
        goto L33
    L17:
        if ((r43 & 48) != 0) goto L23;
        r7 = r30;
        if (r2.changedInstance(r7) == false) goto L21;
        int r50 = 32;
    L22:
        r6 = r6 | r50;
        goto L24
    L21:
        r50 = 16;
        goto L22
    L6:
        if ((r43 & 6) == 0) goto L8;
        r6 = r43;
        goto L14
    L8:
        if (r2.changed(r29) == false) goto L10;
        int r51 = 4;
    L11:
        r6 = r51 | r43;
        goto L14
    L10:
        r51 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: Surface-Ny5ogXk, reason: not valid java name */
    public static final void m2517SurfaceNy5ogXk(final boolean r29, final Function1<? super Boolean, Unit> r30, Modifier r31, boolean r32, Shape r33, long r34, long r36, BorderStroke r38, float r39, MutableInteractionSource r40, final Function2<? super Composer, ? super Integer, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r2 = r42.startRestartGroup(-391302147);
        ComposerKt.sourceInformation(r2, "C(Surface)N(checked,onCheckedChange,modifier,enabled,shape,color:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,border,elevation:c#ui.unit.Dp,interactionSource,content)429@23038L7,433@23202L1023,430@23062L1163:Surface.kt#jmzs0o");
        if ((r45 & 1) == 0) goto L6;
        int r6 = r43 | 6;
    L14:
        if ((r45 & 2) == 0) goto L17;
        r6 = r6 | 48;
    L23:
        Function1<? super Boolean, Unit> r7 = r30;
    L24:
        int r8 = r45 & 4;
        if (r8 == 0) goto L28;
        r6 = r6 | 384;
    L34:
        Modifier r9 = r31;
    L35:
        int r10 = r45 & 8;
        if (r10 == 0) goto L39;
        r6 = r6 | 3072;
    L45:
        boolean r11 = r32;
    L46:
        int r12 = r45 & 16;
        if (r12 == 0) goto L50;
        r6 = r6 | 24576;
    L56:
        Shape r13 = r33;
    L58:
        if ((196608 & r43) != 0) goto L68;
        if ((r45 & 32) == 0) goto L62;
    L64:
        int r16 = 65536;
    L65:
        r6 = r6 | r16;
        goto L68
    L62:
        if (r2.changed(r34) == false) goto L64;
        r16 = 131072;
    L68:
        if ((r43 & 1572864) != 0) goto L77;
        if ((r45 & 64) == 0) goto L72;
    L74:
        int r5 = 524288;
    L75:
        r6 = r6 | r5;
        goto L77
    L72:
        if (r2.changed(r36) == false) goto L74;
        r5 = 1048576;
    L77:
        int r14 = r45 & 128;
        if (r14 == 0) goto L80;
        r6 = r6 | 12582912;
        BorderStroke r15 = r38;
    L87:
        int r1 = r45 & 256;
        if (r1 == 0) goto L91;
        r6 = r6 | 100663296;
    L98:
        int r3 = r45 & 512;
        if (r3 == 0) goto L102;
        r6 = r6 | 805306368;
    L110:
        if ((r45 & 1024) == 0) goto L113;
        int r0 = r44 | 6;
    L121:
        if ((r6 & 306783379) == 306783378) goto L123;
    L126:
        boolean r4 = true;
    L128:
        if (r2.shouldExecute(r4, r6 & 1) == false) goto L172;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "422@22763L6,423@22805L22");
        if ((r43 & 1) != 0) goto L132;
    L141:
        if (r8 == 0) goto L143;
        Modifier r17 = (Modifier) Modifier.Companion;
    L144:
        if (r10 == 0) goto L146;
        r11 = true;
    L146:
        if (r12 == 0) goto L148;
        Shape r18 = RectangleShapeKt.getRectangleShape();
    L150:
        if ((r45 & 32) == 0) goto L152;
        long r19 = MaterialTheme.INSTANCE.getColors(r2, 6).m2281getSurface0d7_KjU();
        r6 = r6 & (-458753);
    L154:
        if ((r45 & 64) == 0) goto L156;
        long r110 = ColorsKt.m2295contentColorForek8zF_U(r19, r2, (r6 >> 15) & 14);
        r6 = (-3670017) & r6;
    L157:
        if (r14 == 0) goto L159;
        r15 = null;
    L159:
        if (r1 == 0) goto L161;
        float r20 = Dp.constructor-impl(0);
    L162:
        if (r3 == 0) goto L164;
        final float r22 = r20;
        final Shape r111 = r18;
        final long r112 = r19;
        final boolean r25 = r11;
        final BorderStroke r21 = r15;
        int r23 = -391302147;
        final MutableInteractionSource r24 = null;
    L165:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L168;
        ComposerKt.traceEventStart(r23, r6, r0, "androidx.compose.material.Surface (Surface.kt:428)");
    L168:
        CompositionLocal r26 = ElevationOverlayKt.getLocalAbsoluteElevation();
        ComposerKt.sourceInformationMarkerStart(r2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r27 = r2.consume(r26);
        ComposerKt.sourceInformationMarkerEnd(r2);
        final float r28 = Dp.constructor-impl(((Dp) r27).unbox-impl() + r22);
        final Modifier r113 = r17;
        final Function1<? super Boolean, Unit> r210 = r7;
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(r110)), ElevationOverlayKt.getLocalAbsoluteElevation().provides(Dp.box-impl(r28))}, ComposableLambdaKt.rememberComposableLambda(1698162493, true, new SurfaceKt$Surface$7(r113, r111, r112, r28, r21, r22, r29, r24, r25, r210, r41), r2, 54), r2, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L171;
        ComposerKt.traceEventEnd();
    L171:
        final long r35 = r110;
        final Modifier r37 = r113;
        final Shape r46 = r111;
        final long r47 = r112;
        final BorderStroke r114 = r21;
        final float r115 = r22;
        final MutableInteractionSource r116 = r24;
        final boolean r48 = r25;
    L173:
        ScopeUpdateScope r49 = r2.endRestartGroup();
        if (r49 == null) goto L177;
        r49.updateScope(new SurfaceKt$$ExternalSyntheticLambda2(r29, r30, r37, r48, r46, r47, r35, r114, r115, r116, r41, r43, r44, r45));
        return;
    L177:
        return;
    L164:
        r24 = r40;
        r22 = r20;
        r111 = r18;
        r112 = r19;
        r25 = r11;
        r21 = r15;
        r23 = -391302147;
        goto L165
    L161:
        r20 = r39;
        goto L162
    L156:
        r110 = r36;
        goto L157
    L152:
        r19 = r34;
        goto L154
    L148:
        r18 = r13;
        goto L150
    L143:
        r17 = r9;
        goto L144
    L132:
        if (r2.getDefaultsInvalid() == true) goto L141;
        r2.skipToGroupEnd();
        if ((r45 & 32) == 0) goto L138;
        r6 = r6 & (-458753);
    L138:
        if ((r45 & 64) == 0) goto L140;
        r6 = r6 & (-3670017);
    L140:
        r112 = r34;
        r22 = r39;
        r24 = r40;
        r17 = r9;
        r25 = r11;
        r111 = r13;
        r21 = r15;
        r23 = -391302147;
        r110 = r36;
        goto L165
    L172:
        r2.skipToGroupEnd();
        r47 = r34;
        r116 = r40;
        r37 = r9;
        r48 = r11;
        r46 = r13;
        r114 = r15;
        r35 = r36;
        r115 = r39;
        goto L173
    L123:
        if ((r0 & 3) != 2) goto L126;
        r4 = false;
        goto L128
    L113:
        if ((r44 & 6) == 0) goto L115;
        r0 = r44;
        goto L121
    L115:
        if (r2.changedInstance(r41) == false) goto L117;
        int r211 = 4;
    L118:
        r0 = r44 | r211;
        goto L121
    L117:
        r211 = 2;
        goto L118
    L102:
        if ((r43 & 805306368) != 0) goto L110;
        if (r2.changed(r40) == false) goto L106;
        int r212 = 536870912;
    L107:
        r6 = r6 | r212;
        goto L110
    L106:
        r212 = 268435456;
        goto L107
    L91:
        if ((r43 & 100663296) != 0) goto L98;
        if (r2.changed(r39) == false) goto L95;
        int r117 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r6 = r6 | r117;
        goto L98
    L95:
        r117 = 33554432;
        goto L96
    L80:
        r15 = r38;
        if ((r43 & 12582912) != 0) goto L87;
        if (r2.changed(r15) == false) goto L85;
        int r118 = 8388608;
    L86:
        r6 = r6 | r118;
        goto L87
    L85:
        r118 = 4194304;
        goto L86
    L50:
        if ((r43 & 24576) != 0) goto L56;
        r13 = r33;
        if (r2.changed(r13) == false) goto L54;
        int r119 = 16384;
    L55:
        r6 = r6 | r119;
        goto L58
    L54:
        r119 = 8192;
        goto L55
    L39:
        if ((r43 & 3072) != 0) goto L45;
        r11 = r32;
        if (r2.changed(r11) == false) goto L43;
        int r120 = 2048;
    L44:
        r6 = r6 | r120;
        goto L46
    L43:
        r120 = 1024;
        goto L44
    L28:
        if ((r43 & 384) != 0) goto L34;
        r9 = r31;
        if (r2.changed(r9) == false) goto L32;
        int r121 = 256;
    L33:
        r6 = r6 | r121;
        goto L35
    L32:
        r121 = 128;
        goto L33
    L17:
        if ((r43 & 48) != 0) goto L23;
        r7 = r30;
        if (r2.changedInstance(r7) == false) goto L21;
        int r50 = 32;
    L22:
        r6 = r6 | r50;
        goto L24
    L21:
        r50 = 16;
        goto L22
    L6:
        if ((r43 & 6) == 0) goto L8;
        r6 = r43;
        goto L14
    L8:
        if (r2.changed(r29) == false) goto L10;
        int r51 = 4;
    L11:
        r6 = r51 | r43;
        goto L14
    L10:
        r51 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: surface-8ww4TTg, reason: not valid java name */
    private static final Modifier m2520surface8ww4TTg(Modifier r10, Shape r11, long r12, BorderStroke r14, float r15) {
        Modifier r13 = ShadowKt.shadow-s4CzXII$default(r10, r15, r11, false, 0, 0, 24, null);
        Modifier r16 = Modifier.Companion;
        if (r14 == null) goto L6;
        r16 = BorderKt.border(r16, r14, r11);
    L6:
        return ClipKt.clip(BackgroundKt.m348backgroundbw27NRU(r13.then(r16), r12, r11), r11);
    }

    /* JADX INFO: renamed from: surfaceColorAtElevation-cq6XJ1M, reason: not valid java name */
    private static final long m2521surfaceColorAtElevationcq6XJ1M(long r7, ElevationOverlay r9, float r10, Composer r11, int r12) {
        ComposerKt.sourceInformationMarkerStart(r11, 1561611256, "C(surfaceColorAtElevation)N(color:c#ui.graphics.Color,elevationOverlay,absoluteElevation:c#ui.unit.Dp)480@24749L6:Surface.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L6;
        ComposerKt.traceEventStart(1561611256, r12, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:479)");
    L6:
        if (Color.equals-impl0(r7, MaterialTheme.INSTANCE.getColors(r11, 6).m2281getSurface0d7_KjU()) == false) goto L9;
        if (r9 == null) goto L9;
        r11.startReplaceGroup(-1124594614);
        ComposerKt.sourceInformation(r11, "481@24820L31");
        Composer r5 = r11;
        long r8 = r9.mo2308apply7g2Lkgo(r7, r10, r5, ((r12 & 14) | ((r12 >> 3) & 112)) | ((r12 << 3) & 896));
        r5.endReplaceGroup();
    L11:
        if (ComposerKt.isTraceInProgress() == false) goto L13;
        ComposerKt.traceEventEnd();
    L13:
        ComposerKt.sourceInformationMarkerEnd(r5);
        return r8;
    L9:
        r5 = r11;
        r5.startReplaceGroup(-1124526507);
        r5.endReplaceGroup();
        r8 = r7;
        goto L11
    }
}
