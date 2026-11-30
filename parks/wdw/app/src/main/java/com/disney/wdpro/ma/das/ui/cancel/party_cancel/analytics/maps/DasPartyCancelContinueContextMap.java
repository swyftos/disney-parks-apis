package com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.maps;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.analytics.DasPartyCancelAnalyticsConstants;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007J\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\bHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/analytics/maps/DasPartyCancelContinueContextMap;", _UrlKt.FRAGMENT_ENCODE_SET, "partySize", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(I)V", "build", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPartyCancelContinueContextMap {
    public static final int $stable = 0;
    private final int partySize;

    public DasPartyCancelContinueContextMap(int i) {
        this.partySize = i;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final int getPartySize() {
        return this.partySize;
    }

    public static /* synthetic */ DasPartyCancelContinueContextMap copy$default(DasPartyCancelContinueContextMap dasPartyCancelContinueContextMap, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dasPartyCancelContinueContextMap.partySize;
        }
        return dasPartyCancelContinueContextMap.copy(i);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasPartyCancelAnalyticsConstants.VALUE_CANCEL_LINK_CATEGORY), TuplesKt.to("party.size", String.valueOf(this.partySize))});
    }

    @NotNull
    public final DasPartyCancelContinueContextMap copy(int partySize) {
        return new DasPartyCancelContinueContextMap(partySize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DasPartyCancelContinueContextMap) && this.partySize == ((DasPartyCancelContinueContextMap) other).partySize;
    }

    public int hashCode() {
        return Integer.hashCode(this.partySize);
    }

    @NotNull
    public String toString() {
        return "DasPartyCancelContinueContextMap(partySize=" + this.partySize + ")";
    }
}
