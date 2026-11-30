package com.disney.wdpro.ma.orion.ui.experiences.dining.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningMobileOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningNextAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningReservation;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningWalkUp;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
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
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0014\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!J7\u0010&\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b&\u0010'JW\u0010-\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b-\u0010.JW\u00101\u001a\u00020\u00192\u0006\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b1\u00102JW\u00106\u001a\u00020\u00192\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00105\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00112\u0006\u00108\u001a\u00020\r¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceSListHelper;", "", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;)V", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "diningExperiences", "", "isPreferred", "", "startIndex", "", "section", "partySize", "getSListsForQSRDining", "(Ljava/util/List;ZILjava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", MooPath.PATH_PLACE_ORDER, "suborder", "oneSourceId", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "getDiningHeaderSList", "(IILjava/lang/String;ZLjava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionClosedFacility;", OrionDeepLinkConstants.PAM_EXPERIENCES, "getSListsForClosedDiningExperiences", "(Ljava/util/List;ILjava/lang/String;)Ljava/lang/String;", "getClosedDiningExperienceSList", "(ILjava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "preferredSection", "regularSection", "closedSection", "getSListsForDining", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;", "res", "Ljava/time/LocalTime;", "searchTime", "searchWindow", "getDiningReservationCTAPressedSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;IILjava/lang/String;Ljava/time/LocalTime;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;", "mo", "getMobileOrderPressedSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;IILjava/lang/String;Ljava/time/LocalTime;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;", "wu", "booked", "getDiningWalkUpPressedSList", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;IILjava/lang/String;Ljava/time/LocalTime;ZLjava/lang/String;ZLjava/lang/Integer;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "isLightningLaneEnabled", "getSList2ValueForLightningLane", "(Z)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "getAnalyticsSearchDataFactory", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDiningExperienceSListHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDiningExperienceSListHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceSListHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n774#2:327\n865#2,2:328\n1573#2:330\n1604#2,3:331\n1607#2:335\n1573#2:336\n1604#2,4:337\n1#3:334\n*S KotlinDebug\n*F\n+ 1 OrionDiningExperienceSListHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceSListHelper\n*L\n59#1:327\n59#1:328,2\n70#1:330\n70#1:331,3\n70#1:335\n294#1:336\n294#1:337,4\n*E\n"})
public final class OrionDiningExperienceSListHelper {
    public static final int $stable = 8;

    @NotNull
    private final OrionExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final x time;

