package com.deploygate.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: DeployGateClient.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f16105d = {"2f97f647645cb762bf5fc1445599a954e6ad76e7", "c1f285f69cc02a397135ed182aa79af53d5d20a1"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16108c;

    /* JADX INFO: compiled from: DeployGateClient.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16109a;

        static {
            int[] iArr = new int[b.values().length];
            f16109a = iArr;
            try {
                iArr[b.UPDATE_MESSAGE_OF_BUILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16109a[b.SERIALIZED_EXCEPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    g(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 134217856);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        Signature[] signatureArrB = b(packageInfo);
        if (packageInfo == null || !a(signatureArrB)) {
            this.f16107b = false;
            this.f16106a = 0L;
            this.f16108c = -1;
        } else {
            this.f16107b = true;
            this.f16106a = packageInfo.getLongVersionCode();
            this.f16108c = packageInfo.applicationInfo.metaData.getInt("com.deploygate.features", 0);
        }
    }

    static boolean a(Signature[] signatureArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            for (Signature signature : signatureArr) {
                byte[] bArrDigest = messageDigest.digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder(40);
                for (byte b5 : bArrDigest) {
                    sb.append(Integer.toString((b5 & 255) + 256, 16).substring(1));
                }
                String string = sb.toString();
                for (String str : f16105d) {
                    if (str.equals(string)) {
                        return true;
                    }
                }
            }
        } catch (NoSuchAlgorithmException unused) {
        }
        return false;
    }

    private Signature[] b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return new Signature[0];
        }
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            return new Signature[0];
        }
        Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
        return apkContentsSigners != null ? apkContentsSigners : new Signature[0];
    }

    boolean c(b bVar) {
        int i5 = this.f16108c;
        if (i5 < 0) {
            return false;
        }
        if (i5 != 0) {
            return (bVar.f16083a & i5) > 0;
        }
        int i6 = a.f16109a[bVar.ordinal()];
        if (i6 != 1) {
            return i6 == 2 && this.f16106a >= 42;
        }
        return this.f16106a >= 39;
    }
}
