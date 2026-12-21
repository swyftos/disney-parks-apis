package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.EditNicknameFragment;
import com.go.disney.disneycruise.app.DclActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EditNicknameActivity extends DclActivity {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyGrayStackSystemBars();
        setupHeader(getString(R$string.my_account_edit_nickname_title));
        addFragment(EditNicknameFragment.newInstance());
    }
}
