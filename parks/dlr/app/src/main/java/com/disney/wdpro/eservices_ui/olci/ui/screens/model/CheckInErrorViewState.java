package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AlreadyCheckedInScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ConfirmationScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInErrorViewState;", "", "errorsScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "alreadyCheckedInScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;", "confirmationScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;)V", "getErrorsScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "getAlreadyCheckedInScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;", "getConfirmationScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInErrorViewState {
    public static final int $stable = 0;

    @Nullable
    private final AlreadyCheckedInScreen alreadyCheckedInScreen;

    @Nullable
    private final ConfirmationScreen confirmationScreen;

    @Nullable
    private final ErrorScreen errorsScreen;

    public CheckInErrorViewState() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CheckInErrorViewState copy$default(CheckInErrorViewState checkInErrorViewState, ErrorScreen errorScreen, AlreadyCheckedInScreen alreadyCheckedInScreen, ConfirmationScreen confirmationScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            errorScreen = checkInErrorViewState.errorsScreen;
        }
        if ((i & 2) != 0) {
            alreadyCheckedInScreen = checkInErrorViewState.alreadyCheckedInScreen;
        }
        if ((i & 4) != 0) {
            confirmationScreen = checkInErrorViewState.confirmationScreen;
        }
        return checkInErrorViewState.copy(errorScreen, alreadyCheckedInScreen, confirmationScreen);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorScreen getErrorsScreen() {
        return this.errorsScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AlreadyCheckedInScreen getAlreadyCheckedInScreen() {
        return this.alreadyCheckedInScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConfirmationScreen getConfirmationScreen() {
        return this.confirmationScreen;
    }

    @NotNull
    public final CheckInErrorViewState copy(@Nullable ErrorScreen errorsScreen, @Nullable AlreadyCheckedInScreen alreadyCheckedInScreen, @Nullable ConfirmationScreen confirmationScreen) {
        return new CheckInErrorViewState(errorsScreen, alreadyCheckedInScreen, confirmationScreen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInErrorViewState)) {
            return false;
        }
        CheckInErrorViewState checkInErrorViewState = (CheckInErrorViewState) other;
        return Intrinsics.areEqual(this.errorsScreen, checkInErrorViewState.errorsScreen) && Intrinsics.areEqual(this.alreadyCheckedInScreen, checkInErrorViewState.alreadyCheckedInScreen) && Intrinsics.areEqual(this.confirmationScreen, checkInErrorViewState.confirmationScreen);
    }

    @Nullable
    public final AlreadyCheckedInScreen getAlreadyCheckedInScreen() {
        return this.alreadyCheckedInScreen;
    }

    @Nullable
    public final ConfirmationScreen getConfirmationScreen() {
        return this.confirmationScreen;
    }

    @Nullable
    public final ErrorScreen getErrorsScreen() {
        return this.errorsScreen;
    }

    public int hashCode() {
        ErrorScreen errorScreen = this.errorsScreen;
        int iHashCode = (errorScreen == null ? 0 : errorScreen.hashCode()) * 31;
        AlreadyCheckedInScreen alreadyCheckedInScreen = this.alreadyCheckedInScreen;
        int iHashCode2 = (iHashCode + (alreadyCheckedInScreen == null ? 0 : alreadyCheckedInScreen.hashCode())) * 31;
        ConfirmationScreen confirmationScreen = this.confirmationScreen;
        return iHashCode2 + (confirmationScreen != null ? confirmationScreen.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInErrorViewState(errorsScreen=" + this.errorsScreen + ", alreadyCheckedInScreen=" + this.alreadyCheckedInScreen + ", confirmationScreen=" + this.confirmationScreen + ")";
    }

    public CheckInErrorViewState(@Nullable ErrorScreen errorScreen, @Nullable AlreadyCheckedInScreen alreadyCheckedInScreen, @Nullable ConfirmationScreen confirmationScreen) {
        this.errorsScreen = errorScreen;
        this.alreadyCheckedInScreen = alreadyCheckedInScreen;
        this.confirmationScreen = confirmationScreen;
    }

    public /* synthetic */ CheckInErrorViewState(ErrorScreen errorScreen, AlreadyCheckedInScreen alreadyCheckedInScreen, ConfirmationScreen confirmationScreen, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : errorScreen, (i & 2) != 0 ? null : alreadyCheckedInScreen, (i & 4) != 0 ? null : confirmationScreen);
    }
}
