package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template442;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GalleryPreviewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "primaryMedia", "", "secondaryMedia", "", "label", "labelAccessibility", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "gallery", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "<init>", "(Lcom/go/disney/disneycruise/common/model/sdui/Media;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/common/model/sdui/Media;", "getPrimaryMedia", "()Lcom/go/disney/disneycruise/common/model/sdui/Media;", "Ljava/util/List;", "getSecondaryMedia", "()Ljava/util/List;", "Ljava/lang/String;", "getLabel", "getLabelAccessibility", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "getGallery", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template442;", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GalleryPreviewRM implements RecyclerViewType {
    private final ActionEvent action;
    private final Template442 gallery;
    private final String label;
    private final String labelAccessibility;
    private final Media primaryMedia;
    private final List<Media> secondaryMedia;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryPreviewRM)) {
            return false;
        }
        GalleryPreviewRM galleryPreviewRM = (GalleryPreviewRM) other;
        return Intrinsics.areEqual(this.primaryMedia, galleryPreviewRM.primaryMedia) && Intrinsics.areEqual(this.secondaryMedia, galleryPreviewRM.secondaryMedia) && Intrinsics.areEqual(this.label, galleryPreviewRM.label) && Intrinsics.areEqual(this.labelAccessibility, galleryPreviewRM.labelAccessibility) && Intrinsics.areEqual(this.gallery, galleryPreviewRM.gallery) && Intrinsics.areEqual(this.action, galleryPreviewRM.action);
    }

    public int getViewType() {
        return 175;
    }

    public int hashCode() {
        Media media = this.primaryMedia;
        int iHashCode = (media == null ? 0 : media.hashCode()) * 31;
        List<Media> list = this.secondaryMedia;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.labelAccessibility;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.gallery.hashCode()) * 31;
        ActionEvent actionEvent = this.action;
        return iHashCode4 + (actionEvent != null ? actionEvent.hashCode() : 0);
    }

    public String toString() {
        return "GalleryPreviewRM(primaryMedia=" + this.primaryMedia + ", secondaryMedia=" + this.secondaryMedia + ", label=" + this.label + ", labelAccessibility=" + this.labelAccessibility + ", gallery=" + this.gallery + ", action=" + this.action + ')';
    }

    public GalleryPreviewRM(Media media, List<Media> list, String str, String str2, Template442 template442, ActionEvent actionEvent) {
        Intrinsics.checkNotNullParameter(template442, "gallery");
        this.primaryMedia = media;
        this.secondaryMedia = list;
        this.label = str;
        this.labelAccessibility = str2;
        this.gallery = template442;
        this.action = actionEvent;
    }

    public final Media getPrimaryMedia() {
        return this.primaryMedia;
    }

    public final List<Media> getSecondaryMedia() {
        return this.secondaryMedia;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLabelAccessibility() {
        return this.labelAccessibility;
    }

    public final Template442 getGallery() {
        return this.gallery;
    }

    public final ActionEvent getAction() {
        return this.action;
    }
}
