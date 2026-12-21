package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentAccessibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/RecentAccessibility;", "", OnBoardMetricsAnalyticsConstants.HEADER, "", "footer", "Lcom/go/disney/disneycruise/onboard/model/folio/Footer;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/Footer;)V", "getHeader", "()Ljava/lang/String;", "setHeader", "(Ljava/lang/String;)V", "getFooter", "()Lcom/go/disney/disneycruise/onboard/model/folio/Footer;", "setFooter", "(Lcom/go/disney/disneycruise/onboard/model/folio/Footer;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RecentAccessibility {
    private Footer footer;
    private String header;

    /* JADX WARN: Multi-variable type inference failed */
    public RecentAccessibility() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RecentAccessibility copy$default(RecentAccessibility recentAccessibility, String str, Footer footer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recentAccessibility.header;
        }
        if ((i & 2) != 0) {
            footer = recentAccessibility.footer;
        }
        return recentAccessibility.copy(str, footer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    public final RecentAccessibility copy(String header, Footer footer) {
        return new RecentAccessibility(header, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentAccessibility)) {
            return false;
        }
        RecentAccessibility recentAccessibility = (RecentAccessibility) other;
        return Intrinsics.areEqual(this.header, recentAccessibility.header) && Intrinsics.areEqual(this.footer, recentAccessibility.footer);
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Footer footer = this.footer;
        return iHashCode + (footer != null ? footer.hashCode() : 0);
    }

    public String toString() {
        return "RecentAccessibility(header=" + this.header + ", footer=" + this.footer + ")";
    }

    public RecentAccessibility(String str, Footer footer) {
        this.header = str;
        this.footer = footer;
    }

    public /* synthetic */ RecentAccessibility(String str, Footer footer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : footer);
    }

    public final String getHeader() {
        return this.header;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final void setFooter(Footer footer) {
        this.footer = footer;
    }
}
