package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import gp.x;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lgp/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackRestaurantDetails", "(Lgp/x;)V", "endTimeTrackingAction", "()V", "trackActionViewMenu", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "finderItemName", "trackActionOrderFood", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBrickModelList", "trackArrivalWindowLoadAction", "(Lgp/x;Ljava/util/List;)V", "selectedArrivalWindowTimeBrickModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "nowBrickSelected", "trackActionSelectTime", "(Lgp/x;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;Ljava/util/List;Z)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderFinderDetailsAnalyticsUseCase {
    void endTimeTrackingAction();

    void trackActionOrderFood(@NotNull String finderItemName);

    void trackActionSelectTime(@NotNull x finderItem, @NotNull MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindowTimeBrickModel, @NotNull List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList, boolean nowBrickSelected);

    void trackActionViewMenu(@NotNull x finderItem);

    void trackArrivalWindowLoadAction(@NotNull x finderItem, @NotNull List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList);

    void trackRestaurantDetails(@NotNull x finderItem);
}
