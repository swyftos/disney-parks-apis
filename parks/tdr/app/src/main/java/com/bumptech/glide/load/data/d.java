package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: DataFetcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface d<T> {

    /* JADX INFO: compiled from: DataFetcher.java */
    public interface a<T> {
        void c(Exception exc);

        void f(T t5);
    }

    Class<T> a();

    void b();

    void cancel();

    p116x3.a d();

    void e(com.bumptech.glide.h hVar, a<? super T> aVar);
}
