package s;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f21513b;

    c(int i6, CharSequence charSequence) {
        this.f21512a = i6;
        this.f21513b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f21513b);
        String strA2 = a(charSequence);
        if (strA == null && strA2 == null) {
            return true;
        }
        return strA != null && strA.equals(strA2);
    }

    int b() {
        return this.f21512a;
    }

    CharSequence c() {
        return this.f21513b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f21512a == cVar.f21512a && d(cVar.f21513b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21512a), a(this.f21513b)});
    }
}
