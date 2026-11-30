package com.disney.wdpro.ma.orion.payments.domain;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "authToken", "clientId", "Lzm0/i;", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentOneClickEligibility;", "invoke", "(Ljava/lang/String;Ljava/lang/String;)Lzm0/i;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPaymentGetOneClickEligibilityUseCase {
    @NotNull
    i<OrionPaymentOneClickEligibility> invoke(@NotNull String authToken, @NotNull String clientId);
}
