package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.security.keystore.KeyGenParameterSpec;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(24)
public class kkkkmm {

    /* JADX INFO: renamed from: b044804480448шшш, reason: contains not printable characters */
    public static int f1500b044804480448 = 0;

    /* JADX INFO: renamed from: b0448шш0448шш, reason: contains not printable characters */
    public static int f1501b04480448 = 2;

    /* JADX INFO: renamed from: bш04480448шшш, reason: contains not printable characters */
    public static int f1502b04480448 = 23;

    /* JADX INFO: renamed from: bшшш0448шш, reason: contains not printable characters */
    public static int f1503b0448 = 1;

    /* JADX INFO: renamed from: b042F042FЯЯ042F042FЯ, reason: contains not printable characters */
    public static KeyGenParameterSpec.Builder m6272b042F042F042F042F(KeyGenParameterSpec.Builder builder, byte[] bArr) {
        int i = f1502b04480448;
        if (((f1503b0448 + i) * i) % f1501b04480448 != f1500b044804480448) {
            f1502b04480448 = 56;
            f1500b044804480448 = m6273b042F042F042F();
        }
        return builder.setAttestationChallenge(bArr);
    }

    /* JADX INFO: renamed from: bЯ042FЯЯ042F042FЯ, reason: contains not printable characters */
    public static int m6273b042F042F042F() {
        return 73;
    }
}
