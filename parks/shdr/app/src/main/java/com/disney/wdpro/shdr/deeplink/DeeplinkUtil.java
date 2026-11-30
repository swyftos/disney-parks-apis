package com.disney.wdpro.shdr.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DeeplinkUtil {
    public static final String DEEPLINK_THROUGH_ENTRYPOINT = "deeplink_through_entry_point_activity";
    private static final String TAG = "com.disney.wdpro.shdr.deeplink.DeeplinkUtil";

    public static void handleDeepLinkFlow(Context context, PushDeepLinkModel pushDeepLinkModel) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(pushDeepLinkModel.getDeeplinkUrl()));
        pushDeepLinkModel.setIsThroughEntryPoint(true);
        Bundle bundle = new Bundle();
        bundle.putSerializable(JPushConstant.DEEPLINK_MODEL, pushDeepLinkModel);
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void handleWebUrlFlow(Context context, String str) {
        Uri uri = Uri.parse(str);
        if (uri != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public static String removeDeepLinkScheme(Context context, String str) {
        return TextUtils.isEmpty(str) ? str : str.replaceAll(context.getResources().getString(R.string.deeplink_two_scheme_regex, context.getResources().getString(R.string.deeplink_schema), context.getResources().getString(R.string.deeplink_push_notification_schema)), "");
    }
}
