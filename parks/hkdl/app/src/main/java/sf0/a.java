package sf0;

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

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class a implements h {
    protected final ch0.d a;
    protected rf0.b c;
    protected RecognizerRunnerView d;
    protected AlertDialog f;
    protected e b = e.DESTROYED;
    protected final Handler e = new Handler(Looper.getMainLooper());
    protected final uf0.d g = new uf0.d();
    protected uf0.e h = new uf0.e();
    private final com.microblink.blinkcard.view.a i = new C0071a();
    private final rf0.a j = new b();

    /* JADX INFO: renamed from: sf0.a$a, reason: collision with other inner class name */
    public class C0071a implements com.microblink.blinkcard.view.b {

        /* JADX INFO: renamed from: sf0.a$a$a, reason: collision with other inner class name */
        public class RunnableC0072a implements Runnable {
            final /* synthetic */ Throwable a;

            RunnableC0072a(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.a);
                a.this.c.getActivity().onBackPressed();
            }
        }

        C0071a() {
        }

        @Override // fg0.b
        public void a() {
            a.this.getClass();
        }

        @Override // fg0.b
        public void b(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.a
        public void c() {
        }

        @Override // fg0.b
        public void e(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.b
        public void h() {
        }

        @Override // com.microblink.blinkcard.view.a
        public void i() {
            a.this.h.h();
            a aVar = a.this;
            if (aVar.b == e.RESUMED) {
                aVar.d.G(new RectF[]{new Rectangle(0.33f, 0.33f, 0.33f, 0.33f).j()}, true);
            }
        }

        @Override // com.microblink.blinkcard.view.a
        public void onError(Throwable th) {
            rf0.b bVar = a.this.c;
            if (bVar == null || bVar.getActivity() == null) {
                zg0.e.l(this, "RecognizerRunnerFragment or Activity is null", new Object[0]);
                return;
            }
            a.this.f = new uf0.b().a(a.this.c.getActivity(), th, new RunnableC0072a(th));
            a aVar = a.this;
            e eVar = aVar.b;
            if (eVar == e.RESUMED || eVar == e.STARTED) {
                aVar.f.show();
                a.this.f = null;
            }
        }
    }

    public class b implements rf0.a {
        b() {
        }

        @Override // rf0.a
        public void onConfigurationChanged(Configuration configuration) {
            a.this.i();
        }

        @Override // rf0.a
        public void onCreate(Bundle bundle) {
            a.this.b = e.CREATED;
        }

        @Override // rf0.a
        public void onDestroy() {
            a aVar = a.this;
            aVar.b = e.DESTROYED;
            aVar.g.a();
            a aVar2 = a.this;
            aVar2.c = null;
            aVar2.e.removeCallbacksAndMessages(null);
            a.this.l();
        }

        @Override // rf0.a
        public void onPause() {
            a aVar = a.this;
            aVar.b = e.STARTED;
            aVar.h();
        }

        @Override // rf0.a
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

        @Override // rf0.a
        public void onSaveInstanceState(Bundle bundle) {
            a.this.m();
        }

        @Override // rf0.a
        public void onStart() {
            a.this.b = e.STARTED;
        }

        @Override // rf0.a
        public void onStop() {
            a.this.b = e.CREATED;
        }
    }

    protected a(ch0.d dVar) {
        this.a = dVar;
    }

    @Override // sf0.h
    public void b(rf0.b bVar) {
        this.d = bVar.r2();
        this.g.b(bVar.getActivity(), n());
    }

    @Override // ch0.d
    public void d(Throwable th) {
        this.a.d(th);
    }

    @Override // sf0.h
    public void e(rf0.b bVar, Activity activity) {
        this.c = bVar;
        bVar.w2(this.i);
        bVar.v2(this.j);
        bVar.x2(g());
    }

    protected abstract boolean f();

    protected abstract int g();

    protected abstract void h();

    protected abstract void i();

    public Context j() {
        rf0.b bVar = this.c;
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
            recognizerRunnerView.w0();
        }
    }

    public void p() {
        RecognizerRunnerView recognizerRunnerView = this.d;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.y0(f());
        }
    }
}
