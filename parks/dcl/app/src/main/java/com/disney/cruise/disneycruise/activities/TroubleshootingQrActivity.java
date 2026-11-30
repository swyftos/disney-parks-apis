package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.fragments.TroubleshootingQrFragment;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: TroubleshootingQrActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/TroubleshootingQrActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TroubleshootingQrActivity extends DclActivity {
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        updateTitle(getString(R$string.troubleshooting_qr_screen_title));
        Bundle extras = getIntent().getExtras();
        addFragment(TroubleshootingQrFragment.INSTANCE.newInstance(extras != null ? extras.getBoolean("troubleshootingQrFragmentIsInVoyage", false) : false));
    }
}
