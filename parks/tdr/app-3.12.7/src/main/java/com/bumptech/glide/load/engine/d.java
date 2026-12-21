package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements p291w3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p291w3.e f25174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p291w3.e f25175c;

    d(p291w3.e eVar, p291w3.e eVar2) {
        this.f25174b = eVar;
        this.f25175c = eVar2;
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        this.f25174b.a(messageDigest);
        this.f25175c.a(messageDigest);
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f25174b.equals(dVar.f25174b) && this.f25175c.equals(dVar.f25175c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        return (this.f25174b.hashCode() * 31) + this.f25175c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f25174b + ", signature=" + this.f25175c + '}';
    }
}
