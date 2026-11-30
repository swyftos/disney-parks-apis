package com.disney.wdpro.recommender.core.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.recommender.cms.database.dto.model.AnalyticBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FacilityExtensionKt;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.IEAExperience;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.RecommenderIndicatorType;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010)\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%H\u0010¢\u0006\u0004\b'\u0010(J)\u0010,\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%H\u0010¢\u0006\u0004\b*\u0010+J3\u00102\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020 2\b\b\u0002\u0010/\u001a\u00020 H\u0010¢\u0006\u0004\b0\u00101JG\u0010:\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u00104\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u000fH\u0010¢\u0006\u0004\b8\u00109J\u001b\u0010?\u001a\u0004\u0018\u00010%2\b\u0010<\u001a\u0004\u0018\u00010;H\u0010¢\u0006\u0004\b=\u0010>J\u0017\u0010D\u001a\u00020%2\u0006\u0010A\u001a\u00020@H\u0010¢\u0006\u0004\bB\u0010CJ\u0017\u0010H\u001a\u00020%2\u0006\u0010E\u001a\u00020\u0015H\u0010¢\u0006\u0004\bF\u0010GJ\u0019\u0010L\u001a\u00020\u000f2\b\u0010I\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\bJ\u0010KJ-\u0010T\u001a\u00020\u000f2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020N0M2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000fH\u0010¢\u0006\u0004\bR\u0010SJ-\u0010W\u001a\u00020\u000f2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020N0M2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020\u000fH\u0010¢\u0006\u0004\bV\u0010SJ7\u0010\\\u001a\u00020\u000f2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020X0M2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020\u000f2\b\u0010Y\u001a\u0004\u0018\u00010%H\u0010¢\u0006\u0004\bZ\u0010[J-\u0010_\u001a\u00020\u000f2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020X0M2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020\u000fH\u0010¢\u0006\u0004\b]\u0010^J%\u0010c\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020N0MH\u0010¢\u0006\u0004\ba\u0010bJ%\u0010g\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020X0MH\u0010¢\u0006\u0004\be\u0010fJ_\u0010q\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010\"\u001a\u00020 2\u0006\u0010k\u001a\u00020 2\b\u0010l\u001a\u0004\u0018\u00010i2\b\u0010m\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010n\u001a\u00020\u000fH\u0010¢\u0006\u0004\bo\u0010pJ}\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010I\u001a\u00020;2\u0006\u0010r\u001a\u00020%2\u0006\u0010s\u001a\u00020 2\b\u0010t\u001a\u0004\u0018\u00010\u000f2\b\u0010u\u001a\u0004\u0018\u00010i2\b\u0010v\u001a\u0004\u0018\u00010\u000f2\u0006\u0010w\u001a\u00020 2\u0010\b\u0002\u0010z\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010x2\u0006\u0010{\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0010¢\u0006\u0004\b|\u0010}J\u001c\u0010\u0082\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u007f\u001a\u00020;H\u0010¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J-\u0010\u0086\u0001\u001a\u000f\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f0\u0083\u00012\f\u0010z\u001a\b\u0012\u0004\u0012\u00020y0xH\u0010¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J+\u0010\u0088\u0001\u001a\u00020\u000f2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020y0x2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0019\u0010\u008b\u0001\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0010¢\u0006\u0005\b\u008a\u0001\u0010\u001dJ\u0019\u0010\u008d\u0001\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0010¢\u0006\u0005\b\u008c\u0001\u0010\u001dJ<\u0010\u0092\u0001\u001a\u00020\u000f2\u000f\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010x2\u000b\b\u0002\u0010\u008f\u0001\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0010¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001b\u0010\u0096\u0001\u001a\u00020 2\u0007\u0010\u0093\u0001\u001a\u00020\u001aH\u0010¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001a\u0010\u0099\u0001\u001a\u00020\u000f2\u0007\u0010\u0097\u0001\u001a\u00020\u000fH\u0010¢\u0006\u0005\b\u0098\u0001\u0010KJ\u001a\u0010\u009b\u0001\u001a\u00020\u000f2\u0007\u0010\u0097\u0001\u001a\u00020\u000fH\u0010¢\u0006\u0005\b\u009a\u0001\u0010KJ\u001b\u0010\u009d\u0001\u001a\u00020 2\u0007\u0010\u0093\u0001\u001a\u00020\u001aH\u0010¢\u0006\u0006\b\u009c\u0001\u0010\u0095\u0001J+\u0010¡\u0001\u001a\u00020\u000f2\u000f\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010M2\u0006\u0010&\u001a\u00020%H\u0010¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001a\u0010¤\u0001\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@H\u0010¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001e\u0010©\u0001\u001a\u00030¦\u00012\t\u0010¥\u0001\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0006\b§\u0001\u0010¨\u0001J'\u0010¯\u0001\u001a\u00030¬\u00012\u0007\u0010ª\u0001\u001a\u00020 2\t\u0010«\u0001\u001a\u0004\u0018\u00010 H\u0010¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J&\u0010³\u0001\u001a\u00030°\u00012\u0007\u0010ª\u0001\u001a\u00020 2\b\u0010s\u001a\u0004\u0018\u00010 H\u0010¢\u0006\u0006\b±\u0001\u0010²\u0001J<\u0010º\u0001\u001a\u00020\u000f2\b\u0010µ\u0001\u001a\u00030´\u00012\u0006\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#2\f\b\u0002\u0010·\u0001\u001a\u0005\u0018\u00010¶\u0001H\u0010¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001a\u0010½\u0001\u001a\u00020\u000f2\u0007\u0010»\u0001\u001a\u00020\u000fH\u0010¢\u0006\u0005\b¼\u0001\u0010KJ\u001a\u0010¿\u0001\u001a\u00020\u000f2\u0007\u0010»\u0001\u001a\u00020\u000fH\u0010¢\u0006\u0005\b¾\u0001\u0010KJ#\u0010Ã\u0001\u001a\u00020i2\u0006\u0010E\u001a\u00020\u00152\u0007\u0010À\u0001\u001a\u00020\u0015H\u0010¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J#\u0010Æ\u0001\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020\u00152\u0007\u0010À\u0001\u001a\u00020\u0015H\u0010¢\u0006\u0006\bÄ\u0001\u0010Å\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ç\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010È\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010É\u0001R\u0015\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\t\u0010Ê\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ë\u0001¨\u0006Ì\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lyn/l;", "facilityRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/service/business/DestinationCode;Lyn/l;)V", "", "", "analyticsContent", "event", "", "updateAnalyticsEvents", "(Ljava/util/Map;Ljava/lang/String;)V", "", "date", "formatDate$recommender_lib_release", "(Ljava/lang/Long;)Ljava/lang/String;", "formatDate", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "item", "makeSListString$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Ljava/lang/String;", "makeSListString", "categoryName", "", "isAvailable", "includeEvent140", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "", RecommenderThemerConstants.PARTY_SIZE, "getProductString$recommender_lib_release", "(Ljava/lang/String;ZZLcom/disney/wdpro/facility/model/Facility;I)Ljava/lang/String;", "getProductString", "getProductStringV2$recommender_lib_release", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;I)Ljava/lang/String;", "getProductStringV2", "productString", "onPageLoad", "onItemClick", "updateEventsSection$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;ZZ)Ljava/lang/String;", "updateEventsSection", "facilityId", "includeEvent209", "includeEvent227", "queueWaitTime", "queueName", "getJoinVQProductString$recommender_lib_release", "(Ljava/lang/String;IZZZILjava/lang/String;)Ljava/lang/String;", "getJoinVQProductString", "Ljava/util/Date;", "startDate", "determineSearchWindowFromStartDate$recommender_lib_release", "(Ljava/util/Date;)Ljava/lang/Integer;", "determineSearchWindowFromStartDate", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "determineSearchWindowDaysFromItineraryDate$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)I", "determineSearchWindowDaysFromItineraryDate", "startDateTimeInMillis", "determineSearchWindowDays$recommender_lib_release", "(J)I", "determineSearchWindowDays", "itineraryDate", "convertItineraryDateToAnalyticsDate$recommender_lib_release", "(Ljava/lang/String;)Ljava/lang/String;", "convertItineraryDateToAnalyticsDate", "", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "list", "section", RecommenderThemerConstants.PARTY_MAKEUP, "getSListFromEAExperiences$recommender_lib_release", "([Lcom/disney/wdpro/recommender/services/model/IEAExperience;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getSListFromEAExperiences", "partySizeMakeup", "getSListFromUEAExperiences$recommender_lib_release", "getSListFromUEAExperiences", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "orderIndexOverride", "getSListFromNextEAAvailableExperiences$recommender_lib_release", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "getSListFromNextEAAvailableExperiences", "getSListFromNextEAUAvailableExperiences$recommender_lib_release", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getSListFromNextEAUAvailableExperiences", "eaExperiences", "getProductListFromEaExperiences$recommender_lib_release", "(I[Lcom/disney/wdpro/recommender/services/model/IEAExperience;)Ljava/lang/String;", "getProductListFromEaExperiences", "nextAvailEAExperiences", "getProductListFromNextEAvailableExperiences$recommender_lib_release", "(I[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;)Ljava/lang/String;", "getProductListFromNextEAvailableExperiences", "productSku", "", "totalPrice", "includeEvent276", "pricePerPerson", "waitTimeOrReturnTime", RecommenderThemerConstants.TYPE, "getEAProductString$recommender_lib_release", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Float;ZZLjava/lang/Float;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getEAProductString", "itemIndex", "hasGeniePlus", "geniePlusBannerState", QueryParametersConstants.QP_GENIE_PLUS_PRICE, "geniePlusSalesStartTime", "hasOnboarded", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "parkName", "generateGeniePlusAdapterAnalytics$recommender_lib_release", "(Ljava/util/Date;IZLjava/lang/String;Ljava/lang/Float;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;)Ljava/util/Map;", "generateGeniePlusAdapterAnalytics", "timeDate", "searchTimeFormat$recommender_lib_release", "(Ljava/util/Date;)Ljava/lang/String;", "searchTimeFormat", "Lkotlin/Pair;", "formatPartyInfo$recommender_lib_release", "(Ljava/util/List;)Lkotlin/Pair;", "formatPartyInfo", "primaryGuestId", "formatSListPartyInfo", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "getEventsString$recommender_lib_release", "getEventsString", "generateItinerarySListString$recommender_lib_release", "generateItinerarySListString", "items", "onItemClickOverride", "getUIRecommenderProductList$recommender_lib_release", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;)Ljava/lang/String;", "getUIRecommenderProductList", "uiRecommenderItem", "isGeniePlusFooterEvent$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Z", "isGeniePlusFooterEvent", "slist1", "getOnlyGeniePlusSList1$recommender_lib_release", "getOnlyGeniePlusSList1", "getOnlyLLsList1$recommender_lib_release", "getOnlyLLsList1", "isLLFooterEvent$recommender_lib_release", "isLLFooterEvent", RecommenderConstants.EXPERIENCES_DOCUMENT, "getEligibleAttractionsProductString$recommender_lib_release", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;I)Ljava/lang/String;", "getEligibleAttractionsProductString", "determineDashboardGuestEntitlementAnalytics$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)Ljava/lang/String;", "determineDashboardGuestEntitlementAnalytics", "parkId", "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsParkPassType;", "determineGuestEntitlementParkPass$recommender_lib_release", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsParkPassType;", "determineGuestEntitlementParkPass", "missingParkPassAndAdmission", QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsParkHopperStatus;", "determineGuestEntitlementParkHopper$recommender_lib_release", "(ZLjava/lang/Boolean;)Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsParkHopperStatus;", "determineGuestEntitlementParkHopper", "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsGeniePlusStatus;", "determineGuestEntitlementGeniePlusStatus$recommender_lib_release", "(ZLjava/lang/Boolean;)Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$GuestEntitlementsGeniePlusStatus;", "determineGuestEntitlementGeniePlusStatus", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItem", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;", "itemTypeOverride", "generateItineraryProductString$recommender_lib_release", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;ILcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;)Ljava/lang/String;", "generateItineraryProductString", "currentProductString", "getOnlyLLProductString$recommender_lib_release", "getOnlyLLProductString", "getOnlyGeniePlusProductString$recommender_lib_release", "getOnlyGeniePlusProductString", "endDateTimeInMillis", "determineSliderTimeDiff$recommender_lib_release", "(JJ)F", "determineSliderTimeDiff", "determineAnalyticsTimeRangesDisplay$recommender_lib_release", "(JJ)Ljava/lang/String;", "determineAnalyticsTimeRangesDisplay", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lyn/l;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/recommender/core/analytics/AnalyticsUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1073:1\n295#2,2:1074\n295#2,2:1076\n1869#2,2:1079\n1869#2,2:1081\n1869#2,2:1083\n1869#2,2:1085\n774#2:1091\n865#2,2:1092\n774#2:1094\n865#2,2:1095\n774#2:1097\n865#2,2:1098\n774#2:1100\n865#2,2:1101\n774#2:1103\n865#2,2:1104\n774#2:1106\n865#2,2:1107\n295#2,2:1109\n295#2,2:1111\n1617#2,9:1113\n1869#2:1122\n1870#2:1124\n1626#2:1125\n774#2:1128\n865#2,2:1129\n1563#2:1131\n1634#2,3:1132\n774#2:1135\n865#2,2:1136\n1563#2:1138\n1634#2,3:1139\n295#2,2:1142\n1#3:1078\n1#3:1123\n13805#4,2:1087\n13805#4,2:1089\n13805#4,2:1126\n*S KotlinDebug\n*F\n+ 1 AnalyticsUtils.kt\ncom/disney/wdpro/recommender/core/analytics/AnalyticsUtils\n*L\n95#1:1074,2\n119#1:1076,2\n261#1:1079,2\n294#1:1081,2\n341#1:1083,2\n384#1:1085,2\n561#1:1091\n561#1:1092,2\n562#1:1094\n562#1:1095,2\n563#1:1097\n563#1:1098,2\n572#1:1100\n572#1:1101,2\n573#1:1103\n573#1:1104,2\n574#1:1106\n574#1:1107,2\n578#1:1109,2\n597#1:1111,2\n620#1:1113,9\n620#1:1122\n620#1:1124\n620#1:1125\n719#1:1128\n719#1:1129,2\n721#1:1131\n721#1:1132,3\n756#1:1135\n756#1:1136,2\n758#1:1138\n758#1:1139,3\n898#1:1142,2\n620#1:1123\n399#1:1087,2\n433#1:1089,2\n697#1:1126,2\n*E\n"})
public class AnalyticsUtils {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final l facilityRepository;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[GuestType.values().length];
            try {
                iArr[GuestType.DAY_GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GuestType.RESORT_GUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ItineraryItem.ItemType.values().length];
            try {
                iArr2[ItineraryItem.ItemType.RESORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ItineraryItem.ItemType.VQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ItineraryItem.ItemType.STANDBY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ItineraryItem.ItemType.TSR.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ItineraryItem.ItemType.TSR_R.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ItineraryItem.ItemType.WUDP.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ItineraryItem.ItemType.MO.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ItineraryItem.ItemType.MOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ItineraryItem.ItemType.QSR.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ItineraryItem.ItemType.DINE_PACKAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ItineraryItem.ItemType.PERSONAL_SCHEDULE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ItineraryItem.ItemType.EA.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ItineraryItem.ItemType.EA_R.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ItineraryItem.ItemType.FLEX_EA.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ItineraryItem.ItemType.PP.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ItineraryItem.ItemType.NDRE.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ItineraryItem.ItemType.EEC.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[ItineraryItem.ItemType.EEC_R.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[ItineraryItem.ItemType.NBI.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[ItineraryItem.ItemType.NON_STANDARD.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[ItineraryItem.ItemType.AUDIO_TOUR.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public AnalyticsUtils(@NotNull x xVar, @NotNull DateTimeUtils dateTimeUtils, @NotNull RecommenderThemer recommenderThemer, @NotNull DestinationCode destinationCode, @NotNull l lVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        this.time = xVar;
        this.dateTimeUtils = dateTimeUtils;
        this.recommenderThemer = recommenderThemer;
        this.destinationCode = destinationCode;
        this.facilityRepository = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map generateGeniePlusAdapterAnalytics$recommender_lib_release$default(AnalyticsUtils analyticsUtils, Date date, int i, boolean z, String str, Float f, String str2, boolean z2, List list, String str3, Facility facility, int i2, Object obj) {
        if (obj == null) {
            return analyticsUtils.generateGeniePlusAdapterAnalytics$recommender_lib_release(date, i, z, str, f, str2, z2, (i2 & 128) != 0 ? null : list, str3, facility);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateGeniePlusAdapterAnalytics");
    }

    public static /* synthetic */ String generateItineraryProductString$recommender_lib_release$default(AnalyticsUtils analyticsUtils, ItineraryItem itineraryItem, int i, Facility facility, ItineraryItem.ItemType itemType, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateItineraryProductString");
        }
        if ((i2 & 8) != 0) {
            itemType = null;
        }
        return analyticsUtils.generateItineraryProductString$recommender_lib_release(itineraryItem, i, facility, itemType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateItinerarySListString$lambda$0(SList1.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "it");
        return builder.build().toString();
    }

    public static /* synthetic */ String getEAProductString$recommender_lib_release$default(AnalyticsUtils analyticsUtils, String str, String str2, int i, Float f, boolean z, boolean z2, Float f2, String str3, String str4, int i2, Object obj) {
        if (obj == null) {
            return analyticsUtils.getEAProductString$recommender_lib_release(str, str2, i, f, z, z2, f2, str3, (i2 & 256) != 0 ? "EA" : str4);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEAProductString");
    }

    public static /* synthetic */ String getProductString$recommender_lib_release$default(AnalyticsUtils analyticsUtils, String str, boolean z, boolean z2, Facility facility, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProductString");
        }
        if ((i2 & 16) != 0) {
            i = 0;
        }
        return analyticsUtils.getProductString$recommender_lib_release(str, z, z2, facility, i);
    }

    public static /* synthetic */ String getProductStringV2$recommender_lib_release$default(AnalyticsUtils analyticsUtils, String str, Facility facility, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProductStringV2");
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return analyticsUtils.getProductStringV2$recommender_lib_release(str, facility, i);
    }

    public static /* synthetic */ String getUIRecommenderProductList$recommender_lib_release$default(AnalyticsUtils analyticsUtils, List list, Boolean bool, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUIRecommenderProductList");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        return analyticsUtils.getUIRecommenderProductList$recommender_lib_release(list, bool, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence makeSListString$lambda$0(SList1.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "it");
        return builder.build().toString();
    }

    public static /* synthetic */ String searchTimeFormat$recommender_lib_release$default(AnalyticsUtils analyticsUtils, Date date, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchTimeFormat");
        }
        if ((i & 1) != 0) {
            date = new Date();
        }
        return analyticsUtils.searchTimeFormat$recommender_lib_release(date);
    }

    private void updateAnalyticsEvents(Map<String, String> analyticsContent, String event) {
        if (event != null) {
            String str = analyticsContent != null ? analyticsContent.get("&&events") : null;
            if (str != null && !StringsKt.contains$default(str, event, false, 2, (Object) null)) {
                analyticsContent.put("&&events", StringUtils.appendWithSeparator$default(str, event, null, 2, null));
            } else if (analyticsContent != null) {
                analyticsContent.put("&&events", event);
            }
        }
    }

    public static /* synthetic */ String updateEventsSection$recommender_lib_release$default(AnalyticsUtils analyticsUtils, UIRecommenderItem uIRecommenderItem, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateEventsSection");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return analyticsUtils.updateEventsSection$recommender_lib_release(uIRecommenderItem, str, z, z2);
    }

    @NotNull
    public String convertItineraryDateToAnalyticsDate$recommender_lib_release(@Nullable String itineraryDate) {
        if (itineraryDate == null || StringsKt.isBlank(itineraryDate)) {
            return "";
        }
        List listSplit$default = StringsKt.split$default(itineraryDate, new String[]{RecommenderConstants.HYPHEN}, false, 0, 6, (Object) null);
        return listSplit$default.get(1) + RecommenderConstants.SLASH + listSplit$default.get(2) + RecommenderConstants.SLASH + listSplit$default.get(0);
    }

    @NotNull
    public String determineAnalyticsTimeRangesDisplay$recommender_lib_release(long startDateTimeInMillis, long endDateTimeInMillis) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mma", this.time.r());
        simpleDateFormat.setTimeZone(this.time.F());
        return simpleDateFormat.format(Long.valueOf(startDateTimeInMillis)) + RecommenderConstants.HYPHEN + simpleDateFormat.format(Long.valueOf(endDateTimeInMillis));
    }

    @NotNull
    public String determineDashboardGuestEntitlementAnalytics$recommender_lib_release(@NotNull OldOnboardingViewModel viewModel) {
        ArrayList arrayList;
        String value;
        List items;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        IItinerary iItinerary = (IItinerary) viewModel.itinerary$recommender_lib_release().getValue();
        if (iItinerary == null || (items = iItinerary.getItems()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : items) {
                if (((ItineraryItem) obj).getItemType() == ItineraryItem.ItemType.PP) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(determineGuestEntitlementParkPass$recommender_lib_release(((ItineraryItem) it.next()).getExperienceId()).getValue());
            }
        }
        String strJoinWithCommas = ListExtensionsKt.joinWithCommas(arrayList);
        String value2 = StringsKt.isBlank(strJoinWithCommas) ? RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.NONE.getValue() : "DPP:" + strJoinWithCommas;
        String str = "Park:" + value2;
        GuestType guestType = (GuestType) viewModel.guestType$recommender_lib_release().getValue();
        int i = guestType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[guestType.ordinal()];
        String value3 = i != 1 ? i != 2 ? RecommenderAnalyticsConstants.GuestEntitlementsGuestAdmissionType.NONE.getValue() : RecommenderAnalyticsConstants.GuestEntitlementsGuestAdmissionType.RESORT_GUEST.getValue() : RecommenderAnalyticsConstants.GuestEntitlementsGuestAdmissionType.DAY_GUEST.getValue();
        String str2 = "ADM:" + value3;
        boolean z = Intrinsics.areEqual(value2, RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.NONE.getValue()) && Intrinsics.areEqual(value3, RecommenderAnalyticsConstants.GuestEntitlementsGuestAdmissionType.NONE.getValue());
        String str3 = "PH:" + determineGuestEntitlementParkHopper$recommender_lib_release(z, (Boolean) viewModel.isParkHopEligible$recommender_lib_release().getValue()).getValue();
        RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus guestEntitlementsGeniePlusStatusDetermineGuestEntitlementGeniePlusStatus$recommender_lib_release = determineGuestEntitlementGeniePlusStatus$recommender_lib_release(z, (Boolean) viewModel.hasGeniePlus$recommender_lib_release().getValue());
        if (guestEntitlementsGeniePlusStatusDetermineGuestEntitlementGeniePlusStatus$recommender_lib_release == RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus.YES) {
            List listListOf = CollectionsKt.listOf(new RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType[]{RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType.EXPERIENCE_ACCESS, RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType.AUDIO_TOURS, RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType.AUGMENTED_REALITY, RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType.PHOTO_PASS});
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listListOf) {
                RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType guestEntitlementsGeniePlusType = (RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType) obj2;
                List list = (List) viewModel.geniePlusFeatures$recommender_lib_release().getValue();
                if (list != null ? list.contains(guestEntitlementsGeniePlusType.name()) : false) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusType) it2.next()).getValue());
            }
            value = guestEntitlementsGeniePlusStatusDetermineGuestEntitlementGeniePlusStatus$recommender_lib_release.getValue() + RecommenderConstants.COMMA + ListExtensionsKt.joinWithCommas(arrayList4);
        } else {
            value = guestEntitlementsGeniePlusStatusDetermineGuestEntitlementGeniePlusStatus$recommender_lib_release.getValue();
        }
        return str + "|" + str2 + "|" + str3 + "|" + ("GP:" + value);
    }

    @NotNull
    public RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus determineGuestEntitlementGeniePlusStatus$recommender_lib_release(boolean missingParkPassAndAdmission, @Nullable Boolean hasGeniePlus) {
        if (missingParkPassAndAdmission) {
            return RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus.NA;
        }
        if (Intrinsics.areEqual(hasGeniePlus, Boolean.TRUE)) {
            return RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus.YES;
        }
        return Intrinsics.areEqual(hasGeniePlus, Boolean.FALSE) ? RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus.NO : RecommenderAnalyticsConstants.GuestEntitlementsGeniePlusStatus.NA;
    }

    @NotNull
    public RecommenderAnalyticsConstants.GuestEntitlementsParkHopperStatus determineGuestEntitlementParkHopper$recommender_lib_release(boolean missingParkPassAndAdmission, @Nullable Boolean isParkHopEligible) {
        if (missingParkPassAndAdmission) {
            return RecommenderAnalyticsConstants.GuestEntitlementsParkHopperStatus.NA;
        }
        if (Intrinsics.areEqual(isParkHopEligible, Boolean.TRUE)) {
            return RecommenderAnalyticsConstants.GuestEntitlementsParkHopperStatus.YES;
        }
        return Intrinsics.areEqual(isParkHopEligible, Boolean.FALSE) ? RecommenderAnalyticsConstants.GuestEntitlementsParkHopperStatus.NO : RecommenderAnalyticsConstants.GuestEntitlementsParkHopperStatus.NA;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public RecommenderAnalyticsConstants.GuestEntitlementsParkPassType determineGuestEntitlementParkPass$recommender_lib_release(@Nullable String parkId) {
        String strAppendIfNotPresent;
        if (parkId == null || (strAppendIfNotPresent = StringExtensionsKt.appendIfNotPresent(parkId, RecommenderConstants.THEME_PARK_FACILITY_SUFFIX)) == null) {
            strAppendIfNotPresent = "";
        }
        switch (strAppendIfNotPresent.hashCode()) {
            case -2115835012:
                if (strAppendIfNotPresent.equals(RecommenderConstants.DISNEYLAND_PARK_ID)) {
                    return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.DISNEYLAND;
                }
                break;
            case -1761756624:
                if (strAppendIfNotPresent.equals(RecommenderConstants.CALIFORNIA_ADVENTURE_PARK_ID)) {
                    return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.DISNEY_CALIFORNIA_ADVENTURE;
                }
                break;
            case -1755731315:
                if (strAppendIfNotPresent.equals(RecommenderConstants.MAGIC_KINGDOM_PARK_ID)) {
                    return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.MAGIC_KINGDOM;
                }
                break;
            case -1406674452:
                if (strAppendIfNotPresent.equals(RecommenderConstants.HOLLYWOODD_STUDIOS_PARK_ID)) {
                    return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.HOLLYWOOD_STUDIOS;
                }
                break;
            case -789272947:
                if (strAppendIfNotPresent.equals(RecommenderConstants.ANIMAL_KINGDOM_PARK_ID)) {
                    return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.ANIMAL_KINGDOM;
                }
                break;
            case 1072575409:
                if (strAppendIfNotPresent.equals(RecommenderConstants.EPCOT_PARK_ID)) {
                    return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.EPCOT;
                }
                break;
        }
        return RecommenderAnalyticsConstants.GuestEntitlementsParkPassType.NONE;
    }

    public int determineSearchWindowDays$recommender_lib_release(long startDateTimeInMillis) {
        return Math.max(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, this.time.j(startDateTimeInMillis)), 0);
    }

    public int determineSearchWindowDaysFromItineraryDate$recommender_lib_release(@NotNull OldOnboardingViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return Math.max(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, viewModel.getItineraryDateOrSelectedDate$recommender_lib_release()), 0);
    }

    @Nullable
    public Integer determineSearchWindowFromStartDate$recommender_lib_release(@Nullable Date startDate) {
        if (startDate != null) {
            return Integer.valueOf((int) ((Math.max(startDate.getTime() - this.time.i().getTimeInMillis(), 0L) / ((long) RecommenderConstants.RECOMMENDATION_VIEW_TYPE)) / ((long) 60)));
        }
        return null;
    }

    public float determineSliderTimeDiff$recommender_lib_release(long startDateTimeInMillis, long endDateTimeInMillis) {
        return (this.time.j(endDateTimeInMillis).getTime() - this.time.j(startDateTimeInMillis).getTime()) / 3600000.0f;
    }

    @NotNull
    public String formatDate$recommender_lib_release(@Nullable Long date) {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        long jLongValue = date != null ? date.longValue() : new Date().getTime();
        TimeZone timeZoneF = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
        return dateTimeUtils.formatServerDate(jLongValue, "MM/dd/yyyy", timeZoneF);
    }

    @NotNull
    public Pair<Integer, String> formatPartyInfo$recommender_lib_release(@NotNull List<? extends Guest> guests) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<? extends Guest> list = guests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Guest) obj).getAge() >= 10) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            int age = ((Guest) obj2).getAge();
            if (3 <= age && age < 10) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((Guest) obj3).getAge() < 3) {
                arrayList3.add(obj3);
            }
        }
        return new Pair<>(Integer.valueOf(guests.size()), size + "A:" + size2 + "C:" + arrayList3.size() + "I:0S");
    }

    @NotNull
    public String formatSListPartyInfo(@NotNull List<? extends Guest> guests, @Nullable String primaryGuestId) {
        String upperCase;
        Object next;
        Intrinsics.checkNotNullParameter(guests, "guests");
        List<? extends Guest> list = guests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Guest) obj).getAge() >= 10) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            int age = ((Guest) obj2).getAge();
            if (3 <= age && age < 10) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((Guest) obj3).getAge() < 3) {
                arrayList3.add(obj3);
            }
        }
        int size3 = arrayList3.size();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (primaryGuestId != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Guest) next).getGuestId(), primaryGuestId));
            booleanRef.element = next != null;
        }
        if (booleanRef.element) {
            upperCase = StringUtils.STRING_FALSE.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = StringUtils.STRING_TRUE.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        return guests.size() + "|" + size + "A:" + size2 + "C:" + size3 + "I:0S|Primary=" + upperCase;
    }

    @NotNull
    public Map<String, String> generateGeniePlusAdapterAnalytics$recommender_lib_release(@NotNull Date itineraryDate, int itemIndex, boolean hasGeniePlus, @Nullable String geniePlusBannerState, @Nullable Float geniePlusPrice, @Nullable String geniePlusSalesStartTime, boolean hasOnboarded, @Nullable List<? extends Guest> guests, @NotNull String parkName, @Nullable Facility facility) {
        int iIntValue;
        Object second;
        String productListTemplate;
        String forPrice;
        String slist1Template;
        String forPrice2;
        String ancestorLand;
        AnalyticBannerData analytics;
        AnalyticBannerData analytics2;
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        String str = "";
        if (guests != null) {
            Pair<Integer, String> partyInfo$recommender_lib_release = formatPartyInfo$recommender_lib_release(guests);
            iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
            second = partyInfo$recommender_lib_release.getSecond();
        } else {
            iIntValue = 0;
            second = "";
        }
        ItineraryBannerData geniePlusBannerStateData = this.recommenderThemer.getGeniePlusBannerStateData(geniePlusBannerState);
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (geniePlusBannerStateData == null || (analytics2 = geniePlusBannerStateData.getAnalytics()) == null || (productListTemplate = analytics2.getProductListTemplate()) == null) {
            productListTemplate = "";
        }
        if (geniePlusPrice == null || (forPrice = RecommenderItineraryUtilsKt.formatForPrice(geniePlusPrice.floatValue())) == null) {
            forPrice = "";
        }
        String themedString = recommenderThemer.getThemedString(productListTemplate, MapsKt.mapOf(TuplesKt.to("price", forPrice)));
        String strReplace$default = geniePlusSalesStartTime != null ? StringsKt.replace$default(geniePlusSalesStartTime, RecommenderConstants.COLON, "", false, 4, (Object) null) : null;
        RecommenderThemer recommenderThemer2 = this.recommenderThemer;
        if (geniePlusBannerStateData == null || (analytics = geniePlusBannerStateData.getAnalytics()) == null || (slist1Template = analytics.getSlist1Template()) == null) {
            slist1Template = "";
        }
        if (geniePlusPrice == null || (forPrice2 = RecommenderItineraryUtilsKt.formatForPrice(geniePlusPrice.floatValue())) == null) {
            forPrice2 = "";
        }
        Pair pair = TuplesKt.to("price", forPrice2);
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        String str2 = itemIndex + recommenderThemer2.getThemedString(slist1Template, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("time", strReplace$default)}));
        String str3 = hasOnboarded ? "GEXP:Onboarded|" : "GEXP:NotOnboarded|";
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        int iDifferenceBetweenDays = dateTimeUtils.differenceBetweenDays(itineraryDate, dateTimeUtils.serverTodayStart());
        Pair pair2 = TuplesKt.to("link.category", "MyDay");
        Pair pair3 = TuplesKt.to("page.detailname", "Genie Plus Upsell");
        Pair pair4 = TuplesKt.to("location", parkName);
        Pair pair5 = TuplesKt.to("contentid", this.recommenderThemer.getString(MerlinStringType.GetGeniePlusCardLickContextId));
        Pair pair6 = TuplesKt.to("link.type", "Content:");
        Pair pair7 = TuplesKt.to("search.time", searchTimeFormat$recommender_lib_release$default(this, null, 1, null));
        Pair pair8 = TuplesKt.to("status", str3);
        Pair pair9 = TuplesKt.to("party.size", String.valueOf(iIntValue));
        Pair pair10 = TuplesKt.to("search.date", formatDate$recommender_lib_release(Long.valueOf(itineraryDate.getTime())));
        Pair pair11 = TuplesKt.to("search.windowdays", String.valueOf(iDifferenceBetweenDays));
        Pair pair12 = TuplesKt.to("s.list1", str2);
        Pair pair13 = TuplesKt.to("&&products", themedString);
        Pair pair14 = TuplesKt.to("flow.name", "Genie_Itinerary");
        if (facility != null && (ancestorLand = facility.getAncestorLand()) != null) {
            str = ancestorLand;
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, TuplesKt.to("entitysubtype", str)});
        if (iDifferenceBetweenDays == 0) {
            mapHashMapOf.put("search.window", StringUtils.STRING_ZERO);
        }
        if (!hasGeniePlus) {
            mapHashMapOf.put("discovery.source", "Itinerary");
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", second);
        }
        return mapHashMapOf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:152:0x0398  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:159:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:160:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:162:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Instruction removed from duplicated block: B:154:0x03a3, please report this as an issue */
    @NotNull
    public String generateItineraryProductString$recommender_lib_release(@NotNull ItineraryItem itineraryItem, int partySize, @Nullable Facility facility, @Nullable ItineraryItem.ItemType itemTypeOverride) throws NoWhenBranchMatchedException {
        String str;
        String value;
        String experienceId;
        String strSubstringAfter$default;
        List listSplit$default;
        Object next;
        String oneSourceId;
        String str2;
        Integer waitTime;
        String str3;
        DateTimeRange arrivalTimeRange;
        String startTime;
        String str4;
        Resort resort;
        String confirmationNumber;
        String strSubstringAfter$default2;
        String experienceId2;
        Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
        ItineraryItem.ItemType itemType = itemTypeOverride == null ? itineraryItem.getItemType() : itemTypeOverride;
        String str5 = "";
        switch (itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[itemType.ordinal()]) {
            case 1:
                str = "res;" + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";;[events]";
                break;
            case 2:
                str = "VQ;" + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case 3:
                if (itineraryItem.isExistingPlanItem()) {
                    value = ItineraryItem.ItemType.NBI.getValue();
                } else {
                    value = ((facility != null ? facility.getType() : null) == Facility.FacilityDataType.DINING || ((experienceId = itineraryItem.getExperienceId()) != null && StringsKt.contains$default(experienceId, "restaurant", false, 2, (Object) null))) ? "pre" : "SB";
                }
                str = "" + value + RecommenderConstants.SEMI_COLON + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case 4:
            case 5:
            case 6:
                str = "dine;" + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case 7:
            case 8:
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
            case 10:
                str = "pre;" + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                str = "" + this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsNote) + ";note;" + partySize + ";0.00;[events]";
                break;
            case 12:
            case 13:
                String experienceId3 = itineraryItem.getExperienceId();
                str = "EA;" + (experienceId3 != null ? StringsKt.substringBefore$default(experienceId3, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case 14:
                String experienceId4 = itineraryItem.getExperienceId();
                str = "gplus;" + (experienceId4 != null ? StringsKt.substringBefore$default(experienceId4, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case 15:
                String experienceId5 = itineraryItem.getExperienceId();
                str = "adm;" + (experienceId5 != null ? StringsKt.substringBefore$default(experienceId5, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null) : null) + RecommenderConstants.SEMI_COLON + partySize + ";;[events]";
                break;
            case 16:
            case 17:
            case 18:
                String startingAtPrice = itineraryItem.getStartingAtPrice();
                if (startingAtPrice == null || (listSplit$default = StringsKt.split$default(startingAtPrice, new String[]{RecommenderConstants.SPACE, RecommenderConstants.SLASH}, false, 0, 6, (Object) null)) == null) {
                    strSubstringAfter$default = "";
                } else {
                    Iterator it = listSplit$default.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str6 = (String) next;
                            if (!StringsKt.contains$default(str6, RecommenderConstants.DOLLAR_SYMBOL, false, 2, (Object) null) || StringsKt.toFloatOrNull(StringsKt.substringAfter$default(str6, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) == null) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    String str7 = (String) next;
                    if (str7 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str7, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) == null) {
                        strSubstringAfter$default = "";
                    }
                }
                str = "eexp;" + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + RecommenderConstants.SEMI_COLON + strSubstringAfter$default + ";[events]";
                break;
            case 19:
                str = "NBI;" + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_PREARRIVAL /* 20 */:
                Boolean multipleExperiences = itineraryItem.getMultipleExperiences();
                Boolean bool = Boolean.TRUE;
                String string = (!Intrinsics.areEqual(multipleExperiences, bool) || itineraryItem.getItemSubType() == ItineraryItem.ItemSubType.ADR) ? "nsfp" : this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsMultiple);
                String experienceId6 = itineraryItem.getExperienceId();
                if (experienceId6 != null && experienceId6.length() != 0) {
                    oneSourceId = StringsKt.substringBefore$default(experienceId6, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
                } else if (!Intrinsics.areEqual(itineraryItem.getMultipleExperiences(), bool) || itineraryItem.getItemSubType() == ItineraryItem.ItemSubType.ADR) {
                    oneSourceId = (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) != null ? FacilityExtensionKt.getOneSourceId(facility) : "";
                } else {
                    oneSourceId = this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsMultiple);
                }
                str = "" + string + RecommenderConstants.SEMI_COLON + oneSourceId + RecommenderConstants.SEMI_COLON + partySize + ";0.00;[events]";
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_CHANGED_PARK_PASS /* 21 */:
                str = "" + itemType.getValue() + RecommenderConstants.SEMI_COLON + (facility != null ? FacilityExtensionKt.getOneSourceId(facility) : null) + RecommenderConstants.SEMI_COLON + partySize + ";;[events]";
                break;
            default:
                str = "";
                break;
        }
        if (itineraryItem.getItemType() == ItineraryItem.ItemType.PP || itineraryItem.getItemType() == ItineraryItem.ItemType.RESORT) {
            str2 = "";
        } else {
            str2 = !itineraryItem.isExistingPlanItem() ? "eVar36=Default" : "eVar36=Custom";
            if ((facility != null ? facility.getType() : null) == Facility.FacilityDataType.DINING || ((experienceId2 = itineraryItem.getExperienceId()) != null && StringsKt.contains$default(experienceId2, "restaurant", false, 2, (Object) null))) {
                strSubstringAfter$default2 = "Dine";
            } else {
                String experienceId7 = itineraryItem.getExperienceId();
                strSubstringAfter$default2 = experienceId7 != null ? StringsKt.substringAfter$default(experienceId7, "entityType=", (String) null, 2, (Object) null) : null;
            }
            if (strSubstringAfter$default2 != null) {
                str2 = ((Object) str2) + RecommenderConstants.COLON + strSubstringAfter$default2;
            }
        }
        String str8 = "|eVar104=" + partySize;
        StringBuilder sb = new StringBuilder();
        if (itineraryItem.getWaitTime() != null) {
            sb.append("|eVar101=");
            waitTime = itineraryItem.getWaitTime();
            if (waitTime != null) {
                str3 = "Estimated wait: " + waitTime.intValue() + " Minutes: ";
                if (str3 == null) {
                    str3 = "Return time: ";
                }
            } else {
                str3 = "Return time: ";
            }
            sb.append(str3);
            arrivalTimeRange = itineraryItem.getArrivalTimeRange();
            if (arrivalTimeRange != null) {
                startTime = arrivalTimeRange.getStartTime();
            } else {
                startTime = null;
            }
            if (startTime == null) {
                startTime = "";
            }
            sb.append(startTime);
        } else {
            DateTimeRange arrivalTimeRange2 = itineraryItem.getArrivalTimeRange();
            if ((arrivalTimeRange2 != null ? arrivalTimeRange2.getStartTime() : null) != null) {
                sb.append("|eVar101=");
                waitTime = itineraryItem.getWaitTime();
                if (waitTime != null) {
                    str3 = "Estimated wait: " + waitTime.intValue() + " Minutes: ";
                    if (str3 == null) {
                        str3 = "Return time: ";
                    }
                } else {
                    str3 = "Return time: ";
                }
                sb.append(str3);
                arrivalTimeRange = itineraryItem.getArrivalTimeRange();
                if (arrivalTimeRange != null) {
                    startTime = arrivalTimeRange.getStartTime();
                } else {
                    startTime = null;
                }
                if (startTime == null) {
                    startTime = "";
                }
                sb.append(startTime);
            }
        }
        String string2 = sb.toString();
        ItineraryQueuePosition vqPosition = itineraryItem.getVqPosition();
        Integer boardingGroup = vqPosition != null ? vqPosition.getBoardingGroup() : null;
        ItineraryQueuePosition vqPosition2 = itineraryItem.getVqPosition();
        Integer progress = vqPosition2 != null ? vqPosition2.getProgress() : null;
        if (progress != null) {
            VQTypeEnum vQTypeEnumDetermineVQTypeEnum = RecommenderItineraryUtils.INSTANCE.determineVQTypeEnum(itineraryItem);
            str4 = "|eVar102=" + boardingGroup + RecommenderConstants.COLON + (vQTypeEnumDetermineVQTypeEnum != null ? vQTypeEnumDetermineVQTypeEnum.name() : null) + RecommenderConstants.COLON + progress + "%";
        } else {
            str4 = "";
        }
        if (itineraryItem.getItemType() == ItineraryItem.ItemType.RESORT && (resort = itineraryItem.getResort()) != null && (confirmationNumber = resort.getConfirmationNumber()) != null) {
            str5 = "|eVar15=" + confirmationNumber;
        }
        return str + RecommenderConstants.SEMI_COLON + StringsKt.removePrefix(((Object) str2) + str8 + string2 + str4 + ((Object) str5), "|");
    }

    @NotNull
    public String generateItinerarySListString$recommender_lib_release(@NotNull UIRecommenderItem item) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(item, "item");
        List<SList1.Builder> sListItems = item.getSListItems();
        return (sListItems == null || (strJoinToString$default = CollectionsKt.joinToString$default(sListItems, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.recommender.core.analytics.a
            public final Object invoke(Object obj) {
                return AnalyticsUtils.generateItinerarySListString$lambda$0((SList1.Builder) obj);
            }
        }, 30, (Object) null)) == null) ? "" : strJoinToString$default;
    }

    @NotNull
    public String getEAProductString$recommender_lib_release(@NotNull String productSku, @NotNull String facilityId, int partySize, @Nullable Float totalPrice, boolean includeEvent140, boolean includeEvent276, @Nullable Float pricePerPerson, @Nullable String waitTimeOrReturnTime, @NotNull String type) {
        String str;
        String str2;
        String strValueOf;
        Intrinsics.checkNotNullParameter(productSku, "productSku");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        String lowerCase = StringsKt.substringAfter$default(facilityId, "entityType=", (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = lowerCase.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale localeR = this.time.r();
                Intrinsics.checkNotNullExpressionValue(localeR, "getLocale(...)");
                strValueOf = CharsKt.titlecase(cCharAt, localeR);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            String strSubstring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            lowerCase = sb.toString();
        }
        String str3 = "";
        if (totalPrice != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(RecommenderConstants.PRICE_FORMAT, Arrays.copyOf(new Object[]{totalPrice}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "";
        }
        String str4 = includeEvent140 ? "event140=1" : "";
        if (includeEvent276) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str5 = String.format(RecommenderConstants.PRICE_FORMAT, Arrays.copyOf(new Object[]{pricePerPerson}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            str2 = "|event276=" + str5;
        } else {
            str2 = "";
        }
        if (waitTimeOrReturnTime != null && !StringsKt.isBlank(waitTimeOrReturnTime) && !Intrinsics.areEqual(waitTimeOrReturnTime, "null")) {
            str3 = "|eVar101=" + waitTimeOrReturnTime;
        }
        return type + RecommenderConstants.SEMI_COLON + productSku + RecommenderConstants.SEMI_COLON + partySize + RecommenderConstants.SEMI_COLON + str + RecommenderConstants.SEMI_COLON + str4 + str2 + ";eVar36=Custom:" + lowerCase + str3 + "|eVar104=" + partySize;
    }

    @NotNull
    public String getEligibleAttractionsProductString$recommender_lib_release(@Nullable NextAvailEAExperience[] experiences, int partySize) {
        String string = "";
        if (experiences != null) {
            for (NextAvailEAExperience nextAvailEAExperience : experiences) {
                String str = (String) StringsKt.split$default(nextAvailEAExperience.getFacilityId(), new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0);
                StringBuilder sb = new StringBuilder();
                sb.append("gplus");
                sb.append(RecommenderConstants.SEMI_COLON);
                sb.append(str);
                sb.append(RecommenderConstants.SEMI_COLON);
                sb.append(partySize);
                sb.append(RecommenderConstants.SEMI_COLON);
                sb.append("0.00");
                sb.append(RecommenderConstants.COMMA);
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Object) string);
                sb2.append((Object) sb);
                string = sb2.toString();
            }
        }
        return StringsKt.removeSuffix(string, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getEventsString$recommender_lib_release(@NotNull UIRecommenderItem item) {
        Object next;
        String strSubstringAfter$default;
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList = new ArrayList();
        arrayList.add("event140=1");
        ItineraryItem itineraryItem = item.getItineraryItem();
        if (itineraryItem != null ? Intrinsics.areEqual(itineraryItem.getHasAvailability(), Boolean.TRUE) : false) {
            arrayList.add("event209=1");
        }
        ItineraryItem itineraryItem2 = item.getItineraryItem();
        String startingAtPrice = itineraryItem2 != null ? itineraryItem2.getStartingAtPrice() : null;
        if (startingAtPrice != null) {
            Iterator it = StringsKt.split$default(startingAtPrice, new String[]{RecommenderConstants.SPACE, RecommenderConstants.SLASH}, false, 0, 6, (Object) null).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                str = (String) next;
            } while (!(StringsKt.contains$default(str, RecommenderConstants.DOLLAR_SYMBOL, false, 2, (Object) null) && StringsKt.toFloatOrNull(StringsKt.substringAfter$default(str, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null));
            String str2 = (String) next;
            if (str2 != null && (strSubstringAfter$default = StringsKt.substringAfter$default(str2, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null) {
                arrayList.add("event276=" + strSubstringAfter$default);
            }
        } else {
            String pricePerGuest = item.getPricePerGuest();
            if (pricePerGuest != null) {
                arrayList.add("event276=" + pricePerGuest);
            }
        }
        if (item.getIsExistingPlanItem()) {
            arrayList.add("event227=1");
        }
        return CollectionsKt.joinToString$default(arrayList, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public String getJoinVQProductString$recommender_lib_release(@NotNull String facilityId, int partySize, boolean includeEvent209, boolean includeEvent140, boolean includeEvent227, int queueWaitTime, @NotNull String queueName) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        String strSubstringBefore$default = StringsKt.substringBefore$default(facilityId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
        String lowerCase = StringsKt.substringAfter$default(facilityId, "entityType=", (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = lowerCase.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                strValueOf = CharsKt.titlecase(cCharAt, locale);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            String strSubstring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            lowerCase = sb.toString();
        }
        String str = "";
        String strSubstring2 = (includeEvent209 ? "|event209=1" : "") + (includeEvent140 ? "|event140=1" : "") + (includeEvent227 ? "|event227=1" : "");
        if (strSubstring2.length() > 0) {
            strSubstring2 = strSubstring2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        if (queueWaitTime > 0) {
            str = "|eVar101=" + queueWaitTime + RecommenderConstants.COLON;
        }
        return "VQ;" + strSubstringBefore$default + RecommenderConstants.SEMI_COLON + partySize + ";0.00;" + strSubstring2 + ";eVar36=Custom:" + lowerCase + str + "|eVar104=" + partySize + "|eVar103=" + queueName;
    }

    @NotNull
    public String getOnlyGeniePlusProductString$recommender_lib_release(@NotNull String currentProductString) {
        Intrinsics.checkNotNullParameter(currentProductString, "currentProductString");
        int iIndexOf$default = StringsKt.indexOf$default(currentProductString, "gplus;", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            int iIndexOf = StringsKt.indexOf(currentProductString, RecommenderConstants.COMMA, iIndexOf$default, false);
            if (iIndexOf == -1) {
                iIndexOf = currentProductString.length();
            }
            if (iIndexOf > 0) {
                return StringsKt.substring(currentProductString, RangesKt.until(iIndexOf$default, iIndexOf));
            }
        }
        return currentProductString;
    }

    @NotNull
    public String getOnlyGeniePlusSList1$recommender_lib_release(@NotNull String slist1) {
        Intrinsics.checkNotNullParameter(slist1, "slist1");
        int iIndexOf$default = StringsKt.indexOf$default(slist1, ":LL:", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            int iIndexOf = StringsKt.indexOf(slist1, RecommenderConstants.COMMA, iIndexOf$default, false);
            if (iIndexOf == -1) {
                iIndexOf = slist1.length();
            }
            if (iIndexOf > 0) {
                return StringsKt.substring(slist1, RangesKt.until(iIndexOf$default - 1, iIndexOf));
            }
        }
        return slist1;
    }

    @NotNull
    public String getOnlyLLProductString$recommender_lib_release(@NotNull String currentProductString) {
        Intrinsics.checkNotNullParameter(currentProductString, "currentProductString");
        int iIndexOf$default = StringsKt.indexOf$default(currentProductString, "EA;", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            int iIndexOf = StringsKt.indexOf(currentProductString, RecommenderConstants.COMMA, iIndexOf$default, false);
            if (iIndexOf == -1) {
                iIndexOf = currentProductString.length();
            }
            if (iIndexOf > 0) {
                return StringsKt.substring(currentProductString, RangesKt.until(iIndexOf$default, iIndexOf));
            }
        }
        return currentProductString;
    }

    @NotNull
    public String getOnlyLLsList1$recommender_lib_release(@NotNull String slist1) {
        Intrinsics.checkNotNullParameter(slist1, "slist1");
        int iIndexOf$default = StringsKt.indexOf$default(slist1, ":EA:", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            int iIndexOf = StringsKt.indexOf(slist1, RecommenderConstants.COMMA, iIndexOf$default, false);
            if (iIndexOf == -1) {
                iIndexOf = slist1.length();
            }
            if (iIndexOf > 0) {
                return StringsKt.substring(slist1, RangesKt.until(iIndexOf$default - 1, iIndexOf));
            }
        }
        return slist1;
    }

    @NotNull
    public String getProductListFromEaExperiences$recommender_lib_release(int partySize, @NotNull IEAExperience[] eaExperiences) throws ParseException {
        String str;
        String startTime;
        String str2;
        IEAExperience[] iEAExperienceArr = eaExperiences;
        Intrinsics.checkNotNullParameter(iEAExperienceArr, "eaExperiences");
        int i = 0;
        String str3 = "";
        for (int length = iEAExperienceArr.length; i < length; length = length) {
            IEAExperience iEAExperience = iEAExperienceArr[i];
            DateTimeRange nextAvailableReturnTime = iEAExperience.getNextAvailableReturnTime();
            if (nextAvailableReturnTime == null || (startTime = nextAvailableReturnTime.getStartTime()) == null) {
                str = "";
            } else {
                Date date = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, this.time.r()).parse(startTime);
                if (date != null) {
                    str2 = new SimpleDateFormat("HH:mm:ss", this.time.r()).format(date);
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else {
                    str2 = "";
                }
                str = str2;
            }
            String productId = iEAExperience.getProductId();
            if (productId == null) {
                productId = "";
            }
            String facilityId = iEAExperience.getFacilityId();
            Float pricePerPerson = iEAExperience.getPricePerPerson();
            float fFloatValue = AnimUtils.SCALE_DOWN;
            Float fValueOf = Float.valueOf((pricePerPerson != null ? pricePerPerson.floatValue() : 0.0f) * partySize);
            Float pricePerPerson2 = iEAExperience.getPricePerPerson();
            if (pricePerPerson2 != null) {
                fFloatValue = pricePerPerson2.floatValue();
            }
            String str4 = str3;
            str3 = ((Object) str4) + getEAProductString$recommender_lib_release$default(this, productId, facilityId, partySize, fValueOf, true, true, Float.valueOf(fFloatValue), str, null, 256, null) + RecommenderConstants.COMMA;
            i++;
            iEAExperienceArr = eaExperiences;
        }
        return StringsKt.removeSuffix(str3, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getProductListFromNextEAvailableExperiences$recommender_lib_release(int partySize, @NotNull NextAvailEAExperience[] nextAvailEAExperiences) throws ParseException {
        String str;
        String startTime;
        String str2;
        Intrinsics.checkNotNullParameter(nextAvailEAExperiences, "nextAvailEAExperiences");
        String str3 = "";
        for (NextAvailEAExperience nextAvailEAExperience : nextAvailEAExperiences) {
            DateTimeRange nextAvailableReturnTime = nextAvailEAExperience.getNextAvailableReturnTime();
            if (nextAvailableReturnTime == null || (startTime = nextAvailableReturnTime.getStartTime()) == null) {
                str = "";
            } else {
                if (Intrinsics.areEqual(nextAvailEAExperience.getHideNextAvailEABookingTime(), Boolean.TRUE)) {
                    str2 = "ND";
                } else {
                    Date date = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, this.time.r()).parse(startTime);
                    if (date != null) {
                        str2 = new SimpleDateFormat("HH:mm:ss", this.time.r()).format(date);
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    } else {
                        str2 = "";
                    }
                }
                str = str2;
            }
            str3 = ((Object) str3) + getEAProductString$recommender_lib_release(StringsKt.substringBefore$default(nextAvailEAExperience.getFacilityId(), RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null), nextAvailEAExperience.getFacilityId(), partySize, null, true, false, null, str, "gplus") + RecommenderConstants.COMMA;
        }
        return StringsKt.removeSuffix(str3, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getProductString$recommender_lib_release(@NotNull String categoryName, boolean isAvailable, boolean includeEvent140, @NotNull Facility facility, int partySize) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(facility, "facility");
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return "gexp;" + ((String) StringsKt.split$default(id, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0)) + ";1;0.00;" + (isAvailable ? "event209=1" : "event210=1") + (includeEvent140 ? "|event140=1" : "") + ";eVar36=Custom:" + categoryName + "|eVar90=" + categoryName + "|eVar104=" + partySize;
    }

    @NotNull
    public String getProductStringV2$recommender_lib_release(@NotNull String categoryName, @NotNull Facility facility, int partySize) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(facility, "facility");
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return "gexp;" + ((String) StringsKt.split$default(id, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0)) + ";1;0.00;event140=1;eVar36=Custom:" + categoryName + "|eVar90=" + categoryName + "|eVar104=" + partySize;
    }

    @NotNull
    public String getSListFromEAExperiences$recommender_lib_release(@NotNull IEAExperience[] list, @NotNull String section, @NotNull String partyMakeup) throws ParseException {
        Date serverDate;
        String startTime;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        ArrayList arrayList = new ArrayList();
        int length = list.length;
        int i = 0;
        String strReplace$default = null;
        while (i < length) {
            IEAExperience iEAExperience = list[i];
            DateTimeRange nextAvailableReturnTime = iEAExperience.getNextAvailableReturnTime();
            if (nextAvailableReturnTime != null && (startTime = nextAvailableReturnTime.getStartTime()) != null) {
                strReplace$default = StringsKt.replace$default(startTime, RecommenderConstants.SPACE, "", false, 4, (Object) null);
            }
            if (strReplace$default != null) {
                DateTimeUtils dateTimeUtils = this.dateTimeUtils;
                DateTimeRange nextAvailableReturnTime2 = iEAExperience.getNextAvailableReturnTime();
                serverDate = dateTimeUtils.parseServerDate((nextAvailableReturnTime2 != null ? nextAvailableReturnTime2.getStartDate() : null) + RecommenderConstants.SPACE + strReplace$default, "yyyy-MM-dd h:mmaa");
            } else {
                serverDate = null;
            }
            Integer numDetermineSearchWindowFromStartDate$recommender_lib_release = determineSearchWindowFromStartDate$recommender_lib_release(serverDate);
            i++;
            SList1.Builder builderPricePer = new SList1.Builder().order(Integer.valueOf(i)).type(SList1.ItinerarySListType.EA.getValue()).subOrder(1).pricePer(iEAExperience.getPricePerPerson());
            String str = String.format(RecommenderConstants.PRICE_FORMAT, Arrays.copyOf(new Object[]{iEAExperience.getPricePerPerson()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            arrayList.add(builderPricePer.displayPrice(str).oneSourceId(StringsKt.substringBefore$default(iEAExperience.getFacilityId(), RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null)).section(section).searchTime(strReplace$default).timeWindow(numDetermineSearchWindowFromStartDate$recommender_lib_release).moduleTitle(this.recommenderThemer.getString(MerlinStringType.GetExpeditedAccessHeaderTitle)).mustDo("Y").bookedEntitlementStatus("N").partySizeMakeupData(partyMakeup).build());
        }
        Iterator it = arrayList.iterator();
        String str2 = "";
        while (it.hasNext()) {
            str2 = ((Object) str2) + ((SList1) it.next()) + RecommenderConstants.COMMA;
        }
        return StringsKt.removeSuffix(str2, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getSListFromNextEAAvailableExperiences$recommender_lib_release(@NotNull NextAvailEAExperience[] list, @NotNull String section, @NotNull String partySizeMakeup, @Nullable Integer orderIndexOverride) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(partySizeMakeup, "partySizeMakeup");
        ArrayList arrayList = new ArrayList();
        int length = list.length;
        for (int i = 0; i < length; i++) {
            NextAvailEAExperience nextAvailEAExperience = list[i];
            DateTimeRange nextAvailableReturnTime = nextAvailEAExperience.getNextAvailableReturnTime();
            String startTime = nextAvailableReturnTime != null ? nextAvailableReturnTime.getStartTime() : null;
            arrayList.add(new SList1.Builder().order(Integer.valueOf(orderIndexOverride != null ? orderIndexOverride.intValue() : i + 1)).type(SList1.ItinerarySListType.LL.getValue()).subOrder(1).oneSourceId(StringsKt.substringBefore$default(nextAvailEAExperience.getFacilityId(), RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null)).section(section).searchTime(startTime != null ? Intrinsics.areEqual(nextAvailEAExperience.getHideNextAvailEABookingTime(), Boolean.TRUE) ? "ND" : this.dateTimeUtils.convertTimeHHmmaaToHHmm(startTime, "hh:mma") : null).moduleTitle(this.recommenderThemer.getString(MerlinStringType.GetFlexExpeditedAccessHeaderTitle)).mustDo("Y").bookedEntitlementStatus("N").partySizeMakeupData(partySizeMakeup).build());
        }
        Iterator it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = ((Object) str) + ((SList1) it.next()) + RecommenderConstants.COMMA;
        }
        return StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getSListFromNextEAUAvailableExperiences$recommender_lib_release(@NotNull NextAvailEAExperience[] list, @NotNull String section, @NotNull String partySizeMakeup) {
        String strConvertTimeHHmmaaToHHmm;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(partySizeMakeup, "partySizeMakeup");
        ArrayList arrayList = new ArrayList();
        int length = list.length;
        int i = 0;
        while (i < length) {
            NextAvailEAExperience nextAvailEAExperience = list[i];
            DateTimeRange nextAvailableReturnTime = nextAvailEAExperience.getNextAvailableReturnTime();
            String startTime = nextAvailableReturnTime != null ? nextAvailableReturnTime.getStartTime() : null;
            if (startTime != null) {
                strConvertTimeHHmmaaToHHmm = Intrinsics.areEqual(nextAvailEAExperience.getHideNextAvailEABookingTime(), Boolean.TRUE) ? "ND" : this.dateTimeUtils.convertTimeHHmmaaToHHmm(startTime, "hh:mma");
            } else {
                strConvertTimeHHmmaaToHHmm = null;
            }
            i++;
            arrayList.add(new SList1.Builder().order(Integer.valueOf(i)).type(SList1.ItinerarySListType.SB.getValue()).subOrder(1).oneSourceId(StringsKt.substringBefore$default(nextAvailEAExperience.getFacilityId(), RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null)).section(section).searchTime(strConvertTimeHHmmaaToHHmm).moduleTitle(this.recommenderThemer.getString(MerlinStringType.GetFlexExpeditedAccessStandbyHeaderTitle)).mustDo("N").bookedEntitlementStatus("N").partySizeMakeupData(partySizeMakeup).build());
        }
        Iterator it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = ((Object) str) + ((SList1) it.next()) + RecommenderConstants.COMMA;
        }
        return StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getSListFromUEAExperiences$recommender_lib_release(@NotNull IEAExperience[] list, @NotNull String section, @NotNull String partySizeMakeup) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(partySizeMakeup, "partySizeMakeup");
        ArrayList arrayList = new ArrayList();
        int length = list.length;
        int i = 0;
        while (i < length) {
            IEAExperience iEAExperience = list[i];
            i++;
            SList1.Builder builderPricePer = new SList1.Builder().order(Integer.valueOf(i)).type(SList1.ItinerarySListType.SB.getValue()).subOrder(1).pricePer(iEAExperience.getPricePerPerson());
            String str = String.format(RecommenderConstants.PRICE_FORMAT, Arrays.copyOf(new Object[]{iEAExperience.getPricePerPerson()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            arrayList.add(builderPricePer.displayPrice(str).oneSourceId(StringsKt.substringBefore$default(iEAExperience.getFacilityId(), RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null)).section(section).moduleTitle(this.recommenderThemer.getString(MerlinStringType.GetExpeditedAccessStandbyHeaderTitle)).mustDo("N").bookedEntitlementStatus("N").partySizeMakeupData(partySizeMakeup).build());
        }
        Iterator it = arrayList.iterator();
        String str2 = "";
        while (it.hasNext()) {
            str2 = ((Object) str2) + ((SList1) it.next()) + RecommenderConstants.COMMA;
        }
        return StringsKt.removeSuffix(str2, RecommenderConstants.COMMA);
    }

    @NotNull
    public String getUIRecommenderProductList$recommender_lib_release(@Nullable List<? extends UIRecommenderItem> items, @Nullable Boolean onItemClickOverride, @Nullable Integer partySize) {
        String str;
        String strUpdateEventsSection$recommender_lib_release;
        String strJoinToString$default = null;
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (UIRecommenderItem uIRecommenderItem : items) {
                Map<String, String> analyticsContext = uIRecommenderItem.getAnalyticsContext();
                if (analyticsContext == null || (str = analyticsContext.get("&&products")) == null || str.length() == 0) {
                    strUpdateEventsSection$recommender_lib_release = null;
                } else {
                    strUpdateEventsSection$recommender_lib_release = updateEventsSection$recommender_lib_release(uIRecommenderItem, str, true, onItemClickOverride != null ? onItemClickOverride.booleanValue() : false);
                    int iIndexOf = items.indexOf(uIRecommenderItem);
                    if (iIndexOf > 1) {
                        ItineraryItem itineraryItem = items.get(iIndexOf - 1).getItineraryItem();
                        String locationId = itineraryItem != null ? com.disney.wdpro.recommender.services.model.ItineraryItem.getLocationId(itineraryItem, this.recommenderThemer, this.facilityRepository) : null;
                        ItineraryItem itineraryItem2 = uIRecommenderItem.getItineraryItem();
                        String locationId2 = itineraryItem2 != null ? com.disney.wdpro.recommender.services.model.ItineraryItem.getLocationId(itineraryItem2, this.recommenderThemer, this.facilityRepository) : null;
                        if (locationId2 != null && !Intrinsics.areEqual(locationId2, locationId)) {
                            strUpdateEventsSection$recommender_lib_release = StringExtensionsKt.appendIfNotPresent("loc;" + locationId2 + RecommenderConstants.SEMI_COLON + (partySize != null ? partySize.intValue() : 0) + ";0;event140=1", RecommenderConstants.COMMA + strUpdateEventsSection$recommender_lib_release);
                        }
                    }
                }
                if (strUpdateEventsSection$recommender_lib_release != null) {
                    arrayList.add(strUpdateEventsSection$recommender_lib_release);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    public boolean isGeniePlusFooterEvent$recommender_lib_release(@NotNull UIRecommenderItem uiRecommenderItem) {
        Intrinsics.checkNotNullParameter(uiRecommenderItem, "uiRecommenderItem");
        Map<String, String> analyticsContext = uiRecommenderItem.getAnalyticsContext();
        String str = analyticsContext != null ? analyticsContext.get("contentid") : null;
        if (str == null || str.length() == 0) {
            return false;
        }
        ItineraryIndicatorData itineraryIndicator = this.recommenderThemer.getItineraryIndicator(RecommenderIndicatorType.GENIE_PLUS);
        String strSubstringAfterLast = StringsKt.substringAfterLast(str, RecommenderConstants.POINT, str);
        if (Intrinsics.areEqual(strSubstringAfterLast, itineraryIndicator != null ? itineraryIndicator.getIndicatorType() : null)) {
            return true;
        }
        return Intrinsics.areEqual(strSubstringAfterLast, itineraryIndicator != null ? itineraryIndicator.getAnalyticsType() : null);
    }

    public boolean isLLFooterEvent$recommender_lib_release(@NotNull UIRecommenderItem uiRecommenderItem) {
        Intrinsics.checkNotNullParameter(uiRecommenderItem, "uiRecommenderItem");
        Map<String, String> analyticsContext = uiRecommenderItem.getAnalyticsContext();
        String str = analyticsContext != null ? analyticsContext.get("contentid") : null;
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(StringsKt.substringAfterLast(str, RecommenderConstants.POINT, str), "UPSELL");
    }

    @NotNull
    public String makeSListString$recommender_lib_release(@NotNull UIRecommenderItem item) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(item, "item");
        List<SList1.Builder> sListItems = item.getSListItems();
        return (sListItems == null || (strJoinToString$default = CollectionsKt.joinToString$default(sListItems, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.recommender.core.analytics.b
            public final Object invoke(Object obj) {
                return AnalyticsUtils.makeSListString$lambda$0((SList1.Builder) obj);
            }
        }, 30, (Object) null)) == null) ? "" : strJoinToString$default;
    }

    @NotNull
    public String searchTimeFormat$recommender_lib_release(@NotNull Date timeDate) {
        Intrinsics.checkNotNullParameter(timeDate, "timeDate");
        String str = this.time.b("hh:mm a").format(timeDate);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public String updateEventsSection$recommender_lib_release(@NotNull UIRecommenderItem item, @NotNull String productString, boolean onPageLoad, boolean onItemClick) {
        Object next;
        String strSubstringAfter$default;
        Object next2;
        String strSubstringAfter$default2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(productString, "productString");
        if (!onPageLoad && !onItemClick) {
            return StringsKt.replace$default(productString, "[events]", "", false, 4, (Object) null);
        }
        if (onPageLoad) {
            String strSubstring = ((Object) "") + "|event209=1";
            ItineraryItem itineraryItem = item.getItineraryItem();
            String startingAtPrice = itineraryItem != null ? itineraryItem.getStartingAtPrice() : null;
            if (startingAtPrice != null) {
                Iterator it = StringsKt.split$default(startingAtPrice, new String[]{RecommenderConstants.SPACE, RecommenderConstants.SLASH}, false, 0, 6, (Object) null).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    String str = (String) next2;
                    if (StringsKt.contains$default(str, RecommenderConstants.DOLLAR_SYMBOL, false, 2, (Object) null) && StringsKt.toFloatOrNull(StringsKt.substringAfter$default(str, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null) {
                        break;
                    }
                }
                String str2 = (String) next2;
                if (str2 != null && (strSubstringAfter$default2 = StringsKt.substringAfter$default(str2, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null) {
                    strSubstring = ((Object) strSubstring) + "|event276=" + strSubstringAfter$default2;
                }
            } else {
                String pricePerGuest = item.getPricePerGuest();
                if (pricePerGuest != null) {
                    strSubstring = ((Object) strSubstring) + "|event276=" + pricePerGuest;
                }
            }
            if (item.getIsExistingPlanItem()) {
                strSubstring = ((Object) strSubstring) + "|event227=1";
            }
            if (strSubstring.length() > 0) {
                strSubstring = strSubstring.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            return StringsKt.replace$default(productString, "[events]", strSubstring, false, 4, (Object) null);
        }
        if (!onItemClick) {
            return StringsKt.replace$default(productString, "[events]", "", false, 4, (Object) null);
        }
        String strSubstring2 = ((Object) "") + "!event140=1";
        updateAnalyticsEvents(item.getAnalyticsContext(), "event140");
        ItineraryItem itineraryItem2 = item.getItineraryItem();
        String startingAtPrice2 = itineraryItem2 != null ? itineraryItem2.getStartingAtPrice() : null;
        if (startingAtPrice2 != null) {
            Iterator it2 = StringsKt.split$default(startingAtPrice2, new String[]{RecommenderConstants.SPACE, RecommenderConstants.SLASH}, false, 0, 6, (Object) null).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String str3 = (String) next;
                if (StringsKt.contains$default(str3, RecommenderConstants.DOLLAR_SYMBOL, false, 2, (Object) null) && StringsKt.toFloatOrNull(StringsKt.substringAfter$default(str3, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null) {
                    break;
                }
            }
            String str4 = (String) next;
            if (str4 != null && (strSubstringAfter$default = StringsKt.substringAfter$default(str4, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null) {
                strSubstring2 = ((Object) strSubstring2) + "|event276=" + strSubstringAfter$default;
                updateAnalyticsEvents(item.getAnalyticsContext(), "event276");
            }
        } else {
            String pricePerGuest2 = item.getPricePerGuest();
            if (pricePerGuest2 != null) {
                strSubstring2 = ((Object) strSubstring2) + "|event276=" + pricePerGuest2;
                updateAnalyticsEvents(item.getAnalyticsContext(), "event276");
            }
        }
        if (item.getIsExistingPlanItem()) {
            strSubstring2 = ((Object) strSubstring2) + "|event227=1";
            updateAnalyticsEvents(item.getAnalyticsContext(), "event227");
        }
        if (strSubstring2.length() > 0) {
            strSubstring2 = strSubstring2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        return StringsKt.replace$default(productString, "[events]", strSubstring2, false, 4, (Object) null);
    }
}
