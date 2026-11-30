package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.PermissionPinsFragment;
import com.go.disney.disneycruise.app.DclActivity;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionPinsActivity extends DclActivity {
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        updateTitle(getString(R$string.minor_activation_title));
        addFragment(PermissionPinsFragment.newInstance());
    }
}
