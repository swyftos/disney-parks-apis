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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "Ljava/io/Serializable;", "activation", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;", "items", "Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;)V", "getActivation", "()Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;", "getItems", "()Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBActivationDocument implements Serializable {

    @Nullable
    private final CBActivationDTO activation;

    @Nullable
    private final CBItemsDTO items;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBActivationDocument() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBActivationDocument copy$default(CBActivationDocument cBActivationDocument, CBActivationDTO cBActivationDTO, CBItemsDTO cBItemsDTO, int i, Object obj) {
        if ((i & 1) != 0) {
            cBActivationDTO = cBActivationDocument.activation;
        }
        if ((i & 2) != 0) {
            cBItemsDTO = cBActivationDocument.items;
        }
        return cBActivationDocument.copy(cBActivationDTO, cBItemsDTO);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBActivationDTO getActivation() {
        return this.activation;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBItemsDTO getItems() {
        return this.items;
    }

    @NotNull
    public final CBActivationDocument copy(@JsonProperty("activation") @Nullable CBActivationDTO activation, @JsonProperty("items") @Nullable CBItemsDTO items) {
        return new CBActivationDocument(activation, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBActivationDocument)) {
            return false;
        }
        CBActivationDocument cBActivationDocument = (CBActivationDocument) other;
        return Intrinsics.areEqual(this.activation, cBActivationDocument.activation) && Intrinsics.areEqual(this.items, cBActivationDocument.items);
    }

    @Nullable
    public final CBActivationDTO getActivation() {
        return this.activation;
    }

    @Nullable
    public final CBItemsDTO getItems() {
        return this.items;
    }

    public int hashCode() {
        CBActivationDTO cBActivationDTO = this.activation;
        int iHashCode = (cBActivationDTO == null ? 0 : cBActivationDTO.hashCode()) * 31;
        CBItemsDTO cBItemsDTO = this.items;
        return iHashCode + (cBItemsDTO != null ? cBItemsDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBActivationDocument(activation=" + this.activation + ", items=" + this.items + ")";
    }

    @JsonCreator
    public CBActivationDocument(@JsonProperty("activation") @Nullable CBActivationDTO cBActivationDTO, @JsonProperty("items") @Nullable CBItemsDTO cBItemsDTO) {
        this.activation = cBActivationDTO;
        this.items = cBItemsDTO;
    }

    public /* synthetic */ CBActivationDocument(CBActivationDTO cBActivationDTO, CBItemsDTO cBItemsDTO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBActivationDTO, (i & 2) != 0 ? null : cBItemsDTO);
    }
}
