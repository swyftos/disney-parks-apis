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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBRanking;", "Ljava/io/Serializable;", "isForced", "", "position", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/disney/wdpro/photopass/services/dto/CBRanking;", "equals", "other", "", "hashCode", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBRanking implements Serializable {

    @Nullable
    private final Boolean isForced;

    @Nullable
    private final Integer position;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBRanking() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBRanking copy$default(CBRanking cBRanking, Boolean bool, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = cBRanking.isForced;
        }
        if ((i & 2) != 0) {
            num = cBRanking.position;
        }
        return cBRanking.copy(bool, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsForced() {
        return this.isForced;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPosition() {
        return this.position;
    }

    @NotNull
    public final CBRanking copy(@JsonProperty("isForced") @Nullable Boolean isForced, @JsonProperty("position") @Nullable Integer position) {
        return new CBRanking(isForced, position);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBRanking)) {
            return false;
        }
        CBRanking cBRanking = (CBRanking) other;
        return Intrinsics.areEqual(this.isForced, cBRanking.isForced) && Intrinsics.areEqual(this.position, cBRanking.position);
    }

    @Nullable
    public final Integer getPosition() {
        return this.position;
    }

    public int hashCode() {
        Boolean bool = this.isForced;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.position;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @Nullable
    public final Boolean isForced() {
        return this.isForced;
    }

    @NotNull
    public String toString() {
        return "CBRanking(isForced=" + this.isForced + ", position=" + this.position + ")";
    }

    @JsonCreator
    public CBRanking(@JsonProperty("isForced") @Nullable Boolean bool, @JsonProperty("position") @Nullable Integer num) {
        this.isForced = bool;
        this.position = num;
    }

    public /* synthetic */ CBRanking(Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num);
    }
}
