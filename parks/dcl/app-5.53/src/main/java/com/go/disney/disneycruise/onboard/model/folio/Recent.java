package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Recent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/Recent;", "", "footer", "Lcom/go/disney/disneycruise/onboard/model/folio/Footer;", OnBoardMetricsAnalyticsConstants.HEADER, "", "stateAnalytics", "Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;", "dismissAnalytics", "Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/Footer;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;)V", "getFooter", "()Lcom/go/disney/disneycruise/onboard/model/folio/Footer;", "setFooter", "(Lcom/go/disney/disneycruise/onboard/model/folio/Footer;)V", "getHeader", "()Ljava/lang/String;", "setHeader", "(Ljava/lang/String;)V", "getStateAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;", "setStateAnalytics", "(Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalytics;)V", "getDismissAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "setDismissAnalytics", "(Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Recent {
    private DismissAnalytics dismissAnalytics;
    private Footer footer;
    private String header;
    private StateAnalytics stateAnalytics;

    public Recent() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Recent copy$default(Recent recent, Footer footer, String str, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            footer = recent.footer;
        }
        if ((i & 2) != 0) {
            str = recent.header;
        }
        if ((i & 4) != 0) {
            stateAnalytics = recent.stateAnalytics;
        }
        if ((i & 8) != 0) {
            dismissAnalytics = recent.dismissAnalytics;
        }
        return recent.copy(footer, str, stateAnalytics, dismissAnalytics);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StateAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DismissAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Recent copy(Footer footer, String header, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics) {
        return new Recent(footer, header, stateAnalytics, dismissAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Recent)) {
            return false;
        }
        Recent recent = (Recent) other;
        return Intrinsics.areEqual(this.footer, recent.footer) && Intrinsics.areEqual(this.header, recent.header) && Intrinsics.areEqual(this.stateAnalytics, recent.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, recent.dismissAnalytics);
    }

    public int hashCode() {
        Footer footer = this.footer;
        int iHashCode = (footer == null ? 0 : footer.hashCode()) * 31;
        String str = this.header;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        StateAnalytics stateAnalytics = this.stateAnalytics;
        int iHashCode3 = (iHashCode2 + (stateAnalytics == null ? 0 : stateAnalytics.hashCode())) * 31;
        DismissAnalytics dismissAnalytics = this.dismissAnalytics;
        return iHashCode3 + (dismissAnalytics != null ? dismissAnalytics.hashCode() : 0);
    }

    public String toString() {
        return "Recent(footer=" + this.footer + ", header=" + this.header + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
    }

    public Recent(Footer footer, String str, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics) {
        this.footer = footer;
        this.header = str;
        this.stateAnalytics = stateAnalytics;
        this.dismissAnalytics = dismissAnalytics;
    }

    public /* synthetic */ Recent(Footer footer, String str, StateAnalytics stateAnalytics, DismissAnalytics dismissAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : footer, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : stateAnalytics, (i & 8) != 0 ? null : dismissAnalytics);
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final void setFooter(Footer footer) {
        this.footer = footer;
    }

    public final String getHeader() {
        return this.header;
    }

    public final void setHeader(String str) {
        this.header = str;
    }

    public final StateAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final void setStateAnalytics(StateAnalytics stateAnalytics) {
        this.stateAnalytics = stateAnalytics;
    }

    public final DismissAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final void setDismissAnalytics(DismissAnalytics dismissAnalytics) {
        this.dismissAnalytics = dismissAnalytics;
    }
}
