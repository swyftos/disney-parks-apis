package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0016\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u001a\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u001c\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/TabRowDefaults;", "", "<init>", "()V", "Divider", "", "modifier", "Landroidx/compose/ui/Modifier;", "thickness", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/Color;", "Divider-9IZ8Weo", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "Indicator", "height", "Indicator-9IZ8Weo", "tabIndicatorOffset", "currentTabPosition", "Landroidx/compose/material/TabPosition;", "DividerOpacity", "", "DividerThickness", "getDividerThickness-D9Ej5fM", "()F", "F", "IndicatorHeight", "getIndicatorHeight-D9Ej5fM", "ScrollableTabRowPadding", "getScrollableTabRowPadding-D9Ej5fM", "material", "currentTabWidth", "indicatorOffset"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabRowDefaults {
    public static final int $stable = 0;
    public static final float DividerOpacity = 0.12f;
    private static final float DividerThickness = 0.0f;
    public static final TabRowDefaults INSTANCE = null;
    private static final float IndicatorHeight = 0.0f;
    private static final float ScrollableTabRowPadding = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.TabRowDefaults$tabIndicatorOffset$2, reason: invalid class name */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<Modifier, Composer, Integer, Modifier> {
        final /* synthetic */ TabPosition $currentTabPosition;

        public static /* synthetic */ IntOffset $r8$lambda$NS0JhTXWCMO8zpxezppELYQv2RU(State r0, Density r1) {
            return invoke$lambda$3$lambda$2(r0, r1);
        }

        AnonymousClass2(TabPosition r1) {
            this.$currentTabPosition = r1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            return invoke((Modifier) r1, (Composer) r2, ((Number) r3).intValue());
        }

        public final Modifier invoke(Modifier r12, Composer r13, int r14) {
            r13.startReplaceGroup(-398757863);
            ComposerKt.sourceInformation(r13, "C392@17801L190,397@18043L189,403@18340L53:TabRow.kt#jmzs0o");
            if (ComposerKt.isTraceInProgress() == false) goto L5;
            ComposerKt.traceEventStart(-398757863, r14, -1, "androidx.compose.material.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:391)");
        L5:
            State<Dp> r15 = AnimateAsStateKt.m230animateDpAsStateAjpBEmI(this.$currentTabPosition.m2547getWidthD9Ej5fM(), AnimationSpecKt.tween$default(250, 0, EasingKt.getFastOutSlowInEasing(), 2, null), null, null, r13, 0, 12);
            final State<Dp> r11 = AnimateAsStateKt.m230animateDpAsStateAjpBEmI(this.$currentTabPosition.m2545getLeftD9Ej5fM(), AnimationSpecKt.tween$default(250, 0, EasingKt.getFastOutSlowInEasing(), 2, null), null, null, r13, 0, 12);
            Modifier r16 = SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(r12, 0.0f, 1, null), Alignment.Companion.getBottomStart(), false, 2, null);
            ComposerKt.sourceInformationMarkerStart(r13, -954198002, "CC(remember):TabRow.kt#9igjgp");
            boolean r17 = r13.changed(r11);
            Object r0 = r13.rememberedValue();
            if (r17 == false) goto L8;
        L9:
            r0 = new TabRowDefaults$tabIndicatorOffset$2$$ExternalSyntheticLambda0(r11);
            r13.updateRememberedValue(r0);
        L10:
            ComposerKt.sourceInformationMarkerEnd(r13);
            Modifier r18 = SizeKt.m1088width3ABfNKs(OffsetKt.offset(r16, (Function1) r0), invoke$lambda$0(r15));
            if (ComposerKt.isTraceInProgress() == false) goto L13;
            ComposerKt.traceEventEnd();
        L13:
            r13.endReplaceGroup();
            return r18;
        L8:
            if (r0 != Composer.Companion.getEmpty()) goto L10;
            goto L9
        }

        private static final IntOffset invoke$lambda$3$lambda$2(State r4, Density r5) {
            return IntOffset.box-impl(IntOffset.constructor-impl((((long) r5.roundToPx-0680j_4(invoke$lambda$1(r4))) << 32) | (((long) 0) & 4294967295L)));
        }

        private static final float invoke$lambda$0(State<Dp> r0) {
            return ((Dp) r0.getValue()).unbox-impl();
        }

        private static final float invoke$lambda$1(State<Dp> r0) {
            return ((Dp) r0.getValue()).unbox-impl();
        }
    }

    public static /* synthetic */ Unit $r8$lambda$ZUteiijerxXcIkJD2NFsTcY88x4(TabRowDefaults r0, Modifier r1, float r2, long r3, int r5, int r6, Composer r7, int r8) {
        return Indicator_9IZ8Weo$lambda$1(r0, r1, r2, r3, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$_XZbp9l5SKNH4orp4xMSFpM4WyU(TabRowDefaults r0, Modifier r1, float r2, long r3, int r5, int r6, Composer r7, int r8) {
        return Divider_9IZ8Weo$lambda$0(r0, r1, r2, r3, r5, r6, r7, r8);
    }

    private static final Unit Divider_9IZ8Weo$lambda$0(TabRowDefaults r8, Modifier r9, float r10, long r11, int r13, int r14, Composer r15, int r16) {
        r8.m2548Divider9IZ8Weo(r9, r10, r11, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private static final Unit Indicator_9IZ8Weo$lambda$1(TabRowDefaults r8, Modifier r9, float r10, long r11, int r13, int r14, Composer r15, int r16) {
        r8.m2549Indicator9IZ8Weo(r9, r10, r11, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private TabRowDefaults() {
    }

    /* JADX INFO: renamed from: Divider-9IZ8Weo, reason: not valid java name */
    public final void m2548Divider9IZ8Weo(Modifier r22, float r23, long r24, Composer r26, final int r27, final int r28) {
        Composer r12 = r26.startRestartGroup(910934799);
        ComposerKt.sourceInformation(r12, "C(Divider)N(modifier,thickness:c#ui.unit.Dp,color:c#ui.graphics.Color)356@16448L66:TabRow.kt#jmzs0o");
        int r1 = r28 & 1;
        if (r1 == 0) goto L6;
        int r3 = r27 | 6;
        final Modifier r2 = r22;
    L14:
        if ((r27 & 48) == 0) goto L16;
        float r4 = r23;
    L25:
        if ((r27 & 384) != 0) goto L33;
        long r7 = r24;
        if ((r28 & 4) == 0) goto L29;
    L31:
        int r5 = 128;
    L32:
        r3 = r3 | r5;
    L35:
        if ((r28 & 8) == 0) goto L38;
        r3 = r3 | 3072;
    L46:
        if ((r3 & 1171) == 1170) goto L48;
        boolean r9 = true;
    L50:
        if (r12.shouldExecute(r9, r3 & 1) == false) goto L81;
        r12.startDefaults();
        ComposerKt.sourceInformation(r12, "354@16368L7");
        if ((r27 & 1) != 0) goto L54;
    L63:
        if (r1 == 0) goto L65;
        Modifier r6 = (Modifier) Modifier.Companion;
    L67:
        if ((r28 & 2) == 0) goto L69;
        float r8 = DividerThickness;
        r3 = r3 & (-113);
    L71:
        if ((r28 & 4) == 0) goto L73;
        CompositionLocal r10 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r11 = r12.consume(r10);
        ComposerKt.sourceInformationMarkerEnd(r12);
        r7 = Color.copy-wmQWz5c$default(((Color) r11).unbox-impl(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
        r3 = r3 & (-897);
    L73:
        float r13 = r8;
        long r14 = r7;
        Modifier r15 = r6;
    L74:
        r12.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L77;
        ComposerKt.traceEventStart(910934799, r3, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:355)");
    L77:
        DividerKt.m2311DivideroMI9zvI(r15, r14, r13, 0.0f, r12, ((r3 & 14) | ((r3 >> 3) & 112)) | ((r3 << 3) & 896), 8);
        if (ComposerKt.isTraceInProgress() == false) goto L80;
        ComposerKt.traceEventEnd();
    L80:
        r2 = r15;
        final long r16 = r14;
        final float r17 = r13;
    L82:
        ScopeUpdateScope r18 = r12.endRestartGroup();
        if (r18 == null) goto L86;
        r18.updateScope(new TabRowDefaults$$ExternalSyntheticLambda0(this, r2, r17, r16, r27, r28));
        return;
    L86:
        return;
    L69:
        r8 = r4;
        goto L71
    L65:
        r6 = r2;
        goto L67
    L54:
        if (r12.getDefaultsInvalid() == true) goto L63;
        r12.skipToGroupEnd();
        if ((r28 & 2) == 0) goto L60;
        r3 = r3 & (-113);
    L60:
        if ((r28 & 4) == 0) goto L62;
        r3 = r3 & (-897);
    L62:
        r13 = r4;
        r14 = r7;
        r15 = r2;
        goto L74
    L81:
        r12.skipToGroupEnd();
        r17 = r4;
        r16 = r7;
        goto L82
    L48:
        r9 = false;
        goto L50
    L38:
        if ((r27 & 3072) != 0) goto L46;
        if (r12.changed(this) == false) goto L42;
        int r19 = 2048;
    L43:
        r3 = r3 | r19;
        goto L46
    L42:
        r19 = 1024;
        goto L43
    L29:
        if (r12.changed(r7) == false) goto L31;
        r5 = 256;
        goto L32
    L33:
        r7 = r24;
        goto L35
    L16:
        if ((r28 & 2) != 0) goto L20;
        r4 = r23;
        if (r12.changed(r4) == false) goto L21;
        int r20 = 32;
    L22:
        r3 = r3 | r20;
    L21:
        r20 = 16;
        goto L22
    L20:
        r4 = r23;
        goto L21
    L6:
        if ((r27 & 6) != 0) goto L12;
        r2 = r22;
        if (r12.changed(r2) == false) goto L10;
        int r21 = 4;
    L11:
        r3 = r21 | r27;
        goto L14
    L10:
        r21 = 2;
        goto L11
    L12:
        r2 = r22;
        r3 = r27;
        goto L14
    }

    /* JADX INFO: renamed from: Indicator-9IZ8Weo, reason: not valid java name */
    public final void m2549Indicator9IZ8Weo(Modifier r21, float r22, long r23, Composer r25, final int r26, final int r27) {
        Composer r1 = r25.startRestartGroup(1499002201);
        ComposerKt.sourceInformation(r1, "C(Indicator)N(modifier,height:c#ui.unit.Dp,color:c#ui.graphics.Color)373@16982L69:TabRow.kt#jmzs0o");
        int r2 = r27 & 1;
        if (r2 == 0) goto L6;
        int r4 = r26 | 6;
        Modifier r3 = r21;
    L14:
        if ((r26 & 48) == 0) goto L16;
        float r5 = r22;
    L25:
        if ((r26 & 384) == 0) goto L27;
        long r7 = r23;
    L36:
        if ((r27 & 8) == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        TabRowDefaults r9 = this;
    L47:
        if ((r4 & 1171) == 1170) goto L49;
        boolean r10 = true;
    L51:
        if (r1.shouldExecute(r10, r4 & 1) == false) goto L81;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "371@16957L7");
        if ((r26 & 1) != 0) goto L55;
    L64:
        if (r2 == 0) goto L66;
        final Modifier r6 = (Modifier) Modifier.Companion;
    L68:
        if ((r27 & 2) == 0) goto L70;
        final float r8 = IndicatorHeight;
        r4 = r4 & (-113);
    L72:
        if ((r27 & 4) == 0) goto L74;
        CompositionLocal r11 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r12 = r1.consume(r11);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r7 = ((Color) r12).unbox-impl();
        r4 = r4 & (-897);
    L74:
        long r15 = r7;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L77;
        ComposerKt.traceEventStart(1499002201, r4, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:372)");
    L77:
        BoxKt.Box(BackgroundKt.m349backgroundbw27NRU$default(SizeKt.m1069height3ABfNKs(SizeKt.fillMaxWidth$default(r6, 0.0f, 1, null), r8), r15, null, 2, null), r1, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L80;
        ComposerKt.traceEventEnd();
    L80:
        final long r13 = r15;
    L82:
        ScopeUpdateScope r14 = r1.endRestartGroup();
        if (r14 == null) goto L86;
        final TabRowDefaults r16 = r9;
        r14.updateScope(new TabRowDefaults$$ExternalSyntheticLambda1(r16, r6, r8, r13, r26, r27));
        return;
    L86:
        return;
    L70:
        r8 = r5;
        goto L72
    L66:
        r6 = r3;
        goto L68
    L55:
        if (r1.getDefaultsInvalid() == true) goto L64;
        r1.skipToGroupEnd();
        if ((r27 & 2) == 0) goto L61;
        r4 = r4 & (-113);
    L61:
        if ((r27 & 4) == 0) goto L63;
        r4 = r4 & (-897);
    L63:
        r6 = r3;
        r8 = r5;
        goto L74
    L81:
        r1.skipToGroupEnd();
        r6 = r3;
        r8 = r5;
        r13 = r7;
        goto L82
    L49:
        r10 = false;
        goto L51
    L39:
        if ((r26 & 3072) != 0) goto L45;
        r9 = this;
        if (r1.changed(r9) == false) goto L43;
        int r17 = 2048;
    L44:
        r4 = r4 | r17;
        goto L47
    L43:
        r17 = 1024;
        goto L44
    L27:
        if ((r27 & 4) != 0) goto L31;
        r7 = r23;
        if (r1.changed(r7) == false) goto L32;
        int r18 = 256;
    L33:
        r4 = r4 | r18;
    L32:
        r18 = 128;
        goto L33
    L31:
        r7 = r23;
        goto L32
    L16:
        if ((r27 & 2) != 0) goto L20;
        r5 = r22;
        if (r1.changed(r5) == false) goto L21;
        int r19 = 32;
    L22:
        r4 = r4 | r19;
    L21:
        r19 = 16;
        goto L22
    L20:
        r5 = r22;
        goto L21
    L6:
        if ((r26 & 6) != 0) goto L12;
        r3 = r21;
        if (r1.changed(r3) == false) goto L10;
        int r20 = 4;
    L11:
        r4 = r20 | r26;
        goto L14
    L10:
        r20 = 2;
        goto L11
    L12:
        r3 = r21;
        r4 = r26;
        goto L14
    }

    /* JADX INFO: renamed from: getDividerThickness-D9Ej5fM, reason: not valid java name */
    public final float m2550getDividerThicknessD9Ej5fM() {
        return DividerThickness;
    }

    /* JADX INFO: renamed from: getIndicatorHeight-D9Ej5fM, reason: not valid java name */
    public final float m2551getIndicatorHeightD9Ej5fM() {
        return IndicatorHeight;
    }

    /* JADX INFO: renamed from: getScrollableTabRowPadding-D9Ej5fM, reason: not valid java name */
    public final float m2552getScrollableTabRowPaddingD9Ej5fM() {
        return ScrollableTabRowPadding;
    }

    public final Modifier tabIndicatorOffset(Modifier r2, final TabPosition r3) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1(r3);
    L7:
        return ComposedModifierKt.composed(r2, r1, new AnonymousClass2(r3));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    static {
        INSTANCE = new TabRowDefaults();
        DividerThickness = Dp.constructor-impl(1);
        IndicatorHeight = Dp.constructor-impl(2);
        ScrollableTabRowPadding = Dp.constructor-impl(52);
    }
}
