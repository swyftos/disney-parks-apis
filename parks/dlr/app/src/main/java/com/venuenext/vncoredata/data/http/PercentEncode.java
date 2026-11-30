package com.venuenext.vncoredata.data.http;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class PercentEncode {
    public static final String ENCODE_OAUTH = "-_.~";
    private static final char[] HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    private final boolean m_ConvertSpace;
    private final boolean[] m_SafeChars;

    public PercentEncode(String str, boolean z) {
        this.m_SafeChars = createSafeChars(str);
        this.m_ConvertSpace = z;
    }

    private void appendEncoded(StringBuilder sb, String str, Charset charset, boolean z) {
        if (str == null) {
            throw new NullPointerException("s == null");
        }
        int i = 0;
        int i2 = -1;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (isRetained(cCharAt) || ((cCharAt == '%' && z) || (cCharAt == ' ' && this.m_ConvertSpace))) {
                if (i2 != -1) {
                    appendHex(sb, str.substring(i2, i), charset);
                    i2 = -1;
                }
                if (cCharAt == '%' && z) {
                    sb.append((CharSequence) str, i, Math.min(i + 3, str.length()));
                    i += 2;
                } else if (cCharAt == ' ' && this.m_ConvertSpace) {
                    sb.append('+');
                } else {
                    sb.append(cCharAt);
                }
            } else if (i2 == -1) {
                i2 = i;
            }
            i++;
        }
        if (i2 != -1) {
            appendHex(sb, str.substring(i2, str.length()), charset);
        }
    }

    private static void appendHex(StringBuilder sb, String str, Charset charset) {
        try {
            for (byte b : str.getBytes(Constants.UTF_8)) {
                sb.append('%');
                char[] cArr = HEX_DIGITS;
                sb.append(cArr[(b & 240) >> 4]);
                sb.append(cArr[b & 15]);
            }
        } catch (Exception unused) {
        }
    }

    private static boolean[] createSafeChars(String str) {
        char[] charArray = str.toCharArray();
        int iMax = 122;
        for (char c : charArray) {
            iMax = Math.max((int) c, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (int i = 48; i <= 57; i++) {
            zArr[i] = true;
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            zArr[i3] = true;
        }
        for (char c2 : charArray) {
            zArr[c2] = true;
        }
        return zArr;
    }

    public final void appendPartiallyEncoded(StringBuilder sb, String str) {
        appendEncoded(sb, str, Charset.forName(Constants.UTF_8), true);
    }

    public final String encode(String str) {
        return encode(str, Constants.UTF_8);
    }

    protected boolean isRetained(char c) {
        if (c < 0) {
            return false;
        }
        boolean[] zArr = this.m_SafeChars;
        return c < zArr.length && zArr[c];
    }

    public final String encode(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length() + 16);
        appendEncoded(sb, str, charset, false);
        return sb.toString();
    }

    public final String encode(String str, String str2) {
        return encode(str, Charset.forName(str2));
    }

    public final void appendEncoded(StringBuilder sb, String str) {
        appendEncoded(sb, str, Charset.forName(Constants.UTF_8), false);
    }
}
