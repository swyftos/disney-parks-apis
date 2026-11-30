package com.disney.commerce.hkdlcommercelib.features.membership.data;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.ProfileRoleBenefitsResponse;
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
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/data/RemoteProfileRoleBenefitsDataSource;", C4Constants.LogDomain.DEFAULT, "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "getProfileRoleBenefits", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;", "profileA2SAccessToken", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRemoteProfileRoleBenefitsDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteProfileRoleBenefitsDataSource.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/data/RemoteProfileRoleBenefitsDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,57:1\n3#2:58\n*S KotlinDebug\n*F\n+ 1 RemoteProfileRoleBenefitsDataSource.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/data/RemoteProfileRoleBenefitsDataSource\n*L\n47#1:58\n*E\n"})
public final class RemoteProfileRoleBenefitsDataSource {
    public static final String ENDPOINT_PROFILE_ROLE_BENEFITS = "/profile/role-benefits";
    public static final String REQUEST_PARAM_LANGUAGE = "language";
    public static final String REQUEST_PARAM_POI_CODE = "poiCode";
    private final NetworkManager networkManager;
    public static final int $stable = NetworkManager.$stable;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource$getProfileRoleBenefits$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource", f = "RemoteProfileRoleBenefitsDataSource.kt", i = {0, 0}, l = {28}, m = "getProfileRoleBenefits", n = {"profileA2SAccessToken", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteProfileRoleBenefitsDataSource.this.getProfileRoleBenefits(null, null, this);
        }
    }

    @Inject
    public RemoteProfileRoleBenefitsDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getProfileRoleBenefits(String str, String str2, Continuation<? super ProfileRoleBenefitsResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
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
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(REQUEST_PARAM_POI_CODE, str2), TuplesKt.to(REQUEST_PARAM_LANGUAGE, LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.APICall))});
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{ProfileRoleBenefitsResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, ENDPOINT_PROFILE_ROLE_BENEFITS, hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : mapMapOf, (3650 & 64) != 0 ? null : null, AkamaiResponse.class, parameterizedTypeJ, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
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
