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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.e4;
import p008n1.j4;
import p008n1.v4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0005R+\u0010%\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\u0005R\u001a\u0010+\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001eR\u0016\u00101\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010=\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R$\u0010A\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00028F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010 \"\u0004\b@\u0010\u0005R\u0014\u0010B\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00109R\u0014\u0010D\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u00109R\u0014\u0010F\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u00109¨\u0006H"}, d2 = {"Landroidx/compose/foundation/w2;", "Ld0/z1;", "", "initial", "<init>", "(I)V", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Ld0/q1;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "dispatchRawDelta", "(F)F", "value", "La0/k;", "animationSpec", "j", "(ILa0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Ln1/z1;", "p", "()I", "t", "b", "getViewportSize", "u", "viewportSize", "Lf0/m;", "c", "Lf0/m;", "n", "()Lf0/m;", "internalInteractionSource", "Ln1/z1;", "d", "_maxValueState", "e", "F", "accumulator", "f", "Ld0/z1;", "scrollableState", "", "g", "Ln1/v4;", "getCanScrollForward", "()Z", "canScrollForward", "h", "getCanScrollBackward", "canScrollBackward", "newMax", "o", "s", "maxValue", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "i", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,485:1\n78#2:486\n111#2,2:487\n78#2:496\n111#2,2:497\n604#3,7:489\n85#4:499\n85#4:500\n26#5:501\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n*L\n90#1:486\n90#1:487,2\n109#1:496\n109#1:497,2\n98#1:489,7\n153#1:499\n155#1:500\n135#1:501\n*E\n"})
public final class w2 implements p001d0.z1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final x1.z<w2, ?> f4491j = x1.c0.e(new Function2() { // from class: androidx.compose.foundation.r2
        public final Object invoke(Object obj, Object obj2) {
            return w2.g((x1.d0) obj, (w2) obj2);
        }
    }, new Function1() { // from class: androidx.compose.foundation.s2
        public final Object invoke(Object obj) {
            return w2.h(((Integer) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.z1 value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.z1 viewportSize = e4.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f0.m internalInteractionSource = f0.l.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p008n1.z1 _maxValueState = e4.a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p001d0.z1 scrollableState = p001d0.Function1.b(new Function1() { // from class: androidx.compose.foundation.t2
        public final Object invoke(Object obj) {
            return Float.valueOf(w2.r(this.f4380a, ((Float) obj).floatValue()));
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 canScrollForward = j4.d(new Function0() { // from class: androidx.compose.foundation.u2
        public final Object invoke() {
            return Boolean.valueOf(w2.m(this.f4478a));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 canScrollBackward = j4.d(new Function0() { // from class: androidx.compose.foundation.v2
        public final Object invoke() {
            return Boolean.valueOf(w2.l(this.f4486a));
        }
    });

    /* JADX INFO: renamed from: androidx.compose.foundation.w2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/w2$a;", "", "<init>", "()V", "Lx1/z;", "Landroidx/compose/foundation/w2;", "Saver", "Lx1/z;", "a", "()Lx1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x1.z<w2, ?> a() {
            return w2.f4491j;
        }

        private Companion() {
        }
    }

    public w2(int i6) {
        this.value = e4.a(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer g(x1.d0 d0Var, w2 w2Var) {
        return Integer.valueOf(w2Var.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2 h(int i6) {
        return new w2(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object k(w2 w2Var, int i6, a0.k kVar, Continuation continuation, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            kVar = new a0.o1(0.0f, 0.0f, null, 7, null);
        }
        return w2Var.j(i6, kVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(w2 w2Var) {
        return w2Var.p() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(w2 w2Var) {
        return w2Var.p() < w2Var.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float r(w2 w2Var, float f6) {
        float fP = w2Var.p() + f6 + w2Var.accumulator;
        float fCoerceIn = RangesKt.coerceIn(fP, 0.0f, w2Var.o());
        boolean z5 = fP == fCoerceIn;
        float fP2 = fCoerceIn - w2Var.p();
        int iRound = Math.round(fP2);
        w2Var.t(w2Var.p() + iRound);
        w2Var.accumulator = fP2 - iRound;
        return !z5 ? fP2 : f6;
    }

    private final void t(int i6) {
        this.value.f(i6);
    }

    @Override // p001d0.z1
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    @Override // p001d0.z1
    public boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    @Override // p001d0.z1
    public boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // p001d0.z1
    public boolean getLastScrolledBackward() {
        return this.scrollableState.getLastScrolledBackward();
    }

    @Override // p001d0.z1
    public boolean getLastScrolledForward() {
        return this.scrollableState.getLastScrolledForward();
    }

    @Override // p001d0.z1
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    @Nullable
    public final Object j(int i6, @NotNull a0.k<Float> kVar, @NotNull Continuation<? super Unit> continuation) {
        Object objA = p001d0.n1.a(this, i6 - p(), kVar, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final f0.m getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public final int o() {
        return this._maxValueState.c();
    }

    public final int p() {
        return this.value.c();
    }

    @Nullable
    public final Object q(int i6, @NotNull Continuation<? super Float> continuation) {
        return p001d0.n1.b(this, i6 - p(), continuation);
    }

    public final void s(int i6) {
        this._maxValueState.f(i6);
        androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            if (p() > i6) {
                t(i6);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
    }

    @Override // p001d0.z1
    @Nullable
    public Object scroll(@NotNull r1 r1Var, @NotNull Function2<? super p001d0.q1, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = this.scrollableState.scroll(r1Var, function2, continuation);
        return objScroll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public final void u(int i6) {
        this.viewportSize.f(i6);
    }
}
