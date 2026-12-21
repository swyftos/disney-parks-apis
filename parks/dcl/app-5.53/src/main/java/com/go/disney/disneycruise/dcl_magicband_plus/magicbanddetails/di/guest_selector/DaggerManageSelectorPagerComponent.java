package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment_MembersInjector;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerViewModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerViewModel_Factory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerManageSelectorPagerComponent {
    private DaggerManageSelectorPagerComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ManageSelectorPagerModule manageSelectorPagerModule;

        private Builder() {
        }

        public Builder manageSelectorPagerModule(ManageSelectorPagerModule manageSelectorPagerModule) {
            this.manageSelectorPagerModule = (ManageSelectorPagerModule) Preconditions.checkNotNull(manageSelectorPagerModule);
            return this;
        }

        public ManageSelectorPagerComponent build() {
            if (this.manageSelectorPagerModule == null) {
                this.manageSelectorPagerModule = new ManageSelectorPagerModule();
            }
            return new ManageSelectorPagerComponentImpl(this.manageSelectorPagerModule);
        }
    }

    private static final class ManageSelectorPagerComponentImpl implements ManageSelectorPagerComponent {
        private final ManageSelectorPagerComponentImpl manageSelectorPagerComponentImpl = this;
        Provider<TabConfigurationStrategy> provideHawkeyeGuestTabConfigurationStrategyProvider;

        ManageSelectorPagerComponentImpl(ManageSelectorPagerModule manageSelectorPagerModule) {
            initialize(manageSelectorPagerModule);
        }

        MAViewModelFactory<SelectorPagerViewModel> mAViewModelFactoryOfSelectorPagerViewModel() {
            return new MAViewModelFactory<>(DoubleCheck.lazy(SelectorPagerViewModel_Factory.create()));
        }

        private void initialize(ManageSelectorPagerModule manageSelectorPagerModule) {
            this.provideHawkeyeGuestTabConfigurationStrategyProvider = DoubleCheck.provider(ManageSelectorPagerModule_ProvideHawkeyeGuestTabConfigurationStrategyFactory.create(manageSelectorPagerModule));
        }

        @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.ManageSelectorPagerComponent
        public void inject(SelectorPagerFragment selectorPagerFragment) {
            injectSelectorPagerFragment(selectorPagerFragment);
        }

        private SelectorPagerFragment injectSelectorPagerFragment(SelectorPagerFragment selectorPagerFragment) {
            SelectorPagerFragment_MembersInjector.injectTabConfigurationStrategy(selectorPagerFragment, (TabConfigurationStrategy) this.provideHawkeyeGuestTabConfigurationStrategyProvider.get());
            SelectorPagerFragment_MembersInjector.injectPagerViewModelFactory(selectorPagerFragment, mAViewModelFactoryOfSelectorPagerViewModel());
            return selectorPagerFragment;
        }
    }
}
