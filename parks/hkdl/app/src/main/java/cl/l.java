package cl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.data.datasource.entity.AkamaiListResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlfulfillment.data.model.OrderListResponse;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJD\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcl/l;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "Ljava/time/LocalDate;", MethodChannelParams.DATE, C4Constants.LogDomain.DEFAULT, "minusDay", C4Constants.LogDomain.DEFAULT, "b", "(Ljava/time/LocalDate;I)Ljava/lang/String;", WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, "productType", "productSubType", "salesChannel", "daysSinceCreation", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/OrderListResponse;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteOrderListDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteOrderListDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteOrderListDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,74:1\n3#2:75\n*S KotlinDebug\n*F\n+ 1 RemoteOrderListDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteOrderListDataSource\n*L\n54#1:75\n*E\n"})
public final class l {
    public static final int b = NetworkManager.$stable;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteOrderListDataSource", f = "RemoteOrderListDataSource.kt", i = {0, 0, 0, 0, 0}, l = {28}, m = "getOrderList", n = {WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, "productType", "productSubType", "salesChannel", "daysSinceCreation"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;
        /* synthetic */ Object o;
        int q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return l.this.c(null, null, null, null, 0, this);
        }
    }

    @Inject
    public l(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.time.ZonedDateTime] */
    private final String b(LocalDate date, int minusDay) {
        String str = date.minusDays(minusDay).atStartOfDay().atZone(ZoneId.of("Asia/Hong_Kong")).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$request");
        kl.c.a(bVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object c(String str, String str2, String str3, String str4, int i, Continuation<? super List<OrderListResponse>> continuation) throws NoWhenBranchMatchedException, CustomError {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.q = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            Pair pair = TuplesKt.to("productType", str2);
            Pair pair2 = TuplesKt.to("productSubType", str3);
            Pair pair3 = TuplesKt.to("salesChannel", str4);
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("createdDatetimeFrom", b(localDateNow, i))});
            ParameterizedType parameterizedTypeJ = s.j(AkamaiListResponse.class, new Type[]{OrderListResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            Function1 function1 = new Function1() { // from class: cl.k
                public final Object invoke(Object obj2) {
                    return l.d((q.b) obj2);
                }
            };
            aVar.j = SpillingKt.nullOutSpilledVariable(str);
            aVar.k = SpillingKt.nullOutSpilledVariable(str2);
            aVar.l = SpillingKt.nullOutSpilledVariable(str3);
            aVar.m = SpillingKt.nullOutSpilledVariable(str4);
            aVar.n = i;
            aVar.q = 1;
            Object objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, "/v2/orders/", hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : mapMapOf, (3650 & 64) != 0 ? null : null, AkamaiListResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : function1, aVar);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRequest;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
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
        AkamaiListResponse akamaiListResponse = (AkamaiListResponse) ((HttpResult.Success) httpResult).getData();
        Intrinsics.checkNotNull(akamaiListResponse, "null cannot be cast to non-null type kotlin.Any");
        if (akamaiListResponse == null) {
            throw new GenericError(null, null, null, null, 15, null);
        }
        if ((akamaiListResponse != null ? akamaiListResponse : null) != null) {
            return akamaiListResponse.getData();
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
