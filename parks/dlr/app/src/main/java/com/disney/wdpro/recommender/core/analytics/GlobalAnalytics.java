package com.disney.wdpro.recommender.core.analytics;

import android.app.Application;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderMultivariateData;
import com.disney.wdpro.recommender.services.model.MultivariateResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Landroid/app/Application;", "app", "", "init", "(Landroid/app/Application;)V", "trackBackPressedOnboarding", "()V", "trackBackPressedItinerary", "trackClosed", "Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;", "multivariateResponse", "trackABTest", "(Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;)V", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMultivariateData;", "recommenderMultivariateData", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMultivariateData;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class GlobalAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @Inject
    public GlobalAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    @NotNull
    protected final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final void init(@NotNull Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.analyticsHelper.a(app);
    }

    public final void trackABTest(@NotNull MultivariateResponse multivariateResponse) {
        Intrinsics.checkNotNullParameter(multivariateResponse, "multivariateResponse");
        this.analyticsHelper.b("ABTest", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("abtest", multivariateResponse.getName() + RecommenderConstants.COLON + multivariateResponse.getAnalyticsId() + RecommenderConstants.COLON + multivariateResponse.getId() + RecommenderConstants.COLON + multivariateResponse.getVariantId())}));
    }

    public final void trackBackPressedItinerary() {
        this.analyticsHelper.b("Back", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackBackPressedOnboarding() {
        this.analyticsHelper.b("Back", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackClosed() {
        this.analyticsHelper.b("Close", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackABTest(@NotNull RecommenderMultivariateData recommenderMultivariateData) {
        Intrinsics.checkNotNullParameter(recommenderMultivariateData, "recommenderMultivariateData");
        this.analyticsHelper.b("ABTest", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("abtest", recommenderMultivariateData.getName() + RecommenderConstants.COLON + recommenderMultivariateData.getAnalyticsId() + RecommenderConstants.COLON + recommenderMultivariateData.getId() + RecommenderConstants.COLON + recommenderMultivariateData.getVariantId())}));
    }
}
