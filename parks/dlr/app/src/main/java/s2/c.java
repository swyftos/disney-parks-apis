package s2;

import b2.h;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.y;
import z2.k2;
import z2.l2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b \u0010\bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00106\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010$R\u001a\u0010=\u001a\u0002098BX\u0082\u0004¢\u0006\f\u0012\u0004\b<\u0010\u000e\u001a\u0004\b:\u0010;R\u0016\u0010?\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010-¨\u0006@"}, d2 = {"Ls2/c;", "Lz2/k2;", "Ls2/a;", "Landroidx/compose/ui/e$c;", "connection", "Ls2/b;", "dispatcher", "<init>", "(Ls2/a;Ls2/b;)V", "newDispatcher", "", "R2", "(Ls2/b;)V", "S2", "()V", "Q2", "Lh2/e;", "available", "Ls2/e;", "source", "P1", "(JI)J", "consumed", "g0", "(JJI)J", "Lx3/y;", "E0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v2", "w2", "T2", "a", "Ls2/a;", "getConnection", "()Ls2/a;", "setConnection", "(Ls2/a;)V", "b", "Ls2/b;", "resolvedDispatcher", "c", "Ls2/c;", "getLastKnownParentNode$ui_release", "()Ls2/c;", "setLastKnownParentNode$ui_release", "(Ls2/c;)V", "lastKnownParentNode", "", "d", "Ljava/lang/Object;", "V0", "()Ljava/lang/Object;", "traverseKey", "O2", "parentConnection", "Lkotlinx/coroutines/p0;", "N2", "()Lkotlinx/coroutines/p0;", "getNestedCoroutineScope$annotations", "nestedCoroutineScope", "P2", "parentNestedScrollNode", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends androidx.compose.ui.e.c implements k2, s2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2.a connection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2.b resolvedDispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private c lastKnownParentNode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object traverseKey;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 0, 1}, l = {122, 127}, m = "onPostFling-RZ2iAVY", n = {"consumed", "available", "selfConsumed"}, s = {"J$0", "J$1", "J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f21703o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        long f21704p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f21705q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f21707s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21705q = obj;
            this.f21707s |= androidx.customview.widget.a.INVALID_ID;
            return c.this.M(0L, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 1}, l = {115, 116}, m = "onPreFling-QWom1Mo", n = {"available", "parentPreConsumed"}, s = {"J$0", "J$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f21708o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f21709p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f21711r;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21709p = obj;
            this.f21711r |= androidx.customview.widget.a.INVALID_ID;
            return c.this.E0(0L, this);
        }
    }

    /* JADX INFO: renamed from: s2.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/p0;", "f", "()Lkotlinx/coroutines/p0;"}, k = 3, mv = {2, 0, 0})
    static final class C0265c extends Lambda implements Function0<p0> {
        C0265c() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return c.this.N2();
        }
    }

    public c(@NotNull s2.a aVar, @Nullable s2.b bVar) {
        this.connection = aVar;
        this.resolvedDispatcher = bVar == null ? new s2.b() : bVar;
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

    private final s2.a O2() {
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

    private final void R2(s2.b newDispatcher) {
        Q2();
        if (newDispatcher == null) {
            this.resolvedDispatcher = new s2.b();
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
        this.resolvedDispatcher.i(new C0265c());
        this.resolvedDispatcher.l(l2());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r9 == r1) goto L25;
     */
    @Override // s2.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object E0(long j6, @NotNull Continuation<? super y> continuation) {
        b bVar;
        long jA;
        long j7;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f21711r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f21711r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objE0 = bVar.f21709p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f21711r;
        if (i7 != 0) {
            if (i7 == 1) {
                j6 = bVar.f21708o;
                ResultKt.throwOnFailure(objE0);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j7 = bVar.f21708o;
                ResultKt.throwOnFailure(objE0);
            }
            return y.b(y.l(j7, ((y) objE0).getPackedValue()));
        }
        ResultKt.throwOnFailure(objE0);
        s2.a aVarO2 = O2();
        if (aVarO2 != null) {
            bVar.f21708o = j6;
            bVar.f21711r = 1;
            objE0 = aVarO2.E0(j6, bVar);
        } else {
            jA = y.INSTANCE.a();
            s2.a aVar = this.connection;
            long jK = y.k(j6, jA);
            bVar.f21708o = jA;
            bVar.f21711r = 2;
            objE0 = aVar.E0(jK, bVar);
            if (objE0 != coroutine_suspended) {
                j7 = jA;
                return y.b(y.l(j7, ((y) objE0).getPackedValue()));
            }
        }
        return coroutine_suspended;
        jA = ((y) objE0).getPackedValue();
        s2.a aVar2 = this.connection;
        long jK2 = y.k(j6, jA);
        bVar.f21708o = jA;
        bVar.f21711r = 2;
        objE0 = aVar2.E0(jK2, bVar);
        if (objE0 != coroutine_suspended) {
            j7 = jA;
            return y.b(y.l(j7, ((y) objE0).getPackedValue()));
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // s2.a
    @Nullable
    public Object M(long j6, long j7, @NotNull Continuation<? super y> continuation) {
        a aVar;
        long j8;
        long packedValue;
        long jA;
        long j9;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f21707s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f21707s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object objM = aVar2.f21705q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar2.f21707s;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objM);
            s2.a aVar3 = this.connection;
            aVar2.f21703o = j6;
            aVar2.f21704p = j7;
            aVar2.f21707s = 1;
            objM = aVar3.M(j6, j7, aVar2);
            if (objM != coroutine_suspended) {
                j8 = j7;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            long j10 = aVar2.f21704p;
            long j11 = aVar2.f21703o;
            ResultKt.throwOnFailure(objM);
            j8 = j10;
            j6 = j11;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j9 = aVar2.f21703o;
            ResultKt.throwOnFailure(objM);
        }
        jA = ((y) objM).getPackedValue();
        packedValue = j9;
        return y.b(y.l(packedValue, jA));
        packedValue = ((y) objM).getPackedValue();
        s2.a aVarO2 = getIsAttached() ? O2() : this.lastKnownParentNode;
        if (aVarO2 != null) {
            long jL = y.l(j6, packedValue);
            long jK = y.k(j8, packedValue);
            aVar2.f21703o = packedValue;
            aVar2.f21707s = 2;
            objM = aVarO2.M(jL, jK, aVar2);
            if (objM != coroutine_suspended) {
                j9 = packedValue;
                jA = ((y) objM).getPackedValue();
                packedValue = j9;
            }
            return coroutine_suspended;
        }
        jA = y.INSTANCE.a();
        return y.b(y.l(packedValue, jA));
    }

    @Override // s2.a
    public long P1(long available, int source) {
        s2.a aVarO2 = O2();
        long jP1 = aVarO2 != null ? aVarO2.P1(available, source) : h2.e.INSTANCE.c();
        return h2.e.q(jP1, this.connection.P1(h2.e.p(available, jP1), source));
    }

    @Nullable
    public final c P2() {
        if (getIsAttached()) {
            return (c) l2.b(this);
        }
        return null;
    }

    public final void T2(@NotNull s2.a connection, @Nullable s2.b dispatcher) {
        this.connection = connection;
        R2(dispatcher);
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: V0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // s2.a
    public long g0(long consumed, long available, int source) {
        long jG0 = this.connection.g0(consumed, available, source);
        s2.a aVarO2 = O2();
        return h2.e.q(jG0, aVarO2 != null ? aVarO2.g0(h2.e.q(consumed, jG0), h2.e.p(available, jG0), source) : h2.e.INSTANCE.c());
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        S2();
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        c cVar = (c) d.b(this);
        this.lastKnownParentNode = cVar;
        this.resolvedDispatcher.j(cVar);
        Q2();
    }
}
