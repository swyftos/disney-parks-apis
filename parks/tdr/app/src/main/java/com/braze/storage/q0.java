package com.braze.storage;

import com.braze.enums.DataStoreKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q0 implements Ka.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f15272a;

    public q0(DataStoreKey dataStoreKey) {
        this.f15272a = dataStoreKey;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Key " + this.f15272a.getKey() + " is not a MAP type. Cannot write key:" + this.f15272a.getKey();
    }
}
