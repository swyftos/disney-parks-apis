package p6;

import android.net.Uri;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h6.n0;

/* JADX INFO: loaded from: classes13.dex */
public final class i {
    public final long a;
    public final long b;
    private final String c;
    private int d;

    public i(String str, long j, long j2) {
        this.c = str == null ? ResidentOffersDataFactory.EMPTY_STRING : str;
        this.a = j;
        this.b = j2;
    }

    public i a(i iVar, String str) {
        String strC = c(str);
        i iVar2 = null;
        if (iVar != null && strC.equals(iVar.c(str))) {
            long j = this.b;
            if (j != -1) {
                long j2 = this.a;
                if (j2 + j == iVar.a) {
                    long j3 = iVar.b;
                    return new i(strC, j2, j3 != -1 ? j + j3 : -1L);
                }
            }
            long j4 = iVar.b;
            if (j4 != -1) {
                long j5 = iVar.a;
                if (j5 + j4 == this.a) {
                    iVar2 = new i(strC, j5, j != -1 ? j4 + j : -1L);
                }
            }
        }
        return iVar2;
    }

    public Uri b(String str) {
        return n0.g(str, this.c);
    }

    public String c(String str) {
        return n0.f(str, this.c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.a == iVar.a && this.b == iVar.b && this.c.equals(iVar.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c.hashCode();
        }
        return this.d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.c + ", start=" + this.a + ", length=" + this.b + ")";
    }
}
