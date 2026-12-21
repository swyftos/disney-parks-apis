package io.realm.internal;

import io.realm.F;

/* JADX INFO: compiled from: StatefulCollectionChangeSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class r implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f34909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f34910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F.b f34911c;

    public r(OsCollectionChangeSet osCollectionChangeSet) {
        this.f34909a = osCollectionChangeSet;
        boolean zF = osCollectionChangeSet.f();
        Throwable thC = osCollectionChangeSet.c();
        this.f34910b = thC;
        if (thC != null) {
            this.f34911c = F.b.ERROR;
        } else {
            this.f34911c = zF ? F.b.INITIAL : F.b.UPDATE;
        }
    }
}
