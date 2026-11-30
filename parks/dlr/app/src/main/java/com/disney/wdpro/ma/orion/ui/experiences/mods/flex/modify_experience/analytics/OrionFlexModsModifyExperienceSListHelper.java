package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u0000 E2\u00020\u0001:\u0001EB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010!JU\u0010,\u001a\u00020+2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010'\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010(\u001a\u00020\r2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-Je\u00101\u001a\u00020+2\u0006\u0010/\u001a\u00020.2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u0010'\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010(\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b1\u00102J_\u00107\u001a\u00020+2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u0002032\u0006\u0010'\u001a\u00020#2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J;\u00109\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceSListHelper;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionStandbyTypeResolver", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;)V", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Builder;", "", "waitTime", "", "withWaitTime", "(Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Builder;Ljava/lang/String;)V", "oneSourceId", "Ljava/time/LocalTime;", "searchTime", "searchWindow", "getSListForBookedExperience", "(Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "currentExperience", "Ljava/time/LocalDateTime;", "pageLoadTime", "getSListForSelectNewTime", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "modificationExperiences", "getSListMyTopPicks", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;Ljava/time/LocalDateTime;)Ljava/lang/String;", "getSListMoreExperiences", "", MooPath.PATH_PLACE_ORDER, "suborder", "section", "partySize", "bookedValue", "", "mustDo", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "getFlexList", "(IILjava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "sb", "timeWindow", "getSListViewDetails", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/time/LocalTime;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", "slistType", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchData", "getSListExperienceCard", "(IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList;", "getSListForFlexModsSelectExperiencePageLoad", "(Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;Ljava/time/LocalDateTime;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "getAnalyticsSearchDataFactory", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceSListHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceSListHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceSListHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n774#2:332\n865#2,2:333\n1869#2,2:336\n774#2:338\n865#2,2:339\n1869#2,2:341\n774#2:343\n865#2,2:344\n1#3:335\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceSListHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceSListHelper\n*L\n156#1:332\n156#1:333,2\n209#1:336,2\n258#1:338\n258#1:339,2\n270#1:341,2\n319#1:343\n319#1:344,2\n*E\n"})
public final class OrionFlexModsModifyExperienceSListHelper implements MAAnalyticsDurationExtensions {

    @NotNull
    private static final String BOOKED_SECTION = "Booked";

    @NotNull
    private static final String MORE_EXPERIENCES_SECTION = "More Experiences";

    @NotNull
    private static final String MY_TOP_PICKS_SECTION = "My Top Picks";

    @NotNull
    private static final String SELECT_A_NEW_TIME_SECTION = "Select a New Time";

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionStandbyTypeResolver orionStandbyTypeResolver;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public OrionFlexModsModifyExperienceSListHelper(@NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull o oVar, @NotNull x xVar, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver) {
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "orionStandbyTypeResolver");
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.crashHelper = oVar;
        this.time = xVar;
        this.orionStandbyTypeResolver = orionStandbyTypeResolver;
    }

    private final String getSListForBookedExperience(String oneSourceId, LocalTime searchTime, String searchWindow) {
        MAAnalyticsSList.Builder builderWithBookedYes = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(1).type(MAAnalyticsSList.Companion.Type.LL).suborder(1).section(BOOKED_SECTION).mustDo(false).withBookedYes();
        if (oneSourceId != null) {
            builderWithBookedYes.oneSourceId(oneSourceId);
        }
        if (searchTime != null) {
            builderWithBookedYes.searchTime(searchTime);
        }
        if (searchWindow != null) {
            builderWithBookedYes.timeWindow(searchWindow);
        }
        return builderWithBookedYes.build().toString();
    }

    private final String getSListForSelectNewTime(String oneSourceId, OrionModificationExperience currentExperience, LocalDateTime pageLoadTime) {
        OrionFlex flexProduct;
        LocalTime nextAvailableTime;
        MAAnalyticsSList.Builder builderWithBookedNo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(1).type(MAAnalyticsSList.Companion.Type.LL).suborder(2).section("Select a New Time").mustDo(false).withBookedNo();
        if (oneSourceId != null) {
            builderWithBookedNo.oneSourceId(oneSourceId);
        }
        if (currentExperience != null && (flexProduct = currentExperience.getFlexProduct()) != null && (nextAvailableTime = flexProduct.getNextAvailableTime()) != null) {
            builderWithBookedNo.searchTime(nextAvailableTime);
            builderWithBookedNo.timeWindow(getDurationInMinutesFrom(LocalDateTime.of(pageLoadTime.toLocalDate(), nextAvailableTime), pageLoadTime));
        }
        return builderWithBookedNo.build().toString();
    }

    private final String getSListMoreExperiences(OrionModificationExperiences modificationExperiences, LocalDateTime pageLoadTime) {
        int i;
        ArrayList arrayList = new ArrayList();
        int size = modificationExperiences.getPreferredExperiences().size() + 1;
        for (OrionModificationExperience orionModificationExperience : modificationExperiences.getExperiences()) {
            size++;
            arrayList.add(new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(size).type(MAAnalyticsSList.Companion.Type.ATTR).suborder(1).oneSourceId(orionModificationExperience.getId()).section("More Experiences").mustDo(false).withBookedNo().build().toString());
            OrionStandbyWait standbyWait = orionModificationExperience.getStandbyWait();
            if (standbyWait != null) {
                i = 2;
                MAAnalyticsSList.Builder builderSection = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(size).type(MAAnalyticsSList.Companion.Type.SB).suborder(2).oneSourceId(orionModificationExperience.getId()).section("More Experiences");
                String waitTime = standbyWait.getWaitTime();
                if (waitTime == null) {
                    waitTime = "";
                }
                MAAnalyticsSList.Builder builderWaitTime = builderSection.waitTime(waitTime);
                String waitTime2 = standbyWait.getWaitTime();
                arrayList.add(builderWaitTime.timeWindow(waitTime2 != null ? waitTime2 : "").mustDo(false).withBookedNo().build().toString());
            } else {
                i = 1;
            }
            OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
            if (flexProduct != null) {
                MAAnalyticsSList.Builder builderWithBookedNo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(size).type(MAAnalyticsSList.Companion.Type.LL).suborder(i + 1).oneSourceId(orionModificationExperience.getId()).section("More Experiences").mustDo(false).withBookedNo();
                LocalTime nextAvailableTime = flexProduct.getNextAvailableTime();
                if (nextAvailableTime != null) {
                    builderWithBookedNo.searchTime(nextAvailableTime);
                    builderWithBookedNo.timeWindow(getDurationInMinutesFrom(LocalDateTime.of(pageLoadTime.toLocalDate(), nextAvailableTime), pageLoadTime));
                }
                arrayList.add(builderWithBookedNo.build().toString());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    private final String getSListMyTopPicks(OrionModificationExperiences modificationExperiences, LocalDateTime pageLoadTime) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        for (OrionModificationExperience orionModificationExperience : modificationExperiences.getPreferredExperiences()) {
            i2++;
            arrayList.add(new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(i2).type(MAAnalyticsSList.Companion.Type.ATTR).suborder(1).oneSourceId(orionModificationExperience.getId()).section("My Top Picks").mustDo(true).withBookedNo().build().toString());
            OrionStandbyWait standbyWait = orionModificationExperience.getStandbyWait();
            if (standbyWait != null) {
                i = 2;
                MAAnalyticsSList.Builder builderSection = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(i2).type(MAAnalyticsSList.Companion.Type.SB).suborder(2).oneSourceId(orionModificationExperience.getId()).section("My Top Picks");
                String waitTime = standbyWait.getWaitTime();
                if (waitTime == null) {
                    waitTime = "";
                }
                MAAnalyticsSList.Builder builderWaitTime = builderSection.waitTime(waitTime);
                String waitTime2 = standbyWait.getWaitTime();
                arrayList.add(builderWaitTime.timeWindow(waitTime2 != null ? waitTime2 : "").mustDo(true).withBookedNo().build().toString());
            } else {
                i = 1;
            }
            OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
            if (flexProduct != null) {
                MAAnalyticsSList.Builder builderWithBookedNo = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(i2).type(MAAnalyticsSList.Companion.Type.LL).suborder(i + 1).oneSourceId(orionModificationExperience.getId()).section("My Top Picks").mustDo(true).withBookedNo();
                LocalTime nextAvailableTime = flexProduct.getNextAvailableTime();
                if (nextAvailableTime != null) {
                    builderWithBookedNo.searchTime(nextAvailableTime);
                    builderWithBookedNo.timeWindow(getDurationInMinutesFrom(LocalDateTime.of(pageLoadTime.toLocalDate(), nextAvailableTime), pageLoadTime));
                }
                arrayList.add(builderWithBookedNo.build().toString());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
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

    @NotNull
    public final MAAnalyticsSList getFlexList(int order, int suborder, @NotNull String section, @NotNull LocalTime searchTime, @NotNull String searchWindow, int partySize, @NotNull String oneSourceId, @NotNull String bookedValue, boolean mustDo) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(bookedValue, "bookedValue");
        return new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).type(MAAnalyticsSList.Companion.Type.LL).suborder(suborder).oneSourceId(oneSourceId).section(section).mustDo(mustDo).booked(bookedValue).partyMakeup(String.valueOf(partySize)).searchTime(searchTime).timeWindow(searchWindow).build();
    }

    @NotNull
    public final MAAnalyticsSList getSListExperienceCard(int order, int suborder, @NotNull String section, @Nullable String waitTime, boolean mustDo, @NotNull String bookedValue, @NotNull String oneSourceId, @NotNull MAAnalyticsSList.Companion.Type slistType, int partySize, @NotNull MAAnalyticsSearchData searchData) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(bookedValue, "bookedValue");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(slistType, "slistType");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        MAAnalyticsSList.Builder builderType = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(mustDo).booked(bookedValue).oneSourceId(oneSourceId).type(slistType);
        builderType.partyMakeup(String.valueOf(partySize));
        if (searchData.getSearchTime().length() > 0) {
            LocalTime localTime = LocalTime.parse(searchData.getSearchTime(), DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
            builderType.searchTime(localTime);
        }
        if (waitTime != null) {
            builderType.waitTime(waitTime);
        }
        return builderType.build();
    }

    @NotNull
    public final String getSListForFlexModsSelectExperiencePageLoad(@Nullable String oneSourceId, @Nullable LocalTime searchTime, @Nullable String searchWindow, @NotNull OrionModificationExperiences modificationExperiences, @NotNull LocalDateTime pageLoadTime) {
        Intrinsics.checkNotNullParameter(modificationExperiences, "modificationExperiences");
        Intrinsics.checkNotNullParameter(pageLoadTime, "pageLoadTime");
        List listListOf = CollectionsKt.listOf(new String[]{getSListForBookedExperience(oneSourceId, searchTime, searchWindow), getSListForSelectNewTime(oneSourceId, modificationExperiences.getCurrentExperience(), pageLoadTime), getSListMyTopPicks(modificationExperiences, pageLoadTime), getSListMoreExperiences(modificationExperiences, pageLoadTime)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return ListExtensionsKt.joinWithCommas(arrayList);
    }

    @NotNull
    public final MAAnalyticsSList getSListViewDetails(@NotNull OrionStandbyWait sb, int order, int suborder, @NotNull String section, @NotNull String waitTime, @NotNull String timeWindow, int partySize, @NotNull String oneSourceId, @NotNull String bookedValue, boolean mustDo, @NotNull LocalTime searchTime) {
        Intrinsics.checkNotNullParameter(sb, "sb");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(bookedValue, "bookedValue");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        MAAnalyticsSList.Builder builderBooked = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(order).suborder(suborder).section(section).mustDo(mustDo).type(MAAnalyticsSList.Companion.Type.SB).oneSourceId(oneSourceId).timeWindow(timeWindow).waitTime(waitTime).searchTime(searchTime).partyMakeup(String.valueOf(partySize)).booked(bookedValue);
        withWaitTime(builderBooked, sb.getWaitTime());
        return builderBooked.build();
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    public /* bridge */ long toAtLeastOneMinute(@NotNull Duration duration) {
        return super.toAtLeastOneMinute(duration);
    }
}
