package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/ContentCardDetail;", "Ljava/io/Serializable;", "content", "Lcom/go/disney/disneycruise/common/model/ContentModel;", "contentAccessibility", "buttons", "", "", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "image", "Lcom/go/disney/disneycruise/common/model/MediaModel;", "<init>", "(Lcom/go/disney/disneycruise/common/model/ContentModel;Lcom/go/disney/disneycruise/common/model/ContentModel;Ljava/util/Map;Lcom/go/disney/disneycruise/common/model/MediaModel;)V", "getContent", "()Lcom/go/disney/disneycruise/common/model/ContentModel;", "getContentAccessibility", "getButtons", "()Ljava/util/Map;", "getImage", "()Lcom/go/disney/disneycruise/common/model/MediaModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ContentCardDetail implements Serializable {
    public static final int $stable = 8;
    private final Map<String, AssemblyButtonModel> buttons;
    private final ContentModel content;
    private final ContentModel contentAccessibility;
    private final MediaModel image;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentCardDetail copy$default(ContentCardDetail contentCardDetail, ContentModel contentModel, ContentModel contentModel2, Map map, MediaModel mediaModel, int i, Object obj) {
        if ((i & 1) != 0) {
            contentModel = contentCardDetail.content;
        }
        if ((i & 2) != 0) {
            contentModel2 = contentCardDetail.contentAccessibility;
        }
        if ((i & 4) != 0) {
            map = contentCardDetail.buttons;
        }
        if ((i & 8) != 0) {
            mediaModel = contentCardDetail.image;
        }
        return contentCardDetail.copy(contentModel, contentModel2, map, mediaModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentModel getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> component3() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MediaModel getImage() {
        return this.image;
    }

    public final ContentCardDetail copy(ContentModel content, ContentModel contentAccessibility, Map<String, AssemblyButtonModel> buttons, MediaModel image) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentAccessibility, "contentAccessibility");
        return new ContentCardDetail(content, contentAccessibility, buttons, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentCardDetail)) {
            return false;
        }
        ContentCardDetail contentCardDetail = (ContentCardDetail) other;
        return Intrinsics.areEqual(this.content, contentCardDetail.content) && Intrinsics.areEqual(this.contentAccessibility, contentCardDetail.contentAccessibility) && Intrinsics.areEqual(this.buttons, contentCardDetail.buttons) && Intrinsics.areEqual(this.image, contentCardDetail.image);
    }

    public int hashCode() {
        int iHashCode = ((this.content.hashCode() * 31) + this.contentAccessibility.hashCode()) * 31;
        Map<String, AssemblyButtonModel> map = this.buttons;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        MediaModel mediaModel = this.image;
        return iHashCode2 + (mediaModel != null ? mediaModel.hashCode() : 0);
    }

    public String toString() {
        return "ContentCardDetail(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", buttons=" + this.buttons + ", image=" + this.image + ")";
    }

    public ContentCardDetail(ContentModel contentModel, ContentModel contentModel2, Map<String, AssemblyButtonModel> map, MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(contentModel, "content");
        Intrinsics.checkNotNullParameter(contentModel2, "contentAccessibility");
        this.content = contentModel;
        this.contentAccessibility = contentModel2;
        this.buttons = map;
        this.image = mediaModel;
    }

    public /* synthetic */ ContentCardDetail(ContentModel contentModel, ContentModel contentModel2, Map map, MediaModel mediaModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(contentModel, contentModel2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : mediaModel);
    }

    public final ContentModel getContent() {
        return this.content;
    }

    public final ContentModel getContentAccessibility() {
        return this.contentAccessibility;
    }

    public final Map<String, AssemblyButtonModel> getButtons() {
        return this.buttons;
    }

    public final MediaModel getImage() {
        return this.image;
    }
}
