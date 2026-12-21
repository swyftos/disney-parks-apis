package io.realm.internal;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: NativeContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ReferenceQueue<h> f34833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Thread f34834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f34835c;

    static {
        ReferenceQueue<h> referenceQueue = new ReferenceQueue<>();
        f34833a = referenceQueue;
        Thread thread = new Thread(new e(referenceQueue));
        f34834b = thread;
        f34835c = new g();
        thread.setName("RealmFinalizingDaemon");
        thread.start();
    }

    public void a(h hVar) {
        new NativeObjectReference(this, hVar, f34833a);
    }
}
