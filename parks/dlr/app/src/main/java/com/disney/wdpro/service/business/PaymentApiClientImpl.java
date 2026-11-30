package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.payment.ChargeAccountDetails;
import com.disney.wdpro.service.model.payment.PaymentAccountsResult;
import com.disney.wdpro.service.util.URLUtils;
import com.disney.wdpro.service.utils.Constants;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0016\u0010\u0011J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/service/business/PaymentApiClientImpl;", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/httpclient/y;", "client", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "", "paramId", "guestId", "Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "kotlin.jvm.PlatformType", "getPaymentAccountsRequest", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", PaymentApiClientImpl.PARAMETER_CHARGE_ACCOUNT_ID, "getChargeAccountDetails", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/payment/PaymentAccountsResult;", "swid", "getPaymentAccounts", "getPaymentAccountsBySwid", Constants.GUID, "getPaymentAccountsByGuid", "noCache", "()Lcom/disney/wdpro/service/business/PaymentApiClient;", "preload", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentApiClientImpl implements PaymentApiClient {

    @NotNull
    public static final String PARAMETER_CHARGE_ACCOUNT_ID = "chargeAccountId";

    @NotNull
    public static final String PARAMETER_GUID = "id;guid=";

    @NotNull
    public static final String PARAMETER_SWID = "id;swid=";

    @NotNull
    private final y client;

    @NotNull
    private final ProfileEnvironment environment;

    @Inject
    public PaymentApiClientImpl(@NotNull y yVar, @NotNull ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(yVar, "client");
        Intrinsics.checkNotNullParameter(profileEnvironment, "environment");
        this.client = yVar;
        this.environment = profileEnvironment;
    }

    private final PaymentAccountsResult getChargeAccountDetails(String chargeAccountId) throws IOException {
        return ((ChargeAccountDetails) y.a.d(this.client.c(this.environment.getChargeAccountWebvanUrl(), ChargeAccountDetails.class), (List) null, 1, (Object) null).t("Cache-Control", "no-store").u(PARAMETER_CHARGE_ACCOUNT_ID, chargeAccountId).y(new com.disney.wdpro.httpclient.h.a()).i().c()).getAsPaymentAccountsResult();
    }

    private final PaymentAccountsResult getPaymentAccountsRequest(String paramId, String guestId) throws IOException {
        return (PaymentAccountsResult) y.a.d(this.client.c(this.environment.getXbmsServiceUrl(), PaymentAccountsResult.class), (List) null, 1, (Object) null).t("X-Origin-System-ID", this.environment.getAuthzClientId()).t("Cache-Control", "no-store").f("?referenceName=SWID&amp;referenceValue").f(paramId + URLUtils.urlEncode(guestId)).m().d().y(new com.disney.wdpro.httpclient.h.a()).i().c();
    }

    @Override // com.disney.wdpro.service.business.PaymentApiClient
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public PaymentAccountsResult getPaymentAccounts(@Nullable String swid, @Nullable String chargeAccountId) throws IOException {
        if (chargeAccountId != null && chargeAccountId.length() != 0) {
            return getChargeAccountDetails(chargeAccountId);
        }
        Intrinsics.checkNotNull(swid);
        return getPaymentAccountsBySwid(swid);
    }

    @Override // com.disney.wdpro.service.business.PaymentApiClient
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public PaymentAccountsResult getPaymentAccountsByGuid(@NotNull String guid) throws IOException {
        Intrinsics.checkNotNullParameter(guid, Constants.GUID);
        PaymentAccountsResult paymentAccountsRequest = getPaymentAccountsRequest(PARAMETER_GUID, guid);
        Intrinsics.checkNotNullExpressionValue(paymentAccountsRequest, "getPaymentAccountsRequest(...)");
        return paymentAccountsRequest;
    }

    @Override // com.disney.wdpro.service.business.PaymentApiClient
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @NotNull
    public PaymentAccountsResult getPaymentAccountsBySwid(@NotNull String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        PaymentAccountsResult paymentAccountsRequest = getPaymentAccountsRequest(PARAMETER_SWID, swid);
        Intrinsics.checkNotNullExpressionValue(paymentAccountsRequest, "getPaymentAccountsRequest(...)");
        return paymentAccountsRequest;
    }

    @Nullable
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public PaymentApiClient m51noCache() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }

    @Nullable
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public PaymentApiClient m52preload() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }
}
