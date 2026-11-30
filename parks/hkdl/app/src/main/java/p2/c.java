package p2;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import u3.y;
import w2.k2;
import w2.l2;
import y1.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b \u0010\bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00106\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010$R\u001a\u0010=\u001a\u0002098BX\u0082\u0004¢\u0006\f\u0012\u0004\b<\u0010\u000e\u001a\u0004\b:\u0010;R\u0016\u0010?\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010-¨\u0006@"}, d2 = {"Lp2/c;", "Lw2/k2;", "Lp2/a;", "Landroidx/compose/ui/Modifier$c;", "connection", "Lp2/b;", "dispatcher", "<init>", "(Lp2/a;Lp2/b;)V", "newDispatcher", "", "R2", "(Lp2/b;)V", "S2", "()V", "Q2", "Le2/e;", "available", "Lp2/e;", "source", "Q1", "(JI)J", "consumed", "g0", "(JJI)J", "Lu3/y;", "F0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v2", "w2", "T2", "a", "Lp2/a;", "getConnection", "()Lp2/a;", "setConnection", "(Lp2/a;)V", "b", "Lp2/b;", "resolvedDispatcher", "c", "Lp2/c;", "getLastKnownParentNode$ui_release", "()Lp2/c;", "setLastKnownParentNode$ui_release", "(Lp2/c;)V", "lastKnownParentNode", "", "d", "Ljava/lang/Object;", "T0", "()Ljava/lang/Object;", "traverseKey", "O2", "parentConnection", "Lkotlinx/coroutines/p0;", "N2", "()Lkotlinx/coroutines/p0;", "getNestedCoroutineScope$annotations", "nestedCoroutineScope", "P2", "parentNestedScrollNode", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends Modifier.c implements k2, p2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p2.a connection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p2.b resolvedDispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private c lastKnownParentNode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 0, 1}, l = {122, 127}, m = "onPostFling-RZ2iAVY", n = {"consumed", "available", "selfConsumed"}, s = {"J$0", "J$1", "J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f20880j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f20881k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f20882l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f20884n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f20882l = obj;
            this.f20884n |= Integer.MIN_VALUE;
            return c.this.K(0L, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 1}, l = {115, 116}, m = "onPreFling-QWom1Mo", n = {"available", "parentPreConsumed"}, s = {"J$0", "J$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f20885j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f20886k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f20888m;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f20886k = obj;
            this.f20888m |= Integer.MIN_VALUE;
            return c.this.F0(0L, this);
        }
    }

    /* JADX INFO: renamed from: p2.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/p0;", "a", "()Lkotlinx/coroutines/p0;"}, k = 3, mv = {2, 0, 0})
    static final class C0264c extends Lambda implements Function0<p0> {
        C0264c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return c.this.N2();
        }
    }

    public c(p2.a aVar, p2.b bVar) {
        this.connection = aVar;
        this.resolvedDispatcher = bVar == null ? new p2.b() : bVar;
        this.traverseKey = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p0 N2() {
        p0 p0VarN2;
        if (!h.isNestedScrollDispatcherNodeFixEnabled) {
            c cVarP2 = P2();
            if (cVarP2 != null && (p0VarN2 = cVarP2.N2()) != null) {
                return p0VarN2;
            }
            p0 scope = this.resolvedDispatcher.getScope();
            if (scope != null) {
                return scope;
            }
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        c cVarP3 = P2();
        p0 p0VarN3 = cVarP3 != null ? cVarP3.N2() : null;
        if (p0VarN3 != null && q0.i(p0VarN3)) {
            return p0VarN3;
        }
        p0 scope2 = this.resolvedDispatcher.getScope();
        if (scope2 != null) {
            return scope2;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    private final p2.a O2() {
        if (getIsAttached()) {
            return P2();
        }
        return null;
    }

    private final void Q2() {
        if (this.resolvedDispatcher.getNestedScrollNode() == this) {
            this.resolvedDispatcher.k(null);
        }
    }

    private final void R2(p2.b newDispatcher) {
        Q2();
        if (newDispatcher == null) {
            this.resolvedDispatcher = new p2.b();
        } else if (!Intrinsics.areEqual(newDispatcher, this.resolvedDispatcher)) {
            this.resolvedDispatcher = newDispatcher;
        }
        if (getIsAttached()) {
            S2();
        }
    }

    private final void S2() {
        this.resolvedDispatcher.k(this);
        this.resolvedDispatcher.j(null);
        this.lastKnownParentNode = null;
        this.resolvedDispatcher.i(new C0264c());
        this.resolvedDispatcher.l(l2());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r9 == r1) goto L25;
     */
    @Override // p2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object F0(long j6, Continuation<? super y> continuation) {
        b bVar;
        long jA;
        long j7;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f20888m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f20888m = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objF0 = bVar.f20886k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f20888m;
        if (i7 != 0) {
            if (i7 == 1) {
                j6 = bVar.f20885j;
                ResultKt.throwOnFailure(objF0);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j7 = bVar.f20885j;
                ResultKt.throwOnFailure(objF0);
            }
            return y.b(y.l(j7, ((y) objF0).getPackedValue()));
        }
        ResultKt.throwOnFailure(objF0);
        p2.a aVarO2 = O2();
        if (aVarO2 != null) {
            bVar.f20885j = j6;
            bVar.f20888m = 1;
            objF0 = aVarO2.F0(j6, bVar);
        } else {
            jA = y.INSTANCE.a();
            p2.a aVar = this.connection;
            long jK = y.k(j6, jA);
            bVar.f20885j = jA;
            bVar.f20888m = 2;
            objF0 = aVar.F0(jK, bVar);
            if (objF0 != coroutine_suspended) {
                j7 = jA;
                return y.b(y.l(j7, ((y) objF0).getPackedValue()));
            }
        }
        return coroutine_suspended;
        jA = ((y) objF0).getPackedValue();
        p2.a aVar2 = this.connection;
        long jK2 = y.k(j6, jA);
        bVar.f20885j = jA;
        bVar.f20888m = 2;
        objF0 = aVar2.F0(jK2, bVar);
        if (objF0 != coroutine_suspended) {
            j7 = jA;
            return y.b(y.l(j7, ((y) objF0).getPackedValue()));
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // p2.a
    public Object K(long j6, long j7, Continuation<? super y> continuation) {
        a aVar;
        long j8;
        long packedValue;
        long jA;
        long j9;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f20884n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f20884n = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object objK = aVar2.f20882l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar2.f20884n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objK);
            p2.a aVar3 = this.connection;
            aVar2.f20880j = j6;
            aVar2.f20881k = j7;
            aVar2.f20884n = 1;
            objK = aVar3.K(j6, j7, aVar2);
            if (objK != coroutine_suspended) {
                j8 = j7;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            long j10 = aVar2.f20881k;
            long j11 = aVar2.f20880j;
            ResultKt.throwOnFailure(objK);
            j8 = j10;
            j6 = j11;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j9 = aVar2.f20880j;
            ResultKt.throwOnFailure(objK);
        }
        jA = ((y) objK).getPackedValue();
        packedValue = j9;
        return y.b(y.l(packedValue, jA));
        packedValue = ((y) objK).getPackedValue();
        p2.a aVarO2 = getIsAttached() ? O2() : this.lastKnownParentNode;
        if (aVarO2 != null) {
            long jL = y.l(j6, packedValue);
            long jK = y.k(j8, packedValue);
            aVar2.f20880j = packedValue;
            aVar2.f20884n = 2;
            objK = aVarO2.K(jL, jK, aVar2);
            if (objK != coroutine_suspended) {
                j9 = packedValue;
                jA = ((y) objK).getPackedValue();
                packedValue = j9;
            }
            return coroutine_suspended;
        }
        jA = y.INSTANCE.a();
        return y.b(y.l(packedValue, jA));
    }

    public final c P2() {
        if (getIsAttached()) {
            return (c) l2.b(this);
        }
        return null;
    }

    @Override // p2.a
    public long Q1(long available, int source) {
        p2.a aVarO2 = O2();
        long jQ1 = aVarO2 != null ? aVarO2.Q1(available, source) : e2.e.INSTANCE.c();
        return e2.e.q(jQ1, this.connection.Q1(e2.e.p(available, jQ1), source));
    }

    @Override // w2.k2
    /* JADX INFO: renamed from: T0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public final void T2(p2.a connection, p2.b dispatcher) {
        this.connection = connection;
        R2(dispatcher);
    }

    @Override // p2.a
    public long g0(long consumed, long available, int source) {
        long jG0 = this.connection.g0(consumed, available, source);
        p2.a aVarO2 = O2();
        return e2.e.q(jG0, aVarO2 != null ? aVarO2.g0(e2.e.q(consumed, jG0), e2.e.p(available, jG0), source) : e2.e.INSTANCE.c());
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        S2();
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        c cVar = (c) d.b(this);
        this.lastKnownParentNode = cVar;
        this.resolvedDispatcher.j(cVar);
        Q2();
    }
}
