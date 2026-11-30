package com.disney.wdpro.recommender.services.genie_vas;

import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.services.EmptyResponse;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.recommender.services.RecommenderServiceApiImpl;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.di.GenieVASServiceHeaderProvider;
import com.disney.wdpro.recommender.services.model.EligibleDatesResponse;
import com.disney.wdpro.recommender.services.model.GetAlternateItineraryItemsResponse;
import com.disney.wdpro.recommender.services.model.GetDateAndParkResponse;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerRequestV3;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.GetPremierPassAvailabilityDatesResponse;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerRequest;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerResponse;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import com.disney.wdpro.recommender.services.model.SwapItineraryItemResponse;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3GetLinkedGuestsResponse;
import com.disney.wdpro.recommender.services.model.V3OnboardingErrorStates;
import com.disney.wdpro.recommender.services.model.V3OnboardingFlowResponse;
import com.disney.wdpro.recommender.services.model.V3PriorityExperiences;
import com.disney.wdpro.recommender.services.model.V3ValidatePartyResponse;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.services.utils.RecommenderServiceUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\f\u0012\u0004\u0012\u00028\u00000\u0015R\u00020\u0016\"\u0004\b\u0000\u0010\u0014*\f\u0012\u0004\u0012\u00028\u00000\u0015R\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001a\u001a\f\u0012\u0004\u0012\u00028\u00000\u0015R\u00020\u0016\"\u0004\b\u0000\u0010\u0014*\f\u0012\u0004\u0012\u00028\u00000\u0015R\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ;\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\u0006\u0010 \u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010&J;\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!2\u0006\u0010 \u001a\u00020\u00102\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010!H\u0016¢\u0006\u0004\b'\u0010(Jq\u00100\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100!2\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010!H\u0016¢\u0006\u0004\b0\u00101J¯\u0001\u0010=\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100!2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020!2\u0006\u00105\u001a\u0002042\b\u0010)\u001a\u0004\u0018\u00010\u00102\u000e\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010!2\u000e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010!2\b\u0010:\u001a\u0004\u0018\u00010-2\b\u0010;\u001a\u0004\u0018\u00010-2\b\u0010<\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-H\u0016¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u001cH\u0016¢\u0006\u0004\b@\u0010\u001fJ\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u001c2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bD\u0010EJ\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u001c2\u0006\u0010B\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u001c2\u0006\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bL\u0010MJ\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020K0\u001c2\u0006\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010MJ%\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u001c2\u0006\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bR\u0010SJ+\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u001c2\u0006\u0010J\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!H\u0016¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001cH\u0016¢\u0006\u0004\bX\u0010\u001fJ\u0015\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u001cH\u0016¢\u0006\u0004\bZ\u0010\u001fJE\u0010b\u001a\b\u0012\u0004\u0012\u00020a0\u001c2\b\u0010[\u001a\u0004\u0018\u00010\u00102\b\u0010\\\u001a\u0004\u0018\u00010\u00102\u0006\u0010]\u001a\u00020-2\b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010`\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\bb\u0010cJ%\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u0010SJc\u0010i\u001a\b\u0012\u0004\u0012\u00020h0\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\f\u0010e\u001a\b\u0012\u0004\u0012\u0002060!2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002080!2\u0006\u0010:\u001a\u00020-2\u0006\u0010;\u001a\u00020-2\u0006\u0010g\u001a\u0002042\b\u0010<\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bi\u0010jJW\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\u001c2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020!2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010]\u001a\u00020-2\b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010`\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\bl\u0010mJ\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u001c2\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\bo\u0010MJ\u0011\u0010p\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\bp\u0010qJ\u0011\u0010r\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\br\u0010qR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010sR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010uR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010vR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010wR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010x¨\u0006y"}, d2 = {"Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApiImpl;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "environment", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "recommenderSecretConfig", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "maParkAppConfiguration", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "headerProvider", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;)V", "", RecommenderServiceConstants.PARK_ID, "getParkIdNumber", "(Ljava/lang/String;)Ljava/lang/String;", "T", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "appendGenieVASHeaders", "(Lcom/disney/wdpro/httpclient/l$d;)Lcom/disney/wdpro/httpclient/l$d;", "secretConfig", "appendGenieVASMockDataIfEnabled", "(Lcom/disney/wdpro/httpclient/l$d;Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;)Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/EligibleDatesResponse;", "getEligibleDates", "()Lcom/disney/wdpro/httpclient/f0;", RecommenderServiceConstants.DATE, "", RecommenderServiceConstants.GUEST_AFFILIATIONS, RecommenderServiceConstants.REGION_IDS, "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "itinerary", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "homeTile", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", RecommenderServiceConstants.PRIMARY_GUEST_ID, RecommenderServiceConstants.GUEST_IDS, RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "", RecommenderServiceConstants.IS_PARK_OPEN, RecommenderServiceConstants.IS_PARK_CLOSE, "buildItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/Guest;", "guests", "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", RecommenderServiceConstants.ONBOARD_PARTY, "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "selectedPriorityExperiences", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "selectedInterests", RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, "editingPreferences", "buildRecommendations", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZ)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassAvailabilityDatesResponse;", "getPremierPassAvailability", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;", "homeBannerRequest", "Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerResponse;", "multiPassHomeBannerV3", "(Lcom/disney/wdpro/recommender/services/model/GetMultiPassHomeBannerRequestV3;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;", "Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerResponse;", "premierPassHomeBanner", "(Lcom/disney/wdpro/recommender/services/model/GetPremierPassHomeBannerRequest;)Lcom/disney/wdpro/httpclient/f0;", RecommenderServiceConstants.ITINERARY_ITEM_ID, "Lcom/disney/wdpro/recommender/services/EmptyResponse;", "removeItineraryItem", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "markRecommendationComplete", RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID, "Lcom/disney/wdpro/recommender/services/model/SwapItineraryItemResponse;", "swapItineraryItem", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetAlternateItineraryItemsResponse;", "getAlternateItineraryItems", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse;", "onboardingFlow", "Lcom/disney/wdpro/recommender/services/model/GetDateAndParkResponse;", "getDateAndPark", "selectedDate", "selectedParkId", RecommenderServiceConstants.IS_PARK_HOPPING, "", "selectedStartDateTime", "selectedEndDateTime", "Lcom/disney/wdpro/recommender/services/model/V3GetLinkedGuestsResponse;", "getLinkedGuests", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/V3PriorityExperiences;", "priorityExperiences", "priorityInterests", "onboardPartyRequest", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "priorityExperiencesSelection", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/Boolean;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/V3ValidatePartyResponse;", "validateParty", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;", "getParkHoppingHours", "noCache", "()Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "preload", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieVASServiceApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieVASServiceApiImpl.kt\ncom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApiImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,672:1\n37#2,2:673\n37#2,2:675\n1#3:677\n216#4,2:678\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieVASServiceApiImpl.kt\ncom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApiImpl\n*L\n232#1:673,2\n233#1:675,2\n647#1:678,2\n*E\n"})
public final class RecommenderGenieVASServiceApiImpl implements RecommenderGenieVASServiceApi {

