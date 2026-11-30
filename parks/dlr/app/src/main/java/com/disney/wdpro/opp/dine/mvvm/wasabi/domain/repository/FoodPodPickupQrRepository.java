package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.PickupTokenMaterialResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodPickupQrRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "issuePickupMaterial", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/PickupTokenMaterialResponse;", WasabiAnalyticsHelper.KEY_ORDER_ID, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "locationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FoodPodPickupQrRepository {
    @Nullable
    Object issuePickupMaterial(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super OppResponse<PickupTokenMaterialResponse>> continuation);
}
