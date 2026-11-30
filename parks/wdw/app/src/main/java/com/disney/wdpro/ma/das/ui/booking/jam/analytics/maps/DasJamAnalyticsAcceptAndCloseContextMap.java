package com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps;

import com.disney.wdpro.ma.das.ui.booking.jam.analytics.DasJamAcceptAndCloseAnalyticsData;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.DasJamAnalyticsConstants;
import com.disney.wdpro.ma.das.ui.booking.jam.analytics.extensions.DasJamGuestModelExtensions;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalyticsConstants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/maps/DasJamAnalyticsAcceptAndCloseContextMap;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/extensions/DasJamGuestModelExtensions;", "data", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;)V", "getData", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/DasJamAcceptAndCloseAnalyticsData;", "build", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamAnalyticsAcceptAndCloseContextMap implements DasJamGuestModelExtensions {
    public static final int $stable = 8;

    @NotNull
    private final DasJamAcceptAndCloseAnalyticsData data;

    public DasJamAnalyticsAcceptAndCloseContextMap(@NotNull DasJamAcceptAndCloseAnalyticsData dasJamAcceptAndCloseAnalyticsData) {
        Intrinsics.checkNotNullParameter(dasJamAcceptAndCloseAnalyticsData, "data");
        this.data = dasJamAcceptAndCloseAnalyticsData;
    }

    public static /* synthetic */ DasJamAnalyticsAcceptAndCloseContextMap copy$default(DasJamAnalyticsAcceptAndCloseContextMap dasJamAnalyticsAcceptAndCloseContextMap, DasJamAcceptAndCloseAnalyticsData dasJamAcceptAndCloseAnalyticsData, int i, Object obj) {
        if ((i & 1) != 0) {
            dasJamAcceptAndCloseAnalyticsData = dasJamAnalyticsAcceptAndCloseContextMap.data;
        }
        return dasJamAnalyticsAcceptAndCloseContextMap.copy(dasJamAcceptAndCloseAnalyticsData);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ALERT_TITLE, this.data.getAlertTitle()), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ALERT_MESSAGE, this.data.getAlertMessage()), TuplesKt.to(DasCommonAnalyticsConstants.KEY_CONFLICT_MESSAGE, this.data.getConflictMessage()), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.data.getPageDetailName()), TuplesKt.to(DasJamAnalyticsConstants.KEY_ELIGIBILITY, "Eligible:" + countEligible(this.data.getGuests()) + ",Ineligible:" + countIneligible(this.data.getGuests())), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.data.getOneSourceId())});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DasJamAcceptAndCloseAnalyticsData getData() {
        return this.data;
    }

    @NotNull
    public final DasJamAnalyticsAcceptAndCloseContextMap copy(@NotNull DasJamAcceptAndCloseAnalyticsData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new DasJamAnalyticsAcceptAndCloseContextMap(data);
    }

    @Override // com.disney.wdpro.ma.das.ui.booking.jam.analytics.extensions.DasJamGuestModelExtensions
    public /* bridge */ int countEligible(@NotNull List<DasJamGuestModel> list) {
        return super.countEligible(list);
    }

    @Override // com.disney.wdpro.ma.das.ui.booking.jam.analytics.extensions.DasJamGuestModelExtensions
    public /* bridge */ int countIneligible(@NotNull List<DasJamGuestModel> list) {
        return super.countIneligible(list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DasJamAnalyticsAcceptAndCloseContextMap) && Intrinsics.areEqual(this.data, ((DasJamAnalyticsAcceptAndCloseContextMap) other).data);
    }

    @NotNull
    public final DasJamAcceptAndCloseAnalyticsData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasJamAnalyticsAcceptAndCloseContextMap(data=" + this.data + ")";
    }

    @Override // com.disney.wdpro.ma.das.ui.booking.jam.analytics.extensions.DasJamGuestModelExtensions
    public /* bridge */ int countEligible(@NotNull Set<DasJamGuestModel> set) {
        return super.countEligible(set);
    }

    @Override // com.disney.wdpro.ma.das.ui.booking.jam.analytics.extensions.DasJamGuestModelExtensions
    public /* bridge */ int countIneligible(@NotNull Set<DasJamGuestModel> set) {
        return super.countIneligible(set);
    }
}
