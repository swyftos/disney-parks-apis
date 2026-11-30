package com.disney.commerce.hkdlcommercelib.features.membership.data;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.RoleBenefitError;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.ProfileRoleBenefitsResponse;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;", C4Constants.LogDomain.DEFAULT, "remoteProfileRoleBenefitsDataSource", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/RemoteProfileRoleBenefitsDataSource;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "applicationContext", "Landroid/content/Context;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/membership/data/RemoteProfileRoleBenefitsDataSource;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", "profileRoleBenefitsResponse", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;", "getCachedProfileRoleBenefits", "getProfileRoleBenefits", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanCacheData", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileRoleBenefitsRepository {
    public static final int $stable = 8;
    private final Context applicationContext;
    private final LoginTokenRepository loginTokenRepository;
    private ProfileRoleBenefitsResponse profileRoleBenefitsResponse;
    private final RemoteProfileRoleBenefitsDataSource remoteProfileRoleBenefitsDataSource;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.data.ProfileRoleBenefitsRepository$getProfileRoleBenefits$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.data.ProfileRoleBenefitsRepository", f = "ProfileRoleBenefitsRepository.kt", i = {0, 1, 1, 1, 1, 1}, l = {30, 35}, m = "getProfileRoleBenefits", n = {RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "profileA2sAccessToken", "response", "$this$getProfileRoleBenefits_u24lambda_u240", "$i$a$-runCatching-ProfileRoleBenefitsRepository$getProfileRoleBenefits$2"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileRoleBenefitsRepository.this.getProfileRoleBenefits(null, this);
        }
    }

    @Inject
    public ProfileRoleBenefitsRepository(RemoteProfileRoleBenefitsDataSource remoteProfileRoleBenefitsDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(remoteProfileRoleBenefitsDataSource, "remoteProfileRoleBenefitsDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remoteProfileRoleBenefitsDataSource = remoteProfileRoleBenefitsDataSource;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    public final void cleanCacheData() {
        this.profileRoleBenefitsResponse = null;
    }

    /* JADX INFO: renamed from: getCachedProfileRoleBenefits, reason: from getter */
    public final ProfileRoleBenefitsResponse getProfileRoleBenefitsResponse() {
        return this.profileRoleBenefitsResponse;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getProfileRoleBenefits(String str, Continuation<? super ProfileRoleBenefitsResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object obj;
        Throwable th2;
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
        Object profileA2SAccessToken = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            if (getProfileRoleBenefitsResponse() != null) {
                return getProfileRoleBenefitsResponse();
            }
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, anonymousClass1);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) anonymousClass1.L$4;
            objectRef = (Ref.ObjectRef) anonymousClass1.L$2;
            try {
                ResultKt.throwOnFailure(profileA2SAccessToken);
                objectRef2.element = profileA2SAccessToken;
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                th = th3;
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                if (th2 instanceof SessionExpiredError) {
                    throw new SessionExpiredError(null, null, null, null, 15, null);
                }
                throw new RoleBenefitError(null, null, null, 7, null);
            }
            Object obj2 = objectRef.element;
            this.profileRoleBenefitsResponse = (ProfileRoleBenefitsResponse) obj2;
            return obj2;
        }
        str = (String) anonymousClass1.L$0;
        ResultKt.throwOnFailure(profileA2SAccessToken);
        String str2 = (String) profileA2SAccessToken;
        if (str2 == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        try {
            Result.Companion companion2 = Result.Companion;
            RemoteProfileRoleBenefitsDataSource remoteProfileRoleBenefitsDataSource = this.remoteProfileRoleBenefitsDataSource;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$2 = objectRef3;
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(this);
            anonymousClass1.L$4 = objectRef3;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 2;
            profileA2SAccessToken = remoteProfileRoleBenefitsDataSource.getProfileRoleBenefits(str2, str, anonymousClass1);
            if (profileA2SAccessToken != coroutine_suspended) {
                objectRef2 = objectRef3;
                objectRef = objectRef2;
                objectRef2.element = profileA2SAccessToken;
                obj = Result.constructor-impl(Unit.INSTANCE);
                th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    if (th2 instanceof SessionExpiredError) {
                        throw new SessionExpiredError(null, null, null, null, 15, null);
                    }
                    throw new RoleBenefitError(null, null, null, 7, null);
                }
                Object obj3 = objectRef.element;
                this.profileRoleBenefitsResponse = (ProfileRoleBenefitsResponse) obj3;
                return obj3;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            objectRef = objectRef3;
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
