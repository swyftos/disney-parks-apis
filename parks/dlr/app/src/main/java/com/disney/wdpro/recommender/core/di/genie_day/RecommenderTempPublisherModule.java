package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisherImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderTempPublisherModule;", "", "<init>", "()V", "provideTempItineraryResponsePublisher", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "responsePublisher", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisherImpl;", "provideTempItineraryResponsePublisher$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderTempPublisherModule {
    public static final int $stable = 0;

    @NotNull
    public final RecommenderTempItineraryResponsePublisher provideTempItineraryResponsePublisher$recommender_lib_release(@NotNull ProxyFactory proxyFactory, @NotNull RecommenderTempItineraryResponsePublisherImpl responsePublisher) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(responsePublisher, "responsePublisher");
        Object objCreateProxy = proxyFactory.createProxy(responsePublisher);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (RecommenderTempItineraryResponsePublisher) objCreateProxy;
    }
}
