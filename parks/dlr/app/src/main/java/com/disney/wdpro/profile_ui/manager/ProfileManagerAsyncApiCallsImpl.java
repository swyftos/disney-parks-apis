package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.ProfileResponse;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.google.common.util.concurrent.p;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\r2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00180\u00180\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J9\u0010\u001c\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001b \u0014*\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a0\u001a0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0016J-\u0010 \u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u001f0\u001f0\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\"0\"0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001a0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCallsImpl;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "paymentApiClient", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/service/business/PaymentApiClient;)V", "T", "Ljava/util/concurrent/Callable;", "callable", "Ljava/util/concurrent/Future;", "execute", "(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;", "", "swid", "chargeAccountId", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "kotlin.jvm.PlatformType", "getPaymentAccounts", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/Future;", "site", "Lcom/disney/wdpro/service/model/Affiliations;", "getAffiliations", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "getManagedGuestsAffiliations", "Lcom/disney/wdpro/service/model/ProfileGuestBody;", "profileGuestBody", "Lcom/disney/wdpro/service/model/ProfileResponse;", "updateProfileAsync", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/ProfileGuestBody;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/service/model/Profile;", "getProfileAsync", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/service/model/Avatar;", "getAllAvatars", "()Ljava/util/concurrent/Future;", "allAvatars", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileManagerAsyncApiCallsImpl implements ProfileManagerAsyncApiCalls {

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final PaymentApiClient paymentApiClient;

    @NotNull
    private final UserApiClient userApiClient;

    @Inject
    public ProfileManagerAsyncApiCallsImpl(@NotNull n nVar, @NotNull UserApiClient userApiClient, @NotNull PaymentApiClient paymentApiClient) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        this.parkAppConfiguration = nVar;
        this.userApiClient = userApiClient;
        this.paymentApiClient = paymentApiClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _get_allAvatars_$lambda$0(ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl) {
        return profileManagerAsyncApiCallsImpl.userApiClient.getAllAvatars(profileManagerAsyncApiCallsImpl.parkAppConfiguration.i());
    }

    private final <T> Future<T> execute(Callable<T> callable) {
        try {
            p pVarE = com.google.common.util.concurrent.i.e(callable.call());
            Intrinsics.checkNotNull(pVarE);
            return pVarE;
        } catch (Exception e) {
            p pVarD = com.google.common.util.concurrent.i.d(e);
            Intrinsics.checkNotNull(pVarD);
            return pVarD;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Affiliations getAffiliations$lambda$0(ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl, String str, String str2) {
        return ((UserApiClient) profileManagerAsyncApiCallsImpl.userApiClient.noCache()).getAffiliations(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getManagedGuestsAffiliations$lambda$0(ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl, String str, String str2) {
        return ((UserApiClient) profileManagerAsyncApiCallsImpl.userApiClient.noCache()).getManagedGuestsAffiliations(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentAccountsResult getPaymentAccounts$lambda$0(ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl, String str, String str2) {
        return profileManagerAsyncApiCallsImpl.paymentApiClient.getPaymentAccounts(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Profile getProfileAsync$lambda$0(ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl, String str) {
        return profileManagerAsyncApiCallsImpl.userApiClient.getProfile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProfileResponse updateProfileAsync$lambda$0(ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl, String str, ProfileGuestBody profileGuestBody) {
        return profileManagerAsyncApiCallsImpl.userApiClient.updateProfile(str, profileGuestBody);
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls
    @NotNull
    public Future<Affiliations> getAffiliations(@NotNull final String swid, @NotNull final String site) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(site, "site");
        return execute(new Callable() { // from class: com.disney.wdpro.profile_ui.manager.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfileManagerAsyncApiCallsImpl.getAffiliations$lambda$0(this.a, swid, site);
            }
        });
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls
    @NotNull
    public Future<List<Avatar>> getAllAvatars() {
        return execute(new Callable() { // from class: com.disney.wdpro.profile_ui.manager.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfileManagerAsyncApiCallsImpl._get_allAvatars_$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls
    @NotNull
    public Future<List<ManagedGuestAffiliation>> getManagedGuestsAffiliations(@NotNull final String swid, @NotNull final String site) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(site, "site");
        return execute(new Callable() { // from class: com.disney.wdpro.profile_ui.manager.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfileManagerAsyncApiCallsImpl.getManagedGuestsAffiliations$lambda$0(this.a, swid, site);
            }
        });
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public Future<PaymentAccountsResult> getPaymentAccounts(@NotNull final String swid, @Nullable final String chargeAccountId) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return execute(new Callable() { // from class: com.disney.wdpro.profile_ui.manager.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfileManagerAsyncApiCallsImpl.getPaymentAccounts$lambda$0(this.a, swid, chargeAccountId);
            }
        });
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls
    @NotNull
    public Future<Profile> getProfileAsync(@NotNull final String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return execute(new Callable() { // from class: com.disney.wdpro.profile_ui.manager.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfileManagerAsyncApiCallsImpl.getProfileAsync$lambda$0(this.a, swid);
            }
        });
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls
    @NotNull
    public Future<ProfileResponse> updateProfileAsync(@NotNull final String swid, @NotNull final ProfileGuestBody profileGuestBody) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(profileGuestBody, "profileGuestBody");
        return execute(new Callable() { // from class: com.disney.wdpro.profile_ui.manager.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ProfileManagerAsyncApiCallsImpl.updateProfileAsync$lambda$0(this.a, swid, profileGuestBody);
            }
        });
    }
}
