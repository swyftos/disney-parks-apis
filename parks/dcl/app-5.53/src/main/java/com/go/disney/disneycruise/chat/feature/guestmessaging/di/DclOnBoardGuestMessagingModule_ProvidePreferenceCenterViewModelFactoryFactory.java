package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterViewModelFactoryFactory implements Factory<PreferenceCenterViewModelFactory> {
    public static PreferenceCenterViewModelFactory providePreferenceCenterViewModelFactory(DclOnBoardGuestMessagingModule instance, PreferenceCenterRepository preferenceCenterRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        return (PreferenceCenterViewModelFactory) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterViewModelFactory(preferenceCenterRepository, refreshSchedulerLiveData, shipConnectivityLiveData));
    }
}
