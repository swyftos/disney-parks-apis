package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class t implements p116x3.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final R3.h<Class<?>, byte[]> f15874j = new R3.h<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.b f15875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p116x3.e f15876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p116x3.e f15877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f15880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p116x3.h f15881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p116x3.l<?> f15882i;

    t(A3.b bVar, p116x3.e eVar, p116x3.e eVar2, int i5, int i6, p116x3.l<?> lVar, Class<?> cls, p116x3.h hVar) {
        this.f15875b = bVar;
        this.f15876c = eVar;
        this.f15877d = eVar2;
        this.f15878e = i5;
        this.f15879f = i6;
        this.f15882i = lVar;
        this.f15880g = cls;
        this.f15881h = hVar;
    }

    private byte[] c() {
        R3.h<Class<?>, byte[]> hVar = f15874j;
        byte[] bArrG = hVar.g(this.f15880g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.f15880g.getName().getBytes(p116x3.e.f21385a);
        hVar.k(this.f15880g, bytes);
        return bytes;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f15875b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f15878e).putInt(this.f15879f).array();
        this.f15877d.b(messageDigest);
        this.f15876c.b(messageDigest);
        messageDigest.update(bArr);
        p116x3.l<?> lVar = this.f15882i;
        if (lVar != null) {
            lVar.b(messageDigest);
        }
        this.f15881h.b(messageDigest);
        messageDigest.update(c());
        this.f15875b.e(bArr);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f15879f == tVar.f15879f && this.f15878e == tVar.f15878e && R3.l.e(this.f15882i, tVar.f15882i) && this.f15880g.equals(tVar.f15880g) && this.f15876c.equals(tVar.f15876c) && this.f15877d.equals(tVar.f15877d) && this.f15881h.equals(tVar.f15881h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        int iHashCode = (((((this.f15876c.hashCode() * 31) + this.f15877d.hashCode()) * 31) + this.f15878e) * 31) + this.f15879f;
        p116x3.l<?> lVar = this.f15882i;
        if (lVar != null) {
            iHashCode = (iHashCode * 31) + lVar.hashCode();
        }
        return (((iHashCode * 31) + this.f15880g.hashCode()) * 31) + this.f15881h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f15876c + ", signature=" + this.f15877d + ", width=" + this.f15878e + ", height=" + this.f15879f + ", decodedResourceClass=" + this.f15880g + ", transformation='" + this.f15882i + "', options=" + this.f15881h + '}';
    }
}
