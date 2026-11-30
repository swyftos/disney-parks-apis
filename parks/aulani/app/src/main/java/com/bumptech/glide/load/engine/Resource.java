package com.bumptech.glide.load.engine;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface Resource<Z> {
    Z get();

    Class<Z> getResourceClass();

    int getSize();

    void recycle();
}
