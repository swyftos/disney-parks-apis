package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f15 implements HostnameVerifier {
    public static final f15 a = new f15();

    public static List a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return y7.a;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && vc0.f(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return y7.a;
        }
    }

    public static boolean b(String str) {
        int i;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(ax3.a("endIndex < beginIndex: ", length2, " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder sbA = k71.a("endIndex > string.length: ", length2, " > ");
            sbA.append(str.length());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        long j = 0;
        int i2 = 0;
        while (i2 < length2) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                j++;
            } else {
                if (cCharAt < 2048) {
                    i = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i = 3;
                } else {
                    int i3 = i2 + 1;
                    char cCharAt2 = i3 < length2 ? str.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j++;
                        i2 = i3;
                    } else {
                        j += (long) 4;
                        i2 += 2;
                    }
                }
                j += (long) i;
            }
            i2++;
        }
        return length == ((int) j);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x012c  */
    public static boolean c(String str, X509Certificate x509Certificate) {
        boolean zF;
        int length;
        vc0.j(str, "host");
        qy3 qy3Var = bf3.e;
        qy3Var.getClass();
        if (qy3Var.a.matcher(str).matches()) {
            String strA = ep1.a(str);
            List listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (vc0.f(strA, ep1.a((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (b(str)) {
            Locale locale = Locale.US;
            vc0.i(locale, "US");
            str = str.toLowerCase(locale);
            vc0.i(str, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> listA2 = a(x509Certificate, 2);
        if (!listA2.isEmpty()) {
            for (String lowerCase : listA2) {
                if (str.length() == 0 || rn.r(str, ".", false) || str.endsWith("..") || lowerCase == null || lowerCase.length() == 0 || rn.r(lowerCase, ".", false) || lowerCase.endsWith("..")) {
                    zF = false;
                } else {
                    String strConcat = !str.endsWith(".") ? str.concat(".") : str;
                    if (!lowerCase.endsWith(".")) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (b(lowerCase)) {
                        Locale locale2 = Locale.US;
                        vc0.i(locale2, "US");
                        lowerCase = lowerCase.toLowerCase(locale2);
                        vc0.i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!rn.n(lowerCase, "*")) {
                        zF = vc0.f(strConcat, lowerCase);
                    } else if (!rn.r(lowerCase, "*.", false) || rn.b(lowerCase, '*', 1, false, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zF = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        vc0.i(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (strConcat.endsWith(strSubstring) && ((length = strConcat.length() - strSubstring.length()) <= 0 || rn.f(strConcat, JwtParser.SEPARATOR_CHAR, length - 1, 4) == -1)) {
                            zF = true;
                        } else {
                            zF = false;
                        }
                    }
                }
                if (zF) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        vc0.j(str, "host");
        vc0.j(sSLSession, "session");
        if (b(str)) {
            try {
                Certificate certificate = sSLSession.getPeerCertificates()[0];
                vc0.g(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return c(str, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
