package p287w;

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
import p146l0.d;
import p146l0.h;
import p261u.O;
import p313y.p;

/* JADX INFO: compiled from: TakePictureManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Z implements e.a, f0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC5435x f57814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C5436y f57815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f57816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<T> f57817e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<f0> f57813a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f57818f = false;

    /* JADX INFO: compiled from: TakePictureManager.java */
    class a implements c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C5423k f57819a;

        a(C5423k c5423k) {
            this.f57819a = c5423k;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (this.f57819a.b()) {
                return;
            }
            int iF = this.f57819a.a().get(0).f();
            if (th instanceof ImageCaptureException) {
                Z.this.f57815c.j(b.c(iF, (ImageCaptureException) th));
            } else {
                Z.this.f57815c.j(b.c(iF, new ImageCaptureException(2, "Failed to submit capture request", th)));
            }
            Z.this.f57814b.c();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            Z.this.f57814b.c();
        }
    }

    /* JADX INFO: compiled from: TakePictureManager.java */
    static abstract class b {
        b() {
        }

        static b c(int i10, ImageCaptureException imageCaptureException) {
            return new C5419g(i10, imageCaptureException);
        }

        abstract ImageCaptureException a();

        abstract int b();
    }

    public Z(InterfaceC5435x interfaceC5435x) {
        p.a();
        this.f57814b = interfaceC5435x;
        this.f57817e = new ArrayList();
    }

    public static /* synthetic */ void c(Z z10) {
        z10.f57816d = null;
        z10.g();
    }

    private f<Void> k(C5423k c5423k) {
        p.a();
        this.f57814b.b();
        f<Void> fVarA = this.f57814b.a(c5423k.a());
        n.j(fVarA, new a(c5423k), p326z.a.d());
        return fVarA;
    }

    private void l(final T t10) {
        h.i(!f());
        this.f57816d = t10;
        t10.o().i(new Runnable() { // from class: w.W
            @Override // java.lang.Runnable
            public final void run() {
                Z.c(this.f57809a);
            }
        }, p326z.a.a());
        this.f57817e.add(t10);
        t10.p().i(new Runnable() { // from class: w.X
            @Override // java.lang.Runnable
            public final void run() {
                this.f57810a.f57817e.remove(t10);
            }
        }, p326z.a.a());
    }

    @Override // w.f0.a
    public void a(f0 f0Var) {
        p.a();
        O.a("TakePictureManager", "Add a new request for retrying.");
        this.f57813a.addFirst(f0Var);
        g();
    }

    @Override // androidx.camera.core.e.a
    public void b(androidx.camera.core.n nVar) {
        p326z.a.d().execute(new Runnable() { // from class: w.Y
            @Override // java.lang.Runnable
            public final void run() {
                this.f57812a.g();
            }
        });
    }

    public void e() {
        p.a();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", null);
        Iterator<f0> it = this.f57813a.iterator();
        while (it.hasNext()) {
            it.next().r(imageCaptureException);
        }
        this.f57813a.clear();
        Iterator it2 = new ArrayList(this.f57817e).iterator();
        while (it2.hasNext()) {
            ((T) it2.next()).l(imageCaptureException);
        }
    }

    boolean f() {
        return this.f57816d != null;
    }

    void g() {
        p.a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (f()) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
            return;
        }
        if (this.f57818f) {
            Log.d("TakePictureManager", "The class is paused.");
            return;
        }
        if (this.f57815c.h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
            return;
        }
        f0 f0VarPoll = this.f57813a.poll();
        if (f0VarPoll == null) {
            Log.d("TakePictureManager", "No new request.");
            return;
        }
        T t10 = new T(f0VarPoll, this);
        l(t10);
        d<C5423k, P> dVarE = this.f57815c.e(f0VarPoll, t10, t10.o());
        C5423k c5423k = dVarE.f47324a;
        Objects.requireNonNull(c5423k);
        P p10 = dVarE.f47325b;
        Objects.requireNonNull(p10);
        this.f57815c.m(p10);
        t10.s(k(c5423k));
    }

    public void h() {
        p.a();
        this.f57818f = true;
        T t10 = this.f57816d;
        if (t10 != null) {
            t10.m();
        }
    }

    public void i() {
        p.a();
        this.f57818f = false;
        g();
    }

    public void j(C5436y c5436y) {
        p.a();
        this.f57815c = c5436y;
        c5436y.k(this);
    }
}
