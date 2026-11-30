package com.go.disney.disneycruise.util;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkConnectivityLiveData extends LiveData<Boolean> {
    private final Application application;
    private final NetworkConnectionHelper connectionHelper;
    private final BroadcastReceiver connectivityReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.util.NetworkConnectivityLiveData.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                if (!NetworkConnectivityLiveData.this.isConnected()) {
                    NetworkConnectivityLiveData.this.setValue(Boolean.FALSE);
                } else {
                    if (NetworkConnectivityLiveData.this.wasConnected && isInitialStickyBroadcast()) {
                        return;
                    }
                    NetworkConnectivityLiveData.this.setValue(Boolean.TRUE);
                }
            }
        }
    };
    private boolean wasConnected = true;

    @Inject
    public NetworkConnectivityLiveData(Application application, NetworkConnectionHelper networkConnectionHelper) {
        this.application = application;
        this.connectionHelper = networkConnectionHelper;
    }

    public boolean isConnected() {
        return this.connectionHelper.isConnectedToAnyNetwork();
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        super.onActive();
        this.application.registerReceiver(this.connectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // androidx.lifecycle.LiveData
    protected void onInactive() {
        this.wasConnected = isConnected();
        this.application.unregisterReceiver(this.connectivityReceiver);
        super.onInactive();
    }
}
