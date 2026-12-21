package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusBatteryInformation;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusUiModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateScreenParams;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "", "<init>", "()V", "LoadingReconnectingDetails", "NoMagicBands", "HasMagicBandsState", "SelectedMagicBandChanged", "UpdateBatteryStatus", "GeneralError", "ShowBandDetails", "ViewContentError", "LoadingBandDetails", "InitialNetworkLoadingCall", "FirmwareUpdateReady", "FirmwareUpdateSucceeded", "FirmwareUpdateFailed", "NotConnected", "Connecting", "PairingFailed", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$Connecting;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$FirmwareUpdateFailed;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$FirmwareUpdateReady;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$FirmwareUpdateSucceeded;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$GeneralError;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$HasMagicBandsState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$InitialNetworkLoadingCall;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$LoadingBandDetails;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$LoadingReconnectingDetails;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$NoMagicBands;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$NotConnected;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$PairingFailed;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$SelectedMagicBandChanged;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$ShowBandDetails;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$UpdateBatteryStatus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$ViewContentError;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class MagicBandsPlusViewState {

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$LoadingReconnectingDetails;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class LoadingReconnectingDetails extends MagicBandsPlusViewState {
        private final TextWithAccessibility loaderText;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadingReconnectingDetails) && Intrinsics.areEqual(this.loaderText, ((LoadingReconnectingDetails) other).loaderText);
        }

        public int hashCode() {
            return this.loaderText.hashCode();
        }

        public String toString() {
            return "LoadingReconnectingDetails(loaderText=" + this.loaderText + ")";
        }
    }

    public /* synthetic */ MagicBandsPlusViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MagicBandsPlusViewState() {
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$NoMagicBands;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "emptyMessage", "", "emptyImage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEmptyMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/lang/String;", "getEmptyImage", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class NoMagicBands extends MagicBandsPlusViewState {
        private final String emptyImage;
        private final TextWithAccessibility emptyMessage;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoMagicBands)) {
                return false;
            }
            NoMagicBands noMagicBands = (NoMagicBands) other;
            return Intrinsics.areEqual(this.emptyMessage, noMagicBands.emptyMessage) && Intrinsics.areEqual(this.emptyImage, noMagicBands.emptyImage);
        }

        public int hashCode() {
            return (this.emptyMessage.hashCode() * 31) + this.emptyImage.hashCode();
        }

        public String toString() {
            return "NoMagicBands(emptyMessage=" + this.emptyMessage + ", emptyImage=" + this.emptyImage + ")";
        }

        public final TextWithAccessibility getEmptyMessage() {
            return this.emptyMessage;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoMagicBands(TextWithAccessibility textWithAccessibility, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "emptyMessage");
            Intrinsics.checkNotNullParameter(str, "emptyImage");
            this.emptyMessage = textWithAccessibility;
            this.emptyImage = str;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B@\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R2\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$HasMagicBandsState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "currentPosition", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "bandCount", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "magicBands", "selectedMagicBand", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function1;", "getBandCount", "()Lkotlin/jvm/functions/Function1;", "Ljava/util/List;", "getMagicBands", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "getSelectedMagicBand", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HasMagicBandsState extends MagicBandsPlusViewState {
        private final Function1<Integer, TextWithAccessibility> bandCount;
        private final List<HawkeyeMagicBandPlusUiModel> magicBands;
        private final HawkeyeMagicBandPlusUiModel selectedMagicBand;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HasMagicBandsState)) {
                return false;
            }
            HasMagicBandsState hasMagicBandsState = (HasMagicBandsState) other;
            return Intrinsics.areEqual(this.bandCount, hasMagicBandsState.bandCount) && Intrinsics.areEqual(this.magicBands, hasMagicBandsState.magicBands) && Intrinsics.areEqual(this.selectedMagicBand, hasMagicBandsState.selectedMagicBand);
        }

        public int hashCode() {
            return (((this.bandCount.hashCode() * 31) + this.magicBands.hashCode()) * 31) + this.selectedMagicBand.hashCode();
        }

        public String toString() {
            return "HasMagicBandsState(bandCount=" + this.bandCount + ", magicBands=" + this.magicBands + ", selectedMagicBand=" + this.selectedMagicBand + ")";
        }

        public final Function1<Integer, TextWithAccessibility> getBandCount() {
            return this.bandCount;
        }

        public final List<HawkeyeMagicBandPlusUiModel> getMagicBands() {
            return this.magicBands;
        }

        public final HawkeyeMagicBandPlusUiModel getSelectedMagicBand() {
            return this.selectedMagicBand;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HasMagicBandsState(Function1<? super Integer, TextWithAccessibility> function1, List<HawkeyeMagicBandPlusUiModel> list, HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(function1, "bandCount");
            Intrinsics.checkNotNullParameter(list, "magicBands");
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUiModel, "selectedMagicBand");
            this.bandCount = function1;
            this.magicBands = list;
            this.selectedMagicBand = hawkeyeMagicBandPlusUiModel;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$SelectedMagicBandChanged;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "magicBand", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "getMagicBand", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class SelectedMagicBandChanged extends MagicBandsPlusViewState {
        private final HawkeyeMagicBandPlusUiModel magicBand;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedMagicBandChanged) && Intrinsics.areEqual(this.magicBand, ((SelectedMagicBandChanged) other).magicBand);
        }

        public int hashCode() {
            return this.magicBand.hashCode();
        }

        public String toString() {
            return "SelectedMagicBandChanged(magicBand=" + this.magicBand + ")";
        }

        public final HawkeyeMagicBandPlusUiModel getMagicBand() {
            return this.magicBand;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedMagicBandChanged(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUiModel, "magicBand");
            this.magicBand = hawkeyeMagicBandPlusUiModel;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$UpdateBatteryStatus;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;", "batteryInformation", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;", "getBatteryInformation", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class UpdateBatteryStatus extends MagicBandsPlusViewState {
        private final HawkeyeMagicBandPlusBatteryInformation batteryInformation;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateBatteryStatus) && Intrinsics.areEqual(this.batteryInformation, ((UpdateBatteryStatus) other).batteryInformation);
        }

        public int hashCode() {
            return this.batteryInformation.hashCode();
        }

        public String toString() {
            return "UpdateBatteryStatus(batteryInformation=" + this.batteryInformation + ")";
        }

        public final HawkeyeMagicBandPlusBatteryInformation getBatteryInformation() {
            return this.batteryInformation;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateBatteryStatus(HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusBatteryInformation, "batteryInformation");
            this.batteryInformation = hawkeyeMagicBandPlusBatteryInformation;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$GeneralError;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GeneralError extends MagicBandsPlusViewState {
        public static final GeneralError INSTANCE = new GeneralError();

        private GeneralError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$ShowBandDetails;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "magicBand", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "getMagicBand", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class ShowBandDetails extends MagicBandsPlusViewState {
        private final HawkeyeMagicBandPlusUiModel magicBand;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowBandDetails) && Intrinsics.areEqual(this.magicBand, ((ShowBandDetails) other).magicBand);
        }

        public int hashCode() {
            return this.magicBand.hashCode();
        }

        public String toString() {
            return "ShowBandDetails(magicBand=" + this.magicBand + ")";
        }

        public final HawkeyeMagicBandPlusUiModel getMagicBand() {
            return this.magicBand;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowBandDetails(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUiModel, "magicBand");
            this.magicBand = hawkeyeMagicBandPlusUiModel;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$ViewContentError;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class ViewContentError extends MagicBandsPlusViewState {
        public static final ViewContentError INSTANCE = new ViewContentError();

        private ViewContentError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$LoadingBandDetails;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class LoadingBandDetails extends MagicBandsPlusViewState {
        public static final LoadingBandDetails INSTANCE = new LoadingBandDetails();

        private LoadingBandDetails() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$InitialNetworkLoadingCall;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class InitialNetworkLoadingCall extends MagicBandsPlusViewState {
        public static final InitialNetworkLoadingCall INSTANCE = new InitialNetworkLoadingCall();

        private InitialNetworkLoadingCall() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$FirmwareUpdateReady;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "updateScreenParams", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "getUpdateScreenParams", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class FirmwareUpdateReady extends MagicBandsPlusViewState {
        private final HawkeyeUpdateScreenParams updateScreenParams;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirmwareUpdateReady) && Intrinsics.areEqual(this.updateScreenParams, ((FirmwareUpdateReady) other).updateScreenParams);
        }

        public int hashCode() {
            return this.updateScreenParams.hashCode();
        }

        public String toString() {
            return "FirmwareUpdateReady(updateScreenParams=" + this.updateScreenParams + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirmwareUpdateReady(HawkeyeUpdateScreenParams hawkeyeUpdateScreenParams) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeUpdateScreenParams, "updateScreenParams");
            this.updateScreenParams = hawkeyeUpdateScreenParams;
        }

        public final HawkeyeUpdateScreenParams getUpdateScreenParams() {
            return this.updateScreenParams;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$FirmwareUpdateSucceeded;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "magicBand", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "getMagicBand", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class FirmwareUpdateSucceeded extends MagicBandsPlusViewState {
        private final HawkeyeMagicBandPlusUiModel magicBand;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirmwareUpdateSucceeded) && Intrinsics.areEqual(this.magicBand, ((FirmwareUpdateSucceeded) other).magicBand);
        }

        public int hashCode() {
            return this.magicBand.hashCode();
        }

        public String toString() {
            return "FirmwareUpdateSucceeded(magicBand=" + this.magicBand + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirmwareUpdateSucceeded(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUiModel, "magicBand");
            this.magicBand = hawkeyeMagicBandPlusUiModel;
        }

        public final HawkeyeMagicBandPlusUiModel getMagicBand() {
            return this.magicBand;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$FirmwareUpdateFailed;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "magicBand", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "getMagicBand", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class FirmwareUpdateFailed extends MagicBandsPlusViewState {
        private final HawkeyeMagicBandPlusUiModel magicBand;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirmwareUpdateFailed) && Intrinsics.areEqual(this.magicBand, ((FirmwareUpdateFailed) other).magicBand);
        }

        public int hashCode() {
            return this.magicBand.hashCode();
        }

        public String toString() {
            return "FirmwareUpdateFailed(magicBand=" + this.magicBand + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirmwareUpdateFailed(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUiModel, "magicBand");
            this.magicBand = hawkeyeMagicBandPlusUiModel;
        }

        public final HawkeyeMagicBandPlusUiModel getMagicBand() {
            return this.magicBand;
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$NotConnected;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class NotConnected extends MagicBandsPlusViewState {
        public static final NotConnected INSTANCE = new NotConnected();

        private NotConnected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$Connecting;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Connecting extends MagicBandsPlusViewState {
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MagicBandsPlusViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState$PairingFailed;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class PairingFailed extends MagicBandsPlusViewState {
        public static final PairingFailed INSTANCE = new PairingFailed();

        private PairingFailed() {
            super(null);
        }
    }
}
