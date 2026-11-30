package s;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f20842b;

    c(int i6, CharSequence charSequence) {
        this.f20841a = i6;
        this.f20842b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f20842b);
        String strA2 = a(charSequence);
        if (strA == null && strA2 == null) {
            return true;
        }
        return strA != null && strA.equals(strA2);
    }

    int b() {
        return this.f20841a;
    }

    CharSequence c() {
        return this.f20842b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f20841a == cVar.f20841a && d(cVar.f20842b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20841a), a(this.f20842b)});
    }
}
