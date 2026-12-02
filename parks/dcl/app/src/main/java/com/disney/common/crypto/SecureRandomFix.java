package com.disney.common.crypto;

import android.security.KeyChainException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class SecureRandomFix {
    private boolean mFixApplied;

    private void tryApplyOpenSSLFix() {
    }

    private static void tryInstallLinuxPRNGSecureRandom() throws SecurityException {
    }

    public synchronized void tryApplyFixes() throws KeyChainException {
        if (this.mFixApplied) {
            return;
        }
        try {
            tryApplyOpenSSLFix();
            tryInstallLinuxPRNGSecureRandom();
            this.mFixApplied = true;
        } catch (Throwable unused) {
            throw new KeyChainException("Random number generated");
        }
    }
}
