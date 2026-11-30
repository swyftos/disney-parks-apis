package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.model.util.ItineraryCacheDateUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate$Type;", "predicateType", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate$Type;Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Date;", "startDateTime", "", "filterByStartDateTime", "(Ljava/util/Date;)Z", "endDateTime", "filterMultiDay", "(Ljava/util/Date;Ljava/util/Date;)Z", "item", "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate$Type;", "Lcom/disney/wdpro/commons/x;", LSEventsConstantsKt.TYPE, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MyPlansPlansPredicate implements t<ItineraryItem> {

    @NotNull
    private final Type predicateType;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate$Type;", "", "<init>", "(Ljava/lang/String;I)V", "TODAY_PLANS", "TOMORROW_ONWARDS_PLANS", "FULL_PLANS", "Companion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        TODAY_PLANS,
        TOMORROW_ONWARDS_PLANS,
        FULL_PLANS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate$Type$Companion;", "", "<init>", "()V", "getValue", "", "myPlansPredicateType", "Lcom/disney/wdpro/itinerary_cache/predicates/MyPlansPlansPredicate$Type;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Type.values().length];
                    try {
                        iArr[Type.TODAY_PLANS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Type.TOMORROW_ONWARDS_PLANS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Type.FULL_PLANS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final boolean getValue(@NotNull Type myPlansPredicateType) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(myPlansPredicateType, "myPlansPredicateType");
                int i = WhenMappings.$EnumSwitchMapping$0[myPlansPredicateType.ordinal()];
                if (i == 1) {
                    return false;
                }
                if (i == 2 || i == 3) {
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }

            private Companion() {
            }
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FastPassSubtype.values().length];
            try {
                iArr[FastPassSubtype.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FastPassSubtype.DAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FastPassSubtype.NON_STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FastPassSubtype.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ItineraryType.values().length];
            try {
                iArr2[ItineraryType.RESORT_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ItineraryType.GENIE_PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ItineraryType.DINING_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ItineraryType.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ItineraryType.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ItineraryType.VIRTUAL_QUEUE_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ItineraryType.FASTPASS_ITINERARY_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ItineraryType.FLEX_ENTITLEMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ItineraryType.PREMIUM_ENTITLEMENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ItineraryType.RESORT_HOTEL_BENEFIT.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ItineraryType.FDS_TYPE.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public MyPlansPlansPredicate(@NotNull Type type, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(type, "predicateType");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.predicateType = type;
        this.time = xVar;
    }

    private final boolean filterByStartDateTime(Date startDateTime) {
        return Type.TOMORROW_ONWARDS_PLANS == this.predicateType ? ItineraryCacheDateUtils.INSTANCE.isAfterTomorrow(startDateTime, this.time) : ItineraryCacheDateUtils.INSTANCE.isBeforeTomorrow(startDateTime, this.time);
    }

    private final boolean filterMultiDay(Date startDateTime, Date endDateTime) {
        return ItineraryCacheDateUtils.INSTANCE.isMoreThanOneDay(startDateTime, endDateTime, this.time) ? Type.INSTANCE.getValue(this.predicateType) : filterByStartDateTime(startDateTime);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public boolean apply(@Nullable ItineraryItem item) throws NoWhenBranchMatchedException {
        if (item == null || ItineraryType.findType(item.getType()) == null || item.getStartDateTime() == null) {
            return Type.INSTANCE.getValue(this.predicateType);
        }
        ItineraryType itineraryTypeFindType = ItineraryType.findType(item.getType());
        switch (itineraryTypeFindType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[itineraryTypeFindType.ordinal()]) {
            case 1:
            case 2:
                return Type.INSTANCE.getValue(this.predicateType);
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                Date startDateTime = item.getStartDateTime();
                Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
                return filterByStartDateTime(startDateTime);
            case 8:
                FastPassItem fastPassItem = (FastPassItem) item;
                FastPassSubtype subType = fastPassItem.getSubType();
                int i = subType != null ? WhenMappings.$EnumSwitchMapping$0[subType.ordinal()] : -1;
                if (i == 1 || i == 2) {
                    Date startDateTime2 = fastPassItem.getStartDateTime();
                    Intrinsics.checkNotNullExpressionValue(startDateTime2, "getStartDateTime(...)");
                    return filterByStartDateTime(startDateTime2);
                }
                if (i != 3) {
                    if (i == 4) {
                        return Type.INSTANCE.getValue(this.predicateType);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Date startDateTime3 = fastPassItem.getStartDateTime();
                Intrinsics.checkNotNullExpressionValue(startDateTime3, "getStartDateTime(...)");
                Date endDateTime = fastPassItem.getEndDateTime();
                Intrinsics.checkNotNullExpressionValue(endDateTime, "getEndDateTime(...)");
                return filterMultiDay(startDateTime3, endDateTime);
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
            case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                Date startDateTime4 = item.getStartDateTime();
                Intrinsics.checkNotNullExpressionValue(startDateTime4, "getStartDateTime(...)");
                Date endDateTime2 = item.getEndDateTime();
                Intrinsics.checkNotNullExpressionValue(endDateTime2, "getEndDateTime(...)");
                return filterMultiDay(startDateTime4, endDateTime2);
            default:
                return Type.INSTANCE.getValue(this.predicateType);
        }
    }
}
