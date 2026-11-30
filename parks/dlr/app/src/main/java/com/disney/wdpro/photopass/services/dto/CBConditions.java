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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBConditions;", "Ljava/io/Serializable;", "cta", "Lcom/disney/wdpro/photopass/services/dto/CBExpirationCta;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "definition", "type", "", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBExpirationCta;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;Ljava/lang/String;)V", "getCta", "()Lcom/disney/wdpro/photopass/services/dto/CBExpirationCta;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "setTitle", "(Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "getDefinition", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBConditions implements Serializable {

    @NotNull
    private final CBExpirationCta cta;

    @Nullable
    private final CBCustomizableText definition;

    @Nullable
    private final CBCustomizableText description;

    @Nullable
    private CBText title;

    @Nullable
    private final String type;

    @JsonCreator
    public CBConditions(@JsonProperty("cta") @NotNull CBExpirationCta cBExpirationCta, @JsonProperty("title") @Nullable CBText cBText, @JsonProperty("description") @Nullable CBCustomizableText cBCustomizableText, @JsonProperty("definition") @Nullable CBCustomizableText cBCustomizableText2, @JsonProperty("type") @Nullable String str) {
        Intrinsics.checkNotNullParameter(cBExpirationCta, "cta");
        this.cta = cBExpirationCta;
        this.title = cBText;
        this.description = cBCustomizableText;
        this.definition = cBCustomizableText2;
        this.type = str;
    }

    public static /* synthetic */ CBConditions copy$default(CBConditions cBConditions, CBExpirationCta cBExpirationCta, CBText cBText, CBCustomizableText cBCustomizableText, CBCustomizableText cBCustomizableText2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            cBExpirationCta = cBConditions.cta;
        }
        if ((i & 2) != 0) {
            cBText = cBConditions.title;
        }
        if ((i & 4) != 0) {
            cBCustomizableText = cBConditions.description;
        }
        if ((i & 8) != 0) {
            cBCustomizableText2 = cBConditions.definition;
        }
        if ((i & 16) != 0) {
            str = cBConditions.type;
        }
        String str2 = str;
        CBCustomizableText cBCustomizableText3 = cBCustomizableText;
        return cBConditions.copy(cBExpirationCta, cBText, cBCustomizableText3, cBCustomizableText2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBExpirationCta getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBCustomizableText getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCustomizableText getDefinition() {
        return this.definition;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final CBConditions copy(@JsonProperty("cta") @NotNull CBExpirationCta cta, @JsonProperty("title") @Nullable CBText title, @JsonProperty("description") @Nullable CBCustomizableText description, @JsonProperty("definition") @Nullable CBCustomizableText definition, @JsonProperty("type") @Nullable String type) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new CBConditions(cta, title, description, definition, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBConditions)) {
            return false;
        }
        CBConditions cBConditions = (CBConditions) other;
        return Intrinsics.areEqual(this.cta, cBConditions.cta) && Intrinsics.areEqual(this.title, cBConditions.title) && Intrinsics.areEqual(this.description, cBConditions.description) && Intrinsics.areEqual(this.definition, cBConditions.definition) && Intrinsics.areEqual(this.type, cBConditions.type);
    }

    @NotNull
    public final CBExpirationCta getCta() {
        return this.cta;
    }

    @Nullable
    public final CBCustomizableText getDefinition() {
        return this.definition;
    }

    @Nullable
    public final CBCustomizableText getDescription() {
        return this.description;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.cta.hashCode() * 31;
        CBText cBText = this.title;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBCustomizableText cBCustomizableText = this.description;
        int iHashCode3 = (iHashCode2 + (cBCustomizableText == null ? 0 : cBCustomizableText.hashCode())) * 31;
        CBCustomizableText cBCustomizableText2 = this.definition;
        int iHashCode4 = (iHashCode3 + (cBCustomizableText2 == null ? 0 : cBCustomizableText2.hashCode())) * 31;
        String str = this.type;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final void setTitle(@Nullable CBText cBText) {
        this.title = cBText;
    }

    @NotNull
    public String toString() {
        return "CBConditions(cta=" + this.cta + ", title=" + this.title + ", description=" + this.description + ", definition=" + this.definition + ", type=" + this.type + ")";
    }

    public /* synthetic */ CBConditions(CBExpirationCta cBExpirationCta, CBText cBText, CBCustomizableText cBCustomizableText, CBCustomizableText cBCustomizableText2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cBExpirationCta, (i & 2) != 0 ? null : cBText, (i & 4) != 0 ? null : cBCustomizableText, (i & 8) != 0 ? null : cBCustomizableText2, str);
    }
}
