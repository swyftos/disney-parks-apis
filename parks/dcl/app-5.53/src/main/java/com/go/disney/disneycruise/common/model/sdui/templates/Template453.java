package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template453.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b+\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b3\u0010\u0019R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b4\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b5\u0010\u0019R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b6\u0010\u0019R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b7\u0010\u0019R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b8\u0010\u0019¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "accessibilityBodyText", "accessibilityTagLabelOnlyContent", "accessibilityTagLabelContent", "accessibilityTagLabelHighlight", "accessibilityTitle", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "bodyText", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "primaryCta", "secondaryCta", "tagLabelOnlyContent", "tagLabelContent", "tagLabelHighlight", "title", "tagLabelTheme", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/Template414;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/Media;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibilityBodyText", "getAccessibilityTagLabelOnlyContent", "getAccessibilityTagLabelContent", "getAccessibilityTagLabelHighlight", "getAccessibilityTitle", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getBodyText", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getMedia", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "getPrimaryCta", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "getSecondaryCta", "getTagLabelOnlyContent", "getTagLabelContent", "getTagLabelHighlight", "getTitle", "getTagLabelTheme", "getState", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template453 extends Template {
    private final String accessibilityBodyText;
    private final String accessibilityTagLabelContent;
    private final String accessibilityTagLabelHighlight;
    private final String accessibilityTagLabelOnlyContent;
    private final String accessibilityTitle;
    private final Template414 action;
    private final String bodyText;
    private final Media media;
    private final Template203 primaryCta;
    private final Template203 secondaryCta;
    private final String state;
    private final String tagLabelContent;
    private final String tagLabelHighlight;
    private final String tagLabelOnlyContent;
    private final String tagLabelTheme;
    private final String title;

    public Template453() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template453)) {
            return false;
        }
        Template453 template453 = (Template453) other;
        return Intrinsics.areEqual(this.accessibilityBodyText, template453.accessibilityBodyText) && Intrinsics.areEqual(this.accessibilityTagLabelOnlyContent, template453.accessibilityTagLabelOnlyContent) && Intrinsics.areEqual(this.accessibilityTagLabelContent, template453.accessibilityTagLabelContent) && Intrinsics.areEqual(this.accessibilityTagLabelHighlight, template453.accessibilityTagLabelHighlight) && Intrinsics.areEqual(this.accessibilityTitle, template453.accessibilityTitle) && Intrinsics.areEqual(this.action, template453.action) && Intrinsics.areEqual(this.bodyText, template453.bodyText) && Intrinsics.areEqual(this.media, template453.media) && Intrinsics.areEqual(this.primaryCta, template453.primaryCta) && Intrinsics.areEqual(this.secondaryCta, template453.secondaryCta) && Intrinsics.areEqual(this.tagLabelOnlyContent, template453.tagLabelOnlyContent) && Intrinsics.areEqual(this.tagLabelContent, template453.tagLabelContent) && Intrinsics.areEqual(this.tagLabelHighlight, template453.tagLabelHighlight) && Intrinsics.areEqual(this.title, template453.title) && Intrinsics.areEqual(this.tagLabelTheme, template453.tagLabelTheme) && Intrinsics.areEqual(this.state, template453.state);
    }

    public int hashCode() {
        String str = this.accessibilityBodyText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibilityTagLabelOnlyContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityTagLabelContent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityTagLabelHighlight;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessibilityTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Template414 template414 = this.action;
        int iHashCode6 = (iHashCode5 + (template414 == null ? 0 : template414.hashCode())) * 31;
        String str6 = this.bodyText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Media media = this.media;
        int iHashCode8 = (iHashCode7 + (media == null ? 0 : media.hashCode())) * 31;
        Template203 template203 = this.primaryCta;
        int iHashCode9 = (iHashCode8 + (template203 == null ? 0 : template203.hashCode())) * 31;
        Template203 template204 = this.secondaryCta;
        int iHashCode10 = (iHashCode9 + (template204 == null ? 0 : template204.hashCode())) * 31;
        String str7 = this.tagLabelOnlyContent;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.tagLabelContent;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.tagLabelHighlight;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.title;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.tagLabelTheme;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.state;
        return iHashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template453(accessibilityBodyText=" + this.accessibilityBodyText + ", accessibilityTagLabelOnlyContent=" + this.accessibilityTagLabelOnlyContent + ", accessibilityTagLabelContent=" + this.accessibilityTagLabelContent + ", accessibilityTagLabelHighlight=" + this.accessibilityTagLabelHighlight + ", accessibilityTitle=" + this.accessibilityTitle + ", action=" + this.action + ", bodyText=" + this.bodyText + ", media=" + this.media + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", tagLabelOnlyContent=" + this.tagLabelOnlyContent + ", tagLabelContent=" + this.tagLabelContent + ", tagLabelHighlight=" + this.tagLabelHighlight + ", title=" + this.title + ", tagLabelTheme=" + this.tagLabelTheme + ", state=" + this.state + ')';
    }

    public /* synthetic */ Template453(String str, String str2, String str3, String str4, String str5, Template414 template414, String str6, Media media, Template203 template203, Template203 template204, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : template414, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : media, (i & 256) != 0 ? null : template203, (i & 512) != 0 ? null : template204, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : str10, (i & 16384) != 0 ? null : str11, (i & 32768) != 0 ? null : str12);
    }

    public final String getAccessibilityBodyText() {
        return this.accessibilityBodyText;
    }

    public final String getAccessibilityTagLabelOnlyContent() {
        return this.accessibilityTagLabelOnlyContent;
    }

    public final String getAccessibilityTagLabelContent() {
        return this.accessibilityTagLabelContent;
    }

    public final String getAccessibilityTagLabelHighlight() {
        return this.accessibilityTagLabelHighlight;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getBodyText() {
        return this.bodyText;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final Template203 getPrimaryCta() {
        return this.primaryCta;
    }

    public final Template203 getSecondaryCta() {
        return this.secondaryCta;
    }

    public final String getTagLabelOnlyContent() {
        return this.tagLabelOnlyContent;
    }

    public final String getTagLabelContent() {
        return this.tagLabelContent;
    }

    public final String getTagLabelHighlight() {
        return this.tagLabelHighlight;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTagLabelTheme() {
        return this.tagLabelTheme;
    }

    public final String getState() {
        return this.state;
    }

    public Template453(String str, String str2, String str3, String str4, String str5, Template414 template414, String str6, Media media, Template203 template203, Template203 template204, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.accessibilityBodyText = str;
        this.accessibilityTagLabelOnlyContent = str2;
        this.accessibilityTagLabelContent = str3;
        this.accessibilityTagLabelHighlight = str4;
        this.accessibilityTitle = str5;
        this.action = template414;
        this.bodyText = str6;
        this.media = media;
        this.primaryCta = template203;
        this.secondaryCta = template204;
        this.tagLabelOnlyContent = str7;
        this.tagLabelContent = str8;
        this.tagLabelHighlight = str9;
        this.title = str10;
        this.tagLabelTheme = str11;
        this.state = str12;
    }
}
