package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class t implements p291w3.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Q3.h<Class<?>, byte[]> f25352j = new Q3.h<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.b f25353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p291w3.e f25354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p291w3.e f25355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f25357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f25358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p291w3.h f25359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p291w3.l<?> f25360i;

    t(p330z3.b bVar, p291w3.e eVar, p291w3.e eVar2, int i10, int i11, p291w3.l<?> lVar, Class<?> cls, p291w3.h hVar) {
        this.f25353b = bVar;
        this.f25354c = eVar;
        this.f25355d = eVar2;
        this.f25356e = i10;
        this.f25357f = i11;
        this.f25360i = lVar;
        this.f25358g = cls;
        this.f25359h = hVar;
    }

    private byte[] c() {
        Q3.h<Class<?>, byte[]> hVar = f25352j;
        byte[] bArrG = hVar.g(this.f25358g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.f25358g.getName().getBytes(p291w3.e.f57961a);
        hVar.k(this.f25358g, bytes);
        return bytes;
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f25353b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f25356e).putInt(this.f25357f).array();
        this.f25355d.a(messageDigest);
        this.f25354c.a(messageDigest);
        messageDigest.update(bArr);
        p291w3.l<?> lVar = this.f25360i;
        if (lVar != null) {
            lVar.a(messageDigest);
        }
        this.f25359h.a(messageDigest);
        messageDigest.update(c());
        this.f25353b.e(bArr);
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f25357f == tVar.f25357f && this.f25356e == tVar.f25356e && Q3.l.e(this.f25360i, tVar.f25360i) && this.f25358g.equals(tVar.f25358g) && this.f25354c.equals(tVar.f25354c) && this.f25355d.equals(tVar.f25355d) && this.f25359h.equals(tVar.f25359h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        int iHashCode = (((((this.f25354c.hashCode() * 31) + this.f25355d.hashCode()) * 31) + this.f25356e) * 31) + this.f25357f;
        p291w3.l<?> lVar = this.f25360i;
        if (lVar != null) {
            iHashCode = (iHashCode * 31) + lVar.hashCode();
        }
        return (((iHashCode * 31) + this.f25358g.hashCode()) * 31) + this.f25359h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f25354c + ", signature=" + this.f25355d + ", width=" + this.f25356e + ", height=" + this.f25357f + ", decodedResourceClass=" + this.f25358g + ", transformation='" + this.f25360i + "', options=" + this.f25359h + '}';
    }
}
