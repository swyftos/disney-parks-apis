package com.disney.wdpro.dine.mvvm.conflict.adapter;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "", "dinePackageName", "", "facilityName", "facilityImageUrl", "defaultIcon", DineCrashHelper.DINE_RESERVATION_TIME, "mealType", "partySize", "", "numOfAddOns", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getDinePackageName", "()Ljava/lang/String;", "getFacilityName", "getFacilityImageUrl", "getDefaultIcon", "getTime", "getMealType", "getPartySize", "()I", "getNumOfAddOns", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictItemModel {

    @Nullable
    private final String defaultIcon;

    @Nullable
    private final String dinePackageName;

    @Nullable
    private final String facilityImageUrl;

    @NotNull
    private final String facilityName;

    @NotNull
    private final String mealType;
    private final int numOfAddOns;
    private final int partySize;

    @NotNull
    private final String time;

    public ConflictItemModel(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, int i, int i2) {
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        Intrinsics.checkNotNullParameter(str5, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(str6, "mealType");
        this.dinePackageName = str;
        this.facilityName = str2;
        this.facilityImageUrl = str3;
        this.defaultIcon = str4;
        this.time = str5;
        this.mealType = str6;
        this.partySize = i;
        this.numOfAddOns = i2;
    }

    @Nullable
    public final String getDefaultIcon() {
        return this.defaultIcon;
    }

    @Nullable
    public final String getDinePackageName() {
        return this.dinePackageName;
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
    public final String getMealType() {
        return this.mealType;
    }

    public final int getNumOfAddOns() {
        return this.numOfAddOns;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }
}
