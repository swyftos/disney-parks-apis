package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/PreconditionModel;", "type", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "result", "", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Z)V", "getType", "()Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "getResult", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LensPrecondition implements PreconditionModel {
    public static final int $stable = 0;
    private final boolean result;

    @NotNull
    private final RestrictionType type;

    public LensPrecondition(@NotNull RestrictionType restrictionType, boolean z) {
        Intrinsics.checkNotNullParameter(restrictionType, "type");
        this.type = restrictionType;
        this.result = z;
    }

    public static /* synthetic */ LensPrecondition copy$default(LensPrecondition lensPrecondition, RestrictionType restrictionType, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            restrictionType = lensPrecondition.type;
        }
        if ((i & 2) != 0) {
            z = lensPrecondition.result;
        }
        return lensPrecondition.copy(restrictionType, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RestrictionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getResult() {
        return this.result;
    }

    @NotNull
    public final LensPrecondition copy(@NotNull RestrictionType type, boolean result) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new LensPrecondition(type, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LensPrecondition)) {
            return false;
        }
        LensPrecondition lensPrecondition = (LensPrecondition) other;
        return this.type == lensPrecondition.type && this.result == lensPrecondition.result;
    }

    public final boolean getResult() {
        return this.result;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.PreconditionModel
    @NotNull
    public RestrictionType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Boolean.hashCode(this.result);
    }

    @NotNull
    public String toString() {
        return "LensPrecondition(type=" + this.type + ", result=" + this.result + ")";
    }
}
