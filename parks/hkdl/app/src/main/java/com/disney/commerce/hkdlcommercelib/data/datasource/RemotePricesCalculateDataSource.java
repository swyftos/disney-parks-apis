package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.PricesCalculateProduct;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.PricesCalculateProductRequest;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.VoucherRequest;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemotePricesCalculateDataSource;", C4Constants.LogDomain.DEFAULT, "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "pricesCalculate", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, C4Constants.LogDomain.DEFAULT, "productList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/PricesCalculateProduct;", "vouchers", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/VoucherRequest;", "card", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemotePricesCalculateDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemotePricesCalculateDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemotePricesCalculateDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,64:1\n3#2:65\n*S KotlinDebug\n*F\n+ 1 RemotePricesCalculateDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemotePricesCalculateDataSource\n*L\n51#1:65\n*E\n"})
public final class RemotePricesCalculateDataSource {
    public static final int $stable = NetworkManager.$stable;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.datasource.RemotePricesCalculateDataSource$pricesCalculate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.datasource.RemotePricesCalculateDataSource", f = "RemotePricesCalculateDataSource.kt", i = {0, 0, 0, 0}, l = {29}, m = "pricesCalculate", n = {WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, "productList", "vouchers", "card"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePricesCalculateDataSource.this.pricesCalculate(null, null, null, null, this);
        }
    }

    @Inject
    public RemotePricesCalculateDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object pricesCalculate(String str, List<PricesCalculateProduct> list, List<VoucherRequest> list2, CardResponse cardResponse, Continuation<? super PricesCalculateData> continuation) throws NoWhenBranchMatchedException, CustomError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.POST;
            PricesCalculateProductRequest pricesCalculateProductRequest = new PricesCalculateProductRequest(LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.APICall), "MOBILE_APP", list, list2, cardResponse);
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{PricesCalculateData.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(list);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list2);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(cardResponse);
            anonymousClass1.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, "/prices/calculate/", hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : pricesCalculateProductRequest, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : null, anonymousClass1);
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
            return akamaiResponse.getData();
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
