package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager;
import gp.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J'\u0010\u0018\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "useCases", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFinderItem", "(Ljava/lang/String;)V", "Lgp/x;", "finderItem", "trackStateMediaGallery", "(Lgp/x;)V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "step", "trackActionBackToList", "(Lgp/x;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;I)V", "trackActionNextStory", "trackActionPreviousStory", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/MobileOrderHomeUseCases;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents;", "mediaStoryEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getMediaStoryEvents", "()Landroidx/lifecycle/m0;", "mediaStoryEvents", "MobileOrderHomeMediaStoryEvents", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeMediaStoryViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderHomeMediaStoryAnalyticsManager analyticsManager;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderHomeMediaStoryEvents> mediaStoryEventMutableLiveData;

    @NotNull
    private final MobileOrderHomeUseCases useCases;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "FinderItemFromList", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents$FinderItemFromList;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderHomeMediaStoryEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents$FinderItemFromList;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryViewModel$MobileOrderHomeMediaStoryEvents;", "Lgp/x;", "finderItem", "<init>", "(Lgp/x;)V", "Lgp/x;", "getFinderItem", "()Lgp/x;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class FinderItemFromList extends MobileOrderHomeMediaStoryEvents {
            public static final int $stable = 8;

            @Nullable
            private final x finderItem;

            public FinderItemFromList(@Nullable x xVar) {
                super(null);
                this.finderItem = xVar;
            }

            @Nullable
            public final x getFinderItem() {
                return this.finderItem;
            }
        }

        public /* synthetic */ MobileOrderHomeMediaStoryEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderHomeMediaStoryEvents() {
        }
    }

    @Inject
    public MobileOrderHomeMediaStoryViewModel(@NotNull MobileOrderHomeMediaStoryAnalyticsManager mobileOrderHomeMediaStoryAnalyticsManager, @NotNull MobileOrderHomeUseCases mobileOrderHomeUseCases) {
        Intrinsics.checkNotNullParameter(mobileOrderHomeMediaStoryAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(mobileOrderHomeUseCases, "useCases");
        this.analyticsManager = mobileOrderHomeMediaStoryAnalyticsManager;
        this.useCases = mobileOrderHomeUseCases;
        this.mediaStoryEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    public final void getFinderItem(@Nullable String id) {
        this.mediaStoryEventMutableLiveData.setValue(new MobileOrderHomeMediaStoryEvents.FinderItemFromList(this.useCases.getFetchListLocationsUseCase().getFinderItem(id)));
    }

    @NotNull
    public final m0<MobileOrderHomeMediaStoryEvents> getMediaStoryEvents() {
        return this.mediaStoryEventMutableLiveData;
    }

    public final void trackActionBackToList(@Nullable x finderItem, @NotNull LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.analyticsManager.trackActionBackToList(finderItem, model, step);
    }

    public final void trackActionNextStory(@Nullable x finderItem, @NotNull LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.analyticsManager.trackActionNextStory(finderItem, model, step);
    }

    public final void trackActionPreviousStory(@Nullable x finderItem, @NotNull LocationMediaStory model, int step) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.analyticsManager.trackActionPreviousStory(finderItem, model, step);
    }

    public final void trackStateMediaGallery(@Nullable x finderItem) {
        this.analyticsManager.trackStateMediaGallery(finderItem);
    }
}
