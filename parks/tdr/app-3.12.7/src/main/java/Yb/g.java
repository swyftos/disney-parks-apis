package Yb;

/* JADX INFO: compiled from: OperatorAny.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class g<T> implements Tb.c.b<Boolean, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Xb.d<? super T, Boolean> f13824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f13825b;

    /* JADX INFO: compiled from: OperatorAny.java */
    class a extends Tb.g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f13826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f13827f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Zb.a f13828g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Tb.g f13829h;

        a(Zb.a aVar, Tb.g gVar) {
            this.f13828g = aVar;
            this.f13829h = gVar;
        }

        @Override // Tb.d
        public void a() {
            if (this.f13827f) {
                return;
            }
            this.f13827f = true;
            if (this.f13826e) {
                this.f13828g.b(Boolean.FALSE);
            } else {
                this.f13828g.b(Boolean.valueOf(g.this.f13825b));
            }
        }

        @Override // Tb.d
        public void e(T t10) {
            this.f13826e = true;
            try {
                if (!g.this.f13824a.a(t10).booleanValue() || this.f13827f) {
                    return;
                }
                this.f13827f = true;
                this.f13828g.b(Boolean.valueOf(true ^ g.this.f13825b));
                d();
            } catch (Throwable th) {
                Wb.a.f(th, this, t10);
            }
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.f13829h.onError(th);
        }
    }

    public g(Xb.d<? super T, Boolean> dVar, boolean z10) {
        this.f13824a = dVar;
        this.f13825b = z10;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super Boolean> gVar) {
        Zb.a aVar = new Zb.a(gVar);
        a aVar2 = new a(aVar, gVar);
        gVar.f(aVar2);
        gVar.j(aVar);
        return aVar2;
    }
}
