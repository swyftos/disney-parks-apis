package com.go.disney.disneycruise.onboard.eservices.ui;

import android.os.Bundle;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceTakeoverActivity extends DclOnBoardActivity {
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setLightStatusBarMode();
        addFragment(new RoomServiceTakeoverFragment());
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        ((RoomServiceTakeoverFragment) getSupportFragmentManager().findFragmentById(R$id.fragment_container)).setInfoAcknowledged(EservicesMetricsAnalytics.EVENT_NAME_DISMISS);
        super.onDismissButtonPressed();
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onBackPressed() {
        ((RoomServiceTakeoverFragment) getSupportFragmentManager().findFragmentById(R$id.fragment_container)).setInfoAcknowledged(EservicesMetricsAnalytics.EVENT_NAME_OKAY);
        finish();
    }
}
