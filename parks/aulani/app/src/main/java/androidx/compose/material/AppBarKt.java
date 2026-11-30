package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0089\u0001\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00042\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00042\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ag\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a_\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001as\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b!\u0010\"\u001ak\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b#\u0010$\u001a\u0011\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0082\b\u001a\u0019\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020&H\u0080\b\u001a,\u0010+\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0,2\u0006\u0010-\u001a\u00020&2\u0006\u0010*\u001a\u00020&2\u0006\u0010.\u001a\u00020&H\u0000\u001ag\u0010/\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00100\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0004¢\u0006\u0002\b\rH\u0003¢\u0006\u0004\b1\u00102\"\u0010\u00103\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u00104\"\u0010\u00105\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u00104\"\u000e\u00106\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u00108\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u00104\"\u0010\u00109\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u00104\"\u000e\u0010:\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"TopAppBar", "", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "modifier", "Landroidx/compose/ui/Modifier;", "navigationIcon", "actions", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "elevation", "Landroidx/compose/ui/unit/Dp;", "TopAppBar-Rx1qByU", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/Composer;II)V", "TopAppBar-xWeB9-s", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/Composer;II)V", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "TopAppBar-afqeVBk", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "TopAppBar-HsRjFd4", "(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomAppBar", "cutoutShape", "Landroidx/compose/ui/graphics/Shape;", "BottomAppBar-DanWW-k", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/graphics/Shape;FLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomAppBar-Y1yfwus", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/ui/graphics/Shape;FLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "square", "", "x", "calculateCutoutCircleYIntercept", "cutoutRadius", "verticalOffset", "calculateRoundedEdgeIntercept", "Lkotlin/Pair;", "controlPointX", "radius", "AppBar", "shape", "AppBar-HkEspTQ", "(JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "AppBarHeight", "F", "AppBarHorizontalPadding", "TitleInsetWithoutIcon", "TitleIconModifier", "BottomAppBarCutoutOffset", "BottomAppBarRoundedEdgeRadius", "ZeroInsets", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AppBarKt {
    private static final float AppBarHeight = 0.0f;
    private static final float AppBarHorizontalPadding = 0.0f;
    private static final float BottomAppBarCutoutOffset = 0.0f;
    private static final float BottomAppBarRoundedEdgeRadius = 0.0f;
    private static final Modifier TitleIconModifier = null;
    private static final Modifier TitleInsetWithoutIcon = null;
    private static final WindowInsets ZeroInsets = null;

    public static /* synthetic */ Unit $r8$lambda$2M6k_htRrSMAL2YyKyjhBhnzCA8(Modifier r0, long r1, long r3, Shape r5, float r6, PaddingValues r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        return BottomAppBar_Y1yfwus$lambda$5(r0, r1, r3, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    /* JADX INFO: renamed from: $r8$lambda$2vtEQTpltaWSpmuxE-tJY147W_Q, reason: not valid java name */
    public static /* synthetic */ Unit m2176$r8$lambda$2vtEQTpltaWSpmuxEtJY147W_Q(long r0, long r2, float r4, PaddingValues r5, Shape r6, WindowInsets r7, Modifier r8, Function3 r9, int r10, int r11, Composer r12, int r13) {
        return AppBar_HkEspTQ$lambda$6(r0, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$FIW_rDmUy76td1RbXEaJS1rJofA(WindowInsets r0, Modifier r1, long r2, long r4, Shape r6, float r7, PaddingValues r8, Function3 r9, int r10, int r11, Composer r12, int r13) {
        return BottomAppBar_DanWW_k$lambda$4(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$YnGvt0_ZGiMD1csBns95KClRTjE(Function2 r0, WindowInsets r1, Modifier r2, Function2 r3, Function3 r4, long r5, long r7, float r9, int r10, int r11, Composer r12, int r13) {
        return TopAppBar_Rx1qByU$lambda$0(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$ckBdFn6xQEmG9ej61ahXrtL8hkg(WindowInsets r0, Modifier r1, long r2, long r4, float r6, PaddingValues r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        return TopAppBar_afqeVBk$lambda$2(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$n5dZ75O4YoMdXn99mvtubZ62jJk(Function2 r0, Modifier r1, Function2 r2, Function3 r3, long r4, long r6, float r8, int r9, int r10, Composer r11, int r12) {
        return TopAppBar_xWeB9_s$lambda$1(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$p8gVJBFNZAujRLbSaQmBXFWkYmU(Modifier r0, long r1, long r3, float r5, PaddingValues r6, Function3 r7, int r8, int r9, Composer r10, int r11) {
        return TopAppBar_HsRjFd4$lambda$3(r0, r1, r3, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final Unit AppBar_HkEspTQ$lambda$6(long r14, long r16, float r18, PaddingValues r19, Shape r20, WindowInsets r21, Modifier r22, Function3 r23, int r24, int r25, Composer r26, int r27) {
        m2177AppBarHkEspTQ(r14, r16, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit BottomAppBar_DanWW_k$lambda$4(WindowInsets r14, Modifier r15, long r16, long r18, Shape r20, float r21, PaddingValues r22, Function3 r23, int r24, int r25, Composer r26, int r27) {
        m2178BottomAppBarDanWWk(r14, r15, r16, r18, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit BottomAppBar_Y1yfwus$lambda$5(Modifier r13, long r14, long r16, Shape r18, float r19, PaddingValues r20, Function3 r21, int r22, int r23, Composer r24, int r25) {
        m2179BottomAppBarY1yfwus(r13, r14, r16, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit TopAppBar_HsRjFd4$lambda$3(Modifier r12, long r13, long r15, float r17, PaddingValues r18, Function3 r19, int r20, int r21, Composer r22, int r23) {
        m2180TopAppBarHsRjFd4(r12, r13, r15, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit TopAppBar_Rx1qByU$lambda$0(Function2 r14, WindowInsets r15, Modifier r16, Function2 r17, Function3 r18, long r19, long r21, float r23, int r24, int r25, Composer r26, int r27) {
        m2181TopAppBarRx1qByU(r14, r15, r16, r17, r18, r19, r21, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit TopAppBar_afqeVBk$lambda$2(WindowInsets r13, Modifier r14, long r15, long r17, float r19, PaddingValues r20, Function3 r21, int r22, int r23, Composer r24, int r25) {
        m2182TopAppBarafqeVBk(r13, r14, r15, r17, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit TopAppBar_xWeB9_s$lambda$1(Function2 r13, Modifier r14, Function2 r15, Function3 r16, long r17, long r19, float r21, int r22, int r23, Composer r24, int r25) {
        m2183TopAppBarxWeB9s(r13, r14, r15, r16, r17, r19, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getAppBarHeight$p() {
        return AppBarHeight;
    }

    public static final /* synthetic */ float access$getAppBarHorizontalPadding$p() {
        return AppBarHorizontalPadding;
    }

    public static final /* synthetic */ float access$getBottomAppBarCutoutOffset$p() {
        return BottomAppBarCutoutOffset;
    }

    public static final /* synthetic */ float access$getBottomAppBarRoundedEdgeRadius$p() {
        return BottomAppBarRoundedEdgeRadius;
    }

    public static final /* synthetic */ Modifier access$getTitleIconModifier$p() {
        return TitleIconModifier;
    }

    public static final /* synthetic */ Modifier access$getTitleInsetWithoutIcon$p() {
        return TitleInsetWithoutIcon;
    }

    private static final float square(float r0) {
        return r0 * r0;
    }

    /* JADX INFO: renamed from: TopAppBar-Rx1qByU, reason: not valid java name */
    public static final void m2181TopAppBarRx1qByU(final Function2<? super Composer, ? super Integer, Unit> r28, final WindowInsets r29, Modifier r30, Function2<? super Composer, ? super Integer, Unit> r31, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r32, long r33, long r35, float r37, Composer r38, final int r39, final int r40) {
        Composer r2 = r38.startRestartGroup(138090236);
        ComposerKt.sourceInformation(r2, "C(TopAppBar)N(title,windowInsets,modifier,navigationIcon,actions,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp)101@4667L1063,93@4484L1246:AppBar.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L6;
        int r3 = r39 | 6;
    L14:
        if ((r40 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        WindowInsets r4 = r29;
    L24:
        int r5 = r40 & 4;
        if (r5 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        Modifier r6 = r30;
    L35:
        int r7 = r40 & 8;
        if (r7 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        final Function2<? super Composer, ? super Integer, Unit> r8 = r31;
    L46:
        int r9 = r40 & 16;
        if (r9 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r10 = r32;
    L58:
        if ((196608 & r39) == 0) goto L60;
        long r13 = r33;
    L69:
        if ((1572864 & r39) != 0) goto L78;
        if ((r40 & 64) == 0) goto L73;
    L75:
        int r16 = 524288;
    L76:
        r3 = r3 | r16;
        goto L78
    L73:
        if (r2.changed(r35) == false) goto L75;
        r16 = 1048576;
    L78:
        int r15 = r40 & 128;
        if (r15 == 0) goto L82;
        r3 = r3 | 12582912;
    L88:
        int r17 = r3;
        if ((4793491 & r3) == 4793490) goto L91;
        boolean r0 = true;
    L93:
        if (r2.shouldExecute(r0, r17 & 1) == false) goto L129;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "89@4338L6,90@4387L32");
        if ((r39 & 1) != 0) goto L97;
    L106:
        if (r5 == 0) goto L108;
        r6 = (Modifier) Modifier.Companion;
    L108:
        if (r7 == 0) goto L110;
        r8 = null;
    L110:
        if (r9 == 0) goto L113;
        r10 = ComposableSingletons$AppBarKt.INSTANCE.getLambda$269254275$material();
    L113:
        if ((r40 & 32) == 0) goto L116;
        r13 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r2, 6));
        r17 = r17 & (-458753);
    L116:
        if ((r40 & 64) == 0) goto L118;
        long r18 = ColorsKt.m2295contentColorForek8zF_U(r13, r2, (r17 >> 15) & 14);
        r17 = r17 & (-3670017);
    L119:
        if (r15 == 0) goto L121;
        long r26 = r18;
        float r19 = AppBarDefaults.INSTANCE.m2175getTopAppBarElevationD9Ej5fM();
        int r1 = r17;
        long r110 = r26;
        Modifier r21 = r6;
    L122:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L125;
        ComposerKt.traceEventStart(138090236, r1, -1, "androidx.compose.material.TopAppBar (AppBar.kt:92)");
    L125:
        int r11 = r1 >> 15;
        int r12 = r1 << 12;
        Composer r23 = r2;
        WindowInsets r20 = r4;
        m2177AppBarHkEspTQ(r13, r110, r19, AppBarDefaults.INSTANCE.getContentPadding(), RectangleShapeKt.getRectangleShape(), r20, r21, ComposableLambdaKt.rememberComposableLambda(-2019867954, true, new AppBarKt$TopAppBar$1(r8, r28, r10), r2, 54), r23, (((r11 & 896) | (((r11 & 14) | 12610560) | (r11 & 112))) | (458752 & r12)) | (r12 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L128;
        ComposerKt.traceEventEnd();
    L128:
        final Function2<? super Composer, ? super Integer, Unit> r14 = r8;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r22 = r10;
        final long r24 = r110;
        final float r111 = r19;
        final Modifier r25 = r21;
    L130:
        final long r27 = r13;
        ScopeUpdateScope r112 = r23.endRestartGroup();
        if (r112 == null) goto L134;
        r112.updateScope(new AppBarKt$$ExternalSyntheticLambda6(r28, r29, r25, r14, r22, r27, r24, r111, r39, r40));
        return;
    L134:
        return;
    L121:
        r21 = r6;
        r1 = r17;
        r110 = r18;
        r19 = r37;
        goto L122
    L118:
        r18 = r35;
        goto L119
    L97:
        if (r2.getDefaultsInvalid() == true) goto L106;
        r2.skipToGroupEnd();
        if ((r40 & 32) == 0) goto L103;
        r17 = r17 & (-458753);
    L103:
        if ((r40 & 64) == 0) goto L105;
        r17 = r17 & (-3670017);
    L105:
        r19 = r37;
        r21 = r6;
        r1 = r17;
        r110 = r35;
        goto L122
    L129:
        r23 = r2;
        r23.skipToGroupEnd();
        r25 = r6;
        r14 = r8;
        r22 = r10;
        r24 = r35;
        r111 = r37;
        goto L130
    L91:
        r0 = false;
        goto L93
    L82:
        if ((r39 & 12582912) != 0) goto L88;
        if (r2.changed(r37) == false) goto L86;
        int r34 = 8388608;
    L87:
        r3 = r3 | r34;
        goto L88
    L86:
        r34 = 4194304;
        goto L87
    L60:
        if ((r40 & 32) != 0) goto L64;
        r13 = r33;
        if (r2.changed(r13) == false) goto L65;
        int r113 = 131072;
    L66:
        r3 = r3 | r113;
    L65:
        r113 = 65536;
        goto L66
    L64:
        r13 = r33;
        goto L65
    L50:
        if ((r39 & 24576) != 0) goto L56;
        r10 = r32;
        if (r2.changedInstance(r10) == false) goto L54;
        int r114 = 16384;
    L55:
        r3 = r3 | r114;
        goto L58
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r39 & 3072) != 0) goto L45;
        r8 = r31;
        if (r2.changedInstance(r8) == false) goto L43;
        int r36 = 2048;
    L44:
        r3 = r3 | r36;
        goto L46
    L43:
        r36 = 1024;
        goto L44
    L28:
        if ((r39 & 384) != 0) goto L34;
        r6 = r30;
        if (r2.changed(r6) == false) goto L32;
        int r41 = 256;
    L33:
        r3 = r3 | r41;
        goto L35
    L32:
        r41 = 128;
        goto L33
    L17:
        if ((r39 & 48) != 0) goto L23;
        r4 = r29;
        if (r2.changed(r4) == false) goto L21;
        int r42 = 32;
    L22:
        r3 = r3 | r42;
        goto L24
    L21:
        r42 = 16;
        goto L22
    L6:
        if ((r39 & 6) == 0) goto L8;
        r3 = r39;
        goto L14
    L8:
        if (r2.changedInstance(r28) == false) goto L10;
        int r43 = 4;
    L11:
        r3 = r43 | r39;
        goto L14
    L10:
        r43 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: TopAppBar-xWeB9-s, reason: not valid java name */
    public static final void m2183TopAppBarxWeB9s(final Function2<? super Composer, ? super Integer, Unit> r24, Modifier r25, Function2<? super Composer, ? super Integer, Unit> r26, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r27, long r28, long r30, float r32, Composer r33, final int r34, final int r35) {
        Composer r1 = r33.startRestartGroup(-350082398);
        ComposerKt.sourceInformation(r1, "C(TopAppBar)N(title,modifier,navigationIcon,actions,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp)169@7728L176:AppBar.kt#jmzs0o");
        if ((r35 & 1) == 0) goto L5;
        int r2 = r34 | 6;
        Function2<? super Composer, ? super Integer, Unit> r11 = r24;
    L13:
        int r3 = r35 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r25;
    L24:
        int r5 = r35 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        Function2<? super Composer, ? super Integer, Unit> r6 = r26;
    L35:
        int r7 = r35 & 8;
        if (r7 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r8 = r27;
    L47:
        if ((r34 & 24576) != 0) goto L55;
        long r12 = r28;
        if ((r35 & 16) == 0) goto L51;
    L53:
        int r9 = 8192;
    L54:
        r2 = r2 | r9;
    L57:
        if ((196608 & r34) != 0) goto L65;
        long r14 = r30;
        if ((r35 & 32) == 0) goto L61;
    L63:
        int r10 = 65536;
    L64:
        r2 = r2 | r10;
    L66:
        int r13 = r35 & 64;
        if (r13 == 0) goto L70;
        r2 = r2 | 1572864;
    L76:
        int r36 = r2;
        if ((r2 & 599187) == 599186) goto L79;
        boolean r0 = true;
    L81:
        if (r1.shouldExecute(r0, r36 & 1) == false) goto L118;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "165@7582L6,166@7631L32");
        if ((r34 & 1) != 0) goto L85;
    L96:
        if (r3 == 0) goto L98;
        r4 = (Modifier) Modifier.Companion;
    L98:
        if (r5 == 0) goto L100;
        r6 = null;
    L100:
        if (r7 == 0) goto L103;
        r8 = ComposableSingletons$AppBarKt.INSTANCE.getLambda$1260131259$material();
    L103:
        if ((r35 & 16) == 0) goto L105;
        r12 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r1, 6));
        int r15 = r36 & (-57345);
    L107:
        if ((r35 & 32) == 0) goto L109;
        r14 = ColorsKt.m2295contentColorForek8zF_U(r12, r1, (r15 >> 12) & 14);
        r15 = r15 & (-458753);
    L109:
        if (r13 != 0) goto L110;
    L94:
        float r20 = r32;
    L95:
        long r16 = r12;
        long r18 = r14;
        Modifier r17 = r4;
        Function2<? super Composer, ? super Integer, Unit> r19 = r6;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r110 = r8;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L114;
        ComposerKt.traceEventStart(-350082398, r15, -1, "androidx.compose.material.TopAppBar (AppBar.kt:168)");
    L114:
        int r21 = (r15 & 14) | 48;
        int r22 = r15 << 3;
        Composer r23 = r1;
        m2181TopAppBarRx1qByU(r11, ZeroInsets, r17, r19, r110, r16, r18, r20, r23, (((((r21 | (r22 & 896)) | (r22 & 7168)) | (57344 & r22)) | (458752 & r22)) | (3670016 & r22)) | (r22 & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventEnd();
    L117:
        final Modifier r29 = r17;
        final Function2<? super Composer, ? super Integer, Unit> r31 = r19;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r37 = r110;
        final long r38 = r16;
        final long r39 = r18;
        final float r40 = r20;
    L119:
        ScopeUpdateScope r111 = r23.endRestartGroup();
        if (r111 == null) goto L123;
        r111.updateScope(new AppBarKt$$ExternalSyntheticLambda0(r24, r29, r31, r37, r38, r39, r40, r34, r35));
        return;
    L123:
        return;
    L110:
        r20 = AppBarDefaults.INSTANCE.m2175getTopAppBarElevationD9Ej5fM();
        goto L95
    L105:
        r15 = r36;
        goto L107
    L85:
        if (r1.getDefaultsInvalid() == true) goto L96;
        r1.skipToGroupEnd();
        if ((r35 & 16) == 0) goto L90;
        r15 = r36 & (-57345);
    L92:
        if ((r35 & 32) == 0) goto L94;
        r15 = r15 & (-458753);
        goto L94
    L90:
        r15 = r36;
        goto L92
    L118:
        r23 = r1;
        r23.skipToGroupEnd();
        r40 = r32;
        r29 = r4;
        r31 = r6;
        r37 = r8;
        r38 = r12;
        r39 = r14;
        goto L119
    L79:
        r0 = false;
        goto L81
    L70:
        if ((r34 & 1572864) != 0) goto L76;
        if (r1.changed(r32) == false) goto L74;
        int r112 = 1048576;
    L75:
        r2 = r2 | r112;
        goto L76
    L74:
        r112 = 524288;
        goto L75
    L61:
        if (r1.changed(r14) == false) goto L63;
        r10 = 131072;
        goto L64
    L65:
        r14 = r30;
        goto L66
    L51:
        if (r1.changed(r12) == false) goto L53;
        r9 = 16384;
        goto L54
    L55:
        r12 = r28;
        goto L57
    L39:
        if ((r34 & 3072) != 0) goto L45;
        r8 = r27;
        if (r1.changedInstance(r8) == false) goto L43;
        int r41 = 2048;
    L44:
        r2 = r2 | r41;
        goto L47
    L43:
        r41 = 1024;
        goto L44
    L28:
        if ((r34 & 384) != 0) goto L34;
        r6 = r26;
        if (r1.changedInstance(r6) == false) goto L32;
        int r42 = 256;
    L33:
        r2 = r2 | r42;
        goto L35
    L32:
        r42 = 128;
        goto L33
    L17:
        if ((r34 & 48) != 0) goto L23;
        r4 = r25;
        if (r1.changed(r4) == false) goto L21;
        int r43 = 32;
    L22:
        r2 = r2 | r43;
        goto L24
    L21:
        r43 = 16;
        goto L22
    L5:
        r11 = r24;
        if ((r34 & 6) == 0) goto L8;
        r2 = r34;
        goto L13
    L8:
        if (r1.changedInstance(r11) == false) goto L10;
        int r44 = 4;
    L11:
        r2 = r44 | r34;
        goto L13
    L10:
        r44 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: TopAppBar-afqeVBk, reason: not valid java name */
    public static final void m2182TopAppBarafqeVBk(final WindowInsets r24, Modifier r25, long r26, long r28, float r30, PaddingValues r31, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r32, Composer r33, final int r34, final int r35) {
        Composer r1 = r33.startRestartGroup(684777089);
        ComposerKt.sourceInformation(r1, "C(TopAppBar)N(windowInsets,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,contentPadding,content)222@10051L205:AppBar.kt#jmzs0o");
        if ((r35 & 1) == 0) goto L6;
        int r3 = r34 | 6;
    L13:
        int r4 = r35 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r25;
    L25:
        if ((r34 & 384) == 0) goto L27;
        long r6 = r26;
    L36:
        if ((r34 & 3072) == 0) goto L38;
        long r8 = r28;
    L46:
        int r11 = r35 & 16;
        if (r11 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        float r12 = r30;
    L57:
        int r13 = r35 & 32;
        if (r13 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        PaddingValues r14 = r31;
    L69:
        if ((r35 & 64) == 0) goto L72;
        r3 = r3 | 1572864;
    L80:
        if ((r3 & 599187) == 599186) goto L82;
        boolean r0 = true;
    L84:
        if (r1.shouldExecute(r0, r3 & 1) == false) goto L116;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "216@9792L6,217@9841L32");
        if ((r34 & 1) != 0) goto L88;
    L97:
        if (r4 == 0) goto L100;
        r5 = (Modifier) Modifier.Companion;
    L100:
        if ((r35 & 4) == 0) goto L103;
        r6 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r1, 6));
        r3 = r3 & (-897);
    L103:
        if ((r35 & 8) == 0) goto L105;
        r8 = ColorsKt.m2295contentColorForek8zF_U(r6, r1, (r3 >> 6) & 14);
        r3 = r3 & (-7169);
    L105:
        if (r11 == 0) goto L107;
        r12 = AppBarDefaults.INSTANCE.m2175getTopAppBarElevationD9Ej5fM();
    L107:
        if (r13 != 0) goto L108;
    L96:
        Modifier r19 = r5;
        float r15 = r12;
        PaddingValues r16 = r14;
        long r17 = r6;
        long r18 = r8;
    L109:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L112;
        ComposerKt.traceEventStart(684777089, r3, -1, "androidx.compose.material.TopAppBar (AppBar.kt:221)");
    L112:
        int r2 = r3 >> 6;
        int r7 = (((r2 & 14) | 24576) | (r2 & 112)) | (r2 & 896);
        int r9 = (r2 & 7168) | r7;
        int r10 = r3 << 15;
        Composer r21 = r1;
        m2177AppBarHkEspTQ(r17, r18, r15, r16, RectangleShapeKt.getRectangleShape(), r24, r19, r32, r21, ((r9 | (458752 & r10)) | (r10 & 3670016)) | ((r3 << 3) & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L115;
        ComposerKt.traceEventEnd();
    L115:
        final long r20 = r17;
        final long r22 = r18;
        final float r23 = r15;
        final PaddingValues r27 = r16;
        final Modifier r29 = r19;
    L117:
        ScopeUpdateScope r110 = r21.endRestartGroup();
        if (r110 == null) goto L121;
        r110.updateScope(new AppBarKt$$ExternalSyntheticLambda4(r24, r29, r20, r22, r23, r27, r32, r34, r35));
        return;
    L121:
        return;
    L108:
        r16 = AppBarDefaults.INSTANCE.getContentPadding();
        r19 = r5;
        r18 = r8;
        r15 = r12;
        r17 = r6;
        goto L109
    L88:
        if (r1.getDefaultsInvalid() == true) goto L97;
        r1.skipToGroupEnd();
        if ((r35 & 4) == 0) goto L94;
        r3 = r3 & (-897);
    L94:
        if ((r35 & 8) == 0) goto L96;
        r3 = r3 & (-7169);
        goto L96
    L116:
        r21 = r1;
        r21.skipToGroupEnd();
        r29 = r5;
        r20 = r6;
        r22 = r8;
        r23 = r12;
        r27 = r14;
        goto L117
    L82:
        r0 = false;
        goto L84
    L72:
        if ((r34 & 1572864) != 0) goto L80;
        if (r1.changedInstance(r32) == false) goto L76;
        int r111 = 1048576;
    L77:
        r3 = r3 | r111;
        goto L80
    L76:
        r111 = 524288;
        goto L77
    L61:
        if ((196608 & r34) != 0) goto L67;
        r14 = r31;
        if (r1.changed(r14) == false) goto L65;
        int r112 = 131072;
    L66:
        r3 = r3 | r112;
        goto L69
    L65:
        r112 = 65536;
        goto L66
    L50:
        if ((r34 & 24576) != 0) goto L56;
        r12 = r30;
        if (r1.changed(r12) == false) goto L54;
        int r113 = 16384;
    L55:
        r3 = r3 | r113;
        goto L57
    L54:
        r113 = 8192;
        goto L55
    L38:
        if ((r35 & 8) != 0) goto L42;
        r8 = r28;
        if (r1.changed(r8) == false) goto L43;
        int r114 = 2048;
    L44:
        r3 = r3 | r114;
    L43:
        r114 = 1024;
        goto L44
    L42:
        r8 = r28;
        goto L43
    L27:
        if ((r35 & 4) != 0) goto L31;
        r6 = r26;
        if (r1.changed(r6) == false) goto L32;
        int r36 = 256;
    L33:
        r3 = r3 | r36;
    L32:
        r36 = 128;
        goto L33
    L31:
        r6 = r26;
        goto L32
    L17:
        if ((r34 & 48) != 0) goto L23;
        r5 = r25;
        if (r1.changed(r5) == false) goto L21;
        int r37 = 32;
    L22:
        r3 = r3 | r37;
        goto L25
    L21:
        r37 = 16;
        goto L22
    L6:
        if ((r34 & 6) == 0) goto L8;
        r3 = r34;
        goto L13
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r38 = 4;
    L11:
        r3 = r38 | r34;
        goto L13
    L10:
        r38 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: TopAppBar-HsRjFd4, reason: not valid java name */
    public static final void m2180TopAppBarHsRjFd4(Modifier r23, long r24, long r26, float r28, PaddingValues r29, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r30, Composer r31, final int r32, final int r33) {
        Composer r1 = r31.startRestartGroup(-2030536439);
        ComposerKt.sourceInformation(r1, "C(TopAppBar)N(modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,contentPadding,content)270@12153L203:AppBar.kt#jmzs0o");
        int r2 = r33 & 1;
        if (r2 == 0) goto L6;
        int r4 = r32 | 6;
        Modifier r3 = r23;
    L14:
        if ((r32 & 48) == 0) goto L16;
        long r5 = r24;
    L25:
        if ((r32 & 384) == 0) goto L27;
        long r7 = r26;
    L35:
        int r10 = r33 & 8;
        if (r10 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        float r11 = r28;
    L46:
        int r12 = r33 & 16;
        if (r12 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        PaddingValues r13 = r29;
    L58:
        if ((r33 & 32) == 0) goto L61;
        r4 = r4 | 196608;
    L69:
        if ((74899 & r4) == 74898) goto L71;
        boolean r0 = true;
    L73:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L108;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "264@11894L6,265@11943L32");
        if ((r32 & 1) != 0) goto L77;
    L87:
        if (r2 == 0) goto L89;
        Modifier r6 = (Modifier) Modifier.Companion;
    L91:
        if ((r33 & 2) == 0) goto L94;
        r4 = r4 & (-113);
        r5 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r1, 6));
    L94:
        if ((r33 & 4) == 0) goto L96;
        long r8 = ColorsKt.m2295contentColorForek8zF_U(r5, r1, (r4 >> 3) & 14);
        r4 = r4 & (-897);
        r7 = r8;
    L96:
        if (r10 == 0) goto L98;
        r11 = AppBarDefaults.INSTANCE.m2175getTopAppBarElevationD9Ej5fM();
    L98:
        if (r12 == 0) goto L100;
        Modifier r18 = r6;
        long r14 = r7;
        float r15 = r11;
        PaddingValues r16 = AppBarDefaults.INSTANCE.getContentPadding();
        long r17 = r5;
    L101:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L104;
        ComposerKt.traceEventStart(-2030536439, r4, -1, "androidx.compose.material.TopAppBar (AppBar.kt:269)");
    L104:
        int r9 = r4 >> 3;
        int r19 = (((r9 & 14) | 221184) | (r9 & 112)) | (r9 & 896);
        Composer r20 = r1;
        m2177AppBarHkEspTQ(r17, r14, r15, r16, RectangleShapeKt.getRectangleShape(), ZeroInsets, r18, r30, r20, (((r9 & 7168) | r19) | ((r4 << 18) & 3670016)) | ((r4 << 6) & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L107;
        ComposerKt.traceEventEnd();
    L107:
        final long r21 = r17;
        final long r22 = r14;
        final float r25 = r15;
        final PaddingValues r27 = r16;
        final Modifier r34 = r18;
    L109:
        ScopeUpdateScope r110 = r20.endRestartGroup();
        if (r110 == null) goto L113;
        r110.updateScope(new AppBarKt$$ExternalSyntheticLambda5(r34, r21, r22, r25, r27, r30, r32, r33));
        return;
    L113:
        return;
    L100:
        r18 = r6;
    L86:
        r15 = r11;
        r17 = r5;
        r16 = r13;
        r14 = r7;
        goto L101
    L89:
        r6 = r3;
        goto L91
    L77:
        if (r1.getDefaultsInvalid() == true) goto L87;
        r1.skipToGroupEnd();
        if ((r33 & 2) == 0) goto L83;
        r4 = r4 & (-113);
    L83:
        if ((r33 & 4) == 0) goto L85;
        r4 = r4 & (-897);
    L85:
        r18 = r3;
        goto L86
    L108:
        r20 = r1;
        r20.skipToGroupEnd();
        r34 = r3;
        r21 = r5;
        r22 = r7;
        r25 = r11;
        r27 = r13;
        goto L109
    L71:
        r0 = false;
        goto L73
    L61:
        if ((r32 & 196608) != 0) goto L69;
        if (r1.changedInstance(r30) == false) goto L65;
        int r111 = 131072;
    L66:
        r4 = r4 | r111;
        goto L69
    L65:
        r111 = 65536;
        goto L66
    L50:
        if ((r32 & 24576) != 0) goto L56;
        r13 = r29;
        if (r1.changed(r13) == false) goto L54;
        int r112 = 16384;
    L55:
        r4 = r4 | r112;
        goto L58
    L54:
        r112 = 8192;
        goto L55
    L39:
        if ((r32 & 3072) != 0) goto L45;
        r11 = r28;
        if (r1.changed(r11) == false) goto L43;
        int r113 = 2048;
    L44:
        r4 = r4 | r113;
        goto L46
    L43:
        r113 = 1024;
        goto L44
    L27:
        if ((r33 & 4) != 0) goto L31;
        r7 = r26;
        if (r1.changed(r7) == false) goto L32;
        int r114 = 256;
    L33:
        r4 = r4 | r114;
    L32:
        r114 = 128;
        goto L33
    L31:
        r7 = r26;
        goto L32
    L16:
        if ((r33 & 2) != 0) goto L20;
        r5 = r24;
        if (r1.changed(r5) == false) goto L21;
        int r35 = 32;
    L22:
        r4 = r4 | r35;
    L21:
        r35 = 16;
        goto L22
    L20:
        r5 = r24;
        goto L21
    L6:
        if ((r32 & 6) != 0) goto L12;
        r3 = r23;
        if (r1.changed(r3) == false) goto L10;
        int r36 = 4;
    L11:
        r4 = r36 | r32;
        goto L14
    L10:
        r36 = 2;
        goto L11
    L12:
        r3 = r23;
        r4 = r32;
        goto L14
    }

    /* JADX INFO: renamed from: BottomAppBar-DanWW-k, reason: not valid java name */
    public static final void m2178BottomAppBarDanWWk(final WindowInsets r26, Modifier r27, long r28, long r30, Shape r32, float r33, PaddingValues r34, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r35, Composer r36, final int r37, final int r38) {
        Composer r1 = r36.startRestartGroup(-1136595494);
        ComposerKt.sourceInformation(r1, "C(BottomAppBar)N(windowInsets,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,cutoutShape,elevation:c#ui.unit.Dp,contentPadding,content)337@15398L7,344@15612L175:AppBar.kt#jmzs0o");
        if ((r38 & 1) == 0) goto L6;
        int r3 = r37 | 6;
    L13:
        int r4 = r38 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r27;
    L25:
        if ((r37 & 384) == 0) goto L27;
        long r6 = r28;
    L36:
        if ((r37 & 3072) == 0) goto L38;
        long r8 = r30;
    L46:
        int r10 = r38 & 16;
        if (r10 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        Shape r13 = r32;
    L57:
        int r14 = r38 & 32;
        if (r14 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        float r15 = r33;
    L68:
        int r16 = r38 & 64;
        if (r16 == 0) goto L72;
        r3 = r3 | 1572864;
    L79:
        if ((r38 & 128) == 0) goto L82;
        r3 = r3 | 12582912;
    L90:
        if ((r3 & 4793491) == 4793490) goto L92;
        boolean r0 = true;
    L94:
        if (r1.shouldExecute(r0, r3 & 1) == false) goto L136;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "330@15067L6,331@15116L32");
        if ((r37 & 1) != 0) goto L98;
    L108:
        if (r4 == 0) goto L111;
        r5 = (Modifier) Modifier.Companion;
    L111:
        if ((r38 & 4) == 0) goto L114;
        r6 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r1, 6));
        r3 = r3 & (-897);
    L114:
        if ((r38 & 8) == 0) goto L116;
        r8 = ColorsKt.m2295contentColorForek8zF_U(r6, r1, (r3 >> 6) & 14);
        r3 = r3 & (-7169);
    L116:
        if (r10 == 0) goto L118;
        r13 = null;
    L118:
        if (r14 == 0) goto L120;
        r15 = AppBarDefaults.INSTANCE.m2174getBottomAppBarElevationD9Ej5fM();
    L120:
        if (r16 != 0) goto L121;
    L106:
        PaddingValues r18 = r34;
    L107:
        Modifier r21 = r5;
        Shape r2 = r13;
        float r17 = r15;
        long r19 = r6;
        long r110 = r8;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L125;
        ComposerKt.traceEventStart(-1136595494, r3, -1, "androidx.compose.material.BottomAppBar (AppBar.kt:336)");
    L125:
        CompositionLocal r7 = ScaffoldKt.getLocalFabPlacement();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r9 = r1.consume(r7);
        ComposerKt.sourceInformationMarkerEnd(r1);
        FabPlacement r11 = (FabPlacement) r9;
        if (r2 == null) goto L131;
        if (r11 == null) goto L131;
        if (r11.isDocked() != true) goto L131;
        BottomAppBarCutoutShape r12 = new BottomAppBarCutoutShape(r2, r11);
    L132:
        Shape r111 = r12;
        int r20 = r3 >> 9;
        int r22 = (((r3 >> 6) & 126) | (r20 & 896)) | (r20 & 7168);
        int r23 = r3 << 15;
        Composer r24 = r1;
        m2177AppBarHkEspTQ(r19, r110, r17, r18, r111, r26, r21, r35, r24, ((r22 | (458752 & r23)) | (r23 & 3670016)) | (r3 & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L135;
        ComposerKt.traceEventEnd();
    L135:
        final Shape r25 = r2;
        final long r29 = r19;
        final long r31 = r110;
        final float r39 = r17;
        final PaddingValues r40 = r18;
        final Modifier r41 = r21;
    L137:
        ScopeUpdateScope r112 = r24.endRestartGroup();
        if (r112 == null) goto L141;
        r112.updateScope(new AppBarKt$$ExternalSyntheticLambda3(r26, r41, r29, r31, r25, r39, r40, r35, r37, r38));
        return;
    L141:
        return;
    L131:
        r12 = RectangleShapeKt.getRectangleShape();
        goto L132
    L121:
        r18 = AppBarDefaults.INSTANCE.getContentPadding();
        goto L107
    L98:
        if (r1.getDefaultsInvalid() == true) goto L108;
        r1.skipToGroupEnd();
        if ((r38 & 4) == 0) goto L104;
        r3 = r3 & (-897);
    L104:
        if ((r38 & 8) == 0) goto L106;
        r3 = r3 & (-7169);
        goto L106
    L136:
        r24 = r1;
        r24.skipToGroupEnd();
        r41 = r5;
        r29 = r6;
        r31 = r8;
        r25 = r13;
        r39 = r15;
        r40 = r34;
        goto L137
    L92:
        r0 = false;
        goto L94
    L82:
        if ((r37 & 12582912) != 0) goto L90;
        if (r1.changedInstance(r35) == false) goto L86;
        int r113 = 8388608;
    L87:
        r3 = r3 | r113;
        goto L90
    L86:
        r113 = 4194304;
        goto L87
    L72:
        if ((r37 & 1572864) != 0) goto L79;
        if (r1.changed(r34) == false) goto L76;
        int r114 = 1048576;
    L77:
        r3 = r3 | r114;
        goto L79
    L76:
        r114 = 524288;
        goto L77
    L61:
        if ((196608 & r37) != 0) goto L67;
        r15 = r33;
        if (r1.changed(r15) == false) goto L65;
        int r115 = 131072;
    L66:
        r3 = r3 | r115;
        goto L68
    L65:
        r115 = 65536;
        goto L66
    L50:
        if ((r37 & 24576) != 0) goto L56;
        r13 = r32;
        if (r1.changed(r13) == false) goto L54;
        int r116 = 16384;
    L55:
        r3 = r3 | r116;
        goto L57
    L54:
        r116 = 8192;
        goto L55
    L38:
        if ((r38 & 8) != 0) goto L42;
        r8 = r30;
        if (r1.changed(r8) == false) goto L43;
        int r117 = 2048;
    L44:
        r3 = r3 | r117;
    L43:
        r117 = 1024;
        goto L44
    L42:
        r8 = r30;
        goto L43
    L27:
        if ((r38 & 4) != 0) goto L31;
        r6 = r28;
        if (r1.changed(r6) == false) goto L32;
        int r42 = 256;
    L33:
        r3 = r3 | r42;
    L32:
        r42 = 128;
        goto L33
    L31:
        r6 = r28;
        goto L32
    L17:
        if ((r37 & 48) != 0) goto L23;
        r5 = r27;
        if (r1.changed(r5) == false) goto L21;
        int r43 = 32;
    L22:
        r3 = r3 | r43;
        goto L25
    L21:
        r43 = 16;
        goto L22
    L6:
        if ((r37 & 6) == 0) goto L8;
        r3 = r37;
        goto L13
    L8:
        if (r1.changed(r26) == false) goto L10;
        int r44 = 4;
    L11:
        r3 = r44 | r37;
        goto L13
    L10:
        r44 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: BottomAppBar-Y1yfwus, reason: not valid java name */
    public static final void m2179BottomAppBarY1yfwus(Modifier r24, long r25, long r27, Shape r29, float r30, PaddingValues r31, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r32, Composer r33, final int r34, final int r35) {
        Composer r1 = r33.startRestartGroup(-2058075642);
        ComposerKt.sourceInformation(r1, "C(BottomAppBar)N(modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,cutoutShape,elevation:c#ui.unit.Dp,contentPadding,content)406@18576L7,413@18790L173:AppBar.kt#jmzs0o");
        int r2 = r35 & 1;
        if (r2 == 0) goto L6;
        int r4 = r34 | 6;
    L14:
        if ((r34 & 48) == 0) goto L16;
        long r5 = r25;
    L25:
        if ((r34 & 384) == 0) goto L27;
        long r7 = r27;
    L35:
        int r9 = r35 & 8;
        if (r9 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        Shape r11 = r29;
    L46:
        int r12 = r35 & 16;
        if (r12 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        float r13 = r30;
    L57:
        int r14 = r35 & 32;
        if (r14 == 0) goto L60;
        r4 = r4 | 196608;
        int r36 = 196608;
        PaddingValues r15 = r31;
    L68:
        if ((r35 & 64) == 0) goto L71;
        r4 = r4 | 1572864;
    L78:
        if ((r4 & 599187) == 599186) goto L80;
        boolean r0 = true;
    L82:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L127;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "399@18245L6,400@18294L32");
        if ((r34 & 1) != 0) goto L86;
    L97:
        if (r2 == 0) goto L99;
        Modifier r3 = (Modifier) Modifier.Companion;
    L101:
        if ((r35 & 2) == 0) goto L104;
        r5 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r1, 6));
        r4 = r4 & (-113);
    L104:
        if ((r35 & 4) == 0) goto L106;
        r7 = ColorsKt.m2295contentColorForek8zF_U(r5, r1, (r4 >> 3) & 14);
        r4 = r4 & (-897);
    L106:
        if (r9 == 0) goto L108;
        r11 = null;
    L108:
        if (r12 == 0) goto L110;
        r13 = AppBarDefaults.INSTANCE.m2174getBottomAppBarElevationD9Ej5fM();
    L110:
        if (r14 == 0) goto L112;
        Modifier r19 = r3;
        PaddingValues r16 = AppBarDefaults.INSTANCE.getContentPadding();
        Shape r6 = r11;
        float r17 = r13;
        int r8 = -2058075642;
        long r18 = r5;
    L96:
        long r110 = r7;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L116;
        ComposerKt.traceEventStart(r8, r4, -1, "androidx.compose.material.BottomAppBar (AppBar.kt:405)");
    L116:
        CompositionLocal r10 = ScaffoldKt.getLocalFabPlacement();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r20 = r1.consume(r10);
        ComposerKt.sourceInformationMarkerEnd(r1);
        FabPlacement r21 = (FabPlacement) r20;
        if (r6 == null) goto L122;
        if (r21 == null) goto L122;
        if (r21.isDocked() != true) goto L122;
        BottomAppBarCutoutShape r22 = new BottomAppBarCutoutShape(r6, r21);
    L123:
        int r23 = r4 >> 3;
        int r26 = (r23 & 112) | ((r23 & 14) | r36);
        int r28 = r4 >> 6;
        Composer r210 = r1;
        m2177AppBarHkEspTQ(r18, r110, r17, r16, r22, ZeroInsets, r19, r32, r210, (((r26 | (r28 & 896)) | (r28 & 7168)) | ((r4 << 18) & 3670016)) | (29360128 & (r4 << 3)), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L126;
        ComposerKt.traceEventEnd();
    L126:
        final Shape r37 = r6;
        final long r38 = r18;
        final long r39 = r110;
        final float r40 = r17;
        final PaddingValues r41 = r16;
        final Modifier r42 = r19;
    L128:
        ScopeUpdateScope r111 = r210.endRestartGroup();
        if (r111 == null) goto L132;
        r111.updateScope(new AppBarKt$$ExternalSyntheticLambda2(r42, r38, r39, r37, r40, r41, r32, r34, r35));
        return;
    L132:
        return;
    L122:
        r22 = RectangleShapeKt.getRectangleShape();
        goto L123
    L112:
        r19 = r3;
    L95:
        r6 = r11;
        r16 = r15;
        r8 = -2058075642;
        r18 = r5;
        r17 = r13;
        goto L96
    L99:
        r3 = r24;
        goto L101
    L86:
        if (r1.getDefaultsInvalid() == true) goto L97;
        r1.skipToGroupEnd();
        if ((r35 & 2) == 0) goto L92;
        r4 = r4 & (-113);
    L92:
        if ((r35 & 4) == 0) goto L94;
        r4 = r4 & (-897);
    L94:
        r19 = r24;
        goto L95
    L127:
        r210 = r1;
        r210.skipToGroupEnd();
        r42 = r24;
        r38 = r5;
        r39 = r7;
        r37 = r11;
        r40 = r13;
        r41 = r15;
        goto L128
    L80:
        r0 = false;
        goto L82
    L71:
        if ((r34 & 1572864) != 0) goto L78;
        if (r1.changedInstance(r32) == false) goto L75;
        int r112 = 1048576;
    L76:
        r4 = r4 | r112;
        goto L78
    L75:
        r112 = 524288;
        goto L76
    L60:
        r36 = 196608;
        r15 = r31;
        if ((r34 & 196608) != 0) goto L68;
        if (r1.changed(r15) == false) goto L65;
        int r113 = 131072;
    L66:
        r4 = r4 | r113;
        goto L68
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r34 & 24576) != 0) goto L56;
        r13 = r30;
        if (r1.changed(r13) == false) goto L54;
        int r114 = 16384;
    L55:
        r4 = r4 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r34 & 3072) != 0) goto L45;
        r11 = r29;
        if (r1.changed(r11) == false) goto L43;
        int r115 = 2048;
    L44:
        r4 = r4 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L27:
        if ((r35 & 4) != 0) goto L31;
        r7 = r27;
        if (r1.changed(r7) == false) goto L32;
        int r43 = 256;
    L33:
        r4 = r4 | r43;
    L32:
        r43 = 128;
        goto L33
    L31:
        r7 = r27;
        goto L32
    L16:
        if ((r35 & 2) != 0) goto L20;
        r5 = r25;
        if (r1.changed(r5) == false) goto L21;
        int r44 = 32;
    L22:
        r4 = r4 | r44;
    L21:
        r44 = 16;
        goto L22
    L20:
        r5 = r25;
        goto L21
    L6:
        if ((r34 & 6) == 0) goto L8;
        r4 = r34;
        goto L14
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r45 = 4;
    L11:
        r4 = r45 | r34;
        goto L14
    L10:
        r45 = 2;
        goto L11
    }

    public static final float calculateCutoutCircleYIntercept(float r0, float r1) {
        return -((float) Math.sqrt((r0 * r0) - (r1 * r1)));
    }

    public static final Pair<Float, Float> calculateRoundedEdgeIntercept(float r7, float r8, float r9) {
        float r0 = r8 * r8;
        float r10 = r9 * r9;
        float r2 = (r7 * r7) + r0;
        float r1 = (r0 * r10) * (r2 - r10);
        float r3 = r7 * r10;
        double r4 = r1;
        float r5 = (r3 - ((float) Math.sqrt(r4))) / r2;
        float r6 = (r3 + ((float) Math.sqrt(r4))) / r2;
        float r11 = (float) Math.sqrt(r10 - (r5 * r5));
        float r12 = (float) Math.sqrt(r10 - (r6 * r6));
        if (r8 <= 0.0f) goto L10;
        if (r11 <= r12) goto L7;
        Float r13 = Float.valueOf(r5);
        Float r14 = Float.valueOf(r11);
    L8:
        Pair r15 = TuplesKt.to(r13, r14);
    L14:
        float r16 = ((Number) r15.component1()).floatValue();
        float r17 = ((Number) r15.component2()).floatValue();
        if (r16 >= r7) goto L18;
        r17 = -r17;
    L18:
        return TuplesKt.to(Float.valueOf(r16), Float.valueOf(r17));
    L7:
        r13 = Float.valueOf(r6);
        r14 = Float.valueOf(r12);
        goto L8
    L10:
        if (r11 >= r12) goto L12;
        Float r18 = Float.valueOf(r5);
        Float r19 = Float.valueOf(r11);
    L13:
        r15 = TuplesKt.to(r18, r19);
        goto L14
    L12:
        r18 = Float.valueOf(r6);
        r19 = Float.valueOf(r12);
        goto L13
    }

    /* JADX INFO: renamed from: AppBar-HkEspTQ, reason: not valid java name */
    private static final void m2177AppBarHkEspTQ(final long r25, final long r27, final float r29, final PaddingValues r30, final Shape r31, final WindowInsets r32, Modifier r33, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r34, Composer r35, final int r36, final int r37) {
        Composer r1 = r35.startRestartGroup(1222317265);
        ComposerKt.sourceInformation(r1, "C(AppBar)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,contentPadding,shape,windowInsets,modifier,content)706@31596L472,700@31428L640:AppBar.kt#jmzs0o");
        if ((r37 & 1) == 0) goto L6;
        int r4 = r36 | 6;
    L14:
        if ((r37 & 2) == 0) goto L17;
        r4 = r4 | 48;
    L24:
        if ((r37 & 4) == 0) goto L27;
        r4 = r4 | 384;
    L33:
        float r5 = r29;
    L35:
        if ((r37 & 8) == 0) goto L38;
        r4 = r4 | 3072;
    L45:
        if ((r37 & 16) == 0) goto L48;
        r4 = r4 | 24576;
    L54:
        Shape r7 = r31;
    L56:
        if ((r37 & 32) == 0) goto L59;
        r4 = r4 | 196608;
    L65:
        int r9 = r37 & 64;
        if (r9 == 0) goto L68;
        r4 = r4 | 1572864;
        int r38 = 1572864;
        Modifier r15 = r33;
    L76:
        if ((r37 & 128) == 0) goto L79;
        r4 = r4 | 12582912;
    L86:
        if ((4793491 & r4) == 4793490) goto L88;
        boolean r0 = true;
    L90:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L101;
        if (r9 == 0) goto L93;
        Modifier r13 = (Modifier) Modifier.Companion;
    L95:
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventStart(1222317265, r4, -1, "androidx.compose.material.AppBar (AppBar.kt:699)");
    L97:
        int r2 = r4 << 6;
        Composer r22 = r1;
        float r20 = r5;
        Shape r14 = r7;
        SurfaceKt.m2514SurfaceFjzlyU(r13, r14, r25, r27, null, r20, ComposableLambdaKt.rememberComposableLambda(-1628734195, true, new AppBarKt$AppBar$1(r32, r30, r34), r1, 54), r22, ((((((r4 >> 18) & 14) | r38) | ((r4 >> 9) & 112)) | (r2 & 896)) | (r2 & 7168)) | (458752 & (r4 << 9)), 16);
        if (ComposerKt.isTraceInProgress() == false) goto L100;
        ComposerKt.traceEventEnd();
    L100:
        final Modifier r10 = r13;
    L102:
        ScopeUpdateScope r16 = r22.endRestartGroup();
        if (r16 == null) goto L106;
        r16.updateScope(new AppBarKt$$ExternalSyntheticLambda1(r25, r27, r29, r30, r31, r32, r10, r34, r36, r37));
        return;
    L106:
        return;
    L93:
        r13 = r15;
        goto L95
    L101:
        r22 = r1;
        r22.skipToGroupEnd();
        r10 = r15;
        goto L102
    L88:
        r0 = false;
        goto L90
    L79:
        if ((r36 & 12582912) != 0) goto L86;
        if (r1.changedInstance(r34) == false) goto L83;
        int r3 = 8388608;
    L84:
        r4 = r4 | r3;
        goto L86
    L83:
        r3 = 4194304;
        goto L84
    L68:
        r38 = 1572864;
        r15 = r33;
        if ((r36 & 1572864) != 0) goto L76;
        if (r1.changed(r15) == false) goto L73;
        int r17 = 1048576;
    L74:
        r4 = r4 | r17;
        goto L76
    L73:
        r17 = 524288;
        goto L74
    L59:
        if ((r36 & 196608) != 0) goto L65;
        if (r1.changed(r32) == false) goto L63;
        int r11 = 131072;
    L64:
        r4 = r4 | r11;
        goto L65
    L63:
        r11 = 65536;
        goto L64
    L48:
        if ((r36 & 24576) != 0) goto L54;
        r7 = r31;
        if (r1.changed(r7) == false) goto L52;
        int r12 = 16384;
    L53:
        r4 = r4 | r12;
        goto L56
    L52:
        r12 = 8192;
        goto L53
    L38:
        if ((r36 & 3072) != 0) goto L45;
        if (r1.changed(r30) == false) goto L42;
        int r8 = 2048;
    L43:
        r4 = r4 | r8;
        goto L45
    L42:
        r8 = 1024;
        goto L43
    L27:
        if ((r36 & 384) != 0) goto L33;
        r5 = r29;
        if (r1.changed(r5) == false) goto L31;
        int r18 = 256;
    L32:
        r4 = r4 | r18;
        goto L35
    L31:
        r18 = 128;
        goto L32
    L17:
        if ((r36 & 48) != 0) goto L24;
        if (r1.changed(r27) == false) goto L21;
        int r6 = 32;
    L22:
        r4 = r4 | r6;
        goto L24
    L21:
        r6 = 16;
        goto L22
    L6:
        if ((r36 & 6) == 0) goto L8;
        r4 = r36;
        goto L14
    L8:
        if (r1.changed(r25) == false) goto L10;
        int r19 = 4;
    L11:
        r4 = r19 | r36;
        goto L14
    L10:
        r19 = 2;
        goto L11
    }

    static {
        AppBarHeight = Dp.constructor-impl(56);
        float r0 = 4;
        float r1 = Dp.constructor-impl(r0);
        AppBarHorizontalPadding = r1;
        TitleInsetWithoutIcon = SizeKt.m1088width3ABfNKs(Modifier.Companion, Dp.constructor-impl(Dp.constructor-impl(16) - r1));
        TitleIconModifier = SizeKt.m1088width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, null), Dp.constructor-impl(Dp.constructor-impl(72) - r1));
        BottomAppBarCutoutOffset = Dp.constructor-impl(8);
        BottomAppBarRoundedEdgeRadius = Dp.constructor-impl(r0);
        ZeroInsets = WindowInsetsKt.m1116WindowInsetsa9UjIt4$default(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 14, null);
    }
}
