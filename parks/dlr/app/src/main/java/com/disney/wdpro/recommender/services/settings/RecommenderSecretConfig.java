package com.disney.wdpro.recommender.services.settings;

import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "", "Lcom/disney/wdpro/commons/settings/f$b;", "getRecommenderGenieVASMockDataState", "()Lcom/disney/wdpro/commons/settings/f$b;", "setRecommenderGenieVASMockDataState", "(Lcom/disney/wdpro/commons/settings/f$b;)V", "recommenderGenieVASMockDataState", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderSecretConfig {
    @NotNull
    f.b getRecommenderGenieVASMockDataState();

    void setRecommenderGenieVASMockDataState(@NotNull f.b bVar);
}
