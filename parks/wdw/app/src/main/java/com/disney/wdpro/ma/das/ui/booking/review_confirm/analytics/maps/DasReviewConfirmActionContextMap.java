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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fJ\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÂ\u0003J;\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/maps/DasReviewConfirmActionContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "partySize", _UrlKt.FRAGMENT_ENCODE_SET, "attractionName", _UrlKt.FRAGMENT_ENCODE_SET, "entityType", "onesourceId", DasCommonAnalyticsConstants.KEY_LOCATION, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "component4", "component5", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasReviewConfirmActionContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String entityType;

    @NotNull
    private final String location;

    @NotNull
    private final String onesourceId;
    private final int partySize;

    public DasReviewConfirmActionContextMap(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "entityType");
        Intrinsics.checkNotNullParameter(str3, "onesourceId");
        Intrinsics.checkNotNullParameter(str4, DasCommonAnalyticsConstants.KEY_LOCATION);
        this.partySize = i;
        this.attractionName = str;
        this.entityType = str2;
        this.onesourceId = str3;
        this.location = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getAttractionName() {
        return this.attractionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getOnesourceId() {
        return this.onesourceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    public static /* synthetic */ DasReviewConfirmActionContextMap copy$default(DasReviewConfirmActionContextMap dasReviewConfirmActionContextMap, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dasReviewConfirmActionContextMap.partySize;
        }
        if ((i2 & 2) != 0) {
            str = dasReviewConfirmActionContextMap.attractionName;
        }
        if ((i2 & 4) != 0) {
            str2 = dasReviewConfirmActionContextMap.entityType;
        }
        if ((i2 & 8) != 0) {
            str3 = dasReviewConfirmActionContextMap.onesourceId;
        }
        if ((i2 & 16) != 0) {
            str4 = dasReviewConfirmActionContextMap.location;
        }
        String str5 = str4;
        String str6 = str2;
        return dasReviewConfirmActionContextMap.copy(i, str, str6, str3, str5);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ENTITY_TYPE, this.entityType), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.onesourceId), TuplesKt.to(DasCommonAnalyticsConstants.KEY_LOCATION, this.location)});
    }

    @NotNull
    public final DasReviewConfirmActionContextMap copy(int partySize, @NotNull String attractionName, @NotNull String entityType, @NotNull String onesourceId, @NotNull String location) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(onesourceId, "onesourceId");
        Intrinsics.checkNotNullParameter(location, DasCommonAnalyticsConstants.KEY_LOCATION);
        return new DasReviewConfirmActionContextMap(partySize, attractionName, entityType, onesourceId, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasReviewConfirmActionContextMap)) {
            return false;
        }
        DasReviewConfirmActionContextMap dasReviewConfirmActionContextMap = (DasReviewConfirmActionContextMap) other;
        return this.partySize == dasReviewConfirmActionContextMap.partySize && Intrinsics.areEqual(this.attractionName, dasReviewConfirmActionContextMap.attractionName) && Intrinsics.areEqual(this.entityType, dasReviewConfirmActionContextMap.entityType) && Intrinsics.areEqual(this.onesourceId, dasReviewConfirmActionContextMap.onesourceId) && Intrinsics.areEqual(this.location, dasReviewConfirmActionContextMap.location);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.partySize) * 31) + this.attractionName.hashCode()) * 31) + this.entityType.hashCode()) * 31) + this.onesourceId.hashCode()) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasReviewConfirmActionContextMap(partySize=" + this.partySize + ", attractionName=" + this.attractionName + ", entityType=" + this.entityType + ", onesourceId=" + this.onesourceId + ", location=" + this.location + ")";
    }
}
