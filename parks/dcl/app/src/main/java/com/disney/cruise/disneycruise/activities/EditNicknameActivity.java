package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.EditNicknameFragment;
import com.go.disney.disneycruise.app.DclActivity;

/* JADX INFO: loaded from: classes3.dex */
public class EditNicknameActivity extends DclActivity {
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupHeader(getString(R$string.my_account_edit_nickname_title));
        addFragment(EditNicknameFragment.newInstance());
    }
}
