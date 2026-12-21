package Yb;

/* JADX INFO: compiled from: OperatorSubscribeOn.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class n<T> implements Tb.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Tb.f f13887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Tb.c<T> f13888b;

    /* JADX INFO: compiled from: OperatorSubscribeOn.java */
    class a implements Xb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Tb.g f13889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Tb.f.a f13890b;

        /* JADX INFO: renamed from: Yb.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperatorSubscribeOn.java */
        class C0158a extends Tb.g<T> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Thread f13892e;

            /* JADX INFO: renamed from: Yb.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OperatorSubscribeOn.java */
            class C0159a implements Tb.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Tb.e f13894a;

                /* JADX INFO: renamed from: Yb.n$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: OperatorSubscribeOn.java */
                class C0160a implements Xb.a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ long f13896a;

                    C0160a(long j10) {
                        this.f13896a = j10;
                    }

                    @Override // Xb.a
                    public void call() {
                        C0159a.this.f13894a.f(this.f13896a);
                    }
                }

                C0159a(Tb.e eVar) {
                    this.f13894a = eVar;
                }

                @Override // Tb.e
                public void f(long j10) {
                    if (C0158a.this.f13892e == Thread.currentThread()) {
                        this.f13894a.f(j10);
                    } else {
                        a.this.f13890b.c(new C0160a(j10));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0158a(Tb.g gVar, Thread thread) {
                super(gVar);
                this.f13892e = thread;
            }

            @Override // Tb.d
            public void a() {
                try {
                    a.this.f13889a.a();
                } finally {
                    a.this.f13890b.d();
                }
            }

            @Override // Tb.d
            public void e(T t10) {
                a.this.f13889a.e(t10);
            }

            @Override // Tb.g
            public void j(Tb.e eVar) {
                a.this.f13889a.j(new C0159a(eVar));
            }

            @Override // Tb.d
            public void onError(Throwable th) {
                try {
                    a.this.f13889a.onError(th);
                } finally {
                    a.this.f13890b.d();
                }
            }
        }

        a(Tb.g gVar, Tb.f.a aVar) {
            this.f13889a = gVar;
            this.f13890b = aVar;
        }

        @Override // Xb.a
        public void call() {
            n.this.f13888b.A(new C0158a(this.f13889a, Thread.currentThread()));
        }
    }

    public n(Tb.c<T> cVar, Tb.f fVar) {
        this.f13887a = fVar;
        this.f13888b = cVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super T> gVar) {
        Tb.f.a aVarA = this.f13887a.a();
        gVar.f(aVarA);
        aVarA.c(new a(gVar, aVarA));
    }
}
