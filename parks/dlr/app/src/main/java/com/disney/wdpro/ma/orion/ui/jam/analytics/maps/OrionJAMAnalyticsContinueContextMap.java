package com.disney.wdpro.ma.orion.ui.jam.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.analytics.maps.OrionJAMAnalyticsContinueContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.Collection;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsContinueContextMap;", "", "partySize", "", "pageDetailName", "oneSourceId", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "productId", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "getPartySize", "()Ljava/lang/String;", "getPageDetailName", "getOneSourceId", "getGuests", "()Ljava/util/Set;", "getProductId", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJAMAnalyticsContinueContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJAMAnalyticsContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsContinueContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1761#2,3:50\n*S KotlinDebug\n*F\n+ 1 OrionJAMAnalyticsContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsContinueContextMap\n*L\n32#1:50,3\n*E\n"})
public final /* data */ class OrionJAMAnalyticsContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final String partySize;

    @NotNull
    private final String productId;

    public OrionJAMAnalyticsContinueContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Set<OrionGuestModel> set, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(str, "partySize");
        Intrinsics.checkNotNullParameter(str2, "pageDetailName");
        Intrinsics.checkNotNullParameter(str3, "oneSourceId");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        this.partySize = str;
        this.pageDetailName = str2;
        this.oneSourceId = str3;
        this.guests = set;
        this.productId = str4;
        this.orionFacilityInfo = orionFacilityInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionJAMAnalyticsContinueContextMap orionJAMAnalyticsContinueContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        Set<OrionGuestModel> set = orionJAMAnalyticsContinueContextMap.guests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent("event140=1");
                    break;
                }
            }
        }
        builder.addConversionVar(OrionCommonAnalyticsKt.getEVar36(orionJAMAnalyticsContinueContextMap.orionFacilityInfo));
        builder.addConversionVar("eVar104=" + orionJAMAnalyticsContinueContextMap.guests.size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionJAMAnalyticsContinueContextMap copy$default(OrionJAMAnalyticsContinueContextMap orionJAMAnalyticsContinueContextMap, String str, String str2, String str3, Set set, String str4, OrionFacilityInfo orionFacilityInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionJAMAnalyticsContinueContextMap.partySize;
        }
        if ((i & 2) != 0) {
            str2 = orionJAMAnalyticsContinueContextMap.pageDetailName;
        }
        if ((i & 4) != 0) {
            str3 = orionJAMAnalyticsContinueContextMap.oneSourceId;
        }
        if ((i & 8) != 0) {
            set = orionJAMAnalyticsContinueContextMap.guests;
        }
        if ((i & 16) != 0) {
            str4 = orionJAMAnalyticsContinueContextMap.productId;
        }
        if ((i & 32) != 0) {
            orionFacilityInfo = orionJAMAnalyticsContinueContextMap.orionFacilityInfo;
        }
        String str5 = str4;
        OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
        return orionJAMAnalyticsContinueContextMap.copy(str, str2, str3, set, str5, orionFacilityInfo2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_SIZE, this.partySize), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: o10.a
            public final Object invoke(Object obj) {
                return OrionJAMAnalyticsContinueContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final Set<OrionGuestModel> component4() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final OrionJAMAnalyticsContinueContextMap copy(@NotNull String partySize, @NotNull String pageDetailName, @NotNull String oneSourceId, @NotNull Set<OrionGuestModel> guests, @NotNull String productId, @NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        return new OrionJAMAnalyticsContinueContextMap(partySize, pageDetailName, oneSourceId, guests, productId, orionFacilityInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJAMAnalyticsContinueContextMap)) {
            return false;
        }
        OrionJAMAnalyticsContinueContextMap orionJAMAnalyticsContinueContextMap = (OrionJAMAnalyticsContinueContextMap) other;
        return Intrinsics.areEqual(this.partySize, orionJAMAnalyticsContinueContextMap.partySize) && Intrinsics.areEqual(this.pageDetailName, orionJAMAnalyticsContinueContextMap.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, orionJAMAnalyticsContinueContextMap.oneSourceId) && Intrinsics.areEqual(this.guests, orionJAMAnalyticsContinueContextMap.guests) && Intrinsics.areEqual(this.productId, orionJAMAnalyticsContinueContextMap.productId) && Intrinsics.areEqual(this.orionFacilityInfo, orionJAMAnalyticsContinueContextMap.orionFacilityInfo);
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    public final String getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((((((((this.partySize.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.orionFacilityInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJAMAnalyticsContinueContextMap(partySize=" + this.partySize + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", guests=" + this.guests + ", productId=" + this.productId + ", orionFacilityInfo=" + this.orionFacilityInfo + ")";
    }
}
