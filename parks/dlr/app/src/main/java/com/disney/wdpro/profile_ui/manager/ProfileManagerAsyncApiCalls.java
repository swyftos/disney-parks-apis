package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.ProfileResponse;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H'J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H'J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H'J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'R \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "", "getPaymentAccounts", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "swid", "", "chargeAccountId", "getAffiliations", "Lcom/disney/wdpro/service/model/Affiliations;", "site", "getManagedGuestsAffiliations", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "allAvatars", "Lcom/disney/wdpro/service/model/Avatar;", "getAllAvatars", "()Ljava/util/concurrent/Future;", "updateProfileAsync", "Lcom/disney/wdpro/service/model/ProfileResponse;", "profileGuestBody", "Lcom/disney/wdpro/service/model/ProfileGuestBody;", "getProfileAsync", "Lcom/disney/wdpro/service/model/Profile;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProfileManagerAsyncApiCalls {
    @Async
    @NotNull
    Future<Affiliations> getAffiliations(@NotNull String swid, @NotNull String site);

    @Async
    @NotNull
    Future<List<Avatar>> getAllAvatars();

    @Async
    @NotNull
    Future<List<ManagedGuestAffiliation>> getManagedGuestsAffiliations(@NotNull String swid, @NotNull String site);

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @Async
    @NotNull
    Future<PaymentAccountsResult> getPaymentAccounts(@NotNull String swid, @Nullable String chargeAccountId);

    @Async
    @NotNull
    Future<Profile> getProfileAsync(@NotNull String swid);

    @Async
    @NotNull
    Future<ProfileResponse> updateProfileAsync(@NotNull String swid, @NotNull ProfileGuestBody profileGuestBody);
}
