package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.ContentCTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Overview.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003JW\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001d¨\u0006-"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/Overview;", "", "description", "", "disclaimer", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Disclaimer;", "emptyStateMessage", "labelCtaAddTip", "ctaButton", "Lcom/go/disney/disneycruise/common/model/ContentCTA;", AnalyticsConstants.LINK, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ContentCTA;Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getDisclaimer", "()Ljava/util/List;", "setDisclaimer", "(Ljava/util/List;)V", "getEmptyStateMessage", "setEmptyStateMessage", "getLabelCtaAddTip", "setLabelCtaAddTip", "getCtaButton", "()Lcom/go/disney/disneycruise/common/model/ContentCTA;", "setCtaButton", "(Lcom/go/disney/disneycruise/common/model/ContentCTA;)V", "getLink", "setLink", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Overview {
    private ContentCTA ctaButton;
    private String description;
    private List<Disclaimer> disclaimer;
    private String emptyStateMessage;
    private String labelCtaAddTip;
    private ContentCTA link;

    public Overview() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Overview copy$default(Overview overview, String str, List list, String str2, String str3, ContentCTA contentCTA, ContentCTA contentCTA2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = overview.description;
        }
        if ((i & 2) != 0) {
            list = overview.disclaimer;
        }
        if ((i & 4) != 0) {
            str2 = overview.emptyStateMessage;
        }
        if ((i & 8) != 0) {
            str3 = overview.labelCtaAddTip;
        }
        if ((i & 16) != 0) {
            contentCTA = overview.ctaButton;
        }
        if ((i & 32) != 0) {
            contentCTA2 = overview.link;
        }
        ContentCTA contentCTA3 = contentCTA;
        ContentCTA contentCTA4 = contentCTA2;
        return overview.copy(str, list, str2, str3, contentCTA3, contentCTA4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<Disclaimer> component2() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmptyStateMessage() {
        return this.emptyStateMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelCtaAddTip() {
        return this.labelCtaAddTip;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContentCTA getCtaButton() {
        return this.ctaButton;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ContentCTA getLink() {
        return this.link;
    }

    public final Overview copy(String description, List<Disclaimer> disclaimer, String emptyStateMessage, String labelCtaAddTip, ContentCTA ctaButton, ContentCTA link) {
        return new Overview(description, disclaimer, emptyStateMessage, labelCtaAddTip, ctaButton, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Overview)) {
            return false;
        }
        Overview overview = (Overview) other;
        return Intrinsics.areEqual(this.description, overview.description) && Intrinsics.areEqual(this.disclaimer, overview.disclaimer) && Intrinsics.areEqual(this.emptyStateMessage, overview.emptyStateMessage) && Intrinsics.areEqual(this.labelCtaAddTip, overview.labelCtaAddTip) && Intrinsics.areEqual(this.ctaButton, overview.ctaButton) && Intrinsics.areEqual(this.link, overview.link);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Disclaimer> list = this.disclaimer;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.emptyStateMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.labelCtaAddTip;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ContentCTA contentCTA = this.ctaButton;
        int iHashCode5 = (iHashCode4 + (contentCTA == null ? 0 : contentCTA.hashCode())) * 31;
        ContentCTA contentCTA2 = this.link;
        return iHashCode5 + (contentCTA2 != null ? contentCTA2.hashCode() : 0);
    }

    public String toString() {
        return "Overview(description=" + this.description + ", disclaimer=" + this.disclaimer + ", emptyStateMessage=" + this.emptyStateMessage + ", labelCtaAddTip=" + this.labelCtaAddTip + ", ctaButton=" + this.ctaButton + ", link=" + this.link + ")";
    }

    public Overview(String str, List<Disclaimer> list, String str2, String str3, ContentCTA contentCTA, ContentCTA contentCTA2) {
        this.description = str;
        this.disclaimer = list;
        this.emptyStateMessage = str2;
        this.labelCtaAddTip = str3;
        this.ctaButton = contentCTA;
        this.link = contentCTA2;
    }

    public /* synthetic */ Overview(String str, List list, String str2, String str3, ContentCTA contentCTA, ContentCTA contentCTA2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : contentCTA, (i & 32) != 0 ? null : contentCTA2);
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final List<Disclaimer> getDisclaimer() {
        return this.disclaimer;
    }

    public final void setDisclaimer(List<Disclaimer> list) {
        this.disclaimer = list;
    }

    public final String getEmptyStateMessage() {
        return this.emptyStateMessage;
    }

    public final void setEmptyStateMessage(String str) {
        this.emptyStateMessage = str;
    }

    public final String getLabelCtaAddTip() {
        return this.labelCtaAddTip;
    }

    public final void setLabelCtaAddTip(String str) {
        this.labelCtaAddTip = str;
    }

    public final ContentCTA getCtaButton() {
        return this.ctaButton;
    }

    public final void setCtaButton(ContentCTA contentCTA) {
        this.ctaButton = contentCTA;
    }

    public final ContentCTA getLink() {
        return this.link;
    }

    public final void setLink(ContentCTA contentCTA) {
        this.link = contentCTA;
    }
}
