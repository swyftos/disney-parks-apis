package f6;

import android.text.TextUtils;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d {
    public final String a;
    public final androidx.media3.common.a b;
    public final androidx.media3.common.a c;
    public final int d;
    public final int e;

    public d(String str, androidx.media3.common.a aVar, androidx.media3.common.a aVar2, int i, int i2) {
        com.google.common.base.p.d(i == 0 || i2 == 0);
        com.google.common.base.p.d(true ^ TextUtils.isEmpty(str));
        this.a = str;
        this.b = (androidx.media3.common.a) com.google.common.base.p.s(aVar);
        this.c = (androidx.media3.common.a) com.google.common.base.p.s(aVar2);
        this.d = i;
        this.e = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.d == dVar.d && this.e == dVar.e && this.a.equals(dVar.a) && this.b.equals(dVar.b) && this.c.equals(dVar.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.d) * 31) + this.e) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}
