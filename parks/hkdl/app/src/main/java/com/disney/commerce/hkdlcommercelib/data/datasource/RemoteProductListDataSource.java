package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.responses.ProductResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiListResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.adapters.Rfc3339DateJsonAdapter;
import com.squareup.moshi.kotlin.reflect.a;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Date;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductListDataSource;", C4Constants.LogDomain.DEFAULT, "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "getProductList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductListByPoiCode", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteProductListDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteProductListDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductListDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,80:1\n3#2:81\n*S KotlinDebug\n*F\n+ 1 RemoteProductListDataSource.kt\ncom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductListDataSource\n*L\n38#1:81\n*E\n"})
public final class RemoteProductListDataSource {
    public static final int $stable = NetworkManager.$stable;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductListDataSource$getProductList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductListDataSource", f = "RemoteProductListDataSource.kt", i = {}, l = {24}, m = "getProductList", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteProductListDataSource.this.getProductList(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductListDataSource$getProductListByPoiCode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductListDataSource", f = "RemoteProductListDataSource.kt", i = {0}, l = {54}, m = "getProductListByPoiCode", n = {RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE}, s = {"L$0"}, v = 1)
    static final class C01721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01721(Continuation<? super C01721> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteProductListDataSource.this.getProductListByPoiCode(null, this);
        }
    }

    @Inject
    public RemoteProductListDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getProductList(Continuation<? super List<ProductResponse>> continuation) throws NoWhenBranchMatchedException, CustomError {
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
            String str = "/v3/products/?productChannel=MOBILE_APP&language=" + LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.APICall);
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiListResponse.class, new Type[]{ProductResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, str, hTTPMethod, (3650 & 16) != 0 ? null : null, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, AkamaiListResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getProductListByPoiCode(String str, Continuation<? super List<ProductResponse>> continuation) throws NoWhenBranchMatchedException, CustomError {
        C01721 c01721;
        Object objRequest;
        if (continuation instanceof C01721) {
            c01721 = (C01721) continuation;
            int i = c01721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01721.label = i - Integer.MIN_VALUE;
            } else {
                c01721 = new C01721(continuation);
            }
        } else {
            c01721 = new C01721(continuation);
        }
        Object obj = c01721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01721.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Poi code not found in getProductListByPoiCode");
            }
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            String str2 = "/v3/products/?productChannel=MOBILE_APP&poiCode=" + str + "&language=" + LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.APICall);
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{String.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            c01721.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01721.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, str2, hTTPMethod, (3650 & 16) != 0 ? null : null, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : null, c01721);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objRequest = obj;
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
        JsonAdapter jsonAdapterD = new q.b().a(new a()).c(Date.class, new Rfc3339DateJsonAdapter()).e().d(s.j(List.class, new Type[]{ProductResponse.class}));
        Object data = ((AkamaiResponse) ((HttpResult.Success) httpResult).getData()).getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
        List list = (List) jsonAdapterD.fromJson((String) data);
        if (list != null) {
            return list;
        }
        throw new GenericError(null, null, "cannot cast product list json string", null, 11, null);
    }
}
