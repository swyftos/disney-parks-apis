package p2;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.p0;
import u3.y;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0016\u0010/\u001a\u0004\u0018\u00010,8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lp2/b;", "", "<init>", "()V", "Le2/e;", "available", "Lp2/e;", "source", "d", "(JI)J", "consumed", "b", "(JJI)J", "Lu3/y;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/c;", "Lp2/c;", "f", "()Lp2/c;", "k", "(Lp2/c;)V", "nestedScrollNode", "getLastKnownParentNode$ui_release", "j", "lastKnownParentNode", "Lkotlin/Function0;", "Lkotlinx/coroutines/p0;", "Lkotlin/jvm/functions/Function0;", "getCalculateNestedScrollScope$ui_release", "()Lkotlin/jvm/functions/Function0;", "i", "(Lkotlin/jvm/functions/Function0;)V", "calculateNestedScrollScope", "Lkotlinx/coroutines/p0;", "h", "()Lkotlinx/coroutines/p0;", "l", "(Lkotlinx/coroutines/p0;)V", "scope", "e", "coroutineScope", "Lp2/a;", "g", "()Lp2/a;", "parent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p2.c nestedScrollNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p2.c lastKnownParentNode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function0<? extends p0> calculateNestedScrollScope = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p0 scope;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/p0;", "a", "()Lkotlinx/coroutines/p0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<p0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return b.this.getScope();
        }
    }

    /* JADX INFO: renamed from: p2.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {222, 224}, m = "dispatchPostFling-RZ2iAVY", n = {}, s = {})
    static final class C0263b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f20870j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f20872l;

        C0263b(Continuation<? super C0263b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f20870j = obj;
            this.f20872l |= Integer.MIN_VALUE;
            return b.this.a(0L, 0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {199}, m = "dispatchPreFling-QWom1Mo", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f20873j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f20875l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f20873j = obj;
            this.f20875l |= Integer.MIN_VALUE;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j6, long j7, Continuation<? super y> continuation) {
        C0263b c0263b;
        long jA;
        if (continuation instanceof C0263b) {
            c0263b = (C0263b) continuation;
            int i6 = c0263b.f20872l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0263b.f20872l = i6 - Integer.MIN_VALUE;
            } else {
                c0263b = new C0263b(continuation);
            }
        } else {
            c0263b = new C0263b(continuation);
        }
        C0263b c0263b2 = c0263b;
        Object objK = c0263b2.f20870j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c0263b2.f20872l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objK);
            if (g() == null) {
                p2.c cVar = this.lastKnownParentNode;
                if (cVar != null) {
                    c0263b2.f20872l = 1;
                    objK = cVar.K(j6, j7, c0263b2);
                } else {
                    jA = y.INSTANCE.a();
                }
            } else {
                p2.a aVarG = g();
                if (aVarG != null) {
                    c0263b2.f20872l = 2;
                    objK = aVarG.K(j6, j7, c0263b2);
                } else {
                    jA = y.INSTANCE.a();
                }
            }
        } else if (i7 == 1) {
            ResultKt.throwOnFailure(objK);
            jA = ((y) objK).getPackedValue();
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objK);
            jA = ((y) objK).getPackedValue();
        }
        return y.b(jA);
    }

    public final long b(long consumed, long available, int source) {
        p2.a aVarG = g();
        return aVarG != null ? aVarG.g0(consumed, available, source) : e2.e.INSTANCE.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j6, Continuation<? super y> continuation) {
        c cVar;
        long jA;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f20875l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f20875l = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objF0 = cVar.f20873j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f20875l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objF0);
            p2.a aVarG = g();
            if (aVarG != null) {
                cVar.f20875l = 1;
                objF0 = aVarG.F0(j6, cVar);
                if (objF0 == coroutine_suspended) {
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
        ResultKt.throwOnFailure(objF0);
        jA = ((y) objF0).getPackedValue();
        return y.b(jA);
    }

    public final long d(long available, int source) {
        p2.a aVarG = g();
        return aVarG != null ? aVarG.Q1(available, source) : e2.e.INSTANCE.c();
    }

    public final p0 e() {
        p0 p0Var = (p0) this.calculateNestedScrollScope.invoke();
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final p2.c getNestedScrollNode() {
        return this.nestedScrollNode;
    }

    public final p2.a g() {
        p2.c cVar = this.nestedScrollNode;
        if (cVar != null) {
            return cVar.P2();
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final p0 getScope() {
        return this.scope;
    }

    public final void i(Function0<? extends p0> function0) {
        this.calculateNestedScrollScope = function0;
    }

    public final void j(p2.c cVar) {
        this.lastKnownParentNode = cVar;
    }

    public final void k(p2.c cVar) {
        this.nestedScrollNode = cVar;
    }

    public final void l(p0 p0Var) {
        this.scope = p0Var;
    }
}
