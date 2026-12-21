package G;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ProcessingException;
import java.util.Objects;
import java.util.concurrent.Executor;
import p261u.AbstractC5138j;

/* JADX INFO: renamed from: G.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InternalImageProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C0821y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p261u.K f2220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p146l0.a<Throwable> f2221c;

    public C0821y(AbstractC5138j abstractC5138j) {
        p146l0.h.a(abstractC5138j.g() == 4);
        this.f2219a = abstractC5138j.c();
        p261u.K kD = abstractC5138j.d();
        Objects.requireNonNull(kD);
        this.f2220b = kD;
        this.f2221c = abstractC5138j.b();
    }

    public static /* synthetic */ Object a(final C0821y c0821y, final u.K.a aVar, final androidx.concurrent.futures.c.a aVar2) {
        c0821y.f2219a.execute(new Runnable() { // from class: G.x
            @Override // java.lang.Runnable
            public final void run() {
                C0821y.b(this.f2216a, aVar, aVar2);
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public static /* synthetic */ void b(C0821y c0821y, u.K.a aVar, androidx.concurrent.futures.c.a aVar2) {
        c0821y.getClass();
        try {
            aVar2.c(c0821y.f2220b.a(aVar));
        } catch (ProcessingException e10) {
            c0821y.f2221c.accept(e10);
            aVar2.f(e10);
        }
    }

    public u.K.b c(final u.K.a aVar) throws ImageCaptureException {
        try {
            return (u.K.b) androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: G.w
                @Override // androidx.concurrent.futures.c.InterfaceC0199c
                public final Object a(androidx.concurrent.futures.c.a aVar2) {
                    return C0821y.a(this.f2214a, aVar, aVar2);
                }
            }).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
