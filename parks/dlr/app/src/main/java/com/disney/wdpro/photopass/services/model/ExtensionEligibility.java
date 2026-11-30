package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "", "hasNoneCompExt", "", "hasEligibleMediaCompExt", "<init>", "(ZZ)V", "getHasNoneCompExt", "()Z", "getHasEligibleMediaCompExt", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class ExtensionEligibility {
    private final boolean hasEligibleMediaCompExt;
    private final boolean hasNoneCompExt;

    public ExtensionEligibility(boolean z, boolean z2) {
        this.hasNoneCompExt = z;
        this.hasEligibleMediaCompExt = z2;
    }

    public static /* synthetic */ ExtensionEligibility copy$default(ExtensionEligibility extensionEligibility, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = extensionEligibility.hasNoneCompExt;
        }
        if ((i & 2) != 0) {
            z2 = extensionEligibility.hasEligibleMediaCompExt;
        }
        return extensionEligibility.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasNoneCompExt() {
        return this.hasNoneCompExt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasEligibleMediaCompExt() {
        return this.hasEligibleMediaCompExt;
    }

    @NotNull
    public final ExtensionEligibility copy(boolean hasNoneCompExt, boolean hasEligibleMediaCompExt) {
        return new ExtensionEligibility(hasNoneCompExt, hasEligibleMediaCompExt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionEligibility)) {
            return false;
        }
        ExtensionEligibility extensionEligibility = (ExtensionEligibility) other;
        return this.hasNoneCompExt == extensionEligibility.hasNoneCompExt && this.hasEligibleMediaCompExt == extensionEligibility.hasEligibleMediaCompExt;
    }

    public final boolean getHasEligibleMediaCompExt() {
        return this.hasEligibleMediaCompExt;
    }

    public final boolean getHasNoneCompExt() {
        return this.hasNoneCompExt;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.hasNoneCompExt) * 31) + Boolean.hashCode(this.hasEligibleMediaCompExt);
    }

    @NotNull
    public String toString() {
        return "ExtensionEligibility(hasNoneCompExt=" + this.hasNoneCompExt + ", hasEligibleMediaCompExt=" + this.hasEligibleMediaCompExt + ")";
    }
}
