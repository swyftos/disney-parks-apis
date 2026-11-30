package com.disney.wdpro.shdr.deeplink;

import android.os.Bundle;
import com.disney.wdpro.commons.BaseActivity;
import com.fort.andjni.JniLib0;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AppLinkDispatcherActivity extends BaseActivity {

    @Inject
    public AppLinkApiImpl smsAppLinkApiImpl;

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        overridePendingTransition(0, 0);
        super/*android.app.Activity*/.finish();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(AppLinkDispatcherActivity.class, this, bundle, 51);
    }
}
