package com.google.mlkit.vision.common.internal;

import D6.AbstractC0766f;
import M4.C1550k5;
import W4.AbstractC2002j;
import W4.C1994b;
import W4.C2005m;
import W4.InterfaceC1998f;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.v;
import com.google.android.gms.common.internal.C2604i;
import com.google.android.gms.common.internal.C2608m;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, InterfaceC2339l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C2604i f32337f = new C2604i("MobileVisionBase", "");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f32338g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f32339a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0766f f32340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1994b f32341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f32342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC2002j f32343e;

    public MobileVisionBase(AbstractC0766f<DetectionResultT, J6.a> abstractC0766f, Executor executor) {
        this.f32340b = abstractC0766f;
        C1994b c1994b = new C1994b();
        this.f32341c = c1994b;
        this.f32342d = executor;
        abstractC0766f.c();
        this.f32343e = abstractC0766f.a(executor, new Callable() { // from class: K6.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i10 = MobileVisionBase.f32338g;
                return null;
            }
        }, c1994b.b()).d(new InterfaceC1998f() { // from class: com.google.mlkit.vision.common.internal.c
            @Override // W4.InterfaceC1998f
            public final void b(Exception exc) {
                MobileVisionBase.f32337f.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, F6.a
    @v(AbstractC2335h.a.ON_DESTROY)
    public synchronized void close() {
        if (this.f32339a.getAndSet(true)) {
            return;
        }
        this.f32341c.a();
        this.f32340b.e(this.f32342d);
    }

    public synchronized AbstractC2002j<DetectionResultT> i(final J6.a aVar) {
        C2608m.m(aVar, "InputImage can not be null");
        if (this.f32339a.get()) {
            return C2005m.e(new MlKitException("This detector is already closed!", 14));
        }
        if (aVar.j() < 32 || aVar.f() < 32) {
            return C2005m.e(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.f32340b.a(this.f32342d, new Callable() { // from class: com.google.mlkit.vision.common.internal.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f32348a.k(aVar);
            }
        }, this.f32341c.b());
    }

    final /* synthetic */ Object k(J6.a aVar) throws Exception {
        C1550k5 c1550k5K = C1550k5.k("detectorTaskWithResource#run");
        c1550k5K.c();
        try {
            Object objI = this.f32340b.i(aVar);
            c1550k5K.close();
            return objI;
        } catch (Throwable th) {
            try {
                c1550k5K.close();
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
