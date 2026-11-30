package com.snap.camerakit.internal;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ec5 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setLenient(false);
        simpleDateFormat.setTimeZone(bf3.d);
        return simpleDateFormat;
    }
}
