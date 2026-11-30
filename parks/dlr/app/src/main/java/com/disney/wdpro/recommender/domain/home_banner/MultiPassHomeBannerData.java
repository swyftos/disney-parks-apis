package com.disney.wdpro.recommender.domain.home_banner;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003$%&B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData;", "", "bookingState", "Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerBookingState;", "dateType", "Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerDateType;", "routeTo", "Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerRoute;", "productContentId", "", "dates", "", "<init>", "(Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerBookingState;Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerDateType;Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerRoute;Ljava/lang/String;Ljava/util/List;)V", "getBookingState", "()Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerBookingState;", "getDateType", "()Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerDateType;", "getRouteTo", "()Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerRoute;", "getProductContentId", "()Ljava/lang/String;", "getDates", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "MultiPassHomeBannerBookingState", "MultiPassHomeBannerDateType", "MultiPassHomeBannerRoute", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiPassHomeBannerData {
    public static final int $stable = 8;

    @Nullable
    private final MultiPassHomeBannerBookingState bookingState;

    @Nullable
    private final MultiPassHomeBannerDateType dateType;

    @NotNull
    private final List<String> dates;

    @Nullable
    private final String productContentId;

    @Nullable
    private final MultiPassHomeBannerRoute routeTo;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerBookingState;", "", "<init>", "(Ljava/lang/String;I)V", "FINISH_BOOKING_LL", "BOOK_LL_NOW", "SELECTIONS_SECURED", "BOOK_LL_AFTER_REDEEMING", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MultiPassHomeBannerBookingState {
        FINISH_BOOKING_LL,
        BOOK_LL_NOW,
        SELECTIONS_SECURED,
        BOOK_LL_AFTER_REDEEMING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MultiPassHomeBannerBookingState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerDateType;", "", "<init>", "(Ljava/lang/String;I)V", "MULTI_DAY", "SINGLE_DAY", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MultiPassHomeBannerDateType {
        MULTI_DAY,
        SINGLE_DAY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MultiPassHomeBannerDateType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData$MultiPassHomeBannerRoute;", "", "<init>", "(Ljava/lang/String;I)V", "VIEW_ALL", "BOOK_MORE", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MultiPassHomeBannerRoute {
        VIEW_ALL,
        BOOK_MORE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MultiPassHomeBannerRoute> getEntries() {
            return $ENTRIES;
        }
    }

    public MultiPassHomeBannerData(@Nullable MultiPassHomeBannerBookingState multiPassHomeBannerBookingState, @Nullable MultiPassHomeBannerDateType multiPassHomeBannerDateType, @Nullable MultiPassHomeBannerRoute multiPassHomeBannerRoute, @Nullable String str, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "dates");
        this.bookingState = multiPassHomeBannerBookingState;
        this.dateType = multiPassHomeBannerDateType;
        this.routeTo = multiPassHomeBannerRoute;
        this.productContentId = str;
        this.dates = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiPassHomeBannerData copy$default(MultiPassHomeBannerData multiPassHomeBannerData, MultiPassHomeBannerBookingState multiPassHomeBannerBookingState, MultiPassHomeBannerDateType multiPassHomeBannerDateType, MultiPassHomeBannerRoute multiPassHomeBannerRoute, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            multiPassHomeBannerBookingState = multiPassHomeBannerData.bookingState;
        }
        if ((i & 2) != 0) {
            multiPassHomeBannerDateType = multiPassHomeBannerData.dateType;
        }
        if ((i & 4) != 0) {
            multiPassHomeBannerRoute = multiPassHomeBannerData.routeTo;
        }
        if ((i & 8) != 0) {
            str = multiPassHomeBannerData.productContentId;
        }
        if ((i & 16) != 0) {
            list = multiPassHomeBannerData.dates;
        }
        List list2 = list;
        MultiPassHomeBannerRoute multiPassHomeBannerRoute2 = multiPassHomeBannerRoute;
        return multiPassHomeBannerData.copy(multiPassHomeBannerBookingState, multiPassHomeBannerDateType, multiPassHomeBannerRoute2, str, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MultiPassHomeBannerBookingState getBookingState() {
        return this.bookingState;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MultiPassHomeBannerDateType getDateType() {
        return this.dateType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MultiPassHomeBannerRoute getRouteTo() {
        return this.routeTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final List<String> component5() {
        return this.dates;
    }

    @NotNull
    public final MultiPassHomeBannerData copy(@Nullable MultiPassHomeBannerBookingState bookingState, @Nullable MultiPassHomeBannerDateType dateType, @Nullable MultiPassHomeBannerRoute routeTo, @Nullable String productContentId, @NotNull List<String> dates) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        return new MultiPassHomeBannerData(bookingState, dateType, routeTo, productContentId, dates);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPassHomeBannerData)) {
            return false;
        }
        MultiPassHomeBannerData multiPassHomeBannerData = (MultiPassHomeBannerData) other;
        return this.bookingState == multiPassHomeBannerData.bookingState && this.dateType == multiPassHomeBannerData.dateType && this.routeTo == multiPassHomeBannerData.routeTo && Intrinsics.areEqual(this.productContentId, multiPassHomeBannerData.productContentId) && Intrinsics.areEqual(this.dates, multiPassHomeBannerData.dates);
    }

    @Nullable
    public final MultiPassHomeBannerBookingState getBookingState() {
        return this.bookingState;
    }

    @Nullable
    public final MultiPassHomeBannerDateType getDateType() {
        return this.dateType;
    }

    @NotNull
    public final List<String> getDates() {
        return this.dates;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final MultiPassHomeBannerRoute getRouteTo() {
        return this.routeTo;
    }

    public int hashCode() {
        MultiPassHomeBannerBookingState multiPassHomeBannerBookingState = this.bookingState;
        int iHashCode = (multiPassHomeBannerBookingState == null ? 0 : multiPassHomeBannerBookingState.hashCode()) * 31;
        MultiPassHomeBannerDateType multiPassHomeBannerDateType = this.dateType;
        int iHashCode2 = (iHashCode + (multiPassHomeBannerDateType == null ? 0 : multiPassHomeBannerDateType.hashCode())) * 31;
        MultiPassHomeBannerRoute multiPassHomeBannerRoute = this.routeTo;
        int iHashCode3 = (iHashCode2 + (multiPassHomeBannerRoute == null ? 0 : multiPassHomeBannerRoute.hashCode())) * 31;
        String str = this.productContentId;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.dates.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiPassHomeBannerData(bookingState=" + this.bookingState + ", dateType=" + this.dateType + ", routeTo=" + this.routeTo + ", productContentId=" + this.productContentId + ", dates=" + this.dates + ")";
    }
}
