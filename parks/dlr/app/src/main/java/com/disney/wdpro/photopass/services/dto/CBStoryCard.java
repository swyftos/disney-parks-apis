package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBStoryCard;", "Ljava/io/Serializable;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "description", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "storyCardIcon", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBMedia;)V", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDescription", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getStoryCardIcon", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBStoryCard implements Serializable {

    @Nullable
    private final CBText description;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBMedia storyCardIcon;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBStoryCard() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBStoryCard copy$default(CBStoryCard cBStoryCard, CBText cBText, CBText cBText2, CBMedia cBMedia, CBMedia cBMedia2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBStoryCard.title;
        }
        if ((i & 2) != 0) {
            cBText2 = cBStoryCard.description;
        }
        if ((i & 4) != 0) {
            cBMedia = cBStoryCard.icon;
        }
        if ((i & 8) != 0) {
            cBMedia2 = cBStoryCard.storyCardIcon;
        }
        return cBStoryCard.copy(cBText, cBText2, cBMedia, cBMedia2);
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
    public final CBMedia getStoryCardIcon() {
        return this.storyCardIcon;
    }

    @NotNull
    public final CBStoryCard copy(@JsonProperty("title") @Nullable CBText title, @JsonProperty("description") @Nullable CBText description, @JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("storyCardIcon") @Nullable CBMedia storyCardIcon) {
        return new CBStoryCard(title, description, icon, storyCardIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBStoryCard)) {
            return false;
        }
        CBStoryCard cBStoryCard = (CBStoryCard) other;
        return Intrinsics.areEqual(this.title, cBStoryCard.title) && Intrinsics.areEqual(this.description, cBStoryCard.description) && Intrinsics.areEqual(this.icon, cBStoryCard.icon) && Intrinsics.areEqual(this.storyCardIcon, cBStoryCard.storyCardIcon);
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
    public final CBMedia getStoryCardIcon() {
        return this.storyCardIcon;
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
        CBMedia cBMedia2 = this.storyCardIcon;
        return iHashCode3 + (cBMedia2 != null ? cBMedia2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBStoryCard(title=" + this.title + ", description=" + this.description + ", icon=" + this.icon + ", storyCardIcon=" + this.storyCardIcon + ")";
    }

    @JsonCreator
    public CBStoryCard(@JsonProperty("title") @Nullable CBText cBText, @JsonProperty("description") @Nullable CBText cBText2, @JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("storyCardIcon") @Nullable CBMedia cBMedia2) {
        this.title = cBText;
        this.description = cBText2;
        this.icon = cBMedia;
        this.storyCardIcon = cBMedia2;
    }

    public /* synthetic */ CBStoryCard(CBText cBText, CBText cBText2, CBMedia cBMedia, CBMedia cBMedia2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : cBMedia, (i & 8) != 0 ? null : cBMedia2);
    }
}
