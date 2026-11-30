package com.disney.wdpro.secommerce.ui.manager;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/secommerce/ui/manager/CBCommerceSpecialEventsManager;", "", "getLandingString", "", "key", "getLoadingString", "getAffiliationString", "getBrickString", "getConfigString", "getConfigCalendarString", "getErrorString", "se-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CBCommerceSpecialEventsManager {
    @NotNull
    String getAffiliationString(@NotNull String key);

    @NotNull
    String getBrickString(@NotNull String key);

    @NotNull
    String getConfigCalendarString(@NotNull String key);

    @NotNull
    String getConfigString(@NotNull String key);

    @NotNull
    String getErrorString(@NotNull String key);

    @NotNull
    String getLandingString(@NotNull String key);

    @NotNull
    String getLoadingString(@NotNull String key);
}
