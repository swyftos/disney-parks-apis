package com.facebook.common.time;

import com.facebook.infer.annotation.Nullsafe;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
@ThreadSafe
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface Clock {
    public static final long MAX_TIME = Long.MAX_VALUE;

    long now();
}
