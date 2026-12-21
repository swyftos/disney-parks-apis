package p119j0;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CallbackWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f37526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f37527b;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackWrapper.java */
    class RunnableC0348a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f37528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f37529b;

        RunnableC0348a(g.c cVar, Typeface typeface) {
            this.f37528a = cVar;
            this.f37529b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37528a.b(this.f37529b);
        }
    }

    /* JADX INFO: compiled from: CallbackWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f37531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f37532b;

        b(g.c cVar, int i10) {
            this.f37531a = cVar;
            this.f37532b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37531a.a(this.f37532b);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f37526a = cVar;
        this.f37527b = executor;
    }

    private void a(int i10) {
        this.f37527b.execute(new b(this.f37526a, i10));
    }

    private void c(Typeface typeface) {
        this.f37527b.execute(new RunnableC0348a(this.f37526a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f37560a);
        } else {
            a(eVar.f37561b);
        }
    }
}
