package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PetPolicyUIState;", "", "petPolicyContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyContent;", "isClickEnabled", "", "numberOfPets", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyContent;ZI)V", "getPetPolicyContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyContent;", "()Z", "getNumberOfPets", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetPolicyUIState {
    public static final int $stable = 0;
    private final boolean isClickEnabled;
    private final int numberOfPets;

    @Nullable
    private final PetPolicyContent petPolicyContent;

    public PetPolicyUIState() {
        this(null, false, 0, 7, null);
    }

    public static /* synthetic */ PetPolicyUIState copy$default(PetPolicyUIState petPolicyUIState, PetPolicyContent petPolicyContent, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            petPolicyContent = petPolicyUIState.petPolicyContent;
        }
        if ((i2 & 2) != 0) {
            z = petPolicyUIState.isClickEnabled;
        }
        if ((i2 & 4) != 0) {
            i = petPolicyUIState.numberOfPets;
        }
        return petPolicyUIState.copy(petPolicyContent, z, i);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PetPolicyContent getPetPolicyContent() {
        return this.petPolicyContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsClickEnabled() {
        return this.isClickEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumberOfPets() {
        return this.numberOfPets;
    }

    @NotNull
    public final PetPolicyUIState copy(@Nullable PetPolicyContent petPolicyContent, boolean isClickEnabled, int numberOfPets) {
        return new PetPolicyUIState(petPolicyContent, isClickEnabled, numberOfPets);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetPolicyUIState)) {
            return false;
        }
        PetPolicyUIState petPolicyUIState = (PetPolicyUIState) other;
        return Intrinsics.areEqual(this.petPolicyContent, petPolicyUIState.petPolicyContent) && this.isClickEnabled == petPolicyUIState.isClickEnabled && this.numberOfPets == petPolicyUIState.numberOfPets;
    }

    public final int getNumberOfPets() {
        return this.numberOfPets;
    }

    @Nullable
    public final PetPolicyContent getPetPolicyContent() {
        return this.petPolicyContent;
    }

    public int hashCode() {
        PetPolicyContent petPolicyContent = this.petPolicyContent;
        return ((((petPolicyContent == null ? 0 : petPolicyContent.hashCode()) * 31) + Boolean.hashCode(this.isClickEnabled)) * 31) + Integer.hashCode(this.numberOfPets);
    }

    public final boolean isClickEnabled() {
        return this.isClickEnabled;
    }

    @NotNull
    public String toString() {
        return "PetPolicyUIState(petPolicyContent=" + this.petPolicyContent + ", isClickEnabled=" + this.isClickEnabled + ", numberOfPets=" + this.numberOfPets + ")";
    }

    public PetPolicyUIState(@Nullable PetPolicyContent petPolicyContent, boolean z, int i) {
        this.petPolicyContent = petPolicyContent;
        this.isClickEnabled = z;
        this.numberOfPets = i;
    }

    public /* synthetic */ PetPolicyUIState(PetPolicyContent petPolicyContent, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : petPolicyContent, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? 0 : i);
    }
}
