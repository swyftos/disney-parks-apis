package p000vh0;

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

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \n*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001 B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096@¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00018\u0000H§@¢\u0006\u0004\b\u0010\u0010\tJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00018\u0001H§@¢\u0006\u0004\b\u0014\u0010\tJ\u0018\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H§@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H§@¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0097@¢\u0006\u0004\b\u001a\u0010\tJ\u001c\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001a\u001a\u00060\u001bj\u0002`\u001cH\u0097@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lvh0/b;", "ResultType", "ResponseType", "", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/salesforce/android/smi/common/api/Result;", "i", "", "d", "()Z", "l", "cachedResult", "k", "(Ljava/lang/Object;)Z", "p", "response", "n", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "o", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "g", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "b", "Ljava/util/logging/Logger;", "logger", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class b<ResultType, ResponseType> {
    private static final String d = b.class.getName();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: vh0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource", f = "AbstractNetworkFetchedResource.kt", i = {}, l = {40, 41, 42, 43, 44}, m = "fetchAndSave", n = {}, s = {}, v = 1)
    static final class C0041b extends ContinuationImpl {
        /* synthetic */ Object j;
        final /* synthetic */ b<ResultType, ResponseType> k;
        int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0041b(b<ResultType, ResponseType> bVar, Continuation<? super C0041b> continuation) {
            super(continuation);
            this.k = bVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return this.k.c(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource", f = "AbstractNetworkFetchedResource.kt", i = {0, 1}, l = {17, 22}, m = "invoke$suspendImpl", n = {"$this", "e"}, s = {"L$0", "L$0"}, v = 1)
    static final class c<ResultType, ResponseType> extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        final /* synthetic */ b<ResultType, ResponseType> l;
        int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<ResultType, ResponseType> bVar, Continuation<? super c> continuation) {
            super(continuation);
            this.l = bVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return b.j(this.l, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkFetchedResource$invoke$2", f = "AbstractNetworkFetchedResource.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAbstractNetworkFetchedResource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractNetworkFetchedResource.kt\ncom/salesforce/android/smi/core/internal/data/repository/AbstractNetworkFetchedResource$invoke$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends ResultType>>, Object> {
        int j;
        final /* synthetic */ b<ResultType, ResponseType> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b<ResultType, ResponseType> bVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.k = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b<ResultType, ResponseType> bVar = this.k;
                this.j = 1;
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
        /* synthetic */ Object j;
        final /* synthetic */ b<ResultType, ResponseType> k;
        int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b<ResultType, ResponseType> bVar, Continuation<? super e> continuation) {
            super(continuation);
            this.k = bVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return this.k.m(this);
        }
    }

    public b(l0 l0Var) {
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
        C0041b c0041b;
        Object objE;
        if (continuation instanceof C0041b) {
            c0041b = (C0041b) continuation;
            int i = c0041b.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0041b.l = i - Integer.MIN_VALUE;
            } else {
                c0041b = new C0041b(this, continuation);
            }
        } else {
            c0041b = new C0041b(this, continuation);
        }
        Object objP = c0041b.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0041b.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objP);
            c0041b.l = 1;
            objP = p(c0041b);
            if (objP != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objP);
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objP);
                c0041b.l = 3;
                if (o(objP, c0041b) != coroutine_suspended) {
                    c0041b.l = 4;
                    objP = l(c0041b);
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                ResultKt.throwOnFailure(objP);
                c0041b.l = 4;
                objP = l(c0041b);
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
        c0041b.l = 5;
        objE = e(c0041b);
        if (objE != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objE;
        if (objP != null) {
            c0041b.l = 2;
            objP = n(objP, c0041b);
            if (objP != coroutine_suspended) {
                c0041b.l = 3;
                if (o(objP, c0041b) != coroutine_suspended) {
                    c0041b.l = 4;
                    objP = l(c0041b);
                }
            }
        } else {
            c0041b.l = 5;
            objE = e(c0041b);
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
            int i = cVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.m = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(bVar, continuation);
            }
        } else {
            cVar = new c(bVar, continuation);
        }
        Object objG = cVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.m;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0Var = ((b) bVar).ioDispatcher;
                d dVar = new d(bVar, null);
                cVar.j = bVar;
                cVar.m = 1;
                objG = i.g(l0Var, dVar, cVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) cVar.j;
                    ResultKt.throwOnFailure(objG);
                    return new Result.Error(exc);
                }
                bVar = (b) cVar.j;
                ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (Exception e2) {
            b<ResultType, ResponseType> bVar2 = bVar;
            exc = e2;
            cVar.j = exc;
            cVar.m = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object m(Continuation<? super ResultType> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.l = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object objL = eVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objL);
            if (d()) {
                eVar.l = 1;
                Object objC = c(eVar);
                if (objC != coroutine_suspended) {
                    return objC;
                }
            } else {
                eVar.l = 2;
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
        eVar.l = 3;
        Object objC2 = c(eVar);
        return objC2 == coroutine_suspended ? coroutine_suspended : objC2;
    }

    public boolean d() {
        return false;
    }

    public Object e(Continuation<? super ResultType> continuation) {
        return f(this, continuation);
    }

    public Object g(Exception exc, Continuation<? super Unit> continuation) {
        return h(this, exc, continuation);
    }

    public Object i(Continuation<? super Result<? extends ResultType>> continuation) {
        return j(this, continuation);
    }

    public boolean k(ResultType cachedResult) {
        return cachedResult == null;
    }

    public abstract Object l(Continuation<? super ResultType> continuation);

    public abstract Object n(ResponseType responsetype, Continuation<? super ResultType> continuation);

    public abstract Object o(ResultType resulttype, Continuation<? super ResultType> continuation);

    public abstract Object p(Continuation<? super ResponseType> continuation);
}
