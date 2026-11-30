package com.disney.wdpro.recommender.ui.model;

import com.disney.wdpro.recommender.core.analytics.RecommenderAnalyticsConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/UserAlertAnalyticsDataModel;", "", "parkName", "", "itineraryDate", "", "alertTitle", "alertMessage", "userAlertType", "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;)V", "getParkName", "()Ljava/lang/String;", "getItineraryDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAlertTitle", "getAlertMessage", "getUserAlertType", "()Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;)Lcom/disney/wdpro/recommender/ui/model/UserAlertAnalyticsDataModel;", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class UserAlertAnalyticsDataModel {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @Nullable
    private final Long itineraryDate;

    @NotNull
    private final String parkName;

    @NotNull
    private final RecommenderAnalyticsConstants.UserAlertType userAlertType;

    public UserAlertAnalyticsDataModel(@NotNull String str, @Nullable Long l, @NotNull String str2, @NotNull String str3, @NotNull RecommenderAnalyticsConstants.UserAlertType userAlertType) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "alertTitle");
        Intrinsics.checkNotNullParameter(str3, "alertMessage");
        Intrinsics.checkNotNullParameter(userAlertType, "userAlertType");
        this.parkName = str;
        this.itineraryDate = l;
        this.alertTitle = str2;
        this.alertMessage = str3;
        this.userAlertType = userAlertType;
    }

    public static /* synthetic */ UserAlertAnalyticsDataModel copy$default(UserAlertAnalyticsDataModel userAlertAnalyticsDataModel, String str, Long l, String str2, String str3, RecommenderAnalyticsConstants.UserAlertType userAlertType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userAlertAnalyticsDataModel.parkName;
        }
        if ((i & 2) != 0) {
            l = userAlertAnalyticsDataModel.itineraryDate;
        }
        if ((i & 4) != 0) {
            str2 = userAlertAnalyticsDataModel.alertTitle;
        }
        if ((i & 8) != 0) {
            str3 = userAlertAnalyticsDataModel.alertMessage;
        }
        if ((i & 16) != 0) {
            userAlertType = userAlertAnalyticsDataModel.userAlertType;
        }
        RecommenderAnalyticsConstants.UserAlertType userAlertType2 = userAlertType;
        String str4 = str2;
        return userAlertAnalyticsDataModel.copy(str, l, str4, str3, userAlertType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RecommenderAnalyticsConstants.UserAlertType getUserAlertType() {
        return this.userAlertType;
    }

    @NotNull
    public final UserAlertAnalyticsDataModel copy(@NotNull String parkName, @Nullable Long itineraryDate, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull RecommenderAnalyticsConstants.UserAlertType userAlertType) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(userAlertType, "userAlertType");
        return new UserAlertAnalyticsDataModel(parkName, itineraryDate, alertTitle, alertMessage, userAlertType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAlertAnalyticsDataModel)) {
            return false;
        }
        UserAlertAnalyticsDataModel userAlertAnalyticsDataModel = (UserAlertAnalyticsDataModel) other;
        return Intrinsics.areEqual(this.parkName, userAlertAnalyticsDataModel.parkName) && Intrinsics.areEqual(this.itineraryDate, userAlertAnalyticsDataModel.itineraryDate) && Intrinsics.areEqual(this.alertTitle, userAlertAnalyticsDataModel.alertTitle) && Intrinsics.areEqual(this.alertMessage, userAlertAnalyticsDataModel.alertMessage) && this.userAlertType == userAlertAnalyticsDataModel.userAlertType;
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @Nullable
    public final Long getItineraryDate() {
        return this.itineraryDate;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final RecommenderAnalyticsConstants.UserAlertType getUserAlertType() {
        return this.userAlertType;
    }

    public int hashCode() {
        int iHashCode = this.parkName.hashCode() * 31;
        Long l = this.itineraryDate;
        return ((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.alertTitle.hashCode()) * 31) + this.alertMessage.hashCode()) * 31) + this.userAlertType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserAlertAnalyticsDataModel(parkName=" + this.parkName + ", itineraryDate=" + this.itineraryDate + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ", userAlertType=" + this.userAlertType + ")";
    }
}
