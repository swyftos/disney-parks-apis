package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: compiled from: BiometricErrorData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f7200b;

    c(int i5, CharSequence charSequence) {
        this.f7199a = i5;
        this.f7200b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f7200b);
        String strA2 = a(charSequence);
        if (strA == null && strA2 == null) {
            return true;
        }
        return strA != null && strA.equals(strA2);
    }

    int b() {
        return this.f7199a;
    }

    CharSequence c() {
        return this.f7200b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f7199a == cVar.f7199a && d(cVar.f7200b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7199a), a(this.f7200b)});
    }
}
