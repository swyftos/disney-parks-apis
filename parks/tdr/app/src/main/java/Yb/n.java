package Yb;

/* JADX INFO: compiled from: OperatorSubscribeOn.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class n<T> implements Tb.c.a<T> {
    final Tb.f a;
    final Tb.c<T> b;

    /* JADX INFO: compiled from: OperatorSubscribeOn.java */
    class a implements Xb.a {
        final /* synthetic */ Tb.g a;
        final /* synthetic */ Tb.f.a b;

        /* JADX INFO: renamed from: Yb.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperatorSubscribeOn.java */
        class C0059a extends Tb.g<T> {
            final /* synthetic */ Thread e;

            /* JADX INFO: renamed from: Yb.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OperatorSubscribeOn.java */
            class C0060a implements Tb.e {
                final /* synthetic */ Tb.e a;

                /* JADX INFO: renamed from: Yb.n$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: OperatorSubscribeOn.java */
                class C0061a implements Xb.a {
                    final /* synthetic */ long a;

                    C0061a(long j) {
                        this.a = j;
                    }

                    @Override // Xb.a
                    public void call() {
                        C0060a.this.a.f(this.a);
                    }
                }

                C0060a(Tb.e eVar) {
                    this.a = eVar;
                }

                @Override // Tb.e
                public void f(long j) {
                    if (C0059a.this.e == Thread.currentThread()) {
                        this.a.f(j);
                    } else {
                        a.this.b.c(new C0061a(j));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0059a(Tb.g gVar, Thread thread) {
                super(gVar);
                this.e = thread;
            }

            @Override // Tb.d
            public void a() {
                try {
                    a.this.a.a();
                } finally {
                    a.this.b.d();
                }
            }

            @Override // Tb.d
            public void e(T t) {
                a.this.a.e(t);
            }

            @Override // Tb.g
            public void j(Tb.e eVar) {
                a.this.a.j(new C0060a(eVar));
            }

            @Override // Tb.d
            public void onError(Throwable th) {
                try {
                    a.this.a.onError(th);
                } finally {
                    a.this.b.d();
                }
            }
        }

        a(Tb.g gVar, Tb.f.a aVar) {
            this.a = gVar;
            this.b = aVar;
        }

        @Override // Xb.a
        public void call() {
            n.this.b.A(new C0059a(this.a, Thread.currentThread()));
        }
    }

    public n(Tb.c<T> cVar, Tb.f fVar) {
        this.a = fVar;
        this.b = cVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super T> gVar) {
        Tb.f.a aVarA = this.a.a();
        gVar.f(aVarA);
        aVarA.c(new a(gVar, aVarA));
    }
}
