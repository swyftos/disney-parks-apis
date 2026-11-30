package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class v {
    static final Handler o = new a(Looper.getMainLooper());

    @SuppressLint({"StaticFieldLeak"})
    static volatile v p = null;
    private final g a;
    private final c b;
    private final List<d0> c;
    final Context d;
    final i e;
    final com.squareup.picasso.d f;
    final f0 g;
    final Map<Object, com.squareup.picasso.a> h;
    final Map<ImageView, h> i;
    final ReferenceQueue<Object> j;
    final Bitmap.Config k;
    boolean l;
    volatile boolean m;
    boolean n;

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 3) {
                com.squareup.picasso.a aVar = (com.squareup.picasso.a) message.obj;
                if (aVar.g().m) {
                    k0.u("Main", "canceled", aVar.b.d(), "target got garbage collected");
                }
                aVar.a.a(aVar.k());
                return;
            }
            int i2 = 0;
            if (i == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i2 < size) {
                    com.squareup.picasso.c cVar = (com.squareup.picasso.c) list.get(i2);
                    cVar.b.d(cVar);
                    i2++;
                }
                return;
            }
            if (i != 13) {
                throw new AssertionError("Unknown handler message received: " + message.what);
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            while (i2 < size2) {
                com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) list2.get(i2);
                aVar2.a.n(aVar2);
                i2++;
            }
        }
    }

    public static class b {
        private final Context a;
        private j b;
        private ExecutorService c;
        private com.squareup.picasso.d d;
        private g e;
        private List<d0> f;
        private Bitmap.Config g;
        private boolean h;
        private boolean i;

        public b(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.a = context.getApplicationContext();
        }

        public b a(d0 d0Var) {
            if (d0Var == null) {
                throw new IllegalArgumentException("RequestHandler must not be null.");
            }
            if (this.f == null) {
                this.f = new ArrayList();
            }
            if (this.f.contains(d0Var)) {
                throw new IllegalStateException("RequestHandler already registered.");
            }
            this.f.add(d0Var);
            return this;
        }

        public v b() {
            Context context = this.a;
            if (this.b == null) {
                this.b = new u(context);
            }
            if (this.d == null) {
                this.d = new o(context);
            }
            if (this.c == null) {
                this.c = new a0();
            }
            if (this.e == null) {
                this.e = g.a;
            }
            f0 f0Var = new f0(this.d);
            return new v(context, new i(context, this.c, v.o, this.b, this.d, f0Var), this.d, null, this.e, this.f, f0Var, this.g, this.h, this.i);
        }

        public b c(j jVar) {
            if (jVar == null) {
                throw new IllegalArgumentException("Downloader must not be null.");
            }
            if (this.b != null) {
                throw new IllegalStateException("Downloader already set.");
            }
            this.b = jVar;
            return this;
        }
    }

    private static class c extends Thread {
        private final ReferenceQueue<Object> a;
        private final Handler b;

        class a implements Runnable {
            final /* synthetic */ Exception a;

            a(Exception exc) {
                this.a = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(this.a);
            }
        }

        c(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.a = referenceQueue;
            this.b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    com.squareup.picasso.a.C0010a c0010a = (com.squareup.picasso.a.C0010a) this.a.remove(1000L);
                    Message messageObtainMessage = this.b.obtainMessage();
                    if (c0010a != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = c0010a.a;
                        this.b.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    this.b.post(new a(e));
                    return;
                }
            }
        }
    }

    public interface d {
    }

    public enum e {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);

        final int debugColor;

        e(int i) {
            this.debugColor = i;
        }
    }

    public enum f {
        LOW,
        NORMAL,
        HIGH
    }

    public interface g {
        public static final g a = new a();

        static class a implements g {
            a() {
            }

            @Override // com.squareup.picasso.v.g
            public b0 a(b0 b0Var) {
                return b0Var;
            }
        }

        b0 a(b0 b0Var);
    }

    v(Context context, i iVar, com.squareup.picasso.d dVar, d dVar2, g gVar, List<d0> list, f0 f0Var, Bitmap.Config config, boolean z, boolean z2) {
        this.d = context;
        this.e = iVar;
        this.f = dVar;
        this.a = gVar;
        this.k = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new e0(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new com.squareup.picasso.f(context));
        arrayList.add(new q(context));
        arrayList.add(new com.squareup.picasso.g(context));
        arrayList.add(new com.squareup.picasso.b(context));
        arrayList.add(new l(context));
        arrayList.add(new t(iVar.d, f0Var));
        this.c = Collections.unmodifiableList(arrayList);
        this.g = f0Var;
        this.h = new WeakHashMap();
        this.i = new WeakHashMap();
        this.l = z;
        this.m = z2;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.j = referenceQueue;
        c cVar = new c(referenceQueue, o);
        this.b = cVar;
        cVar.start();
    }

    private void f(Bitmap bitmap, e eVar, com.squareup.picasso.a aVar, Exception exc) {
        if (aVar.l()) {
            return;
        }
        if (!aVar.m()) {
            this.h.remove(aVar.k());
        }
        if (bitmap == null) {
            aVar.c(exc);
            if (this.m) {
                k0.u("Main", "errored", aVar.b.d(), exc.getMessage());
                return;
            }
            return;
        }
        if (eVar == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        aVar.b(bitmap, eVar);
        if (this.m) {
            k0.u("Main", "completed", aVar.b.d(), "from " + eVar);
        }
    }

    public static v h() {
        if (p == null) {
            synchronized (v.class) {
                try {
                    if (p == null) {
                        Context context = PicassoProvider.a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        p = new b(context).b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return p;
    }

    public static void o(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("Picasso must not be null.");
        }
        synchronized (v.class) {
            try {
                if (p != null) {
                    throw new IllegalStateException("Singleton instance already exists.");
                }
                p = vVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(Object obj) {
        k0.c();
        com.squareup.picasso.a aVarRemove = this.h.remove(obj);
        if (aVarRemove != null) {
            aVarRemove.a();
            this.e.c(aVarRemove);
        }
        if (obj instanceof ImageView) {
            h hVarRemove = this.i.remove((ImageView) obj);
            if (hVarRemove != null) {
                hVarRemove.a();
            }
        }
    }

    public void b(ImageView imageView) {
        if (imageView == null) {
            throw new IllegalArgumentException("view cannot be null.");
        }
        a(imageView);
    }

    public void c(h0 h0Var) {
        if (h0Var == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        a(h0Var);
    }

    void d(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a aVarH = cVar.h();
        List<com.squareup.picasso.a> listI = cVar.i();
        boolean z = (listI == null || listI.isEmpty()) ? false : true;
        if (aVarH != null || z) {
            Uri uri = cVar.j().d;
            Exception excK = cVar.k();
            Bitmap bitmapS = cVar.s();
            e eVarO = cVar.o();
            if (aVarH != null) {
                f(bitmapS, eVarO, aVarH, excK);
            }
            if (z) {
                int size = listI.size();
                for (int i = 0; i < size; i++) {
                    f(bitmapS, eVarO, listI.get(i), excK);
                }
            }
        }
    }

    void e(ImageView imageView, h hVar) {
        if (this.i.containsKey(imageView)) {
            a(imageView);
        }
        this.i.put(imageView, hVar);
    }

    void g(com.squareup.picasso.a aVar) {
        Object objK = aVar.k();
        if (objK != null && this.h.get(objK) != aVar) {
            a(objK);
            this.h.put(objK, aVar);
        }
        p(aVar);
    }

    List<d0> i() {
        return this.c;
    }

    public c0 j(int i) {
        if (i != 0) {
            return new c0(this, null, i);
        }
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }

    public c0 k(Uri uri) {
        return new c0(this, uri, 0);
    }

    public c0 l(String str) {
        if (str == null) {
            return new c0(this, null, 0);
        }
        if (str.trim().length() != 0) {
            return k(Uri.parse(str));
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }

    Bitmap m(String str) {
        Bitmap bitmap = this.f.get(str);
        if (bitmap != null) {
            this.g.d();
            return bitmap;
        }
        this.g.e();
        return bitmap;
    }

    void n(com.squareup.picasso.a aVar) {
        Bitmap bitmapM = r.shouldReadFromMemoryCache(aVar.e) ? m(aVar.d()) : null;
        if (bitmapM == null) {
            g(aVar);
            if (this.m) {
                k0.t("Main", "resumed", aVar.b.d());
                return;
            }
            return;
        }
        e eVar = e.MEMORY;
        f(bitmapM, eVar, aVar, null);
        if (this.m) {
            k0.u("Main", "completed", aVar.b.d(), "from " + eVar);
        }
    }

    void p(com.squareup.picasso.a aVar) {
        this.e.h(aVar);
    }

    b0 q(b0 b0Var) {
        b0 b0VarA = this.a.a(b0Var);
        if (b0VarA != null) {
            return b0VarA;
        }
        throw new IllegalStateException("Request transformer " + this.a.getClass().getCanonicalName() + " returned null for " + b0Var);
    }
}
