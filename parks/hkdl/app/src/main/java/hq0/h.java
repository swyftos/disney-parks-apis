package hq0;

import Skp.PNf.Kqb;
import android.widget.EditText;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class h {
    static String a;
    static String b;
    static Kqb c;
    static String d;
    static String e;
    static String f;
    static String g;
    static String h;
    static String i;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z) {
        if (z) {
            a(false);
        }
        a = s0.b("Iil\u007fF8");
        b = s0.b("Iil\u007fF8\u000e\f");
        c = s0.b("rUY\"\u00077\u0017");
        d = s0.b("\u001b27");
        e = s0.b("tI^\"\r");
        f = s0.b("Ti~7\u0018gO@EMM\nK_^");
        g = s0.b("\u000e2");
        h = s0.b("Xdav\u0018Ol\u000eNM\bof\u0017AF9C]&Sca");
        i = s0.b("bD^\\ApHMM|\\NB");
    }

    static String b(String str) {
        try {
            byte[] bytes = str.getBytes(e);
            StringBuffer stringBuffer = new StringBuffer(bytes.length);
            for (byte b2 : bytes) {
                if (b2 < 33 || b2 > 126 || b2 == 34 || b2 == 37 || b2 == 39 || b2 == 44 || b2 == 92) {
                    stringBuffer.append('%');
                    char cForDigit = Character.forDigit((b2 >> 4) & 15, 16);
                    if (Character.isLetter(cForDigit)) {
                        cForDigit = (char) (cForDigit - ' ');
                    }
                    stringBuffer.append(cForDigit);
                    char cForDigit2 = Character.forDigit(b2 & 15, 16);
                    if (Character.isLetter(cForDigit2)) {
                        cForDigit2 = (char) (cForDigit2 - ' ');
                    }
                    stringBuffer.append(cForDigit2);
                } else {
                    stringBuffer.append((char) b2);
                }
            }
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException unused) {
            return f;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String c(EditText editText) {
        CharSequence contentDescription;
        try {
            if (editText.getHint() != null) {
                contentDescription = editText.getHint();
            } else {
                if (editText.getContentDescription() == null) {
                    if (editText.getTag() != null) {
                        return editText.getTag().toString();
                    }
                    return String.valueOf(e(editText.getId()));
                }
                contentDescription = editText.getContentDescription();
            }
            return contentDescription.toString();
        } catch (Exception e2) {
            a.a.d(i, e2.getMessage(), new Throwable[0]);
        }
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(c).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    static int e(int i2) {
        return g(String.valueOf(i2));
    }

    public static String f(String str) {
        StringBuilder sb;
        if (str == null) {
            return null;
        }
        try {
            str = str.trim();
            if (!str.isEmpty() && !str.contains(d)) {
                if (str.startsWith(g)) {
                    sb = new StringBuilder();
                    sb.append(a);
                } else {
                    sb = new StringBuilder();
                    sb.append(b);
                }
                sb.append(str);
                str = sb.toString();
                return str;
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static int g(String str) {
        if (str == null || str.trim().equalsIgnoreCase("")) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            try {
                char cCharAt = str.charAt(i3);
                if (cCharAt < 128) {
                    i2 += cCharAt;
                }
            } catch (Exception unused) {
                return -2;
            }
        }
        return i2;
    }

    public static long h(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }
}
