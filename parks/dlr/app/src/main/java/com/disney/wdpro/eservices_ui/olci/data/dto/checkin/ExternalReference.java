package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;", "", "referenceName", "", "referenceValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReferenceName", "()Ljava/lang/String;", "setReferenceName", "(Ljava/lang/String;)V", "getReferenceValue", "setReferenceValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ExternalReference {
    public static final int $stable = 8;

    @Nullable
    private String referenceName;

    @Nullable
    private String referenceValue;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExternalReference() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ ExternalReference copy$default(ExternalReference externalReference, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = externalReference.getReferenceName();
        }
        if ((i & 2) != 0) {
            str2 = externalReference.getReferenceValue();
        }
        return externalReference.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getReferenceName();
    }

    @Nullable
    public final String component2() {
        return getReferenceValue();
    }

    @NotNull
    public final ExternalReference copy(@Nullable String referenceName, @Nullable String referenceValue) {
        return new ExternalReference(referenceName, referenceValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalReference)) {
            return false;
        }
        ExternalReference externalReference = (ExternalReference) other;
        return Intrinsics.areEqual(getReferenceName(), externalReference.getReferenceName()) && Intrinsics.areEqual(getReferenceValue(), externalReference.getReferenceValue());
    }

    @Nullable
    public String getReferenceName() {
        return this.referenceName;
    }

    @Nullable
    public String getReferenceValue() {
        return this.referenceValue;
    }

    public int hashCode() {
        return ((getReferenceName() == null ? 0 : getReferenceName().hashCode()) * 31) + (getReferenceValue() != null ? getReferenceValue().hashCode() : 0);
    }

    public void setReferenceName(@Nullable String str) {
        this.referenceName = str;
    }

    public void setReferenceValue(@Nullable String str) {
        this.referenceValue = str;
    }

    @NotNull
    public String toString() {
        return "ExternalReference(referenceName=" + getReferenceName() + ", referenceValue=" + getReferenceValue() + ")";
    }

    public ExternalReference(@Nullable String str, @Nullable String str2) {
        this.referenceName = str;
        this.referenceValue = str2;
    }

    public /* synthetic */ ExternalReference(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
