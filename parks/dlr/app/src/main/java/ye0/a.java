package ye0;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class a implements h {
    protected final ig0.d a;
    protected xe0.b c;
    protected RecognizerRunnerView d;
    protected AlertDialog f;
    protected e b = e.DESTROYED;
    protected final Handler e = new Handler(Looper.getMainLooper());
    protected final af0.d g = new af0.d();
    protected af0.e h = new af0.e();
    private final com.microblink.blinkcard.view.a i = new C0094a();
    private final xe0.a j = new b();

    /* JADX INFO: renamed from: ye0.a$a, reason: collision with other inner class name */
    public class C0094a implements com.microblink.blinkcard.view.b {

        /* JADX INFO: renamed from: ye0.a$a$a, reason: collision with other inner class name */
        public class RunnableC0095a implements Runnable {
            final /* synthetic */ Throwable a;

            RunnableC0095a(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.a);
                a.this.c.getActivity().onBackPressed();
            }
        }

        C0094a() {
        }

        @Override // lf0.b
        public void a() {
            a.this.getClass();
        }

        @Override // lf0.b
        public void b(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.a
        public void c() {
        }

        @Override // lf0.b
        public void f(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.b
        public void g() {
        }

        @Override // com.microblink.blinkcard.view.a
        public void h() {
            a.this.h.h();
            a aVar = a.this;
            if (aVar.b == e.RESUMED) {
                aVar.d.H(new RectF[]{new Rectangle(0.33f, 0.33f, 0.33f, 0.33f).i()}, true);
            }
        }

        @Override // com.microblink.blinkcard.view.a
        public void onError(Throwable th) {
            xe0.b bVar = a.this.c;
            if (bVar == null || bVar.getActivity() == null) {
                com.microblink.blinkcard.util.b.l(this, "RecognizerRunnerFragment or Activity is null", new Object[0]);
                return;
            }
            a.this.f = new af0.b().a(a.this.c.getActivity(), th, new RunnableC0095a(th));
            a aVar = a.this;
            e eVar = aVar.b;
            if (eVar == e.RESUMED || eVar == e.STARTED) {
                aVar.f.show();
                a.this.f = null;
            }
        }
    }

    public class b implements xe0.a {
        b() {
        }

        @Override // xe0.a
        public void onConfigurationChanged(Configuration configuration) {
            a.this.i();
        }

        @Override // xe0.a
        public void onCreate(Bundle bundle) {
            a.this.b = e.CREATED;
        }

        @Override // xe0.a
        public void onDestroy() {
            a aVar = a.this;
            aVar.b = e.DESTROYED;
            aVar.g.a();
            a aVar2 = a.this;
            aVar2.c = null;
            aVar2.e.removeCallbacksAndMessages(null);
            a.this.l();
        }

        @Override // xe0.a
        public void onPause() {
            a aVar = a.this;
            aVar.b = e.STARTED;
            aVar.h();
        }

        @Override // xe0.a
        public void onResume() {
            a aVar = a.this;
            aVar.b = e.RESUMED;
            AlertDialog alertDialog = aVar.f;
            if (alertDialog != null) {
                alertDialog.show();
                a.this.f = null;
            }
            a.this.k();
        }

        @Override // xe0.a
        public void onSaveInstanceState(Bundle bundle) {
            a.this.m();
        }

        @Override // xe0.a
        public void onStart() {
            a.this.b = e.STARTED;
        }

        @Override // xe0.a
        public void onStop() {
            a.this.b = e.CREATED;
        }
    }

    protected a(ig0.d dVar) {
        this.a = dVar;
    }

    @Override // ye0.h
    public void c(xe0.b bVar) {
        this.d = bVar.T();
        this.g.b(bVar.getActivity(), n());
    }

    @Override // ig0.d
    public void d(Throwable th) {
        this.a.d(th);
    }

    @Override // ye0.h
    public void e(xe0.b bVar, Activity activity) {
        this.c = bVar;
        bVar.a0(this.i);
        bVar.Z(this.j);
        bVar.b0(g());
    }

    protected abstract boolean f();

    protected abstract int g();

    protected abstract void h();

    protected abstract void i();

    public Context j() {
        xe0.b bVar = this.c;
        if (bVar == null) {
            return null;
        }
        return bVar.getActivity();
    }

    protected abstract void k();

    protected abstract void l();

    protected abstract void m();

    protected abstract int n();

    public void o() {
        RecognizerRunnerView recognizerRunnerView = this.d;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.y0();
        }
    }

    public void p() {
        RecognizerRunnerView recognizerRunnerView = this.d;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.A0(f());
        }
    }
}
