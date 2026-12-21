package com.microblink.blinkcard.intent;

import android.content.Intent;
import android.os.Parcelable;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface MBIntentTransferable extends Parcelable {
    void clearSavedState();

    boolean existsInIntent(Intent intent);

    void loadFromIntent(Intent intent);

    void saveState();

    void saveToIntent(Intent intent);
}
