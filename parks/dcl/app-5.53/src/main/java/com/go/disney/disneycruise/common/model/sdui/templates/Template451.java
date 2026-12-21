package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template451.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010%\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template451;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getMedia", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "title", "Ljava/lang/String;", "getTitle", "accessibilityTitle", "getAccessibilityTitle", "bodyText", "getBodyText", "accessibilityBodyText", "getAccessibilityBodyText", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "secondaryCta", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "getSecondaryCta", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "primaryCta", "getPrimaryCta", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template451 extends Template {
    private final String accessibilityBodyText;
    private final String accessibilityTitle;
    private final Template414 action;
    private final String bodyText;
    private final Media media;
    private final Template203 primaryCta;
    private final Template203 secondaryCta;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template451)) {
            return false;
        }
        Template451 template451 = (Template451) other;
        return Intrinsics.areEqual(this.media, template451.media) && Intrinsics.areEqual(this.title, template451.title) && Intrinsics.areEqual(this.accessibilityTitle, template451.accessibilityTitle) && Intrinsics.areEqual(this.bodyText, template451.bodyText) && Intrinsics.areEqual(this.accessibilityBodyText, template451.accessibilityBodyText) && Intrinsics.areEqual(this.action, template451.action) && Intrinsics.areEqual(this.secondaryCta, template451.secondaryCta) && Intrinsics.areEqual(this.primaryCta, template451.primaryCta);
    }

    public int hashCode() {
        Media media = this.media;
        int iHashCode = (media == null ? 0 : media.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bodyText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityBodyText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Template414 template414 = this.action;
        int iHashCode6 = (iHashCode5 + (template414 == null ? 0 : template414.hashCode())) * 31;
        Template203 template203 = this.secondaryCta;
        int iHashCode7 = (iHashCode6 + (template203 == null ? 0 : template203.hashCode())) * 31;
        Template203 template204 = this.primaryCta;
        return iHashCode7 + (template204 != null ? template204.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template451(media=" + this.media + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", bodyText=" + this.bodyText + ", accessibilityBodyText=" + this.accessibilityBodyText + ", action=" + this.action + ", secondaryCta=" + this.secondaryCta + ", primaryCta=" + this.primaryCta + ')';
    }

    public final Media getMedia() {
        return this.media;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getBodyText() {
        return this.bodyText;
    }

    public final String getAccessibilityBodyText() {
        return this.accessibilityBodyText;
    }

    public final Template414 getAction() {
        return this.action;
    }

    public final Template203 getSecondaryCta() {
        return this.secondaryCta;
    }

    public final Template203 getPrimaryCta() {
        return this.primaryCta;
    }
}
