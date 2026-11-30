package com.disney.wdpro.support.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/util/NetworkChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "lastNetwork", "", "getLastNetwork", "()Ljava/lang/String;", "setLastNetwork", "(Ljava/lang/String;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkChangeReceiver extends BroadcastReceiver {
    public static final String KEY_IP_ADDRESS = "key_ip_address";
    private String lastNetwork = "";

    public final String getLastNetwork() {
        return this.lastNetwork;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return;
            }
            String networkConnectState = NetworkStateUtils.INSTANCE.getNetworkConnectState(context);
            if (StringsKt.equals(this.lastNetwork, networkConnectState, true)) {
                return;
            }
            this.lastNetwork = networkConnectState;
            if (Intrinsics.areEqual(networkConnectState, NetworkStateUtils.WIFI)) {
                if (!SharedPreferenceUtility.getBoolean(context, Utils.PRIVACY_POLICY, false)) {
                    SharedPreferenceUtility.putString(context, KEY_IP_ADDRESS, "");
                    return;
                }
                Object systemService2 = context.getSystemService(NetworkStateUtils.WIFI);
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                SharedPreferenceUtility.putString(context, KEY_IP_ADDRESS, Formatter.formatIpAddress(((WifiManager) systemService2).getConnectionInfo().getIpAddress()));
                return;
            }
            if (Intrinsics.areEqual(networkConnectState, "mobile")) {
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
                    while (networkInterfaces.hasMoreElements()) {
                        NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                        Intrinsics.checkNotNullExpressionValue(networkInterfaceNextElement, "nextElement(...)");
                        Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                        Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            Intrinsics.checkNotNullExpressionValue(inetAddressNextElement, "nextElement(...)");
                            InetAddress inetAddress = inetAddressNextElement;
                            if (inetAddress.isSiteLocalAddress()) {
                                String hostAddress = inetAddress.getHostAddress();
                                Intrinsics.checkNotNull(hostAddress, "null cannot be cast to non-null type kotlin.String");
                                SharedPreferenceUtility.putString(context, KEY_IP_ADDRESS, hostAddress);
                            }
                        }
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                }
            }
        }
    }

    public final void setLastNetwork(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastNetwork = str;
    }
}
