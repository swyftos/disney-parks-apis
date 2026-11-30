package s;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f21439b;

    c(int i6, CharSequence charSequence) {
        this.f21438a = i6;
        this.f21439b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f21439b);
        String strA2 = a(charSequence);
        if (strA == null && strA2 == null) {
            return true;
        }
        return strA != null && strA.equals(strA2);
    }

    int b() {
        return this.f21438a;
    }

    CharSequence c() {
        return this.f21439b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f21438a == cVar.f21438a && d(cVar.f21439b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21438a), a(this.f21439b)});
    }
}
