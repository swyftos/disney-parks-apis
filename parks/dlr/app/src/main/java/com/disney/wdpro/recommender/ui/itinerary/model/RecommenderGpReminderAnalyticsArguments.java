package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpReminderAnalyticsArguments;", "", "cardType", "", "saleWindowTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getCardType", "()Ljava/lang/String;", "getSaleWindowTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderGpReminderAnalyticsArguments {
    public static final int $stable = 8;

    @NotNull
    private final String cardType;

    @Nullable
    private final LocalDateTime saleWindowTime;

    public RecommenderGpReminderAnalyticsArguments(@NotNull String str, @Nullable LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(str, "cardType");
        this.cardType = str;
        this.saleWindowTime = localDateTime;
    }

    public static /* synthetic */ RecommenderGpReminderAnalyticsArguments copy$default(RecommenderGpReminderAnalyticsArguments recommenderGpReminderAnalyticsArguments, String str, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderGpReminderAnalyticsArguments.cardType;
        }
        if ((i & 2) != 0) {
            localDateTime = recommenderGpReminderAnalyticsArguments.saleWindowTime;
        }
        return recommenderGpReminderAnalyticsArguments.copy(str, localDateTime);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getSaleWindowTime() {
        return this.saleWindowTime;
    }

    @NotNull
    public final RecommenderGpReminderAnalyticsArguments copy(@NotNull String cardType, @Nullable LocalDateTime saleWindowTime) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new RecommenderGpReminderAnalyticsArguments(cardType, saleWindowTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGpReminderAnalyticsArguments)) {
            return false;
        }
        RecommenderGpReminderAnalyticsArguments recommenderGpReminderAnalyticsArguments = (RecommenderGpReminderAnalyticsArguments) other;
        return Intrinsics.areEqual(this.cardType, recommenderGpReminderAnalyticsArguments.cardType) && Intrinsics.areEqual(this.saleWindowTime, recommenderGpReminderAnalyticsArguments.saleWindowTime);
    }

    @NotNull
    public final String getCardType() {
        return this.cardType;
    }

    @Nullable
    public final LocalDateTime getSaleWindowTime() {
        return this.saleWindowTime;
    }

    public int hashCode() {
        int iHashCode = this.cardType.hashCode() * 31;
        LocalDateTime localDateTime = this.saleWindowTime;
        return iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode());
    }

    @NotNull
    public String toString() {
        return "RecommenderGpReminderAnalyticsArguments(cardType=" + this.cardType + ", saleWindowTime=" + this.saleWindowTime + ")";
    }
}
