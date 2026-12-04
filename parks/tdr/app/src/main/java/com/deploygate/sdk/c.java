package com.deploygate.sdk;

import android.os.Bundle;

/* JADX INFO: compiled from: CustomLog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class c extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f16086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16087f;

    @Override // com.deploygate.sdk.k
    void a(Bundle bundle) {
        bundle.putString("log", this.f16085d);
        bundle.putString("logType", this.f16084c);
        bundle.putLong("e.bufferedAt", this.f16086e);
    }

    int c() {
        int i5 = this.f16087f;
        this.f16087f = i5 + 1;
        return i5;
    }
}
