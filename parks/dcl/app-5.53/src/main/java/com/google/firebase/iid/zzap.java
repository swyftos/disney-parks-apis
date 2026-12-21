package com.google.firebase.iid;

import android.os.Bundle;
import com.twilio.voice.EventKeys;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class zzap extends zzan<Bundle> {
    zzap(int i, int i2, Bundle bundle) {
        super(i, 1, bundle);
    }

    @Override // com.google.firebase.iid.zzan
    final boolean zza() {
        return false;
    }

    @Override // com.google.firebase.iid.zzan
    final void zza(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(EventKeys.DATA);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        zza(bundle2);
    }
}
