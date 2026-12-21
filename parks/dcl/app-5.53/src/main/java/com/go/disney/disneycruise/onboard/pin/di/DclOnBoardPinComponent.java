package com.go.disney.disneycruise.onboard.pin.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetActivity;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetConfirmationFragment;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModelFactory;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclOnBoardPinComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardPinModule.class, DclOnboardPinViewModelModule.class})
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/di/DclOnBoardPinComponent;", "", "inject", "", "pinResetActivity", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinResetActivity;", "pinCreationFragment", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinCreationFragment;", "pinResetLandingFragment", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinResetLandingFragment;", "pinResetConfirmationFragment", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinResetConfirmationFragment;", "providePinRepository", "Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;", "providePinViewModelFactory", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModelFactory;", "providePinAnalytics", "Lcom/go/disney/disneycruise/onboard/pin/data/analytics/PinAnalytics;", "provideDclOnboardPinViewModelFactory", "Lcom/go/disney/disneycruise/onboard/pin/di/DclOnboardPinViewModelFactory;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DclOnBoardPinScope
public interface DclOnBoardPinComponent {
    void inject(PinCreationFragment pinCreationFragment);

    void inject(PinResetActivity pinResetActivity);

    void inject(PinResetConfirmationFragment pinResetConfirmationFragment);

    void inject(PinResetLandingFragment pinResetLandingFragment);

    DclOnboardPinViewModelFactory provideDclOnboardPinViewModelFactory();

    PinAnalytics providePinAnalytics();

    PinRepository providePinRepository();

    PinViewModelFactory providePinViewModelFactory();
}
