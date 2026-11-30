package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e8 implements b31 {
    public static final e8 a = new e8();

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        List list = (List) obj;
        vc0.j(list, "internalLenses");
        fu0.a.a("DefaultLensPrefetcher", "Query returned [" + list.size() + "] lenses", new Object[0]);
        return !list.isEmpty();
    }
}
