package u4;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f21532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f21533b;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    class RunnableC0273a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f21534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f21535b;

        RunnableC0273a(g.c cVar, Typeface typeface) {
            this.f21534a = cVar;
            this.f21535b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21534a.b(this.f21535b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f21537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21538b;

        b(g.c cVar, int i6) {
            this.f21537a = cVar;
            this.f21538b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21537a.a(this.f21538b);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f21532a = cVar;
        this.f21533b = executor;
    }

    private void a(int i6) {
        this.f21533b.execute(new b(this.f21532a, i6));
    }

    private void c(Typeface typeface) {
        this.f21533b.execute(new RunnableC0273a(this.f21532a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f21568a);
        } else {
            a(eVar.f21569b);
        }
    }
}
