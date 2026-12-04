package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f15773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends p116x3.j<DataType, ResourceType>> f15774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K3.e<ResourceType, Transcode> f15775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p062m0.e<List<Throwable>> f15776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f15777e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        p126z3.c<ResourceType> a(p126z3.c<ResourceType> cVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends p116x3.j<DataType, ResourceType>> list, K3.e<ResourceType, Transcode> eVar, p062m0.e<List<Throwable>> eVar2) {
        this.f15773a = cls;
        this.f15774b = list;
        this.f15775c = eVar;
        this.f15776d = eVar2;
        this.f15777e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private p126z3.c<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i5, int i6, p116x3.h hVar) throws GlideException {
        List<Throwable> list = (List) R3.k.d(this.f15776d.b());
        try {
            return c(eVar, i5, i6, hVar, list);
        } finally {
            this.f15776d.a(list);
        }
    }

    private p126z3.c<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i5, int i6, p116x3.h hVar, List<Throwable> list) throws GlideException {
        int size = this.f15774b.size();
        p126z3.c<ResourceType> cVarA = null;
        for (int i7 = 0; i7 < size; i7++) {
            p116x3.j<DataType, ResourceType> jVar = this.f15774b.get(i7);
            try {
                if (jVar.b(eVar.a(), hVar)) {
                    cVarA = jVar.a(eVar.a(), i5, i6, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e5) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + jVar, e5);
                }
                list.add(e5);
            }
            if (cVarA != null) {
                break;
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new GlideException(this.f15777e, new ArrayList(list));
    }

    public p126z3.c<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i5, int i6, p116x3.h hVar, a<ResourceType> aVar) throws GlideException {
        return this.f15775c.a(aVar.a(b(eVar, i5, i6, hVar)), hVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f15773a + ", decoders=" + this.f15774b + ", transcoder=" + this.f15775c + '}';
    }
}
