package com.disney.wdpro.commerce.admissionsoverview.mvp.models;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJj\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b \u0010\fR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b!\u0010\fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\"\u0010\f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", "", "alternativeText", CheckoutCouchbaseConstants.TITLE, "transcodeTemplate", "type", "imageUrl", "<init>", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", "component1", "()Lcom/google/common/base/p;", "component2", "component3", "component4", "component5", "copy", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/common/base/p;", "getAlternativeText", "getTitle", "getTranscodeTemplate", "getType", "getImageUrl", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MediaItem implements Serializable {

    @SerializedName("alt")
    @Nullable
    private final p<String> alternativeText;

    @SerializedName("url")
    @Nullable
    private final p<String> imageUrl;

    @SerializedName(CheckoutCouchbaseConstants.TITLE)
    @Nullable
    private final p<String> title;

    @SerializedName("transcodeTemplate")
    @Nullable
    private final p<String> transcodeTemplate;

    @SerializedName("type")
    @Nullable
    private final p<String> type;

    public MediaItem() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, int i, Object obj) {
        if ((i & 1) != 0) {
            pVar = mediaItem.alternativeText;
        }
        if ((i & 2) != 0) {
            pVar2 = mediaItem.title;
        }
        if ((i & 4) != 0) {
            pVar3 = mediaItem.transcodeTemplate;
        }
        if ((i & 8) != 0) {
            pVar4 = mediaItem.type;
        }
        if ((i & 16) != 0) {
            pVar5 = mediaItem.imageUrl;
        }
        p pVar6 = pVar5;
        p pVar7 = pVar3;
        return mediaItem.copy(pVar, pVar2, pVar7, pVar4, pVar6);
    }

    @Nullable
    public final p<String> component1() {
        return this.alternativeText;
    }

    @Nullable
    public final p<String> component2() {
        return this.title;
    }

    @Nullable
    public final p<String> component3() {
        return this.transcodeTemplate;
    }

    @Nullable
    public final p<String> component4() {
        return this.type;
    }

    @Nullable
    public final p<String> component5() {
        return this.imageUrl;
    }

    @NotNull
    public final MediaItem copy(@Nullable p<String> alternativeText, @Nullable p<String> title, @Nullable p<String> transcodeTemplate, @Nullable p<String> type, @Nullable p<String> imageUrl) {
        return new MediaItem(alternativeText, title, transcodeTemplate, type, imageUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) other;
        return Intrinsics.areEqual(this.alternativeText, mediaItem.alternativeText) && Intrinsics.areEqual(this.title, mediaItem.title) && Intrinsics.areEqual(this.transcodeTemplate, mediaItem.transcodeTemplate) && Intrinsics.areEqual(this.type, mediaItem.type) && Intrinsics.areEqual(this.imageUrl, mediaItem.imageUrl);
    }

    @Nullable
    public final p<String> getAlternativeText() {
        return this.alternativeText;
    }

    @Nullable
    public final p<String> getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final p<String> getTitle() {
        return this.title;
    }

    @Nullable
    public final p<String> getTranscodeTemplate() {
        return this.transcodeTemplate;
    }

    @Nullable
    public final p<String> getType() {
        return this.type;
    }

    public int hashCode() {
        p<String> pVar = this.alternativeText;
        int iHashCode = (pVar == null ? 0 : pVar.hashCode()) * 31;
        p<String> pVar2 = this.title;
        int iHashCode2 = (iHashCode + (pVar2 == null ? 0 : pVar2.hashCode())) * 31;
        p<String> pVar3 = this.transcodeTemplate;
        int iHashCode3 = (iHashCode2 + (pVar3 == null ? 0 : pVar3.hashCode())) * 31;
        p<String> pVar4 = this.type;
        int iHashCode4 = (iHashCode3 + (pVar4 == null ? 0 : pVar4.hashCode())) * 31;
        p<String> pVar5 = this.imageUrl;
        return iHashCode4 + (pVar5 != null ? pVar5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaItem(alternativeText=" + this.alternativeText + ", title=" + this.title + ", transcodeTemplate=" + this.transcodeTemplate + ", type=" + this.type + ", imageUrl=" + this.imageUrl + ")";
    }

    public MediaItem(@Nullable p<String> pVar, @Nullable p<String> pVar2, @Nullable p<String> pVar3, @Nullable p<String> pVar4, @Nullable p<String> pVar5) {
        this.alternativeText = pVar;
        this.title = pVar2;
        this.transcodeTemplate = pVar3;
        this.type = pVar4;
        this.imageUrl = pVar5;
    }

    public /* synthetic */ MediaItem(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pVar, (i & 2) != 0 ? null : pVar2, (i & 4) != 0 ? null : pVar3, (i & 8) != 0 ? null : pVar4, (i & 16) != 0 ? null : pVar5);
    }
}
