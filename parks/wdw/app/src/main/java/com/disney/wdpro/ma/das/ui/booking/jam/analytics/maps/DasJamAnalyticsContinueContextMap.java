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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/maps/DasJamAnalyticsContinueContextMap;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/extensions/DasJamGuestModelExtensions;", "partySize", _UrlKt.FRAGMENT_ENCODE_SET, "pageDetailName", "oneSourceId", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "getPartySize", "()Ljava/lang/String;", "getPageDetailName", "getOneSourceId", "getGuests", "()Ljava/util/Set;", "build", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "component4", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamAnalyticsContinueContextMap implements DasJamGuestModelExtensions {
    public static final int $stable = 8;

    @NotNull
    private final Set<DasJamGuestModel> guests;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final String partySize;

    public DasJamAnalyticsContinueContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Set<DasJamGuestModel> set) {
        Intrinsics.checkNotNullParameter(str, "partySize");
        Intrinsics.checkNotNullParameter(str2, "pageDetailName");
        Intrinsics.checkNotNullParameter(str3, "oneSourceId");
        Intrinsics.checkNotNullParameter(set, "guests");
        this.partySize = str;
        this.pageDetailName = str2;
        this.oneSourceId = str3;
        this.guests = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasJamAnalyticsContinueContextMap copy$default(DasJamAnalyticsContinueContextMap dasJamAnalyticsContinueContextMap, String str, String str2, String str3, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasJamAnalyticsContinueContextMap.partySize;
        }
        if ((i & 2) != 0) {
            str2 = dasJamAnalyticsContinueContextMap.pageDetailName;
        }
        if ((i & 4) != 0) {
            str3 = dasJamAnalyticsContinueContextMap.oneSourceId;
        }
        if ((i & 8) != 0) {
            set = dasJamAnalyticsContinueContextMap.guests;
        }
        return dasJamAnalyticsContinueContextMap.copy(str, str2, str3, set);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("party.size", String.valueOf(this.guests.size())), TuplesKt.to(DasCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.pageDetailName), TuplesKt.to(DasJamAnalyticsConstants.KEY_ELIGIBILITY, "Eligible:" + countEligible(this.guests) + ",Ineligible:" + countIneligible(this.guests)), TuplesKt.to(DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId)});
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
    public final Set<DasJamGuestModel> component4() {
        return this.guests;
    }

    @NotNull
    public final DasJamAnalyticsContinueContextMap copy(@NotNull String partySize, @NotNull String pageDetailName, @NotNull String oneSourceId, @NotNull Set<DasJamGuestModel> guests) {
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new DasJamAnalyticsContinueContextMap(partySize, pageDetailName, oneSourceId, guests);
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
        if (!(other instanceof DasJamAnalyticsContinueContextMap)) {
            return false;
        }
        DasJamAnalyticsContinueContextMap dasJamAnalyticsContinueContextMap = (DasJamAnalyticsContinueContextMap) other;
        return Intrinsics.areEqual(this.partySize, dasJamAnalyticsContinueContextMap.partySize) && Intrinsics.areEqual(this.pageDetailName, dasJamAnalyticsContinueContextMap.pageDetailName) && Intrinsics.areEqual(this.oneSourceId, dasJamAnalyticsContinueContextMap.oneSourceId) && Intrinsics.areEqual(this.guests, dasJamAnalyticsContinueContextMap.guests);
    }

    @NotNull
    public final Set<DasJamGuestModel> getGuests() {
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
    public final String getPartySize() {
        return this.partySize;
    }

    public int hashCode() {
        return (((((this.partySize.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.guests.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasJamAnalyticsContinueContextMap(partySize=" + this.partySize + ", pageDetailName=" + this.pageDetailName + ", oneSourceId=" + this.oneSourceId + ", guests=" + this.guests + ")";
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
