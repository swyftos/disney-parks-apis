package com.disney.wdpro.smed_ui.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.shdr.deeplink.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class HybridWebClickUtil {
    private static final String DEEP_LINK_TYPE = "wdpr-shdr://";
    private static final String HYBRID_TYPE = "wdpr-shdr://hybrid?url=";
    private static final String MAIL_TYPE = "mailto:";
    private static final String SMS_TYPE = "smsto:";
    private static final String TEL_TYPE = "tel:";

    public static Intent getHybridWebClickIntent(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("wdpr-shdr://hybrid?url=")) {
            if (str.startsWith(DEEP_LINK_TYPE)) {
                Intent intent = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
                intent.setData(Uri.parse(str));
                return intent;
            }
            if (str.startsWith("tel:") && isTelephonyEnabled(context)) {
                return new Intent("android.intent.action.DIAL", Uri.parse(str));
            }
            return (str.startsWith("mailto:") || str.startsWith("smsto:")) ? new Intent("android.intent.action.SENDTO", Uri.parse(str)) : new Intent("android.intent.action.VIEW", Uri.parse(str));
        }
        Intent intent2 = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
        intent2.setData(Uri.parse(context.getString(R.string.deeplink_shdr_scheme) + "://hybrid"));
        Bundle bundle = new Bundle();
        PushDeepLinkModel pushDeepLinkModel = new PushDeepLinkModel();
        pushDeepLinkModel.setHybridUrl(str.substring(23));
        bundle.putSerializable(JPushConstant.DEEPLINK_MODEL, pushDeepLinkModel);
        intent2.putExtras(bundle);
        return intent2;
    }

    private static boolean isTelephonyEnabled(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return telephonyManager != null && telephonyManager.getSimState() == 5;
    }
}
