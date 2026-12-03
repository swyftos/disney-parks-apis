package com.deploygate.sdk;

import android.os.Bundle;

/* JADX INFO: compiled from: Instruction.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16117b = a.a();

    k(String str) {
        this.f16116a = str;
    }

    abstract void a(Bundle bundle);

    final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f16116a;
        if (str != null) {
            bundle.putString("e.gid", str);
        }
        bundle.putString("e.cid", this.f16117b);
        a(bundle);
        return bundle;
    }
}
