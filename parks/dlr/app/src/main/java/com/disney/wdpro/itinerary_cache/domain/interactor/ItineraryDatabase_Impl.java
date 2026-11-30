package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.BuildConfig;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao;
import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b/\u00100J\u0011\u00102\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0014¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0014¢\u0006\u0004\b8\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0014¢\u0006\u0004\b;\u0010<J\u0011\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0014¢\u0006\u0004\bA\u0010BJ\u0011\u0010D\u001a\u0004\u0018\u00010CH\u0014¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0014¢\u0006\u0004\bG\u0010HJ\u0011\u0010J\u001a\u0004\u0018\u00010IH\u0014¢\u0006\u0004\bJ\u0010KJ\u0011\u0010M\u001a\u0004\u0018\u00010LH\u0014¢\u0006\u0004\bM\u0010NR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00190O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001c0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010QR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001f0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010QR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\"0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020%0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020(0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010QR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020+0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010QR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020.0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010QR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u0002010O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010QR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u0002040O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010QR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u0002070O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010QR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020:0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010QR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020=0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010QR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020@0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010QR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020C0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010QR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020F0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010QR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020I0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010QR\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020L0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010Q¨\u0006c"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryDatabase_Impl;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "clearAllTables", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/reflect/KClass;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getRequiredTypeConverterClasses", "()Ljava/util/Map;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Li9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Li9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheDao;", "itineraryCacheDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortItemDao;", "resortItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/DlrResortItemDao;", "dlrResortItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/DlrResortItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/GuestDao;", "guestDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/GuestDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/DiningItemDao;", "diningItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/DiningItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/FastPassItemDao;", "fastPassItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/FastPassItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/FDSItemDao;", "fdsItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/FDSItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/LineEntitlementItemDao;", "lineEntitlementItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/LineEntitlementItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/NonBookableItemDao;", "nonBookableItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/NonBookableItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/PersonalScheduleItemDao;", "personalScheduleItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/PersonalScheduleItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryFacilityItemDao;", "itineraryFacilityItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryFacilityItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/NDREItemDao;", "ndreItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/NDREItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/dao/ItineraryResponseDao;", "itineraryResponseDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/dao/ItineraryResponseDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/GeniePlusItemDao;", "geniePlusItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/GeniePlusItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/VirtualQueueItemDao;", "virtualQueueItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/VirtualQueueItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/FlexEntitlementItemDao;", "flexEntitlementItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/FlexEntitlementItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/PremiumEntitlementItemDao;", "premiumEntitlementItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/PremiumEntitlementItemDao;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortHotelBenefitItemDao;", "resortHotelBenefitItemDao", "()Lcom/disney/wdpro/itinerary_cache/domain/interactor/ResortHotelBenefitItemDao;", "Lkotlin/Lazy;", "_itineraryCacheDao", "Lkotlin/Lazy;", "_resortItemDao", "_dlrResortItemDao", "_guestDao", "_diningItemDao", "_fastPassItemDao", "_fDSItemDao", "_lineEntitlementItemDao", "_nonBookableItemDao", "_personalScheduleItemDao", "_itineraryFacilityItemDao", "_nDREItemDao", "_itineraryResponseDao", "_geniePlusItemDao", "_virtualQueueItemDao", "_flexEntitlementItemDao", "_premiumEntitlementItemDao", "_resortHotelBenefitItemDao", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryDatabase_Impl extends ItineraryDatabase {

    @NotNull
    private final Lazy<ItineraryCacheDao> _itineraryCacheDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.a2
        public final Object invoke() {
            return ItineraryDatabase_Impl._itineraryCacheDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<ResortItemDao> _resortItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.r2
        public final Object invoke() {
            return ItineraryDatabase_Impl._resortItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<DlrResortItemDao> _dlrResortItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.b2
        public final Object invoke() {
            return ItineraryDatabase_Impl._dlrResortItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<GuestDao> _guestDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.c2
        public final Object invoke() {
            return ItineraryDatabase_Impl._guestDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<DiningItemDao> _diningItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.d2
        public final Object invoke() {
            return ItineraryDatabase_Impl._diningItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<FastPassItemDao> _fastPassItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.e2
        public final Object invoke() {
            return ItineraryDatabase_Impl._fastPassItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<FDSItemDao> _fDSItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.f2
        public final Object invoke() {
            return ItineraryDatabase_Impl._fDSItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<LineEntitlementItemDao> _lineEntitlementItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.g2
        public final Object invoke() {
            return ItineraryDatabase_Impl._lineEntitlementItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<NonBookableItemDao> _nonBookableItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.h2
        public final Object invoke() {
            return ItineraryDatabase_Impl._nonBookableItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<PersonalScheduleItemDao> _personalScheduleItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.i2
        public final Object invoke() {
            return ItineraryDatabase_Impl._personalScheduleItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<ItineraryFacilityItemDao> _itineraryFacilityItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.j2
        public final Object invoke() {
            return ItineraryDatabase_Impl._itineraryFacilityItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<NDREItemDao> _nDREItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.k2
        public final Object invoke() {
            return ItineraryDatabase_Impl._nDREItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<ItineraryResponseDao> _itineraryResponseDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.l2
        public final Object invoke() {
            return ItineraryDatabase_Impl._itineraryResponseDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<GeniePlusItemDao> _geniePlusItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.m2
        public final Object invoke() {
            return ItineraryDatabase_Impl._geniePlusItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<VirtualQueueItemDao> _virtualQueueItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.n2
        public final Object invoke() {
            return ItineraryDatabase_Impl._virtualQueueItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<FlexEntitlementItemDao> _flexEntitlementItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.o2
        public final Object invoke() {
            return ItineraryDatabase_Impl._flexEntitlementItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<PremiumEntitlementItemDao> _premiumEntitlementItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.p2
        public final Object invoke() {
            return ItineraryDatabase_Impl._premiumEntitlementItemDao$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<ResortHotelBenefitItemDao> _resortHotelBenefitItemDao = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.q2
        public final Object invoke() {
            return ItineraryDatabase_Impl._resortHotelBenefitItemDao$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiningItemDao_Impl _diningItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new DiningItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DlrResortItemDao_Impl _dlrResortItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new DlrResortItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FDSItemDao_Impl _fDSItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new FDSItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FastPassItemDao_Impl _fastPassItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new FastPassItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlexEntitlementItemDao_Impl _flexEntitlementItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new FlexEntitlementItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GeniePlusItemDao_Impl _geniePlusItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new GeniePlusItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuestDao_Impl _guestDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new GuestDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItineraryCacheDao_Impl _itineraryCacheDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new ItineraryCacheDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItineraryFacilityItemDao_Impl _itineraryFacilityItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new ItineraryFacilityItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItineraryResponseDao_Impl _itineraryResponseDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new ItineraryResponseDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineEntitlementItemDao_Impl _lineEntitlementItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new LineEntitlementItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NDREItemDao_Impl _nDREItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new NDREItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NonBookableItemDao_Impl _nonBookableItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new NonBookableItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalScheduleItemDao_Impl _personalScheduleItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new PersonalScheduleItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PremiumEntitlementItemDao_Impl _premiumEntitlementItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new PremiumEntitlementItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortHotelBenefitItemDao_Impl _resortHotelBenefitItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new ResortHotelBenefitItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ResortItemDao_Impl _resortItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new ResortItemDao_Impl(itineraryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VirtualQueueItemDao_Impl _virtualQueueItemDao$lambda$0(ItineraryDatabase_Impl itineraryDatabase_Impl) {
        return new VirtualQueueItemDao_Impl(itineraryDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(true, new String[]{"resort_item", "dlr_resort_item", "itinerary_item", "guest", "accommodation", "dlr_accommodation", "guest_identifier", "itinerary_guest", "accommodation_guest", "accommodation_guest_role", "itinerary_guest_role", "guest_relationship", "itinerary_facility_item", "dining_item", "fast_pass_item", "non_bookable_item", "personal_schedule_item", "ndre_item", "fds_item", "itinerary_response", "line_entitlement_item", "genie_plus_item", "virtual_queue_item", "flex_entitlement_item", "premium_entitlement_item", "resort_hotel_benefit_item"});
    }

    @NotNull
    public List<i9.b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @NotNull
    protected androidx.room.r createInvalidationTracker() {
        return new androidx.room.r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"resort_item", "dlr_resort_item", "itinerary_item", "guest", "accommodation", "dlr_accommodation", "guest_identifier", "itinerary_guest", "accommodation_guest", "accommodation_guest_role", "itinerary_guest_role", "guest_relationship", "itinerary_facility_item", "dining_item", "fast_pass_item", "non_bookable_item", "personal_schedule_item", "ndre_item", "fds_item", "itinerary_response", "line_entitlement_item", "genie_plus_item", "virtual_queue_item", "flex_entitlement_item", "premium_entitlement_item", "resort_hotel_benefit_item"});
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected DiningItemDao diningItemDao() {
        return (DiningItemDao) this._diningItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected DlrResortItemDao dlrResortItemDao() {
        return (DlrResortItemDao) this._dlrResortItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected FastPassItemDao fastPassItemDao() {
        return (FastPassItemDao) this._fastPassItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected FDSItemDao fdsItemDao() {
        return (FDSItemDao) this._fDSItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected FlexEntitlementItemDao flexEntitlementItemDao() {
        return (FlexEntitlementItemDao) this._flexEntitlementItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected GeniePlusItemDao geniePlusItemDao() {
        return (GeniePlusItemDao) this._geniePlusItemDao.getValue();
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ItineraryCacheDao.class), ItineraryCacheDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ResortItemDao.class), ResortItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(DlrResortItemDao.class), DlrResortItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(GuestDao.class), GuestDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(DiningItemDao.class), DiningItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(FastPassItemDao.class), FastPassItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(FDSItemDao.class), FDSItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(LineEntitlementItemDao.class), LineEntitlementItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(NonBookableItemDao.class), NonBookableItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(PersonalScheduleItemDao.class), PersonalScheduleItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ItineraryFacilityItemDao.class), ItineraryFacilityItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(NDREItemDao.class), NDREItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ItineraryResponseDao.class), ItineraryResponseDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(GeniePlusItemDao.class), GeniePlusItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(VirtualQueueItemDao.class), VirtualQueueItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(FlexEntitlementItemDao.class), FlexEntitlementItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(PremiumEntitlementItemDao.class), PremiumEntitlementItemDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ResortHotelBenefitItemDao.class), ResortHotelBenefitItemDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected GuestDao guestDao() {
        return (GuestDao) this._guestDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected ItineraryCacheDao itineraryCacheDao() {
        return (ItineraryCacheDao) this._itineraryCacheDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected ItineraryFacilityItemDao itineraryFacilityItemDao() {
        return (ItineraryFacilityItemDao) this._itineraryFacilityItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected ItineraryResponseDao itineraryResponseDao() {
        return (ItineraryResponseDao) this._itineraryResponseDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected LineEntitlementItemDao lineEntitlementItemDao() {
        return (LineEntitlementItemDao) this._lineEntitlementItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected NDREItemDao ndreItemDao() {
        return (NDREItemDao) this._nDREItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected NonBookableItemDao nonBookableItemDao() {
        return (NonBookableItemDao) this._nonBookableItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected PersonalScheduleItemDao personalScheduleItemDao() {
        return (PersonalScheduleItemDao) this._personalScheduleItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected PremiumEntitlementItemDao premiumEntitlementItemDao() {
        return (PremiumEntitlementItemDao) this._premiumEntitlementItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected ResortHotelBenefitItemDao resortHotelBenefitItemDao() {
        return (ResortHotelBenefitItemDao) this._resortHotelBenefitItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected ResortItemDao resortItemDao() {
        return (ResortItemDao) this._resortItemDao.getValue();
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase
    @Nullable
    protected VirtualQueueItemDao virtualQueueItemDao() {
        return (VirtualQueueItemDao) this._virtualQueueItemDao.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public androidx.room.m0 m51createOpenDelegate() {
        return new androidx.room.m0() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(BuildConfig.DB_VERSION, "9c95d78178eaf23d71ec3f6f25279d7c", "7c17fae51b56b875ec671413216f7eaa");
            }

            public void createAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `resort_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `reservation_number` TEXT, `travel_plan_id` TEXT, `status` TEXT, `olci_eligibility` TEXT, `waterpark_access_eligible` INTEGER NOT NULL, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `dlr_resort_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `external_confirmation_number` INTEGER NOT NULL, `reservation_number` TEXT, `olci_eligibility` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_item` (`id` TEXT NOT NULL, `user_swid` TEXT, `entity_status` TEXT, `last_update` TEXT, `owner_id` TEXT, `type` TEXT, `manageable` INTEGER NOT NULL, `start_date_time` TEXT, `end_date_time` TEXT, `party_mix` TEXT, `asset` TEXT, `links` TEXT, PRIMARY KEY(`id`))");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `guest` (`id` TEXT NOT NULL, `user_swid` TEXT, `swid` TEXT, `guid` TEXT, `age_group` TEXT, `profile_href` TEXT, `first_name` TEXT, `last_name` TEXT, `avatar_id` TEXT, `guest_id` TEXT, `group_id` TEXT, `access_classification` TEXT, `group_classification` TEXT, `group_classification_description` TEXT, `age` INTEGER NOT NULL, `guest_type` TEXT, `avatar` TEXT, `emails` TEXT, `phones` TEXT, PRIMARY KEY(`id`))");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `accommodation` (`id` TEXT NOT NULL, `itinerary_id` TEXT, `resort_check_in_time` TEXT, `resort_check_out_time` TEXT, `status` TEXT, `name` TEXT, `arrival_date_time` TEXT, `departure_date_time` TEXT, `facility_id` TEXT, `resort_area` TEXT, `room` TEXT, `package_entitlement` TEXT, `party_mix` TEXT, `code` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_accommodation_itinerary_id` ON `accommodation` (`itinerary_id`)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `dlr_accommodation` (`id` TEXT NOT NULL, `itinerary_id` TEXT, `status` TEXT, `name` TEXT, `arrival_date_time` TEXT, `departure_date_time` TEXT, `facility_id` TEXT, `resort_area` TEXT, `room` TEXT, `stay_length` TEXT, `code` TEXT, PRIMARY KEY(`id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_dlr_accommodation_itinerary_id` ON `dlr_accommodation` (`itinerary_id`)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `guest_identifier` (`guest_id` TEXT NOT NULL, `value` TEXT NOT NULL, `type` TEXT NOT NULL, PRIMARY KEY(`guest_id`, `value`, `type`), FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_guest` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `guest_id` TEXT, `itinerary_id` TEXT, `redeemable` INTEGER NOT NULL, `redemptions_allowed` TEXT, `redemptions_remaining` TEXT, `entitlement_id` TEXT, `order_id` TEXT, `item_id` TEXT, `mep_serial_number` TEXT, `booking_id` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_itinerary_guest_guest_id_itinerary_id` ON `itinerary_guest` (`guest_id`, `itinerary_id`)");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_itinerary_guest_guest_id` ON `itinerary_guest` (`guest_id`)");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_itinerary_guest_itinerary_id` ON `itinerary_guest` (`itinerary_id`)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `accommodation_guest` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `accommodation_id` TEXT, `guest_id` TEXT, FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`accommodation_id`) REFERENCES `accommodation`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_accommodation_guest_accommodation_id_guest_id` ON `accommodation_guest` (`accommodation_id`, `guest_id`)");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_accommodation_guest_guest_id` ON `accommodation_guest` (`guest_id`)");
                q9.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_accommodation_guest_accommodation_id` ON `accommodation_guest` (`accommodation_id`)");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `accommodation_guest_role` (`accommodation_guest_id` INTEGER NOT NULL, `role` TEXT NOT NULL, PRIMARY KEY(`accommodation_guest_id`, `role`), FOREIGN KEY(`accommodation_guest_id`) REFERENCES `accommodation_guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_guest_role` (`itinerary_guest_id` INTEGER NOT NULL, `role` TEXT NOT NULL, PRIMARY KEY(`itinerary_guest_id`, `role`), FOREIGN KEY(`itinerary_guest_id`) REFERENCES `itinerary_guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `guest_relationship` (`guest_id` TEXT NOT NULL, `relationship` TEXT NOT NULL, PRIMARY KEY(`guest_id`, `relationship`), FOREIGN KEY(`guest_id`) REFERENCES `guest`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_facility_item` (`facility_itinerary_id` TEXT NOT NULL, `facility_id` TEXT, `facility_name` TEXT, `facility_avatar_url` TEXT, `land` TEXT, `location` TEXT, `resort_area` TEXT, `resort_check_in_time` TEXT, `resort_check_out_time` TEXT, `dine_event` TEXT, PRIMARY KEY(`facility_itinerary_id`), FOREIGN KEY(`facility_itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `dining_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `meal_period` TEXT, `credit_card_guaranteed` INTEGER NOT NULL, `allergies` TEXT, `special_request` TEXT, `dining_asset` TEXT, `dining_addons` TEXT, `specialRequests` TEXT, `allergies_list` TEXT, `prepaid` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `fast_pass_item` (`itinerary_id` TEXT NOT NULL, `kind` TEXT, `status` TEXT, `sub_type` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `non_bookable_item` (`itinerary_id` TEXT NOT NULL, `sub_type` TEXT, `entitlement_name` TEXT, `mobile_order_available` INTEGER NOT NULL, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `personal_schedule_item` (`itinerary_id` TEXT NOT NULL, `facility_name` TEXT, `entitlement_name` TEXT, `description` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `ndre_item` (`itinerary_id` TEXT NOT NULL, `confirmation_number` TEXT, `credit_card_guaranteed` INTEGER NOT NULL, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `fds_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `itinerary_response` (`id` TEXT NOT NULL, `logged_in_guest_id` TEXT NOT NULL, `destination_id` TEXT, `on_boarding_party_today` INTEGER NOT NULL, `friends` TEXT, `profiles` TEXT, PRIMARY KEY(`id`))");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `line_entitlement_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `genie_plus_item` (`itinerary_id` TEXT NOT NULL, `features` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `virtual_queue_item` (`itinerary_id` TEXT NOT NULL, `boardingGroup` TEXT, `status` TEXT, `lineWaitTime` INTEGER NOT NULL, `expectedSummoningTime` TEXT, `contentId` TEXT, `redeemWithBarcode` INTEGER NOT NULL, `queueId` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `flex_entitlement_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `premium_entitlement_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `resort_hotel_benefit_item` (`itinerary_id` TEXT NOT NULL, `status` TEXT, `kind` TEXT, `all_day` INTEGER NOT NULL, `multiple_experiencies` INTEGER NOT NULL, `multiple_locations` INTEGER NOT NULL, `multi_day` INTEGER NOT NULL, `multiple_parks` INTEGER NOT NULL, `guests_with_redemptions_remaining` TEXT, `productName` TEXT, `reservation_type` TEXT, `override_times` INTEGER NOT NULL, `displayStartDate` TEXT, `displayStartTime` TEXT, `displayEndDate` TEXT, `displayEndTime` TEXT, `showStartTime` TEXT, `operationalDay` TEXT, `slot` TEXT, `modifiable` INTEGER NOT NULL, `cancellable` INTEGER NOT NULL, `recommendation` INTEGER NOT NULL, `assets` TEXT, `experience_ends_before_park_close` INTEGER NOT NULL, `show_start_date_time` TEXT, `show_end_date_time` TEXT, PRIMARY KEY(`itinerary_id`), FOREIGN KEY(`itinerary_id`) REFERENCES `itinerary_item`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                q9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9c95d78178eaf23d71ec3f6f25279d7c')");
            }

            public void dropAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "DROP TABLE IF EXISTS `resort_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `dlr_resort_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `guest`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `accommodation`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `dlr_accommodation`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `guest_identifier`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_guest`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `accommodation_guest`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `accommodation_guest_role`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_guest_role`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `guest_relationship`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_facility_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `dining_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `fast_pass_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `non_bookable_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `personal_schedule_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `ndre_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `fds_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `itinerary_response`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `line_entitlement_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `genie_plus_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `virtual_queue_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `flex_entitlement_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `premium_entitlement_item`");
                q9.a.a(connection, "DROP TABLE IF EXISTS `resort_hotel_benefit_item`");
            }

            public void onCreate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onOpen(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "PRAGMA foreign_keys = ON");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPostMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPreMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                m9.c.a(connection);
            }

            public androidx.room.m0.a onValidateSchema(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap.put("confirmation_number", new m9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("reservation_number", new m9.t.a("reservation_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("travel_plan_id", new m9.t.a("travel_plan_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("olci_eligibility", new m9.t.a("olci_eligibility", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("waterpark_access_eligible", new m9.t.a("waterpark_access_eligible", "INTEGER", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar = new m9.t("resort_item", linkedHashMap, linkedHashSet, new LinkedHashSet());
                m9.t.b bVar = m9.t.e;
                m9.t tVarA = bVar.a(connection, "resort_item");
                if (!tVar.equals(tVarA)) {
                    return new androidx.room.m0.a(false, "resort_item(com.disney.wdpro.itinerary_cache.model.entity.ResortItemEntity).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap2.put("confirmation_number", new m9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap2.put("external_confirmation_number", new m9.t.a("external_confirmation_number", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap2.put("reservation_number", new m9.t.a("reservation_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap2.put("olci_eligibility", new m9.t.a("olci_eligibility", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar2 = new m9.t("dlr_resort_item", linkedHashMap2, linkedHashSet2, new LinkedHashSet());
                m9.t tVarA2 = bVar.a(connection, "dlr_resort_item");
                if (!tVar2.equals(tVarA2)) {
                    return new androidx.room.m0.a(false, "dlr_resort_item(com.disney.wdpro.itinerary_cache.model.entity.DlrResortItemEntity).\n Expected:\n" + tVar2 + "\n Found:\n" + tVarA2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("id", new m9.t.a("id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap3.put("user_swid", new m9.t.a("user_swid", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("entity_status", new m9.t.a("entity_status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("last_update", new m9.t.a("last_update", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("owner_id", new m9.t.a("owner_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("type", new m9.t.a("type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("manageable", new m9.t.a("manageable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap3.put("start_date_time", new m9.t.a("start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("end_date_time", new m9.t.a("end_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("party_mix", new m9.t.a("party_mix", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("asset", new m9.t.a("asset", "TEXT", false, 0, (String) null, 1));
                linkedHashMap3.put("links", new m9.t.a("links", "TEXT", false, 0, (String) null, 1));
                m9.t tVar3 = new m9.t("itinerary_item", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
                m9.t tVarA3 = bVar.a(connection, "itinerary_item");
                if (!tVar3.equals(tVarA3)) {
                    return new androidx.room.m0.a(false, "itinerary_item(com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity).\n Expected:\n" + tVar3 + "\n Found:\n" + tVarA3);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("id", new m9.t.a("id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap4.put("user_swid", new m9.t.a("user_swid", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put(ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, new m9.t.a(ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("guid", new m9.t.a("guid", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("age_group", new m9.t.a("age_group", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("profile_href", new m9.t.a("profile_href", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("first_name", new m9.t.a("first_name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("last_name", new m9.t.a("last_name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("avatar_id", new m9.t.a("avatar_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("guest_id", new m9.t.a("guest_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("group_id", new m9.t.a("group_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("access_classification", new m9.t.a("access_classification", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("group_classification", new m9.t.a("group_classification", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("group_classification_description", new m9.t.a("group_classification_description", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("age", new m9.t.a("age", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap4.put("guest_type", new m9.t.a("guest_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("avatar", new m9.t.a("avatar", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("emails", new m9.t.a("emails", "TEXT", false, 0, (String) null, 1));
                linkedHashMap4.put("phones", new m9.t.a("phones", "TEXT", false, 0, (String) null, 1));
                m9.t tVar4 = new m9.t("guest", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                m9.t tVarA4 = bVar.a(connection, "guest");
                if (!tVar4.equals(tVarA4)) {
                    return new androidx.room.m0.a(false, "guest(com.disney.wdpro.itinerary_cache.model.entity.GuestEntity).\n Expected:\n" + tVar4 + "\n Found:\n" + tVarA4);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("id", new m9.t.a("id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap5.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("resort_check_in_time", new m9.t.a("resort_check_in_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("resort_check_out_time", new m9.t.a("resort_check_out_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("name", new m9.t.a("name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("arrival_date_time", new m9.t.a("arrival_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("departure_date_time", new m9.t.a("departure_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("facility_id", new m9.t.a("facility_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("resort_area", new m9.t.a("resort_area", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("room", new m9.t.a("room", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("package_entitlement", new m9.t.a("package_entitlement", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("party_mix", new m9.t.a("party_mix", "TEXT", false, 0, (String) null, 1));
                linkedHashMap5.put("code", new m9.t.a("code", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                linkedHashSet3.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                linkedHashSet4.add(new m9.t.d("index_accommodation_itinerary_id", false, CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("ASC")));
                m9.t tVar5 = new m9.t("accommodation", linkedHashMap5, linkedHashSet3, linkedHashSet4);
                m9.t tVarA5 = bVar.a(connection, "accommodation");
                if (!tVar5.equals(tVarA5)) {
                    return new androidx.room.m0.a(false, "accommodation(com.disney.wdpro.itinerary_cache.model.entity.AccommodationEntity).\n Expected:\n" + tVar5 + "\n Found:\n" + tVarA5);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put("id", new m9.t.a("id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap6.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("name", new m9.t.a("name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("arrival_date_time", new m9.t.a("arrival_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("departure_date_time", new m9.t.a("departure_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("facility_id", new m9.t.a("facility_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("resort_area", new m9.t.a("resort_area", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("room", new m9.t.a("room", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("stay_length", new m9.t.a("stay_length", "TEXT", false, 0, (String) null, 1));
                linkedHashMap6.put("code", new m9.t.a("code", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                linkedHashSet5.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                linkedHashSet6.add(new m9.t.d("index_dlr_accommodation_itinerary_id", false, CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("ASC")));
                m9.t tVar6 = new m9.t("dlr_accommodation", linkedHashMap6, linkedHashSet5, linkedHashSet6);
                m9.t tVarA6 = bVar.a(connection, "dlr_accommodation");
                if (!tVar6.equals(tVarA6)) {
                    return new androidx.room.m0.a(false, "dlr_accommodation(com.disney.wdpro.itinerary_cache.model.entity.DlrAccommodationEntity).\n Expected:\n" + tVar6 + "\n Found:\n" + tVarA6);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                linkedHashMap7.put("guest_id", new m9.t.a("guest_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap7.put("value", new m9.t.a("value", "TEXT", true, 2, (String) null, 1));
                linkedHashMap7.put("type", new m9.t.a("type", "TEXT", true, 3, (String) null, 1));
                LinkedHashSet linkedHashSet7 = new LinkedHashSet();
                linkedHashSet7.add(new m9.t.c("guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("id")));
                m9.t tVar7 = new m9.t("guest_identifier", linkedHashMap7, linkedHashSet7, new LinkedHashSet());
                m9.t tVarA7 = bVar.a(connection, "guest_identifier");
                if (!tVar7.equals(tVarA7)) {
                    return new androidx.room.m0.a(false, "guest_identifier(com.disney.wdpro.itinerary_cache.model.entity.GuestIdentifierEntity).\n Expected:\n" + tVar7 + "\n Found:\n" + tVarA7);
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                linkedHashMap8.put("id", new m9.t.a("id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap8.put("guest_id", new m9.t.a("guest_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("redeemable", new m9.t.a("redeemable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap8.put("redemptions_allowed", new m9.t.a("redemptions_allowed", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("redemptions_remaining", new m9.t.a("redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("entitlement_id", new m9.t.a("entitlement_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("order_id", new m9.t.a("order_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("item_id", new m9.t.a("item_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("mep_serial_number", new m9.t.a("mep_serial_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("booking_id", new m9.t.a("booking_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap8.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap8.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet8 = new LinkedHashSet();
                linkedHashSet8.add(new m9.t.c("guest", "NO ACTION", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("id")));
                linkedHashSet8.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                LinkedHashSet linkedHashSet9 = new LinkedHashSet();
                linkedHashSet9.add(new m9.t.d("index_itinerary_guest_guest_id_itinerary_id", true, CollectionsKt.listOf(new String[]{"guest_id", "itinerary_id"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                linkedHashSet9.add(new m9.t.d("index_itinerary_guest_guest_id", false, CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("ASC")));
                linkedHashSet9.add(new m9.t.d("index_itinerary_guest_itinerary_id", false, CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("ASC")));
                m9.t tVar8 = new m9.t("itinerary_guest", linkedHashMap8, linkedHashSet8, linkedHashSet9);
                m9.t tVarA8 = bVar.a(connection, "itinerary_guest");
                if (!tVar8.equals(tVarA8)) {
                    return new androidx.room.m0.a(false, "itinerary_guest(com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestEntity).\n Expected:\n" + tVar8 + "\n Found:\n" + tVarA8);
                }
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                linkedHashMap9.put("id", new m9.t.a("id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap9.put("accommodation_id", new m9.t.a("accommodation_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap9.put("guest_id", new m9.t.a("guest_id", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet10 = new LinkedHashSet();
                linkedHashSet10.add(new m9.t.c("guest", "NO ACTION", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("id")));
                linkedHashSet10.add(new m9.t.c("accommodation", "CASCADE", "NO ACTION", CollectionsKt.listOf("accommodation_id"), CollectionsKt.listOf("id")));
                LinkedHashSet linkedHashSet11 = new LinkedHashSet();
                linkedHashSet11.add(new m9.t.d("index_accommodation_guest_accommodation_id_guest_id", true, CollectionsKt.listOf(new String[]{"accommodation_id", "guest_id"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                linkedHashSet11.add(new m9.t.d("index_accommodation_guest_guest_id", false, CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("ASC")));
                linkedHashSet11.add(new m9.t.d("index_accommodation_guest_accommodation_id", false, CollectionsKt.listOf("accommodation_id"), CollectionsKt.listOf("ASC")));
                m9.t tVar9 = new m9.t("accommodation_guest", linkedHashMap9, linkedHashSet10, linkedHashSet11);
                m9.t tVarA9 = bVar.a(connection, "accommodation_guest");
                if (!tVar9.equals(tVarA9)) {
                    return new androidx.room.m0.a(false, "accommodation_guest(com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestEntity).\n Expected:\n" + tVar9 + "\n Found:\n" + tVarA9);
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                linkedHashMap10.put("accommodation_guest_id", new m9.t.a("accommodation_guest_id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap10.put("role", new m9.t.a("role", "TEXT", true, 2, (String) null, 1));
                LinkedHashSet linkedHashSet12 = new LinkedHashSet();
                linkedHashSet12.add(new m9.t.c("accommodation_guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("accommodation_guest_id"), CollectionsKt.listOf("id")));
                m9.t tVar10 = new m9.t("accommodation_guest_role", linkedHashMap10, linkedHashSet12, new LinkedHashSet());
                m9.t tVarA10 = bVar.a(connection, "accommodation_guest_role");
                if (!tVar10.equals(tVarA10)) {
                    return new androidx.room.m0.a(false, "accommodation_guest_role(com.disney.wdpro.itinerary_cache.model.entity.AccommodationGuestRoleEntity).\n Expected:\n" + tVar10 + "\n Found:\n" + tVarA10);
                }
                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                linkedHashMap11.put("itinerary_guest_id", new m9.t.a("itinerary_guest_id", "INTEGER", true, 1, (String) null, 1));
                linkedHashMap11.put("role", new m9.t.a("role", "TEXT", true, 2, (String) null, 1));
                LinkedHashSet linkedHashSet13 = new LinkedHashSet();
                linkedHashSet13.add(new m9.t.c("itinerary_guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_guest_id"), CollectionsKt.listOf("id")));
                m9.t tVar11 = new m9.t("itinerary_guest_role", linkedHashMap11, linkedHashSet13, new LinkedHashSet());
                m9.t tVarA11 = bVar.a(connection, "itinerary_guest_role");
                if (!tVar11.equals(tVarA11)) {
                    return new androidx.room.m0.a(false, "itinerary_guest_role(com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity).\n Expected:\n" + tVar11 + "\n Found:\n" + tVarA11);
                }
                LinkedHashMap linkedHashMap12 = new LinkedHashMap();
                linkedHashMap12.put("guest_id", new m9.t.a("guest_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap12.put("relationship", new m9.t.a("relationship", "TEXT", true, 2, (String) null, 1));
                LinkedHashSet linkedHashSet14 = new LinkedHashSet();
                linkedHashSet14.add(new m9.t.c("guest", "CASCADE", "NO ACTION", CollectionsKt.listOf("guest_id"), CollectionsKt.listOf("id")));
                m9.t tVar12 = new m9.t("guest_relationship", linkedHashMap12, linkedHashSet14, new LinkedHashSet());
                m9.t tVarA12 = bVar.a(connection, "guest_relationship");
                if (!tVar12.equals(tVarA12)) {
                    return new androidx.room.m0.a(false, "guest_relationship(com.disney.wdpro.itinerary_cache.model.entity.GuestRelationshipEntity).\n Expected:\n" + tVar12 + "\n Found:\n" + tVarA12);
                }
                LinkedHashMap linkedHashMap13 = new LinkedHashMap();
                linkedHashMap13.put("facility_itinerary_id", new m9.t.a("facility_itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap13.put("facility_id", new m9.t.a("facility_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("facility_name", new m9.t.a("facility_name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("facility_avatar_url", new m9.t.a("facility_avatar_url", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("land", new m9.t.a("land", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("location", new m9.t.a("location", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("resort_area", new m9.t.a("resort_area", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("resort_check_in_time", new m9.t.a("resort_check_in_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("resort_check_out_time", new m9.t.a("resort_check_out_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap13.put("dine_event", new m9.t.a("dine_event", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet15 = new LinkedHashSet();
                linkedHashSet15.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("facility_itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar13 = new m9.t("itinerary_facility_item", linkedHashMap13, linkedHashSet15, new LinkedHashSet());
                m9.t tVarA13 = bVar.a(connection, "itinerary_facility_item");
                if (!tVar13.equals(tVarA13)) {
                    return new androidx.room.m0.a(false, "itinerary_facility_item(com.disney.wdpro.itinerary_cache.model.entity.ItineraryFacilityItemEntity).\n Expected:\n" + tVar13 + "\n Found:\n" + tVarA13);
                }
                LinkedHashMap linkedHashMap14 = new LinkedHashMap();
                linkedHashMap14.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap14.put("confirmation_number", new m9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("meal_period", new m9.t.a("meal_period", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("credit_card_guaranteed", new m9.t.a("credit_card_guaranteed", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap14.put("allergies", new m9.t.a("allergies", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("special_request", new m9.t.a("special_request", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("dining_asset", new m9.t.a("dining_asset", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("dining_addons", new m9.t.a("dining_addons", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("specialRequests", new m9.t.a("specialRequests", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("allergies_list", new m9.t.a("allergies_list", "TEXT", false, 0, (String) null, 1));
                linkedHashMap14.put("prepaid", new m9.t.a("prepaid", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet16 = new LinkedHashSet();
                linkedHashSet16.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar14 = new m9.t("dining_item", linkedHashMap14, linkedHashSet16, new LinkedHashSet());
                m9.t tVarA14 = bVar.a(connection, "dining_item");
                if (!tVar14.equals(tVarA14)) {
                    return new androidx.room.m0.a(false, "dining_item(com.disney.wdpro.itinerary_cache.model.entity.DiningItemEntity).\n Expected:\n" + tVar14 + "\n Found:\n" + tVarA14);
                }
                LinkedHashMap linkedHashMap15 = new LinkedHashMap();
                linkedHashMap15.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap15.put("kind", new m9.t.a("kind", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("sub_type", new m9.t.a("sub_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("all_day", new m9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("multiple_experiencies", new m9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("multiple_locations", new m9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("multi_day", new m9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("multiple_parks", new m9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("guests_with_redemptions_remaining", new m9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("productName", new m9.t.a("productName", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("reservation_type", new m9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("override_times", new m9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("displayStartDate", new m9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("displayStartTime", new m9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("displayEndDate", new m9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("displayEndTime", new m9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("showStartTime", new m9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("operationalDay", new m9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("slot", new m9.t.a("slot", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("recommendation", new m9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("assets", new m9.t.a("assets", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("experience_ends_before_park_close", new m9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap15.put("show_start_date_time", new m9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap15.put("show_end_date_time", new m9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet17 = new LinkedHashSet();
                linkedHashSet17.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar15 = new m9.t("fast_pass_item", linkedHashMap15, linkedHashSet17, new LinkedHashSet());
                m9.t tVarA15 = bVar.a(connection, "fast_pass_item");
                if (!tVar15.equals(tVarA15)) {
                    return new androidx.room.m0.a(false, "fast_pass_item(com.disney.wdpro.itinerary_cache.model.entity.FastPassItemEntity).\n Expected:\n" + tVar15 + "\n Found:\n" + tVarA15);
                }
                LinkedHashMap linkedHashMap16 = new LinkedHashMap();
                linkedHashMap16.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap16.put("sub_type", new m9.t.a("sub_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap16.put("entitlement_name", new m9.t.a("entitlement_name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap16.put("mobile_order_available", new m9.t.a("mobile_order_available", "INTEGER", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet18 = new LinkedHashSet();
                linkedHashSet18.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar16 = new m9.t("non_bookable_item", linkedHashMap16, linkedHashSet18, new LinkedHashSet());
                m9.t tVarA16 = bVar.a(connection, "non_bookable_item");
                if (!tVar16.equals(tVarA16)) {
                    return new androidx.room.m0.a(false, "non_bookable_item(com.disney.wdpro.itinerary_cache.model.entity.NonBookableItemEntity).\n Expected:\n" + tVar16 + "\n Found:\n" + tVarA16);
                }
                LinkedHashMap linkedHashMap17 = new LinkedHashMap();
                linkedHashMap17.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap17.put("facility_name", new m9.t.a("facility_name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap17.put("entitlement_name", new m9.t.a("entitlement_name", "TEXT", false, 0, (String) null, 1));
                linkedHashMap17.put("description", new m9.t.a("description", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet19 = new LinkedHashSet();
                linkedHashSet19.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar17 = new m9.t("personal_schedule_item", linkedHashMap17, linkedHashSet19, new LinkedHashSet());
                m9.t tVarA17 = bVar.a(connection, "personal_schedule_item");
                if (!tVar17.equals(tVarA17)) {
                    return new androidx.room.m0.a(false, "personal_schedule_item(com.disney.wdpro.itinerary_cache.model.entity.PersonalScheduleItemEntity).\n Expected:\n" + tVar17 + "\n Found:\n" + tVarA17);
                }
                LinkedHashMap linkedHashMap18 = new LinkedHashMap();
                linkedHashMap18.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap18.put("confirmation_number", new m9.t.a("confirmation_number", "TEXT", false, 0, (String) null, 1));
                linkedHashMap18.put("credit_card_guaranteed", new m9.t.a("credit_card_guaranteed", "INTEGER", true, 0, (String) null, 1));
                LinkedHashSet linkedHashSet20 = new LinkedHashSet();
                linkedHashSet20.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar18 = new m9.t("ndre_item", linkedHashMap18, linkedHashSet20, new LinkedHashSet());
                m9.t tVarA18 = bVar.a(connection, "ndre_item");
                if (!tVar18.equals(tVarA18)) {
                    return new androidx.room.m0.a(false, "ndre_item(com.disney.wdpro.itinerary_cache.model.entity.NDREItemEntity).\n Expected:\n" + tVar18 + "\n Found:\n" + tVarA18);
                }
                LinkedHashMap linkedHashMap19 = new LinkedHashMap();
                linkedHashMap19.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap19.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("kind", new m9.t.a("kind", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("all_day", new m9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("multiple_experiencies", new m9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("multiple_locations", new m9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("multiple_parks", new m9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("guests_with_redemptions_remaining", new m9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("productName", new m9.t.a("productName", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("reservation_type", new m9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("override_times", new m9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("displayStartDate", new m9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("displayStartTime", new m9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("displayEndDate", new m9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("displayEndTime", new m9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("showStartTime", new m9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("operationalDay", new m9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("slot", new m9.t.a("slot", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("recommendation", new m9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("assets", new m9.t.a("assets", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("experience_ends_before_park_close", new m9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap19.put("show_start_date_time", new m9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap19.put("show_end_date_time", new m9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet21 = new LinkedHashSet();
                linkedHashSet21.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar19 = new m9.t("fds_item", linkedHashMap19, linkedHashSet21, new LinkedHashSet());
                m9.t tVarA19 = bVar.a(connection, "fds_item");
                if (!tVar19.equals(tVarA19)) {
                    return new androidx.room.m0.a(false, "fds_item(com.disney.wdpro.itinerary_cache.model.entity.FDSItemEntity).\n Expected:\n" + tVar19 + "\n Found:\n" + tVarA19);
                }
                LinkedHashMap linkedHashMap20 = new LinkedHashMap();
                linkedHashMap20.put("id", new m9.t.a("id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap20.put("logged_in_guest_id", new m9.t.a("logged_in_guest_id", "TEXT", true, 0, (String) null, 1));
                linkedHashMap20.put("destination_id", new m9.t.a("destination_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap20.put("on_boarding_party_today", new m9.t.a("on_boarding_party_today", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap20.put("friends", new m9.t.a("friends", "TEXT", false, 0, (String) null, 1));
                linkedHashMap20.put("profiles", new m9.t.a("profiles", "TEXT", false, 0, (String) null, 1));
                m9.t tVar20 = new m9.t("itinerary_response", linkedHashMap20, new LinkedHashSet(), new LinkedHashSet());
                m9.t tVarA20 = bVar.a(connection, "itinerary_response");
                if (!tVar20.equals(tVarA20)) {
                    return new androidx.room.m0.a(false, "itinerary_response(com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity).\n Expected:\n" + tVar20 + "\n Found:\n" + tVarA20);
                }
                LinkedHashMap linkedHashMap21 = new LinkedHashMap();
                linkedHashMap21.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap21.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("kind", new m9.t.a("kind", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("all_day", new m9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("multiple_experiencies", new m9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("multiple_locations", new m9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("multi_day", new m9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("multiple_parks", new m9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("guests_with_redemptions_remaining", new m9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("productName", new m9.t.a("productName", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("reservation_type", new m9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("override_times", new m9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("displayStartDate", new m9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("displayStartTime", new m9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("displayEndDate", new m9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("displayEndTime", new m9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("showStartTime", new m9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("operationalDay", new m9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("slot", new m9.t.a("slot", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("recommendation", new m9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("assets", new m9.t.a("assets", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("experience_ends_before_park_close", new m9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap21.put("show_start_date_time", new m9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap21.put("show_end_date_time", new m9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet22 = new LinkedHashSet();
                linkedHashSet22.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar21 = new m9.t("line_entitlement_item", linkedHashMap21, linkedHashSet22, new LinkedHashSet());
                m9.t tVarA21 = bVar.a(connection, "line_entitlement_item");
                if (!tVar21.equals(tVarA21)) {
                    return new androidx.room.m0.a(false, "line_entitlement_item(com.disney.wdpro.itinerary_cache.model.entity.LineEntitlementItemEntity).\n Expected:\n" + tVar21 + "\n Found:\n" + tVarA21);
                }
                LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                linkedHashMap22.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap22.put("features", new m9.t.a("features", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet23 = new LinkedHashSet();
                linkedHashSet23.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar22 = new m9.t("genie_plus_item", linkedHashMap22, linkedHashSet23, new LinkedHashSet());
                m9.t tVarA22 = bVar.a(connection, "genie_plus_item");
                if (!tVar22.equals(tVarA22)) {
                    return new androidx.room.m0.a(false, "genie_plus_item(com.disney.wdpro.itinerary_cache.model.entity.GeniePlusItemEntity).\n Expected:\n" + tVar22 + "\n Found:\n" + tVarA22);
                }
                LinkedHashMap linkedHashMap23 = new LinkedHashMap();
                linkedHashMap23.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap23.put("boardingGroup", new m9.t.a("boardingGroup", "TEXT", false, 0, (String) null, 1));
                linkedHashMap23.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap23.put("lineWaitTime", new m9.t.a("lineWaitTime", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap23.put("expectedSummoningTime", new m9.t.a("expectedSummoningTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap23.put("contentId", new m9.t.a("contentId", "TEXT", false, 0, (String) null, 1));
                linkedHashMap23.put("redeemWithBarcode", new m9.t.a("redeemWithBarcode", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap23.put("queueId", new m9.t.a("queueId", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet24 = new LinkedHashSet();
                linkedHashSet24.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar23 = new m9.t("virtual_queue_item", linkedHashMap23, linkedHashSet24, new LinkedHashSet());
                m9.t tVarA23 = bVar.a(connection, "virtual_queue_item");
                if (!tVar23.equals(tVarA23)) {
                    return new androidx.room.m0.a(false, "virtual_queue_item(com.disney.wdpro.itinerary_cache.model.entity.VirtualQueueItemEntity).\n Expected:\n" + tVar23 + "\n Found:\n" + tVarA23);
                }
                LinkedHashMap linkedHashMap24 = new LinkedHashMap();
                linkedHashMap24.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap24.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("kind", new m9.t.a("kind", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("all_day", new m9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("multiple_experiencies", new m9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("multiple_locations", new m9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("multi_day", new m9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("multiple_parks", new m9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("guests_with_redemptions_remaining", new m9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("productName", new m9.t.a("productName", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("reservation_type", new m9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("override_times", new m9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("displayStartDate", new m9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("displayStartTime", new m9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("displayEndDate", new m9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("displayEndTime", new m9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("showStartTime", new m9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("operationalDay", new m9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("slot", new m9.t.a("slot", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("recommendation", new m9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("assets", new m9.t.a("assets", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("experience_ends_before_park_close", new m9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap24.put("show_start_date_time", new m9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap24.put("show_end_date_time", new m9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet25 = new LinkedHashSet();
                linkedHashSet25.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar24 = new m9.t("flex_entitlement_item", linkedHashMap24, linkedHashSet25, new LinkedHashSet());
                m9.t tVarA24 = bVar.a(connection, "flex_entitlement_item");
                if (!tVar24.equals(tVarA24)) {
                    return new androidx.room.m0.a(false, "flex_entitlement_item(com.disney.wdpro.itinerary_cache.model.entity.FlexEntitlementItemEntity).\n Expected:\n" + tVar24 + "\n Found:\n" + tVarA24);
                }
                LinkedHashMap linkedHashMap25 = new LinkedHashMap();
                linkedHashMap25.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap25.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("kind", new m9.t.a("kind", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("all_day", new m9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("multiple_experiencies", new m9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("multiple_locations", new m9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("multi_day", new m9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("multiple_parks", new m9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("guests_with_redemptions_remaining", new m9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("productName", new m9.t.a("productName", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("reservation_type", new m9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("override_times", new m9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("displayStartDate", new m9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("displayStartTime", new m9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("displayEndDate", new m9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("displayEndTime", new m9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("showStartTime", new m9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("operationalDay", new m9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("slot", new m9.t.a("slot", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("recommendation", new m9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("assets", new m9.t.a("assets", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("experience_ends_before_park_close", new m9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap25.put("show_start_date_time", new m9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap25.put("show_end_date_time", new m9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet26 = new LinkedHashSet();
                linkedHashSet26.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar25 = new m9.t("premium_entitlement_item", linkedHashMap25, linkedHashSet26, new LinkedHashSet());
                m9.t tVarA25 = bVar.a(connection, "premium_entitlement_item");
                if (!tVar25.equals(tVarA25)) {
                    return new androidx.room.m0.a(false, "premium_entitlement_item(com.disney.wdpro.itinerary_cache.model.entity.PremiumEntitlementItemEntity).\n Expected:\n" + tVar25 + "\n Found:\n" + tVarA25);
                }
                LinkedHashMap linkedHashMap26 = new LinkedHashMap();
                linkedHashMap26.put("itinerary_id", new m9.t.a("itinerary_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap26.put("status", new m9.t.a("status", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("kind", new m9.t.a("kind", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("all_day", new m9.t.a("all_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("multiple_experiencies", new m9.t.a("multiple_experiencies", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("multiple_locations", new m9.t.a("multiple_locations", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("multi_day", new m9.t.a("multi_day", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("multiple_parks", new m9.t.a("multiple_parks", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("guests_with_redemptions_remaining", new m9.t.a("guests_with_redemptions_remaining", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("productName", new m9.t.a("productName", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("reservation_type", new m9.t.a("reservation_type", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("override_times", new m9.t.a("override_times", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("displayStartDate", new m9.t.a("displayStartDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("displayStartTime", new m9.t.a("displayStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("displayEndDate", new m9.t.a("displayEndDate", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("displayEndTime", new m9.t.a("displayEndTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("showStartTime", new m9.t.a("showStartTime", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("operationalDay", new m9.t.a("operationalDay", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("slot", new m9.t.a("slot", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("modifiable", new m9.t.a("modifiable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("cancellable", new m9.t.a("cancellable", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("recommendation", new m9.t.a("recommendation", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("assets", new m9.t.a("assets", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("experience_ends_before_park_close", new m9.t.a("experience_ends_before_park_close", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap26.put("show_start_date_time", new m9.t.a("show_start_date_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap26.put("show_end_date_time", new m9.t.a("show_end_date_time", "TEXT", false, 0, (String) null, 1));
                LinkedHashSet linkedHashSet27 = new LinkedHashSet();
                linkedHashSet27.add(new m9.t.c("itinerary_item", "CASCADE", "NO ACTION", CollectionsKt.listOf("itinerary_id"), CollectionsKt.listOf("id")));
                m9.t tVar26 = new m9.t("resort_hotel_benefit_item", linkedHashMap26, linkedHashSet27, new LinkedHashSet());
                m9.t tVarA26 = bVar.a(connection, "resort_hotel_benefit_item");
                if (tVar26.equals(tVarA26)) {
                    return new androidx.room.m0.a(true, (String) null);
                }
                return new androidx.room.m0.a(false, "resort_hotel_benefit_item(com.disney.wdpro.itinerary_cache.model.entity.ResortHotelBenefitItemEntity).\n Expected:\n" + tVar26 + "\n Found:\n" + tVarA26);
            }
        };
    }
}
