package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreationData;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.requests.OrderCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.responses.BasketCreateResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteCheckOutDataSource;", C4Constants.LogDomain.DEFAULT, "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "createBasket", "Lcom/disney/commerce/hkdlcommercelib/models/responses/BasketCreateResponse;", "request", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;", "(Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/requests/OrderCreateRequest;", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/requests/OrderCreateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteCheckOutDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteCheckOutDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemoteCheckOutDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,83:1\n3#2:84\n3#2:85\n*S KotlinDebug\n*F\n+ 1 RemoteCheckOutDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemoteCheckOutDataSource\n*L\n38#1:84\n71#1:85\n*E\n"})
public final class RemoteCheckOutDataSource {
    public static final int $stable = NetworkManager.$stable;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.datasource.RemoteCheckOutDataSource$createBasket$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.datasource.RemoteCheckOutDataSource", f = "RemoteCheckOutDataSource.kt", i = {0}, l = {23}, m = "createBasket", n = {"request"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteCheckOutDataSource.this.createBasket(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.datasource.RemoteCheckOutDataSource$createOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.datasource.RemoteCheckOutDataSource", f = "RemoteCheckOutDataSource.kt", i = {0, 0}, l = {55}, m = "createOrder", n = {WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN, "request"}, s = {"L$0", "L$1"}, v = 1)
    static final class C01711 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01711(Continuation<? super C01711> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteCheckOutDataSource.this.createOrder(null, null, this);
        }
    }

    @Inject
    public RemoteCheckOutDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object createBasket(BasketCreateRequest basketCreateRequest, Continuation<? super BasketCreateResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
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
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{BasketCreateResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(basketCreateRequest);
            anonymousClass1.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, "/basket/", hTTPMethod, (3650 & 16) != 0 ? null : null, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : basketCreateRequest, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object createOrder(String str, OrderCreateRequest orderCreateRequest, Continuation<? super OrderCreationData> continuation) throws NoWhenBranchMatchedException, CustomError {
        C01711 c01711;
        if (continuation instanceof C01711) {
            c01711 = (C01711) continuation;
            int i = c01711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01711.label = i - Integer.MIN_VALUE;
            } else {
                c01711 = new C01711(continuation);
            }
        } else {
            c01711 = new C01711(continuation);
        }
        Object objRequest = c01711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01711.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.POST;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{OrderCreationData.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            c01711.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01711.L$1 = SpillingKt.nullOutSpilledVariable(orderCreateRequest);
            c01711.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, "/orders/", hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : orderCreateRequest, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : null, c01711);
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
