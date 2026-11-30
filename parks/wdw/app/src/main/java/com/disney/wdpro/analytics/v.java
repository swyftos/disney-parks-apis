package com.disney.wdpro.analytics;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/analytics/v;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/disney/wdpro/analytics/r;", "entry", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lcom/disney/wdpro/analytics/r;)V", ResidentOffersDataFactory.EMPTY_STRING, "tag", "remove", "(Ljava/lang/String;)V", ResidentOffersDataFactory.EMPTY_STRING, "additionalAttributes", "b", "(Ljava/lang/String;Ljava/util/Map;)V", ResidentOffersDataFactory.EMPTY_STRING, "readAll", "()Ljava/util/List;", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface v {
    void a(@NotNull PendingSpinnerEntry entry);

    void b(@NotNull String tag, @NotNull Map<String, ? extends Object> additionalAttributes);

    @NotNull
    List<PendingSpinnerEntry> readAll();

    void remove(@NotNull String tag);
}