    @NotNull
    private final IDateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderEnvironment environment;

    @NotNull
    private final MAHeaderProvider headerProvider;

    @NotNull
    private final MAParkAppConfiguration maParkAppConfiguration;

    @NotNull
    private final y oAuthApiClient;

    @NotNull
    private final RecommenderSecretConfig recommenderSecretConfig;

    @Inject
    public RecommenderGenieVASServiceApiImpl(@NotNull y yVar, @NotNull RecommenderEnvironment recommenderEnvironment, @NotNull RecommenderSecretConfig recommenderSecretConfig, @NotNull IDateTimeUtils iDateTimeUtils, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @GenieVASServiceHeaderProvider @NotNull MAHeaderProvider mAHeaderProvider) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(recommenderEnvironment, "environment");
        Intrinsics.checkNotNullParameter(recommenderSecretConfig, "recommenderSecretConfig");
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "maParkAppConfiguration");
        Intrinsics.checkNotNullParameter(mAHeaderProvider, "headerProvider");
        this.oAuthApiClient = yVar;
        this.environment = recommenderEnvironment;
        this.recommenderSecretConfig = recommenderSecretConfig;
        this.dateTimeUtils = iDateTimeUtils;
        this.maParkAppConfiguration = mAParkAppConfiguration;
        this.headerProvider = mAHeaderProvider;
    }

    private final <T> l.d<T> appendGenieVASHeaders(l.d<T> dVar) {
        for (Map.Entry entry : this.headerProvider.getMAHeaderMap().entrySet()) {
            dVar.t((String) entry.getKey(), (String) entry.getValue());
        }
        return dVar;
    }

    private final <T> l.d<T> appendGenieVASMockDataIfEnabled(l.d<T> dVar, RecommenderSecretConfig recommenderSecretConfig) {
        if (recommenderSecretConfig.getRecommenderGenieVASMockDataState() == f.b.ENABLED) {
            dVar.t(RecommenderServiceConstants.Header.GENIE_VAS_MOCK_DATA_KEY, RecommenderServiceConstants.Header.TRUE_VALUE);
            return dVar;
        }
        dVar.t(RecommenderServiceConstants.Header.GENIE_VAS_MOCK_DATA_KEY, RecommenderServiceConstants.Header.FALSE_VALUE);
        return dVar;
    }

    static /* synthetic */ l.d appendGenieVASMockDataIfEnabled$default(RecommenderGenieVASServiceApiImpl recommenderGenieVASServiceApiImpl, l.d dVar, RecommenderSecretConfig recommenderSecretConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderSecretConfig = recommenderGenieVASServiceApiImpl.recommenderSecretConfig;
        }
        return recommenderGenieVASServiceApiImpl.appendGenieVASMockDataIfEnabled(dVar, recommenderSecretConfig);
    }

    private final String getParkIdNumber(String parkId) {
        if (parkId != null) {
            return StringsKt.substringBefore$default(parkId, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V1ItineraryResponse> buildItinerary(@NotNull String parkId, @NotNull String primaryGuestId, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull String startTime, @NotNull String endTime, boolean isParkOpen, boolean isParkClose, @Nullable List<String> regionIds) throws IOException {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(primaryGuestId, RecommenderServiceConstants.PRIMARY_GUEST_ID);
        Intrinsics.checkNotNullParameter(guestAffiliations, RecommenderServiceConstants.GUEST_AFFILIATIONS);
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(startTime, RecommenderServiceConstants.START_TIME);
        Intrinsics.checkNotNullParameter(endTime, RecommenderServiceConstants.END_TIME);
        s.u(parkId, RecommenderServiceApiImpl.ERROR_PARK_ID_NULL, new Object[0]);
        s.u(primaryGuestId, RecommenderServiceApiImpl.ERROR_PRIMARY_GUEST_ID_NULL, new Object[0]);
        s.u(guestAffiliations, RecommenderServiceApiImpl.ERROR_GUEST_AFFILIATIONS_NULL, new Object[0]);
        s.u(guestIds, RecommenderServiceApiImpl.ERROR_GUESTS_IDS_NULL, new Object[0]);
        s.u(startTime, RecommenderServiceApiImpl.ERROR_START_TIME_NULL, new Object[0]);
        s.u(endTime, RecommenderServiceApiImpl.ERROR_END_TIME_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.PARK_ID, RecommenderServiceUtils.INSTANCE.getParkIdNumber(parkId));
        mapT.put(RecommenderServiceConstants.PRIMARY_GUEST_ID, primaryGuestId);
        mapT.put(RecommenderServiceConstants.START_DATE_TIME, startTime);
        mapT.put(RecommenderServiceConstants.END_DATE_TIME, endTime);
        mapT.put(RecommenderServiceConstants.GUEST_AFFILIATIONS, guestAffiliations);
        mapT.put(RecommenderServiceConstants.GUEST_IDS, guestIds);
        mapT.put(RecommenderServiceConstants.IS_PARK_OPEN, Boolean.valueOf(isParkOpen));
        mapT.put(RecommenderServiceConstants.IS_PARK_CLOSE, Boolean.valueOf(isParkClose));
        List<String> list = regionIds;
        if (list != null && !list.isEmpty()) {
            mapT.put(RecommenderServiceConstants.REGION_IDS, regionIds);
        }
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V1ItineraryResponse.class), (List) null, 1, (Object) null)).f(RecommenderServiceConstants.Path.PATH_GENIE_VAS_BUILD_ITINERARY).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V1ItineraryResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V1ItineraryResponse> buildRecommendations(@NotNull String parkId, @NotNull String date, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull List<Guest> guests, @NotNull OnboardPartyRequest onboardParty, @Nullable String primaryGuestId, @Nullable List<SelectedPreferenceOption> selectedPriorityExperiences, @Nullable List<SelectedInterestOption> selectedInterests, @Nullable Boolean heightConsiderationsSelected, @Nullable Boolean showAccessibilitySelected, @Nullable Boolean editingPreferences, boolean isParkOpen, boolean isParkClose) throws IOException {
        int i;
        SelectedPreferenceOption[] selectedPreferenceOptionArr;
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(guestAffiliations, RecommenderServiceConstants.GUEST_AFFILIATIONS);
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(onboardParty, RecommenderServiceConstants.ONBOARD_PARTY);
        s.u(parkId, RecommenderServiceApiImpl.ERROR_PARK_ID_NULL, new Object[0]);
        s.u(date, RecommenderServiceApiImpl.ERROR_DATE_NULL, new Object[0]);
        s.u(guestAffiliations, RecommenderServiceApiImpl.ERROR_GUEST_AFFILIATIONS_NULL, new Object[0]);
        s.u(guestIds, RecommenderServiceApiImpl.ERROR_GUESTS_IDS_NULL, new Object[0]);
        s.u(guests, RecommenderServiceApiImpl.ERROR_GUESTS_NULL, new Object[0]);
        h.a aVar = new h.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RecommenderServiceConstants.PARK_ID, RecommenderServiceUtils.INSTANCE.getParkIdNumber(parkId));
        linkedHashMap.put(RecommenderServiceConstants.DATE, date);
        linkedHashMap.put(RecommenderServiceConstants.GUEST_AFFILIATIONS, guestAffiliations);
        linkedHashMap.put(RecommenderServiceConstants.GUEST_IDS, guestIds);
        linkedHashMap.put("guests", guests);
        linkedHashMap.put(RecommenderServiceConstants.ONBOARD_PARTY, onboardParty);
        linkedHashMap.put(RecommenderServiceConstants.PRIMARY_GUEST_ID, primaryGuestId);
        if (selectedPriorityExperiences != null) {
            i = 0;
            selectedPreferenceOptionArr = (SelectedPreferenceOption[]) selectedPriorityExperiences.toArray(new SelectedPreferenceOption[0]);
        } else {
            i = 0;
            selectedPreferenceOptionArr = null;
        }
        linkedHashMap.put(RecommenderServiceConstants.MUST_DO_SELECTIONS, selectedPreferenceOptionArr);
        linkedHashMap.put(RecommenderServiceConstants.INTEREST_SELECTIONS, selectedInterests != null ? (SelectedInterestOption[]) selectedInterests.toArray(new SelectedInterestOption[i]) : null);
        linkedHashMap.put(RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, heightConsiderationsSelected);
        linkedHashMap.put(RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, showAccessibilitySelected);
        linkedHashMap.put(RecommenderServiceConstants.IS_PARK_OPEN, Boolean.valueOf(isParkOpen));
        linkedHashMap.put(RecommenderServiceConstants.IS_PARK_CLOSE, Boolean.valueOf(isParkClose));
        if (editingPreferences != null) {
            linkedHashMap.put(RecommenderServiceConstants.EDIT_MY_SELECTIONS, editingPreferences);
        }
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V1ItineraryResponse.class), (List) null, 1, (Object) null)).f(RecommenderServiceConstants.Path.PATH_GENIE_VAS_BUILD_RECOMMENDATIONS).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(linkedHashMap).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V1ItineraryResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<GetAlternateItineraryItemsResponse> getAlternateItineraryItems(@NotNull String itineraryItemId, @NotNull List<String> guestAffiliations) throws IOException {
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(guestAffiliations, RecommenderServiceConstants.GUEST_AFFILIATIONS);
        s.u(itineraryItemId, RecommenderServiceApiImpl.ERROR_ITINERARY_ITEM_ID_NULL, new Object[0]);
        s.u(guestAffiliations, RecommenderServiceApiImpl.ERROR_GUEST_AFFILIATIONS_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.ITINERARY_ITEM_ID, itineraryItemId);
        mapT.put(RecommenderServiceConstants.GUEST_AFFILIATIONS, guestAffiliations);
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), GetAlternateItineraryItemsResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_GET_ALTERNATE_ITINERARY_ITEMS_V1).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<GetAlternateItineraryItemsResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<GetDateAndParkResponse> getDateAndPark() throws IOException {
        h.a aVar = new h.a();
        l.d dVarT = y.a.d(this.oAuthApiClient.c(this.environment.getRecommenderGenieVasServiceUrl(), GetDateAndParkResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_GET_DATE_AND_PARK).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<GetDateAndParkResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<EligibleDatesResponse> getEligibleDates() throws IOException {
        h.a aVar = new h.a();
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), EligibleDatesResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_GET_ELIGIBLE_DATES).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<EligibleDatesResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V3GetLinkedGuestsResponse> getLinkedGuests(@Nullable String selectedDate, @Nullable String selectedParkId, boolean isParkHopping, @Nullable Long selectedStartDateTime, @Nullable Long selectedEndDateTime) throws IOException {
        h.a aVar = new h.a();
        Intrinsics.checkNotNull(selectedParkId);
        if (selectedParkId.length() <= 0) {
            throw new IllegalStateException(RecommenderServiceApiImpl.ERROR_PARK_ID_NULL_OR_EMPTY);
        }
        Intrinsics.checkNotNull(selectedDate);
        if (selectedDate.length() <= 0) {
            throw new IllegalStateException(RecommenderServiceApiImpl.ERROR_SELECTED_DATE_NULL_OR_EMPTY);
        }
        Date date = new Date(0L);
        Intrinsics.checkNotNull(selectedStartDateTime);
        if (selectedStartDateTime.longValue() <= date.getTime()) {
            throw new IllegalStateException(RecommenderServiceApiImpl.ERROR_SELECTED_START_DATE_NULL_OR_EPOCH_TIME);
        }
        Intrinsics.checkNotNull(selectedEndDateTime);
        if (selectedEndDateTime.longValue() <= date.getTime()) {
            throw new IllegalStateException(RecommenderServiceApiImpl.ERROR_SELECTED_END_DATE_NULL_OR_EPOCH_TIME);
        }
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.DATE, selectedDate);
        mapT.put(RecommenderServiceConstants.PARK_ID, getParkIdNumber(selectedParkId));
        mapT.put(RecommenderServiceConstants.IS_PARK_HOPPING, Boolean.valueOf(isParkHopping));
        TimeZone timeZone = TimeZone.getTimeZone(RecommenderServiceConstants.TIME_ZONE_ID_GMT);
        long jLongValue = selectedStartDateTime.longValue();
        IDateTimeUtils iDateTimeUtils = this.dateTimeUtils;
        Intrinsics.checkNotNull(timeZone);
        mapT.put(RecommenderServiceConstants.START_DATE_TIME, iDateTimeUtils.formatServerDate(jLongValue, RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, timeZone));
        mapT.put(RecommenderServiceConstants.END_DATE_TIME, this.dateTimeUtils.formatServerDate(selectedEndDateTime.longValue(), RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, timeZone));
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V3GetLinkedGuestsResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_GET_LINKED_GUESTS).y(aVar).p(mapT).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V3GetLinkedGuestsResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V4ParkHoppingHoursResponse> getParkHoppingHours(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        h.a aVar = new h.a();
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.DATE, date)});
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V4ParkHoppingHoursResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_GET_PARK_HOPPING_HOURS).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapMutableMapOf).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V4ParkHoppingHoursResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<GetPremierPassAvailabilityDatesResponse> getPremierPassAvailability() throws IOException {
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.c(this.environment.getRecommenderGenieVasServiceUrl(), GetPremierPassAvailabilityDatesResponse.class), (List) null, 1, (Object) null)).f(RecommenderServiceConstants.Path.PATH_GENIE_VAS_PREMIER_PASS_AVAILABILITY).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).y(new h.a()).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<GetPremierPassAvailabilityDatesResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V1ItineraryResponse> homeTile(@NotNull List<String> guestAffiliations, @NotNull String date, @Nullable List<String> regionIds) throws IOException {
        Intrinsics.checkNotNullParameter(guestAffiliations, RecommenderServiceConstants.GUEST_AFFILIATIONS);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        s.u(guestAffiliations, RecommenderServiceApiImpl.ERROR_GUEST_AFFILIATIONS_NULL, new Object[0]);
        s.u(date, RecommenderServiceApiImpl.ERROR_DATE_NULL, new Object[0]);
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.c(this.environment.getRecommenderGenieVasServiceUrl(), V1ItineraryResponse.class), (List) null, 1, (Object) null)).f(StringsKt.replace$default(RecommenderServiceConstants.Path.PATH_GENIE_VAS_HOME_TILE_V2, "{date}", date, false, 4, (Object) null)).u(RecommenderServiceConstants.GUEST_AFFILIATIONS, CollectionsKt.joinToString$default(guestAffiliations, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).y(new h.a()).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V1ItineraryResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V1ItineraryResponse> itinerary(@NotNull String date, @NotNull List<String> guestAffiliations, @Nullable List<String> regionIds) throws IOException {
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(guestAffiliations, RecommenderServiceConstants.GUEST_AFFILIATIONS);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.DATE, date);
        mapT.put(RecommenderServiceConstants.GUEST_AFFILIATIONS, guestAffiliations);
        List<String> list = regionIds;
        if (list != null && !list.isEmpty()) {
            mapT.put(RecommenderServiceConstants.REGION_IDS, regionIds);
        }
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V1ItineraryResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_GENIE_VAS_ITINERARY_V1).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V1ItineraryResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<EmptyResponse> markRecommendationComplete(@NotNull String itineraryItemId) throws IOException {
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.ITINERARY_ITEM_ID, itineraryItemId);
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), EmptyResponse.class), (List) null, 1, (Object) null)).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(RecommenderServiceConstants.Path.PATH_MARK_RECOMMENDATION_COMPLETE_V1).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<EmptyResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<GetMultiPassHomeBannerResponse> multiPassHomeBannerV3(@NotNull GetMultiPassHomeBannerRequestV3 homeBannerRequest) {
        Intrinsics.checkNotNullParameter(homeBannerRequest, "homeBannerRequest");
        h.a aVar = new h.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RecommenderServiceConstants.MULTI_PASSES, homeBannerRequest.getMultiPasses());
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), GetMultiPassHomeBannerResponse.class), (List) null, 1, (Object) null)).f(RecommenderServiceConstants.Path.PATH_GENIE_VAS_MULTI_PASS_HOME_BANNER).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(linkedHashMap).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<GetMultiPassHomeBannerResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Nullable
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieVASServiceApi m3noCache() {
        return null;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V3OnboardingFlowResponse> onboardingFlow() throws IOException {
        h.a aVar = new h.a();
        l.d dVarT = y.a.d(this.oAuthApiClient.c(this.environment.getRecommenderGenieVasServiceUrl(), V3OnboardingFlowResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_ONBOARDING_FLOW).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V3OnboardingFlowResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Nullable
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public RecommenderGenieVASServiceApi m4preload() {
        return null;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<GetPremierPassHomeBannerResponse> premierPassHomeBanner(@NotNull GetPremierPassHomeBannerRequest homeBannerRequest) {
        Intrinsics.checkNotNullParameter(homeBannerRequest, "homeBannerRequest");
        h.a aVar = new h.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RecommenderServiceConstants.PRODUCTS, homeBannerRequest.getProducts());
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), GetPremierPassHomeBannerResponse.class), (List) null, 1, (Object) null)).f(RecommenderServiceConstants.Path.PATH_GENIE_VAS_PREMIER_PASS_HOME_BANNER).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(linkedHashMap).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<GetPremierPassHomeBannerResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V3PriorityExperiences> priorityExperiences(@NotNull String parkId, @NotNull String date) throws IOException {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        s.u(parkId, RecommenderServiceApiImpl.ERROR_PARK_ID_NULL, new Object[0]);
        s.u(date, RecommenderServiceApiImpl.ERROR_DATE_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.PARK_ID, getParkIdNumber(parkId));
        mapT.put(RecommenderServiceConstants.DATE, date);
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V3PriorityExperiences.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_PRIORITY_EXPERIENCES).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V3PriorityExperiences> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V3OnboardingErrorStates> priorityExperiencesSelection(@NotNull String parkId, @NotNull String date, @NotNull List<SelectedPreferenceOption> priorityExperiences, @NotNull List<SelectedInterestOption> priorityInterests, boolean heightConsiderationsSelected, boolean showAccessibilitySelected, @NotNull OnboardPartyRequest onboardPartyRequest, @Nullable Boolean editingPreferences) throws IOException {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        Intrinsics.checkNotNullParameter(priorityInterests, "priorityInterests");
        Intrinsics.checkNotNullParameter(onboardPartyRequest, "onboardPartyRequest");
        s.u(parkId, RecommenderServiceApiImpl.ERROR_PARK_ID_NULL, new Object[0]);
        s.u(priorityExperiences, RecommenderServiceApiImpl.ERROR_PRIORITY_EXPERIENCES_NULL, new Object[0]);
        s.u(priorityInterests, RecommenderServiceApiImpl.ERROR_PRIORITY_INTERESTS_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.DATE, date);
        mapT.put(RecommenderServiceConstants.PARK_ID, getParkIdNumber(parkId));
        mapT.put(RecommenderServiceConstants.MUST_DO_SELECTIONS, priorityExperiences);
        mapT.put(RecommenderServiceConstants.INTEREST_SELECTIONS, priorityInterests);
        mapT.put(RecommenderServiceConstants.HEIGHT_CONSIDERATIONS_SELECTED, Boolean.valueOf(heightConsiderationsSelected));
        mapT.put(RecommenderServiceConstants.SHOW_ACCESSIBILITY_SELECTED, Boolean.valueOf(showAccessibilitySelected));
        mapT.put(RecommenderServiceConstants.ONBOARD_PARTY, onboardPartyRequest);
        if (editingPreferences != null) {
            mapT.put(RecommenderServiceConstants.EDIT_MY_SELECTIONS, editingPreferences);
        }
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V3OnboardingErrorStates.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_PRIORITY_EXPERIENCES_SELECTION).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V3OnboardingErrorStates> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<EmptyResponse> removeItineraryItem(@NotNull String itineraryItemId) throws IOException {
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        s.u(itineraryItemId, RecommenderServiceApiImpl.ERROR_ITINERARY_ITEM_ID_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.ITINERARY_ITEM_ID, itineraryItemId);
        l.d dVarM = appendGenieVASHeaders(y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), EmptyResponse.class), (List) null, 1, (Object) null)).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(RecommenderServiceConstants.Path.PATH_REMOVE_ITINERARY_ITEM_V1).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<EmptyResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<SwapItineraryItemResponse> swapItineraryItem(@NotNull String oldItineraryItemId, @NotNull String newItineraryItemId) throws IOException {
        Intrinsics.checkNotNullParameter(oldItineraryItemId, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(newItineraryItemId, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID);
        s.u(oldItineraryItemId, RecommenderServiceApiImpl.ERROR_OLD_ITINERARY_ITEM_ID_NULL, new Object[0]);
        s.u(newItineraryItemId, RecommenderServiceApiImpl.ERROR_NEW_ITINERARY_ITEM_ID_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, oldItineraryItemId);
        mapT.put(RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID, newItineraryItemId);
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), SwapItineraryItemResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_SWAP_ITINERARY_ITEM_V1).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<SwapItineraryItemResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi
    @NotNull
    public f0<V3ValidatePartyResponse> validateParty(@NotNull List<Guest> guests, @NotNull String date, @NotNull String parkId, @NotNull String primaryGuestId, boolean isParkHopping, @Nullable Long selectedStartDateTime, @Nullable Long selectedEndDateTime) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(primaryGuestId, RecommenderServiceConstants.PRIMARY_GUEST_ID);
        s.u(guests, RecommenderServiceApiImpl.ERROR_GUESTS_NULL, new Object[0]);
        s.u(date, RecommenderServiceApiImpl.ERROR_DATE_NULL, new Object[0]);
        s.u(parkId, RecommenderServiceApiImpl.ERROR_PARK_ID_NULL, new Object[0]);
        s.u(primaryGuestId, RecommenderServiceApiImpl.ERROR_PRIMARY_GUEST_ID_NULL, new Object[0]);
        h.a aVar = new h.a();
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("guests", guests), TuplesKt.to(RecommenderServiceConstants.DATE, date), TuplesKt.to(RecommenderServiceConstants.PARK_ID, parkId), TuplesKt.to(RecommenderServiceConstants.PRIMARY_GUEST_ID, primaryGuestId), TuplesKt.to(RecommenderServiceConstants.IS_PARK_HOPPING, Boolean.valueOf(isParkHopping))});
        TimeZone timeZone = TimeZone.getTimeZone(RecommenderServiceConstants.TIME_ZONE_ID_GMT);
        if (selectedStartDateTime != null) {
            long jLongValue = selectedStartDateTime.longValue();
            IDateTimeUtils iDateTimeUtils = this.dateTimeUtils;
            Intrinsics.checkNotNull(timeZone);
            mapMutableMapOf.put(RecommenderServiceConstants.START_DATE_TIME, iDateTimeUtils.formatServerDate(jLongValue, RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, timeZone));
        }
        if (selectedEndDateTime != null) {
            long jLongValue2 = selectedEndDateTime.longValue();
            IDateTimeUtils iDateTimeUtils2 = this.dateTimeUtils;
            Intrinsics.checkNotNull(timeZone);
            mapMutableMapOf.put(RecommenderServiceConstants.END_DATE_TIME, iDateTimeUtils2.formatServerDate(jLongValue2, RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, timeZone));
        }
        l.d dVarT = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderGenieVasServiceUrl(), V3ValidatePartyResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE);
        Intrinsics.checkNotNullExpressionValue(dVarT, "withHeader(...)");
        l.d dVarM = appendGenieVASHeaders(dVarT).f(RecommenderServiceConstants.Path.PATH_VALIDATE_PARTY).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapMutableMapOf).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<V3ValidatePartyResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
