package com.disney.wdpro.ma.das.ui.booking.jam.analytics.maps;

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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0010J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/maps/DasJamAnalyticsScreenLoadContextMap;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/extensions/DasJamGuestModelExtensions;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "pageDetailName", _UrlKt.FRAGMENT_ENCODE_SET, "oneSourceId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getGuests", "()Ljava/util/List;", "getPageDetailName", "()Ljava/lang/String;", "getOneSourceId", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamAnalyticsScreenLoadContextMap implements DasJamGuestModelExtensions {
    public static final int $stable = 8;

    @NotNull
    private final List<DasJamGuestModel> guests;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;

    public DasJamAnalyticsScreenLoadContextMap(@NotNull List<DasJamGuestModel> list, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "guests");
        Intrinsics.checkNotNullParameter(str, "pageDetailName");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        this.guests = list;
        this.pageDetailName = str;
        this.oneSourceId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasJamAnalyticsScreenLoadContextMap copy$default(DasJamAnalyticsScreenLoadContextMap dasJamAnalyticsScreenLoadContextMap, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dasJamAnalyticsScreenLoadContextMap.guests;
        }
        if ((i & 2) != 0) {
            str = dasJamAnalyticsScreenLoadContextMap.pageDetailName;
        }
        if ((i & 4) != 0) {
            str2 = dasJamAnalyticsScreenLoadContextMap.oneSourceId;
        }
        return dasJamAnalyticsScreenLoadContextMap.copy(list, str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("total.partysize", String.valueOf(this.guests.size())), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to(DasJamAnalyticsConstants.KEY_ELIGIBILITY, "Eligible:" + countEligible(this.guests) + ",Ineligible:" + countIneligible(this.guests)), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId)});
    }

    @NotNull
    public final List<DasJamGuestModel> component1() {
        return this.guests;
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
    public final DasJamAnalyticsScreenLoadContextMap copy(@NotNull List<DasJamGuestModel> guests, @NotNull String pageDetailName, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        return new DasJamAnalyticsScreenLoadContextMap(guests, pageDetailName, oneSourceId);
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
        if (!(other instanceof DasJamAnalyticsScreenLoadContextMap)) {
            return false;
        }
        DasJamAnalyticsScreenLoadContextMap dasJamAnalyticsScreenLoadContextMap = (DasJamAnalyticsScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.guests, dasJamAnalyticsScreenLoadContextMap.guests) && Intrinsics.areEqual(this.pageDetailName, dasJamAnalyticsScreenLoadContextMap.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, dasJamAnalyticsScreenLoadContextMap.oneSourceId);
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
        return (((this.guests.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasJamAnalyticsScreenLoadContextMap(guests=" + this.guests + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ")";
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
