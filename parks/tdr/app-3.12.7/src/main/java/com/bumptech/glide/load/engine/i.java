package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f25251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends p291w3.j<DataType, ResourceType>> f25252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J3.e<ResourceType, Transcode> f25253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p146l0.e<List<Throwable>> f25254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f25255e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        p317y3.c<ResourceType> a(p317y3.c<ResourceType> cVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends p291w3.j<DataType, ResourceType>> list, J3.e<ResourceType, Transcode> eVar, p146l0.e<List<Throwable>> eVar2) {
        this.f25251a = cls;
        this.f25252b = list;
        this.f25253c = eVar;
        this.f25254d = eVar2;
        this.f25255e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private p317y3.c<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, p291w3.h hVar) throws GlideException {
        List<Throwable> list = (List) Q3.k.d(this.f25254d.b());
        try {
            return c(eVar, i10, i11, hVar, list);
        } finally {
            this.f25254d.a(list);
        }
    }

    private p317y3.c<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, p291w3.h hVar, List<Throwable> list) throws GlideException {
        int size = this.f25252b.size();
        p317y3.c<ResourceType> cVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            p291w3.j<DataType, ResourceType> jVar = this.f25252b.get(i12);
            try {
                if (jVar.b(eVar.a(), hVar)) {
                    cVarA = jVar.a(eVar.a(), i10, i11, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + jVar, e10);
                }
                list.add(e10);
            }
            if (cVarA != null) {
                break;
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new GlideException(this.f25255e, new ArrayList(list));
    }

    public p317y3.c<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, p291w3.h hVar, a<ResourceType> aVar) throws GlideException {
        return this.f25253c.a(aVar.a(b(eVar, i10, i11, hVar)), hVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f25251a + ", decoders=" + this.f25252b + ", transcoder=" + this.f25253c + '}';
    }
}
