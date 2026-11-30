package com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps;

import com.disney.wdpro.ma.orion.domain.repositories.offer.model.OfferChangeStatusDTO;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.maps.OrionReviewAnalyticsTimeChangeMessageContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jw\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsTimeChangeMessageContextMap;", "", OrionCommonAnalyticsConstants.KEY_STATUS, "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "productId", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "conflictMessage", "pricePerUnit", "searchWindow", "searchDate", "Ljava/time/LocalDate;", "searchTime", "Ljava/time/LocalTime;", "availableTime", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/offer/model/OfferChangeStatusDTO;", "getProductId", "()Ljava/lang/String;", "getGuests", "()Ljava/util/Set;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getConflictMessage", "getPricePerUnit", "getSearchWindow", "getSearchDate", "()Ljava/time/LocalDate;", "getSearchTime", "()Ljava/time/LocalTime;", "getAvailableTime", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionReviewAnalyticsTimeChangeMessageContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewAnalyticsTimeChangeMessageContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsTimeChangeMessageContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1761#2,3:96\n*S KotlinDebug\n*F\n+ 1 OrionReviewAnalyticsTimeChangeMessageContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/analytics/maps/OrionReviewAnalyticsTimeChangeMessageContextMap\n*L\n49#1:96,3\n*E\n"})
public final /* data */ class OrionReviewAnalyticsTimeChangeMessageContextMap {
    public static final int $stable = 8;

    @Nullable
    private final LocalTime availableTime;

    @NotNull
    private final String conflictMessage;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String productId;

    @NotNull
    private final LocalDate searchDate;

    @Nullable
    private final LocalTime searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final OfferChangeStatusDTO status;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferChangeStatusDTO.values().length];
            try {
                iArr[OfferChangeStatusDTO.CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferChangeStatusDTO.PARK_HOPPING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfferChangeStatusDTO.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionReviewAnalyticsTimeChangeMessageContextMap(@NotNull OfferChangeStatusDTO offerChangeStatusDTO, @NotNull String str, @NotNull Set<OrionGuestModel> set, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull LocalDate localDate, @Nullable LocalTime localTime, @Nullable LocalTime localTime2) {
        Intrinsics.checkNotNullParameter(offerChangeStatusDTO, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "conflictMessage");
        Intrinsics.checkNotNullParameter(str3, "pricePerUnit");
        Intrinsics.checkNotNullParameter(str4, "searchWindow");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        this.status = offerChangeStatusDTO;
        this.productId = str;
        this.guests = set;
        this.orionFacilityInfo = orionFacilityInfo;
        this.conflictMessage = str2;
        this.pricePerUnit = str3;
        this.searchWindow = str4;
        this.searchDate = localDate;
        this.searchTime = localTime;
        this.availableTime = localTime2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionReviewAnalyticsTimeChangeMessageContextMap orionReviewAnalyticsTimeChangeMessageContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionReviewAnalyticsTimeChangeMessageContextMap.guests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        if (orionReviewAnalyticsTimeChangeMessageContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionReviewAnalyticsTimeChangeMessageContextMap.pricePerUnit);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionReviewAnalyticsTimeChangeMessageContextMap orionReviewAnalyticsTimeChangeMessageContextMap, MAAnalyticsProductString.Builder builder) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar36=:" + orionReviewAnalyticsTimeChangeMessageContextMap.orionFacilityInfo.getType());
        LocalTime localTime = orionReviewAnalyticsTimeChangeMessageContextMap.searchTime;
        if (localTime == null || (str = localTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern())) == null) {
            str = "";
        }
        builder.addConversionVar("eVar101=:" + str);
        builder.addConversionVar("eVar104=" + orionReviewAnalyticsTimeChangeMessageContextMap.guests.size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewAnalyticsTimeChangeMessageContextMap copy$default(OrionReviewAnalyticsTimeChangeMessageContextMap orionReviewAnalyticsTimeChangeMessageContextMap, OfferChangeStatusDTO offerChangeStatusDTO, String str, Set set, OrionFacilityInfo orionFacilityInfo, String str2, String str3, String str4, LocalDate localDate, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            offerChangeStatusDTO = orionReviewAnalyticsTimeChangeMessageContextMap.status;
        }
        if ((i & 2) != 0) {
            str = orionReviewAnalyticsTimeChangeMessageContextMap.productId;
        }
        if ((i & 4) != 0) {
            set = orionReviewAnalyticsTimeChangeMessageContextMap.guests;
        }
        if ((i & 8) != 0) {
            orionFacilityInfo = orionReviewAnalyticsTimeChangeMessageContextMap.orionFacilityInfo;
        }
        if ((i & 16) != 0) {
            str2 = orionReviewAnalyticsTimeChangeMessageContextMap.conflictMessage;
        }
        if ((i & 32) != 0) {
            str3 = orionReviewAnalyticsTimeChangeMessageContextMap.pricePerUnit;
        }
        if ((i & 64) != 0) {
            str4 = orionReviewAnalyticsTimeChangeMessageContextMap.searchWindow;
        }
        if ((i & 128) != 0) {
            localDate = orionReviewAnalyticsTimeChangeMessageContextMap.searchDate;
        }
        if ((i & 256) != 0) {
            localTime = orionReviewAnalyticsTimeChangeMessageContextMap.searchTime;
        }
        if ((i & 512) != 0) {
            localTime2 = orionReviewAnalyticsTimeChangeMessageContextMap.availableTime;
        }
        LocalTime localTime3 = localTime;
        LocalTime localTime4 = localTime2;
        String str5 = str4;
        LocalDate localDate2 = localDate;
        String str6 = str2;
        String str7 = str3;
        return orionReviewAnalyticsTimeChangeMessageContextMap.copy(offerChangeStatusDTO, str, set, orionFacilityInfo, str6, str7, str5, localDate2, localTime3, localTime4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> build() throws NoWhenBranchMatchedException {
        String str;
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: c20.h
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsTimeChangeMessageContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: c20.i
            public final Object invoke(Object obj) {
                return OrionReviewAnalyticsTimeChangeMessageContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        LocalDate localDate = this.searchDate;
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str2 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        LocalTime localTime = this.searchTime;
        String str3 = "";
        if (localTime == null || (str = localTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern())) == null) {
            str = "";
        }
        Pair pair = TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY);
        Pair pair2 = TuplesKt.to("alert.title", OrionReviewAnalyticsConstants.VALUE_ALERT_TITLE);
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 1) {
            str3 = "TIME_CHANGE:" + this.guests.size();
        } else if (i == 2) {
            str3 = "PARK_HOPPER:" + this.guests.size();
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("alert.message", str3), TuplesKt.to("&&products", string), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.orionFacilityInfo.getId()), TuplesKt.to("conflict.message", this.conflictMessage), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", str2), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, str), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OfferChangeStatusDTO getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final Set<OrionGuestModel> component3() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final OrionReviewAnalyticsTimeChangeMessageContextMap copy(@NotNull OfferChangeStatusDTO status, @NotNull String productId, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String conflictMessage, @NotNull String pricePerUnit, @NotNull String searchWindow, @NotNull LocalDate searchDate, @Nullable LocalTime searchTime, @Nullable LocalTime availableTime) {
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        return new OrionReviewAnalyticsTimeChangeMessageContextMap(status, productId, guests, orionFacilityInfo, conflictMessage, pricePerUnit, searchWindow, searchDate, searchTime, availableTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewAnalyticsTimeChangeMessageContextMap)) {
            return false;
        }
        OrionReviewAnalyticsTimeChangeMessageContextMap orionReviewAnalyticsTimeChangeMessageContextMap = (OrionReviewAnalyticsTimeChangeMessageContextMap) other;
        return this.status == orionReviewAnalyticsTimeChangeMessageContextMap.status && Intrinsics.areEqual(this.productId, orionReviewAnalyticsTimeChangeMessageContextMap.productId) && Intrinsics.areEqual(this.guests, orionReviewAnalyticsTimeChangeMessageContextMap.guests) && Intrinsics.areEqual(this.orionFacilityInfo, orionReviewAnalyticsTimeChangeMessageContextMap.orionFacilityInfo) && Intrinsics.areEqual(this.conflictMessage, orionReviewAnalyticsTimeChangeMessageContextMap.conflictMessage) && Intrinsics.areEqual(this.pricePerUnit, orionReviewAnalyticsTimeChangeMessageContextMap.pricePerUnit) && Intrinsics.areEqual(this.searchWindow, orionReviewAnalyticsTimeChangeMessageContextMap.searchWindow) && Intrinsics.areEqual(this.searchDate, orionReviewAnalyticsTimeChangeMessageContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionReviewAnalyticsTimeChangeMessageContextMap.searchTime) && Intrinsics.areEqual(this.availableTime, orionReviewAnalyticsTimeChangeMessageContextMap.availableTime);
    }

    @Nullable
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @NotNull
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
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
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    public final LocalTime getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final OfferChangeStatusDTO getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.status.hashCode() * 31) + this.productId.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.conflictMessage.hashCode()) * 31) + this.pricePerUnit.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchDate.hashCode()) * 31;
        LocalTime localTime = this.searchTime;
        int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.availableTime;
        return iHashCode2 + (localTime2 != null ? localTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionReviewAnalyticsTimeChangeMessageContextMap(status=" + this.status + ", productId=" + this.productId + ", guests=" + this.guests + ", orionFacilityInfo=" + this.orionFacilityInfo + ", conflictMessage=" + this.conflictMessage + ", pricePerUnit=" + this.pricePerUnit + ", searchWindow=" + this.searchWindow + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", availableTime=" + this.availableTime + ")";
    }
}
