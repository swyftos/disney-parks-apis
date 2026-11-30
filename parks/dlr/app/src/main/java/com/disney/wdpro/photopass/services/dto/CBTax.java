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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBTax;", "Ljava/io/Serializable;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "title", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBTax implements Serializable {

    @Nullable
    private final CBText description;

    @Nullable
    private final CBText title;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBTax() {
        CBText cBText = null;
        this(cBText, cBText, 3, cBText);
    }

    public static /* synthetic */ CBTax copy$default(CBTax cBTax, CBText cBText, CBText cBText2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBTax.description;
        }
        if ((i & 2) != 0) {
            cBText2 = cBTax.title;
        }
        return cBTax.copy(cBText, cBText2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @NotNull
    public final CBTax copy(@JsonProperty("description") @Nullable CBText description, @JsonProperty("title") @Nullable CBText title) {
        return new CBTax(description, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBTax)) {
            return false;
        }
        CBTax cBTax = (CBTax) other;
        return Intrinsics.areEqual(this.description, cBTax.description) && Intrinsics.areEqual(this.title, cBTax.title);
    }

    @Nullable
    public final CBText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBText cBText = this.description;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.title;
        return iHashCode + (cBText2 != null ? cBText2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBTax(description=" + this.description + ", title=" + this.title + ")";
    }

    @JsonCreator
    public CBTax(@JsonProperty("description") @Nullable CBText cBText, @JsonProperty("title") @Nullable CBText cBText2) {
        this.description = cBText;
        this.title = cBText2;
    }

    public /* synthetic */ CBTax(CBText cBText, CBText cBText2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2);
    }
}
