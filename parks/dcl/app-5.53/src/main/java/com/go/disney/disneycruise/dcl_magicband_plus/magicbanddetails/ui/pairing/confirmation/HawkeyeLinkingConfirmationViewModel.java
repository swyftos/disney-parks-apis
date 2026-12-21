package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateScreenParams;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeLinkingConfirmationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "_viewStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState;", "viewStateLiveData", "Landroidx/lifecycle/LiveData;", "getViewStateLiveData", "()Landroidx/lifecycle/LiveData;", "checkUpdate", "", "getUpdateScreenParams", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "linkData", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "HawkeyeLinkingConfirmationState", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeLinkingConfirmationViewModel extends ViewModel {
    private final MutableLiveData<HawkeyeLinkingConfirmationState> _viewStateLiveData;
    private HawkeyeUpdateType updateType;
    private final LiveData<HawkeyeLinkingConfirmationState> viewStateLiveData;

    public HawkeyeLinkingConfirmationViewModel() {
        MutableLiveData<HawkeyeLinkingConfirmationState> mutableLiveData = new MutableLiveData<>();
        this._viewStateLiveData = mutableLiveData;
        this.viewStateLiveData = mutableLiveData;
    }

    /* JADX INFO: compiled from: HawkeyeLinkingConfirmationViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState;", "", "<init>", "()V", "UpdateAvailable", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState$UpdateAvailable;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static abstract class HawkeyeLinkingConfirmationState {
        public /* synthetic */ HawkeyeLinkingConfirmationState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: HawkeyeLinkingConfirmationViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState$UpdateAvailable;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class UpdateAvailable extends HawkeyeLinkingConfirmationState {
            public static final UpdateAvailable INSTANCE = new UpdateAvailable();

            private UpdateAvailable() {
                super(null);
            }
        }

        private HawkeyeLinkingConfirmationState() {
        }
    }

    public final LiveData<HawkeyeLinkingConfirmationState> getViewStateLiveData() {
        return this.viewStateLiveData;
    }

    public final void checkUpdate(HawkeyeUpdateType updateType) {
        if (updateType != null) {
            this.updateType = updateType;
            this._viewStateLiveData.setValue(Intrinsics.areEqual(updateType, HawkeyeUpdateType.NoUpdate.INSTANCE) ? null : HawkeyeLinkingConfirmationState.UpdateAvailable.INSTANCE);
        }
    }

    public final HawkeyeUpdateScreenParams getUpdateScreenParams(HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams linkData) {
        String deviceVid;
        String deviceVid2;
        String str = "";
        if (linkData == null || (deviceVid = linkData.getDeviceVid()) == null) {
            deviceVid = "";
        }
        if (linkData != null && (deviceVid2 = linkData.getDeviceVid()) != null) {
            str = deviceVid2;
        }
        HawkeyeUpdateType hawkeyeUpdateType = this.updateType;
        if (hawkeyeUpdateType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            hawkeyeUpdateType = null;
        }
        return new HawkeyeUpdateScreenParams(deviceVid, str, hawkeyeUpdateType, null, null);
    }
}
