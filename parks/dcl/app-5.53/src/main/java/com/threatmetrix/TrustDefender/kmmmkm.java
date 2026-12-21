package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kmmmkm {

    /* JADX INFO: renamed from: b04490449щ044904490449, reason: contains not printable characters */
    public static int f1871b04490449044904490449 = 1;

    /* JADX INFO: renamed from: b0449щ0449044904490449, reason: contains not printable characters */
    public static int f1872b04490449044904490449 = 57;

    /* JADX INFO: renamed from: bщ04490449044904490449, reason: contains not printable characters */
    public static int f1873b04490449044904490449 = 0;

    /* JADX INFO: renamed from: bщ0449щ044904490449, reason: contains not printable characters */
    private static final String f1874b0449044904490449;

    /* JADX INFO: renamed from: bщщ0449044904490449, reason: contains not printable characters */
    public static int f1875b0449044904490449 = 2;

    static {
        int i = f1872b04490449044904490449 + f1871b04490449044904490449;
        if (((m1791b042F042F042F042F() + f1871b04490449044904490449) * m1791b042F042F042F042F()) % f1875b0449044904490449 != f1873b04490449044904490449) {
            f1872b04490449044904490449 = 59;
            f1873b04490449044904490449 = 48;
        }
        if ((i * f1872b04490449044904490449) % m1790b042F042F042F042F() != f1873b04490449044904490449) {
            f1872b04490449044904490449 = 93;
            f1873b04490449044904490449 = 7;
        }
        f1874b0449044904490449 = kkmkkk.m1514b041D041D041D(kmmmkm.class);
    }

    /* JADX INFO: renamed from: b042FЯ042F042FЯ042FЯ, reason: contains not printable characters */
    public static int m1790b042F042F042F042F() {
        return 2;
    }

    /* JADX INFO: renamed from: bЯ042F042F042FЯ042FЯ, reason: contains not printable characters */
    public static int m1791b042F042F042F042F() {
        return 52;
    }

    @TargetApi(OTResponseCode.OFFLINE_DATA_IGNORED_EXISTING_DATA)
    /* JADX INFO: renamed from: bЯЯ042F042FЯ042FЯ, reason: contains not printable characters */
    public static StrongAuth.AuthenticationStatus m1792b042F042F042F(Context context, String str, String str2, StrongAuth.StrongAuthCallback strongAuthCallback) throws Throwable {
        Class cls = Character.TYPE;
        if (strongAuthCallback == null) {
            try {
                kkmkkk.mkmkkk.d(f1874b0449044904490449, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0013\u05fbbghy\u0600\u0601\u0602ino\u0001؇", (char) 143, (char) 4), String.class, cls, cls).invoke(null, "q''\u001c\u001a$+!\u001c\u001b/%,,^&\"+/97+\u0001g*??4\u0010/;<\u001336?t?JwGOGH\t}QEUWURNTN\b=28K@BA??9R5JJ?WGIO[MMRSJDOI", (char) 143, (char) 4));
                return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        int i = f1872b04490449044904490449;
        if (((f1871b04490449044904490449 + i) * i) % f1875b0449044904490449 != f1873b04490449044904490449) {
            f1872b04490449044904490449 = m1791b042F042F042F042F();
            f1873b04490449044904490449 = 86;
        }
        try {
            Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0005ɲPSRaɭɬɫILKZɦ", (char) 158, (char) 3), String.class, cls, cls).invoke(null, "to\u0005s\u0003o\u0002t", '\t', (char) 0));
            if (systemService == null || !(systemService instanceof KeyguardManager)) {
                try {
                    kkmkkk.mkmkkk.d(f1874b0449044904490449, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Bکڪ\u0013\u0018\u0019*گڰ\u0019\u001e\u001f0ڵ", (char) 201, (char) 4), String.class, cls, cls, cls).invoke(null, "7lla_ipfa`tjqq$kgpt~|pF-w}\u0007r~|x5\u0002|\u0012\u0001\u0010|\u000f\u0002>\u0013\u0006\u0014\u0019\r\b\u000bRG\u001b\u000f\u001f!\u001f\u001c\u0018\u001e\u0018Q\u0007{\u0002\u0015\n\f\u000b\t\t\u0003\u001c~\u0014\u0014\t!\u0011\u0013\u0019%\u0017\u0017\u001c\u001d\u0014\u000e\u0019\u0013", (char) 185, (char) 195, (char) 0));
                    return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            Intent intentCreateConfirmDeviceCredentialIntent = ((KeyguardManager) systemService).createConfirmDeviceCredentialIntent(str, str2);
            if (intentCreateConfirmDeviceCredentialIntent == null) {
                String str3 = f1874b0449044904490449;
                int iM1791b042F042F042F042F = m1791b042F042F042F042F();
                if ((iM1791b042F042F042F042F * (f1871b04490449044904490449 + iM1791b042F042F042F042F)) % f1875b0449044904490449 != 0) {
                    f1871b04490449044904490449 = 81;
                }
                try {
                    kkmkkk.mkmkkk.d(str3, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Mθη\u0018\u001b\u001a)βα\u0012\u0015\u0014#ά", (char) 246, 'b', (char) 1), String.class, cls, cls, cls).invoke(null, ",_]PLTYMFCUINL|B<CEMI;\u000fs93:<42l@:i,:,'9)b\u000364'#+0$\u001d\u001a, %#|!&\u0016\u001e#M\u001f\u0011\u001f\u001f\u001b\u0016\u0010\u0014\fCvim~qqnjh`wXki\\r``dn^\\_^SKTL", (char) 246, 'b', (char) 1));
                    return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
            try {
                int iCallIntent = strongAuthCallback.callIntent(intentCreateConfirmDeviceCredentialIntent);
                if (iCallIntent == -1) {
                    return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_OK;
                }
                if (iCallIntent == 0) {
                    try {
                        kkmkkk.mkmkkk.d(f1874b0449044904490449, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("kї;@ARќѝўBGHYѣ", '\t', (char) 0), String.class, cls, cls).invoke(null, "!VVKISZPKJ^T[[\u000eUQZ^hfZ0\u0017ml_m\u001c`_mcfnoii&h}}rpz\u0002wrq\u0006{\u0003\u0003", (char) 201, (char) 4));
                        return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_CANCELLED;
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                }
                String str4 = f1874b0449044904490449;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Xф(-.?щъы/45Fѐ", (char) 185, (char) 195, (char) 0), String.class, cls, cls).invoke(null, ":mk^Zbg[TQcW\\Z\u000bPJQS[WI\u001d\u0002TTDN2LzMM9KKHs<Ep", (char) 7, (char) 2));
                    sb.append(iCallIntent);
                    kkmkkk.mkmkkk.d(str4, sb.toString());
                    return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_FAILED;
                } catch (InvocationTargetException e5) {
                    throw e5.getCause();
                }
            } catch (Throwable th) {
                String str5 = f1874b0449044904490449;
                StringBuilder sb2 = new StringBuilder();
                try {
                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("[х'*)8рпо #\"1й", (char) 7, (char) 2), String.class, cls, cls).invoke(null, "w\u0010\u0006\u0018\u000f\u0003\u007f\u0010\u007f}8|\u000fxy\u0004\u0007z\u007f}.|on\u007f{zlj%{kgo b_ihdh`\u0018ZWa`<`eU]b\rYP^QWK\u0006", (char) 158, (char) 3));
                    sb2.append(th.toString());
                    kkmkkk.e(str5, sb2.toString());
                    return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_FAILED;
                } catch (InvocationTargetException e6) {
                    throw e6.getCause();
                }
            }
        } catch (InvocationTargetException e7) {
            throw e7.getCause();
        }
    }
}
