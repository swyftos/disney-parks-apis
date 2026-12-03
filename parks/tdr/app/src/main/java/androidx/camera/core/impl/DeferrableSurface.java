package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import java.util.concurrent.atomic.AtomicInteger;
import p098u.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class DeferrableSurface {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f7399k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f7400l = O.f("DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicInteger f7401m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicInteger f7402n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f7406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f7407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.concurrent.futures.c.a<Void> f7408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f7409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Size f7410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f7411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Class<?> f7412j;

    public static final class SurfaceClosedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        DeferrableSurface f7413a;

        public SurfaceClosedException(String str, DeferrableSurface deferrableSurface) {
            super(str);
            this.f7413a = deferrableSurface;
        }

        public DeferrableSurface a() {
            return this.f7413a;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f7399k, 0);
    }

    public static /* synthetic */ Object a(DeferrableSurface deferrableSurface, androidx.concurrent.futures.c.a aVar) {
        synchronized (deferrableSurface.f7403a) {
            deferrableSurface.f7406d = aVar;
        }
        return "DeferrableSurface-termination(" + deferrableSurface + ")";
    }

    public static /* synthetic */ Object b(DeferrableSurface deferrableSurface, androidx.concurrent.futures.c.a aVar) {
        synchronized (deferrableSurface.f7403a) {
            deferrableSurface.f7408f = aVar;
        }
        return "DeferrableSurface-close(" + deferrableSurface + ")";
    }

    public static /* synthetic */ void c(DeferrableSurface deferrableSurface, String str) {
        deferrableSurface.getClass();
        try {
            deferrableSurface.f7407e.get();
            deferrableSurface.n("Surface terminated", f7402n.decrementAndGet(), f7401m.get());
        } catch (Exception e5) {
            O.c("DeferrableSurface", "Unexpected surface termination for " + deferrableSurface + "\nStack Trace:\n" + str);
            synchronized (deferrableSurface.f7403a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.f7405c), Integer.valueOf(deferrableSurface.f7404b)), e5);
            }
        }
    }

    private void n(String str, int i5, int i6) {
        if (!f7400l && O.f("DeferrableSurface")) {
            O.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        O.a("DeferrableSurface", str + "[total_surfaces=" + i5 + ", used_surfaces=" + i6 + "](" + this + "}");
    }

    public void d() {
        androidx.concurrent.futures.c.a<Void> aVar;
        synchronized (this.f7403a) {
            try {
                if (this.f7405c) {
                    aVar = null;
                } else {
                    this.f7405c = true;
                    this.f7408f.c(null);
                    if (this.f7404b == 0) {
                        aVar = this.f7406d;
                        this.f7406d = null;
                    } else {
                        aVar = null;
                    }
                    if (O.f("DeferrableSurface")) {
                        O.a("DeferrableSurface", "surface closed,  useCount=" + this.f7404b + " closed=true " + this);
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
        synchronized (this.f7403a) {
            try {
                int i5 = this.f7404b;
                if (i5 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i6 = i5 - 1;
                this.f7404b = i6;
                if (i6 == 0 && this.f7405c) {
                    aVar = this.f7406d;
                    this.f7406d = null;
                } else {
                    aVar = null;
                }
                if (O.f("DeferrableSurface")) {
                    O.a("DeferrableSurface", "use count-1,  useCount=" + this.f7404b + " closed=" + this.f7405c + " " + this);
                    if (this.f7404b == 0) {
                        n("Surface no longer in use", f7402n.get(), f7401m.decrementAndGet());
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
        return A.n.s(this.f7409g);
    }

    public Class<?> g() {
        return this.f7412j;
    }

    public Size h() {
        return this.f7410h;
    }

    public int i() {
        return this.f7411i;
    }

    public final com.google.common.util.concurrent.f<Surface> j() {
        synchronized (this.f7403a) {
            try {
                if (this.f7405c) {
                    return A.n.n(new SurfaceClosedException("DeferrableSurface already closed.", this));
                }
                return o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.f<Void> k() {
        return A.n.s(this.f7407e);
    }

    public void l() throws SurfaceClosedException {
        synchronized (this.f7403a) {
            try {
                int i5 = this.f7404b;
                if (i5 == 0 && this.f7405c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.f7404b = i5 + 1;
                if (O.f("DeferrableSurface")) {
                    if (this.f7404b == 1) {
                        n("New surface in use", f7402n.get(), f7401m.incrementAndGet());
                    }
                    O.a("DeferrableSurface", "use count+1, useCount=" + this.f7404b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m() {
        boolean z4;
        synchronized (this.f7403a) {
            z4 = this.f7405c;
        }
        return z4;
    }

    protected abstract com.google.common.util.concurrent.f<Surface> o();

    public void p(Class<?> cls) {
        this.f7412j = cls;
    }

    public DeferrableSurface(Size size, int i5) {
        this.f7403a = new Object();
        this.f7404b = 0;
        this.f7405c = false;
        this.f7410h = size;
        this.f7411i = i5;
        com.google.common.util.concurrent.f<Void> fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: x.I
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return DeferrableSurface.a(this.f21140a, aVar);
            }
        });
        this.f7407e = fVarA;
        this.f7409g = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: x.J
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return DeferrableSurface.b(this.f21141a, aVar);
            }
        });
        if (O.f("DeferrableSurface")) {
            n("Surface created", f7402n.incrementAndGet(), f7401m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            fVarA.b(new Runnable() { // from class: x.K
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface.c(this.f21142a, stackTraceString);
                }
            }, p122z.a.a());
        }
    }
}
