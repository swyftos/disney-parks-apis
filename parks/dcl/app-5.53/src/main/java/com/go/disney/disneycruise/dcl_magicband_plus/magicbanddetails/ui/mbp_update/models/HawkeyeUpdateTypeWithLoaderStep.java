package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "", "<init>", "()V", AnalyticsConstants.ASSET_UPDATE, AnalyticsConstants.FIRMWARE_UPDATE, "AssetAndFirmwareUpdate", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep$AssetAndFirmwareUpdate;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep$AssetUpdate;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep$FirmwareUpdate;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class HawkeyeUpdateTypeWithLoaderStep {
    public /* synthetic */ HawkeyeUpdateTypeWithLoaderStep(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep$AssetUpdate;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeThreeStepLoaderStep;", "loaderStep", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeThreeStepLoaderStep;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeThreeStepLoaderStep;", "getLoaderStep", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeThreeStepLoaderStep;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class AssetUpdate extends HawkeyeUpdateTypeWithLoaderStep {
        private final HawkeyeThreeStepLoaderStep loaderStep;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetUpdate) && this.loaderStep == ((AssetUpdate) other).loaderStep;
        }

        public int hashCode() {
            return this.loaderStep.hashCode();
        }

        public String toString() {
            return "AssetUpdate(loaderStep=" + this.loaderStep + ")";
        }

        public final HawkeyeThreeStepLoaderStep getLoaderStep() {
            return this.loaderStep;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetUpdate(HawkeyeThreeStepLoaderStep hawkeyeThreeStepLoaderStep) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeThreeStepLoaderStep, "loaderStep");
            this.loaderStep = hawkeyeThreeStepLoaderStep;
        }
    }

    private HawkeyeUpdateTypeWithLoaderStep() {
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep$FirmwareUpdate;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "loaderStep", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "getLoaderStep", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class FirmwareUpdate extends HawkeyeUpdateTypeWithLoaderStep {
        private final HawkeyeFourStepLoaderStep loaderStep;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirmwareUpdate) && this.loaderStep == ((FirmwareUpdate) other).loaderStep;
        }

        public int hashCode() {
            return this.loaderStep.hashCode();
        }

        public String toString() {
            return "FirmwareUpdate(loaderStep=" + this.loaderStep + ")";
        }

        public final HawkeyeFourStepLoaderStep getLoaderStep() {
            return this.loaderStep;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirmwareUpdate(HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeFourStepLoaderStep, "loaderStep");
            this.loaderStep = hawkeyeFourStepLoaderStep;
        }
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep$AssetAndFirmwareUpdate;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "loaderStep", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "getLoaderStep", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeFourStepLoaderStep;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class AssetAndFirmwareUpdate extends HawkeyeUpdateTypeWithLoaderStep {
        private final HawkeyeFourStepLoaderStep loaderStep;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetAndFirmwareUpdate) && this.loaderStep == ((AssetAndFirmwareUpdate) other).loaderStep;
        }

        public int hashCode() {
            return this.loaderStep.hashCode();
        }

        public String toString() {
            return "AssetAndFirmwareUpdate(loaderStep=" + this.loaderStep + ")";
        }

        public final HawkeyeFourStepLoaderStep getLoaderStep() {
            return this.loaderStep;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetAndFirmwareUpdate(HawkeyeFourStepLoaderStep hawkeyeFourStepLoaderStep) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeFourStepLoaderStep, "loaderStep");
            this.loaderStep = hawkeyeFourStepLoaderStep;
        }
    }
}
