package com.disney.wdpro.ma.das.ui.booking.party_selection.analytics.maps;

import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalyticsConstants;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bJ\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÂ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/analytics/maps/DasPartySelectionContinueContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "partySize", _UrlKt.FRAGMENT_ENCODE_SET, "totalNumGuestsShown", "pageDetailName", _UrlKt.FRAGMENT_ENCODE_SET, "oneSourceId", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "component4", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPartySelectionContinueContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;
    private final int partySize;
    private final int totalNumGuestsShown;

    public DasPartySelectionContinueContextMap(int i, int i2, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "pageDetailName");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        this.partySize = i;
        this.totalNumGuestsShown = i2;
        this.pageDetailName = str;
        this.oneSourceId = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final int getTotalNumGuestsShown() {
        return this.totalNumGuestsShown;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getPageDetailName() {
        return this.pageDetailName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getOneSourceId() {
        return this.oneSourceId;
    }

    public static /* synthetic */ DasPartySelectionContinueContextMap copy$default(DasPartySelectionContinueContextMap dasPartySelectionContinueContextMap, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dasPartySelectionContinueContextMap.partySize;
        }
        if ((i3 & 2) != 0) {
            i2 = dasPartySelectionContinueContextMap.totalNumGuestsShown;
        }
        if ((i3 & 4) != 0) {
            str = dasPartySelectionContinueContextMap.pageDetailName;
        }
        if ((i3 & 8) != 0) {
            str2 = dasPartySelectionContinueContextMap.oneSourceId;
        }
        return dasPartySelectionContinueContextMap.copy(i, i2, str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to("total.partysize", String.valueOf(this.totalNumGuestsShown)), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId)});
    }

    @NotNull
    public final DasPartySelectionContinueContextMap copy(int partySize, int totalNumGuestsShown, @NotNull String pageDetailName, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        return new DasPartySelectionContinueContextMap(partySize, totalNumGuestsShown, pageDetailName, oneSourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPartySelectionContinueContextMap)) {
            return false;
        }
        DasPartySelectionContinueContextMap dasPartySelectionContinueContextMap = (DasPartySelectionContinueContextMap) other;
        return this.partySize == dasPartySelectionContinueContextMap.partySize && this.totalNumGuestsShown == dasPartySelectionContinueContextMap.totalNumGuestsShown && Intrinsics.areEqual(this.pageDetailName, dasPartySelectionContinueContextMap.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, dasPartySelectionContinueContextMap.oneSourceId);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.partySize) * 31) + Integer.hashCode(this.totalNumGuestsShown)) * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasPartySelectionContinueContextMap(partySize=" + this.partySize + ", totalNumGuestsShown=" + this.totalNumGuestsShown + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ")";
    }
}
