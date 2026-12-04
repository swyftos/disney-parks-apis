package p064m2;

import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.r;
import androidx.p005lifecycle.u;

/* JADX INFO: compiled from: LiveDataUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* JADX INFO: compiled from: LiveDataUtils.java */
    class a<In> implements u<In> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Out f18242a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p068n2.a f18243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f18244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p051k.a f18245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r f18246e;

        /* JADX INFO: renamed from: m2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LiveDataUtils.java */
        class RunnableC0193a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f18247a;

            RunnableC0193a(Object obj) {
                this.f18247a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [Out, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.f18244c) {
                    try {
                        ?? Apply = a.this.f18245d.apply(this.f18247a);
                        a aVar = a.this;
                        Out out = aVar.f18242a;
                        if (out == 0 && Apply != 0) {
                            aVar.f18242a = Apply;
                            aVar.f18246e.m(Apply);
                        } else if (out != 0 && !out.equals(Apply)) {
                            a aVar2 = a.this;
                            aVar2.f18242a = Apply;
                            aVar2.f18246e.m(Apply);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        a(p068n2.a aVar, Object obj, p051k.a aVar2, r rVar) {
            this.f18243b = aVar;
            this.f18244c = obj;
            this.f18245d = aVar2;
            this.f18246e = rVar;
        }

        @Override // androidx.p005lifecycle.u
        public void b(In in) {
            this.f18243b.b(new RunnableC0193a(in));
        }
    }

    public static <In, Out> LiveData<Out> a(LiveData<In> liveData, p051k.a<In, Out> aVar, p068n2.a aVar2) {
        Object obj = new Object();
        r rVar = new r();
        rVar.q(liveData, new a(aVar2, obj, aVar, rVar));
        return rVar;
    }
}
