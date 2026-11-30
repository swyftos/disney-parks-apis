package p004i1;

import a0.q3;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import f0.c;
import f0.d;
import f0.e;
import f0.g;
import f0.h;
import f0.j;
import f0.k;
import f0.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b2;
import p008n1.j4;
import p008n1.m;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b$\u0010\u001c¨\u0006'²\u0006\u0010\u0010&\u001a\u0004\u0018\u00010%8\n@\nX\u008a\u008e\u0002"}, d2 = {"Li1/pc;", "", "Lx3/h;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lf0/k;", "interactionSource", "Ln1/v4;", "c", "(ZLf0/k;Ln1/m;I)Ln1/v4;", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "getElevation-D9Ej5fM", "()F", "b", "getPressedElevation-D9Ej5fM", "getFocusedElevation-D9Ej5fM", "d", "getHoveredElevation-D9Ej5fM", "e", "getDraggedElevation-D9Ej5fM", "getDisabledElevation-D9Ej5fM", "Lf0/j;", "lastInteraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/SelectableChipElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2969:1\n1282#2,6:2970\n1282#2,6:2976\n1282#2,6:2982\n1282#2,6:2988\n1282#2,6:2994\n85#3:3000\n117#3,2:3001\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/SelectableChipElevation\n*L\n2502#1:2970,6\n2503#1:2976,6\n2504#1:2982,6\n2556#1:2988,6\n2558#1:2994,6\n2503#1:3000\n2503#1:3001,2\n*E\n"})
public final class pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float elevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float draggedElevation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$1$1", f = "Chip.kt", i = {}, l = {2505}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14541o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f14542p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f14543q;

        /* JADX INFO: renamed from: i1.pc$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0181a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f14544a;

            C0181a(SnapshotStateList<j> snapshotStateList) {
                this.f14544a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f14544a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f14544a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f14544a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f14544a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f14544a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f14544a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f14544a.remove(((o.a) jVar).getPress());
                } else if (jVar instanceof f0.b) {
                    this.f14544a.add(jVar);
                } else if (jVar instanceof c) {
                    this.f14544a.remove(((c) jVar).getStart());
                } else if (jVar instanceof f0.a) {
                    this.f14544a.remove(((f0.a) jVar).getStart());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14542p = kVar;
            this.f14543q = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14542p, this.f14543q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14541o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f14542p.c();
                C0181a c0181a = new C0181a(this.f14543q);
                this.f14541o = 1;
                if (iVarC.collect(c0181a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", f = "Chip.kt", i = {}, l = {2562, 2564}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14545o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<x3.h, a0.o> f14546p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f14547q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f14548r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ j f14549s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ b2<j> f14550t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0.b<x3.h, a0.o> bVar, float f6, boolean z5, j jVar, b2<j> b2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14546p = bVar;
            this.f14547q = f6;
            this.f14548r = z5;
            this.f14549s = jVar;
            this.f14550t = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f14546p, this.f14547q, this.f14548r, this.f14549s, this.f14550t, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
        
            if (r6.u(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
        
            if (j1.j1.d(r1, r3, r6, r4, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14545o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!x3.h.j(this.f14546p.l().getValue(), this.f14547q)) {
                    if (this.f14548r) {
                        j jVarD = pc.d(this.f14550t);
                        a0.b<x3.h, a0.o> bVar = this.f14546p;
                        float f6 = this.f14547q;
                        j jVar = this.f14549s;
                        this.f14545o = 2;
                    } else {
                        a0.b<x3.h, a0.o> bVar2 = this.f14546p;
                        x3.h hVarE = x3.h.e(this.f14547q);
                        this.f14545o = 1;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1 && i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            pc.e(this.f14550t, this.f14549s);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ pc(float f6, float f7, float f8, float f9, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10, f11);
    }

    private final v4<x3.h> c(boolean z5, k kVar, m mVar, int i6) {
        float f6;
        if (w.P()) {
            w.Y(664514136, i6, -1, "androidx.compose.material3.SelectableChipElevation.animateElevation (Chip.kt:2500)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = j4.f();
            mVar.G(objN);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objN;
        Object objN2 = mVar.N();
        if (objN2 == companion.a()) {
            objN2 = q4.d(null, null, 2, null);
            mVar.G(objN2);
        }
        b2 b2Var = (b2) objN2;
        boolean z6 = true;
        boolean z7 = (((i6 & 112) ^ 48) > 32 && mVar.changed(kVar)) || (i6 & 48) == 32;
        Object objN3 = mVar.N();
        if (z7 || objN3 == companion.a()) {
            objN3 = new a(kVar, snapshotStateList, null);
            mVar.G(objN3);
        }
        Function0.g(kVar, (Function2) objN3, mVar, (i6 >> 3) & 14);
        j jVar = (j) CollectionsKt.lastOrNull(snapshotStateList);
        if (!z5) {
            f6 = this.disabledElevation;
        } else if (jVar instanceof o.b) {
            f6 = this.pressedElevation;
        } else if (jVar instanceof g) {
            f6 = this.hoveredElevation;
        } else if (jVar instanceof d) {
            f6 = this.focusedElevation;
        } else {
            f6 = jVar instanceof f0.b ? this.draggedElevation : this.elevation;
        }
        Object objN4 = mVar.N();
        if (objN4 == companion.a()) {
            Object bVar = new a0.b(x3.h.e(f6), q3.Q(x3.h.INSTANCE), null, null, 12, null);
            mVar.G(bVar);
            objN4 = bVar;
        }
        a0.b bVar2 = (a0.b) objN4;
        x3.h hVarE = x3.h.e(f6);
        boolean zP = mVar.P(bVar2) | mVar.u(f6);
        if ((((i6 & 14) ^ 6) <= 4 || !mVar.t(z5)) && (i6 & 6) != 4) {
            z6 = false;
        }
        boolean zP2 = zP | z6 | mVar.P(jVar);
        Object objN5 = mVar.N();
        if (zP2 || objN5 == companion.a()) {
            Object bVar3 = new b(bVar2, f6, z5, jVar, b2Var, null);
            mVar.G(bVar3);
            objN5 = bVar3;
        }
        Function0.g(hVarE, (Function2) objN5, mVar, 0);
        v4<x3.h> v4VarH = bVar2.h();
        if (w.P()) {
            w.X();
        }
        return v4VarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j d(b2<j> b2Var) {
        return b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b2<j> b2Var, j jVar) {
        b2Var.setValue(jVar);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof pc)) {
            return false;
        }
        pc pcVar = (pc) other;
        return x3.h.j(this.elevation, pcVar.elevation) && x3.h.j(this.pressedElevation, pcVar.pressedElevation) && x3.h.j(this.focusedElevation, pcVar.focusedElevation) && x3.h.j(this.hoveredElevation, pcVar.hoveredElevation) && x3.h.j(this.disabledElevation, pcVar.disabledElevation);
    }

    @NotNull
    public final v4<x3.h> f(boolean z5, @NotNull k kVar, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1888175651, i6, -1, "androidx.compose.material3.SelectableChipElevation.shadowElevation (Chip.kt:2492)");
        }
        v4<x3.h> v4VarC = c(z5, kVar, mVar, i6 & 1022);
        if (w.P()) {
            w.X();
        }
        return v4VarC;
    }

    public int hashCode() {
        return (((((((x3.h.k(this.elevation) * 31) + x3.h.k(this.pressedElevation)) * 31) + x3.h.k(this.focusedElevation)) * 31) + x3.h.k(this.hoveredElevation)) * 31) + x3.h.k(this.disabledElevation);
    }

    private pc(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.elevation = f6;
        this.pressedElevation = f7;
        this.focusedElevation = f8;
        this.hoveredElevation = f9;
        this.draggedElevation = f10;
        this.disabledElevation = f11;
    }
}
