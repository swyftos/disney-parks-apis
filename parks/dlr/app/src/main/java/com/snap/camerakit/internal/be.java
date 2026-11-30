package com.snap.camerakit.internal;

import com.looksery.sdk.ConfigurationProvider;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class be implements ConfigurationProvider {
    public final lk a;

    public be(lk lkVar) {
        vc0.j(lkVar, "configurationRepository");
        this.a = lkVar;
    }

    public final boolean getBoolean(String str, boolean z) {
        vc0.j(str, "key");
        ha haVar = this.a.read();
        zf4 zf4Var = new zf4(Boolean.TYPE, Boolean.valueOf(z));
        zf4Var.c = str;
        return haVar.a(new j12(str, zf4Var));
    }

    public final byte[] getByteArray(String str) {
        vc0.j(str, "key");
        ha haVar = this.a.read();
        zf4 zf4Var = new zf4(byte[].class, x84.a);
        zf4Var.c = str;
        return haVar.e(new j12(str, zf4Var));
    }

    public final float getFloat(String str, float f) {
        vc0.j(str, "key");
        ha haVar = this.a.read();
        zf4 zf4Var = new zf4(Float.TYPE, Float.valueOf(f));
        zf4Var.c = str;
        return haVar.c(new j12(str, zf4Var));
    }

    public final int getInt(String str, int i) {
        vc0.j(str, "key");
        ha haVar = this.a.read();
        zf4 zf4Var = new zf4(Integer.TYPE, Integer.valueOf(i));
        zf4Var.c = str;
        return haVar.d(new j12(str, zf4Var));
    }

    public final long getLong(String str, long j) {
        vc0.j(str, "key");
        ha haVar = this.a.read();
        zf4 zf4Var = new zf4(Long.TYPE, Long.valueOf(j));
        zf4Var.c = str;
        return haVar.f(new j12(str, zf4Var));
    }

    public final String getString(String str, String str2) {
        vc0.j(str, "key");
        vc0.j(str2, "defaultValue");
        ha haVar = this.a.read();
        zf4 zf4Var = new zf4(String.class, str2);
        zf4Var.c = str;
        return haVar.b(new j12(str, zf4Var));
    }

    public final boolean isCached(String str) {
        vc0.j(str, "key");
        return false;
    }
}
