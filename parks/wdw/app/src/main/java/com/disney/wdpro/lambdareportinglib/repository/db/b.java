package com.disney.wdpro.lambdareportinglib.repository.db;

import gz.AnalyticEvent;
import gz.AnalyticEventBatchUpdate;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\rH'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000bH'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/repository/db/b;", "", "Lgz/a;", "analyticEvent", "", "a", "(Lgz/a;)J", "id", "", "f", "(J)V", "", "batchID", "", "b", "(Ljava/lang/String;)Ljava/util/List;", "eventID", "Lgz/c;", "uploadState", "g", "(JLgz/c;)V", "Lgz/b;", "batch", "e", "(Ljava/util/List;)V", "batchId", "c", "(Ljava/lang/String;)V", "d", "(Ljava/lang/String;Lgz/c;)V", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    long a(@NotNull AnalyticEvent analyticEvent);

    @NotNull
    List<AnalyticEvent> b(@NotNull String batchID);

    void c(@NotNull String batchId);

    void d(@NotNull String batchID, @NotNull gz.c uploadState);

    void e(@NotNull List<AnalyticEventBatchUpdate> batch);

    void f(long id);

    void g(long eventID, @NotNull gz.c uploadState);
}
