package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchaseMultiPassDocIDUseCase;", "", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "", "", "listOfDays", "", "earliestDayIsDayOf", "(Ljava/util/List;)Z", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "homeBannerResponse", "invoke", "(Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGetPostPurchaseMultiPassDocIDUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGetPostPurchaseMultiPassDocIDUseCase.kt\ncom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchaseMultiPassDocIDUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1563#2:157\n1634#2,3:158\n*S KotlinDebug\n*F\n+ 1 RecommenderGetPostPurchaseMultiPassDocIDUseCase.kt\ncom/disney/wdpro/recommender/domain/home_banner/RecommenderGetPostPurchaseMultiPassDocIDUseCase\n*L\n126#1:157\n126#1:158,3\n*E\n"})
public final class RecommenderGetPostPurchaseMultiPassDocIDUseCase {

    @NotNull
    private static final String MULTI_DAY_FUTURE_FINISH_BOOKING_LL = "mp-multi-day-future-finish-booking";

    @NotNull
    private static final String MULTI_DAY_FUTURE_SELECTIONS_SECURED = "mp-multi-day-future-booked";

    @NotNull
    private static final String MULTI_DAY_OF_BOOK_ANOTHER = "mp-day-of-book-another";

    @NotNull
    private static final String MULTI_DAY_OF_OFFSITE = "mp-day-of-offsite";

    @NotNull
    private static final String MULTI_DAY_TODAY_BOOKED = "mp-multi-day-today-booked";

    @NotNull
    private static final String MULTI_DAY_TODAY_BOOK_LL_AFTER_REDEEMING = "mp-multi-day-today-book-after-redeeming";

    @NotNull
    private static final String MULTI_DAY_TODAY_BOOK_LL_NOW = "mp-multi-day-today-book-now";

    @NotNull
    private static final String MULTI_DAY_TODAY_FINISH_BOOKING = "mp-multi-day-today-finish-booking";

    @NotNull
    private static final String SINGLE_DAY_BOOK_AFTER_REDEEMING = "mp-single-day-today-book-after-redeeming";

    @NotNull
    private static final String SINGLE_DAY_BOOK_NOW = "mp-single-day-today-book-now";

    @NotNull
    private static final String SINGLE_DAY_FINISH_BOOKING_LL = "mp-single-day-future-multiple-products-finish-booking";

    @NotNull
    private static final String SINGLE_DAY_ONE_PRODUCT_FINISH_BOOKING_LL = "mp-single-day-future-one-product-book-finish-booking";

    @NotNull
    private static final String SINGLE_DAY_ONE_PRODUCT_SELECTIONS_SECURED = "mp-single-day-future-one-product-booked";

    @NotNull
    private static final String SINGLE_DAY_SELECTIONS_SECURED = "mp-single-day-future-multiple-products-booked";

    @NotNull
    private static final String SINGLE_DAY_TODAY_BOOK_ANOTHER = "mp-single-day-today-booked";

    @NotNull
    private static final String SINGLE_DAY_TODAY_FINISH_BOOKING = "mp-single-day-today-finish-booking";

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState.values().length];
            try {
                iArr[LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState.PURCHASED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState.PURCHASED_IN_PARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MultiPassHomeBannerData.MultiPassHomeBannerBookingState.values().length];
            try {
                iArr2[MultiPassHomeBannerData.MultiPassHomeBannerBookingState.FINISH_BOOKING_LL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[MultiPassHomeBannerData.MultiPassHomeBannerBookingState.BOOK_LL_NOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MultiPassHomeBannerData.MultiPassHomeBannerBookingState.SELECTIONS_SECURED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MultiPassHomeBannerData.MultiPassHomeBannerBookingState.BOOK_LL_AFTER_REDEEMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MultiPassHomeBannerData.MultiPassHomeBannerDateType.values().length];
            try {
                iArr3[MultiPassHomeBannerData.MultiPassHomeBannerDateType.MULTI_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[MultiPassHomeBannerData.MultiPassHomeBannerDateType.SINGLE_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Inject
    public RecommenderGetPostPurchaseMultiPassDocIDUseCase(@NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    private final boolean earliestDayIsDayOf(List<String> listOfDays) {
        List<String> list = listOfDays;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.dateTimeUtils.parseServerDate((String) it.next(), "yyyy-MM-dd"));
        }
        Date date = (Date) CollectionsKt.minOrNull(arrayList);
        if (date != null) {
            return this.time.L(date.getTime());
        }
        return false;
    }

    @Nullable
    public final String invoke(@Nullable RecommenderMultiPassHomeBannerDisplayData homeBannerResponse) {
        int i;
        MultiPassHomeBannerData multiPassHomeBannerDisplayData;
        MultiPassHomeBannerData multiPassHomeBannerDisplayData2;
        MultiPassHomeBannerData multiPassHomeBannerDisplayData3;
        MultiPassHomeBannerData multiPassHomeBannerDisplayData4;
        List<String> dates;
        LegacyHomeBannerDisplayData legacyHomeBannerDisplayData;
        if (this.parkAppConfiguration.isDLR()) {
            LegacyHomeBannerDisplayData.LegacyHomeBannerBookingState state = (homeBannerResponse == null || (legacyHomeBannerDisplayData = homeBannerResponse.getLegacyHomeBannerDisplayData()) == null) ? null : legacyHomeBannerDisplayData.getState();
            i = state != null ? WhenMappings.$EnumSwitchMapping$0[state.ordinal()] : -1;
            if (i == 1) {
                return MULTI_DAY_OF_OFFSITE;
            }
            if (i != 2) {
                return null;
            }
            return MULTI_DAY_OF_BOOK_ANOTHER;
        }
        boolean zEarliestDayIsDayOf = (homeBannerResponse == null || (multiPassHomeBannerDisplayData4 = homeBannerResponse.getMultiPassHomeBannerDisplayData()) == null || (dates = multiPassHomeBannerDisplayData4.getDates()) == null) ? false : earliestDayIsDayOf(dates);
        MultiPassHomeBannerData.MultiPassHomeBannerDateType dateType = (homeBannerResponse == null || (multiPassHomeBannerDisplayData3 = homeBannerResponse.getMultiPassHomeBannerDisplayData()) == null) ? null : multiPassHomeBannerDisplayData3.getDateType();
        MultiPassHomeBannerData.MultiPassHomeBannerBookingState bookingState = (homeBannerResponse == null || (multiPassHomeBannerDisplayData2 = homeBannerResponse.getMultiPassHomeBannerDisplayData()) == null) ? null : multiPassHomeBannerDisplayData2.getBookingState();
        boolean zAreEqual = Intrinsics.areEqual((homeBannerResponse == null || (multiPassHomeBannerDisplayData = homeBannerResponse.getMultiPassHomeBannerDisplayData()) == null) ? null : multiPassHomeBannerDisplayData.getProductContentId(), "MULTI_PARKS");
        int i2 = dateType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[dateType.ordinal()];
        if (i2 == 1) {
            i = bookingState != null ? WhenMappings.$EnumSwitchMapping$1[bookingState.ordinal()] : -1;
            if (i == 1) {
                return zEarliestDayIsDayOf ? MULTI_DAY_TODAY_FINISH_BOOKING : MULTI_DAY_FUTURE_FINISH_BOOKING_LL;
            }
            if (i == 2) {
                return MULTI_DAY_TODAY_BOOK_LL_NOW;
            }
            if (i == 3) {
                return zEarliestDayIsDayOf ? MULTI_DAY_TODAY_BOOKED : MULTI_DAY_FUTURE_SELECTIONS_SECURED;
            }
            if (i != 4) {
                return null;
            }
            return MULTI_DAY_TODAY_BOOK_LL_AFTER_REDEEMING;
        }
        if (i2 != 2) {
            return null;
        }
        i = bookingState != null ? WhenMappings.$EnumSwitchMapping$1[bookingState.ordinal()] : -1;
        if (i == 1) {
            if (zEarliestDayIsDayOf) {
                return SINGLE_DAY_TODAY_FINISH_BOOKING;
            }
            return zAreEqual ? SINGLE_DAY_FINISH_BOOKING_LL : SINGLE_DAY_ONE_PRODUCT_FINISH_BOOKING_LL;
        }
        if (i == 2) {
            return SINGLE_DAY_BOOK_NOW;
        }
        if (i != 3) {
            if (i != 4) {
                return null;
            }
            return SINGLE_DAY_BOOK_AFTER_REDEEMING;
        }
        if (zEarliestDayIsDayOf) {
            return SINGLE_DAY_TODAY_BOOK_ANOTHER;
        }
        return zAreEqual ? SINGLE_DAY_SELECTIONS_SECURED : SINGLE_DAY_ONE_PRODUCT_SELECTIONS_SECURED;
    }
}
