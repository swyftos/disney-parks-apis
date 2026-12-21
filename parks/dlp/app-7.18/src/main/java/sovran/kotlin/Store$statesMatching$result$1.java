package sovran.kotlin;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
final class Store$statesMatching$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KClass $clazz;
    int label;
    final /* synthetic */ Store this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Store$statesMatching$result$1(Store store, KClass kClass, Continuation continuation) {
        super(2, continuation);
        this.this$0 = store;
        this.$clazz = kClass;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "completion");
        return new Store$statesMatching$result$1(this.this$0, this.$clazz, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create(obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<Store.Container> states$lib = this.this$0.getStates$lib();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : states$lib) {
                if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(((Store.Container) obj2).getState().getClass()), this.$clazz)) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
