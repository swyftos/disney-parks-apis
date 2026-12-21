package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template1001.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template1001;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "label", "Ljava/lang/String;", "getLabel", OnBoardMetricsAnalyticsConstants.ACTION, "getAction", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;", OnBoardMetricsAnalyticsConstants.MEDIA, "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;", "getMedia", "()Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables$Section$Tile$Media;", "icon", "getIcon", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template1001 extends Template {
    private final String action;
    private final String icon;
    private final String label;
    private final HomeScreenContent.Bookables.Section.Tile.Media media;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template1001)) {
            return false;
        }
        Template1001 template1001 = (Template1001) other;
        return Intrinsics.areEqual(this.label, template1001.label) && Intrinsics.areEqual(this.action, template1001.action) && Intrinsics.areEqual(this.media, template1001.media) && Intrinsics.areEqual(this.icon, template1001.icon);
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        HomeScreenContent.Bookables.Section.Tile.Media media = this.media;
        int iHashCode3 = (iHashCode2 + (media == null ? 0 : media.hashCode())) * 31;
        String str3 = this.icon;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template1001(label=" + this.label + ", action=" + this.action + ", media=" + this.media + ", icon=" + this.icon + ')';
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getAction() {
        return this.action;
    }

    public final HomeScreenContent.Bookables.Section.Tile.Media getMedia() {
        return this.media;
    }

    public final String getIcon() {
        return this.icon;
    }
}
