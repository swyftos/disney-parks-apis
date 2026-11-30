package kotlin;

import a0.k;
import androidx.compose.material.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.c0;
import x1.d0;
import x1.z;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 02\u00020\u0001:\u0001\u0019BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0014\u0010\u0011J\"\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010)\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0011\u0010-\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b,\u0010 R\u0014\u0010/\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010 ¨\u00061"}, d2 = {"Lc1/g5;", "", "Lc1/h5;", "initialValue", "Lx3/d;", "density", "Lkotlin/Function1;", "", "confirmValueChange", "La0/k;", "", "animationSpec", "isSkipHalfExpanded", "<init>", "(Lc1/h5;Lx3/d;Lkotlin/jvm/functions/Function1;La0/k;Z)V", "", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "m", "g", "target", "velocity", "e", "(Lc1/h5;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "La0/k;", "getAnimationSpec$material", "()La0/k;", "b", "Z", "n", "()Z", "Lc1/p;", "c", "Lc1/p;", "h", "()Lc1/p;", "anchoredDraggableState", "i", "()Lc1/h5;", "currentValue", "k", "targetValue", "o", "isVisible", "j", "hasHalfExpandedState", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,590:1\n1#2:591\n*E\n"})
public final class g5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9019e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k<Float> animationSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isSkipHalfExpanded;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p<h5> anchoredDraggableState;

    /* JADX INFO: renamed from: c1.g5$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u00030\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lc1/g5$a;", "", "<init>", "()V", "La0/k;", "", "animationSpec", "Lkotlin/Function1;", "Lc1/h5;", "", "confirmValueChange", "skipHalfExpanded", "Lx3/d;", "density", "Lx1/z;", "Lc1/g5;", "c", "(La0/k;Lkotlin/jvm/functions/Function1;ZLx3/d;)Lx1/z;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h5 d(d0 d0Var, g5 g5Var) {
            return g5Var.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final g5 e(d dVar, Function1 function1, k kVar, boolean z5, h5 h5Var) {
            return new g5(h5Var, dVar, function1, kVar, z5);
        }

        @NotNull
        public final z<g5, ?> c(@NotNull final k<Float> animationSpec, @NotNull final Function1<? super h5, Boolean> confirmValueChange, final boolean skipHalfExpanded, @NotNull final d density) {
            return c0.e(new Function2() { // from class: c1.e5
                public final Object invoke(Object obj, Object obj2) {
                    return g5.Companion.d((d0) obj, (g5) obj2);
                }
            }, new Function1() { // from class: c1.f5
                public final Object invoke(Object obj) {
                    return g5.Companion.e(density, confirmValueChange, animationSpec, skipHalfExpanded, (h5) obj);
                }
            });
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9023a;

        static {
            int[] iArr = new int[h5.values().length];
            try {
                iArr[h5.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f9023a = iArr;
        }
    }

    public g5(@NotNull h5 h5Var, @NotNull final d dVar, @NotNull Function1<? super h5, Boolean> function1, @NotNull k<Float> kVar, boolean z5) {
        this.animationSpec = kVar;
        this.isSkipHalfExpanded = z5;
        this.anchoredDraggableState = new p<>(h5Var, new Function1() { // from class: c1.c5
            public final Object invoke(Object obj) {
                return Float.valueOf(g5.c(dVar, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: c1.d5
            public final Object invoke() {
                return Float.valueOf(g5.d(dVar));
            }
        }, kVar, function1);
        if (z5 && h5Var == h5.HalfExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(d dVar, float f6) {
        return dVar.T1(a5.f8684a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(d dVar) {
        return dVar.T1(a5.f8685b);
    }

    public static /* synthetic */ Object f(g5 g5Var, h5 h5Var, float f6, Continuation continuation, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f6 = g5Var.anchoredDraggableState.y();
        }
        return g5Var.e(h5Var, f6, continuation);
    }

    @Nullable
    public final Object e(@NotNull h5 h5Var, float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objF = a.f(this.anchoredDraggableState, h5Var, f6, continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    @Nullable
    public final Object g(@NotNull Continuation<? super Unit> continuation) {
        Object objF;
        i1<h5> i1VarR = this.anchoredDraggableState.r();
        h5 h5Var = h5.Expanded;
        return (i1VarR.d(h5Var) && (objF = f(this, h5Var, 0.0f, continuation, 2, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objF : Unit.INSTANCE;
    }

    @NotNull
    public final p<h5> h() {
        return this.anchoredDraggableState;
    }

    @NotNull
    public final h5 i() {
        return this.anchoredDraggableState.v();
    }

    public final boolean j() {
        return this.anchoredDraggableState.r().d(h5.HalfExpanded);
    }

    @NotNull
    public final h5 k() {
        return this.anchoredDraggableState.A();
    }

    @Nullable
    public final Object l(@NotNull Continuation<? super Unit> continuation) {
        Object objF;
        return (j() && (objF = f(this, h5.HalfExpanded, 0.0f, continuation, 2, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objF : Unit.INSTANCE;
    }

    @Nullable
    public final Object m(@NotNull Continuation<? super Unit> continuation) {
        Object objF = f(this, h5.Hidden, 0.0f, continuation, 2, null);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsSkipHalfExpanded() {
        return this.isSkipHalfExpanded;
    }

    public final boolean o() {
        return this.anchoredDraggableState.v() != h5.Hidden;
    }

    @Nullable
    public final Object p(@NotNull Continuation<? super Unit> continuation) {
        i1<h5> i1VarR = this.anchoredDraggableState.r();
        h5 h5Var = h5.Expanded;
        boolean zD = i1VarR.d(h5Var);
        if (b.f9023a[i().ordinal()] == 1) {
            if (j()) {
                h5Var = h5.HalfExpanded;
            }
        } else if (!zD) {
            h5Var = h5.Hidden;
        }
        Object objF = f(this, h5Var, 0.0f, continuation, 2, null);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }
}
