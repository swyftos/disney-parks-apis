package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p008k1.h3;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0005R+\u0010!\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u0005R\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001aR\u0016\u0010-\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u0002018VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R$\u0010=\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00028F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010\u0005R\u0014\u0010>\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u00105R\u0014\u0010@\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u00105R\u0014\u0010B\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u00105¨\u0006D"}, d2 = {"Landroidx/compose/foundation/v2;", "Lc0/y1;", "", "initial", "<init>", "(I)V", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lc0/p1;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "dispatchRawDelta", "(F)F", "value", "o", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Lk1/m1;", "n", "()I", "r", "b", "getViewportSize", "s", "viewportSize", "Le0/m;", "c", "Le0/m;", "l", "()Le0/m;", "internalInteractionSource", "Lk1/m1;", "d", "_maxValueState", "e", "F", "accumulator", "f", "Lc0/y1;", "scrollableState", "", "g", "Lk1/n3;", "getCanScrollForward", "()Z", "canScrollForward", "h", "getCanScrollBackward", "canScrollBackward", "newMax", "m", "q", "maxValue", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "i", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,485:1\n78#2:486\n111#2,2:487\n78#2:496\n111#2,2:497\n604#3,7:489\n85#4:499\n85#4:500\n26#5:501\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n*L\n90#1:486\n90#1:487,2\n109#1:496\n109#1:497,2\n98#1:489,7\n153#1:499\n155#1:500\n135#1:501\n*E\n"})
public final class v2 implements p002c0.y1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final u1.z<v2, ?> f4280j = u1.c0.e(new Function2() { // from class: androidx.compose.foundation.t2
        public final Object invoke(Object obj, Object obj2) {
            return v2.g((u1.d0) obj, (v2) obj2);
        }
    }, new Function1() { // from class: androidx.compose.foundation.u2
        public final Object invoke(Object obj) {
            return v2.h(((Integer) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p008k1.m1 value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.m1 viewportSize = h3.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e0.m internalInteractionSource = e0.l.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p008k1.m1 _maxValueState = h3.a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p002c0.y1 scrollableState = p002c0.Function1.b(new Function1() { // from class: androidx.compose.foundation.q2
        public final Object invoke(Object obj) {
            return Float.valueOf(v2.p(this.f4067a, ((Float) obj).floatValue()));
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final n3 canScrollForward = androidx.compose.runtime.d0.e(new Function0() { // from class: androidx.compose.foundation.r2
        public final Object invoke() {
            return Boolean.valueOf(v2.k(this.f4074a));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final n3 canScrollBackward = androidx.compose.runtime.d0.e(new Function0() { // from class: androidx.compose.foundation.s2
        public final Object invoke() {
            return Boolean.valueOf(v2.j(this.f4096a));
        }
    });

    /* JADX INFO: renamed from: androidx.compose.foundation.v2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/v2$a;", "", "<init>", "()V", "Lu1/z;", "Landroidx/compose/foundation/v2;", "Saver", "Lu1/z;", "a", "()Lu1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.z<v2, ?> a() {
            return v2.f4280j;
        }

        private Companion() {
        }
    }

    public v2(int i6) {
        this.value = h3.a(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer g(u1.d0 d0Var, v2 v2Var) {
        return Integer.valueOf(v2Var.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v2 h(int i6) {
        return new v2(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(v2 v2Var) {
        return v2Var.n() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(v2 v2Var) {
        return v2Var.n() < v2Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float p(v2 v2Var, float f6) {
        float fN = v2Var.n() + f6 + v2Var.accumulator;
        float fCoerceIn = RangesKt.coerceIn(fN, 0.0f, v2Var.m());
        boolean z6 = fN == fCoerceIn;
        float fN2 = fCoerceIn - v2Var.n();
        int iRound = Math.round(fN2);
        v2Var.r(v2Var.n() + iRound);
        v2Var.accumulator = fN2 - iRound;
        return !z6 ? fN2 : f6;
    }

    private final void r(int i6) {
        this.value.g(i6);
    }

    @Override // p002c0.y1
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    @Override // p002c0.y1
    public boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    @Override // p002c0.y1
    public boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // p002c0.y1
    public boolean getLastScrolledBackward() {
        return this.scrollableState.getLastScrolledBackward();
    }

    @Override // p002c0.y1
    public boolean getLastScrolledForward() {
        return this.scrollableState.getLastScrolledForward();
    }

    @Override // p002c0.y1
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final e0.m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final int m() {
        return this._maxValueState.c();
    }

    public final int n() {
        return this.value.c();
    }

    public final Object o(int i6, Continuation<? super Float> continuation) {
        return p002c0.n1.a(this, i6 - n(), continuation);
    }

    public final void q(int i6) {
        this._maxValueState.g(i6);
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (n() > i6) {
                r(i6);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
    }

    public final void s(int i6) {
        this.viewportSize.g(i6);
    }

    @Override // p002c0.y1
    public Object scroll(r1 r1Var, Function2<? super p002c0.p1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objScroll = this.scrollableState.scroll(r1Var, function2, continuation);
        return objScroll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }
}
