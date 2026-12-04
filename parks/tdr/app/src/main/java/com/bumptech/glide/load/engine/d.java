package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements p116x3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p116x3.e f15696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p116x3.e f15697c;

    d(p116x3.e eVar, p116x3.e eVar2) {
        this.f15696b = eVar;
        this.f15697c = eVar2;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        this.f15696b.b(messageDigest);
        this.f15697c.b(messageDigest);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f15696b.equals(dVar.f15696b) && this.f15697c.equals(dVar.f15697c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        return (this.f15696b.hashCode() * 31) + this.f15697c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f15696b + ", signature=" + this.f15697c + '}';
    }
}
