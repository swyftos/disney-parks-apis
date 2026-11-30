package com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.maps;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bJ\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/maps/DasReviewConfirmImportantDetailsContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "attractionName", _UrlKt.FRAGMENT_ENCODE_SET, "onesourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasReviewConfirmImportantDetailsContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String onesourceId;

    public DasReviewConfirmImportantDetailsContextMap(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "onesourceId");
        this.attractionName = str;
        this.onesourceId = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getAttractionName() {
        return this.attractionName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getOnesourceId() {
        return this.onesourceId;
    }

    public static /* synthetic */ DasReviewConfirmImportantDetailsContextMap copy$default(DasReviewConfirmImportantDetailsContextMap dasReviewConfirmImportantDetailsContextMap, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasReviewConfirmImportantDetailsContextMap.attractionName;
        }
        if ((i & 2) != 0) {
            str2 = dasReviewConfirmImportantDetailsContextMap.onesourceId;
        }
        return dasReviewConfirmImportantDetailsContextMap.copy(str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.onesourceId)});
    }

    @NotNull
    public final DasReviewConfirmImportantDetailsContextMap copy(@NotNull String attractionName, @NotNull String onesourceId) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(onesourceId, "onesourceId");
        return new DasReviewConfirmImportantDetailsContextMap(attractionName, onesourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasReviewConfirmImportantDetailsContextMap)) {
            return false;
        }
        DasReviewConfirmImportantDetailsContextMap dasReviewConfirmImportantDetailsContextMap = (DasReviewConfirmImportantDetailsContextMap) other;
        return Intrinsics.areEqual(this.attractionName, dasReviewConfirmImportantDetailsContextMap.attractionName) && Intrinsics.areEqual(this.onesourceId, dasReviewConfirmImportantDetailsContextMap.onesourceId);
    }

    public int hashCode() {
        return (this.attractionName.hashCode() * 31) + this.onesourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasReviewConfirmImportantDetailsContextMap(attractionName=" + this.attractionName + ", onesourceId=" + this.onesourceId + ")";
    }
}
