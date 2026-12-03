package io.realm.internal;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: NativeContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class g {
    private static final ReferenceQueue<h> a;
    private static final Thread b;
    public static final g c;

    static {
        ReferenceQueue<h> referenceQueue = new ReferenceQueue<>();
        a = referenceQueue;
        Thread thread = new Thread(new e(referenceQueue));
        b = thread;
        c = new g();
        thread.setName("RealmFinalizingDaemon");
        thread.start();
    }

    public void a(h hVar) {
        new NativeObjectReference(this, hVar, a);
    }
}
