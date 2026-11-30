package com.disney.wdpro.eservices_ui.commons.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailWithCtaLabels;", "", "contentDetail", "Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;", "ctaLabels", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabelEntity;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;Ljava/util/List;)V", "getContentDetail", "()Lcom/disney/wdpro/eservices_ui/commons/dto/ContentDetailEntity;", "getCtaLabels", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ContentDetailWithCtaLabels {

    @NotNull
    private final ContentDetailEntity contentDetail;

    @NotNull
    private final List<CtaLabelEntity> ctaLabels;

    public ContentDetailWithCtaLabels(@NotNull ContentDetailEntity contentDetailEntity, @NotNull List<CtaLabelEntity> list) {
        Intrinsics.checkNotNullParameter(contentDetailEntity, "contentDetail");
        Intrinsics.checkNotNullParameter(list, "ctaLabels");
        this.contentDetail = contentDetailEntity;
        this.ctaLabels = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentDetailWithCtaLabels copy$default(ContentDetailWithCtaLabels contentDetailWithCtaLabels, ContentDetailEntity contentDetailEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            contentDetailEntity = contentDetailWithCtaLabels.contentDetail;
        }
        if ((i & 2) != 0) {
            list = contentDetailWithCtaLabels.ctaLabels;
        }
        return contentDetailWithCtaLabels.copy(contentDetailEntity, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentDetailEntity getContentDetail() {
        return this.contentDetail;
    }

    @NotNull
    public final List<CtaLabelEntity> component2() {
        return this.ctaLabels;
    }

    @NotNull
    public final ContentDetailWithCtaLabels copy(@NotNull ContentDetailEntity contentDetail, @NotNull List<CtaLabelEntity> ctaLabels) {
        Intrinsics.checkNotNullParameter(contentDetail, "contentDetail");
        Intrinsics.checkNotNullParameter(ctaLabels, "ctaLabels");
        return new ContentDetailWithCtaLabels(contentDetail, ctaLabels);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentDetailWithCtaLabels)) {
            return false;
        }
        ContentDetailWithCtaLabels contentDetailWithCtaLabels = (ContentDetailWithCtaLabels) other;
        return Intrinsics.areEqual(this.contentDetail, contentDetailWithCtaLabels.contentDetail) && Intrinsics.areEqual(this.ctaLabels, contentDetailWithCtaLabels.ctaLabels);
    }

    @NotNull
    public final ContentDetailEntity getContentDetail() {
        return this.contentDetail;
    }

    @NotNull
    public final List<CtaLabelEntity> getCtaLabels() {
        return this.ctaLabels;
    }

    public int hashCode() {
        return (this.contentDetail.hashCode() * 31) + this.ctaLabels.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContentDetailWithCtaLabels(contentDetail=" + this.contentDetail + ", ctaLabels=" + this.ctaLabels + ")";
    }
}
