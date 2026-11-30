package p007k0;

import androidx.compose.runtime.k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p008k1.o1;
import u1.b;
import u1.d0;
import u1.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lk0/e;", "Lk0/d1;", "", "currentPage", "", "currentPageOffsetFraction", "Lkotlin/Function0;", "updatedPageCount", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "Lk1/o1;", "L", "Lk1/o1;", "w0", "()Lk1/o1;", "setPageCountState", "(Lk1/o1;)V", "pageCountState", "D", "()I", "pageCount", "M", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e extends d1 {

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final z<e, ?> N = b.b(new Function2() { // from class: k0.b
        public final Object invoke(Object obj, Object obj2) {
            return e.s0((d0) obj, (e) obj2);
        }
    }, new Function1() { // from class: k0.c
        public final Object invoke(Object obj) {
            return e.t0((List) obj);
        }
    });

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private o1<Function0<Integer>> pageCountState;

    /* JADX INFO: renamed from: k0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lk0/e$a;", "", "<init>", "()V", "Lu1/z;", "Lk0/e;", "Saver", "Lu1/z;", "a", "()Lu1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z<e, ?> a() {
            return e.N;
        }

        private Companion() {
        }
    }

    public e(int i6, float f6, Function0<Integer> function0) {
        super(i6, f6);
        this.pageCountState = k0.d(function0, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s0(d0 d0Var, e eVar) {
        return CollectionsKt.listOf(new Object[]{Integer.valueOf(eVar.s()), Float.valueOf(RangesKt.coerceIn(eVar.t(), -0.5f, 0.5f)), Integer.valueOf(eVar.D())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e t0(final List list) {
        Object obj = list.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new e(iIntValue, ((Float) obj2).floatValue(), new Function0() { // from class: k0.d
            public final Object invoke() {
                return Integer.valueOf(e.u0(list));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u0(List list) {
        Object obj = list.get(2);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj).intValue();
    }

    @Override // p007k0.d1
    public int D() {
        return ((Number) this.pageCountState.getValue().invoke()).intValue();
    }

    public final o1<Function0<Integer>> w0() {
        return this.pageCountState;
    }
}
