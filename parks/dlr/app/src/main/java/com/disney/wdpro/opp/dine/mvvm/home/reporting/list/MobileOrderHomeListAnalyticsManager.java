package com.disney.wdpro.opp.dine.mvvm.home.reporting.list;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.k0;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardModel;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import rp.e;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018H&¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006*À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/list/MobileOrderHomeListAnalyticsManager;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionExpandMap", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "idFilter", "trackActionFilterClick", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "expanded", "sectionName", "trackActionExpandCollapseSection", "(ZLjava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "cardModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", "trackActionModuleClick", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;I)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", "model", "trackActionMediaGallery", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionModel;", "sections", "affiliations", "trackStateAsapOrSfl", "(Ljava/util/List;Ljava/util/List;)V", "Lro/x;", "finderItem", "Lrp/e;", "errorModel", "trackStateArrivalWindowError", "(Lro/x;Lrp/e;)V", "Lcom/disney/wdpro/opp/dine/util/TrackTimeAction;", "action", "startTimeTracking", "(Lcom/disney/wdpro/opp/dine/util/TrackTimeAction;)V", "endTimeTracking", "trackUnavailableMapAction", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderHomeListAnalyticsManager {
    void endTimeTracking();

    void startTimeTracking(@NotNull TrackTimeAction action);

    void trackActionExpandCollapseSection(boolean expanded, @NotNull String sectionName);

    void trackActionExpandMap();

    void trackActionFilterClick(@NotNull String idFilter);

    void trackActionMediaGallery(@NotNull k0 model, int position);

    void trackActionModuleClick(@NotNull MobileOrderLocationCardModel cardModel, int position);

    void trackStateArrivalWindowError(@Nullable x finderItem, @NotNull e errorModel);

    void trackStateAsapOrSfl(@NotNull List<MobileOrderListSectionModel> sections, @NotNull List<String> affiliations);

    void trackUnavailableMapAction();
}
