package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductPriceResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.squareup.moshi.q;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductPriceDataSource;", C4Constants.LogDomain.DEFAULT, "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "getProductPrice", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductPriceResponse;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteProductPriceDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteProductPriceDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductPriceDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,44:1\n3#2:45\n*S KotlinDebug\n*F\n+ 1 RemoteProductPriceDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductPriceDataSource\n*L\n32#1:45\n*E\n"})
public final class RemoteProductPriceDataSource {
    public static final int $stable = NetworkManager.$stable;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductPriceDataSource$getProductPrice$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductPriceDataSource", f = "RemoteProductPriceDataSource.kt", i = {0}, l = {21}, m = "getProductPrice", n = {"url"}, s = {"L$0"}, v = 1)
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
            return RemoteProductPriceDataSource.this.getProductPrice(null, this);
        }
    }

    @Inject
    public RemoteProductPriceDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getProductPrice(String str, Continuation<? super ProductPriceResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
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
            NetworkDomain networkDomain = NetworkDomain.NONE;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, str, hTTPMethod, (3650 & 16) != 0 ? null : null, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, ProductPriceResponse.class, ProductPriceResponse.class, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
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
        if (httpResult instanceof HttpResult.Success) {
            ProductPriceResponse productPriceResponse = (ProductPriceResponse) ((HttpResult.Success) httpResult).getData();
            Intrinsics.checkNotNull(productPriceResponse, "null cannot be cast to non-null type kotlin.Any");
            if (productPriceResponse != null) {
                return productPriceResponse;
            }
            throw new GenericError(null, null, null, null, 15, null);
        }
        if (!(httpResult instanceof HttpResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        CustomError exception = ((HttpResult.Failure) httpResult).getException();
        if (exception != null) {
            throw exception;
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
