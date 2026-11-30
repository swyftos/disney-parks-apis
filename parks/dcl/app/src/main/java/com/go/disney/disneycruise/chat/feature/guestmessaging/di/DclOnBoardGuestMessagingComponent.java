package com.go.disney.disneycruise.chat.feature.guestmessaging.di;

import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialActivity;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;

/* JADX INFO: loaded from: classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardGuestMessagingModule.class})
public interface DclOnBoardGuestMessagingComponent {
    void inject(PreferenceCenterFragment preferenceCenterFragment);

    void inject(PreferenceCenterTutorialActivity preferenceCenterTutorialActivity);

    void inject(PreferenceCenterTutorialFragment preferenceCenterTutorialFragment);

    PreferenceCenterViewModelFactory providePreferenceCenterViewModelFactory();
}
