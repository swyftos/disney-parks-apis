package com.disney.cruise.disneycruise.onboard.authentication.di;

import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.activities.LandingPageActivity;
import com.disney.cruise.disneycruise.activities.ShipConnectActivity;
import com.disney.cruise.disneycruise.cache.AppOfflineCachePreferences;
import com.disney.cruise.disneycruise.di.ContactCrewMemberActivitySubComponent;
import com.disney.cruise.disneycruise.di.ContactCrewMemberModule;
import com.disney.cruise.disneycruise.di.OnboardBookablesActivitySubComponent;
import com.disney.cruise.disneycruise.feature.dmuster.VideoActivity;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillSubComponent;
import com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideModule;
import com.disney.cruise.disneycruise.feature.magicband.di.MagicBandGuideSubComponent;
import com.disney.cruise.disneycruise.feature.menu.view.DiningMenuListFragment;
import com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment;
import com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment;
import com.disney.cruise.disneycruise.fragments.FinderTabFragment;
import com.disney.cruise.disneycruise.fragments.HowToConnectFragment;
import com.disney.cruise.disneycruise.fragments.ShipSelectionFragment;
import com.disney.cruise.disneycruise.fragments.ThanksForSailingWithUsFragment;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment;
import com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment;
import com.disney.cruise.disneycruise.onboard.portmap.ui.PortMapActivity;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import dagger.Component;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(dependencies = {ChatComponent.class}, modules = {DclOnBoardAuthenticationModule.class, DclAuthenticationViewModelModule.class, DclAtHomeModule.class})
public interface DclOnBoardAuthenticationComponent {
    void inject(DclFoundationParentActivity dclFoundationParentActivity);

    void inject(LandingPageActivity landingPageActivity);

    void inject(ShipConnectActivity shipConnectActivity);

    void inject(VideoActivity videoActivity);

    void inject(LinkYourReservationFragment linkYourReservationFragment);

    void inject(DiningMenuListFragment diningMenuListFragment);

    void inject(ConfirmationScreenFragment confirmationScreenFragment);

    void inject(FinderDetailsScheduleFragment finderDetailsScheduleFragment);

    void inject(FinderTabFragment finderTabFragment);

    void inject(HowToConnectFragment howToConnectFragment);

    void inject(ShipSelectionFragment shipSelectionFragment);

    void inject(ThanksForSailingWithUsFragment thanksForSailingWithUsFragment);

    void inject(AuthenticationActivity authenticationActivity);

    void inject(AuthenticationFragment authenticationFragment);

    void inject(LinkStateroomFragment linkStateroomFragment);

    void inject(PortMapActivity portMapActivity);

    ContactCrewMemberActivitySubComponent plus(ContactCrewMemberModule contactCrewMemberModule);

    OnboardBookablesActivitySubComponent plus();

    MusterDrillSubComponent plus(MusterDrillModule musterDrillModule);

    MagicBandGuideSubComponent plus(MagicBandGuideModule magicBandGuideModule);

    AppOfflineCachePreferences provideAppOfflineCachePreferences();

    @Named("OnboardDuaAssetManager")
    DuaAssetManager provideDuaAssetManager();

    AuthenticationStatusViewModelFactory provideMinorStatusViewModelFactory();

    @Named("NotificationAuthenticationListener")
    AuthenticationListener provideNotificationAuthenticationListener();

    @Named("DclAuthentication")
    ViewModelProvider.Factory provideViewModelFactory();
}
