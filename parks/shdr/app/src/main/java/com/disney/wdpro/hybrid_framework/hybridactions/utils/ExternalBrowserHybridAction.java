package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import android.content.Intent;
import android.net.Uri;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.util.Utils;
import com.google.common.base.Strings;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ExternalBrowserHybridAction implements HybridAction {
    private static final String ANDROID_UPGRADE = "android_upgrade";

    class ExternalData {
        String url;

        ExternalData() {
        }
    }

    private void goToExternalBrowserWithURL(HybridListener hybridListener, String str) {
        if (!Patterns.WEB_URL.matcher(str).matches() || !URLUtil.isValidUrl(str)) {
            str = "https://www.shanghaidisneyresort.com";
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        hybridListener.getHybridActivity().startActivity(intent);
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        String str2 = ((ExternalData) new Gson().fromJson(str, ExternalData.class)).url;
        if (Strings.isNullOrEmpty(str2) || !ANDROID_UPGRADE.equals(str2)) {
            goToExternalBrowserWithURL(hybridListener, str2);
        } else {
            Utils.forwardToAppUpgrade(hybridListener.getHybridActivity(), hybridListener.getForceUpgradeUrl());
        }
    }
}
