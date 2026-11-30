package com.baidu.mapsdkplatform.comapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.g;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends BroadcastReceiver {
    public static final String a = "d";

    public void a(Context context) {
        String currentNetMode = NetworkUtil.getCurrentNetMode(context);
        String strF = g.f();
        if (strF == null) {
            g.a(currentNetMode);
        } else {
            if (strF.equals(currentNetMode)) {
                return;
            }
            g.a(currentNetMode);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a(context);
        NetworkUtil.updateNetworkProxy(context);
    }
}
