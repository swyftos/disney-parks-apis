package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template426.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0004R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template426;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "primaryMedia", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getPrimaryMedia", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "", "secondaryMedia", "Ljava/util/List;", "getSecondaryMedia", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "gallery", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "getGallery", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "label", "Ljava/lang/String;", "getLabel", "labelAccessibility", "getLabelAccessibility", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template426 extends Template {
    private final Template414 action;
    private final Template442 gallery;
    private final String label;
    private final String labelAccessibility;
    private final Media primaryMedia;
    private final List<Media> secondaryMedia;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template426)) {
            return false;
        }
        Template426 template426 = (Template426) other;
        return Intrinsics.areEqual(this.primaryMedia, template426.primaryMedia) && Intrinsics.areEqual(this.secondaryMedia, template426.secondaryMedia) && Intrinsics.areEqual(this.gallery, template426.gallery) && Intrinsics.areEqual(this.label, template426.label) && Intrinsics.areEqual(this.labelAccessibility, template426.labelAccessibility) && Intrinsics.areEqual(this.action, template426.action);
    }

    public int hashCode() {
        Media media = this.primaryMedia;
        int iHashCode = (media == null ? 0 : media.hashCode()) * 31;
        List<Media> list = this.secondaryMedia;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.gallery.hashCode()) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.labelAccessibility;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Template414 template414 = this.action;
        return iHashCode4 + (template414 != null ? template414.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template426(primaryMedia=" + this.primaryMedia + ", secondaryMedia=" + this.secondaryMedia + ", gallery=" + this.gallery + ", label=" + this.label + ", labelAccessibility=" + this.labelAccessibility + ", action=" + this.action + ')';
    }

    public final Media getPrimaryMedia() {
        return this.primaryMedia;
    }

    public final List<Media> getSecondaryMedia() {
        return this.secondaryMedia;
    }

    public final Template442 getGallery() {
        return this.gallery;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLabelAccessibility() {
        return this.labelAccessibility;
    }

    public final Template414 getAction() {
        return this.action;
    }
}
