package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.C0819m;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0789h<L> {
    private final Executor a;
    private volatile Object b;
    private volatile a c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static final class a<L> {
        private final Object a;
        private final String b;

        a(L l, String str) {
            this.a = l;
            this.b = str;
        }

        public String a() {
            return this.b + "@" + System.identityHashCode(this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b.equals(aVar.b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 31) + this.b.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.h$b */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface b<L> {
        void a(L l);

        void b();
    }

    C0789h(Looper looper, L l, String str) {
        this.a = new C4.a(looper);
        this.b = C0819m.m(l, "Listener must not be null");
        this.c = new a(l, C0819m.f(str));
    }

    public void a() {
        this.b = null;
        this.c = null;
    }

    public a<L> b() {
        return this.c;
    }

    public void c(final b<? super L> bVar) {
        C0819m.m(bVar, "Notifier must not be null");
        this.a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.S
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void d(b bVar) {
        Object obj = this.b;
        if (obj == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e) {
            bVar.b();
            throw e;
        }
    }

    C0789h(Executor executor, L l, String str) {
        this.a = (Executor) C0819m.m(executor, "Executor must not be null");
        this.b = C0819m.m(l, "Listener must not be null");
        this.c = new a(l, C0819m.f(str));
    }
}
