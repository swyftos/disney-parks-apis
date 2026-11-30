package com.disney.wdpro.opp.dine.mvvm.home.domain.location;

import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001c\u0010\u0007\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "themeParksAndResortsFilter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "locationsList", "availableNowFilter", "nearbyFilter", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/FilterLocationsUseCaseImpl$NearbyFilterResult;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FilterLocationsUseCase {
    @NotNull
    List<MobileOrderLocation> availableNowFilter(@NotNull List<MobileOrderLocation> locationsList);

    @Nullable
    Object nearbyFilter(@NotNull List<MobileOrderLocation> list, @NotNull Continuation<? super FilterLocationsUseCaseImpl.NearbyFilterResult> continuation);

    @NotNull
    List<MobileOrderLocation> themeParksAndResortsFilter(@NotNull List<MobileOrderLocation> locationsList);
}
