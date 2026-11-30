package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/MealPeriodModel;", "", "mealType", "", "schedule", CBDineDetailConstants.PRICE_RANGE, "experience", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMealType", "()Ljava/lang/String;", "setMealType", "(Ljava/lang/String;)V", "getSchedule", "getPriceRange", "getExperience", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MealPeriodModel {

    @NotNull
    private final String experience;

    @NotNull
    private String mealType;

    @NotNull
    private final String priceRange;

    @NotNull
    private final String schedule;

    public MealPeriodModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "mealType");
        Intrinsics.checkNotNullParameter(str2, "schedule");
        Intrinsics.checkNotNullParameter(str3, CBDineDetailConstants.PRICE_RANGE);
        Intrinsics.checkNotNullParameter(str4, "experience");
        this.mealType = str;
        this.schedule = str2;
        this.priceRange = str3;
        this.experience = str4;
    }

    @NotNull
    public final String getExperience() {
        return this.experience;
    }

    @NotNull
    public final String getMealType() {
        return this.mealType;
    }

    @NotNull
    public final String getPriceRange() {
        return this.priceRange;
    }

    @NotNull
    public final String getSchedule() {
        return this.schedule;
    }

    public final void setMealType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mealType = str;
    }
}
