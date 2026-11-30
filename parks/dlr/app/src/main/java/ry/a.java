package ry;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.lambdareportinglib.repository.db.AnalyticsDatabase;
import com.disney.wdpro.photopass.services.apiclient.lambdareporting.LambdaReportingApiClient;
import com.disney.wdpro.photopass.services.model.lambdareporting.AnalyticsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.AnalyticEvent;
import sy.AnalyticEventBatchUpdate;
import sy.c;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\"2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&¨\u0006'"}, d2 = {"Lry/a;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "analyticsDatabase", "Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;", "apiClient", "<init>", "(Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "payload", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "d", "(Ljava/lang/String;)J", "eventId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "b", "(J)V", "batchId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lsy/a;", "c", "(Ljava/lang/String;)Ljava/util/List;", "Lsy/c;", "uploadState", "h", "(JLsy/c;)V", "Lsy/b;", "batch", "g", "(Ljava/util/List;)V", "a", "(Ljava/lang/String;)V", "f", "(Ljava/lang/String;Lsy/c;)V", "Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "e", "(Ljava/util/List;)Lcom/disney/wdpro/photopass/services/model/lambdareporting/AnalyticsResponse;", "Lcom/disney/wdpro/lambdareportinglib/repository/db/AnalyticsDatabase;", "Lcom/disney/wdpro/photopass/services/apiclient/lambdareporting/LambdaReportingApiClient;", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final AnalyticsDatabase analyticsDatabase;

    @NotNull
    private final LambdaReportingApiClient apiClient;

    public a(@NotNull AnalyticsDatabase analyticsDatabase, @NotNull LambdaReportingApiClient lambdaReportingApiClient) {
        Intrinsics.checkNotNullParameter(analyticsDatabase, "analyticsDatabase");
        Intrinsics.checkNotNullParameter(lambdaReportingApiClient, "apiClient");
        this.analyticsDatabase = analyticsDatabase;
        this.apiClient = lambdaReportingApiClient;
    }

    public final void a(@NotNull String batchId) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        this.analyticsDatabase.g().e(batchId);
    }

    public final void b(long eventId) {
        this.analyticsDatabase.g().g(eventId);
    }

    @NotNull
    public final List<AnalyticEvent> c(@NotNull String batchId) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        return this.analyticsDatabase.g().d(batchId);
    }

    public final long d(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return this.analyticsDatabase.g().c(new AnalyticEvent(0L, System.currentTimeMillis(), "NO_BATCH_ID", c.PENDING, payload, 1, null));
    }

    @NotNull
    public final AnalyticsResponse e(@NotNull List<String> payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return this.apiClient.sendAnalytics(payload);
    }

    public final void f(@NotNull String batchId, @NotNull c uploadState) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        Intrinsics.checkNotNullParameter(uploadState, "uploadState");
        this.analyticsDatabase.g().b(batchId, uploadState);
    }

    public final void g(@NotNull List<AnalyticEventBatchUpdate> batch) {
        Intrinsics.checkNotNullParameter(batch, "batch");
        this.analyticsDatabase.g().f(batch);
    }

    public final void h(long eventId, @NotNull c uploadState) {
        Intrinsics.checkNotNullParameter(uploadState, "uploadState");
        this.analyticsDatabase.g().a(eventId, uploadState);
    }
}
