package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.mediastory.MobileOrderHomeMediaStoryAnalyticsManagerImpl;
import cq.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/di/MobileOrderMediaStoryFragmentModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcq/p;", "mediaGalleryAnalyticsScreen", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;", "provideMediaGalleryAnalyticsManager", "(Lcq/p;)Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/mediastory/MobileOrderHomeMediaStoryAnalyticsManager;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderMediaStoryFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final MobileOrderHomeMediaStoryAnalyticsManager provideMediaGalleryAnalyticsManager(@NotNull p mediaGalleryAnalyticsScreen) {
        Intrinsics.checkNotNullParameter(mediaGalleryAnalyticsScreen, "mediaGalleryAnalyticsScreen");
        return new MobileOrderHomeMediaStoryAnalyticsManagerImpl(mediaGalleryAnalyticsScreen);
    }
}
