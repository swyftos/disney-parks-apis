package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class AssetPackState {
    public static AssetPackState a(String str, int i, int i2, long j, long j2, double d, int i3, String str2, String str3) {
        return new s0(str, i, i2, j, j2, (int) Math.rint(100.0d * d), i3, str2, str3);
    }

    static AssetPackState c(Bundle bundle, String str, q1 q1Var, c3 c3Var, k0 k0Var) {
        int iA = k0Var.a(bundle.getInt(ya0.b.a("status", str)), str);
        int i = bundle.getInt(ya0.b.a("error_code", str));
        long j = bundle.getLong(ya0.b.a("bytes_downloaded", str));
        long j2 = bundle.getLong(ya0.b.a("total_bytes_to_download", str));
        double dA = q1Var.a(str);
        long j3 = bundle.getLong(ya0.b.a("pack_version", str));
        long j4 = bundle.getLong(ya0.b.a("pack_base_version", str));
        int i2 = 1;
        if (iA == 4) {
            if (j4 != 0 && j4 != j3) {
                i2 = 2;
            }
            iA = 4;
        }
        return a(str, iA, i, j, j2, dA, i2, bundle.getString(ya0.b.a("pack_version_tag", str), String.valueOf(bundle.getInt("app_version_code"))), c3Var.a(str));
    }

    public abstract String b();

    public abstract long d();

    public abstract int e();

    public abstract String f();

    public abstract String g();

    public abstract int h();

    public abstract long i();

    public abstract int j();

    public abstract int k();
}
