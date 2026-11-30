package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGuestMessagingModule_ProvidePreferenceCenterViewModelFactoryFactory implements Factory<PreferenceCenterViewModelFactory> {
    public static PreferenceCenterViewModelFactory providePreferenceCenterViewModelFactory(DclOnBoardGuestMessagingModule instance, PreferenceCenterRepository preferenceCenterRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        return (PreferenceCenterViewModelFactory) Preconditions.checkNotNullFromProvides(instance.providePreferenceCenterViewModelFactory(preferenceCenterRepository, refreshSchedulerLiveData, shipConnectivityLiveData));
    }
}
