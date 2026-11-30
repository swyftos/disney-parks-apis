package com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics.maps;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\nJ\t\u0010\u000b\u001a\u00020\u0003HÂ\u0003J\t\u0010\f\u001a\u00020\u0005HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÂ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/analytics/maps/DasPrimarySelectionContinueContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "partySize", _UrlKt.FRAGMENT_ENCODE_SET, "pageDetailName", _UrlKt.FRAGMENT_ENCODE_SET, "oneSourceId", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPrimarySelectionContinueContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;
    private final int partySize;

    public DasPrimarySelectionContinueContextMap(int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "pageDetailName");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        this.partySize = i;
        this.pageDetailName = str;
        this.oneSourceId = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getPageDetailName() {
        return this.pageDetailName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getOneSourceId() {
        return this.oneSourceId;
    }

    public static /* synthetic */ DasPrimarySelectionContinueContextMap copy$default(DasPrimarySelectionContinueContextMap dasPrimarySelectionContinueContextMap, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dasPrimarySelectionContinueContextMap.partySize;
        }
        if ((i2 & 2) != 0) {
            str = dasPrimarySelectionContinueContextMap.pageDetailName;
        }
        if ((i2 & 4) != 0) {
            str2 = dasPrimarySelectionContinueContextMap.oneSourceId;
        }
        return dasPrimarySelectionContinueContextMap.copy(i, str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId)});
    }

    @NotNull
    public final DasPrimarySelectionContinueContextMap copy(int partySize, @NotNull String pageDetailName, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        return new DasPrimarySelectionContinueContextMap(partySize, pageDetailName, oneSourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPrimarySelectionContinueContextMap)) {
            return false;
        }
        DasPrimarySelectionContinueContextMap dasPrimarySelectionContinueContextMap = (DasPrimarySelectionContinueContextMap) other;
        return this.partySize == dasPrimarySelectionContinueContextMap.partySize && Intrinsics.areEqual(this.pageDetailName, dasPrimarySelectionContinueContextMap.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, dasPrimarySelectionContinueContextMap.oneSourceId);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.partySize) * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasPrimarySelectionContinueContextMap(partySize=" + this.partySize + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ")";
    }
}
