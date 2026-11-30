package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobal;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/managers/GlobalResourceManager;", "", "getDfmSection", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobal$DfmSection;", "key", "", "getHybridString", "getMinAppVersion", "isCmeReservationAvailabilityCalendarEnabled", "", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GlobalResourceManager {
    @Nullable
    CommerceGlobal.DfmSection getDfmSection(@NotNull String key);

    @NotNull
    String getHybridString(@NotNull String key);

    @NotNull
    String getMinAppVersion(@NotNull String key);

    boolean isCmeReservationAvailabilityCalendarEnabled();
}
