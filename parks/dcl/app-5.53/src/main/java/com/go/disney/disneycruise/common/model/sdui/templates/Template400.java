package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template400.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0004R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template400;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getMedia", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "title", "Ljava/lang/String;", "getTitle", "accessibilityTitle", "getAccessibilityTitle", "statusText", "getStatusText", "assemblyStationCode", "getAssemblyStationCode", "accessibilityStatusText", "getAccessibilityStatusText", "statusIcon", "getStatusIcon", "statusIconColor", "getStatusIconColor", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "mainCta", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "getMainCta", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template400 extends Template {
    private final String accessibilityStatusText;
    private final String accessibilityTitle;
    private final Template414 action;
    private final String assemblyStationCode;
    private final Template203 mainCta;
    private final Media media;
    private final String statusIcon;
    private final String statusIconColor;
    private final String statusText;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template400)) {
            return false;
        }
        Template400 template400 = (Template400) other;
        return Intrinsics.areEqual(this.media, template400.media) && Intrinsics.areEqual(this.title, template400.title) && Intrinsics.areEqual(this.accessibilityTitle, template400.accessibilityTitle) && Intrinsics.areEqual(this.statusText, template400.statusText) && Intrinsics.areEqual(this.assemblyStationCode, template400.assemblyStationCode) && Intrinsics.areEqual(this.accessibilityStatusText, template400.accessibilityStatusText) && Intrinsics.areEqual(this.statusIcon, template400.statusIcon) && Intrinsics.areEqual(this.statusIconColor, template400.statusIconColor) && Intrinsics.areEqual(this.action, template400.action) && Intrinsics.areEqual(this.mainCta, template400.mainCta);
    }

    public int hashCode() {
        Media media = this.media;
        int iHashCode = (media == null ? 0 : media.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.assemblyStationCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessibilityStatusText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.statusIcon;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.statusIconColor;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Template414 template414 = this.action;
        int iHashCode9 = (iHashCode8 + (template414 == null ? 0 : template414.hashCode())) * 31;
        Template203 template203 = this.mainCta;
        return iHashCode9 + (template203 != null ? template203.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template400(media=" + this.media + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", statusText=" + this.statusText + ", assemblyStationCode=" + this.assemblyStationCode + ", accessibilityStatusText=" + this.accessibilityStatusText + ", statusIcon=" + this.statusIcon + ", statusIconColor=" + this.statusIconColor + ", action=" + this.action + ", mainCta=" + this.mainCta + ')';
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

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getAssemblyStationCode() {
        return this.assemblyStationCode;
    }

    public final String getAccessibilityStatusText() {
        return this.accessibilityStatusText;
    }

    public final String getStatusIcon() {
        return this.statusIcon;
    }

    public final String getStatusIconColor() {
        return this.statusIconColor;
    }

    public final Template414 getAction() {
        return this.action;
    }

    public final Template203 getMainCta() {
        return this.mainCta;
    }
}
