package p052k0;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CallbackWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f17933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f17934b;

    /* JADX INFO: renamed from: k0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackWrapper.java */
    class RunnableC0186a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f17935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f17936b;

        RunnableC0186a(g.c cVar, Typeface typeface) {
            this.f17935a = cVar;
            this.f17936b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17935a.b(this.f17936b);
        }
    }

    /* JADX INFO: compiled from: CallbackWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f17938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17939b;

        b(g.c cVar, int i5) {
            this.f17938a = cVar;
            this.f17939b = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17938a.a(this.f17939b);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f17933a = cVar;
        this.f17934b = executor;
    }

    private void a(int i5) {
        this.f17934b.execute(new b(this.f17933a, i5));
    }

    private void c(Typeface typeface) {
        this.f17934b.execute(new RunnableC0186a(this.f17933a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f17967a);
        } else {
            a(eVar.f17968b);
        }
    }
}
