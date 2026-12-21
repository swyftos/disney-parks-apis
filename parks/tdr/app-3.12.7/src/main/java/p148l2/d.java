package p148l2;

import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.r;
import androidx.p013lifecycle.u;

/* JADX INFO: compiled from: LiveDataUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* JADX INFO: compiled from: LiveDataUtils.java */
    class a<In> implements u<In> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Out f47364a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p161m2.a f47365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f47366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p131k.a f47367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r f47368e;

        /* JADX INFO: renamed from: l2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LiveDataUtils.java */
        class RunnableC0442a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f47369a;

            RunnableC0442a(Object obj) {
                this.f47369a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [Out, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.f47366c) {
                    try {
                        ?? Apply = a.this.f47367d.apply(this.f47369a);
                        a aVar = a.this;
                        Out out = aVar.f47364a;
                        if (out == 0 && Apply != 0) {
                            aVar.f47364a = Apply;
                            aVar.f47368e.m(Apply);
                        } else if (out != 0 && !out.equals(Apply)) {
                            a aVar2 = a.this;
                            aVar2.f47364a = Apply;
                            aVar2.f47368e.m(Apply);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        a(p161m2.a aVar, Object obj, p131k.a aVar2, r rVar) {
            this.f47365b = aVar;
            this.f47366c = obj;
            this.f47367d = aVar2;
            this.f47368e = rVar;
        }

        @Override // androidx.p013lifecycle.u
        public void b(In in) {
            this.f47365b.b(new RunnableC0442a(in));
        }
    }

    public static <In, Out> LiveData<Out> a(LiveData<In> liveData, p131k.a<In, Out> aVar, p161m2.a aVar2) {
        Object obj = new Object();
        r rVar = new r();
        rVar.q(liveData, new a(aVar2, obj, aVar, rVar));
        return rVar;
    }
}
