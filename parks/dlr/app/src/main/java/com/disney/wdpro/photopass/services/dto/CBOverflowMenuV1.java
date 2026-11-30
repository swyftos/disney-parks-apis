package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;", "", "links", "", "Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuLink;", "menuTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getLinks", "()Ljava/util/List;", "getMenuTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBOverflowMenuV1 {

    @Nullable
    private final List<CBOverflowMenuLink> links;

    @Nullable
    private final CBText menuTitle;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBOverflowMenuV1() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBOverflowMenuV1 copy$default(CBOverflowMenuV1 cBOverflowMenuV1, List list, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cBOverflowMenuV1.links;
        }
        if ((i & 2) != 0) {
            cBText = cBOverflowMenuV1.menuTitle;
        }
        return cBOverflowMenuV1.copy(list, cBText);
    }

    @Nullable
    public final List<CBOverflowMenuLink> component1() {
        return this.links;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getMenuTitle() {
        return this.menuTitle;
    }

    @NotNull
    public final CBOverflowMenuV1 copy(@JsonProperty("links") @Nullable List<CBOverflowMenuLink> links, @JsonProperty("menuTitle") @Nullable CBText menuTitle) {
        return new CBOverflowMenuV1(links, menuTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBOverflowMenuV1)) {
            return false;
        }
        CBOverflowMenuV1 cBOverflowMenuV1 = (CBOverflowMenuV1) other;
        return Intrinsics.areEqual(this.links, cBOverflowMenuV1.links) && Intrinsics.areEqual(this.menuTitle, cBOverflowMenuV1.menuTitle);
    }

    @Nullable
    public final List<CBOverflowMenuLink> getLinks() {
        return this.links;
    }

    @Nullable
    public final CBText getMenuTitle() {
        return this.menuTitle;
    }

    public int hashCode() {
        List<CBOverflowMenuLink> list = this.links;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        CBText cBText = this.menuTitle;
        return iHashCode + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBOverflowMenuV1(links=" + this.links + ", menuTitle=" + this.menuTitle + ")";
    }

    @JsonCreator
    public CBOverflowMenuV1(@JsonProperty("links") @Nullable List<CBOverflowMenuLink> list, @JsonProperty("menuTitle") @Nullable CBText cBText) {
        this.links = list;
        this.menuTitle = cBText;
    }

    public /* synthetic */ CBOverflowMenuV1(List list, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : cBText);
    }
}
