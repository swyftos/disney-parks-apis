package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyDetailView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyContent;", "", "petPolicyContentDetail", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;", "petPolicyTermsAndConditions", "", "numberOfPets", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;Ljava/lang/String;I)V", "getPetPolicyContentDetail", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;", "getPetPolicyTermsAndConditions", "()Ljava/lang/String;", "getNumberOfPets", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetPolicyContent {
    public static final int $stable = 0;
    private final int numberOfPets;

    @Nullable
    private final PetPolicyDetailView petPolicyContentDetail;

    @Nullable
    private final String petPolicyTermsAndConditions;

    public PetPolicyContent(@Nullable PetPolicyDetailView petPolicyDetailView, @Nullable String str, int i) {
        this.petPolicyContentDetail = petPolicyDetailView;
        this.petPolicyTermsAndConditions = str;
        this.numberOfPets = i;
    }

    public static /* synthetic */ PetPolicyContent copy$default(PetPolicyContent petPolicyContent, PetPolicyDetailView petPolicyDetailView, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            petPolicyDetailView = petPolicyContent.petPolicyContentDetail;
        }
        if ((i2 & 2) != 0) {
            str = petPolicyContent.petPolicyTermsAndConditions;
        }
        if ((i2 & 4) != 0) {
            i = petPolicyContent.numberOfPets;
        }
        return petPolicyContent.copy(petPolicyDetailView, str, i);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PetPolicyDetailView getPetPolicyContentDetail() {
        return this.petPolicyContentDetail;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPetPolicyTermsAndConditions() {
        return this.petPolicyTermsAndConditions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumberOfPets() {
        return this.numberOfPets;
    }

    @NotNull
    public final PetPolicyContent copy(@Nullable PetPolicyDetailView petPolicyContentDetail, @Nullable String petPolicyTermsAndConditions, int numberOfPets) {
        return new PetPolicyContent(petPolicyContentDetail, petPolicyTermsAndConditions, numberOfPets);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetPolicyContent)) {
            return false;
        }
        PetPolicyContent petPolicyContent = (PetPolicyContent) other;
        return Intrinsics.areEqual(this.petPolicyContentDetail, petPolicyContent.petPolicyContentDetail) && Intrinsics.areEqual(this.petPolicyTermsAndConditions, petPolicyContent.petPolicyTermsAndConditions) && this.numberOfPets == petPolicyContent.numberOfPets;
    }

    public final int getNumberOfPets() {
        return this.numberOfPets;
    }

    @Nullable
    public final PetPolicyDetailView getPetPolicyContentDetail() {
        return this.petPolicyContentDetail;
    }

    @Nullable
    public final String getPetPolicyTermsAndConditions() {
        return this.petPolicyTermsAndConditions;
    }

    public int hashCode() {
        PetPolicyDetailView petPolicyDetailView = this.petPolicyContentDetail;
        int iHashCode = (petPolicyDetailView == null ? 0 : petPolicyDetailView.hashCode()) * 31;
        String str = this.petPolicyTermsAndConditions;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.numberOfPets);
    }

    @NotNull
    public String toString() {
        return "PetPolicyContent(petPolicyContentDetail=" + this.petPolicyContentDetail + ", petPolicyTermsAndConditions=" + this.petPolicyTermsAndConditions + ", numberOfPets=" + this.numberOfPets + ")";
    }

    public /* synthetic */ PetPolicyContent(PetPolicyDetailView petPolicyDetailView, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(petPolicyDetailView, str, (i2 & 4) != 0 ? 0 : i);
    }
}
