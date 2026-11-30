package com.disney.wdpro.flutter.commons.channels;

import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.commons.services.TabBarVisibilityService;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/flutter/commons/channels/TabBarVisibilityMethodChannel;", "Lcom/disney/wdpro/flutter/commons/channels/MethodChannelHandler;", "tabBarVisibilityService", "Lcom/disney/wdpro/flutter/commons/services/TabBarVisibilityService;", "<init>", "(Lcom/disney/wdpro/flutter/commons/services/TabBarVisibilityService;)V", "channelName", "", "getChannelName", "()Ljava/lang/String;", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", UXProxyConstants.Telemetry.RESULT_KEY, "Lio/flutter/plugin/common/MethodChannel$Result;", TabBarVisibilityMethodChannel.METHOD_SET_HAS_MODAL, "dispose", "Companion", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabBarVisibilityMethodChannel implements MethodChannelHandler {
    public static final String CHANNEL_NAME = "com.disney.parkApps.tabBarVisibility";
    private static final String METHOD_SET_HAS_MODAL = "setHasModal";
    private static final String PARAM_HAS_MODAL = "hasModal";
    private static final String TAG = "TabBarVisibilityChannel";
    private final String channelName;
    private final TabBarVisibilityService tabBarVisibilityService;

    @Inject
    public TabBarVisibilityMethodChannel(TabBarVisibilityService tabBarVisibilityService) {
        Intrinsics.checkNotNullParameter(tabBarVisibilityService, "tabBarVisibilityService");
        this.tabBarVisibilityService = tabBarVisibilityService;
        this.channelName = CHANNEL_NAME;
    }

    private final void setHasModal(MethodCall call, MethodChannel.Result result) {
        try {
            Boolean bool = (Boolean) call.argument(PARAM_HAS_MODAL);
            if (bool == null) {
                result.error("MISSING_PARAMETER", "Required parameter 'hasModal' is missing", (Object) null);
                return;
            }
            boolean z = !bool.booleanValue();
            StringBuilder sb = new StringBuilder();
            sb.append("setHasModal: hasModal=");
            sb.append(bool);
            sb.append(", shouldShowBottomBar=");
            sb.append(z);
            this.tabBarVisibilityService.setBottomBarVisible(z);
            result.success((Object) null);
        } catch (Exception e) {
            result.error(InternalSDKError.ErrorCodeNames.ERROR, "Failed to set bottom bar visibility: " + e.getMessage(), (Object) null);
        }
    }

    @Override // com.disney.wdpro.flutter.commons.channels.MethodChannelHandler
    public void dispose() {
    }

    @Override // com.disney.wdpro.flutter.commons.channels.MethodChannelHandler
    public String getChannelName() {
        return this.channelName;
    }

    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        StringBuilder sb = new StringBuilder();
        sb.append("onMethodCall: method=");
        sb.append(str);
        if (Intrinsics.areEqual(call.method, METHOD_SET_HAS_MODAL)) {
            setHasModal(call, result);
            return;
        }
        String str2 = call.method;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Method not implemented: ");
        sb2.append(str2);
        result.notImplemented();
    }
}
