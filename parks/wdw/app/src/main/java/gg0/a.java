package gg0;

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

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements h {
    protected final qh0.d a;
    protected fg0.b c;
    protected RecognizerRunnerView d;
    protected AlertDialog f;
    protected e b = e.DESTROYED;
    protected final Handler e = new Handler(Looper.getMainLooper());
    protected final ig0.d g = new ig0.d();
    protected ig0.e h = new ig0.e();
    private final com.microblink.blinkcard.view.a i = new C0173a();
    private final fg0.a j = new b();

    /* JADX INFO: renamed from: gg0.a$a, reason: collision with other inner class name */
    public class C0173a implements com.microblink.blinkcard.view.b {

        /* JADX INFO: renamed from: gg0.a$a$a, reason: collision with other inner class name */
        public class RunnableC0174a implements Runnable {
            final /* synthetic */ Throwable a;

            RunnableC0174a(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.a);
                a.this.c.getActivity().onBackPressed();
            }
        }

        C0173a() {
        }

        @Override // tg0.b
        public void a() {
            a.this.getClass();
        }

        @Override // tg0.b
        public void b(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.a
        public void c() {
        }

        @Override // tg0.b
        public void g(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.b
        public void h() {
        }

        @Override // com.microblink.blinkcard.view.a
        public void i() {
            a.this.h.h();
            a aVar = a.this;
            if (aVar.b == e.RESUMED) {
                aVar.d.H(new RectF[]{new Rectangle(0.33f, 0.33f, 0.33f, 0.33f).i()}, true);
            }
        }

        @Override // com.microblink.blinkcard.view.a
        public void onError(Throwable th) {
            fg0.b bVar = a.this.c;
            if (bVar == null || bVar.getActivity() == null) {
                com.microblink.blinkcard.util.b.l(this, "RecognizerRunnerFragment or Activity is null", new Object[0]);
                return;
            }
            a.this.f = new ig0.b().a(a.this.c.getActivity(), th, new RunnableC0174a(th));
            a aVar = a.this;
            e eVar = aVar.b;
            if (eVar == e.RESUMED || eVar == e.STARTED) {
                aVar.f.show();
                a.this.f = null;
            }
        }
    }

    public class b implements fg0.a {
        b() {
        }

        @Override // fg0.a
        public void onConfigurationChanged(Configuration configuration) {
            a.this.i();
        }

        @Override // fg0.a
        public void onCreate(Bundle bundle) {
            a.this.b = e.CREATED;
        }

        @Override // fg0.a
        public void onDestroy() {
            a aVar = a.this;
            aVar.b = e.DESTROYED;
            aVar.g.a();
            a aVar2 = a.this;
            aVar2.c = null;
            aVar2.e.removeCallbacksAndMessages(null);
            a.this.l();
        }

        @Override // fg0.a
        public void onPause() {
            a aVar = a.this;
            aVar.b = e.STARTED;
            aVar.h();
        }

        @Override // fg0.a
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

        @Override // fg0.a
        public void onSaveInstanceState(Bundle bundle) {
            a.this.m();
        }

        @Override // fg0.a
        public void onStart() {
            a.this.b = e.STARTED;
        }

        @Override // fg0.a
        public void onStop() {
            a.this.b = e.CREATED;
        }
    }

    protected a(qh0.d dVar) {
        this.a = dVar;
    }

    @Override // gg0.h
    public void b(fg0.b bVar) {
        this.d = bVar.k0();
        this.g.b(bVar.getActivity(), n());
    }

    @Override // gg0.h
    public void c(fg0.b bVar, Activity activity) {
        this.c = bVar;
        bVar.q0(this.i);
        bVar.p0(this.j);
        bVar.r0(g());
    }

    @Override // qh0.d
    public void d(Throwable th) {
        this.a.d(th);
    }

    protected abstract boolean f();

    protected abstract int g();

    protected abstract void h();

    protected abstract void i();

    public Context j() {
        fg0.b bVar = this.c;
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
