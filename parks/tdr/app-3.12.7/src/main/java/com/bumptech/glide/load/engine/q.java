package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f25333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p146l0.e<List<Throwable>> f25334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f25335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f25336d;

    public q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, p146l0.e<List<Throwable>> eVar) {
        this.f25333a = cls;
        this.f25334b = eVar;
        this.f25335c = (List) Q3.k.c(list);
        this.f25336d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private p317y3.c<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, p291w3.h hVar, int i10, int i11, i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f25335c.size();
        p317y3.c<Transcode> cVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                cVarA = this.f25335c.get(i12).a(eVar, i10, i11, hVar, aVar);
            } catch (GlideException e10) {
                list.add(e10);
            }
            if (cVarA != null) {
                break;
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new GlideException(this.f25336d, new ArrayList(list));
    }

    public p317y3.c<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, p291w3.h hVar, int i10, int i11, i.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) Q3.k.d(this.f25334b.b());
        try {
            return b(eVar, hVar, i10, i11, aVar, list);
        } finally {
            this.f25334b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f25335c.toArray()) + '}';
    }
}
