package com.google.android.gms.internal.vision;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzat extends ContentObserver {
    zzat(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzaq.zze.set(true);
    }
}
