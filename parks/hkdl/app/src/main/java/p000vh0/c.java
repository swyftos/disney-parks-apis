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
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \u001e*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096@¢\u0006\u0004\b\u000b\u0010\tJ\u0010\u0010\f\u001a\u00028\u0001H§@¢\u0006\u0004\b\f\u0010\tJ\u0018\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0000H§@¢\u0006\u0004\b\u0011\u0010\u000fJ\u001c\u0010\u0016\u001a\u00020\u00152\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001d\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006\u001f"}, d2 = {"Lvh0/c;", "ResultType", "ResponseType", "", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/common/api/Result;", "d", "i", "response", "f", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "g", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "b", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "c", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class c<ResultType, ResponseType> {
    private static final String d = c.class.getName();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Logger logger;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkSentResource", f = "AbstractNetworkSentResource.kt", i = {0, 1}, l = {17, 21}, m = "invoke$suspendImpl", n = {"$this", "e"}, s = {"L$0", "L$0"}, v = 1)
    static final class b<ResultType, ResponseType> extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        final /* synthetic */ c<ResultType, ResponseType> l;
        int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c<ResultType, ResponseType> cVar, Continuation<? super b> continuation) {
            super(continuation);
            this.l = cVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return c.e(this.l, this);
        }
    }

    /* JADX INFO: renamed from: vh0.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"ResultType", "Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result$Success;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result$Success;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkSentResource$invoke$2", f = "AbstractNetworkSentResource.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0042c extends SuspendLambda implements Function2<p0, Continuation<? super Result.Success<? extends ResultType>>, Object> {
        int j;
        final /* synthetic */ c<ResultType, ResponseType> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0042c(c<ResultType, ResponseType> cVar, Continuation<? super C0042c> continuation) {
            super(2, continuation);
            this.k = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0042c(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c<ResultType, ResponseType> cVar = this.k;
                this.j = 1;
                obj = cVar.h(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new Result.Success(obj);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result.Success<? extends ResultType>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.repository.AbstractNetworkSentResource", f = "AbstractNetworkSentResource.kt", i = {}, l = {27, 28, 29}, m = "sendAndSave", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object j;
        final /* synthetic */ c<ResultType, ResponseType> k;
        int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(c<ResultType, ResponseType> cVar, Continuation<? super d> continuation) {
            super(continuation);
            this.k = cVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return this.k.h(this);
        }
    }

    public c(l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(d);
    }

    static /* synthetic */ <ResultType, ResponseType> Object c(c<ResultType, ResponseType> cVar, Exception exc, Continuation<? super Unit> continuation) {
        ((c) cVar).logger.log(Level.WARNING, "defaultExceptionHandler " + exc.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (r8.b(r7, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ <ResultType, ResponseType> Object e(c<ResultType, ResponseType> cVar, Continuation<? super Result<? extends ResultType>> continuation) {
        b bVar;
        Exception exc;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.m = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar, continuation);
            }
        } else {
            bVar = new b(cVar, continuation);
        }
        Object objG = bVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.m;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0Var = ((c) cVar).ioDispatcher;
                C0042c c0042c = new C0042c(cVar, null);
                bVar.j = cVar;
                bVar.m = 1;
                objG = i.g(l0Var, c0042c, bVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) bVar.j;
                    ResultKt.throwOnFailure(objG);
                    return new Result.Error(exc);
                }
                cVar = (c) bVar.j;
                ResultKt.throwOnFailure(objG);
            }
            return (Result) objG;
        } catch (Exception e) {
            c<ResultType, ResponseType> cVar2 = cVar;
            exc = e;
            bVar.j = exc;
            bVar.m = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object h(Continuation<? super ResultType> continuation) {
        d dVar;
        Object objG;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.l = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object objI = dVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            dVar.l = 1;
            objI = i(dVar);
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objI);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objI);
                return objI;
            }
            ResultKt.throwOnFailure(objI);
        }
        dVar.l = 3;
        objG = g(objI, dVar);
        if (objG != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objG;
        dVar.l = 2;
        objI = f(objI, dVar);
        if (objI != coroutine_suspended) {
            dVar.l = 3;
            objG = g(objI, dVar);
            if (objG != coroutine_suspended) {
                return objG;
            }
        }
        return coroutine_suspended;
    }

    public Object b(Exception exc, Continuation<? super Unit> continuation) {
        return c(this, exc, continuation);
    }

    public Object d(Continuation<? super Result<? extends ResultType>> continuation) {
        return e(this, continuation);
    }

    public abstract Object f(ResponseType responsetype, Continuation<? super ResultType> continuation);

    public abstract Object g(ResultType resulttype, Continuation<? super ResultType> continuation);

    public abstract Object i(Continuation<? super ResponseType> continuation);
}
