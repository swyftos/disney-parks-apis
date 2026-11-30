package r;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;
import t4.i;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LayoutInflater f21226a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler.Callback f21229d = new C0273a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Handler f21227b = new Handler(this.f21229d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f21228c = d.b();

    /* JADX INFO: renamed from: r.a$a, reason: collision with other inner class name */
    class C0273a implements Handler.Callback {
        C0273a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f21235d == null) {
                cVar.f21235d = a.this.f21226a.inflate(cVar.f21234c, cVar.f21233b, false);
            }
            cVar.f21236e.a(cVar.f21235d, cVar.f21234c, cVar.f21233b);
            a.this.f21228c.d(cVar);
            return true;
        }
    }

    private static class b extends LayoutInflater {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f21231a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            for (String str2 : f21231a) {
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
        a f21232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f21233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f21235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e f21236e;

        c() {
        }
    }

    private static class d extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f21237c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayBlockingQueue<c> f21238a = new ArrayBlockingQueue<>(10);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i<c> f21239b = new i<>(10);

        static {
            d dVar = new d();
            f21237c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d b() {
            return f21237c;
        }

        public void a(c cVar) {
            try {
                this.f21238a.put(cVar);
            } catch (InterruptedException e7) {
                throw new RuntimeException("Failed to enqueue async inflate request", e7);
            }
        }

        public c c() {
            c cVarA = this.f21239b.a();
            return cVarA == null ? new c() : cVarA;
        }

        public void d(c cVar) {
            cVar.f21236e = null;
            cVar.f21232a = null;
            cVar.f21233b = null;
            cVar.f21234c = 0;
            cVar.f21235d = null;
            this.f21239b.b(cVar);
        }

        public void e() {
            try {
                c cVarTake = this.f21238a.take();
                try {
                    cVarTake.f21235d = cVarTake.f21232a.f21226a.inflate(cVarTake.f21234c, cVarTake.f21233b, false);
                } catch (RuntimeException unused) {
                }
                Message.obtain(cVarTake.f21232a.f21227b, 0, cVarTake).sendToTarget();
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
        this.f21226a = new b(context);
    }

    public void a(int i6, ViewGroup viewGroup, e eVar) {
        if (eVar == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarC = this.f21228c.c();
        cVarC.f21232a = this;
        cVarC.f21234c = i6;
        cVarC.f21233b = viewGroup;
        cVarC.f21236e = eVar;
        this.f21228c.a(cVarC);
    }
}
