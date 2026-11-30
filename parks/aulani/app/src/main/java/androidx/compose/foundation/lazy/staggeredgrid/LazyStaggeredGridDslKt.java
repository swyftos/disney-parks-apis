package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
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
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0080\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u001f\u001a\u008c\u0001\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b%\u0010&\u001a\u0080\u0001\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b'\u0010(\u001a%\u0010)\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#2\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010*\u001aÐ\u0001\u0010+\u001a\u00020\u0001\"\u0004\b\u0000\u0010,*\u00020\u00172\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H,0-2%\b\n\u0010.\u001a\u001f\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u00010\u00162%\b\u0006\u00103\u001a\u001f\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u0001020\u00162%\b\n\u00104\u001a\u001f\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000205\u0018\u00010\u001623\b\u0004\u00106\u001a-\u0012\u0004\u0012\u000208\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u000107¢\u0006\u0002\b9¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010:\u001a¤\u0002\u0010;\u001a\u00020\u0001\"\u0004\b\u0000\u0010,*\u00020\u00172\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H,0-2:\b\n\u0010.\u001a4\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u0001072:\b\u0006\u00103\u001a4\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u000102072:\b\n\u00104\u001a4\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000205\u0018\u0001072H\b\u0004\u00106\u001aB\u0012\u0004\u0012\u000208\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00010>¢\u0006\u0002\b9¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010?\u001aÐ\u0001\u0010+\u001a\u00020\u0001\"\u0004\b\u0000\u0010,*\u00020\u00172\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H,0@2%\b\n\u0010.\u001a\u001f\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u00010\u00162%\b\u0006\u00103\u001a\u001f\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u0001020\u00162%\b\n\u00104\u001a\u001f\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000205\u0018\u00010\u001623\b\u0004\u00106\u001a-\u0012\u0004\u0012\u000208\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u000107¢\u0006\u0002\b9¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010A\u001a¤\u0002\u0010;\u001a\u00020\u0001\"\u0004\b\u0000\u0010,*\u00020\u00172\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H,0@2:\b\n\u0010.\u001a4\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000202\u0018\u0001072:\b\u0006\u00103\u001a4\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0006\u0012\u0004\u0018\u000102072:\b\n\u00104\u001a4\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u000205\u0018\u0001072H\b\u0004\u00106\u001aB\u0012\u0004\u0012\u000208\u0012\u0013\u0012\u00110<¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(=\u0012\u0013\u0012\u0011H,¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00010>¢\u0006\u0002\b9¢\u0006\u0002\b\u0018H\u0086\b¢\u0006\u0002\u0010B¨\u0006C"}, d2 = {"LazyVerticalStaggeredGrid", "", "columns", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "verticalItemSpacing", "Landroidx/compose/ui/unit/Dp;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "Lkotlin/ExtensionFunctionType;", "LazyVerticalStaggeredGrid-6qCrX9Q", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZFLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "LazyVerticalStaggeredGrid-zadm560", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZFLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberColumnSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "LazyHorizontalStaggeredGrid", "rows", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalItemSpacing", "LazyHorizontalStaggeredGrid-121YqSk", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "LazyHorizontalStaggeredGrid-cJHQLPU", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberRowSlots", "(Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridCells;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "items", "T", "", "key", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "item", "", "contentType", "span", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "itemContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "", "index", "Lkotlin/Function3;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyStaggeredGridDslKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$10, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass10 implements Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function4<LazyStaggeredGridItemScope, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass10(Function4<? super LazyStaggeredGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r1, T[] r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyStaggeredGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyStaggeredGridItemScope r4, int r5, Composer r6, int r7) {
            ComposerKt.sourceInformation(r6, "CN(index)472@22306L25:LazyStaggeredGridDsl.kt#fzvcnm");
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
            ComposerKt.traceEventStart(-1775984467, r0, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:472)");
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$3, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass3 implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> $contentType;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super T, ? extends Object> r1, List<? extends T> r2) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$5, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass5 implements Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function4<LazyStaggeredGridItemScope, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function4<? super LazyStaggeredGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r1, List<? extends T> r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyStaggeredGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyStaggeredGridItemScope r4, int r5, Composer r6, int r7) {
            ComposerKt.sourceInformation(r6, "CN(index)400@18558L25:LazyStaggeredGridDsl.kt#fzvcnm");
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
            ComposerKt.traceEventStart(-334987442, r0, -1, "androidx.compose.foundation.lazy.staggeredgrid.items.<anonymous> (LazyStaggeredGridDsl.kt:400)");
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$items$8, reason: invalid class name */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass8 implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Function1<? super T, ? extends Object> r1, T[] r2) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$10, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C017710 implements Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function5<LazyStaggeredGridItemScope, Integer, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C017710(Function5<? super LazyStaggeredGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r1, T[] r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyStaggeredGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyStaggeredGridItemScope r10, int r11, Composer r12, int r13) {
            ComposerKt.sourceInformation(r12, "CN(index)508@24233L32:LazyStaggeredGridDsl.kt#fzvcnm");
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
            ComposerKt.traceEventStart(425846862, r0, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:508)");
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01783 implements Function1<Integer, Object> {
        final /* synthetic */ Function2<Integer, T, Object> $contentType;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01783(Function2<? super Integer, ? super T, ? extends Object> r1, List<? extends T> r2) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01795 implements Function4<LazyStaggeredGridItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function5<LazyStaggeredGridItemScope, Integer, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01795(Function5<? super LazyStaggeredGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r1, List<? extends T> r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyStaggeredGridItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyStaggeredGridItemScope r10, int r11, Composer r12, int r13) {
            ComposerKt.sourceInformation(r12, "CN(index)436@20481L32:LazyStaggeredGridDsl.kt#fzvcnm");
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
            ComposerKt.traceEventStart(-1466459515, r0, -1, "androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed.<anonymous> (LazyStaggeredGridDsl.kt:436)");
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

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt$itemsIndexed$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01818 implements Function1<Integer, Object> {
        final /* synthetic */ Function2<Integer, T, Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01818(Function2<? super Integer, ? super T, ? extends Object> r1, T[] r2) {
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

    public static /* synthetic */ Unit $r8$lambda$0QlA0RxjCbVtIz2eMKWxjSrJ1bc(StaggeredGridCells r0, Modifier r1, LazyStaggeredGridState r2, PaddingValues r3, boolean r4, float r5, Arrangement.Horizontal r6, FlingBehavior r7, boolean r8, Function1 r9, int r10, int r11, Composer r12, int r13) {
        return LazyVerticalStaggeredGrid_zadm560$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ LazyStaggeredGridSlots $r8$lambda$7__wRpNPyzi1ykmtJe_5CZpsYHA(PaddingValues r0, StaggeredGridCells r1, Arrangement.Vertical r2, Density r3, Constraints r4) {
        return rememberRowSlots$lambda$15$lambda$14(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ LazyStaggeredGridSlots $r8$lambda$8NSJugGe21_llw9pAA3r24QQP_U(PaddingValues r0, StaggeredGridCells r1, Arrangement.Horizontal r2, Density r3, Constraints r4) {
        return rememberColumnSlots$lambda$7$lambda$6(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$FWTSIVlPgUbNv6ClbBRieeUT65k(StaggeredGridCells r0, Modifier r1, LazyStaggeredGridState r2, PaddingValues r3, boolean r4, float r5, Arrangement.Horizontal r6, FlingBehavior r7, boolean r8, OverscrollEffect r9, Function1 r10, int r11, int r12, int r13, Composer r14, int r15) {
        return LazyVerticalStaggeredGrid_6qCrX9Q$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    public static /* synthetic */ Unit $r8$lambda$NvfRqdJnhRoCoqBxZFZ9SXoqQxc(StaggeredGridCells r0, Modifier r1, LazyStaggeredGridState r2, PaddingValues r3, boolean r4, Arrangement.Vertical r5, float r6, FlingBehavior r7, boolean r8, Function1 r9, int r10, int r11, Composer r12, int r13) {
        return LazyHorizontalStaggeredGrid_cJHQLPU$lambda$9(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$_2NT3uy6ctyqTP4dcOW1dXnQkJU(StaggeredGridCells r0, Modifier r1, LazyStaggeredGridState r2, PaddingValues r3, boolean r4, Arrangement.Vertical r5, float r6, FlingBehavior r7, boolean r8, OverscrollEffect r9, Function1 r10, int r11, int r12, int r13, Composer r14, int r15) {
        return LazyHorizontalStaggeredGrid_121YqSk$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    }

    private static final Unit LazyHorizontalStaggeredGrid_121YqSk$lambda$8(StaggeredGridCells r16, Modifier r17, LazyStaggeredGridState r18, PaddingValues r19, boolean r20, Arrangement.Vertical r21, float r22, FlingBehavior r23, boolean r24, OverscrollEffect r25, Function1 r26, int r27, int r28, int r29, Composer r30, int r31) {
        m1319LazyHorizontalStaggeredGrid121YqSk(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r30, RecomposeScopeImplKt.updateChangedFlags(r27 | 1), RecomposeScopeImplKt.updateChangedFlags(r28), r29);
        return Unit.INSTANCE;
    }

    private static final Unit LazyHorizontalStaggeredGrid_cJHQLPU$lambda$9(StaggeredGridCells r14, Modifier r15, LazyStaggeredGridState r16, PaddingValues r17, boolean r18, Arrangement.Vertical r19, float r20, FlingBehavior r21, boolean r22, Function1 r23, int r24, int r25, Composer r26, int r27) {
        m1320LazyHorizontalStaggeredGridcJHQLPU(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit LazyVerticalStaggeredGrid_6qCrX9Q$lambda$0(StaggeredGridCells r16, Modifier r17, LazyStaggeredGridState r18, PaddingValues r19, boolean r20, float r21, Arrangement.Horizontal r22, FlingBehavior r23, boolean r24, OverscrollEffect r25, Function1 r26, int r27, int r28, int r29, Composer r30, int r31) {
        m1321LazyVerticalStaggeredGrid6qCrX9Q(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r30, RecomposeScopeImplKt.updateChangedFlags(r27 | 1), RecomposeScopeImplKt.updateChangedFlags(r28), r29);
        return Unit.INSTANCE;
    }

    private static final Unit LazyVerticalStaggeredGrid_zadm560$lambda$1(StaggeredGridCells r14, Modifier r15, LazyStaggeredGridState r16, PaddingValues r17, boolean r18, float r19, Arrangement.Horizontal r20, FlingBehavior r21, boolean r22, Function1 r23, int r24, int r25, Composer r26, int r27) {
        m1322LazyVerticalStaggeredGridzadm560(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LazyVerticalStaggeredGrid-6qCrX9Q, reason: not valid java name */
    public static final void m1321LazyVerticalStaggeredGrid6qCrX9Q(final StaggeredGridCells r31, Modifier r32, LazyStaggeredGridState r33, PaddingValues r34, boolean r35, float r36, Arrangement.Horizontal r37, FlingBehavior r38, boolean r39, OverscrollEffect r40, final Function1<? super LazyStaggeredGridScope, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r2 = r42.startRestartGroup(-578931208);
        ComposerKt.sourceInformation(r2, "C(LazyVerticalStaggeredGrid)N(columns,modifier,state,contentPadding,reverseLayout,verticalItemSpacing:c#ui.unit.Dp,horizontalArrangement,flingBehavior,userScrollEnabled,overscrollEffect,content)93@4432L67,82@3985L548:LazyStaggeredGridDsl.kt#fzvcnm");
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
        LazyStaggeredGridState r8 = r33;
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
    L57:
        int r15 = r45 & 32;
        if (r15 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        int r16 = r45 & 64;
        if (r16 == 0) goto L71;
        r3 = r3 | 1572864;
    L78:
        if ((r43 & 12582912) != 0) goto L88;
        if ((r45 & 128) != 0) goto L85;
        if (r2.changed(r38) == false) goto L85;
        int r19 = 8388608;
    L86:
        r3 = r3 | r19;
    L85:
        r19 = 4194304;
    L88:
        int r0 = r45 & 256;
        if (r0 == 0) goto L92;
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
        int r1 = r44 | 6;
    L121:
        boolean r21 = true;
        if ((r3 & 306783379) == 306783378) goto L124;
    L127:
        boolean r4 = true;
    L129:
        if (r2.shouldExecute(r4, r3 & 1) == false) goto L182;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "72@3506L32,77@3803L15,79@3901L26");
        if ((r43 & 1) != 0) goto L133;
    L145:
        if (r6 == 0) goto L147;
        Modifier r5 = (Modifier) Modifier.Companion;
    L149:
        if ((r45 & 4) == 0) goto L151;
        LazyStaggeredGridState r12 = LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, r2, 0, 3);
        r3 = r3 & (-897);
    L152:
        if (r9 == 0) goto L154;
        PaddingValues r14 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L155:
        if (r11 == 0) goto L157;
        r13 = false;
    L157:
        if (r15 == 0) goto L159;
        float r17 = Dp.constructor-impl(0);
    L160:
        if (r16 == 0) goto L162;
        Arrangement.HorizontalOrVertical r18 = Arrangement.INSTANCE.m853spacedBy0680j_4(Dp.constructor-impl(0));
    L164:
        if ((r45 & 128) == 0) goto L166;
        FlingBehavior r110 = ScrollableDefaults.INSTANCE.flingBehavior(r2, 6);
        r3 = r3 & (-29360129);
    L167:
        if (r0 != 0) goto L171;
        r21 = r39;
    L171:
        if ((r45 & 512) == 0) goto L173;
        r3 = r3 & (-1879048193);
        OverscrollEffect r23 = OverscrollKt.rememberOverscrollEffect(r2, 0);
    L174:
        LazyStaggeredGridState r111 = r12;
        float r24 = r17;
        FlingBehavior r22 = r110;
        boolean r25 = r21;
        boolean r26 = r13;
    L175:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L178;
        ComposerKt.traceEventStart(-578931208, r3, r1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:81)");
    L178:
        Orientation r112 = Orientation.Vertical;
        float r27 = r18.mo860getSpacingD9Ej5fM();
        int r28 = r3 >> 3;
        int r29 = r3 << 3;
        Composer r210 = r2;
        PaddingValues r113 = r14;
        LazyStaggeredGridKt.m1330LazyStaggeredGridw41Enmo(r111, r112, rememberColumnSlots(r31, r18, r14, r2, ((r3 & 14) | ((r3 >> 15) & 112)) | (r28 & 896)), r5, r113, r26, r22, r25, r23, r24, r27, r41, r210, (((((((((r3 >> 6) & 14) | 48) | ((r3 << 6) & 7168)) | (57344 & r29)) | (r29 & 458752)) | (3670016 & r28)) | (29360128 & r28)) | (r28 & 234881024)) | ((r3 << 12) & 1879048192), (r1 << 3) & 112, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L181;
        ComposerKt.traceEventEnd();
    L181:
        final Arrangement.Horizontal r30 = r18;
        final LazyStaggeredGridState r46 = r111;
        final Modifier r47 = r5;
        final PaddingValues r48 = r113;
        final boolean r49 = r26;
        final FlingBehavior r50 = r22;
        final boolean r51 = r25;
        final OverscrollEffect r114 = r23;
        final float r52 = r24;
    L183:
        ScopeUpdateScope r115 = r210.endRestartGroup();
        if (r115 == null) goto L187;
        r115.updateScope(new LazyStaggeredGridDslKt$$ExternalSyntheticLambda0(r31, r47, r46, r48, r49, r52, r30, r50, r51, r114, r41, r43, r44, r45));
        return;
    L187:
        return;
    L173:
        r23 = r40;
        goto L174
    L166:
        r110 = r38;
        goto L167
    L162:
        r18 = r37;
        goto L164
    L159:
        r17 = r36;
        goto L160
    L154:
        r14 = r10;
        goto L155
    L151:
        r12 = r8;
        goto L152
    L147:
        r5 = r7;
        goto L149
    L133:
        if (r2.getDefaultsInvalid() == true) goto L145;
        r2.skipToGroupEnd();
        if ((r45 & 4) == 0) goto L139;
        r3 = r3 & (-897);
    L139:
        if ((r45 & 128) == 0) goto L142;
        r3 = r3 & (-29360129);
    L142:
        if ((r45 & 512) == 0) goto L144;
        r3 = r3 & (-1879048193);
    L144:
        r24 = r36;
        r22 = r38;
        r25 = r39;
        r23 = r40;
        r5 = r7;
        r111 = r8;
        r14 = r10;
        r26 = r13;
        r18 = r37;
        goto L175
    L182:
        r210 = r2;
        r210.skipToGroupEnd();
        r52 = r36;
        r51 = r39;
        r47 = r7;
        r46 = r8;
        r48 = r10;
        r49 = r13;
        r30 = r37;
        r50 = r38;
        r114 = r40;
        goto L183
    L124:
        if ((r1 & 3) != 2) goto L127;
        r4 = false;
        goto L129
    L114:
        if ((r44 & 6) == 0) goto L116;
        r1 = r44;
        goto L121
    L116:
        if (r2.changedInstance(r41) == false) goto L118;
        int r211 = 4;
    L119:
        r1 = r44 | r211;
        goto L121
    L118:
        r211 = 2;
        goto L119
    L92:
        if ((r43 & 100663296) != 0) goto L100;
        if (r2.changed(r39) == false) goto L96;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r3 = r3 | r212;
        goto L100
    L96:
        r212 = 33554432;
        goto L97
    L71:
        if ((r43 & 1572864) != 0) goto L78;
        if (r2.changed(r37) == false) goto L75;
        int r116 = 1048576;
    L76:
        r3 = r3 | r116;
        goto L78
    L75:
        r116 = 524288;
        goto L76
    L61:
        if ((r43 & 196608) != 0) goto L67;
        if (r2.changed(r36) == false) goto L65;
        int r117 = 131072;
    L66:
        r3 = r3 | r117;
        goto L67
    L65:
        r117 = 65536;
        goto L66
    L50:
        if ((r43 & 24576) != 0) goto L56;
        r13 = r35;
        if (r2.changed(r13) == false) goto L54;
        int r118 = 16384;
    L55:
        r3 = r3 | r118;
        goto L57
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
    /* JADX INFO: renamed from: LazyVerticalStaggeredGrid-zadm560, reason: not valid java name */
    public static final /* synthetic */ void m1322LazyVerticalStaggeredGridzadm560(final StaggeredGridCells r28, Modifier r29, LazyStaggeredGridState r30, PaddingValues r31, boolean r32, float r33, Arrangement.Horizontal r34, FlingBehavior r35, boolean r36, final Function1 r37, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(1695323794);
        ComposerKt.sourceInformation(r1, "C(LazyVerticalStaggeredGrid)N(columns,modifier,state,contentPadding,reverseLayout,verticalItemSpacing:c#ui.unit.Dp,horizontalArrangement,flingBehavior,userScrollEnabled,content)122@5578L26,112@5173L465:LazyStaggeredGridDsl.kt#fzvcnm");
        if ((r40 & 1) == 0) goto L5;
        int r2 = r39 | 6;
        StaggeredGridCells r13 = r28;
    L13:
        int r3 = r40 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L25:
        if ((r39 & 384) == 0) goto L27;
        LazyStaggeredGridState r5 = r30;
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
    L57:
        int r10 = r40 & 32;
        if (r10 == 0) goto L61;
        r2 = r2 | 196608;
    L67:
        float r14 = r33;
    L68:
        int r15 = r40 & 64;
        if (r15 == 0) goto L72;
        r2 = r2 | 1572864;
    L79:
        if ((r39 & 12582912) != 0) goto L89;
        if ((r40 & 128) != 0) goto L86;
        if (r1.changed(r35) == false) goto L86;
        int r17 = 8388608;
    L87:
        r2 = r2 | r17;
    L86:
        r17 = 4194304;
    L89:
        int r0 = r40 & 256;
        if (r0 == 0) goto L93;
        r2 = r2 | 100663296;
    L101:
        if ((r40 & 512) == 0) goto L104;
        r2 = r2 | 805306368;
    L112:
        if ((r2 & 306783379) == 306783378) goto L114;
        boolean r4 = true;
    L116:
        if (r1.shouldExecute(r4, r2 & 1) == false) goto L160;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "103@4764L32,108@5061L15");
        if ((r39 & 1) != 0) goto L120;
    L129:
        if (r3 == 0) goto L131;
        Modifier r11 = (Modifier) Modifier.Companion;
    L133:
        if ((r40 & 4) == 0) goto L135;
        r5 = LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, r1, 0, 3);
        r2 = r2 & (-897);
    L135:
        if (r6 == 0) goto L137;
        PaddingValues r12 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L138:
        if (r8 == 0) goto L140;
        r9 = false;
    L140:
        if (r10 == 0) goto L142;
        float r16 = Dp.constructor-impl(0);
    L143:
        if (r15 == 0) goto L145;
        Arrangement.HorizontalOrVertical r18 = Arrangement.INSTANCE.m853spacedBy0680j_4(Dp.constructor-impl(0));
    L147:
        if ((r40 & 128) == 0) goto L149;
        FlingBehavior r19 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r2 = r2 & (-29360129);
    L150:
        if (r0 == 0) goto L152;
        Modifier r110 = r11;
        LazyStaggeredGridState r111 = r5;
        PaddingValues r112 = r12;
        Arrangement.Horizontal r113 = r18;
        boolean r114 = r9;
        FlingBehavior r20 = r19;
        boolean r21 = true;
        int r22 = 1695323794;
        float r115 = r16;
    L153:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L156;
        ComposerKt.traceEventStart(r22, r2, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid (LazyStaggeredGridDsl.kt:111)");
    L156:
        Composer r24 = r1;
        m1321LazyVerticalStaggeredGrid6qCrX9Q(r13, r110, r111, r112, r114, r115, r113, r20, r21, OverscrollKt.rememberOverscrollEffect(r1, 0), r37, r24, r2 & 268435454, (r2 >> 27) & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L159;
        ComposerKt.traceEventEnd();
    L159:
        final Modifier r23 = r110;
        final LazyStaggeredGridState r25 = r111;
        final PaddingValues r26 = r112;
        final boolean r27 = r114;
        final float r41 = r115;
        final Arrangement.Horizontal r42 = r113;
        final FlingBehavior r43 = r20;
        final boolean r44 = r21;
    L161:
        ScopeUpdateScope r116 = r24.endRestartGroup();
        if (r116 == null) goto L165;
        r116.updateScope(new LazyStaggeredGridDslKt$$ExternalSyntheticLambda5(r28, r23, r25, r26, r27, r41, r42, r43, r44, r37, r39, r40));
        return;
    L165:
        return;
    L152:
        r21 = r36;
        r110 = r11;
        r111 = r5;
        r112 = r12;
        r115 = r16;
        r113 = r18;
        r114 = r9;
        r20 = r19;
        r22 = 1695323794;
        goto L153
    L149:
        r19 = r35;
        goto L150
    L145:
        r18 = r34;
        goto L147
    L142:
        r16 = r14;
        goto L143
    L137:
        r12 = r7;
        goto L138
    L131:
        r11 = r29;
        goto L133
    L120:
        if (r1.getDefaultsInvalid() == true) goto L129;
        r1.skipToGroupEnd();
        if ((r40 & 4) == 0) goto L126;
        r2 = r2 & (-897);
    L126:
        if ((r40 & 128) == 0) goto L128;
        r2 = r2 & (-29360129);
    L128:
        r113 = r34;
        r20 = r35;
        r21 = r36;
        r111 = r5;
        r112 = r7;
        r114 = r9;
        r115 = r14;
        r22 = 1695323794;
        r110 = r29;
        goto L153
    L160:
        r24 = r1;
        r24.skipToGroupEnd();
        r23 = r29;
        r43 = r35;
        r25 = r5;
        r26 = r7;
        r27 = r9;
        r41 = r14;
        r42 = r34;
        r44 = r36;
        goto L161
    L114:
        r4 = false;
        goto L116
    L104:
        if ((r39 & 805306368) != 0) goto L112;
        if (r1.changedInstance(r37) == false) goto L108;
        int r117 = 536870912;
    L109:
        r2 = r2 | r117;
        goto L112
    L108:
        r117 = 268435456;
        goto L109
    L93:
        if ((r39 & 100663296) != 0) goto L101;
        if (r1.changed(r36) == false) goto L97;
        int r118 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r2 = r2 | r118;
        goto L101
    L97:
        r118 = 33554432;
        goto L98
    L72:
        if ((r39 & 1572864) != 0) goto L79;
        if (r1.changed(r34) == false) goto L76;
        int r119 = 1048576;
    L77:
        r2 = r2 | r119;
        goto L79
    L76:
        r119 = 524288;
        goto L77
    L61:
        if ((196608 & r39) != 0) goto L67;
        r14 = r33;
        if (r1.changed(r14) == false) goto L65;
        int r120 = 131072;
    L66:
        r2 = r2 | r120;
        goto L68
    L65:
        r120 = 65536;
        goto L66
    L50:
        if ((r39 & 24576) != 0) goto L56;
        r9 = r32;
        if (r1.changed(r9) == false) goto L54;
        int r121 = 16384;
    L55:
        r2 = r2 | r121;
        goto L57
    L54:
        r121 = 8192;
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

    private static final LazyGridStaggeredGridSlotsProvider rememberColumnSlots(final StaggeredGridCells r5, final Arrangement.Horizontal r6, final PaddingValues r7, Composer r8, int r9) {
        ComposerKt.sourceInformationMarkerStart(r8, -1267076841, "C(rememberColumnSlots)N(columns,horizontalArrangement,contentPadding)134@5881L1194:LazyStaggeredGridDsl.kt#fzvcnm");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1267076841, r9, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberColumnSlots (LazyStaggeredGridDsl.kt:134)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r8, 2109874561, "CC(remember):LazyStaggeredGridDsl.kt#9igjgp");
        boolean r2 = false;
        if (((r9 & 14) ^ 6) <= 4) goto L10;
        if (r8.changed(r5) == false) goto L10;
    L11:
        boolean r0 = true;
    L14:
        if (((r9 & 112) ^ 48) <= 32) goto L18;
        if (r8.changed(r6) == false) goto L18;
    L19:
        boolean r1 = true;
    L21:
        boolean r3 = r0 | r1;
        if (((r9 & 896) ^ 384) <= 256) goto L26;
        if (r8.changed(r7) == false) goto L26;
    L27:
        r2 = true;
    L28:
        boolean r10 = r3 | r2;
        LazyStaggeredGridSlotCache r4 = r8.rememberedValue();
        if (r10 == false) goto L31;
    L32:
        r4 = new LazyStaggeredGridSlotCache(new LazyStaggeredGridDslKt$$ExternalSyntheticLambda1(r7, r5, r6));
        r8.updateRememberedValue(r4);
    L33:
        LazyGridStaggeredGridSlotsProvider r11 = (LazyGridStaggeredGridSlotsProvider) r4;
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
    L36:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r11;
    L31:
        if (r4 != Composer.Companion.getEmpty()) goto L33;
    L26:
        if ((r9 & 384) != 256) goto L28;
    L18:
        if ((r9 & 48) == 32) goto L19;
        r1 = false;
    L10:
        if ((r9 & 6) == 4) goto L11;
        r0 = false;
        goto L14
    }

    private static final LazyStaggeredGridSlots rememberColumnSlots$lambda$7$lambda$6(PaddingValues r6, StaggeredGridCells r7, Arrangement.Horizontal r8, Density r9, Constraints r10) {
        if (Constraints.getMaxWidth-impl(r10.unbox-impl()) == Integer.MAX_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("LazyVerticalStaggeredGrid's width should be bound by parent.");
    L8:
        float r11 = Dp.constructor-impl(PaddingKt.calculateStartPadding(r6, LayoutDirection.Ltr) + PaddingKt.calculateEndPadding(r6, LayoutDirection.Ltr));
        int r2 = Constraints.getMaxWidth-impl(r10.unbox-impl()) - r9.roundToPx-0680j_4(r11);
        int[] r3 = r7.calculateCrossAxisCellSizes(r9, r2, r9.roundToPx-0680j_4(r8.mo860getSpacingD9Ej5fM()));
        int[] r5 = new int[r3.length];
        r8.arrange(r9, r2, r3, LayoutDirection.Ltr, r5);
        return new LazyStaggeredGridSlots(r5, r3);
    L5:
        r0 = false;
        goto L6
    }

    /* JADX INFO: renamed from: LazyHorizontalStaggeredGrid-121YqSk, reason: not valid java name */
    public static final void m1319LazyHorizontalStaggeredGrid121YqSk(final StaggeredGridCells r31, Modifier r32, LazyStaggeredGridState r33, PaddingValues r34, boolean r35, Arrangement.Vertical r36, float r37, FlingBehavior r38, boolean r39, OverscrollEffect r40, final Function1<? super LazyStaggeredGridScope, Unit> r41, Composer r42, final int r43, final int r44, final int r45) {
        Composer r2 = r42.startRestartGroup(-670735644);
        ComposerKt.sourceInformation(r2, "C(LazyHorizontalStaggeredGrid)N(rows,modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalItemSpacing:c#ui.unit.Dp,flingBehavior,userScrollEnabled,overscrollEffect,content)214@9926L59,203@9477L542:LazyStaggeredGridDsl.kt#fzvcnm");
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
        LazyStaggeredGridState r8 = r33;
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
    L57:
        int r15 = r45 & 32;
        if (r15 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        int r16 = r45 & 64;
        if (r16 == 0) goto L71;
        r3 = r3 | 1572864;
    L78:
        if ((r43 & 12582912) != 0) goto L88;
        if ((r45 & 128) != 0) goto L85;
        if (r2.changed(r38) == false) goto L85;
        int r19 = 8388608;
    L86:
        r3 = r3 | r19;
    L85:
        r19 = 4194304;
    L88:
        int r0 = r45 & 256;
        if (r0 == 0) goto L92;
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
        int r1 = r44 | 6;
    L121:
        boolean r21 = true;
        if ((r3 & 306783379) == 306783378) goto L124;
    L127:
        boolean r4 = true;
    L129:
        if (r2.shouldExecute(r4, r3 & 1) == false) goto L183;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "193@9000L32,198@9295L15,200@9393L26");
        if ((r43 & 1) != 0) goto L133;
    L146:
        if (r6 == 0) goto L148;
        Modifier r5 = (Modifier) Modifier.Companion;
    L150:
        if ((r45 & 4) == 0) goto L152;
        LazyStaggeredGridState r12 = LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, r2, 0, 3);
        r3 = r3 & (-897);
    L153:
        if (r9 == 0) goto L155;
        PaddingValues r14 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L156:
        if (r11 == 0) goto L158;
        r13 = false;
    L158:
        if (r15 == 0) goto L160;
        Arrangement.HorizontalOrVertical r17 = Arrangement.INSTANCE.m853spacedBy0680j_4(Dp.constructor-impl(0));
    L161:
        if (r16 == 0) goto L163;
        float r18 = Dp.constructor-impl(0);
    L165:
        if ((r45 & 128) == 0) goto L167;
        FlingBehavior r110 = ScrollableDefaults.INSTANCE.flingBehavior(r2, 6);
        r3 = r3 & (-29360129);
    L168:
        if (r0 != 0) goto L172;
        r21 = r39;
    L172:
        if ((r45 & 512) == 0) goto L174;
        r3 = r3 & (-1879048193);
        OverscrollEffect r23 = OverscrollKt.rememberOverscrollEffect(r2, 0);
    L175:
        LazyStaggeredGridState r111 = r12;
        float r24 = r18;
        FlingBehavior r22 = r110;
        boolean r25 = r21;
    L145:
        boolean r26 = r13;
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L179;
        ComposerKt.traceEventStart(-670735644, r3, r1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:202)");
    L179:
        Orientation r112 = Orientation.Horizontal;
        float r27 = r17.mo860getSpacingD9Ej5fM();
        int r28 = r3 >> 3;
        int r29 = r3 << 3;
        Composer r210 = r2;
        PaddingValues r113 = r14;
        LazyStaggeredGridKt.m1330LazyStaggeredGridw41Enmo(r111, r112, rememberRowSlots(r31, r17, r14, r2, ((r3 & 14) | ((r3 >> 12) & 112)) | (r28 & 896)), r5, r113, r26, r22, r25, r23, r24, r27, r41, r210, (((((((((r3 >> 6) & 14) | 48) | ((r3 << 6) & 7168)) | (57344 & r29)) | (r29 & 458752)) | (3670016 & r28)) | (29360128 & r28)) | (r28 & 234881024)) | ((r3 << 9) & 1879048192), (r1 << 3) & 112, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L182;
        ComposerKt.traceEventEnd();
    L182:
        final Arrangement.Vertical r30 = r17;
        final LazyStaggeredGridState r46 = r111;
        final Modifier r47 = r5;
        final PaddingValues r48 = r113;
        final boolean r49 = r26;
        final FlingBehavior r50 = r22;
        final boolean r51 = r25;
        final OverscrollEffect r114 = r23;
        final float r52 = r24;
    L184:
        ScopeUpdateScope r115 = r210.endRestartGroup();
        if (r115 == null) goto L188;
        r115.updateScope(new LazyStaggeredGridDslKt$$ExternalSyntheticLambda4(r31, r47, r46, r48, r49, r30, r52, r50, r51, r114, r41, r43, r44, r45));
        return;
    L188:
        return;
    L174:
        r23 = r40;
        goto L175
    L167:
        r110 = r38;
        goto L168
    L163:
        r18 = r37;
        goto L165
    L160:
        r17 = r36;
        goto L161
    L155:
        r14 = r10;
        goto L156
    L152:
        r12 = r8;
        goto L153
    L148:
        r5 = r7;
        goto L150
    L133:
        if (r2.getDefaultsInvalid() == true) goto L146;
        r2.skipToGroupEnd();
        if ((r45 & 4) == 0) goto L139;
        r3 = r3 & (-897);
    L139:
        if ((r45 & 128) == 0) goto L142;
        r3 = r3 & (-29360129);
    L142:
        if ((r45 & 512) == 0) goto L144;
        r3 = r3 & (-1879048193);
    L144:
        r17 = r36;
        r24 = r37;
        r22 = r38;
        r25 = r39;
        r23 = r40;
        r5 = r7;
        r111 = r8;
        r14 = r10;
        goto L145
    L183:
        r210 = r2;
        r210.skipToGroupEnd();
        r30 = r36;
        r51 = r39;
        r47 = r7;
        r46 = r8;
        r48 = r10;
        r49 = r13;
        r52 = r37;
        r50 = r38;
        r114 = r40;
        goto L184
    L124:
        if ((r1 & 3) != 2) goto L127;
        r4 = false;
        goto L129
    L114:
        if ((r44 & 6) == 0) goto L116;
        r1 = r44;
        goto L121
    L116:
        if (r2.changedInstance(r41) == false) goto L118;
        int r211 = 4;
    L119:
        r1 = r44 | r211;
        goto L121
    L118:
        r211 = 2;
        goto L119
    L92:
        if ((r43 & 100663296) != 0) goto L100;
        if (r2.changed(r39) == false) goto L96;
        int r212 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r3 = r3 | r212;
        goto L100
    L96:
        r212 = 33554432;
        goto L97
    L71:
        if ((r43 & 1572864) != 0) goto L78;
        if (r2.changed(r37) == false) goto L75;
        int r116 = 1048576;
    L76:
        r3 = r3 | r116;
        goto L78
    L75:
        r116 = 524288;
        goto L76
    L61:
        if ((r43 & 196608) != 0) goto L67;
        if (r2.changed(r36) == false) goto L65;
        int r117 = 131072;
    L66:
        r3 = r3 | r117;
        goto L67
    L65:
        r117 = 65536;
        goto L66
    L50:
        if ((r43 & 24576) != 0) goto L56;
        r13 = r35;
        if (r2.changed(r13) == false) goto L54;
        int r118 = 16384;
    L55:
        r3 = r3 | r118;
        goto L57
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
    /* JADX INFO: renamed from: LazyHorizontalStaggeredGrid-cJHQLPU, reason: not valid java name */
    public static final /* synthetic */ void m1320LazyHorizontalStaggeredGridcJHQLPU(final StaggeredGridCells r28, Modifier r29, LazyStaggeredGridState r30, PaddingValues r31, boolean r32, Arrangement.Vertical r33, float r34, FlingBehavior r35, boolean r36, final Function1 r37, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(-8666074);
        ComposerKt.sourceInformation(r1, "C(LazyHorizontalStaggeredGrid)N(rows,modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalItemSpacing:c#ui.unit.Dp,flingBehavior,userScrollEnabled,content)243@11057L26,233@10656L461:LazyStaggeredGridDsl.kt#fzvcnm");
        if ((r40 & 1) == 0) goto L5;
        int r2 = r39 | 6;
        StaggeredGridCells r13 = r28;
    L13:
        int r3 = r40 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L25:
        if ((r39 & 384) == 0) goto L27;
        LazyStaggeredGridState r5 = r30;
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
    L57:
        int r10 = r40 & 32;
        if (r10 == 0) goto L61;
        r2 = r2 | 196608;
    L67:
        Arrangement.Vertical r14 = r33;
    L68:
        int r15 = r40 & 64;
        if (r15 == 0) goto L72;
        r2 = r2 | 1572864;
    L79:
        if ((r39 & 12582912) != 0) goto L89;
        if ((r40 & 128) != 0) goto L86;
        if (r1.changed(r35) == false) goto L86;
        int r17 = 8388608;
    L87:
        r2 = r2 | r17;
    L86:
        r17 = 4194304;
    L89:
        int r0 = r40 & 256;
        if (r0 == 0) goto L93;
        r2 = r2 | 100663296;
    L101:
        if ((r40 & 512) == 0) goto L104;
        r2 = r2 | 805306368;
    L112:
        if ((r2 & 306783379) == 306783378) goto L114;
        boolean r4 = true;
    L116:
        if (r1.shouldExecute(r4, r2 & 1) == false) goto L160;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "224@10249L32,229@10544L15");
        if ((r39 & 1) != 0) goto L120;
    L129:
        if (r3 == 0) goto L131;
        Modifier r11 = (Modifier) Modifier.Companion;
    L133:
        if ((r40 & 4) == 0) goto L135;
        r5 = LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, r1, 0, 3);
        r2 = r2 & (-897);
    L135:
        if (r6 == 0) goto L137;
        PaddingValues r12 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L138:
        if (r8 == 0) goto L140;
        r9 = false;
    L140:
        if (r10 == 0) goto L142;
        Arrangement.HorizontalOrVertical r16 = Arrangement.INSTANCE.m853spacedBy0680j_4(Dp.constructor-impl(0));
    L143:
        if (r15 == 0) goto L145;
        float r18 = Dp.constructor-impl(0);
    L147:
        if ((r40 & 128) == 0) goto L149;
        FlingBehavior r19 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r2 = r2 & (-29360129);
    L150:
        if (r0 == 0) goto L152;
        Modifier r110 = r11;
        LazyStaggeredGridState r111 = r5;
        PaddingValues r112 = r12;
        float r113 = r18;
        boolean r114 = r9;
        FlingBehavior r20 = r19;
        boolean r21 = true;
        int r22 = -8666074;
        Arrangement.Vertical r115 = r16;
    L153:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L156;
        ComposerKt.traceEventStart(r22, r2, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid (LazyStaggeredGridDsl.kt:232)");
    L156:
        Composer r24 = r1;
        m1319LazyHorizontalStaggeredGrid121YqSk(r13, r110, r111, r112, r114, r115, r113, r20, r21, OverscrollKt.rememberOverscrollEffect(r1, 0), r37, r24, r2 & 268435454, (r2 >> 27) & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L159;
        ComposerKt.traceEventEnd();
    L159:
        final Modifier r23 = r110;
        final LazyStaggeredGridState r25 = r111;
        final PaddingValues r26 = r112;
        final boolean r27 = r114;
        final Arrangement.Vertical r41 = r115;
        final float r42 = r113;
        final FlingBehavior r43 = r20;
        final boolean r44 = r21;
    L161:
        ScopeUpdateScope r116 = r24.endRestartGroup();
        if (r116 == null) goto L165;
        r116.updateScope(new LazyStaggeredGridDslKt$$ExternalSyntheticLambda3(r28, r23, r25, r26, r27, r41, r42, r43, r44, r37, r39, r40));
        return;
    L165:
        return;
    L152:
        r21 = r36;
        r110 = r11;
        r111 = r5;
        r112 = r12;
        r115 = r16;
        r113 = r18;
        r114 = r9;
        r20 = r19;
        r22 = -8666074;
        goto L153
    L149:
        r19 = r35;
        goto L150
    L145:
        r18 = r34;
        goto L147
    L142:
        r16 = r14;
        goto L143
    L137:
        r12 = r7;
        goto L138
    L131:
        r11 = r29;
        goto L133
    L120:
        if (r1.getDefaultsInvalid() == true) goto L129;
        r1.skipToGroupEnd();
        if ((r40 & 4) == 0) goto L126;
        r2 = r2 & (-897);
    L126:
        if ((r40 & 128) == 0) goto L128;
        r2 = r2 & (-29360129);
    L128:
        r113 = r34;
        r20 = r35;
        r21 = r36;
        r111 = r5;
        r112 = r7;
        r114 = r9;
        r115 = r14;
        r22 = -8666074;
        r110 = r29;
        goto L153
    L160:
        r24 = r1;
        r24.skipToGroupEnd();
        r23 = r29;
        r43 = r35;
        r25 = r5;
        r26 = r7;
        r27 = r9;
        r41 = r14;
        r42 = r34;
        r44 = r36;
        goto L161
    L114:
        r4 = false;
        goto L116
    L104:
        if ((r39 & 805306368) != 0) goto L112;
        if (r1.changedInstance(r37) == false) goto L108;
        int r117 = 536870912;
    L109:
        r2 = r2 | r117;
        goto L112
    L108:
        r117 = 268435456;
        goto L109
    L93:
        if ((r39 & 100663296) != 0) goto L101;
        if (r1.changed(r36) == false) goto L97;
        int r118 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r2 = r2 | r118;
        goto L101
    L97:
        r118 = 33554432;
        goto L98
    L72:
        if ((r39 & 1572864) != 0) goto L79;
        if (r1.changed(r34) == false) goto L76;
        int r119 = 1048576;
    L77:
        r2 = r2 | r119;
        goto L79
    L76:
        r119 = 524288;
        goto L77
    L61:
        if ((196608 & r39) != 0) goto L67;
        r14 = r33;
        if (r1.changed(r14) == false) goto L65;
        int r120 = 131072;
    L66:
        r2 = r2 | r120;
        goto L68
    L65:
        r120 = 65536;
        goto L66
    L50:
        if ((r39 & 24576) != 0) goto L56;
        r9 = r32;
        if (r1.changed(r9) == false) goto L54;
        int r121 = 16384;
    L55:
        r2 = r2 | r121;
        goto L57
    L54:
        r121 = 8192;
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

    private static final LazyGridStaggeredGridSlotsProvider rememberRowSlots(final StaggeredGridCells r5, final Arrangement.Vertical r6, final PaddingValues r7, Composer r8, int r9) {
        ComposerKt.sourceInformationMarkerStart(r8, -1532383053, "C(rememberRowSlots)N(rows,verticalArrangement,contentPadding)255@11347L956:LazyStaggeredGridDsl.kt#fzvcnm");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1532383053, r9, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberRowSlots (LazyStaggeredGridDsl.kt:255)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r8, 553674735, "CC(remember):LazyStaggeredGridDsl.kt#9igjgp");
        boolean r2 = false;
        if (((r9 & 14) ^ 6) <= 4) goto L10;
        if (r8.changed(r5) == false) goto L10;
    L11:
        boolean r0 = true;
    L14:
        if (((r9 & 112) ^ 48) <= 32) goto L18;
        if (r8.changed(r6) == false) goto L18;
    L19:
        boolean r1 = true;
    L21:
        boolean r3 = r0 | r1;
        if (((r9 & 896) ^ 384) <= 256) goto L26;
        if (r8.changed(r7) == false) goto L26;
    L27:
        r2 = true;
    L28:
        boolean r10 = r3 | r2;
        LazyStaggeredGridSlotCache r4 = r8.rememberedValue();
        if (r10 == false) goto L31;
    L32:
        r4 = new LazyStaggeredGridSlotCache(new LazyStaggeredGridDslKt$$ExternalSyntheticLambda2(r7, r5, r6));
        r8.updateRememberedValue(r4);
    L33:
        LazyGridStaggeredGridSlotsProvider r11 = (LazyGridStaggeredGridSlotsProvider) r4;
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
    L36:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r11;
    L31:
        if (r4 != Composer.Companion.getEmpty()) goto L33;
    L26:
        if ((r9 & 384) != 256) goto L28;
    L18:
        if ((r9 & 48) == 32) goto L19;
        r1 = false;
    L10:
        if ((r9 & 6) == 4) goto L11;
        r0 = false;
        goto L14
    }

    private static final LazyStaggeredGridSlots rememberRowSlots$lambda$15$lambda$14(PaddingValues r2, StaggeredGridCells r3, Arrangement.Vertical r4, Density r5, Constraints r6) {
        if (Constraints.getMaxHeight-impl(r6.unbox-impl()) == Integer.MAX_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("LazyHorizontalStaggeredGrid's height should be bound by parent.");
    L8:
        float r7 = Dp.constructor-impl(r2.mo959calculateTopPaddingD9Ej5fM() + r2.mo956calculateBottomPaddingD9Ej5fM());
        int r8 = Constraints.getMaxHeight-impl(r6.unbox-impl()) - r5.roundToPx-0680j_4(r7);
        int[] r9 = r3.calculateCrossAxisCellSizes(r5, r8, r5.roundToPx-0680j_4(r4.mo860getSpacingD9Ej5fM()));
        int[] r10 = new int[r9.length];
        r4.arrange(r5, r8, r9, r10);
        return new LazyStaggeredGridSlots(r10, r9);
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void items$default(LazyStaggeredGridScope r7, List r8, Function1 r9, AnonymousClass1 r10, Function1 r11, Function4 r12, int r13, Object r14) {
        LazyStaggeredGridDslKt$items$4$1 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = AnonymousClass1.INSTANCE;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = null;
    L11:
        int r2 = r8.size();
        if (r9 == null) goto L14;
        LazyStaggeredGridDslKt$items$2$1 r3 = new LazyStaggeredGridDslKt$items$2$1(r9, r8);
    L15:
        AnonymousClass3 r4 = new AnonymousClass3(r10, r8);
        if (r11 == null) goto L18;
        r0 = new LazyStaggeredGridDslKt$items$4$1(r11, r8);
    L18:
        r7.items(r2, r3, r4, r0, (Function4) ComposableLambdaKt.composableLambdaInstance(-334987442, true, new AnonymousClass5(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void items(LazyStaggeredGridScope r3, List<? extends T> r4, Function1<? super T, ? extends Object> r5, Function1<? super T, ? extends Object> r6, Function1<? super T, StaggeredGridItemSpan> r7, Function4<? super LazyStaggeredGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.size();
        LazyStaggeredGridDslKt$items$4$1 r1 = null;
        if (r5 == null) goto L5;
        LazyStaggeredGridDslKt$items$2$1 r10 = new LazyStaggeredGridDslKt$items$2$1(r5, r4);
    L6:
        AnonymousClass3 r11 = new AnonymousClass3(r6, r4);
        if (r7 == null) goto L9;
        r1 = new LazyStaggeredGridDslKt$items$4$1(r7, r4);
    L9:
        r3.items(r9, r10, r11, r1, (Function4) ComposableLambdaKt.composableLambdaInstance(-334987442, true, new AnonymousClass5(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyStaggeredGridScope r7, List r8, Function2 r9, C01761 r10, Function2 r11, Function5 r12, int r13, Object r14) {
        LazyStaggeredGridDslKt$itemsIndexed$4$1 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = C01761.INSTANCE;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = null;
    L11:
        int r2 = r8.size();
        if (r9 == null) goto L14;
        LazyStaggeredGridDslKt$itemsIndexed$2$1 r3 = new LazyStaggeredGridDslKt$itemsIndexed$2$1(r9, r8);
    L15:
        C01783 r4 = new C01783(r10, r8);
        if (r11 == null) goto L18;
        r0 = new LazyStaggeredGridDslKt$itemsIndexed$4$1(r11, r8);
    L18:
        r7.items(r2, r3, r4, r0, (Function4) ComposableLambdaKt.composableLambdaInstance(-1466459515, true, new C01795(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void itemsIndexed(LazyStaggeredGridScope r3, List<? extends T> r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function2<? super Integer, ? super T, ? extends Object> r6, Function2<? super Integer, ? super T, StaggeredGridItemSpan> r7, Function5<? super LazyStaggeredGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.size();
        LazyStaggeredGridDslKt$itemsIndexed$4$1 r1 = null;
        if (r5 == null) goto L5;
        LazyStaggeredGridDslKt$itemsIndexed$2$1 r10 = new LazyStaggeredGridDslKt$itemsIndexed$2$1(r5, r4);
    L6:
        C01783 r11 = new C01783(r6, r4);
        if (r7 == null) goto L9;
        r1 = new LazyStaggeredGridDslKt$itemsIndexed$4$1(r7, r4);
    L9:
        r3.items(r9, r10, r11, r1, (Function4) ComposableLambdaKt.composableLambdaInstance(-1466459515, true, new C01795(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void items$default(LazyStaggeredGridScope r7, Object[] r8, Function1 r9, AnonymousClass6 r10, Function1 r11, Function4 r12, int r13, Object r14) {
        LazyStaggeredGridDslKt$items$9$1 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = AnonymousClass6.INSTANCE;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = null;
    L11:
        int r2 = r8.length;
        if (r9 == null) goto L14;
        LazyStaggeredGridDslKt$items$7$1 r3 = new LazyStaggeredGridDslKt$items$7$1(r9, r8);
    L15:
        AnonymousClass8 r4 = new AnonymousClass8(r10, r8);
        if (r11 == null) goto L18;
        r0 = new LazyStaggeredGridDslKt$items$9$1(r11, r8);
    L18:
        r7.items(r2, r3, r4, r0, (Function4) ComposableLambdaKt.composableLambdaInstance(-1775984467, true, new AnonymousClass10(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void items(LazyStaggeredGridScope r3, T[] r4, Function1<? super T, ? extends Object> r5, Function1<? super T, ? extends Object> r6, Function1<? super T, StaggeredGridItemSpan> r7, Function4<? super LazyStaggeredGridItemScope, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.length;
        LazyStaggeredGridDslKt$items$9$1 r1 = null;
        if (r5 == null) goto L5;
        LazyStaggeredGridDslKt$items$7$1 r10 = new LazyStaggeredGridDslKt$items$7$1(r5, r4);
    L6:
        AnonymousClass8 r11 = new AnonymousClass8(r6, r4);
        if (r7 == null) goto L9;
        r1 = new LazyStaggeredGridDslKt$items$9$1(r7, r4);
    L9:
        r3.items(r9, r10, r11, r1, (Function4) ComposableLambdaKt.composableLambdaInstance(-1775984467, true, new AnonymousClass10(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyStaggeredGridScope r7, Object[] r8, Function2 r9, C01806 r10, Function2 r11, Function5 r12, int r13, Object r14) {
        LazyStaggeredGridDslKt$itemsIndexed$9$1 r0 = null;
        if ((r13 & 2) == 0) goto L6;
        r9 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r10 = C01806.INSTANCE;
    L9:
        if ((r13 & 8) == 0) goto L11;
        r11 = null;
    L11:
        int r2 = r8.length;
        if (r9 == null) goto L14;
        LazyStaggeredGridDslKt$itemsIndexed$7$1 r3 = new LazyStaggeredGridDslKt$itemsIndexed$7$1(r9, r8);
    L15:
        C01818 r4 = new C01818(r10, r8);
        if (r11 == null) goto L18;
        r0 = new LazyStaggeredGridDslKt$itemsIndexed$9$1(r11, r8);
    L18:
        r7.items(r2, r3, r4, r0, (Function4) ComposableLambdaKt.composableLambdaInstance(425846862, true, new C017710(r12, r8)));
        return;
    L14:
        r3 = null;
        goto L15
    }

    public static final <T> void itemsIndexed(LazyStaggeredGridScope r3, T[] r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function2<? super Integer, ? super T, ? extends Object> r6, Function2<? super Integer, ? super T, StaggeredGridItemSpan> r7, Function5<? super LazyStaggeredGridItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r8) {
        int r9 = r4.length;
        LazyStaggeredGridDslKt$itemsIndexed$9$1 r1 = null;
        if (r5 == null) goto L5;
        LazyStaggeredGridDslKt$itemsIndexed$7$1 r10 = new LazyStaggeredGridDslKt$itemsIndexed$7$1(r5, r4);
    L6:
        C01818 r11 = new C01818(r6, r4);
        if (r7 == null) goto L9;
        r1 = new LazyStaggeredGridDslKt$itemsIndexed$9$1(r7, r4);
    L9:
        r3.items(r9, r10, r11, r1, (Function4) ComposableLambdaKt.composableLambdaInstance(425846862, true, new C017710(r8, r4)));
        return;
    L5:
        r10 = null;
        goto L6
    }
}
