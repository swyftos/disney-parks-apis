package androidx.compose.foundation.lazy.grid;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u008a\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a~\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u001a\u001a\u008a\u0001\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u001d\u001a~\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0002\u0010\u001e\u001a\u001d\u0010\u001f\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010!\u001a\u001d\u0010\"\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010#\u001a&\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&H\u0002\u001aÛ\u0001\u0010*\u001a\u00020\u0001\"\u0004\b\u0000\u0010+*\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H+0%2%\b\n\u0010,\u001a\u001f\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000200\u0018\u00010\u001620\b\n\u00101\u001a*\u0012\u0004\u0012\u000203\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000204\u0018\u000102¢\u0006\u0002\b\u00182%\b\n\u00105\u001a\u001f\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0006\u0012\u0004\u0018\u0001000\u001623\b\u0004\u00106\u001a-\u0012\u0004\u0012\u000207\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u000102¢\u0006\u0002\b8¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u00109\u001a¯\u0002\u0010:\u001a\u00020\u0001\"\u0004\b\u0000\u0010+*\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H+0%2:\b\n\u0010,\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000200\u0018\u0001022E\b\n\u00101\u001a?\u0012\u0004\u0012\u000203\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000204\u0018\u00010<¢\u0006\u0002\b\u00182:\b\u0006\u00105\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0006\u0012\u0004\u0018\u000100022H\b\u0004\u00106\u001aB\u0012\u0004\u0012\u000207\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00010<¢\u0006\u0002\b8¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010=\u001aÛ\u0001\u0010*\u001a\u00020\u0001\"\u0004\b\u0000\u0010+*\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H+0>2%\b\n\u0010,\u001a\u001f\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000200\u0018\u00010\u001620\b\n\u00101\u001a*\u0012\u0004\u0012\u000203\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000204\u0018\u000102¢\u0006\u0002\b\u00182%\b\n\u00105\u001a\u001f\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0006\u0012\u0004\u0018\u0001000\u001623\b\u0004\u00106\u001a-\u0012\u0004\u0012\u000207\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u000102¢\u0006\u0002\b8¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010?\u001a¯\u0002\u0010:\u001a\u00020\u0001\"\u0004\b\u0000\u0010+*\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H+0>2:\b\n\u0010,\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000200\u0018\u0001022E\b\n\u00101\u001a?\u0012\u0004\u0012\u000203\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000204\u0018\u00010<¢\u0006\u0002\b\u00182:\b\u0006\u00105\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0006\u0012\u0004\u0018\u000100022H\b\u0004\u00106\u001aB\u0012\u0004\u0012\u000207\u0012\u0013\u0012\u00110&¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(;\u0012\u0013\u0012\u0011H+¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00010<¢\u0006\u0002\b8¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010@¨\u0006A"}, d2 = {"LazyVerticalGrid", "", "columns", "Landroidx/compose/foundation/lazy/grid/GridCells;", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LazyHorizontalGrid", "rows", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberColumnWidthSums", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "rememberRowHeightSums", "(Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "calculateCellsCrossAxisSizeImpl", "", "", "gridSize", "slotCount", "spacing", "items", "T", "key", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "item", "", "span", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "contentType", "itemContent", "Landroidx/compose/foundation/lazy/grid/LazyGridItemScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "index", "Lkotlin/Function3;", "(Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "", "(Landroidx/compose/foundation/lazy/grid/LazyGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/grid/LazyGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyGridDslKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$10, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass10 implements Function4<LazyGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function4<LazyGridItemScope, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass10(Function4<? super LazyGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r1, T[] r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyGridItemScope r4, int r5, Composer r6, int r7) {
            ComposerKt.sourceInformation(r6, "CN(it)613@27741L22:LazyGridDsl.kt#7791vq");
            if ((r7 & 6) == 0) goto L5;
            int r0 = r7;
        L11:
            if ((r7 & 48) != 0) goto L18;
            if (r6.changed(r5) == false) goto L15;
            int r8 = 32;
        L16:
            r0 = r0 | r8;
            goto L18
        L15:
            r8 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r9 = true;
        L22:
            if (r6.shouldExecute(r9, r0 & 1) == true) goto L24;
            r6.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(1179065086, r0, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:613)");
        L26:
            this.$itemContent.invoke(r4, this.$items[r5], r6, Integer.valueOf(r0 & 14));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r9 = false;
            goto L22
        L5:
            if (r6.changed(r4) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r7;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$2, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass2 implements Function1<Integer, Object> {
        final /* synthetic */ List<T> $items;
        final /* synthetic */ Function1<T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$key.invoke(this.$items.get(r2));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$3, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass3 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
        final /* synthetic */ List<T> $items;
        final /* synthetic */ Function2<LazyGridItemSpanScope, T, GridItemSpan> $span;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> r1, List<? extends T> r2) {
            this.$span = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return GridItemSpan.m1187boximpl(m1199invoke_orMbw((LazyGridItemSpanScope) r1, ((Number) r2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m1199invoke_orMbw(LazyGridItemSpanScope r2, int r3) {
            return ((GridItemSpan) this.$span.invoke(r2, this.$items.get(r3))).m1194unboximpl();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$4, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass4 implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> $contentType;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Function1<? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$contentType.invoke(this.$items.get(r2));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$5, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass5 implements Function4<LazyGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function4<LazyGridItemScope, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function4<? super LazyGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r1, List<? extends T> r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyGridItemScope r4, int r5, Composer r6, int r7) {
            ComposerKt.sourceInformation(r6, "CN(it)539@23988L22:LazyGridDsl.kt#7791vq");
            if ((r7 & 6) == 0) goto L5;
            int r0 = r7;
        L11:
            if ((r7 & 48) != 0) goto L18;
            if (r6.changed(r5) == false) goto L15;
            int r8 = 32;
        L16:
            r0 = r0 | r8;
            goto L18
        L15:
            r8 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r9 = true;
        L22:
            if (r6.shouldExecute(r9, r0 & 1) == true) goto L24;
            r6.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(-1117249557, r0, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
        L26:
            this.$itemContent.invoke(r4, this.$items.get(r5), r6, Integer.valueOf(r0 & 14));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r9 = false;
            goto L22
        L5:
            if (r6.changed(r4) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r7;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$7, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass7 implements Function1<Integer, Object> {
        final /* synthetic */ T[] $items;
        final /* synthetic */ Function1<T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(Function1<? super T, ? extends Object> r1, T[] r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$key.invoke(this.$items[r2]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$8, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass8 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
        final /* synthetic */ T[] $items;
        final /* synthetic */ Function2<LazyGridItemSpanScope, T, GridItemSpan> $span;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> r1, T[] r2) {
            this.$span = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return GridItemSpan.m1187boximpl(m1201invoke_orMbw((LazyGridItemSpanScope) r1, ((Number) r2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m1201invoke_orMbw(LazyGridItemSpanScope r2, int r3) {
            return ((GridItemSpan) this.$span.invoke(r2, this.$items[r3])).m1194unboximpl();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$items$9, reason: invalid class name */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass9 implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass9(Function1<? super T, ? extends Object> r1, T[] r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$contentType.invoke(this.$items[r2]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$10, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C016110 implements Function4<LazyGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function5<LazyGridItemScope, Integer, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C016110(Function5<? super LazyGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r1, T[] r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyGridItemScope r10, int r11, Composer r12, int r13) {
            ComposerKt.sourceInformation(r12, "CN(it)650@29683L26:LazyGridDsl.kt#7791vq");
            if ((r13 & 6) == 0) goto L5;
            int r0 = r13;
        L11:
            if ((r13 & 48) != 0) goto L18;
            if (r12.changed(r11) == false) goto L15;
            int r14 = 32;
        L16:
            r0 = r0 | r14;
            goto L18
        L15:
            r14 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r15 = true;
        L22:
            if (r12.shouldExecute(r15, r0 & 1) == true) goto L24;
            r12.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(49283819, r0, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:650)");
        L26:
            this.$itemContent.invoke(r10, Integer.valueOf(r11), this.$items[r11], r12, Integer.valueOf(r0 & 126));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r15 = false;
            goto L22
        L5:
            if (r12.changed(r10) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r13;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01622 implements Function1<Integer, Object> {
        final /* synthetic */ List<T> $items;
        final /* synthetic */ Function2<Integer, T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public C01622(Function2<? super Integer, ? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$key.invoke(Integer.valueOf(r3), this.$items.get(r3));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01633 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
        final /* synthetic */ List<T> $items;
        final /* synthetic */ Function3<LazyGridItemSpanScope, Integer, T, GridItemSpan> $span;

        /* JADX WARN: Multi-variable type inference failed */
        public C01633(Function3<? super LazyGridItemSpanScope, ? super Integer, ? super T, GridItemSpan> r1, List<? extends T> r2) {
            this.$span = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return GridItemSpan.m1187boximpl(m1202invoke_orMbw((LazyGridItemSpanScope) r1, ((Number) r2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m1202invoke_orMbw(LazyGridItemSpanScope r3, int r4) {
            return ((GridItemSpan) this.$span.invoke(r3, Integer.valueOf(r4), this.$items.get(r4))).m1194unboximpl();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01644 implements Function1<Integer, Object> {
        final /* synthetic */ Function2<Integer, T, Object> $contentType;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01644(Function2<? super Integer, ? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$contentType.invoke(Integer.valueOf(r3), this.$items.get(r3));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01655 implements Function4<LazyGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function5<LazyGridItemScope, Integer, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01655(Function5<? super LazyGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r1, List<? extends T> r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyGridItemScope r10, int r11, Composer r12, int r13) {
            ComposerKt.sourceInformation(r12, "CN(it)576@25926L26:LazyGridDsl.kt#7791vq");
            if ((r13 & 6) == 0) goto L5;
            int r0 = r13;
        L11:
            if ((r13 & 48) != 0) goto L18;
            if (r12.changed(r11) == false) goto L15;
            int r14 = 32;
        L16:
            r0 = r0 | r14;
            goto L18
        L15:
            r14 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r15 = true;
        L22:
            if (r12.shouldExecute(r15, r0 & 1) == true) goto L24;
            r12.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(-1942245546, r0, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:576)");
        L26:
            this.$itemContent.invoke(r10, Integer.valueOf(r11), this.$items.get(r11), r12, Integer.valueOf(r0 & 126));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r15 = false;
            goto L22
        L5:
            if (r12.changed(r10) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r13;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$7, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01677 implements Function1<Integer, Object> {
        final /* synthetic */ T[] $items;
        final /* synthetic */ Function2<Integer, T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public C01677(Function2<? super Integer, ? super T, ? extends Object> r1, T[] r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$key.invoke(Integer.valueOf(r3), this.$items[r3]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01688 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
        final /* synthetic */ T[] $items;
        final /* synthetic */ Function3<LazyGridItemSpanScope, Integer, T, GridItemSpan> $span;

        /* JADX WARN: Multi-variable type inference failed */
        public C01688(Function3<? super LazyGridItemSpanScope, ? super Integer, ? super T, GridItemSpan> r1, T[] r2) {
            this.$span = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return GridItemSpan.m1187boximpl(m1203invoke_orMbw((LazyGridItemSpanScope) r1, ((Number) r2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m1203invoke_orMbw(LazyGridItemSpanScope r3, int r4) {
            return ((GridItemSpan) this.$span.invoke(r3, Integer.valueOf(r4), this.$items[r4])).m1194unboximpl();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridDslKt$itemsIndexed$9, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01699 implements Function1<Integer, Object> {
        final /* synthetic */ Function2<Integer, T, Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01699(Function2<? super Integer, ? super T, ? extends Object> r1, T[] r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$contentType.invoke(Integer.valueOf(r3), this.$items[r3]);
        }
    }

    public static /* synthetic */ Unit $r8$lambda$BYVSQZu1i8aTt3OwuWOzS_QFQZA(GridCells r0, Modifier r1, LazyGridState r2, PaddingValues r3, boolean r4, Arrangement.Vertical r5, Arrangement.Horizontal r6, FlingBehavior r7, boolean r8, Function1 r9, int r10, int r11, Composer r12, int r13) {
        return LazyVerticalGrid$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$RZ3nj3tzZ6JLnbwJCGCrlbm5nIw(GridCells r0, Modifier r1, LazyGridState r2, PaddingValues r3, boolean r4, Arrangement.Vertical r5, Arrangement.Horizontal r6, FlingBehavior r7, boolean r8, OverscrollEffect r9, Function1 r10, int r11, int r12, int r13, Composer r14, int r15) {
        return LazyVerticalGrid$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    public static /* synthetic */ Unit $r8$lambda$SCyaEuT1W1Wp8TWmCHtStdcRztM(GridCells r0, Modifier r1, LazyGridState r2, PaddingValues r3, boolean r4, Arrangement.Horizontal r5, Arrangement.Vertical r6, FlingBehavior r7, boolean r8, Function1 r9, int r10, int r11, Composer r12, int r13) {
        return LazyHorizontalGrid$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ LazyGridSlots $r8$lambda$Tzoazog980pG0f6ZDmTydJBI3Eg(GridCells r0, Arrangement.Horizontal r1, Density r2, Constraints r3) {
        return rememberColumnWidthSums$lambda$9$lambda$8(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$jjw7x-A-9-yuVh87wgTRYCYcwgE, reason: not valid java name */
    public static /* synthetic */ Unit m1197$r8$lambda$jjw7xA9yuVh87wgTRYCYcwgE(GridCells r0, Modifier r1, LazyGridState r2, PaddingValues r3, boolean r4, Arrangement.Horizontal r5, Arrangement.Vertical r6, FlingBehavior r7, boolean r8, OverscrollEffect r9, Function1 r10, int r11, int r12, int r13, Composer r14, int r15) {
        return LazyHorizontalGrid$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    public static /* synthetic */ LazyGridSlots $r8$lambda$xTLvR4evaDvFdI93c1LcKM7xoJk(GridCells r0, Arrangement.Vertical r1, Density r2, Constraints r3) {
        return rememberRowHeightSums$lambda$15$lambda$14(r0, r1, r2, r3);
    }

    private static final Unit LazyHorizontalGrid$lambda$2(GridCells r16, Modifier r17, LazyGridState r18, PaddingValues r19, boolean r20, Arrangement.Horizontal r21, Arrangement.Vertical r22, FlingBehavior r23, boolean r24, OverscrollEffect r25, Function1 r26, int r27, int r28, int r29, Composer r30, int r31) {
        LazyHorizontalGrid(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r30, RecomposeScopeImplKt.updateChangedFlags(r27 | 1), RecomposeScopeImplKt.updateChangedFlags(r28), r29);
        return Unit.INSTANCE;
    }

    private static final Unit LazyHorizontalGrid$lambda$3(GridCells r14, Modifier r15, LazyGridState r16, PaddingValues r17, boolean r18, Arrangement.Horizontal r19, Arrangement.Vertical r20, FlingBehavior r21, boolean r22, Function1 r23, int r24, int r25, Composer r26, int r27) {
        LazyHorizontalGrid(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit LazyVerticalGrid$lambda$0(GridCells r16, Modifier r17, LazyGridState r18, PaddingValues r19, boolean r20, Arrangement.Vertical r21, Arrangement.Horizontal r22, FlingBehavior r23, boolean r24, OverscrollEffect r25, Function1 r26, int r27, int r28, int r29, Composer r30, int r31) {
        LazyVerticalGrid(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r30, RecomposeScopeImplKt.updateChangedFlags(r27 | 1), RecomposeScopeImplKt.updateChangedFlags(r28), r29);
        return Unit.INSTANCE;
    }

    private static final Unit LazyVerticalGrid$lambda$1(GridCells r14, Modifier r15, LazyGridState r16, PaddingValues r17, boolean r18, Arrangement.Vertical r19, Arrangement.Horizontal r20, FlingBehavior r21, boolean r22, Function1 r23, int r24, int r25, Composer r26, int r27) {
        LazyVerticalGrid(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ List access$calculateCellsCrossAxisSizeImpl(int r0, int r1, int r2) {
        return calculateCellsCrossAxisSizeImpl(r0, r1, r2);
    }

    public static final void LazyVerticalGrid(final GridCells r31, Modifier r32, LazyGridState r33, PaddingValues r34, boolean r35, Arrangement.Vertical r36, Arrangement.Horizontal r37, FlingBehavior r38, boolean r39, OverscrollEffect r40, final Function1<? super LazyGridScope, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r2 = r42.startRestartGroup(-2072102870);
        ComposerKt.sourceInformation(r2, "C(LazyVerticalGrid)N(columns,modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalArrangement,flingBehavior,userScrollEnabled,overscrollEffect,content)81@3849L55,80@3823L511:LazyGridDsl.kt#7791vq");
        if ((r45 & 1) == 0) goto L6;
        int r3 = r43 | 6;
    L13:
        int r6 = r45 & 2;
        if (r6 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r7 = r32;
    L25:
        if ((r43 & 384) == 0) goto L27;
        LazyGridState r8 = r33;
    L35:
        int r9 = r45 & 8;
        if (r9 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        PaddingValues r10 = r34;
    L46:
        int r11 = r45 & 16;
        if (r11 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        boolean r13 = r35;
    L58:
        if ((r43 & 196608) != 0) goto L67;
        if ((r45 & 32) == 0) goto L62;
    L64:
        int r16 = 65536;
    L65:
        r3 = r3 | r16;
        goto L67
    L62:
        if (r2.changed(r36) == false) goto L64;
        r16 = 131072;
    L67:
        int r17 = r45 & 64;
        if (r17 == 0) goto L71;
        r3 = r3 | 1572864;
    L77:
        Arrangement.Horizontal r15 = r37;
    L79:
        if ((r43 & 12582912) != 0) goto L89;
        if ((r45 & 128) != 0) goto L86;
        if (r2.changed(r38) == false) goto L86;
        int r19 = 8388608;
    L87:
        r3 = r3 | r19;
    L86:
        r19 = 4194304;
    L89:
        int r4 = r45 & 256;
        if (r4 == 0) goto L93;
        r3 = r3 | 100663296;
    L100:
        if ((r43 & 805306368) != 0) goto L111;
        if ((r45 & 512) != 0) goto L107;
        if (r2.changed(r40) == false) goto L107;
        int r20 = 536870912;
    L108:
        r3 = r3 | r20;
    L107:
        r20 = 268435456;
    L111:
        if ((r45 & 1024) == 0) goto L114;
        int r0 = r44 | 6;
    L121:
        boolean r21 = true;
        if ((r3 & 306783379) == 306783378) goto L124;
    L127:
        boolean r5 = true;
    L129:
        if (r2.shouldExecute(r5, r3 & 1) == false) goto L190;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "69@3290L23,75@3650L15,77@3748L26");
        if ((r43 & 1) != 0) goto L133;
    L148:
        if (r6 == 0) goto L150;
        Modifier r12 = (Modifier) Modifier.Companion;
    L152:
        if ((r45 & 4) == 0) goto L154;
        LazyGridState r14 = LazyGridStateKt.rememberLazyGridState(0, 0, r2, 0, 3);
        r3 = r3 & (-897);
    L155:
        if (r9 == 0) goto L157;
        PaddingValues r18 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L158:
        if (r11 == 0) goto L161;
        r13 = false;
    L161:
        if ((r45 & 32) == 0) goto L167;
        Arrangement r22 = Arrangement.INSTANCE;
        if (r13 == true) goto L165;
        Arrangement.Vertical r23 = r22.getTop();
    L166:
        r3 = r3 & (-458753);
    L168:
        if (r17 == 0) goto L170;
        Arrangement.Horizontal r110 = Arrangement.INSTANCE.getStart();
    L172:
        if ((r45 & 128) == 0) goto L174;
        FlingBehavior r111 = ScrollableDefaults.INSTANCE.flingBehavior(r2, 6);
        r3 = r3 & (-29360129);
    L175:
        if (r4 != 0) goto L179;
        r21 = r39;
    L179:
        if ((r45 & 512) == 0) goto L181;
        r3 = r3 & (-1879048193);
        OverscrollEffect r24 = OverscrollKt.rememberOverscrollEffect(r2, 0);
    L182:
        LazyGridState r112 = r14;
        PaddingValues r113 = r18;
        Arrangement.Vertical r25 = r23;
        FlingBehavior r26 = r111;
        boolean r114 = r13;
        boolean r27 = r21;
        int r28 = -2072102870;
    L183:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L186;
        ComposerKt.traceEventStart(r28, r3, r0, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:79)");
    L186:
        int r29 = r3 >> 3;
        Composer r210 = r2;
        Arrangement.Horizontal r211 = r110;
        LazyGridKt.LazyGrid(r12, r112, rememberColumnWidthSums(r31, r110, r2, (r3 & 14) | ((r3 >> 15) & 112)), r113, r114, true, r26, r27, r24, r25, r211, r41, r210, ((r29 & 234881024) | (((((((r29 & 14) | 196608) | (r29 & 112)) | (r3 & 7168)) | (57344 & r3)) | (3670016 & r29)) | (29360128 & r29))) | ((r3 << 12) & 1879048192), ((r3 >> 18) & 14) | ((r0 << 3) & 112), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L189;
        ComposerKt.traceEventEnd();
    L189:
        final Modifier r30 = r12;
        final LazyGridState r46 = r112;
        final PaddingValues r47 = r113;
        final boolean r48 = r114;
        final FlingBehavior r49 = r26;
        final boolean r50 = r27;
        final OverscrollEffect r115 = r24;
        final Arrangement.Vertical r51 = r25;
        final Arrangement.Horizontal r52 = r211;
    L191:
        ScopeUpdateScope r116 = r210.endRestartGroup();
        if (r116 == null) goto L195;
        r116.updateScope(new LazyGridDslKt$$ExternalSyntheticLambda2(r31, r30, r46, r47, r48, r51, r52, r49, r50, r115, r41, r43, r44, r45));
        return;
    L195:
        return;
    L181:
        r24 = r40;
        goto L182
    L174:
        r111 = r38;
        goto L175
    L170:
        r110 = r15;
        goto L172
    L165:
        r23 = r22.getBottom();
        goto L166
    L167:
        r23 = r36;
        goto L168
    L157:
        r18 = r10;
        goto L158
    L154:
        r14 = r8;
        goto L155
    L150:
        r12 = r7;
        goto L152
    L133:
        if (r2.getDefaultsInvalid() == true) goto L148;
        r2.skipToGroupEnd();
        if ((r45 & 4) == 0) goto L139;
        r3 = r3 & (-897);
    L139:
        if ((r45 & 32) == 0) goto L142;
        r3 = r3 & (-458753);
    L142:
        if ((r45 & 128) == 0) goto L145;
        r3 = r3 & (-29360129);
    L145:
        if ((r45 & 512) == 0) goto L147;
        r3 = r3 & (-1879048193);
    L147:
        r25 = r36;
        r26 = r38;
        r27 = r39;
        r24 = r40;
        r112 = r8;
        r113 = r10;
        r114 = r13;
        r110 = r15;
        r28 = -2072102870;
        r12 = r7;
        goto L183
    L190:
        r210 = r2;
        r210.skipToGroupEnd();
        r51 = r36;
        r50 = r39;
        r30 = r7;
        r46 = r8;
        r47 = r10;
        r48 = r13;
        r52 = r15;
        r49 = r38;
        r115 = r40;
        goto L191
    L124:
        if ((r0 & 3) != 2) goto L127;
        r5 = false;
        goto L129
    L114:
        if ((r44 & 6) == 0) goto L116;
        r0 = r44;
        goto L121
    L116:
        if (r2.changedInstance(r41) == false) goto L118;
        int r212 = 4;
    L119:
        r0 = r44 | r212;
        goto L121
    L118:
        r212 = 2;
        goto L119
    L93:
        if ((r43 & 100663296) != 0) goto L100;
        if (r2.changed(r39) == false) goto L97;
        int r213 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r3 = r3 | r213;
        goto L100
    L97:
        r213 = 33554432;
        goto L98
    L71:
        if ((r43 & 1572864) != 0) goto L77;
        r15 = r37;
        if (r2.changed(r15) == false) goto L75;
        int r117 = 1048576;
    L76:
        r3 = r3 | r117;
        goto L79
    L75:
        r117 = 524288;
        goto L76
    L50:
        if ((r43 & 24576) != 0) goto L56;
        r13 = r35;
        if (r2.changed(r13) == false) goto L54;
        int r118 = 16384;
    L55:
        r3 = r3 | r118;
        goto L58
    L54:
        r118 = 8192;
        goto L55
    L39:
        if ((r43 & 3072) != 0) goto L45;
        r10 = r34;
        if (r2.changed(r10) == false) goto L43;
        int r119 = 2048;
    L44:
        r3 = r3 | r119;
        goto L46
    L43:
        r119 = 1024;
        goto L44
    L27:
        if ((r45 & 4) != 0) goto L31;
        r8 = r33;
        if (r2.changed(r8) == false) goto L32;
        int r53 = 256;
    L33:
        r3 = r3 | r53;
    L32:
        r53 = 128;
        goto L33
    L31:
        r8 = r33;
        goto L32
    L17:
        if ((r43 & 48) != 0) goto L23;
        r7 = r32;
        if (r2.changed(r7) == false) goto L21;
        int r54 = 32;
    L22:
        r3 = r3 | r54;
        goto L25
    L21:
        r54 = 16;
        goto L22
    L6:
        if ((r43 & 6) == 0) goto L8;
        r3 = r43;
        goto L13
    L8:
        if (r2.changed(r31) == false) goto L10;
        int r55 = 4;
    L11:
        r3 = r55 | r43;
        goto L13
    L10:
        r55 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyVerticalGrid(final GridCells r28, Modifier r29, LazyGridState r30, PaddingValues r31, boolean r32, Arrangement.Vertical r33, Arrangement.Horizontal r34, FlingBehavior r35, boolean r36, final Function1 r37, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(1485410512);
        ComposerKt.sourceInformation(r1, "C(LazyVerticalGrid)N(columns,modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalArrangement,flingBehavior,userScrollEnabled,content)121@5397L26,111@5001L456:LazyGridDsl.kt#7791vq");
        if ((r40 & 1) == 0) goto L5;
        int r2 = r39 | 6;
        GridCells r13 = r28;
    L13:
        int r3 = r40 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L25:
        if ((r39 & 384) == 0) goto L27;
        LazyGridState r5 = r30;
    L35:
        int r6 = r40 & 8;
        if (r6 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        PaddingValues r7 = r31;
    L46:
        int r8 = r40 & 16;
        if (r8 == 0) goto L50;
        r2 = r2 | 24576;
    L56:
        boolean r9 = r32;
    L58:
        if ((196608 & r39) == 0) goto L60;
        Arrangement.Vertical r10 = r33;
    L68:
        int r14 = r40 & 64;
        if (r14 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        Arrangement.Horizontal r15 = r34;
    L80:
        if ((r39 & 12582912) != 0) goto L90;
        if ((r40 & 128) != 0) goto L87;
        if (r1.changed(r35) == false) goto L87;
        int r17 = 8388608;
    L88:
        r2 = r2 | r17;
    L87:
        r17 = 4194304;
    L90:
        int r0 = r40 & 256;
        if (r0 == 0) goto L94;
        r2 = r2 | 100663296;
    L102:
        if ((r40 & 512) == 0) goto L105;
        r2 = r2 | 805306368;
    L113:
        if ((r2 & 306783379) == 306783378) goto L115;
        boolean r4 = true;
    L117:
        if (r1.shouldExecute(r4, r2 & 1) == false) goto L169;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "101@4538L23,107@4898L15");
        if ((r39 & 1) != 0) goto L121;
    L133:
        if (r3 == 0) goto L135;
        Modifier r11 = (Modifier) Modifier.Companion;
    L137:
        if ((r40 & 4) == 0) goto L139;
        r5 = LazyGridStateKt.rememberLazyGridState(0, 0, r1, 0, 3);
        r2 = r2 & (-897);
    L139:
        if (r6 == 0) goto L141;
        PaddingValues r12 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L142:
        if (r8 == 0) goto L145;
        r9 = false;
    L145:
        if ((r40 & 32) == 0) goto L151;
        Arrangement r16 = Arrangement.INSTANCE;
        if (r9 == true) goto L149;
        Arrangement.Vertical r18 = r16.getTop();
    L150:
        r2 = r2 & (-458753);
    L152:
        if (r14 == 0) goto L154;
        Arrangement.Horizontal r19 = Arrangement.INSTANCE.getStart();
    L156:
        if ((r40 & 128) == 0) goto L158;
        FlingBehavior r110 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r2 = r2 & (-29360129);
    L159:
        if (r0 == 0) goto L161;
        Modifier r111 = r11;
        LazyGridState r112 = r5;
        PaddingValues r113 = r12;
        Arrangement.Horizontal r114 = r19;
        boolean r115 = r9;
        FlingBehavior r20 = r110;
        boolean r21 = true;
        int r22 = 1485410512;
        Arrangement.Vertical r116 = r18;
    L162:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L165;
        ComposerKt.traceEventStart(r22, r2, -1, "androidx.compose.foundation.lazy.grid.LazyVerticalGrid (LazyGridDsl.kt:110)");
    L165:
        Composer r24 = r1;
        LazyVerticalGrid(r13, r111, r112, r113, r115, r116, r114, r20, r21, OverscrollKt.rememberOverscrollEffect(r1, 0), r37, r24, r2 & 268435454, (r2 >> 27) & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L168;
        ComposerKt.traceEventEnd();
    L168:
        final Modifier r23 = r111;
        final LazyGridState r25 = r112;
        final PaddingValues r26 = r113;
        final boolean r27 = r115;
        final Arrangement.Vertical r41 = r116;
        final Arrangement.Horizontal r42 = r114;
        final FlingBehavior r43 = r20;
        final boolean r44 = r21;
    L170:
        ScopeUpdateScope r117 = r24.endRestartGroup();
        if (r117 == null) goto L174;
        r117.updateScope(new LazyGridDslKt$$ExternalSyntheticLambda1(r28, r23, r25, r26, r27, r41, r42, r43, r44, r37, r39, r40));
        return;
    L174:
        return;
    L161:
        r21 = r36;
        r111 = r11;
        r112 = r5;
        r113 = r12;
        r116 = r18;
        r114 = r19;
        r115 = r9;
        r20 = r110;
        r22 = 1485410512;
        goto L162
    L158:
        r110 = r35;
        goto L159
    L154:
        r19 = r15;
        goto L156
    L149:
        r18 = r16.getBottom();
        goto L150
    L151:
        r18 = r10;
        goto L152
    L141:
        r12 = r7;
        goto L142
    L135:
        r11 = r29;
        goto L137
    L121:
        if (r1.getDefaultsInvalid() == true) goto L133;
        r1.skipToGroupEnd();
        if ((r40 & 4) == 0) goto L127;
        r2 = r2 & (-897);
    L127:
        if ((r40 & 32) == 0) goto L130;
        r2 = r2 & (-458753);
    L130:
        if ((r40 & 128) == 0) goto L132;
        r2 = r2 & (-29360129);
    L132:
        r111 = r29;
        r20 = r35;
        r21 = r36;
        r113 = r7;
        r115 = r9;
        r116 = r10;
        r114 = r15;
        r22 = 1485410512;
        r112 = r5;
        goto L162
    L169:
        r24 = r1;
        r24.skipToGroupEnd();
        r23 = r29;
        r43 = r35;
        r25 = r5;
        r26 = r7;
        r27 = r9;
        r41 = r10;
        r42 = r15;
        r44 = r36;
        goto L170
    L115:
        r4 = false;
        goto L117
    L105:
        if ((r39 & 805306368) != 0) goto L113;
        if (r1.changedInstance(r37) == false) goto L109;
        int r118 = 536870912;
    L110:
        r2 = r2 | r118;
        goto L113
    L109:
        r118 = 268435456;
        goto L110
    L94:
        if ((r39 & 100663296) != 0) goto L102;
        if (r1.changed(r36) == false) goto L98;
        int r119 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        r2 = r2 | r119;
        goto L102
    L98:
        r119 = 33554432;
        goto L99
    L72:
        if ((1572864 & r39) != 0) goto L78;
        r15 = r34;
        if (r1.changed(r15) == false) goto L76;
        int r120 = 1048576;
    L77:
        r2 = r2 | r120;
        goto L80
    L76:
        r120 = 524288;
        goto L77
    L60:
        if ((r40 & 32) != 0) goto L64;
        r10 = r33;
        if (r1.changed(r10) == false) goto L65;
        int r121 = 131072;
    L66:
        r2 = r2 | r121;
    L65:
        r121 = 65536;
        goto L66
    L64:
        r10 = r33;
        goto L65
    L50:
        if ((r39 & 24576) != 0) goto L56;
        r9 = r32;
        if (r1.changed(r9) == false) goto L54;
        int r122 = 16384;
    L55:
        r2 = r2 | r122;
        goto L58
    L54:
        r122 = 8192;
        goto L55
    L39:
        if ((r39 & 3072) != 0) goto L45;
        r7 = r31;
        if (r1.changed(r7) == false) goto L43;
        int r45 = 2048;
    L44:
        r2 = r2 | r45;
        goto L46
    L43:
        r45 = 1024;
        goto L44
    L27:
        if ((r40 & 4) != 0) goto L31;
        r5 = r30;
        if (r1.changed(r5) == false) goto L32;
        int r46 = 256;
    L33:
        r2 = r2 | r46;
    L32:
        r46 = 128;
        goto L33
    L31:
        r5 = r30;
        goto L32
    L17:
        if ((r39 & 48) != 0) goto L25;
        if (r1.changed(r29) == false) goto L21;
        int r47 = 32;
    L22:
        r2 = r2 | r47;
        goto L25
    L21:
        r47 = 16;
        goto L22
    L5:
        r13 = r28;
        if ((r39 & 6) == 0) goto L8;
        r2 = r39;
        goto L13
    L8:
        if (r1.changed(r13) == false) goto L10;
        int r48 = 4;
    L11:
        r2 = r48 | r39;
        goto L13
    L10:
        r48 = 2;
        goto L11
    }

    public static final void LazyHorizontalGrid(final GridCells r31, Modifier r32, LazyGridState r33, PaddingValues r34, boolean r35, Arrangement.Horizontal r36, Arrangement.Vertical r37, FlingBehavior r38, boolean r39, OverscrollEffect r40, final Function1<? super LazyGridScope, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r2 = r42.startRestartGroup(635941664);
        ComposerKt.sourceInformation(r2, "C(LazyHorizontalGrid)N(rows,modifier,state,contentPadding,reverseLayout,horizontalArrangement,verticalArrangement,flingBehavior,userScrollEnabled,overscrollEffect,content)170@7824L48,169@7798L505:LazyGridDsl.kt#7791vq");
        if ((r45 & 1) == 0) goto L6;
        int r3 = r43 | 6;
    L13:
        int r6 = r45 & 2;
        if (r6 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r7 = r32;
    L25:
        if ((r43 & 384) == 0) goto L27;
        LazyGridState r8 = r33;
    L35:
        int r9 = r45 & 8;
        if (r9 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        PaddingValues r10 = r34;
    L46:
        int r11 = r45 & 16;
        if (r11 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        boolean r13 = r35;
    L58:
        if ((r43 & 196608) != 0) goto L67;
        if ((r45 & 32) == 0) goto L62;
    L64:
        int r16 = 65536;
    L65:
        r3 = r3 | r16;
        goto L67
    L62:
        if (r2.changed(r36) == false) goto L64;
        r16 = 131072;
    L67:
        int r17 = r45 & 64;
        if (r17 == 0) goto L71;
        r3 = r3 | 1572864;
    L77:
        Arrangement.Vertical r15 = r37;
    L79:
        if ((r43 & 12582912) != 0) goto L89;
        if ((r45 & 128) != 0) goto L86;
        if (r2.changed(r38) == false) goto L86;
        int r19 = 8388608;
    L87:
        r3 = r3 | r19;
    L86:
        r19 = 4194304;
    L89:
        int r4 = r45 & 256;
        if (r4 == 0) goto L93;
        r3 = r3 | 100663296;
    L100:
        if ((r43 & 805306368) != 0) goto L111;
        if ((r45 & 512) != 0) goto L107;
        if (r2.changed(r40) == false) goto L107;
        int r20 = 536870912;
    L108:
        r3 = r3 | r20;
    L107:
        r20 = 268435456;
    L111:
        if ((r45 & 1024) == 0) goto L114;
        int r0 = r44 | 6;
    L121:
        boolean r21 = true;
        if ((r3 & 306783379) == 306783378) goto L124;
    L127:
        boolean r5 = true;
    L129:
        if (r2.shouldExecute(r5, r3 & 1) == false) goto L190;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "158@7268L23,164@7625L15,166@7723L26");
        if ((r43 & 1) != 0) goto L133;
    L148:
        if (r6 == 0) goto L150;
        Modifier r12 = (Modifier) Modifier.Companion;
    L152:
        if ((r45 & 4) == 0) goto L154;
        LazyGridState r14 = LazyGridStateKt.rememberLazyGridState(0, 0, r2, 0, 3);
        r3 = r3 & (-897);
    L155:
        if (r9 == 0) goto L157;
        PaddingValues r18 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L158:
        if (r11 == 0) goto L161;
        r13 = false;
    L161:
        if ((r45 & 32) == 0) goto L167;
        Arrangement r22 = Arrangement.INSTANCE;
        if (r13 == true) goto L165;
        Arrangement.Horizontal r23 = r22.getStart();
    L166:
        r3 = r3 & (-458753);
    L168:
        if (r17 == 0) goto L170;
        Arrangement.Vertical r110 = Arrangement.INSTANCE.getTop();
    L172:
        if ((r45 & 128) == 0) goto L174;
        FlingBehavior r111 = ScrollableDefaults.INSTANCE.flingBehavior(r2, 6);
        r3 = r3 & (-29360129);
    L175:
        if (r4 != 0) goto L179;
        r21 = r39;
    L179:
        if ((r45 & 512) == 0) goto L181;
        r3 = r3 & (-1879048193);
        OverscrollEffect r24 = OverscrollKt.rememberOverscrollEffect(r2, 0);
    L182:
        LazyGridState r112 = r14;
        PaddingValues r113 = r18;
        Arrangement.Horizontal r25 = r23;
        FlingBehavior r26 = r111;
        boolean r114 = r13;
        boolean r27 = r21;
        int r28 = 635941664;
    L183:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L186;
        ComposerKt.traceEventStart(r28, r3, r0, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:168)");
    L186:
        int r29 = r3 >> 15;
        int r30 = r3 >> 3;
        Composer r210 = r2;
        Arrangement.Vertical r211 = r110;
        LazyGridKt.LazyGrid(r12, r112, rememberRowHeightSums(r31, r110, r2, (r3 & 14) | (r29 & 112)), r113, r114, false, r26, r27, r24, r211, r25, r41, r210, ((r30 & 234881024) | (((((((r30 & 14) | 196608) | (r30 & 112)) | (r3 & 7168)) | (57344 & r3)) | (3670016 & r30)) | (29360128 & r30))) | ((r3 << 9) & 1879048192), (r29 & 14) | ((r0 << 3) & 112), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L189;
        ComposerKt.traceEventEnd();
    L189:
        final Modifier r46 = r12;
        final LazyGridState r47 = r112;
        final PaddingValues r48 = r113;
        final boolean r49 = r114;
        final FlingBehavior r50 = r26;
        final boolean r51 = r27;
        final OverscrollEffect r115 = r24;
        final Arrangement.Vertical r52 = r211;
        final Arrangement.Horizontal r53 = r25;
    L191:
        ScopeUpdateScope r116 = r210.endRestartGroup();
        if (r116 == null) goto L195;
        r116.updateScope(new LazyGridDslKt$$ExternalSyntheticLambda4(r31, r46, r47, r48, r49, r53, r52, r50, r51, r115, r41, r43, r44, r45));
        return;
    L195:
        return;
    L181:
        r24 = r40;
        goto L182
    L174:
        r111 = r38;
        goto L175
    L170:
        r110 = r15;
        goto L172
    L165:
        r23 = r22.getEnd();
        goto L166
    L167:
        r23 = r36;
        goto L168
    L157:
        r18 = r10;
        goto L158
    L154:
        r14 = r8;
        goto L155
    L150:
        r12 = r7;
        goto L152
    L133:
        if (r2.getDefaultsInvalid() == true) goto L148;
        r2.skipToGroupEnd();
        if ((r45 & 4) == 0) goto L139;
        r3 = r3 & (-897);
    L139:
        if ((r45 & 32) == 0) goto L142;
        r3 = r3 & (-458753);
    L142:
        if ((r45 & 128) == 0) goto L145;
        r3 = r3 & (-29360129);
    L145:
        if ((r45 & 512) == 0) goto L147;
        r3 = r3 & (-1879048193);
    L147:
        r25 = r36;
        r26 = r38;
        r27 = r39;
        r24 = r40;
        r112 = r8;
        r113 = r10;
        r114 = r13;
        r110 = r15;
        r28 = 635941664;
        r12 = r7;
        goto L183
    L190:
        r210 = r2;
        r210.skipToGroupEnd();
        r53 = r36;
        r51 = r39;
        r46 = r7;
        r47 = r8;
        r48 = r10;
        r49 = r13;
        r52 = r15;
        r50 = r38;
        r115 = r40;
        goto L191
    L124:
        if ((r0 & 3) != 2) goto L127;
        r5 = false;
        goto L129
    L114:
        if ((r44 & 6) == 0) goto L116;
        r0 = r44;
        goto L121
    L116:
        if (r2.changedInstance(r41) == false) goto L118;
        int r212 = 4;
    L119:
        r0 = r44 | r212;
        goto L121
    L118:
        r212 = 2;
        goto L119
    L93:
        if ((r43 & 100663296) != 0) goto L100;
        if (r2.changed(r39) == false) goto L97;
        int r213 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r3 = r3 | r213;
        goto L100
    L97:
        r213 = 33554432;
        goto L98
    L71:
        if ((r43 & 1572864) != 0) goto L77;
        r15 = r37;
        if (r2.changed(r15) == false) goto L75;
        int r117 = 1048576;
    L76:
        r3 = r3 | r117;
        goto L79
    L75:
        r117 = 524288;
        goto L76
    L50:
        if ((r43 & 24576) != 0) goto L56;
        r13 = r35;
        if (r2.changed(r13) == false) goto L54;
        int r118 = 16384;
    L55:
        r3 = r3 | r118;
        goto L58
    L54:
        r118 = 8192;
        goto L55
    L39:
        if ((r43 & 3072) != 0) goto L45;
        r10 = r34;
        if (r2.changed(r10) == false) goto L43;
        int r119 = 2048;
    L44:
        r3 = r3 | r119;
        goto L46
    L43:
        r119 = 1024;
        goto L44
    L27:
        if ((r45 & 4) != 0) goto L31;
        r8 = r33;
        if (r2.changed(r8) == false) goto L32;
        int r54 = 256;
    L33:
        r3 = r3 | r54;
    L32:
        r54 = 128;
        goto L33
    L31:
        r8 = r33;
        goto L32
    L17:
        if ((r43 & 48) != 0) goto L23;
        r7 = r32;
        if (r2.changed(r7) == false) goto L21;
        int r55 = 32;
    L22:
        r3 = r3 | r55;
        goto L25
    L21:
        r55 = 16;
        goto L22
    L6:
        if ((r43 & 6) == 0) goto L8;
        r3 = r43;
        goto L13
    L8:
        if (r2.changed(r31) == false) goto L10;
        int r56 = 4;
    L11:
        r3 = r56 | r43;
        goto L13
    L10:
        r56 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyHorizontalGrid(final GridCells r28, Modifier r29, LazyGridState r30, PaddingValues r31, boolean r32, Arrangement.Horizontal r33, Arrangement.Vertical r34, FlingBehavior r35, boolean r36, final Function1 r37, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(2123608858);
        ComposerKt.sourceInformation(r1, "C(LazyHorizontalGrid)N(rows,modifier,state,contentPadding,reverseLayout,horizontalArrangement,verticalArrangement,flingBehavior,userScrollEnabled,content)210@9358L26,200@8966L452:LazyGridDsl.kt#7791vq");
        if ((r40 & 1) == 0) goto L5;
        int r2 = r39 | 6;
        GridCells r13 = r28;
    L13:
        int r3 = r40 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L25:
        if ((r39 & 384) == 0) goto L27;
        LazyGridState r5 = r30;
    L35:
        int r6 = r40 & 8;
        if (r6 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        PaddingValues r7 = r31;
    L46:
        int r8 = r40 & 16;
        if (r8 == 0) goto L50;
        r2 = r2 | 24576;
    L56:
        boolean r9 = r32;
    L58:
        if ((196608 & r39) == 0) goto L60;
        Arrangement.Horizontal r10 = r33;
    L68:
        int r14 = r40 & 64;
        if (r14 == 0) goto L72;
        r2 = r2 | 1572864;
    L78:
        Arrangement.Vertical r15 = r34;
    L80:
        if ((r39 & 12582912) != 0) goto L90;
        if ((r40 & 128) != 0) goto L87;
        if (r1.changed(r35) == false) goto L87;
        int r17 = 8388608;
    L88:
        r2 = r2 | r17;
    L87:
        r17 = 4194304;
    L90:
        int r0 = r40 & 256;
        if (r0 == 0) goto L94;
        r2 = r2 | 100663296;
    L102:
        if ((r40 & 512) == 0) goto L105;
        r2 = r2 | 805306368;
    L113:
        if ((r2 & 306783379) == 306783378) goto L115;
        boolean r4 = true;
    L117:
        if (r1.shouldExecute(r4, r2 & 1) == false) goto L169;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "190@8506L23,196@8863L15");
        if ((r39 & 1) != 0) goto L121;
    L133:
        if (r3 == 0) goto L135;
        Modifier r11 = (Modifier) Modifier.Companion;
    L137:
        if ((r40 & 4) == 0) goto L139;
        r5 = LazyGridStateKt.rememberLazyGridState(0, 0, r1, 0, 3);
        r2 = r2 & (-897);
    L139:
        if (r6 == 0) goto L141;
        PaddingValues r12 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L142:
        if (r8 == 0) goto L145;
        r9 = false;
    L145:
        if ((r40 & 32) == 0) goto L151;
        Arrangement r16 = Arrangement.INSTANCE;
        if (r9 == true) goto L149;
        Arrangement.Horizontal r18 = r16.getStart();
    L150:
        r2 = r2 & (-458753);
    L152:
        if (r14 == 0) goto L154;
        Arrangement.Vertical r19 = Arrangement.INSTANCE.getTop();
    L156:
        if ((r40 & 128) == 0) goto L158;
        FlingBehavior r110 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r2 = r2 & (-29360129);
    L159:
        if (r0 == 0) goto L161;
        Modifier r111 = r11;
        LazyGridState r112 = r5;
        PaddingValues r113 = r12;
        Arrangement.Vertical r114 = r19;
        boolean r115 = r9;
        FlingBehavior r20 = r110;
        boolean r21 = true;
        int r22 = 2123608858;
        Arrangement.Horizontal r116 = r18;
    L162:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L165;
        ComposerKt.traceEventStart(r22, r2, -1, "androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:199)");
    L165:
        Composer r24 = r1;
        LazyHorizontalGrid(r13, r111, r112, r113, r115, r116, r114, r20, r21, OverscrollKt.rememberOverscrollEffect(r1, 0), r37, r24, r2 & 268435454, (r2 >> 27) & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L168;
        ComposerKt.traceEventEnd();
    L168:
        final Modifier r23 = r111;
        final LazyGridState r25 = r112;
        final PaddingValues r26 = r113;
        final boolean r27 = r115;
        final Arrangement.Horizontal r41 = r116;
        final Arrangement.Vertical r42 = r114;
        final FlingBehavior r43 = r20;
        final boolean r44 = r21;
    L170:
        ScopeUpdateScope r117 = r24.endRestartGroup();
        if (r117 == null) goto L174;
        r117.updateScope(new LazyGridDslKt$$ExternalSyntheticLambda5(r28, r23, r25, r26, r27, r41, r42, r43, r44, r37, r39, r40));
        return;
    L174:
        return;
    L161:
        r21 = r36;
        r111 = r11;
        r112 = r5;
        r113 = r12;
        r116 = r18;
        r114 = r19;
        r115 = r9;
        r20 = r110;
        r22 = 2123608858;
        goto L162
    L158:
        r110 = r35;
        goto L159
    L154:
        r19 = r15;
        goto L156
    L149:
        r18 = r16.getEnd();
        goto L150
    L151:
        r18 = r10;
        goto L152
    L141:
        r12 = r7;
        goto L142
    L135:
        r11 = r29;
        goto L137
    L121:
        if (r1.getDefaultsInvalid() == true) goto L133;
        r1.skipToGroupEnd();
        if ((r40 & 4) == 0) goto L127;
        r2 = r2 & (-897);
    L127:
        if ((r40 & 32) == 0) goto L130;
        r2 = r2 & (-458753);
    L130:
        if ((r40 & 128) == 0) goto L132;
        r2 = r2 & (-29360129);
    L132:
        r111 = r29;
        r20 = r35;
        r21 = r36;
        r113 = r7;
        r115 = r9;
        r116 = r10;
        r114 = r15;
        r22 = 2123608858;
        r112 = r5;
        goto L162
    L169:
        r24 = r1;
        r24.skipToGroupEnd();
        r23 = r29;
        r43 = r35;
        r25 = r5;
        r26 = r7;
        r27 = r9;
        r41 = r10;
        r42 = r15;
        r44 = r36;
        goto L170
    L115:
        r4 = false;
        goto L117
    L105:
        if ((r39 & 805306368) != 0) goto L113;
        if (r1.changedInstance(r37) == false) goto L109;
        int r118 = 536870912;
    L110:
        r2 = r2 | r118;
        goto L113
    L109:
        r118 = 268435456;
        goto L110
    L94:
        if ((r39 & 100663296) != 0) goto L102;
        if (r1.changed(r36) == false) goto L98;
        int r119 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        r2 = r2 | r119;
        goto L102
    L98:
        r119 = 33554432;
        goto L99
    L72:
        if ((1572864 & r39) != 0) goto L78;
        r15 = r34;
        if (r1.changed(r15) == false) goto L76;
        int r120 = 1048576;
    L77:
        r2 = r2 | r120;
        goto L80
    L76:
        r120 = 524288;
        goto L77
    L60:
        if ((r40 & 32) != 0) goto L64;
        r10 = r33;
        if (r1.changed(r10) == false) goto L65;
        int r121 = 131072;
    L66:
        r2 = r2 | r121;
    L65:
        r121 = 65536;
        goto L66
    L64:
        r10 = r33;
        goto L65
    L50:
        if ((r39 & 24576) != 0) goto L56;
        r9 = r32;
        if (r1.changed(r9) == false) goto L54;
        int r122 = 16384;
    L55:
        r2 = r2 | r122;
        goto L58
    L54:
        r122 = 8192;
        goto L55
    L39:
        if ((r39 & 3072) != 0) goto L45;
        r7 = r31;
        if (r1.changed(r7) == false) goto L43;
        int r45 = 2048;
    L44:
        r2 = r2 | r45;
        goto L46
    L43:
        r45 = 1024;
        goto L44
    L27:
        if ((r40 & 4) != 0) goto L31;
        r5 = r30;
        if (r1.changed(r5) == false) goto L32;
        int r46 = 256;
    L33:
        r2 = r2 | r46;
    L32:
        r46 = 128;
        goto L33
    L31:
        r5 = r30;
        goto L32
    L17:
        if ((r39 & 48) != 0) goto L25;
        if (r1.changed(r29) == false) goto L21;
        int r47 = 32;
    L22:
        r2 = r2 | r47;
        goto L25
    L21:
        r47 = 16;
        goto L22
    L5:
        r13 = r28;
        if ((r39 & 6) == 0) goto L8;
        r2 = r39;
        goto L13
    L8:
        if (r1.changed(r13) == false) goto L10;
        int r48 = 4;
    L11:
        r2 = r48 | r39;
        goto L13
    L10:
        r48 = 2;
        goto L11
    }

    private static final LazyGridSlotsProvider rememberColumnWidthSums(final GridCells r5, final Arrangement.Horizontal r6, Composer r7, int r8) {
        ComposerKt.sourceInformationMarkerStart(r7, -76500289, "C(rememberColumnWidthSums)N(columns,horizontalArrangement)221@9599L849:LazyGridDsl.kt#7791vq");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-76500289, r8, -1, "androidx.compose.foundation.lazy.grid.rememberColumnWidthSums (LazyGridDsl.kt:221)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r7, -502328624, "CC(remember):LazyGridDsl.kt#9igjgp");
        boolean r1 = false;
        if (((r8 & 14) ^ 6) <= 4) goto L10;
        if (r7.changed(r5) == false) goto L10;
    L11:
        boolean r0 = true;
    L14:
        if (((r8 & 112) ^ 48) <= 32) goto L18;
        if (r7.changed(r6) == false) goto L18;
    L19:
        r1 = true;
    L20:
        boolean r9 = r0 | r1;
        GridSlotCache r2 = r7.rememberedValue();
        if (r9 == false) goto L23;
    L24:
        r2 = new GridSlotCache(new LazyGridDslKt$$ExternalSyntheticLambda0(r5, r6));
        r7.updateRememberedValue(r2);
    L25:
        LazyGridSlotsProvider r3 = (LazyGridSlotsProvider) r2;
        ComposerKt.sourceInformationMarkerEnd(r7);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
    L28:
        ComposerKt.sourceInformationMarkerEnd(r7);
        return r3;
    L23:
        if (r2 != Composer.Companion.getEmpty()) goto L25;
    L18:
        if ((r8 & 48) != 32) goto L20;
    L10:
        if ((r8 & 6) == 4) goto L11;
        r0 = false;
        goto L14
    }

    private static final LazyGridSlots rememberColumnWidthSums$lambda$9$lambda$8(GridCells r8, Arrangement.Horizontal r9, Density r10, Constraints r11) {
        if (Constraints.getMaxWidth-impl(r11.unbox-impl()) == Integer.MAX_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
    L8:
        int r4 = Constraints.getMaxWidth-impl(r11.unbox-impl());
        int[] r5 = CollectionsKt.toIntArray(r8.calculateCrossAxisCellSizes(r10, r4, r10.roundToPx-0680j_4(r9.mo860getSpacingD9Ej5fM())));
        int[] r7 = new int[r5.length];
        r9.arrange(r10, r4, r5, LayoutDirection.Ltr, r7);
        return new LazyGridSlots(r5, r7);
    L5:
        r0 = false;
        goto L6
    }

    private static final LazyGridSlotsProvider rememberRowHeightSums(final GridCells r5, final Arrangement.Vertical r6, Composer r7, int r8) {
        ComposerKt.sourceInformationMarkerStart(r7, -150818144, "C(rememberRowHeightSums)N(rows,verticalArrangement)245@10605L772:LazyGridDsl.kt#7791vq");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-150818144, r8, -1, "androidx.compose.foundation.lazy.grid.rememberRowHeightSums (LazyGridDsl.kt:245)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r7, 1092656036, "CC(remember):LazyGridDsl.kt#9igjgp");
        boolean r1 = false;
        if (((r8 & 14) ^ 6) <= 4) goto L10;
        if (r7.changed(r5) == false) goto L10;
    L11:
        boolean r0 = true;
    L14:
        if (((r8 & 112) ^ 48) <= 32) goto L18;
        if (r7.changed(r6) == false) goto L18;
    L19:
        r1 = true;
    L20:
        boolean r9 = r0 | r1;
        GridSlotCache r2 = r7.rememberedValue();
        if (r9 == false) goto L23;
    L24:
        r2 = new GridSlotCache(new LazyGridDslKt$$ExternalSyntheticLambda3(r5, r6));
        r7.updateRememberedValue(r2);
    L25:
        LazyGridSlotsProvider r3 = (LazyGridSlotsProvider) r2;
        ComposerKt.sourceInformationMarkerEnd(r7);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
    L28:
        ComposerKt.sourceInformationMarkerEnd(r7);
        return r3;
    L23:
        if (r2 != Composer.Companion.getEmpty()) goto L25;
    L18:
        if ((r8 & 48) != 32) goto L20;
    L10:
        if ((r8 & 6) == 4) goto L11;
        r0 = false;
        goto L14
    }

    private static final LazyGridSlots rememberRowHeightSums$lambda$15$lambda$14(GridCells r2, Arrangement.Vertical r3, Density r4, Constraints r5) {
        if (Constraints.getMaxHeight-impl(r5.unbox-impl()) == Integer.MAX_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
    L8:
        int r6 = Constraints.getMaxHeight-impl(r5.unbox-impl());
        int[] r7 = CollectionsKt.toIntArray(r2.calculateCrossAxisCellSizes(r4, r6, r4.roundToPx-0680j_4(r3.mo860getSpacingD9Ej5fM())));
        int[] r1 = new int[r7.length];
        r3.arrange(r4, r6, r7, r1);
        return new LazyGridSlots(r7, r1);
    L5:
        r0 = false;
        goto L6
    }

    private static final List<Integer> calculateCellsCrossAxisSizeImpl(int r4, int r5, int r6) {
        int r7 = r4 - (r6 * (r5 - 1));
        int r8 = r7 / r5;
        int r9 = r7 % r5;
        ArrayList r0 = new ArrayList(r5);
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L9;
        if (r2 >= r9) goto L6;
        int r3 = 1;
    L7:
        r0.add(Integer.valueOf(r3 + r8));
        r2 = r2 + 1;
        goto L3
    L6:
        r3 = 0;
        goto L7
    L9:
        return r0;
    }

    public static /* synthetic */ void items$default(LazyGridScope r7, List r8, Function1 r9, Function2 r10, AnonymousClass1 r11, Function4 r12, int r13, Object r14) {
        AnonymousClass3 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = null;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = AnonymousClass1.INSTANCE;
    L11:
        int r2 = r8.size();
        if (r9 == null) goto L14;
        AnonymousClass2 r3 = new AnonymousClass2(r9, r8);
    L15:
        if (r10 == null) goto L17;
        r0 = new AnonymousClass3(r10, r8);
    L17:
        r7.items(r2, r3, r0, new AnonymousClass4(r11, r8), (Function4) ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new AnonymousClass5(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void items(LazyGridScope r3, List<? extends T> r4, Function1<? super T, ? extends Object> r5, Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> r6, Function1<? super T, ? extends Object> r7, Function4<? super LazyGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.size();
        AnonymousClass3 r1 = null;
        if (r5 == null) goto L5;
        AnonymousClass2 r10 = new AnonymousClass2(r5, r4);
    L6:
        if (r6 == null) goto L8;
        r1 = new AnonymousClass3(r6, r4);
    L8:
        r3.items(r9, r10, r1, new AnonymousClass4(r7, r4), (Function4) ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new AnonymousClass5(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyGridScope r7, List r8, Function2 r9, Function3 r10, C01601 r11, Function5 r12, int r13, Object r14) {
        C01633 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = null;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = C01601.INSTANCE;
    L11:
        int r2 = r8.size();
        if (r9 == null) goto L14;
        C01622 r3 = new C01622(r9, r8);
    L15:
        if (r10 == null) goto L17;
        r0 = new C01633(r10, r8);
    L17:
        r7.items(r2, r3, r0, new C01644(r11, r8), (Function4) ComposableLambdaKt.composableLambdaInstance(-1942245546, true, new C01655(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void itemsIndexed(LazyGridScope r3, List<? extends T> r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function3<? super LazyGridItemSpanScope, ? super Integer, ? super T, GridItemSpan> r6, Function2<? super Integer, ? super T, ? extends Object> r7, Function5<? super LazyGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.size();
        C01633 r1 = null;
        if (r5 == null) goto L5;
        C01622 r10 = new C01622(r5, r4);
    L6:
        if (r6 == null) goto L8;
        r1 = new C01633(r6, r4);
    L8:
        r3.items(r9, r10, r1, new C01644(r7, r4), (Function4) ComposableLambdaKt.composableLambdaInstance(-1942245546, true, new C01655(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void items$default(LazyGridScope r7, Object[] r8, Function1 r9, Function2 r10, AnonymousClass6 r11, Function4 r12, int r13, Object r14) {
        AnonymousClass8 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = null;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = AnonymousClass6.INSTANCE;
    L11:
        int r2 = r8.length;
        if (r9 == null) goto L14;
        AnonymousClass7 r3 = new AnonymousClass7(r9, r8);
    L15:
        if (r10 == null) goto L17;
        r0 = new AnonymousClass8(r10, r8);
    L17:
        r7.items(r2, r3, r0, new AnonymousClass9(r11, r8), (Function4) ComposableLambdaKt.composableLambdaInstance(1179065086, true, new AnonymousClass10(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void items(LazyGridScope r3, T[] r4, Function1<? super T, ? extends Object> r5, Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> r6, Function1<? super T, ? extends Object> r7, Function4<? super LazyGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.length;
        AnonymousClass8 r1 = null;
        if (r5 == null) goto L5;
        AnonymousClass7 r10 = new AnonymousClass7(r5, r4);
    L6:
        if (r6 == null) goto L8;
        r1 = new AnonymousClass8(r6, r4);
    L8:
        r3.items(r9, r10, r1, new AnonymousClass9(r7, r4), (Function4) ComposableLambdaKt.composableLambdaInstance(1179065086, true, new AnonymousClass10(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyGridScope r7, Object[] r8, Function2 r9, Function3 r10, C01666 r11, Function5 r12, int r13, Object r14) {
        C01688 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = null;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = C01666.INSTANCE;
    L11:
        int r2 = r8.length;
        if (r9 == null) goto L14;
        C01677 r3 = new C01677(r9, r8);
    L15:
        if (r10 == null) goto L17;
        r0 = new C01688(r10, r8);
    L17:
        r7.items(r2, r3, r0, new C01699(r11, r8), (Function4) ComposableLambdaKt.composableLambdaInstance(49283819, true, new C016110(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void itemsIndexed(LazyGridScope r3, T[] r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function3<? super LazyGridItemSpanScope, ? super Integer, ? super T, GridItemSpan> r6, Function2<? super Integer, ? super T, ? extends Object> r7, Function5<? super LazyGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.length;
        C01688 r1 = null;
        if (r5 == null) goto L5;
        C01677 r10 = new C01677(r5, r4);
    L6:
        if (r6 == null) goto L8;
        r1 = new C01688(r6, r4);
    L8:
        r3.items(r9, r10, r1, new C01699(r7, r4), (Function4) ComposableLambdaKt.composableLambdaInstance(49283819, true, new C016110(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }
}
