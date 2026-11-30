package androidx.core.view.autofill;

import android.view.autofill.AutofillId;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class AutofillIdCompat {
    private final Object mWrappedObj;

    private AutofillIdCompat(AutofillId r1) {
        this.mWrappedObj = r1;
    }

    public static AutofillIdCompat toAutofillIdCompat(AutofillId r1) {
        return new AutofillIdCompat(r1);
    }

    public AutofillId toAutofillId() {
        return (AutofillId) this.mWrappedObj;
    }
}
