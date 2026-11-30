package gq;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aC\u0010\f\u001a\u00020\n\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u00012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r\u001aV\u0010\u0011\u001a\u00020\n\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u00012(\u0010\u000b\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lkotlin/Function0;", "initializer", "Lkotlin/Lazy;", "c", "(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "A", "B", "that", "Lkotlin/Function2;", "", "block", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKotlinExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinExt.kt\ncom/disney/wdpro/dinecheckin/ext/KotlinExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.ext.KotlinExtKt", f = "KotlinExt.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {33}, m = "coAnd", n = {"$this$coAnd", "that", "block", "a", "b", "$i$a$-let-KotlinExtKt$coAnd$2", "$i$a$-let-KotlinExtKt$coAnd$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    static final class a<A, B> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.b(null, null, null, this);
        }
    }

    public static final <A, B> void a(A a2, B b, Function2<? super A, ? super B, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "block");
        if (a2 == null || b == null) {
            return;
        }
        function2.invoke(a2, b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <A, B> Object b(A a2, B b, Function3<? super A, ? super B, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (a2 != null && b != null) {
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(a2);
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(b);
                aVar.L$2 = SpillingKt.nullOutSpilledVariable(function3);
                aVar.L$3 = SpillingKt.nullOutSpilledVariable(a2);
                aVar.L$4 = SpillingKt.nullOutSpilledVariable(b);
                aVar.I$0 = 0;
                aVar.I$1 = 0;
                aVar.label = 1;
                if (function3.invoke(a2, b, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public static final <T> Lazy<T> c(Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "initializer");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, function0);
    }
}
