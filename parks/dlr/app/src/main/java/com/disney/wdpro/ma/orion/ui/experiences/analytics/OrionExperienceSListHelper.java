package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiencesKt;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionFlexExperienceToBrcTitleMapper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0001\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JY\u0010\u001f\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u0013*\u0004\u0018\u00010!2\u0006\u0010\u0007\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b&\u0010'JI\u00101\u001a\u0002002\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u00102J'\u00104\u001a\u0002002\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u000207*\u0002062\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u000207*\u0002062\b\u0010:\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b;\u00109JS\u0010@\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001d¢\u0006\u0004\b@\u0010AJE\u0010D\u001a\u0002002\u0006\u0010C\u001a\u00020B2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\bD\u0010EJ]\u0010L\u001a\u0002002\u0006\u0010G\u001a\u00020F2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010H\u001a\u00020!2\u0006\u0010I\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020\u0013¢\u0006\u0004\bL\u0010MJg\u0010Q\u001a\u0002002\u0006\u0010N\u001a\u00020.2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010H\u001a\u00020!2\u0006\u0010I\u001a\u00020\u00132\b\u0010P\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u0013¢\u0006\u0004\bQ\u0010RJU\u0010T\u001a\u0002002\u0006\u0010S\u001a\u00020(2\u0006\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u0013¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020\u00132\u0006\u0010V\u001a\u00020.¢\u0006\u0004\bW\u0010XR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010Y\u001a\u0004\bZ\u0010[R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010_\u001a\u0004\b`\u0010aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010c¨\u0006d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionStandbyTypeResolver", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "brcTitleMapper", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;)V", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", OrionDeepLinkConstants.PAM_EXPERIENCES, "", "startIndex", "", "section", "getSListsForClosedExperiences", "(Ljava/util/List;ILjava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;", "preferenceStatus", "partySize", "Ljava/time/LocalDateTime;", "pageLoadTime", "", "brcSegmentsTitleMap", "getSListsForExperiences", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;ILjava/lang/String;ILjava/time/LocalDateTime;Ljava/util/Map;)Ljava/lang/String;", "Ljava/time/LocalTime;", "getDurationInMinutesFrom", "(Ljava/time/LocalTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "waitTime", "nextShowTime", "getTimeWindow", "(Ljava/lang/String;Ljava/time/LocalTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "standbyWait", MooPath.PATH_PLACE_ORDER, "suborder", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "booked", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "getExperienceHeaderSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;IILjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;ZI)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "oneSourceId", "getClosedExperienceSList", "(ILjava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Builder;", "", "withWaitTime", "(Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Builder;Ljava/lang/String;)V", "timeWindow", "withTimeWindow", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "preferredSection", "regularSection", "closedSection", "getSListsForOrionExperiences", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/time/LocalDateTime;Ljava/util/Map;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "getVirtualQueueJoinPressedSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;Ljava/lang/String;I)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "flex", "searchTime", "searchWindow", "isReturnTimeDisplayed", "moduleTitle", "getGenieTileCTAPressedSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;IILjava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IZLjava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "preExistingPlan", OrionCommonAnalyticsConstants.KEY_STATUS, "price", "getEAPurchasePressedSList", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IILjava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "sb", "getStandByViewDetailsPressedSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "isLightningLaneEnabled", "getSList2ValueForLightningLane", "(Z)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "getAnalyticsSearchDataFactory", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceSListHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceSListHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n774#2:488\n865#2,2:489\n1573#2:491\n1604#2,4:492\n1573#2:496\n1604#2,3:497\n1607#2:501\n1#3:500\n*S KotlinDebug\n*F\n+ 1 OrionExperienceSListHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper\n*L\n80#1:488\n80#1:489,2\n89#1:491\n89#1:492,4\n107#1:496\n107#1:497,3\n107#1:501\n*E\n"})
public final class OrionExperienceSListHelper implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final OrionFlexExperienceToBrcTitleMapper brcTitleMapper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionStandbyTypeResolver orionStandbyTypeResolver;

    @NotNull
    private final x time;

    @Inject
    public OrionExperienceSListHelper(@NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull o oVar, @NotNull x xVar, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @NotNull OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper) {
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "orionStandbyTypeResolver");
        Intrinsics.checkNotNullParameter(orionFlexExperienceToBrcTitleMapper, "brcTitleMapper");
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.crashHelper = oVar;
        this.time = xVar;
        this.orionStandbyTypeResolver = orionStandbyTypeResolver;
        this.brcTitleMapper = orionFlexExperienceToBrcTitleMapper;
    }

    private final MAAnalyticsSList getClosedExperienceSList(int order, String section, String oneSourceId) {
        return new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).section(section).booked("Closed").type(MAAnalyticsSList.Companion.Type.ATTR_ENT).oneSourceId(oneSourceId).build();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    private final MAAnalyticsSList getExperienceHeaderSList(OrionStandbyWait standbyWait, int order, int suborder, String section, OrionFacilityInfo facilityInfo, boolean booked, int partySize) throws NoWhenBranchMatchedException {
        MAAnalyticsSList.Companion.Type type;
        String str;
        String waitTime;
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
                type = MAAnalyticsSList.Companion.Type.ATTR_ENT;
            }
        } else {
            type = MAAnalyticsSList.Companion.Type.ATTR_ENT;
        }
        MAAnalyticsSList.Builder builderMustDo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(facilityInfo.isPreferred());
        if (booked) {
            str = "Y";
        } else {
            if (booked) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderOneSourceId = builderMustDo.booked(str).type(type).oneSourceId(facilityInfo.getId());
        if (standbyWait == null || (waitTime = standbyWait.getWaitTime()) == null) {
            waitTime = "";
        }
        return builderOneSourceId.waitTime(waitTime).partyMakeup(String.valueOf(partySize)).build();
    }

    private final String getSListsForClosedExperiences(List<OrionClosedFacility> experiences, int startIndex, String section) {
        List<OrionClosedFacility> list = experiences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(getClosedExperienceSList(i + startIndex, section, ((OrionClosedFacility) obj).getId()).toString());
            i = i2;
        }
        return ListExtensionsKt.joinWithCommas(arrayList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    private final String getSListsForExperiences(List<OrionExperience> experiences, OrionFacilityInfo.PreferenceStatus preferenceStatus, int startIndex, String section, int partySize, LocalDateTime pageLoadTime, Map<String, String> brcSegmentsTitleMap) throws NoWhenBranchMatchedException {
        int i;
        ArrayList arrayList;
        Long longOrNull;
        LocalTime nextAvailableTime;
        LocalTime availableTime;
        LocalDateTime localDateTime;
        Long longOrNull2;
        List<OrionExperience> list = experiences;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionExperience orionExperience = (OrionExperience) obj;
            ArrayList arrayList3 = new ArrayList();
            OrionFacilityInfo orionFacilityInfo = new OrionFacilityInfo(orionExperience.getId(), orionExperience.getType(), preferenceStatus);
            int i4 = startIndex + i2;
            MAAnalyticsSList experienceHeaderSList = getExperienceHeaderSList(orionExperience.getStandbyWait(), i4, 1, section, orionFacilityInfo, OrionExperiencesKt.isBooked(orionExperience), partySize);
            OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
            arrayList3.add(experienceHeaderSList.toString());
            String map = this.brcTitleMapper.map(orionExperience.getFlexProduct(), brcSegmentsTitleMap);
            OrionStandbyWait standbyWait = orionExperience.getStandbyWait();
            LocalTime localTime = null;
            int i5 = i4;
            if (standbyWait == null) {
                i = 2;
            } else {
                String waitTime = standbyWait.getWaitTime();
                if (waitTime == null || waitTime.length() == 0) {
                    localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
                } else {
                    String waitTime2 = standbyWait.getWaitTime();
                    localDateTime = (waitTime2 == null || (longOrNull2 = StringsKt.toLongOrNull(waitTime2)) == null) ? null : TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull2.longValue());
                }
                if (localDateTime != null) {
                    String timeWindow = getTimeWindow(standbyWait.getWaitTime(), standbyWait.getNextShowTime(), pageLoadTime);
                    arrayList3.add(getStandByViewDetailsPressedSList(standbyWait, orionFacilityInfo2, i5, 2, section, timeWindow, timeWindow, partySize, map).toString());
                    i = 3;
                } else {
                    i = 2;
                }
            }
            int i6 = i;
            OrionExpeditedAccess expeditedAccess = orionExperience.getExpeditedAccess();
            if (expeditedAccess == null || (availableTime = expeditedAccess.getAvailableTime()) == null) {
                arrayList = arrayList3;
            } else {
                arrayList = arrayList3;
                MAAnalyticsSList eAPurchasePressedSList = getEAPurchasePressedSList(expeditedAccess.getPreExistingPlan(), expeditedAccess.getStatusInfo().getStatus(), orionFacilityInfo2, i5, i6, section, availableTime, getDurationInMinutesFrom(availableTime, pageLoadTime), expeditedAccess.getPrice(), partySize, map);
                orionFacilityInfo2 = orionFacilityInfo2;
                map = map;
                arrayList.add(eAPurchasePressedSList.toString());
                i6++;
            }
            int i7 = i6;
            OrionFlex flexProduct = orionExperience.getFlexProduct();
            if (flexProduct != null && (nextAvailableTime = flexProduct.getNextAvailableTime()) != null) {
                String durationInMinutesFrom = getDurationInMinutesFrom(nextAvailableTime, pageLoadTime);
                String displayNextAvailableTime = flexProduct.getDisplayNextAvailableTime();
                i5 = i5;
                arrayList.add(getGenieTileCTAPressedSList(flexProduct, i5, i7, section, nextAvailableTime, durationInMinutesFrom, orionFacilityInfo2, partySize, !(displayNextAvailableTime == null || displayNextAvailableTime.length() == 0), map).toString());
                i7++;
            }
            OrionVirtualQueue virtualQueue = orionExperience.getVirtualQueue();
            if (virtualQueue != null) {
                if (virtualQueue.getAvailableTime() != null) {
                    localTime = virtualQueue.getAvailableTime();
                } else if (virtualQueue.getWaitTime() != null) {
                    String waitTime3 = virtualQueue.getWaitTime();
                    if (waitTime3 != null && (longOrNull = StringsKt.toLongOrNull(waitTime3)) != null) {
                        localTime = TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue()).toLocalTime();
                    }
                } else {
                    localTime = TimeExtensionsKt.toLocalDateTime(this.time).toLocalTime();
                }
                if (localTime != null) {
                    arrayList.add(getVirtualQueueJoinPressedSList(virtualQueue, i5, i7, section, preferenceStatus, orionExperience.getId(), partySize).toString());
                }
            }
            arrayList2.add(ListExtensionsKt.joinWithCommas(arrayList));
            i2 = i3;
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    private final String getTimeWindow(String waitTime, LocalTime nextShowTime, LocalDateTime pageLoadTime) {
        if (nextShowTime != null) {
            return getDurationInMinutesFrom(nextShowTime, pageLoadTime);
        }
        return (waitTime == null || waitTime.length() == 0) ? "" : waitTime;
    }

    private final void withTimeWindow(MAAnalyticsSList.Builder builder, String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        builder.timeWindow(str);
    }

    private final void withWaitTime(MAAnalyticsSList.Builder builder, String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        builder.waitTime(str);
    }

    @NotNull
    public final MAAnalyticsSearchDataFactory getAnalyticsSearchDataFactory() {
        return this.analyticsSearchDataFactory;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    public /* bridge */ String getDurationInMinutesFrom(@Nullable LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        return super.getDurationInMinutesFrom(localDateTime, localDateTime2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAAnalyticsSList getEAPurchasePressedSList(boolean preExistingPlan, @NotNull String status, @NotNull OrionFacilityInfo facilityInfo, int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, @NotNull String searchWindow, @Nullable String price, int partySize, @NotNull String moduleTitle) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(status, OrionCommonAnalyticsConstants.KEY_STATUS);
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        MAAnalyticsSList.Builder builderMustDo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(facilityInfo.isPreferred());
        if (preExistingPlan) {
            str = "Purchased";
        } else {
            if (preExistingPlan) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderModuleTitle = builderMustDo.booked(str).type(MAAnalyticsSList.Companion.Type.EA).oneSourceId(facilityInfo.getId()).partyMakeup(String.valueOf(partySize)).moduleTitle(moduleTitle);
        if (status.equals("AVAILABLE_ROPE_DROPPED")) {
            builderModuleTitle.searchTimeStatus(MAAnalyticsSList.Companion.SearchTimeStatus.ND);
        } else {
            builderModuleTitle.searchTime(searchTime);
            builderModuleTitle.timeWindow(searchWindow);
        }
        if (price != null) {
            builderModuleTitle.pricePer(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(price));
            builderModuleTitle.displayPrice(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(price));
        }
        return builderModuleTitle.build();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAAnalyticsSList getGenieTileCTAPressedSList(@NotNull OrionFlex flex, int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, @NotNull String searchWindow, @NotNull OrionFacilityInfo facilityInfo, int partySize, boolean isReturnTimeDisplayed, @NotNull String moduleTitle) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        MAAnalyticsSList.Builder builderMustDo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).moduleTitle(moduleTitle).mustDo(facilityInfo.isPreferred());
        Boolean preexistingPlan = flex.getPreexistingPlan();
        if (Intrinsics.areEqual(preexistingPlan, Boolean.TRUE)) {
            str = "Booked";
        } else {
            if (!Intrinsics.areEqual(preexistingPlan, Boolean.FALSE) && preexistingPlan != null) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderPartyMakeup = builderMustDo.booked(str).type(MAAnalyticsSList.Companion.Type.LL).oneSourceId(facilityInfo.getId()).partyMakeup(String.valueOf(partySize));
        if (isReturnTimeDisplayed) {
            if (flex.getStatusInfo().getStatus().equals("AVAILABLE_ROPE_DROPPED")) {
                builderPartyMakeup.searchTimeStatus(MAAnalyticsSList.Companion.SearchTimeStatus.ND);
            } else {
                builderPartyMakeup.searchTime(searchTime);
                builderPartyMakeup.timeWindow(searchWindow);
            }
        }
        return builderPartyMakeup.build();
    }

    @NotNull
    public final String getSList2ValueForLightningLane(boolean isLightningLaneEnabled) {
        return isLightningLaneEnabled ? OrionExperienceAnalyticsConstants.VALUE_ACCESS_TYPE_ON : OrionExperienceAnalyticsConstants.VALUE_ACCESS_TYPE_OFF;
    }

    @NotNull
    public final String getSListsForOrionExperiences(@NotNull OrionExperiences experiences, @NotNull String preferredSection, @NotNull String regularSection, @NotNull String closedSection, int partySize, @NotNull LocalDateTime pageLoadTime, @NotNull Map<String, String> brcSegmentsTitleMap) {
        Intrinsics.checkNotNullParameter(experiences, OrionDeepLinkConstants.PAM_EXPERIENCES);
        Intrinsics.checkNotNullParameter(preferredSection, "preferredSection");
        Intrinsics.checkNotNullParameter(regularSection, "regularSection");
        Intrinsics.checkNotNullParameter(closedSection, "closedSection");
        Intrinsics.checkNotNullParameter(pageLoadTime, "pageLoadTime");
        Intrinsics.checkNotNullParameter(brcSegmentsTitleMap, "brcSegmentsTitleMap");
        List listListOf = CollectionsKt.listOf(new String[]{getSListsForExperiences(experiences.getPreferredExperiences(), OrionFacilityInfo.PreferenceStatus.PREFERRED, 1, preferredSection, partySize, pageLoadTime, brcSegmentsTitleMap), getSListsForExperiences(experiences.getExperiences(), OrionFacilityInfo.PreferenceStatus.NOT_PREFERRED, experiences.getPreferredExperiences().size() + 1, regularSection, partySize, pageLoadTime, brcSegmentsTitleMap), getSListsForClosedExperiences(experiences.getClosedExperiences(), experiences.getPreferredExperiences().size() + experiences.getExperiences().size() + 1, closedSection)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return ListExtensionsKt.joinWithCommas(arrayList);
    }

    @NotNull
    public final MAAnalyticsSList getStandByViewDetailsPressedSList(@NotNull OrionStandbyWait sb, @NotNull OrionFacilityInfo facilityInfo, int order, int suborder, @NotNull String section, @NotNull String waitTime, @NotNull String timeWindow, int partySize, @NotNull String moduleTitle) {
        Intrinsics.checkNotNullParameter(sb, "sb");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        MAAnalyticsSList.Builder builderModuleTitle = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(facilityInfo.isPreferred()).type(MAAnalyticsSList.Companion.Type.SB).oneSourceId(facilityInfo.getId()).timeWindow(timeWindow).waitTime(waitTime).partyMakeup(String.valueOf(partySize)).booked("N").moduleTitle(moduleTitle);
        withWaitTime(builderModuleTitle, sb.getWaitTime());
        return builderModuleTitle.build();
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAAnalyticsSList getVirtualQueueJoinPressedSList(@NotNull OrionVirtualQueue vq, int order, int suborder, @NotNull String section, @NotNull OrionFacilityInfo.PreferenceStatus preferenceStatus, @NotNull String oneSourceId, int partySize) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(preferenceStatus, "preferenceStatus");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        MAAnalyticsSList.Builder builderMustDo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(preferenceStatus.isPreferred());
        boolean preExistingPlan = vq.getPreExistingPlan();
        if (preExistingPlan) {
            str = "Joined";
        } else {
            if (preExistingPlan) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderOneSourceId = builderMustDo.booked(str).type(MAAnalyticsSList.Companion.Type.VQ).oneSourceId(oneSourceId);
        if (partySize != 0) {
            builderOneSourceId.partyMakeup(String.valueOf(partySize));
        }
        withWaitTime(builderOneSourceId, vq.getWaitTime());
        withTimeWindow(builderOneSourceId, vq.getWaitTime());
        return builderOneSourceId.build();
    }

    public /* bridge */ long toAtLeastOneMinute(@NotNull Duration duration) {
        return super.toAtLeastOneMinute(duration);
    }

    private final String getDurationInMinutesFrom(LocalTime localTime, LocalDateTime localDateTime) {
        return localTime == null ? "0" : getDurationInMinutesFrom(LocalDateTime.of(localDateTime.toLocalDate(), localTime), localDateTime);
    }
}
