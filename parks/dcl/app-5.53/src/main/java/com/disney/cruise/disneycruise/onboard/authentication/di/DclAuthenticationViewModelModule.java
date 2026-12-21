package com.disney.cruise.disneycruise.onboard.authentication.di;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.viewmodels.ConfirmationScreenViewModel;
import com.disney.cruise.disneycruise.viewmodels.HowToConnectViewModel;
import com.disney.cruise.disneycruise.viewmodels.LandingPageViewModel;
import com.disney.cruise.disneycruise.viewmodels.ShipSelectionViewModel;
import com.disney.cruise.disneycruise.viewmodels.ThanksForSailingWithUsViewModel;
import dagger.Binds;
import dagger.Module;
import javax.inject.Named;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclAuthenticationViewModelModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0013H'¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/di/DclAuthenticationViewModelModule;", "", "<init>", "()V", "bindViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Lcom/disney/cruise/disneycruise/onboard/authentication/di/DclAuthenticationViewModelFactory;", "bindConfirmationScreenViewModel", "Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ConfirmationScreenViewModel;", "bindHowToConnectViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/HowToConnectViewModel;", "bindLandingPageViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;", "bindThanksForSailingWithUsViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ThanksForSailingWithUsViewModel;", "bindShipSelectionViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ShipSelectionViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public abstract class DclAuthenticationViewModelModule {
    @Binds
    public abstract ViewModel bindConfirmationScreenViewModel(ConfirmationScreenViewModel viewModel);

    @Binds
    public abstract ViewModel bindHowToConnectViewModel(HowToConnectViewModel viewModel);

    @Binds
    public abstract ViewModel bindLandingPageViewModel(LandingPageViewModel viewModel);

    @Binds
    public abstract ViewModel bindShipSelectionViewModel(ShipSelectionViewModel viewModel);

    @Binds
    public abstract ViewModel bindThanksForSailingWithUsViewModel(ThanksForSailingWithUsViewModel viewModel);

    @Binds
    @Named("DclAuthentication")
    public abstract ViewModelProvider.Factory bindViewModelFactory(DclAuthenticationViewModelFactory viewModelFactory);
}
