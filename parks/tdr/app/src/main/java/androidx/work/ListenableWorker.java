package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.impl.utils.futures.c;
import com.google.common.util.concurrent.f;
import java.util.UUID;
import java.util.concurrent.Executor;
import p019d2.x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f12897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WorkerParameters f12898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f12899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12901e;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        public static final class C0133a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f12902a;

            public C0133a() {
                this(androidx.work.b.f12945c);
            }

            public androidx.work.b e() {
                return this.f12902a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0133a.class != obj.getClass()) {
                    return false;
                }
                return this.f12902a.equals(((C0133a) obj).f12902a);
            }

            public int hashCode() {
                return (C0133a.class.getName().hashCode() * 31) + this.f12902a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f12902a + '}';
            }

            public C0133a(androidx.work.b bVar) {
                this.f12902a = bVar;
            }
        }

        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f12903a;

            public c() {
                this(androidx.work.b.f12945c);
            }

            public androidx.work.b e() {
                return this.f12903a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f12903a.equals(((c) obj).f12903a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f12903a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f12903a + '}';
            }

            public c(androidx.work.b bVar) {
                this.f12903a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0133a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new c();
        }

        public static a d(androidx.work.b bVar) {
            return new c(bVar);
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f12897a = context;
        this.f12898b = workerParameters;
    }

    public final Context a() {
        return this.f12897a;
    }

    public Executor c() {
        return this.f12898b.a();
    }

    public f<p019d2.f> d() {
        c cVarU = c.u();
        cVarU.r(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVarU;
    }

    public final UUID e() {
        return this.f12898b.c();
    }

    public final b g() {
        return this.f12898b.d();
    }

    public p068n2.a h() {
        return this.f12898b.e();
    }

    public x i() {
        return this.f12898b.f();
    }

    public boolean j() {
        return this.f12901e;
    }

    public final boolean k() {
        return this.f12899c;
    }

    public final boolean l() {
        return this.f12900d;
    }

    public void n(boolean z4) {
        this.f12901e = z4;
    }

    public final void o() {
        this.f12900d = true;
    }

    public abstract f<a> p();

    public final void q() {
        this.f12899c = true;
        m();
    }

    public void m() {
    }
}
