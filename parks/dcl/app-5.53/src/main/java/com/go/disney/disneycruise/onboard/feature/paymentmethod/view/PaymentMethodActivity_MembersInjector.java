package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.util.BannerHelper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentMethodActivity_MembersInjector implements MembersInjector<PaymentMethodActivity> {
    private final Provider<BannerHelper> bannerHelperProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    private PaymentMethodActivity_MembersInjector(Provider<BannerHelper> bannerHelperProvider, Provider<ViewModelProvider.Factory> viewModelFactoryProvider) {
        this.bannerHelperProvider = bannerHelperProvider;
        this.viewModelFactoryProvider = viewModelFactoryProvider;
    }

    public void injectMembers(PaymentMethodActivity instance) {
        DclBaseActivity_MembersInjector.injectBannerHelper(instance, (BannerHelper) this.bannerHelperProvider.get());
        injectViewModelFactory(instance, (ViewModelProvider.Factory) this.viewModelFactoryProvider.get());
    }

    public static MembersInjector<PaymentMethodActivity> create(Provider<BannerHelper> bannerHelperProvider, Provider<ViewModelProvider.Factory> viewModelFactoryProvider) {
        return new PaymentMethodActivity_MembersInjector(bannerHelperProvider, viewModelFactoryProvider);
    }

    public static void injectViewModelFactory(PaymentMethodActivity instance, ViewModelProvider.Factory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
