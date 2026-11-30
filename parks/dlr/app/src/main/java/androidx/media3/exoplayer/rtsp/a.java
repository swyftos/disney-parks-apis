package androidx.media3.exoplayer.rtsp;

import com.google.common.collect.x0;
import h6.q0;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class a {
    public final String a;
    public final int b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final String h;
    public final x0<String, String> i;
    public final c j;

    public static final class b {
        private final String a;
        private final int b;
        private final String c;
        private final int d;
        private final HashMap<String, String> e = new HashMap<>();
        private int f = -1;
        private String g;
        private String h;
        private String i;

        public b(String str, int i, String str2, int i2) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = i2;
        }

        private static String k(int i, String str, int i2, int i3) {
            return q0.G("%d %s/%d/%d", Integer.valueOf(i), str, Integer.valueOf(i2), Integer.valueOf(i3));
        }

        private static String l(int i) {
            com.google.common.base.s.d(i < 96);
            if (i == 0) {
                return k(0, "PCMU", 8000, 1);
            }
            if (i == 8) {
                return k(8, "PCMA", 8000, 1);
            }
            if (i == 10) {
                return k(10, "L16", 44100, 2);
            }
            if (i == 11) {
                return k(11, "L16", 44100, 1);
            }
            throw new IllegalStateException("Unsupported static paylod type " + i);
        }

        public b i(String str, String str2) {
            this.e.put(str, str2);
            return this;
        }

        public a j() {
            try {
                return new a(this, x0.e(this.e), this.e.containsKey("rtpmap") ? c.a((String) q0.i(this.e.get("rtpmap"))) : c.a(l(this.d)));
            } catch (e6.w e) {
                throw new IllegalStateException(e);
            }
        }

        public b m(int i) {
            this.f = i;
            return this;
        }

        public b n(String str) {
            this.h = str;
            return this;
        }

        public b o(String str) {
            this.i = str;
            return this;
        }

        public b p(String str) {
            this.g = str;
            return this;
        }
    }

    public static final class c {
        public final int a;
        public final String b;
        public final int c;
        public final int d;

        private c(int i, String str, int i2, int i3) {
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = i3;
        }

        public static c a(String str) throws e6.w {
            String[] strArrT1 = q0.t1(str, " ");
            com.google.common.base.s.d(strArrT1.length == 2);
            int iH = u.h(strArrT1[0]);
            String[] strArrS1 = q0.s1(strArrT1[1].trim(), "/");
            com.google.common.base.s.d(strArrS1.length >= 2);
            return new c(iH, strArrS1[0], u.h(strArrS1[1]), strArrS1.length == 3 ? u.h(strArrS1[2]) : -1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.a == cVar.a && this.b.equals(cVar.b) && this.c == cVar.c && this.d == cVar.d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((((217 + this.a) * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d;
        }
    }

    public x0<String, String> a() {
        String str = (String) this.i.get("fmtp");
        if (str == null) {
            return x0.p();
        }
        String[] strArrT1 = q0.t1(str, " ");
        com.google.common.base.s.e(strArrT1.length == 2, str);
        String[] strArrSplit = strArrT1[1].split(";\\s?", 0);
        x0.b bVar = new x0.b();
        for (String str2 : strArrSplit) {
            String[] strArrT2 = q0.t1(str2, "=");
            bVar.g(strArrT2[0], strArrT2[1]);
        }
        return bVar.d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.a.equals(aVar.a) && this.b == aVar.b && this.c.equals(aVar.c) && this.d == aVar.d && this.e == aVar.e && this.i.equals(aVar.i) && this.j.equals(aVar.j) && Objects.equals(this.f, aVar.f) && Objects.equals(this.g, aVar.g) && Objects.equals(this.h, aVar.h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((217 + this.a.hashCode()) * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    private a(b bVar, x0<String, String> x0Var, c cVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.f = bVar.g;
        this.g = bVar.h;
        this.e = bVar.f;
        this.h = bVar.i;
        this.i = x0Var;
        this.j = cVar;
    }
}
