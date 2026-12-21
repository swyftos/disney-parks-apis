package org.pgpainless.util;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Passphrase {
    private final char[] chars;
    private final Object lock = new Object();
    private boolean valid = true;

    public Passphrase(char[] cArr) {
        this.chars = cArr;
    }

    public void clear() {
        synchronized (this.lock) {
            try {
                char[] cArr = this.chars;
                if (cArr != null) {
                    Arrays.fill(cArr, ' ');
                }
                this.valid = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public char[] getChars() {
        synchronized (this.lock) {
            try {
                if (!this.valid) {
                    throw new IllegalStateException("Passphrase has been cleared.");
                }
                char[] cArr = this.chars;
                if (cArr == null) {
                    return null;
                }
                char[] cArr2 = new char[cArr.length];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                return cArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
