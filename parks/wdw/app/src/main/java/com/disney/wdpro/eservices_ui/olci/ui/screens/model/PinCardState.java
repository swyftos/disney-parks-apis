package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003Jm\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinCardState;", "", c.GUEST_ID, "", "guestName", "guestAvatarUrl", "guestPin", "guestPinConfirmation", "isLoggedInUser", "", "isPinMatch", "pinInputEnabled", "isPinAvailable", "pinsErrorLabel", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;)V", "getGuestId", "()Ljava/lang/String;", "getGuestName", "getGuestAvatarUrl", "getGuestPin", "getGuestPinConfirmation", "()Z", "getPinInputEnabled", "getPinsErrorLabel", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsValidationInput;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinCardState {
    public static final int $stable = 0;

    @NotNull
    private final String guestAvatarUrl;

    @NotNull
    private final String guestId;

    @NotNull
    private final String guestName;

    @NotNull
    private final String guestPin;

    @NotNull
    private final String guestPinConfirmation;
    private final boolean isLoggedInUser;
    private final boolean isPinAvailable;
    private final boolean isPinMatch;
    private final boolean pinInputEnabled;

    @NotNull
    private final PinsValidationInput pinsErrorLabel;

    public PinCardState() {
        this(null, null, null, null, null, false, false, false, false, null, 1023, null);
    }

    public static /* synthetic */ PinCardState copy$default(PinCardState pinCardState, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, boolean z4, PinsValidationInput pinsValidationInput, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pinCardState.guestId;
        }
        if ((i & 2) != 0) {
            str2 = pinCardState.guestName;
        }
        if ((i & 4) != 0) {
            str3 = pinCardState.guestAvatarUrl;
        }
        if ((i & 8) != 0) {
            str4 = pinCardState.guestPin;
        }
        if ((i & 16) != 0) {
            str5 = pinCardState.guestPinConfirmation;
        }
        if ((i & 32) != 0) {
            z = pinCardState.isLoggedInUser;
        }
        if ((i & 64) != 0) {
            z2 = pinCardState.isPinMatch;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            z3 = pinCardState.pinInputEnabled;
        }
        if ((i & 256) != 0) {
            z4 = pinCardState.isPinAvailable;
        }
        if ((i & 512) != 0) {
            pinsValidationInput = pinCardState.pinsErrorLabel;
        }
        boolean z5 = z4;
        PinsValidationInput pinsValidationInput2 = pinsValidationInput;
        boolean z6 = z2;
        boolean z7 = z3;
        String str6 = str5;
        boolean z8 = z;
        return pinCardState.copy(str, str2, str3, str4, str6, z8, z6, z7, z5, pinsValidationInput2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PinsValidationInput getPinsErrorLabel() {
        return this.pinsErrorLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestAvatarUrl() {
        return this.guestAvatarUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestPin() {
        return this.guestPin;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGuestPinConfirmation() {
        return this.guestPinConfirmation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsLoggedInUser() {
        return this.isLoggedInUser;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPinMatch() {
        return this.isPinMatch;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPinInputEnabled() {
        return this.pinInputEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsPinAvailable() {
        return this.isPinAvailable;
    }

    @NotNull
    public final PinCardState copy(@NotNull String guestId, @NotNull String guestName, @NotNull String guestAvatarUrl, @NotNull String guestPin, @NotNull String guestPinConfirmation, boolean isLoggedInUser, boolean isPinMatch, boolean pinInputEnabled, boolean isPinAvailable, @NotNull PinsValidationInput pinsErrorLabel) {
        Intrinsics.checkNotNullParameter(guestId, c.GUEST_ID);
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(guestAvatarUrl, "guestAvatarUrl");
        Intrinsics.checkNotNullParameter(guestPin, "guestPin");
        Intrinsics.checkNotNullParameter(guestPinConfirmation, "guestPinConfirmation");
        Intrinsics.checkNotNullParameter(pinsErrorLabel, "pinsErrorLabel");
        return new PinCardState(guestId, guestName, guestAvatarUrl, guestPin, guestPinConfirmation, isLoggedInUser, isPinMatch, pinInputEnabled, isPinAvailable, pinsErrorLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinCardState)) {
            return false;
        }
        PinCardState pinCardState = (PinCardState) other;
        return Intrinsics.areEqual(this.guestId, pinCardState.guestId) && Intrinsics.areEqual(this.guestName, pinCardState.guestName) && Intrinsics.areEqual(this.guestAvatarUrl, pinCardState.guestAvatarUrl) && Intrinsics.areEqual(this.guestPin, pinCardState.guestPin) && Intrinsics.areEqual(this.guestPinConfirmation, pinCardState.guestPinConfirmation) && this.isLoggedInUser == pinCardState.isLoggedInUser && this.isPinMatch == pinCardState.isPinMatch && this.pinInputEnabled == pinCardState.pinInputEnabled && this.isPinAvailable == pinCardState.isPinAvailable && Intrinsics.areEqual(this.pinsErrorLabel, pinCardState.pinsErrorLabel);
    }

    @NotNull
    public final String getGuestAvatarUrl() {
        return this.guestAvatarUrl;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final String getGuestName() {
        return this.guestName;
    }

    @NotNull
    public final String getGuestPin() {
        return this.guestPin;
    }

    @NotNull
    public final String getGuestPinConfirmation() {
        return this.guestPinConfirmation;
    }

    public final boolean getPinInputEnabled() {
        return this.pinInputEnabled;
    }

    @NotNull
    public final PinsValidationInput getPinsErrorLabel() {
        return this.pinsErrorLabel;
    }

    public int hashCode() {
        return (((((((((((((((((this.guestId.hashCode() * 31) + this.guestName.hashCode()) * 31) + this.guestAvatarUrl.hashCode()) * 31) + this.guestPin.hashCode()) * 31) + this.guestPinConfirmation.hashCode()) * 31) + Boolean.hashCode(this.isLoggedInUser)) * 31) + Boolean.hashCode(this.isPinMatch)) * 31) + Boolean.hashCode(this.pinInputEnabled)) * 31) + Boolean.hashCode(this.isPinAvailable)) * 31) + this.pinsErrorLabel.hashCode();
    }

    public final boolean isLoggedInUser() {
        return this.isLoggedInUser;
    }

    public final boolean isPinAvailable() {
        return this.isPinAvailable;
    }

    public final boolean isPinMatch() {
        return this.isPinMatch;
    }

    @NotNull
    public String toString() {
        return "PinCardState(guestId=" + this.guestId + ", guestName=" + this.guestName + ", guestAvatarUrl=" + this.guestAvatarUrl + ", guestPin=" + this.guestPin + ", guestPinConfirmation=" + this.guestPinConfirmation + ", isLoggedInUser=" + this.isLoggedInUser + ", isPinMatch=" + this.isPinMatch + ", pinInputEnabled=" + this.pinInputEnabled + ", isPinAvailable=" + this.isPinAvailable + ", pinsErrorLabel=" + this.pinsErrorLabel + ")";
    }

    public PinCardState(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z, boolean z2, boolean z3, boolean z4, @NotNull PinsValidationInput pinsValidationInput) {
        Intrinsics.checkNotNullParameter(str, c.GUEST_ID);
        Intrinsics.checkNotNullParameter(str2, "guestName");
        Intrinsics.checkNotNullParameter(str3, "guestAvatarUrl");
        Intrinsics.checkNotNullParameter(str4, "guestPin");
        Intrinsics.checkNotNullParameter(str5, "guestPinConfirmation");
        Intrinsics.checkNotNullParameter(pinsValidationInput, "pinsErrorLabel");
        this.guestId = str;
        this.guestName = str2;
        this.guestAvatarUrl = str3;
        this.guestPin = str4;
        this.guestPinConfirmation = str5;
        this.isLoggedInUser = z;
        this.isPinMatch = z2;
        this.pinInputEnabled = z3;
        this.isPinAvailable = z4;
        this.pinsErrorLabel = pinsValidationInput;
    }

    public /* synthetic */ PinCardState(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, boolean z4, PinsValidationInput pinsValidationInput, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? true : z, (i & 64) != 0 ? true : z2, (i & Gestures.TYPE_LONG_PRESS) != 0 ? true : z3, (i & 256) != 0 ? true : z4, (i & 512) != 0 ? PinsValidationInput.Default.INSTANCE : pinsValidationInput);
    }
}
