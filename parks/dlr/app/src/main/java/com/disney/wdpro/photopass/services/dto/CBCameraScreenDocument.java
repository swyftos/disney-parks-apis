package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003JP\u0010\u001f\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "Ljava/io/Serializable;", "lenses", "", "Lcom/disney/wdpro/photopass/services/dto/CBLens;", "maxNumberOfLens", "", "defaultLens", "Lcom/disney/wdpro/photopass/services/dto/CBDefaultLens;", "gating", "Lcom/disney/wdpro/photopass/services/dto/CBGatings;", "exploreContent", "Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/photopass/services/dto/CBDefaultLens;Lcom/disney/wdpro/photopass/services/dto/CBGatings;Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;)V", "getLenses", "()Ljava/util/List;", "getMaxNumberOfLens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDefaultLens", "()Lcom/disney/wdpro/photopass/services/dto/CBDefaultLens;", "getGating", "()Lcom/disney/wdpro/photopass/services/dto/CBGatings;", "getExploreContent", "()Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/photopass/services/dto/CBDefaultLens;Lcom/disney/wdpro/photopass/services/dto/CBGatings;Lcom/disney/wdpro/photopass/services/dto/CBExploreContent;)Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "equals", "", "other", "", "hashCode", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBCameraScreenDocument implements Serializable {

    @Nullable
    private final CBDefaultLens defaultLens;

    @Nullable
    private final CBExploreContent exploreContent;

    @Nullable
    private final CBGatings gating;

    @Nullable
    private final List<CBLens> lenses;

    @Nullable
    private final Integer maxNumberOfLens;

    @JsonCreator
    public CBCameraScreenDocument() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBCameraScreenDocument copy$default(CBCameraScreenDocument cBCameraScreenDocument, List list, Integer num, CBDefaultLens cBDefaultLens, CBGatings cBGatings, CBExploreContent cBExploreContent, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cBCameraScreenDocument.lenses;
        }
        if ((i & 2) != 0) {
            num = cBCameraScreenDocument.maxNumberOfLens;
        }
        if ((i & 4) != 0) {
            cBDefaultLens = cBCameraScreenDocument.defaultLens;
        }
        if ((i & 8) != 0) {
            cBGatings = cBCameraScreenDocument.gating;
        }
        if ((i & 16) != 0) {
            cBExploreContent = cBCameraScreenDocument.exploreContent;
        }
        CBExploreContent cBExploreContent2 = cBExploreContent;
        CBDefaultLens cBDefaultLens2 = cBDefaultLens;
        return cBCameraScreenDocument.copy(list, num, cBDefaultLens2, cBGatings, cBExploreContent2);
    }

    @Nullable
    public final List<CBLens> component1() {
        return this.lenses;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxNumberOfLens() {
        return this.maxNumberOfLens;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBDefaultLens getDefaultLens() {
        return this.defaultLens;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBGatings getGating() {
        return this.gating;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBExploreContent getExploreContent() {
        return this.exploreContent;
    }

    @NotNull
    public final CBCameraScreenDocument copy(@JsonProperty("lenses") @Nullable List<CBLens> lenses, @JsonProperty("maxNumberOfLens") @Nullable Integer maxNumberOfLens, @JsonProperty("defaultLens") @Nullable CBDefaultLens defaultLens, @JsonProperty("gating") @Nullable CBGatings gating, @JsonProperty("exploreContent") @Nullable CBExploreContent exploreContent) {
        return new CBCameraScreenDocument(lenses, maxNumberOfLens, defaultLens, gating, exploreContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBCameraScreenDocument)) {
            return false;
        }
        CBCameraScreenDocument cBCameraScreenDocument = (CBCameraScreenDocument) other;
        return Intrinsics.areEqual(this.lenses, cBCameraScreenDocument.lenses) && Intrinsics.areEqual(this.maxNumberOfLens, cBCameraScreenDocument.maxNumberOfLens) && Intrinsics.areEqual(this.defaultLens, cBCameraScreenDocument.defaultLens) && Intrinsics.areEqual(this.gating, cBCameraScreenDocument.gating) && Intrinsics.areEqual(this.exploreContent, cBCameraScreenDocument.exploreContent);
    }

    @Nullable
    public final CBDefaultLens getDefaultLens() {
        return this.defaultLens;
    }

    @Nullable
    public final CBExploreContent getExploreContent() {
        return this.exploreContent;
    }

    @Nullable
    public final CBGatings getGating() {
        return this.gating;
    }

    @Nullable
    public final List<CBLens> getLenses() {
        return this.lenses;
    }

    @Nullable
    public final Integer getMaxNumberOfLens() {
        return this.maxNumberOfLens;
    }

    public int hashCode() {
        List<CBLens> list = this.lenses;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.maxNumberOfLens;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        CBDefaultLens cBDefaultLens = this.defaultLens;
        int iHashCode3 = (iHashCode2 + (cBDefaultLens == null ? 0 : cBDefaultLens.hashCode())) * 31;
        CBGatings cBGatings = this.gating;
        int iHashCode4 = (iHashCode3 + (cBGatings == null ? 0 : cBGatings.hashCode())) * 31;
        CBExploreContent cBExploreContent = this.exploreContent;
        return iHashCode4 + (cBExploreContent != null ? cBExploreContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBCameraScreenDocument(lenses=" + this.lenses + ", maxNumberOfLens=" + this.maxNumberOfLens + ", defaultLens=" + this.defaultLens + ", gating=" + this.gating + ", exploreContent=" + this.exploreContent + ")";
    }

    @JsonCreator
    public CBCameraScreenDocument(@JsonProperty("lenses") @Nullable List<CBLens> list, @JsonProperty("maxNumberOfLens") @Nullable Integer num, @JsonProperty("defaultLens") @Nullable CBDefaultLens cBDefaultLens, @JsonProperty("gating") @Nullable CBGatings cBGatings, @JsonProperty("exploreContent") @Nullable CBExploreContent cBExploreContent) {
        this.lenses = list;
        this.maxNumberOfLens = num;
        this.defaultLens = cBDefaultLens;
        this.gating = cBGatings;
        this.exploreContent = cBExploreContent;
    }

    public /* synthetic */ CBCameraScreenDocument(List list, Integer num, CBDefaultLens cBDefaultLens, CBGatings cBGatings, CBExploreContent cBExploreContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : cBDefaultLens, (i & 8) != 0 ? null : cBGatings, (i & 16) != 0 ? null : cBExploreContent);
    }
}
