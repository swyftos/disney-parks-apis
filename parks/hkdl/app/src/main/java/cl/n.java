package cl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NotFoundError;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcl/n;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", C4Constants.LogDomain.DEFAULT, "profileA2SAccessToken", "transactionHubId", C4Constants.LogDomain.DEFAULT, "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "b", "Ljava/lang/String;", "recordNotFound", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class n {
    public static final int c = NetworkManager.$stable;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String recordNotFound;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteTransactionDataSource", f = "RemoteTransactionDataSource.kt", i = {0, 0}, l = {25}, m = "checkTransactionExistence", n = {"profileA2SAccessToken", "transactionHubId"}, s = {"L$0", "L$1"}, v = 1)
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
            return n.this.a(null, null, this);
        }
    }

    @Inject
    public n(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
        this.recordNotFound = "RECORD_NOT_FOUND";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(String str, String str2, Continuation<? super Boolean> continuation) throws NoWhenBranchMatchedException, CustomError {
        a aVar;
        boolean z;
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
        Object obj = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{String.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            DecoderType decoderType = DecoderType.PlainText;
            aVar.j = SpillingKt.nullOutSpilledVariable(str);
            aVar.k = SpillingKt.nullOutSpilledVariable(str2);
            aVar.n = 1;
            a aVar2 = aVar;
            z = true;
            Object objRequest = this.networkManager.request((3650 & 1) != 0 ? null : null, (3650 & 2) != 0 ? null : null, "/my-experiences/svc/txnhubId/" + str2 + "/?checkExist=true", hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0 ? true : true, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : decoderType, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : null, aVar2);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRequest;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z = true;
        }
        HttpResult httpResult = (HttpResult) obj;
        if (httpResult instanceof HttpResult.Success) {
            return Boxing.boxBoolean(z);
        }
        if (!(httpResult instanceof HttpResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        HttpResult.Failure failure = (HttpResult.Failure) httpResult;
        CustomError exception = failure.getException();
        if (exception instanceof NotFoundError) {
            AkamaiUDSErrorResponse<?> errorResponse = ((NotFoundError) exception).getErrorResponse();
            if (Intrinsics.areEqual(errorResponse != null ? errorResponse.getErrorDescription() : null, this.recordNotFound)) {
                return Boxing.boxBoolean(false);
            }
        }
        CustomError exception2 = failure.getException();
        if (exception2 != null) {
            throw exception2;
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
