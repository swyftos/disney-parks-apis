package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.impl.utils.futures.c;
import com.google.common.util.concurrent.f;
import java.util.UUID;
import java.util.concurrent.Executor;
import p030c2.x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f22249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WorkerParameters f22250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f22251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22253e;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        public static final class C0249a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f22254a;

            public C0249a() {
                this(androidx.work.b.f22297c);
            }

            public androidx.work.b e() {
                return this.f22254a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0249a.class != obj.getClass()) {
                    return false;
                }
                return this.f22254a.equals(((C0249a) obj).f22254a);
            }

            public int hashCode() {
                return (C0249a.class.getName().hashCode() * 31) + this.f22254a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f22254a + '}';
            }

            public C0249a(androidx.work.b bVar) {
                this.f22254a = bVar;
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
            private final androidx.work.b f22255a;

            public c() {
                this(androidx.work.b.f22297c);
            }

            public androidx.work.b e() {
                return this.f22255a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f22255a.equals(((c) obj).f22255a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f22255a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f22255a + '}';
            }

            public c(androidx.work.b bVar) {
                this.f22255a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0249a();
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
        this.f22249a = context;
        this.f22250b = workerParameters;
    }

    public final Context a() {
        return this.f22249a;
    }

    public Executor c() {
        return this.f22250b.a();
    }

    public f<p030c2.f> d() {
        c cVarU = c.u();
        cVarU.r(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVarU;
    }

    public final UUID e() {
        return this.f22250b.c();
    }

    public final b g() {
        return this.f22250b.d();
    }

    public p161m2.a h() {
        return this.f22250b.e();
    }

    public x i() {
        return this.f22250b.f();
    }

    public boolean j() {
        return this.f22253e;
    }

    public final boolean k() {
        return this.f22251c;
    }

    public final boolean l() {
        return this.f22252d;
    }

    public void n(boolean z10) {
        this.f22253e = z10;
    }

    public final void o() {
        this.f22252d = true;
    }

    public abstract f<a> p();

    public final void q() {
        this.f22251c = true;
        m();
    }

    public void m() {
    }
}
