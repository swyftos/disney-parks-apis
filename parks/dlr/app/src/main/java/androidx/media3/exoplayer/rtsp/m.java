package androidx.media3.exoplayer.rtsp;

import com.google.common.collect.h1;
import com.google.common.collect.v0;
import com.google.common.collect.w0;
import h6.q0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class m {
    public static final m b = new b().e();
    private final w0<String, String> a;

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str) {
        if (com.google.common.base.c.a(str, "Accept")) {
            return "Accept";
        }
        if (com.google.common.base.c.a(str, "Allow")) {
            return "Allow";
        }
        if (com.google.common.base.c.a(str, "Authorization")) {
            return "Authorization";
        }
        if (com.google.common.base.c.a(str, "Bandwidth")) {
            return "Bandwidth";
        }
        if (com.google.common.base.c.a(str, "Blocksize")) {
            return "Blocksize";
        }
        if (com.google.common.base.c.a(str, "Cache-Control")) {
            return "Cache-Control";
        }
        if (com.google.common.base.c.a(str, "Connection")) {
            return "Connection";
        }
        if (com.google.common.base.c.a(str, "Content-Base")) {
            return "Content-Base";
        }
        if (com.google.common.base.c.a(str, "Content-Encoding")) {
            return "Content-Encoding";
        }
        if (com.google.common.base.c.a(str, "Content-Language")) {
            return "Content-Language";
        }
        if (com.google.common.base.c.a(str, "Content-Length")) {
            return "Content-Length";
        }
        if (com.google.common.base.c.a(str, "Content-Location")) {
            return "Content-Location";
        }
        if (com.google.common.base.c.a(str, "Content-Type")) {
            return "Content-Type";
        }
        if (com.google.common.base.c.a(str, "CSeq")) {
            return "CSeq";
        }
        if (com.google.common.base.c.a(str, "Date")) {
            return "Date";
        }
        if (com.google.common.base.c.a(str, "Expires")) {
            return "Expires";
        }
        if (com.google.common.base.c.a(str, com.disney.wdpro.analytics.f.ACTION_TRACK_LOCATION)) {
            return com.disney.wdpro.analytics.f.ACTION_TRACK_LOCATION;
        }
        if (com.google.common.base.c.a(str, "Proxy-Authenticate")) {
            return "Proxy-Authenticate";
        }
        if (com.google.common.base.c.a(str, "Proxy-Require")) {
            return "Proxy-Require";
        }
        if (com.google.common.base.c.a(str, "Public")) {
            return "Public";
        }
        if (com.google.common.base.c.a(str, "Range")) {
            return "Range";
        }
        if (com.google.common.base.c.a(str, "RTP-Info")) {
            return "RTP-Info";
        }
        if (com.google.common.base.c.a(str, "RTCP-Interval")) {
            return "RTCP-Interval";
        }
        if (com.google.common.base.c.a(str, "Scale")) {
            return "Scale";
        }
        if (com.google.common.base.c.a(str, "Session")) {
            return "Session";
        }
        if (com.google.common.base.c.a(str, "Speed")) {
            return "Speed";
        }
        if (com.google.common.base.c.a(str, "Supported")) {
            return "Supported";
        }
        if (com.google.common.base.c.a(str, "Timestamp")) {
            return "Timestamp";
        }
        if (com.google.common.base.c.a(str, "Transport")) {
            return "Transport";
        }
        if (com.google.common.base.c.a(str, "User-Agent")) {
            return "User-Agent";
        }
        if (com.google.common.base.c.a(str, "Via")) {
            return "Via";
        }
        return com.google.common.base.c.a(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public w0<String, String> b() {
        return this.a;
    }

    public String d(String str) {
        v0<String> v0VarE = e(str);
        if (v0VarE.isEmpty()) {
            return null;
        }
        return (String) h1.i(v0VarE);
    }

    public v0<String> e(String str) {
        return this.a.I(c(str));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return this.a.equals(((m) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public static final class b {
        private final w0.a<String, String> a;

        public b() {
            this.a = new w0.a<>();
        }

        public b b(String str, String str2) {
            this.a.f(m.c(str.trim()), str2.trim());
            return this;
        }

        public b c(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] strArrT1 = q0.t1(list.get(i), ":\\s?");
                if (strArrT1.length == 2) {
                    b(strArrT1[0], strArrT1[1]);
                }
            }
            return this;
        }

        public b d(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public m e() {
            return new m(this);
        }

        public b(String str, String str2, int i) {
            this();
            b("User-Agent", str);
            b("CSeq", String.valueOf(i));
            if (str2 != null) {
                b("Session", str2);
            }
        }
    }

    private m(b bVar) {
        this.a = bVar.a.e();
    }
}
