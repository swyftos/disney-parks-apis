package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Item;", "", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "description", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "navigateTo", "Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDescription", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getNavigateTo", "()Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBHelpScreenV2Item {

    @Nullable
    private final CBText description;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBNavigateTo navigateTo;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBHelpScreenV2Item() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBHelpScreenV2Item copy$default(CBHelpScreenV2Item cBHelpScreenV2Item, CBText cBText, CBText cBText2, CBMedia cBMedia, CBNavigateTo cBNavigateTo, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBHelpScreenV2Item.title;
        }
        if ((i & 2) != 0) {
            cBText2 = cBHelpScreenV2Item.description;
        }
        if ((i & 4) != 0) {
            cBMedia = cBHelpScreenV2Item.icon;
        }
        if ((i & 8) != 0) {
            cBNavigateTo = cBHelpScreenV2Item.navigateTo;
        }
        return cBHelpScreenV2Item.copy(cBText, cBText2, cBMedia, cBNavigateTo);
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBNavigateTo getNavigateTo() {
        return this.navigateTo;
    }

    @NotNull
    public final CBHelpScreenV2Item copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("description") @Nullable CBText description, @JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("navigateTo") @Nullable CBNavigateTo navigateTo) {
        return new CBHelpScreenV2Item(title, description, icon, navigateTo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBHelpScreenV2Item)) {
            return false;
        }
        CBHelpScreenV2Item cBHelpScreenV2Item = (CBHelpScreenV2Item) other;
        return Intrinsics.areEqual(this.title, cBHelpScreenV2Item.title) && Intrinsics.areEqual(this.description, cBHelpScreenV2Item.description) && Intrinsics.areEqual(this.icon, cBHelpScreenV2Item.icon) && Intrinsics.areEqual(this.navigateTo, cBHelpScreenV2Item.navigateTo);
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final CBNavigateTo getNavigateTo() {
        return this.navigateTo;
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
        CBMedia cBMedia = this.icon;
        int iHashCode3 = (iHashCode2 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBNavigateTo cBNavigateTo = this.navigateTo;
        return iHashCode3 + (cBNavigateTo != null ? cBNavigateTo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBHelpScreenV2Item(title=" + this.title + ", description=" + this.description + ", icon=" + this.icon + ", navigateTo=" + this.navigateTo + ")";
    }

    @JsonCreator
    public CBHelpScreenV2Item(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("description") @Nullable CBText cBText2, @JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("navigateTo") @Nullable CBNavigateTo cBNavigateTo) {
        this.title = cBText;
        this.description = cBText2;
        this.icon = cBMedia;
        this.navigateTo = cBNavigateTo;
    }

    public /* synthetic */ CBHelpScreenV2Item(CBText cBText, CBText cBText2, CBMedia cBMedia, CBNavigateTo cBNavigateTo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : cBMedia, (i & 8) != 0 ? null : cBNavigateTo);
    }
}
