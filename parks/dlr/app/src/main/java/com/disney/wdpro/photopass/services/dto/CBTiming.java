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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBTiming;", "Ljava/io/Serializable;", "show", "", "hide", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getShow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHide", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/photopass/services/dto/CBTiming;", "equals", "", "other", "", "hashCode", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBTiming implements Serializable {

    @Nullable
    private final Integer hide;

    @Nullable
    private final Integer show;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBTiming() {
        Integer num = null;
        this(num, num, 3, num);
    }

    public static /* synthetic */ CBTiming copy$default(CBTiming cBTiming, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = cBTiming.show;
        }
        if ((i & 2) != 0) {
            num2 = cBTiming.hide;
        }
        return cBTiming.copy(num, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getShow() {
        return this.show;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHide() {
        return this.hide;
    }

    @NotNull
    public final CBTiming copy(@JsonProperty("show") @Nullable Integer show, @JsonProperty("hide") @Nullable Integer hide) {
        return new CBTiming(show, hide);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBTiming)) {
            return false;
        }
        CBTiming cBTiming = (CBTiming) other;
        return Intrinsics.areEqual(this.show, cBTiming.show) && Intrinsics.areEqual(this.hide, cBTiming.hide);
    }

    @Nullable
    public final Integer getHide() {
        return this.hide;
    }

    @Nullable
    public final Integer getShow() {
        return this.show;
    }

    public int hashCode() {
        Integer num = this.show;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.hide;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBTiming(show=" + this.show + ", hide=" + this.hide + ")";
    }

    @JsonCreator
    public CBTiming(@JsonProperty("show") @Nullable Integer num, @JsonProperty("hide") @Nullable Integer num2) {
        this.show = num;
        this.hide = num2;
    }

    public /* synthetic */ CBTiming(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
