package androidx.core.app;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
public class DialogCompat {
    public static View requireViewById(Dialog dialog, int i) {
        return (View) Api28Impl.requireViewById(dialog, i);
    }

    static class Api28Impl {
        static Object requireViewById(Dialog dialog, int i) {
            return dialog.requireViewById(i);
        }
    }
}
