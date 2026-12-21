package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.fragments.TroubleshootingQrFragment;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: TroubleshootingQrActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/TroubleshootingQrActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TroubleshootingQrActivity extends DclActivity {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyGrayStackSystemBars();
        updateTitle(getString(R.string.troubleshooting_qr_screen_title));
        Bundle extras = getIntent().getExtras();
        addFragment(TroubleshootingQrFragment.INSTANCE.newInstance(extras != null ? extras.getBoolean("troubleshootingQrFragmentIsInVoyage", false) : false));
    }
}
