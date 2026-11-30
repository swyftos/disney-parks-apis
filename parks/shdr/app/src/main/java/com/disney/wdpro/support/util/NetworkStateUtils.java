package com.disney.wdpro.support.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import java.net.InetAddress;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/util/NetworkStateUtils;", "", "<init>", "()V", "NO_CONNECTED", "", "WIFI", "MOBILE", HybridActionConstants.ACTION_NETWORK_CONNECT_STATE, "context", "Landroid/content/Context;", "checkNetworkAvailable", "", "checkNetworkAvailableByPingURL", "getIpAddress", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkStateUtils {
    public static final NetworkStateUtils INSTANCE = new NetworkStateUtils();
    public static final String MOBILE = "mobile";
    private static final String NO_CONNECTED = "noconnected";
    public static final String WIFI = "wifi";

    private NetworkStateUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkNetworkAvailableByPingURL$lambda$0(Ref$BooleanRef ref$BooleanRef, CountDownLatch countDownLatch) {
        try {
            ref$BooleanRef.element = InetAddress.getByName("www.shanghaidisneyresort.com").isReachable(3000);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            countDownLatch.countDown();
        }
    }

    public final boolean checkNetworkAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !Intrinsics.areEqual(NO_CONNECTED, getNetworkConnectState(context));
    }

    public final boolean checkNetworkAvailableByPingURL() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        new Thread(new Runnable() { // from class: com.disney.wdpro.support.util.NetworkStateUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NetworkStateUtils.checkNetworkAvailableByPingURL$lambda$0(ref$BooleanRef, countDownLatch);
            }
        }).start();
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return ref$BooleanRef.element;
    }

    public final String getIpAddress(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = SharedPreferenceUtility.getString(context, NetworkChangeReceiver.KEY_IP_ADDRESS, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getNetworkConnectState(Context context) {
        NetworkInfo.State state;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return NO_CONNECTED;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo == null || (state = networkInfo.getState()) == null) {
            return "mobile";
        }
        return (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING) ? WIFI : "mobile";
    }
}
