package p004i1;

import gn0.g;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0018\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R/\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Li1/te;", "", "<init>", "()V", "", "message", "actionLabel", "", "withDismissAction", "Li1/ke;", "duration", "Li1/cf;", "e", "(Ljava/lang/String;Ljava/lang/String;ZLi1/ke;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li1/df;", "visuals", "d", "(Li1/df;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgn0/a;", "a", "Lgn0/a;", "mutex", "Li1/ie;", "<set-?>", "b", "Ln1/b2;", "()Li1/ie;", "c", "(Li1/ie;)V", "currentSnackbarData", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,423:1\n85#2:424\n117#2,2:425\n116#3,7:427\n124#3:445\n318#4,11:434\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostState\n*L\n72#1:424\n72#1:425,2\n126#1:427,7\n126#1:445\n128#1:434,11\n*E\n"})
public final class te {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final gn0.a mutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 currentSnackbarData = q4.d(null, null, 2, null);

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Li1/te$a;", "Li1/ie;", "Li1/df;", "visuals", "Lkotlinx/coroutines/n;", "Li1/cf;", "continuation", "<init>", "(Li1/df;Lkotlinx/coroutines/n;)V", "", "a", "()V", "dismiss", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Li1/df;", "b", "()Li1/df;", "Lkotlinx/coroutines/n;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a implements ie {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final df visuals;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final n<cf> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull df dfVar, @NotNull n<? super cf> nVar) {
            this.visuals = dfVar;
            this.continuation = nVar;
        }

        @Override // p004i1.ie
        public void a() {
            if (this.continuation.isActive()) {
                n<cf> nVar = this.continuation;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(cf.ActionPerformed));
            }
        }

        @Override // p004i1.ie
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public df getVisuals() {
            return this.visuals;
        }

        @Override // p004i1.ie
        public void dismiss() {
            if (this.continuation.isActive()) {
                n<cf> nVar = this.continuation;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(cf.Dismissed));
            }
        }

        public boolean equals(@Nullable Object other) {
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

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Li1/te$b;", "Li1/df;", "", "message", "actionLabel", "", "withDismissAction", "Li1/ke;", "duration", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLi1/ke;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "b", "c", "Z", "()Z", "d", "Li1/ke;", "getDuration", "()Li1/ke;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements df {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final String message;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final String actionLabel;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean withDismissAction;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final ke duration;

        public b(@NotNull String str, @Nullable String str2, boolean z5, @NotNull ke keVar) {
            this.message = str;
            this.actionLabel = str2;
            this.withDismissAction = z5;
            this.duration = keVar;
        }

        @Override // p004i1.df
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getWithDismissAction() {
            return this.withDismissAction;
        }

        @Override // p004i1.df
        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getActionLabel() {
            return this.actionLabel;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || b.class != other.getClass()) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(getMessage(), bVar.getMessage()) && Intrinsics.areEqual(getActionLabel(), bVar.getActionLabel()) && getWithDismissAction() == bVar.getWithDismissAction() && getDuration() == bVar.getDuration();
        }

        @Override // p004i1.df
        @NotNull
        public ke getDuration() {
            return this.duration;
        }

        @Override // p004i1.df
        @NotNull
        public String getMessage() {
            return this.message;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f15171o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f15172p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f15173q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f15174r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15176t;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15174r = obj;
            this.f15176t |= androidx.customview.widget.a.INVALID_ID;
            return te.this.d(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(ie ieVar) {
        this.currentSnackbarData.setValue(ieVar);
    }

    public static /* synthetic */ Object f(te teVar, String str, String str2, boolean z5, ke keVar, Continuation continuation, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        boolean z6 = z5;
        if ((i6 & 8) != 0) {
            keVar = str3 == null ? ke.Short : ke.Indefinite;
        }
        return teVar.e(str, str3, z6, keVar, continuation);
    }

    @Nullable
    public final ie b() {
        return (ie) this.currentSnackbarData.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object d(@NotNull df dfVar, @NotNull Continuation<? super cf> continuation) {
        c cVar;
        gn0.a aVar;
        Throwable th;
        gn0.a aVar2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f15176t;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f15176t = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f15174r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f15176t;
        try {
            try {
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    aVar = this.mutex;
                    cVar.f15171o = dfVar;
                    cVar.f15172p = aVar;
                    cVar.f15176t = 1;
                    if (aVar.q((Object) null, cVar) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i7 != 1) {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (gn0.a) cVar.f15172p;
                    try {
                        ResultKt.throwOnFailure(obj);
                        c(null);
                        aVar2.u((Object) null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        c(null);
                        throw th;
                    }
                }
                gn0.a aVar3 = (gn0.a) cVar.f15172p;
                df dfVar2 = (df) cVar.f15171o;
                ResultKt.throwOnFailure(obj);
                aVar = aVar3;
                dfVar = dfVar2;
                cVar.f15171o = dfVar;
                cVar.f15172p = aVar;
                cVar.f15173q = cVar;
                cVar.f15176t = 2;
                p pVar = new p(IntrinsicsKt.intercepted(cVar), 1);
                pVar.C();
                c(new a(dfVar, pVar));
                Object objU = pVar.u();
                if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(cVar);
                }
                if (objU != coroutine_suspended) {
                    gn0.a aVar4 = aVar;
                    obj = objU;
                    aVar2 = aVar4;
                    c(null);
                    aVar2.u((Object) null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                c(null);
                throw th;
            }
        } catch (Throwable th4) {
            dfVar.u((Object) null);
            throw th4;
        }
    }

    @Nullable
    public final Object e(@NotNull String str, @Nullable String str2, boolean z5, @NotNull ke keVar, @NotNull Continuation<? super cf> continuation) {
        return d(new b(str, str2, z5, keVar), continuation);
    }
}
