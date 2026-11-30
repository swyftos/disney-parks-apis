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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGatingErrorMessage;", "Ljava/io/Serializable;", "affiliation", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "ageRestricted", "location", "missingLens", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getAffiliation", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getAgeRestricted", "getLocation", "getMissingLens", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGatingErrorMessage implements Serializable {

    @Nullable
    private final CBText affiliation;

    @Nullable
    private final CBText ageRestricted;

    @Nullable
    private final CBText location;

    @Nullable
    private final CBText missingLens;

    @JsonCreator
    public CBGatingErrorMessage() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBGatingErrorMessage copy$default(CBGatingErrorMessage cBGatingErrorMessage, CBText cBText, CBText cBText2, CBText cBText3, CBText cBText4, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBGatingErrorMessage.affiliation;
        }
        if ((i & 2) != 0) {
            cBText2 = cBGatingErrorMessage.ageRestricted;
        }
        if ((i & 4) != 0) {
            cBText3 = cBGatingErrorMessage.location;
        }
        if ((i & 8) != 0) {
            cBText4 = cBGatingErrorMessage.missingLens;
        }
        return cBGatingErrorMessage.copy(cBText, cBText2, cBText3, cBText4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBText getAgeRestricted() {
        return this.ageRestricted;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getMissingLens() {
        return this.missingLens;
    }

    @NotNull
    public final CBGatingErrorMessage copy(@JsonProperty("affiliation") @Nullable CBText affiliation, @JsonProperty("ageRestricted") @Nullable CBText ageRestricted, @JsonProperty("location") @Nullable CBText location, @JsonProperty("missingLens") @Nullable CBText missingLens) {
        return new CBGatingErrorMessage(affiliation, ageRestricted, location, missingLens);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGatingErrorMessage)) {
            return false;
        }
        CBGatingErrorMessage cBGatingErrorMessage = (CBGatingErrorMessage) other;
        return Intrinsics.areEqual(this.affiliation, cBGatingErrorMessage.affiliation) && Intrinsics.areEqual(this.ageRestricted, cBGatingErrorMessage.ageRestricted) && Intrinsics.areEqual(this.location, cBGatingErrorMessage.location) && Intrinsics.areEqual(this.missingLens, cBGatingErrorMessage.missingLens);
    }

    @Nullable
    public final CBText getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    public final CBText getAgeRestricted() {
        return this.ageRestricted;
    }

    @Nullable
    public final CBText getLocation() {
        return this.location;
    }

    @Nullable
    public final CBText getMissingLens() {
        return this.missingLens;
    }

    public int hashCode() {
        CBText cBText = this.affiliation;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        CBText cBText2 = this.ageRestricted;
        int iHashCode2 = (iHashCode + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBText cBText3 = this.location;
        int iHashCode3 = (iHashCode2 + (cBText3 == null ? 0 : cBText3.hashCode())) * 31;
        CBText cBText4 = this.missingLens;
        return iHashCode3 + (cBText4 != null ? cBText4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGatingErrorMessage(affiliation=" + this.affiliation + ", ageRestricted=" + this.ageRestricted + ", location=" + this.location + ", missingLens=" + this.missingLens + ")";
    }

    @JsonCreator
    public CBGatingErrorMessage(@JsonProperty("affiliation") @Nullable CBText cBText, @JsonProperty("ageRestricted") @Nullable CBText cBText2, @JsonProperty("location") @Nullable CBText cBText3, @JsonProperty("missingLens") @Nullable CBText cBText4) {
        this.affiliation = cBText;
        this.ageRestricted = cBText2;
        this.location = cBText3;
        this.missingLens = cBText4;
    }

    public /* synthetic */ CBGatingErrorMessage(CBText cBText, CBText cBText2, CBText cBText3, CBText cBText4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : cBText2, (i & 4) != 0 ? null : cBText3, (i & 8) != 0 ? null : cBText4);
    }
}
