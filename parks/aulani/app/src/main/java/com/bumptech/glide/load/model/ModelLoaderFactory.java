package com.bumptech.glide.load.model;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ModelLoaderFactory<T, Y> {
    ModelLoader<T, Y> build(MultiModelLoaderFactory multiModelLoaderFactory);

    void teardown();
}
