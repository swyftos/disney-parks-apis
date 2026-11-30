package com.disney.wdpro.hybrid_framework.di;

import com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodsManager;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebView;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridCommonFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragment;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface HybridWebViewComponent {
    HybridWebViewManager getHybridWebViewManager();

    PaymentMethodsManager getPaymentMethodsManager();

    ProfileManager getProfileManager();

    void inject(BridgeWebView bridgeWebView);

    void inject(HybridWebViewActivity hybridWebViewActivity);

    void inject(HybridCommonFragment hybridCommonFragment);

    void inject(HybridWebViewFragment hybridWebViewFragment);

    void inject(PaymentPopupFragment paymentPopupFragment);

    void inject(TermsAndConditionsFragment termsAndConditionsFragment);
}
