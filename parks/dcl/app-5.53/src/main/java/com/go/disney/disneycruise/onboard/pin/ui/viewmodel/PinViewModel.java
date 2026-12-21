package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager;
import com.go.disney.disneycruise.onboard.model.TransactionalPin;
import com.go.disney.disneycruise.onboard.pin.R;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.model.ErrorBody;
import com.go.disney.disneycruise.onboard.pin.data.model.PinUiModel;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: PinViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010+\u001a\u00020,2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020,J\u0006\u0010/\u001a\u00020,J\b\u00100\u001a\u00020,H\u0002J\u0006\u00101\u001a\u00020,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u001c\u0010&\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0015¨\u00063"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "Landroidx/lifecycle/ViewModel;", "pinRepository", "Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;", "refreshSchedulerLiveData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;)V", "getShipConnectivityLiveData", "()Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "pin", "", "confirmationPin", "_enableCreationLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "enableCreationLiveData", "Landroidx/lifecycle/LiveData;", "getEnableCreationLiveData", "()Landroidx/lifecycle/LiveData;", "_errorBannerLiveData", "", "errorBannerLiveData", "getErrorBannerLiveData", "_pinCreationResourceLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "", "pinCreationResourceLiveData", "getPinCreationResourceLiveData", "_pinCtaVisibilityLiveData", "pinCtaVisibilityLiveData", "getPinCtaVisibilityLiveData", "_launchPinScreenLiveData", "launchPinScreenLiveData", "getLaunchPinScreenLiveData", "pinRepositoryResultLiveData", "_actionsLiveData", "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinUiModel;", "actionsLiveData", "getActionsLiveData", "onPinsChanged", "", "createPin", "getGuestCapabilities", "onAuthenticationFinished", "checkPinStatusFromAuth", "checkPinStatusFromLanding", "Companion", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPinViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinViewModel.kt\ncom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n1#2:165\n*E\n"})
public final class PinViewModel extends ViewModel {
    public static final int PIN_NUMBER_MAX_LENGTH = 4;
    private final MutableLiveData<PinUiModel> _actionsLiveData;
    private final MutableLiveData<Boolean> _enableCreationLiveData;
    private final MutableLiveData<Integer> _errorBannerLiveData;
    private final MutableLiveData<Boolean> _launchPinScreenLiveData;
    private final MediatorLiveData<Resource<Object>> _pinCreationResourceLiveData;
    private final MediatorLiveData<Boolean> _pinCtaVisibilityLiveData;
    private final LiveData<PinUiModel> actionsLiveData;
    private String confirmationPin;
    private final LiveData<Boolean> enableCreationLiveData;
    private final LiveData<Integer> errorBannerLiveData;
    private final LiveData<Boolean> launchPinScreenLiveData;
    private String pin;
    private final LiveData<Resource<Object>> pinCreationResourceLiveData;
    private final LiveData<Boolean> pinCtaVisibilityLiveData;
    private final PinRepository pinRepository;
    private LiveData<Resource<Object>> pinRepositoryResultLiveData;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    public final ShipConnectivityLiveData getShipConnectivityLiveData() {
        return this.shipConnectivityLiveData;
    }

