package com.disney.wdpro.ma.orion.ui.jam.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.analytics.maps.OrionJAMAnalyticsRemoveGuestContextMap;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsRemoveGuestContextMap;", "", "alertTitle", "", "pageDetailName", "alertMessage", "conflictMessage", "oneSourceId", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "productId", "facilityType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V", "getAlertTitle", "()Ljava/lang/String;", "getPageDetailName", "getAlertMessage", "getConflictMessage", "getOneSourceId", "getGuests", "()Ljava/util/Set;", "getProductId", "getFacilityType", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJAMAnalyticsRemoveGuestContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJAMAnalyticsRemoveGuestContextMap.kt\ncom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsRemoveGuestContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1761#2,3:54\n*S KotlinDebug\n*F\n+ 1 OrionJAMAnalyticsRemoveGuestContextMap.kt\ncom/disney/wdpro/ma/orion/ui/jam/analytics/maps/OrionJAMAnalyticsRemoveGuestContextMap\n*L\n34#1:54,3\n*E\n"})
public final /* data */ class OrionJAMAnalyticsRemoveGuestContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @NotNull
    private final String conflictMessage;

    @NotNull
    private final String facilityType;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final String productId;

    public OrionJAMAnalyticsRemoveGuestContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull Set<OrionGuestModel> set, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "alertTitle");
        Intrinsics.checkNotNullParameter(str2, "pageDetailName");
        Intrinsics.checkNotNullParameter(str3, "alertMessage");
        Intrinsics.checkNotNullParameter(str4, "conflictMessage");
        Intrinsics.checkNotNullParameter(str5, "oneSourceId");
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(str6, "productId");
        Intrinsics.checkNotNullParameter(str7, "facilityType");
        this.alertTitle = str;
        this.pageDetailName = str2;
        this.alertMessage = str3;
        this.conflictMessage = str4;
        this.oneSourceId = str5;
        this.guests = set;
        this.productId = str6;
        this.facilityType = str7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionJAMAnalyticsRemoveGuestContextMap orionJAMAnalyticsRemoveGuestContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        Set<OrionGuestModel> set = orionJAMAnalyticsRemoveGuestContextMap.guests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent("event140=1");
                    break;
                }
            }
        }
        builder.addConversionVar("eVar36=:" + orionJAMAnalyticsRemoveGuestContextMap.facilityType);
        builder.addConversionVar("eVar104=" + orionJAMAnalyticsRemoveGuestContextMap.guests.size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionJAMAnalyticsRemoveGuestContextMap copy$default(OrionJAMAnalyticsRemoveGuestContextMap orionJAMAnalyticsRemoveGuestContextMap, String str, String str2, String str3, String str4, String str5, Set set, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionJAMAnalyticsRemoveGuestContextMap.alertTitle;
        }
        if ((i & 2) != 0) {
            str2 = orionJAMAnalyticsRemoveGuestContextMap.pageDetailName;
        }
        if ((i & 4) != 0) {
            str3 = orionJAMAnalyticsRemoveGuestContextMap.alertMessage;
        }
        if ((i & 8) != 0) {
            str4 = orionJAMAnalyticsRemoveGuestContextMap.conflictMessage;
        }
        if ((i & 16) != 0) {
            str5 = orionJAMAnalyticsRemoveGuestContextMap.oneSourceId;
        }
        if ((i & 32) != 0) {
            set = orionJAMAnalyticsRemoveGuestContextMap.guests;
        }
        if ((i & 64) != 0) {
            str6 = orionJAMAnalyticsRemoveGuestContextMap.productId;
        }
        if ((i & 128) != 0) {
            str7 = orionJAMAnalyticsRemoveGuestContextMap.facilityType;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        Set set2 = set;
        return orionJAMAnalyticsRemoveGuestContextMap.copy(str, str2, str3, str4, str10, set2, str8, str9);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("alert.title", this.alertTitle), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("conflict.message", this.conflictMessage), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.guests.size(), (String) null, new Function1() { // from class: o10.b
            public final Object invoke(Object obj) {
                return OrionJAMAnalyticsRemoveGuestContextMap.build$lambda$0(this.a, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final Set<OrionGuestModel> component6() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    public final OrionJAMAnalyticsRemoveGuestContextMap copy(@NotNull String alertTitle, @NotNull String pageDetailName, @NotNull String alertMessage, @NotNull String conflictMessage, @NotNull String oneSourceId, @NotNull Set<OrionGuestModel> guests, @NotNull String productId, @NotNull String facilityType) {
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        return new OrionJAMAnalyticsRemoveGuestContextMap(alertTitle, pageDetailName, alertMessage, conflictMessage, oneSourceId, guests, productId, facilityType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJAMAnalyticsRemoveGuestContextMap)) {
            return false;
        }
        OrionJAMAnalyticsRemoveGuestContextMap orionJAMAnalyticsRemoveGuestContextMap = (OrionJAMAnalyticsRemoveGuestContextMap) other;
        return Intrinsics.areEqual(this.alertTitle, orionJAMAnalyticsRemoveGuestContextMap.alertTitle) && Intrinsics.areEqual(this.pageDetailName, orionJAMAnalyticsRemoveGuestContextMap.pageDetailName) && Intrinsics.areEqual(this.alertMessage, orionJAMAnalyticsRemoveGuestContextMap.alertMessage) && Intrinsics.areEqual(this.conflictMessage, orionJAMAnalyticsRemoveGuestContextMap.conflictMessage) && Intrinsics.areEqual(this.oneSourceId, orionJAMAnalyticsRemoveGuestContextMap.oneSourceId) && Intrinsics.areEqual(this.guests, orionJAMAnalyticsRemoveGuestContextMap.guests) && Intrinsics.areEqual(this.productId, orionJAMAnalyticsRemoveGuestContextMap.productId) && Intrinsics.areEqual(this.facilityType, orionJAMAnalyticsRemoveGuestContextMap.facilityType);
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    public final String getFacilityType() {
        return this.facilityType;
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
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((((((((((((this.alertTitle.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.alertMessage.hashCode()) * 31) + this.conflictMessage.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.facilityType.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJAMAnalyticsRemoveGuestContextMap(alertTitle=" + this.alertTitle + ", pageDetailName=" + this.pageDetailName + ", alertMessage=" + this.alertMessage + ", conflictMessage=" + this.conflictMessage + ", oneSourceId=" + this.oneSourceId + ", guests=" + this.guests + ", productId=" + this.productId + ", facilityType=" + this.facilityType + ")";
    }
}
