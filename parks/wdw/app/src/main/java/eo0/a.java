package eo0;

import java.util.NoSuchElementException;
import xn0.c;
import xn0.d;
import xn0.f;
import xn0.g;
import yn0.b;

/* JADX INFO: loaded from: classes31.dex */
public final class a<T> extends f<T> {
    final c<? extends T> a;
    final T b;

    /* JADX INFO: renamed from: eo0.a$a, reason: collision with other inner class name */
    static final class C0011a<T> implements d<T>, b {
        final g<? super T> a;
        final T b;
        b c;
        T d;
        boolean e;

        C0011a(g<? super T> gVar, T t) {
            this.a = gVar;
            this.b = t;
        }

        @Override // xn0.d
        public void a(b bVar) {
            if (bo0.b.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.a(this);
            }
        }

        @Override // yn0.b
        public void dispose() {
            this.c.dispose();
        }

        @Override // xn0.d
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            T t = this.d;
            this.d = null;
            if (t == null) {
                t = this.b;
            }
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // xn0.d
        public void onError(Throwable th) {
            if (this.e) {
                io0.a.l(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // xn0.d
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            if (this.d == null) {
                this.d = t;
                return;
            }
            this.e = true;
            this.c.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }

    public a(c<? extends T> cVar, T t) {
        this.a = cVar;
        this.b = t;
    }

    @Override // xn0.f
    public void d(g<? super T> gVar) {
        this.a.a(new C0011a(gVar, this.b));
    }
}
