package com.disney.cruise.disneycruise.di;

import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.fragments.MyAccountFragment;
import com.disney.cruise.disneycruise.fragments.MyAccountFragment_MembersInjector;
import com.disney.cruise.disneycruise.viewmodels.MyAccountViewModel;
import com.disney.cruise.disneycruise.viewmodels.MyAccountViewModel_Factory;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.di.components.DclNavigationComponent;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.util.BannerHelper;
import com.google.common.collect.ImmutableMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DaggerMyAccountComponent {
    private DaggerMyAccountComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ChatComponent chatComponent;
        private DclNavigationComponent dclNavigationComponent;

        private Builder() {
        }

        public Builder chatComponent(ChatComponent chatComponent) {
            this.chatComponent = (ChatComponent) Preconditions.checkNotNull(chatComponent);
            return this;
        }

        public Builder dclNavigationComponent(DclNavigationComponent dclNavigationComponent) {
            this.dclNavigationComponent = (DclNavigationComponent) Preconditions.checkNotNull(dclNavigationComponent);
            return this;
        }

        public MyAccountComponent build() {
            Preconditions.checkBuilderRequirement(this.chatComponent, ChatComponent.class);
            Preconditions.checkBuilderRequirement(this.dclNavigationComponent, DclNavigationComponent.class);
            return new MyAccountComponentImpl(this.chatComponent, this.dclNavigationComponent);
        }
    }

    private static final class MyAccountComponentImpl implements MyAccountComponent {
        private final ChatComponent chatComponent;
        private final DclNavigationComponent dclNavigationComponent;
        private final MyAccountComponentImpl myAccountComponentImpl = this;
        Provider<MyAccountViewModel> myAccountViewModelProvider;
        Provider<AcceptanceServiceManager> provideAcceptanceServiceManagerProvider;
        Provider<ChildPermissionManager> provideChildPermissionManagerProvider;
        Provider<ContactRepository> provideContactRepositoryProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<MinorPermissionsSettings> provideMinorPermissionsSettingsProvider;

        MyAccountComponentImpl(ChatComponent chatComponentParam, DclNavigationComponent dclNavigationComponentParam) {
            this.chatComponent = chatComponentParam;
            this.dclNavigationComponent = dclNavigationComponentParam;
            initialize(chatComponentParam, dclNavigationComponentParam);
        }

        Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> mapOfClassOfAndProviderOfViewModel() {
            return ImmutableMap.of(MyAccountViewModel.class, this.myAccountViewModelProvider);
        }

        MyAccountViewModelFactory myAccountViewModelFactory() {
            return new MyAccountViewModelFactory(mapOfClassOfAndProviderOfViewModel());
        }

        private void initialize(final ChatComponent chatComponentParam, final DclNavigationComponent dclNavigationComponentParam) {
            this.provideContactRepositoryProvider = new ProvideContactRepositoryProvider(chatComponentParam);
            this.provideAcceptanceServiceManagerProvider = new ProvideAcceptanceServiceManagerProvider(chatComponentParam);
            this.provideChildPermissionManagerProvider = new ProvideChildPermissionManagerProvider(chatComponentParam);
            this.provideMinorPermissionsSettingsProvider = new ProvideMinorPermissionsSettingsProvider(chatComponentParam);
            ProvideGuestDataProvider provideGuestDataProvider = new ProvideGuestDataProvider(chatComponentParam);
            this.provideGuestDataProvider = provideGuestDataProvider;
            this.myAccountViewModelProvider = MyAccountViewModel_Factory.create(this.provideContactRepositoryProvider, this.provideAcceptanceServiceManagerProvider, this.provideChildPermissionManagerProvider, this.provideMinorPermissionsSettingsProvider, provideGuestDataProvider);
        }

        @Override // com.disney.cruise.disneycruise.di.MyAccountComponent
        public void inject(MyAccountFragment myAccountFragment) {
            injectMyAccountFragment(myAccountFragment);
        }

        private MyAccountFragment injectMyAccountFragment(MyAccountFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclNavigationComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAppMetricsHelper()));
            MyAccountFragment_MembersInjector.injectMyAccountViewModelFactory(instance, myAccountViewModelFactory());
            return instance;
        }

        private static final class ProvideContactRepositoryProvider implements Provider<ContactRepository> {
            private final ChatComponent chatComponent;

            ProvideContactRepositoryProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public ContactRepository get() {
                return (ContactRepository) Preconditions.checkNotNullFromComponent(this.chatComponent.provideContactRepository());
            }
        }

        private static final class ProvideAcceptanceServiceManagerProvider implements Provider<AcceptanceServiceManager> {
            private final ChatComponent chatComponent;

            ProvideAcceptanceServiceManagerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public AcceptanceServiceManager get() {
                return (AcceptanceServiceManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideAcceptanceServiceManager());
            }
        }

        private static final class ProvideChildPermissionManagerProvider implements Provider<ChildPermissionManager> {
            private final ChatComponent chatComponent;

            ProvideChildPermissionManagerProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public ChildPermissionManager get() {
                return (ChildPermissionManager) Preconditions.checkNotNullFromComponent(this.chatComponent.provideChildPermissionManager());
            }
        }

        private static final class ProvideMinorPermissionsSettingsProvider implements Provider<MinorPermissionsSettings> {
            private final ChatComponent chatComponent;

            ProvideMinorPermissionsSettingsProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public MinorPermissionsSettings get() {
                return (MinorPermissionsSettings) Preconditions.checkNotNullFromComponent(this.chatComponent.provideMinorPermissionsSettings());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final ChatComponent chatComponent;

            ProvideGuestDataProvider(ChatComponent chatComponent) {
                this.chatComponent = chatComponent;
            }

            @Override // javax.inject.Provider
            public GuestData get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponent.provideGuestData());
            }
        }
    }
}
