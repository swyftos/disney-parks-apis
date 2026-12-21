package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.PermissionPinsFragment;
import com.go.disney.disneycruise.app.DclActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionPinsActivity extends DclActivity {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyWhiteStatusBar();
        updateTitle(getString(R$string.minor_activation_title));
        addFragment(PermissionPinsFragment.newInstance());
    }
}
