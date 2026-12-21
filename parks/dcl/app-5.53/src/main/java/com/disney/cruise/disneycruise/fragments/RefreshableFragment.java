package com.disney.cruise.disneycruise.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.go.disney.disneycruise.onboard.app.BaseFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class RefreshableFragment extends BaseFragment {
    private final BroadcastReceiver refreshManagerReceiver = new BroadcastReceiver() { // from class: com.disney.cruise.disneycruise.fragments.RefreshableFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("executionStatus", -1);
            if (intExtra == 0) {
                RefreshableFragment.this.onDataRefreshStarted();
                return;
            }
            if (intExtra == 1) {
                RefreshableFragment.this.hideCurrentErrorBanner();
                RefreshableFragment.this.onDataRefresh();
            } else {
                if (intExtra != 2) {
                    return;
                }
                RefreshableFragment.this.onDataRefreshFailure();
            }
        }
    };
    private final BroadcastReceiver chargingPrivilegesReceiver = new BroadcastReceiver() { // from class: com.disney.cruise.disneycruise.fragments.RefreshableFragment.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("executionStatus", -1);
            if (intExtra == 1) {
                RefreshableFragment.this.onChargingPrivilegesRefresh();
            } else {
                if (intExtra != 2) {
                    return;
                }
                RefreshableFragment.this.onChargingPrivilegesRefreshFailure();
            }
        }
    };

    protected void onChargingPrivilegesRefresh() {
    }

    protected void onChargingPrivilegesRefreshFailure() {
    }

    protected void onDataRefresh() {
    }

    protected void onDataRefreshFailure() {
    }

    protected void onDataRefreshStarted() {
    }

    public void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.refreshManagerReceiver, new IntentFilter("dcl.intent.action.DATA_REFRESH_EXECUTED"));
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.chargingPrivilegesReceiver, new IntentFilter("dcl.intent.action.CHECK_CHARGING_PRIVILEGES_EXECUTED"));
    }

    public void onPause() {
        super.onPause();
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.refreshManagerReceiver);
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.chargingPrivilegesReceiver);
    }
}
