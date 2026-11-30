package com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.util.q;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManagerImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;", "Lmp/p;", "mediaGalleryAnalytics", "<init>", "(Lmp/p;)V", "Lro/x;", "finderItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackStateMediaGallery", "(Lro/x;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "step", "trackActionBackToList", "(Lro/x;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;I)V", "trackActionNextStory", "trackActionPreviousStory", "Lmp/p;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeMediaStoryAnalyticsManagerImpl implements MobileOrderHomeMediaStoryAnalyticsManager {
    public static final int $stable = p.$stable;

    @NotNull
    private final p mediaGalleryAnalytics;

    @Inject
    public MobileOrderHomeMediaStoryAnalyticsManagerImpl(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "mediaGalleryAnalytics");
        this.mediaGalleryAnalytics = pVar;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager
    public void trackActionBackToList(@Nullable x finderItem, @NotNull LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        p pVar = this.mediaGalleryAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        pVar.d(new p.a(name, model.e(), step));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager
    public void trackActionNextStory(@Nullable x finderItem, @NotNull LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        p pVar = this.mediaGalleryAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        pVar.e(new p.b(name, model.e(), step));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager
    public void trackActionPreviousStory(@Nullable x finderItem, @NotNull LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        p pVar = this.mediaGalleryAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        pVar.f(new p.c(name, model.e(), step));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager
    public void trackStateMediaGallery(@Nullable x finderItem) {
        p pVar = this.mediaGalleryAnalytics;
        String name = finderItem != null ? finderItem.getName() : null;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        pVar.g(new p.d(name, q.b(finderItem), q.c(finderItem), y.e(finderItem != null ? finderItem.getId() : null)));
    }
}
