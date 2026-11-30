package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\tH'¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardsWriter;", "", "upsert", "", "item", "Lcom/disney/wdpro/support/dashboard/CardItem;", "delete", "id", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CardsWriter {
    void delete(@NotNull CardItem.Module id);

    void delete(@NotNull String id);

    void upsert(@NotNull CardItem item);
}
