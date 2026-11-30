package r7;

import com.google.common.base.p;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import x5.t;
import x5.u;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements u.a {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final int f;

    public b(int i, String str, String str2, String str3, boolean z, int i2) {
        p.d(i2 == -1 || i2 > 0);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b d(Map<String, List<String>> map) {
        boolean z;
        int i;
        String str;
        String str2;
        boolean zEquals;
        int i2;
        List<String> list = map.get("icy-br");
        boolean z2 = true;
        int i3 = -1;
        if (list != null) {
            String str3 = list.get(0);
            try {
                i2 = Integer.parseInt(str3) * 1000;
                if (i2 > 0) {
                    z = true;
                } else {
                    try {
                        v.h("IcyHeaders", "Invalid bitrate: " + str3);
                        z = false;
                        i2 = -1;
                    } catch (NumberFormatException unused) {
                        v.h("IcyHeaders", "Invalid bitrate header: " + str3);
                        z = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i2 = -1;
            }
            i = i2;
        } else {
            z = false;
            i = -1;
        }
        List<String> list2 = map.get("icy-genre");
        u.a aVar = null;
        if (list2 != null) {
            aVar = (String) list2.get(0);
            z = true;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str = list3.get(0);
            z = true;
        } else {
            str = aVar;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str2 = list4.get(0);
            z = true;
        } else {
            str2 = aVar;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str4 = list6.get(0);
            try {
                int i4 = Integer.parseInt(str4);
                if (i4 > 0) {
                    i3 = i4;
                } else {
                    try {
                        v.h("IcyHeaders", "Invalid metadata interval: " + str4);
                        z2 = z;
                    } catch (NumberFormatException unused3) {
                        i3 = i4;
                        v.h("IcyHeaders", "Invalid metadata interval: " + str4);
                    }
                }
                z = z2;
            } catch (NumberFormatException unused4) {
            }
        }
        return z ? new b(i, aVar, str, str2, zEquals, i3) : null;
    }

    public void c(t.b bVar) {
        String str = this.c;
        if (str != null) {
            bVar.n0(str);
        }
        String str2 = this.b;
        if (str2 != null) {
            bVar.d0(str2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.a == bVar.a && Objects.equals(this.b, bVar.b) && Objects.equals(this.c, bVar.c) && Objects.equals(this.d, bVar.d) && this.e == bVar.e && this.f == bVar.f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (527 + this.a) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.e ? 1 : 0)) * 31) + this.f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.c + "\", genre=\"" + this.b + "\", bitrate=" + this.a + ", metadataInterval=" + this.f;
    }
}
