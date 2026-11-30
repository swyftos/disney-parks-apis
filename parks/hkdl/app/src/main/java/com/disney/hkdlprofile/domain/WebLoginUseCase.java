package com.disney.hkdlprofile.domain;

import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.constants.ProfileConstants;
import com.disney.hkdlprofile.data.model.AuthorizeData;
import com.disney.hkdlprofile.data.model.AuthorizeRequest;
import com.disney.hkdlprofile.data.repository.AuthTokenGenerationRepository;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import com.disney.hkdlprofile.login.viewmodels.entity.TokenMigrationError;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J&\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010!\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/hkdlprofile/domain/WebLoginUseCase;", "", "commonResourceManager", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "profileUseCase", "Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "authTokenGenerationRepository", "Lcom/disney/hkdlprofile/data/repository/AuthTokenGenerationRepository;", "<init>", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Lcom/disney/hkdlprofile/domain/ProfileUseCase;Lcom/disney/hkdlprofile/data/repository/AuthTokenGenerationRepository;)V", "handleA2SAuthCodeJwt", "Lcom/disney/hkdlprofile/data/model/AuthorizeData;", HKDLProfileConstants.A2S_AUTH_CODE_JWT, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHKDLUserProfile", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchReturnUrl", "regexStr", "login", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileLoginResponse;", "loginToken", "userName", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginAssertion", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileLoginAssertionResponse;", "fetchJWT", "returnUrl", "profileSessionToken", "cleanOldToken", "getOldProfileSessionToken", "tokenMigration", "", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebLoginUseCase {
    public static final String RETURN_URL_DEEPLINK_CALLBACK = "hkdl://hkdlprofile/login";
    private final AuthTokenGenerationRepository authTokenGenerationRepository;
    private final HKDLCommonResourceManager commonResourceManager;
    private final LoginTokenRepository loginTokenRepository;
    private final ProfileUseCase profileUseCase;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.domain.WebLoginUseCase$tokenMigration$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.domain.WebLoginUseCase", f = "WebLoginUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {91, 93}, m = "tokenMigration", n = {"returnUrl", "$this$tokenMigration_u24lambda_u240", "$i$a$-runCatching-WebLoginUseCase$tokenMigration$2", "returnUrl", "$this$tokenMigration_u24lambda_u240", "oldToken", "$i$a$-runCatching-WebLoginUseCase$tokenMigration$2"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebLoginUseCase.this.tokenMigration(null, this);
        }
    }

    @Inject
    public WebLoginUseCase(HKDLCommonResourceManager hKDLCommonResourceManager, LoginTokenRepository loginTokenRepository, ProfileUseCase profileUseCase, AuthTokenGenerationRepository authTokenGenerationRepository) {
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(profileUseCase, "profileUseCase");
        Intrinsics.checkNotNullParameter(authTokenGenerationRepository, "authTokenGenerationRepository");
        this.commonResourceManager = hKDLCommonResourceManager;
        this.loginTokenRepository = loginTokenRepository;
        this.profileUseCase = profileUseCase;
        this.authTokenGenerationRepository = authTokenGenerationRepository;
    }

    public final Object cleanOldToken(Continuation<? super Unit> continuation) {
        Object objCleanOldToken = this.loginTokenRepository.cleanOldToken(continuation);
        return objCleanOldToken == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCleanOldToken : Unit.INSTANCE;
    }

    public final Object fetchJWT(String str, String str2, String str3, Continuation<? super String> continuation) {
        return this.authTokenGenerationRepository.fetchJWT(str, str2, str3, continuation);
    }

    public final Object fetchReturnUrl(String str, Continuation<? super String> continuation) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(RETURN_URL_DEEPLINK_CALLBACK, "utf-8");
        AuthTokenGenerationRepository authTokenGenerationRepository = this.authTokenGenerationRepository;
        Intrinsics.checkNotNull(strEncode);
        return authTokenGenerationRepository.fetchReturnUrl(strEncode, str, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object getHKDLUserProfile(Continuation<? super Unit> continuation) throws GenericError, JSONException, NoWhenBranchMatchedException, A2SAccessTokenNotFoundError, CustomError {
        if (Intrinsics.areEqual(this.commonResourceManager.getFeatureConfig().getProfileSvcVersion(), ProfileConstants.PROFILE_SVC_VERSION_V3)) {
            Object hKDLUserProfile = this.profileUseCase.getHKDLUserProfile(continuation);
            return hKDLUserProfile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? hKDLUserProfile : Unit.INSTANCE;
        }
        Object objDashboard = this.profileUseCase.dashboard(continuation);
        return objDashboard == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDashboard : Unit.INSTANCE;
    }

    public final Object getOldProfileSessionToken(Continuation<? super String> continuation) {
        return this.loginTokenRepository.getOldProfileSessionToken(continuation);
    }

    public final Object handleA2SAuthCodeJwt(String str, Continuation<? super AuthorizeData> continuation) {
        return this.loginTokenRepository.authorize(new AuthorizeRequest(str), continuation);
    }

    public final Object login(String str, String str2, String str3, Continuation<? super ProfileLoginResponse> continuation) {
        return this.profileUseCase.login(str, str2, str3, continuation);
    }

    public final Object loginAssertion(String str, Continuation<? super ProfileLoginAssertionResponse> continuation) {
        return this.profileUseCase.loginAssertion(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r6.tokenMigration(r11, r2, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tokenMigration(String str, Continuation<? super Boolean> continuation) throws TokenMigrationError {
        AnonymousClass1 anonymousClass1;
        String str2;
        int i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object oldProfileSessionToken = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(oldProfileSessionToken);
                Result.Companion companion = Result.Companion;
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = this;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                oldProfileSessionToken = getOldProfileSessionToken(anonymousClass1);
                if (oldProfileSessionToken != coroutine_suspended) {
                    str2 = str;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                int i4 = anonymousClass1.I$0;
                WebLoginUseCase webLoginUseCase = (WebLoginUseCase) anonymousClass1.L$1;
                str2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(oldProfileSessionToken);
                i = i4;
                this = webLoginUseCase;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(oldProfileSessionToken);
            }
            return Boxing.boxBoolean(true);
            String str3 = (String) oldProfileSessionToken;
            if (str3 == null) {
                return Boxing.boxBoolean(false);
            }
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(this);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            if (th2 == null) {
                return Boxing.boxBoolean(false);
            }
            throw new TokenMigrationError(th2, null, 2, null);
        }
    }
}
