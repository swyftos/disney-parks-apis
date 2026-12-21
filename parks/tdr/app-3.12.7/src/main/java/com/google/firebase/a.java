package com.google.firebase;

/* JADX INFO: compiled from: AutoValue_StartupTime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f31739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f31740c;

    a(long j10, long j11, long j12) {
        this.f31738a = j10;
        this.f31739b = j11;
        this.f31740c = j12;
    }

    @Override // com.google.firebase.k
    public long b() {
        return this.f31739b;
    }

    @Override // com.google.firebase.k
    public long c() {
        return this.f31738a;
    }

    @Override // com.google.firebase.k
    public long d() {
        return this.f31740c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f31738a == kVar.c() && this.f31739b == kVar.b() && this.f31740c == kVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f31738a;
        long j11 = this.f31739b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f31740c;
        return ((int) ((j12 >>> 32) ^ j12)) ^ i10;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f31738a + ", elapsedRealtime=" + this.f31739b + ", uptimeMillis=" + this.f31740c + "}";
    }
}
