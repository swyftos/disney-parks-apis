package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.security.keystore.KeyGenParameterSpec;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@TargetApi(24)
public class kkkkmm {

    /* JADX INFO: renamed from: b044804480448шшш, reason: contains not printable characters */
    public static int f1459b044804480448 = 0;

    /* JADX INFO: renamed from: b0448шш0448шш, reason: contains not printable characters */
    public static int f1460b04480448 = 2;

    /* JADX INFO: renamed from: bш04480448шшш, reason: contains not printable characters */
    public static int f1461b04480448 = 23;

    /* JADX INFO: renamed from: bшшш0448шш, reason: contains not printable characters */
    public static int f1462b0448 = 1;

    /* JADX INFO: renamed from: b042F042FЯЯ042F042FЯ, reason: contains not printable characters */
    public static KeyGenParameterSpec.Builder m1431b042F042F042F042F(KeyGenParameterSpec.Builder builder, byte[] bArr) {
        int i = f1461b04480448;
        if (((f1462b0448 + i) * i) % f1460b04480448 != f1459b044804480448) {
            f1461b04480448 = 56;
            f1459b044804480448 = m1432b042F042F042F();
        }
        return builder.setAttestationChallenge(bArr);
    }

    /* JADX INFO: renamed from: bЯ042FЯЯ042F042FЯ, reason: contains not printable characters */
    public static int m1432b042F042F042F() {
        return 73;
    }
}
