package p005g1;

import androidx.compose.runtime.k0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import p008k1.o1;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0018\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R/\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lg1/cd;", "", "<init>", "()V", "", "message", "actionLabel", "", "withDismissAction", "Lg1/tc;", "duration", "Lg1/ld;", "e", "(Ljava/lang/String;Ljava/lang/String;ZLg1/tc;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg1/md;", "visuals", "d", "(Lg1/md;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lrn0/a;", "a", "Lrn0/a;", "mutex", "Lg1/rc;", "<set-?>", "b", "Lk1/o1;", "()Lg1/rc;", "c", "(Lg1/rc;)V", "currentSnackbarData", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,423:1\n85#2:424\n117#2,2:425\n116#3,7:427\n124#3:445\n318#4,11:434\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostState\n*L\n72#1:424\n72#1:425,2\n126#1:427,7\n126#1:445\n128#1:434,11\n*E\n"})
public final class cd {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final rn0.a mutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o1 currentSnackbarData = k0.d(null, null, 2, null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, d2 = {"Lg1/cd$a;", "Lg1/rc;", "Lg1/md;", "visuals", "Lkotlinx/coroutines/n;", "Lg1/ld;", "continuation", "<init>", "(Lg1/md;Lkotlinx/coroutines/n;)V", "", "b", "()V", "dismiss", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lg1/md;", "()Lg1/md;", "Lkotlinx/coroutines/n;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a implements rc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final md visuals;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final n<ld> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public a(md mdVar, n<? super ld> nVar) {
            this.visuals = mdVar;
            this.continuation = nVar;
        }

        @Override // p005g1.rc
        /* JADX INFO: renamed from: a, reason: from getter */
        public md getVisuals() {
            return this.visuals;
        }

        @Override // p005g1.rc
        public void b() {
            if (this.continuation.isActive()) {
                n<ld> nVar = this.continuation;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ld.ActionPerformed));
            }
        }

        @Override // p005g1.rc
        public void dismiss() {
            if (this.continuation.isActive()) {
                n<ld> nVar = this.continuation;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ld.Dismissed));
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || a.class != other.getClass()) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(getVisuals(), aVar.getVisuals()) && Intrinsics.areEqual(this.continuation, aVar.continuation);
        }

        public int hashCode() {
            return (getVisuals().hashCode() * 31) + this.continuation.hashCode();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lg1/cd$b;", "Lg1/md;", "", "message", "actionLabel", "", "withDismissAction", "Lg1/tc;", "duration", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLg1/tc;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", "Z", "()Z", "d", "Lg1/tc;", "getDuration", "()Lg1/tc;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements md {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String message;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String actionLabel;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean withDismissAction;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final tc duration;

        public b(String str, String str2, boolean z6, tc tcVar) {
            this.message = str;
            this.actionLabel = str2;
            this.withDismissAction = z6;
            this.duration = tcVar;
        }

        @Override // p005g1.md
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getMessage() {
            return this.message;
        }

        @Override // p005g1.md
        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getWithDismissAction() {
            return this.withDismissAction;
        }

        @Override // p005g1.md
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getActionLabel() {
            return this.actionLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || b.class != other.getClass()) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(getMessage(), bVar.getMessage()) && Intrinsics.areEqual(getActionLabel(), bVar.getActionLabel()) && getWithDismissAction() == bVar.getWithDismissAction() && getDuration() == bVar.getDuration();
        }

        @Override // p005g1.md
        public tc getDuration() {
            return this.duration;
        }

        public int hashCode() {
            int iHashCode = getMessage().hashCode() * 31;
            String actionLabel = getActionLabel();
            return ((((iHashCode + (actionLabel != null ? actionLabel.hashCode() : 0)) * 31) + Boolean.hashCode(getWithDismissAction())) * 31) + getDuration().hashCode();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", i = {0, 0, 1, 1, 1}, l = {428, 431}, m = "showSnackbar", n = {"visuals", "$this$withLock_u24default$iv", "visuals", "$this$withLock_u24default$iv", "$completion$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f12886j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f12887k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f12888l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f12889m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12891o;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f12889m = obj;
            this.f12891o |= Integer.MIN_VALUE;
            return cd.this.d(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(rc rcVar) {
        this.currentSnackbarData.setValue(rcVar);
    }

    public static /* synthetic */ Object f(cd cdVar, String str, String str2, boolean z6, tc tcVar, Continuation continuation, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        boolean z7 = z6;
        if ((i6 & 8) != 0) {
            tcVar = str3 == null ? tc.Short : tc.Indefinite;
        }
        return cdVar.e(str, str3, z7, tcVar, continuation);
    }

    public final rc b() {
        return (rc) this.currentSnackbarData.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(md mdVar, Continuation<? super ld> continuation) {
        c cVar;
        rn0.a aVar;
        Throwable th;
        rn0.a aVar2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f12891o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f12891o = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f12889m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f12891o;
        try {
            try {
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVar = this.mutex;
                    cVar.f12886j = mdVar;
                    cVar.f12887k = aVar;
                    cVar.f12891o = 1;
                    if (aVar.i((Object) null, cVar) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i7 != 1) {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (rn0.a) cVar.f12887k;
                    try {
                        ResultKt.throwOnFailure(obj);
                        c(null);
                        aVar2.k((Object) null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        c(null);
                        throw th;
                    }
                }
                rn0.a aVar3 = (rn0.a) cVar.f12887k;
                md mdVar2 = (md) cVar.f12886j;
                ResultKt.throwOnFailure(obj);
                aVar = aVar3;
                mdVar = mdVar2;
                cVar.f12886j = mdVar;
                cVar.f12887k = aVar;
                cVar.f12888l = cVar;
                cVar.f12891o = 2;
                p pVar = new p(IntrinsicsKt.intercepted(cVar), 1);
                pVar.D();
                c(new a(mdVar, pVar));
                Object objV = pVar.v();
                if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(cVar);
                }
                if (objV != coroutine_suspended) {
                    rn0.a aVar4 = aVar;
                    obj = objV;
                    aVar2 = aVar4;
                    c(null);
                    aVar2.k((Object) null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                c(null);
                throw th;
            }
        } catch (Throwable th4) {
            mdVar.k((Object) null);
            throw th4;
        }
    }

    public final Object e(String str, String str2, boolean z6, tc tcVar, Continuation<? super ld> continuation) {
        return d(new b(str, str2, z6, tcVar), continuation);
    }
}
