package com.go.disney.disneycruise.onboard.data.guest.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestCapabilities.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities;", "", "capabilities", "Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities$Capabilities;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities$Capabilities;)V", "getCapabilities", "()Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities$Capabilities;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Capabilities", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GuestCapabilities {

    @SerializedName("capabilities")
    private final Capabilities capabilities;

    public static /* synthetic */ GuestCapabilities copy$default(GuestCapabilities guestCapabilities, Capabilities capabilities, int i, Object obj) {
        if ((i & 1) != 0) {
            capabilities = guestCapabilities.capabilities;
        }
        return guestCapabilities.copy(capabilities);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    public final GuestCapabilities copy(Capabilities capabilities) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        return new GuestCapabilities(capabilities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuestCapabilities) && Intrinsics.areEqual(this.capabilities, ((GuestCapabilities) other).capabilities);
    }

    public int hashCode() {
        return this.capabilities.hashCode();
    }

    public String toString() {
        return "GuestCapabilities(capabilities=" + this.capabilities + ")";
    }

    public GuestCapabilities(Capabilities capabilities) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.capabilities = capabilities;
    }

    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    /* JADX INFO: compiled from: GuestCapabilities.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/guest/model/GuestCapabilities$Capabilities;", "", "canMakeInAppPurchase", "", "hasPurchasePin", "canSetMinorPermission", "canChatWithCrewMember", "canUseBluetooth", "<init>", "(ZZZZZ)V", "getCanMakeInAppPurchase", "()Z", "getHasPurchasePin", "getCanSetMinorPermission", "getCanChatWithCrewMember", "getCanUseBluetooth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Capabilities {

        @SerializedName("canChatWithCrewMember")
        private final boolean canChatWithCrewMember;

        @SerializedName("canMakeInAppPurchase")
        private final boolean canMakeInAppPurchase;

        @SerializedName("canSetMinorPermission")
        private final boolean canSetMinorPermission;

        @SerializedName("canUseBluetooth")
        private final boolean canUseBluetooth;

        @SerializedName("hasPurchasePin")
        private final boolean hasPurchasePin;

        public static /* synthetic */ Capabilities copy$default(Capabilities capabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
            if ((i & 1) != 0) {
                z = capabilities.canMakeInAppPurchase;
            }
            if ((i & 2) != 0) {
                z2 = capabilities.hasPurchasePin;
            }
            if ((i & 4) != 0) {
                z3 = capabilities.canSetMinorPermission;
            }
            if ((i & 8) != 0) {
                z4 = capabilities.canChatWithCrewMember;
            }
            if ((i & 16) != 0) {
                z5 = capabilities.canUseBluetooth;
            }
            boolean z6 = z5;
            boolean z7 = z3;
            return capabilities.copy(z, z2, z7, z4, z6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getCanMakeInAppPurchase() {
            return this.canMakeInAppPurchase;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasPurchasePin() {
            return this.hasPurchasePin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCanSetMinorPermission() {
            return this.canSetMinorPermission;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCanChatWithCrewMember() {
            return this.canChatWithCrewMember;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCanUseBluetooth() {
            return this.canUseBluetooth;
        }

        public final Capabilities copy(boolean canMakeInAppPurchase, boolean hasPurchasePin, boolean canSetMinorPermission, boolean canChatWithCrewMember, boolean canUseBluetooth) {
            return new Capabilities(canMakeInAppPurchase, hasPurchasePin, canSetMinorPermission, canChatWithCrewMember, canUseBluetooth);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Capabilities)) {
                return false;
            }
            Capabilities capabilities = (Capabilities) other;
            return this.canMakeInAppPurchase == capabilities.canMakeInAppPurchase && this.hasPurchasePin == capabilities.hasPurchasePin && this.canSetMinorPermission == capabilities.canSetMinorPermission && this.canChatWithCrewMember == capabilities.canChatWithCrewMember && this.canUseBluetooth == capabilities.canUseBluetooth;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.canMakeInAppPurchase) * 31) + Boolean.hashCode(this.hasPurchasePin)) * 31) + Boolean.hashCode(this.canSetMinorPermission)) * 31) + Boolean.hashCode(this.canChatWithCrewMember)) * 31) + Boolean.hashCode(this.canUseBluetooth);
        }

        public String toString() {
            return "Capabilities(canMakeInAppPurchase=" + this.canMakeInAppPurchase + ", hasPurchasePin=" + this.hasPurchasePin + ", canSetMinorPermission=" + this.canSetMinorPermission + ", canChatWithCrewMember=" + this.canChatWithCrewMember + ", canUseBluetooth=" + this.canUseBluetooth + ")";
        }

        public Capabilities(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            this.canMakeInAppPurchase = z;
            this.hasPurchasePin = z2;
            this.canSetMinorPermission = z3;
            this.canChatWithCrewMember = z4;
            this.canUseBluetooth = z5;
        }

        public final boolean getCanMakeInAppPurchase() {
            return this.canMakeInAppPurchase;
        }

        public final boolean getHasPurchasePin() {
            return this.hasPurchasePin;
        }

        public final boolean getCanSetMinorPermission() {
            return this.canSetMinorPermission;
        }

        public final boolean getCanChatWithCrewMember() {
            return this.canChatWithCrewMember;
        }

        public final boolean getCanUseBluetooth() {
            return this.canUseBluetooth;
        }
    }
}
