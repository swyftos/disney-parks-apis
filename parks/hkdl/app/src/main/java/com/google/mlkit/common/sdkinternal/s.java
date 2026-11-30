package com.google.mlkit.common.sdkinternal;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class s extends PhantomReference implements a.InterfaceC0034a {
    private final Set a;
    private final Runnable b;

    /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.a = set;
        this.b = runnable;
    }

    @Override // com.google.mlkit.common.sdkinternal.a.InterfaceC0034a
    public final void a() {
        if (this.a.remove(this)) {
            clear();
            this.b.run();
        }
    }
}
