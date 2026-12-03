package com.google.mlkit.vision.common.internal;

import H6.AbstractC0186f;
import N4.C0591k5;
import X4.AbstractC0766j;
import X4.C0758b;
import X4.C0769m;
import X4.InterfaceC0762f;
import androidx.lifecycle.h;
import androidx.lifecycle.l;
import androidx.lifecycle.v;
import com.google.android.gms.common.internal.C0815i;
import com.google.android.gms.common.internal.C0819m;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, l {
    private static final C0815i f = new C0815i("MobileVisionBase", "");
    public static final /* synthetic */ int g = 0;
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final AbstractC0186f b;
    private final C0758b c;
    private final Executor d;
    private final AbstractC0766j e;

    public MobileVisionBase(AbstractC0186f<DetectionResultT, N6.a> abstractC0186f, Executor executor) {
        this.b = abstractC0186f;
        C0758b c0758b = new C0758b();
        this.c = c0758b;
        this.d = executor;
        abstractC0186f.c();
        this.e = abstractC0186f.a(executor, new Callable() { // from class: O6.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = MobileVisionBase.g;
                return null;
            }
        }, c0758b.b()).d(new InterfaceC0762f() { // from class: com.google.mlkit.vision.common.internal.c
            @Override // X4.InterfaceC0762f
            public final void b(Exception exc) {
                MobileVisionBase.f.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, J6.a
    @v(h.a.ON_DESTROY)
    public synchronized void close() {
        if (this.a.getAndSet(true)) {
            return;
        }
        this.c.a();
        this.b.e(this.d);
    }

    public synchronized AbstractC0766j<DetectionResultT> i(final N6.a aVar) {
        C0819m.m(aVar, "InputImage can not be null");
        if (this.a.get()) {
            return C0769m.e(new MlKitException("This detector is already closed!", 14));
        }
        if (aVar.j() < 32 || aVar.f() < 32) {
            return C0769m.e(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.b.a(this.d, new Callable() { // from class: com.google.mlkit.vision.common.internal.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k(aVar);
            }
        }, this.c.b());
    }

    final /* synthetic */ Object k(N6.a aVar) throws Exception {
        C0591k5 c0591k5K = C0591k5.k("detectorTaskWithResource#run");
        c0591k5K.c();
        try {
            Object objI = this.b.i(aVar);
            c0591k5K.close();
            return objI;
        } catch (Throwable th) {
            try {
                c0591k5K.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }
}
