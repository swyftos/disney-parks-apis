package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\rHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0015HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0017HÆ\u0003Jy\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006B"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainData;", "", "checkInReservation", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;", "checkInAddress", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;", "checkInCreditCard", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInCreditCard;", "checkInPinData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPinData;", "checkInResortMessagingData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInResortMessagingData;", "checkInArrivalTime", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArrivalTimeData;", "checkInOptionals", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInOptionals;", "checkInMainScreenCopies", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;", "checkInMainScreenCardsCopies", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;", OlciNewRelicUtils.CHECK_IN_SOURCE, "", "analyticsData", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInCreditCard;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPinData;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInResortMessagingData;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArrivalTimeData;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInOptionals;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "getCheckInReservation", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;", "getCheckInAddress", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;", "getCheckInCreditCard", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInCreditCard;", "getCheckInPinData", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPinData;", "getCheckInResortMessagingData", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInResortMessagingData;", "getCheckInArrivalTime", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArrivalTimeData;", "getCheckInOptionals", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInOptionals;", "getCheckInMainScreenCopies", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCopies;", "getCheckInMainScreenCardsCopies", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;", "getCheckInSource", "()Ljava/lang/String;", "getAnalyticsData", "()Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInMainData {
    public static final int $stable = 8;

    @Nullable
    private final AnalyticsData analyticsData;

    @NotNull
    private final CheckInAddress checkInAddress;

    @NotNull
    private final CheckInArrivalTimeData checkInArrivalTime;

    @NotNull
    private final CheckInCreditCard checkInCreditCard;

    @NotNull
    private final CheckInMainScreenCardsCopies checkInMainScreenCardsCopies;

    @NotNull
    private final CheckInMainScreenCopies checkInMainScreenCopies;

    @NotNull
    private final CheckInOptionals checkInOptionals;

    @NotNull
    private final CheckInPinData checkInPinData;

    @NotNull
    private final CheckInReservation checkInReservation;

    @NotNull
    private final CheckInResortMessagingData checkInResortMessagingData;

    @NotNull
    private final String checkInSource;

    public CheckInMainData(@NotNull CheckInReservation checkInReservation, @NotNull CheckInAddress checkInAddress, @NotNull CheckInCreditCard checkInCreditCard, @NotNull CheckInPinData checkInPinData, @NotNull CheckInResortMessagingData checkInResortMessagingData, @NotNull CheckInArrivalTimeData checkInArrivalTimeData, @NotNull CheckInOptionals checkInOptionals, @NotNull CheckInMainScreenCopies checkInMainScreenCopies, @NotNull CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, @NotNull String str, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(checkInReservation, "checkInReservation");
        Intrinsics.checkNotNullParameter(checkInAddress, "checkInAddress");
        Intrinsics.checkNotNullParameter(checkInCreditCard, "checkInCreditCard");
        Intrinsics.checkNotNullParameter(checkInPinData, "checkInPinData");
        Intrinsics.checkNotNullParameter(checkInResortMessagingData, "checkInResortMessagingData");
        Intrinsics.checkNotNullParameter(checkInArrivalTimeData, "checkInArrivalTime");
        Intrinsics.checkNotNullParameter(checkInOptionals, "checkInOptionals");
        Intrinsics.checkNotNullParameter(checkInMainScreenCopies, "checkInMainScreenCopies");
        Intrinsics.checkNotNullParameter(checkInMainScreenCardsCopies, "checkInMainScreenCardsCopies");
        Intrinsics.checkNotNullParameter(str, OlciNewRelicUtils.CHECK_IN_SOURCE);
        this.checkInReservation = checkInReservation;
        this.checkInAddress = checkInAddress;
        this.checkInCreditCard = checkInCreditCard;
        this.checkInPinData = checkInPinData;
        this.checkInResortMessagingData = checkInResortMessagingData;
        this.checkInArrivalTime = checkInArrivalTimeData;
        this.checkInOptionals = checkInOptionals;
        this.checkInMainScreenCopies = checkInMainScreenCopies;
        this.checkInMainScreenCardsCopies = checkInMainScreenCardsCopies;
        this.checkInSource = str;
        this.analyticsData = analyticsData;
    }

    public static /* synthetic */ CheckInMainData copy$default(CheckInMainData checkInMainData, CheckInReservation checkInReservation, CheckInAddress checkInAddress, CheckInCreditCard checkInCreditCard, CheckInPinData checkInPinData, CheckInResortMessagingData checkInResortMessagingData, CheckInArrivalTimeData checkInArrivalTimeData, CheckInOptionals checkInOptionals, CheckInMainScreenCopies checkInMainScreenCopies, CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, String str, AnalyticsData analyticsData, int i, Object obj) {
        if ((i & 1) != 0) {
            checkInReservation = checkInMainData.checkInReservation;
        }
        if ((i & 2) != 0) {
            checkInAddress = checkInMainData.checkInAddress;
        }
        if ((i & 4) != 0) {
            checkInCreditCard = checkInMainData.checkInCreditCard;
        }
        if ((i & 8) != 0) {
            checkInPinData = checkInMainData.checkInPinData;
        }
        if ((i & 16) != 0) {
            checkInResortMessagingData = checkInMainData.checkInResortMessagingData;
        }
        if ((i & 32) != 0) {
            checkInArrivalTimeData = checkInMainData.checkInArrivalTime;
        }
        if ((i & 64) != 0) {
            checkInOptionals = checkInMainData.checkInOptionals;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            checkInMainScreenCopies = checkInMainData.checkInMainScreenCopies;
        }
        if ((i & 256) != 0) {
            checkInMainScreenCardsCopies = checkInMainData.checkInMainScreenCardsCopies;
        }
        if ((i & 512) != 0) {
            str = checkInMainData.checkInSource;
        }
        if ((i & 1024) != 0) {
            analyticsData = checkInMainData.analyticsData;
        }
        String str2 = str;
        AnalyticsData analyticsData2 = analyticsData;
        CheckInMainScreenCopies checkInMainScreenCopies2 = checkInMainScreenCopies;
        CheckInMainScreenCardsCopies checkInMainScreenCardsCopies2 = checkInMainScreenCardsCopies;
        CheckInArrivalTimeData checkInArrivalTimeData2 = checkInArrivalTimeData;
        CheckInOptionals checkInOptionals2 = checkInOptionals;
        CheckInResortMessagingData checkInResortMessagingData2 = checkInResortMessagingData;
        CheckInCreditCard checkInCreditCard2 = checkInCreditCard;
        return checkInMainData.copy(checkInReservation, checkInAddress, checkInCreditCard2, checkInPinData, checkInResortMessagingData2, checkInArrivalTimeData2, checkInOptionals2, checkInMainScreenCopies2, checkInMainScreenCardsCopies2, str2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CheckInReservation getCheckInReservation() {
        return this.checkInReservation;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCheckInSource() {
        return this.checkInSource;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CheckInAddress getCheckInAddress() {
        return this.checkInAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CheckInCreditCard getCheckInCreditCard() {
        return this.checkInCreditCard;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CheckInPinData getCheckInPinData() {
        return this.checkInPinData;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CheckInResortMessagingData getCheckInResortMessagingData() {
        return this.checkInResortMessagingData;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CheckInArrivalTimeData getCheckInArrivalTime() {
        return this.checkInArrivalTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CheckInOptionals getCheckInOptionals() {
        return this.checkInOptionals;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CheckInMainScreenCopies getCheckInMainScreenCopies() {
        return this.checkInMainScreenCopies;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CheckInMainScreenCardsCopies getCheckInMainScreenCardsCopies() {
        return this.checkInMainScreenCardsCopies;
    }

    @NotNull
    public final CheckInMainData copy(@NotNull CheckInReservation checkInReservation, @NotNull CheckInAddress checkInAddress, @NotNull CheckInCreditCard checkInCreditCard, @NotNull CheckInPinData checkInPinData, @NotNull CheckInResortMessagingData checkInResortMessagingData, @NotNull CheckInArrivalTimeData checkInArrivalTime, @NotNull CheckInOptionals checkInOptionals, @NotNull CheckInMainScreenCopies checkInMainScreenCopies, @NotNull CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, @NotNull String checkInSource, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(checkInReservation, "checkInReservation");
        Intrinsics.checkNotNullParameter(checkInAddress, "checkInAddress");
        Intrinsics.checkNotNullParameter(checkInCreditCard, "checkInCreditCard");
        Intrinsics.checkNotNullParameter(checkInPinData, "checkInPinData");
        Intrinsics.checkNotNullParameter(checkInResortMessagingData, "checkInResortMessagingData");
        Intrinsics.checkNotNullParameter(checkInArrivalTime, "checkInArrivalTime");
        Intrinsics.checkNotNullParameter(checkInOptionals, "checkInOptionals");
        Intrinsics.checkNotNullParameter(checkInMainScreenCopies, "checkInMainScreenCopies");
        Intrinsics.checkNotNullParameter(checkInMainScreenCardsCopies, "checkInMainScreenCardsCopies");
        Intrinsics.checkNotNullParameter(checkInSource, OlciNewRelicUtils.CHECK_IN_SOURCE);
        return new CheckInMainData(checkInReservation, checkInAddress, checkInCreditCard, checkInPinData, checkInResortMessagingData, checkInArrivalTime, checkInOptionals, checkInMainScreenCopies, checkInMainScreenCardsCopies, checkInSource, analyticsData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInMainData)) {
            return false;
        }
        CheckInMainData checkInMainData = (CheckInMainData) other;
        return Intrinsics.areEqual(this.checkInReservation, checkInMainData.checkInReservation) && Intrinsics.areEqual(this.checkInAddress, checkInMainData.checkInAddress) && Intrinsics.areEqual(this.checkInCreditCard, checkInMainData.checkInCreditCard) && Intrinsics.areEqual(this.checkInPinData, checkInMainData.checkInPinData) && Intrinsics.areEqual(this.checkInResortMessagingData, checkInMainData.checkInResortMessagingData) && Intrinsics.areEqual(this.checkInArrivalTime, checkInMainData.checkInArrivalTime) && Intrinsics.areEqual(this.checkInOptionals, checkInMainData.checkInOptionals) && Intrinsics.areEqual(this.checkInMainScreenCopies, checkInMainData.checkInMainScreenCopies) && Intrinsics.areEqual(this.checkInMainScreenCardsCopies, checkInMainData.checkInMainScreenCardsCopies) && Intrinsics.areEqual(this.checkInSource, checkInMainData.checkInSource) && Intrinsics.areEqual(this.analyticsData, checkInMainData.analyticsData);
    }

    @Nullable
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final CheckInAddress getCheckInAddress() {
        return this.checkInAddress;
    }

    @NotNull
    public final CheckInArrivalTimeData getCheckInArrivalTime() {
        return this.checkInArrivalTime;
    }

    @NotNull
    public final CheckInCreditCard getCheckInCreditCard() {
        return this.checkInCreditCard;
    }

    @NotNull
    public final CheckInMainScreenCardsCopies getCheckInMainScreenCardsCopies() {
        return this.checkInMainScreenCardsCopies;
    }

    @NotNull
    public final CheckInMainScreenCopies getCheckInMainScreenCopies() {
        return this.checkInMainScreenCopies;
    }

    @NotNull
    public final CheckInOptionals getCheckInOptionals() {
        return this.checkInOptionals;
    }

    @NotNull
    public final CheckInPinData getCheckInPinData() {
        return this.checkInPinData;
    }

    @NotNull
    public final CheckInReservation getCheckInReservation() {
        return this.checkInReservation;
    }

    @NotNull
    public final CheckInResortMessagingData getCheckInResortMessagingData() {
        return this.checkInResortMessagingData;
    }

    @NotNull
    public final String getCheckInSource() {
        return this.checkInSource;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.checkInReservation.hashCode() * 31) + this.checkInAddress.hashCode()) * 31) + this.checkInCreditCard.hashCode()) * 31) + this.checkInPinData.hashCode()) * 31) + this.checkInResortMessagingData.hashCode()) * 31) + this.checkInArrivalTime.hashCode()) * 31) + this.checkInOptionals.hashCode()) * 31) + this.checkInMainScreenCopies.hashCode()) * 31) + this.checkInMainScreenCardsCopies.hashCode()) * 31) + this.checkInSource.hashCode()) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    @NotNull
    public String toString() {
        return "CheckInMainData(checkInReservation=" + this.checkInReservation + ", checkInAddress=" + this.checkInAddress + ", checkInCreditCard=" + this.checkInCreditCard + ", checkInPinData=" + this.checkInPinData + ", checkInResortMessagingData=" + this.checkInResortMessagingData + ", checkInArrivalTime=" + this.checkInArrivalTime + ", checkInOptionals=" + this.checkInOptionals + ", checkInMainScreenCopies=" + this.checkInMainScreenCopies + ", checkInMainScreenCardsCopies=" + this.checkInMainScreenCardsCopies + ", checkInSource=" + this.checkInSource + ", analyticsData=" + this.analyticsData + ")";
    }
}
