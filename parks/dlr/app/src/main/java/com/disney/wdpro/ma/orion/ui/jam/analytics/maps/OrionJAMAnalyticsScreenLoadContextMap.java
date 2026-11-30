package com.disney.wdpro.ma.orion.ui.jam.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.analytics.OrionJamAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.jam.analytics.maps.OrionJAMAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsScreenLoadContextMap;", "", "initData", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;)V", "getInitData", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "build", "", "", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJAMAnalyticsScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJAMAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsScreenLoadContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1491#2:80\n1516#2,3:81\n1519#2,3:91\n774#2:98\n865#2,2:99\n774#2:101\n865#2,2:102\n774#2:104\n865#2,2:105\n1761#2,3:108\n382#3,7:84\n126#4:94\n153#4,3:95\n1#5:107\n*S KotlinDebug\n*F\n+ 1 OrionJAMAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsScreenLoadContextMap\n*L\n47#1:80\n47#1:81,3\n47#1:91,3\n51#1:98\n51#1:99,2\n54#1:101\n54#1:102,2\n57#1:104\n57#1:105,2\n38#1:108,3\n47#1:84,7\n48#1:94\n48#1:95,3\n*E\n"})
public final /* data */ class OrionJAMAnalyticsScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final OrionJamNavData initData;

    public OrionJAMAnalyticsScreenLoadContextMap(@NotNull OrionJamNavData orionJamNavData) {
        Intrinsics.checkNotNullParameter(orionJamNavData, "initData");
        this.initData = orionJamNavData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionJAMAnalyticsScreenLoadContextMap orionJAMAnalyticsScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        Set<OrionGuestModel> originalPartyMembers = orionJAMAnalyticsScreenLoadContextMap.initData.getOriginalPartyMembers();
        if (!(originalPartyMembers instanceof Collection) || !originalPartyMembers.isEmpty()) {
            Iterator<T> it = originalPartyMembers.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent("event140=1");
                    break;
                }
            }
        }
        builder.addConversionVar(OrionCommonAnalyticsKt.getEVar36(orionJAMAnalyticsScreenLoadContextMap.initData.getOrionFacilityInfo()));
        builder.addConversionVar("eVar104=" + orionJAMAnalyticsScreenLoadContextMap.initData.getOriginalPartyMembers().size());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionJAMAnalyticsScreenLoadContextMap copy$default(OrionJAMAnalyticsScreenLoadContextMap orionJAMAnalyticsScreenLoadContextMap, OrionJamNavData orionJamNavData, int i, Object obj) {
        if ((i & 1) != 0) {
            orionJamNavData = orionJAMAnalyticsScreenLoadContextMap.initData;
        }
        return orionJAMAnalyticsScreenLoadContextMap.copy(orionJamNavData);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x016d  */
    @NotNull
    public final Map<String, String> build() {
        String str;
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.initData.getProductId(), this.initData.getOriginalPartyMembers().size(), (String) null, new Function1() { // from class: o10.c
            public final Object invoke(Object obj) {
                return OrionJAMAnalyticsScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        Set<OrionGuestModel> originalPartyMembers = this.initData.getOriginalPartyMembers();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : originalPartyMembers) {
            OrionConflictType conflictType = ((OrionGuestModel) obj).getConflictType();
            Object arrayList = linkedHashMap.get(conflictType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(conflictType, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            OrionConflictType orionConflictType = (OrionConflictType) entry.getKey();
            arrayList2.add(((List) entry.getValue()).size() + ":" + orionConflictType);
        }
        String strJoinWithCommas = ListExtensionsKt.joinWithCommas(arrayList2);
        Set<OrionGuestModel> originalPartyMembers2 = this.initData.getOriginalPartyMembers();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = originalPartyMembers2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            OrionConflictType conflictType2 = ((OrionGuestModel) next).getConflictType();
            if (Intrinsics.areEqual(conflictType2 != null ? conflictType2.getType() : null, "ELIGIBLE")) {
                arrayList3.add(next);
            }
        }
        int size = arrayList3.size();
        Set<OrionGuestModel> originalPartyMembers3 = this.initData.getOriginalPartyMembers();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : originalPartyMembers3) {
            OrionConflictType conflictType3 = ((OrionGuestModel) obj2).getConflictType();
            if (!Intrinsics.areEqual(conflictType3 != null ? conflictType3.getType() : null, "ELIGIBLE")) {
                arrayList4.add(obj2);
            }
        }
        int size2 = arrayList4.size();
        Set<OrionGuestModel> originalPartyMembers4 = this.initData.getOriginalPartyMembers();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : originalPartyMembers4) {
            OrionConflictType conflictType4 = ((OrionGuestModel) obj3).getConflictType();
            if (!Intrinsics.areEqual(conflictType4 != null ? conflictType4.getType() : null, "ELIGIBLE")) {
                arrayList5.add(obj3);
            }
        }
        String ineligibleReasonGroup = OrionCommonAnalyticsKt.getIneligibleReasonGroup(arrayList5);
        String str2 = ineligibleReasonGroup.length() > 0 ? ineligibleReasonGroup : null;
        if (str2 != null) {
            str = "," + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String str3 = "Eligible:" + size + ",Ineligible:" + size2 + str;
        Pair pair = TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, String.valueOf(this.initData.getOriginalPartyMembers().size()));
        Pair pair2 = TuplesKt.to("store", "Experience");
        String parkName = this.initData.getParkName();
        return MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("location", parkName != null ? parkName : ""), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.initData.getPageDetailName()), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", LocalDate.now().format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())), TuplesKt.to("search.partysize", String.valueOf(this.initData.getOriginalPartyMembers().size())), TuplesKt.to(OrionJamAnalyticsConstants.KEY_GUESTS_WITH_ERRORS, strJoinWithCommas), TuplesKt.to("&&products", string), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.initData.getOrionFacilityInfo().getId()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, str3), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionJamNavData getInitData() {
        return this.initData;
    }

    @NotNull
    public final OrionJAMAnalyticsScreenLoadContextMap copy(@NotNull OrionJamNavData initData) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        return new OrionJAMAnalyticsScreenLoadContextMap(initData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionJAMAnalyticsScreenLoadContextMap) && Intrinsics.areEqual(this.initData, ((OrionJAMAnalyticsScreenLoadContextMap) other).initData);
    }

    @NotNull
    public final OrionJamNavData getInitData() {
        return this.initData;
    }

    public int hashCode() {
        return this.initData.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJAMAnalyticsScreenLoadContextMap(initData=" + this.initData + ")";
    }
}
