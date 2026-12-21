package com.deploygate.sdk;

import android.os.Bundle;

/* JADX INFO: compiled from: CustomLog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class c extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f25564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f25565f;

    @Override // com.deploygate.sdk.k
    void a(Bundle bundle) {
        bundle.putString("log", this.f25563d);
        bundle.putString("logType", this.f25562c);
        bundle.putLong("e.bufferedAt", this.f25564e);
    }

    int c() {
        int i10 = this.f25565f;
        this.f25565f = i10 + 1;
        return i10;
    }
}
