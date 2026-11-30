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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LayoutInflater f21239a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler.Callback f21242d = new C0259a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Handler f21240b = new Handler(this.f21242d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f21241c = d.b();

    /* JADX INFO: renamed from: r.a$a, reason: collision with other inner class name */
    class C0259a implements Handler.Callback {
        C0259a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.f21248d == null) {
                cVar.f21248d = a.this.f21239a.inflate(cVar.f21247c, cVar.f21246b, false);
            }
            cVar.f21249e.a(cVar.f21248d, cVar.f21247c, cVar.f21246b);
            a.this.f21241c.d(cVar);
            return true;
        }
    }

    private static class b extends LayoutInflater {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f21244a = {"android.widget.", "android.webkit.", "android.app."};

        b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            for (String str2 : f21244a) {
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
        a f21245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f21246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f21248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e f21249e;

        c() {
        }
    }

    private static class d extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f21250c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayBlockingQueue<c> f21251a = new ArrayBlockingQueue<>(10);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i<c> f21252b = new i<>(10);

        static {
            d dVar = new d();
            f21250c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d b() {
            return f21250c;
        }

        public void a(c cVar) {
            try {
                this.f21251a.put(cVar);
            } catch (InterruptedException e6) {
                throw new RuntimeException("Failed to enqueue async inflate request", e6);
            }
        }

        public c c() {
            c cVarAcquire = this.f21252b.acquire();
            return cVarAcquire == null ? new c() : cVarAcquire;
        }

        public void d(c cVar) {
            cVar.f21249e = null;
            cVar.f21245a = null;
            cVar.f21246b = null;
            cVar.f21247c = 0;
            cVar.f21248d = null;
            this.f21252b.a(cVar);
        }

        public void e() {
            try {
                c cVarTake = this.f21251a.take();
                try {
                    cVarTake.f21248d = cVarTake.f21245a.f21239a.inflate(cVarTake.f21247c, cVarTake.f21246b, false);
                } catch (RuntimeException unused) {
                }
                Message.obtain(cVarTake.f21245a.f21240b, 0, cVarTake).sendToTarget();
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
        this.f21239a = new b(context);
    }

    public void a(int i6, ViewGroup viewGroup, e eVar) {
        if (eVar == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarC = this.f21241c.c();
        cVarC.f21245a = this;
        cVarC.f21247c = i6;
        cVarC.f21246b = viewGroup;
        cVarC.f21249e = eVar;
        this.f21241c.a(cVarC);
    }
}
