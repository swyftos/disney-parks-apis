package u4;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f22227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f22228b;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    class RunnableC0273a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f22229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f22230b;

        RunnableC0273a(g.c cVar, Typeface typeface) {
            this.f22229a = cVar;
            this.f22230b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f22229a.b(this.f22230b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f22232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f22233b;

        b(g.c cVar, int i6) {
            this.f22232a = cVar;
            this.f22233b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f22232a.a(this.f22233b);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f22227a = cVar;
        this.f22228b = executor;
    }

    private void a(int i6) {
        this.f22228b.execute(new b(this.f22227a, i6));
    }

    private void c(Typeface typeface) {
        this.f22228b.execute(new RunnableC0273a(this.f22227a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f22263a);
        } else {
            a(eVar.f22264b);
        }
    }
}
