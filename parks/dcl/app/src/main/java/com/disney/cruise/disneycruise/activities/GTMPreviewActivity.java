package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.DclApplication;
import com.google.android.gms.tagmanager.PreviewActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class GTMPreviewActivity extends PreviewActivity {
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        DclApplication.getInstance().clearPreferences();
        getApplication().getDclOnBoardCommonsComponent().provideRemoteGtmKeysRepeatingStore().setAppLaunchedFromContainerPreviewLink(true);
        super.onCreate(savedInstanceState);
    }
}
