package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import java.util.concurrent.atomic.AtomicInteger;
import p261u.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class DeferrableSurface {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f16751k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f16752l = O.f("DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicInteger f16753m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicInteger f16754n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f16758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f16759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f16760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f16761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Size f16762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f16763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Class<?> f16764j;

    public static final class SurfaceClosedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        DeferrableSurface f16765a;

        public SurfaceClosedException(String str, DeferrableSurface deferrableSurface) {
            super(str);
            this.f16765a = deferrableSurface;
        }

        public DeferrableSurface a() {
            return this.f16765a;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f16751k, 0);
    }

    public static /* synthetic */ Object a(DeferrableSurface deferrableSurface, androidx.concurrent.futures.c.a aVar) {
        synchronized (deferrableSurface.f16755a) {
            deferrableSurface.f16758d = aVar;
        }
        return "DeferrableSurface-termination(" + deferrableSurface + ")";
    }

    public static /* synthetic */ Object b(DeferrableSurface deferrableSurface, androidx.concurrent.futures.c.a aVar) {
        synchronized (deferrableSurface.f16755a) {
            deferrableSurface.f16760f = aVar;
        }
        return "DeferrableSurface-close(" + deferrableSurface + ")";
    }

    public static /* synthetic */ void c(DeferrableSurface deferrableSurface, String str) {
        deferrableSurface.getClass();
        try {
            deferrableSurface.f16759e.get();
            deferrableSurface.n("Surface terminated", f16754n.decrementAndGet(), f16753m.get());
        } catch (Exception e10) {
            O.c("DeferrableSurface", "Unexpected surface termination for " + deferrableSurface + "\nStack Trace:\n" + str);
            synchronized (deferrableSurface.f16755a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.f16757c), Integer.valueOf(deferrableSurface.f16756b)), e10);
            }
        }
    }

    private void n(String str, int i10, int i11) {
        if (!f16752l && O.f("DeferrableSurface")) {
            O.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        O.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void d() {
        androidx.concurrent.futures.c.a<Void> aVar;
        synchronized (this.f16755a) {
            try {
                if (this.f16757c) {
                    aVar = null;
                } else {
                    this.f16757c = true;
                    this.f16760f.c(null);
                    if (this.f16756b == 0) {
                        aVar = this.f16758d;
                        this.f16758d = null;
                    } else {
                        aVar = null;
                    }
                    if (O.f("DeferrableSurface")) {
                        O.a("DeferrableSurface", "surface closed,  useCount=" + this.f16756b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        androidx.concurrent.futures.c.a<Void> aVar;
        synchronized (this.f16755a) {
            try {
                int i10 = this.f16756b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f16756b = i11;
                if (i11 == 0 && this.f16757c) {
                    aVar = this.f16758d;
                    this.f16758d = null;
                } else {
                    aVar = null;
                }
                if (O.f("DeferrableSurface")) {
                    O.a("DeferrableSurface", "use count-1,  useCount=" + this.f16756b + " closed=" + this.f16757c + " " + this);
                    if (this.f16756b == 0) {
                        n("Surface no longer in use", f16754n.get(), f16753m.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public com.google.common.util.concurrent.f<Void> f() {
        return A.n.s(this.f16761g);
    }

    public Class<?> g() {
        return this.f16764j;
    }

    public Size h() {
        return this.f16762h;
    }

    public int i() {
        return this.f16763i;
    }

    public final com.google.common.util.concurrent.f<Surface> j() {
        synchronized (this.f16755a) {
            try {
                if (this.f16757c) {
                    return A.n.n(new SurfaceClosedException("DeferrableSurface already closed.", this));
                }
                return o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return A.n.s(this.f16759e);
    }

    public void l() throws SurfaceClosedException {
        synchronized (this.f16755a) {
            try {
                int i10 = this.f16756b;
                if (i10 == 0 && this.f16757c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.f16756b = i10 + 1;
                if (O.f("DeferrableSurface")) {
                    if (this.f16756b == 1) {
                        n("New surface in use", f16754n.get(), f16753m.incrementAndGet());
                    }
                    O.a("DeferrableSurface", "use count+1, useCount=" + this.f16756b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f16755a) {
            z10 = this.f16757c;
        }
        return z10;
    }

    protected abstract com.google.common.util.concurrent.f<Surface> o();

    public void p(Class<?> cls) {
        this.f16764j = cls;
    }

    public DeferrableSurface(Size size, int i10) {
        this.f16755a = new Object();
        this.f16756b = 0;
        this.f16757c = false;
        this.f16762h = size;
        this.f16763i = i10;
        com.google.common.util.concurrent.f<Void> fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: x.I
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return DeferrableSurface.a(this.f59935a, aVar);
            }
        });
        this.f16759e = fVarA;
        this.f16761g = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: x.J
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return DeferrableSurface.b(this.f59936a, aVar);
            }
        });
        if (O.f("DeferrableSurface")) {
            n("Surface created", f16754n.incrementAndGet(), f16753m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            fVarA.i(new Runnable() { // from class: x.K
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface.c(this.f59937a, stackTraceString);
                }
            }, p326z.a.a());
        }
    }
}
