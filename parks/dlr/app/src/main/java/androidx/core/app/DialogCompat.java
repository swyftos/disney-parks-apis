package androidx.core.app;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class DialogCompat {

    static class Api28Impl {
        private Api28Impl() {
        }

        static <T> T requireViewById(Dialog dialog, int i6) {
            return (T) dialog.requireViewById(i6);
        }
    }

    private DialogCompat() {
    }

    public static View requireViewById(Dialog dialog, int i6) {
        return (View) Api28Impl.requireViewById(dialog, i6);
    }
}
