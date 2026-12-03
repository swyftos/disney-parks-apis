package io.realm.internal;

import io.realm.F;

/* JADX INFO: compiled from: StatefulCollectionChangeSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class r implements F {
    private final F a;
    private final Throwable b;
    private final F.b c;

    public r(OsCollectionChangeSet osCollectionChangeSet) {
        this.a = osCollectionChangeSet;
        boolean zF = osCollectionChangeSet.f();
        Throwable thC = osCollectionChangeSet.c();
        this.b = thC;
        if (thC != null) {
            this.c = F.b.ERROR;
        } else {
            this.c = zF ? F.b.INITIAL : F.b.UPDATE;
        }
    }
}
