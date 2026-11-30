package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j extends e.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f7982k = new a();

    public static class a {
        public Typeface a(Context context, q4.i.b bVar) throws PackageManager.NameNotFoundException {
            return q4.i.a(context, null, new q4.i.b[]{bVar});
        }

        public q4.i.a b(Context context, q4.e eVar) throws PackageManager.NameNotFoundException {
            return q4.i.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements e.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q4.e f7984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f7985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f7986d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f7987e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f7988f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f7989g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        e.i f7990h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f7991i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f7992j;

        b(Context context, q4.e eVar, a aVar) {
            t4.j.k(context, "Context cannot be null");
            t4.j.k(eVar, "FontRequest cannot be null");
            this.f7983a = context.getApplicationContext();
            this.f7984b = eVar;
            this.f7985c = aVar;
        }

        private void b() {
            synchronized (this.f7986d) {
                try {
                    this.f7990h = null;
                    ContentObserver contentObserver = this.f7991i;
                    if (contentObserver != null) {
                        this.f7985c.c(this.f7983a, contentObserver);
                        this.f7991i = null;
                    }
                    Handler handler = this.f7987e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f7992j);
                    }
                    this.f7987e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f7989g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f7988f = null;
                    this.f7989g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private q4.i.b e() {
            try {
                q4.i.a aVarB = this.f7985c.b(this.f7983a, this.f7984b);
                if (aVarB.e() == 0) {
                    q4.i.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e7) {
                throw new RuntimeException("provider not found", e7);
            }
        }

        @Override // androidx.emoji2.text.e.h
        public void a(e.i iVar) {
            t4.j.k(iVar, "LoaderCallback cannot be null");
            synchronized (this.f7986d) {
                this.f7990h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f7986d) {
                try {
                    if (this.f7990h == null) {
                        return;
                    }
                    try {
                        q4.i.b bVarE = e();
                        int iA = bVarE.a();
                        if (iA == 2) {
                            synchronized (this.f7986d) {
                            }
                        }
                        if (iA != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iA + ")");
                        }
                        try {
                            p4.n.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f7985c.a(this.f7983a, bVarE);
                            ByteBuffer byteBufferA = i4.n.a(this.f7983a, null, bVarE.d());
                            if (byteBufferA == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            m mVarB = m.b(typefaceA, byteBufferA);
                            p4.n.b();
                            synchronized (this.f7986d) {
                                try {
                                    e.i iVar = this.f7990h;
                                    if (iVar != null) {
                                        iVar.b(mVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            p4.n.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f7986d) {
                            try {
                                e.i iVar2 = this.f7990h;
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
            synchronized (this.f7986d) {
                try {
                    if (this.f7990h == null) {
                        return;
                    }
                    if (this.f7988f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("emojiCompat");
                        this.f7989g = threadPoolExecutorB;
                        this.f7988f = threadPoolExecutorB;
                    }
                    this.f7988f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7993a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f7986d) {
                this.f7988f = executor;
            }
        }
    }

    public j(Context context, q4.e eVar) {
        super(new b(context, eVar, f7982k));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
