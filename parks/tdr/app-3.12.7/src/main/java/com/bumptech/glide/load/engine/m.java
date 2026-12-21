package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class m implements p291w3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f25315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f25317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<?> f25318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f25319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p291w3.e f25320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Class<?>, p291w3.l<?>> f25321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p291w3.h f25322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f25323j;

    m(Object obj, p291w3.e eVar, int i10, int i11, Map<Class<?>, p291w3.l<?>> map, Class<?> cls, Class<?> cls2, p291w3.h hVar) {
        this.f25315b = Q3.k.d(obj);
        this.f25320g = (p291w3.e) Q3.k.e(eVar, "Signature must not be null");
        this.f25316c = i10;
        this.f25317d = i11;
        this.f25321h = (Map) Q3.k.d(map);
        this.f25318e = (Class) Q3.k.e(cls, "Resource class must not be null");
        this.f25319f = (Class) Q3.k.e(cls2, "Transcode class must not be null");
        this.f25322i = (p291w3.h) Q3.k.d(hVar);
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f25315b.equals(mVar.f25315b) && this.f25320g.equals(mVar.f25320g) && this.f25317d == mVar.f25317d && this.f25316c == mVar.f25316c && this.f25321h.equals(mVar.f25321h) && this.f25318e.equals(mVar.f25318e) && this.f25319f.equals(mVar.f25319f) && this.f25322i.equals(mVar.f25322i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        if (this.f25323j == 0) {
            int iHashCode = this.f25315b.hashCode();
            this.f25323j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f25320g.hashCode()) * 31) + this.f25316c) * 31) + this.f25317d;
            this.f25323j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f25321h.hashCode();
            this.f25323j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f25318e.hashCode();
            this.f25323j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f25319f.hashCode();
            this.f25323j = iHashCode5;
            this.f25323j = (iHashCode5 * 31) + this.f25322i.hashCode();
        }
        return this.f25323j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f25315b + ", width=" + this.f25316c + ", height=" + this.f25317d + ", resourceClass=" + this.f25318e + ", transcodeClass=" + this.f25319f + ", signature=" + this.f25320g + ", hashCode=" + this.f25323j + ", transformations=" + this.f25321h + ", options=" + this.f25322i + '}';
    }
}
