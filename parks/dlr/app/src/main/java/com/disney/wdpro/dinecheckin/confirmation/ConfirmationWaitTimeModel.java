package com.disney.wdpro.dinecheckin.confirmation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationWaitTimeModel;", "", "dividerIcon", "", "facilityName", "facilityLocation", "waitTime", "Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationTimeModelWrapper;", "viewMenuCta", "walkUpMealPeriodWarning", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationTimeModelWrapper;Ljava/lang/String;Ljava/lang/String;)V", "getDividerIcon", "()Ljava/lang/String;", "getFacilityName", "getFacilityLocation", "getWaitTime", "()Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationTimeModelWrapper;", "getViewMenuCta", "getWalkUpMealPeriodWarning", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ConfirmationWaitTimeModel {
    public static final int $stable = 8;

    @NotNull
    private final String dividerIcon;

    @NotNull
    private final String facilityLocation;

    @NotNull
    private final String facilityName;

    @Nullable
    private final String viewMenuCta;

    @NotNull
    private final ConfirmationTimeModelWrapper waitTime;

    @Nullable
    private final String walkUpMealPeriodWarning;

    public ConfirmationWaitTimeModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ConfirmationTimeModelWrapper confirmationTimeModelWrapper, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "dividerIcon");
        Intrinsics.checkNotNullParameter(str2, "facilityName");
        Intrinsics.checkNotNullParameter(str3, "facilityLocation");
        Intrinsics.checkNotNullParameter(confirmationTimeModelWrapper, "waitTime");
        this.dividerIcon = str;
        this.facilityName = str2;
        this.facilityLocation = str3;
        this.waitTime = confirmationTimeModelWrapper;
        this.viewMenuCta = str4;
        this.walkUpMealPeriodWarning = str5;
    }

    public static /* synthetic */ ConfirmationWaitTimeModel copy$default(ConfirmationWaitTimeModel confirmationWaitTimeModel, String str, String str2, String str3, ConfirmationTimeModelWrapper confirmationTimeModelWrapper, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = confirmationWaitTimeModel.dividerIcon;
        }
        if ((i & 2) != 0) {
            str2 = confirmationWaitTimeModel.facilityName;
        }
        if ((i & 4) != 0) {
            str3 = confirmationWaitTimeModel.facilityLocation;
        }
        if ((i & 8) != 0) {
            confirmationTimeModelWrapper = confirmationWaitTimeModel.waitTime;
        }
        if ((i & 16) != 0) {
            str4 = confirmationWaitTimeModel.viewMenuCta;
        }
        if ((i & 32) != 0) {
            str5 = confirmationWaitTimeModel.walkUpMealPeriodWarning;
        }
        String str6 = str4;
        String str7 = str5;
        return confirmationWaitTimeModel.copy(str, str2, str3, confirmationTimeModelWrapper, str6, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDividerIcon() {
        return this.dividerIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityLocation() {
        return this.facilityLocation;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ConfirmationTimeModelWrapper getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getViewMenuCta() {
        return this.viewMenuCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWalkUpMealPeriodWarning() {
        return this.walkUpMealPeriodWarning;
    }

    @NotNull
    public final ConfirmationWaitTimeModel copy(@NotNull String dividerIcon, @NotNull String facilityName, @NotNull String facilityLocation, @NotNull ConfirmationTimeModelWrapper waitTime, @Nullable String viewMenuCta, @Nullable String walkUpMealPeriodWarning) {
        Intrinsics.checkNotNullParameter(dividerIcon, "dividerIcon");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityLocation, "facilityLocation");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        return new ConfirmationWaitTimeModel(dividerIcon, facilityName, facilityLocation, waitTime, viewMenuCta, walkUpMealPeriodWarning);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmationWaitTimeModel)) {
            return false;
        }
        ConfirmationWaitTimeModel confirmationWaitTimeModel = (ConfirmationWaitTimeModel) other;
        return Intrinsics.areEqual(this.dividerIcon, confirmationWaitTimeModel.dividerIcon) && Intrinsics.areEqual(this.facilityName, confirmationWaitTimeModel.facilityName) && Intrinsics.areEqual(this.facilityLocation, confirmationWaitTimeModel.facilityLocation) && Intrinsics.areEqual(this.waitTime, confirmationWaitTimeModel.waitTime) && Intrinsics.areEqual(this.viewMenuCta, confirmationWaitTimeModel.viewMenuCta) && Intrinsics.areEqual(this.walkUpMealPeriodWarning, confirmationWaitTimeModel.walkUpMealPeriodWarning);
    }

    @NotNull
    public final String getDividerIcon() {
        return this.dividerIcon;
    }

    @NotNull
    public final String getFacilityLocation() {
        return this.facilityLocation;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final String getViewMenuCta() {
        return this.viewMenuCta;
    }

    @NotNull
    public final ConfirmationTimeModelWrapper getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    public final String getWalkUpMealPeriodWarning() {
        return this.walkUpMealPeriodWarning;
    }

    public int hashCode() {
        int iHashCode = ((((((this.dividerIcon.hashCode() * 31) + this.facilityName.hashCode()) * 31) + this.facilityLocation.hashCode()) * 31) + this.waitTime.hashCode()) * 31;
        String str = this.viewMenuCta;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.walkUpMealPeriodWarning;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfirmationWaitTimeModel(dividerIcon=" + this.dividerIcon + ", facilityName=" + this.facilityName + ", facilityLocation=" + this.facilityLocation + ", waitTime=" + this.waitTime + ", viewMenuCta=" + this.viewMenuCta + ", walkUpMealPeriodWarning=" + this.walkUpMealPeriodWarning + ")";
    }
}
