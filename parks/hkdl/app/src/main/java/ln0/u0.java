package ln0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BD\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R;\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lln0/u0;", "T", "Lln0/j;", "collector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "<init>", "(Lln0/j;Lkotlin/jvm/functions/Function2;)V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lln0/j;", "b", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,429:1\n375#2:430\n*S KotlinDebug\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n*L\n420#1:430\n*E\n"})
public final class u0<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final j<T> collector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2<j<? super T>, Continuation<? super Unit>, Object> action;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", i = {0, 0}, l = {422, 426}, m = "onSubscription", n = {"this", "safeCollector"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        final /* synthetic */ u0<T> m;
        int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u0<T> u0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.m = u0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= IntCompanionObject.MIN_VALUE;
            return this.m.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u0(j<? super T> jVar, Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.collector = jVar;
        this.action = function2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (((ln0.u0) r7).a(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Throwable th;
        p000mn0.w wVar;
        u0<T> u0Var;
        j<T> jVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.n;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.n = i - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 != 0) {
            if (i2 == 1) {
                wVar = (p000mn0.w) aVar.k;
                u0Var = (u0) aVar.j;
                try {
                    ResultKt.throwOnFailure(obj);
                    wVar.releaseIntercepted();
                    jVar = u0Var.collector;
                    if (jVar instanceof u0) {
                        return Unit.INSTANCE;
                    }
                    aVar.j = null;
                    aVar.k = null;
                    aVar.n = 2;
                } catch (Throwable th2) {
                    th = th2;
                    wVar.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        p000mn0.w wVar2 = new p000mn0.w(this.collector, aVar.getContext());
        try {
            Function2<j<? super T>, Continuation<? super Unit>, Object> function2 = this.action;
            aVar.j = this;
            aVar.k = wVar2;
            aVar.n = 1;
            if (function2.invoke(wVar2, aVar) != coroutine_suspended) {
                u0Var = this;
                wVar = wVar2;
                wVar.releaseIntercepted();
                jVar = u0Var.collector;
                if (jVar instanceof u0) {
                    return Unit.INSTANCE;
                }
                aVar.j = null;
                aVar.k = null;
                aVar.n = 2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            wVar = wVar2;
            wVar.releaseIntercepted();
            throw th;
        }
    }

    @Override // ln0.j
    public Object emit(T t, Continuation<? super Unit> continuation) {
        return this.collector.emit(t, continuation);
    }
}
