package com.onetrust.otpublishers.headless.Public;

import androidx.annotation.Keep;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Keep
public abstract class OTEventListener {
    public abstract void allSDKViewsDismissed(String str);

    public abstract void onBannerClickedAcceptAll();

    public abstract void onBannerClickedRejectAll();

    public abstract void onHideBanner();

    public abstract void onHidePreferenceCenter();

    public void onHideSdkList() {
    }

    public abstract void onHideVendorList();

    public abstract void onPreferenceCenterAcceptAll();

    public abstract void onPreferenceCenterConfirmChoices();

    public abstract void onPreferenceCenterPurposeConsentChanged(String str, int i);

    public abstract void onPreferenceCenterPurposeLegitimateInterestChanged(String str, int i);

    public abstract void onPreferenceCenterRejectAll();

    public void onSDKNoAction(String str) {
    }

    public void onSdkListSdkConsentChanged(String str, int i) {
    }

    public abstract void onShowBanner(OTUIDisplayReason oTUIDisplayReason);

    public abstract void onShowPreferenceCenter(OTUIDisplayReason oTUIDisplayReason);

    public void onShowSdkList() {
    }

    public abstract void onShowVendorList();

    public abstract void onVendorConfirmChoices();

    public void onVendorListAcceptAll() {
    }

    public void onVendorListRejectAll() {
    }

    public abstract void onVendorListVendorConsentChanged(String str, int i);

    public void onVendorListVendorConsentChanged(String str, String str2, int i) {
    }

    public abstract void onVendorListVendorLegitimateInterestChanged(String str, int i);
}
