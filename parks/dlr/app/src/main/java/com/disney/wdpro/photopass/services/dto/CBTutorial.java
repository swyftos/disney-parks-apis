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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBTutorial;", "Ljava/io/Serializable;", "castle", "", "Lcom/disney/wdpro/photopass/services/dto/CBTutorialModal;", "photoMontage", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getCastle", "()Ljava/util/List;", "getPhotoMontage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBTutorial implements Serializable {

    @Nullable
    private final List<CBTutorialModal> castle;

    @Nullable
    private final List<CBTutorialModal> photoMontage;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBTutorial() {
        List list = null;
        this(list, list, 3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBTutorial copy$default(CBTutorial cBTutorial, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cBTutorial.castle;
        }
        if ((i & 2) != 0) {
            list2 = cBTutorial.photoMontage;
        }
        return cBTutorial.copy(list, list2);
    }

    @Nullable
    public final List<CBTutorialModal> component1() {
        return this.castle;
    }

    @Nullable
    public final List<CBTutorialModal> component2() {
        return this.photoMontage;
    }

    @NotNull
    public final CBTutorial copy(@JsonProperty("castle") @Nullable List<CBTutorialModal> castle, @JsonProperty("photoMontage") @Nullable List<CBTutorialModal> photoMontage) {
        return new CBTutorial(castle, photoMontage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBTutorial)) {
            return false;
        }
        CBTutorial cBTutorial = (CBTutorial) other;
        return Intrinsics.areEqual(this.castle, cBTutorial.castle) && Intrinsics.areEqual(this.photoMontage, cBTutorial.photoMontage);
    }

    @Nullable
    public final List<CBTutorialModal> getCastle() {
        return this.castle;
    }

    @Nullable
    public final List<CBTutorialModal> getPhotoMontage() {
        return this.photoMontage;
    }

    public int hashCode() {
        List<CBTutorialModal> list = this.castle;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<CBTutorialModal> list2 = this.photoMontage;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBTutorial(castle=" + this.castle + ", photoMontage=" + this.photoMontage + ")";
    }

    @JsonCreator
    public CBTutorial(@JsonProperty("castle") @Nullable List<CBTutorialModal> list, @JsonProperty("photoMontage") @Nullable List<CBTutorialModal> list2) {
        this.castle = list;
        this.photoMontage = list2;
    }

    public /* synthetic */ CBTutorial(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }
}
