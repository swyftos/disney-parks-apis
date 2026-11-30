package com.disney.wdpro.opp.dine.mvvm.offers.di;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.analytics.OfferDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zp.c;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/di/MobileOrderOfferDetailsModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;", "impl", "provideOfferDetailsScreenAnalyticsManager", "(Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;)Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;", "Lzp/c;", "provideParkContextService", "(Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;)Lzp/c;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderOfferDetailsModule {
    public static final int $stable = 0;

    @NotNull
    public static final String MO_OFFER_DETAILS_ANALYTICS_MANAGER_PROVIDER = "MO_OFFER_DETAILS_ANALYTICS_MANAGER_PROVIDER";

    @Named(MO_OFFER_DETAILS_ANALYTICS_MANAGER_PROVIDER)
    @NotNull
    public final OfferDetailsScreenAnalyticsManager provideOfferDetailsScreenAnalyticsManager(@NotNull OfferDetailsScreenAnalyticsManager impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final c provideParkContextService(@NotNull ParkContextServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
