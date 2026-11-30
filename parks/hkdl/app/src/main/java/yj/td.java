package yj;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$setJsonConsumer$1", f = "AnalyticsPipeline.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
public final class td extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ rc k;
    public final /* synthetic */ p8.a l;

    public static final class a<T> implements ln0.j {
        public final /* synthetic */ p8.a a;

        public a(p8.a aVar) {
            this.a = aVar;
        }

        public final Object emit(Object obj, Continuation continuation) {
            this.a.invoke((JSONObject) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(rc rcVar, p8.a aVar, Continuation continuation) {
        super(2, continuation);
        this.k = rcVar;
        this.l = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new td(this.k, this.l, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new td(this.k, this.l, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ln0.c0<JSONObject> c0Var = this.k.f;
            a aVar = new a(this.l);
            this.j = 1;
            if (c0Var.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
