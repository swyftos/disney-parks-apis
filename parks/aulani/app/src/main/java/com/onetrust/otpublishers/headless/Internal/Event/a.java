package com.onetrust.otpublishers.headless.Internal.Event;

import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashSet;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public final HashSet<OTEventListener> a = new HashSet<>();

    public final void a(b bVar) {
        int size = this.a.size();
        if (size <= 0) {
            OTLogger.a("EventListenerSetter", 3, "Empty callback set. No oneTrustEventListener callback.");
            return;
        }
        OTLogger.a("EventListenerSetter", 4, "Sending oneTrustDataEventListener callback. oneTrustEventListener size = " + size);
        for (OTEventListener oTEventListener : this.a) {
            String str = bVar.d;
            switch (bVar.a) {
                case 1:
                    oTEventListener.onShowBanner(bVar.f);
                    break;
                case 2:
                    oTEventListener.onHideBanner();
                    break;
                case 3:
                    oTEventListener.onBannerClickedAcceptAll();
                    break;
                case 4:
                    oTEventListener.onBannerClickedRejectAll();
                    break;
                case 5:
                    oTEventListener.onShowPreferenceCenter(bVar.f);
                    break;
                case 6:
                    oTEventListener.onHidePreferenceCenter();
                    break;
                case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                    oTEventListener.onPreferenceCenterPurposeConsentChanged(bVar.b, bVar.c);
                    break;
                case 8:
                    oTEventListener.onPreferenceCenterAcceptAll();
                    break;
                case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                    oTEventListener.onPreferenceCenterRejectAll();
                    break;
                case 10:
                    oTEventListener.onPreferenceCenterConfirmChoices();
                    break;
                case 11:
                    oTEventListener.onPreferenceCenterPurposeLegitimateInterestChanged(bVar.b, bVar.c);
                    break;
                case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                    oTEventListener.onShowVendorList();
                    break;
                case 13:
                    oTEventListener.onHideVendorList();
                    break;
                case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                    oTEventListener.onVendorConfirmChoices();
                    break;
                case 15:
                    if (d.d(bVar.e)) {
                        oTEventListener.onVendorListVendorConsentChanged(bVar.b, bVar.c);
                    } else {
                        oTEventListener.onVendorListVendorConsentChanged(bVar.e, bVar.b, bVar.c);
                    }
                    break;
                case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
                    oTEventListener.onVendorListVendorLegitimateInterestChanged(bVar.b, bVar.c);
                    break;
                case OTResponseCode.FETCH_API_FAILED /* 17 */:
                    oTEventListener.allSDKViewsDismissed(str);
                    break;
                case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                    oTEventListener.onSDKNoAction(str);
                    break;
                case GattErrors.GATT_CONN_TERMINATE_PEER_USER /* 19 */:
                    oTEventListener.onVendorListAcceptAll();
                    break;
                case WebToNativeBridgeBase.CLOSE_WAIT_ATTEMPTS /* 20 */:
                    oTEventListener.onVendorListRejectAll();
                    break;
                case 24:
                    oTEventListener.onSdkListSdkConsentChanged(bVar.b, bVar.c);
                    break;
                case 25:
                    oTEventListener.onShowSdkList();
                    break;
                case 26:
                    oTEventListener.onHideSdkList();
                    break;
            }
        }
    }
}
