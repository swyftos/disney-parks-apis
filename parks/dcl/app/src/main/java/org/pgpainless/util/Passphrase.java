package org.pgpainless.util;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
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
                    Arrays.fill(cArr, SafeJsonPrimitive.NULL_CHAR);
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
