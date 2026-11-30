package androidx.compose.foundation.layout;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FlowLayoutOverflow.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated(message = "ContextualFlowLayouts are no longer maintained")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0089\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00120\b\u0002\u0010\u0007\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\b\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Landroidx/compose/foundation/layout/FlowLayoutOverflow;", "type", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "minLinesToShowCollapse", "", "minCrossAxisSizeToShowCollapse", "seeMoreGetter", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "state", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "collapseGetter", "<init>", "(Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Companion", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContextualFlowColumnOverflow extends FlowLayoutOverflow {
    public static final int $stable = 0;
    private static final ContextualFlowColumnOverflow Clip = null;
    public static final Companion Companion = null;
    private static final ContextualFlowColumnOverflow Visible = null;

    /* JADX INFO: compiled from: FlowLayoutOverflow.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u00052\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013J_\u0010\u0014\u001a\u00020\u00052\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow$Companion;", "", "<init>", "()V", "Visible", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "getVisible$annotations", "getVisible", "()Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Clip", "getClip$annotations", "getClip", "expandIndicator", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflowScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "expandOrCollapseIndicator", "collapseIndicator", "minColumnsToShowCollapse", "", "minWidthToShowCollapse", "Landroidx/compose/ui/unit/Dp;", "expandOrCollapseIndicator--jt2gSs", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Deprecated(message = "ContextualFlowLayouts are no longer maintained")
    public static final class Companion {
        public static /* synthetic */ Function2 $r8$lambda$AIuedmzAPJLEQNYketTp37D8JU4(Function3 r0, FlowLayoutOverflowState r1) {
            return expandOrCollapseIndicator__jt2gSs$lambda$4$lambda$2(r0, r1);
        }

        /* JADX INFO: renamed from: $r8$lambda$m0lPMd9EQMVHLx6SKiqbxXq0h-Y, reason: not valid java name */
        public static /* synthetic */ Function2 m896$r8$lambda$m0lPMd9EQMVHLx6SKiqbxXq0hY(Function3 r0, FlowLayoutOverflowState r1) {
            return expandOrCollapseIndicator__jt2gSs$lambda$4$lambda$3(r0, r1);
        }

        public static /* synthetic */ Function2 $r8$lambda$pm69cJ6XiD8X81oGOufLZcAu8O8(Function3 r0, FlowLayoutOverflowState r1) {
            return expandIndicator$lambda$0(r0, r1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void getClip$annotations() {
        }

        public static /* synthetic */ void getVisible$annotations() {
        }

        private Companion() {
        }

        public final ContextualFlowColumnOverflow getVisible() {
            return ContextualFlowColumnOverflow.access$getVisible$cp();
        }

        public final ContextualFlowColumnOverflow getClip() {
            return ContextualFlowColumnOverflow.access$getClip$cp();
        }

        public final ContextualFlowColumnOverflow expandIndicator(final Function3<? super ContextualFlowColumnOverflowScope, ? super Composer, ? super Integer, Unit> r9) {
            Function1 r4 = new ContextualFlowColumnOverflow$Companion$$ExternalSyntheticLambda2(r9);
            int r2 = 0;
            int r3 = 0;
            Function1 r5 = null;
            return new ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType.ExpandIndicator, r2, r3, r4, r5, 22, null);
        }

        private static final Function2 expandIndicator$lambda$0(final Function3 r1, final FlowLayoutOverflowState r2) {
            return ComposableLambdaKt.composableLambdaInstance(-800948529, true, new ContextualFlowColumnOverflow$Companion$expandIndicator$seeMoreGetter$1$1(r2, r1));
        }

        /* JADX INFO: renamed from: expandOrCollapseIndicator--jt2gSs, reason: not valid java name */
        public final ContextualFlowColumnOverflow m897expandOrCollapseIndicatorjt2gSs(final Function3<? super ContextualFlowColumnOverflowScope, ? super Composer, ? super Integer, Unit> r13, final Function3<? super ContextualFlowColumnOverflowScope, ? super Composer, ? super Integer, Unit> r14, int r15, float r16, Composer r17, int r18, int r19) {
            ComposerKt.sourceInformationMarkerStart(r17, -1169622732, "C(expandOrCollapseIndicator)N(expandIndicator,collapseIndicator,minColumnsToShowCollapse,minWidthToShowCollapse:c#ui.unit.Dp)545@26090L7,546@26157L1124:FlowLayoutOverflow.kt#2w3rfo");
            boolean r4 = true;
            if ((r19 & 4) == 0) goto L5;
            int r7 = 1;
        L7:
            if ((r19 & 8) == 0) goto L9;
            float r2 = Dp.constructor-impl(0);
        L11:
            if (ComposerKt.isTraceInProgress() == false) goto L13;
            ComposerKt.traceEventStart(-1169622732, r18, -1, "androidx.compose.foundation.layout.ContextualFlowColumnOverflow.Companion.expandOrCollapseIndicator (FlowLayoutOverflow.kt:543)");
        L13:
            CompositionLocal r3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(r17, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r5 = r17.consume(r3);
            ComposerKt.sourceInformationMarkerEnd(r17);
            int r8 = ((Density) r5).roundToPx-0680j_4(r2);
            ComposerKt.sourceInformationMarkerStart(r17, 1274004440, "CC(remember):FlowLayoutOverflow.kt#9igjgp");
            if (((r18 & 896) ^ 384) <= 256) goto L18;
            if (r17.changed(r7) == false) goto L18;
        L19:
            boolean r6 = true;
        L21:
            boolean r9 = r6 | r17.changed(r8);
            if (((r18 & 14) ^ 6) <= 4) goto L26;
            if (r17.changed(r13) == false) goto L26;
        L27:
            boolean r10 = true;
        L29:
            boolean r11 = r9 | r10;
            if (((r18 & 112) ^ 48) <= 32) goto L34;
            if (r17.changed(r14) == false) goto L34;
        L37:
            boolean r1 = r11 | r4;
            Object r12 = r17.rememberedValue();
            if (r1 == false) goto L40;
        L41:
            ContextualFlowColumnOverflow r20 = new ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator, r7, r8, new ContextualFlowColumnOverflow$Companion$$ExternalSyntheticLambda0(r13), new ContextualFlowColumnOverflow$Companion$$ExternalSyntheticLambda1(r14), null);
            r17.updateRememberedValue(r20);
            r12 = r20;
        L42:
            ContextualFlowColumnOverflow r21 = (ContextualFlowColumnOverflow) r12;
            ComposerKt.sourceInformationMarkerEnd(r17);
            if (ComposerKt.isTraceInProgress() == false) goto L45;
            ComposerKt.traceEventEnd();
        L45:
            ComposerKt.sourceInformationMarkerEnd(r17);
            return r21;
        L40:
            if (r12 != Composer.Companion.getEmpty()) goto L42;
        L34:
            if ((r18 & 48) == 32) goto L37;
            r4 = false;
        L26:
            if ((r18 & 6) == 4) goto L27;
            r10 = false;
        L18:
            if ((r18 & 384) == 256) goto L19;
            r6 = false;
            goto L21
        L9:
            r2 = r16;
            goto L11
        L5:
            r7 = r15;
            goto L7
        }

        private static final Function2 expandOrCollapseIndicator__jt2gSs$lambda$4$lambda$2(final Function3 r1, final FlowLayoutOverflowState r2) {
            return ComposableLambdaKt.composableLambdaInstance(494662780, true, new ContextualFlowColumnOverflow$Companion$expandOrCollapseIndicator$1$seeMoreGetter$1$1(r2, r1));
        }

        private static final Function2 expandOrCollapseIndicator__jt2gSs$lambda$4$lambda$3(final Function3 r1, final FlowLayoutOverflowState r2) {
            return ComposableLambdaKt.composableLambdaInstance(1829455235, true, new ContextualFlowColumnOverflow$Companion$expandOrCollapseIndicator$1$collapseGetter$1$1(r2, r1));
        }
    }

    public /* synthetic */ ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType r1, int r2, int r3, Function1 r4, Function1 r5, DefaultConstructorMarker r6) {
        this(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ ContextualFlowColumnOverflow access$getClip$cp() {
        return Clip;
    }

    public static final /* synthetic */ ContextualFlowColumnOverflow access$getVisible$cp() {
        return Visible;
    }

    /* synthetic */ ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType r2, int r3, int r4, Function1 r5, Function1 r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r4 = 0;
    L9:
        if ((r7 & 8) == 0) goto L12;
        r5 = null;
    L12:
        if ((r7 & 16) == 0) goto L14;
        r6 = null;
    L14:
        this(r2, r3, r4, r5, r6);
    }

    private ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType r8, int r9, int r10, Function1<? super FlowLayoutOverflowState, ? extends Function2<? super Composer, ? super Integer, Unit>> r11, Function1<? super FlowLayoutOverflowState, ? extends Function2<? super Composer, ? super Integer, Unit>> r12) {
        super(r8, r9, r10, r11, r12, null);
    }

    static {
        Companion = new Companion(null);
        int r4 = 0;
        int r5 = 0;
        Function1 r6 = null;
        Function1 r7 = null;
        Visible = new ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType.Visible, r4, r5, r6, r7, 30, null);
        int r8 = 0;
        Function1 r9 = null;
        Clip = new ContextualFlowColumnOverflow(FlowLayoutOverflow.OverflowType.Clip, r5, r8, r7, r9, 30, null);
    }
}
