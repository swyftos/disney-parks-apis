package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.PaymentManagerImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.DpayScreenData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardState;", "", "isLoading", "", "isClickEnabled", "dPayScreenData", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;", "dPayErrors", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "readyToProcess", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnReadyToProcess;", "<init>", "(ZZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnReadyToProcess;)V", "()Z", "getDPayScreenData", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/DpayScreenData;", "getDPayErrors", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardError;", "getReadyToProcess", "()Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnReadyToProcess;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OlciAddCreditCardState {
    public static final int $stable = 8;

    @NotNull
    private final OlciAddCreditCardError dPayErrors;

    @Nullable
    private final DpayScreenData dPayScreenData;
    private final boolean isClickEnabled;
    private final boolean isLoading;

    @Nullable
    private final PaymentManagerImpl.PaymentEvent.OnReadyToProcess readyToProcess;

    public OlciAddCreditCardState() {
        this(false, false, null, null, null, 31, null);
    }

    public static /* synthetic */ OlciAddCreditCardState copy$default(OlciAddCreditCardState olciAddCreditCardState, boolean z, boolean z2, DpayScreenData dpayScreenData, OlciAddCreditCardError olciAddCreditCardError, PaymentManagerImpl.PaymentEvent.OnReadyToProcess onReadyToProcess, int i, Object obj) {
        if ((i & 1) != 0) {
            z = olciAddCreditCardState.isLoading;
        }
        if ((i & 2) != 0) {
            z2 = olciAddCreditCardState.isClickEnabled;
        }
        if ((i & 4) != 0) {
            dpayScreenData = olciAddCreditCardState.dPayScreenData;
        }
        if ((i & 8) != 0) {
            olciAddCreditCardError = olciAddCreditCardState.dPayErrors;
        }
        if ((i & 16) != 0) {
            onReadyToProcess = olciAddCreditCardState.readyToProcess;
        }
        PaymentManagerImpl.PaymentEvent.OnReadyToProcess onReadyToProcess2 = onReadyToProcess;
        DpayScreenData dpayScreenData2 = dpayScreenData;
        return olciAddCreditCardState.copy(z, z2, dpayScreenData2, olciAddCreditCardError, onReadyToProcess2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsClickEnabled() {
        return this.isClickEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DpayScreenData getDPayScreenData() {
        return this.dPayScreenData;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OlciAddCreditCardError getDPayErrors() {
        return this.dPayErrors;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaymentManagerImpl.PaymentEvent.OnReadyToProcess getReadyToProcess() {
        return this.readyToProcess;
    }

    @NotNull
    public final OlciAddCreditCardState copy(boolean isLoading, boolean isClickEnabled, @Nullable DpayScreenData dPayScreenData, @NotNull OlciAddCreditCardError dPayErrors, @Nullable PaymentManagerImpl.PaymentEvent.OnReadyToProcess readyToProcess) {
        Intrinsics.checkNotNullParameter(dPayErrors, "dPayErrors");
        return new OlciAddCreditCardState(isLoading, isClickEnabled, dPayScreenData, dPayErrors, readyToProcess);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OlciAddCreditCardState)) {
            return false;
        }
        OlciAddCreditCardState olciAddCreditCardState = (OlciAddCreditCardState) other;
        return this.isLoading == olciAddCreditCardState.isLoading && this.isClickEnabled == olciAddCreditCardState.isClickEnabled && Intrinsics.areEqual(this.dPayScreenData, olciAddCreditCardState.dPayScreenData) && Intrinsics.areEqual(this.dPayErrors, olciAddCreditCardState.dPayErrors) && Intrinsics.areEqual(this.readyToProcess, olciAddCreditCardState.readyToProcess);
    }

    @NotNull
    public final OlciAddCreditCardError getDPayErrors() {
        return this.dPayErrors;
    }

    @Nullable
    public final DpayScreenData getDPayScreenData() {
        return this.dPayScreenData;
    }

    @Nullable
    public final PaymentManagerImpl.PaymentEvent.OnReadyToProcess getReadyToProcess() {
        return this.readyToProcess;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.isClickEnabled)) * 31;
        DpayScreenData dpayScreenData = this.dPayScreenData;
        int iHashCode2 = (((iHashCode + (dpayScreenData == null ? 0 : dpayScreenData.hashCode())) * 31) + this.dPayErrors.hashCode()) * 31;
        PaymentManagerImpl.PaymentEvent.OnReadyToProcess onReadyToProcess = this.readyToProcess;
        return iHashCode2 + (onReadyToProcess != null ? onReadyToProcess.hashCode() : 0);
    }

    public final boolean isClickEnabled() {
        return this.isClickEnabled;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "OlciAddCreditCardState(isLoading=" + this.isLoading + ", isClickEnabled=" + this.isClickEnabled + ", dPayScreenData=" + this.dPayScreenData + ", dPayErrors=" + this.dPayErrors + ", readyToProcess=" + this.readyToProcess + ")";
    }

    public OlciAddCreditCardState(boolean z, boolean z2, @Nullable DpayScreenData dpayScreenData, @NotNull OlciAddCreditCardError olciAddCreditCardError, @Nullable PaymentManagerImpl.PaymentEvent.OnReadyToProcess onReadyToProcess) {
        Intrinsics.checkNotNullParameter(olciAddCreditCardError, "dPayErrors");
        this.isLoading = z;
        this.isClickEnabled = z2;
        this.dPayScreenData = dpayScreenData;
        this.dPayErrors = olciAddCreditCardError;
        this.readyToProcess = onReadyToProcess;
    }

    public /* synthetic */ OlciAddCreditCardState(boolean z, boolean z2, DpayScreenData dpayScreenData, OlciAddCreditCardError olciAddCreditCardError, PaymentManagerImpl.PaymentEvent.OnReadyToProcess onReadyToProcess, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? null : dpayScreenData, (i & 8) != 0 ? OlciAddCreditCardError.NoError.INSTANCE : olciAddCreditCardError, (i & 16) != 0 ? null : onReadyToProcess);
    }
}
