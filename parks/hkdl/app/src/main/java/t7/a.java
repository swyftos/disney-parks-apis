package t7;

import com.google.common.primitives.i;
import x5.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Deprecated
public class a implements u.a {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public a(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + i.c(this.a)) * 31) + i.c(this.b)) * 31) + i.c(this.c)) * 31) + i.c(this.d)) * 31) + i.c(this.e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
