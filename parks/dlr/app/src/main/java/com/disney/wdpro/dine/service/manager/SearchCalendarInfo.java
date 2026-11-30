package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.model.DineSearchCalendarPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/SearchCalendarInfo;", "", "searchCalendarPresenter", "Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;", "searchRestaurantDates", "Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;", "<init>", "(Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;)V", "getSearchCalendarPresenter", "()Lcom/disney/wdpro/dine/model/DineSearchCalendarPresenter;", "getSearchRestaurantDates", "()Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchCalendarInfo {

    @NotNull
    private final DineSearchCalendarPresenter searchCalendarPresenter;

    @Nullable
    private final SearchRestaurantDates searchRestaurantDates;

    public SearchCalendarInfo(@NotNull DineSearchCalendarPresenter dineSearchCalendarPresenter, @Nullable SearchRestaurantDates searchRestaurantDates) {
        Intrinsics.checkNotNullParameter(dineSearchCalendarPresenter, "searchCalendarPresenter");
        this.searchCalendarPresenter = dineSearchCalendarPresenter;
        this.searchRestaurantDates = searchRestaurantDates;
    }

    @NotNull
    public final DineSearchCalendarPresenter getSearchCalendarPresenter() {
        return this.searchCalendarPresenter;
    }

    @Nullable
    public final SearchRestaurantDates getSearchRestaurantDates() {
        return this.searchRestaurantDates;
    }
}
