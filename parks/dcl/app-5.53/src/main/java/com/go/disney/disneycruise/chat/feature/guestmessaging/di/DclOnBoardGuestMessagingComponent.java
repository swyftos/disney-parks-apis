package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardGuestMessagingModule.class})
public interface DclOnBoardGuestMessagingComponent {
    void inject(PreferenceCenterFragment preferenceCenterFragment);

    void inject(PreferenceCenterTutorialActivity preferenceCenterTutorialActivity);

    void inject(PreferenceCenterTutorialFragment preferenceCenterTutorialFragment);

    PreferenceCenterViewModelFactory providePreferenceCenterViewModelFactory();
}
