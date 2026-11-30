package com.disney.wdpro.service.business;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.service.utils.Constants;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This interface should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nJ\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H'¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "getPaymentAccounts", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "swid", "", PaymentApiClientImpl.PARAMETER_CHARGE_ACCOUNT_ID, "getPaymentAccountsBySwid", "getPaymentAccountsByGuid", Constants.GUID, "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentApiClient extends CacheContextModifier<PaymentApiClient> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MILLENIUM = 2000;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/service/business/PaymentApiClient$Companion;", "", "<init>", "()V", "MILLENIUM", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MILLENIUM = 2000;

        private Companion() {
        }
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @Cacheable
    @NotNull
    PaymentAccountsResult getPaymentAccounts(@Nullable String swid, @Nullable String chargeAccountId) throws IOException;

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @Cacheable
    @NotNull
    PaymentAccountsResult getPaymentAccountsByGuid(@NotNull String guid) throws IOException;

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @Cacheable
    @NotNull
    PaymentAccountsResult getPaymentAccountsBySwid(@NotNull String swid) throws IOException;
}
