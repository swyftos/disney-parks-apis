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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Section;", "", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "description", "items", "", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Item;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDescription", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBHelpScreenV2Section {

    @Nullable
    private final CBText description;

    @Nullable
    private final List<CBHelpScreenV2Item> items;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBHelpScreenV2Section() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBHelpScreenV2Section copy$default(CBHelpScreenV2Section cBHelpScreenV2Section, CBText cBText, CBText cBText2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBHelpScreenV2Section.title;
        }
        if ((i & 2) != 0) {
            cBText2 = cBHelpScreenV2Section.description;
        }
        if ((i & 4) != 0) {
            list = cBHelpScreenV2Section.items;
        }
        return cBHelpScreenV2Section.copy(cBText, cBText2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final List<CBHelpScreenV2Item> component3() {
        return this.items;
    }

    @NotNull
    public final CBHelpScreenV2Section copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("description") @Nullable CBText description, @JsonProperty("items") @Nullable List<CBHelpScreenV2Item> items) {
        return new CBHelpScreenV2Section(title, description, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBHelpScreenV2Section)) {
            return false;
        }
        CBHelpScreenV2Section cBHelpScreenV2Section = (CBHelpScreenV2Section) other;
        return Intrinsics.areEqual(this.title, cBHelpScreenV2Section.title) && Intrinsics.areEqual(this.description, cBHelpScreenV2Section.description) && Intrinsics.areEqual(this.items, cBHelpScreenV2Section.items);
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final List<CBHelpScreenV2Item> getItems() {
        return this.items;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.title;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.description;
        int iHashCode2 = (iHashCode + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        List<CBHelpScreenV2Item> list = this.items;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBHelpScreenV2Section(title=" + this.title + ", description=" + this.description + ", items=" + this.items + ")";
    }

    @JsonCreator
    public CBHelpScreenV2Section(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("description") @Nullable CBText cBText2, @JsonProperty("items") @Nullable List<CBHelpScreenV2Item> list) {
        this.title = cBText;
        this.description = cBText2;
        this.items = list;
    }

    public /* synthetic */ CBHelpScreenV2Section(CBText cBText, CBText cBText2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : list);
    }
}
