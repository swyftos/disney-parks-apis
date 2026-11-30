package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import com.google.common.collect.b2;
import com.google.common.collect.j0;
import com.google.common.collect.k0;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class u {
    private static final Pattern a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");
    private static final Pattern b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");
    private static final Pattern c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);
    private static final Pattern d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");
    private static final Pattern e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");
    private static final Pattern f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");
    private static final String g = new String(new byte[]{10});
    private static final String h = new String(new byte[]{13, 10});

    public static final class a {
        public final String a;
        public final String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public static final class b {
        public final String a;
        public final long b;

        public b(String str, long j) {
            this.a = str;
            this.b = j;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static void a(boolean z, String str) throws x5.w {
        if (!z) {
            throw x5.w.c(str, (Throwable) null);
        }
    }

    public static byte[] b(List<String> list) {
        return com.google.common.base.i.i(h).e(list).getBytes(s.g);
    }

    private static String c(int i) {
        if (i == 200) {
            return "OK";
        }
        if (i == 461) {
            return "Unsupported Transport";
        }
        if (i == 500) {
            return "Internal Server Error";
        }
        if (i == 505) {
            return "RTSP Version Not Supported";
        }
        if (i == 301) {
            return "Move Permanently";
        }
        if (i == 302) {
            return "Move Temporarily";
        }
        if (i == 400) {
            return "Bad Request";
        }
        if (i == 401) {
            return "Unauthorized";
        }
        if (i == 404) {
            return "Not Found";
        }
        if (i == 405) {
            return "Method Not Allowed";
        }
        switch (i) {
            case 454:
                return "Session Not Found";
            case 455:
                return "Method Not Valid In This State";
            case 456:
                return "Header Field Not Valid";
            case 457:
                return "Invalid Range";
            default:
                throw new IllegalArgumentException();
        }
    }

    public static byte[] d(String str) {
        return str.getBytes(s.g);
    }

    public static boolean e(List<String> list) {
        return b.matcher(list.get(0)).matches();
    }

    public static boolean f(String str) {
        return a.matcher(str).matches() || b.matcher(str).matches();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static long g(String str) throws x5.w {
        try {
            Matcher matcher = c.matcher(str);
            if (matcher.find()) {
                return Long.parseLong((String) com.google.common.base.p.s(matcher.group(1)));
            }
            return -1L;
        } catch (NumberFormatException e2) {
            throw x5.w.c(str, e2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static int h(String str) throws x5.w {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            throw x5.w.c(str, e2);
        }
    }

    private static int i(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                return 0;
        }
    }

    public static j0<Integer> j(String str) {
        if (str == null) {
            return j0.w();
        }
        j0.a aVar = new j0.a();
        for (String str2 : t0.v1(str, ",\\s?")) {
            int i = i(str2);
            if (i != 0) {
                aVar.i(Integer.valueOf(i));
            }
        }
        return aVar.m();
    }

    public static x k(List<String> list) {
        Matcher matcher = a.matcher(list.get(0));
        com.google.common.base.p.d(matcher.matches());
        int i = i((String) com.google.common.base.p.s(matcher.group(1)));
        Uri uri = Uri.parse((String) com.google.common.base.p.s(matcher.group(2)));
        int iIndexOf = list.indexOf("");
        com.google.common.base.p.d(iIndexOf > 0);
        return new x(uri, i, new m.b().c(list.subList(1, iIndexOf)).e(), com.google.common.base.i.i(h).e(list.subList(iIndexOf + 1, list.size())));
    }

    public static y l(List<String> list) {
        Matcher matcher = b.matcher(list.get(0));
        com.google.common.base.p.d(matcher.matches());
        int i = Integer.parseInt((String) com.google.common.base.p.s(matcher.group(1)));
        int iIndexOf = list.indexOf("");
        com.google.common.base.p.d(iIndexOf > 0);
        return new y(i, new m.b().c(list.subList(1, iIndexOf)).e(), com.google.common.base.i.i(h).e(list.subList(iIndexOf + 1, list.size())));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static b m(String str) throws x5.w {
        long j;
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw x5.w.c(str, (Throwable) null);
        }
        String str2 = (String) com.google.common.base.p.s(matcher.group(1));
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j = ((long) Integer.parseInt(strGroup)) * 1000;
            } catch (NumberFormatException e2) {
                throw x5.w.c(str, e2);
            }
        } else {
            j = 60000;
        }
        return new b(str2, j);
    }

    public static a n(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        String[] strArrW1 = t0.w1(userInfo, ":");
        return new a(strArrW1[0], strArrW1[1]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static i o(String str) throws x5.w {
        Matcher matcher = e.matcher(str);
        if (matcher.find()) {
            return new i(2, (String) com.google.common.base.p.s(matcher.group(1)), (String) com.google.common.base.p.s(matcher.group(3)), com.google.common.base.v.e(matcher.group(4)));
        }
        Matcher matcher2 = f.matcher(str);
        if (matcher2.matches()) {
            return new i(1, (String) com.google.common.base.p.s(matcher2.group(1)), "", "");
        }
        throw x5.w.c("Invalid WWW-Authenticate header " + str, (Throwable) null);
    }

    public static Uri p(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String str = (String) com.google.common.base.p.s(uri.getEncodedAuthority());
        com.google.common.base.p.d(str.contains("@"));
        return uri.buildUpon().encodedAuthority(t0.v1(str, "@")[1]).build();
    }

    public static j0<String> q(x xVar) {
        com.google.common.base.p.d(xVar.c.d("CSeq") != null);
        j0.a aVar = new j0.a();
        aVar.i(t0.G("%s %s %s", new Object[]{t(xVar.b), xVar.a, "RTSP/1.0"}));
        k0<String, String> k0VarB = xVar.c.b();
        b2 b2VarH = k0VarB.y().h();
        while (b2VarH.hasNext()) {
            String str = (String) b2VarH.next();
            j0 j0VarH = k0VarB.H(str);
            for (int i = 0; i < j0VarH.size(); i++) {
                aVar.i(t0.G("%s: %s", new Object[]{str, j0VarH.get(i)}));
            }
        }
        aVar.i("");
        aVar.i(xVar.d);
        return aVar.m();
    }

    public static j0<String> r(y yVar) {
        com.google.common.base.p.d(yVar.b.d("CSeq") != null);
        j0.a aVar = new j0.a();
        aVar.i(t0.G("%s %s %s", new Object[]{"RTSP/1.0", Integer.valueOf(yVar.a), c(yVar.a)}));
        k0<String, String> k0VarB = yVar.b.b();
        b2 b2VarH = k0VarB.y().h();
        while (b2VarH.hasNext()) {
            String str = (String) b2VarH.next();
            j0 j0VarH = k0VarB.H(str);
            for (int i = 0; i < j0VarH.size(); i++) {
                aVar.i(t0.G("%s: %s", new Object[]{str, j0VarH.get(i)}));
            }
        }
        aVar.i("");
        aVar.i(yVar.c);
        return aVar.m();
    }

    public static String[] s(String str) {
        String str2 = h;
        if (!str.contains(str2)) {
            str2 = g;
        }
        return t0.v1(str, str2);
    }

    public static String t(int i) {
        switch (i) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
