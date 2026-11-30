package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiencesKt;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionClosedExperienceFacilityPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceEditPreferencesPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceNoExperiencesContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceServiceFailureContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceServiceFailureReloadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionTopPicksUnavailableContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.maps.OrionFlexModsModifySelectExperienceContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsModifyExperienceCardActionTitleClickedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsModifyExperienceCardActionViewDetailsContextMap;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BK\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u001e¢\u0006\u0004\b \u0010!JE\u0010+\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u000f¢\u0006\u0004\b-\u0010.J%\u00100\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u000f¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u001f¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\u00020\u001f2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107JA\u0010:\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b:\u0010;JE\u0010D\u001a\u00020\u001f2\b\u0010<\u001a\u0004\u0018\u00010\u000f2\b\u0010=\u001a\u0004\u0018\u00010\u000f2\u0006\u0010?\u001a\u00020>2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u00109\u001a\u0004\u0018\u00010\u000f2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJA\u0010F\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bF\u0010;J{\u0010U\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010I\u001a\u0004\u0018\u00010G2\u0006\u0010?\u001a\u00020>2\u0006\u0010K\u001a\u00020J2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u00152\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020M2\u0006\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020\u000f2\b\u0010R\u001a\u0004\u0018\u00010\u001e2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020&¢\u0006\u0004\bU\u0010VJq\u0010Y\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020W2\b\u0010I\u001a\u0004\u0018\u00010G2\u0006\u0010?\u001a\u00020>2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u00152\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020M2\u0006\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020\u000f2\b\u0010R\u001a\u0004\u0018\u00010\u001e2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020&¢\u0006\u0004\bY\u0010ZJg\u0010]\u001a\u00020\u001f2\u0006\u00105\u001a\u00020G2\u0006\u0010N\u001a\u00020M2\u0006\u0010\\\u001a\u00020[2\u0006\u0010X\u001a\u00020W2\u0006\u0010%\u001a\u00020\u000f2\b\u0010L\u001a\u0004\u0018\u00010\u00152\u0006\u0010O\u001a\u00020M2\u0006\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020&¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010_R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010`R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010cR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010dR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010eR\u0016\u0010f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceSListHelper;", "orionFlexModsModifyExperienceSListHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionStandbyTypeResolver", "", "callingClass", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceSListHelper;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, ServicesConstants.URL_PARAM_MENU_END_TIME, "originalOSID", "originalExperienceName", "facilityOSID", "facilityName", "getAnalyticsChangeDetailString", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/time/LocalDateTime;", "", "setPageLoadTime", "(Ljava/time/LocalDateTime;)V", "Ljava/time/LocalDate;", "searchDate", "searchResults", "parkName", "", "isOnboarded", "callingClassName", "pageVariant", "state", "trackStateNoExperienceScreenLoad", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionAvailabilityServiceErrorReload", "(Ljava/lang/String;)V", "alertMessage", "trackActionTopPicksUnavailable", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;)V", "trackStateEditPreferencesPressed", "()V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", "experience", "trackActionClosedExperienceClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;)V", "alertTitle", "location", "trackStateAvailabilityServiceError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "friendlyExperienceName", "oneSourceId", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "navData", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "originalPlanData", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "modificationExperiences", "trackStateModifySelectExperienceScreenLoad", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;)V", "trackStateReviewScreenLoad", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "currentExperience", "modificationExperience", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "orionFlexModificationType", "searchTime", "", "partySize", MooPath.PATH_PLACE_ORDER, "suborder", "section", "startDateTime", "bookedValue", "mustDo", "trackActionModFlexNewExperienceCtaClick", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Ljava/lang/String;Ljava/time/LocalTime;IIILjava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "standByWait", "trackActionModFlexViewDetailsCtaClick", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Ljava/lang/String;Ljava/time/LocalTime;IIILjava/lang/String;Ljava/time/LocalDateTime;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "trackActionExperienceHeaderClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;ILcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Ljava/lang/String;Ljava/time/LocalTime;IILjava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceSListHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "pageLoadTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,480:1\n1#2:481\n1563#3:482\n1634#3,3:483\n1563#3:486\n1634#3,3:487\n774#3:490\n865#3,2:491\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper\n*L\n183#1:482\n183#1:483,3\n197#1:486\n197#1:487,3\n212#1:490\n212#1:491,2\n*E\n"})
public final class OrionFlexModsModifyExperienceAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final String callingClass;

    @NotNull
    private final OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @NotNull
    private final OrionFlexModsModifyExperienceSListHelper orionFlexModsModifyExperienceSListHelper;

    @NotNull
    private final OrionStandbyTypeResolver orionStandbyTypeResolver;

    @NotNull
    private LocalDateTime pageLoadTime;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionFlexModsModifyExperienceAnalyticsHelper(@NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionFlexModsModifyExperienceSListHelper orionFlexModsModifyExperienceSListHelper, @NotNull k kVar, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @MACallingClass @NotNull String str, @NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        super(kVar);
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionFlexModsModifyExperienceSListHelper, "orionFlexModsModifyExperienceSListHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "orionStandbyTypeResolver");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "globalCtaAnalyticsHelper");
        this.productStringHelper = orionExperienceProductStringHelper;
        this.time = xVar;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.orionFlexModsModifyExperienceSListHelper = orionFlexModsModifyExperienceSListHelper;
        this.orionStandbyTypeResolver = orionStandbyTypeResolver;
        this.callingClass = str;
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
        this.pageLoadTime = TimeExtensionsKt.toLocalDateTime(xVar);
    }

    private final String getAnalyticsChangeDetailString(LocalTime startTime, LocalTime endTime, String originalOSID, String originalExperienceName, String facilityOSID, String facilityName) {
        String str;
        String str2;
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String strReplace = null;
        String strReplace2 = (startTime == null || (str2 = startTime.format(hourMinsAMPMPattern)) == null) ? null : new Regex("\\s").replace(str2, "");
        if (endTime != null && (str = endTime.format(hourMinsAMPMPattern)) != null) {
            strReplace = new Regex("\\s").replace(str, "");
        }
        return "Existing_" + originalOSID + "_" + originalExperienceName + "_" + strReplace2 + ":Select_" + facilityOSID + "_" + facilityName + "_" + strReplace;
    }

    public static /* synthetic */ void trackStateAvailabilityServiceError$default(OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        orionFlexModsModifyExperienceAnalyticsHelper.trackStateAvailabilityServiceError(str, str2, str3, str4, str5, str6);
    }

    public static /* synthetic */ void trackStateReviewScreenLoad$default(OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        orionFlexModsModifyExperienceAnalyticsHelper.trackStateReviewScreenLoad(str, str2, str3, str4, str5, str6);
    }

    public final void setPageLoadTime(@NotNull LocalDateTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.pageLoadTime = time;
    }

    public final void trackActionAvailabilityServiceErrorReload(@NotNull String pageVariant) {
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_AVAILABILITY_ERROR_RELOAD, new OrionExperienceServiceFailureReloadContextMap(pageVariant).build());
    }

    public final void trackActionClosedExperienceClicked(@NotNull OrionClosedFacility experience) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        String name = experience.getName();
        String id = experience.getId();
        String reason = experience.getReason();
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = reason.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_PRODUCT_DETAILS, new OrionClosedExperienceFacilityPressedContextMap(name, id, lowerCase).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:19:0x0079  */
    public final void trackActionExperienceHeaderClicked(@NotNull OrionModificationExperience experience, int partySize, @NotNull OrionFacilityInfo facilityInfo, @NotNull OrionStandbyWait standByWait, @NotNull String parkName, @Nullable LocalTime searchTime, int order, int suborder, @NotNull String section, @NotNull String bookedValue, boolean mustDo) throws NoWhenBranchMatchedException {
        MAAnalyticsSList.Companion.Type type;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(standByWait, "standByWait");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(bookedValue, "bookedValue");
        LocalDateTime localDateTimeOf = searchTime != null ? LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime) : null;
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        LocalDateTime localDateTime = localDateTimeOf;
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        if (standbyWait != null) {
            OrionStandbyTypeResolver.OrionStandbyType standbyState = this.orionStandbyTypeResolver.getStandbyState(standbyWait);
            if (standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) {
                type = MAAnalyticsSList.Companion.Type.ATTR;
            } else {
                if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
                    throw new NoWhenBranchMatchedException();
                }
                type = MAAnalyticsSList.Companion.Type.ENT;
            }
            if (type == null) {
                type = MAAnalyticsSList.Companion.Type.LL;
            }
        } else {
            type = MAAnalyticsSList.Companion.Type.LL;
        }
        MAAnalyticsSList.Companion.Type type2 = type;
        OrionFlex flexProduct = experience.getFlexProduct();
        String strValueOf = flexProduct != null ? String.valueOf(this.productStringHelper.getFlexEvents(flexProduct)) : null;
        String string = this.orionFlexModsModifyExperienceSListHelper.getSListExperienceCard(order, suborder, section, standByWait.getWaitTime() != null ? String.valueOf(standByWait.getWaitTime()) : "", mustDo, bookedValue, experience.getId(), type2, partySize, mAAnalyticsSearchDataCreate$default).toString();
        String name = experience.getName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_BOOKED_EXPERIENCE_CARD_CLICK, new OrionFlexModsModifyExperienceCardActionTitleClickedContextMap(name, experience.getId(), mAAnalyticsSearchDataCreate$default.getSearchWindowDays(), str, getDurationInMinutesFrom(localDateTime, this.pageLoadTime), searchTime != null ? searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern()) : null, parkName, String.valueOf(partySize), strValueOf, string).build());
    }

    public final void trackActionModFlexNewExperienceCtaClick(@Nullable OrionModificationExperience currentExperience, @Nullable OrionModificationExperience modificationExperience, @NotNull OrionFlexModsModifyExperienceNavData navData, @NotNull OrionFlexModificationType orionFlexModificationType, @NotNull String parkName, @NotNull LocalTime searchTime, int partySize, int order, int suborder, @NotNull String section, @Nullable LocalDateTime startDateTime, @NotNull String bookedValue, boolean mustDo) {
        String id;
        String name;
        String id2;
        LocalTime localTime;
        String str;
        String str2;
        String name2;
        OrionExperience orionExperience;
        OrionFlex flexProduct;
        String id3;
        String name3;
        OrionFlex flexProduct2;
        OrionFlex flexProduct3;
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(orionFlexModificationType, "orionFlexModificationType");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(bookedValue, "bookedValue");
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        LocalTime nextAvailableTime = null;
        String flexProductString = (modificationExperience == null || (flexProduct3 = modificationExperience.getFlexProduct()) == null) ? null : this.productStringHelper.getFlexProductString(flexProduct3, navData.getFacilityInfo(), Integer.valueOf(partySize), modificationExperience.getId());
        String strValueOf = (modificationExperience == null || (flexProduct2 = modificationExperience.getFlexProduct()) == null) ? null : String.valueOf(this.productStringHelper.getFlexEvents(flexProduct2));
        OrionFlexModsModifyExperienceSListHelper orionFlexModsModifyExperienceSListHelper = this.orionFlexModsModifyExperienceSListHelper;
        LocalTime localTime2 = localDateTimeOf.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime2, "toLocalTime(...)");
        String string = orionFlexModsModifyExperienceSListHelper.getFlexList(order, suborder, section, localTime2, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), partySize, String.valueOf(modificationExperience != null ? modificationExperience.getId() : null), bookedValue, mustDo).toString();
        String str3 = (modificationExperience == null || (name3 = modificationExperience.getName()) == null) ? "" : name3;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str4 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str5 = searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        String durationInMinutesFrom = getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime);
        String str6 = (modificationExperience == null || (id3 = modificationExperience.getId()) == null) ? "" : id3;
        String str7 = orionFlexModificationType.name().equals(CreateFlexModificationOfferRequestBody.ModificationType.EXPERIENCE.toString()) ? OrionReviewAnalyticsConstants.LINK_TYPE_SWAP_EXPERIENCE_MODS : OrionReviewAnalyticsConstants.LINK_TYPE_SWAP_TIME_MODS;
        LocalTime localTime3 = startDateTime != null ? startDateTime.toLocalTime() : null;
        if (modificationExperience != null && (orionExperience = OrionModificationExperiencesKt.toOrionExperience(modificationExperience)) != null && (flexProduct = orionExperience.getFlexProduct()) != null) {
            nextAvailableTime = flexProduct.getNextAvailableTime();
        }
        if (currentExperience == null || (id = currentExperience.getId()) == null) {
            id = "";
        }
        if (currentExperience == null || (name = currentExperience.getName()) == null) {
            name = "";
        }
        if (modificationExperience == null || (id2 = modificationExperience.getId()) == null) {
            id2 = "";
        }
        if (modificationExperience == null || (name2 = modificationExperience.getName()) == null) {
            localTime = nextAvailableTime;
            String str8 = id2;
            str = "";
            str2 = str8;
        } else {
            localTime = nextAvailableTime;
            str2 = id2;
            str = name2;
        }
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_BOOKED_EXPERIENCE_CARD_CLICK, new OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap(str7, str3, str6, getAnalyticsChangeDetailString(localTime3, localTime, id, name, str2, str), searchWindowDays, str4, durationInMinutesFrom, str5, parkName, String.valueOf(partySize), string, flexProductString, strValueOf).build());
    }

    public final void trackActionModFlexViewDetailsCtaClick(@NotNull OrionStandbyWait standByWait, @Nullable OrionModificationExperience modificationExperience, @NotNull OrionFlexModsModifyExperienceNavData navData, @NotNull String parkName, @NotNull LocalTime searchTime, int partySize, int order, int suborder, @NotNull String section, @Nullable LocalDateTime startDateTime, @NotNull String bookedValue, boolean mustDo) {
        int i;
        String standByProductString;
        String id;
        String strValueOf;
        String id2;
        String name;
        OrionFlex flexProduct;
        Intrinsics.checkNotNullParameter(standByWait, "standByWait");
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(bookedValue, "bookedValue");
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        if (modificationExperience == null || modificationExperience.getFlexProduct() == null) {
            i = partySize;
            standByProductString = null;
        } else {
            i = partySize;
            standByProductString = this.productStringHelper.getStandByProductString(standByWait, navData.getFacilityInfo(), i, modificationExperience.getId());
        }
        String waitTime = standByWait.getWaitTime() != null ? standByWait.getWaitTime() : "";
        if (modificationExperience == null || (flexProduct = modificationExperience.getFlexProduct()) == null) {
            id = null;
            strValueOf = null;
        } else {
            strValueOf = String.valueOf(this.productStringHelper.getFlexEvents(flexProduct));
            id = null;
        }
        OrionFlexModsModifyExperienceSListHelper orionFlexModsModifyExperienceSListHelper = this.orionFlexModsModifyExperienceSListHelper;
        if (modificationExperience != null) {
            id = modificationExperience.getId();
        }
        String strValueOf2 = String.valueOf(id);
        String durationInMinutesFrom = getDurationInMinutesFrom(startDateTime, this.pageLoadTime);
        String strValueOf3 = String.valueOf(waitTime);
        LocalTime localTime = localDateTimeOf.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        String string = orionFlexModsModifyExperienceSListHelper.getSListViewDetails(standByWait, order, suborder, section, strValueOf3, durationInMinutesFrom, i, strValueOf2, bookedValue, mustDo, localTime).toString();
        String str = (modificationExperience == null || (name = modificationExperience.getName()) == null) ? "" : name;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str2 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str3 = searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_BOOKED_EXPERIENCE_CARD_CLICK, new OrionFlexModsModifyExperienceCardActionViewDetailsContextMap(str, (modificationExperience == null || (id2 = modificationExperience.getId()) == null) ? "" : id2, searchWindowDays, str2, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), str3, parkName, String.valueOf(partySize), standByProductString, strValueOf, string).build());
    }

    public final void trackActionTopPicksUnavailable(@NotNull String parkName, @NotNull LocalDate searchDate, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionCommonAnalyticsConstants.ACTION_TIP_BOARD_USER_ALERT, new OrionTopPicksUnavailableContextMap(parkName, str, OrionExperienceAnalyticsConstants.VALUE_NO_PREFERRED_EXPERIENCES, alertMessage).build());
    }

    public final void trackStateAvailabilityServiceError(@NotNull String callingClassName, @NotNull String alertMessage, @NotNull String alertTitle, @NotNull String pageVariant, @NotNull String state, @Nullable String location) {
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(state, "state");
        getAnalyticsHelper().d(state, callingClassName, new OrionExperienceServiceFailureContextMap(pageVariant, alertMessage, alertTitle, location).build());
    }

    public final void trackStateEditPreferencesPressed() {
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_EDIT_PREFERENCES, new OrionExperienceEditPreferencesPressedContextMap().build());
    }

    public final void trackStateModifySelectExperienceScreenLoad(@Nullable String friendlyExperienceName, @Nullable String oneSourceId, @NotNull OrionFlexModsModifyExperienceNavData navData, @Nullable MAItinerary.MAEntitlementPlan originalPlanData, @Nullable String location, @NotNull OrionModificationExperiences modificationExperiences) {
        List guests;
        LocalDateTime startDateTime;
        List guests2;
        List guests3;
        LocalDateTime startDateTime2;
        LocalDateTime startDateTime3;
        LocalDateTime startDateTime4;
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(modificationExperiences, "modificationExperiences");
        String strValueOf = null;
        String durationInMinutesFrom = (originalPlanData == null || (startDateTime4 = originalPlanData.getStartDateTime()) == null) ? null : getDurationInMinutesFrom(LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), startDateTime4.toLocalTime()), this.pageLoadTime);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, (originalPlanData == null || (startDateTime3 = originalPlanData.getStartDateTime()) == null) ? null : TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(startDateTime3.getMinute()), (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        String sListForFlexModsSelectExperiencePageLoad = this.orionFlexModsModifyExperienceSListHelper.getSListForFlexModsSelectExperiencePageLoad(oneSourceId, (originalPlanData == null || (startDateTime2 = originalPlanData.getStartDateTime()) == null) ? null : startDateTime2.toLocalTime(), durationInMinutesFrom, modificationExperiences, this.pageLoadTime);
        List<OrionModificationExperience> experiences = modificationExperiences.getExperiences();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(experiences, 10));
        for (OrionModificationExperience orionModificationExperience : experiences) {
            arrayList.add((originalPlanData == null || (guests3 = originalPlanData.getGuests()) == null) ? null : this.productStringHelper.getAvailableModifyExperienceProductString(orionModificationExperience, new OrionFacilityInfo(orionModificationExperience.getId(), orionModificationExperience.getType(), navData.getFacilityInfo().getPreferenceStatus()), guests3.size()));
        }
        List<OrionModificationExperience> preferredExperiences = modificationExperiences.getPreferredExperiences();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferredExperiences, 10));
        for (OrionModificationExperience orionModificationExperience2 : preferredExperiences) {
            arrayList2.add((originalPlanData == null || (guests2 = originalPlanData.getGuests()) == null) ? null : this.productStringHelper.getAvailableModifyExperienceProductString(orionModificationExperience2, new OrionFacilityInfo(orionModificationExperience2.getId(), orionModificationExperience2.getType(), navData.getFacilityInfo().getPreferenceStatus()), guests2.size()));
        }
        List listPlus = CollectionsKt.plus(arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listPlus) {
            if (String.valueOf((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = (originalPlanData == null || (startDateTime = originalPlanData.getStartDateTime()) == null) ? null : startDateTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String strValueOf2 = navData.getOrionFlex() != null ? String.valueOf(this.productStringHelper.getFlexEvents(navData.getOrionFlex())) : null;
        if (originalPlanData != null && (guests = originalPlanData.getGuests()) != null) {
            strValueOf = String.valueOf(guests.size());
        }
        getAnalyticsHelper().d(OrionFlexModsModifyExperienceAnalyticsConstants.GENIE_PLUS_MODIFY_SELECT_EXPERIENCE, this.callingClass, new OrionFlexModsModifySelectExperienceContextMap(friendlyExperienceName, oneSourceId, navData, str, str2, durationInMinutesFrom, searchWindowDays, location, strJoinToString$default, strValueOf2, strValueOf, sListForFlexModsSelectExperiencePageLoad).build());
    }

    public final void trackStateNoExperienceScreenLoad(@NotNull LocalDate searchDate, @NotNull String searchResults, @NotNull String parkName, boolean isOnboarded, @NotNull String callingClassName, @NotNull String pageVariant, @NotNull String state) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(state, "state");
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(state, callingClassName, new OrionExperienceNoExperiencesContextMap(str, "0", getAnalyticsOnboardingStatus(isOnboarded), parkName, searchResults, String.valueOf(Period.between(TimeExtensionsKt.toLocalDate(this.time), searchDate).getDays()), pageVariant).build());
    }

    public final void trackStateReviewScreenLoad(@NotNull String callingClassName, @NotNull String alertMessage, @NotNull String alertTitle, @NotNull String pageVariant, @NotNull String state, @Nullable String location) {
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(state, "state");
        getAnalyticsHelper().d(state, callingClassName, new OrionExperienceServiceFailureContextMap(pageVariant, alertMessage, alertTitle, location).build());
    }
}
