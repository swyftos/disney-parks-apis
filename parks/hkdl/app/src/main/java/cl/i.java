package cl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlfulfillment.data.model.OrderDetailResponse;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcl/i;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", C4Constants.LogDomain.DEFAULT, WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, WebPaymentActivity.INTENT_KEY_ORDER_ID, "Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteOrderDetailDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteOrderDetailDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteOrderDetailDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,53:1\n3#2:54\n*S KotlinDebug\n*F\n+ 1 RemoteOrderDetailDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteOrderDetailDataSource\n*L\n40#1:54\n*E\n"})
public final class i {
    public static final int b = NetworkManager.$stable;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteOrderDetailDataSource", f = "RemoteOrderDetailDataSource.kt", i = {0, 0}, l = {22}, m = "getOrderDetail", n = {WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, WebPaymentActivity.INTENT_KEY_ORDER_ID}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return i.this.b(null, null, this);
        }
    }

    @Inject
    public i(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$request");
        kl.c.a(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(String str, String str2, Continuation<? super OrderDetailResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.n = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objRequest = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{OrderDetailResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            Function1 function1 = new Function1() { // from class: cl.h
                public final Object invoke(Object obj) {
                    return i.c((q.b) obj);
                }
            };
            aVar.j = SpillingKt.nullOutSpilledVariable(str);
            aVar.k = SpillingKt.nullOutSpilledVariable(str2);
            aVar.n = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, "/v2/orders/" + str2 + "/", hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0 ? true : true, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : function1, aVar);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest);
        }
        HttpResult httpResult = (HttpResult) objRequest;
        if (!(httpResult instanceof HttpResult.Success)) {
            if (!(httpResult instanceof HttpResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CustomError exception = ((HttpResult.Failure) httpResult).getException();
            if (exception != null) {
                throw exception;
            }
            throw new GenericError(null, null, null, null, 15, null);
        }
        AkamaiResponse akamaiResponse = (AkamaiResponse) ((HttpResult.Success) httpResult).getData();
        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
        if (akamaiResponse == null) {
            throw new GenericError(null, null, null, null, 15, null);
        }
        if ((akamaiResponse != null ? akamaiResponse : null) != null) {
            return (OrderDetailResponse) akamaiResponse.getData();
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
