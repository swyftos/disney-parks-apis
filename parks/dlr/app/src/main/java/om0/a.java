package om0;

import hm0.c;
import hm0.d;
import hm0.f;
import hm0.g;
import im0.b;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a<T> extends f<T> {
    final c<? extends T> a;
    final T b;

    /* JADX INFO: renamed from: om0.a$a, reason: collision with other inner class name */
    static final class C0042a<T> implements d<T>, b {
        final g<? super T> a;
        final T b;
        b c;
        T d;
        boolean e;

        C0042a(g<? super T> gVar, T t) {
            this.a = gVar;
            this.b = t;
        }

        @Override // hm0.d
        public void a(b bVar) {
            if (lm0.b.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.a(this);
            }
        }

        @Override // im0.b
        public void dispose() {
            this.c.dispose();
        }

        @Override // hm0.d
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

        @Override // hm0.d
        public void onError(Throwable th) {
            if (this.e) {
                sm0.a.l(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // hm0.d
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

    @Override // hm0.f
    public void d(g<? super T> gVar) {
        this.a.a(new C0042a(gVar, this.b));
    }
}
