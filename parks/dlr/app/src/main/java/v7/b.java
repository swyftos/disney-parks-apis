package v7;

import com.google.common.base.c;
import com.google.common.primitives.g;
import e6.t;
import e6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Deprecated
public class b implements u.a {
    public final String a;
    public final String b;

    public b(String str, String str2) {
        this.a = c.h(str);
        this.b = str2;
    }

    @Override // e6.u.a
    public void a(t.b bVar) {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numR = g.r(this.b);
                if (numR != null) {
                    bVar.s0(numR);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numR2 = g.r(this.b);
                if (numR2 != null) {
                    bVar.r0(numR2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numR3 = g.r(this.b);
                if (numR3 != null) {
                    bVar.t0(numR3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.Q(this.b);
                break;
            case "GENRE":
                bVar.d0(this.b);
                break;
            case "TITLE":
                bVar.q0(this.b);
                break;
            case "DESCRIPTION":
                bVar.X(this.b);
                break;
            case "DISCNUMBER":
                Integer numR4 = g.r(this.b);
                if (numR4 != null) {
                    bVar.Y(numR4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.P(this.b);
                break;
            case "ARTIST":
                bVar.R(this.b);
                break;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.a.equals(bVar.a) && this.b.equals(bVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.a.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