    @Inject
    public OrionDiningExperienceSListHelper(@NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "analyticsHelper");
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
        this.analyticsHelper = orionExperienceAnalyticsHelper;
    }

    private final MAAnalyticsSList getClosedDiningExperienceSList(int order, String section, String oneSourceId) {
        return new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).section(section).booked("Closed").type(MAAnalyticsSList.Companion.Type.DINE).oneSourceId(oneSourceId).build();
    }

    private final MAAnalyticsSList getDiningHeaderSList(int order, int suborder, String section, boolean isPreferred, String oneSourceId) {
        return new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(isPreferred).booked("N").type(MAAnalyticsSList.Companion.Type.DINE).oneSourceId(oneSourceId).build();
    }

    private final String getSListsForClosedDiningExperiences(List<OrionClosedFacility> experiences, int startIndex, String section) {
        List<OrionClosedFacility> list = experiences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(getClosedDiningExperienceSList(i + startIndex, section, ((OrionClosedFacility) obj).getId()).toString());
            i = i2;
        }
        return ListExtensionsKt.joinWithCommas(arrayList);
    }

    private final String getSListsForQSRDining(List<OrionDiningExperience> diningExperiences, boolean isPreferred, int startIndex, String section, Integer partySize) {
        LocalTime origNextAvailableTime;
        OrionDiningNextAvailableTime nextAvailableTime;
        LocalDateTime localDateTime;
        Long longOrNull;
        List<OrionDiningExperience> list = diningExperiences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionDiningExperience orionDiningExperience = (OrionDiningExperience) obj;
            ArrayList arrayList2 = new ArrayList();
            int i3 = startIndex + i;
            arrayList2.add(getDiningHeaderSList(i3, 1, section, isPreferred, orionDiningExperience.getId()).toString());
            OrionDiningWalkUp walkUp = orionDiningExperience.getWalkUp();
            int i4 = 2;
            if (walkUp != null) {
                String waitTime = walkUp.getWaitTime();
                if (waitTime == null || waitTime.length() == 0) {
                    localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
                } else {
                    String waitTime2 = walkUp.getWaitTime();
                    localDateTime = (waitTime2 == null || (longOrNull = StringsKt.toLongOrNull(waitTime2)) == null) ? null : TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue());
                }
                if (localDateTime != null) {
                    String id = orionDiningExperience.getId();
                    LocalTime localTime = localDateTime.toLocalTime();
                    Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
                    arrayList2.add(getDiningWalkUpPressedSList(walkUp, i3, 2, section, localTime, isPreferred, id, walkUp.getPreExistingPlan(), partySize).toString());
                    i4 = 3;
                }
            }
            OrionDiningMobileOrder mobileOrder = orionDiningExperience.getMobileOrder();
            if (mobileOrder != null && (nextAvailableTime = mobileOrder.getNextAvailableTime()) != null) {
                String id2 = orionDiningExperience.getId();
                LocalTime origStartTime = nextAvailableTime.getOrigStartTime();
                OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper = this.analyticsHelper;
                LocalDateTime localDateTime2 = TimeExtensionsKt.toLocalDateTime(this.time);
                LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), nextAvailableTime.getOrigStartTime());
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
                arrayList2.add(getMobileOrderPressedSList(mobileOrder, i3, i4, section, origStartTime, isPreferred, orionExperienceAnalyticsHelper.getSearchWindow(localDateTime2, localDateTimeOf), id2, partySize).toString());
                i4++;
            }
            OrionDiningReservation dine = orionDiningExperience.getDine();
            if (dine != null && (origNextAvailableTime = dine.getOrigNextAvailableTime()) != null) {
                String id3 = orionDiningExperience.getId();
                OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper2 = this.analyticsHelper;
                LocalDateTime localDateTime3 = TimeExtensionsKt.toLocalDateTime(this.time);
                LocalDateTime localDateTimeOf2 = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), origNextAvailableTime);
                Intrinsics.checkNotNullExpressionValue(localDateTimeOf2, "of(...)");
                arrayList2.add(getDiningReservationCTAPressedSList(dine, i3, i4, section, origNextAvailableTime, isPreferred, orionExperienceAnalyticsHelper2.getSearchWindow(localDateTime3, localDateTimeOf2), id3, partySize).toString());
            }
            arrayList.add(ListExtensionsKt.joinWithCommas(arrayList2));
            i = i2;
        }
        return ListExtensionsKt.joinWithCommas(arrayList);
    }

    @NotNull
    public final MAAnalyticsSearchDataFactory getAnalyticsSearchDataFactory() {
        return this.analyticsSearchDataFactory;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAAnalyticsSList getDiningReservationCTAPressedSList(@NotNull OrionDiningReservation res, int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, boolean isPreferred, @NotNull String searchWindow, @NotNull String oneSourceId, @Nullable Integer partySize) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        MAAnalyticsSList.Builder builderMustDo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(isPreferred);
        boolean preExistingPlan = res.getPreExistingPlan();
        if (preExistingPlan) {
            str = "Reserved";
        } else {
            if (preExistingPlan) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderSearchTime = builderMustDo.booked(str).type(MAAnalyticsSList.Companion.Type.TSR).oneSourceId(oneSourceId).timeWindow(searchWindow).searchTime(searchTime);
        if (partySize != null) {
            builderSearchTime.partyMakeup(String.valueOf(partySize.intValue()));
        }
        return builderSearchTime.build();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAAnalyticsSList getDiningWalkUpPressedSList(@NotNull OrionDiningWalkUp wu, int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, boolean isPreferred, @NotNull String oneSourceId, boolean booked, @Nullable Integer partySize) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(wu, "wu");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        MAAnalyticsSList.Builder builderSearchTime = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(isPreferred).type(MAAnalyticsSList.Companion.Type.WALK_UP).oneSourceId(oneSourceId).searchTime(searchTime);
        if (booked) {
            str = "Joined";
        } else {
            if (booked) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderBooked = builderSearchTime.booked(str);
        String waitTime = wu.getWaitTime();
        if (waitTime != null) {
            builderBooked.waitTime(waitTime);
            builderBooked.timeWindow(waitTime);
        }
        if (partySize != null) {
            builderBooked.partyMakeup(String.valueOf(partySize.intValue()));
        }
        return builderBooked.build();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MAAnalyticsSList getMobileOrderPressedSList(@NotNull OrionDiningMobileOrder mo, int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, boolean isPreferred, @NotNull String searchWindow, @NotNull String oneSourceId, @Nullable Integer partySize) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(mo, "mo");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        MAAnalyticsSList.Builder builderSearchTime = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(isPreferred).searchTime(searchTime);
        boolean preExistingPlan = mo.getPreExistingPlan();
        if (preExistingPlan) {
            str = "Purchased";
        } else {
            if (preExistingPlan) {
                throw new NoWhenBranchMatchedException();
            }
            str = "N";
        }
        MAAnalyticsSList.Builder builderTimeWindow = builderSearchTime.booked(str).type(MAAnalyticsSList.Companion.Type.MO).oneSourceId(oneSourceId).timeWindow(searchWindow);
        if (partySize != null) {
            builderTimeWindow.partyMakeup(String.valueOf(partySize.intValue()));
        }
        return builderTimeWindow.build();
    }

    @NotNull
    public final String getSList2ValueForLightningLane(boolean isLightningLaneEnabled) {
        return isLightningLaneEnabled ? OrionExperienceAnalyticsConstants.VALUE_ACCESS_TYPE_ON : OrionExperienceAnalyticsConstants.VALUE_ACCESS_TYPE_OFF;
    }

    @NotNull
    public final String getSListsForDining(@NotNull OrionDiningExperiences diningExperiences, @NotNull String preferredSection, @NotNull String regularSection, @NotNull String closedSection, @Nullable Integer partySize) {
        Intrinsics.checkNotNullParameter(diningExperiences, "diningExperiences");
        Intrinsics.checkNotNullParameter(preferredSection, "preferredSection");
        Intrinsics.checkNotNullParameter(regularSection, "regularSection");
        Intrinsics.checkNotNullParameter(closedSection, "closedSection");
        List listListOf = CollectionsKt.listOf(new String[]{getSListsForQSRDining(diningExperiences.getPreferredDining(), true, 1, preferredSection, partySize), getSListsForQSRDining(diningExperiences.getAvailableDining(), false, diningExperiences.getPreferredDining().size() + 1, regularSection, partySize), getSListsForClosedDiningExperiences(diningExperiences.getClosedDining(), diningExperiences.getPreferredDining().size() + diningExperiences.getAvailableDining().size() + 1, closedSection)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return ListExtensionsKt.joinWithCommas(arrayList);
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }
}
