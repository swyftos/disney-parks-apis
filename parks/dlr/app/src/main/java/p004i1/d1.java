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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001e"}, d2 = {"Li1/d1;", "", "Lx3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lf0/k;", "interactionSource", "Ln1/v4;", "e", "(ZLf0/k;Ln1/m;I)Ln1/v4;", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1282#2,6:848\n1282#2,6:854\n1282#2,6:860\n1282#2,6:866\n1282#2,6:872\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardElevation\n*L\n658#1:848,6\n668#1:854,6\n669#1:860,6\n721#1:866,6\n723#1:872,6\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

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
    @DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$1$1", f = "Card.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12997o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f12998p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f12999q;

        /* JADX INFO: renamed from: i1.d1$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0175a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f13000a;

            C0175a(SnapshotStateList<j> snapshotStateList) {
                this.f13000a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f13000a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f13000a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f13000a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f13000a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f13000a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f13000a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f13000a.remove(((o.a) jVar).getPress());
                } else if (jVar instanceof f0.b) {
                    this.f13000a.add(jVar);
                } else if (jVar instanceof c) {
                    this.f13000a.remove(((c) jVar).getStart());
                } else if (jVar instanceof f0.a) {
                    this.f13000a.remove(((f0.a) jVar).getStart());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12998p = kVar;
            this.f12999q = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12998p, this.f12999q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12997o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f12998p.c();
                C0175a c0175a = new C0175a(this.f12999q);
                this.f12997o = 1;
                if (iVarC.collect(c0175a, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$2$1", f = "Card.kt", i = {}, l = {727, 737}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13001o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<x3.h, a0.o> f13002p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f13003q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f13004r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ d1 f13005s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ j f13006t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0.b<x3.h, a0.o> bVar, float f6, boolean z5, d1 d1Var, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13002p = bVar;
            this.f13003q = f6;
            this.f13004r = z5;
            this.f13005s = d1Var;
            this.f13006t = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f13002p, this.f13003q, this.f13004r, this.f13005s, this.f13006t, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.u(r1, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00af, code lost:
        
            if (j1.j1.d(r7, r1, r3, r4, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13001o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!x3.h.j(this.f13002p.l().getValue(), this.f13003q)) {
                    if (this.f13004r) {
                        float value = this.f13002p.l().getValue();
                        j bVar = null;
                        if (x3.h.j(value, this.f13005s.pressedElevation)) {
                            bVar = new o.b(h2.e.INSTANCE.c(), null);
                        } else if (x3.h.j(value, this.f13005s.hoveredElevation)) {
                            bVar = new g();
                        } else if (x3.h.j(value, this.f13005s.focusedElevation)) {
                            bVar = new d();
                        } else if (x3.h.j(value, this.f13005s.draggedElevation)) {
                            bVar = new f0.b();
                        }
                        a0.b<x3.h, a0.o> bVar2 = this.f13002p;
                        float f6 = this.f13003q;
                        j jVar = this.f13006t;
                        this.f13001o = 2;
                    } else {
                        a0.b<x3.h, a0.o> bVar3 = this.f13002p;
                        x3.h hVarE = x3.h.e(this.f13003q);
                        this.f13001o = 1;
                    }
                }
            } else {
                if (i6 != 1 && i6 != 2) {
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

    public /* synthetic */ d1(float f6, float f7, float f8, float f9, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10, f11);
    }

    private final v4<x3.h> e(boolean z5, k kVar, m mVar, int i6) {
        float f6;
        a0.b bVar;
        if (w.P()) {
            w.Y(-1421890746, i6, -1, "androidx.compose.material3.CardElevation.animateElevation (Card.kt:666)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = j4.f();
            mVar.G(objN);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objN;
        boolean z6 = true;
        boolean z7 = (((i6 & 112) ^ 48) > 32 && mVar.changed(kVar)) || (i6 & 48) == 32;
        Object objN2 = mVar.N();
        if (z7 || objN2 == companion.a()) {
            objN2 = new a(kVar, snapshotStateList, null);
            mVar.G(objN2);
        }
        Function0.g(kVar, (Function2) objN2, mVar, (i6 >> 3) & 14);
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
            f6 = jVar instanceof f0.b ? this.draggedElevation : this.defaultElevation;
        }
        Object objN3 = mVar.N();
        if (objN3 == companion.a()) {
            Object bVar2 = new a0.b(x3.h.e(f6), q3.Q(x3.h.INSTANCE), null, null, 12, null);
            mVar.G(bVar2);
            objN3 = bVar2;
        }
        a0.b bVar3 = (a0.b) objN3;
        x3.h hVarE = x3.h.e(f6);
        boolean zP = mVar.P(bVar3) | mVar.u(f6) | ((((i6 & 14) ^ 6) > 4 && mVar.t(z5)) || (i6 & 6) == 4);
        if ((((i6 & 896) ^ 384) <= 256 || !mVar.changed(this)) && (i6 & 384) != 256) {
            z6 = false;
        }
        boolean zP2 = zP | z6 | mVar.P(jVar);
        Object objN4 = mVar.N();
        if (zP2 || objN4 == companion.a()) {
            bVar = bVar3;
            Object bVar4 = new b(bVar, f6, z5, this, jVar, null);
            mVar.G(bVar4);
            objN4 = bVar4;
        } else {
            bVar = bVar3;
        }
        Function0.g(hVarE, (Function2) objN4, mVar, 0);
        v4<x3.h> v4VarH = bVar.h();
        if (w.P()) {
            w.X();
        }
        return v4VarH;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) other;
        return x3.h.j(this.defaultElevation, d1Var.defaultElevation) && x3.h.j(this.pressedElevation, d1Var.pressedElevation) && x3.h.j(this.focusedElevation, d1Var.focusedElevation) && x3.h.j(this.hoveredElevation, d1Var.hoveredElevation) && x3.h.j(this.disabledElevation, d1Var.disabledElevation);
    }

    @NotNull
    public final v4<x3.h> f(boolean z5, @Nullable k kVar, @Nullable m mVar, int i6) {
        mVar.s(-1763481333);
        if (w.P()) {
            w.Y(-1763481333, i6, -1, "androidx.compose.material3.CardElevation.shadowElevation (Card.kt:655)");
        }
        if (kVar != null) {
            mVar.s(167824247);
            mVar.q();
            v4<x3.h> v4VarE = e(z5, kVar, mVar, i6 & 1022);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return v4VarE;
        }
        mVar.s(167751211);
        Object objN = mVar.N();
        if (objN == m.INSTANCE.a()) {
            objN = q4.d(x3.h.e(this.defaultElevation), null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        mVar.q();
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return b2Var;
    }

    public int hashCode() {
        return (((((((x3.h.k(this.defaultElevation) * 31) + x3.h.k(this.pressedElevation)) * 31) + x3.h.k(this.focusedElevation)) * 31) + x3.h.k(this.hoveredElevation)) * 31) + x3.h.k(this.disabledElevation);
    }

    private d1(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.focusedElevation = f8;
        this.hoveredElevation = f9;
        this.draggedElevation = f10;
        this.disabledElevation = f11;
    }
}
