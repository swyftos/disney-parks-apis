package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: compiled from: BiometricErrorData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f16552b;

    c(int i10, CharSequence charSequence) {
        this.f16551a = i10;
        this.f16552b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f16552b);
        String strA2 = a(charSequence);
        if (strA == null && strA2 == null) {
            return true;
        }
        return strA != null && strA.equals(strA2);
    }

    int b() {
        return this.f16551a;
    }

    CharSequence c() {
        return this.f16552b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f16551a == cVar.f16551a && d(cVar.f16552b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16551a), a(this.f16552b)});
    }
}
