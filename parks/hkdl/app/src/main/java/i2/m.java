package i2;

import androidx.compose.foundation.lazy.LazyListState;
import kj0.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import w8.u;
import x8.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a,\u0010\t\u001a\u00020\u0001*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0080@¢\u0006\u0004\b\t\u0010\n\u001a0\u0010\u000e\u001a\u00020\u0001*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\f*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "", "c", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "entryId", "Lx8/b;", "Lkj0/a;", "pagingItems", "e", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/String;Lx8/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "predicate", "d", "(Landroidx/compose/foundation/lazy/LazyListState;Lx8/b;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Landroidx/compose/foundation/lazy/LazyListState;)Z", "isScrolledBack", "", "a", "(Landroidx/compose/foundation/lazy/LazyListState;)I", "firstFullyVisibleItemIndex", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListStateExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListStateExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/LazyListStateExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class m {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int a(LazyListState lazyListState) throws NoWhenBranchMatchedException {
        int iCoerceIn;
        Intrinsics.checkNotNullParameter(lazyListState, "<this>");
        boolean z = lazyListState.getFirstVisibleItemScrollOffset() == 0;
        if (z) {
            iCoerceIn = lazyListState.getFirstVisibleItemIndex();
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            iCoerceIn = RangesKt.coerceIn(lazyListState.getFirstVisibleItemIndex(), 0, RangesKt.coerceAtLeast(lazyListState.getLayoutInfo().c() - 1, 0));
        }
        Integer numValueOf = Integer.valueOf(iCoerceIn);
        if (numValueOf.intValue() < 2) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public static final boolean b(LazyListState lazyListState) {
        Intrinsics.checkNotNullParameter(lazyListState, "<this>");
        return a(lazyListState) >= 5;
    }

    public static final Object c(LazyListState lazyListState, Continuation<? super Unit> continuation) {
        Object objScrollToItem$default;
        return (lazyListState.getCanScrollBackward() && (objScrollToItem$default = LazyListState.scrollToItem$default(lazyListState, 0, 0, continuation, 2, (Object) null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objScrollToItem$default : Unit.INSTANCE;
    }

    public static final Object d(LazyListState lazyListState, b<a> bVar, Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        boolean z = bVar.i().e().f() instanceof u.c;
        if (!((Boolean) function0.invoke()).booleanValue() || !z) {
            return Unit.INSTANCE;
        }
        Object objC = c(lazyListState, continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    public static final Object e(LazyListState lazyListState, String str, b<a> bVar, Continuation<? super Unit> continuation) {
        Integer numD = str != null ? i.d(bVar, str) : null;
        if (numD != null) {
            Object objScrollToItem$default = LazyListState.scrollToItem$default(lazyListState, numD.intValue(), 0, continuation, 2, (Object) null);
            return objScrollToItem$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScrollToItem$default : Unit.INSTANCE;
        }
        Object objC = c(lazyListState, continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }
}
