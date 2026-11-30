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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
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
        /* synthetic */ Object f21693o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21695q;

        C0264b(Continuation<? super C0264b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21693o = obj;
            this.f21695q |= androidx.customview.widget.a.INVALID_ID;
            return b.this.a(0L, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {199}, m = "dispatchPreFling-QWom1Mo", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f21696o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21698q;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21696o = obj;
            this.f21698q |= androidx.customview.widget.a.INVALID_ID;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j6, long j7, @NotNull Continuation<? super y> continuation) {
        C0264b c0264b;
        long jA;
        if (continuation instanceof C0264b) {
            c0264b = (C0264b) continuation;
            int i6 = c0264b.f21695q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0264b.f21695q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0264b = new C0264b(continuation);
            }
        } else {
            c0264b = new C0264b(continuation);
        }
        C0264b c0264b2 = c0264b;
        Object objM = c0264b2.f21693o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0264b2.f21695q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objM);
            if (g() == null) {
                s2.c cVar = this.lastKnownParentNode;
                if (cVar != null) {
                    c0264b2.f21695q = 1;
                    objM = cVar.M(j6, j7, c0264b2);
                } else {
                    jA = y.INSTANCE.a();
                }
            } else {
                s2.a aVarG = g();
                if (aVarG != null) {
                    c0264b2.f21695q = 2;
                    objM = aVarG.M(j6, j7, c0264b2);
                } else {
                    jA = y.INSTANCE.a();
                }
            }
        } else if (i7 == 1) {
            ResultKt.throwOnFailure(objM);
            jA = ((y) objM).getPackedValue();
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
            jA = ((y) objM).getPackedValue();
        }
        return y.b(jA);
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
            int i6 = cVar.f21698q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f21698q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objE0 = cVar.f21696o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f21698q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objE0);
            s2.a aVarG = g();
            if (aVarG != null) {
                cVar.f21698q = 1;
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
