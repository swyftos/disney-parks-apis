package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0097\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "", "petCount", "", "sourceProcess", "", "policyAcknowledge", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getPetCount", "()I", "getSourceProcess", "()Ljava/lang/String;", "getPolicyAcknowledge", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PetInfo {
    public static final int $stable = 0;

    @NotNull
    public static final String SRC_PROCESS = "OnlineCheckIn";
    private final int petCount;

    @Nullable
    private final String policyAcknowledge;

    @NotNull
    private final String sourceProcess;

    public PetInfo() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ PetInfo copy$default(PetInfo petInfo, int i, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i2 & 1) != 0) {
            i = petInfo.getPetCount();
        }
        if ((i2 & 2) != 0) {
            str = petInfo.getSourceProcess();
        }
        if ((i2 & 4) != 0) {
            str2 = petInfo.getPolicyAcknowledge();
        }
        return petInfo.copy(i, str, str2);
    }

    public final int component1() {
        return getPetCount();
    }

    @NotNull
    public final String component2() {
        return getSourceProcess();
    }

    @Nullable
    public final String component3() {
        return getPolicyAcknowledge();
    }

    @NotNull
    public final PetInfo copy(int petCount, @NotNull String sourceProcess, @Nullable String policyAcknowledge) {
        Intrinsics.checkNotNullParameter(sourceProcess, "sourceProcess");
        return new PetInfo(petCount, sourceProcess, policyAcknowledge);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetInfo)) {
            return false;
        }
        PetInfo petInfo = (PetInfo) other;
        return getPetCount() == petInfo.getPetCount() && Intrinsics.areEqual(getSourceProcess(), petInfo.getSourceProcess()) && Intrinsics.areEqual(getPolicyAcknowledge(), petInfo.getPolicyAcknowledge());
    }

    public int getPetCount() {
        return this.petCount;
    }

    @Nullable
    public String getPolicyAcknowledge() {
        return this.policyAcknowledge;
    }

    @NotNull
    public String getSourceProcess() {
        return this.sourceProcess;
    }

    public int hashCode() {
        return (((Integer.hashCode(getPetCount()) * 31) + getSourceProcess().hashCode()) * 31) + (getPolicyAcknowledge() == null ? 0 : getPolicyAcknowledge().hashCode());
    }

    @NotNull
    public String toString() {
        return "PetInfo(petCount=" + getPetCount() + ", sourceProcess=" + getSourceProcess() + ", policyAcknowledge=" + getPolicyAcknowledge() + ")";
    }

    public PetInfo(int i, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "sourceProcess");
        this.petCount = i;
        this.sourceProcess = str;
        this.policyAcknowledge = str2;
    }

    public /* synthetic */ PetInfo(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? SRC_PROCESS : str, (i2 & 4) != 0 ? null : str2);
    }
}
