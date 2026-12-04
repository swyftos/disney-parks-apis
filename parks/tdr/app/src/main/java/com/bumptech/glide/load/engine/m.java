package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class m implements p116x3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<?> f15840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f15841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p116x3.e f15842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Class<?>, p116x3.l<?>> f15843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p116x3.h f15844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15845j;

    m(Object obj, p116x3.e eVar, int i5, int i6, Map<Class<?>, p116x3.l<?>> map, Class<?> cls, Class<?> cls2, p116x3.h hVar) {
        this.f15837b = R3.k.d(obj);
        this.f15842g = (p116x3.e) R3.k.e(eVar, "Signature must not be null");
        this.f15838c = i5;
        this.f15839d = i6;
        this.f15843h = (Map) R3.k.d(map);
        this.f15840e = (Class) R3.k.e(cls, "Resource class must not be null");
        this.f15841f = (Class) R3.k.e(cls2, "Transcode class must not be null");
        this.f15844i = (p116x3.h) R3.k.d(hVar);
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f15837b.equals(mVar.f15837b) && this.f15842g.equals(mVar.f15842g) && this.f15839d == mVar.f15839d && this.f15838c == mVar.f15838c && this.f15843h.equals(mVar.f15843h) && this.f15840e.equals(mVar.f15840e) && this.f15841f.equals(mVar.f15841f) && this.f15844i.equals(mVar.f15844i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        if (this.f15845j == 0) {
            int iHashCode = this.f15837b.hashCode();
            this.f15845j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f15842g.hashCode()) * 31) + this.f15838c) * 31) + this.f15839d;
            this.f15845j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f15843h.hashCode();
            this.f15845j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f15840e.hashCode();
            this.f15845j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f15841f.hashCode();
            this.f15845j = iHashCode5;
            this.f15845j = (iHashCode5 * 31) + this.f15844i.hashCode();
        }
        return this.f15845j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f15837b + ", width=" + this.f15838c + ", height=" + this.f15839d + ", resourceClass=" + this.f15840e + ", transcodeClass=" + this.f15841f + ", signature=" + this.f15842g + ", hashCode=" + this.f15845j + ", transformations=" + this.f15843h + ", options=" + this.f15844i + '}';
    }
}
