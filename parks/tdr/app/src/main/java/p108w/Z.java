package p108w;

import A.c;
import A.n;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.e;
import com.google.common.util.concurrent.f;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p062m0.d;
import p062m0.h;
import p098u.O;
import p117y.p;

/* JADX INFO: compiled from: TakePictureManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Z implements e.a, f0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC1427x f20499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C1428y f20500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f20501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<T> f20502e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<f0> f20498a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f20503f = false;

    /* JADX INFO: compiled from: TakePictureManager.java */
    class a implements c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1415k f20504a;

        a(C1415k c1415k) {
            this.f20504a = c1415k;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (this.f20504a.b()) {
                return;
            }
            int iF = this.f20504a.a().get(0).f();
            if (th instanceof ImageCaptureException) {
                Z.this.f20500c.j(b.c(iF, (ImageCaptureException) th));
            } else {
                Z.this.f20500c.j(b.c(iF, new ImageCaptureException(2, "Failed to submit capture request", th)));
            }
            Z.this.f20499b.c();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            Z.this.f20499b.c();
        }
    }

    /* JADX INFO: compiled from: TakePictureManager.java */
    static abstract class b {
        b() {
        }

        static b c(int i5, ImageCaptureException imageCaptureException) {
            return new C1411g(i5, imageCaptureException);
        }

        abstract ImageCaptureException a();

        abstract int b();
    }

    public Z(InterfaceC1427x interfaceC1427x) {
        p.a();
        this.f20499b = interfaceC1427x;
        this.f20502e = new ArrayList();
    }

    public static /* synthetic */ void c(Z z4) {
        z4.f20501d = null;
        z4.g();
    }

    private f<Void> k(C1415k c1415k) {
        p.a();
        this.f20499b.b();
        f<Void> fVarA = this.f20499b.a(c1415k.a());
        n.j(fVarA, new a(c1415k), p122z.a.d());
        return fVarA;
    }

    private void l(final T t5) {
        h.i(!f());
        this.f20501d = t5;
        t5.o().b(new Runnable() { // from class: w.W
            @Override // java.lang.Runnable
            public final void run() {
                Z.c(this.f20494a);
            }
        }, p122z.a.a());
        this.f20502e.add(t5);
        t5.p().b(new Runnable() { // from class: w.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f20495a.f20502e.remove(t5);
            }
        }, p122z.a.a());
    }

    @Override // w.f0.a
    public void a(f0 f0Var) {
        p.a();
        O.a("TakePictureManager", "Add a new request for retrying.");
        this.f20498a.addFirst(f0Var);
        g();
    }

    @Override // androidx.camera.core.e.a
    public void b(androidx.camera.core.n nVar) {
        p122z.a.d().execute(new Runnable() { // from class: w.Y
            @Override // java.lang.Runnable
            public final void run() {
                this.f20497a.g();
            }
        });
    }

    public void e() {
        p.a();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", null);
        Iterator<f0> it = this.f20498a.iterator();
        while (it.hasNext()) {
            it.next().r(imageCaptureException);
        }
        this.f20498a.clear();
        Iterator it2 = new ArrayList(this.f20502e).iterator();
        while (it2.hasNext()) {
            ((T) it2.next()).l(imageCaptureException);
        }
    }

    boolean f() {
        return this.f20501d != null;
    }

    void g() {
        p.a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (f()) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
            return;
        }
        if (this.f20503f) {
            Log.d("TakePictureManager", "The class is paused.");
            return;
        }
        if (this.f20500c.h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        f0 f0VarPoll = this.f20498a.poll();
        if (f0VarPoll == null) {
            Log.d("TakePictureManager", "No new request.");
            return;
        }
        T t5 = new T(f0VarPoll, this);
        l(t5);
        d<C1415k, P> dVarE = this.f20500c.e(f0VarPoll, t5, t5.o());
        C1415k c1415k = dVarE.f18202a;
        Objects.requireNonNull(c1415k);
        P p5 = dVarE.f18203b;
        Objects.requireNonNull(p5);
        this.f20500c.m(p5);
        t5.s(k(c1415k));
    }

    public void h() {
        p.a();
        this.f20503f = true;
        T t5 = this.f20501d;
        if (t5 != null) {
            t5.m();
        }
    }

    public void i() {
        p.a();
        this.f20503f = false;
        g();
    }

    public void j(C1428y c1428y) {
        p.a();
        this.f20500c = c1428y;
        c1428y.k(this);
    }
}
