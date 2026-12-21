package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2578h<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f26477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f26478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a f26479c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26481b;

        a(L l10, String str) {
            this.f26480a = l10;
            this.f26481b = str;
        }

        public String a() {
            return this.f26481b + "@" + System.identityHashCode(this.f26480a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26480a == aVar.f26480a && this.f26481b.equals(aVar.f26481b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f26480a) * 31) + this.f26481b.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface b<L> {
        void a(L l10);

        void b();
    }

    C2578h(Looper looper, L l10, String str) {
        this.f26477a = new B4.a(looper);
        this.f26478b = C2608m.m(l10, "Listener must not be null");
        this.f26479c = new a(l10, C2608m.f(str));
    }

    public void a() {
        this.f26478b = null;
        this.f26479c = null;
    }

    public a<L> b() {
        return this.f26479c;
    }

    public void c(final b<? super L> bVar) {
        C2608m.m(bVar, "Notifier must not be null");
        this.f26477a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.S
            @Override // java.lang.Runnable
            public final void run() {
                this.f26422a.d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void d(b bVar) {
        Object obj = this.f26478b;
        if (obj == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e10) {
            bVar.b();
            throw e10;
        }
    }

    C2578h(Executor executor, L l10, String str) {
        this.f26477a = (Executor) C2608m.m(executor, "Executor must not be null");
        this.f26478b = C2608m.m(l10, "Listener must not be null");
        this.f26479c = new a(l10, C2608m.f(str));
    }
}
