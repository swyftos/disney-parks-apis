package com.disney.wdpro.shdr.deeplink;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.HuaweiPushDeeplinkModel;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.shdr.deeplink.analytics.AppLinkAnalyticsConstants;
import com.disney.wdpro.shdr.deeplink.model.DeepLinkDelegate;
import com.disney.wdpro.shdr.deeplink.model.DeeplinkConfig;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.util.Utils;
import com.fort.andjni.JniLib0;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.squareup.otto.Subscribe;
import java.util.Date;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class DeepLinkDispatcherActivity extends BaseActivity implements NavigationExecutor {
    private static final String BROWSER_TYPE = "wdpr-shdr://browserlink";
    private static final String DYNAMIC_TYPE = "wdpr-shdr://dynamicPage?pageCategory=";
    public static final String HUAWEI_PUSH_DATA_PREFIX = "{\"n_extras";
    private static final String HYBRID_TYPE = "wdpr-shdr://hybrid?url=";
    private static final String ROUTER_CODE_PREFIX = "wdpr-shdr://router?code=";
    private static final String WX_MIN_PROGRAM_TYPE = "wdpr-shdr://WXMiniProgram";

    @Inject
    protected AnalyticsHelper analyticsHelper;

    @Inject
    protected DeepLinkDelegate deepLinkDelegate;

    @Inject
    protected DeeplinkConfig deeplinkConfig;

    @Inject
    protected HuaweiReportListener huaweiReportListener;

    @Inject
    protected ShareServiceManager shareServiceManager;

    public static /* synthetic */ void $r8$lambda$5kTxwgKfASfnQQBhHGd7YXriYo8(DeepLinkDispatcherActivity deepLinkDispatcherActivity, DialogInterface dialogInterface, int i) {
        deepLinkDispatcherActivity.handleDeepLinkDelegate();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static /* synthetic */ void $r8$lambda$8FIDLUn2MoLOiRWMBRyRDnmKSQE(DeepLinkDispatcherActivity deepLinkDispatcherActivity, DialogInterface dialogInterface, int i) {
        deepLinkDispatcherActivity.closeConfirmation(dialogInterface);
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void $r8$lambda$oZhb4L8QiCztWAnxf1rrfOfUT_U(DeepLinkDispatcherActivity deepLinkDispatcherActivity, String str) {
        deepLinkDispatcherActivity.getClass();
        Uri uri = Uri.parse("wdpr-shdr://hybrid?url=" + str);
        deepLinkDispatcherActivity.getIntent().setData(uri);
        deepLinkDispatcherActivity.dispatchDeeplinkDirectly(uri);
    }

    private boolean checkUriContainsDynamicType(Uri uri) {
        return uri != null && uri.toString().contains(DYNAMIC_TYPE);
    }

    private void closeConfirmation(DialogInterface dialogInterface) {
        dialogInterface.cancel();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:19:0x007a  */
    /* JADX WARN: Multi-variable type inference failed */
    public void dispatchDeeplinkDirectly(Uri uri) {
        String string;
        String string2;
        if (uri != null) {
            boolean z = false;
            boolean z2 = SharedPreferenceUtility.getBoolean(this, Utils.PRIVACY_POLICY, false);
            if (isWeChatMiniProgram(uri) && !z2) {
                showTncPopupDialog(uri);
                return;
            }
            String string3 = "";
            if (!uri.toString().contains(BROWSER_TYPE)) {
                if (isWeChatMiniProgram(uri)) {
                    string3 = getString(R.string.mini_program_confirmation_dialog_title);
                    string = getString(R.string.mini_program_confirmation_dialog_message);
                    string2 = getString(R.string.mini_program_confirmation_dialog_sure);
                } else {
                    string = "";
                    string2 = string;
                }
                if (z) {
                    new DisneyAlertDialog.Builder(this).setTitle(string3).setMessage(string).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity$$ExternalSyntheticLambda1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            DeepLinkDispatcherActivity.$r8$lambda$5kTxwgKfASfnQQBhHGd7YXriYo8(this.f$0, dialogInterface, i);
                        }
                    }).setNegativeButton(R.string.confirmation_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity$$ExternalSyntheticLambda2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            DeepLinkDispatcherActivity.$r8$lambda$8FIDLUn2MoLOiRWMBRyRDnmKSQE(this.f$0, dialogInterface, i);
                        }
                    }).show();
                } else {
                    handleDeepLinkDelegate();
                }
            }
            String string4 = getString(R.string.browser_confirmation_dialog_title);
            string2 = getString(R.string.browser_confirmation_dialog_sure);
            string3 = string4;
            string = "";
            z = true;
            if (z) {
                new DisneyAlertDialog.Builder(this).setTitle(string3).setMessage(string).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DeepLinkDispatcherActivity.$r8$lambda$5kTxwgKfASfnQQBhHGd7YXriYo8(this.f$0, dialogInterface, i);
                    }
                }).setNegativeButton(R.string.confirmation_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DeepLinkDispatcherActivity.$r8$lambda$8FIDLUn2MoLOiRWMBRyRDnmKSQE(this.f$0, dialogInterface, i);
                    }
                }).show();
            } else {
                handleDeepLinkDelegate();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void dispatchDeeplinkThroughEntryPointActivity() {
        Intent intent = new Intent((Context) this, (Class<?>) this.deeplinkConfig.getEntryPointActivity());
        if ((getIntent().getFlags() & 1048576) == 0) {
            intent.putExtra(JPushConstant.KEY_DEEPLINK_TIMESTAMP, new Date().getTime());
            intent.putExtra(JPushConstant.IS_DEEP_LINK, true);
            intent.addFlags(67108864);
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            Uri data = getIntent().getData();
            if (data == null) {
                return;
            }
            if (data.toString().contains(JPushConstant.HUAWEI_KEY_N_EXTRAS)) {
                HuaweiPushDeeplinkModel huaweiPushDeeplinkModel = (HuaweiPushDeeplinkModel) new Gson().fromJson(data.toString(), HuaweiPushDeeplinkModel.class);
                if (huaweiPushDeeplinkModel == null) {
                    finish();
                    return;
                }
                PushDeepLinkModel deepLinkModel = huaweiPushDeeplinkModel.getDeepLinkModel();
                deepLinkModel.setIsThroughEntryPoint(true);
                deepLinkModel.setJpushMessageId(huaweiPushDeeplinkModel.getHuaweiMessageId());
                Bundle bundle = new Bundle();
                bundle.putSerializable(JPushConstant.DEEPLINK_MODEL, deepLinkModel);
                intent.putExtras(bundle);
                String messageType = !TextUtils.isEmpty(huaweiPushDeeplinkModel.getDeepLinkModel().getMessageType()) ? huaweiPushDeeplinkModel.getDeepLinkModel().getMessageType() : "Null";
                String onesourceId = huaweiPushDeeplinkModel.getDeepLinkModel().getOnesourceId();
                String webUrl = huaweiPushDeeplinkModel.getDeepLinkModel().getWebUrl();
                String hybridUrl = huaweiPushDeeplinkModel.getDeepLinkModel().getHybridUrl();
                String deeplinkUrl = huaweiPushDeeplinkModel.getDeepLinkModel().getDeeplinkUrl();
                if (!TextUtils.isEmpty(webUrl)) {
                    DeeplinkUtil.handleWebUrlFlow(this, webUrl);
                } else if (TextUtils.isEmpty(hybridUrl)) {
                    if (TextUtils.isEmpty(deeplinkUrl)) {
                        deeplinkUrl = getString(R.string.deeplink_shdr_scheme) + "://";
                    }
                    data = Uri.parse(deeplinkUrl);
                } else {
                    data = Uri.parse(getString(R.string.deeplink_shdr_scheme) + "://hybrid");
                }
                String content = huaweiPushDeeplinkModel.getContent();
                String str = huaweiPushDeeplinkModel.getHuaweiMessageId() + "";
                int romType = huaweiPushDeeplinkModel.getRomType();
                DeeplinkAnalyticsHelper.trackPushOpenAction(this.analyticsHelper, content, messageType, str, onesourceId);
                HuaweiReportListener huaweiReportListener = this.huaweiReportListener;
                if (huaweiReportListener != null) {
                    huaweiReportListener.reportHuaweiPushClickCountToJPush(str, romType);
                }
                if (data.toString().contains("web-url")) {
                    finish();
                    return;
                }
            }
            intent.setData(data);
            String string = SharedPreferenceUtility.getString(this, "alert.message", "");
            if (!TextUtils.isEmpty(string)) {
                DeeplinkAnalyticsHelper.trackPushOpenAction(this.analyticsHelper, string, SharedPreferenceUtility.getString(this, "message.type", ""), SharedPreferenceUtility.getString(this, DeeplinkAnalyticsHelper.MESSAGE_ID, ""), SharedPreferenceUtility.getString(this, "onesourceid", ""));
            }
            startActivity(intent);
            finish();
        }
    }

    private String getShareRouterCode(Uri uri) {
        return (uri == null || !uri.toString().contains(ROUTER_CODE_PREFIX)) ? "" : uri.getQueryParameter("code");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleDeepLinkDelegate() {
        Uri data = getIntent().getData();
        if (checkUriContainsDynamicType(data)) {
            getIntent().setData(removeDeepLinkName(data));
        }
        setIntent(getIntent().putExtra(JPushConstant.KEY_DEEPLINK_TIMESTAMP, new Date().getTime()).putExtra(JPushConstant.IS_DEEP_LINK, true));
        this.deepLinkDelegate.handle(this);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleDeeplink() {
        if (isTaskRoot()) {
            AppLinkUtils.launchMainActivity(this, getIntent().getDataString());
            finish();
            return;
        }
        Uri data = getIntent().getData();
        String shareRouterCode = getShareRouterCode(data);
        if (TextUtils.isEmpty(shareRouterCode)) {
            dispatchDeeplinkDirectly(data);
        } else {
            this.shareServiceManager.callShareRouterCodeService(shareRouterCode);
        }
        trackDeeplinkEvent(data);
    }

    private boolean isWeChatMiniProgram(Uri uri) {
        return uri.toString().contains(WX_MIN_PROGRAM_TYPE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean needThroughEntryPointActivity() {
        Bundle extras = getIntent().getExtras();
        return extras != null && (extras.getSerializable(JPushConstant.DEEPLINK_MODEL) instanceof PushDeepLinkModel) && ((PushDeepLinkModel) extras.getSerializable(JPushConstant.DEEPLINK_MODEL)).isThroughEntryPoint();
    }

    private Uri removeDeepLinkName(Uri uri) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&deeplink_name=");
        if (iIndexOf != -1) {
            string = string.substring(0, iIndexOf);
        }
        return Uri.parse(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showTncPopupDialog(final Uri uri) {
        TncDialog.showTncPopupDialogUtil(this, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
                DeepLinkDispatcherActivity.this.finish();
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                DeepLinkDispatcherActivity.this.dispatchDeeplinkDirectly(uri);
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public final void onLinkClick(String str) {
                DeepLinkDispatcherActivity.$r8$lambda$oZhb4L8QiCztWAnxf1rrfOfUT_U(this.f$0, str);
            }
        }, null);
    }

    private void trackDeeplinkEvent(Uri uri) {
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter(AppLinkAnalyticsConstants.PROPERTY_DEEPLINK_NAME);
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        this.analyticsHelper.trackEvent(AppLinkAnalyticsConstants.EVENT_APP_DEEPLINK_LAUNCH, Maps.immutableEntry(AppLinkAnalyticsConstants.PROPERTY_DEEPLINK_NAME, queryParameter));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        overridePendingTransition(0, 0);
        super/*android.app.Activity*/.finish();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.navigator.navigateTo(navigationEntry);
        finish();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        JniLib0.cV(DeepLinkDispatcherActivity.class, this, bundle, 52);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super/*android.app.Activity*/.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onShareRouterCodeResponseEvent(ShareServiceManager.ShareRouterCodeResponseEvent shareRouterCodeResponseEvent) {
        if (shareRouterCodeResponseEvent == null || shareRouterCodeResponseEvent.getPayload() == null || TextUtils.isEmpty(shareRouterCodeResponseEvent.getPayload().getData())) {
            finish();
            return;
        }
        Uri uri = Uri.parse(shareRouterCodeResponseEvent.getPayload().getData());
        getIntent().setData(uri);
        dispatchDeeplinkDirectly(uri);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void setScreenOrientation() {
        setRequestedOrientation(3);
    }
}
