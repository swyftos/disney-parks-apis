package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenu;", "", "v1", "Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;)V", "getV1", "()Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBOverflowMenu {

    @Nullable
    private final CBOverflowMenuV1 v1;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public CBOverflowMenu() {
        CBOverflowMenuV1 cBOverflowMenuV1 = null;
        this(cBOverflowMenuV1, 1, cBOverflowMenuV1);
    }

    public static /* synthetic */ CBOverflowMenu copy$default(CBOverflowMenu cBOverflowMenu, CBOverflowMenuV1 cBOverflowMenuV1, int i, Object obj) {
        if ((i & 1) != 0) {
            cBOverflowMenuV1 = cBOverflowMenu.v1;
        }
        return cBOverflowMenu.copy(cBOverflowMenuV1);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBOverflowMenuV1 getV1() {
        return this.v1;
    }

    @NotNull
    public final CBOverflowMenu copy(@JsonProperty("v1") @Nullable CBOverflowMenuV1 v1) {
        return new CBOverflowMenu(v1);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CBOverflowMenu) && Intrinsics.areEqual(this.v1, ((CBOverflowMenu) other).v1);
    }

    @Nullable
    public final CBOverflowMenuV1 getV1() {
        return this.v1;
    }

    public int hashCode() {
        CBOverflowMenuV1 cBOverflowMenuV1 = this.v1;
        if (cBOverflowMenuV1 == null) {
            return 0;
        }
        return cBOverflowMenuV1.hashCode();
    }

    @NotNull
    public String toString() {
        return "CBOverflowMenu(v1=" + this.v1 + ")";
    }

    @JsonCreator
    public CBOverflowMenu(@JsonProperty("v1") @Nullable CBOverflowMenuV1 cBOverflowMenuV1) {
        this.v1 = cBOverflowMenuV1;
    }

    public /* synthetic */ CBOverflowMenu(CBOverflowMenuV1 cBOverflowMenuV1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBOverflowMenuV1);
    }
}
