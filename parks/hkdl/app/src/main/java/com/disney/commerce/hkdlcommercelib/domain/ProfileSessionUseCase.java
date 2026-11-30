package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.LocalProfileSessionDataSource;
import com.disney.commerce.hkdlcommercelib.data.repository.ProfileSessionRepository;
import com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import javax.inject.Inject;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;", C4Constants.LogDomain.DEFAULT, "profileSessionRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProfileSessionRepository;", "membershipUseCase", "Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;", "profileEnv", "Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/ProfileSessionRepository;Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;Lcom/disney/hkdlprofile/model/HKDLProfileEnvironment;)V", "getSessionToken", C4Constants.LogDomain.DEFAULT, "signOut", C4Constants.LogDomain.DEFAULT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProfileBaseWebUrl", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileSessionUseCase {
    public static final int $stable = 8;
    private final MembershipUseCase membershipUseCase;
    private final HKDLProfileEnvironment profileEnv;
    private final ProfileSessionRepository profileSessionRepository;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ProfileSessionUseCase$signOut$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ProfileSessionUseCase", f = "ProfileSessionUseCase.kt", i = {0, 0}, l = {21}, m = "signOut", n = {"$this$signOut_u24lambda_u240", "$i$a$-runCatching-ProfileSessionUseCase$signOut$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileSessionUseCase.this.signOut(this);
        }
    }

    @Inject
    public ProfileSessionUseCase(ProfileSessionRepository profileSessionRepository, MembershipUseCase membershipUseCase, HKDLProfileEnvironment hKDLProfileEnvironment) {
        Intrinsics.checkNotNullParameter(profileSessionRepository, "profileSessionRepository");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(hKDLProfileEnvironment, "profileEnv");
        this.profileSessionRepository = profileSessionRepository;
        this.membershipUseCase = membershipUseCase;
        this.profileEnv = hKDLProfileEnvironment;
    }

    public final String getProfileBaseWebUrl() {
        return this.profileEnv.getHKDLProfileWebViewBaseUrl();
    }

    public final String getSessionToken() {
        return this.profileSessionRepository.getSessionToken();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object signOut(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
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
        Object objSignOut = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSignOut);
                Result.Companion companion = Result.Companion;
                this.membershipUseCase.cleanCacheData();
                ProfileSessionRepository profileSessionRepository = this.profileSessionRepository;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objSignOut = profileSessionRepository.signOut(anonymousClass1);
                if (objSignOut == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSignOut);
            }
            obj = Result.constructor-impl((LocalProfileSessionDataSource.Result) objSignOut);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.getLocalizedMessage();
        }
        return Unit.INSTANCE;
    }
}
