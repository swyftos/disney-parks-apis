package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import com.google.common.collect.j0;
import com.google.common.collect.l0;
import java.util.HashMap;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c0 {
    public final l0<String, String> a;
    public final j0<androidx.media3.exoplayer.rtsp.a> b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final Uri g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    public static final class b {
        private final HashMap<String, String> a = new HashMap<>();
        private final j0.a<androidx.media3.exoplayer.rtsp.a> b = new j0.a<>();
        private int c = -1;
        private String d;
        private String e;
        private String f;
        private Uri g;
        private String h;
        private String i;
        private String j;
        private String k;
        private String l;

        public b m(String str, String str2) {
            this.a.put(str, str2);
            return this;
        }

        public b n(androidx.media3.exoplayer.rtsp.a aVar) {
            this.b.i(aVar);
            return this;
        }

        public c0 o() {
            return new c0(this);
        }

        public b p(int i) {
            this.c = i;
            return this;
        }

        public b q(String str) {
            this.h = str;
            return this;
        }

        public b r(String str) {
            this.k = str;
            return this;
        }

        public b s(String str) {
            this.i = str;
            return this;
        }

        public b t(String str) {
            this.e = str;
            return this;
        }

        public b u(String str) {
            this.l = str;
            return this;
        }

        public b v(String str) {
            this.j = str;
            return this;
        }

        public b w(String str) {
            this.d = str;
            return this;
        }

        public b x(String str) {
            this.f = str;
            return this;
        }

        public b y(Uri uri) {
            this.g = uri;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0.class == obj.getClass()) {
            c0 c0Var = (c0) obj;
            if (this.f == c0Var.f && this.a.equals(c0Var.a) && this.b.equals(c0Var.b) && Objects.equals(this.d, c0Var.d) && Objects.equals(this.c, c0Var.c) && Objects.equals(this.e, c0Var.e) && Objects.equals(this.l, c0Var.l) && Objects.equals(this.g, c0Var.g) && Objects.equals(this.j, c0Var.j) && Objects.equals(this.k, c0Var.k) && Objects.equals(this.h, c0Var.h) && Objects.equals(this.i, c0Var.i)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((217 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f) * 31;
        String str4 = this.l;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.g;
        int iHashCode6 = (iHashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    private c0(b bVar) {
        this.a = l0.f(bVar.a);
        this.b = bVar.b.m();
        this.c = (String) t0.i(bVar.d);
        this.d = (String) t0.i(bVar.e);
        this.e = (String) t0.i(bVar.f);
        this.g = bVar.g;
        this.h = bVar.h;
        this.f = bVar.c;
        this.i = bVar.i;
        this.j = bVar.k;
        this.k = bVar.l;
        this.l = bVar.j;
    }
}
