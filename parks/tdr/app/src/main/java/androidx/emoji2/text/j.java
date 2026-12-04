package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j extends e.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f9094j = new a();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a {
        public Typeface a(Context context, k0.g.b bVar) throws PackageManager.NameNotFoundException {
            return p052k0.g.a(context, null, new k0.g.b[]{bVar});
        }

        public k0.g.a b(Context context, p052k0.e eVar) throws PackageManager.NameNotFoundException {
            return p052k0.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    static class b implements e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f9095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p052k0.e f9096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f9097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f9098d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f9099e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f9100f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f9101g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        e.h f9102h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f9103i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f9104j;

        b(Context context, p052k0.e eVar, a aVar) {
            p062m0.h.h(context, "Context cannot be null");
            p062m0.h.h(eVar, "FontRequest cannot be null");
            this.f9095a = context.getApplicationContext();
            this.f9096b = eVar;
            this.f9097c = aVar;
        }

        private void b() {
            synchronized (this.f9098d) {
                try {
                    this.f9102h = null;
                    ContentObserver contentObserver = this.f9103i;
                    if (contentObserver != null) {
                        this.f9097c.c(this.f9095a, contentObserver);
                        this.f9103i = null;
                    }
                    Handler handler = this.f9099e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f9104j);
                    }
                    this.f9099e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f9101g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f9100f = null;
                    this.f9101g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private k0.g.b e() {
            try {
                k0.g.a aVarB = this.f9097c.b(this.f9095a, this.f9096b);
                if (aVarB.e() == 0) {
                    k0.g.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e5) {
                throw new RuntimeException("provider not found", e5);
            }
        }

        @Override // androidx.emoji2.text.e.g
        public void a(e.h hVar) {
            p062m0.h.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f9098d) {
                this.f9102h = hVar;
            }
            d();
        }

        void c() {
            synchronized (this.f9098d) {
                try {
                    if (this.f9102h == null) {
                        return;
                    }
                    try {
                        k0.g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f9098d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            p047j0.k.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f9097c.a(this.f9095a, bVarE);
                            ByteBuffer byteBufferA = p012c0.l.a(this.f9095a, null, bVarE.d());
                            if (byteBufferA == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            m mVarB = m.b(typefaceA, byteBufferA);
                            p047j0.k.b();
                            synchronized (this.f9098d) {
                                try {
                                    e.h hVar = this.f9102h;
                                    if (hVar != null) {
                                        hVar.b(mVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            p047j0.k.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f9098d) {
                            try {
                                e.h hVar2 = this.f9102h;
                                if (hVar2 != null) {
                                    hVar2.a(th3);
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
            synchronized (this.f9098d) {
                try {
                    if (this.f9102h == null) {
                        return;
                    }
                    if (this.f9100f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("emojiCompat");
                        this.f9101g = threadPoolExecutorB;
                        this.f9100f = threadPoolExecutorB;
                    }
                    this.f9100f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f9105a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f9098d) {
                this.f9100f = executor;
            }
        }
    }

    public j(Context context, p052k0.e eVar) {
        super(new b(context, eVar, f9094j));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
