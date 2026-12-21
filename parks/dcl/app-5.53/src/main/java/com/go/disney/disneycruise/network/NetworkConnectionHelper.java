package com.go.disney.disneycruise.network;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.settings.GtmConfig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NetworkConnectionHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/wifi/WifiManager;", "wifiManager", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "<init>", "(Landroid/net/ConnectivityManager;Landroid/net/wifi/WifiManager;Lcom/go/disney/disneycruise/settings/GtmConfig;)V", "Landroid/net/ConnectivityManager;", "Landroid/net/wifi/WifiManager;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "", "isConnectedToWrongShip", "Z", "()Z", "setConnectedToWrongShip", "(Z)V", "isWiFiEnabled", "isConnectedToAnyNetwork", "isConnectedToShipNetwork", "", "getLocalIpAddress", "()Ljava/lang/String;", "localIpAddress", "getMacAddress", OnBoardMetricsAnalyticsConstants.KEY_MAC_ADDRESS, "getSsid", "ssid", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Singleton
@SourceDebugExtension({"SMAP\nNetworkConnectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkConnectionHelper.kt\ncom/go/disney/disneycruise/network/NetworkConnectionHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
public final class NetworkConnectionHelper {
    private final ConnectivityManager connectivityManager;
    private final GtmConfig gtmConfig;
    private boolean isConnectedToWrongShip;
    private final WifiManager wifiManager;
    public static final int $stable = 8;

    @Inject
    public NetworkConnectionHelper(ConnectivityManager connectivityManager, WifiManager wifiManager, GtmConfig gtmConfig) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(wifiManager, "wifiManager");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        this.connectivityManager = connectivityManager;
        this.wifiManager = wifiManager;
        this.gtmConfig = gtmConfig;
    }

    public final boolean isWiFiEnabled() {
        return this.wifiManager.isWifiEnabled();
    }

    public final boolean isConnectedToAnyNetwork() {
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean isConnectedToShipNetwork() {
        if (this.gtmConfig.isForceAtHomeEnabled()) {
            return false;
        }
        if (this.gtmConfig.isShipNetworkRequired()) {
            return isWiFiEnabled() && isConnectedToAnyNetwork() && this.gtmConfig.isConnectedToShipNetwork() && !this.isConnectedToWrongShip;
        }
        return isConnectedToAnyNetwork();
    }

    /* JADX INFO: renamed from: isConnectedToWrongShip, reason: from getter */
    public final boolean getIsConnectedToWrongShip() {
        return this.isConnectedToWrongShip;
    }

    public final void setConnectedToWrongShip(boolean z) {
        this.isConnectedToWrongShip = z;
    }

    public final String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        String hostAddress = ((Inet4Address) inetAddressNextElement).getHostAddress();
                        Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
                        return hostAddress;
                    }
                }
            }
            return "";
        } catch (SocketException e) {
            e.printStackTrace();
            return "";
        }
    }

    public final String getMacAddress() {
        String bssid = this.wifiManager.getConnectionInfo().getBSSID();
        return bssid == null ? "" : bssid;
    }

    public final String getSsid() {
        String ssid = this.wifiManager.getConnectionInfo().getSSID();
        return ssid == null ? "" : ssid;
    }
}
