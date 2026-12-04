package com.facebook.common.disk;

import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface DiskTrimmable {
    void trimToMinimum();

    void trimToNothing();
}
