package com.disney.wdpro.hybrid_framework.ui;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.hybrid_framework.model.EasyLoginParamsData;
import com.disney.wdpro.hybrid_framework.model.OpenWXMiniProgramModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface HybridNavigationEntriesProvider {
    IntentNavigationEntry getDCSViewMapNavigationEntry(ShowMapViewModel showMapViewModel);

    IntentNavigationEntry getDashboardNavigationEntry();

    IntentNavigationEntry getHybridLoginNavigationEntry(NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridLoginNavigationEntry(String str, NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridLoginNavigationEntry(String str, String str2, NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str, boolean z);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str, boolean z, EasyLoginParamsData easyLoginParamsData, LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth, NavigationEntry navigationEntry);

    IntentNavigationEntry getIdentityScanEntry(String str);

    IntentNavigationEntry getMyPlanNavigationEntry(String str, boolean z);

    IntentNavigationEntry getOptInOrOutNavigationEntry(String str);

    IntentNavigationEntry getPartyToDSPNavigationEntry(String str);

    IntentNavigationEntry getPartyToSmedNavigationEntry(String str);

    IntentNavigationEntry getPassActiveNavigationEntry(String str, String str2);

    IntentNavigationEntry getPaymentNavigationEntry(String str, PaymentType paymentType, boolean z);

    IntentNavigationEntry getScanNavigationEntry(String str);

    IntentNavigationEntry getWebPaymentNavigationEntry(WebPaymentSession webPaymentSession, PaymentType paymentType);

    String getWechatAppId();

    IntentNavigationEntry getZootopiaARCameraActivityEntry(String str);

    IntentNavigationEntry getZootopiaARGameActivityEntry(String str);

    IntentNavigationEntry getZootopiaMailBoxActivityEntry();

    IntentNavigationEntry getZootopiaShareActivityEntry(String str);

    IntentNavigationEntry getZootopiaTicketLinkingEntry(String str);

    void navigateToWXMiniProgramPage(OpenWXMiniProgramModel openWXMiniProgramModel);
}
