package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.dynamic_data.RecommenderDynamicDataValue;
import com.disney.wdpro.recommender.services.model.reminder.RecommenderGeniePlusPurchaseReminderSectionResponse;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bZ\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u008c\u0001B¯\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(\u0018\u00010'\u0012\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0007\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u0007\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0007\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b5\u00106J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010i\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010?J\u0010\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010?J\u0011\u0010m\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010q\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003J\u0011\u0010r\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0007HÆ\u0003J\u0010\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010?J\u0010\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010u\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010OJ\u0010\u0010w\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010OJ\u0010\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010?J\u0010\u0010y\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010TJ\u000b\u0010z\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010%HÆ\u0003J\u0017\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(\u0018\u00010'HÆ\u0003J\u0011\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\u0012\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u000101HÆ\u0003J\u0012\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jº\u0003\u0010\u0086\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00072\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00072\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0003\u0010\u0087\u0001J\u0015\u0010\u0088\u0001\u001a\u00020\u00032\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u001bHÖ\u0001J\n\u0010\u008b\u0001\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010@\u001a\u0004\b\u000b\u0010?R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010@\u001a\u0004\bA\u0010?R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bB\u0010<R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bE\u0010DR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bH\u0010<R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bI\u0010<R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010@\u001a\u0004\bJ\u0010?R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010@\u001a\u0004\bK\u0010?R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010OR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010P\u001a\u0004\bQ\u0010OR\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010@\u001a\u0004\bR\u0010?R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010U\u001a\u0004\bS\u0010TR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0013\u0010\"\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bX\u0010GR\u0013\u0010#\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010GR\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u001f\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(\u0018\u00010'¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0019\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b^\u0010<R\u0013\u0010+\u001a\u0004\u0018\u00010,¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0019\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\ba\u0010<R\u0013\u0010/\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bb\u0010GR\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0019\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\be\u0010<R\u0013\u00104\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bf\u0010G¨\u0006\u008d\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "", "hasOnboarded", "", "itinerary", "Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "guests", "", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "multivariateData", "Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;", "isParkHopEligible", "hasGeniePlus", "geniePlusFeatures", "", "earliestOnboardedParty", "Lcom/disney/wdpro/recommender/services/model/OnboardedParty;", "mostRecentOnboardedParty", "earliestBookingTime", "mustDosSelected", "interestsSelected", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, "guestType", "Lcom/disney/wdpro/recommender/services/model/GuestType;", "dineDaysRemaining", "", "eecDaysRemaining", "hasEnteredPark", "geniePlusPrice", "", "onboardingErrorStates", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "geniePlusSalesStartTime", "geniePlusBannerState", "homeTileInfo", "Lcom/disney/wdpro/recommender/services/model/HomeTileInfo;", "dynamicData", "", "Lcom/disney/wdpro/recommender/services/model/dynamic_data/RecommenderDynamicDataValue;", "recommendedActivities", "Lcom/disney/wdpro/recommender/services/model/ItineraryRecommendedActivityResponse;", "geniePlusReminderSection", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;", "itineraryAlerts", "Lcom/disney/wdpro/recommender/services/model/ItineraryAlertIndicator;", "filterPlansDate", "bundleBannerDisplay", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;", "premierPassBanners", "Lcom/disney/wdpro/recommender/services/model/PremierPassBannerResponse;", "bookingFlow", "<init>", "(ZLcom/disney/wdpro/recommender/services/model/V3Itinerary;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/OnboardedParty;Lcom/disney/wdpro/recommender/services/model/OnboardedParty;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/GuestType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/HomeTileInfo;Ljava/util/Map;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;Ljava/util/List;Ljava/lang/String;)V", "getHasOnboarded", "()Z", "getItinerary", "()Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "getGuests", "()Ljava/util/List;", "getMultivariateData", "()Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasGeniePlus", "getGeniePlusFeatures", "getEarliestOnboardedParty", "()Lcom/disney/wdpro/recommender/services/model/OnboardedParty;", "getMostRecentOnboardedParty", "getEarliestBookingTime", "()Ljava/lang/String;", "getMustDosSelected", "getInterestsSelected", "getHeightConsiderationsSelected", "getShowAccessibilitySelected", "getGuestType", "()Lcom/disney/wdpro/recommender/services/model/GuestType;", "getDineDaysRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEecDaysRemaining", "getHasEnteredPark", "getGeniePlusPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOnboardingErrorStates", "()Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "getGeniePlusSalesStartTime", "getGeniePlusBannerState", "getHomeTileInfo", "()Lcom/disney/wdpro/recommender/services/model/HomeTileInfo;", "getDynamicData", "()Ljava/util/Map;", "getRecommendedActivities", "getGeniePlusReminderSection", "()Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;", "getItineraryAlerts", "getFilterPlansDate", "getBundleBannerDisplay", "()Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;", "getPremierPassBanners", "getBookingFlow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "(ZLcom/disney/wdpro/recommender/services/model/V3Itinerary;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/OnboardedParty;Lcom/disney/wdpro/recommender/services/model/OnboardedParty;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/recommender/services/model/GuestType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/HomeTileInfo;Ljava/util/Map;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "equals", "other", "hashCode", "toString", "DynamicDataConstants", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V1ItineraryResponse {

    @Nullable
    private final String bookingFlow;

    @Nullable
    private final ItineraryLightningLaneBannerDisplayResponse bundleBannerDisplay;

    @Nullable
    private final Integer dineDaysRemaining;

    @Nullable
    private final Map<String, RecommenderDynamicDataValue> dynamicData;

    @Nullable
    private final String earliestBookingTime;

    @Nullable
    private final OnboardedParty earliestOnboardedParty;

    @Nullable
    private final Integer eecDaysRemaining;

    @Nullable
    private final String filterPlansDate;

    @Nullable
    private final String geniePlusBannerState;

    @Nullable
    private final List<String> geniePlusFeatures;

    @Nullable
    private final Float geniePlusPrice;

    @Nullable
    private final RecommenderGeniePlusPurchaseReminderSectionResponse geniePlusReminderSection;

    @Nullable
    private final String geniePlusSalesStartTime;

    @Nullable
    private final GuestType guestType;

    @Nullable
    private final List<V3LinkedGuest> guests;

    @Nullable
    private final Boolean hasEnteredPark;

    @Nullable
    private final Boolean hasGeniePlus;
    private final boolean hasOnboarded;

    @Nullable
    private final Boolean heightConsiderationsSelected;

    @Nullable
    private final HomeTileInfo homeTileInfo;

    @Nullable
    private final List<SelectedInterestOption> interestsSelected;

    @Nullable
    private final Boolean isParkHopEligible;

    @Nullable
    private final V3Itinerary itinerary;

    @Nullable
    private final List<ItineraryAlertIndicator> itineraryAlerts;

    @Nullable
    private final OnboardedParty mostRecentOnboardedParty;

    @Nullable
    private final MultivariateResponse multivariateData;

    @Nullable
    private final List<String> mustDosSelected;

    @Nullable
    private final V3OnboardingErrorStates onboardingErrorStates;

    @Nullable
    private final List<PremierPassBannerResponse> premierPassBanners;

    @Nullable
    private final List<ItineraryRecommendedActivityResponse> recommendedActivities;

    @Nullable
    private final Boolean showAccessibilitySelected;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse$DynamicDataConstants;", "", "<init>", "()V", DynamicDataConstants.RA_CARD_PARK_ID, "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class DynamicDataConstants {

        @NotNull
        public static final DynamicDataConstants INSTANCE = new DynamicDataConstants();

        @NotNull
        public static final String RA_CARD_PARK_ID = "RA_CARD_PARK_ID";

        private DynamicDataConstants() {
        }
    }

    public V1ItineraryResponse(boolean z, @Nullable V3Itinerary v3Itinerary, @Nullable List<V3LinkedGuest> list, @Nullable MultivariateResponse multivariateResponse, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable List<String> list2, @Nullable OnboardedParty onboardedParty, @Nullable OnboardedParty onboardedParty2, @Nullable String str, @Nullable List<String> list3, @Nullable List<SelectedInterestOption> list4, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable GuestType guestType, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool5, @Nullable Float f, @Nullable V3OnboardingErrorStates v3OnboardingErrorStates, @Nullable String str2, @Nullable String str3, @Nullable HomeTileInfo homeTileInfo, @Nullable Map<String, RecommenderDynamicDataValue> map, @Nullable List<ItineraryRecommendedActivityResponse> list5, @Nullable RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse, @Nullable List<ItineraryAlertIndicator> list6, @Nullable String str4, @Nullable ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse, @Nullable List<PremierPassBannerResponse> list7, @Nullable String str5) {
        this.hasOnboarded = z;
        this.itinerary = v3Itinerary;
        this.guests = list;
        this.multivariateData = multivariateResponse;
        this.isParkHopEligible = bool;
        this.hasGeniePlus = bool2;
        this.geniePlusFeatures = list2;
        this.earliestOnboardedParty = onboardedParty;
        this.mostRecentOnboardedParty = onboardedParty2;
        this.earliestBookingTime = str;
        this.mustDosSelected = list3;
        this.interestsSelected = list4;
        this.heightConsiderationsSelected = bool3;
        this.showAccessibilitySelected = bool4;
        this.guestType = guestType;
        this.dineDaysRemaining = num;
        this.eecDaysRemaining = num2;
        this.hasEnteredPark = bool5;
        this.geniePlusPrice = f;
        this.onboardingErrorStates = v3OnboardingErrorStates;
        this.geniePlusSalesStartTime = str2;
        this.geniePlusBannerState = str3;
        this.homeTileInfo = homeTileInfo;
        this.dynamicData = map;
        this.recommendedActivities = list5;
        this.geniePlusReminderSection = recommenderGeniePlusPurchaseReminderSectionResponse;
        this.itineraryAlerts = list6;
        this.filterPlansDate = str4;
        this.bundleBannerDisplay = itineraryLightningLaneBannerDisplayResponse;
        this.premierPassBanners = list7;
        this.bookingFlow = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V1ItineraryResponse copy$default(V1ItineraryResponse v1ItineraryResponse, boolean z, V3Itinerary v3Itinerary, List list, MultivariateResponse multivariateResponse, Boolean bool, Boolean bool2, List list2, OnboardedParty onboardedParty, OnboardedParty onboardedParty2, String str, List list3, List list4, Boolean bool3, Boolean bool4, GuestType guestType, Integer num, Integer num2, Boolean bool5, Float f, V3OnboardingErrorStates v3OnboardingErrorStates, String str2, String str3, HomeTileInfo homeTileInfo, Map map, List list5, RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse, List list6, String str4, ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse, List list7, String str5, int i, Object obj) {
        String str6;
        List list8;
        boolean z2 = (i & 1) != 0 ? v1ItineraryResponse.hasOnboarded : z;
        V3Itinerary v3Itinerary2 = (i & 2) != 0 ? v1ItineraryResponse.itinerary : v3Itinerary;
        List list9 = (i & 4) != 0 ? v1ItineraryResponse.guests : list;
        MultivariateResponse multivariateResponse2 = (i & 8) != 0 ? v1ItineraryResponse.multivariateData : multivariateResponse;
        Boolean bool6 = (i & 16) != 0 ? v1ItineraryResponse.isParkHopEligible : bool;
        Boolean bool7 = (i & 32) != 0 ? v1ItineraryResponse.hasGeniePlus : bool2;
        List list10 = (i & 64) != 0 ? v1ItineraryResponse.geniePlusFeatures : list2;
        OnboardedParty onboardedParty3 = (i & 128) != 0 ? v1ItineraryResponse.earliestOnboardedParty : onboardedParty;
        OnboardedParty onboardedParty4 = (i & 256) != 0 ? v1ItineraryResponse.mostRecentOnboardedParty : onboardedParty2;
        String str7 = (i & 512) != 0 ? v1ItineraryResponse.earliestBookingTime : str;
        List list11 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? v1ItineraryResponse.mustDosSelected : list3;
        List list12 = (i & 2048) != 0 ? v1ItineraryResponse.interestsSelected : list4;
        Boolean bool8 = (i & 4096) != 0 ? v1ItineraryResponse.heightConsiderationsSelected : bool3;
        Boolean bool9 = (i & 8192) != 0 ? v1ItineraryResponse.showAccessibilitySelected : bool4;
        boolean z3 = z2;
        GuestType guestType2 = (i & 16384) != 0 ? v1ItineraryResponse.guestType : guestType;
        Integer num3 = (i & 32768) != 0 ? v1ItineraryResponse.dineDaysRemaining : num;
        Integer num4 = (i & 65536) != 0 ? v1ItineraryResponse.eecDaysRemaining : num2;
        Boolean bool10 = (i & 131072) != 0 ? v1ItineraryResponse.hasEnteredPark : bool5;
        Float f2 = (i & 262144) != 0 ? v1ItineraryResponse.geniePlusPrice : f;
        V3OnboardingErrorStates v3OnboardingErrorStates2 = (i & 524288) != 0 ? v1ItineraryResponse.onboardingErrorStates : v3OnboardingErrorStates;
        String str8 = (i & 1048576) != 0 ? v1ItineraryResponse.geniePlusSalesStartTime : str2;
        String str9 = (i & 2097152) != 0 ? v1ItineraryResponse.geniePlusBannerState : str3;
        HomeTileInfo homeTileInfo2 = (i & 4194304) != 0 ? v1ItineraryResponse.homeTileInfo : homeTileInfo;
        Map map2 = (i & 8388608) != 0 ? v1ItineraryResponse.dynamicData : map;
        List list13 = (i & 16777216) != 0 ? v1ItineraryResponse.recommendedActivities : list5;
        RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse2 = (i & 33554432) != 0 ? v1ItineraryResponse.geniePlusReminderSection : recommenderGeniePlusPurchaseReminderSectionResponse;
        List list14 = (i & 67108864) != 0 ? v1ItineraryResponse.itineraryAlerts : list6;
        String str10 = (i & 134217728) != 0 ? v1ItineraryResponse.filterPlansDate : str4;
        ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse2 = (i & 268435456) != 0 ? v1ItineraryResponse.bundleBannerDisplay : itineraryLightningLaneBannerDisplayResponse;
        List list15 = (i & 536870912) != 0 ? v1ItineraryResponse.premierPassBanners : list7;
        if ((i & 1073741824) != 0) {
            list8 = list15;
            str6 = v1ItineraryResponse.bookingFlow;
        } else {
            str6 = str5;
            list8 = list15;
        }
        return v1ItineraryResponse.copy(z3, v3Itinerary2, list9, multivariateResponse2, bool6, bool7, list10, onboardedParty3, onboardedParty4, str7, list11, list12, bool8, bool9, guestType2, num3, num4, bool10, f2, v3OnboardingErrorStates2, str8, str9, homeTileInfo2, map2, list13, recommenderGeniePlusPurchaseReminderSectionResponse2, list14, str10, itineraryLightningLaneBannerDisplayResponse2, list8, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEarliestBookingTime() {
        return this.earliestBookingTime;
    }

    @Nullable
    public final List<String> component11() {
        return this.mustDosSelected;
    }

    @Nullable
    public final List<SelectedInterestOption> component12() {
        return this.interestsSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final GuestType getGuestType() {
        return this.guestType;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getDineDaysRemaining() {
        return this.dineDaysRemaining;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getEecDaysRemaining() {
        return this.eecDaysRemaining;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getHasEnteredPark() {
        return this.hasEnteredPark;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V3Itinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final V3OnboardingErrorStates getOnboardingErrorStates() {
        return this.onboardingErrorStates;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final HomeTileInfo getHomeTileInfo() {
        return this.homeTileInfo;
    }

    @Nullable
    public final Map<String, RecommenderDynamicDataValue> component24() {
        return this.dynamicData;
    }

    @Nullable
    public final List<ItineraryRecommendedActivityResponse> component25() {
        return this.recommendedActivities;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final RecommenderGeniePlusPurchaseReminderSectionResponse getGeniePlusReminderSection() {
        return this.geniePlusReminderSection;
    }

    @Nullable
    public final List<ItineraryAlertIndicator> component27() {
        return this.itineraryAlerts;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getFilterPlansDate() {
        return this.filterPlansDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final ItineraryLightningLaneBannerDisplayResponse getBundleBannerDisplay() {
        return this.bundleBannerDisplay;
    }

    @Nullable
    public final List<V3LinkedGuest> component3() {
        return this.guests;
    }

    @Nullable
    public final List<PremierPassBannerResponse> component30() {
        return this.premierPassBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getBookingFlow() {
        return this.bookingFlow;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MultivariateResponse getMultivariateData() {
        return this.multivariateData;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsParkHopEligible() {
        return this.isParkHopEligible;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    @Nullable
    public final List<String> component7() {
        return this.geniePlusFeatures;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OnboardedParty getEarliestOnboardedParty() {
        return this.earliestOnboardedParty;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OnboardedParty getMostRecentOnboardedParty() {
        return this.mostRecentOnboardedParty;
    }

    @NotNull
    public final V1ItineraryResponse copy(boolean hasOnboarded, @Nullable V3Itinerary itinerary, @Nullable List<V3LinkedGuest> guests, @Nullable MultivariateResponse multivariateData, @Nullable Boolean isParkHopEligible, @Nullable Boolean hasGeniePlus, @Nullable List<String> geniePlusFeatures, @Nullable OnboardedParty earliestOnboardedParty, @Nullable OnboardedParty mostRecentOnboardedParty, @Nullable String earliestBookingTime, @Nullable List<String> mustDosSelected, @Nullable List<SelectedInterestOption> interestsSelected, @Nullable Boolean heightConsiderationsSelected, @Nullable Boolean showAccessibilitySelected, @Nullable GuestType guestType, @Nullable Integer dineDaysRemaining, @Nullable Integer eecDaysRemaining, @Nullable Boolean hasEnteredPark, @Nullable Float geniePlusPrice, @Nullable V3OnboardingErrorStates onboardingErrorStates, @Nullable String geniePlusSalesStartTime, @Nullable String geniePlusBannerState, @Nullable HomeTileInfo homeTileInfo, @Nullable Map<String, RecommenderDynamicDataValue> dynamicData, @Nullable List<ItineraryRecommendedActivityResponse> recommendedActivities, @Nullable RecommenderGeniePlusPurchaseReminderSectionResponse geniePlusReminderSection, @Nullable List<ItineraryAlertIndicator> itineraryAlerts, @Nullable String filterPlansDate, @Nullable ItineraryLightningLaneBannerDisplayResponse bundleBannerDisplay, @Nullable List<PremierPassBannerResponse> premierPassBanners, @Nullable String bookingFlow) {
        return new V1ItineraryResponse(hasOnboarded, itinerary, guests, multivariateData, isParkHopEligible, hasGeniePlus, geniePlusFeatures, earliestOnboardedParty, mostRecentOnboardedParty, earliestBookingTime, mustDosSelected, interestsSelected, heightConsiderationsSelected, showAccessibilitySelected, guestType, dineDaysRemaining, eecDaysRemaining, hasEnteredPark, geniePlusPrice, onboardingErrorStates, geniePlusSalesStartTime, geniePlusBannerState, homeTileInfo, dynamicData, recommendedActivities, geniePlusReminderSection, itineraryAlerts, filterPlansDate, bundleBannerDisplay, premierPassBanners, bookingFlow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V1ItineraryResponse)) {
            return false;
        }
        V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) other;
        return this.hasOnboarded == v1ItineraryResponse.hasOnboarded && Intrinsics.areEqual(this.itinerary, v1ItineraryResponse.itinerary) && Intrinsics.areEqual(this.guests, v1ItineraryResponse.guests) && Intrinsics.areEqual(this.multivariateData, v1ItineraryResponse.multivariateData) && Intrinsics.areEqual(this.isParkHopEligible, v1ItineraryResponse.isParkHopEligible) && Intrinsics.areEqual(this.hasGeniePlus, v1ItineraryResponse.hasGeniePlus) && Intrinsics.areEqual(this.geniePlusFeatures, v1ItineraryResponse.geniePlusFeatures) && Intrinsics.areEqual(this.earliestOnboardedParty, v1ItineraryResponse.earliestOnboardedParty) && Intrinsics.areEqual(this.mostRecentOnboardedParty, v1ItineraryResponse.mostRecentOnboardedParty) && Intrinsics.areEqual(this.earliestBookingTime, v1ItineraryResponse.earliestBookingTime) && Intrinsics.areEqual(this.mustDosSelected, v1ItineraryResponse.mustDosSelected) && Intrinsics.areEqual(this.interestsSelected, v1ItineraryResponse.interestsSelected) && Intrinsics.areEqual(this.heightConsiderationsSelected, v1ItineraryResponse.heightConsiderationsSelected) && Intrinsics.areEqual(this.showAccessibilitySelected, v1ItineraryResponse.showAccessibilitySelected) && this.guestType == v1ItineraryResponse.guestType && Intrinsics.areEqual(this.dineDaysRemaining, v1ItineraryResponse.dineDaysRemaining) && Intrinsics.areEqual(this.eecDaysRemaining, v1ItineraryResponse.eecDaysRemaining) && Intrinsics.areEqual(this.hasEnteredPark, v1ItineraryResponse.hasEnteredPark) && Intrinsics.areEqual(this.geniePlusPrice, v1ItineraryResponse.geniePlusPrice) && Intrinsics.areEqual(this.onboardingErrorStates, v1ItineraryResponse.onboardingErrorStates) && Intrinsics.areEqual(this.geniePlusSalesStartTime, v1ItineraryResponse.geniePlusSalesStartTime) && Intrinsics.areEqual(this.geniePlusBannerState, v1ItineraryResponse.geniePlusBannerState) && Intrinsics.areEqual(this.homeTileInfo, v1ItineraryResponse.homeTileInfo) && Intrinsics.areEqual(this.dynamicData, v1ItineraryResponse.dynamicData) && Intrinsics.areEqual(this.recommendedActivities, v1ItineraryResponse.recommendedActivities) && Intrinsics.areEqual(this.geniePlusReminderSection, v1ItineraryResponse.geniePlusReminderSection) && Intrinsics.areEqual(this.itineraryAlerts, v1ItineraryResponse.itineraryAlerts) && Intrinsics.areEqual(this.filterPlansDate, v1ItineraryResponse.filterPlansDate) && Intrinsics.areEqual(this.bundleBannerDisplay, v1ItineraryResponse.bundleBannerDisplay) && Intrinsics.areEqual(this.premierPassBanners, v1ItineraryResponse.premierPassBanners) && Intrinsics.areEqual(this.bookingFlow, v1ItineraryResponse.bookingFlow);
    }

    @Nullable
    public final String getBookingFlow() {
        return this.bookingFlow;
    }

    @Nullable
    public final ItineraryLightningLaneBannerDisplayResponse getBundleBannerDisplay() {
        return this.bundleBannerDisplay;
    }

    @Nullable
    public final Integer getDineDaysRemaining() {
        return this.dineDaysRemaining;
    }

    @Nullable
    public final Map<String, RecommenderDynamicDataValue> getDynamicData() {
        return this.dynamicData;
    }

    @Nullable
    public final String getEarliestBookingTime() {
        return this.earliestBookingTime;
    }

    @Nullable
    public final OnboardedParty getEarliestOnboardedParty() {
        return this.earliestOnboardedParty;
    }

    @Nullable
    public final Integer getEecDaysRemaining() {
        return this.eecDaysRemaining;
    }

    @Nullable
    public final String getFilterPlansDate() {
        return this.filterPlansDate;
    }

    @Nullable
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    public final List<String> getGeniePlusFeatures() {
        return this.geniePlusFeatures;
    }

    @Nullable
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    @Nullable
    public final RecommenderGeniePlusPurchaseReminderSectionResponse getGeniePlusReminderSection() {
        return this.geniePlusReminderSection;
    }

    @Nullable
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @Nullable
    public final GuestType getGuestType() {
        return this.guestType;
    }

    @Nullable
    public final List<V3LinkedGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final Boolean getHasEnteredPark() {
        return this.hasEnteredPark;
    }

    @Nullable
    public final Boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    public final Boolean getHeightConsiderationsSelected() {
        return this.heightConsiderationsSelected;
    }

    @Nullable
    public final HomeTileInfo getHomeTileInfo() {
        return this.homeTileInfo;
    }

    @Nullable
    public final List<SelectedInterestOption> getInterestsSelected() {
        return this.interestsSelected;
    }

    @Nullable
    public final V3Itinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    public final List<ItineraryAlertIndicator> getItineraryAlerts() {
        return this.itineraryAlerts;
    }

    @Nullable
    public final OnboardedParty getMostRecentOnboardedParty() {
        return this.mostRecentOnboardedParty;
    }

    @Nullable
    public final MultivariateResponse getMultivariateData() {
        return this.multivariateData;
    }

    @Nullable
    public final List<String> getMustDosSelected() {
        return this.mustDosSelected;
    }

    @Nullable
    public final V3OnboardingErrorStates getOnboardingErrorStates() {
        return this.onboardingErrorStates;
    }

    @Nullable
    public final List<PremierPassBannerResponse> getPremierPassBanners() {
        return this.premierPassBanners;
    }

    @Nullable
    public final List<ItineraryRecommendedActivityResponse> getRecommendedActivities() {
        return this.recommendedActivities;
    }

    @Nullable
    public final Boolean getShowAccessibilitySelected() {
        return this.showAccessibilitySelected;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasOnboarded) * 31;
        V3Itinerary v3Itinerary = this.itinerary;
        int iHashCode2 = (iHashCode + (v3Itinerary == null ? 0 : v3Itinerary.hashCode())) * 31;
        List<V3LinkedGuest> list = this.guests;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        MultivariateResponse multivariateResponse = this.multivariateData;
        int iHashCode4 = (iHashCode3 + (multivariateResponse == null ? 0 : multivariateResponse.hashCode())) * 31;
        Boolean bool = this.isParkHopEligible;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasGeniePlus;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list2 = this.geniePlusFeatures;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        OnboardedParty onboardedParty = this.earliestOnboardedParty;
        int iHashCode8 = (iHashCode7 + (onboardedParty == null ? 0 : onboardedParty.hashCode())) * 31;
        OnboardedParty onboardedParty2 = this.mostRecentOnboardedParty;
        int iHashCode9 = (iHashCode8 + (onboardedParty2 == null ? 0 : onboardedParty2.hashCode())) * 31;
        String str = this.earliestBookingTime;
        int iHashCode10 = (iHashCode9 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list3 = this.mustDosSelected;
        int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<SelectedInterestOption> list4 = this.interestsSelected;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool3 = this.heightConsiderationsSelected;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.showAccessibilitySelected;
        int iHashCode14 = (iHashCode13 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        GuestType guestType = this.guestType;
        int iHashCode15 = (iHashCode14 + (guestType == null ? 0 : guestType.hashCode())) * 31;
        Integer num = this.dineDaysRemaining;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.eecDaysRemaining;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool5 = this.hasEnteredPark;
        int iHashCode18 = (iHashCode17 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Float f = this.geniePlusPrice;
        int iHashCode19 = (iHashCode18 + (f == null ? 0 : f.hashCode())) * 31;
        V3OnboardingErrorStates v3OnboardingErrorStates = this.onboardingErrorStates;
        int iHashCode20 = (iHashCode19 + (v3OnboardingErrorStates == null ? 0 : v3OnboardingErrorStates.hashCode())) * 31;
        String str2 = this.geniePlusSalesStartTime;
        int iHashCode21 = (iHashCode20 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.geniePlusBannerState;
        int iHashCode22 = (iHashCode21 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HomeTileInfo homeTileInfo = this.homeTileInfo;
        int iHashCode23 = (iHashCode22 + (homeTileInfo == null ? 0 : homeTileInfo.hashCode())) * 31;
        Map<String, RecommenderDynamicDataValue> map = this.dynamicData;
        int iHashCode24 = (iHashCode23 + (map == null ? 0 : map.hashCode())) * 31;
        List<ItineraryRecommendedActivityResponse> list5 = this.recommendedActivities;
        int iHashCode25 = (iHashCode24 + (list5 == null ? 0 : list5.hashCode())) * 31;
        RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse = this.geniePlusReminderSection;
        int iHashCode26 = (iHashCode25 + (recommenderGeniePlusPurchaseReminderSectionResponse == null ? 0 : recommenderGeniePlusPurchaseReminderSectionResponse.hashCode())) * 31;
        List<ItineraryAlertIndicator> list6 = this.itineraryAlerts;
        int iHashCode27 = (iHashCode26 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str4 = this.filterPlansDate;
        int iHashCode28 = (iHashCode27 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse = this.bundleBannerDisplay;
        int iHashCode29 = (iHashCode28 + (itineraryLightningLaneBannerDisplayResponse == null ? 0 : itineraryLightningLaneBannerDisplayResponse.hashCode())) * 31;
        List<PremierPassBannerResponse> list7 = this.premierPassBanners;
        int iHashCode30 = (iHashCode29 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str5 = this.bookingFlow;
        return iHashCode30 + (str5 != null ? str5.hashCode() : 0);
    }

    @Nullable
    public final Boolean isParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public String toString() {
        return "V1ItineraryResponse(hasOnboarded=" + this.hasOnboarded + ", itinerary=" + this.itinerary + ", guests=" + this.guests + ", multivariateData=" + this.multivariateData + ", isParkHopEligible=" + this.isParkHopEligible + ", hasGeniePlus=" + this.hasGeniePlus + ", geniePlusFeatures=" + this.geniePlusFeatures + ", earliestOnboardedParty=" + this.earliestOnboardedParty + ", mostRecentOnboardedParty=" + this.mostRecentOnboardedParty + ", earliestBookingTime=" + this.earliestBookingTime + ", mustDosSelected=" + this.mustDosSelected + ", interestsSelected=" + this.interestsSelected + ", heightConsiderationsSelected=" + this.heightConsiderationsSelected + ", showAccessibilitySelected=" + this.showAccessibilitySelected + ", guestType=" + this.guestType + ", dineDaysRemaining=" + this.dineDaysRemaining + ", eecDaysRemaining=" + this.eecDaysRemaining + ", hasEnteredPark=" + this.hasEnteredPark + ", geniePlusPrice=" + this.geniePlusPrice + ", onboardingErrorStates=" + this.onboardingErrorStates + ", geniePlusSalesStartTime=" + this.geniePlusSalesStartTime + ", geniePlusBannerState=" + this.geniePlusBannerState + ", homeTileInfo=" + this.homeTileInfo + ", dynamicData=" + this.dynamicData + ", recommendedActivities=" + this.recommendedActivities + ", geniePlusReminderSection=" + this.geniePlusReminderSection + ", itineraryAlerts=" + this.itineraryAlerts + ", filterPlansDate=" + this.filterPlansDate + ", bundleBannerDisplay=" + this.bundleBannerDisplay + ", premierPassBanners=" + this.premierPassBanners + ", bookingFlow=" + this.bookingFlow + ")";
    }

    public /* synthetic */ V1ItineraryResponse(boolean z, V3Itinerary v3Itinerary, List list, MultivariateResponse multivariateResponse, Boolean bool, Boolean bool2, List list2, OnboardedParty onboardedParty, OnboardedParty onboardedParty2, String str, List list3, List list4, Boolean bool3, Boolean bool4, GuestType guestType, Integer num, Integer num2, Boolean bool5, Float f, V3OnboardingErrorStates v3OnboardingErrorStates, String str2, String str3, HomeTileInfo homeTileInfo, Map map, List list5, RecommenderGeniePlusPurchaseReminderSectionResponse recommenderGeniePlusPurchaseReminderSectionResponse, List list6, String str4, ItineraryLightningLaneBannerDisplayResponse itineraryLightningLaneBannerDisplayResponse, List list7, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : v3Itinerary, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : multivariateResponse, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : onboardedParty, (i & 256) != 0 ? null : onboardedParty2, (i & 512) != 0 ? null : str, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : list3, (i & 2048) != 0 ? null : list4, (i & 4096) != 0 ? null : bool3, (i & 8192) != 0 ? null : bool4, (i & 16384) != 0 ? null : guestType, (i & 32768) != 0 ? null : num, (i & 65536) != 0 ? null : num2, (i & 131072) != 0 ? null : bool5, (i & 262144) != 0 ? null : f, (i & 524288) != 0 ? null : v3OnboardingErrorStates, (i & 1048576) != 0 ? null : str2, (i & 2097152) != 0 ? null : str3, (i & 4194304) != 0 ? null : homeTileInfo, (i & 8388608) != 0 ? null : map, (i & 16777216) != 0 ? null : list5, (i & 33554432) != 0 ? null : recommenderGeniePlusPurchaseReminderSectionResponse, (i & 67108864) != 0 ? null : list6, (i & 134217728) != 0 ? null : str4, (i & 268435456) != 0 ? null : itineraryLightningLaneBannerDisplayResponse, (i & 536870912) != 0 ? null : list7, (i & 1073741824) != 0 ? null : str5);
    }
}
