package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/use_case/MobileOrderFinderDetailsAnalyticsUseCase;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;)V", "Lgp/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackRestaurantDetails", "(Lgp/x;)V", "endTimeTrackingAction", "()V", "trackActionViewMenu", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "finderItemName", "trackActionOrderFood", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBrickModelList", "trackArrivalWindowLoadAction", "(Lgp/x;Ljava/util/List;)V", "selectedArrivalWindowTimeBrickModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "nowBrickSelected", "trackActionSelectTime", "(Lgp/x;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;Ljava/util/List;Z)V", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderFinderDetailsAnalyticsUseCaseImpl implements MobileOrderFinderDetailsAnalyticsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @Inject
    public MobileOrderFinderDetailsAnalyticsUseCaseImpl(@NotNull OppAnalyticsHelper oppAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        this.oppAnalyticsHelper = oppAnalyticsHelper;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase
    public void endTimeTrackingAction() {
        this.oppAnalyticsHelper.endTimeTrackingAction();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase
    public void trackActionOrderFood(@NotNull String finderItemName) {
        Intrinsics.checkNotNullParameter(finderItemName, "finderItemName");
        this.oppAnalyticsHelper.trackActionOrderFood(finderItemName);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase
    public void trackActionSelectTime(@NotNull x finderItem, @NotNull MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindowTimeBrickModel, @NotNull List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList, boolean nowBrickSelected) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(selectedArrivalWindowTimeBrickModel, "selectedArrivalWindowTimeBrickModel");
        Intrinsics.checkNotNullParameter(arrivalWindowTimeBrickModelList, "arrivalWindowTimeBrickModelList");
        this.oppAnalyticsHelper.trackActionSelectTimeFinderDetails(finderItem, selectedArrivalWindowTimeBrickModel, arrivalWindowTimeBrickModelList, nowBrickSelected);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase
    public void trackActionViewMenu(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.oppAnalyticsHelper.trackActionViewMenu(finderItem);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase
    public void trackArrivalWindowLoadAction(@NotNull x finderItem, @NotNull List<MobileOrderArrivalWindowTimeBrickModel> arrivalWindowTimeBrickModelList) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(arrivalWindowTimeBrickModelList, "arrivalWindowTimeBrickModelList");
        this.oppAnalyticsHelper.trackArrivalWindowLoadAction(finderItem, arrivalWindowTimeBrickModelList);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.MobileOrderFinderDetailsAnalyticsUseCase
    public void trackRestaurantDetails(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        this.oppAnalyticsHelper.trackStateRestaurantDetails(finderItem);
    }
}
