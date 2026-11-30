package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlprofile.login.apimodels.LoginAssertionRequest;
import com.disney.hkdlprofile.login.apimodels.LoginRequest;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource;", "", "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "login", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileLoginResponse;", "request", "Lcom/disney/hkdlprofile/login/apimodels/LoginRequest;", "(Lcom/disney/hkdlprofile/login/apimodels/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginAssertion", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileLoginAssertionResponse;", "Lcom/disney/hkdlprofile/login/apimodels/LoginAssertionRequest;", "(Lcom/disney/hkdlprofile/login/apimodels/LoginAssertionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteLoginDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteLoginDataSource.kt\ncom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,75:1\n3#2:76\n3#2:77\n*S KotlinDebug\n*F\n+ 1 RemoteLoginDataSource.kt\ncom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource\n*L\n38#1:76\n66#1:77\n*E\n"})
public final class RemoteLoginDataSource {
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource$login$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource", f = "RemoteLoginDataSource.kt", i = {0}, l = {23}, m = "login", n = {"request"}, s = {"L$0"}, v = 1)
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
            return RemoteLoginDataSource.this.login(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource$loginAssertion$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource", f = "RemoteLoginDataSource.kt", i = {0}, l = {51}, m = "loginAssertion", n = {"request"}, s = {"L$0"}, v = 1)
    static final class C01601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01601(Continuation<? super C01601> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteLoginDataSource.this.loginAssertion(null, this);
        }
    }

    @Inject
    public RemoteLoginDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object login(LoginRequest loginRequest, Continuation<? super ProfileLoginResponse> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError {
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
        Object objRequest$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest$default);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.PROFILE_IDP;
            HTTPMethod hTTPMethod = HTTPMethod.POST;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{ProfileLoginResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loginRequest);
            anonymousClass1.label = 1;
            objRequest$default = NetworkManager.request$default(networkManager, networkDomain, (String) null, "/login/", hTTPMethod, (String) null, (Map) null, loginRequest, AkamaiResponse.class, parameterizedTypeJ, false, (Map) null, (DecoderType) null, (Function1) null, anonymousClass1, 7730, (Object) null);
            if (objRequest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest$default);
        }
        HttpResult.Success success = (HttpResult) objRequest$default;
        if (!(success instanceof HttpResult.Success)) {
            if (!(success instanceof HttpResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CustomError exception = ((HttpResult.Failure) success).getException();
            if (exception != null) {
                throw exception;
            }
            throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        AkamaiResponse akamaiResponse = (AkamaiResponse) success.getData();
        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
        if (akamaiResponse == null) {
            throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        Object data = akamaiResponse.getData();
        ProfileLoginResponse profileLoginResponse = data instanceof ProfileLoginResponse ? (ProfileLoginResponse) data : null;
        if (profileLoginResponse != null) {
            return profileLoginResponse;
        }
        throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object loginAssertion(LoginAssertionRequest loginAssertionRequest, Continuation<? super ProfileLoginAssertionResponse> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError {
        C01601 c01601;
        if (continuation instanceof C01601) {
            c01601 = (C01601) continuation;
            int i = c01601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01601.label = i - Integer.MIN_VALUE;
            } else {
                c01601 = new C01601(continuation);
            }
        } else {
            c01601 = new C01601(continuation);
        }
        Object objRequest$default = c01601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest$default);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.PROFILE_IDP;
            HTTPMethod hTTPMethod = HTTPMethod.POST;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{ProfileLoginAssertionResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            c01601.L$0 = SpillingKt.nullOutSpilledVariable(loginAssertionRequest);
            c01601.label = 1;
            objRequest$default = NetworkManager.request$default(networkManager, networkDomain, (String) null, "/login/assertion/", hTTPMethod, (String) null, (Map) null, loginAssertionRequest, AkamaiResponse.class, parameterizedTypeJ, false, (Map) null, (DecoderType) null, (Function1) null, c01601, 7730, (Object) null);
            if (objRequest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest$default);
        }
        HttpResult.Success success = (HttpResult) objRequest$default;
        if (!(success instanceof HttpResult.Success)) {
            if (!(success instanceof HttpResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CustomError exception = ((HttpResult.Failure) success).getException();
            if (exception != null) {
                throw exception;
            }
            throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        AkamaiResponse akamaiResponse = (AkamaiResponse) success.getData();
        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
        if (akamaiResponse == null) {
            throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        Object data = akamaiResponse.getData();
        ProfileLoginAssertionResponse profileLoginAssertionResponse = data instanceof ProfileLoginAssertionResponse ? (ProfileLoginAssertionResponse) data : null;
        if (profileLoginAssertionResponse != null) {
            return profileLoginAssertionResponse;
        }
        throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }
}
