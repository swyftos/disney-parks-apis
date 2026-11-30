package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import h6.q0;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class d0 {
    private static final Pattern a = Pattern.compile("([a-z])=\\s?((?:.|\f)++)");
    private static final Pattern b = Pattern.compile("^([a-z])=$");
    private static final Pattern c = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::((?:.|\f)*+))?");
    private static final Pattern d = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    private static void a(c0.b bVar, a.b bVar2) throws e6.w {
        try {
            bVar.n(bVar2.j());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw e6.w.c(null, e);
        }
    }

    public static c0 b(String str) throws e6.w {
        String str2;
        c0.b bVar = new c0.b();
        a.b bVarC = null;
        boolean z = false;
        for (String str3 : u.s(str)) {
            String strTrim = str3.trim();
            if (!strTrim.isEmpty()) {
                Matcher matcher = a.matcher(strTrim);
                if (matcher.matches()) {
                    String str4 = (String) com.google.common.base.s.s(matcher.group(1));
                    String str5 = (String) com.google.common.base.s.s(matcher.group(2));
                    switch (str4.hashCode()) {
                        case 97:
                            if (!str4.equals("a")) {
                                continue;
                            } else if (!z) {
                                Matcher matcher2 = c.matcher(str5);
                                if (!matcher2.matches()) {
                                    throw e6.w.c("Malformed Attribute line: " + strTrim, null);
                                }
                                String str6 = (String) com.google.common.base.s.s(matcher2.group(1));
                                String strE = com.google.common.base.y.e(matcher2.group(2));
                                if (bVarC == null) {
                                    bVar.m(str6, strE);
                                } else {
                                    bVarC.i(str6, strE);
                                }
                            } else {
                                continue;
                            }
                            break;
                        case 98:
                            if (!str4.equals("b")) {
                                continue;
                            } else if (!z) {
                                String[] strArrS1 = q0.s1(str5, ":\\s?");
                                com.google.common.base.s.d(strArrS1.length == 2);
                                int i = Integer.parseInt(strArrS1[1]);
                                if (bVarC == null) {
                                    bVar.p(i * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
                                } else {
                                    bVarC.m(i * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT);
                                }
                            }
                            break;
                        case 99:
                            if (!str4.equals("c")) {
                                continue;
                            } else if (!z) {
                                if (bVarC == null) {
                                    bVar.q(str5);
                                } else {
                                    bVarC.n(str5);
                                }
                            }
                            break;
                        case ReaderConnectionParams.DEFAULT_APDU_FRAGMENT_TIMER_TIMEOUT /* 100 */:
                        case 102:
                        case 103:
                        case 104:
                        case 106:
                        case 108:
                        case 110:
                        case 113:
                        case 119:
                        case 120:
                        case 121:
                        default:
                            continue;
                        case 101:
                            if (str4.equals("e")) {
                                bVar.r(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 105:
                            if (!str4.equals("i")) {
                                continue;
                            } else if (!z) {
                                if (bVarC == null) {
                                    bVar.v(str5);
                                } else {
                                    bVarC.p(str5);
                                }
                            }
                            break;
                        case 107:
                            if (!str4.equals("k")) {
                                continue;
                            } else if (!z) {
                                if (bVarC == null) {
                                    bVar.s(str5);
                                } else {
                                    bVarC.o(str5);
                                }
                            }
                            break;
                        case 109:
                            if (str4.equals("m")) {
                                if (bVarC != null) {
                                    a(bVar, bVarC);
                                }
                                bVarC = c(str5);
                                z = bVarC == null;
                            } else {
                                continue;
                            }
                            break;
                        case 111:
                            if (str4.equals("o")) {
                                bVar.t(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 112:
                            if (str4.equals("p")) {
                                bVar.u(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 114:
                            str2 = "r";
                            break;
                        case 115:
                            if (str4.equals("s")) {
                                bVar.w(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 116:
                            if (str4.equals("t")) {
                                bVar.x(str5);
                            } else {
                                continue;
                            }
                            break;
                        case 117:
                            if (str4.equals("u")) {
                                bVar.y(Uri.parse(str5));
                            } else {
                                continue;
                            }
                            break;
                        case 118:
                            if (str4.equals("v")) {
                                if (!"0".equals(str5)) {
                                    throw e6.w.c(String.format("SDP version %s is not supported.", str5), null);
                                }
                            } else {
                                continue;
                            }
                            break;
                        case 122:
                            str2 = "z";
                            break;
                    }
                    str4.equals(str2);
                } else {
                    Matcher matcher3 = b.matcher(strTrim);
                    if (!matcher3.matches() || !Objects.equals(matcher3.group(1), "i")) {
                        throw e6.w.c("Malformed SDP line: " + strTrim, null);
                    }
                }
            }
        }
        if (bVarC != null) {
            a(bVar, bVarC);
        }
        try {
            return bVar.o();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw e6.w.c(null, e);
        }
    }

    private static a.b c(String str) throws e6.w {
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw e6.w.c("Malformed SDP media description line: " + str, null);
        }
        try {
            return new a.b((String) com.google.common.base.s.s(matcher.group(1)), Integer.parseInt((String) com.google.common.base.s.s(matcher.group(2))), (String) com.google.common.base.s.s(matcher.group(3)), Integer.parseInt((String) com.google.common.base.s.s(matcher.group(4))));
        } catch (NumberFormatException e) {
            h6.t.i("SDPParser", "Malformed SDP media description line: " + str, e);
            return null;
        }
    }
}
