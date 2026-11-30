package p004i1;

import a0.q3;
import androidx.compose.runtime.snapshots.SnapshotStateList;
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
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import po0.i;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001c"}, d2 = {"Li1/s0;", "", "Lx3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lf0/k;", "interactionSource", "Ln1/v4;", "d", "(ZLf0/k;Ln1/m;I)Ln1/v4;", "e", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1117:1\n1282#2,6:1118\n1282#2,6:1124\n1282#2,6:1130\n1282#2,6:1136\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonElevation\n*L\n949#1:1118,6\n950#1:1124,6\n992#1:1130,6\n994#1:1136,6\n*E\n"})
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ButtonElevation$animateElevation$1$1", f = "Button.kt", i = {}, l = {951}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14417o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f14418p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f14419q;

        /* JADX INFO: renamed from: i1.s0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0185a<T> implements po0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f14420a;

            C0185a(SnapshotStateList<j> snapshotStateList) {
                this.f14420a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f14420a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f14420a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f14420a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f14420a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f14420a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f14420a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f14420a.remove(((o.a) jVar).getPress());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14418p = kVar;
            this.f14419q = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14418p, this.f14419q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14417o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f14418p.c();
                C0185a c0185a = new C0185a(this.f14419q);
                this.f14417o = 1;
                if (iVarC.collect(c0185a, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", i = {}, l = {998, 1007}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14421o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ a0.b<x3.h, a0.o> f14422p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f14423q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f14424r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ s0 f14425s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ j f14426t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0.b<x3.h, a0.o> bVar, float f6, boolean z5, s0 s0Var, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14422p = bVar;
            this.f14423q = f6;
            this.f14424r = z5;
            this.f14425s = s0Var;
            this.f14426t = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f14422p, this.f14423q, this.f14424r, this.f14425s, this.f14426t, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.u(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (j1.j1.d(r7, r1, r3, r4, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.f14421o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto La0
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)
                a0.b<x3.h, a0.o> r7 = r6.f14422p
                java.lang.Object r7 = r7.l()
                x3.h r7 = (x3.h) r7
                float r7 = r7.getValue()
                float r1 = r6.f14423q
                boolean r7 = x3.h.j(r7, r1)
                if (r7 != 0) goto La0
                boolean r7 = r6.f14424r
                if (r7 != 0) goto L48
                a0.b<x3.h, a0.o> r7 = r6.f14422p
                float r1 = r6.f14423q
                x3.h r1 = x3.h.e(r1)
                r6.f14421o = r3
                java.lang.Object r6 = r7.u(r1, r6)
                if (r6 != r0) goto La0
                goto L9f
            L48:
                a0.b<x3.h, a0.o> r7 = r6.f14422p
                java.lang.Object r7 = r7.l()
                x3.h r7 = (x3.h) r7
                float r7 = r7.getValue()
                i1.s0 r1 = r6.f14425s
                float r1 = p004i1.s0.c(r1)
                boolean r1 = x3.h.j(r7, r1)
                r3 = 0
                if (r1 == 0) goto L6e
                f0.o$b r7 = new f0.o$b
                h2.e$a r1 = h2.e.INSTANCE
                long r4 = r1.c()
                r7.<init>(r4, r3)
                r3 = r7
                goto L91
            L6e:
                i1.s0 r1 = r6.f14425s
                float r1 = p004i1.s0.b(r1)
                boolean r1 = x3.h.j(r7, r1)
                if (r1 == 0) goto L80
                f0.g r3 = new f0.g
                r3.<init>()
                goto L91
            L80:
                i1.s0 r1 = r6.f14425s
                float r1 = p004i1.s0.a(r1)
                boolean r7 = x3.h.j(r7, r1)
                if (r7 == 0) goto L91
                f0.d r3 = new f0.d
                r3.<init>()
            L91:
                a0.b<x3.h, a0.o> r7 = r6.f14422p
                float r1 = r6.f14423q
                f0.j r4 = r6.f14426t
                r6.f14421o = r2
                java.lang.Object r6 = j1.j1.d(r7, r1, r3, r4, r6)
                if (r6 != r0) goto La0
            L9f:
                return r0
            La0:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i1.s0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ s0(float f6, float f7, float f8, float f9, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10);
    }

    private final v4<x3.h> d(boolean z5, k kVar, m mVar, int i6) {
        float f6;
        a0.b bVar;
        if (w.P()) {
            w.Y(-1312510462, i6, -1, "androidx.compose.material3.ButtonElevation.animateElevation (Button.kt:947)");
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
        } else {
            f6 = jVar instanceof d ? this.focusedElevation : this.defaultElevation;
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

    @NotNull
    public final v4<x3.h> e(boolean z5, @NotNull k kVar, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-2045116089, i6, -1, "androidx.compose.material3.ButtonElevation.shadowElevation (Button.kt:939)");
        }
        v4<x3.h> v4VarD = d(z5, kVar, mVar, i6 & 1022);
        if (w.P()) {
            w.X();
        }
        return v4VarD;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) other;
        return x3.h.j(this.defaultElevation, s0Var.defaultElevation) && x3.h.j(this.pressedElevation, s0Var.pressedElevation) && x3.h.j(this.focusedElevation, s0Var.focusedElevation) && x3.h.j(this.hoveredElevation, s0Var.hoveredElevation) && x3.h.j(this.disabledElevation, s0Var.disabledElevation);
    }

    public int hashCode() {
        return (((((((x3.h.k(this.defaultElevation) * 31) + x3.h.k(this.pressedElevation)) * 31) + x3.h.k(this.focusedElevation)) * 31) + x3.h.k(this.hoveredElevation)) * 31) + x3.h.k(this.disabledElevation);
    }

    private s0(float f6, float f7, float f8, float f9, float f10) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.focusedElevation = f8;
        this.hoveredElevation = f9;
        this.disabledElevation = f10;
    }
}
