package G;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ProcessingException;
import java.util.Objects;
import java.util.concurrent.Executor;
import p098u.AbstractC1389j;

/* JADX INFO: renamed from: G.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InternalImageProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0367y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p098u.K f1079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p062m0.a<Throwable> f1080c;

    public C0367y(AbstractC1389j abstractC1389j) {
        p062m0.h.a(abstractC1389j.g() == 4);
        this.f1078a = abstractC1389j.c();
        p098u.K kD = abstractC1389j.d();
        Objects.requireNonNull(kD);
        this.f1079b = kD;
        this.f1080c = abstractC1389j.b();
    }

    public static /* synthetic */ Object a(final C0367y c0367y, final u.K.a aVar, final androidx.concurrent.futures.c.a aVar2) {
        c0367y.f1078a.execute(new Runnable() { // from class: G.x
            @Override // java.lang.Runnable
            public final void run() {
                C0367y.b(this.f1075a, aVar, aVar2);
            }
        });
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public static /* synthetic */ void b(C0367y c0367y, u.K.a aVar, androidx.concurrent.futures.c.a aVar2) {
        c0367y.getClass();
        try {
            aVar2.c(c0367y.f1079b.a(aVar));
        } catch (ProcessingException e5) {
            c0367y.f1080c.accept(e5);
            aVar2.f(e5);
        }
    }

    public u.K.b c(final u.K.a aVar) throws ImageCaptureException {
        try {
            return (u.K.b) androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: G.w
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(androidx.concurrent.futures.c.a aVar2) {
                    return C0367y.a(this.f1073a, aVar, aVar2);
                }
            }).get();
        } catch (Exception e5) {
            e = e5;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
