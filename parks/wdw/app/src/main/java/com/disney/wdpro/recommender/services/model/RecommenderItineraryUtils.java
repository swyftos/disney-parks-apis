package com.disney.wdpro.recommender.services.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import com.disney.wdpro.dinecheckin.services.walkup.model.LocationWaitTime;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;
import com.disney.wdpro.recommender.RecommenderBlankDateException;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.di.genie_day.GenieDayOrderInfoRepository;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModelImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModelImpl;
import com.disney.wdpro.recommender.core.model.FacilityFacetId;
import com.disney.wdpro.recommender.core.model.FacilityFacetIdKt;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.fastpass.ReservationType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryFacilityItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrOlciEligibility;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.disney.wdpro.service.model.resort_dlr.OlciEligibilityStatus;
import com.disney.wdpro.service.model.virtual_queue.BoardingGroupType;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueStatus;
import com.disney.wdpro.support.calendar.d;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.google.common.collect.b0;
import com.google.common.collect.g2;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.l;
import so.m;
import so.n;
import so.o;
import so.q;
import so.r;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtils;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderItineraryUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String EXPIRED = "expired";

    @NotNull
    private static final String MULTIPLE = "multiple";

    @NotNull
    private static final String NOW = "now";

    @NotNull
    private static final String OLCI_ELIGIBLE = "OLCI_ELIGIBLE";

    @NotNull
    private static final String RELEASED = "released";

    @Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J3\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u0004\u0018\u00010\u00192\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0019¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u0004\u0018\u00010\u00192\u0006\u00101\u001a\u00020.2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`6¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`6¢\u0006\u0004\b9\u00108J\u001d\u0010:\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`6¢\u0006\u0004\b:\u00108J\u001d\u0010<\u001a\u0012\u0012\u0004\u0012\u00020;04j\b\u0012\u0004\u0012\u00020;`6¢\u0006\u0004\b<\u00108J\u001b\u0010@\u001a\u00020?2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u0004¢\u0006\u0004\b@\u0010AJ)\u0010E\u001a\b\u0012\u0004\u0012\u0002050B2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002050B2\u0006\u0010D\u001a\u00020!¢\u0006\u0004\bE\u0010FJ!\u0010G\u001a\b\u0012\u0004\u0012\u0002050B2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002050B¢\u0006\u0004\bG\u0010HJ\u001d\u0010I\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010'\u001a\u00020\u0019¢\u0006\u0004\bL\u0010MJ\u001d\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bP\u0010QJI\u0010W\u001a&\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010O\u0018\u00010Uj\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010O\u0018\u0001`V2\u0006\u0010R\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bW\u0010XJ%\u0010Y\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bY\u0010ZJ'\u0010]\u001a\u00020\u00152\b\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010T\u001a\u00020S¢\u0006\u0004\b]\u0010^J'\u0010a\u001a\u00020O2\u0006\u0010_\u001a\u00020O2\b\u0010`\u001a\u0004\u0018\u00010O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\ba\u0010bJ-\u0010e\u001a\u00020d2\u0006\u0010R\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010c\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010B¢\u0006\u0004\be\u0010fJ-\u0010g\u001a\u00020d2\u0006\u0010R\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010c\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010B¢\u0006\u0004\bg\u0010fJ\u001b\u0010i\u001a\u00020\u001c*\u00020\u001c2\b\b\u0002\u0010h\u001a\u00020\u0015¢\u0006\u0004\bi\u0010jJ\u0019\u0010l\u001a\u00020\u001c2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\bl\u0010mJ\u001d\u0010n\u001a\u00020\u00152\u0006\u0010R\u001a\u00020\u00192\u0006\u0010D\u001a\u00020!¢\u0006\u0004\bn\u0010oJ\u001f\u0010q\u001a\u0004\u0018\u00010p2\u0006\u0010R\u001a\u0002052\u0006\u0010D\u001a\u00020!¢\u0006\u0004\bq\u0010rJE\u0010v\u001a\n\u0012\u0004\u0012\u00020u\u0018\u00010B2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002050B2\u0006\u0010D\u001a\u00020!2\u0006\u0010s\u001a\u00020\u00152\b\b\u0002\u0010t\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bx\u0010yJ%\u0010}\u001a\u00020\u00152\u0006\u0010z\u001a\u00020\u001c2\u0006\u0010|\u001a\u00020{2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b}\u0010~J9\u0010\u0082\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010\u0080\u00012\u0006\u0010|\u001a\u00020{2\u0006\u0010\u007f\u001a\u00020O2\u0006\u0010z\u001a\u00020\u001c¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J]\u0010\u0085\u0001\u001a0\u0012\u0004\u0012\u00020\u001c\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010B0Uj\u0017\u0012\u0004\u0012\u00020\u001c\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010B`V2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00190B2\u0007\u0010\u0012\u001a\u00030\u0084\u00012\u0006\u0010T\u001a\u00020S¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0019\u0010\u0088\u0001\u001a\u00020\u00152\u0007\u0010\u0087\u0001\u001a\u000205¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J!\u0010\u008a\u0001\u001a\u00020\u00152\u0007\u0010\u0087\u0001\u001a\u0002052\u0006\u0010\"\u001a\u00020!¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\"\u0010\u008e\u0001\u001a\u00020\u00152\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u0010\"\u001a\u00020!¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0090\u0001\u001a\u00020\u00152\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010\u0092\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0093\u0001R\u0017\u0010\u0095\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0093\u0001R\u0017\u0010\u0096\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0093\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0093\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtils$Companion;", "", "<init>", "()V", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryEntities", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "resortCardManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "myPlansDashboardRepository", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "", "hasFuturePlans", "Lcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;", "orderInfoRepository", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "transformItineraryEntitiesToItems", "(Ljava/util/List;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;Landroid/content/Context;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;ZLcom/disney/wdpro/recommender/core/di/genie_day/GenieDayOrderInfoRepository;)Ljava/util/List;", "", "slot", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;", "determineSlotForParkPass", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "ownerSwid", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "transformItineraryEntitiesToLinkedGuests", "(Ljava/util/List;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Ljava/lang/String;)Ljava/util/List;", "itineraryItem", "Lcom/disney/wdpro/opp/dine/service/model/OppOrderWrapper;", "transformItineraryItemToOppOrderWrapper", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/opp/dine/service/model/OppOrderWrapper;", "oppOrderWrapper", "transformOppOrderWrapperToItineraryItem", "(Lcom/disney/wdpro/opp/dine/service/model/OppOrderWrapper;)Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "transformItineraryItemToReservation", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "reservation", "transformReservationToItineraryItem", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lkotlin/Comparator;", "sortUIRecommenderItems", "()Ljava/util/Comparator;", "sortUIRecommenderPreArrivalRecommendedItems", "sortUIRecommenderPreArrivalMustDos", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "sortRecommenderGenieCardDataModels", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;", "itineraryItems", "", "reorderNonStandardVQs", "(Ljava/util/List;)V", "", "uiRecommenderItems", "themer", "postSortVQWorkaround", "(Ljava/util/List;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Ljava/util/List;", "moveBoardingGroupOVQsAfterPPandRA", "(Ljava/util/List;)Ljava/util/List;", "getFormattedQueue", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "determineVQTypeEnum", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "expiresAt", "Ljava/util/Date;", "getVQProgressExpiresAtDate", "(Ljava/lang/String;Lcom/disney/wdpro/commons/x;)Ljava/util/Date;", "item", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "determineDateTimeRange", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)Ljava/util/HashMap;", "isDateTimeRangeAllDay", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)Z", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "dateTimeRange", "verifyDateTimeRangeAsAllDay", "(Lcom/disney/wdpro/recommender/services/model/DateTimeRange;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)Z", "startDateTime", "endDateTime", "determineEndDate", "(Ljava/util/Date;Ljava/util/Date;Lcom/disney/wdpro/commons/x;)Ljava/util/Date;", "linkedGuest", "", "determineMetaTierLevel", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;Ljava/util/List;)I", "determinePriorityLevel", "includeHash", "ensureColorFormat", "(Ljava/lang/String;Z)Ljava/lang/String;", "imageType", "convertIOSImageTypeToAndroid", "(Ljava/lang/String;)Ljava/lang/String;", "passesJoinVirtualQueueEligibilityCheck", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Z", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "getMustDosGroupTypeData", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "isPrearrival", "isWDW", "Lso/o;", "convertUIRecommenderItemsToMapPins", "(Ljava/util/List;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;ZZLcom/disney/wdpro/commons/x;)Ljava/util/List;", "getSiteScheme", "(Lcom/disney/wdpro/service/business/DestinationCode;)Ljava/lang/String;", "parkId", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "isPreParkOpen", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Lcom/disney/wdpro/commons/x;)Z", "date", "Lkotlin/Pair;", "", "getParkHours", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Ljava/util/Date;Ljava/lang/String;)Lkotlin/Pair;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "determineParkHoppingStartAndEndTimes", "(Ljava/util/List;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/analytics/o;)Ljava/util/HashMap;", "uiRecommenderItem", "itemContainsLLFooter", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Z", "itemContainsGeniePlusFooter", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Z", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "statusInfo", "isGeniePlusFooter", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Z", "isLLFooter", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;)Z", RecommenderItineraryUtils.OLCI_ELIGIBLE, "Ljava/lang/String;", "MULTIPLE", "NOW", "EXPIRED", "RELEASED", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecommenderItineraryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryUtils.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1985:1\n774#2:1986\n865#2,2:1987\n1869#2:1989\n1761#2,3:1990\n1563#2:1993\n1634#2,3:1994\n1563#2:1999\n1634#2,3:2000\n1870#2:2005\n3301#2,10:2006\n1869#2,2:2016\n3301#2,10:2018\n1869#2,2:2028\n1374#2:2030\n1460#2,5:2031\n774#2:2036\n865#2,2:2037\n1669#2,8:2039\n1563#2:2047\n1634#2,3:2048\n774#2:2051\n865#2,2:2052\n388#2,7:2054\n388#2,7:2061\n774#2:2068\n865#2,2:2069\n774#2:2071\n865#2,2:2072\n388#2,7:2074\n295#2:2081\n296#2:2084\n1869#2:2085\n1563#2:2086\n1634#2,3:2087\n1870#2:2090\n1869#2:2091\n295#2,2:2092\n1870#2:2095\n295#2,2:2096\n774#2:2098\n865#2,2:2099\n1504#2:2101\n1534#2,3:2102\n1537#2,3:2112\n1252#2,2:2116\n1068#2:2118\n1056#2:2119\n1255#2:2120\n1761#2,3:2121\n1761#2,3:2124\n37#3,2:1997\n37#3,2:2003\n12970#4,2:2082\n1#5:2094\n382#6,7:2105\n413#6:2115\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryUtils.kt\ncom/disney/wdpro/recommender/core/utils/RecommenderItineraryUtils$Companion\n*L\n120#1:1986\n120#1:1987,2\n121#1:1989\n292#1:1990,3\n335#1:1993\n335#1:1994,3\n393#1:1999\n393#1:2000,3\n121#1:2005\n421#1:2006,10\n427#1:2016,2\n443#1:2018,10\n446#1:2028,2\n478#1:2030\n478#1:2031,5\n479#1:2036\n479#1:2037,2\n480#1:2039,8\n481#1:2047\n481#1:2048,3\n674#1:2051\n674#1:2052,2\n680#1:2054,7\n690#1:2061,7\n695#1:2068\n695#1:2069,2\n713#1:2071\n713#1:2072,2\n719#1:2074,7\n1014#1:2081\n1014#1:2084\n1168#1:2085\n1176#1:2086\n1176#1:2087,3\n1168#1:2090\n1189#1:2091\n1396#1:2092,2\n1189#1:2095\n1875#1:2096,2\n1884#1:2098\n1884#1:2099,2\n1885#1:2101\n1885#1:2102,3\n1885#1:2112,3\n1903#1:2116,2\n1904#1:2118\n1905#1:2119\n1903#1:2120\n1917#1:2121,3\n1926#1:2124,3\n335#1:1997,2\n393#1:2003,2\n1015#1:2082,2\n1885#1:2105,7\n1903#1:2115\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;

            static {
                int[] iArr = new int[VQTypeEnum.values().length];
                try {
                    iArr[VQTypeEnum.OpenSingle.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VQTypeEnum.OpenMultiple.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VQTypeEnum.UpcomingSingle.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[VQTypeEnum.UpcomingMultiple.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[VQTypeEnum.InQueue.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[VQTypeEnum.Summoned.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[VQTypeEnum.Backup.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[VQTypeEnum.Expired.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[VQTypeEnum.Released.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[ItineraryItem.ItemType.values().length];
                try {
                    iArr2[ItineraryItem.ItemType.RESORT.ordinal()] = 1;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr2[ItineraryItem.ItemType.PP.ordinal()] = 2;
                } catch (NoSuchFieldError unused11) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[ItineraryItem.ItemSubType.values().length];
                try {
                    iArr3[ItineraryItem.ItemSubType.DAS.ordinal()] = 1;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.FDS.ordinal()] = 2;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.RDS.ordinal()] = 3;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.LRT.ordinal()] = 4;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.NOI.ordinal()] = 5;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.GNI.ordinal()] = 6;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.AGSR.ordinal()] = 7;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr3[ItineraryItem.ItemSubType.ADR.ordinal()] = 8;
                } catch (NoSuchFieldError unused19) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String convertIOSImageTypeToAndroid$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "";
            }
            return companion.convertIOSImageTypeToAndroid(str);
        }

        public static /* synthetic */ List convertUIRecommenderItemsToMapPins$default(Companion companion, List list, RecommenderThemer recommenderThemer, boolean z, boolean z2, x xVar, int i, Object obj) {
            if ((i & 8) != 0) {
                z2 = true;
            }
            return companion.convertUIRecommenderItemsToMapPins(list, recommenderThemer, z, z2, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$0$2(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$1$1(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$2$8(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$3$4(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$4$4(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$5$4(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l convertUIRecommenderItemsToMapPins$lambda$0$6$4(Ref.ObjectRef objectRef) {
            return (l) objectRef.element;
        }

        public static /* synthetic */ String ensureColorFormat$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return companion.ensureColorFormat(str, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sortRecommenderGenieCardDataModels$lambda$0(RecommenderGenieCardDataModel recommenderGenieCardDataModel, RecommenderGenieCardDataModel recommenderGenieCardDataModel2) {
            b0 b0VarK = b0.k();
            UIRecommenderItem uiRecommenderItem = recommenderGenieCardDataModel.get_uiRecommenderItem();
            Date startDate = uiRecommenderItem != null ? uiRecommenderItem.getStartDate() : null;
            UIRecommenderItem uiRecommenderItem2 = recommenderGenieCardDataModel2.get_uiRecommenderItem();
            b0 b0VarG = b0VarK.g(startDate, uiRecommenderItem2 != null ? uiRecommenderItem2.getStartDate() : null, g2.natural().nullsLast());
            UIRecommenderItem uiRecommenderItem3 = recommenderGenieCardDataModel.get_uiRecommenderItem();
            Integer numValueOf = uiRecommenderItem3 != null ? Integer.valueOf(uiRecommenderItem3.getPriorityLevel()) : null;
            UIRecommenderItem uiRecommenderItem4 = recommenderGenieCardDataModel2.get_uiRecommenderItem();
            b0 b0VarG2 = b0VarG.g(numValueOf, uiRecommenderItem4 != null ? Integer.valueOf(uiRecommenderItem4.getPriorityLevel()) : null, g2.natural().nullsLast());
            UIRecommenderItem uiRecommenderItem5 = recommenderGenieCardDataModel.get_uiRecommenderItem();
            Date endDate = uiRecommenderItem5 != null ? uiRecommenderItem5.getEndDate() : null;
            UIRecommenderItem uiRecommenderItem6 = recommenderGenieCardDataModel2.get_uiRecommenderItem();
            b0 b0VarG3 = b0VarG2.g(endDate, uiRecommenderItem6 != null ? uiRecommenderItem6.getEndDate() : null, g2.natural().nullsLast());
            UIRecommenderItem uiRecommenderItem7 = recommenderGenieCardDataModel.get_uiRecommenderItem();
            String name = uiRecommenderItem7 != null ? uiRecommenderItem7.getName() : null;
            UIRecommenderItem uiRecommenderItem8 = recommenderGenieCardDataModel2.get_uiRecommenderItem();
            b0 b0VarG4 = b0VarG3.g(name, uiRecommenderItem8 != null ? uiRecommenderItem8.getName() : null, g2.natural().nullsLast());
            UIRecommenderItem uiRecommenderItem9 = recommenderGenieCardDataModel.get_uiRecommenderItem();
            String facilityName = uiRecommenderItem9 != null ? uiRecommenderItem9.getFacilityName() : null;
            UIRecommenderItem uiRecommenderItem10 = recommenderGenieCardDataModel2.get_uiRecommenderItem();
            return b0VarG4.g(facilityName, uiRecommenderItem10 != null ? uiRecommenderItem10.getFacilityName() : null, g2.natural().nullsLast()).j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sortUIRecommenderItems$lambda$0(UIRecommenderItem uIRecommenderItem, UIRecommenderItem uIRecommenderItem2) {
            return b0.k().g(Integer.valueOf(uIRecommenderItem.metaTier()), Integer.valueOf(uIRecommenderItem2.metaTier()), g2.natural().nullsLast()).g(uIRecommenderItem.getStartDate(), uIRecommenderItem2.getStartDate(), g2.natural().nullsLast()).g(Integer.valueOf(uIRecommenderItem.getPriorityLevel()), Integer.valueOf(uIRecommenderItem2.getPriorityLevel()), g2.natural().nullsLast()).g(uIRecommenderItem.getEndDate(), uIRecommenderItem2.getEndDate(), g2.natural().nullsLast()).g(uIRecommenderItem.getId(), uIRecommenderItem2.getId(), g2.natural().nullsLast()).g(uIRecommenderItem.getName(), uIRecommenderItem2.getName(), g2.natural().nullsLast()).g(uIRecommenderItem.getFacilityName(), uIRecommenderItem2.getFacilityName(), g2.natural().nullsLast()).j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sortUIRecommenderPreArrivalMustDos$lambda$0(UIRecommenderItem uIRecommenderItem, UIRecommenderItem uIRecommenderItem2) {
            Boolean hasAvailability;
            Boolean hasAvailability2;
            b0 b0VarK = b0.k();
            ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
            boolean zBooleanValue = false;
            boolean zBooleanValue2 = (itineraryItem == null || (hasAvailability2 = itineraryItem.getHasAvailability()) == null) ? false : hasAvailability2.booleanValue();
            ItineraryItem itineraryItem2 = uIRecommenderItem2.getItineraryItem();
            if (itineraryItem2 != null && (hasAvailability = itineraryItem2.getHasAvailability()) != null) {
                zBooleanValue = hasAvailability.booleanValue();
            }
            return b0VarK.i(zBooleanValue2, zBooleanValue).g(uIRecommenderItem.getName(), uIRecommenderItem2.getName(), g2.natural().nullsLast()).g(uIRecommenderItem.getFacilityName(), uIRecommenderItem2.getFacilityName(), g2.natural().nullsLast()).j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int sortUIRecommenderPreArrivalRecommendedItems$lambda$0(UIRecommenderItem uIRecommenderItem, UIRecommenderItem uIRecommenderItem2) {
            Double score;
            Double score2;
            b0 b0VarK = b0.k();
            ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
            double dDoubleValue = 0.0d;
            Double dValueOf = Double.valueOf((itineraryItem == null || (score2 = itineraryItem.getScore()) == null) ? 0.0d : score2.doubleValue());
            ItineraryItem itineraryItem2 = uIRecommenderItem2.getItineraryItem();
            if (itineraryItem2 != null && (score = itineraryItem2.getScore()) != null) {
                dDoubleValue = score.doubleValue();
            }
            return b0VarK.g(dValueOf, Double.valueOf(dDoubleValue), g2.natural().reversed()).g(uIRecommenderItem.getName(), uIRecommenderItem2.getName(), g2.natural().nullsLast()).g(uIRecommenderItem.getFacilityName(), uIRecommenderItem2.getFacilityName(), g2.natural().nullsLast()).j();
        }

        @NotNull
        public final String convertIOSImageTypeToAndroid(@Nullable String imageType) {
            Map<String, String> mapper = RecommenderGenieNextPlanDataModelImpl.INSTANCE.getMapper();
            String lowerCase = String.valueOf(imageType).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return mapper.getOrDefault(lowerCase, "STATIC");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:477:0x0e03  */
        /* JADX WARN: Code duplicated, block: B:490:0x0e6e  */
        /* JADX WARN: Code duplicated, block: B:492:0x0e71  */
        /* JADX WARN: Code duplicated, block: B:493:0x0e76  */
        /* JADX WARN: Code duplicated, block: B:495:0x0e7c  */
        /* JADX WARN: Code duplicated, block: B:496:0x0e81  */
        /* JADX WARN: Code duplicated, block: B:498:0x0e87  */
        /* JADX WARN: Code duplicated, block: B:504:0x0e9a  */
        /* JADX WARN: Code duplicated, block: B:505:0x0e9d  */
        /* JADX WARN: Code duplicated, block: B:516:0x0ecb  */
        /* JADX WARN: Code duplicated, block: B:546:0x1013  */
        /* JADX WARN: Code duplicated, block: B:553:0x1055  */
        /* JADX WARN: Code duplicated, block: B:556:0x1067  */
        /* JADX WARN: Code duplicated, block: B:557:0x1074  */
        /* JADX WARN: Code duplicated, block: B:560:0x10bc  */
        /* JADX WARN: Code duplicated, block: B:561:0x10c3  */
        /* JADX WARN: Code duplicated, block: B:564:0x10d5  */
        /* JADX WARN: Code duplicated, block: B:565:0x10da  */
        @Nullable
        public final List<o> convertUIRecommenderItemsToMapPins(@NotNull List<? extends UIRecommenderItem> uiRecommenderItems, @NotNull RecommenderThemer themer, boolean isPrearrival, boolean isWDW, @NotNull x time) throws NoWhenBranchMatchedException {
            Facility facility;
            l lVar;
            l lVar2;
            String detailsDeepLinkURL;
            ItineraryItem itineraryItem;
            String id;
            String recommendedArrivalTime;
            String strSubstringBefore;
            String recommendedArrivalTime2;
            String strSubstringBefore$default;
            String recommendedArrivalTime3;
            String strSubstringAfter$default;
            Action deepLink;
            l lVar3;
            l lVar4;
            String detailsDeepLinkURL2;
            String itemType;
            boolean z;
            String forecastedWaitTimeHeader;
            String forecastedWaitTime;
            String statusDescription;
            String strSubstringAfter$default2;
            String strTrimIndent;
            String str;
            ItineraryItem itineraryItem2;
            String id2;
            ItineraryItem itineraryItem3;
            DateTimeRange arrivalTimeRange;
            Action deepLink2;
            l lVar5;
            l lVar6;
            FacilityFacet facilityFacet;
            String strSubstringAfter$default3;
            n nVar;
            n nVar2;
            String id3;
            ItineraryQueuePosition vqPosition;
            String expiresAt;
            ItineraryQueuePosition vqPosition2;
            Integer boardingGroup;
            String str2;
            Object next;
            FacilityFacet facilityFacet2;
            List list;
            Action deepLink3;
            l lVar7;
            l lVar8;
            String id4;
            Action deepLink4;
            String lowerCase;
            DateTimeRange experienceTimeRange;
            Facility facility2;
            l lVar9;
            l lVar10;
            String id5;
            Action deepLink5;
            DateTimeRange experienceTimeRange2;
            Facility facility3;
            l lVar11;
            l lVar12;
            String id6;
            Action deepLink6;
            DateTimeRange experienceTimeRange3;
            Facility facility4;
            l lVar13;
            l lVar14;
            String id7;
            Action deepLink7;
            Intrinsics.checkNotNullParameter(uiRecommenderItems, "uiRecommenderItems");
            Intrinsics.checkNotNullParameter(themer, "themer");
            Intrinsics.checkNotNullParameter(time, "time");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = uiRecommenderItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) it.next();
                if (!isPrearrival || uIRecommenderItem.getIsExistingPlanItem()) {
                    String itemType2 = uIRecommenderItem.getItemType();
                    String str3 = "";
                    if (Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.STANDBY.getValue()) || Intrinsics.areEqual(itemType2, RecommenderConstants.ITINERARY_ITEM_ATTRACTION) || Intrinsics.areEqual(itemType2, RecommenderConstants.ITINERARY_ITEM_ENTERTAINMENT)) {
                        if (!uIRecommenderItem.getIsExistingPlanItem() && (facility = uIRecommenderItem.getFacility()) != null) {
                            Action.DeepLink deepLink8 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                Action primaryCTAAction = uIRecommenderItem.getPrimaryCTAAction();
                                if (primaryCTAAction == null) {
                                    DeepLinkNavigationEntry primaryDeepLink = uIRecommenderItem.getPrimaryDeepLink();
                                    deepLink = new Action.DeepLink(String.valueOf(primaryDeepLink != null ? (Uri) primaryDeepLink.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                } else {
                                    deepLink = primaryCTAAction;
                                }
                                String primaryCTALabel = uIRecommenderItem.getPrimaryCTALabel();
                                l lVar15 = new l(primaryCTALabel == null ? "" : primaryCTALabel, (Integer) null, (Integer) null, (m) null, deepLink, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                if (isWDW) {
                                    lVar = lVar15;
                                    lVar2 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink8, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                } else {
                                    lVar = lVar15;
                                }
                                detailsDeepLinkURL = uIRecommenderItem.getDetailsDeepLinkURL();
                                if (detailsDeepLinkURL != null) {
                                    objectRef.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    Unit unit = Unit.INSTANCE;
                                }
                                double latitude = facility.getLatitude();
                                double longitude = facility.getLongitude();
                                itineraryItem = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem != null || (id = itineraryItem.getExperienceId()) == null) {
                                    id = facility.getId();
                                }
                                String str4 = id;
                                Intrinsics.checkNotNull(str4);
                                String activityTypeIcon = uIRecommenderItem.getActivityTypeIcon();
                                recommendedArrivalTime = uIRecommenderItem.getRecommendedArrivalTime();
                                if (recommendedArrivalTime != null) {
                                    strSubstringBefore = StringsKt.substringBefore(recommendedArrivalTime, " - ", StringsKt.substringBefore$default(recommendedArrivalTime, " | ", (String) null, 2, (Object) null));
                                } else {
                                    strSubstringBefore = null;
                                }
                                String activityType = uIRecommenderItem.getActivityType();
                                String trimmedName = uIRecommenderItem.getTrimmedName();
                                ImageDefinition imageDefinition = new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
                                Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.f
                                    public final Object invoke() {
                                        return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$0$2(objectRef);
                                    }
                                });
                                String string = themer.getString(MerlinStringType.StandbyPlanTimeHeader);
                                recommendedArrivalTime2 = uIRecommenderItem.getRecommendedArrivalTime();
                                if (recommendedArrivalTime2 != null) {
                                    strSubstringBefore$default = StringsKt.substringBefore$default(recommendedArrivalTime2, " | ", (String) null, 2, (Object) null);
                                } else {
                                    strSubstringBefore$default = null;
                                }
                                n nVar3 = new n(string, strSubstringBefore$default);
                                String string2 = themer.getString(MerlinStringType.StandbyPlanForecastedWaitCta);
                                recommendedArrivalTime3 = uIRecommenderItem.getRecommendedArrivalTime();
                                if (recommendedArrivalTime3 != null) {
                                    strSubstringAfter$default = StringsKt.substringAfter$default(recommendedArrivalTime3, " | ", (String) null, 2, (Object) null);
                                } else {
                                    strSubstringAfter$default = null;
                                }
                                arrayList.add(new o(latitude, longitude, str4, activityTypeIcon, strSubstringBefore, (Map) null, (q) null, new r(activityType, (String) null, trimmedName, (String) null, imageDefinition, (String) null, (String) null, CollectionsKt.listOf(new n[]{nVar3, new n(string2, strSubstringAfter$default)}), lVar, lVar2, lazy, (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                lVar = isWDW ? new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink8, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null) : null;
                            }
                            lVar2 = null;
                            detailsDeepLinkURL = uIRecommenderItem.getDetailsDeepLinkURL();
                            if (detailsDeepLinkURL != null) {
                                objectRef.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                Unit unit3 = Unit.INSTANCE;
                            }
                            double latitude2 = facility.getLatitude();
                            double longitude2 = facility.getLongitude();
                            itineraryItem = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem != null) {
                                id = facility.getId();
                            } else {
                                id = facility.getId();
                            }
                            String str5 = id;
                            Intrinsics.checkNotNull(str5);
                            String activityTypeIcon2 = uIRecommenderItem.getActivityTypeIcon();
                            recommendedArrivalTime = uIRecommenderItem.getRecommendedArrivalTime();
                            if (recommendedArrivalTime != null) {
                                strSubstringBefore = StringsKt.substringBefore(recommendedArrivalTime, " - ", StringsKt.substringBefore$default(recommendedArrivalTime, " | ", (String) null, 2, (Object) null));
                            } else {
                                strSubstringBefore = null;
                            }
                            String activityType2 = uIRecommenderItem.getActivityType();
                            String trimmedName2 = uIRecommenderItem.getTrimmedName();
                            ImageDefinition imageDefinition2 = new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
                            Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.f
                                public final Object invoke() {
                                    return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$0$2(objectRef);
                                }
                            });
                            String string3 = themer.getString(MerlinStringType.StandbyPlanTimeHeader);
                            recommendedArrivalTime2 = uIRecommenderItem.getRecommendedArrivalTime();
                            if (recommendedArrivalTime2 != null) {
                                strSubstringBefore$default = StringsKt.substringBefore$default(recommendedArrivalTime2, " | ", (String) null, 2, (Object) null);
                            } else {
                                strSubstringBefore$default = null;
                            }
                            n nVar4 = new n(string3, strSubstringBefore$default);
                            String string4 = themer.getString(MerlinStringType.StandbyPlanForecastedWaitCta);
                            recommendedArrivalTime3 = uIRecommenderItem.getRecommendedArrivalTime();
                            if (recommendedArrivalTime3 != null) {
                                strSubstringAfter$default = StringsKt.substringAfter$default(recommendedArrivalTime3, " | ", (String) null, 2, (Object) null);
                            } else {
                                strSubstringAfter$default = null;
                            }
                            arrayList.add(new o(latitude2, longitude2, str5, activityTypeIcon2, strSubstringBefore, (Map) null, (q) null, new r(activityType2, (String) null, trimmedName2, (String) null, imageDefinition2, (String) null, (String) null, CollectionsKt.listOf(new n[]{nVar4, new n(string4, strSubstringAfter$default)}), lVar, lVar2, lazy2, (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                            Unit unit4 = Unit.INSTANCE;
                        }
                        Unit unit5 = Unit.INSTANCE;
                    } else if (Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.DINE_PACKAGE.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.MO.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.MOR.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.QSR.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.TSR.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.TSR_R.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.WUDP.getValue())) {
                        Facility facility5 = uIRecommenderItem.getFacility();
                        if (facility5 != null) {
                            Action.DeepLink deepLink9 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility5.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                Action primaryCTAAction2 = uIRecommenderItem.getPrimaryCTAAction();
                                if (primaryCTAAction2 == null) {
                                    DeepLinkNavigationEntry primaryDeepLink2 = uIRecommenderItem.getPrimaryDeepLink();
                                    deepLink2 = new Action.DeepLink(String.valueOf(primaryDeepLink2 != null ? (Uri) primaryDeepLink2.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                } else {
                                    deepLink2 = primaryCTAAction2;
                                }
                                String primaryCTALabel2 = uIRecommenderItem.getPrimaryCTALabel();
                                l lVar16 = new l(primaryCTALabel2 == null ? "" : primaryCTALabel2, (Integer) null, (Integer) null, (m) null, deepLink2, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                if (isWDW) {
                                    lVar3 = lVar16;
                                    lVar4 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink9, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                } else {
                                    lVar3 = lVar16;
                                }
                                detailsDeepLinkURL2 = uIRecommenderItem.getDetailsDeepLinkURL();
                                if (detailsDeepLinkURL2 != null) {
                                    objectRef2.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                itemType = uIRecommenderItem.getItemType();
                                if (!Intrinsics.areEqual(itemType, ItineraryItem.ItemType.TSR.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.TSR_R.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.MO.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.MOR.getValue()) || Intrinsics.areEqual(itemType, ItineraryItem.ItemType.QSR.getValue())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    forecastedWaitTimeHeader = uIRecommenderItem.getRecommendedArrivalHeader();
                                } else {
                                    forecastedWaitTimeHeader = uIRecommenderItem.getForecastedWaitTimeHeader();
                                }
                                if (z) {
                                    forecastedWaitTime = uIRecommenderItem.getRecommendedArrivalTime();
                                } else {
                                    forecastedWaitTime = uIRecommenderItem.getForecastedWaitTime();
                                }
                                if (z) {
                                    itineraryItem3 = uIRecommenderItem.getItineraryItem();
                                    if (itineraryItem3 != null || (arrivalTimeRange = itineraryItem3.getArrivalTimeRange()) == null) {
                                        str = null;
                                    } else {
                                        strTrimIndent = arrivalTimeRange.getStartTime();
                                        str = strTrimIndent;
                                    }
                                } else {
                                    statusDescription = uIRecommenderItem.getStatusDescription();
                                    if (statusDescription != null || (strSubstringAfter$default2 = StringsKt.substringAfter$default(statusDescription, RecommenderConstants.COLON, (String) null, 2, (Object) null)) == null) {
                                        str = null;
                                    } else {
                                        strTrimIndent = StringsKt.trimIndent(strSubstringAfter$default2);
                                        str = strTrimIndent;
                                    }
                                }
                                double latitude3 = facility5.getLatitude();
                                double longitude3 = facility5.getLongitude();
                                itineraryItem2 = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem2 != null || (id2 = itineraryItem2.getExperienceId()) == null) {
                                    id2 = facility5.getId();
                                }
                                String str6 = id2;
                                Intrinsics.checkNotNull(str6);
                                arrayList.add(new o(latitude3, longitude3, str6, uIRecommenderItem.getActivityTypeIcon(), str, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, CollectionsKt.listOf(new n(forecastedWaitTimeHeader, forecastedWaitTime)), lVar3, lVar4, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.g
                                    public final Object invoke() {
                                        return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$1$1(objectRef2);
                                    }
                                }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                                Unit unit7 = Unit.INSTANCE;
                            } else {
                                lVar3 = isWDW ? new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink9, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null) : null;
                            }
                            lVar4 = null;
                            detailsDeepLinkURL2 = uIRecommenderItem.getDetailsDeepLinkURL();
                            if (detailsDeepLinkURL2 != null) {
                                objectRef2.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                Unit unit8 = Unit.INSTANCE;
                            }
                            itemType = uIRecommenderItem.getItemType();
                            if (Intrinsics.areEqual(itemType, ItineraryItem.ItemType.TSR.getValue())) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (z) {
                                forecastedWaitTimeHeader = uIRecommenderItem.getRecommendedArrivalHeader();
                            } else {
                                forecastedWaitTimeHeader = uIRecommenderItem.getForecastedWaitTimeHeader();
                            }
                            if (z) {
                                forecastedWaitTime = uIRecommenderItem.getRecommendedArrivalTime();
                            } else {
                                forecastedWaitTime = uIRecommenderItem.getForecastedWaitTime();
                            }
                            if (z) {
                                itineraryItem3 = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem3 != null) {
                                }
                                str = null;
                            } else {
                                statusDescription = uIRecommenderItem.getStatusDescription();
                                if (statusDescription != null) {
                                }
                                str = null;
                            }
                            double latitude4 = facility5.getLatitude();
                            double longitude4 = facility5.getLongitude();
                            itineraryItem2 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem2 != null) {
                                id2 = facility5.getId();
                            } else {
                                id2 = facility5.getId();
                            }
                            String str7 = id2;
                            Intrinsics.checkNotNull(str7);
                            arrayList.add(new o(latitude4, longitude4, str7, uIRecommenderItem.getActivityTypeIcon(), str, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, CollectionsKt.listOf(new n(forecastedWaitTimeHeader, forecastedWaitTime)), lVar3, lVar4, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.g
                                public final Object invoke() {
                                    return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$1$1(objectRef2);
                                }
                            }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                            Unit unit9 = Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(itemType2, themer.getString(MerlinStringType.ItineraryVirtualQueueRecommended)) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.VQR.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.VQ.getValue())) {
                        Facility facility6 = uIRecommenderItem.getFacility();
                        if (facility6 != null) {
                            Action.DeepLink deepLink10 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility6.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                            if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                Action primaryCTAAction3 = uIRecommenderItem.getPrimaryCTAAction();
                                if (primaryCTAAction3 == null) {
                                    DeepLinkNavigationEntry primaryDeepLink3 = uIRecommenderItem.getPrimaryDeepLink();
                                    deepLink3 = new Action.DeepLink(String.valueOf(primaryDeepLink3 != null ? (Uri) primaryDeepLink3.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                } else {
                                    deepLink3 = primaryCTAAction3;
                                }
                                String primaryCTALabel3 = uIRecommenderItem.getPrimaryCTALabel();
                                l lVar17 = new l(primaryCTALabel3 == null ? "" : primaryCTALabel3, (Integer) null, (Integer) null, (m) null, deepLink3, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                if (isWDW) {
                                    lVar5 = lVar17;
                                    lVar6 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink10, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                } else {
                                    lVar6 = null;
                                    lVar5 = lVar17;
                                }
                            } else if (isWDW) {
                                lVar6 = null;
                                lVar5 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink10, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                            } else {
                                lVar5 = null;
                                lVar6 = null;
                            }
                            String detailsDeepLinkURL3 = uIRecommenderItem.getDetailsDeepLinkURL();
                            if (detailsDeepLinkURL3 != null) {
                                objectRef3.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL3, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                Unit unit10 = Unit.INSTANCE;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            String statusDescription2 = uIRecommenderItem.getStatusDescription();
                            List listListOf = CollectionsKt.listOf(new FacilityFacetId[]{FacilityFacetId.Height, FacilityFacetId.AnyHeight});
                            List facets = facility6.getFacets();
                            if (facets != null) {
                                Iterator it2 = facets.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    facilityFacet2 = (FacilityFacet) next;
                                    list = listListOf;
                                } while (!(CollectionsKt.contains(list, FacilityFacetIdKt.toFacetType(facilityFacet2.getUrlFriendlyId())) || CollectionsKt.contains(list, FacilityFacetIdKt.toFacetType(facilityFacet2.getCategory()))));
                                facilityFacet = (FacilityFacet) next;
                            } else {
                                facilityFacet = null;
                            }
                            String value = facilityFacet != null ? facilityFacet.getValue() : null;
                            if (statusDescription2 == null) {
                                strSubstringAfter$default3 = null;
                            } else if (value == null || (strSubstringAfter$default3 = StringsKt.substringBefore$default(StringsKt.substringAfter$default(statusDescription2, value, (String) null, 2, (Object) null), "/n", (String) null, 2, (Object) null)) == null) {
                                Companion companion = RecommenderItineraryUtils.INSTANCE;
                                strSubstringAfter$default3 = StringsKt.substringBefore$default(statusDescription2, "/n", (String) null, 2, (Object) null);
                            }
                            ItineraryItem itineraryItem4 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem4 != null && RecommenderItineraryUtils.INSTANCE.determineVQTypeEnum(itineraryItem4) == VQTypeEnum.Summoned) {
                                ItineraryItem itineraryItem5 = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem5 != null && (vqPosition2 = itineraryItem5.getVqPosition()) != null && (boardingGroup = vqPosition2.getBoardingGroup()) != null) {
                                    int iIntValue = boardingGroup.intValue();
                                    if (iIntValue != 0) {
                                        str2 = themer.getString(MerlinStringType.ItineraryVirtualQueueGroupNumberTitle) + ": " + iIntValue + " \n";
                                    } else {
                                        str2 = "";
                                    }
                                    if (str2 != null) {
                                        str3 = str2;
                                    }
                                }
                                if (!(strSubstringAfter$default3 == null || strSubstringAfter$default3.length() == 0)) {
                                    if (str3.length() > 0) {
                                        strSubstringAfter$default3 = StringsKt.substringAfter$default(strSubstringAfter$default3, str3, (String) null, 2, (Object) null);
                                    }
                                }
                            }
                            String str8 = strSubstringAfter$default3 == null ? statusDescription2 : strSubstringAfter$default3;
                            arrayList2.add(new n(str8 != null ? StringsKt.replace$default(str8, RecommenderConstants.NEW_LINE, "", false, 4, (Object) null) : null, (String) null, 2, (DefaultConstructorMarker) null));
                            if (Intrinsics.areEqual(uIRecommenderItem.getRecommendedArrivalHeader(), themer.getString(MerlinStringType.ItineraryVirtualQueueTimeAndWaitHeader))) {
                                String string5 = themer.getString(MerlinStringType.ItineraryVirtualQueueTimeHeader);
                                String recommendedArrivalTime4 = uIRecommenderItem.getRecommendedArrivalTime();
                                nVar = new n(string5, recommendedArrivalTime4 != null ? StringsKt.substringBefore$default(recommendedArrivalTime4, " | ", (String) null, 2, (Object) null) : null);
                                String string6 = themer.getString(MerlinStringType.ItineraryVirtualQueueWaitHeader);
                                String recommendedArrivalTime5 = uIRecommenderItem.getRecommendedArrivalTime();
                                nVar2 = new n(string6, recommendedArrivalTime5 != null ? StringsKt.substringAfter$default(recommendedArrivalTime5, " | ", (String) null, 2, (Object) null) : null);
                            } else {
                                String recommendedArrivalHeader = uIRecommenderItem.getRecommendedArrivalHeader();
                                MerlinStringType merlinStringType = MerlinStringType.ItineraryVirtualQueueTimeHeader;
                                if (Intrinsics.areEqual(recommendedArrivalHeader, themer.getString(merlinStringType))) {
                                    nVar = new n(themer.getString(merlinStringType), uIRecommenderItem.getRecommendedArrivalTime());
                                } else {
                                    String recommendedArrivalHeader2 = uIRecommenderItem.getRecommendedArrivalHeader();
                                    MerlinStringType merlinStringType2 = MerlinStringType.ItineraryVirtualQueueWaitHeader;
                                    nVar = Intrinsics.areEqual(recommendedArrivalHeader2, themer.getString(merlinStringType2)) ? new n(themer.getString(merlinStringType2), uIRecommenderItem.getRecommendedArrivalTime()) : null;
                                }
                                nVar2 = null;
                            }
                            if (nVar != null) {
                                arrayList2.add(nVar);
                                if (nVar2 != null) {
                                    arrayList2.add(nVar2);
                                }
                            }
                            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                            String recommendedArrivalTime6 = uIRecommenderItem.getRecommendedArrivalTime();
                            objectRef4.element = recommendedArrivalTime6 != null ? StringsKt.substringBefore(recommendedArrivalTime6, " - ", StringsKt.substringBefore$default(recommendedArrivalTime6, " | ", (String) null, 2, (Object) null)) : null;
                            ItineraryItem itineraryItem6 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem6 != null) {
                                Companion companion2 = RecommenderItineraryUtils.INSTANCE;
                                if (companion2.determineVQTypeEnum(itineraryItem6) == VQTypeEnum.Summoned && (vqPosition = itineraryItem6.getVqPosition()) != null && (expiresAt = vqPosition.getExpiresAt()) != null) {
                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
                                    simpleDateFormat.setTimeZone(time.F());
                                    objectRef4.element = simpleDateFormat.format(companion2.getVQProgressExpiresAtDate(expiresAt, time));
                                    Unit unit11 = Unit.INSTANCE;
                                }
                                Unit unit12 = Unit.INSTANCE;
                            }
                            double latitude5 = facility6.getLatitude();
                            double longitude5 = facility6.getLongitude();
                            ItineraryItem itineraryItem7 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem7 == null || (id3 = itineraryItem7.getExperienceId()) == null) {
                                id3 = facility6.getId();
                            }
                            String str9 = id3;
                            Intrinsics.checkNotNull(str9);
                            arrayList.add(new o(latitude5, longitude5, str9, uIRecommenderItem.getActivityTypeIcon(), (String) objectRef4.element, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, arrayList2, lVar5, lVar6, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.h
                                public final Object invoke() {
                                    return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$2$8(objectRef3);
                                }
                            }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                            Unit unit13 = Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.EA_R.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.EA.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.FLEX_EA.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.EEC.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.EEC_R.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.NDRE.getValue())) {
                        Facility facility7 = uIRecommenderItem.getFacility();
                        if (facility7 != null) {
                            Action.DeepLink deepLink11 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility7.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                            final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                            if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                Action primaryCTAAction4 = uIRecommenderItem.getPrimaryCTAAction();
                                if (primaryCTAAction4 == null) {
                                    DeepLinkNavigationEntry primaryDeepLink4 = uIRecommenderItem.getPrimaryDeepLink();
                                    deepLink4 = new Action.DeepLink(String.valueOf(primaryDeepLink4 != null ? (Uri) primaryDeepLink4.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                } else {
                                    deepLink4 = primaryCTAAction4;
                                }
                                String primaryCTALabel4 = uIRecommenderItem.getPrimaryCTALabel();
                                l lVar18 = new l(primaryCTALabel4 == null ? "" : primaryCTALabel4, (Integer) null, (Integer) null, (m) null, deepLink4, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                if (isWDW) {
                                    lVar7 = lVar18;
                                    lVar8 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink11, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                } else {
                                    lVar8 = null;
                                    lVar7 = lVar18;
                                }
                            } else if (isWDW) {
                                lVar8 = null;
                                lVar7 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink11, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                            } else {
                                lVar7 = null;
                                lVar8 = null;
                            }
                            String detailsDeepLinkURL4 = uIRecommenderItem.getDetailsDeepLinkURL();
                            if (detailsDeepLinkURL4 != null) {
                                objectRef5.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL4, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                Unit unit14 = Unit.INSTANCE;
                            }
                            ArrayList arrayList3 = new ArrayList();
                            Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                            String recommendedArrivalTime7 = uIRecommenderItem.getRecommendedArrivalTime();
                            if (recommendedArrivalTime7 != null) {
                                n nVar5 = new n(uIRecommenderItem.getRecommendedArrivalHeader(), recommendedArrivalTime7);
                                arrayList3.add(nVar5);
                                objectRef6.element = nVar5;
                                Unit unit15 = Unit.INSTANCE;
                            }
                            String showtimeReservationTime = uIRecommenderItem.getShowtimeReservationTime();
                            if (showtimeReservationTime != null) {
                                n nVar6 = new n(uIRecommenderItem.getShowtimeReservationTimeHeader(), showtimeReservationTime);
                                arrayList3.add(nVar6);
                                objectRef6.element = nVar6;
                                Unit unit16 = Unit.INSTANCE;
                            }
                            double latitude6 = facility7.getLatitude();
                            double longitude6 = facility7.getLongitude();
                            ItineraryItem itineraryItem8 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem8 == null || (id4 = itineraryItem8.getExperienceId()) == null) {
                                id4 = facility7.getId();
                            }
                            Intrinsics.checkNotNull(id4);
                            String activityTypeIcon3 = uIRecommenderItem.getActivityTypeIcon();
                            String recommendedArrivalTime8 = uIRecommenderItem.getRecommendedArrivalTime();
                            arrayList.add(new o(latitude6, longitude6, id4, activityTypeIcon3, recommendedArrivalTime8 != null ? StringsKt.substringBefore(recommendedArrivalTime8, " - ", StringsKt.substringBefore$default(recommendedArrivalTime8, " | ", (String) null, 2, (Object) null)) : null, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, arrayList3, lVar7, lVar8, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.i
                                public final Object invoke() {
                                    return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$3$4(objectRef5);
                                }
                            }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                            Unit unit17 = Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.NBI.getValue())) {
                        String entityType = uIRecommenderItem.getEntityType();
                        if (entityType != null) {
                            lowerCase = entityType.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        } else {
                            lowerCase = null;
                        }
                        if (Intrinsics.areEqual(lowerCase, RecommenderConstants.EntityType.entertainment)) {
                            ItineraryItem itineraryItem9 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem9 == null || (experienceTimeRange = itineraryItem9.getValidDateRange()) == null) {
                                ItineraryItem itineraryItem10 = uIRecommenderItem.getItineraryItem();
                                experienceTimeRange = itineraryItem10 != null ? itineraryItem10.getExperienceTimeRange() : null;
                                if (experienceTimeRange == null) {
                                    ItineraryItem itineraryItem11 = uIRecommenderItem.getItineraryItem();
                                    experienceTimeRange = itineraryItem11 != null ? itineraryItem11.getArrivalTimeRange() : null;
                                }
                            }
                            if (Intrinsics.areEqual(experienceTimeRange != null ? experienceTimeRange.getStartDate() : null, experienceTimeRange != null ? experienceTimeRange.getEndDate() : null) && (facility2 = uIRecommenderItem.getFacility()) != null) {
                                Action.DeepLink deepLink12 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility2.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                final Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                                if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                    Action primaryCTAAction5 = uIRecommenderItem.getPrimaryCTAAction();
                                    if (primaryCTAAction5 == null) {
                                        DeepLinkNavigationEntry primaryDeepLink5 = uIRecommenderItem.getPrimaryDeepLink();
                                        deepLink5 = new Action.DeepLink(String.valueOf(primaryDeepLink5 != null ? (Uri) primaryDeepLink5.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                    } else {
                                        deepLink5 = primaryCTAAction5;
                                    }
                                    String primaryCTALabel5 = uIRecommenderItem.getPrimaryCTALabel();
                                    l lVar19 = new l(primaryCTALabel5 == null ? "" : primaryCTALabel5, (Integer) null, (Integer) null, (m) null, deepLink5, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    if (isWDW) {
                                        lVar9 = lVar19;
                                        lVar10 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink12, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    } else {
                                        lVar10 = null;
                                        lVar9 = lVar19;
                                    }
                                } else if (isWDW) {
                                    lVar10 = null;
                                    lVar9 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink12, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                } else {
                                    lVar9 = null;
                                    lVar10 = null;
                                }
                                String detailsDeepLinkURL5 = uIRecommenderItem.getDetailsDeepLinkURL();
                                if (detailsDeepLinkURL5 != null) {
                                    objectRef7.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL5, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    Unit unit18 = Unit.INSTANCE;
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
                                String recommendedArrivalTime9 = uIRecommenderItem.getRecommendedArrivalTime();
                                if (recommendedArrivalTime9 != null) {
                                    n nVar7 = new n(uIRecommenderItem.getRecommendedArrivalHeader(), recommendedArrivalTime9);
                                    arrayList4.add(nVar7);
                                    objectRef8.element = nVar7;
                                    Unit unit19 = Unit.INSTANCE;
                                }
                                String showtimeReservationTime2 = uIRecommenderItem.getShowtimeReservationTime();
                                if (showtimeReservationTime2 != null) {
                                    n nVar8 = new n(uIRecommenderItem.getShowtimeReservationTimeHeader(), showtimeReservationTime2);
                                    arrayList4.add(nVar8);
                                    objectRef8.element = nVar8;
                                    Unit unit20 = Unit.INSTANCE;
                                }
                                double latitude7 = facility2.getLatitude();
                                double longitude7 = facility2.getLongitude();
                                ItineraryItem itineraryItem12 = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem12 == null || (id5 = itineraryItem12.getExperienceId()) == null) {
                                    id5 = facility2.getId();
                                }
                                Intrinsics.checkNotNull(id5);
                                String activityTypeIcon4 = uIRecommenderItem.getActivityTypeIcon();
                                String recommendedArrivalTime10 = uIRecommenderItem.getRecommendedArrivalTime();
                                arrayList.add(new o(latitude7, longitude7, id5, activityTypeIcon4, recommendedArrivalTime10 != null ? StringsKt.substringBefore(recommendedArrivalTime10, " - ", StringsKt.substringBefore$default(recommendedArrivalTime10, " | ", (String) null, 2, (Object) null)) : null, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, arrayList4, lVar9, lVar10, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.j
                                    public final Object invoke() {
                                        return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$4$4(objectRef7);
                                    }
                                }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                                Unit unit21 = Unit.INSTANCE;
                            }
                        }
                        Unit unit22 = Unit.INSTANCE;
                    } else if (Intrinsics.areEqual(itemType2, ItineraryItem.ItemSubType.DAS.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemSubType.LRT.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemSubType.RDS.getValue()) || Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.NON_STANDARD.getValue())) {
                        ItineraryItem itineraryItem13 = uIRecommenderItem.getItineraryItem();
                        if (!(itineraryItem13 != null ? Intrinsics.areEqual(itineraryItem13.getMultipleExperiences(), Boolean.TRUE) : false)) {
                            ItineraryItem itineraryItem14 = uIRecommenderItem.getItineraryItem();
                            if (!(itineraryItem14 != null ? Intrinsics.areEqual(itineraryItem14.getMultipleParks(), Boolean.TRUE) : false)) {
                                ItineraryItem itineraryItem15 = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem15 == null || (experienceTimeRange2 = itineraryItem15.getValidDateRange()) == null) {
                                    ItineraryItem itineraryItem16 = uIRecommenderItem.getItineraryItem();
                                    experienceTimeRange2 = itineraryItem16 != null ? itineraryItem16.getExperienceTimeRange() : null;
                                    if (experienceTimeRange2 == null) {
                                        ItineraryItem itineraryItem17 = uIRecommenderItem.getItineraryItem();
                                        experienceTimeRange2 = itineraryItem17 != null ? itineraryItem17.getArrivalTimeRange() : null;
                                    }
                                }
                                if (Intrinsics.areEqual(experienceTimeRange2 != null ? experienceTimeRange2.getStartDate() : null, experienceTimeRange2 != null ? experienceTimeRange2.getEndDate() : null) && (facility3 = uIRecommenderItem.getFacility()) != null) {
                                    Action.DeepLink deepLink13 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility3.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                    final Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
                                    if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                        Action primaryCTAAction6 = uIRecommenderItem.getPrimaryCTAAction();
                                        if (primaryCTAAction6 == null) {
                                            DeepLinkNavigationEntry primaryDeepLink6 = uIRecommenderItem.getPrimaryDeepLink();
                                            deepLink6 = new Action.DeepLink(String.valueOf(primaryDeepLink6 != null ? (Uri) primaryDeepLink6.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                        } else {
                                            deepLink6 = primaryCTAAction6;
                                        }
                                        String primaryCTALabel6 = uIRecommenderItem.getPrimaryCTALabel();
                                        l lVar20 = new l(primaryCTALabel6 == null ? "" : primaryCTALabel6, (Integer) null, (Integer) null, (m) null, deepLink6, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                        if (isWDW) {
                                            lVar11 = lVar20;
                                            lVar12 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink13, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                        } else {
                                            lVar12 = null;
                                            lVar11 = lVar20;
                                        }
                                    } else if (isWDW) {
                                        lVar12 = null;
                                        lVar11 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink13, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    } else {
                                        lVar11 = null;
                                        lVar12 = null;
                                    }
                                    String detailsDeepLinkURL6 = uIRecommenderItem.getDetailsDeepLinkURL();
                                    if (detailsDeepLinkURL6 != null) {
                                        objectRef9.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL6, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                        Unit unit23 = Unit.INSTANCE;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                                    String recommendedArrivalTime11 = uIRecommenderItem.getRecommendedArrivalTime();
                                    if (recommendedArrivalTime11 != null) {
                                        n nVar9 = new n(uIRecommenderItem.getRecommendedArrivalHeader(), recommendedArrivalTime11);
                                        arrayList5.add(nVar9);
                                        objectRef10.element = nVar9;
                                        Unit unit24 = Unit.INSTANCE;
                                    }
                                    String showtimeReservationTime3 = uIRecommenderItem.getShowtimeReservationTime();
                                    if (showtimeReservationTime3 != null) {
                                        n nVar10 = new n(uIRecommenderItem.getShowtimeReservationTimeHeader(), showtimeReservationTime3);
                                        arrayList5.add(nVar10);
                                        objectRef10.element = nVar10;
                                        Unit unit25 = Unit.INSTANCE;
                                    }
                                    double latitude8 = facility3.getLatitude();
                                    double longitude8 = facility3.getLongitude();
                                    ItineraryItem itineraryItem18 = uIRecommenderItem.getItineraryItem();
                                    if (itineraryItem18 == null || (id6 = itineraryItem18.getExperienceId()) == null) {
                                        id6 = facility3.getId();
                                    }
                                    Intrinsics.checkNotNull(id6);
                                    String activityTypeIcon5 = uIRecommenderItem.getActivityTypeIcon();
                                    String recommendedArrivalTime12 = uIRecommenderItem.getRecommendedArrivalTime();
                                    arrayList.add(new o(latitude8, longitude8, id6, activityTypeIcon5, recommendedArrivalTime12 != null ? StringsKt.substringBefore(recommendedArrivalTime12, " - ", StringsKt.substringBefore$default(recommendedArrivalTime12, " | ", (String) null, 2, (Object) null)) : null, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, arrayList5, lVar11, lVar12, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.k
                                        public final Object invoke() {
                                            return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$5$4(objectRef9);
                                        }
                                    }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                                    Unit unit26 = Unit.INSTANCE;
                                }
                                Unit unit27 = Unit.INSTANCE;
                            }
                        }
                    } else {
                        if (Intrinsics.areEqual(itemType2, ItineraryItem.ItemType.AUDIO_TOUR.getValue())) {
                            ItineraryItem itineraryItem19 = uIRecommenderItem.getItineraryItem();
                            if (itineraryItem19 == null || (experienceTimeRange3 = itineraryItem19.getValidDateRange()) == null) {
                                ItineraryItem itineraryItem20 = uIRecommenderItem.getItineraryItem();
                                experienceTimeRange3 = itineraryItem20 != null ? itineraryItem20.getExperienceTimeRange() : null;
                                if (experienceTimeRange3 == null) {
                                    ItineraryItem itineraryItem21 = uIRecommenderItem.getItineraryItem();
                                    experienceTimeRange3 = itineraryItem21 != null ? itineraryItem21.getArrivalTimeRange() : null;
                                }
                            }
                            if (Intrinsics.areEqual(experienceTimeRange3 != null ? experienceTimeRange3.getStartDate() : null, experienceTimeRange3 != null ? experienceTimeRange3.getEndDate() : null) && (facility4 = uIRecommenderItem.getFacility()) != null) {
                                Action.DeepLink deepLink14 = new Action.DeepLink(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink, MapsKt.mapOf(TuplesKt.to("facilityId", facility4.getId()))), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                final Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
                                if (uIRecommenderItem.getPrimaryCTALabel() != null) {
                                    Action primaryCTAAction7 = uIRecommenderItem.getPrimaryCTAAction();
                                    if (primaryCTAAction7 == null) {
                                        DeepLinkNavigationEntry primaryDeepLink7 = uIRecommenderItem.getPrimaryDeepLink();
                                        deepLink7 = new Action.DeepLink(String.valueOf(primaryDeepLink7 != null ? (Uri) primaryDeepLink7.getTarget() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                                    } else {
                                        deepLink7 = primaryCTAAction7;
                                    }
                                    String primaryCTALabel7 = uIRecommenderItem.getPrimaryCTALabel();
                                    l lVar21 = new l(primaryCTALabel7 == null ? "" : primaryCTALabel7, (Integer) null, (Integer) null, (m) null, deepLink7, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    if (isWDW) {
                                        lVar13 = lVar21;
                                        lVar14 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink14, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    } else {
                                        lVar14 = null;
                                        lVar13 = lVar21;
                                    }
                                } else if (isWDW) {
                                    lVar14 = null;
                                    lVar13 = new l(themer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription), (Integer) null, (Integer) null, (m) null, deepLink14, (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                } else {
                                    lVar13 = null;
                                    lVar14 = null;
                                }
                                String detailsDeepLinkURL7 = uIRecommenderItem.getDetailsDeepLinkURL();
                                if (detailsDeepLinkURL7 != null) {
                                    objectRef11.element = new l("", (Integer) null, (Integer) null, (m) null, new Action.DeepLink(detailsDeepLinkURL7, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), (Function0) null, (Map) null, (String) null, 238, (DefaultConstructorMarker) null);
                                    Unit unit28 = Unit.INSTANCE;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                Ref.ObjectRef objectRef12 = new Ref.ObjectRef();
                                String recommendedArrivalTime13 = uIRecommenderItem.getRecommendedArrivalTime();
                                if (recommendedArrivalTime13 != null) {
                                    n nVar11 = new n(uIRecommenderItem.getRecommendedArrivalHeader(), recommendedArrivalTime13);
                                    arrayList6.add(nVar11);
                                    objectRef12.element = nVar11;
                                    Unit unit29 = Unit.INSTANCE;
                                }
                                String showtimeReservationTime4 = uIRecommenderItem.getShowtimeReservationTime();
                                if (showtimeReservationTime4 != null) {
                                    n nVar12 = new n(uIRecommenderItem.getShowtimeReservationTimeHeader(), showtimeReservationTime4);
                                    arrayList6.add(nVar12);
                                    objectRef12.element = nVar12;
                                    Unit unit30 = Unit.INSTANCE;
                                }
                                double latitude9 = facility4.getLatitude();
                                double longitude9 = facility4.getLongitude();
                                ItineraryItem itineraryItem22 = uIRecommenderItem.getItineraryItem();
                                if (itineraryItem22 == null || (id7 = itineraryItem22.getExperienceId()) == null) {
                                    id7 = facility4.getId();
                                }
                                Intrinsics.checkNotNull(id7);
                                String activityTypeIcon6 = uIRecommenderItem.getActivityTypeIcon();
                                String recommendedArrivalTime14 = uIRecommenderItem.getRecommendedArrivalTime();
                                arrayList.add(new o(latitude9, longitude9, id7, activityTypeIcon6, recommendedArrivalTime14 != null ? StringsKt.substringBefore(recommendedArrivalTime14, " - ", StringsKt.substringBefore$default(recommendedArrivalTime14, " | ", (String) null, 2, (Object) null)) : null, (Map) null, (q) null, new r(uIRecommenderItem.getActivityType(), (String) null, uIRecommenderItem.getTrimmedName(), (String) null, new ImageDefinition(uIRecommenderItem.getAvatarURL(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), (String) null, (String) null, arrayList6, lVar13, lVar14, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.core.utils.l
                                    public final Object invoke() {
                                        return RecommenderItineraryUtils.Companion.convertUIRecommenderItemsToMapPins$lambda$0$6$4(objectRef11);
                                    }
                                }), (String) null, (String) null, 6250, (DefaultConstructorMarker) null), (FacilityLocation) null, (String) null, (String) null, (String) null, (String) null, 8032, (DefaultConstructorMarker) null));
                                Unit unit31 = Unit.INSTANCE;
                            }
                        }
                        Unit unit32 = Unit.INSTANCE;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }

        /* JADX WARN: Code duplicated, block: B:105:0x0248  */
        /* JADX WARN: Code duplicated, block: B:107:0x024b  */
        /* JADX WARN: Code duplicated, block: B:108:0x025c  */
        /* JADX WARN: Code duplicated, block: B:110:0x026a  */
        /* JADX WARN: Code duplicated, block: B:111:0x026f  */
        /* JADX WARN: Code duplicated, block: B:121:0x02b4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:122:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:123:0x02c7  */
        /* JADX WARN: Code duplicated, block: B:125:0x02d5  */
        /* JADX WARN: Code duplicated, block: B:126:0x02da  */
        @Nullable
        public final HashMap<String, Date> determineDateTimeRange(@NotNull ItineraryItem item, @NotNull x time, @NotNull com.disney.wdpro.analytics.o crashHelper) {
            DateTimeRange arrivalTimeRange;
            DateTimeRange dateTimeRange;
            DateTimeUtils dateTimeUtils;
            com.disney.wdpro.analytics.o oVar;
            ItineraryItem.ItemType itemType;
            String strName;
            Date dateSafeMakeDateFromDateAndTime$default;
            ItineraryItem.ItemType itemType2;
            String strName2;
            String endTime;
            String startTime;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
            DateTimeUtils dateTimeUtils2 = new DateTimeUtils(time);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
            simpleDateFormat.setTimeZone(time.F());
            Date dateSafeMakeDateFromDateAndTime$default2 = null;
            if (item.getItemType() != ItineraryItem.ItemType.STANDBY) {
                if (item.getItemType() == ItineraryItem.ItemType.VQ) {
                    VQTypeEnum vQTypeEnumDetermineVQTypeEnum = determineVQTypeEnum(item);
                    switch (vQTypeEnumDetermineVQTypeEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vQTypeEnumDetermineVQTypeEnum.ordinal()]) {
                        case 1:
                        case 2:
                            dateTimeRange = new DateTimeRange((String) null, (String) null, simpleDateFormat.format(time.w()), (String) null, 11, (DefaultConstructorMarker) null);
                            break;
                        case 3:
                        case 4:
                            Queue queue = item.getQueue();
                            String nextScheduledOpenTime = queue != null ? queue.getNextScheduledOpenTime() : null;
                            dateTimeRange = nextScheduledOpenTime == null ? new DateTimeRange((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null) : new DateTimeRange((String) null, (String) null, dateTimeUtils2.convertTimeHHmmssToHHmmaa(nextScheduledOpenTime), (String) null, 11, (DefaultConstructorMarker) null);
                            break;
                        case 5:
                            ItineraryQueuePosition vqPosition = item.getVqPosition();
                            String estimatedReturnTime = vqPosition != null ? vqPosition.getEstimatedReturnTime() : null;
                            dateTimeRange = estimatedReturnTime == null ? null : new DateTimeRange((String) null, (String) null, estimatedReturnTime, (String) null, 11, (DefaultConstructorMarker) null);
                            break;
                        case 6:
                            DateTimeRange arrivalTimeRange2 = item.getArrivalTimeRange();
                            if ((arrivalTimeRange2 != null ? arrivalTimeRange2.getStartTime() : null) == null) {
                                Date time2 = time.i().getTime();
                                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                                SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
                                simpleDateFormat2.setTimeZone(time.F());
                                simpleDateFormat3.setTimeZone(time.F());
                                dateTimeRange = new DateTimeRange(simpleDateFormat2.format(time2), simpleDateFormat2.format(time2), simpleDateFormat3.format(time2), simpleDateFormat3.format(time2));
                            } else {
                                arrivalTimeRange = item.getArrivalTimeRange();
                            }
                            break;
                        case 7:
                        case 8:
                        case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                        default:
                            dateTimeRange = null;
                            break;
                    }
                } else if (item.getItemType() == ItineraryItem.ItemType.MO || item.getItemType() == ItineraryItem.ItemType.MOR) {
                    arrivalTimeRange = item.getArrivalTimeRange();
                } else if (item.getItemType() == ItineraryItem.ItemType.EA || item.getItemType() == ItineraryItem.ItemType.EA_R || item.getItemType() == ItineraryItem.ItemType.FLEX_EA) {
                    arrivalTimeRange = item.getArrivalTimeRange();
                    if (arrivalTimeRange == null) {
                        arrivalTimeRange = item.getExperienceTimeRange();
                    }
                } else if (item.getItemType() == ItineraryItem.ItemType.NON_STANDARD || item.getItemType() == ItineraryItem.ItemType.PP) {
                    arrivalTimeRange = item.getValidDateRange();
                    if (arrivalTimeRange == null) {
                        arrivalTimeRange = item.getArrivalTimeRange();
                    }
                } else if (item.getItemType() == ItineraryItem.ItemType.WUDP) {
                    Integer waitTime = item.getWaitTime();
                    int iIntValue = waitTime != null ? waitTime.intValue() : 0;
                    Calendar calendarX = time.x();
                    calendarX.add(12, iIntValue);
                    dateTimeRange = new DateTimeRange((String) null, (String) null, simpleDateFormat.format(calendarX.getTime()), (String) null, 11, (DefaultConstructorMarker) null);
                    arrivalTimeRange = item.getArrivalTimeRange();
                    if (arrivalTimeRange != null) {
                    }
                } else if (item.getItemType() == ItineraryItem.ItemType.TSR || item.getItemType() == ItineraryItem.ItemType.TSR_R || item.getItemType() == ItineraryItem.ItemType.DINE_PACKAGE) {
                    arrivalTimeRange = item.getArrivalTimeRange();
                } else if (item.getItemType() == ItineraryItem.ItemType.EEC || item.getItemType() == ItineraryItem.ItemType.NDRE || item.getItemType() == ItineraryItem.ItemType.NBI || item.getItemType() == ItineraryItem.ItemType.EEC_R) {
                    arrivalTimeRange = item.getArrivalTimeRange();
                    if (arrivalTimeRange == null) {
                        arrivalTimeRange = item.getExperienceTimeRange();
                    }
                } else if (item.getItemType() == ItineraryItem.ItemType.PERSONAL_SCHEDULE || item.getItemType() == ItineraryItem.ItemType.RESORT || item.getItemType() == ItineraryItem.ItemType.AUDIO_TOUR) {
                    arrivalTimeRange = item.getArrivalTimeRange();
                } else {
                    dateTimeRange = null;
                }
                HashMap<String, Date> map = new HashMap<>();
                if (dateTimeRange != null || (startTime = dateTimeRange.getStartTime()) == null || StringsKt.isBlank(startTime)) {
                    dateTimeUtils = dateTimeUtils2;
                    if (dateTimeRange != null) {
                        oVar = crashHelper;
                        dateSafeMakeDateFromDateAndTime$default = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getStartDate(), (String) null, (String) null, (String) null, oVar, 10, (Object) null);
                    } else {
                        oVar = crashHelper;
                        String experienceId = item.getExperienceId();
                        itemType = item.getItemType();
                        if (itemType != null) {
                            strName = itemType.name();
                        } else {
                            strName = null;
                        }
                        oVar.recordHandledException(new RecommenderBlankDateException("Start date Time Range is null in RecommenderItineraryUtils. Experience Id is: " + experienceId + " Item Type is: " + strName));
                        dateSafeMakeDateFromDateAndTime$default = null;
                    }
                } else {
                    dateTimeUtils = dateTimeUtils2;
                    dateSafeMakeDateFromDateAndTime$default = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getStartDate(), (String) null, dateTimeRange.getStartTime(), (String) null, crashHelper, 10, (Object) null);
                    oVar = crashHelper;
                }
                map.put("startDate", dateSafeMakeDateFromDateAndTime$default);
                if (dateTimeRange == null && (endTime = dateTimeRange.getEndTime()) != null && !StringsKt.isBlank(endTime)) {
                    dateSafeMakeDateFromDateAndTime$default2 = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getEndDate(), (String) null, dateTimeRange.getEndTime(), (String) null, oVar, 10, (Object) null);
                } else if (dateTimeRange != null) {
                    dateSafeMakeDateFromDateAndTime$default2 = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getEndDate(), (String) null, (String) null, (String) null, crashHelper, 10, (Object) null);
                } else {
                    String experienceId2 = item.getExperienceId();
                    itemType2 = item.getItemType();
                    if (itemType2 != null) {
                        strName2 = itemType2.name();
                    } else {
                        strName2 = null;
                    }
                    crashHelper.recordHandledException(new RecommenderBlankDateException("End date Time Range is null in RecommenderItineraryUtils. Experience Id is: " + experienceId2 + " Item Type is: " + strName2));
                }
                map.put(RecommenderConstants.END_DATE, dateSafeMakeDateFromDateAndTime$default2);
                return map;
            }
            arrivalTimeRange = item.getArrivalTimeRange();
            dateTimeRange = arrivalTimeRange;
            HashMap<String, Date> map2 = new HashMap<>();
            if (dateTimeRange != null) {
                dateTimeUtils = dateTimeUtils2;
                if (dateTimeRange != null) {
                    oVar = crashHelper;
                    dateSafeMakeDateFromDateAndTime$default = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getStartDate(), (String) null, (String) null, (String) null, oVar, 10, (Object) null);
                } else {
                    oVar = crashHelper;
                    String experienceId3 = item.getExperienceId();
                    itemType = item.getItemType();
                    if (itemType != null) {
                        strName = itemType.name();
                    } else {
                        strName = null;
                    }
                    oVar.recordHandledException(new RecommenderBlankDateException("Start date Time Range is null in RecommenderItineraryUtils. Experience Id is: " + experienceId3 + " Item Type is: " + strName));
                    dateSafeMakeDateFromDateAndTime$default = null;
                }
            } else {
                dateTimeUtils = dateTimeUtils2;
                if (dateTimeRange != null) {
                    oVar = crashHelper;
                    dateSafeMakeDateFromDateAndTime$default = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getStartDate(), (String) null, (String) null, (String) null, oVar, 10, (Object) null);
                } else {
                    oVar = crashHelper;
                    String experienceId4 = item.getExperienceId();
                    itemType = item.getItemType();
                    if (itemType != null) {
                        strName = itemType.name();
                    } else {
                        strName = null;
                    }
                    oVar.recordHandledException(new RecommenderBlankDateException("Start date Time Range is null in RecommenderItineraryUtils. Experience Id is: " + experienceId4 + " Item Type is: " + strName));
                    dateSafeMakeDateFromDateAndTime$default = null;
                }
            }
            map2.put("startDate", dateSafeMakeDateFromDateAndTime$default);
            if (dateTimeRange == null) {
                if (dateTimeRange != null) {
                    dateSafeMakeDateFromDateAndTime$default2 = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getEndDate(), (String) null, (String) null, (String) null, crashHelper, 10, (Object) null);
                } else {
                    String experienceId5 = item.getExperienceId();
                    itemType2 = item.getItemType();
                    if (itemType2 != null) {
                        strName2 = itemType2.name();
                    } else {
                        strName2 = null;
                    }
                    crashHelper.recordHandledException(new RecommenderBlankDateException("End date Time Range is null in RecommenderItineraryUtils. Experience Id is: " + experienceId5 + " Item Type is: " + strName2));
                }
            } else if (dateTimeRange != null) {
                dateSafeMakeDateFromDateAndTime$default2 = IDateTimeUtils.safeMakeDateFromDateAndTime$default(dateTimeUtils, dateTimeRange.getEndDate(), (String) null, (String) null, (String) null, crashHelper, 10, (Object) null);
            } else {
                String experienceId6 = item.getExperienceId();
                itemType2 = item.getItemType();
                if (itemType2 != null) {
                    strName2 = itemType2.name();
                } else {
                    strName2 = null;
                }
                crashHelper.recordHandledException(new RecommenderBlankDateException("End date Time Range is null in RecommenderItineraryUtils. Experience Id is: " + experienceId6 + " Item Type is: " + strName2));
            }
            map2.put(RecommenderConstants.END_DATE, dateSafeMakeDateFromDateAndTime$default2);
            return map2;
        }

        @NotNull
        public final Date determineEndDate(@NotNull Date startDateTime, @Nullable Date endDateTime, @NotNull x time) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(time, "time");
            GregorianCalendar gregorianCalendar = new GregorianCalendar(time.F());
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(time.F());
            gregorianCalendar.setTime(startDateTime);
            gregorianCalendar2.setTime(startDateTime);
            if (endDateTime != null) {
                gregorianCalendar2.setTime(endDateTime);
                startDateTime = endDateTime;
            }
            if (!d.e(gregorianCalendar, gregorianCalendar2)) {
                Calendar calendarF = d.f(gregorianCalendar2, time.F(), 1);
                if (calendarF.before(gregorianCalendar2) || d.e(calendarF, gregorianCalendar2)) {
                    calendarF.add(6, -1);
                    Date time2 = calendarF.getTime();
                    Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
                    return time2;
                }
            }
            return startDateTime;
        }

        public final int determineMetaTierLevel(@NotNull ItineraryItem item, @NotNull x time, @Nullable List<? extends ILinkedGuest> linkedGuest) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(time, "time");
            ItineraryItem.ItemType itemType = item.getItemType();
            int i = itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[itemType.ordinal()];
            if (i != 1) {
                return i != 2 ? MetaTierConstantsGenieCards.INSTANCE.getDEFAULT() : MetaTierConstantsGenieCards.INSTANCE.getPARK_PASS();
            }
            return MetaTierConstantsGenieCards.INSTANCE.getRESORT();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final HashMap<String, List<Long>> determineParkHoppingStartAndEndTimes(@NotNull List<ItineraryItem> itineraryItems, @NotNull DateTimeUtils dateTimeUtils, @NotNull com.disney.wdpro.analytics.o crashHelper) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(itineraryItems, "itineraryItems");
            DateTimeUtils dateTimeUtils2 = dateTimeUtils;
            Intrinsics.checkNotNullParameter(dateTimeUtils2, "dateTimeUtils");
            com.disney.wdpro.analytics.o oVar = crashHelper;
            Intrinsics.checkNotNullParameter(oVar, "crashHelper");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            for (Object obj : itineraryItems) {
                ItineraryItem itineraryItem = (ItineraryItem) obj;
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.PP && itineraryItem.getSlot() != ItineraryItem.ParkPassSlot.DAILY) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it = arrayList.iterator();
            while (true) {
                Object endDate = null;
                if (!it.hasNext()) {
                    break;
                }
                ItineraryItem itineraryItem2 = (ItineraryItem) it.next();
                String experienceId = itineraryItem2.getExperienceId();
                String strSubstringBefore$default = experienceId != null ? StringsKt.substringBefore$default(experienceId, ';', (String) null, 2, (Object) null) : null;
                Object arrayList2 = linkedHashMap2.get(strSubstringBefore$default);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(strSubstringBefore$default, arrayList2);
                }
                List list = (List) arrayList2;
                DateTimeRange validDateRange = itineraryItem2.getValidDateRange();
                String startTime = validDateRange != null ? validDateRange.getStartTime() : null;
                if (startTime == null || StringsKt.isBlank(startTime) || itineraryItem2.getSlot() == ItineraryItem.ParkPassSlot.FROM_OPEN) {
                    lValueOf = null;
                } else {
                    DateTimeRange validDateRange2 = itineraryItem2.getValidDateRange();
                    String startDate = validDateRange2 != null ? validDateRange2.getStartDate() : null;
                    DateTimeRange validDateRange3 = itineraryItem2.getValidDateRange();
                    Intrinsics.checkNotNull(validDateRange3);
                    lValueOf = Long.valueOf(IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils2, startDate, (String) null, validDateRange3.getStartTime(), (String) null, oVar, 10, (Object) null).getTime());
                }
                DateTimeRange validDateRange4 = itineraryItem2.getValidDateRange();
                String endTime = validDateRange4 != null ? validDateRange4.getEndTime() : null;
                if (endTime != null && !StringsKt.isBlank(endTime) && itineraryItem2.getSlot() != ItineraryItem.ParkPassSlot.TO_CLOSE) {
                    DateTimeRange validDateRange5 = itineraryItem2.getValidDateRange();
                    endDate = validDateRange5 != null ? validDateRange5.getEndDate() : null;
                    DateTimeRange validDateRange6 = itineraryItem2.getValidDateRange();
                    Intrinsics.checkNotNull(validDateRange6);
                    endDate = Long.valueOf(IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils, endDate, (String) null, validDateRange6.getEndTime(), (String) null, crashHelper, 10, (Object) null).getTime());
                }
                list.add(new Pair(lValueOf, endDate));
                dateTimeUtils2 = dateTimeUtils;
                oVar = crashHelper;
            }
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                Object key = entry.getKey();
                Pair pair = (Pair) CollectionsKt.firstOrNull(CollectionsKt.sortedWith((Iterable) entry.getValue(), new Comparator() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils$Companion$determineParkHoppingStartAndEndTimes$lambda$3$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues((Long) ((Pair) t2).getFirst(), (Long) ((Pair) t).getFirst());
                    }
                }));
                Pair pair2 = (Pair) CollectionsKt.firstOrNull(CollectionsKt.sortedWith((Iterable) entry.getValue(), new Comparator() { // from class: com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils$Companion$determineParkHoppingStartAndEndTimes$lambda$3$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues((Long) ((Pair) t).getSecond(), (Long) ((Pair) t2).getSecond());
                    }
                }));
                linkedHashMap.put(key, CollectionsKt.listOf(new Long[]{pair != null ? (Long) pair.getFirst() : null, pair2 != null ? (Long) pair2.getSecond() : null}));
            }
            return linkedHashMap;
        }

        public final int determinePriorityLevel(@NotNull ItineraryItem item, @NotNull x time, @Nullable List<? extends ILinkedGuest> linkedGuest) {
            Object next;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(time, "time");
            if (item.getItemType() == ItineraryItem.ItemType.RESORT) {
                if (linkedGuest == null) {
                    return 3;
                }
                Iterator<T> it = linkedGuest.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
                    String[] guestIds = item.getGuestIds();
                    if (guestIds != null) {
                        for (String str : guestIds) {
                            if (Intrinsics.areEqual(iLinkedGuest.getGuestId(), str) && Intrinsics.areEqual(iLinkedGuest.isPrimaryGuest(), Boolean.TRUE)) {
                                break loop0;
                            }
                        }
                    }
                }
                return ((ILinkedGuest) next) != null ? 0 : 3;
            }
            ItineraryItem.ItemType itemType = item.getItemType();
            ItineraryItem.ItemType itemType2 = ItineraryItem.ItemType.PP;
            if (itemType == itemType2 && !Intrinsics.areEqual(item.getMultipleParks(), Boolean.TRUE)) {
                return 5;
            }
            if (item.getItemType() == itemType2 && Intrinsics.areEqual(item.getMultipleParks(), Boolean.TRUE)) {
                return 10;
            }
            if (item.getItemType() == ItineraryItem.ItemType.NON_STANDARD) {
                ItineraryItem.ItemSubType itemSubType = item.getItemSubType();
                switch (itemSubType == null ? -1 : WhenMappings.$EnumSwitchMapping$2[itemSubType.ordinal()]) {
                    case 1:
                        return PriorityOrderConstantsGenieCards.EXISTING_PLAN_DAS_ORDER_LEVEL;
                    case 2:
                        return PriorityOrderConstantsGenieCards.EXISTING_PLAN_FDS_ORDER_LEVEL;
                    case 3:
                        return PriorityOrderConstantsGenieCards.EXISTING_PLAN_RDS_ORDER_LEVEL;
                    case 4:
                        return PriorityOrderConstantsGenieCards.EXISTING_PLAN_LRT_ORDER_LEVEL;
                    case 5:
                        return PriorityOrderConstantsGenieCards.EXISTING_PLAN_NOI_ORDER_LEVEL;
                    case 6:
                        Boolean multipleParks = item.getMultipleParks();
                        Boolean bool = Boolean.TRUE;
                        return (Intrinsics.areEqual(multipleParks, bool) || Intrinsics.areEqual(item.getMultipleExperiences(), bool)) ? 40 : 35;
                    case 7:
                    case 8:
                        Boolean multipleExperiences = item.getMultipleExperiences();
                        Boolean bool2 = Boolean.TRUE;
                        return (Intrinsics.areEqual(multipleExperiences, bool2) || Intrinsics.areEqual(item.getMultipleParks(), bool2)) ? 60 : 50;
                    default:
                        if (item.getValidDateRange() != null) {
                            DateTimeRange validDateRange = item.getValidDateRange();
                            Intrinsics.checkNotNull(validDateRange);
                            String startDate = validDateRange.getStartDate();
                            DateTimeRange validDateRange2 = item.getValidDateRange();
                            Intrinsics.checkNotNull(validDateRange2);
                            if (!Intrinsics.areEqual(startDate, validDateRange2.getEndDate())) {
                                Boolean multipleExperiences2 = item.getMultipleExperiences();
                                Boolean bool3 = Boolean.TRUE;
                                if (Intrinsics.areEqual(multipleExperiences2, bool3)) {
                                    return Intrinsics.areEqual(item.getMultipleParks(), bool3) ? PriorityOrderConstantsGenieCards.NON_STANDARD_MULTIPLE_DAY_MULTIPLE_EXP_MULTIPLE_PARK_ORDER_LEVEL : PriorityOrderConstantsGenieCards.NON_STANDARD_MULTIPLE_DAY_MULTIPLE_EXP_SINGLE_PARK_ORDER_LEVEL;
                                }
                                return 100;
                            }
                        }
                        Boolean multipleExperiences3 = item.getMultipleExperiences();
                        Boolean bool4 = Boolean.TRUE;
                        if (Intrinsics.areEqual(multipleExperiences3, bool4)) {
                            return Intrinsics.areEqual(item.getMultipleParks(), bool4) ? 90 : 80;
                        }
                        return 70;
                }
            }
            if (item.getItemType() == ItineraryItem.ItemType.EA) {
                return item.isExistingPlanItem() ? PriorityOrderConstantsGenieCards.EXISTING_PLAN_EA_ORDER_LEVEL : PriorityOrderConstantsGenieCards.RECOMMENDATIONS_ORDER_LEVEL;
            }
            if (item.getItemType() == ItineraryItem.ItemType.FLEX_EA) {
                return PriorityOrderConstantsGenieCards.EXISTING_PLAN_FLEX_EA_ORDER_LEVEL;
            }
            if (item.getItemType() == ItineraryItem.ItemType.EEC) {
                return item.isExistingPlanItem() ? PriorityOrderConstantsGenieCards.EXISTING_PLAN_EEC_ORDER_LEVEL : PriorityOrderConstantsGenieCards.RECOMMENDATIONS_ORDER_LEVEL;
            }
            ItineraryItem.ItemType itemType3 = item.getItemType();
            ItineraryItem.ItemType itemType4 = ItineraryItem.ItemType.TSR;
            if (itemType3 == itemType4 || item.getItemType() == ItineraryItem.ItemType.MO || item.getItemType() == ItineraryItem.ItemType.QSR || item.getItemType() == ItineraryItem.ItemType.DINE_PACKAGE || item.getItemType() == ItineraryItem.ItemType.WUDP) {
                return ((item.getItemType() != itemType4 || item.isExistingPlanItem()) && (item.getItemType() != ItineraryItem.ItemType.MO || item.isExistingPlanItem())) ? PriorityOrderConstantsGenieCards.EXISTING_PLAN_DINE_ORDER_LEVEL : PriorityOrderConstantsGenieCards.RECOMMENDATIONS_ORDER_LEVEL;
            }
            if (item.getItemType() == ItineraryItem.ItemType.NDRE) {
                return PriorityOrderConstantsGenieCards.EXISTING_PLAN_NDRE_ORDER_LEVEL;
            }
            if (item.getItemType() == ItineraryItem.ItemType.NBI) {
                return PriorityOrderConstantsGenieCards.EXISTING_PLAN_NBE_ORDER_LEVEL;
            }
            if (item.getItemType() == ItineraryItem.ItemType.PERSONAL_SCHEDULE) {
                return PriorityOrderConstantsGenieCards.EXISTING_PLAN_NOTES_ORDER_LEVEL;
            }
            if (item.getItemType() != ItineraryItem.ItemType.VQ) {
                if (item.getItemType() == ItineraryItem.ItemType.STANDBY) {
                    return PriorityOrderConstantsGenieCards.RECOMMENDATIONS_ORDER_LEVEL;
                }
                return item.getItemType() == ItineraryItem.ItemType.AUDIO_TOUR ? PriorityOrderConstantsGenieCards.AUDIO_TOUR_ORDER_LEVEL : PriorityOrderConstantsGenieCards.DEFAULT_ORDER_LEVEL;
            }
            if (!item.isExistingPlanItem()) {
                return PriorityOrderConstantsGenieCards.RECOMMENDATIONS_ORDER_LEVEL;
            }
            VQTypeEnum vQTypeEnumDetermineVQTypeEnum = determineVQTypeEnum(item);
            if (vQTypeEnumDetermineVQTypeEnum != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[vQTypeEnumDetermineVQTypeEnum.ordinal()];
                if (i != 6) {
                    return i != 7 ? PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ORDER_LEVEL : PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_BACKUP_GROUP_ORDER_LEVEL;
                }
                ItineraryQueuePosition vqPosition = item.getVqPosition();
                if (vqPosition != null) {
                    vqPosition.getBoardingGroup();
                }
            }
            return PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ORDER_LEVEL;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final ItineraryItem.ParkPassSlot determineSlotForParkPass(@NotNull String slot) {
            Intrinsics.checkNotNullParameter(slot, "slot");
            switch (slot.hashCode()) {
                case -1398275649:
                    if (slot.equals(RecommenderConstants.FROM_OPEN)) {
                        return ItineraryItem.ParkPassSlot.FROM_OPEN;
                    }
                    return null;
                case 64808441:
                    if (slot.equals(RecommenderConstants.DAILY)) {
                        return ItineraryItem.ParkPassSlot.DAILY;
                    }
                    return null;
                case 75532016:
                    if (slot.equals(RecommenderConstants.OTHER)) {
                        return ItineraryItem.ParkPassSlot.OTHER;
                    }
                    return null;
                case 249514772:
                    if (slot.equals(RecommenderConstants.TO_CLOSE)) {
                        return ItineraryItem.ParkPassSlot.TO_CLOSE;
                    }
                    return null;
                default:
                    return null;
            }
        }

        @Nullable
        public final VQTypeEnum determineVQTypeEnum(@NotNull ItineraryItem itineraryItem) {
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            if (itineraryItem.getItemType() != ItineraryItem.ItemType.VQ) {
                return null;
            }
            ItineraryQueuePosition vqPosition = itineraryItem.getVqPosition();
            Queue queue = itineraryItem.getQueue();
            ItineraryQueuePosition vqPosition2 = itineraryItem.getVqPosition();
            if ((vqPosition2 != null ? vqPosition2.getBoardingGroup() : null) == null) {
                if (queue != null) {
                    return Intrinsics.areEqual(queue.isAcceptingJoins(), Boolean.TRUE) ? VQTypeEnum.OpenSingle : VQTypeEnum.UpcomingSingle;
                }
                return Intrinsics.areEqual(itineraryItem.getMultipleQueuesUpcoming(), Boolean.TRUE) ? VQTypeEnum.UpcomingMultiple : VQTypeEnum.OpenMultiple;
            }
            boolean z = false;
            if (vqPosition != null ? Intrinsics.areEqual(vqPosition.isExpired(), Boolean.TRUE) : false) {
                return VQTypeEnum.Expired;
            }
            if (vqPosition != null ? Intrinsics.areEqual(vqPosition.isReleased(), Boolean.TRUE) : false) {
                return VQTypeEnum.Released;
            }
            if (vqPosition != null && RecommenderItineraryUtilsKt.isSummonedState(vqPosition)) {
                z = true;
            }
            if (z) {
                return VQTypeEnum.Summoned;
            }
            if ((vqPosition != null ? vqPosition.getBoardingGroupType() : null) == QueueBoardingGroupType.BACKUP) {
                return VQTypeEnum.Backup;
            }
            if ((vqPosition != null ? vqPosition.getProgress() : null) != null) {
                return VQTypeEnum.InQueue;
            }
            return null;
        }

        @NotNull
        public final String ensureColorFormat(@NotNull String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (z) {
                if (!StringsKt.startsWith$default(str, RecommenderConstants.HASH_TAG, false, 2, (Object) null)) {
                    return RecommenderConstants.HASH_TAG + str;
                }
            } else if (StringsKt.startsWith$default(str, RecommenderConstants.HASH_TAG, false, 2, (Object) null)) {
                return StringsKt.substringAfter$default(str, RecommenderConstants.HASH_TAG, (String) null, 2, (Object) null);
            }
            return str;
        }

        @NotNull
        public final String getFormattedQueue(@NotNull ItineraryItem itineraryItem, @NotNull x time) {
            String queueId;
            String nextScheduledOpenTime;
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            Intrinsics.checkNotNullParameter(time, "time");
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(time.i().getTime());
            Queue queue = itineraryItem.getQueue();
            if (queue == null || (queueId = queue.getQueueId()) == null) {
                queueId = "multiple";
            }
            Queue queue2 = itineraryItem.getQueue();
            if (queue2 == null || (nextScheduledOpenTime = queue2.getNextScheduledOpenTime()) == null) {
                nextScheduledOpenTime = RecommenderItineraryUtils.NOW;
            }
            VQTypeEnum vQTypeEnumDetermineVQTypeEnum = determineVQTypeEnum(itineraryItem);
            if (vQTypeEnumDetermineVQTypeEnum == VQTypeEnum.Expired) {
                nextScheduledOpenTime = RecommenderItineraryUtils.EXPIRED;
            } else if (vQTypeEnumDetermineVQTypeEnum == VQTypeEnum.Released) {
                nextScheduledOpenTime = RecommenderItineraryUtils.RELEASED;
            }
            return str + RecommenderConstants.SEMI_COLON + queueId + RecommenderConstants.SEMI_COLON + nextScheduledOpenTime;
        }

        @Nullable
        public final MustDosGroupTypeData getMustDosGroupTypeData(@NotNull UIRecommenderItem item, @NotNull RecommenderThemer themer) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(themer, "themer");
            List<MustDosGroupTypeData> mustDosGroupTypes = themer.getMustDosGroupTypes();
            if (mustDosGroupTypes != null) {
                for (MustDosGroupTypeData mustDosGroupTypeData : mustDosGroupTypes) {
                    String facilityId = item.getFacilityId();
                    if (!CollectionsKt.contains(mustDosGroupTypeData.getEntityTypes(), facilityId != null ? StringUtils.entityType(facilityId) : null)) {
                        String itemType = item.getItemType();
                        List<MustDosGroupTypeData.ItemType> itemTypes = mustDosGroupTypeData.getItemTypes();
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemTypes, 10));
                        Iterator<T> it = itemTypes.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((MustDosGroupTypeData.ItemType) it.next()).toString());
                        }
                        if (CollectionsKt.contains(arrayList, itemType)) {
                        }
                    }
                    return mustDosGroupTypeData;
                }
            }
            return null;
        }

        @Nullable
        public final Pair<Long, Long> getParkHours(@NotNull FacilityManager facilityManager, @NotNull Date date, @NotNull String parkId) {
            Object next;
            Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Iterator<T> it = facilityManager.getParkHours(date).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Schedule schedule = (Schedule) next;
                if (schedule.getType() == Schedule.ScheduleType.OPERATING) {
                    String facilityId = schedule.getFacilityId();
                    Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                    if (StringsKt.contains$default(facilityId, parkId, false, 2, (Object) null)) {
                        break;
                    }
                }
            }
            Schedule schedule2 = (Schedule) next;
            if (schedule2 != null) {
                return new Pair<>(Long.valueOf(schedule2.getStartDate()), Long.valueOf(schedule2.getEndDate()));
            }
            return null;
        }

        @NotNull
        public final String getSiteScheme(@NotNull DestinationCode destinationCode) {
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            return destinationCode == DestinationCode.DLR ? RecommenderConstants.DLR_SCHEME : RecommenderConstants.WDW_SCHEME;
        }

        @NotNull
        public final Date getVQProgressExpiresAtDate(@NotNull String expiresAt, @NotNull x time) throws ParseException {
            Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
            Intrinsics.checkNotNullParameter(time, "time");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, Locale.getDefault());
            simpleDateFormat.setTimeZone(time.F());
            try {
                Date date = simpleDateFormat.parse(expiresAt);
                Intrinsics.checkNotNull(date);
                return date;
            } catch (ParseException unused) {
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                simpleDateFormat2.setTimeZone(time.F());
                Date date2 = simpleDateFormat2.parse(expiresAt);
                Intrinsics.checkNotNull(date2);
                return date2;
            }
        }

        public final boolean isDateTimeRangeAllDay(@NotNull ItineraryItem itineraryItem, @NotNull x time, @NotNull com.disney.wdpro.analytics.o crashHelper) {
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
            DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
            DateTimeRange experienceTimeRange = itineraryItem.getExperienceTimeRange();
            DateTimeRange validDateRange = itineraryItem.getValidDateRange();
            if (arrivalTimeRange == null && experienceTimeRange == null && validDateRange == null) {
                return false;
            }
            return verifyDateTimeRangeAsAllDay(arrivalTimeRange, time, crashHelper) || verifyDateTimeRangeAsAllDay(experienceTimeRange, time, crashHelper) || verifyDateTimeRangeAsAllDay(validDateRange, time, crashHelper);
        }

        public final boolean isGeniePlusFooter(@NotNull UIRecommenderItem.StatusInfo statusInfo, @NotNull RecommenderThemer recommenderThemer) {
            Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            ItineraryIndicatorData itineraryIndicator = recommenderThemer.getItineraryIndicator(RecommenderIndicatorType.GENIE_PLUS);
            String userAlertAnalyticsType = statusInfo.getUserAlertAnalyticsType();
            if (Intrinsics.areEqual(userAlertAnalyticsType, itineraryIndicator != null ? itineraryIndicator.getAnalyticsType() : null)) {
                return true;
            }
            return Intrinsics.areEqual(userAlertAnalyticsType, itineraryIndicator != null ? itineraryIndicator.getIndicatorType() : null);
        }

        public final boolean isLLFooter(@NotNull UIRecommenderItem.StatusInfo statusInfo) {
            Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
            return Intrinsics.areEqual(statusInfo.getUserAlertAnalyticsType(), "UPSELL");
        }

        public final boolean isPreParkOpen(@NotNull String parkId, @NotNull FacilityManager facilityManager, @NotNull x time) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
            Intrinsics.checkNotNullParameter(time, "time");
            Calendar calendarI = time.i();
            calendarI.setTimeZone(time.F());
            Date time2 = calendarI.getTime();
            Intrinsics.checkNotNull(time2);
            Pair<Long, Long> parkHours = getParkHours(facilityManager, time2, StringsKt.substringBefore$default(parkId, ";entityType=", (String) null, 2, (Object) null));
            Date date = parkHours != null ? new Date(((Number) parkHours.getFirst()).longValue()) : null;
            if (date != null) {
                return date.after(time2);
            }
            return false;
        }

        public final boolean itemContainsGeniePlusFooter(@NotNull UIRecommenderItem uiRecommenderItem, @NotNull RecommenderThemer recommenderThemer) {
            Intrinsics.checkNotNullParameter(uiRecommenderItem, "uiRecommenderItem");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            List<UIRecommenderItem.StatusInfo> footers = uiRecommenderItem.getFooters();
            List<UIRecommenderItem.StatusInfo> list = footers;
            if (list != null && !list.isEmpty()) {
                List<UIRecommenderItem.StatusInfo> list2 = footers;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return false;
                }
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (RecommenderItineraryUtils.INSTANCE.isGeniePlusFooter((UIRecommenderItem.StatusInfo) it.next(), recommenderThemer)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final boolean itemContainsLLFooter(@NotNull UIRecommenderItem uiRecommenderItem) {
            Intrinsics.checkNotNullParameter(uiRecommenderItem, "uiRecommenderItem");
            List<UIRecommenderItem.StatusInfo> footers = uiRecommenderItem.getFooters();
            List<UIRecommenderItem.StatusInfo> list = footers;
            if (list != null && !list.isEmpty()) {
                List<UIRecommenderItem.StatusInfo> list2 = footers;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return false;
                }
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (RecommenderItineraryUtils.INSTANCE.isLLFooter((UIRecommenderItem.StatusInfo) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @NotNull
        public final List<UIRecommenderItem> moveBoardingGroupOVQsAfterPPandRA(@NotNull List<? extends UIRecommenderItem> uiRecommenderItems) {
            int iNextIndex;
            UIRecommenderItem uIRecommenderItemPrevious;
            ItineraryQueuePosition vqPosition;
            Integer boardingGroup;
            Intrinsics.checkNotNullParameter(uiRecommenderItems, "uiRecommenderItems");
            List<UIRecommenderItem> mutableList = CollectionsKt.toMutableList(uiRecommenderItems);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = mutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) next;
                ItineraryItem itineraryItem = uIRecommenderItem.getItineraryItem();
                if ((itineraryItem != null ? itineraryItem.getItemType() : null) == ItineraryItem.ItemType.VQ && (vqPosition = uIRecommenderItem.getItineraryItem().getVqPosition()) != null && (boardingGroup = vqPosition.getBoardingGroup()) != null && boardingGroup.intValue() == 0) {
                    arrayList.add(next);
                }
            }
            mutableList.removeAll(arrayList);
            ListIterator<UIRecommenderItem> listIterator = mutableList.listIterator(mutableList.size());
            do {
                if (listIterator.hasPrevious()) {
                    uIRecommenderItemPrevious = listIterator.previous();
                    ItineraryItem itineraryItem2 = uIRecommenderItemPrevious.getItineraryItem();
                    if ((itineraryItem2 != null ? itineraryItem2.getItemType() : null) != ItineraryItem.ItemType.PP) {
                        ItineraryItem itineraryItem3 = uIRecommenderItemPrevious.getItineraryItem();
                        if ((itineraryItem3 != null ? itineraryItem3.getItemType() : null) == ItineraryItem.ItemType.RESORT) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    iNextIndex = -1;
                }
                mutableList.addAll(iNextIndex + 1, arrayList);
                return mutableList;
            } while (!Intrinsics.areEqual(uIRecommenderItemPrevious.getItemType(), ItineraryItem.ItemType.RA.getValue()));
            iNextIndex = listIterator.nextIndex();
            mutableList.addAll(iNextIndex + 1, arrayList);
            return mutableList;
        }

        public final boolean passesJoinVirtualQueueEligibilityCheck(@NotNull ItineraryItem item, @NotNull RecommenderThemer themer) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(themer, "themer");
            return themer.getBoolean(MerlinBooleanType.EnableJoinVirtualQueues) || item.getItemType() != ItineraryItem.ItemType.VQ;
        }

        @NotNull
        public final List<UIRecommenderItem> postSortVQWorkaround(@NotNull List<? extends UIRecommenderItem> uiRecommenderItems, @NotNull RecommenderThemer themer) {
            int iNextIndex;
            ItineraryQueuePosition vqPosition;
            Integer boardingGroup;
            String statusDescription;
            ItineraryQueuePosition vqPosition2;
            Intrinsics.checkNotNullParameter(uiRecommenderItems, "uiRecommenderItems");
            Intrinsics.checkNotNullParameter(themer, "themer");
            List<UIRecommenderItem> mutableList = CollectionsKt.toMutableList(uiRecommenderItems);
            ListIterator<UIRecommenderItem> listIterator = mutableList.listIterator(mutableList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                UIRecommenderItem uIRecommenderItemPrevious = listIterator.previous();
                ItineraryItem itineraryItem = uIRecommenderItemPrevious.getItineraryItem();
                if ((itineraryItem != null ? itineraryItem.getItemType() : null) != ItineraryItem.ItemType.PP) {
                    ItineraryItem itineraryItem2 = uIRecommenderItemPrevious.getItineraryItem();
                    if ((itineraryItem2 != null ? itineraryItem2.getItemType() : null) == ItineraryItem.ItemType.RESORT || Intrinsics.areEqual(uIRecommenderItemPrevious.getItemType(), ItineraryItem.ItemType.RA.toString())) {
                    }
                }
                iNextIndex = listIterator.nextIndex();
                break;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = mutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    mutableList.removeAll(arrayList);
                    mutableList.addAll(iNextIndex + 1, arrayList);
                    return mutableList;
                }
                Object next = it.next();
                UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) next;
                ItineraryItem itineraryItem3 = uIRecommenderItem.getItineraryItem();
                boolean z = ((itineraryItem3 == null || (vqPosition2 = itineraryItem3.getVqPosition()) == null) ? null : vqPosition2.getExpiresAt()) == null && (statusDescription = uIRecommenderItem.getStatusDescription()) != null && StringsKt.contains$default(statusDescription, themer.getString(MerlinStringType.ItineraryVirtualQueueSummonedAnytimeDescription), false, 2, (Object) null);
                ItineraryItem itineraryItem4 = uIRecommenderItem.getItineraryItem();
                boolean z2 = (itineraryItem4 == null || (vqPosition = itineraryItem4.getVqPosition()) == null || (boardingGroup = vqPosition.getBoardingGroup()) == null || boardingGroup.intValue() != 0) ? false : true;
                ItineraryItem itineraryItem5 = uIRecommenderItem.getItineraryItem();
                if ((itineraryItem5 != null ? itineraryItem5.getItemType() : null) == ItineraryItem.ItemType.VQ && uIRecommenderItem.getItineraryItem().isExistingPlanItem() && (z || z2)) {
                    arrayList.add(next);
                }
            }
        }

        public final void reorderNonStandardVQs(@NotNull List<RecommenderGenieCardDataModelImpl> itineraryItems) {
            int iNextIndex;
            UIRecommenderItem uiRecommenderItem;
            ItineraryQueuePosition vqPosition;
            Integer boardingGroup;
            Intrinsics.checkNotNullParameter(itineraryItems, "itineraryItems");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = itineraryItems.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl = (RecommenderGenieCardDataModelImpl) next;
                ItineraryItem itineraryItem = recommenderGenieCardDataModelImpl.getItineraryItem();
                if ((itineraryItem != null ? itineraryItem.getItemType() : null) == ItineraryItem.ItemType.VQ && (vqPosition = recommenderGenieCardDataModelImpl.getItineraryItem().getVqPosition()) != null && (boardingGroup = vqPosition.getBoardingGroup()) != null && boardingGroup.intValue() == 0) {
                    arrayList.add(next);
                }
            }
            itineraryItems.removeAll(arrayList);
            ListIterator<RecommenderGenieCardDataModelImpl> listIterator = itineraryItems.listIterator(itineraryItems.size());
            do {
                if (listIterator.hasPrevious()) {
                    RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImplPrevious = listIterator.previous();
                    ItineraryItem itineraryItem2 = recommenderGenieCardDataModelImplPrevious.getItineraryItem();
                    if (itineraryItem2 != null && itineraryItem2.isExistingPlanItem()) {
                        break;
                    } else {
                        uiRecommenderItem = recommenderGenieCardDataModelImplPrevious.get_uiRecommenderItem();
                    }
                } else {
                    iNextIndex = -1;
                }
                itineraryItems.addAll(iNextIndex + 1, arrayList);
            } while (!Intrinsics.areEqual(uiRecommenderItem != null ? uiRecommenderItem.getItemType() : null, ItineraryItem.ItemType.RA.getValue()));
            iNextIndex = listIterator.nextIndex();
            itineraryItems.addAll(iNextIndex + 1, arrayList);
        }

        @NotNull
        public final Comparator<RecommenderGenieCardDataModel> sortRecommenderGenieCardDataModels() {
            return new Comparator() { // from class: com.disney.wdpro.recommender.core.utils.n
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return RecommenderItineraryUtils.Companion.sortRecommenderGenieCardDataModels$lambda$0((RecommenderGenieCardDataModel) obj, (RecommenderGenieCardDataModel) obj2);
                }
            };
        }

        @NotNull
        public final Comparator<UIRecommenderItem> sortUIRecommenderItems() {
            return new Comparator() { // from class: com.disney.wdpro.recommender.core.utils.m
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return RecommenderItineraryUtils.Companion.sortUIRecommenderItems$lambda$0((UIRecommenderItem) obj, (UIRecommenderItem) obj2);
                }
            };
        }

        @NotNull
        public final Comparator<UIRecommenderItem> sortUIRecommenderPreArrivalMustDos() {
            return new Comparator() { // from class: com.disney.wdpro.recommender.core.utils.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return RecommenderItineraryUtils.Companion.sortUIRecommenderPreArrivalMustDos$lambda$0((UIRecommenderItem) obj, (UIRecommenderItem) obj2);
                }
            };
        }

        @NotNull
        public final Comparator<UIRecommenderItem> sortUIRecommenderPreArrivalRecommendedItems() {
            return new Comparator() { // from class: com.disney.wdpro.recommender.core.utils.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return RecommenderItineraryUtils.Companion.sortUIRecommenderPreArrivalRecommendedItems$lambda$0((UIRecommenderItem) obj, (UIRecommenderItem) obj2);
                }
            };
        }

        /* JADX WARN: Code duplicated, block: B:153:0x045d  */
        /* JADX WARN: Code duplicated, block: B:159:0x0468  */
        /* JADX WARN: Code duplicated, block: B:161:0x0477  */
        /* JADX WARN: Code duplicated, block: B:164:0x0483  */
        /* JADX WARN: Code duplicated, block: B:167:0x048d  */
        /* JADX WARN: Code duplicated, block: B:200:0x0556  */
        /* JADX WARN: Code duplicated, block: B:253:0x0653  */
        /* JADX WARN: Code duplicated, block: B:300:0x07f4  */
        /* JADX WARN: Code duplicated, block: B:302:0x07fa  */
        /* JADX WARN: Code duplicated, block: B:305:0x080f A[LOOP:2: B:303:0x0809->B:305:0x080f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:307:0x0829  */
        /* JADX WARN: Code duplicated, block: B:308:0x082d  */
        /* JADX WARN: Code duplicated, block: B:377:0x0480 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:62:0x0190  */
        /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:71:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:74:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:76:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:77:0x0207  */
        /* JADX WARN: Code duplicated, block: B:79:0x020b  */
        /* JADX WARN: Code duplicated, block: B:80:0x0223  */
        /* JADX WARN: Code duplicated, block: B:82:0x0227  */
        /* JADX WARN: Code duplicated, block: B:83:0x023f  */
        /* JADX WARN: Code duplicated, block: B:85:0x024b  */
        /* JADX WARN: Code duplicated, block: B:86:0x027c  */
        /* JADX WARN: Code duplicated, block: B:88:0x0288  */
        /* JADX WARN: Code duplicated, block: B:89:0x02b5  */
        /* JADX WARN: Code duplicated, block: B:91:0x02c3  */
        /* JADX WARN: Code duplicated, block: B:93:0x02c9  */
        /* JADX WARN: Code duplicated, block: B:95:0x02d5  */
        /* JADX WARN: Code duplicated, block: B:96:0x02da  */
        @NotNull
        public final List<ItineraryItem> transformItineraryEntitiesToItems(@NotNull List<ItineraryItem> itineraryEntities, @NotNull x time, @NotNull DestinationCode destinationCode, @NotNull ResortCardManager resortCardManager, @NotNull MyPlansDashboardRepository myPlansDashboardRepository, @NotNull Context context, @NotNull IDateTimeUtils dateTimeUtils, @NotNull MyPlansRepository myPlansRepository, boolean hasFuturePlans, @NotNull GenieDayOrderInfoRepository orderInfoRepository) {
            Object obj;
            Integer dcaCount;
            Integer dlCount;
            ArrayList arrayList;
            String facilityId;
            String str;
            String str2;
            DateTimeRange dateTimeRange;
            ItineraryItem.ItemType itemType;
            DateTimeRange dateTimeRange2;
            boolean z;
            boolean z2;
            DateTimeRange dateTimeRange3;
            ItineraryItem.ItemSubType itemSubType;
            ParkPassTicketCount parkPassTicketCount;
            String str3;
            ItineraryItem.ParkPassSlot parkPassSlot;
            String str4;
            ItineraryItem.ItemType itemType2;
            ItineraryQueuePosition itineraryQueuePosition;
            DateTimeRange dateTimeRange4;
            String[] strArr;
            int i;
            String str5;
            Resort resort;
            Note note;
            Boolean bool;
            String str6;
            String str7;
            String status;
            Boolean bool2;
            String str8;
            String facilityId2;
            String reservationNumber;
            String status2;
            List list;
            String strValueOf;
            AccommodationStatus status3;
            Boolean bool3;
            String str9;
            String reservationNumber2;
            OlciEligibilityStatus status4;
            String status5;
            ItineraryItem.ItemSubType itemSubType2;
            Boolean boolValueOf;
            ItineraryItem.ItemType itemType3;
            ItineraryItem.ItemType itemType4;
            List list2;
            Iterator it;
            ItineraryItem.ItemType itemType5;
            String facilityName;
            DateTimeRange dateTimeRange5;
            int i2;
            String[] strArr2;
            List guests;
            ArrayList arrayList2;
            Iterator it2;
            String str10;
            String strConvertTimeHHmmssToHHmmaa;
            String str11;
            String slot;
            ItineraryItem.ParkPassSlot parkPassSlotDetermineSlotForParkPass;
            DateTimeRange dateTimeRange6;
            DateTimeRange dateTimeRange7;
            ReservationType reservationTypeFindReservationType;
            DateTimeRange dateTimeRange8;
            ItineraryItem.ItemSubType itemSubType3;
            DateTimeRange dateTimeRange9;
            ParkPassTicketCount parkPassTicketCount2;
            ItineraryItem.ItemType itemType6;
            String displayStartTime;
            String displayEndTime;
            x xVar = time;
            IDateTimeUtils iDateTimeUtils = dateTimeUtils;
            int i3 = 0;
            Intrinsics.checkNotNullParameter(itineraryEntities, "itineraryEntities");
            Intrinsics.checkNotNullParameter(xVar, "time");
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            Intrinsics.checkNotNullParameter(resortCardManager, "resortCardManager");
            Intrinsics.checkNotNullParameter(myPlansDashboardRepository, "myPlansDashboardRepository");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
            Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
            Intrinsics.checkNotNullParameter(orderInfoRepository, "orderInfoRepository");
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : itineraryEntities) {
                if (((ItineraryItem) obj2).getId() != null) {
                    arrayList4.add(obj2);
                }
            }
            for (Iterator it3 = arrayList4.iterator(); it3.hasNext(); it3 = it3) {
                FastPassItem fastPassItem = (ItineraryItem) it3.next();
                Date startDateTime = fastPassItem.getStartDateTime();
                if (startDateTime == null) {
                    i2 = i3;
                    arrayList = arrayList3;
                } else {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    arrayList = arrayList3;
                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault());
                    simpleDateFormat.setTimeZone(xVar.F());
                    simpleDateFormat2.setTimeZone(xVar.F());
                    Companion companion = RecommenderItineraryUtils.INSTANCE;
                    Date dateDetermineEndDate = companion.determineEndDate(startDateTime, fastPassItem.getEndDateTime(), xVar);
                    String str12 = simpleDateFormat.format(startDateTime);
                    String str13 = simpleDateFormat.format(dateDetermineEndDate);
                    String str14 = simpleDateFormat2.format(startDateTime);
                    String str15 = simpleDateFormat2.format(dateDetermineEndDate);
                    String id = fastPassItem.getId();
                    String strSubstringBefore$default = id != null ? StringsKt.substringBefore$default(id, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null) : null;
                    String str16 = "";
                    String str17 = strSubstringBefore$default == null ? "" : strSubstringBefore$default;
                    ItineraryFacilityItem itineraryFacilityItem = fastPassItem instanceof ItineraryFacilityItem ? (ItineraryFacilityItem) fastPassItem : null;
                    if (itineraryFacilityItem != null) {
                        facilityId = itineraryFacilityItem.getFacilityId();
                        Unit unit = Unit.INSTANCE;
                    } else {
                        facilityId = null;
                    }
                    FastPassItem fastPassItem2 = fastPassItem instanceof FastPassItem ? fastPassItem : null;
                    String str18 = RecommenderConstants.MAGIC_KINGDOM_PARK_ID;
                    if (fastPassItem2 != null) {
                        String parkPassDeeplink = myPlansRepository.getParkPassDeeplink();
                        FastPassItem fastPassItem3 = fastPassItem;
                        if (fastPassItem3.getDisplayStartTime() == null || (((displayStartTime = fastPassItem3.getDisplayStartTime()) != null && displayStartTime.length() == 0) || fastPassItem3.getDisplayEndTime() == null || ((displayEndTime = fastPassItem3.getDisplayEndTime()) != null && displayEndTime.length() == 0))) {
                            str10 = facilityId;
                        } else {
                            str10 = facilityId;
                            if (fastPassItem3.getKind() == LineEntitlementKind.PARK_PASS) {
                                String displayStartTime2 = fastPassItem3.getDisplayStartTime();
                                Intrinsics.checkNotNullExpressionValue(displayStartTime2, "getDisplayStartTime(...)");
                                String strConvertTimeHHmmssToHHmmaa2 = iDateTimeUtils.convertTimeHHmmssToHHmmaa(displayStartTime2);
                                String displayEndTime2 = fastPassItem3.getDisplayEndTime();
                                Intrinsics.checkNotNullExpressionValue(displayEndTime2, "getDisplayEndTime(...)");
                                strConvertTimeHHmmssToHHmmaa = iDateTimeUtils.convertTimeHHmmssToHHmmaa(displayEndTime2);
                                str11 = strConvertTimeHHmmssToHHmmaa2;
                            }
                            slot = fastPassItem2.getSlot();
                            if (slot == null && !StringsKt.isBlank(slot)) {
                                String slot2 = fastPassItem2.getSlot();
                                Intrinsics.checkNotNullExpressionValue(slot2, "getSlot(...)");
                                parkPassSlotDetermineSlotForParkPass = companion.determineSlotForParkPass(slot2);
                            }
                            if (fastPassItem2.isAllDay()) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange6 = null;
                            } else {
                                dateTimeRange6 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange7 = null;
                            }
                            boolean zHasMultipleParks = fastPassItem2.hasMultipleParks();
                            boolean zHasMultipleExperiences = fastPassItem2.hasMultipleExperiences();
                            ItineraryItem.ParkPassSlot parkPassSlot2 = parkPassSlotDetermineSlotForParkPass;
                            reservationTypeFindReservationType = ReservationType.findReservationType(fastPassItem2.getReservationType());
                            dateTimeRange8 = dateTimeRange6;
                            if (reservationTypeFindReservationType == ReservationType.ANIMAL_KINGDOM_PARK) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange10 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                itemType6 = ItineraryItem.ItemType.PP;
                                dateTimeRange8 = dateTimeRange10;
                                str10 = RecommenderConstants.ANIMAL_KINGDOM_PARK_ID;
                            } else if (reservationTypeFindReservationType == ReservationType.EPCOT_PARK) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange11 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                itemType6 = ItineraryItem.ItemType.PP;
                                dateTimeRange8 = dateTimeRange11;
                                str10 = RecommenderConstants.EPCOT_PARK_ID;
                            } else if (reservationTypeFindReservationType == ReservationType.HOLLYWOOD_STUDIOS_PARK) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange12 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                itemType6 = ItineraryItem.ItemType.PP;
                                dateTimeRange8 = dateTimeRange12;
                                str10 = RecommenderConstants.HOLLYWOODD_STUDIOS_PARK_ID;
                            } else {
                                if (reservationTypeFindReservationType == ReservationType.MAGIC_KINGDOM_PARK) {
                                    dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    DateTimeRange dateTimeRange13 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    itemType6 = ItineraryItem.ItemType.PP;
                                    dateTimeRange8 = dateTimeRange13;
                                    str10 = RecommenderConstants.MAGIC_KINGDOM_PARK_ID;
                                } else if (Intrinsics.areEqual(fastPassItem2.getReservationType(), RecommenderConstants.RESERVATION_TYPE_DISNEYLAND_PARK)) {
                                    dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    DateTimeRange dateTimeRange14 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    DateTimeRange dateTimeRange15 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    ItineraryItem.ItemType itemType7 = ItineraryItem.ItemType.PP;
                                    ParkPassTicketCount parkPassTicketCount3 = new ParkPassTicketCount(Integer.valueOf(fastPassItem2.getGuests().size()), 0);
                                    strConvertTimeHHmmssToHHmmaa = strConvertTimeHHmmssToHHmmaa;
                                    dateTimeRange8 = dateTimeRange14;
                                    itemType6 = itemType7;
                                    itemSubType3 = null;
                                    parkPassTicketCount2 = parkPassTicketCount3;
                                    dateTimeRange9 = dateTimeRange15;
                                    str10 = RecommenderConstants.DISNEYLAND_PARK_ID;
                                } else if (Intrinsics.areEqual(fastPassItem2.getReservationType(), RecommenderConstants.RESERVATION_TYPE_CALIFORNIA_ADVENTURE_PARK)) {
                                    dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    DateTimeRange dateTimeRange16 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                    ItineraryItem.ItemType itemType8 = ItineraryItem.ItemType.PP;
                                    strConvertTimeHHmmssToHHmmaa = strConvertTimeHHmmssToHHmmaa;
                                    ParkPassTicketCount parkPassTicketCount4 = new ParkPassTicketCount(0, Integer.valueOf(fastPassItem2.getGuests().size()));
                                    dateTimeRange8 = dateTimeRange16;
                                    str10 = RecommenderConstants.CALIFORNIA_ADVENTURE_PARK_ID;
                                    itemType6 = itemType8;
                                    parkPassTicketCount2 = parkPassTicketCount4;
                                    itemSubType3 = null;
                                } else {
                                    strConvertTimeHHmmssToHHmmaa = strConvertTimeHHmmssToHHmmaa;
                                    if (fastPassItem2.getSubType().equals(FastPassSubtype.NON_STANDARD)) {
                                        itemType6 = ItineraryItem.ItemType.NON_STANDARD;
                                        itemSubType3 = null;
                                    } else if (fastPassItem2.getSubType().equals(FastPassSubtype.DAS)) {
                                        itemType6 = ItineraryItem.ItemType.NON_STANDARD;
                                        itemSubType3 = ItineraryItem.ItemSubType.DAS;
                                    } else {
                                        itemSubType3 = null;
                                        dateTimeRange9 = null;
                                        parkPassTicketCount2 = null;
                                        itemType6 = null;
                                    }
                                    dateTimeRange9 = null;
                                    parkPassTicketCount2 = null;
                                }
                                Unit unit2 = Unit.INSTANCE;
                                itemSubType = itemSubType3;
                                parkPassTicketCount = parkPassTicketCount2;
                                str3 = parkPassDeeplink;
                                dateTimeRange3 = dateTimeRange8;
                                parkPassSlot = parkPassSlot2;
                                str = strConvertTimeHHmmssToHHmmaa;
                                dateTimeRange = dateTimeRange9;
                                dateTimeRange2 = dateTimeRange7;
                                itemType = itemType6;
                                z = zHasMultipleParks;
                                z2 = zHasMultipleExperiences;
                                str2 = str11;
                                facilityId = str10;
                            }
                            itemSubType3 = null;
                            parkPassTicketCount2 = null;
                            Unit unit3 = Unit.INSTANCE;
                            itemSubType = itemSubType3;
                            parkPassTicketCount = parkPassTicketCount2;
                            str3 = parkPassDeeplink;
                            dateTimeRange3 = dateTimeRange8;
                            parkPassSlot = parkPassSlot2;
                            str = strConvertTimeHHmmssToHHmmaa;
                            dateTimeRange = dateTimeRange9;
                            dateTimeRange2 = dateTimeRange7;
                            itemType = itemType6;
                            z = zHasMultipleParks;
                            z2 = zHasMultipleExperiences;
                            str2 = str11;
                            facilityId = str10;
                        }
                        if (fastPassItem3.getKind() == LineEntitlementKind.PARK_PASS && destinationCode == DestinationCode.DLR) {
                            strConvertTimeHHmmssToHHmmaa = "";
                            str11 = strConvertTimeHHmmssToHHmmaa;
                        } else {
                            strConvertTimeHHmmssToHHmmaa = str15;
                            str11 = str14;
                        }
                        slot = fastPassItem2.getSlot();
                        parkPassSlotDetermineSlotForParkPass = slot == null ? null : null;
                        if (fastPassItem2.isAllDay()) {
                            dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            dateTimeRange6 = null;
                        } else {
                            dateTimeRange6 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            dateTimeRange7 = null;
                        }
                        boolean zHasMultipleParks2 = fastPassItem2.hasMultipleParks();
                        boolean zHasMultipleExperiences2 = fastPassItem2.hasMultipleExperiences();
                        ItineraryItem.ParkPassSlot parkPassSlot3 = parkPassSlotDetermineSlotForParkPass;
                        reservationTypeFindReservationType = ReservationType.findReservationType(fastPassItem2.getReservationType());
                        dateTimeRange8 = dateTimeRange6;
                        if (reservationTypeFindReservationType == ReservationType.ANIMAL_KINGDOM_PARK) {
                            dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            DateTimeRange dateTimeRange17 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            itemType6 = ItineraryItem.ItemType.PP;
                            dateTimeRange8 = dateTimeRange17;
                            str10 = RecommenderConstants.ANIMAL_KINGDOM_PARK_ID;
                        } else if (reservationTypeFindReservationType == ReservationType.EPCOT_PARK) {
                            dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            DateTimeRange dateTimeRange18 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            itemType6 = ItineraryItem.ItemType.PP;
                            dateTimeRange8 = dateTimeRange18;
                            str10 = RecommenderConstants.EPCOT_PARK_ID;
                        } else if (reservationTypeFindReservationType == ReservationType.HOLLYWOOD_STUDIOS_PARK) {
                            dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            DateTimeRange dateTimeRange19 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                            itemType6 = ItineraryItem.ItemType.PP;
                            dateTimeRange8 = dateTimeRange19;
                            str10 = RecommenderConstants.HOLLYWOODD_STUDIOS_PARK_ID;
                        } else {
                            if (reservationTypeFindReservationType == ReservationType.MAGIC_KINGDOM_PARK) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange110 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                itemType6 = ItineraryItem.ItemType.PP;
                                dateTimeRange8 = dateTimeRange110;
                                str10 = RecommenderConstants.MAGIC_KINGDOM_PARK_ID;
                            } else if (Intrinsics.areEqual(fastPassItem2.getReservationType(), RecommenderConstants.RESERVATION_TYPE_DISNEYLAND_PARK)) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange111 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange112 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                ItineraryItem.ItemType itemType9 = ItineraryItem.ItemType.PP;
                                ParkPassTicketCount parkPassTicketCount5 = new ParkPassTicketCount(Integer.valueOf(fastPassItem2.getGuests().size()), 0);
                                strConvertTimeHHmmssToHHmmaa = strConvertTimeHHmmssToHHmmaa;
                                dateTimeRange8 = dateTimeRange111;
                                itemType6 = itemType9;
                                itemSubType3 = null;
                                parkPassTicketCount2 = parkPassTicketCount5;
                                dateTimeRange9 = dateTimeRange112;
                                str10 = RecommenderConstants.DISNEYLAND_PARK_ID;
                            } else if (Intrinsics.areEqual(fastPassItem2.getReservationType(), RecommenderConstants.RESERVATION_TYPE_CALIFORNIA_ADVENTURE_PARK)) {
                                dateTimeRange7 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                DateTimeRange dateTimeRange113 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                dateTimeRange9 = new DateTimeRange(str12, str13, str11, strConvertTimeHHmmssToHHmmaa);
                                ItineraryItem.ItemType itemType10 = ItineraryItem.ItemType.PP;
                                strConvertTimeHHmmssToHHmmaa = strConvertTimeHHmmssToHHmmaa;
                                ParkPassTicketCount parkPassTicketCount6 = new ParkPassTicketCount(0, Integer.valueOf(fastPassItem2.getGuests().size()));
                                dateTimeRange8 = dateTimeRange113;
                                str10 = RecommenderConstants.CALIFORNIA_ADVENTURE_PARK_ID;
                                itemType6 = itemType10;
                                parkPassTicketCount2 = parkPassTicketCount6;
                                itemSubType3 = null;
                            } else {
                                strConvertTimeHHmmssToHHmmaa = strConvertTimeHHmmssToHHmmaa;
                                if (fastPassItem2.getSubType().equals(FastPassSubtype.NON_STANDARD)) {
                                    itemType6 = ItineraryItem.ItemType.NON_STANDARD;
                                    itemSubType3 = null;
                                } else if (fastPassItem2.getSubType().equals(FastPassSubtype.DAS)) {
                                    itemType6 = ItineraryItem.ItemType.NON_STANDARD;
                                    itemSubType3 = ItineraryItem.ItemSubType.DAS;
                                } else {
                                    itemSubType3 = null;
                                    dateTimeRange9 = null;
                                    parkPassTicketCount2 = null;
                                    itemType6 = null;
                                }
                                dateTimeRange9 = null;
                                parkPassTicketCount2 = null;
                            }
                            Unit unit4 = Unit.INSTANCE;
                            itemSubType = itemSubType3;
                            parkPassTicketCount = parkPassTicketCount2;
                            str3 = parkPassDeeplink;
                            dateTimeRange3 = dateTimeRange8;
                            parkPassSlot = parkPassSlot3;
                            str = strConvertTimeHHmmssToHHmmaa;
                            dateTimeRange = dateTimeRange9;
                            dateTimeRange2 = dateTimeRange7;
                            itemType = itemType6;
                            z = zHasMultipleParks2;
                            z2 = zHasMultipleExperiences2;
                            str2 = str11;
                            facilityId = str10;
                        }
                        itemSubType3 = null;
                        parkPassTicketCount2 = null;
                        Unit unit5 = Unit.INSTANCE;
                        itemSubType = itemSubType3;
                        parkPassTicketCount = parkPassTicketCount2;
                        str3 = parkPassDeeplink;
                        dateTimeRange3 = dateTimeRange8;
                        parkPassSlot = parkPassSlot3;
                        str = strConvertTimeHHmmssToHHmmaa;
                        dateTimeRange = dateTimeRange9;
                        dateTimeRange2 = dateTimeRange7;
                        itemType = itemType6;
                        z = zHasMultipleParks2;
                        z2 = zHasMultipleExperiences2;
                        str2 = str11;
                        facilityId = str10;
                    } else {
                        str16 = "";
                        str = str15;
                        str2 = str14;
                        dateTimeRange = null;
                        itemType = null;
                        dateTimeRange2 = null;
                        z = false;
                        z2 = false;
                        dateTimeRange3 = null;
                        itemSubType = null;
                        parkPassTicketCount = null;
                        str3 = null;
                        parkPassSlot = null;
                    }
                    if (fastPassItem instanceof NDREItem) {
                        itemType5 = ItineraryItem.ItemType.EEC;
                        facilityName = ((NDREItem) fastPassItem).getFacilityName();
                        dateTimeRange5 = new DateTimeRange(str12, str13, str2, str);
                    } else {
                        if (fastPassItem instanceof DiningItem) {
                            itemType5 = ItineraryItem.ItemType.TSR;
                            facilityName = ((DiningItem) fastPassItem).getFacilityName();
                            dateTimeRange5 = new DateTimeRange(str12, str13, str2, str);
                        } else {
                            if (fastPassItem instanceof NonBookableItem) {
                                itemType = ItineraryItem.ItemType.NBI;
                                dateTimeRange = new DateTimeRange(str12, str13, str2, str);
                            } else {
                                boolean z3 = fastPassItem instanceof LineEntitlementItem;
                                boolean z4 = true;
                                if (z3) {
                                    DateTimeRange dateTimeRange20 = new DateTimeRange(str12, str13, str2, str);
                                    LineEntitlementItem lineEntitlementItem = z3 ? (LineEntitlementItem) fastPassItem : null;
                                    if (lineEntitlementItem != null) {
                                        LineEntitlementItem lineEntitlementItem2 = lineEntitlementItem;
                                        if (lineEntitlementItem.getKind() == LineEntitlementKind.STANDARD) {
                                            itemType3 = ItineraryItem.ItemType.EA;
                                        } else if (lineEntitlementItem2.getKind() == LineEntitlementKind.FLEX) {
                                            itemType3 = ItineraryItem.ItemType.FLEX_EA;
                                        } else {
                                            if (lineEntitlementItem2.getKind() == LineEntitlementKind.DAS) {
                                                itemType4 = ItineraryItem.ItemType.NON_STANDARD;
                                                itemSubType2 = ItineraryItem.ItemSubType.DAS;
                                            } else if (lineEntitlementItem2.getKind() == LineEntitlementKind.FDS) {
                                                itemType4 = ItineraryItem.ItemType.NON_STANDARD;
                                                itemSubType2 = ItineraryItem.ItemSubType.FDS;
                                            } else {
                                                if (lineEntitlementItem2.getKind() == LineEntitlementKind.PARK_PASS) {
                                                    ItineraryItem.ItemType itemType11 = ItineraryItem.ItemType.PP;
                                                    ReservationType reservationTypeFindReservationType2 = ReservationType.findReservationType(lineEntitlementItem2.getReservationType());
                                                    if (reservationTypeFindReservationType2 == ReservationType.ANIMAL_KINGDOM_PARK) {
                                                        DateTimeRange dateTimeRange21 = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange20 = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange2 = dateTimeRange21;
                                                        itemType = itemType11;
                                                        str18 = RecommenderConstants.ANIMAL_KINGDOM_PARK_ID;
                                                    } else if (reservationTypeFindReservationType2 == ReservationType.EPCOT_PARK) {
                                                        DateTimeRange dateTimeRange22 = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange20 = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange2 = dateTimeRange22;
                                                        itemType = itemType11;
                                                        str18 = RecommenderConstants.EPCOT_PARK_ID;
                                                    } else if (reservationTypeFindReservationType2 == ReservationType.HOLLYWOOD_STUDIOS_PARK) {
                                                        DateTimeRange dateTimeRange23 = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange20 = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange = new DateTimeRange(str12, str13, str2, str);
                                                        dateTimeRange2 = dateTimeRange23;
                                                        itemType = itemType11;
                                                        str18 = RecommenderConstants.HOLLYWOODD_STUDIOS_PARK_ID;
                                                    } else {
                                                        if (reservationTypeFindReservationType2 == ReservationType.MAGIC_KINGDOM_PARK) {
                                                            DateTimeRange dateTimeRange24 = new DateTimeRange(str12, str13, str2, str);
                                                            dateTimeRange20 = new DateTimeRange(str12, str13, str2, str);
                                                            dateTimeRange = new DateTimeRange(str12, str13, str2, str);
                                                            dateTimeRange2 = dateTimeRange24;
                                                        } else {
                                                            str18 = facilityId;
                                                        }
                                                        itemType = itemType11;
                                                    }
                                                } else {
                                                    itemType3 = ItineraryItem.ItemType.NON_STANDARD;
                                                }
                                                itemSubType2 = itemSubType;
                                                if (itemType != ItineraryItem.ItemType.EA || itemType == ItineraryItem.ItemType.FLEX_EA || itemType == ItineraryItem.ItemType.NON_STANDARD) {
                                                    List guests2 = lineEntitlementItem2.getGuests();
                                                    Intrinsics.checkNotNullExpressionValue(guests2, "getGuests(...)");
                                                    list2 = guests2;
                                                    if (!(list2 instanceof Collection) && list2.isEmpty()) {
                                                        z4 = false;
                                                        break;
                                                    }
                                                    it = list2.iterator();
                                                    do {
                                                        if (!it.hasNext()) {
                                                            z4 = false;
                                                            break;
                                                        }
                                                    } while (!((Guest) it.next()).isRedeemable());
                                                    boolValueOf = Boolean.valueOf(z4);
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                Unit unit6 = Unit.INSTANCE;
                                                facilityId = str18;
                                            }
                                            itemType = itemType4;
                                            str18 = facilityId;
                                            if (itemType != ItineraryItem.ItemType.EA) {
                                                List guests3 = lineEntitlementItem2.getGuests();
                                                Intrinsics.checkNotNullExpressionValue(guests3, "getGuests(...)");
                                                list2 = guests3;
                                                if (!(list2 instanceof Collection)) {
                                                    it = list2.iterator();
                                                    do {
                                                        if (!it.hasNext()) {
                                                            z4 = false;
                                                            break;
                                                        }
                                                    } while (!((Guest) it.next()).isRedeemable());
                                                } else {
                                                    it = list2.iterator();
                                                    do {
                                                        if (!it.hasNext()) {
                                                            z4 = false;
                                                            break;
                                                        }
                                                    } while (!((Guest) it.next()).isRedeemable());
                                                }
                                                boolValueOf = Boolean.valueOf(z4);
                                            } else {
                                                List guests4 = lineEntitlementItem2.getGuests();
                                                Intrinsics.checkNotNullExpressionValue(guests4, "getGuests(...)");
                                                list2 = guests4;
                                                if (!(list2 instanceof Collection)) {
                                                    it = list2.iterator();
                                                    do {
                                                        if (!it.hasNext()) {
                                                            z4 = false;
                                                            break;
                                                        }
                                                    } while (!((Guest) it.next()).isRedeemable());
                                                } else {
                                                    it = list2.iterator();
                                                    do {
                                                        if (!it.hasNext()) {
                                                            z4 = false;
                                                            break;
                                                        }
                                                    } while (!((Guest) it.next()).isRedeemable());
                                                }
                                                boolValueOf = Boolean.valueOf(z4);
                                            }
                                            Unit unit7 = Unit.INSTANCE;
                                            facilityId = str18;
                                        }
                                        itemType = itemType3;
                                        str18 = facilityId;
                                        itemSubType2 = itemSubType;
                                        if (itemType != ItineraryItem.ItemType.EA) {
                                            List guests5 = lineEntitlementItem2.getGuests();
                                            Intrinsics.checkNotNullExpressionValue(guests5, "getGuests(...)");
                                            list2 = guests5;
                                            if (!(list2 instanceof Collection)) {
                                                it = list2.iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        z4 = false;
                                                        break;
                                                    }
                                                } while (!((Guest) it.next()).isRedeemable());
                                            } else {
                                                it = list2.iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        z4 = false;
                                                        break;
                                                    }
                                                } while (!((Guest) it.next()).isRedeemable());
                                            }
                                            boolValueOf = Boolean.valueOf(z4);
                                        } else {
                                            List guests6 = lineEntitlementItem2.getGuests();
                                            Intrinsics.checkNotNullExpressionValue(guests6, "getGuests(...)");
                                            list2 = guests6;
                                            if (!(list2 instanceof Collection)) {
                                                it = list2.iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        z4 = false;
                                                        break;
                                                    }
                                                } while (!((Guest) it.next()).isRedeemable());
                                            } else {
                                                it = list2.iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        z4 = false;
                                                        break;
                                                    }
                                                } while (!((Guest) it.next()).isRedeemable());
                                            }
                                            boolValueOf = Boolean.valueOf(z4);
                                        }
                                        Unit unit8 = Unit.INSTANCE;
                                        facilityId = str18;
                                    } else {
                                        itemSubType2 = itemSubType;
                                        boolValueOf = null;
                                    }
                                    bool = boolValueOf;
                                    itemSubType = itemSubType2;
                                    dateTimeRange = dateTimeRange;
                                    str6 = facilityId;
                                    fastPassItem = fastPassItem;
                                    itemType2 = itemType;
                                    dateTimeRange2 = dateTimeRange2;
                                    dateTimeRange4 = dateTimeRange20;
                                    strArr = null;
                                    i = 10;
                                    str5 = null;
                                    resort = null;
                                    itineraryQueuePosition = null;
                                    note = null;
                                    arrayList = arrayList;
                                } else if (fastPassItem instanceof PersonalScheduleItem) {
                                    ItineraryItem.ItemType itemType12 = ItineraryItem.ItemType.PERSONAL_SCHEDULE;
                                    DateTimeRange dateTimeRange25 = new DateTimeRange(str12, str13, str2, str);
                                    PersonalScheduleItem personalScheduleItem = (PersonalScheduleItem) fastPassItem;
                                    String facilityName2 = personalScheduleItem.getFacilityName();
                                    if (facilityName2 == null) {
                                        facilityName2 = str16;
                                    }
                                    dateTimeRange4 = dateTimeRange25;
                                    note = new Note(facilityName2, personalScheduleItem.getEntitlementName(), personalScheduleItem.getDescription());
                                    itemType2 = itemType12;
                                    strArr = null;
                                    i = 10;
                                    str5 = null;
                                    resort = null;
                                    itineraryQueuePosition = null;
                                    bool = null;
                                    str6 = facilityId;
                                } else {
                                    if (fastPassItem instanceof DlrResortItem) {
                                        DlrResortItem dlrResortItem = (DlrResortItem) fastPassItem;
                                        DashboardContract dashboardContractBuild = new DashboardContract.Builder(dlrResortItem, myPlansDashboardRepository, xVar, context).build();
                                        ItineraryItem.ItemType itemType13 = ItineraryItem.ItemType.RESORT;
                                        DateTimeRange dateTimeRange26 = new DateTimeRange(str12, str13, str2, str);
                                        List accommodations = dlrResortItem.getAccommodations();
                                        DlrAccommodation dlrAccommodation = accommodations != null ? (DlrAccommodation) CollectionsKt.firstOrNull(accommodations) : null;
                                        if (dlrAccommodation != null) {
                                            try {
                                                status3 = dlrAccommodation.getStatus();
                                            } catch (Exception unused) {
                                                strValueOf = null;
                                            }
                                        } else {
                                            status3 = null;
                                        }
                                        strValueOf = String.valueOf(status3);
                                        if (destinationCode != DestinationCode.DLR) {
                                            bool3 = null;
                                        } else if ((dlrAccommodation != null ? dlrAccommodation.getStatus() : null) == AccommodationStatus.OLCO_ELIGIBLE) {
                                            bool3 = Boolean.TRUE;
                                        } else {
                                            bool3 = null;
                                        }
                                        String reservationNumber3 = dlrResortItem.getReservationNumber();
                                        String confirmationNumber = dlrResortItem.getConfirmationNumber();
                                        DlrOlciEligibility olciEligibility = dlrResortItem.getOlciEligibility();
                                        if (olciEligibility == null || (status4 = olciEligibility.getStatus()) == null || (status5 = status4.getStatus()) == null) {
                                            str9 = null;
                                        } else {
                                            String upperCase = status5.toUpperCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                            str9 = upperCase;
                                        }
                                        Resort resort2 = new Resort(strValueOf, confirmationNumber, reservationNumber3, (String) null, str9, bool3, (Boolean) null, (String) null, (ResortCardViewModel) null, dashboardContractBuild, dlrAccommodation != null ? dlrAccommodation.getCode() : null, 456, (DefaultConstructorMarker) null);
                                        facilityId2 = dlrAccommodation != null ? dlrAccommodation.getFacilityId() : null;
                                        if (dlrAccommodation == null || (reservationNumber2 = dlrAccommodation.getId()) == null) {
                                            reservationNumber2 = dlrResortItem.getReservationNumber();
                                        }
                                        dateTimeRange4 = dateTimeRange26;
                                        dateTimeRange = dateTimeRange4;
                                        dateTimeRange2 = dateTimeRange;
                                        itemType2 = itemType13;
                                        str17 = reservationNumber2;
                                        resort = resort2;
                                        strArr = null;
                                    } else if (fastPassItem instanceof ResortItem) {
                                        ResortItem resortItem = (ResortItem) fastPassItem;
                                        ResortCardViewModel resortCardViewModel = resortCardManager.getResortCardViewModel(resortItem);
                                        ItineraryItem.ItemType itemType14 = ItineraryItem.ItemType.RESORT;
                                        DateTimeRange dateTimeRange27 = new DateTimeRange(str12, str13, str2, str);
                                        List accommodations2 = resortItem.getAccommodations();
                                        Accommodation accommodation = accommodations2 != null ? (Accommodation) CollectionsKt.firstOrNull(accommodations2) : null;
                                        if (accommodation == null || (list = accommodation.guests) == null) {
                                            strArr = null;
                                        } else {
                                            List list3 = list;
                                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                                            Iterator it4 = list3.iterator();
                                            while (it4.hasNext()) {
                                                arrayList5.add(((Guest) it4.next()).getXid());
                                            }
                                            strArr = (String[]) arrayList5.toArray(new String[0]);
                                        }
                                        if (accommodation != null) {
                                            try {
                                                status = accommodation.getStatus();
                                            } catch (Exception unused2) {
                                                str7 = null;
                                            }
                                        } else {
                                            status = null;
                                        }
                                        str7 = status;
                                        if (destinationCode != DestinationCode.DLR) {
                                            bool2 = null;
                                        } else if (Intrinsics.areEqual(accommodation != null ? accommodation.getStatus() : null, RecommenderItineraryUtils.OLCI_ELIGIBLE)) {
                                            bool2 = Boolean.TRUE;
                                        } else {
                                            bool2 = null;
                                        }
                                        String reservationNumber4 = resortItem.getReservationNumber();
                                        String confirmationNumber2 = resortItem.getConfirmationNumber();
                                        String travelPlanId = resortItem.getTravelPlanId();
                                        OlciEligibility olciEligibility2 = resortItem.getOlciEligibility();
                                        if (olciEligibility2 == null || (status2 = olciEligibility2.getStatus()) == null) {
                                            str8 = null;
                                        } else {
                                            String upperCase2 = status2.toUpperCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                                            str8 = upperCase2;
                                        }
                                        Resort resort3 = new Resort(str7, confirmationNumber2, reservationNumber4, travelPlanId, str8, bool2, (Boolean) null, (String) null, resortCardViewModel, (DashboardContract) null, (String) null, 1728, (DefaultConstructorMarker) null);
                                        facilityId2 = accommodation != null ? accommodation.getFacilityId() : null;
                                        if (accommodation == null || (reservationNumber = accommodation.getId()) == null) {
                                            reservationNumber = resortItem.getReservationNumber();
                                        }
                                        dateTimeRange4 = dateTimeRange27;
                                        dateTimeRange = dateTimeRange4;
                                        dateTimeRange2 = dateTimeRange;
                                        itemType2 = itemType14;
                                        str17 = reservationNumber;
                                        resort = resort3;
                                    } else if (fastPassItem instanceof FDSItem) {
                                        ItineraryItem.ItemType itemType15 = ItineraryItem.ItemType.NON_STANDARD;
                                        ItineraryItem.ItemSubType itemSubType4 = ItineraryItem.ItemSubType.FDS;
                                        DateTimeRange dateTimeRange28 = new DateTimeRange(str12, str13, str2, str);
                                        arrayList = arrayList;
                                        dateTimeRange4 = dateTimeRange28;
                                        itemSubType = itemSubType4;
                                        dateTimeRange = dateTimeRange;
                                        str6 = facilityId;
                                        fastPassItem = fastPassItem;
                                        itemType2 = itemType15;
                                        str17 = str17;
                                        dateTimeRange2 = dateTimeRange2;
                                        strArr = null;
                                        i = 10;
                                        str5 = null;
                                        resort = null;
                                        itineraryQueuePosition = null;
                                        note = null;
                                        bool = null;
                                    } else if (fastPassItem instanceof VirtualQueueItem) {
                                        VirtualQueueItem virtualQueueItem = (VirtualQueueItem) fastPassItem;
                                        ItineraryItem.ItemType itemType16 = ItineraryItem.ItemType.VQ;
                                        String facilityId3 = virtualQueueItem.getFacilityId();
                                        Queue queue = new Queue((String) null, virtualQueueItem.getFacilityName(), (Integer) null, (Integer) null, (Boolean) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (QueueDayPhase) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, 131069, (DefaultConstructorMarker) null);
                                        String expectedSummoningTime = virtualQueueItem.getExpectedSummoningTime();
                                        if (expectedSummoningTime != null) {
                                            String str19 = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, Locale.getDefault()).format(new SimpleDateFormat(RecommenderConstants.ITINERARY_VIRTUAL_QUEUE_CACHE_SUMMONED_FORMAT, Locale.getDefault()).parse(expectedSummoningTime));
                                            Unit unit9 = Unit.INSTANCE;
                                            str4 = str19;
                                        } else {
                                            str4 = null;
                                        }
                                        boolean z5 = virtualQueueItem.getStatus() == VirtualQueueStatus.SUMMONED;
                                        boolean z6 = virtualQueueItem.getStatus() == VirtualQueueStatus.EXPIRED;
                                        z4 = virtualQueueItem.getStatus() == VirtualQueueStatus.RELEASED;
                                        int id2 = virtualQueueItem.getBoardingGroup().getId();
                                        QueueBoardingGroupType queueBoardingGroupType = virtualQueueItem.getBoardingGroup().getType() == BoardingGroupType.PRIMARY ? QueueBoardingGroupType.PRIMARY : QueueBoardingGroupType.BACKUP;
                                        String name = virtualQueueItem.getBoardingGroup().getName();
                                        int lineWaitTime = virtualQueueItem.getLineWaitTime();
                                        fastPassItem = fastPassItem;
                                        arrayList = arrayList;
                                        ItineraryQueuePosition itineraryQueuePosition2 = new ItineraryQueuePosition(queue, (String) null, Boolean.valueOf(z4), str4, Integer.valueOf(lineWaitTime), (String) null, 0, name, Integer.valueOf(id2), Boolean.valueOf(z5), (String) null, queueBoardingGroupType, (Integer) null, Boolean.valueOf(z6), (String) null, (ItineraryQueuePosition.VQPositionDisplayFields) null, 54306, (DefaultConstructorMarker) null);
                                        Unit unit10 = Unit.INSTANCE;
                                        itemType2 = itemType16;
                                        dateTimeRange = dateTimeRange;
                                        itineraryQueuePosition = itineraryQueuePosition2;
                                        dateTimeRange2 = dateTimeRange2;
                                        dateTimeRange4 = dateTimeRange3;
                                        itemSubType = itemSubType;
                                        strArr = null;
                                        i = 10;
                                        str5 = null;
                                        resort = null;
                                        note = null;
                                        bool = null;
                                        str6 = facilityId3;
                                    } else {
                                        dateTimeRange = dateTimeRange;
                                    }
                                    i = 10;
                                    str5 = null;
                                    itineraryQueuePosition = null;
                                    note = null;
                                    bool = null;
                                    str6 = facilityId2;
                                    fastPassItem = fastPassItem;
                                }
                                str17 = str17;
                            }
                            itemType2 = itemType;
                            dateTimeRange2 = dateTimeRange2;
                            dateTimeRange4 = dateTimeRange3;
                            itemSubType = itemSubType;
                            strArr = null;
                            i = 10;
                            str5 = null;
                            resort = null;
                            itineraryQueuePosition = null;
                            note = null;
                            bool = null;
                            str6 = facilityId;
                            str17 = str17;
                        }
                        if (strArr == null) {
                            guests = fastPassItem.getGuests();
                            if (guests != null) {
                                List list4 = guests;
                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, i));
                                it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((Guest) it2.next()).getXid());
                                }
                                i2 = 0;
                                strArr2 = (String[]) arrayList2.toArray(new String[0]);
                            } else {
                                i2 = 0;
                                strArr2 = null;
                            }
                        } else {
                            i2 = 0;
                            strArr2 = strArr;
                        }
                        String id3 = fastPassItem.getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        arrayList.add(new ItineraryItem(id3, true, str17, str6, str5, (Boolean) null, itemType2, itemSubType, Boolean.valueOf(z), Boolean.valueOf(z2), dateTimeRange4, dateTimeRange, dateTimeRange2, strArr2, resort, (V3ItineraryItemConflict) null, itineraryQueuePosition, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, note, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, parkPassTicketCount, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, bool, (Boolean) null, str3, parkPassSlot, (List) null, 2130608160, 1215, (DefaultConstructorMarker) null));
                    }
                    dateTimeRange4 = dateTimeRange5;
                    str5 = facilityName;
                    itemType2 = itemType5;
                    strArr = null;
                    i = 10;
                    resort = null;
                    itineraryQueuePosition = null;
                    note = null;
                    bool = null;
                    str6 = facilityId;
                    if (strArr == null) {
                        guests = fastPassItem.getGuests();
                        if (guests != null) {
                            List list5 = guests;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, i));
                            it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((Guest) it2.next()).getXid());
                            }
                            i2 = 0;
                            strArr2 = (String[]) arrayList2.toArray(new String[0]);
                        } else {
                            i2 = 0;
                            strArr2 = null;
                        }
                    } else {
                        i2 = 0;
                        strArr2 = strArr;
                    }
                    String id4 = fastPassItem.getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    arrayList.add(new ItineraryItem(id4, true, str17, str6, str5, (Boolean) null, itemType2, itemSubType, Boolean.valueOf(z), Boolean.valueOf(z2), dateTimeRange4, dateTimeRange, dateTimeRange2, strArr2, resort, (V3ItineraryItemConflict) null, itineraryQueuePosition, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, note, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, parkPassTicketCount, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, bool, (Boolean) null, str3, parkPassSlot, (List) null, 2130608160, 1215, (DefaultConstructorMarker) null));
                }
                xVar = time;
                iDateTimeUtils = dateTimeUtils;
                arrayList3 = arrayList;
                i3 = i2;
            }
            ArrayList arrayList6 = arrayList3;
            Object obj3 = RecommenderConstants.CALIFORNIA_ADVENTURE_PARK_ID;
            Object obj4 = RecommenderConstants.DISNEYLAND_PARK_ID;
            int i4 = i3;
            if (destinationCode == DestinationCode.DLR && hasFuturePlans) {
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                for (Object obj5 : arrayList6) {
                    if (((ItineraryItem) obj5).getItemType() == ItineraryItem.ItemType.PP) {
                        arrayList7.add(obj5);
                    } else {
                        arrayList8.add(obj5);
                    }
                }
                Pair pair = new Pair(arrayList7, arrayList8);
                List<ItineraryItem> list6 = (List) pair.component1();
                List list7 = (List) pair.component2();
                if (!list6.isEmpty()) {
                    int iIntValue = i4;
                    int iIntValue2 = iIntValue;
                    for (ItineraryItem itineraryItem : list6) {
                        Object obj6 = obj4;
                        if (Intrinsics.areEqual(itineraryItem.getExperienceId(), obj6)) {
                            ParkPassTicketCount parkPassTicketCount7 = itineraryItem.getParkPassTicketCount();
                            iIntValue = (parkPassTicketCount7 == null || (dlCount = parkPassTicketCount7.getDlCount()) == null) ? i4 : dlCount.intValue();
                            obj = obj3;
                        } else {
                            obj = obj3;
                            if (Intrinsics.areEqual(itineraryItem.getExperienceId(), obj)) {
                                ParkPassTicketCount parkPassTicketCount8 = itineraryItem.getParkPassTicketCount();
                                iIntValue2 = (parkPassTicketCount8 == null || (dcaCount = parkPassTicketCount8.getDcaCount()) == null) ? i4 : dcaCount.intValue();
                            }
                        }
                        obj4 = obj6;
                        obj3 = obj;
                    }
                    ItineraryItem itineraryItemCopy$default = ItineraryItem.copy$default((ItineraryItem) CollectionsKt.first(list6), (String) null, false, (String) null, (String) null, (String) null, (Boolean) null, (ItineraryItem.ItemType) null, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, new ParkPassTicketCount(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, Integer.MAX_VALUE, 2047, (Object) null);
                    arrayList6.clear();
                    arrayList6.add(itineraryItemCopy$default);
                    arrayList6.addAll(list7);
                }
            } else if (destinationCode == DestinationCode.WDW) {
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                for (Object obj7 : arrayList6) {
                    if (((ItineraryItem) obj7).getItemType() == ItineraryItem.ItemType.PP) {
                        arrayList9.add(obj7);
                    } else {
                        arrayList10.add(obj7);
                    }
                }
                Pair pair2 = new Pair(arrayList9, arrayList10);
                List<ItineraryItem> list8 = (List) pair2.component1();
                List list9 = (List) pair2.component2();
                ArrayList arrayList11 = new ArrayList();
                if (!list8.isEmpty()) {
                    for (ItineraryItem itineraryItem2 : list8) {
                        if (!arrayList11.contains(itineraryItem2.getExperienceId())) {
                            arrayList11.add(itineraryItem2.getExperienceId());
                        }
                    }
                    ItineraryItem itineraryItemCopy$default2 = ItineraryItem.copy$default((ItineraryItem) CollectionsKt.first(list8), (String) null, false, (String) null, (String) null, (String) null, (Boolean) null, (ItineraryItem.ItemType) null, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, (DateTimeRange) null, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, arrayList11, -1, 1023, (Object) null);
                    arrayList6.clear();
                    arrayList6.add(itineraryItemCopy$default2);
                    arrayList6.addAll(list9);
                }
            }
            return arrayList6;
        }

        @NotNull
        public final List<ILinkedGuest> transformItineraryEntitiesToLinkedGuests(@NotNull List<ItineraryItem> itineraryEntities, @NotNull RecommenderThemer recommenderThemer, @Nullable String ownerSwid) {
            Intrinsics.checkNotNullParameter(itineraryEntities, "itineraryEntities");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = itineraryEntities.iterator();
            while (it.hasNext()) {
                List guests = ((ItineraryItem) it.next()).getGuests();
                Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
                CollectionsKt.addAll(arrayList, guests);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                Guest guest = (Guest) obj;
                String xid = guest.getXid();
                if (xid == null) {
                    xid = guest.getSwid();
                }
                if (xid != null) {
                    arrayList2.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList<Guest> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                Guest guest2 = (Guest) obj2;
                String xid2 = guest2.getXid();
                if (xid2 == null) {
                    xid2 = guest2.getSwid();
                }
                if (hashSet.add(xid2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (Guest guest3 : arrayList3) {
                String xid3 = guest3.getXid();
                if (xid3 == null) {
                    xid3 = guest3.getSwid();
                }
                String str = xid3;
                String firstName = guest3.getFirstName();
                if (firstName == null) {
                    firstName = "";
                }
                String lastName = guest3.getLastName();
                String str2 = lastName != null ? lastName : "";
                String str3 = firstName + RecommenderConstants.SPACE + str2;
                int age = guest3.getAge();
                String string = age == 0 ? recommenderThemer.getString(MerlinStringType.CommonAgeInfantString) : (1 > age || age >= 18) ? recommenderThemer.getString(MerlinStringType.CommonAgeAdultString) : String.valueOf(guest3.getAge());
                Intrinsics.checkNotNull(str);
                arrayList4.add(new LinkedGuest(str, new GuestName(firstName, str2, str3), (Boolean) null, Boolean.valueOf(Intrinsics.areEqual(guest3.getSwid(), ownerSwid)), false, string, (String) null, (String) null, (ILinkedGuest.Type) null, (String) null, 980, (DefaultConstructorMarker) null));
            }
            return CollectionsKt.toMutableList(arrayList4);
        }

        @Nullable
        public final OppOrderWrapper transformItineraryItemToOppOrderWrapper(@NotNull ItineraryItem itineraryItem, @NotNull x time) {
            Integer lateGracePeriod;
            Integer earlyGracePeriod;
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            Intrinsics.checkNotNullParameter(time, "time");
            new SimpleDateFormat(RecommenderConstants.ITINERARY_DATE_TIME_FORMAT, Locale.getDefault()).setTimeZone(time.F());
            DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
            if (arrivalTimeRange == null) {
                return null;
            }
            String str = arrivalTimeRange.getStartDate() + "|" + arrivalTimeRange.getStartTime();
            String str2 = arrivalTimeRange.getEndDate() + "|" + arrivalTimeRange.getEndTime();
            OppOrderArrivalWindow.Builder builder = new OppOrderArrivalWindow.Builder();
            MobileOrder mobileOrder = itineraryItem.getMobileOrder();
            int iIntValue = 0;
            OppOrderArrivalWindow.Builder earlyGracePeriod2 = builder.setEarlyGracePeriod((mobileOrder == null || (earlyGracePeriod = mobileOrder.getEarlyGracePeriod()) == null) ? 0 : earlyGracePeriod.intValue());
            MobileOrder mobileOrder2 = itineraryItem.getMobileOrder();
            if (mobileOrder2 != null && (lateGracePeriod = mobileOrder2.getLateGracePeriod()) != null) {
                iIntValue = lateGracePeriod.intValue();
            }
            OppOrderArrivalWindow oppOrderArrivalWindowBuild = earlyGracePeriod2.setLateGracePeriod(iIntValue).setStartDateTime(str).setEndDateTime(str2).build();
            OppOrderWrapper.Builder id = new OppOrderWrapper.Builder().setId(itineraryItem.getId());
            String sourceId = itineraryItem.getSourceId();
            if (sourceId == null) {
                sourceId = "";
            }
            OppOrderWrapper.Builder orderNumber = id.setOrderNumber(sourceId);
            MobileOrder mobileOrder3 = itineraryItem.getMobileOrder();
            String ctaText = mobileOrder3 != null ? mobileOrder3.getCtaText() : null;
            if (ctaText == null) {
                ctaText = "";
            }
            OppOrderWrapper.Builder callToActionText = orderNumber.setCallToActionText(ctaText);
            MobileOrder mobileOrder4 = itineraryItem.getMobileOrder();
            OppOrderWrapper.Builder arrivalWindow = callToActionText.setPrimaryStatus(mobileOrder4 != null ? mobileOrder4.getOrderState() : null).setArrivalWindow(oppOrderArrivalWindowBuild);
            String experienceId = itineraryItem.getExperienceId();
            return arrivalWindow.setStandName(experienceId != null ? experienceId : "").build();
        }

        @NotNull
        public final Reservation transformItineraryItemToReservation(@NotNull ItineraryItem itineraryItem) {
            Integer forecastWaitTime;
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            String[] guestIds = itineraryItem.getGuestIds();
            int iIntValue = 0;
            int length = guestIds != null ? guestIds.length : 0;
            DineWalkUp dineWalkUp = itineraryItem.getDineWalkUp();
            if (dineWalkUp != null && (forecastWaitTime = dineWalkUp.getForecastWaitTime()) != null) {
                iIntValue = forecastWaitTime.intValue();
            }
            int i = iIntValue;
            String experienceId = itineraryItem.getExperienceId();
            String str = experienceId == null ? "" : experienceId;
            String id = itineraryItem.getId();
            String str2 = id == null ? "" : id;
            String sourceId = itineraryItem.getSourceId();
            String str3 = sourceId == null ? "" : sourceId;
            DineTimeStatus dineTimeStatus = DineTimeStatus.Waiting;
            String experienceId2 = itineraryItem.getExperienceId();
            String str4 = experienceId2 == null ? "" : experienceId2;
            DineWalkUp dineWalkUp2 = itineraryItem.getDineWalkUp();
            String reservationCreationDateTime = dineWalkUp2 != null ? dineWalkUp2.getReservationCreationDateTime() : null;
            String str5 = reservationCreationDateTime != null ? reservationCreationDateTime : "";
            DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
            String startDate = arrivalTimeRange != null ? arrivalTimeRange.getStartDate() : null;
            DateTimeRange arrivalTimeRange2 = itineraryItem.getArrivalTimeRange();
            return new Reservation(str2, str3, dineTimeStatus, str4, str5, startDate + "|" + (arrivalTimeRange2 != null ? arrivalTimeRange2.getStartTime() : null), length, String.valueOf(i), new LocationWaitTime(length, str, "", "", i, i, i, i, LocationWaitTime.Status.Operating), (Map) null);
        }

        @Nullable
        public final ItineraryItem transformOppOrderWrapperToItineraryItem(@NotNull OppOrderWrapper oppOrderWrapper) {
            String startDateTime;
            Intrinsics.checkNotNullParameter(oppOrderWrapper, "oppOrderWrapper");
            OppOrderArrivalWindow arrivalWindow = oppOrderWrapper.getArrivalWindow();
            List listSplit$default = (arrivalWindow == null || (startDateTime = arrivalWindow.getStartDateTime()) == null) ? null : StringsKt.split$default(startDateTime, new String[]{"|"}, false, 0, 6, (Object) null);
            if (listSplit$default == null) {
                listSplit$default = CollectionsKt.emptyList();
            }
            if (listSplit$default.size() != 2) {
                return null;
            }
            String id = oppOrderWrapper.getId();
            ItineraryItem.ItemType itemType = ItineraryItem.ItemType.MO;
            String orderNumber = oppOrderWrapper.getOrderNumber();
            String standName = oppOrderWrapper.getStandName();
            String primaryStatus = oppOrderWrapper.getPrimaryStatus();
            String callToActionText = oppOrderWrapper.getCallToActionText();
            int earlyGracePeriod = oppOrderWrapper.getArrivalWindow().getEarlyGracePeriod();
            int lateGracePeriod = oppOrderWrapper.getArrivalWindow().getLateGracePeriod();
            String startDateTime2 = oppOrderWrapper.getArrivalWindow().getStartDateTime();
            Intrinsics.checkNotNull(startDateTime2);
            int iIndexOf$default = StringsKt.indexOf$default(startDateTime2, "|", 0, false, 6, (Object) null);
            String strSubstring = startDateTime2.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = startDateTime2.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String endDateTime = oppOrderWrapper.getArrivalWindow().getEndDateTime();
            Intrinsics.checkNotNull(endDateTime);
            int iIndexOf$default2 = StringsKt.indexOf$default(endDateTime, "|", 0, false, 6, (Object) null);
            String strSubstring3 = endDateTime.substring(0, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String strSubstring4 = endDateTime.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            DateTimeRange dateTimeRange = new DateTimeRange(strSubstring, strSubstring3, strSubstring2, strSubstring4);
            MobileOrder mobileOrder = new MobileOrder(Integer.valueOf(earlyGracePeriod), Integer.valueOf(lateGracePeriod), (String) null, primaryStatus, callToActionText, 4, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNull(id);
            return new ItineraryItem(id, true, orderNumber, standName, (String) null, (Boolean) null, itemType, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, dateTimeRange, (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, (DineWalkUp) null, mobileOrder, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -67109968, 2047, (DefaultConstructorMarker) null);
        }

        @Nullable
        public final ItineraryItem transformReservationToItineraryItem(@NotNull Reservation reservation, @NotNull x time) {
            Intrinsics.checkNotNullParameter(reservation, "reservation");
            Intrinsics.checkNotNullParameter(time, "time");
            if (reservation.getReservationCreationDateTime().length() > 0) {
                String reservationId = reservation.getReservationId();
                ItineraryItem.ItemType itemType = ItineraryItem.ItemType.WUDP;
                String confirmationNumber = reservation.getConfirmationNumber();
                String restaurantId = reservation.getRestaurantId();
                int roundedWaitTime = reservation.getWaitTime().getRoundedWaitTime();
                String reservationCreationDateTime = reservation.getReservationCreationDateTime();
                try {
                    String strG = x.g(reservationCreationDateTime, time.m(), time.y());
                    String strG2 = x.g(reservationCreationDateTime, time.m(), time.l());
                    return new ItineraryItem(reservationId, true, confirmationNumber, restaurantId, (String) null, (Boolean) null, itemType, (ItineraryItem.ItemSubType) null, (Boolean) null, (Boolean) null, new DateTimeRange(strG, strG, strG2, strG2), (DateTimeRange) null, (DateTimeRange) null, (String[]) null, (Resort) null, (V3ItineraryItemConflict) null, (ItineraryQueuePosition) null, (Integer) null, (String) null, (EAExperience) null, (NextAvailEAExperience) null, (Queue) null, (Boolean) null, (Boolean) null, (Note) null, new DineWalkUp((String) null, Integer.valueOf(roundedWaitTime), reservationCreationDateTime, (String) null), (MobileOrder) null, (Boolean) null, (Boolean) null, (V3WhyThis) null, (String) null, (ParkPassTicketCount) null, (Map) null, (Boolean) null, (Boolean) null, (String) null, (Double) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (ItineraryItem.ParkPassSlot) null, (List) null, -33555536, 2047, (DefaultConstructorMarker) null);
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public final boolean verifyDateTimeRangeAsAllDay(@Nullable DateTimeRange dateTimeRange, @NotNull x time, @NotNull com.disney.wdpro.analytics.o crashHelper) {
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
            DateTimeUtils dateTimeUtils = new DateTimeUtils(time);
            String startDate = dateTimeRange != null ? dateTimeRange.getStartDate() : null;
            String endDate = dateTimeRange != null ? dateTimeRange.getEndDate() : null;
            String startTime = dateTimeRange != null ? dateTimeRange.getStartTime() : null;
            String endTime = dateTimeRange != null ? dateTimeRange.getEndTime() : null;
            if (startDate != null && endDate != null) {
                if ((startTime == null && endTime == null) || (startTime != null && endTime == null)) {
                    return true;
                }
                if (startTime != null && !StringsKt.isBlank(startTime) && endTime != null && !StringsKt.isBlank(endTime)) {
                    return dateTimeUtils.differenceBetweenHoursFromDaysAndItsTimes(startDate, endDate, startTime, endTime, crashHelper) > 23;
                }
                crashHelper.recordHandledException(new RecommenderBlankDateException("Start Time or  End time is blank in RecommenderItineraryUtils. Start Time " + startTime + ". End Time: " + endTime));
            }
            return false;
        }

        private Companion() {
        }
    }
}
