package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class d {

    static class a {
        public static String a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb2 = new StringBuilder(bArr.length * 2);
            for (int i = 0; i < bArr.length; i++) {
                sb2.append(cArr[(bArr[i] & 240) >> 4]);
                sb2.append(cArr[bArr[i] & 15]);
            }
            return sb2.toString();
        }
    }

    static String a() {
        return Locale.getDefault().getLanguage();
    }

    protected static String[] b(Context context) {
        String packageName = context.getPackageName();
        String[] strArrB = b(context, packageName);
        if (strArrB == null || strArrB.length <= 0) {
            return null;
        }
        int length = strArrB.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = strArrB[i] + ";" + packageName;
            if (b.a) {
                b.a("mcode" + strArr[i]);
            }
        }
        return strArr;
    }

    protected static String a(Context context) {
        String packageName = context.getPackageName();
        return a(context, packageName) + ";" + packageName;
    }

    private static String[] b(Context context, String str) {
        String[] strArr;
        StringBuilder sb2;
        String[] strArr2 = null;
        try {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo;
            Signature[] apkContentsSigners = signingInfo == null ? context.getPackageManager().getPackageInfo(str, 64).signatures : signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            if (apkContentsSigners == null || apkContentsSigners.length <= 0) {
                strArr = null;
            } else {
                strArr = new String[apkContentsSigners.length];
                for (int i = 0; i < apkContentsSigners.length; i++) {
                    try {
                        strArr[i] = a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[i].toByteArray())));
                    } catch (PackageManager.NameNotFoundException e) {
                        e = e;
                        sb2 = new StringBuilder();
                        sb2.append("getFingerPrint：");
                        sb2.append(e.toString());
                        b.a(sb2.toString());
                    } catch (CertificateException e2) {
                        e = e2;
                        sb2 = new StringBuilder();
                        sb2.append("getFingerPrint：");
                        sb2.append(e.toString());
                        b.a(sb2.toString());
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
            strArr = null;
        } catch (CertificateException e4) {
            e = e4;
            strArr = null;
        }
        if (strArr != null && strArr.length > 0) {
            strArr2 = new String[strArr.length];
            for (int i2 = 0; i2 < strArr.length; i2++) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i3 = 0; i3 < strArr[i2].length(); i3++) {
                    stringBuffer.append(strArr[i2].charAt(i3));
                    if (i3 > 0 && i3 % 2 == 1 && i3 < strArr[i2].length() - 1) {
                        stringBuffer.append(":");
                    }
                }
                strArr2[i2] = stringBuffer.toString();
            }
        }
        return strArr2;
    }

    private static String a(Context context, String str) {
        StringBuilder sb2;
        String strA;
        try {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo;
            strA = a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream((signingInfo == null ? context.getPackageManager().getPackageInfo(str, 64).signatures : signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory())[0].toByteArray())));
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            sb2 = new StringBuilder();
            sb2.append("getFingerPrint：");
            sb2.append(e.toString());
            b.a(sb2.toString());
            strA = "";
        } catch (CertificateException e2) {
            e = e2;
            sb2 = new StringBuilder();
            sb2.append("getFingerPrint：");
            sb2.append(e.toString());
            b.a(sb2.toString());
            strA = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strA != null) {
            for (int i = 0; i < strA.length(); i++) {
                stringBuffer.append(strA.charAt(i));
                if (i > 0 && i % 2 == 1 && i < strA.length() - 1) {
                    stringBuffer.append(":");
                }
            }
        }
        return stringBuffer.toString();
    }

    static String a(X509Certificate x509Certificate) {
        try {
            return a.a(a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e) {
            b.a("getFingerprintAs：" + e.toString());
            return null;
        }
    }

    static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            b.a("generateSHA1：" + e.toString());
            return null;
        }
    }
}
