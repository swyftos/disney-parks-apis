package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "", "petInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;)V", "getPetInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "setPetInfo", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetPolicyInfo {
    public static final int $stable = 8;

    @Nullable
    private PetInfo petInfo;

    public PetPolicyInfo(@Nullable PetInfo petInfo) {
        this.petInfo = petInfo;
    }

    public static /* synthetic */ PetPolicyInfo copy$default(PetPolicyInfo petPolicyInfo, PetInfo petInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            petInfo = petPolicyInfo.petInfo;
        }
        return petPolicyInfo.copy(petInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PetInfo getPetInfo() {
        return this.petInfo;
    }

    @NotNull
    public final PetPolicyInfo copy(@Nullable PetInfo petInfo) {
        return new PetPolicyInfo(petInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PetPolicyInfo) && Intrinsics.areEqual(this.petInfo, ((PetPolicyInfo) other).petInfo);
    }

    @Nullable
    public final PetInfo getPetInfo() {
        return this.petInfo;
    }

    public int hashCode() {
        PetInfo petInfo = this.petInfo;
        if (petInfo == null) {
            return 0;
        }
        return petInfo.hashCode();
    }

    public final void setPetInfo(@Nullable PetInfo petInfo) {
        this.petInfo = petInfo;
    }

    @NotNull
    public String toString() {
        return "PetPolicyInfo(petInfo=" + this.petInfo + ")";
    }
}
