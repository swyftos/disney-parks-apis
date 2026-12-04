package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: AssetPathFetcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f15639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f15640c;

    public b(AssetManager assetManager, String str) {
        this.f15639b = assetManager;
        this.f15638a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t5 = this.f15640c;
        if (t5 == null) {
            return;
        }
        try {
            c(t5);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(T t5) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    public p116x3.a d() {
        return p116x3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(com.bumptech.glide.h hVar, d.a<? super T> aVar) {
        try {
            T tF = f(this.f15639b, this.f15638a);
            this.f15640c = tF;
            aVar.f(tF);
        } catch (IOException e5) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e5);
            }
            aVar.c(e5);
        }
    }

    protected abstract T f(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
