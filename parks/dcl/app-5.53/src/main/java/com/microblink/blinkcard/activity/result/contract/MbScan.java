package com.microblink.blinkcard.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import com.microblink.blinkcard.activity.result.ResultStatus;
import com.microblink.blinkcard.activity.result.ScanResult;
import com.microblink.blinkcard.uisettings.UISettings;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class MbScan extends ActivityResultContract<UISettings, ScanResult> {
    public static final String EXTRA_SCAN_EXCEPTION = "com.microblink.blinkcard.scanexception";

    public Intent createIntent(Context context, UISettings uISettings) {
        Intent intent = new Intent(context, uISettings.getTargetActivity());
        uISettings.saveToIntent(intent);
        return intent;
    }

    /* JADX INFO: renamed from: parseResult, reason: merged with bridge method [inline-methods] */
    public ScanResult m1008parseResult(int i, Intent intent) {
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
