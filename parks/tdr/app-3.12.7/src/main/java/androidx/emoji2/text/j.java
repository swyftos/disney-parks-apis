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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j extends e.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f18446j = new a();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a {
        public Typeface a(Context context, j0.g.b bVar) throws PackageManager.NameNotFoundException {
            return p119j0.g.a(context, null, new j0.g.b[]{bVar});
        }

        public j0.g.a b(Context context, p119j0.e eVar) throws PackageManager.NameNotFoundException {
            return p119j0.g.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    static class b implements e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f18447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p119j0.e f18448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f18449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f18450d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f18451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f18452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f18453g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        e.h f18454h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f18455i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f18456j;

        b(Context context, p119j0.e eVar, a aVar) {
            p146l0.h.h(context, "Context cannot be null");
            p146l0.h.h(eVar, "FontRequest cannot be null");
            this.f18447a = context.getApplicationContext();
            this.f18448b = eVar;
            this.f18449c = aVar;
        }

        private void b() {
            synchronized (this.f18450d) {
                try {
                    this.f18454h = null;
                    ContentObserver contentObserver = this.f18455i;
                    if (contentObserver != null) {
                        this.f18449c.c(this.f18447a, contentObserver);
                        this.f18455i = null;
                    }
                    Handler handler = this.f18451e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f18456j);
                    }
                    this.f18451e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f18453g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f18452f = null;
                    this.f18453g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private j0.g.b e() {
            try {
                j0.g.a aVarB = this.f18449c.b(this.f18447a, this.f18448b);
                if (aVarB.e() == 0) {
                    j0.g.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.e.g
        public void a(e.h hVar) {
            p146l0.h.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f18450d) {
                this.f18454h = hVar;
            }
            d();
        }

        void c() {
            synchronized (this.f18450d) {
                try {
                    if (this.f18454h == null) {
                        return;
                    }
                    try {
                        j0.g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f18450d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            p106i0.k.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f18449c.a(this.f18447a, bVarE);
                            ByteBuffer byteBufferA = p015b0.l.a(this.f18447a, null, bVarE.d());
                            if (byteBufferA == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            m mVarB = m.b(typefaceA, byteBufferA);
                            p106i0.k.b();
                            synchronized (this.f18450d) {
                                try {
                                    e.h hVar = this.f18454h;
                                    if (hVar != null) {
                                        hVar.b(mVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            p106i0.k.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f18450d) {
                            try {
                                e.h hVar2 = this.f18454h;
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
            synchronized (this.f18450d) {
                try {
                    if (this.f18454h == null) {
                        return;
                    }
                    if (this.f18452f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("emojiCompat");
                        this.f18453g = threadPoolExecutorB;
                        this.f18452f = threadPoolExecutorB;
                    }
                    this.f18452f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18457a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f18450d) {
                this.f18452f = executor;
            }
        }
    }

    public j(Context context, p119j0.e eVar) {
        super(new b(context, eVar, f18446j));
    }

    public j c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
