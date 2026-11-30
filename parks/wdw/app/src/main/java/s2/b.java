package s2;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0016\u0010/\u001a\u0004\u0018\u00010,8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Ls2/b;", "", "<init>", "()V", "Lh2/e;", "available", "Ls2/e;", "source", "d", "(JI)J", "consumed", "b", "(JJI)J", "Lx3/y;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls2/c;", "Ls2/c;", "f", "()Ls2/c;", "k", "(Ls2/c;)V", "nestedScrollNode", "getLastKnownParentNode$ui_release", "j", "lastKnownParentNode", "Lkotlin/Function0;", "Lkotlinx/coroutines/p0;", "Lkotlin/jvm/functions/Function0;", "getCalculateNestedScrollScope$ui_release", "()Lkotlin/jvm/functions/Function0;", "i", "(Lkotlin/jvm/functions/Function0;)V", "calculateNestedScrollScope", "Lkotlinx/coroutines/p0;", "h", "()Lkotlinx/coroutines/p0;", "l", "(Lkotlinx/coroutines/p0;)V", "scope", "e", "coroutineScope", "Ls2/a;", "g", "()Ls2/a;", "parent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private s2.c nestedScrollNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private s2.c lastKnownParentNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<? extends p0> calculateNestedScrollScope = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p0 scope;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/p0;", "f", "()Lkotlinx/coroutines/p0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<p0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return b.this.getScope();
        }
    }

    /* JADX INFO: renamed from: s2.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {222, 224}, m = "dispatchPostFling-RZ2iAVY", n = {}, s = {})
    static final class C0264b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f21000o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21002q;

        C0264b(Continuation<? super C0264b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21000o = obj;
            this.f21002q |= androidx.customview.widget.a.INVALID_ID;
            return b.this.a(0L, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {199}, m = "dispatchPreFling-QWom1Mo", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f21003o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21005q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21003o = obj;
            this.f21005q |= androidx.customview.widget.a.INVALID_ID;
            return b.this.c(0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r0 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (r0 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        return r1;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r6, long r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super x3.y> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof s2.b.C0264b
            if (r0 == 0) goto L14
            r0 = r10
            s2.b$b r0 = (s2.b.C0264b) r0
            int r1 = r0.f21002q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f21002q = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            s2.b$b r0 = new s2.b$b
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r0 = r10.f21000o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r10.f21002q
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r0)
            goto L6d
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r0)
            goto L50
        L3a:
            kotlin.ResultKt.throwOnFailure(r0)
            s2.a r0 = r5.g()
            if (r0 != 0) goto L5e
            s2.c r5 = r5.lastKnownParentNode
            if (r5 == 0) goto L57
            r10.f21002q = r4
            java.lang.Object r0 = r5.M(r6, r8, r10)
            if (r0 != r1) goto L50
            goto L6c
        L50:
            x3.y r0 = (x3.y) r0
            long r5 = r0.getPackedValue()
            goto L7a
        L57:
            x3.y$a r5 = x3.y.INSTANCE
            long r5 = r5.a()
            goto L7a
        L5e:
            s2.a r5 = r5.g()
            if (r5 == 0) goto L74
            r10.f21002q = r3
            java.lang.Object r0 = r5.M(r6, r8, r10)
            if (r0 != r1) goto L6d
        L6c:
            return r1
        L6d:
            x3.y r0 = (x3.y) r0
            long r5 = r0.getPackedValue()
            goto L7a
        L74:
            x3.y$a r5 = x3.y.INSTANCE
            long r5 = r5.a()
        L7a:
            x3.y r5 = x3.y.b(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.b.a(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long b(long consumed, long available, int source) {
        s2.a aVarG = g();
        return aVarG != null ? aVarG.g0(consumed, available, source) : h2.e.INSTANCE.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(long j6, @NotNull Continuation<? super y> continuation) {
        c cVar;
        long jA;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f21005q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f21005q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objE0 = cVar.f21003o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f21005q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objE0);
            s2.a aVarG = g();
            if (aVarG != null) {
                cVar.f21005q = 1;
                objE0 = aVarG.E0(j6, cVar);
                if (objE0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                jA = y.INSTANCE.a();
            }
            return y.b(jA);
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objE0);
        jA = ((y) objE0).getPackedValue();
        return y.b(jA);
    }

    public final long d(long available, int source) {
        s2.a aVarG = g();
        return aVarG != null ? aVarG.P1(available, source) : h2.e.INSTANCE.c();
    }

    @NotNull
    public final p0 e() {
        p0 p0Var = (p0) this.calculateNestedScrollScope.invoke();
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final s2.c getNestedScrollNode() {
        return this.nestedScrollNode;
    }

    @Nullable
    public final s2.a g() {
        s2.c cVar = this.nestedScrollNode;
        if (cVar != null) {
            return cVar.P2();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final p0 getScope() {
        return this.scope;
    }

    public final void i(@NotNull Function0<? extends p0> function0) {
        this.calculateNestedScrollScope = function0;
    }

    public final void j(@Nullable s2.c cVar) {
        this.lastKnownParentNode = cVar;
    }

    public final void k(@Nullable s2.c cVar) {
        this.nestedScrollNode = cVar;
    }

    public final void l(@Nullable p0 p0Var) {
        this.scope = p0Var;
    }
}
