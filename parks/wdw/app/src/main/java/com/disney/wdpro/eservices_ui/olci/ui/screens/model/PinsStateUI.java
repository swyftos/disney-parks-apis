package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PinsContent;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003Ja\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0010¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinsStateUI;", "", "isLoading", "", "guestPinCard", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PinCardState;", "data", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PinsContent;", "isOnePinForAll", "isIncompleteDataError", "screenError", "showConfirmDialog", "isClickEnabled", "<init>", "(ZLjava/util/List;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PinsContent;ZZZZZ)V", "()Z", "getGuestPinCard", "()Ljava/util/List;", "getData", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PinsContent;", "getScreenError", "getShowConfirmDialog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinsStateUI {
    public static final int $stable = 8;

    @Nullable
    private final PinsContent data;

    @NotNull
    private final List<PinCardState> guestPinCard;
    private final boolean isClickEnabled;
    private final boolean isIncompleteDataError;
    private final boolean isLoading;
    private final boolean isOnePinForAll;
    private final boolean screenError;
    private final boolean showConfirmDialog;

    public PinsStateUI() {
        this(false, null, null, false, false, false, false, false, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PinsStateUI copy$default(PinsStateUI pinsStateUI, boolean z, List list, PinsContent pinsContent, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pinsStateUI.isLoading;
        }
        if ((i & 2) != 0) {
            list = pinsStateUI.guestPinCard;
        }
        if ((i & 4) != 0) {
            pinsContent = pinsStateUI.data;
        }
        if ((i & 8) != 0) {
            z2 = pinsStateUI.isOnePinForAll;
        }
        if ((i & 16) != 0) {
            z3 = pinsStateUI.isIncompleteDataError;
        }
        if ((i & 32) != 0) {
            z4 = pinsStateUI.screenError;
        }
        if ((i & 64) != 0) {
            z5 = pinsStateUI.showConfirmDialog;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            z6 = pinsStateUI.isClickEnabled;
        }
        boolean z7 = z5;
        boolean z8 = z6;
        boolean z9 = z3;
        boolean z10 = z4;
        return pinsStateUI.copy(z, list, pinsContent, z2, z9, z10, z7, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public final List<PinCardState> component2() {
        return this.guestPinCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PinsContent getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsOnePinForAll() {
        return this.isOnePinForAll;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsIncompleteDataError() {
        return this.isIncompleteDataError;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getScreenError() {
        return this.screenError;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowConfirmDialog() {
        return this.showConfirmDialog;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsClickEnabled() {
        return this.isClickEnabled;
    }

    @NotNull
    public final PinsStateUI copy(boolean isLoading, @NotNull List<PinCardState> guestPinCard, @Nullable PinsContent data, boolean isOnePinForAll, boolean isIncompleteDataError, boolean screenError, boolean showConfirmDialog, boolean isClickEnabled) {
        Intrinsics.checkNotNullParameter(guestPinCard, "guestPinCard");
        return new PinsStateUI(isLoading, guestPinCard, data, isOnePinForAll, isIncompleteDataError, screenError, showConfirmDialog, isClickEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinsStateUI)) {
            return false;
        }
        PinsStateUI pinsStateUI = (PinsStateUI) other;
        return this.isLoading == pinsStateUI.isLoading && Intrinsics.areEqual(this.guestPinCard, pinsStateUI.guestPinCard) && Intrinsics.areEqual(this.data, pinsStateUI.data) && this.isOnePinForAll == pinsStateUI.isOnePinForAll && this.isIncompleteDataError == pinsStateUI.isIncompleteDataError && this.screenError == pinsStateUI.screenError && this.showConfirmDialog == pinsStateUI.showConfirmDialog && this.isClickEnabled == pinsStateUI.isClickEnabled;
    }

    @Nullable
    public final PinsContent getData() {
        return this.data;
    }

    @NotNull
    public final List<PinCardState> getGuestPinCard() {
        return this.guestPinCard;
    }

    public final boolean getScreenError() {
        return this.screenError;
    }

    public final boolean getShowConfirmDialog() {
        return this.showConfirmDialog;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isLoading) * 31) + this.guestPinCard.hashCode()) * 31;
        PinsContent pinsContent = this.data;
        return ((((((((((iHashCode + (pinsContent == null ? 0 : pinsContent.hashCode())) * 31) + Boolean.hashCode(this.isOnePinForAll)) * 31) + Boolean.hashCode(this.isIncompleteDataError)) * 31) + Boolean.hashCode(this.screenError)) * 31) + Boolean.hashCode(this.showConfirmDialog)) * 31) + Boolean.hashCode(this.isClickEnabled);
    }

    public final boolean isClickEnabled() {
        return this.isClickEnabled;
    }

    public final boolean isIncompleteDataError() {
        return this.isIncompleteDataError;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isOnePinForAll() {
        return this.isOnePinForAll;
    }

    @NotNull
    public String toString() {
        return "PinsStateUI(isLoading=" + this.isLoading + ", guestPinCard=" + this.guestPinCard + ", data=" + this.data + ", isOnePinForAll=" + this.isOnePinForAll + ", isIncompleteDataError=" + this.isIncompleteDataError + ", screenError=" + this.screenError + ", showConfirmDialog=" + this.showConfirmDialog + ", isClickEnabled=" + this.isClickEnabled + ")";
    }

    public PinsStateUI(boolean z, @NotNull List<PinCardState> list, @Nullable PinsContent pinsContent, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(list, "guestPinCard");
        this.isLoading = z;
        this.guestPinCard = list;
        this.data = pinsContent;
        this.isOnePinForAll = z2;
        this.isIncompleteDataError = z3;
        this.screenError = z4;
        this.showConfirmDialog = z5;
        this.isClickEnabled = z6;
    }

    public /* synthetic */ PinsStateUI(boolean z, List list, PinsContent pinsContent, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : pinsContent, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? false : z5, (i & Gestures.TYPE_LONG_PRESS) != 0 ? true : z6);
    }
}
