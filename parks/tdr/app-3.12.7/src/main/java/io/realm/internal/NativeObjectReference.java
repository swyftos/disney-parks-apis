package io.realm.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class NativeObjectReference extends PhantomReference<h> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static b f34706f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f34709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NativeObjectReference f34710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NativeObjectReference f34711e;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        NativeObjectReference f34712a;

        private b() {
        }

        synchronized void a(NativeObjectReference nativeObjectReference) {
            try {
                nativeObjectReference.f34710d = null;
                nativeObjectReference.f34711e = this.f34712a;
                NativeObjectReference nativeObjectReference2 = this.f34712a;
                if (nativeObjectReference2 != null) {
                    nativeObjectReference2.f34710d = nativeObjectReference;
                }
                this.f34712a = nativeObjectReference;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized void b(NativeObjectReference nativeObjectReference) {
            try {
                NativeObjectReference nativeObjectReference2 = nativeObjectReference.f34711e;
                NativeObjectReference nativeObjectReference3 = nativeObjectReference.f34710d;
                nativeObjectReference.f34711e = null;
                nativeObjectReference.f34710d = null;
                if (nativeObjectReference3 != null) {
                    nativeObjectReference3.f34711e = nativeObjectReference2;
                } else {
                    this.f34712a = nativeObjectReference2;
                }
                if (nativeObjectReference2 != null) {
                    nativeObjectReference2.f34710d = nativeObjectReference3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    NativeObjectReference(g gVar, h hVar, ReferenceQueue<? super h> referenceQueue) {
        super(hVar, referenceQueue);
        this.f34707a = hVar.getNativePtr();
        this.f34708b = hVar.getNativeFinalizerPtr();
        this.f34709c = gVar;
        f34706f.a(this);
    }

    static native void nativeCleanUp(long j10, long j11);

    void e() {
        synchronized (this.f34709c) {
            nativeCleanUp(this.f34708b, this.f34707a);
        }
        f34706f.b(this);
    }
}
