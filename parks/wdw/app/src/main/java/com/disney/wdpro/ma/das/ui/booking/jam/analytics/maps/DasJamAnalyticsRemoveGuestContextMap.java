package com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps;

import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalyticsConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/maps/DasJamAnalyticsRemoveGuestContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "alertTitle", _UrlKt.FRAGMENT_ENCODE_SET, "alertMessage", "pageDetailName", "conflictMessage", "oneSourceId", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAlertTitle", "()Ljava/lang/String;", "getAlertMessage", "getPageDetailName", "getConflictMessage", "getOneSourceId", "getGuests", "()Ljava/util/List;", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamAnalyticsRemoveGuestContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @NotNull
    private final String conflictMessage;

    @NotNull
    private final List<DasJamGuestModel> guests;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;

    public DasJamAnalyticsRemoveGuestContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<DasJamGuestModel> list) {
        Intrinsics.checkNotNullParameter(str, "alertTitle");
        Intrinsics.checkNotNullParameter(str2, "alertMessage");
        Intrinsics.checkNotNullParameter(str3, "pageDetailName");
        Intrinsics.checkNotNullParameter(str4, "conflictMessage");
        Intrinsics.checkNotNullParameter(str5, "oneSourceId");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.alertTitle = str;
        this.alertMessage = str2;
        this.pageDetailName = str3;
        this.conflictMessage = str4;
        this.oneSourceId = str5;
        this.guests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasJamAnalyticsRemoveGuestContextMap copy$default(DasJamAnalyticsRemoveGuestContextMap dasJamAnalyticsRemoveGuestContextMap, String str, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasJamAnalyticsRemoveGuestContextMap.alertTitle;
        }
        if ((i & 2) != 0) {
            str2 = dasJamAnalyticsRemoveGuestContextMap.alertMessage;
        }
        if ((i & 4) != 0) {
            str3 = dasJamAnalyticsRemoveGuestContextMap.pageDetailName;
        }
        if ((i & 8) != 0) {
            str4 = dasJamAnalyticsRemoveGuestContextMap.conflictMessage;
        }
        if ((i & 16) != 0) {
            str5 = dasJamAnalyticsRemoveGuestContextMap.oneSourceId;
        }
        if ((i & 32) != 0) {
            list = dasJamAnalyticsRemoveGuestContextMap.guests;
        }
        String str6 = str5;
        List list2 = list;
        return dasJamAnalyticsRemoveGuestContextMap.copy(str, str2, str3, str4, str6, list2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ALERT_TITLE, this.alertTitle), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ALERT_MESSAGE, this.alertMessage), TuplesKt.to(DasCommonAnalyticsConstants.KEY_CONFLICT_MESSAGE, this.conflictMessage), TuplesKt.to("search.partysize", String.valueOf(this.guests.size())), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId)});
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
    public final String getPageDetailName() {
        return this.pageDetailName;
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
    public final List<DasJamGuestModel> component6() {
        return this.guests;
    }

    @NotNull
    public final DasJamAnalyticsRemoveGuestContextMap copy(@NotNull String alertTitle, @NotNull String alertMessage, @NotNull String pageDetailName, @NotNull String conflictMessage, @NotNull String oneSourceId, @NotNull List<DasJamGuestModel> guests) {
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new DasJamAnalyticsRemoveGuestContextMap(alertTitle, alertMessage, pageDetailName, conflictMessage, oneSourceId, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasJamAnalyticsRemoveGuestContextMap)) {
            return false;
        }
        DasJamAnalyticsRemoveGuestContextMap dasJamAnalyticsRemoveGuestContextMap = (DasJamAnalyticsRemoveGuestContextMap) other;
        return Intrinsics.areEqual(this.alertTitle, dasJamAnalyticsRemoveGuestContextMap.alertTitle) && Intrinsics.areEqual(this.alertMessage, dasJamAnalyticsRemoveGuestContextMap.alertMessage) && Intrinsics.areEqual(this.pageDetailName, dasJamAnalyticsRemoveGuestContextMap.pageDetailName) && Intrinsics.areEqual(this.conflictMessage, dasJamAnalyticsRemoveGuestContextMap.conflictMessage) && Intrinsics.areEqual(this.oneSourceId, dasJamAnalyticsRemoveGuestContextMap.oneSourceId) && Intrinsics.areEqual(this.guests, dasJamAnalyticsRemoveGuestContextMap.guests);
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
    public final List<DasJamGuestModel> getGuests() {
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

    public int hashCode() {
        return (((((((((this.alertTitle.hashCode() * 31) + this.alertMessage.hashCode()) * 31) + this.pageDetailName.hashCode()) * 31) + this.conflictMessage.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.guests.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasJamAnalyticsRemoveGuestContextMap(alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ", pageDetailName=" + this.pageDetailName + ", conflictMessage=" + this.conflictMessage + ", oneSourceId=" + this.oneSourceId + ", guests=" + this.guests + ")";
    }
}
