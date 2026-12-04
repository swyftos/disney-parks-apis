package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f15855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p062m0.e<List<Throwable>> f15856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f15857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f15858d;

    public q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, p062m0.e<List<Throwable>> eVar) {
        this.f15855a = cls;
        this.f15856b = eVar;
        this.f15857c = (List) R3.k.c(list);
        this.f15858d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private p126z3.c<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, p116x3.h hVar, int i5, int i6, i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f15857c.size();
        p126z3.c<Transcode> cVarA = null;
        for (int i7 = 0; i7 < size; i7++) {
            try {
                cVarA = this.f15857c.get(i7).a(eVar, i5, i6, hVar, aVar);
            } catch (GlideException e5) {
                list.add(e5);
            }
            if (cVarA != null) {
                break;
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new GlideException(this.f15858d, new ArrayList(list));
    }

    public p126z3.c<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, p116x3.h hVar, int i5, int i6, i.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) R3.k.d(this.f15856b.b());
        try {
            return b(eVar, hVar, i5, i6, aVar, list);
        } finally {
            this.f15856b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f15857c.toArray()) + '}';
    }
}
