package com.disney.wdpro.dine.service.manager;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/SearchRestaurantDates;", "", "", "Ln70/e;", "openDates", "closedDates", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Ljava/util/List;", "getOpenDates", "()Ljava/util/List;", "getClosedDates", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchRestaurantDates {

    @NotNull
    private final List<n70.e> closedDates;

    @NotNull
    private final List<n70.e> openDates;

    public SearchRestaurantDates(@NotNull List<? extends n70.e> list, @NotNull List<? extends n70.e> list2) {
        Intrinsics.checkNotNullParameter(list, "openDates");
        Intrinsics.checkNotNullParameter(list2, "closedDates");
        this.openDates = list;
        this.closedDates = list2;
    }

    @NotNull
    public final List<n70.e> getClosedDates() {
        return this.closedDates;
    }

    @NotNull
    public final List<n70.e> getOpenDates() {
        return this.openDates;
    }
}
