package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import android.content.SharedPreferences;
import com.disney.wdpro.photopass.services.model.DPLConsentEntitlements;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u001a\u0010!\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractorImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManager;", "bipaConsentManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManager;", "arDataCacheManager", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Landroid/content/SharedPreferences;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManager;)V", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "bipaResult", "Lcom/disney/wdpro/service/model/Profile;", "guestProfile", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "manageUserRestrictionResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "consentEntitlements", "", "setUserRestriction", "(Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;)V", "getUserRestrictions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManager;", "userRestriction", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "getUserRestriction", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UserInteractorImpl implements UserInteractor {
    public static final int $stable = 8;

    @NotNull
    private final ARDataCacheManager arDataCacheManager;

    @NotNull
    private final DPLBipaConsentEligibilityManager bipaConsentManager;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final ARPlusUserRestriction userRestriction;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractorImpl$getUserRestrictions$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractorImpl$getUserRestrictions$2", f = "UserInteractorImpl.kt", i = {0, 0, 0, 1, 1, 1}, l = {40, 40}, m = "invokeSuspend", n = {"$this$withContext", "bipaConsentCall", "userProfileCall", "$this$withContext", "bipaConsentCall", "userProfileCall"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super ARPlusUserRestriction>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = UserInteractorImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            w0 w0VarB;
            UserInteractorImpl userInteractorImpl;
            w0 w0Var;
            m mVar;
            UserInteractorImpl userInteractorImpl2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    userInteractorImpl = (UserInteractorImpl) this.L$3;
                    w0VarB = (w0) this.L$2;
                    w0Var = (w0) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mVar = (m) this.L$4;
                    userInteractorImpl2 = (UserInteractorImpl) this.L$3;
                    ResultKt.throwOnFailure(obj);
                }
                return userInteractorImpl2.manageUserRestrictionResponse(mVar, (Profile) obj);
            }
            ResultKt.throwOnFailure(obj);
            w0 w0VarB2 = i.b(p0Var, p0Var.getCoroutineContext(), (r0) null, new UserInteractorImpl$getUserRestrictions$2$bipaConsentCall$1(UserInteractorImpl.this, null), 2, (Object) null);
            w0VarB = i.b(p0Var, p0Var.getCoroutineContext(), (r0) null, new UserInteractorImpl$getUserRestrictions$2$userProfileCall$1(UserInteractorImpl.this, null), 2, (Object) null);
            userInteractorImpl = UserInteractorImpl.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB2);
            this.L$2 = w0VarB;
            this.L$3 = userInteractorImpl;
            this.label = 1;
            Object objAwait = w0VarB2.await(this);
            if (objAwait != coroutine_suspended) {
                w0Var = w0VarB2;
                obj = objAwait;
            }
            return coroutine_suspended;
            m mVar2 = (m) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0Var);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$3 = userInteractorImpl;
            this.L$4 = mVar2;
            this.label = 2;
            Object objAwait2 = w0VarB.await(this);
            if (objAwait2 != coroutine_suspended) {
                mVar = mVar2;
                userInteractorImpl2 = userInteractorImpl;
                obj = objAwait2;
                return userInteractorImpl2.manageUserRestrictionResponse(mVar, (Profile) obj);
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ARPlusUserRestriction> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public UserInteractorImpl(@NotNull CoroutineContext coroutineContext, @NotNull DPLBipaConsentEligibilityManager dPLBipaConsentEligibilityManager, @NotNull ProfileManager profileManager, @NotNull SharedPreferences sharedPreferences, @NotNull ARDataCacheManager aRDataCacheManager) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(dPLBipaConsentEligibilityManager, "bipaConsentManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(aRDataCacheManager, "arDataCacheManager");
        this.coroutineContext = coroutineContext;
        this.bipaConsentManager = dPLBipaConsentEligibilityManager;
        this.profileManager = profileManager;
        this.sharedPreferences = sharedPreferences;
        this.arDataCacheManager = aRDataCacheManager;
        this.userRestriction = new ARPlusUserRestriction(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public final ARPlusUserRestriction manageUserRestrictionResponse(m<DPLConsentEntitlements> bipaResult, Profile guestProfile) throws Exception {
        if (bipaResult instanceof m.c) {
            m.c cVar = (m.c) bipaResult;
            setUserRestriction((DPLConsentEntitlements) cVar.a());
            this.arDataCacheManager.saveAREntitlement((DPLConsentEntitlements) cVar.a());
        } else {
            if (!(bipaResult instanceof m.a)) {
                if (bipaResult instanceof m.b) {
                    throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
                }
                throw new NoWhenBranchMatchedException();
            }
            Throwable thA = ((m.a) bipaResult).a();
            if (thA != null) {
                thA.getMessage();
            }
            DPLConsentEntitlements aREntitlement = this.arDataCacheManager.getAREntitlement();
            if (aREntitlement == null) {
                throw new Exception("Consent and Entitlement call failed");
            }
            setUserRestriction(aREntitlement);
        }
        getUserRestriction().setUserUnderAge(guestProfile != null ? Boolean.valueOf(!guestProfile.isAdult()) : Boolean.TRUE);
        return getUserRestriction();
    }

    private final void setUserRestriction(DPLConsentEntitlements consentEntitlements) {
        ARPlusUserRestriction userRestriction = getUserRestriction();
        boolean z = false;
        if (consentEntitlements.getHasArPlusConsent() && this.sharedPreferences.getBoolean(PhotoPassExtensionsUtils.ARPLUS_CONSENT_APPROVED, false)) {
            z = true;
        }
        userRestriction.setConsentApproved(Boolean.valueOf(z));
        getUserRestriction().setHasEntitlement(Boolean.valueOf(consentEntitlements.getHasArPlusEntitlement()));
        getUserRestriction().setAffiliations(consentEntitlements.getArAffiliations());
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor
    @NotNull
    public ARPlusUserRestriction getUserRestriction() {
        return this.userRestriction;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor
    @Nullable
    public Object getUserRestrictions(@NotNull Continuation<? super ARPlusUserRestriction> continuation) {
        return i.g(this.coroutineContext, new AnonymousClass2(null), continuation);
    }
}
