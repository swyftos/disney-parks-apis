package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_common.analytics.OrionAnalyticsChangeDetail;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u0000 /2\u00020\u0001:\u0001/B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J{\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020$2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u00020(2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics;", "", "", "callingClass", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "searchDataFactory", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;)V", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "getIneligibleReasonGroup", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "toLinkType", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;)Ljava/lang/String;", "newExperienceName", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;", "navData", "getAnalyticsChangeDetailString", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;)Ljava/lang/String;", "linkType", "newAttractionOSID", "changeDetail", "searchWindowDays", "searchDate", "searchWindow", "searchTime", "location", "numOfSelectedGuests", "totalPartySize", "partyEligibility", "", "createContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "parkName", "", "track", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyNavData;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsChangePartyPageLoadAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsChangePartyPageLoadAnalytics.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,136:1\n1491#2:137\n1516#2,3:138\n1519#2,3:148\n382#3,7:141\n126#4:151\n153#4,3:152\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsChangePartyPageLoadAnalytics.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics\n*L\n74#1:137\n74#1:138,3\n74#1:148,3\n74#1:141,7\n76#1:151\n76#1:152,3\n*E\n"})
public final class OrionFlexModsChangePartyPageLoadAnalytics {

    @NotNull
    private static final String STATE = "tools/experience/genieplus/modify/confirmyourparty";

    @NotNull
    private static final String SWAP_EXPERIENCE = "Swap:Experience";

    @NotNull
    private static final String SWAP_TIME = "Swap:Time";

    @NotNull
    private static final String VALUE_FLOW_NAME = "Genie_Plus_Modification";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory searchDataFactory;

    @NotNull
    private final x time;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/analytics/OrionFlexModsChangePartyPageLoadAnalytics$Companion;", "", "<init>", "()V", "STATE", "", "VALUE_FLOW_NAME", "SWAP_TIME", "SWAP_EXPERIENCE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionFlexModificationType.values().length];
            try {
                iArr[OrionFlexModificationType.TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionFlexModificationType.EXPERIENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionFlexModsChangePartyPageLoadAnalytics(@MACallingClass @NotNull String str, @NotNull x xVar, @NotNull k kVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "searchDataFactory");
        this.callingClass = str;
        this.time = xVar;
        this.analyticsHelper = kVar;
        this.searchDataFactory = mAAnalyticsSearchDataFactory;
    }

    private final Map<String, String> createContextMap(String newExperienceName, String linkType, String newAttractionOSID, String changeDetail, String searchWindowDays, String searchDate, String searchWindow, String searchTime, String location, String numOfSelectedGuests, String totalPartySize, String partyEligibility) {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, newExperienceName), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, linkType), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, newAttractionOSID), TuplesKt.to("change.detail", changeDetail), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", searchWindowDays), TuplesKt.to("search.date", searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, searchTime), TuplesKt.to("location", location), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, totalPartySize), TuplesKt.to("search.partysize", numOfSelectedGuests), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, partyEligibility), TuplesKt.to("flow.name", "Genie_Plus_Modification")});
    }

    private final String getAnalyticsChangeDetailString(String newExperienceName, OrionFlexModsChangePartyNavData navData) {
        String originalFacilityId = navData.getOriginalFacilityId();
        String originalExperienceName = navData.getOriginalExperienceName();
        LocalDateTime originalExperienceStartTime = navData.getOriginalExperienceStartTime();
        OrionFacilityInfo facilityInfo = navData.getFacilityInfo();
        return new OrionAnalyticsChangeDetail(originalFacilityId, originalExperienceName, originalExperienceStartTime, facilityInfo != null ? facilityInfo.getId() : null, newExperienceName, navData.getAvailTime()).toString();
    }

    private final String getIneligibleReasonGroup(List<OrionGuestModel> ineligibleGuests) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : ineligibleGuests) {
            OrionGuestModel.PartyIneligibleReasonInfo ineligibleReason = ((OrionGuestModel) obj).getIneligibleReason();
            String reason = ineligibleReason != null ? ineligibleReason.getReason() : null;
            Object arrayList = linkedHashMap.get(reason);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(reason, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(entry.getKey() + ":" + ((Collection) entry.getValue()).size());
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String toLinkType(OrionFlexModificationType orionFlexModificationType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[orionFlexModificationType.ordinal()];
        if (i == 1) {
            return "Swap:Time";
        }
        if (i == 2) {
            return "Swap:Experience";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void track(@Nullable String newExperienceName, @Nullable String parkName, @NotNull OrionFlexModsChangePartyNavData navData) throws NoWhenBranchMatchedException {
        String id;
        Intrinsics.checkNotNullParameter(navData, "navData");
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.searchDataFactory.create(navData.getAvailTime(), (LocalTime) null, TimeExtensionsKt.toLocalDate(this.time));
        int size = navData.getSelectedIds().size();
        int size2 = navData.getEligibleGuests().size();
        int size3 = navData.getIneligibleGuests().size();
        int size4 = navData.getEligibleGuests().size() + navData.getIneligibleGuests().size();
        String ineligibleReasonGroup = getIneligibleReasonGroup(navData.getIneligibleGuests());
        String str = "Eligible:" + size2 + ",Ineligible:" + size3;
        if (ineligibleReasonGroup.length() > 0) {
            str = str + "," + ineligibleReasonGroup;
        }
        String str2 = str;
        k kVar = this.analyticsHelper;
        String str3 = this.callingClass;
        String str4 = newExperienceName == null ? "" : newExperienceName;
        String linkType = toLinkType(navData.getModificationType());
        OrionFacilityInfo facilityInfo = navData.getFacilityInfo();
        if (facilityInfo == null || (id = facilityInfo.getId()) == null) {
            id = "";
        }
        kVar.d(STATE, str3, createContextMap(str4, linkType, id, getAnalyticsChangeDetailString(newExperienceName, navData), mAAnalyticsSearchDataCreate.getSearchWindowDays(), mAAnalyticsSearchDataCreate.getSearchDate(), mAAnalyticsSearchDataCreate.getSearchWindow(), mAAnalyticsSearchDataCreate.getSearchTime(), parkName != null ? parkName : "", String.valueOf(size), String.valueOf(size4), str2));
    }
}
