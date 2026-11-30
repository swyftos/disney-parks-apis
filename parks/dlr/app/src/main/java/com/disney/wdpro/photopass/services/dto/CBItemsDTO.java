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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B]\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBItemsDTO;", "Ljava/io/Serializable;", "dlrPPOneDay", "Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "dlrPPOneWeek", "dlrUnknown", "wdwMMOneDay", "wdwMMThirtyDay", "wdwMMThirtyDayAdv", "wdwUnknown", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;)V", "getDlrPPOneDay", "()Lcom/disney/wdpro/photopass/services/dto/CBEntitlementDTO;", "getDlrPPOneWeek", "getDlrUnknown", "getWdwMMOneDay", "getWdwMMThirtyDay", "getWdwMMThirtyDayAdv", "getWdwUnknown", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBItemsDTO implements Serializable {

    @Nullable
    private final CBEntitlementDTO dlrPPOneDay;

    @Nullable
    private final CBEntitlementDTO dlrPPOneWeek;

    @Nullable
    private final CBEntitlementDTO dlrUnknown;

    @Nullable
    private final CBEntitlementDTO wdwMMOneDay;

    @Nullable
    private final CBEntitlementDTO wdwMMThirtyDay;

    @Nullable
    private final CBEntitlementDTO wdwMMThirtyDayAdv;

    @Nullable
    private final CBEntitlementDTO wdwUnknown;

    @JsonCreator
    public CBItemsDTO() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CBItemsDTO copy$default(CBItemsDTO cBItemsDTO, CBEntitlementDTO cBEntitlementDTO, CBEntitlementDTO cBEntitlementDTO2, CBEntitlementDTO cBEntitlementDTO3, CBEntitlementDTO cBEntitlementDTO4, CBEntitlementDTO cBEntitlementDTO5, CBEntitlementDTO cBEntitlementDTO6, CBEntitlementDTO cBEntitlementDTO7, int i, Object obj) {
        if ((i & 1) != 0) {
            cBEntitlementDTO = cBItemsDTO.dlrPPOneDay;
        }
        if ((i & 2) != 0) {
            cBEntitlementDTO2 = cBItemsDTO.dlrPPOneWeek;
        }
        if ((i & 4) != 0) {
            cBEntitlementDTO3 = cBItemsDTO.dlrUnknown;
        }
        if ((i & 8) != 0) {
            cBEntitlementDTO4 = cBItemsDTO.wdwMMOneDay;
        }
        if ((i & 16) != 0) {
            cBEntitlementDTO5 = cBItemsDTO.wdwMMThirtyDay;
        }
        if ((i & 32) != 0) {
            cBEntitlementDTO6 = cBItemsDTO.wdwMMThirtyDayAdv;
        }
        if ((i & 64) != 0) {
            cBEntitlementDTO7 = cBItemsDTO.wdwUnknown;
        }
        CBEntitlementDTO cBEntitlementDTO8 = cBEntitlementDTO6;
        CBEntitlementDTO cBEntitlementDTO9 = cBEntitlementDTO7;
        CBEntitlementDTO cBEntitlementDTO10 = cBEntitlementDTO5;
        CBEntitlementDTO cBEntitlementDTO11 = cBEntitlementDTO3;
        return cBItemsDTO.copy(cBEntitlementDTO, cBEntitlementDTO2, cBEntitlementDTO11, cBEntitlementDTO4, cBEntitlementDTO10, cBEntitlementDTO8, cBEntitlementDTO9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBEntitlementDTO getDlrPPOneDay() {
        return this.dlrPPOneDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBEntitlementDTO getDlrPPOneWeek() {
        return this.dlrPPOneWeek;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBEntitlementDTO getDlrUnknown() {
        return this.dlrUnknown;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBEntitlementDTO getWdwMMOneDay() {
        return this.wdwMMOneDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBEntitlementDTO getWdwMMThirtyDay() {
        return this.wdwMMThirtyDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBEntitlementDTO getWdwMMThirtyDayAdv() {
        return this.wdwMMThirtyDayAdv;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBEntitlementDTO getWdwUnknown() {
        return this.wdwUnknown;
    }

    @NotNull
    public final CBItemsDTO copy(@JsonProperty("dlrPPOneDay") @Nullable CBEntitlementDTO dlrPPOneDay, @JsonProperty("dlrPPOneWeek") @Nullable CBEntitlementDTO dlrPPOneWeek, @JsonProperty("dlrUnknown") @Nullable CBEntitlementDTO dlrUnknown, @JsonProperty("wdwMMOneDay") @Nullable CBEntitlementDTO wdwMMOneDay, @JsonProperty("wdwMMThirtyDay") @Nullable CBEntitlementDTO wdwMMThirtyDay, @JsonProperty("wdwMMThirtyDayAdv") @Nullable CBEntitlementDTO wdwMMThirtyDayAdv, @JsonProperty("wdwUnknown") @Nullable CBEntitlementDTO wdwUnknown) {
        return new CBItemsDTO(dlrPPOneDay, dlrPPOneWeek, dlrUnknown, wdwMMOneDay, wdwMMThirtyDay, wdwMMThirtyDayAdv, wdwUnknown);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBItemsDTO)) {
            return false;
        }
        CBItemsDTO cBItemsDTO = (CBItemsDTO) other;
        return Intrinsics.areEqual(this.dlrPPOneDay, cBItemsDTO.dlrPPOneDay) && Intrinsics.areEqual(this.dlrPPOneWeek, cBItemsDTO.dlrPPOneWeek) && Intrinsics.areEqual(this.dlrUnknown, cBItemsDTO.dlrUnknown) && Intrinsics.areEqual(this.wdwMMOneDay, cBItemsDTO.wdwMMOneDay) && Intrinsics.areEqual(this.wdwMMThirtyDay, cBItemsDTO.wdwMMThirtyDay) && Intrinsics.areEqual(this.wdwMMThirtyDayAdv, cBItemsDTO.wdwMMThirtyDayAdv) && Intrinsics.areEqual(this.wdwUnknown, cBItemsDTO.wdwUnknown);
    }

    @Nullable
    public final CBEntitlementDTO getDlrPPOneDay() {
        return this.dlrPPOneDay;
    }

    @Nullable
    public final CBEntitlementDTO getDlrPPOneWeek() {
        return this.dlrPPOneWeek;
    }

    @Nullable
    public final CBEntitlementDTO getDlrUnknown() {
        return this.dlrUnknown;
    }

    @Nullable
    public final CBEntitlementDTO getWdwMMOneDay() {
        return this.wdwMMOneDay;
    }

    @Nullable
    public final CBEntitlementDTO getWdwMMThirtyDay() {
        return this.wdwMMThirtyDay;
    }

    @Nullable
    public final CBEntitlementDTO getWdwMMThirtyDayAdv() {
        return this.wdwMMThirtyDayAdv;
    }

    @Nullable
    public final CBEntitlementDTO getWdwUnknown() {
        return this.wdwUnknown;
    }

    public int hashCode() {
        CBEntitlementDTO cBEntitlementDTO = this.dlrPPOneDay;
        int iHashCode = (cBEntitlementDTO == null ? 0 : cBEntitlementDTO.hashCode()) * 31;
        CBEntitlementDTO cBEntitlementDTO2 = this.dlrPPOneWeek;
        int iHashCode2 = (iHashCode + (cBEntitlementDTO2 == null ? 0 : cBEntitlementDTO2.hashCode())) * 31;
        CBEntitlementDTO cBEntitlementDTO3 = this.dlrUnknown;
        int iHashCode3 = (iHashCode2 + (cBEntitlementDTO3 == null ? 0 : cBEntitlementDTO3.hashCode())) * 31;
        CBEntitlementDTO cBEntitlementDTO4 = this.wdwMMOneDay;
        int iHashCode4 = (iHashCode3 + (cBEntitlementDTO4 == null ? 0 : cBEntitlementDTO4.hashCode())) * 31;
        CBEntitlementDTO cBEntitlementDTO5 = this.wdwMMThirtyDay;
        int iHashCode5 = (iHashCode4 + (cBEntitlementDTO5 == null ? 0 : cBEntitlementDTO5.hashCode())) * 31;
        CBEntitlementDTO cBEntitlementDTO6 = this.wdwMMThirtyDayAdv;
        int iHashCode6 = (iHashCode5 + (cBEntitlementDTO6 == null ? 0 : cBEntitlementDTO6.hashCode())) * 31;
        CBEntitlementDTO cBEntitlementDTO7 = this.wdwUnknown;
        return iHashCode6 + (cBEntitlementDTO7 != null ? cBEntitlementDTO7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBItemsDTO(dlrPPOneDay=" + this.dlrPPOneDay + ", dlrPPOneWeek=" + this.dlrPPOneWeek + ", dlrUnknown=" + this.dlrUnknown + ", wdwMMOneDay=" + this.wdwMMOneDay + ", wdwMMThirtyDay=" + this.wdwMMThirtyDay + ", wdwMMThirtyDayAdv=" + this.wdwMMThirtyDayAdv + ", wdwUnknown=" + this.wdwUnknown + ")";
    }

    @JsonCreator
    public CBItemsDTO(@JsonProperty("dlrPPOneDay") @Nullable CBEntitlementDTO cBEntitlementDTO, @JsonProperty("dlrPPOneWeek") @Nullable CBEntitlementDTO cBEntitlementDTO2, @JsonProperty("dlrUnknown") @Nullable CBEntitlementDTO cBEntitlementDTO3, @JsonProperty("wdwMMOneDay") @Nullable CBEntitlementDTO cBEntitlementDTO4, @JsonProperty("wdwMMThirtyDay") @Nullable CBEntitlementDTO cBEntitlementDTO5, @JsonProperty("wdwMMThirtyDayAdv") @Nullable CBEntitlementDTO cBEntitlementDTO6, @JsonProperty("wdwUnknown") @Nullable CBEntitlementDTO cBEntitlementDTO7) {
        this.dlrPPOneDay = cBEntitlementDTO;
        this.dlrPPOneWeek = cBEntitlementDTO2;
        this.dlrUnknown = cBEntitlementDTO3;
        this.wdwMMOneDay = cBEntitlementDTO4;
        this.wdwMMThirtyDay = cBEntitlementDTO5;
        this.wdwMMThirtyDayAdv = cBEntitlementDTO6;
        this.wdwUnknown = cBEntitlementDTO7;
    }

    public /* synthetic */ CBItemsDTO(CBEntitlementDTO cBEntitlementDTO, CBEntitlementDTO cBEntitlementDTO2, CBEntitlementDTO cBEntitlementDTO3, CBEntitlementDTO cBEntitlementDTO4, CBEntitlementDTO cBEntitlementDTO5, CBEntitlementDTO cBEntitlementDTO6, CBEntitlementDTO cBEntitlementDTO7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBEntitlementDTO, (i & 2) != 0 ? null : cBEntitlementDTO2, (i & 4) != 0 ? null : cBEntitlementDTO3, (i & 8) != 0 ? null : cBEntitlementDTO4, (i & 16) != 0 ? null : cBEntitlementDTO5, (i & 32) != 0 ? null : cBEntitlementDTO6, (i & 64) != 0 ? null : cBEntitlementDTO7);
    }
}
