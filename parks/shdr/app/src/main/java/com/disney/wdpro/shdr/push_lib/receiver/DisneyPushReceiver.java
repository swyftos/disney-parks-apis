package com.disney.wdpro.shdr.push_lib.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.shdr.deeplink.DeeplinkAnalyticsHelper;
import com.disney.wdpro.shdr.deeplink.DeeplinkUtil;
import com.disney.wdpro.shdr.deeplink.R;
import com.disney.wdpro.shdr.push_lib.LocalBroadcastManager;
import com.disney.wdpro.shdr.push_lib.analytic.PushAnalyticsConstants;
import com.disney.wdpro.shdr.push_lib.di.PushComponentProvider;
import com.disney.wdpro.shdr.push_lib.utils.PushUtil;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import java.util.Iterator;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyPushReceiver extends BroadcastReceiver {
    private static final String TAG = "com.disney.wdpro.shdr.push_lib.receiver.DisneyPushReceiver";

    @Inject
    protected AnalyticsHelper analyticsHelper;

    private static String printBundle(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        for (String str : bundle.keySet()) {
            if (str.equals(JPushInterface.EXTRA_NOTIFICATION_ID)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getInt(str));
            } else if (str.equals(JPushInterface.EXTRA_CONNECTION_CHANGE)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getBoolean(str));
            } else if (!str.equals(JPushInterface.EXTRA_EXTRA)) {
                sb.append("\nkey:" + str + ", value:" + bundle.getString(str));
            } else if (!TextUtils.isEmpty(bundle.getString(JPushInterface.EXTRA_EXTRA))) {
                try {
                    JSONObject jSONObject = new JSONObject(bundle.getString(JPushInterface.EXTRA_EXTRA));
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String string = itKeys.next().toString();
                        sb.append("\nkey:" + str + ", value: [" + string + " - " + jSONObject.optString(string) + "]");
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return sb.toString();
    }

    private void processCustomMessage(Context context, Bundle bundle) {
        String string = bundle.getString(JPushInterface.EXTRA_MESSAGE);
        String string2 = bundle.getString(JPushInterface.EXTRA_EXTRA);
        Intent intent = new Intent(JPushConstant.MESSAGE_RECEIVED_ACTION);
        intent.putExtra("message", string);
        if (!PushUtil.isEmpty(string2)) {
            try {
                if (new JSONObject(string2).length() > 0) {
                    intent.putExtra(JPushConstant.KEY_EXTRAS, string2);
                }
            } catch (JSONException unused) {
            }
        }
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        try {
            ((PushComponentProvider) context.getApplicationContext()).getPushComponent().inject(this);
            Bundle extras = intent.getExtras();
            intent.getAction();
            printBundle(extras);
            if (JPushInterface.ACTION_REGISTRATION_ID.equals(intent.getAction())) {
                String string = extras.getString(JPushInterface.EXTRA_REGISTRATION_ID);
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                SharedPreferenceUtility.putString(context.getApplicationContext(), JPushConstant.REG_ID, string);
                return;
            }
            if (JPushInterface.ACTION_MESSAGE_RECEIVED.equals(intent.getAction())) {
                extras.getString(JPushInterface.EXTRA_MESSAGE);
                processCustomMessage(context, extras);
                return;
            }
            if (JPushInterface.ACTION_NOTIFICATION_RECEIVED.equals(intent.getAction())) {
                extras.getInt(JPushInterface.EXTRA_NOTIFICATION_ID);
                return;
            }
            if (!JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
                if (JPushInterface.ACTION_RICHPUSH_CALLBACK.equals(intent.getAction())) {
                    extras.getString(JPushInterface.EXTRA_EXTRA);
                    return;
                } else if (!JPushInterface.ACTION_CONNECTION_CHANGE.equals(intent.getAction())) {
                    intent.getAction();
                    return;
                } else {
                    intent.getBooleanExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, false);
                    intent.getAction();
                    return;
                }
            }
            String string2 = extras.getString(JPushInterface.EXTRA_EXTRA);
            PushDeepLinkModel pushDeepLinkModel = (PushDeepLinkModel) new Gson().fromJson(extras.getString(JPushInterface.EXTRA_EXTRA), PushDeepLinkModel.class);
            String messageType = TextUtils.isEmpty(pushDeepLinkModel.getMessageType()) ? "Null" : pushDeepLinkModel.getMessageType();
            String onesourceId = pushDeepLinkModel.getOnesourceId();
            if (!TextUtils.isEmpty(string2) && string2.contains("web-url")) {
                DeeplinkUtil.handleWebUrlFlow(context, pushDeepLinkModel.getWebUrl());
            } else if (TextUtils.isEmpty(string2) || !string2.contains("hybrid-url")) {
                if (TextUtils.isEmpty(pushDeepLinkModel.getDeeplinkUrl())) {
                    pushDeepLinkModel.setDeeplinkUrl(context.getString(R.string.deeplink_shdr_scheme) + "://");
                }
                DeeplinkUtil.handleDeepLinkFlow(context, pushDeepLinkModel);
            } else {
                pushDeepLinkModel.setDeeplinkUrl(context.getString(R.string.deeplink_shdr_scheme) + "://hybrid");
                DeeplinkUtil.handleDeepLinkFlow(context, pushDeepLinkModel);
            }
            SharedPreferenceUtility.putString(context, "alert.message", extras.getString(JPushInterface.EXTRA_ALERT));
            SharedPreferenceUtility.putString(context, "message.type", messageType);
            SharedPreferenceUtility.putString(context, DeeplinkAnalyticsHelper.MESSAGE_ID, extras.getString(JPushInterface.EXTRA_MSG_ID));
            if (!TextUtils.isEmpty(onesourceId)) {
                SharedPreferenceUtility.putString(context, "onesourceid", onesourceId);
            }
            this.analyticsHelper.trackEvent(PushAnalyticsConstants.PUSH_NOTIFICATION_EVENT_NAME, Maps.immutableEntry("screen_type", PushAnalyticsConstants.PUSH_NOTIFICATION), Maps.immutableEntry("page_name", PushAnalyticsConstants.PUSH_PAGE_NAME_VALUE), Maps.immutableEntry(PushAnalyticsConstants.MSG_TITLE, extras.getString(JPushInterface.EXTRA_NOTIFICATION_TITLE)), Maps.immutableEntry(PushAnalyticsConstants.MSG_ANALYTICS_ID, messageType));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
