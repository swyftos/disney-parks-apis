package com.microblink.blinkcard.hardware.accelerometer;

import com.microblink.blinkcard.secured.llllIlllIl;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface ShakeCallback {
    public static final ShakeCallback EMPTY = new llllIlllIl();

    void onShakingStarted();

    void onShakingStopped();
}
