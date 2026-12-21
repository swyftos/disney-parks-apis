package com.braze.models.dust;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f24247c = f.DISCONNECT_AND_RETRY;

    public b(long j10, String str) {
        this.f24245a = j10;
        this.f24246b = str;
    }

    @Override // com.braze.models.dust.g
    public final f a() {
        return this.f24247c;
    }
}
