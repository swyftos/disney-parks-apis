package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeScreenState;", "", "isLoading", "", "staticData", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeData;", "selectedTimeSlot", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "showError", "errorMessage", "", "<init>", "(ZLcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeData;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;ZLjava/lang/String;)V", "()Z", "getStaticData", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeData;", "getSelectedTimeSlot", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "getShowError", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalTimeScreenState {
    public static final int $stable = 8;

    @NotNull
    private final String errorMessage;
    private final boolean isLoading;

    @Nullable
    private final ArrivalTimeRange selectedTimeSlot;
    private final boolean showError;

    @Nullable
    private final ArrivalTimeData staticData;

    public ArrivalTimeScreenState() {
        this(false, null, null, false, null, 31, null);
    }

    public static /* synthetic */ ArrivalTimeScreenState copy$default(ArrivalTimeScreenState arrivalTimeScreenState, boolean z, ArrivalTimeData arrivalTimeData, ArrivalTimeRange arrivalTimeRange, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = arrivalTimeScreenState.isLoading;
        }
        if ((i & 2) != 0) {
            arrivalTimeData = arrivalTimeScreenState.staticData;
        }
        if ((i & 4) != 0) {
            arrivalTimeRange = arrivalTimeScreenState.selectedTimeSlot;
        }
        if ((i & 8) != 0) {
            z2 = arrivalTimeScreenState.showError;
        }
        if ((i & 16) != 0) {
            str = arrivalTimeScreenState.errorMessage;
        }
        String str2 = str;
        ArrivalTimeRange arrivalTimeRange2 = arrivalTimeRange;
        return arrivalTimeScreenState.copy(z, arrivalTimeData, arrivalTimeRange2, z2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArrivalTimeData getStaticData() {
        return this.staticData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ArrivalTimeRange getSelectedTimeSlot() {
        return this.selectedTimeSlot;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowError() {
        return this.showError;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final ArrivalTimeScreenState copy(boolean isLoading, @Nullable ArrivalTimeData staticData, @Nullable ArrivalTimeRange selectedTimeSlot, boolean showError, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new ArrivalTimeScreenState(isLoading, staticData, selectedTimeSlot, showError, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalTimeScreenState)) {
            return false;
        }
        ArrivalTimeScreenState arrivalTimeScreenState = (ArrivalTimeScreenState) other;
        return this.isLoading == arrivalTimeScreenState.isLoading && Intrinsics.areEqual(this.staticData, arrivalTimeScreenState.staticData) && Intrinsics.areEqual(this.selectedTimeSlot, arrivalTimeScreenState.selectedTimeSlot) && this.showError == arrivalTimeScreenState.showError && Intrinsics.areEqual(this.errorMessage, arrivalTimeScreenState.errorMessage);
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final ArrivalTimeRange getSelectedTimeSlot() {
        return this.selectedTimeSlot;
    }

    public final boolean getShowError() {
        return this.showError;
    }

    @Nullable
    public final ArrivalTimeData getStaticData() {
        return this.staticData;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        ArrivalTimeData arrivalTimeData = this.staticData;
        int iHashCode2 = (iHashCode + (arrivalTimeData == null ? 0 : arrivalTimeData.hashCode())) * 31;
        ArrivalTimeRange arrivalTimeRange = this.selectedTimeSlot;
        return ((((iHashCode2 + (arrivalTimeRange != null ? arrivalTimeRange.hashCode() : 0)) * 31) + Boolean.hashCode(this.showError)) * 31) + this.errorMessage.hashCode();
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "ArrivalTimeScreenState(isLoading=" + this.isLoading + ", staticData=" + this.staticData + ", selectedTimeSlot=" + this.selectedTimeSlot + ", showError=" + this.showError + ", errorMessage=" + this.errorMessage + ")";
    }

    public ArrivalTimeScreenState(boolean z, @Nullable ArrivalTimeData arrivalTimeData, @Nullable ArrivalTimeRange arrivalTimeRange, boolean z2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        this.isLoading = z;
        this.staticData = arrivalTimeData;
        this.selectedTimeSlot = arrivalTimeRange;
        this.showError = z2;
        this.errorMessage = str;
    }

    public /* synthetic */ ArrivalTimeScreenState(boolean z, ArrivalTimeData arrivalTimeData, ArrivalTimeRange arrivalTimeRange, boolean z2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : arrivalTimeData, (i & 4) != 0 ? null : arrivalTimeRange, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? "" : str);
    }
}
