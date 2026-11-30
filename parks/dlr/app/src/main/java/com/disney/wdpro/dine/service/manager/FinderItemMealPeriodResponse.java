package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.facility.model.MealPeriod;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/FinderItemMealPeriodResponse;", "", "Lro/x;", "finderItem", "Lcom/disney/wdpro/facility/model/MealPeriod;", "mealPeriod", "<init>", "(Lro/x;Lcom/disney/wdpro/facility/model/MealPeriod;)V", "Lro/x;", "getFinderItem", "()Lro/x;", "Lcom/disney/wdpro/facility/model/MealPeriod;", "getMealPeriod", "()Lcom/disney/wdpro/facility/model/MealPeriod;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FinderItemMealPeriodResponse {

    @Nullable
    private final x finderItem;

    @Nullable
    private final MealPeriod mealPeriod;

    public FinderItemMealPeriodResponse(@Nullable x xVar, @Nullable MealPeriod mealPeriod) {
        this.finderItem = xVar;
        this.mealPeriod = mealPeriod;
    }

    @Nullable
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    public final MealPeriod getMealPeriod() {
        return this.mealPeriod;
    }
}
