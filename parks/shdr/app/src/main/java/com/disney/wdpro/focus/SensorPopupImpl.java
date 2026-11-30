package com.disney.wdpro.focus;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.focus.manager.AppStateManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.popup.CampaignListener;
import com.disney.wdpro.popup.model.CampaignInfo;
import com.disney.wdpro.popup.util.ParamParserUtil;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.sf.core.SFConfigOptions;
import com.sensorsdata.sf.core.SFContextManger;
import com.sensorsdata.sf.core.SensorsFocusAPI;
import com.sensorsdata.sf.core.entity.CampaignCallback;
import com.sensorsdata.sf.core.entity.SFCampaign;
import com.sensorsdata.sf.ui.listener.SensorsFocusCampaignListener;
import com.sensorsdata.sf.ui.view.SensorsFocusActionModel;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SensorPopupImpl implements IPopup {
    private static final String TAG;
    private ICampaignListener campaignListener = new CampaignListener();
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return SensorPopupImpl.TAG;
        }
    }

    static {
        String simpleName = Companion.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLoginSuccess$lambda$0(CampaignCallback.SFCampaignResponse sFCampaignResponse) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLogoutSuccess$lambda$1(CampaignCallback.SFCampaignResponse sFCampaignResponse) {
    }

    public final ICampaignListener getCampaignListener() {
        return this.campaignListener;
    }

    @Override // com.disney.wdpro.focus.IPopup
    public void initSDK(Context context, final PopupConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        SALog.setEnableLog(true);
        SALog.setDisableSDK(false);
        if (config.isDebug()) {
            String serverUrl = config.getServerUrl();
            StringBuilder sb = new StringBuilder();
            sb.append("Sensor Focus sdk init:");
            sb.append(serverUrl);
            sb.append(" ");
        }
        SFConfigOptions delayPopupActivity = new SFConfigOptions(config.getServerUrl()).setCampaignListener(new SensorsFocusCampaignListener() { // from class: com.disney.wdpro.focus.SensorPopupImpl$initSDK$sfConfigOptions$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[SFCampaign.Type.values().length];
                    try {
                        iArr[SFCampaign.Type.CUSTOMIZED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[SensorsFocusActionModel.values().length];
                    try {
                        iArr2[SensorsFocusActionModel.OPEN_LINK.ordinal()] = 1;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr2[SensorsFocusActionModel.CUSTOMIZE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            @Override // com.sensorsdata.sf.ui.listener.SensorsFocusCampaignListener
            public boolean campaignShouldStart(SFCampaign sFCampaign) {
                return true;
            }

            @Override // com.sensorsdata.sf.ui.listener.SensorsFocusCampaignListener
            public void onCampaignClick(SFCampaign sFCampaign) {
                ICampaignListener campaignListener;
                Activity topActivity;
                JSONObject extra;
                if (config.isDebug()) {
                    String string = sFCampaign != null ? sFCampaign.toString() : null;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("onCampaignClick:");
                    sb2.append(string);
                }
                if (sFCampaign != null) {
                    SensorPopupImpl sensorPopupImpl = this;
                    SensorsFocusActionModel action = sFCampaign.getAction();
                    int i = action == null ? -1 : WhenMappings.$EnumSwitchMapping$1[action.ordinal()];
                    if (i == 1) {
                        Activity topActivity2 = AppStateManager.INSTANCE.getTopActivity();
                        if (topActivity2 == null || (campaignListener = sensorPopupImpl.getCampaignListener()) == null) {
                            return;
                        }
                        campaignListener.onCampaignClick(topActivity2, sFCampaign.getAction().getValue(), null, null);
                        return;
                    }
                    if (i != 2 || (topActivity = AppStateManager.INSTANCE.getTopActivity()) == null || (extra = sFCampaign.getAction().getExtra()) == null) {
                        return;
                    }
                    try {
                        String string2 = extra.has("deeplink") ? extra.getString("deeplink") : null;
                        String string3 = extra.has("clickEvent") ? extra.getString("clickEvent") : null;
                        Map mapConvertStringToMap = ParamParserUtil.INSTANCE.convertStringToMap(extra.has("clickProperties") ? extra.getString("clickProperties") : null);
                        ICampaignListener campaignListener2 = sensorPopupImpl.getCampaignListener();
                        if (campaignListener2 != null) {
                            campaignListener2.onCampaignClick(topActivity, string2, string3, mapConvertStringToMap);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.sensorsdata.sf.ui.listener.SensorsFocusCampaignListener
            public void onCampaignEnd(SFCampaign sFCampaign) {
            }

            @Override // com.sensorsdata.sf.ui.listener.SensorsFocusCampaignListener
            public void onCampaignFailed(SFCampaign sFCampaign, int i, String str) {
                if (config.isDebug()) {
                    SensorPopupImpl.Companion.getTAG();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("onCampaignFailed ");
                    sb2.append(i);
                    sb2.append(" ");
                    sb2.append(str);
                }
                Activity topActivity = AppStateManager.INSTANCE.getTopActivity();
                if (topActivity != null) {
                    SensorPopupImpl sensorPopupImpl = this;
                    if (sFCampaign != null) {
                        String planId = sFCampaign.getPlanId();
                        String name = sFCampaign.getName();
                        String content = sFCampaign.getContent();
                        SensorsFocusActionModel action = sFCampaign.getAction();
                        CampaignInfo campaignInfo = new CampaignInfo(planId, name, content, action != null ? action.getValue() : null, "no", str + "(" + i + ")");
                        ICampaignListener campaignListener = sensorPopupImpl.getCampaignListener();
                        if (campaignListener != null) {
                            campaignListener.onCampaignFailed(topActivity, campaignInfo);
                        }
                    }
                }
            }

            @Override // com.sensorsdata.sf.ui.listener.SensorsFocusCampaignListener
            public void onCampaignStart(SFCampaign sFCampaign) {
                ICampaignListener campaignListener;
                if (sFCampaign != null) {
                    PopupConfig popupConfig = config;
                    SensorPopupImpl sensorPopupImpl = this;
                    SFCampaign.Type type = sFCampaign.getType();
                    if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
                        String planId = sFCampaign.getPlanId();
                        String name = sFCampaign.getName();
                        String content = sFCampaign.getContent();
                        SensorsFocusActionModel action = sFCampaign.getAction();
                        CampaignInfo campaignInfo = new CampaignInfo(planId, name, content, action != null ? action.getValue() : null, null, null, 48, null);
                        Activity topActivity = AppStateManager.INSTANCE.getTopActivity();
                        if (topActivity != null && (campaignListener = sensorPopupImpl.getCampaignListener()) != null) {
                            campaignListener.onCampaignStart(topActivity, campaignInfo);
                        }
                    }
                    if (popupConfig.isDebug()) {
                        SensorPopupImpl.Companion.getTAG();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("onCampaignStart ");
                        sb2.append(sFCampaign);
                    }
                }
            }
        }).setDelayPopupActivity(config.getIgnoreClasses());
        if ((context instanceof Activity) && SFContextManger.getInstance().getSFConfigOptions() == null) {
            ComponentCallbacks2 application = ((Activity) context).getApplication();
            if (application instanceof CommonsComponentProvider) {
                try {
                    StickyEventBus stickyEventBus = ((CommonsComponentProvider) application).getCommonsComponent().getStickyEventBus();
                    if (stickyEventBus != null) {
                        stickyEventBus.register(this);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        SFConfigOptions sFConfigOptions = SFContextManger.getInstance().getSFConfigOptions();
        if (sFConfigOptions != null) {
            sFConfigOptions.enablePopup(false);
        }
        SensorsFocusAPI.startWithConfigOptions(context, delayPopupActivity);
    }

    @Subscribe
    public final void onLoginSuccess(HybridWebViewManager.HandleLoginResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SensorsFocusAPI.sharedInstance().fetchCampaigns(new CampaignCallback() { // from class: com.disney.wdpro.focus.SensorPopupImpl$$ExternalSyntheticLambda1
            @Override // com.sensorsdata.sf.core.entity.CampaignCallback
            public final void onCompletion(CampaignCallback.SFCampaignResponse sFCampaignResponse) {
                SensorPopupImpl.onLoginSuccess$lambda$0(sFCampaignResponse);
            }
        });
    }

    @Subscribe
    public final void onLogoutSuccess(HybridWebViewManager.HandleLogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SensorsFocusAPI.sharedInstance().fetchCampaigns(new CampaignCallback() { // from class: com.disney.wdpro.focus.SensorPopupImpl$$ExternalSyntheticLambda0
            @Override // com.sensorsdata.sf.core.entity.CampaignCallback
            public final void onCompletion(CampaignCallback.SFCampaignResponse sFCampaignResponse) {
                SensorPopupImpl.onLogoutSuccess$lambda$1(sFCampaignResponse);
            }
        });
    }
}