    public PinViewModel(PinRepository pinRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        Intrinsics.checkNotNullParameter(pinRepository, "pinRepository");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        this.pinRepository = pinRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._enableCreationLiveData = mutableLiveData;
        this.enableCreationLiveData = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this._errorBannerLiveData = mutableLiveData2;
        this.errorBannerLiveData = mutableLiveData2;
        MediatorLiveData<Resource<Object>> mediatorLiveData = new MediatorLiveData<>();
        this._pinCreationResourceLiveData = mediatorLiveData;
        this.pinCreationResourceLiveData = mediatorLiveData;
        MediatorLiveData<Boolean> mediatorLiveData2 = new MediatorLiveData<>();
        this._pinCtaVisibilityLiveData = mediatorLiveData2;
        this.pinCtaVisibilityLiveData = mediatorLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this._launchPinScreenLiveData = mutableLiveData3;
        this.launchPinScreenLiveData = mutableLiveData3;
        MutableLiveData<PinUiModel> mutableLiveData4 = new MutableLiveData<>();
        this._actionsLiveData = mutableLiveData4;
        this.actionsLiveData = mutableLiveData4;
        mediatorLiveData2.addSource(refreshSchedulerLiveData, new PinViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return PinViewModel._init_$lambda$0(this.f$0, (Boolean) obj);
            }
        }));
    }

    public final LiveData<Boolean> getEnableCreationLiveData() {
        return this.enableCreationLiveData;
    }

    public final LiveData<Integer> getErrorBannerLiveData() {
        return this.errorBannerLiveData;
    }

    public final LiveData<Resource<Object>> getPinCreationResourceLiveData() {
        return this.pinCreationResourceLiveData;
    }

    public final LiveData<Boolean> getPinCtaVisibilityLiveData() {
        return this.pinCtaVisibilityLiveData;
    }

    public final LiveData<Boolean> getLaunchPinScreenLiveData() {
        return this.launchPinScreenLiveData;
    }

    public final LiveData<PinUiModel> getActionsLiveData() {
        return this.actionsLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(PinViewModel pinViewModel, Boolean bool) {
        pinViewModel._pinCtaVisibilityLiveData.setValue(Boolean.valueOf(pinViewModel.pinRepository.shouldShowPinScreen()));
        return Unit.INSTANCE;
    }

    public final void onPinsChanged(String pin, String confirmationPin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(confirmationPin, "confirmationPin");
        if (pin.length() == 4 && confirmationPin.length() == 4) {
            this.pin = pin;
            this.confirmationPin = confirmationPin;
            this._enableCreationLiveData.setValue(Boolean.TRUE);
            return;
        }
        this._enableCreationLiveData.setValue(Boolean.FALSE);
    }

    public final void createPin() {
        if (!Intrinsics.areEqual(this.pin, this.confirmationPin)) {
            this._errorBannerLiveData.setValue(Integer.valueOf(R.string.pins_dont_match_error_message));
            return;
        }
        LiveData<Resource<Object>> liveData = this.pinRepositoryResultLiveData;
        if (liveData != null) {
            this._pinCreationResourceLiveData.removeSource(liveData);
        }
        PinRepository pinRepository = this.pinRepository;
        String str = this.pin;
        Intrinsics.checkNotNull(str);
        LiveData<Resource<Object>> liveDataCreatePin = pinRepository.createPin(str);
        this.pinRepositoryResultLiveData = liveDataCreatePin;
        MediatorLiveData<Resource<Object>> mediatorLiveData = this._pinCreationResourceLiveData;
        Intrinsics.checkNotNull(liveDataCreatePin);
        mediatorLiveData.addSource(liveDataCreatePin, new PinViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PinViewModel.createPin$lambda$2(this.f$0, (Resource) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createPin$lambda$2(PinViewModel pinViewModel, Resource resource) {
        pinViewModel._pinCreationResourceLiveData.setValue(resource);
        if (resource.status == Status.SUCCESS) {
            pinViewModel.getGuestCapabilities();
        }
        return Unit.INSTANCE;
    }

    public final void getGuestCapabilities() {
        ChargingPrivilegesManager.getInstance().execute(true, new ChargingPrivilegesManager.Callback() { // from class: com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel.getGuestCapabilities.1
            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionFailure() {
            }

            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionSuccessful() {
            }
        });
    }

    public final void onAuthenticationFinished() {
        if (this.pinRepository.shouldShowPinScreen()) {
            checkPinStatusFromAuth();
        } else {
            this._actionsLiveData.setValue(new PinUiModel.ShowPinCreation(false));
        }
    }

    private final void checkPinStatusFromAuth() {
        if (this.pinRepository.isPinSet()) {
            this._actionsLiveData.setValue(new PinUiModel.ShowPinCreation(false, 1, null));
        } else {
            this._actionsLiveData.setValue(new PinUiModel.ShowPinCreation(false));
        }
    }

    public final void checkPinStatusFromLanding() {
        this.pinRepository.getPinStatus(new Callback<ResponseBody>() { // from class: com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel$checkPinStatusFromLanding$callback$1
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    this.this$0._actionsLiveData.setValue(new PinUiModel.Error(R.string.something_went_wrong_text, R.string.pin_creation_screen_error_message));
                    return;
                }
                if (response.code() == 410) {
                    Gson gson = new Gson();
                    ResponseBody responseBodyErrorBody = response.errorBody();
                    if (Intrinsics.areEqual(((ErrorBody) GsonInstrumentation.fromJson(gson, responseBodyErrorBody != null ? responseBodyErrorBody.string() : null, ErrorBody.class)).getStatus(), TransactionalPin.RESET)) {
                        this.this$0._actionsLiveData.setValue(new PinUiModel.ShowPinCreation(false, 1, null));
                        return;
                    } else {
                        this.this$0._actionsLiveData.setValue(new PinUiModel.Error(R.string.something_went_wrong_text, R.string.pin_creation_screen_error_message));
                        return;
                    }
                }
                onFailure(call, new Exception());
            }

            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, "t");
                this.this$0._actionsLiveData.setValue(new PinUiModel.Error(R$string.banner_general_service_error_title, R$string.banner_general_service_error_message));
            }
        });
    }
}
