package com.disney.wdpro.lambdareportinglib.repository.db;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sy.AnalyticEvent;
import sy.AnalyticEventBatchUpdate;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\rH'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000bH'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/repository/db/b;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lsy/a;", "analyticEvent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "c", "(Lsy/a;)J", "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "g", "(J)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batchID", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "d", "(Ljava/lang/String;)Ljava/util/List;", "eventID", "Lsy/c;", "uploadState", "a", "(JLsy/c;)V", "Lsy/b;", "batch", "f", "(Ljava/util/List;)V", "batchId", "e", "(Ljava/lang/String;)V", "b", "(Ljava/lang/String;Lsy/c;)V", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    void a(long eventID, @NotNull sy.c uploadState);

    void b(@NotNull String batchID, @NotNull sy.c uploadState);

    long c(@NotNull AnalyticEvent analyticEvent);

    @NotNull
    List<AnalyticEvent> d(@NotNull String batchID);

    void e(@NotNull String batchId);

    void f(@NotNull List<AnalyticEventBatchUpdate> batch);

    void g(long id);
}
