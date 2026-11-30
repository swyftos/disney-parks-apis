package androidx.compose.foundation.layout;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u008e\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f21\u0010\u0010\u001a-\u0012\u0004\u0012\u00020\u0012\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001a\u008e\u0001\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u001d21\u0010\u0010\u001a-\u0012\u0004\u0012\u00020\u001e\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u001f\u001a\u00ad\u0001\u0010 \u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010'\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010)¢\u0006\u0002\b\u00160(2;\u0010*\u001a7\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110+¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0016H\u0001¢\u0006\u0002\u0010-\u001a\u00ad\u0001\u0010.\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010'\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010)¢\u0006\u0002\b\u00160(2;\u0010*\u001a7\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110+¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0016H\u0001¢\u0006\u0002\u0010/¨\u00060"}, d2 = {"ContextualFlowRow", "", "itemCount", "", "modifier", "Landroidx/compose/ui/Modifier;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "itemVerticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "maxItemsInEachRow", "maxLines", "overflow", "Landroidx/compose/foundation/layout/ContextualFlowRowOverflow;", "content", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/ContextualFlowRowScope;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "index", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;IILandroidx/compose/foundation/layout/ContextualFlowRowOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "ContextualFlowColumn", "itemHorizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "maxItemsInEachColumn", "Landroidx/compose/foundation/layout/ContextualFlowColumnOverflow;", "Landroidx/compose/foundation/layout/ContextualFlowColumnScope;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;IILandroidx/compose/foundation/layout/ContextualFlowColumnOverflow;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "contextualRowMeasurementHelper", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "maxItemsInMainAxis", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "overflowComposables", "", "Lkotlin/Function0;", "getComposable", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "contextualColumnMeasureHelper", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextualFlowLayoutKt {
    public static /* synthetic */ Unit $r8$lambda$HjcRqQH730wQaUEs5n0Sv5tzAlk(int r0, Modifier r1, Arrangement.Horizontal r2, Arrangement.Vertical r3, Alignment.Vertical r4, int r5, int r6, ContextualFlowRowOverflow r7, Function4 r8, int r9, int r10, Composer r11, int r12) {
        return ContextualFlowRow$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    /* JADX INFO: renamed from: $r8$lambda$dW8AeGE-jNQ4NJGivmCNudLCfHc, reason: not valid java name */
    public static /* synthetic */ Unit m900$r8$lambda$dW8AeGEjNQ4NJGivmCNudLCfHc(int r0, Modifier r1, Arrangement.Vertical r2, Arrangement.Horizontal r3, Alignment.Horizontal r4, int r5, int r6, ContextualFlowColumnOverflow r7, Function4 r8, int r9, int r10, Composer r11, int r12) {
        return ContextualFlowColumn$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    private static final Unit ContextualFlowColumn$lambda$5(int r13, Modifier r14, Arrangement.Vertical r15, Arrangement.Horizontal r16, Alignment.Horizontal r17, int r18, int r19, ContextualFlowColumnOverflow r20, Function4 r21, int r22, int r23, Composer r24, int r25) {
        ContextualFlowColumn(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit ContextualFlowRow$lambda$2(int r13, Modifier r14, Arrangement.Horizontal r15, Arrangement.Vertical r16, Alignment.Vertical r17, int r18, int r19, ContextualFlowRowOverflow r20, Function4 r21, int r22, int r23, Composer r24, int r25) {
        ContextualFlowRow(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    @Deprecated(message = "ContextualFlowLayouts are no longer maintained")
    public static final void ContextualFlowRow(final int r24, Modifier r25, Arrangement.Horizontal r26, Arrangement.Vertical r27, Alignment.Vertical r28, int r29, int r30, ContextualFlowRowOverflow r31, final Function4<? super ContextualFlowRowScope, ? super Integer, ? super Composer, ? super Integer, Unit> r32, Composer r33, final int r34, final int r35) {
        Composer r1 = r33.startRestartGroup(-294153140);
        ComposerKt.sourceInformation(r1, "C(ContextualFlowRow)N(itemCount,modifier,horizontalArrangement,verticalArrangement,itemVerticalAlignment,maxItemsInEachRow,maxLines,overflow,content)80@3819L53,82@3926L209,97@4434L336,88@4168L602,107@4775L68:ContextualFlowLayout.kt#2w3rfo");
        if ((r35 & 1) == 0) goto L6;
        int r3 = r34 | 6;
    L13:
        int r4 = r35 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r25;
    L24:
        int r6 = r35 & 4;
        if (r6 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        Arrangement.Horizontal r7 = r26;
    L35:
        int r8 = r35 & 8;
        if (r8 == 0) goto L39;
        r3 = r3 | 3072;
    L46:
        int r13 = r35 & 16;
        if (r13 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        Alignment.Vertical r14 = r28;
    L57:
        int r15 = r35 & 32;
        if (r15 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        int r17 = r35 & 64;
        if (r17 == 0) goto L71;
        r3 = r3 | 1572864;
    L77:
        int r0 = r35 & 128;
        if (r0 == 0) goto L81;
        r3 = r3 | 12582912;
    L88:
        if ((r35 & 256) == 0) goto L91;
        r3 = r3 | 100663296;
    L98:
        if ((38347923 & r3) == 38347922) goto L100;
        boolean r2 = true;
    L102:
        if (r1.shouldExecute(r2, r3 & 1) == false) goto L149;
        if (r4 == 0) goto L105;
        r5 = (Modifier) Modifier.Companion;
    L105:
        if (r6 == 0) goto L107;
        Arrangement.Horizontal r12 = Arrangement.INSTANCE.getStart();
    L108:
        if (r8 == 0) goto L110;
        Arrangement.Vertical r16 = Arrangement.INSTANCE.getTop();
        int r9 = r13;
    L111:
        if (r9 == 0) goto L114;
        r14 = Alignment.Companion.getTop();
    L114:
        if (r15 == 0) goto L116;
        int r18 = Integer.MAX_VALUE;
    L117:
        if (r17 == 0) goto L119;
        int r19 = Integer.MAX_VALUE;
    L121:
        if (r0 == 0) goto L123;
        ContextualFlowRowOverflow r10 = ContextualFlowRowOverflow.Companion.getClip();
    L125:
        if (ComposerKt.isTraceInProgress() == false) goto L127;
        ComposerKt.traceEventStart(-294153140, r3, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:79)");
    L127:
        ComposerKt.sourceInformationMarkerStart(r1, 786694049, "CC(remember):ContextualFlowLayout.kt#9igjgp");
        int r11 = 29360128 & r3;
        if (r11 != 8388608) goto L130;
        boolean r20 = true;
    L131:
        Object r21 = r1.rememberedValue();
        if (r20 == false) goto L134;
    L135:
        r21 = r10.createOverflowState$foundation_layout();
        r1.updateRememberedValue(r21);
    L136:
        FlowLayoutOverflowState r22 = (FlowLayoutOverflowState) r21;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, 786697629, "CC(remember):ContextualFlowLayout.kt#9igjgp");
        if (r11 != 8388608) goto L139;
        boolean r23 = true;
    L140:
        Object r36 = r1.rememberedValue();
        if (r23 == true) goto L144;
        Object r37 = r36;
        if (r36 == Composer.Companion.getEmpty()) goto L144;
    L145:
        ComposerKt.sourceInformationMarkerEnd(r1);
        int r38 = r3 >> 6;
        SubcomposeLayoutKt.SubcomposeLayout(r5, contextualRowMeasurementHelper(r12, r16, r14, r18, r19, r22, r24, (List) r37, ComposableLambdaKt.rememberComposableLambda(-1677845586, true, new ContextualFlowLayoutKt$ContextualFlowRow$measurePolicy$1(r32), r1, 54), r1, ((r38 & 57344) | (((((r38 & 14) | 100663296) | (r38 & 112)) | (r38 & 896)) | (r38 & 7168))) | ((r3 << 18) & 3670016)), r1, (r3 >> 3) & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L148;
        ComposerKt.traceEventEnd();
    L148:
        final ContextualFlowRowOverflow r39 = r10;
        final Arrangement.Horizontal r40 = r12;
        final Arrangement.Vertical r41 = r16;
        final int r42 = r18;
        final int r43 = r19;
    L150:
        final Modifier r44 = r5;
        final Alignment.Vertical r45 = r14;
        ScopeUpdateScope r110 = r1.endRestartGroup();
        if (r110 == null) goto L154;
        r110.updateScope(new ContextualFlowLayoutKt$$ExternalSyntheticLambda0(r24, r44, r40, r41, r45, r42, r43, r39, r32, r34, r35));
        return;
    L154:
        return;
    L144:
        ArrayList r46 = new ArrayList();
        r10.addOverflowComposables$foundation_layout(r22, r46);
        r1.updateRememberedValue(r46);
        r37 = r46;
        goto L145
    L139:
        r23 = false;
        goto L140
    L134:
        if (r21 != Composer.Companion.getEmpty()) goto L136;
    L130:
        r20 = false;
        goto L131
    L123:
        r10 = r31;
        goto L125
    L119:
        r19 = r30;
        goto L121
    L116:
        r18 = r29;
        goto L117
    L110:
        r9 = r13;
        r16 = r27;
        goto L111
    L107:
        r12 = r7;
        goto L108
    L149:
        r1.skipToGroupEnd();
        r41 = r27;
        r42 = r29;
        r39 = r31;
        r40 = r7;
        r43 = r30;
        goto L150
    L100:
        r2 = false;
        goto L102
    L91:
        if ((r34 & 100663296) != 0) goto L98;
        if (r1.changedInstance(r32) == false) goto L95;
        int r47 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r3 = r3 | r47;
        goto L98
    L95:
        r47 = 33554432;
        goto L96
    L81:
        if ((r34 & 12582912) != 0) goto L88;
        if (r1.changed(r31) == false) goto L85;
        int r111 = 8388608;
    L86:
        r3 = r3 | r111;
        goto L88
    L85:
        r111 = 4194304;
        goto L86
    L71:
        if ((r34 & 1572864) != 0) goto L77;
        if (r1.changed(r30) == false) goto L75;
        int r112 = 1048576;
    L76:
        r3 = r3 | r112;
        goto L77
    L75:
        r112 = 524288;
        goto L76
    L61:
        if ((r34 & 196608) != 0) goto L67;
        if (r1.changed(r29) == false) goto L65;
        int r113 = 131072;
    L66:
        r3 = r3 | r113;
        goto L67
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r34 & 24576) != 0) goto L56;
        r14 = r28;
        if (r1.changed(r14) == false) goto L54;
        int r114 = 16384;
    L55:
        r3 = r3 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r34 & 3072) != 0) goto L46;
        if (r1.changed(r27) == false) goto L43;
        int r115 = 2048;
    L44:
        r3 = r3 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L28:
        if ((r34 & 384) != 0) goto L34;
        r7 = r26;
        if (r1.changed(r7) == false) goto L32;
        int r48 = 256;
    L33:
        r3 = r3 | r48;
        goto L35
    L32:
        r48 = 128;
        goto L33
    L17:
        if ((r34 & 48) != 0) goto L23;
        r5 = r25;
        if (r1.changed(r5) == false) goto L21;
        int r49 = 32;
    L22:
        r3 = r3 | r49;
        goto L24
    L21:
        r49 = 16;
        goto L22
    L6:
        if ((r34 & 6) == 0) goto L8;
        r3 = r34;
        goto L13
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r50 = 4;
    L11:
        r3 = r50 | r34;
        goto L13
    L10:
        r50 = 2;
        goto L11
    }

    @Deprecated(message = "ContextualFlowLayouts are no longer maintained")
    public static final void ContextualFlowColumn(final int r24, Modifier r25, Arrangement.Vertical r26, Arrangement.Horizontal r27, Alignment.Horizontal r28, int r29, int r30, ContextualFlowColumnOverflow r31, final Function4<? super ContextualFlowColumnScope, ? super Integer, ? super Composer, ? super Integer, Unit> r32, Composer r33, final int r34, final int r35) {
        Composer r1 = r33.startRestartGroup(1986851536);
        ComposerKt.sourceInformation(r1, "C(ContextualFlowColumn)N(itemCount,modifier,verticalArrangement,horizontalArrangement,itemHorizontalAlignment,maxItemsInEachColumn,maxLines,overflow,content)155@7415L53,157@7522L209,172@8034L339,163@7764L609,183@8379L68:ContextualFlowLayout.kt#2w3rfo");
        if ((r35 & 1) == 0) goto L6;
        int r3 = r34 | 6;
    L13:
        int r4 = r35 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r25;
    L24:
        int r6 = r35 & 4;
        if (r6 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        Arrangement.Vertical r7 = r26;
    L35:
        int r8 = r35 & 8;
        if (r8 == 0) goto L39;
        r3 = r3 | 3072;
    L46:
        int r13 = r35 & 16;
        if (r13 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        Alignment.Horizontal r14 = r28;
    L57:
        int r15 = r35 & 32;
        if (r15 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        int r17 = r35 & 64;
        if (r17 == 0) goto L71;
        r3 = r3 | 1572864;
    L77:
        int r0 = r35 & 128;
        if (r0 == 0) goto L81;
        r3 = r3 | 12582912;
    L88:
        if ((r35 & 256) == 0) goto L91;
        r3 = r3 | 100663296;
    L98:
        if ((38347923 & r3) == 38347922) goto L100;
        boolean r2 = true;
    L102:
        if (r1.shouldExecute(r2, r3 & 1) == false) goto L149;
        if (r4 == 0) goto L105;
        r5 = (Modifier) Modifier.Companion;
    L105:
        if (r6 == 0) goto L107;
        Arrangement.Vertical r12 = Arrangement.INSTANCE.getTop();
    L108:
        if (r8 == 0) goto L110;
        Arrangement.Horizontal r16 = Arrangement.INSTANCE.getStart();
        int r9 = r13;
    L111:
        if (r9 == 0) goto L114;
        r14 = Alignment.Companion.getStart();
    L114:
        if (r15 == 0) goto L116;
        int r18 = Integer.MAX_VALUE;
    L117:
        if (r17 == 0) goto L119;
        int r19 = Integer.MAX_VALUE;
    L121:
        if (r0 == 0) goto L123;
        ContextualFlowColumnOverflow r10 = ContextualFlowColumnOverflow.Companion.getClip();
    L125:
        if (ComposerKt.isTraceInProgress() == false) goto L127;
        ComposerKt.traceEventStart(1986851536, r3, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:154)");
    L127:
        ComposerKt.sourceInformationMarkerStart(r1, -1896099899, "CC(remember):ContextualFlowLayout.kt#9igjgp");
        int r11 = 29360128 & r3;
        if (r11 != 8388608) goto L130;
        boolean r20 = true;
    L131:
        Object r21 = r1.rememberedValue();
        if (r20 == false) goto L134;
    L135:
        r21 = r10.createOverflowState$foundation_layout();
        r1.updateRememberedValue(r21);
    L136:
        FlowLayoutOverflowState r22 = (FlowLayoutOverflowState) r21;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, -1896096319, "CC(remember):ContextualFlowLayout.kt#9igjgp");
        if (r11 != 8388608) goto L139;
        boolean r23 = true;
    L140:
        Object r36 = r1.rememberedValue();
        if (r23 == true) goto L144;
        Object r37 = r36;
        if (r36 == Composer.Companion.getEmpty()) goto L144;
    L145:
        ComposerKt.sourceInformationMarkerEnd(r1);
        int r38 = r3 >> 6;
        SubcomposeLayoutKt.SubcomposeLayout(r5, contextualColumnMeasureHelper(r12, r16, r14, r18, r19, r22, r24, (List) r37, ComposableLambdaKt.rememberComposableLambda(620176540, true, new ContextualFlowLayoutKt$ContextualFlowColumn$measurePolicy$1(r32), r1, 54), r1, ((r38 & 57344) | (((((r38 & 14) | 100663296) | (r38 & 112)) | (r38 & 896)) | (r38 & 7168))) | ((r3 << 18) & 3670016)), r1, (r3 >> 3) & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L148;
        ComposerKt.traceEventEnd();
    L148:
        final ContextualFlowColumnOverflow r39 = r10;
        final Arrangement.Vertical r40 = r12;
        final Arrangement.Horizontal r41 = r16;
        final int r42 = r18;
        final int r43 = r19;
    L150:
        final Modifier r44 = r5;
        final Alignment.Horizontal r45 = r14;
        ScopeUpdateScope r110 = r1.endRestartGroup();
        if (r110 == null) goto L154;
        r110.updateScope(new ContextualFlowLayoutKt$$ExternalSyntheticLambda1(r24, r44, r40, r41, r45, r42, r43, r39, r32, r34, r35));
        return;
    L154:
        return;
    L144:
        ArrayList r46 = new ArrayList();
        r10.addOverflowComposables$foundation_layout(r22, r46);
        r1.updateRememberedValue(r46);
        r37 = r46;
        goto L145
    L139:
        r23 = false;
        goto L140
    L134:
        if (r21 != Composer.Companion.getEmpty()) goto L136;
    L130:
        r20 = false;
        goto L131
    L123:
        r10 = r31;
        goto L125
    L119:
        r19 = r30;
        goto L121
    L116:
        r18 = r29;
        goto L117
    L110:
        r9 = r13;
        r16 = r27;
        goto L111
    L107:
        r12 = r7;
        goto L108
    L149:
        r1.skipToGroupEnd();
        r41 = r27;
        r42 = r29;
        r39 = r31;
        r40 = r7;
        r43 = r30;
        goto L150
    L100:
        r2 = false;
        goto L102
    L91:
        if ((r34 & 100663296) != 0) goto L98;
        if (r1.changedInstance(r32) == false) goto L95;
        int r47 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r3 = r3 | r47;
        goto L98
    L95:
        r47 = 33554432;
        goto L96
    L81:
        if ((r34 & 12582912) != 0) goto L88;
        if (r1.changed(r31) == false) goto L85;
        int r111 = 8388608;
    L86:
        r3 = r3 | r111;
        goto L88
    L85:
        r111 = 4194304;
        goto L86
    L71:
        if ((r34 & 1572864) != 0) goto L77;
        if (r1.changed(r30) == false) goto L75;
        int r112 = 1048576;
    L76:
        r3 = r3 | r112;
        goto L77
    L75:
        r112 = 524288;
        goto L76
    L61:
        if ((r34 & 196608) != 0) goto L67;
        if (r1.changed(r29) == false) goto L65;
        int r113 = 131072;
    L66:
        r3 = r3 | r113;
        goto L67
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r34 & 24576) != 0) goto L56;
        r14 = r28;
        if (r1.changed(r14) == false) goto L54;
        int r114 = 16384;
    L55:
        r3 = r3 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r34 & 3072) != 0) goto L46;
        if (r1.changed(r27) == false) goto L43;
        int r115 = 2048;
    L44:
        r3 = r3 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L28:
        if ((r34 & 384) != 0) goto L34;
        r7 = r26;
        if (r1.changed(r7) == false) goto L32;
        int r48 = 256;
    L33:
        r3 = r3 | r48;
        goto L35
    L32:
        r48 = 128;
        goto L33
    L17:
        if ((r34 & 48) != 0) goto L23;
        r5 = r25;
        if (r1.changed(r5) == false) goto L21;
        int r49 = 32;
    L22:
        r3 = r3 | r49;
        goto L24
    L21:
        r49 = 16;
        goto L22
    L6:
        if ((r34 & 6) == 0) goto L8;
        r3 = r34;
        goto L13
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r50 = 4;
    L11:
        r3 = r50 | r34;
        goto L13
    L10:
        r50 = 2;
        goto L11
    }

    public static final Function2<SubcomposeMeasureScope, Constraints, MeasureResult> contextualRowMeasurementHelper(Arrangement.Horizontal r21, Arrangement.Vertical r22, Alignment.Vertical r23, int r24, int r25, FlowLayoutOverflowState r26, int r27, List<? extends Function2<? super Composer, ? super Integer, Unit>> r28, Function4<? super Integer, ? super FlowLineInfo, ? super Composer, ? super Integer, Unit> r29, Composer r30, int r31) {
        ComposerKt.sourceInformationMarkerStart(r30, 962906403, "C(contextualRowMeasurementHelper)N(horizontalArrangement,verticalArrangement,itemVerticalAlignment,maxItemsInMainAxis,maxLines,overflowState,itemCount,overflowComposables,getComposable)385@16647L971:ContextualFlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(962906403, r31, -1, "androidx.compose.foundation.layout.contextualRowMeasurementHelper (ContextualFlowLayout.kt:384)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r30, 1935102030, "CC(remember):ContextualFlowLayout.kt#9igjgp");
        boolean r5 = false;
        if (((r31 & 14) ^ 6) <= 4) goto L10;
        if (r30.changed(r21) == false) goto L10;
    L11:
        boolean r3 = true;
    L14:
        if (((r31 & 112) ^ 48) <= 32) goto L18;
        if (r30.changed(r22) == false) goto L18;
    L19:
        boolean r4 = true;
    L21:
        boolean r6 = r3 | r4;
        if (((r31 & 896) ^ 384) <= 256) goto L26;
        if (r30.changed(r23) == false) goto L26;
    L27:
        boolean r7 = true;
    L29:
        boolean r8 = r6 | r7;
        if (((r31 & 7168) ^ 3072) <= 2048) goto L34;
        int r9 = r24;
        if (r30.changed(r9) == false) goto L36;
    L37:
        boolean r10 = true;
    L39:
        boolean r11 = r8 | r10;
        if (((57344 & r31) ^ 24576) <= 16384) goto L44;
        if (r30.changed(r25) == false) goto L44;
    L45:
        boolean r12 = true;
    L47:
        boolean r13 = (r11 | r12) | r30.changed(r26);
        if (((3670016 & r31) ^ 1572864) <= 1048576) goto L52;
        if (r30.changed(r27) == false) goto L52;
    L53:
        boolean r14 = true;
    L55:
        boolean r15 = r13 | r14;
        if (((234881024 & r31) ^ 100663296) <= 67108864) goto L62;
        if (r30.changed(r29) == false) goto L62;
    L63:
        r5 = true;
    L64:
        boolean r2 = r15 | r5;
        Object r16 = r30.rememberedValue();
        if (r2 == false) goto L67;
    L68:
        r16 = new FlowMeasureLazyPolicy(true, r21, r22, r21.mo860getSpacingD9Ej5fM(), CrossAxisAlignment.Companion.vertical$foundation_layout(r23), r22.mo860getSpacingD9Ej5fM(), r27, r25, r9, r26, r28, r29, null).getMeasurePolicy();
        r30.updateRememberedValue(r16);
    L69:
        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> r17 = (Function2) r16;
        ComposerKt.sourceInformationMarkerEnd(r30);
        if (ComposerKt.isTraceInProgress() == false) goto L72;
        ComposerKt.traceEventEnd();
    L72:
        ComposerKt.sourceInformationMarkerEnd(r30);
        return r17;
    L67:
        if (r16 != Composer.Companion.getEmpty()) goto L69;
    L62:
        if ((r31 & 100663296) != 67108864) goto L64;
    L52:
        if ((r31 & 1572864) == 1048576) goto L53;
        r14 = false;
    L44:
        if ((r31 & 24576) == 16384) goto L45;
        r12 = false;
    L36:
        if ((r31 & 3072) == 2048) goto L37;
        r10 = false;
        goto L39
    L34:
        r9 = r24;
    L26:
        if ((r31 & 384) == 256) goto L27;
        r7 = false;
    L18:
        if ((r31 & 48) == 32) goto L19;
        r4 = false;
    L10:
        if ((r31 & 6) == 4) goto L11;
        r3 = false;
        goto L14
    }

    public static final Function2<SubcomposeMeasureScope, Constraints, MeasureResult> contextualColumnMeasureHelper(Arrangement.Vertical r21, Arrangement.Horizontal r22, Alignment.Horizontal r23, int r24, int r25, FlowLayoutOverflowState r26, int r27, List<? extends Function2<? super Composer, ? super Integer, Unit>> r28, Function4<? super Integer, ? super FlowLineInfo, ? super Composer, ? super Integer, Unit> r29, Composer r30, int r31) {
        ComposerKt.sourceInformationMarkerStart(r30, -676633639, "C(contextualColumnMeasureHelper)N(verticalArrangement,horizontalArrangement,itemHorizontalAlignment,maxItemsInMainAxis,maxLines,overflowState,itemCount,overflowComposables,getComposable)425@18138L978:ContextualFlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-676633639, r31, -1, "androidx.compose.foundation.layout.contextualColumnMeasureHelper (ContextualFlowLayout.kt:424)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r30, -1704847893, "CC(remember):ContextualFlowLayout.kt#9igjgp");
        boolean r5 = false;
        if (((r31 & 14) ^ 6) <= 4) goto L10;
        if (r30.changed(r21) == false) goto L10;
    L11:
        boolean r3 = true;
    L14:
        if (((r31 & 112) ^ 48) <= 32) goto L18;
        if (r30.changed(r22) == false) goto L18;
    L19:
        boolean r4 = true;
    L21:
        boolean r6 = r3 | r4;
        if (((r31 & 896) ^ 384) <= 256) goto L26;
        if (r30.changed(r23) == false) goto L26;
    L27:
        boolean r7 = true;
    L29:
        boolean r8 = r6 | r7;
        if (((r31 & 7168) ^ 3072) <= 2048) goto L34;
        int r9 = r24;
        if (r30.changed(r9) == false) goto L36;
    L37:
        boolean r10 = true;
    L39:
        boolean r11 = r8 | r10;
        if (((57344 & r31) ^ 24576) <= 16384) goto L44;
        if (r30.changed(r25) == false) goto L44;
    L45:
        boolean r12 = true;
    L47:
        boolean r13 = (r11 | r12) | r30.changed(r26);
        if (((3670016 & r31) ^ 1572864) <= 1048576) goto L52;
        if (r30.changed(r27) == false) goto L52;
    L53:
        boolean r14 = true;
    L55:
        boolean r15 = r13 | r14;
        if (((234881024 & r31) ^ 100663296) <= 67108864) goto L62;
        if (r30.changed(r29) == false) goto L62;
    L63:
        r5 = true;
    L64:
        boolean r2 = r15 | r5;
        Object r16 = r30.rememberedValue();
        if (r2 == false) goto L67;
    L68:
        r16 = new FlowMeasureLazyPolicy(false, r22, r21, r21.mo860getSpacingD9Ej5fM(), CrossAxisAlignment.Companion.horizontal$foundation_layout(r23), r22.mo860getSpacingD9Ej5fM(), r27, r25, r9, r26, r28, r29, null).getMeasurePolicy();
        r30.updateRememberedValue(r16);
    L69:
        Function2<SubcomposeMeasureScope, Constraints, MeasureResult> r17 = (Function2) r16;
        ComposerKt.sourceInformationMarkerEnd(r30);
        if (ComposerKt.isTraceInProgress() == false) goto L72;
        ComposerKt.traceEventEnd();
    L72:
        ComposerKt.sourceInformationMarkerEnd(r30);
        return r17;
    L67:
        if (r16 != Composer.Companion.getEmpty()) goto L69;
    L62:
        if ((r31 & 100663296) != 67108864) goto L64;
    L52:
        if ((r31 & 1572864) == 1048576) goto L53;
        r14 = false;
    L44:
        if ((r31 & 24576) == 16384) goto L45;
        r12 = false;
    L36:
        if ((r31 & 3072) == 2048) goto L37;
        r10 = false;
        goto L39
    L34:
        r9 = r24;
    L26:
        if ((r31 & 384) == 256) goto L27;
        r7 = false;
    L18:
        if ((r31 & 48) == 32) goto L19;
        r4 = false;
    L10:
        if ((r31 & 6) == 4) goto L11;
        r3 = false;
        goto L14
    }
}
