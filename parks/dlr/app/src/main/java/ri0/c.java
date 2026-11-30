package ri0;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.remote.internal.dto.request.RegisterDeviceRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import qi0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lri0/c;", "Lni0/b;", "Lqi0/e;", "restService", "<init>", "(Lqi0/e;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "b", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/Request;", "request", "", "c", "(Lokhttp3/Request;)Z", "Lqi0/e;", "a", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends ni0.b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final e restService;

    /* JADX INFO: renamed from: ri0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lri0/c$a;", "", "<init>", "()V", "Lqi0/e;", "restService", "Lri0/c;", "a", "(Lqi0/e;)Lri0/c;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(@NotNull e restService) {
            Intrinsics.checkNotNullParameter(restService, "restService");
            return new c(restService, null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.interceptors.DeviceRegistrationInterceptor$interceptAllowedEndpoints$1$1", f = "DeviceRegistrationInterceptor.kt", i = {}, l = {OTResponseCode.FETCH_API_FAILED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends RegisterDeviceRequest>>, Object> {
        int o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            e eVar = c.this.restService;
            this.o = 1;
            Object objK = eVar.K(this);
            return objK == coroutine_suspended ? coroutine_suspended : objK;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends RegisterDeviceRequest>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ c(e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar);
    }

    @Override // ni0.b
    @NotNull
    public Response b(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        synchronized (this) {
        }
        return chain.proceed(chain.request());
    }

    @Override // ni0.b
    public boolean c(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String str = (String) CollectionsKt.last(request.url().pathSegments());
        int iHashCode = str.hashCode();
        if (iHashCode == -1335157162) {
            return !str.equals("device");
        }
        if (iHashCode != -563683565) {
            return (iHashCode == -360752849 && str.equals("registerDeviceCapabilities")) ? false : true;
        }
        return !str.equals("revokeToken");
    }

    private c(e eVar) {
        this.restService = eVar;
    }
}
