package cl;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.EndpointConstant;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import com.disney.hkdlfulfillment.data.model.MyExperienceResponse;
import com.squareup.moshi.adapters.Rfc3339DateJsonAdapter;
import com.squareup.moshi.q;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcl/a;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: cl.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.LocalMyExperienceDataSource$getLocalMyExperience$2", f = "LocalMyExperienceDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0002a extends SuspendLambda implements Function2<p0, Continuation<? super MyExperienceResponse>, Object> {
        int j;

        C0002a(Continuation<? super C0002a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0002a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String file = LocalFileUtils.INSTANCE.readFile(a.this.context, EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC);
            if (file == null || StringsKt.isBlank(file)) {
                throw new IllegalArgumentException("Empty JSON");
            }
            MyExperienceResponse myExperienceResponse = (MyExperienceResponse) new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).c(Date.class, new Rfc3339DateJsonAdapter()).e().c(MyExperienceResponse.class).fromJson(file);
            myExperienceResponse.getClass();
            return myExperienceResponse;
        }

        public final Object invoke(p0 p0Var, Continuation<? super MyExperienceResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Object b(Continuation<? super MyExperienceResponse> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new C0002a(null), continuation);
    }
}
