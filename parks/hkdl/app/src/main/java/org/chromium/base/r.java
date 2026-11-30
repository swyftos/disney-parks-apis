package org.chromium.base;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class r {
    private static final char[] a = "0123456789ABCDEF".toCharArray();

    static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder((bArr.length * 3) - 1);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = a;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
            if (i < bArr.length - 1) {
                sb.append(AbstractJsonLexerKt.COLON);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        SigningInfo signingInfo;
        Signature[] signingCertificateHistory;
        PackageInfo packageInfoC = c(str, 134217728);
        if (packageInfoC != null && (signingInfo = packageInfoC.signingInfo) != null && (signingCertificateHistory = signingInfo.getSigningCertificateHistory()) != null && signingCertificateHistory.length != 0) {
            try {
                return a(MessageDigest.getInstance("SHA-256").digest(signingCertificateHistory[signingCertificateHistory.length - 1].toByteArray()));
            } catch (NoSuchAlgorithmException e) {
                n.s("PackageUtils", "Unable to hash host app signature", e);
            }
        }
        return null;
    }

    public static PackageInfo c(String str, int i) {
        try {
            return g.d().getPackageManager().getPackageInfo(str, i);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static long d(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }
}
