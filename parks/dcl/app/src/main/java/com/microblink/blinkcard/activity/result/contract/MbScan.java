package com.microblink.blinkcard.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import androidx.p001activity.result.contract.ActivityResultContract;
import com.microblink.blinkcard.activity.result.ResultStatus;
import com.microblink.blinkcard.activity.result.ScanResult;
import com.microblink.blinkcard.uisettings.UISettings;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class MbScan extends ActivityResultContract<UISettings, ScanResult> {
    public static final String EXTRA_SCAN_EXCEPTION = "com.microblink.blinkcard.scanexception";

    @Override // androidx.p001activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, UISettings uISettings) {
        Intent intent = new Intent(context, uISettings.getTargetActivity());
        uISettings.saveToIntent(intent);
        return intent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.p001activity.result.contract.ActivityResultContract
    public ScanResult parseResult(int i, Intent intent) {
        if (intent == null) {
            return new ScanResult(ResultStatus.CANCELLED, null, null);
        }
        if (i == -1) {
            return new ScanResult(ResultStatus.FINISHED, intent, null);
        }
        Throwable th = (Throwable) intent.getSerializableExtra("com.microblink.blinkcard.scanexception");
        return th != null ? new ScanResult(ResultStatus.EXCEPTION, null, th) : new ScanResult(ResultStatus.CANCELLED, null, null);
    }
}
