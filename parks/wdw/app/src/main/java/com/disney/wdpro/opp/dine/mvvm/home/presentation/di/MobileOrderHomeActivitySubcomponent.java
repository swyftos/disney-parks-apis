package com.disney.wdpro.opp.dine.mvvm.home.presentation.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.di.MobileOrderArrivalWindowErrorSubComponent;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.di.MobileOrderHomeFiltersFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.di.MobileOrderHomeListFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.error.di.MobileOrderHomeListErrorFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.di.MobileOrderHomeMapWidgetSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.map.di.MobileOrderHomeMapFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.di.MobileOrderMediaStoryFragmentSubComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0014J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/di/MobileOrderHomeActivitySubcomponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "listFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", "mapFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentSubComponent;", "filtersFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentSubComponent;", "errorFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/error/di/MobileOrderHomeListErrorFragmentSubComponent;", "mapWidgetSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/di/MobileOrderHomeMapWidgetSubComponent;", "mediaGallerySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentSubComponent;", "recommendArrivalWindowSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/di/MobileOrderArrivalWindowErrorSubComponent;", "inject", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "activity", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/MobileOrderHomeActivity;", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderHomeActivitySubcomponent {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/di/MobileOrderHomeActivitySubcomponent$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "build", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/di/MobileOrderHomeActivitySubcomponent;", "navigationProvider", "provider", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        MobileOrderHomeActivitySubcomponent build();

        @NotNull
        Builder navigationProvider(@NotNull NavigationProvider provider);
    }

    @NotNull
    MobileOrderHomeListErrorFragmentSubComponent errorFragmentSubComponent();

    @NotNull
    MobileOrderHomeFiltersFragmentSubComponent filtersFragmentSubComponent();

    void inject(@NotNull MobileOrderHomeActivity activity);

    @NotNull
    MobileOrderHomeListFragmentSubComponent listFragmentSubComponent();

    @NotNull
    MobileOrderHomeMapFragmentSubComponent mapFragmentSubComponent();

    @NotNull
    MobileOrderHomeMapWidgetSubComponent mapWidgetSubComponent();

    @NotNull
    MobileOrderMediaStoryFragmentSubComponent mediaGallerySubComponent();

    @NotNull
    MobileOrderArrivalWindowErrorSubComponent recommendArrivalWindowSubComponent();
}
