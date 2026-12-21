package com.microblink.blinkcard.uisettings;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class ActivityRunner {
    public static final String EXTRA_SCAN_EXCEPTION = "com.microblink.blinkcard.scanexception";

    public static void startActivityForResult(Activity activity, int i, UISettings uISettings) {
        Intent intent = new Intent(activity, uISettings.getTargetActivity());
        uISettings.saveToIntent(intent);
        activity.startActivityForResult(intent, i);
    }

    public static void startActivityForResult(Fragment fragment, int i, UISettings uISettings) {
        Intent intent = new Intent(fragment.getActivity(), uISettings.getTargetActivity());
        uISettings.saveToIntent(intent);
        fragment.startActivityForResult(intent, i);
    }

    public static void startActivityForResult(androidx.fragment.app.Fragment fragment, int i, UISettings uISettings) {
        Intent intent = new Intent((Context) fragment.getActivity(), uISettings.getTargetActivity());
        uISettings.saveToIntent(intent);
        fragment.startActivityForResult(intent, i);
    }
}
