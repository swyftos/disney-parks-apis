package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class j extends e.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f7944k = new a();

    public static class a {
        public Typeface a(Context context, u4.g.b bVar) throws PackageManager.NameNotFoundException {
            return u4.g.a(context, null, new u4.g.b[]{bVar});
        }

        public u4.g.a b(Context context, u4.e eVar) throws PackageManager.NameNotFoundException {
            return u4.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements e.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u4.e f7946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f7947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f7948d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f7949e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f7950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f7951g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        e.i f7952h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f7953i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f7954j;

        b(Context context, u4.e eVar, a aVar) {
            x4.j.k(context, "Context cannot be null");
            x4.j.k(eVar, "FontRequest cannot be null");
            this.f7945a = context.getApplicationContext();
            this.f7946b = eVar;
            this.f7947c = aVar;
        }

        private void b() {
            synchronized (this.f7948d) {
                try {
                    this.f7952h = null;
                    ContentObserver contentObserver = this.f7953i;
                    if (contentObserver != null) {
                        this.f7947c.c(this.f7945a, contentObserver);
                        this.f7953i = null;
                    }
                    Handler handler = this.f7949e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f7954j);
                    }
                    this.f7949e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f7951g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f7950f = null;
                    this.f7951g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private u4.g.b e() {
            try {
                u4.g.a aVarB = this.f7947c.b(this.f7945a, this.f7946b);
                if (aVarB.e() == 0) {
                    u4.g.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e6) {
                throw new RuntimeException("provider not found", e6);
            }
        }

        @Override // androidx.emoji2.text.e.h
        public void a(e.i iVar) {
            x4.j.k(iVar, "LoaderCallback cannot be null");
            synchronized (this.f7948d) {
                this.f7952h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f7948d) {
                try {
                    if (this.f7952h == null) {
                        return;
                    }
                    try {
                        u4.g.b bVarE = e();
                        int iA = bVarE.a();
                        if (iA == 2) {
                            synchronized (this.f7948d) {
                            }
                        }
                        if (iA != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iA + ")");
                        }
                        try {
                            t4.o.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f7947c.a(this.f7945a, bVarE);
                            ByteBuffer byteBufferA = m4.n.a(this.f7945a, null, bVarE.d());
                            if (byteBufferA == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            m mVarB = m.b(typefaceA, byteBufferA);
                            t4.o.b();
                            synchronized (this.f7948d) {
                                try {
                                    e.i iVar = this.f7952h;
                                    if (iVar != null) {
                                        iVar.b(mVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            t4.o.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f7948d) {
                            try {
                                e.i iVar2 = this.f7952h;
                                if (iVar2 != null) {
                                    iVar2.a(th3);
                                }
                                b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        void d() {
            synchronized (this.f7948d) {
                try {
                    if (this.f7952h == null) {
                        return;
                    }
                    if (this.f7950f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("emojiCompat");
                        this.f7951g = threadPoolExecutorB;
                        this.f7950f = threadPoolExecutorB;
                    }
                    this.f7950f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7955a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f7948d) {
                this.f7950f = executor;
            }
        }
    }

    public j(Context context, u4.e eVar) {
        super(new b(context, eVar, f7944k));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
