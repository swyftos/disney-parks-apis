package expo.modules.core.interfaces;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface ActivityEventListener {
    void onActivityResult(Activity activity, int i, int i2, @Nullable Intent intent);

    void onNewIntent(Intent intent);
}
