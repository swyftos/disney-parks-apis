package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fb5 implements HostnameVerifier {
    public static final fb5 a = new fb5();
    public static final Pattern b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static List a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public static boolean b(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }

    public static boolean c(String str, X509Certificate x509Certificate) {
        String str2;
        char[] cArr;
        char c;
        int i;
        int i2;
        char c2;
        if (b.matcher(str).matches()) {
            List listA = a(x509Certificate, 7);
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (str.equalsIgnoreCase((String) listA.get(i3))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        List listA2 = a(x509Certificate, 2);
        int size2 = listA2.size();
        int i4 = 0;
        boolean z = false;
        while (i4 < size2) {
            if (b(lowerCase, (String) listA2.get(i4))) {
                return true;
            }
            i4++;
            z = true;
        }
        if (!z) {
            oa6 oa6Var = new oa6(x509Certificate.getSubjectX500Principal());
            oa6Var.c = 0;
            oa6Var.d = 0;
            oa6Var.e = 0;
            oa6Var.f = 0;
            oa6Var.g = oa6Var.a.toCharArray();
            String strC = oa6Var.c();
            if (strC == null) {
                str2 = null;
            } else {
                while (true) {
                    int i5 = oa6Var.c;
                    int i6 = oa6Var.b;
                    if (i5 == i6) {
                        break;
                    }
                    char c3 = oa6Var.g[i5];
                    if (c3 == '\"') {
                        int i7 = i5 + 1;
                        oa6Var.c = i7;
                        oa6Var.d = i7;
                        oa6Var.e = i7;
                        while (true) {
                            int i8 = oa6Var.c;
                            if (i8 == oa6Var.b) {
                                throw new IllegalStateException("Unexpected end of DN: " + oa6Var.a);
                            }
                            char[] cArr2 = oa6Var.g;
                            char c4 = cArr2[i8];
                            if (c4 == '\"') {
                                oa6Var.c = i8 + 1;
                                while (true) {
                                    int i9 = oa6Var.c;
                                    if (i9 >= oa6Var.b || oa6Var.g[i9] != ' ') {
                                        break;
                                    }
                                    oa6Var.c = i9 + 1;
                                }
                                char[] cArr3 = oa6Var.g;
                                int i10 = oa6Var.d;
                                str2 = new String(cArr3, i10, oa6Var.e - i10);
                                break;
                            }
                            if (c4 == '\\') {
                                cArr2[oa6Var.e] = oa6Var.a();
                            } else {
                                cArr2[oa6Var.e] = c4;
                            }
                            oa6Var.c++;
                            oa6Var.e++;
                        }
                    } else if (c3 == '#') {
                        if (i5 + 4 >= i6) {
                            throw new IllegalStateException("Unexpected end of DN: " + oa6Var.a);
                        }
                        oa6Var.d = i5;
                        oa6Var.c = i5 + 1;
                        while (true) {
                            int i11 = oa6Var.c;
                            if (i11 == oa6Var.b || (c = (cArr = oa6Var.g)[i11]) == '+' || c == ',' || c == ';') {
                                oa6Var.e = i11;
                                break;
                            }
                            if (c == ' ') {
                                oa6Var.e = i11;
                                oa6Var.c = i11 + 1;
                                while (true) {
                                    int i12 = oa6Var.c;
                                    if (i12 >= oa6Var.b || oa6Var.g[i12] != ' ') {
                                        break;
                                    }
                                    oa6Var.c = i12 + 1;
                                }
                            } else {
                                if (c >= 'A' && c <= 'F') {
                                    cArr[i11] = (char) (c + ' ');
                                }
                                oa6Var.c = i11 + 1;
                            }
                        }
                        int i13 = oa6Var.e;
                        int i14 = oa6Var.d;
                        int i15 = i13 - i14;
                        if (i15 < 5 || (i15 & 1) == 0) {
                            throw new IllegalStateException("Unexpected end of DN: " + oa6Var.a);
                        }
                        int i16 = i15 / 2;
                        byte[] bArr = new byte[i16];
                        int i17 = i14 + 1;
                        for (int i18 = 0; i18 < i16; i18++) {
                            bArr[i18] = (byte) oa6Var.b(i17);
                            i17 += 2;
                        }
                        str2 = new String(oa6Var.g, oa6Var.d, i15);
                    } else if (c3 != '+' && c3 != ',' && c3 != ';') {
                        oa6Var.d = i5;
                        oa6Var.e = i5;
                        while (true) {
                            int i19 = oa6Var.c;
                            if (i19 >= oa6Var.b) {
                                char[] cArr4 = oa6Var.g;
                                int i20 = oa6Var.d;
                                str2 = new String(cArr4, i20, oa6Var.e - i20);
                                break;
                            }
                            char[] cArr5 = oa6Var.g;
                            char c5 = cArr5[i19];
                            if (c5 != ' ') {
                                if (c5 != ';') {
                                    if (c5 == '\\') {
                                        int i21 = oa6Var.e;
                                        oa6Var.e = i21 + 1;
                                        cArr5[i21] = oa6Var.a();
                                        oa6Var.c++;
                                    } else if (c5 != '+' && c5 != ',') {
                                        int i22 = oa6Var.e;
                                        oa6Var.e = i22 + 1;
                                        cArr5[i22] = c5;
                                        oa6Var.c = i19 + 1;
                                    }
                                }
                                int i23 = oa6Var.d;
                                str2 = new String(cArr5, i23, oa6Var.e - i23);
                                break;
                            }
                            int i24 = oa6Var.e;
                            oa6Var.f = i24;
                            oa6Var.c = i19 + 1;
                            oa6Var.e = i24 + 1;
                            cArr5[i24] = ' ';
                            while (true) {
                                i = oa6Var.c;
                                i2 = oa6Var.b;
                                if (i >= i2) {
                                    break;
                                }
                                char[] cArr6 = oa6Var.g;
                                if (cArr6[i] != ' ') {
                                    break;
                                }
                                int i25 = oa6Var.e;
                                oa6Var.e = i25 + 1;
                                cArr6[i25] = ' ';
                                oa6Var.c = i + 1;
                            }
                            if (i == i2 || (c2 = oa6Var.g[i]) == ',' || c2 == '+' || c2 == ';') {
                                char[] cArr7 = oa6Var.g;
                                int i26 = oa6Var.d;
                                str2 = new String(cArr7, i26, oa6Var.f - i26);
                                break;
                            }
                        }
                    } else {
                        str2 = Utils.Str.EMPTY_STRING;
                    }
                    if (!"cn".equalsIgnoreCase(strC)) {
                        int i27 = oa6Var.c;
                        if (i27 >= oa6Var.b) {
                            break;
                        }
                        char c6 = oa6Var.g[i27];
                        if (c6 != ',' && c6 != ';' && c6 != '+') {
                            throw new IllegalStateException("Malformed DN: " + oa6Var.a);
                        }
                        oa6Var.c = i27 + 1;
                        strC = oa6Var.c();
                        if (strC == null) {
                            throw new IllegalStateException("Malformed DN: " + oa6Var.a);
                        }
                    }
                }
                str2 = null;
            }
            if (str2 != null) {
                return b(lowerCase, str2);
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
