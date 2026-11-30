package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.fragments.MyAccountFragment;
import com.go.disney.disneycruise.app.DclActivity;

/* JADX INFO: loaded from: classes3.dex */
public class MyAccountActivity extends DclActivity {
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addFragment(new MyAccountFragment());
    }
}
