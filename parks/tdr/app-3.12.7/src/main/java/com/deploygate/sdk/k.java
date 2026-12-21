package com.deploygate.sdk;

import android.os.Bundle;

/* JADX INFO: compiled from: Instruction.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25595b = a.a();

    k(String str) {
        this.f25594a = str;
    }

    abstract void a(Bundle bundle);

    final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f25594a;
        if (str != null) {
            bundle.putString("e.gid", str);
        }
        bundle.putString("e.cid", this.f25595b);
        a(bundle);
        return bundle;
    }
}
