package r;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;
import x4.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LayoutInflater f20584a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler.Callback f20587d = new C0259a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Handler f20585b = new Handler(this.f20587d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f20586c = d.b();

    /* JADX INFO: renamed from: r.a$a, reason: collision with other inner class name */
    class C0259a implements Handler.Callback {
        C0259a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f20593d == null) {
                cVar.f20593d = a.this.f20584a.inflate(cVar.f20592c, cVar.f20591b, false);
            }
            cVar.f20594e.a(cVar.f20593d, cVar.f20592c, cVar.f20591b);
            a.this.f20586c.d(cVar);
            return true;
        }
    }

    private static class b extends LayoutInflater {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f20589a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            for (String str2 : f20589a) {
                try {
                    View viewCreateView = createView(str, str2, attributeSet);
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f20590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f20591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f20593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e f20594e;

        c() {
        }
    }

    private static class d extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f20595c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayBlockingQueue<c> f20596a = new ArrayBlockingQueue<>(10);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i<c> f20597b = new i<>(10);

        static {
            d dVar = new d();
            f20595c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d b() {
            return f20595c;
        }

        public void a(c cVar) {
            try {
                this.f20596a.put(cVar);
            } catch (InterruptedException e6) {
                throw new RuntimeException("Failed to enqueue async inflate request", e6);
            }
        }

        public c c() {
            c cVarAcquire = this.f20597b.acquire();
            return cVarAcquire == null ? new c() : cVarAcquire;
        }

        public void d(c cVar) {
            cVar.f20594e = null;
            cVar.f20590a = null;
            cVar.f20591b = null;
            cVar.f20592c = 0;
            cVar.f20593d = null;
            this.f20597b.a(cVar);
        }

        public void e() {
            try {
                c cVarTake = this.f20596a.take();
                try {
                    cVarTake.f20593d = cVarTake.f20590a.f20584a.inflate(cVarTake.f20592c, cVarTake.f20591b, false);
                } catch (RuntimeException unused) {
                }
                Message.obtain(cVarTake.f20590a.f20585b, 0, cVarTake).sendToTarget();
            } catch (InterruptedException unused2) {
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                e();
            }
        }
    }

    public interface e {
        void a(View view, int i6, ViewGroup viewGroup);
    }

    public a(Context context) {
        this.f20584a = new b(context);
    }

    public void a(int i6, ViewGroup viewGroup, e eVar) {
        if (eVar == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarC = this.f20586c.c();
        cVarC.f20590a = this;
        cVarC.f20592c = i6;
        cVarC.f20591b = viewGroup;
        cVarC.f20594e = eVar;
        this.f20586c.a(cVarC);
    }
}
