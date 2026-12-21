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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f25583d = {"2f97f647645cb762bf5fc1445599a954e6ad76e7", "c1f285f69cc02a397135ed182aa79af53d5d20a1"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25586c;

    /* JADX INFO: compiled from: DeployGateClient.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25587a;

        static {
            int[] iArr = new int[b.values().length];
            f25587a = iArr;
            try {
                iArr[b.UPDATE_MESSAGE_OF_BUILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25587a[b.SERIALIZED_EXCEPTION.ordinal()] = 2;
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
            this.f25585b = false;
            this.f25584a = 0L;
            this.f25586c = -1;
        } else {
            this.f25585b = true;
            this.f25584a = packageInfo.getLongVersionCode();
            this.f25586c = packageInfo.applicationInfo.metaData.getInt("com.deploygate.features", 0);
        }
    }

    static boolean a(Signature[] signatureArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            for (Signature signature : signatureArr) {
                byte[] bArrDigest = messageDigest.digest(signature.toByteArray());
                StringBuilder sb2 = new StringBuilder(40);
                for (byte b10 : bArrDigest) {
                    sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
                }
                String string = sb2.toString();
                for (String str : f25583d) {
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
        int i10 = this.f25586c;
        if (i10 < 0) {
            return false;
        }
        if (i10 != 0) {
            return (bVar.f25561a & i10) > 0;
        }
        int i11 = a.f25587a[bVar.ordinal()];
        if (i11 != 1) {
            return i11 == 2 && this.f25584a >= 42;
        }
        return this.f25584a >= 39;
    }
}
