package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class e<DataType> implements B3.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p116x3.d<DataType> f15698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f15699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p116x3.h f15700c;

    e(p116x3.d<DataType> dVar, DataType datatype, p116x3.h hVar) {
        this.f15698a = dVar;
        this.f15699b = datatype;
        this.f15700c = hVar;
    }

    @Override // B3.a.b
    public boolean a(File file) {
        return this.f15698a.b(this.f15699b, file, this.f15700c);
    }
}
