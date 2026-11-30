package com.google.common.cache;

import com.google.common.base.w;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class o {
    private static final w<n> a;

    class a implements w<n> {
        a() {
        }

        @Override // com.google.common.base.w
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n get() {
            return new p();
        }
    }

    class b implements w<n> {
        b() {
        }

        @Override // com.google.common.base.w
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n get() {
            return new c(null);
        }
    }

    private static final class c extends AtomicLong implements n {
        private c() {
        }

        @Override // com.google.common.cache.n
        public void a() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.n
        public void add(long j) {
            getAndAdd(j);
        }

        @Override // com.google.common.cache.n
        public long sum() {
            return get();
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    static {
        w<n> bVar;
        try {
            new p();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        a = bVar;
    }

    public static n a() {
        return a.get();
    }
}
