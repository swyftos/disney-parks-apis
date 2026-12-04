package Yb;

/* JADX INFO: compiled from: OperatorAny.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g<T> implements Tb.c.b<Boolean, T> {
    final Xb.d<? super T, Boolean> a;
    final boolean b;

    /* JADX INFO: compiled from: OperatorAny.java */
    class a extends Tb.g<T> {
        boolean e;
        boolean f;
        final /* synthetic */ Zb.a g;
        final /* synthetic */ Tb.g h;

        a(Zb.a aVar, Tb.g gVar) {
            this.g = aVar;
            this.h = gVar;
        }

        @Override // Tb.d
        public void a() {
            if (this.f) {
                return;
            }
            this.f = true;
            if (this.e) {
                this.g.b(Boolean.FALSE);
            } else {
                this.g.b(Boolean.valueOf(g.this.b));
            }
        }

        @Override // Tb.d
        public void e(T t) {
            this.e = true;
            try {
                if (!g.this.a.a(t).booleanValue() || this.f) {
                    return;
                }
                this.f = true;
                this.g.b(Boolean.valueOf(true ^ g.this.b));
                d();
            } catch (Throwable th) {
                Wb.a.f(th, this, t);
            }
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.h.onError(th);
        }
    }

    public g(Xb.d<? super T, Boolean> dVar, boolean z) {
        this.a = dVar;
        this.b = z;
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
