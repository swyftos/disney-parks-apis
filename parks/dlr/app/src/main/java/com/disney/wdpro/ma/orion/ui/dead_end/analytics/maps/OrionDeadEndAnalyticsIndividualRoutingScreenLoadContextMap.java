package com.disney.wdpro.ma.orion.ui.dead_end.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.dead_end.analytics.maps.OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001bJ\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jk\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/analytics/maps/OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap;", "", "alertTitle", "", "alertMessage", "conflictMessage", "parkName", "searchWindowDays", "", "searchDate", "currentAttraction", "facilityId", "eVar36", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlertTitle", "()Ljava/lang/String;", "getAlertMessage", "getConflictMessage", "getParkName", "getSearchWindowDays", "()I", "getSearchDate", "getCurrentAttraction", "getFacilityId", "getEVar36", "build", "", "getProductString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/dead_end/analytics/maps/OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,64:1\n504#2,7:65\n*S KotlinDebug\n*F\n+ 1 OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/dead_end/analytics/maps/OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap\n*L\n48#1:65,7\n*E\n"})
public final /* data */ class OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @NotNull
    private final String conflictMessage;

    @Nullable
    private final String currentAttraction;

    @NotNull
    private final String eVar36;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String parkName;

    @Nullable
    private final String searchDate;
    private final int searchWindowDays;

    public OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, int i, @Nullable String str5, @Nullable String str6, @Nullable String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "alertTitle");
        Intrinsics.checkNotNullParameter(str2, "alertMessage");
        Intrinsics.checkNotNullParameter(str3, "conflictMessage");
        Intrinsics.checkNotNullParameter(str8, "eVar36");
        this.alertTitle = str;
        this.alertMessage = str2;
        this.conflictMessage = str3;
        this.parkName = str4;
        this.searchWindowDays = i;
        this.searchDate = str5;
        this.currentAttraction = str6;
        this.facilityId = str7;
        this.eVar36 = str8;
    }

    public static /* synthetic */ OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap copy$default(OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.alertTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.alertMessage;
        }
        if ((i2 & 4) != 0) {
            str3 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.conflictMessage;
        }
        if ((i2 & 8) != 0) {
            str4 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.parkName;
        }
        if ((i2 & 16) != 0) {
            i = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.searchWindowDays;
        }
        if ((i2 & 32) != 0) {
            str5 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.searchDate;
        }
        if ((i2 & 64) != 0) {
            str6 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.currentAttraction;
        }
        if ((i2 & 128) != 0) {
            str7 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.facilityId;
        }
        if ((i2 & 256) != 0) {
            str8 = orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.eVar36;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        int i3 = i;
        String str13 = str3;
        return orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.copy(str, str2, str13, str4, i3, str11, str12, str9, str10);
    }

    private final String getProductString(String facilityId, final String eVar36) {
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", facilityId, 1, (String) null, new Function1() { // from class: a10.a
            public final Object invoke(Object obj) {
                return OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.getProductString$lambda$0(eVar36, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductString$lambda$0(String str, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar(str);
        return Unit.INSTANCE;
    }

    @NotNull
    public final Map<String, String> build() {
        Pair pair = TuplesKt.to("location", this.parkName);
        Pair pair2 = TuplesKt.to("search.windowdays", String.valueOf(this.searchWindowDays));
        Pair pair3 = TuplesKt.to("search.date", this.searchDate);
        String str = this.facilityId;
        if (str == null) {
            str = "";
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("&&products", getProductString(str, this.eVar36)), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.currentAttraction), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityId), TuplesKt.to("alert.title", this.alertTitle), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("conflict.message", this.conflictMessage), TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapMutableMapOf.entrySet()) {
            if (((String) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCurrentAttraction() {
        return this.currentAttraction;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEVar36() {
        return this.eVar36;
    }

    @NotNull
    public final OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap copy(@NotNull String alertTitle, @NotNull String alertMessage, @NotNull String conflictMessage, @Nullable String parkName, int searchWindowDays, @Nullable String searchDate, @Nullable String currentAttraction, @Nullable String facilityId, @NotNull String eVar36) {
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(eVar36, "eVar36");
        return new OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap(alertTitle, alertMessage, conflictMessage, parkName, searchWindowDays, searchDate, currentAttraction, facilityId, eVar36);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap)) {
            return false;
        }
        OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap = (OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.alertTitle, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.alertTitle) && Intrinsics.areEqual(this.alertMessage, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.alertMessage) && Intrinsics.areEqual(this.conflictMessage, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.conflictMessage) && Intrinsics.areEqual(this.parkName, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.parkName) && this.searchWindowDays == orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.searchWindowDays && Intrinsics.areEqual(this.searchDate, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.currentAttraction, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.currentAttraction) && Intrinsics.areEqual(this.facilityId, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.facilityId) && Intrinsics.areEqual(this.eVar36, orionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap.eVar36);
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

    @Nullable
    public final String getCurrentAttraction() {
        return this.currentAttraction;
    }

    @NotNull
    public final String getEVar36() {
        return this.eVar36;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    @Nullable
    public final String getSearchDate() {
        return this.searchDate;
    }

    public final int getSearchWindowDays() {
        return this.searchWindowDays;
    }

    public int hashCode() {
        int iHashCode = ((((this.alertTitle.hashCode() * 31) + this.alertMessage.hashCode()) * 31) + this.conflictMessage.hashCode()) * 31;
        String str = this.parkName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.searchWindowDays)) * 31;
        String str2 = this.searchDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currentAttraction;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facilityId;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.eVar36.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap(alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ", conflictMessage=" + this.conflictMessage + ", parkName=" + this.parkName + ", searchWindowDays=" + this.searchWindowDays + ", searchDate=" + this.searchDate + ", currentAttraction=" + this.currentAttraction + ", facilityId=" + this.facilityId + ", eVar36=" + this.eVar36 + ")";
    }

    public /* synthetic */ OrionDeadEndAnalyticsIndividualRoutingScreenLoadContextMap(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? 0 : i, str5, str6, str7, str8);
    }
}
