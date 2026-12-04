package io.realm.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class NativeObjectReference extends PhantomReference<h> {
    private static b f = new b();
    private final long a;
    private final long b;
    private final g c;
    private NativeObjectReference d;
    private NativeObjectReference e;

    private static class b {
        NativeObjectReference a;

        private b() {
        }

        synchronized void a(NativeObjectReference nativeObjectReference) {
            try {
                nativeObjectReference.d = null;
                nativeObjectReference.e = this.a;
                NativeObjectReference nativeObjectReference2 = this.a;
                if (nativeObjectReference2 != null) {
                    nativeObjectReference2.d = nativeObjectReference;
                }
                this.a = nativeObjectReference;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized void b(NativeObjectReference nativeObjectReference) {
            try {
                NativeObjectReference nativeObjectReference2 = nativeObjectReference.e;
                NativeObjectReference nativeObjectReference3 = nativeObjectReference.d;
                nativeObjectReference.e = null;
                nativeObjectReference.d = null;
                if (nativeObjectReference3 != null) {
                    nativeObjectReference3.e = nativeObjectReference2;
                } else {
                    this.a = nativeObjectReference2;
                }
                if (nativeObjectReference2 != null) {
                    nativeObjectReference2.d = nativeObjectReference3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    NativeObjectReference(g gVar, h hVar, ReferenceQueue<? super h> referenceQueue) {
        super(hVar, referenceQueue);
        this.a = hVar.getNativePtr();
        this.b = hVar.getNativeFinalizerPtr();
        this.c = gVar;
        f.a(this);
    }

    static native void nativeCleanUp(long j, long j2);

    void e() {
        synchronized (this.c) {
            nativeCleanUp(this.b, this.a);
        }
        f.b(this);
    }
}
