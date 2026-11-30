package com.disney.wdpro.ma.orion.payments.data.content;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditionsRepository;", MAAnalyticsSList.EMPTY, "getContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionOneClickTermsAndConditionsRepository {
    @NotNull
    Result<OrionOneClickTermsAndConditions> getContent();
}
