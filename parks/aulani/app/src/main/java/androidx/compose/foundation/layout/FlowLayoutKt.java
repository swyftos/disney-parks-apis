package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aq\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001ag\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0015\u001aq\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u001a2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u001c\u001ag\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010!\u001a=\u0010\"\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010&\u001a%\u0010'\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010(\u001a=\u0010)\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\u0010*\u001aT\u0010+\u001a\u00020\u000b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2#\u0010/\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b00¢\u0006\u0002\b\u00132\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0082\b\u001a\u0091\u0001\u00103\u001a\u00020\u000b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2#\u0010/\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b00¢\u0006\u0002\b\u00132#\u00104\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b00¢\u0006\u0002\b\u00132\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020%H\u0082\b\u001a[\u00106\u001a\u0002072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020%H\u0002¢\u0006\u0002\u0010<\u001a\u0096\u0001\u00106\u001a\u0002072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2#\u0010/\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b00¢\u0006\u0002\b\u00132#\u00104\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b00¢\u0006\u0002\b\u00132\u0006\u0010;\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020%H\u0082\b¢\u0006\u0002\u0010=\u001aY\u0010>\u001a\u00020?*\u00020@2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0D2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020J2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020%H\u0000¢\u0006\u0004\bK\u0010L\u001a\u001e\u0010M\u001a\u0004\u0018\u00010E*\b\u0012\u0004\u0012\u00020E0D2\b\u0010N\u001a\u0004\u0018\u00010OH\u0002\u001a\u001c\u0010P\u001a\u00020\u000b*\u00020.2\u0006\u0010Q\u001a\u00020R2\u0006\u00104\u001a\u00020\u000bH\u0000\u001a\u001c\u0010S\u001a\u00020\u000b*\u00020.2\u0006\u0010Q\u001a\u00020R2\u0006\u0010/\u001a\u00020\u000bH\u0000\u001a9\u0010Z\u001a\u000207*\u00020E2\u0006\u0010A\u001a\u00020B2\u0006\u0010I\u001a\u00020[2\u0014\u0010\\\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010]\u0012\u0004\u0012\u00020\u00010\u0010H\u0000¢\u0006\u0004\b^\u0010_\u001aQ\u0010`\u001a\u00020?*\u00020@2\u0006\u0010I\u001a\u00020J2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u000b2\u0006\u0010:\u001a\u0002092\f\u0010c\u001a\b\u0012\u0004\u0012\u00020?0d2\u0006\u0010e\u001a\u00020B2\u0006\u0010f\u001a\u000209H\u0000¢\u0006\u0004\bg\u0010h\"\u0014\u0010T\u001a\u00020UX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010W\"\u0014\u0010X\u001a\u00020UX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010W¨\u0006i"}, d2 = {"FlowRow", "", "modifier", "Landroidx/compose/ui/Modifier;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "itemVerticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "maxItemsInEachRow", "", "maxLines", "overflow", "Landroidx/compose/foundation/layout/FlowRowOverflow;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/FlowRowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;IILandroidx/compose/foundation/layout/FlowRowOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FlowColumn", "itemHorizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "maxItemsInEachColumn", "Landroidx/compose/foundation/layout/FlowColumnOverflow;", "Landroidx/compose/foundation/layout/FlowColumnScope;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;IILandroidx/compose/foundation/layout/FlowColumnOverflow;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "rowMeasurementHelper", "Landroidx/compose/ui/layout/MeasurePolicy;", "maxItemsInMainAxis", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "rowMeasurementMultiContentHelper", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "overflowState", "Landroidx/compose/foundation/layout/FlowLayoutOverflowState;", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "columnMeasurementHelper", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "columnMeasurementMultiContentHelper", "(Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Horizontal;IILandroidx/compose/foundation/layout/FlowLayoutOverflowState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "maxIntrinsicMainAxisSize", "children", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "mainAxisSize", "Lkotlin/Function3;", "crossAxisAvailable", "mainAxisSpacing", "minIntrinsicMainAxisSize", "crossAxisSize", "crossAxisSpacing", "intrinsicCrossAxisSize", "Landroidx/collection/IntIntPair;", "mainAxisSizes", "", "crossAxisSizes", "mainAxisAvailable", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)J", "breakDownItems", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurePolicy", "Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "measurablesIterator", "", "Landroidx/compose/ui/layout/Measurable;", "mainAxisSpacingDp", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacingDp", "constraints", "Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "breakDownItems-di9J0FM", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/FlowLayoutOverflowState;)Landroidx/compose/ui/layout/MeasureResult;", "safeNext", "info", "Landroidx/compose/foundation/layout/FlowLineInfo;", "mainAxisMin", "isHorizontal", "", "crossAxisMin", "CROSS_AXIS_ALIGNMENT_TOP", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCROSS_AXIS_ALIGNMENT_TOP", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "CROSS_AXIS_ALIGNMENT_START", "getCROSS_AXIS_ALIGNMENT_START", "measureAndCache", "Landroidx/compose/ui/unit/Constraints;", "storePlaceable", "Landroidx/compose/ui/layout/Placeable;", "measureAndCache-rqJ1uqs", "(Landroidx/compose/ui/layout/Measurable;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;JLkotlin/jvm/functions/Function1;)J", "placeHelper", "mainAxisTotalSize", "crossAxisTotalSize", "items", "Landroidx/compose/runtime/collection/MutableVector;", "measureHelper", "outPosition", "placeHelper-BmaY500", "(Landroidx/compose/ui/layout/MeasureScope;JII[ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;[I)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FlowLayoutKt {
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_START = null;
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP = null;

    public static /* synthetic */ Unit $r8$lambda$0u4EJtbyfnq3b5Dz0VTfxGjs8jk(Modifier r0, Arrangement.Vertical r1, Arrangement.Horizontal r2, Alignment.Horizontal r3, int r4, int r5, Function3 r6, int r7, int r8, Composer r9, int r10) {
        return FlowColumn$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: $r8$lambda$Hu1G-sK1KUcfJKEPUB8cRovXhOg, reason: not valid java name */
    public static /* synthetic */ Unit m920$r8$lambda$Hu1GsK1KUcfJKEPUB8cRovXhOg(Modifier r0, Arrangement.Vertical r1, Arrangement.Horizontal r2, Alignment.Horizontal r3, int r4, int r5, FlowColumnOverflow r6, Function3 r7, int r8, int r9, Composer r10, int r11) {
        return FlowColumn$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$LqZ5igjYqroFqDu0waSg9wIfU_s(Modifier r0, Arrangement.Horizontal r1, Arrangement.Vertical r2, Alignment.Vertical r3, int r4, int r5, Function3 r6, int r7, int r8, Composer r9, int r10) {
        return FlowRow$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: $r8$lambda$ndFeVDQ8VglvdwWkW0xVF6sX-XM, reason: not valid java name */
    public static /* synthetic */ Unit m921$r8$lambda$ndFeVDQ8VglvdwWkW0xVF6sXXM(Ref.ObjectRef r0, Placeable r1) {
        return breakDownItems_di9J0FM$lambda$23$lambda$22(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$ow-YWdhhxixBL8gQU-B4GO6cvVw, reason: not valid java name */
    public static /* synthetic */ Unit m922$r8$lambda$owYWdhhxixBL8gQUB4GO6cvVw(Ref.ObjectRef r0, Placeable r1) {
        return breakDownItems_di9J0FM$lambda$20$lambda$19(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$qWF5eJd9wzFya6XJAcvGNseWixU(MutableVector r0, Placeable.PlacementScope r1) {
        return placeHelper_BmaY500$lambda$30(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$uViAsG_5Vhlryk0CRnGsNm5yzuI(Modifier r0, Arrangement.Horizontal r1, Arrangement.Vertical r2, Alignment.Vertical r3, int r4, int r5, FlowRowOverflow r6, Function3 r7, int r8, int r9, Composer r10, int r11) {
        return FlowRow$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final Unit FlowColumn$lambda$6(Modifier r12, Arrangement.Vertical r13, Arrangement.Horizontal r14, Alignment.Horizontal r15, int r16, int r17, FlowColumnOverflow r18, Function3 r19, int r20, int r21, Composer r22, int r23) {
        FlowColumn(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit FlowColumn$lambda$7(Modifier r11, Arrangement.Vertical r12, Arrangement.Horizontal r13, Alignment.Horizontal r14, int r15, int r16, Function3 r17, int r18, int r19, Composer r20, int r21) {
        FlowColumn(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit FlowRow$lambda$2(Modifier r12, Arrangement.Horizontal r13, Arrangement.Vertical r14, Alignment.Vertical r15, int r16, int r17, FlowRowOverflow r18, Function3 r19, int r20, int r21, Composer r22, int r23) {
        FlowRow(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit FlowRow$lambda$3(Modifier r11, Arrangement.Horizontal r12, Arrangement.Vertical r13, Alignment.Vertical r14, int r15, int r16, Function3 r17, int r18, int r19, Composer r20, int r21) {
        FlowRow(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$intrinsicCrossAxisSize(List r0, int[] r1, int[] r2, int r3, int r4, int r5, int r6, int r7, FlowLayoutOverflowState r8) {
        return intrinsicCrossAxisSize(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    @Deprecated(message = "The overflow parameter has been deprecated")
    public static final void FlowRow(Modifier r24, Arrangement.Horizontal r25, Arrangement.Vertical r26, Alignment.Vertical r27, int r28, int r29, FlowRowOverflow r30, final Function3<? super FlowRowScope, ? super Composer, ? super Integer, Unit> r31, Composer r32, final int r33, final int r34) {
        Composer r1 = r32.startRestartGroup(-1956591841);
        ComposerKt.sourceInformation(r1, "C(FlowRow)N(modifier,horizontalArrangement,verticalArrangement,itemVerticalAlignment,maxItemsInEachRow,maxLines,overflow,content)100@4511L53,102@4597L226,111@4877L291,118@5174L75:FlowLayout.kt#2w3rfo");
        int r2 = r34 & 1;
        if (r2 == 0) goto L6;
        int r4 = r33 | 6;
    L13:
        int r5 = r34 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Arrangement.Horizontal r6 = r25;
    L24:
        int r7 = r34 & 4;
        if (r7 == 0) goto L28;
        r4 = r4 | 384;
    L35:
        int r12 = r34 & 8;
        if (r12 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        Alignment.Vertical r13 = r27;
    L46:
        int r14 = r34 & 16;
        if (r14 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        int r15 = r28;
    L57:
        int r16 = r34 & 32;
        if (r16 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        int r18 = r34 & 64;
        if (r18 == 0) goto L71;
        r4 = r4 | 1572864;
    L78:
        if ((r34 & 128) == 0) goto L81;
        r4 = r4 | 12582912;
    L88:
        if ((r4 & 4793491) == 4793490) goto L90;
        boolean r0 = true;
    L92:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L164;
        if (r2 == 0) goto L95;
        Modifier r3 = (Modifier) Modifier.Companion;
    L96:
        if (r5 == 0) goto L98;
        Arrangement.Horizontal r11 = Arrangement.INSTANCE.getStart();
    L99:
        if (r7 == 0) goto L101;
        Arrangement.Vertical r17 = Arrangement.INSTANCE.getTop();
        int r8 = r12;
    L102:
        if (r8 == 0) goto L105;
        r13 = Alignment.Companion.getTop();
    L105:
        if (r14 == 0) goto L107;
        int r19 = Integer.MAX_VALUE;
    L108:
        if (r16 == 0) goto L110;
        int r110 = Integer.MAX_VALUE;
    L111:
        if (r18 == 0) goto L113;
        FlowRowOverflow r9 = FlowRowOverflow.Companion.getClip();
    L115:
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventStart(-1956591841, r4, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
    L117:
        ComposerKt.sourceInformationMarkerStart(r1, 910934132, "CC(remember):FlowLayout.kt#9igjgp");
        int r10 = 3670016 & r4;
        if (r10 != 1048576) goto L120;
        boolean r20 = true;
    L121:
        Object r21 = r1.rememberedValue();
        if (r20 == false) goto L124;
    L125:
        r21 = r9.createOverflowState$foundation_layout();
        r1.updateRememberedValue(r21);
    L126:
        FlowLayoutOverflowState r111 = (FlowLayoutOverflowState) r21;
        ComposerKt.sourceInformationMarkerEnd(r1);
        MultiContentMeasurePolicy r22 = rowMeasurementMultiContentHelper(r11, r17, r13, r19, r110, r111, r1, (r4 >> 3) & 65534);
        int r112 = r4;
        ComposerKt.sourceInformationMarkerStart(r1, 910946082, "CC(remember):FlowLayout.kt#9igjgp");
        if (r10 != 1048576) goto L129;
        boolean r23 = true;
    L131:
        if ((r112 & 29360128) != 8388608) goto L133;
        boolean r35 = true;
    L134:
        boolean r36 = r23 | r35;
        if ((r112 & 458752) != 131072) goto L137;
        boolean r37 = true;
    L138:
        boolean r38 = r36 | r37;
        Object r39 = r1.rememberedValue();
        if (r38 == true) goto L142;
        Object r40 = r39;
        if (r39 == Composer.Companion.getEmpty()) goto L142;
    L143:
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, 1399185516, "CC(Layout)P(!1,2)169@6976L62,166@6862L183:Layout.kt#80mrfh");
        Function2 r41 = LayoutKt.combineAsVirtualLayouts((List) r40);
        ComposerKt.sourceInformationMarkerStart(r1, 292529258, "CC(remember):Layout.kt#9igjgp");
        boolean r42 = r1.changed(r22);
        Object r43 = r1.rememberedValue();
        if (r42 == false) goto L146;
    L147:
        r43 = MultiContentMeasurePolicyKt.createMeasurePolicy(r22);
        r1.updateRememberedValue(r43);
    L148:
        MeasurePolicy r44 = (MeasurePolicy) r43;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r45 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r1, 0));
        CompositionLocalMap r46 = r1.getCurrentCompositionLocalMap();
        Modifier r47 = ComposedModifierKt.materializeModifier(r1, r3);
        Function0 r48 = ComposeUiNode.Companion.getConstructor();
        Modifier r113 = r3;
        ComposerKt.sourceInformationMarkerStart(r1, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L151;
        ComposablesKt.invalidApplier();
    L151:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L154;
        r1.createNode(r48);
    L155:
        Composer r49 = Updater.constructor-impl(r1);
        Updater.set-impl(r49, r44, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r49, r46, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r50 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r49.getInserting() == false) goto L158;
    L159:
        r49.updateRememberedValue(Integer.valueOf(r45));
        r49.apply(Integer.valueOf(r45), r50);
    L160:
        Updater.set-impl(r49, r47, ComposeUiNode.Companion.getSetModifier());
        r41.invoke(r1, 0);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L163;
        ComposerKt.traceEventEnd();
    L163:
        final FlowRowOverflow r51 = r9;
        Composer r114 = r1;
        final Arrangement.Horizontal r52 = r11;
        final Arrangement.Vertical r53 = r17;
        final int r54 = r19;
        final int r55 = r110;
        final Modifier r56 = r113;
    L165:
        final Alignment.Vertical r57 = r13;
        ScopeUpdateScope r115 = r114.endRestartGroup();
        if (r115 == null) goto L169;
        r115.updateScope(new FlowLayoutKt$$ExternalSyntheticLambda5(r56, r52, r53, r57, r54, r55, r51, r31, r33, r34));
        return;
    L169:
        return;
    L158:
        if (Intrinsics.areEqual(r49.rememberedValue(), Integer.valueOf(r45)) == true) goto L160;
    L154:
        r1.useNode();
        goto L155
    L146:
        if (r43 != Composer.Companion.getEmpty()) goto L148;
    L142:
        ArrayList r58 = new ArrayList();
        r58.add(ComposableLambdaKt.composableLambdaInstance(-1192950673, true, new FlowLayoutKt$FlowRow$list$1$1(r31)));
        r9.addOverflowComposables$foundation_layout(r111, r58);
        r1.updateRememberedValue(r58);
        r40 = r58;
        goto L143
    L137:
        r37 = false;
        goto L138
    L133:
        r35 = false;
        goto L134
    L129:
        r23 = false;
        goto L131
    L124:
        if (r21 != Composer.Companion.getEmpty()) goto L126;
    L120:
        r20 = false;
        goto L121
    L113:
        r9 = r30;
        goto L115
    L110:
        r110 = r29;
        goto L111
    L107:
        r19 = r15;
        goto L108
    L101:
        r8 = r12;
        r17 = r26;
        goto L102
    L98:
        r11 = r6;
        goto L99
    L95:
        r3 = r24;
        goto L96
    L164:
        r1.skipToGroupEnd();
        r56 = r24;
        r51 = r30;
        r114 = r1;
        r52 = r6;
        r54 = r15;
        r53 = r26;
        r55 = r29;
        goto L165
    L90:
        r0 = false;
        goto L92
    L81:
        if ((r33 & 12582912) != 0) goto L88;
        if (r1.changedInstance(r31) == false) goto L85;
        int r210 = 8388608;
    L86:
        r4 = r4 | r210;
        goto L88
    L85:
        r210 = 4194304;
        goto L86
    L71:
        if ((r33 & 1572864) != 0) goto L78;
        if (r1.changed(r30) == false) goto L75;
        int r211 = 1048576;
    L76:
        r4 = r4 | r211;
        goto L78
    L75:
        r211 = 524288;
        goto L76
    L61:
        if ((r33 & 196608) != 0) goto L67;
        if (r1.changed(r29) == false) goto L65;
        int r116 = 131072;
    L66:
        r4 = r4 | r116;
        goto L67
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r33 & 24576) != 0) goto L56;
        r15 = r28;
        if (r1.changed(r15) == false) goto L54;
        int r117 = 16384;
    L55:
        r4 = r4 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r33 & 3072) != 0) goto L45;
        r13 = r27;
        if (r1.changed(r13) == false) goto L43;
        int r118 = 2048;
    L44:
        r4 = r4 | r118;
        goto L46
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r33 & 384) != 0) goto L35;
        if (r1.changed(r26) == false) goto L32;
        int r119 = 256;
    L33:
        r4 = r4 | r119;
        goto L35
    L32:
        r119 = 128;
        goto L33
    L17:
        if ((r33 & 48) != 0) goto L23;
        r6 = r25;
        if (r1.changed(r6) == false) goto L21;
        int r59 = 32;
    L22:
        r4 = r4 | r59;
        goto L24
    L21:
        r59 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r4 = r33;
        goto L13
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r60 = 4;
    L11:
        r4 = r60 | r33;
        goto L13
    L10:
        r60 = 2;
        goto L11
    }

    public static final void FlowRow(Modifier r21, Arrangement.Horizontal r22, Arrangement.Vertical r23, Alignment.Vertical r24, int r25, int r26, final Function3<? super FlowRowScope, ? super Composer, ? super Integer, Unit> r27, Composer r28, final int r29, final int r30) {
        Composer r1 = r28.startRestartGroup(-1303174015);
        ComposerKt.sourceInformation(r1, "C(FlowRow)N(modifier,horizontalArrangement,verticalArrangement,itemVerticalAlignment,maxItemsInEachRow,maxLines,content)162@7315L215:FlowLayout.kt#2w3rfo");
        int r2 = r30 & 1;
        if (r2 == 0) goto L6;
        int r4 = r29 | 6;
        Modifier r3 = r21;
    L13:
        int r5 = r30 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Arrangement.Horizontal r6 = r22;
    L24:
        int r7 = r30 & 4;
        if (r7 == 0) goto L28;
        r4 = r4 | 384;
    L35:
        int r10 = r30 & 8;
        if (r10 == 0) goto L39;
        r4 = r4 | 3072;
    L46:
        int r12 = r30 & 16;
        if (r12 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        int r13 = r25;
    L57:
        int r14 = r30 & 32;
        if (r14 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        int r15 = r26;
    L69:
        if ((r30 & 64) == 0) goto L72;
        r4 = r4 | 1572864;
    L79:
        if ((r4 & 599187) == 599186) goto L81;
        boolean r0 = true;
    L83:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L109;
        if (r2 == 0) goto L86;
        Modifier r9 = (Modifier) Modifier.Companion;
    L87:
        if (r5 == 0) goto L89;
        Arrangement.Horizontal r11 = Arrangement.INSTANCE.getStart();
        int r8 = r10;
    L90:
        if (r7 == 0) goto L92;
        Arrangement.Vertical r16 = Arrangement.INSTANCE.getTop();
    L93:
        if (r8 == 0) goto L95;
        Alignment.Vertical r17 = Alignment.Companion.getTop();
        int r18 = r12;
    L97:
        if (r18 == 0) goto L99;
        r13 = Integer.MAX_VALUE;
    L99:
        if (r14 == 0) goto L101;
        int r19 = Integer.MAX_VALUE;
    L103:
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventStart(-1303174015, r4, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
    L105:
        Composer r110 = r1;
        FlowRow(r9, r11, r16, r17, r13, r19, FlowRowOverflow.Companion.getClip(), r27, r110, (((((((r4 & 14) | 1572864) | (r4 & 112)) | (r4 & 896)) | (r4 & 7168)) | (57344 & r4)) | (458752 & r4)) | ((r4 << 3) & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L108;
        ComposerKt.traceEventEnd();
    L108:
        final Modifier r20 = r9;
        final Arrangement.Horizontal r31 = r11;
        final Arrangement.Vertical r32 = r16;
        final Alignment.Vertical r33 = r17;
        final int r34 = r19;
    L110:
        final int r35 = r13;
        ScopeUpdateScope r111 = r110.endRestartGroup();
        if (r111 == null) goto L114;
        r111.updateScope(new FlowLayoutKt$$ExternalSyntheticLambda6(r20, r31, r32, r33, r35, r34, r27, r29, r30));
        return;
    L114:
        return;
    L101:
        r19 = r15;
        goto L103
    L95:
        r18 = r12;
        r17 = r24;
        goto L97
    L92:
        r16 = r23;
        goto L93
    L89:
        r8 = r10;
        r11 = r6;
        goto L90
    L86:
        r9 = r3;
        goto L87
    L109:
        r110 = r1;
        r110.skipToGroupEnd();
        r33 = r24;
        r20 = r3;
        r31 = r6;
        r34 = r15;
        r32 = r23;
        goto L110
    L81:
        r0 = false;
        goto L83
    L72:
        if ((r29 & 1572864) != 0) goto L79;
        if (r1.changedInstance(r27) == false) goto L76;
        int r112 = 1048576;
    L77:
        r4 = r4 | r112;
        goto L79
    L76:
        r112 = 524288;
        goto L77
    L61:
        if ((196608 & r29) != 0) goto L67;
        r15 = r26;
        if (r1.changed(r15) == false) goto L65;
        int r113 = 131072;
    L66:
        r4 = r4 | r113;
        goto L69
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r29 & 24576) != 0) goto L56;
        r13 = r25;
        if (r1.changed(r13) == false) goto L54;
        int r114 = 16384;
    L55:
        r4 = r4 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r29 & 3072) != 0) goto L46;
        if (r1.changed(r24) == false) goto L43;
        int r115 = 2048;
    L44:
        r4 = r4 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L28:
        if ((r29 & 384) != 0) goto L35;
        if (r1.changed(r23) == false) goto L32;
        int r116 = 256;
    L33:
        r4 = r4 | r116;
        goto L35
    L32:
        r116 = 128;
        goto L33
    L17:
        if ((r29 & 48) != 0) goto L23;
        r6 = r22;
        if (r1.changed(r6) == false) goto L21;
        int r36 = 32;
    L22:
        r4 = r4 | r36;
        goto L24
    L21:
        r36 = 16;
        goto L22
    L6:
        if ((r29 & 6) != 0) goto L12;
        r3 = r21;
        if (r1.changed(r3) == false) goto L10;
        int r37 = 4;
    L11:
        r4 = r37 | r29;
        goto L13
    L10:
        r37 = 2;
        goto L11
    L12:
        r3 = r21;
        r4 = r29;
        goto L13
    }

    @Deprecated(message = "The overflow parameter has been deprecated")
    public static final void FlowColumn(Modifier r24, Arrangement.Vertical r25, Arrangement.Horizontal r26, Alignment.Horizontal r27, int r28, int r29, FlowColumnOverflow r30, final Function3<? super FlowColumnScope, ? super Composer, ? super Integer, Unit> r31, Composer r32, final int r33, final int r34) {
        Composer r1 = r32.startRestartGroup(-1944405121);
        ComposerKt.sourceInformation(r1, "C(FlowColumn)N(modifier,verticalArrangement,horizontalArrangement,itemHorizontalAlignment,maxItemsInEachColumn,maxLines,overflow,content)214@9466L53,216@9552L234,225@9840L294,231@10139L75:FlowLayout.kt#2w3rfo");
        int r2 = r34 & 1;
        if (r2 == 0) goto L6;
        int r4 = r33 | 6;
    L13:
        int r5 = r34 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Arrangement.Vertical r6 = r25;
    L24:
        int r7 = r34 & 4;
        if (r7 == 0) goto L28;
        r4 = r4 | 384;
    L35:
        int r12 = r34 & 8;
        if (r12 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        Alignment.Horizontal r13 = r27;
    L46:
        int r14 = r34 & 16;
        if (r14 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        int r15 = r28;
    L57:
        int r16 = r34 & 32;
        if (r16 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        int r18 = r34 & 64;
        if (r18 == 0) goto L71;
        r4 = r4 | 1572864;
    L78:
        if ((r34 & 128) == 0) goto L81;
        r4 = r4 | 12582912;
    L88:
        if ((r4 & 4793491) == 4793490) goto L90;
        boolean r0 = true;
    L92:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L164;
        if (r2 == 0) goto L95;
        Modifier r3 = (Modifier) Modifier.Companion;
    L96:
        if (r5 == 0) goto L98;
        Arrangement.Vertical r11 = Arrangement.INSTANCE.getTop();
    L99:
        if (r7 == 0) goto L101;
        Arrangement.Horizontal r17 = Arrangement.INSTANCE.getStart();
        int r8 = r12;
    L102:
        if (r8 == 0) goto L105;
        r13 = Alignment.Companion.getStart();
    L105:
        if (r14 == 0) goto L107;
        int r19 = Integer.MAX_VALUE;
    L108:
        if (r16 == 0) goto L110;
        int r110 = Integer.MAX_VALUE;
    L111:
        if (r18 == 0) goto L113;
        FlowColumnOverflow r9 = FlowColumnOverflow.Companion.getClip();
    L115:
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventStart(-1944405121, r4, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:213)");
    L117:
        ComposerKt.sourceInformationMarkerStart(r1, -262529164, "CC(remember):FlowLayout.kt#9igjgp");
        int r10 = 3670016 & r4;
        if (r10 != 1048576) goto L120;
        boolean r20 = true;
    L121:
        Object r21 = r1.rememberedValue();
        if (r20 == false) goto L124;
    L125:
        r21 = r9.createOverflowState$foundation_layout();
        r1.updateRememberedValue(r21);
    L126:
        FlowLayoutOverflowState r111 = (FlowLayoutOverflowState) r21;
        ComposerKt.sourceInformationMarkerEnd(r1);
        MultiContentMeasurePolicy r22 = columnMeasurementMultiContentHelper(r11, r17, r13, r19, r110, r111, r1, (r4 >> 3) & 65534);
        int r112 = r4;
        ComposerKt.sourceInformationMarkerStart(r1, -262516955, "CC(remember):FlowLayout.kt#9igjgp");
        if (r10 != 1048576) goto L129;
        boolean r23 = true;
    L131:
        if ((r112 & 29360128) != 8388608) goto L133;
        boolean r35 = true;
    L134:
        boolean r36 = r23 | r35;
        if ((r112 & 458752) != 131072) goto L137;
        boolean r37 = true;
    L138:
        boolean r38 = r36 | r37;
        Object r39 = r1.rememberedValue();
        if (r38 == true) goto L142;
        Object r40 = r39;
        if (r39 == Composer.Companion.getEmpty()) goto L142;
    L143:
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, 1399185516, "CC(Layout)P(!1,2)169@6976L62,166@6862L183:Layout.kt#80mrfh");
        Function2 r41 = LayoutKt.combineAsVirtualLayouts((List) r40);
        ComposerKt.sourceInformationMarkerStart(r1, 292529258, "CC(remember):Layout.kt#9igjgp");
        boolean r42 = r1.changed(r22);
        Object r43 = r1.rememberedValue();
        if (r42 == false) goto L146;
    L147:
        r43 = MultiContentMeasurePolicyKt.createMeasurePolicy(r22);
        r1.updateRememberedValue(r43);
    L148:
        MeasurePolicy r44 = (MeasurePolicy) r43;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r45 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r1, 0));
        CompositionLocalMap r46 = r1.getCurrentCompositionLocalMap();
        Modifier r47 = ComposedModifierKt.materializeModifier(r1, r3);
        Function0 r48 = ComposeUiNode.Companion.getConstructor();
        Modifier r113 = r3;
        ComposerKt.sourceInformationMarkerStart(r1, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L151;
        ComposablesKt.invalidApplier();
    L151:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L154;
        r1.createNode(r48);
    L155:
        Composer r49 = Updater.constructor-impl(r1);
        Updater.set-impl(r49, r44, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r49, r46, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r50 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r49.getInserting() == false) goto L158;
    L159:
        r49.updateRememberedValue(Integer.valueOf(r45));
        r49.apply(Integer.valueOf(r45), r50);
    L160:
        Updater.set-impl(r49, r47, ComposeUiNode.Companion.getSetModifier());
        r41.invoke(r1, 0);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L163;
        ComposerKt.traceEventEnd();
    L163:
        final FlowColumnOverflow r51 = r9;
        Composer r114 = r1;
        final Arrangement.Vertical r52 = r11;
        final Arrangement.Horizontal r53 = r17;
        final int r54 = r19;
        final int r55 = r110;
        final Modifier r56 = r113;
    L165:
        final Alignment.Horizontal r57 = r13;
        ScopeUpdateScope r115 = r114.endRestartGroup();
        if (r115 == null) goto L169;
        r115.updateScope(new FlowLayoutKt$$ExternalSyntheticLambda0(r56, r52, r53, r57, r54, r55, r51, r31, r33, r34));
        return;
    L169:
        return;
    L158:
        if (Intrinsics.areEqual(r49.rememberedValue(), Integer.valueOf(r45)) == true) goto L160;
    L154:
        r1.useNode();
        goto L155
    L146:
        if (r43 != Composer.Companion.getEmpty()) goto L148;
    L142:
        ArrayList r58 = new ArrayList();
        r58.add(ComposableLambdaKt.composableLambdaInstance(-1720407857, true, new FlowLayoutKt$FlowColumn$list$1$1(r31)));
        r9.addOverflowComposables$foundation_layout(r111, r58);
        r1.updateRememberedValue(r58);
        r40 = r58;
        goto L143
    L137:
        r37 = false;
        goto L138
    L133:
        r35 = false;
        goto L134
    L129:
        r23 = false;
        goto L131
    L124:
        if (r21 != Composer.Companion.getEmpty()) goto L126;
    L120:
        r20 = false;
        goto L121
    L113:
        r9 = r30;
        goto L115
    L110:
        r110 = r29;
        goto L111
    L107:
        r19 = r15;
        goto L108
    L101:
        r8 = r12;
        r17 = r26;
        goto L102
    L98:
        r11 = r6;
        goto L99
    L95:
        r3 = r24;
        goto L96
    L164:
        r1.skipToGroupEnd();
        r56 = r24;
        r51 = r30;
        r114 = r1;
        r52 = r6;
        r54 = r15;
        r53 = r26;
        r55 = r29;
        goto L165
    L90:
        r0 = false;
        goto L92
    L81:
        if ((r33 & 12582912) != 0) goto L88;
        if (r1.changedInstance(r31) == false) goto L85;
        int r210 = 8388608;
    L86:
        r4 = r4 | r210;
        goto L88
    L85:
        r210 = 4194304;
        goto L86
    L71:
        if ((r33 & 1572864) != 0) goto L78;
        if (r1.changed(r30) == false) goto L75;
        int r211 = 1048576;
    L76:
        r4 = r4 | r211;
        goto L78
    L75:
        r211 = 524288;
        goto L76
    L61:
        if ((r33 & 196608) != 0) goto L67;
        if (r1.changed(r29) == false) goto L65;
        int r116 = 131072;
    L66:
        r4 = r4 | r116;
        goto L67
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r33 & 24576) != 0) goto L56;
        r15 = r28;
        if (r1.changed(r15) == false) goto L54;
        int r117 = 16384;
    L55:
        r4 = r4 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r33 & 3072) != 0) goto L45;
        r13 = r27;
        if (r1.changed(r13) == false) goto L43;
        int r118 = 2048;
    L44:
        r4 = r4 | r118;
        goto L46
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r33 & 384) != 0) goto L35;
        if (r1.changed(r26) == false) goto L32;
        int r119 = 256;
    L33:
        r4 = r4 | r119;
        goto L35
    L32:
        r119 = 128;
        goto L33
    L17:
        if ((r33 & 48) != 0) goto L23;
        r6 = r25;
        if (r1.changed(r6) == false) goto L21;
        int r59 = 32;
    L22:
        r4 = r4 | r59;
        goto L24
    L21:
        r59 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r4 = r33;
        goto L13
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r60 = 4;
    L11:
        r4 = r60 | r33;
        goto L13
    L10:
        r60 = 2;
        goto L11
    }

    public static final void FlowColumn(Modifier r21, Arrangement.Vertical r22, Arrangement.Horizontal r23, Alignment.Horizontal r24, int r25, int r26, final Function3<? super FlowColumnScope, ? super Composer, ? super Integer, Unit> r27, Composer r28, final int r29, final int r30) {
        Composer r1 = r28.startRestartGroup(1371845627);
        ComposerKt.sourceInformation(r1, "C(FlowColumn)N(modifier,verticalArrangement,horizontalArrangement,itemHorizontalAlignment,maxItemsInEachColumn,maxLines,content)271@11939L226:FlowLayout.kt#2w3rfo");
        int r2 = r30 & 1;
        if (r2 == 0) goto L6;
        int r4 = r29 | 6;
        Modifier r3 = r21;
    L13:
        int r5 = r30 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Arrangement.Vertical r6 = r22;
    L24:
        int r7 = r30 & 4;
        if (r7 == 0) goto L28;
        r4 = r4 | 384;
    L35:
        int r10 = r30 & 8;
        if (r10 == 0) goto L39;
        r4 = r4 | 3072;
    L46:
        int r12 = r30 & 16;
        if (r12 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        int r13 = r25;
    L57:
        int r14 = r30 & 32;
        if (r14 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        int r15 = r26;
    L69:
        if ((r30 & 64) == 0) goto L72;
        r4 = r4 | 1572864;
    L79:
        if ((r4 & 599187) == 599186) goto L81;
        boolean r0 = true;
    L83:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L109;
        if (r2 == 0) goto L86;
        Modifier r9 = (Modifier) Modifier.Companion;
    L87:
        if (r5 == 0) goto L89;
        Arrangement.Vertical r11 = Arrangement.INSTANCE.getTop();
        int r8 = r10;
    L90:
        if (r7 == 0) goto L92;
        Arrangement.Horizontal r16 = Arrangement.INSTANCE.getStart();
    L93:
        if (r8 == 0) goto L95;
        Alignment.Horizontal r17 = Alignment.Companion.getStart();
        int r18 = r12;
    L97:
        if (r18 == 0) goto L99;
        r13 = Integer.MAX_VALUE;
    L99:
        if (r14 == 0) goto L101;
        int r19 = Integer.MAX_VALUE;
    L103:
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventStart(1371845627, r4, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:271)");
    L105:
        Composer r110 = r1;
        FlowColumn(r9, r11, r16, r17, r13, r19, FlowColumnOverflow.Companion.getClip(), r27, r110, (((((((r4 & 14) | 1572864) | (r4 & 112)) | (r4 & 896)) | (r4 & 7168)) | (57344 & r4)) | (458752 & r4)) | ((r4 << 3) & 29360128), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L108;
        ComposerKt.traceEventEnd();
    L108:
        final Modifier r20 = r9;
        final Arrangement.Vertical r31 = r11;
        final Arrangement.Horizontal r32 = r16;
        final Alignment.Horizontal r33 = r17;
        final int r34 = r19;
    L110:
        final int r35 = r13;
        ScopeUpdateScope r111 = r110.endRestartGroup();
        if (r111 == null) goto L114;
        r111.updateScope(new FlowLayoutKt$$ExternalSyntheticLambda1(r20, r31, r32, r33, r35, r34, r27, r29, r30));
        return;
    L114:
        return;
    L101:
        r19 = r15;
        goto L103
    L95:
        r18 = r12;
        r17 = r24;
        goto L97
    L92:
        r16 = r23;
        goto L93
    L89:
        r8 = r10;
        r11 = r6;
        goto L90
    L86:
        r9 = r3;
        goto L87
    L109:
        r110 = r1;
        r110.skipToGroupEnd();
        r33 = r24;
        r20 = r3;
        r31 = r6;
        r34 = r15;
        r32 = r23;
        goto L110
    L81:
        r0 = false;
        goto L83
    L72:
        if ((r29 & 1572864) != 0) goto L79;
        if (r1.changedInstance(r27) == false) goto L76;
        int r112 = 1048576;
    L77:
        r4 = r4 | r112;
        goto L79
    L76:
        r112 = 524288;
        goto L77
    L61:
        if ((196608 & r29) != 0) goto L67;
        r15 = r26;
        if (r1.changed(r15) == false) goto L65;
        int r113 = 131072;
    L66:
        r4 = r4 | r113;
        goto L69
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r29 & 24576) != 0) goto L56;
        r13 = r25;
        if (r1.changed(r13) == false) goto L54;
        int r114 = 16384;
    L55:
        r4 = r4 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r29 & 3072) != 0) goto L46;
        if (r1.changed(r24) == false) goto L43;
        int r115 = 2048;
    L44:
        r4 = r4 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L28:
        if ((r29 & 384) != 0) goto L35;
        if (r1.changed(r23) == false) goto L32;
        int r116 = 256;
    L33:
        r4 = r4 | r116;
        goto L35
    L32:
        r116 = 128;
        goto L33
    L17:
        if ((r29 & 48) != 0) goto L23;
        r6 = r22;
        if (r1.changed(r6) == false) goto L21;
        int r36 = 32;
    L22:
        r4 = r4 | r36;
        goto L24
    L21:
        r36 = 16;
        goto L22
    L6:
        if ((r29 & 6) != 0) goto L12;
        r3 = r21;
        if (r1.changed(r3) == false) goto L10;
        int r37 = 4;
    L11:
        r4 = r37 | r29;
        goto L13
    L10:
        r37 = 2;
        goto L11
    L12:
        r3 = r21;
        r4 = r29;
        goto L13
    }

    public static final MeasurePolicy rowMeasurementHelper(Arrangement.Horizontal r17, Arrangement.Vertical r18, int r19, Composer r20, int r21) {
        ComposerKt.sourceInformationMarkerStart(r20, 1479255111, "C(rowMeasurementHelper)N(horizontalArrangement,verticalArrangement,maxItemsInMainAxis)440@17697L893:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1479255111, r21, -1, "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:439)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r20, -70004252, "CC(remember):FlowLayout.kt#9igjgp");
        boolean r4 = false;
        if (((r21 & 14) ^ 6) <= 4) goto L10;
        if (r20.changed(r17) == false) goto L10;
    L11:
        boolean r2 = true;
    L14:
        if (((r21 & 112) ^ 48) <= 32) goto L18;
        if (r20.changed(r18) == false) goto L18;
    L19:
        boolean r3 = true;
    L21:
        boolean r5 = r2 | r3;
        if (((r21 & 896) ^ 384) <= 256) goto L26;
        if (r20.changed(r19) == false) goto L26;
    L27:
        r4 = true;
    L28:
        boolean r1 = r5 | r4;
        MeasurePolicy r6 = r20.rememberedValue();
        if (r1 == false) goto L31;
    L32:
        boolean r7 = true;
        final FlowMeasurePolicy r8 = new FlowMeasurePolicy(r7, r17, r18, r17.mo860getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_TOP, r18.mo860getSpacingD9Ej5fM(), r19, Integer.MAX_VALUE, FlowRowOverflow.Companion.getVisible().createOverflowState$foundation_layout(), null);
        r6 = new FlowLayoutKt$rowMeasurementHelper$1$1(r8);
        r20.updateRememberedValue(r6);
    L33:
        MeasurePolicy r9 = (MeasurePolicy) r6;
        ComposerKt.sourceInformationMarkerEnd(r20);
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
    L36:
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r9;
    L31:
        if (r6 != Composer.Companion.getEmpty()) goto L33;
    L26:
        if ((r21 & 384) != 256) goto L28;
    L18:
        if ((r21 & 48) == 32) goto L19;
        r3 = false;
    L10:
        if ((r21 & 6) == 4) goto L11;
        r2 = false;
        goto L14
    }

    public static final MultiContentMeasurePolicy rowMeasurementMultiContentHelper(Arrangement.Horizontal r18, Arrangement.Vertical r19, Alignment.Vertical r20, int r21, int r22, FlowLayoutOverflowState r23, Composer r24, int r25) {
        ComposerKt.sourceInformationMarkerStart(r24, -2010142641, "C(rowMeasurementMultiContentHelper)N(horizontalArrangement,verticalArrangement,itemVerticalAlignment,maxItemsInMainAxis,maxLines,overflowState)471@18969L708:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-2010142641, r25, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:470)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r24, 988217907, "CC(remember):FlowLayout.kt#9igjgp");
        boolean r5 = false;
        if (((r25 & 14) ^ 6) <= 4) goto L10;
        if (r24.changed(r18) == false) goto L10;
    L11:
        boolean r3 = true;
    L14:
        if (((r25 & 112) ^ 48) <= 32) goto L18;
        if (r24.changed(r19) == false) goto L18;
    L19:
        boolean r4 = true;
    L21:
        boolean r6 = r3 | r4;
        if (((r25 & 896) ^ 384) <= 256) goto L26;
        if (r24.changed(r20) == false) goto L26;
    L27:
        boolean r7 = true;
    L29:
        boolean r8 = r6 | r7;
        if (((r25 & 7168) ^ 3072) <= 2048) goto L34;
        if (r24.changed(r21) == false) goto L34;
    L35:
        boolean r9 = true;
    L37:
        boolean r10 = r8 | r9;
        if (((57344 & r25) ^ 24576) <= 16384) goto L42;
        if (r24.changed(r22) == false) goto L42;
    L43:
        r5 = true;
    L44:
        boolean r2 = (r10 | r5) | r24.changed(r23);
        Object r11 = r24.rememberedValue();
        if (r2 == false) goto L47;
    L48:
        FlowMeasurePolicy r12 = new FlowMeasurePolicy(true, r18, r19, r18.mo860getSpacingD9Ej5fM(), CrossAxisAlignment.Companion.vertical$foundation_layout(r20), r19.mo860getSpacingD9Ej5fM(), r21, r22, r23, null);
        r24.updateRememberedValue(r12);
        r11 = r12;
    L49:
        FlowMeasurePolicy r13 = (FlowMeasurePolicy) r11;
        ComposerKt.sourceInformationMarkerEnd(r24);
        if (ComposerKt.isTraceInProgress() == false) goto L52;
        ComposerKt.traceEventEnd();
    L52:
        ComposerKt.sourceInformationMarkerEnd(r24);
        return r13;
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L42:
        if ((r25 & 24576) != 16384) goto L44;
    L34:
        if ((r25 & 3072) == 2048) goto L35;
        r9 = false;
    L26:
        if ((r25 & 384) == 256) goto L27;
        r7 = false;
    L18:
        if ((r25 & 48) == 32) goto L19;
        r4 = false;
    L10:
        if ((r25 & 6) == 4) goto L11;
        r3 = false;
        goto L14
    }

    public static final MeasurePolicy columnMeasurementHelper(Arrangement.Vertical r17, Arrangement.Horizontal r18, int r19, Composer r20, int r21) {
        ComposerKt.sourceInformationMarkerStart(r20, -2013098357, "C(columnMeasurementHelper)N(verticalArrangement,horizontalArrangement,maxItemsInMainAxis)501@19939L850:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-2013098357, r21, -1, "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:500)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r20, -1852228771, "CC(remember):FlowLayout.kt#9igjgp");
        boolean r4 = false;
        if (((r21 & 14) ^ 6) <= 4) goto L10;
        if (r20.changed(r17) == false) goto L10;
    L11:
        boolean r2 = true;
    L14:
        if (((r21 & 112) ^ 48) <= 32) goto L18;
        if (r20.changed(r18) == false) goto L18;
    L19:
        boolean r3 = true;
    L21:
        boolean r5 = r2 | r3;
        if (((r21 & 896) ^ 384) <= 256) goto L26;
        if (r20.changed(r19) == false) goto L26;
    L27:
        r4 = true;
    L28:
        boolean r1 = r5 | r4;
        MeasurePolicy r6 = r20.rememberedValue();
        if (r1 == false) goto L31;
    L32:
        boolean r7 = false;
        final FlowMeasurePolicy r8 = new FlowMeasurePolicy(r7, r18, r17, r17.mo860getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_START, r18.mo860getSpacingD9Ej5fM(), r19, Integer.MAX_VALUE, FlowRowOverflow.Companion.getVisible().createOverflowState$foundation_layout(), null);
        r6 = new FlowLayoutKt$columnMeasurementHelper$1$1(r8);
        r20.updateRememberedValue(r6);
    L33:
        MeasurePolicy r9 = (MeasurePolicy) r6;
        ComposerKt.sourceInformationMarkerEnd(r20);
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
    L36:
        ComposerKt.sourceInformationMarkerEnd(r20);
        return r9;
    L31:
        if (r6 != Composer.Companion.getEmpty()) goto L33;
    L26:
        if ((r21 & 384) != 256) goto L28;
    L18:
        if ((r21 & 48) == 32) goto L19;
        r3 = false;
    L10:
        if ((r21 & 6) == 4) goto L11;
        r2 = false;
        goto L14
    }

    public static final MultiContentMeasurePolicy columnMeasurementMultiContentHelper(Arrangement.Vertical r18, Arrangement.Horizontal r19, Alignment.Horizontal r20, int r21, int r22, FlowLayoutOverflowState r23, Composer r24, int r25) {
        ComposerKt.sourceInformationMarkerStart(r24, -308635847, "C(columnMeasurementMultiContentHelper)N(verticalArrangement,horizontalArrangement,itemHorizontalAlignment,maxItemsInMainAxis,maxLines,overflowState)529@21138L715:FlowLayout.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-308635847, r25, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:528)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r24, -246293788, "CC(remember):FlowLayout.kt#9igjgp");
        boolean r5 = false;
        if (((r25 & 14) ^ 6) <= 4) goto L10;
        if (r24.changed(r18) == false) goto L10;
    L11:
        boolean r3 = true;
    L14:
        if (((r25 & 112) ^ 48) <= 32) goto L18;
        if (r24.changed(r19) == false) goto L18;
    L19:
        boolean r4 = true;
    L21:
        boolean r6 = r3 | r4;
        if (((r25 & 896) ^ 384) <= 256) goto L26;
        if (r24.changed(r20) == false) goto L26;
    L27:
        boolean r7 = true;
    L29:
        boolean r8 = r6 | r7;
        if (((r25 & 7168) ^ 3072) <= 2048) goto L34;
        if (r24.changed(r21) == false) goto L34;
    L35:
        boolean r9 = true;
    L37:
        boolean r10 = r8 | r9;
        if (((57344 & r25) ^ 24576) <= 16384) goto L42;
        if (r24.changed(r22) == false) goto L42;
    L43:
        r5 = true;
    L44:
        boolean r2 = (r10 | r5) | r24.changed(r23);
        Object r11 = r24.rememberedValue();
        if (r2 == false) goto L47;
    L48:
        FlowMeasurePolicy r12 = new FlowMeasurePolicy(false, r19, r18, r18.mo860getSpacingD9Ej5fM(), CrossAxisAlignment.Companion.horizontal$foundation_layout(r20), r19.mo860getSpacingD9Ej5fM(), r21, r22, r23, null);
        r24.updateRememberedValue(r12);
        r11 = r12;
    L49:
        FlowMeasurePolicy r13 = (FlowMeasurePolicy) r11;
        ComposerKt.sourceInformationMarkerEnd(r24);
        if (ComposerKt.isTraceInProgress() == false) goto L52;
        ComposerKt.traceEventEnd();
    L52:
        ComposerKt.sourceInformationMarkerEnd(r24);
        return r13;
    L47:
        if (r11 != Composer.Companion.getEmpty()) goto L49;
    L42:
        if ((r25 & 24576) != 16384) goto L44;
    L34:
        if ((r25 & 3072) == 2048) goto L35;
        r9 = false;
    L26:
        if ((r25 & 384) == 256) goto L27;
        r7 = false;
    L18:
        if ((r25 & 48) == 32) goto L19;
        r4 = false;
    L10:
        if ((r25 & 6) == 4) goto L11;
        r3 = false;
        goto L14
    }

    private static final int minIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> r16, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> r17, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> r18, int r19, int r20, int r21, int r22, int r23, FlowLayoutOverflowState r24) {
        List<? extends IntrinsicMeasurable> r0 = r16;
        int r6 = r22;
        int r7 = r23;
        if (r0.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r1 = r0.size();
        int[] r2 = new int[r1];
        int r4 = r0.size();
        int[] r3 = new int[r4];
        int r8 = r0.size();
        int r10 = 0;
    L6:
        if (r10 >= r8) goto L8;
        IntrinsicMeasurable r11 = r0.get(r10);
        int r12 = ((Number) r17.invoke(r11, Integer.valueOf(r10), Integer.valueOf(r19))).intValue();
        r2[r10] = r12;
        r3[r10] = ((Number) r18.invoke(r11, Integer.valueOf(r10), Integer.valueOf(r12))).intValue();
        r10 = r10 + 1;
        goto L6
    L8:
        int r9 = Integer.MAX_VALUE;
        if (r7 == Integer.MAX_VALUE) goto L12;
        if (r6 == Integer.MAX_VALUE) goto L12;
        r9 = r6 * r7;
    L12:
        int r13 = 1;
        if (r9 >= r0.size()) goto L20;
        if (r24.getType$foundation_layout() != FlowLayoutOverflow.OverflowType.ExpandIndicator) goto L17;
    L18:
        int r14 = 1;
    L27:
        int r15 = Math.min(r9 - r14, r0.size());
        int r25 = ArraysKt.sum(r2) + ((r0.size() - 1) * r20);
        if (r4 == 0) goto L64;
        int r5 = r3[0];
        int r110 = ArraysKt.getLastIndex(r3);
        if (1 > r110) goto L37;
        int r111 = 1;
    L32:
        int r112 = r3[r111];
        if (r5 >= r112) goto L35;
        r5 = r112;
    L35:
        if (r111 == r110) goto L37;
        r111 = r111 + 1;
    L37:
        if (r1 == 0) goto L62;
        int r26 = r2[0];
        int r27 = ArraysKt.getLastIndex(r2);
        if (1 > r27) goto L45;
    L40:
        int r113 = r2[r13];
        if (r26 >= r113) goto L43;
        r26 = r113;
    L43:
        if (r13 == r27) goto L45;
        r13 = r13 + 1;
    L45:
        int r114 = r26;
        int r115 = r25;
    L46:
        if (r114 > r115) goto L60;
        if (r5 == r19) goto L60;
        int r28 = (r114 + r115) / 2;
        long r116 = access$intrinsicCrossAxisSize(r0, r2, r3, r28, r20, r21, r6, r7, r24);
        r5 = IntIntPair.m86getFirstimpl(r116);
        int r29 = IntIntPair.m87getSecondimpl(r116);
        if (r5 > r19) goto L56;
        if (r29 < r15) goto L56;
        if (r5 >= r19) goto L55;
        r115 = r28 - 1;
    L59:
        r0 = r16;
        r6 = r22;
        r7 = r23;
        r25 = r28;
        goto L46
    L55:
        return r28;
    L56:
        r114 = r28 + 1;
        if (r114 <= r115) goto L59;
        return r114;
    L60:
        return r25;
    L62:
        throw new NoSuchElementException();
    L64:
        throw new NoSuchElementException();
    L17:
        if (r24.getType$foundation_layout() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator) goto L18;
    L20:
        if (r9 >= r0.size()) goto L22;
    L26:
        r14 = 0;
        goto L27
    L22:
        if (r7 < r24.getMinLinesToShowCollapse$foundation_layout()) goto L26;
        if (r24.getType$foundation_layout() != FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator) goto L26;
        goto L26
    }

    private static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> r24, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> r25, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> r26, int r27, int r28, int r29, int r30, int r31, FlowLayoutOverflowState r32) {
        if (r24.isEmpty() == true) goto L5;
        FlowLayoutBuildingBlocks r12 = new FlowLayoutBuildingBlocks(r30, r32, OrientationIndependentConstraints.m987constructorimpl(0, r27, 0, Integer.MAX_VALUE), r31, r28, r29, null);
        IntrinsicMeasurable r7 = (IntrinsicMeasurable) CollectionsKt.getOrNull(r24, 0);
        if (r7 == null) goto L9;
        int r8 = ((Number) r26.invoke(r7, 0, Integer.valueOf(r27))).intValue();
    L10:
        if (r7 == null) goto L12;
        int r6 = ((Number) r25.invoke(r7, 0, Integer.valueOf(r8))).intValue();
    L13:
        boolean r10 = true;
        if (r24.size() <= 1) goto L16;
        boolean r13 = true;
    L17:
        long r15 = IntIntPair.m82constructorimpl(r27, Integer.MAX_VALUE);
        if (r7 != null) goto L20;
        IntIntPair r17 = null;
    L21:
        int r19 = 0;
        int r20 = 0;
        if (r12.m918getWrapInfoOpUlnko(r13, 0, r15, r17, 0, 0, 0, false, false).isLastItemInContainer() == false) goto L32;
        if (r7 != null) goto L26;
        r10 = false;
    L26:
        IntIntPair r0 = r32.m928ellipsisSizeF35zmw$foundation_layout(r10, 0, 0);
        if (r0 == null) goto L29;
        int r1 = IntIntPair.m87getSecondimpl(r0.m90unboximpl());
    L31:
        return IntIntPair.m82constructorimpl(r1, 0);
    L29:
        r1 = 0;
        goto L31
    L32:
        int r9 = r24.size();
        int r14 = r27;
        int r16 = 0;
        int r18 = 0;
        int r23 = 0;
        int r110 = 0;
    L33:
        int r11 = r20;
        if (r16 >= r9) goto L66;
        int r21 = r14 - r6;
        int r111 = r16 + 1;
        r20 = Math.max(r11, r8);
        IntrinsicMeasurable r22 = (IntrinsicMeasurable) CollectionsKt.getOrNull(r24, r111);
        if (r22 == null) goto L38;
        int r5 = ((Number) r26.invoke(r22, Integer.valueOf(r111), Integer.valueOf(r27))).intValue();
    L39:
        if (r22 == null) goto L41;
        int r33 = ((Number) r25.invoke(r22, Integer.valueOf(r111), Integer.valueOf(r5))).intValue() + r28;
    L43:
        if ((r16 + 2) >= r24.size()) goto L45;
        boolean r112 = true;
    L46:
        int r113 = r111 - r23;
        int r114 = r111;
        int r115 = r110;
        long r116 = IntIntPair.m82constructorimpl(r21, Integer.MAX_VALUE);
        if (r22 != null) goto L49;
        IntIntPair r117 = null;
    L50:
        FlowLayoutBuildingBlocks.WrapInfo r118 = r12.m918getWrapInfoOpUlnko(r112, r113, r116, r117, r115, r19, r20, false, false);
        if (r118.isLastItemInLine() == false) goto L64;
        int r119 = r19 + (r20 + r29);
        if (r22 == null) goto L55;
        boolean r120 = true;
    L56:
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r34 = r12.getWrapEllipsisInfo(r118, r120, r115, r119, r21, r113);
        r33 = r33 - r28;
        r110 = r115 + 1;
        if (r118.isLastItemInContainer() == true) goto L58;
        r14 = r27;
        r23 = r114;
        r19 = r119;
        r20 = 0;
    L65:
        r6 = r33;
        r8 = r5;
        r16 = r114;
        r18 = r16;
        goto L33
    L58:
        if (r34 == null) goto L62;
        long r2 = r34.m919getEllipsisSizeOO21N7I();
        if (r34.getPlaceEllipsisOnLastContentLine() == true) goto L62;
        r119 = r119 + (IntIntPair.m87getSecondimpl(r2) + r29);
    L62:
        r19 = r119;
    L68:
        return IntIntPair.m82constructorimpl(r19 - r29, r114);
    L55:
        r120 = false;
        goto L56
    L64:
        r14 = r21;
        r110 = r115;
        goto L65
    L49:
        r117 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r33, r5));
        goto L50
    L45:
        r112 = false;
        goto L46
    L41:
        r33 = 0;
        goto L43
    L38:
        r5 = 0;
        goto L39
    L66:
        r114 = r18;
        goto L68
    L20:
        r17 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r6, r8));
        goto L21
    L16:
        r13 = false;
        goto L17
    L12:
        r6 = 0;
        goto L13
    L9:
        r8 = 0;
        goto L10
    L5:
        return IntIntPair.m82constructorimpl(0, 0);
    }

    private static final Unit breakDownItems_di9J0FM$lambda$20$lambda$19(Ref.ObjectRef r0, Placeable r1) {
        r0.element = r1;
        return Unit.INSTANCE;
    }

    private static final Unit breakDownItems_di9J0FM$lambda$23$lambda$22(Ref.ObjectRef r0, Placeable r1) {
        r0.element = r1;
        return Unit.INSTANCE;
    }

    private static final Measurable safeNext(Iterator<? extends Measurable> r1, FlowLineInfo r2) {
    L8:
        return null;
    L3:
        if ((r1 instanceof ContextualFlowItemIterator) == false) goto L7;
        Intrinsics.checkNotNull(r2);     // Catch: IndexOutOfBoundsException -> L8
        return ((ContextualFlowItemIterator) r1).getNext$foundation_layout(r2);
    L7:
        return r1.next();
    }

    public static final int mainAxisMin(IntrinsicMeasurable r0, boolean r1, int r2) {
        if (r1 == false) goto L6;
        return r0.minIntrinsicWidth(r2);
    L6:
        return r0.minIntrinsicHeight(r2);
    }

    public static final int crossAxisMin(IntrinsicMeasurable r0, boolean r1, int r2) {
        if (r1 == false) goto L6;
        return r0.minIntrinsicHeight(r2);
    L6:
        return r0.minIntrinsicWidth(r2);
    }

    static {
        CROSS_AXIS_ALIGNMENT_TOP = CrossAxisAlignment.Companion.vertical$foundation_layout(Alignment.Companion.getTop());
        CROSS_AXIS_ALIGNMENT_START = CrossAxisAlignment.Companion.horizontal$foundation_layout(Alignment.Companion.getStart());
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_TOP() {
        return CROSS_AXIS_ALIGNMENT_TOP;
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_START() {
        return CROSS_AXIS_ALIGNMENT_START;
    }

    /* JADX INFO: renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final long m924measureAndCacherqJ1uqs(Measurable r3, FlowLineMeasurePolicy r4, long r5, Function1<? super Placeable, Unit> r7) {
        IntrinsicMeasurable r0 = (IntrinsicMeasurable) r3;
        if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r0)) != 0.0f) goto L13;
        RowColumnParentData r1 = RowColumnImplKt.getRowColumnParentData(r0);
        if (r1 == null) goto L9;
        FlowLayoutData r2 = r1.getFlowLayoutData();
        if (r2 == null) goto L9;
        Float r6 = Float.valueOf(r2.getFillCrossAxisFraction());
    L10:
        if (r6 != null) goto L13;
        Placeable r8 = r3.measure-BRTryo0(r5);
        r7.invoke(r8);
        return IntIntPair.m82constructorimpl(r4.mainAxisSize(r8), r4.crossAxisSize(r8));
    L9:
        r6 = null;
    L13:
        int r9 = mainAxisMin(r0, r4.isHorizontal(), Integer.MAX_VALUE);
        return IntIntPair.m82constructorimpl(r9, crossAxisMin(r0, r4.isHorizontal(), r9));
    }

    /* JADX INFO: renamed from: placeHelper-BmaY500, reason: not valid java name */
    public static final MeasureResult m925placeHelperBmaY500(MeasureScope r8, long r9, int r11, int r12, int[] r13, final MutableVector<MeasureResult> r14, FlowLineMeasurePolicy r15, int[] r16) {
        boolean r0 = r15.isHorizontal();
        Arrangement.Vertical r1 = r15.getVerticalArrangement();
        Arrangement.Horizontal r2 = r15.getHorizontalArrangement();
        if (r0 == false) goto L11;
        int r17 = r12 + (r8.roundToPx-0680j_4(r1.mo860getSpacingD9Ej5fM()) * (r14.getSize() - 1));
        int r3 = Constraints.getMinHeight-impl(r9);
        int r4 = Constraints.getMaxHeight-impl(r9);
        if (r17 >= r3) goto L7;
        r17 = r3;
    L7:
        if (r17 > r4) goto L10;
        r4 = r17;
    L10:
        r1.arrange((Density) r8, r4, r13, r16);
    L18:
        int r18 = Constraints.getMinWidth-impl(r9);
        int r10 = Constraints.getMaxWidth-impl(r9);
        if (r11 >= r18) goto L21;
        r11 = r18;
    L21:
        if (r11 > r10) goto L24;
        r10 = r11;
    L24:
        if (r0 == false) goto L26;
        int r19 = r10;
        int r110 = r4;
    L28:
        return MeasureScope.layout$default(r8, r19, r110, null, new FlowLayoutKt$$ExternalSyntheticLambda2(r14), 4, null);
    L26:
        r110 = r10;
        r19 = r4;
        goto L28
    L11:
        int r111 = r12 + (r8.roundToPx-0680j_4(r2.mo860getSpacingD9Ej5fM()) * (r14.getSize() - 1));
        int r5 = Constraints.getMinHeight-impl(r9);
        int r6 = Constraints.getMaxHeight-impl(r9);
        if (r111 >= r5) goto L14;
        r111 = r5;
    L14:
        if (r111 <= r6) goto L16;
        int r7 = r6;
    L17:
        r2.arrange((Density) r8, r7, r13, r8.getLayoutDirection(), r16);
        r4 = r7;
        goto L18
    L16:
        r7 = r111;
        goto L17
    }

    private static final int maxIntrinsicMainAxisSize(List<? extends IntrinsicMeasurable> r9, Function3<? super IntrinsicMeasurable, ? super Integer, ? super Integer, Integer> r10, int r11, int r12, int r13) {
        int r0 = r9.size();
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r2 >= r0) goto L12;
        int r6 = ((Number) r10.invoke(r9.get(r2), Integer.valueOf(r2), Integer.valueOf(r11))).intValue() + r12;
        int r7 = r2 + 1;
        if ((r7 - r4) != r13) goto L7;
    L10:
        r3 = Math.max(r3, (r5 + r6) - r12);
        r5 = 0;
        r4 = r2;
    L11:
        r2 = r7;
        goto L3
    L7:
        if (r7 == r9.size()) goto L10;
        r5 = r5 + r6;
        goto L11
    L12:
        return r3;
    }

    private static final long intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> r25, int[] r26, int[] r27, int r28, int r29, int r30, int r31, int r32, FlowLayoutOverflowState r33) {
        if (r25.isEmpty() == true) goto L5;
        FlowLayoutBuildingBlocks r9 = new FlowLayoutBuildingBlocks(r31, r33, OrientationIndependentConstraints.m987constructorimpl(0, r28, 0, Integer.MAX_VALUE), r32, r29, r30, null);
        IntrinsicMeasurable r4 = (IntrinsicMeasurable) CollectionsKt.getOrNull(r25, 0);
        if (r4 == null) goto L9;
        int r5 = r27[0];
    L10:
        if (r4 == null) goto L12;
        int r6 = r26[0];
    L13:
        boolean r8 = true;
        if (r25.size() <= 1) goto L16;
        boolean r10 = true;
    L17:
        long r12 = IntIntPair.m82constructorimpl(r28, Integer.MAX_VALUE);
        if (r4 != null) goto L20;
        IntIntPair r14 = null;
    L21:
        int r16 = 0;
        if (r9.m918getWrapInfoOpUlnko(r10, 0, r12, r14, 0, 0, 0, false, false).isLastItemInContainer() == false) goto L32;
        if (r4 != null) goto L26;
        r8 = false;
    L26:
        IntIntPair r0 = r33.m928ellipsisSizeF35zmw$foundation_layout(r8, 0, 0);
        if (r0 == null) goto L29;
        int r1 = IntIntPair.m87getSecondimpl(r0.m90unboximpl());
    L31:
        return IntIntPair.m82constructorimpl(r1, 0);
    L29:
        r1 = 0;
        goto L31
    L32:
        int r7 = r25.size();
        int r13 = r28;
        int r11 = 0;
        int r15 = 0;
        int r20 = 0;
        int r17 = 0;
        int r18 = 0;
    L33:
        if (r11 >= r7) goto L66;
        int r19 = r13 - r6;
        int r110 = r11 + 1;
        int r111 = Math.max(r18, r5);
        IntrinsicMeasurable r21 = (IntrinsicMeasurable) CollectionsKt.getOrNull(r25, r110);
        if (r21 == null) goto L37;
        int r112 = r27[r110];
    L38:
        if (r21 == null) goto L40;
        int r113 = r26[r110] + r29;
    L42:
        if ((r11 + 2) >= r25.size()) goto L44;
        boolean r114 = true;
    L45:
        int r115 = r110 - r20;
        boolean r116 = r114;
        int r117 = r17;
        long r118 = IntIntPair.m82constructorimpl(r19, Integer.MAX_VALUE);
        if (r21 != null) goto L48;
        IntIntPair r22 = null;
    L49:
        int r23 = r112;
        IntIntPair r24 = r22;
        int r210 = r113;
        FlowLayoutBuildingBlocks.WrapInfo r119 = r9.m918getWrapInfoOpUlnko(r116, r115, r118, r24, r117, r16, r111, false, false);
        if (r119.isLastItemInLine() == false) goto L63;
        int r120 = r16 + (r111 + r30);
        if (r21 == null) goto L54;
        boolean r121 = true;
    L55:
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r34 = r9.getWrapEllipsisInfo(r119, r121, r117, r120, r19, r115);
        int r122 = r210 - r29;
        r17 = r117 + 1;
        if (r119.isLastItemInContainer() == true) goto L57;
        r18 = 0;
        r16 = r120;
        r6 = r122;
        r20 = r110;
        r13 = r28;
    L64:
        r11 = r110;
        r15 = r11;
        r5 = r23;
        goto L33
    L57:
        if (r34 == null) goto L61;
        long r2 = r34.m919getEllipsisSizeOO21N7I();
        if (r34.getPlaceEllipsisOnLastContentLine() == true) goto L61;
        r120 = r120 + (IntIntPair.m87getSecondimpl(r2) + r30);
    L61:
        r16 = r120;
        r15 = r110;
        goto L66
    L54:
        r121 = false;
        goto L55
    L63:
        r13 = r19;
        r17 = r117;
        r18 = r111;
        r6 = r210;
        goto L64
    L48:
        r22 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r113, r112));
        goto L49
    L44:
        r114 = false;
        goto L45
    L40:
        r113 = 0;
        goto L42
    L37:
        r112 = 0;
    L66:
        return IntIntPair.m82constructorimpl(r16 - r30, r15);
    L20:
        r14 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r6, r5));
        goto L21
    L16:
        r10 = false;
        goto L17
    L12:
        r6 = 0;
        goto L13
    L9:
        r5 = 0;
        goto L10
    L5:
        return IntIntPair.m82constructorimpl(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.compose.ui.layout.Placeable[]] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.ui.layout.Placeable[]] */
    /* JADX INFO: renamed from: breakDownItems-di9J0FM, reason: not valid java name */
    public static final MeasureResult m923breakDownItemsdi9J0FM(MeasureScope r54, FlowLineMeasurePolicy r55, Iterator<? extends Measurable> r56, float r57, float r58, long r59, int r61, int r62, FlowLayoutOverflowState r63) {
        MeasureScope r6 = r54;
        Iterator<? extends Measurable> r0 = r56;
        MutableVector r14 = new MutableVector(new MeasureResult[16], 0);
        int r1 = Constraints.getMaxWidth-impl(r59);
        int r2 = Constraints.getMinWidth-impl(r59);
        int r3 = Constraints.getMaxHeight-impl(r59);
        MutableIntObjectMap r4 = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList r7 = new ArrayList();
        int r5 = (int) Math.ceil(r6.toPx-0680j_4(r57));
        int r8 = (int) Math.ceil(r6.toPx-0680j_4(r58));
        long r16 = OrientationIndependentConstraints.m987constructorimpl(0, r1, 0, r3);
        long r9 = OrientationIndependentConstraints.m991copyyUG9Ft0$default(r16, 0, 0, 0, 0, 14, null);
        if (r55.isHorizontal() == false) goto L5;
        LayoutOrientation r11 = LayoutOrientation.Horizontal;
    L6:
        long r10 = OrientationIndependentConstraints.m1002toBoxConstraintsOenEA2s(r9, r11);
        final Ref.ObjectRef r12 = new Ref.ObjectRef();
        if ((r0 instanceof ContextualFlowItemIterator) == false) goto L9;
        FlowLineInfo r13 = new FlowLineInfo(0, 0, r6.toDp-u2uoSUM(r1), r6.toDp-u2uoSUM(r3), null);
    L11:
        if (r0.hasNext() == true) goto L13;
        Measurable r15 = null;
    L15:
        if (r15 == null) goto L17;
        IntIntPair r34 = IntIntPair.m79boximpl(m924measureAndCacherqJ1uqs(r15, r55, r10, new FlowLayoutKt$$ExternalSyntheticLambda3(r12)));
    L18:
        if (r34 == null) goto L20;
        Integer r17 = Integer.valueOf(IntIntPair.m86getFirstimpl(r34.m90unboximpl()));
    L21:
        if (r34 == null) goto L23;
        Integer r40 = Integer.valueOf(IntIntPair.m87getSecondimpl(r34.m90unboximpl()));
    L24:
        Integer r41 = r17;
        Measurable r27 = r15;
        MutableIntList r18 = new MutableIntList(0, 1, null);
        MutableIntList r19 = new MutableIntList(0, 1, null);
        MutableIntSet r20 = IntSetKt.mutableIntSetOf();
        FlowLayoutBuildingBlocks r43 = new FlowLayoutBuildingBlocks(r61, r63, r59, r62, r5, r8, null);
        FlowLayoutBuildingBlocks.WrapInfo r110 = r43.m918getWrapInfoOpUlnko(r0.hasNext(), 0, IntIntPair.m82constructorimpl(r1, r3), r34, 0, 0, 0, false, false);
        if (r110.isLastItemInContainer() == false) goto L30;
        if (r34 == null) goto L28;
        boolean r111 = true;
    L29:
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r21 = r43.getWrapEllipsisInfo(r110, r111, -1, 0, r1, 0);
        int r112 = r1;
    L31:
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r510 = r21;
        MutableIntList r22 = r18;
        int r113 = r112;
        FlowLayoutBuildingBlocks.WrapInfo r114 = r110;
        int r23 = r2;
        int r24 = 0;
        int r25 = 0;
        int r26 = 0;
        boolean r29 = false;
        int r46 = 0;
        int r50 = 0;
        MutableIntSet r28 = r20;
        int r30 = r3;
        Measurable r31 = r27;
        int r210 = 0;
    L33:
        if (r114.isLastItemInContainer() == true) goto L106;
        if (r31 == null) goto L106;
        Intrinsics.checkNotNull(r41);
        int r115 = r41.intValue();
        Intrinsics.checkNotNull(r40);
        MutableIntList r32 = r19;
        int r33 = r112;
        int r116 = r26 + r115;
        int r51 = Math.max(r25, r40.intValue());
        int r35 = r113 - r115;
        int r117 = r24 + 1;
        int r118 = r23;
        r63.setItemShown$foundation_layout(r117);
        r7.add(r31);
        r4.set(r24, r12.element);
        Object r36 = r31.getParentData();
        if ((r36 instanceof RowColumnParentData) == false) goto L38;
        RowColumnParentData r37 = (RowColumnParentData) r36;
    L39:
        if (r37 == null) goto L43;
        FlowLayoutData r38 = r37.getFlowLayoutData();
        if (r38 == null) goto L43;
        Float r39 = Float.valueOf(r38.getFillCrossAxisFraction());
    L44:
        if (r39 == null) goto L46;
        r29 = true;
    L46:
        int r42 = r117 - r210;
        if (r42 >= r61) goto L49;
        boolean r44 = true;
    L50:
        if (r13 == null) goto L71;
        if (r44 == false) goto L53;
        int r45 = r46;
    L54:
        if (r44 == false) goto L56;
        int r47 = r42;
    L57:
        if (r44 == false) goto L62;
        int r119 = r35 - r5;
        boolean r64 = r44;
        if (r119 >= 0) goto L61;
        int r48 = 0;
    L63:
        float r49 = r6.toDp-u2uoSUM(r48);
        if (r64 == false) goto L66;
        MutableIntObjectMap r211 = r4;
        int r52 = r30;
    L70:
        r13.m936update4j6BHR0$foundation_layout(r45, r47, r49, r6.toDp-u2uoSUM(r52));
        Unit r53 = Unit.INSTANCE;
    L73:
        if (r0.hasNext() == true) goto L75;
        r31 = null;
    L76:
        r12.element = null;
        if (r31 == null) goto L79;
        IntIntPair r60 = IntIntPair.m79boximpl(m924measureAndCacherqJ1uqs(r31, r55, r10, new FlowLayoutKt$$ExternalSyntheticLambda4(r12)));
    L80:
        if (r60 == null) goto L82;
        Integer r65 = Integer.valueOf(IntIntPair.m86getFirstimpl(r60.m90unboximpl()) + r5);
    L83:
        if (r60 == null) goto L85;
        r40 = Integer.valueOf(IntIntPair.m87getSecondimpl(r60.m90unboximpl()));
    L86:
        boolean r410 = r0.hasNext();
        int r411 = r46;
        long r412 = IntIntPair.m82constructorimpl(r35, r30);
        if (r60 != null) goto L89;
        IntIntPair r413 = null;
    L90:
        FlowLayoutBuildingBlocks.WrapInfo r414 = r43.m918getWrapInfoOpUlnko(r410, r42, r412, r413, r411, r50, r51, false, false);
        if (r414.isLastItemInLine() == false) goto L104;
        int r66 = Math.min(Math.max(r118, r116), r33);
        int r415 = r50 + r51;
        int r416 = r42;
        if (r60 == null) goto L95;
        boolean r417 = true;
    L96:
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r67 = r43.getWrapEllipsisInfo(r414, r417, r411, r415, r35, r416);
        MutableIntList r68 = r32;
        r68.add(r51);
        MutableIntSet r69 = r28;
        if (r29 == false) goto L99;
        r69.plusAssign(r411);
    L99:
        int r120 = (r3 - r415) - r8;
        r28 = r69;
        MutableIntList r70 = r22;
        r70.add(r117);
        if (r65 == null) goto L102;
        Integer r71 = Integer.valueOf(r65.intValue() - r5);
    L103:
        r46 = r411 + 1;
        r50 = r415 + r8;
        r41 = r71;
        r33 = r33;
        r210 = r117;
        r116 = 0;
        r29 = false;
        int r511 = 0;
        int r72 = r66;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo r73 = r67;
        r30 = r120;
        r113 = r33;
    L105:
        r22 = r70;
        r510 = r73;
        r28 = r28;
        r23 = r72;
        r24 = r117;
        r4 = r211;
        r114 = r414;
        r0 = r56;
        r19 = r68;
        r26 = r116;
        r112 = r33;
        r25 = r511;
        goto L33
    L102:
        r71 = null;
        goto L103
    L95:
        r417 = false;
        goto L96
    L104:
        r511 = r51;
        r70 = r22;
        r68 = r32;
        r41 = r65;
        r113 = r35;
        r46 = r411;
        r72 = r118;
        r73 = r510;
        goto L105
    L89:
        Intrinsics.checkNotNull(r65);
        int r74 = r65.intValue();
        Intrinsics.checkNotNull(r40);
        r413 = IntIntPair.m79boximpl(IntIntPair.m82constructorimpl(r74, r40.intValue()));
        goto L90
    L85:
        r40 = null;
        goto L86
    L82:
        r65 = null;
        goto L83
    L79:
        r60 = null;
        goto L80
    L75:
        r31 = safeNext(r0, r13);
        goto L76
    L66:
        int r121 = (r30 - r51) - r8;
        r211 = r4;
        if (r121 >= 0) goto L69;
        r52 = 0;
        goto L70
    L69:
        r52 = r121;
        goto L70
    L61:
        r48 = r119;
        goto L63
    L62:
        r64 = r44;
        r48 = r33;
        goto L63
    L56:
        r47 = 0;
        goto L57
    L53:
        r45 = r46 + 1;
        goto L54
    L71:
        r42 = r42;
        r211 = r4;
        goto L73
    L49:
        r44 = false;
    L43:
        r39 = null;
        goto L44
    L38:
        r37 = null;
    L106:
        MutableIntObjectMap r212 = r4;
        MutableIntList r75 = r19;
        MutableIntList r76 = r22;
        MutableIntSet r77 = r28;
        if (r510 == null) goto L112;
        r7.add(r510.getEllipsis());
        MutableIntObjectMap r78 = r212;
        r78.set(r7.size() - 1, r510.getPlaceable());
        MutableIntList r79 = r76;
        int r80 = r79._size - 1;
        if (r510.getPlaceEllipsisOnLastContentLine() == false) goto L111;
        int r81 = r79._size - 1;
        r75.set(r80, Math.max(r75.get(r80), IntIntPair.m87getSecondimpl(r510.m919getEllipsisSizeOO21N7I())));
        r76.set(r81, r76.last() + 1);
        Unit r82 = Unit.INSTANCE;
    L113:
        int r83 = r7.size();
        ?? r84 = new Placeable[r83];
        int r85 = 0;
    L114:
        if (r85 >= r83) goto L116;
        r84[r85] = r78.get(r85);
        r85 = r85 + 1;
        goto L114
    L116:
        MutableIntList r86 = r76;
        int[] r87 = new int[r86._size];
        int[] r122 = new int[r86._size];
        int[] r123 = r86.content;
        int r88 = r86._size;
        int r89 = 0;
        int r124 = 0;
        int r125 = 0;
        ?? r90 = r84;
    L117:
        if (r124 >= r88) goto L130;
        int r126 = r123[r124];
        int r91 = r75.get(r124);
        if (r77.contains(r124) == false) goto L122;
    L120:
        int r127 = r88;
        MutableIntSet r213 = r77;
        int[] r128 = r87;
        ?? r92 = r90;
        MutableIntList r310 = r75;
        MeasureResult r93 = RowColumnMeasurePolicyKt.measure(r55, r23, Constraints.getMinHeight-impl(r16), Constraints.getMaxWidth-impl(r16), r91, r5, r6, r7, r92, r89, r126, r128, r124);
        if (r55.isHorizontal() == false) goto L128;
        int r94 = r93.getWidth();
        int r95 = r93.getHeight();
    L129:
        r122[r124] = r95;
        r125 = r125 + r95;
        r23 = Math.max(r23, r94);
        r14.add(r93);
        r124 = r124 + 1;
        r90 = r92;
        r89 = r126;
        r87 = r128;
        r88 = r127;
        r77 = r213;
        r75 = r310;
        r6 = r54;
        goto L117
    L128:
        r94 = r93.getHeight();
        r95 = r93.getWidth();
        goto L129
    L122:
        if (Constraints.getMaxHeight-impl(r16) != Integer.MAX_VALUE) goto L124;
        r91 = Integer.MAX_VALUE;
        goto L120
    L124:
        r91 = Constraints.getMaxHeight-impl(r16) - r125;
        goto L120
    L130:
        int[] r129 = r87;
        if (r14.getSize() != 0) goto L133;
        int r96 = 0;
        int r97 = 0;
    L135:
        return m925placeHelperBmaY500(r54, r59, r96, r97, r122, r14, r55, r129);
    L133:
        r96 = r23;
        r97 = r125;
        goto L135
    L111:
        r75.add(IntIntPair.m87getSecondimpl(r510.m919getEllipsisSizeOO21N7I()));
        Boolean.valueOf(r76.add(r76.last() + 1));
        goto L113
    L112:
        r78 = r212;
        goto L113
    L28:
        r111 = false;
        goto L29
    L30:
        r112 = r1;
        r21 = null;
        goto L31
    L23:
        r40 = null;
        goto L24
    L20:
        r17 = null;
        goto L21
    L17:
        r34 = null;
        goto L18
    L13:
        r15 = safeNext(r0, r13);
        goto L15
    L9:
        r13 = null;
        goto L11
    L5:
        r11 = LayoutOrientation.Vertical;
        goto L6
    }

    private static final Unit placeHelper_BmaY500$lambda$30(MutableVector r2, Placeable.PlacementScope r3) {
        Object[] r4 = r2.content;
        int r5 = r2.getSize();
        int r0 = 0;
    L3:
        if (r0 >= r5) goto L6;
        ((MeasureResult) r4[r0]).placeChildren();
        r0 = r0 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }
}
