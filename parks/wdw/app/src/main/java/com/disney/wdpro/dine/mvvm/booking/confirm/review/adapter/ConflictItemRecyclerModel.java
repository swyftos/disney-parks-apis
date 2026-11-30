package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/adapter/ConflictItemRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", com.disney.wdpro.android.mdx.views.c.MESSAGE, "facilityName", "facilityImageUrl", "defaultIcon", "formattedStartDateTime", "mealPeriodName", "", "partySize", "numAddOns", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getViewType", "()I", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getFacilityName", "getFacilityImageUrl", "getDefaultIcon", "getFormattedStartDateTime", "getMealPeriodName", "I", "getPartySize", "getNumAddOns", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictItemRecyclerModel implements g {

    @Nullable
    private final String defaultIcon;

    @Nullable
    private final String facilityImageUrl;

    @NotNull
    private final String facilityName;

    @NotNull
    private final String formattedStartDateTime;

    @NotNull
    private final String mealPeriodName;

    @NotNull
    private final String message;
    private final int numAddOns;
    private final int partySize;

    public ConflictItemRecyclerModel(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, com.disney.wdpro.android.mdx.views.c.MESSAGE);
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        Intrinsics.checkNotNullParameter(str5, "formattedStartDateTime");
        Intrinsics.checkNotNullParameter(str6, "mealPeriodName");
        this.message = str;
        this.facilityName = str2;
        this.facilityImageUrl = str3;
        this.defaultIcon = str4;
        this.formattedStartDateTime = str5;
        this.mealPeriodName = str6;
        this.partySize = i;
        this.numAddOns = i2;
    }

    @Nullable
    public final String getDefaultIcon() {
        return this.defaultIcon;
    }

    @Nullable
    public final String getFacilityImageUrl() {
        return this.facilityImageUrl;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final String getFormattedStartDateTime() {
        return this.formattedStartDateTime;
    }

    @NotNull
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int getNumAddOns() {
        return this.numAddOns;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    public int getViewType() {
        return 400;
    }
}
