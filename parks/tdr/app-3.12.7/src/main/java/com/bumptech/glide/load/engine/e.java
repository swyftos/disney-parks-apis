package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class e<DataType> implements A3.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p291w3.d<DataType> f25176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f25177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p291w3.h f25178c;

    e(p291w3.d<DataType> dVar, DataType datatype, p291w3.h hVar) {
        this.f25176a = dVar;
        this.f25177b = datatype;
        this.f25178c = hVar;
    }

    @Override // A3.a.b
    public boolean a(File file) {
        return this.f25176a.b(this.f25177b, file, this.f25178c);
    }
}
