package com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import gp.x;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\fJ)\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lgp/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackStateMediaGallery", "(Lgp/x;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "step", "trackActionBackToList", "(Lgp/x;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;I)V", "trackActionNextStory", "trackActionPreviousStory", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderHomeMediaStoryAnalyticsManager {
    void trackActionBackToList(@Nullable x finderItem, @NotNull LocationMediaStory model, int step);

    void trackActionNextStory(@Nullable x finderItem, @NotNull LocationMediaStory model, int step);

    void trackActionPreviousStory(@Nullable x finderItem, @NotNull LocationMediaStory model, int step);

    void trackStateMediaGallery(@Nullable x finderItem);
}
