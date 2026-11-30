package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardContainer;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsCopiesCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestCardCopies;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainScreenCardsCopies;", "", "addressCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressCard;", "creditCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardContainer;", "guestPinsCard", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;", "resortMessagingCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCard;", "roomRequestCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;", "petPolicyCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;", "arrivalTimeCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardContainer;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;)V", "getAddressCardCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressCard;", "getCreditCardCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardContainer;", "getGuestPinsCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;", "getResortMessagingCardCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCard;", "getRoomRequestCardCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;", "getPetPolicyCardCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;", "getArrivalTimeCardCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInMainScreenCardsCopies {
    public static final int $stable = 0;

    @Nullable
    private final AddressCard addressCardCopies;

    @Nullable
    private final ArrivalTimeCard arrivalTimeCardCopies;

    @Nullable
    private final CreditCardContainer creditCardCopies;

    @Nullable
    private final PinsCopiesCard guestPinsCard;

    @Nullable
    private final PetPolicyCardCopies petPolicyCardCopies;

    @Nullable
    private final ResortMessagingCard resortMessagingCardCopies;

    @Nullable
    private final RoomRequestCardCopies roomRequestCardCopies;

    public CheckInMainScreenCardsCopies(@Nullable AddressCard addressCard, @Nullable CreditCardContainer creditCardContainer, @Nullable PinsCopiesCard pinsCopiesCard, @Nullable ResortMessagingCard resortMessagingCard, @Nullable RoomRequestCardCopies roomRequestCardCopies, @Nullable PetPolicyCardCopies petPolicyCardCopies, @Nullable ArrivalTimeCard arrivalTimeCard) {
        this.addressCardCopies = addressCard;
        this.creditCardCopies = creditCardContainer;
        this.guestPinsCard = pinsCopiesCard;
        this.resortMessagingCardCopies = resortMessagingCard;
        this.roomRequestCardCopies = roomRequestCardCopies;
        this.petPolicyCardCopies = petPolicyCardCopies;
        this.arrivalTimeCardCopies = arrivalTimeCard;
    }

    public static /* synthetic */ CheckInMainScreenCardsCopies copy$default(CheckInMainScreenCardsCopies checkInMainScreenCardsCopies, AddressCard addressCard, CreditCardContainer creditCardContainer, PinsCopiesCard pinsCopiesCard, ResortMessagingCard resortMessagingCard, RoomRequestCardCopies roomRequestCardCopies, PetPolicyCardCopies petPolicyCardCopies, ArrivalTimeCard arrivalTimeCard, int i, Object obj) {
        if ((i & 1) != 0) {
            addressCard = checkInMainScreenCardsCopies.addressCardCopies;
        }
        if ((i & 2) != 0) {
            creditCardContainer = checkInMainScreenCardsCopies.creditCardCopies;
        }
        if ((i & 4) != 0) {
            pinsCopiesCard = checkInMainScreenCardsCopies.guestPinsCard;
        }
        if ((i & 8) != 0) {
            resortMessagingCard = checkInMainScreenCardsCopies.resortMessagingCardCopies;
        }
        if ((i & 16) != 0) {
            roomRequestCardCopies = checkInMainScreenCardsCopies.roomRequestCardCopies;
        }
        if ((i & 32) != 0) {
            petPolicyCardCopies = checkInMainScreenCardsCopies.petPolicyCardCopies;
        }
        if ((i & 64) != 0) {
            arrivalTimeCard = checkInMainScreenCardsCopies.arrivalTimeCardCopies;
        }
        PetPolicyCardCopies petPolicyCardCopies2 = petPolicyCardCopies;
        ArrivalTimeCard arrivalTimeCard2 = arrivalTimeCard;
        RoomRequestCardCopies roomRequestCardCopies2 = roomRequestCardCopies;
        PinsCopiesCard pinsCopiesCard2 = pinsCopiesCard;
        return checkInMainScreenCardsCopies.copy(addressCard, creditCardContainer, pinsCopiesCard2, resortMessagingCard, roomRequestCardCopies2, petPolicyCardCopies2, arrivalTimeCard2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AddressCard getAddressCardCopies() {
        return this.addressCardCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CreditCardContainer getCreditCardCopies() {
        return this.creditCardCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PinsCopiesCard getGuestPinsCard() {
        return this.guestPinsCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ResortMessagingCard getResortMessagingCardCopies() {
        return this.resortMessagingCardCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RoomRequestCardCopies getRoomRequestCardCopies() {
        return this.roomRequestCardCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PetPolicyCardCopies getPetPolicyCardCopies() {
        return this.petPolicyCardCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ArrivalTimeCard getArrivalTimeCardCopies() {
        return this.arrivalTimeCardCopies;
    }

    @NotNull
    public final CheckInMainScreenCardsCopies copy(@Nullable AddressCard addressCardCopies, @Nullable CreditCardContainer creditCardCopies, @Nullable PinsCopiesCard guestPinsCard, @Nullable ResortMessagingCard resortMessagingCardCopies, @Nullable RoomRequestCardCopies roomRequestCardCopies, @Nullable PetPolicyCardCopies petPolicyCardCopies, @Nullable ArrivalTimeCard arrivalTimeCardCopies) {
        return new CheckInMainScreenCardsCopies(addressCardCopies, creditCardCopies, guestPinsCard, resortMessagingCardCopies, roomRequestCardCopies, petPolicyCardCopies, arrivalTimeCardCopies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInMainScreenCardsCopies)) {
            return false;
        }
        CheckInMainScreenCardsCopies checkInMainScreenCardsCopies = (CheckInMainScreenCardsCopies) other;
        return Intrinsics.areEqual(this.addressCardCopies, checkInMainScreenCardsCopies.addressCardCopies) && Intrinsics.areEqual(this.creditCardCopies, checkInMainScreenCardsCopies.creditCardCopies) && Intrinsics.areEqual(this.guestPinsCard, checkInMainScreenCardsCopies.guestPinsCard) && Intrinsics.areEqual(this.resortMessagingCardCopies, checkInMainScreenCardsCopies.resortMessagingCardCopies) && Intrinsics.areEqual(this.roomRequestCardCopies, checkInMainScreenCardsCopies.roomRequestCardCopies) && Intrinsics.areEqual(this.petPolicyCardCopies, checkInMainScreenCardsCopies.petPolicyCardCopies) && Intrinsics.areEqual(this.arrivalTimeCardCopies, checkInMainScreenCardsCopies.arrivalTimeCardCopies);
    }

    @Nullable
    public final AddressCard getAddressCardCopies() {
        return this.addressCardCopies;
    }

    @Nullable
    public final ArrivalTimeCard getArrivalTimeCardCopies() {
        return this.arrivalTimeCardCopies;
    }

    @Nullable
    public final CreditCardContainer getCreditCardCopies() {
        return this.creditCardCopies;
    }

    @Nullable
    public final PinsCopiesCard getGuestPinsCard() {
        return this.guestPinsCard;
    }

    @Nullable
    public final PetPolicyCardCopies getPetPolicyCardCopies() {
        return this.petPolicyCardCopies;
    }

    @Nullable
    public final ResortMessagingCard getResortMessagingCardCopies() {
        return this.resortMessagingCardCopies;
    }

    @Nullable
    public final RoomRequestCardCopies getRoomRequestCardCopies() {
        return this.roomRequestCardCopies;
    }

    public int hashCode() {
        AddressCard addressCard = this.addressCardCopies;
        int iHashCode = (addressCard == null ? 0 : addressCard.hashCode()) * 31;
        CreditCardContainer creditCardContainer = this.creditCardCopies;
        int iHashCode2 = (iHashCode + (creditCardContainer == null ? 0 : creditCardContainer.hashCode())) * 31;
        PinsCopiesCard pinsCopiesCard = this.guestPinsCard;
        int iHashCode3 = (iHashCode2 + (pinsCopiesCard == null ? 0 : pinsCopiesCard.hashCode())) * 31;
        ResortMessagingCard resortMessagingCard = this.resortMessagingCardCopies;
        int iHashCode4 = (iHashCode3 + (resortMessagingCard == null ? 0 : resortMessagingCard.hashCode())) * 31;
        RoomRequestCardCopies roomRequestCardCopies = this.roomRequestCardCopies;
        int iHashCode5 = (iHashCode4 + (roomRequestCardCopies == null ? 0 : roomRequestCardCopies.hashCode())) * 31;
        PetPolicyCardCopies petPolicyCardCopies = this.petPolicyCardCopies;
        int iHashCode6 = (iHashCode5 + (petPolicyCardCopies == null ? 0 : petPolicyCardCopies.hashCode())) * 31;
        ArrivalTimeCard arrivalTimeCard = this.arrivalTimeCardCopies;
        return iHashCode6 + (arrivalTimeCard != null ? arrivalTimeCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInMainScreenCardsCopies(addressCardCopies=" + this.addressCardCopies + ", creditCardCopies=" + this.creditCardCopies + ", guestPinsCard=" + this.guestPinsCard + ", resortMessagingCardCopies=" + this.resortMessagingCardCopies + ", roomRequestCardCopies=" + this.roomRequestCardCopies + ", petPolicyCardCopies=" + this.petPolicyCardCopies + ", arrivalTimeCardCopies=" + this.arrivalTimeCardCopies + ")";
    }
}
