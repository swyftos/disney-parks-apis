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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBDisclosureText;", "Ljava/io/Serializable;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBDisclosureText implements Serializable {

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBText title;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBDisclosureText() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBDisclosureText copy$default(CBDisclosureText cBDisclosureText, CBMedia cBMedia, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMedia = cBDisclosureText.icon;
        }
        if ((i & 2) != 0) {
            cBText = cBDisclosureText.title;
        }
        return cBDisclosureText.copy(cBMedia, cBText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @NotNull
    public final CBDisclosureText copy(@JsonProperty("icon") @Nullable CBMedia icon, @JsonProperty("title") @Nullable CBText title) {
        return new CBDisclosureText(icon, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBDisclosureText)) {
            return false;
        }
        CBDisclosureText cBDisclosureText = (CBDisclosureText) other;
        return Intrinsics.areEqual(this.icon, cBDisclosureText.icon) && Intrinsics.areEqual(this.title, cBDisclosureText.title);
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBMedia cBMedia = this.icon;
        int iHashCode = (cBMedia == null ? 0 : cBMedia.hashCode()) * 31;
        CBText cBText = this.title;
        return iHashCode + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBDisclosureText(icon=" + this.icon + ", title=" + this.title + ")";
    }

    @JsonCreator
    public CBDisclosureText(@JsonProperty("icon") @Nullable CBMedia cBMedia, @JsonProperty("title") @Nullable CBText cBText) {
        this.icon = cBMedia;
        this.title = cBText;
    }

    public /* synthetic */ CBDisclosureText(CBMedia cBMedia, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMedia, (i & 2) != 0 ? null : cBText);
    }
}
