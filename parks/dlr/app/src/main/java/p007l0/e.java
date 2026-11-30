package p007l0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p008n1.b2;
import p008n1.q4;
import x1.b;
import x1.d0;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Ll0/e;", "Ll0/d1;", "", "currentPage", "", "currentPageOffsetFraction", "Lkotlin/Function0;", "updatedPageCount", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "Ln1/b2;", "L", "Ln1/b2;", "x0", "()Ln1/b2;", "setPageCountState", "(Ln1/b2;)V", "pageCountState", "E", "()I", "pageCount", "M", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e extends d1 {

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final z<e, ?> N = b.b(new Function2() { // from class: l0.b
        public final Object invoke(Object obj, Object obj2) {
            return e.t0((d0) obj, (e) obj2);
        }
    }, new Function1() { // from class: l0.c
        public final Object invoke(Object obj) {
            return e.u0((List) obj);
        }
    });

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private b2<Function0<Integer>> pageCountState;

    /* JADX INFO: renamed from: l0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ll0/e$a;", "", "<init>", "()V", "Lx1/z;", "Ll0/e;", "Saver", "Lx1/z;", "a", "()Lx1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<e, ?> a() {
            return e.N;
        }

        private Companion() {
        }
    }

    public e(int i6, float f6, @NotNull Function0<Integer> function0) {
        super(i6, f6);
        this.pageCountState = q4.d(function0, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List t0(d0 d0Var, e eVar) {
        return CollectionsKt.listOf(new Object[]{Integer.valueOf(eVar.s()), Float.valueOf(RangesKt.coerceIn(eVar.t(), -0.5f, 0.5f)), Integer.valueOf(eVar.E())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e u0(final List list) {
        Object obj = list.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new e(iIntValue, ((Float) obj2).floatValue(), new Function0() { // from class: l0.d
            public final Object invoke() {
                return Integer.valueOf(e.v0(list));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v0(List list) {
        Object obj = list.get(2);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj).intValue();
    }

    @Override // p007l0.d1
    public int E() {
        return ((Number) this.pageCountState.getValue().invoke()).intValue();
    }

    @NotNull
    public final b2<Function0<Integer>> x0() {
        return this.pageCountState;
    }
}
