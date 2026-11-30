package com.disney.hkdlprofile.data.repository;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.StandardRegexKey;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteLoginTokenDataSource;
import com.disney.hkdlprofile.data.model.AuthorizeData;
import com.disney.hkdlprofile.data.model.AuthorizeRequest;
import com.disney.hkdlprofile.data.model.AuthorizeResponse;
import com.disney.hkdlprofile.domain.WebLoginUseCase;
import com.disney.hkdlprofile.weblogin.WebLoginActivity;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u001dJ$\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\u00122\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "", "remoteLoginTokenDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteLoginTokenDataSource;", "localLoginTokenDataSource", "Lcom/disney/hkdlprofile/data/datasource/LocalLoginTokenDataSource;", "authTokenGenerationRepository", "Lcom/disney/hkdlprofile/data/repository/AuthTokenGenerationRepository;", "commonResourceManager", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "<init>", "(Lcom/disney/hkdlprofile/data/datasource/RemoteLoginTokenDataSource;Lcom/disney/hkdlprofile/data/datasource/LocalLoginTokenDataSource;Lcom/disney/hkdlprofile/data/repository/AuthTokenGenerationRepository;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)V", "authorize", "Lcom/disney/hkdlprofile/data/model/AuthorizeData;", "request", "Lcom/disney/hkdlprofile/data/model/AuthorizeRequest;", "(Lcom/disney/hkdlprofile/data/model/AuthorizeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProfileA2SAccessToken", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProfileSessionToken", "getProfileSessionTokenFromProfileA2SAccessToken", "accessToken", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeProfileA2SAccessToken", "", "cleanOldToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOldProfileSessionToken", "tokenMigration", "oldToken", "returnUrl", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoginTokenRepository {
    private final AuthTokenGenerationRepository authTokenGenerationRepository;
    private final HKDLCommonResourceManager commonResourceManager;
    private final LocalLoginTokenDataSource localLoginTokenDataSource;
    private final RemoteLoginTokenDataSource remoteLoginTokenDataSource;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.repository.LoginTokenRepository$authorize$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.repository.LoginTokenRepository", f = "LoginTokenRepository.kt", i = {0, 1, 1, 1}, l = {23, 26}, m = "authorize", n = {"request", "request", "accessToken", "profileSessionToken"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return LoginTokenRepository.this.authorize(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.repository.LoginTokenRepository$tokenMigration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.repository.LoginTokenRepository", f = "LoginTokenRepository.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {88, 94, 100, 102}, m = "tokenMigration", n = {"oldToken", "returnUrl", "regexJWT", "updatedReturnUrl", HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX, "callbackEncoded", "oldToken", "returnUrl", "regexJWT", "updatedReturnUrl", "oldToken", "returnUrl", "regexJWT", "updatedReturnUrl", WebLoginActivity.KEY_JWT, "oldToken", "returnUrl", "regexJWT", "updatedReturnUrl", WebLoginActivity.KEY_JWT}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C01621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01621(Continuation<? super C01621> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoginTokenRepository.this.tokenMigration(null, null, this);
        }
    }

    @Inject
    public LoginTokenRepository(RemoteLoginTokenDataSource remoteLoginTokenDataSource, LocalLoginTokenDataSource localLoginTokenDataSource, AuthTokenGenerationRepository authTokenGenerationRepository, HKDLCommonResourceManager hKDLCommonResourceManager) {
        Intrinsics.checkNotNullParameter(remoteLoginTokenDataSource, "remoteLoginTokenDataSource");
        Intrinsics.checkNotNullParameter(localLoginTokenDataSource, "localLoginTokenDataSource");
        Intrinsics.checkNotNullParameter(authTokenGenerationRepository, "authTokenGenerationRepository");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        this.remoteLoginTokenDataSource = remoteLoginTokenDataSource;
        this.localLoginTokenDataSource = localLoginTokenDataSource;
        this.authTokenGenerationRepository = authTokenGenerationRepository;
        this.commonResourceManager = hKDLCommonResourceManager;
    }

    public static /* synthetic */ Object tokenMigration$default(LoginTokenRepository loginTokenRepository, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return loginTokenRepository.tokenMigration(str, str2, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object authorize(AuthorizeRequest authorizeRequest, Continuation<? super AuthorizeData> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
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
        Object objAuthorize = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAuthorize);
            RemoteLoginTokenDataSource remoteLoginTokenDataSource = this.remoteLoginTokenDataSource;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(authorizeRequest);
            anonymousClass1.label = 1;
            objAuthorize = remoteLoginTokenDataSource.authorize(authorizeRequest, anonymousClass1);
            if (objAuthorize != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            authorizeRequest = (AuthorizeRequest) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAuthorize);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$2;
            str = (String) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objAuthorize);
        }
        return new AuthorizeData(str, str2);
        String access_token = ((AuthorizeResponse) objAuthorize).getAccess_token();
        String profileSessionTokenFromProfileA2SAccessToken = LocalLoginTokenDataSource.INSTANCE.getProfileSessionTokenFromProfileA2SAccessToken(access_token);
        LocalLoginTokenDataSource localLoginTokenDataSource = this.localLoginTokenDataSource;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(authorizeRequest);
        anonymousClass1.L$1 = access_token;
        anonymousClass1.L$2 = profileSessionTokenFromProfileA2SAccessToken;
        anonymousClass1.label = 2;
        if (localLoginTokenDataSource.storeProfileA2SAccessToken(access_token, anonymousClass1) != coroutine_suspended) {
            str = access_token;
            str2 = profileSessionTokenFromProfileA2SAccessToken;
            return new AuthorizeData(str, str2);
        }
        return coroutine_suspended;
    }

    public final Object cleanOldToken(Continuation<? super Unit> continuation) {
        Object objCleanOldToken = this.localLoginTokenDataSource.cleanOldToken(continuation);
        return objCleanOldToken == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCleanOldToken : Unit.INSTANCE;
    }

    public final Object getOldProfileSessionToken(Continuation<? super String> continuation) {
        return this.localLoginTokenDataSource.getOldProfileSessionToken(continuation);
    }

    public final Object getProfileA2SAccessToken(Context context, Continuation<? super String> continuation) {
        return LocalLoginTokenDataSource.INSTANCE.getProfileA2SAccessToken(context);
    }

    public final Object getProfileSessionToken(Context context, Continuation<? super String> continuation) {
        return LocalLoginTokenDataSource.INSTANCE.getProfileSessionToken(context);
    }

    public final Object getProfileSessionTokenFromProfileA2SAccessToken(String str, Continuation<? super String> continuation) {
        return LocalLoginTokenDataSource.INSTANCE.getProfileSessionTokenFromProfileA2SAccessToken(str);
    }

    public final Object storeProfileA2SAccessToken(String str, Continuation<? super Unit> continuation) {
        Object objStoreProfileA2SAccessToken = this.localLoginTokenDataSource.storeProfileA2SAccessToken(str, continuation);
        return objStoreProfileA2SAccessToken == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStoreProfileA2SAccessToken : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:35:0x0129  */
    /* JADX WARN: Code duplicated, block: B:39:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f5, code lost:
    
        if (r2 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x017f, code lost:
    
        if (r15 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tokenMigration(String str, String str2, Continuation<? super AuthorizeData> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError, UnsupportedEncodingException {
        C01621 c01621;
        String standardRegex;
        String str3;
        String str4;
        Object objFetchReturnUrl;
        Object objFetchJWT;
        String str5;
        String str6;
        String str7;
        LocalLoginTokenDataSource localLoginTokenDataSource;
        String str8;
        String str9;
        if (continuation instanceof C01621) {
            c01621 = (C01621) continuation;
            int i = c01621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01621.label = i - Integer.MIN_VALUE;
            } else {
                c01621 = new C01621(continuation);
            }
        } else {
            c01621 = new C01621(continuation);
        }
        Object objAuthorize = c01621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01621.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAuthorize);
            standardRegex = this.commonResourceManager.getStandardRegex(StandardRegexKey.MobileGetA2sAuthCodeJwt.INSTANCE);
            if (StringsKt.isBlank(standardRegex)) {
                return null;
            }
            if (str2 == null) {
                String standardRegex2 = this.commonResourceManager.getStandardRegex(StandardRegexKey.MobileGetA2sReturnUrl.INSTANCE);
                if (StringsKt.isBlank(standardRegex2)) {
                    return null;
                }
                String strEncode = URLEncoder.encode(WebLoginUseCase.RETURN_URL_DEEPLINK_CALLBACK, "utf-8");
                AuthTokenGenerationRepository authTokenGenerationRepository = this.authTokenGenerationRepository;
                Intrinsics.checkNotNull(strEncode);
                c01621.L$0 = str;
                c01621.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                c01621.L$2 = standardRegex;
                c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                c01621.L$4 = SpillingKt.nullOutSpilledVariable(standardRegex2);
                c01621.L$5 = SpillingKt.nullOutSpilledVariable(strEncode);
                c01621.label = 1;
                objFetchReturnUrl = authTokenGenerationRepository.fetchReturnUrl(strEncode, standardRegex2, c01621);
            } else {
                str3 = standardRegex;
                str4 = str2;
                AuthTokenGenerationRepository authTokenGenerationRepository2 = this.authTokenGenerationRepository;
                c01621.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01621.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                c01621.L$4 = null;
                c01621.L$5 = null;
                c01621.label = 2;
                objFetchJWT = authTokenGenerationRepository2.fetchJWT(str2, str, str3, c01621);
                if (objFetchJWT != coroutine_suspended) {
                    str5 = str;
                    str6 = str4;
                    objAuthorize = objFetchJWT;
                    str7 = (String) objAuthorize;
                    localLoginTokenDataSource = this.localLoginTokenDataSource;
                    c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    c01621.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                    c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                    c01621.L$4 = str7;
                    c01621.label = 3;
                    if (localLoginTokenDataSource.cleanOldToken(c01621) != coroutine_suspended) {
                        str8 = str6;
                        str9 = str7;
                        AuthorizeRequest authorizeRequest = new AuthorizeRequest(str9);
                        c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                        c01621.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                        c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                        c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                        c01621.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                        c01621.label = 4;
                        objAuthorize = authorize(authorizeRequest, c01621);
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            String str10 = (String) c01621.L$2;
            str2 = (String) c01621.L$1;
            String str11 = (String) c01621.L$0;
            ResultKt.throwOnFailure(objAuthorize);
            standardRegex = str10;
            str = str11;
            objFetchReturnUrl = objAuthorize;
        } else {
            if (i2 == 2) {
                String str12 = (String) c01621.L$3;
                String str13 = (String) c01621.L$2;
                String str14 = (String) c01621.L$1;
                str5 = (String) c01621.L$0;
                ResultKt.throwOnFailure(objAuthorize);
                str2 = str12;
                str6 = str14;
                str3 = str13;
                str7 = (String) objAuthorize;
                localLoginTokenDataSource = this.localLoginTokenDataSource;
                c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                c01621.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                c01621.L$4 = str7;
                c01621.label = 3;
                if (localLoginTokenDataSource.cleanOldToken(c01621) != coroutine_suspended) {
                    str8 = str6;
                    str9 = str7;
                    AuthorizeRequest authorizeRequest2 = new AuthorizeRequest(str9);
                    c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    c01621.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                    c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                    c01621.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                    c01621.label = 4;
                    objAuthorize = authorize(authorizeRequest2, c01621);
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                str9 = (String) c01621.L$4;
                str2 = (String) c01621.L$3;
                str3 = (String) c01621.L$2;
                str8 = (String) c01621.L$1;
                str5 = (String) c01621.L$0;
                ResultKt.throwOnFailure(objAuthorize);
                AuthorizeRequest authorizeRequest3 = new AuthorizeRequest(str9);
                c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                c01621.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                c01621.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                c01621.label = 4;
                objAuthorize = authorize(authorizeRequest3, c01621);
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAuthorize);
            }
        }
        return (AuthorizeData) objAuthorize;
        String str15 = standardRegex;
        str4 = str2;
        str2 = (String) objFetchReturnUrl;
        str3 = str15;
        AuthTokenGenerationRepository authTokenGenerationRepository3 = this.authTokenGenerationRepository;
        c01621.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c01621.L$1 = SpillingKt.nullOutSpilledVariable(str4);
        c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
        c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
        c01621.L$4 = null;
        c01621.L$5 = null;
        c01621.label = 2;
        objFetchJWT = authTokenGenerationRepository3.fetchJWT(str2, str, str3, c01621);
        if (objFetchJWT != coroutine_suspended) {
            str5 = str;
            str6 = str4;
            objAuthorize = objFetchJWT;
            str7 = (String) objAuthorize;
            localLoginTokenDataSource = this.localLoginTokenDataSource;
            c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
            c01621.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
            c01621.L$4 = str7;
            c01621.label = 3;
            if (localLoginTokenDataSource.cleanOldToken(c01621) != coroutine_suspended) {
                str8 = str6;
                str9 = str7;
                AuthorizeRequest authorizeRequest4 = new AuthorizeRequest(str9);
                c01621.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                c01621.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                c01621.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                c01621.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                c01621.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                c01621.label = 4;
                objAuthorize = authorize(authorizeRequest4, c01621);
            }
        }
        return coroutine_suspended;
    }
}
