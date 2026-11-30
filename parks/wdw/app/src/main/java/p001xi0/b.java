package p001xi0;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.common.api.Result;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \n*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001 B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096@¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00018\u0000H§@¢\u0006\u0004\b\u0010\u0010\tJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00018\u0001H§@¢\u0006\u0004\b\u0014\u0010\tJ\u0018\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H§@¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0097@¢\u0006\u0004\b\u001a\u0010\tJ\u001c\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001a\u001a\u00060\u001bj\u0002`\u001cH\u0097@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lxi0/b;", "ResultType", "ResponseType", "", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/salesforce/android/smi/common/api/Result;", "i", "", "d", "()Z", "l", "cachedResult", "k", "(Ljava/lang/Object;)Z", "p", "response", "n", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "o", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "g", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "b", "Ljava/util/logging/Logger;", "logger", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class b<ResultType, ResponseType> {
    private static final String d = b.class.getName();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: xi0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource", f = "AbstractNetworkFetchedResource.kt", i = {}, l = {40, 41, 42, 43, 44}, m = "fetchAndSave", n = {}, s = {}, v = 1)
    static final class C0060b extends ContinuationImpl {
        /* synthetic */ Object o;
        final /* synthetic */ b<ResultType, ResponseType> p;
        int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0060b(b<ResultType, ResponseType> bVar, Continuation<? super C0060b> continuation) {
            super(continuation);
            this.p = bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return this.p.c(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource", f = "AbstractNetworkFetchedResource.kt", i = {0, 1}, l = {OTResponseCode.FETCH_API_FAILED, 22}, m = "invoke$suspendImpl", n = {"$this", "e"}, s = {"L$0", "L$0"}, v = 1)
    static final class c<ResultType, ResponseType> extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        final /* synthetic */ b<ResultType, ResponseType> q;
        int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<ResultType, ResponseType> bVar, Continuation<? super c> continuation) {
            super(continuation);
            this.q = bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return b.j(this.q, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource$invoke$2", f = "AbstractNetworkFetchedResource.kt", i = {}, l = {OTResponseCode.UCP_NETWORK_CALL_FAILURE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAbstractNetworkFetchedResource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractNetworkFetchedResource.kt\ncom/salesforce/android/smi/core/internal/data/repository/AbstractNetworkFetchedResource$invoke$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends ResultType>>, Object> {
        int o;
        final /* synthetic */ b<ResultType, ResponseType> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b<ResultType, ResponseType> bVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b<ResultType, ResponseType> bVar = this.p;
                this.o = 1;
                obj = bVar.m(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj != null ? new Result.Success(obj) : Result.Empty.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends ResultType>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource", f = "AbstractNetworkFetchedResource.kt", i = {}, l = {28, 30, 32}, m = "loadOrFetch", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {
        /* synthetic */ Object o;
        final /* synthetic */ b<ResultType, ResponseType> p;
        int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b<ResultType, ResponseType> bVar, Continuation<? super e> continuation) {
            super(continuation);
            this.p = bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return this.p.m(this);
        }
    }

    public b(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        if (r9 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Continuation<? super ResultType> continuation) {
        C0060b c0060b;
        Object objE;
        if (continuation instanceof C0060b) {
            c0060b = (C0060b) continuation;
            int i = c0060b.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0060b.q = i - Integer.MIN_VALUE;
            } else {
                c0060b = new C0060b(this, continuation);
            }
        } else {
            c0060b = new C0060b(this, continuation);
        }
        Object objP = c0060b.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0060b.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objP);
            c0060b.q = 1;
            objP = p(c0060b);
            if (objP != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objP);
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objP);
                c0060b.q = 3;
                if (o(objP, c0060b) != coroutine_suspended) {
                    c0060b.q = 4;
                    objP = l(c0060b);
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                ResultKt.throwOnFailure(objP);
                c0060b.q = 4;
                objP = l(c0060b);
            } else {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objP);
                    return objP;
                }
                ResultKt.throwOnFailure(objP);
            }
        }
        if (objP != null) {
            return objP;
        }
        c0060b.q = 5;
        objE = e(c0060b);
        if (objE != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objE;
        if (objP != null) {
            c0060b.q = 2;
            objP = n(objP, c0060b);
            if (objP != coroutine_suspended) {
                c0060b.q = 3;
                if (o(objP, c0060b) != coroutine_suspended) {
                    c0060b.q = 4;
                    objP = l(c0060b);
                }
            }
        } else {
            c0060b.q = 5;
            objE = e(c0060b);
            if (objE != coroutine_suspended) {
                return objE;
            }
        }
        return coroutine_suspended;
    }

    static /* synthetic */ <ResultType, ResponseType> Object f(b<ResultType, ResponseType> bVar, Continuation<? super ResultType> continuation) {
        return null;
    }

    static /* synthetic */ <ResultType, ResponseType> Object h(b<ResultType, ResponseType> bVar, Exception exc, Continuation<? super Unit> continuation) {
        ((b) bVar).logger.log(Level.WARNING, "defaultExceptionHandler " + exc.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (r8.g(r7, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ <ResultType, ResponseType> Object j(b<ResultType, ResponseType> bVar, Continuation<? super Result<? extends ResultType>> continuation) {
        c cVar;
        Exception exc;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.r = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(bVar, continuation);
            }
        } else {
            cVar = new c(bVar, continuation);
        }
        Object objG = cVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.r;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0Var = ((b) bVar).ioDispatcher;
                d dVar = new d(bVar, null);
                cVar.o = bVar;
                cVar.r = 1;
                objG = i.g(l0Var, dVar, cVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) cVar.o;
                    ResultKt.throwOnFailure(objG);
                    return new Result.Error(exc);
                }
                bVar = (b) cVar.o;
                ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (Exception e2) {
            b<ResultType, ResponseType> bVar2 = bVar;
            exc = e2;
            cVar.o = exc;
            cVar.r = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object m(Continuation<? super ResultType> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.q = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object objL = eVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objL);
            if (d()) {
                eVar.q = 1;
                Object objC = c(eVar);
                if (objC != coroutine_suspended) {
                    return objC;
                }
            } else {
                eVar.q = 2;
                objL = l(eVar);
                if (objL != coroutine_suspended) {
                }
            }
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objL);
            return objL;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objL);
            return objL;
        }
        ResultKt.throwOnFailure(objL);
        if (!k(objL)) {
            return objL;
        }
        eVar.q = 3;
        Object objC2 = c(eVar);
        return objC2 == coroutine_suspended ? coroutine_suspended : objC2;
    }

    public boolean d() {
        return false;
    }

    @Nullable
    public Object e(@NotNull Continuation<? super ResultType> continuation) {
        return f(this, continuation);
    }

    @Nullable
    public Object g(@NotNull Exception exc, @NotNull Continuation<? super Unit> continuation) {
        return h(this, exc, continuation);
    }

    @Nullable
    public Object i(@NotNull Continuation<? super Result<? extends ResultType>> continuation) {
        return j(this, continuation);
    }

    public boolean k(@Nullable ResultType cachedResult) {
        return cachedResult == null;
    }

    @Nullable
    public abstract Object l(@NotNull Continuation<? super ResultType> continuation);

    @Nullable
    public abstract Object n(ResponseType responsetype, @NotNull Continuation<? super ResultType> continuation);

    @Nullable
    public abstract Object o(ResultType resulttype, @NotNull Continuation<? super ResultType> continuation);

    @Nullable
    public abstract Object p(@NotNull Continuation<? super ResponseType> continuation);
}
