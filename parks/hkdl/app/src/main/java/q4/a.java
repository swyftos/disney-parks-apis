package q4;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i.c f21114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f21115b;

    /* JADX INFO: renamed from: q4.a$a, reason: collision with other inner class name */
    class RunnableC0267a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i.c f21116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f21117b;

        RunnableC0267a(i.c cVar, Typeface typeface) {
            this.f21116a = cVar;
            this.f21117b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21116a.b(this.f21117b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i.c f21119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21120b;

        b(i.c cVar, int i6) {
            this.f21119a = cVar;
            this.f21120b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21119a.a(this.f21120b);
        }
    }

    a(i.c cVar, Executor executor) {
        this.f21114a = cVar;
        this.f21115b = executor;
    }

    private void a(int i6) {
        this.f21115b.execute(new b(this.f21114a, i6));
    }

    private void c(Typeface typeface) {
        this.f21115b.execute(new RunnableC0267a(this.f21114a, typeface));
    }

    void b(h.e eVar) {
        if (eVar.a()) {
            c(eVar.f21150a);
        } else {
            a(eVar.f21151b);
        }
    }
}
