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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;", "Ljava/io/Serializable;", "cta", "Lcom/disney/wdpro/photopass/services/dto/CBctaDTO;", "title", "", "subtitle", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBctaDTO;Ljava/lang/String;Ljava/lang/String;)V", "getCta", "()Lcom/disney/wdpro/photopass/services/dto/CBctaDTO;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBActivationDTO implements Serializable {

    @Nullable
    private final CBctaDTO cta;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @JsonCreator
    public CBActivationDTO() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBActivationDTO copy$default(CBActivationDTO cBActivationDTO, CBctaDTO cBctaDTO, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBctaDTO = cBActivationDTO.cta;
        }
        if ((i & 2) != 0) {
            str = cBActivationDTO.title;
        }
        if ((i & 4) != 0) {
            str2 = cBActivationDTO.subtitle;
        }
        return cBActivationDTO.copy(cBctaDTO, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBctaDTO getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final CBActivationDTO copy(@JsonProperty("cta") @Nullable CBctaDTO cta, @JsonProperty("title") @Nullable String title, @JsonProperty("subtitle") @Nullable String subtitle) {
        return new CBActivationDTO(cta, title, subtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBActivationDTO)) {
            return false;
        }
        CBActivationDTO cBActivationDTO = (CBActivationDTO) other;
        return Intrinsics.areEqual(this.cta, cBActivationDTO.cta) && Intrinsics.areEqual(this.title, cBActivationDTO.title) && Intrinsics.areEqual(this.subtitle, cBActivationDTO.subtitle);
    }

    @Nullable
    public final CBctaDTO getCta() {
        return this.cta;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBctaDTO cBctaDTO = this.cta;
        int iHashCode = (cBctaDTO == null ? 0 : cBctaDTO.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBActivationDTO(cta=" + this.cta + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }

    @JsonCreator
    public CBActivationDTO(@JsonProperty("cta") @Nullable CBctaDTO cBctaDTO, @JsonProperty("title") @Nullable String str, @JsonProperty("subtitle") @Nullable String str2) {
        this.cta = cBctaDTO;
        this.title = str;
        this.subtitle = str2;
    }

    public /* synthetic */ CBActivationDTO(CBctaDTO cBctaDTO, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBctaDTO, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }
}
