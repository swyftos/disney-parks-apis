package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001:Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010#\u001a\u00020$J\f\u0010%\u001a\u00020&*\u00020'H\u0002J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u007f\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsScreenLoadContextMap;", "", "attractionName", "", "parkName", "onBoardingStatus", "productId", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "searchDate", "searchTime", "searchWindow", "pricePerUnit", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;)V", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getOnBoardingStatus", "getProductId", "getGuests", "()Ljava/util/Set;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getSearchDate", "getSearchTime", "getSearchWindow", "getPricePerUnit", "getStartTime", "()Ljava/time/LocalTime;", "build", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsScreenLoadContextMap$AnalyticsContext;", "toPaymentsPreferenceStatus", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo$PreferenceStatus;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "AnalyticsContext", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewAnalyticsScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1761#2,3:111\n1761#2,3:114\n*S KotlinDebug\n*F\n+ 1 OrionReviewAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsScreenLoadContextMap\n*L\n86#1:111,3\n49#1:114,3\n*E\n"})
public final /* data */ class OrionReviewAnalyticsScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String parkName;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String productId;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @Nullable
    private final LocalTime startTime;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsScreenLoadContextMap$AnalyticsContext;", "", "analyticsPassThrough", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "contextMap", "", "", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;Ljava/util/Map;)V", "getAnalyticsPassThrough", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "getContextMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsContext {
        public static final int $stable = 8;

        @NotNull
        private final OrionOneClickAnalyticsPassThrough analyticsPassThrough;

        @NotNull
        private final Map<String, String> contextMap;

        public AnalyticsContext(@NotNull OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, @NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(orionOneClickAnalyticsPassThrough, "analyticsPassThrough");
            Intrinsics.checkNotNullParameter(map, "contextMap");
            this.analyticsPassThrough = orionOneClickAnalyticsPassThrough;
            this.contextMap = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnalyticsContext copy$default(AnalyticsContext analyticsContext, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                orionOneClickAnalyticsPassThrough = analyticsContext.analyticsPassThrough;
            }
            if ((i & 2) != 0) {
                map = analyticsContext.contextMap;
            }
            return analyticsContext.copy(orionOneClickAnalyticsPassThrough, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionOneClickAnalyticsPassThrough getAnalyticsPassThrough() {
            return this.analyticsPassThrough;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.contextMap;
        }

        @NotNull
        public final AnalyticsContext copy(@NotNull OrionOneClickAnalyticsPassThrough analyticsPassThrough, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
            return new AnalyticsContext(analyticsPassThrough, contextMap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnalyticsContext)) {
                return false;
            }
            AnalyticsContext analyticsContext = (AnalyticsContext) other;
            return Intrinsics.areEqual(this.analyticsPassThrough, analyticsContext.analyticsPassThrough) && Intrinsics.areEqual(this.contextMap, analyticsContext.contextMap);
        }

        @NotNull
        public final OrionOneClickAnalyticsPassThrough getAnalyticsPassThrough() {
            return this.analyticsPassThrough;
        }

        @NotNull
        public final Map<String, String> getContextMap() {
            return this.contextMap;
        }

        public int hashCode() {
            return (this.analyticsPassThrough.hashCode() * 31) + this.contextMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsContext(analyticsPassThrough=" + this.analyticsPassThrough + ", contextMap=" + this.contextMap + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionFacilityInfo.PreferenceStatus.values().length];
            try {
                iArr[OrionFacilityInfo.PreferenceStatus.PREFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionFacilityInfo.PreferenceStatus.NOT_PREFERRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionFacilityInfo.PreferenceStatus.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionReviewAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Set<OrionGuestModel> set, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @Nullable LocalTime localTime) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str5, "searchDate");
        Intrinsics.checkNotNullParameter(str6, "searchTime");
        Intrinsics.checkNotNullParameter(str7, "searchWindow");
        Intrinsics.checkNotNullParameter(str8, "pricePerUnit");
        this.attractionName = str;
        this.parkName = str2;
        this.onBoardingStatus = str3;
        this.productId = str4;
        this.guests = set;
        this.orionFacilityInfo = orionFacilityInfo;
        this.searchDate = str5;
        this.searchTime = str6;
        this.searchWindow = str7;
        this.pricePerUnit = str8;
        this.startTime = localTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewAnalyticsScreenLoadContextMap orionReviewAnalyticsScreenLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionReviewAnalyticsScreenLoadContextMap.guests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        if (orionReviewAnalyticsScreenLoadContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionReviewAnalyticsScreenLoadContextMap.pricePerUnit);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionReviewAnalyticsScreenLoadContextMap orionReviewAnalyticsScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=:" + orionReviewAnalyticsScreenLoadContextMap.orionFacilityInfo.getType());
        builder.addConversionVar("eVar104=" + orionReviewAnalyticsScreenLoadContextMap.guests.size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewAnalyticsScreenLoadContextMap copy$default(OrionReviewAnalyticsScreenLoadContextMap orionReviewAnalyticsScreenLoadContextMap, String str, String str2, String str3, String str4, Set set, OrionFacilityInfo orionFacilityInfo, String str5, String str6, String str7, String str8, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionReviewAnalyticsScreenLoadContextMap.attractionName;
        }
        if ((i & 2) != 0) {
            str2 = orionReviewAnalyticsScreenLoadContextMap.parkName;
        }
        if ((i & 4) != 0) {
            str3 = orionReviewAnalyticsScreenLoadContextMap.onBoardingStatus;
        }
        if ((i & 8) != 0) {
            str4 = orionReviewAnalyticsScreenLoadContextMap.productId;
        }
        if ((i & 16) != 0) {
            set = orionReviewAnalyticsScreenLoadContextMap.guests;
        }
        if ((i & 32) != 0) {
            orionFacilityInfo = orionReviewAnalyticsScreenLoadContextMap.orionFacilityInfo;
        }
        if ((i & 64) != 0) {
            str5 = orionReviewAnalyticsScreenLoadContextMap.searchDate;
        }
        if ((i & 128) != 0) {
            str6 = orionReviewAnalyticsScreenLoadContextMap.searchTime;
        }
        if ((i & 256) != 0) {
            str7 = orionReviewAnalyticsScreenLoadContextMap.searchWindow;
        }
        if ((i & 512) != 0) {
            str8 = orionReviewAnalyticsScreenLoadContextMap.pricePerUnit;
        }
        if ((i & 1024) != 0) {
            localTime = orionReviewAnalyticsScreenLoadContextMap.startTime;
        }
        String str9 = str8;
        LocalTime localTime2 = localTime;
        String str10 = str6;
        String str11 = str7;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        String str12 = str5;
        Set set2 = set;
        String str13 = str3;
        return orionReviewAnalyticsScreenLoadContextMap.copy(str, str2, str13, str4, set2, orionFacilityInfo2, str12, str10, str11, str9, localTime2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionPaymentFacilityInfo.PreferenceStatus toPaymentsPreferenceStatus(OrionFacilityInfo.PreferenceStatus preferenceStatus) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[preferenceStatus.ordinal()];
        if (i == 1) {
            return OrionPaymentFacilityInfo.PreferenceStatus.PREFERRED;
        }
        if (i == 2) {
            return OrionPaymentFacilityInfo.PreferenceStatus.NOT_PREFERRED;
        }
        if (i == 3) {
            return OrionPaymentFacilityInfo.PreferenceStatus.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final AnalyticsContext build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: c20.f
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: c20.g
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsScreenLoadContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to("store", "Experience"), TuplesKt.to("search.partysize", String.valueOf(this.guests.size())), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        Set<OrionGuestModel> set = this.guests;
        boolean z = false;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    z = true;
                    break;
                }
            }
        }
        return new AnalyticsContext(new OrionOneClickAnalyticsPassThrough(z, this.productId, "EA", this.guests.size(), this.pricePerUnit, (String) null, this.startTime, new OrionPaymentFacilityInfo(this.orionFacilityInfo.getId(), this.orionFacilityInfo.getType(), toPaymentsPreferenceStatus(this.orionFacilityInfo.getPreferenceStatus())), (LocalDate) null, 288, (DefaultConstructorMarker) null), mapMutableMapOf);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final Set<OrionGuestModel> component5() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final OrionReviewAnalyticsScreenLoadContextMap copy(@NotNull String attractionName, @NotNull String parkName, @NotNull String onBoardingStatus, @NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String pricePerUnit, @Nullable LocalTime startTime) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionReviewAnalyticsScreenLoadContextMap(attractionName, parkName, onBoardingStatus, productId, guests, orionFacilityInfo, searchDate, searchTime, searchWindow, pricePerUnit, startTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewAnalyticsScreenLoadContextMap)) {
            return false;
        }
        OrionReviewAnalyticsScreenLoadContextMap orionReviewAnalyticsScreenLoadContextMap = (OrionReviewAnalyticsScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.attractionName, orionReviewAnalyticsScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionReviewAnalyticsScreenLoadContextMap.parkName) && Intrinsics.areEqual(this.onBoardingStatus, orionReviewAnalyticsScreenLoadContextMap.onBoardingStatus) && Intrinsics.areEqual(this.productId, orionReviewAnalyticsScreenLoadContextMap.productId) && Intrinsics.areEqual(this.guests, orionReviewAnalyticsScreenLoadContextMap.guests) && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewAnalyticsScreenLoadContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.searchDate, orionReviewAnalyticsScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionReviewAnalyticsScreenLoadContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionReviewAnalyticsScreenLoadContextMap.searchWindow) && Intrinsics.areEqual(this.pricePerUnit, orionReviewAnalyticsScreenLoadContextMap.pricePerUnit) && Intrinsics.areEqual(this.startTime, orionReviewAnalyticsScreenLoadContextMap.startTime);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.attractionName.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.onBoardingStatus.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.pricePerUnit.hashCode()) * 31;
        LocalTime localTime = this.startTime;
        return iHashCode + (localTime == null ? 0 : localTime.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionReviewAnalyticsScreenLoadContextMap(attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", onBoardingStatus=" + this.onBoardingStatus + ", productId=" + this.productId + ", guests=" + this.guests + ", orionFacilityInfo=" + this.orionFacilityInfo + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", pricePerUnit=" + this.pricePerUnit + ", startTime=" + this.startTime + ")";
    }

    public /* synthetic */ OrionReviewAnalyticsScreenLoadContextMap(String str, String str2, String str3, String str4, Set set, OrionFacilityInfo orionFacilityInfo, String str5, String str6, String str7, String str8, LocalTime localTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, set, orionFacilityInfo, str5, str6, str7, str8, (i & 1024) != 0 ? null : localTime);
    }
}
