package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f7921o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f7922p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile e f7923q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<f> f7925b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f7928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final h f7929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f7930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f7931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f7932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f7933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f7934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final InterfaceC0107e f7937n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f7924a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f7926c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f7927d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.h f7938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile m f7939c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        class C0106a extends i {
            C0106a() {
            }

            @Override // androidx.emoji2.text.e.i
            public void a(Throwable th) {
                a.this.f7941a.p(th);
            }

            @Override // androidx.emoji2.text.e.i
            public void b(m mVar) {
                a.this.f(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        @Override // androidx.emoji2.text.e.b
        int a(CharSequence charSequence, int i6) {
            return this.f7938b.b(charSequence, i6);
        }

        @Override // androidx.emoji2.text.e.b
        int b(CharSequence charSequence, int i6) {
            return this.f7938b.c(charSequence, i6);
        }

        @Override // androidx.emoji2.text.e.b
        void c() {
            try {
                this.f7941a.f7929f.a(new C0106a());
            } catch (Throwable th) {
                this.f7941a.p(th);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence d(CharSequence charSequence, int i6, int i7, int i8, boolean z6) {
            return this.f7938b.j(charSequence, i6, i7, i8, z6);
        }

        @Override // androidx.emoji2.text.e.b
        void e(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f7939c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f7941a.f7931h);
        }

        void f(m mVar) {
            if (mVar == null) {
                this.f7941a.p(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f7939c = mVar;
            m mVar2 = this.f7939c;
            j jVar = this.f7941a.f7930g;
            InterfaceC0107e interfaceC0107e = this.f7941a.f7937n;
            e eVar = this.f7941a;
            this.f7938b = new androidx.emoji2.text.h(mVar2, jVar, interfaceC0107e, eVar.f7932i, eVar.f7933j, androidx.emoji2.text.g.a());
            this.f7941a.q();
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e f7941a;

        b(e eVar) {
            this.f7941a = eVar;
        }

        int a(CharSequence charSequence, int i6) {
            throw null;
        }

        int b(CharSequence charSequence, int i6) {
            throw null;
        }

        void c() {
            throw null;
        }

        CharSequence d(CharSequence charSequence, int i6, int i7, int i8, boolean z6) {
            throw null;
        }

        void e(EditorInfo editorInfo) {
            throw null;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f7942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f7943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f7946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set<f> f7947f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f7948g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7949h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f7950i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        InterfaceC0107e f7951j = new androidx.emoji2.text.d();

        protected c(h hVar) {
            t4.j.k(hVar, "metadataLoader cannot be null.");
            this.f7942a = hVar;
        }

        protected final h a() {
            return this.f7942a;
        }

        public c b(int i6) {
            this.f7950i = i6;
            return this;
        }
    }

    public static class d implements j {
        @Override // androidx.emoji2.text.e.j
        public androidx.emoji2.text.i a(o oVar) {
            return new p(oVar);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$e, reason: collision with other inner class name */
    public interface InterfaceC0107e {
        boolean a(CharSequence charSequence, int i6, int i7, int i8);
    }

    public static abstract class f {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    private static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<f> f7952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f7953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7954c;

        g(f fVar, int i6) {
            this(Arrays.asList((f) t4.j.k(fVar, "initCallback cannot be null")), i6, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f7952a.size();
            int i6 = 0;
            if (this.f7954c != 1) {
                while (i6 < size) {
                    this.f7952a.get(i6).a(this.f7953b);
                    i6++;
                }
            } else {
                while (i6 < size) {
                    this.f7952a.get(i6).b();
                    i6++;
                }
            }
        }

        g(Collection<f> collection, int i6) {
            this(collection, i6, null);
        }

        g(Collection<f> collection, int i6, Throwable th) {
            t4.j.k(collection, "initCallbacks cannot be null");
            this.f7952a = new ArrayList(collection);
            this.f7954c = i6;
            this.f7953b = th;
        }
    }

    public interface h {
        void a(i iVar);
    }

    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(m mVar);
    }

    public interface j {
        androidx.emoji2.text.i a(o oVar);
    }

    private e(c cVar) {
        this.f7931h = cVar.f7944c;
        this.f7932i = cVar.f7945d;
        this.f7933j = cVar.f7946e;
        this.f7934k = cVar.f7948g;
        this.f7935l = cVar.f7949h;
        this.f7929f = cVar.f7942a;
        this.f7936m = cVar.f7950i;
        this.f7937n = cVar.f7951j;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f7925b = bVar;
        j jVar = cVar.f7943b;
        this.f7930g = jVar == null ? new d() : jVar;
        Set<f> set = cVar.f7947f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f7947f);
        }
        this.f7928e = new a(this);
        o();
    }

    public static e c() {
        e eVar;
        synchronized (f7921o) {
            eVar = f7923q;
            t4.j.m(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean h(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z6) {
        return androidx.emoji2.text.h.d(inputConnection, editable, i6, i7, z6);
    }

    public static boolean i(Editable editable, int i6, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.e(editable, i6, keyEvent);
    }

    public static e j(c cVar) {
        e eVar;
        e eVar2 = f7923q;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (f7921o) {
            try {
                eVar = f7923q;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f7923q = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static boolean k() {
        return f7923q != null;
    }

    private boolean m() {
        return g() == 1;
    }

    private void o() {
        this.f7924a.writeLock().lock();
        try {
            if (this.f7936m == 0) {
                this.f7926c = 0;
            }
            this.f7924a.writeLock().unlock();
            if (g() == 0) {
                this.f7928e.c();
            }
        } catch (Throwable th) {
            this.f7924a.writeLock().unlock();
            throw th;
        }
    }

    public int d(CharSequence charSequence, int i6) {
        t4.j.m(m(), "Not initialized yet");
        t4.j.k(charSequence, "charSequence cannot be null");
        return this.f7928e.a(charSequence, i6);
    }

    public int e() {
        return this.f7935l;
    }

    public int f(CharSequence charSequence, int i6) {
        t4.j.m(m(), "Not initialized yet");
        t4.j.k(charSequence, "charSequence cannot be null");
        return this.f7928e.b(charSequence, i6);
    }

    public int g() {
        this.f7924a.readLock().lock();
        try {
            return this.f7926c;
        } finally {
            this.f7924a.readLock().unlock();
        }
    }

    public boolean l() {
        return this.f7934k;
    }

    public void n() {
        t4.j.m(this.f7936m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m()) {
            return;
        }
        this.f7924a.writeLock().lock();
        try {
            if (this.f7926c == 0) {
                this.f7924a.writeLock().unlock();
                return;
            }
            this.f7926c = 0;
            this.f7924a.writeLock().unlock();
            this.f7928e.c();
        } catch (Throwable th) {
            this.f7924a.writeLock().unlock();
            throw th;
        }
    }

    void p(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f7924a.writeLock().lock();
        try {
            this.f7926c = 2;
            arrayList.addAll(this.f7925b);
            this.f7925b.clear();
            this.f7924a.writeLock().unlock();
            this.f7927d.post(new g(arrayList, this.f7926c, th));
        } catch (Throwable th2) {
            this.f7924a.writeLock().unlock();
            throw th2;
        }
    }

    void q() {
        ArrayList arrayList = new ArrayList();
        this.f7924a.writeLock().lock();
        try {
            this.f7926c = 1;
            arrayList.addAll(this.f7925b);
            this.f7925b.clear();
            this.f7924a.writeLock().unlock();
            this.f7927d.post(new g(arrayList, this.f7926c));
        } catch (Throwable th) {
            this.f7924a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence r(CharSequence charSequence) {
        return s(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence s(CharSequence charSequence, int i6, int i7) {
        return t(charSequence, i6, i7, Integer.MAX_VALUE);
    }

    public CharSequence t(CharSequence charSequence, int i6, int i7, int i8) {
        return u(charSequence, i6, i7, i8, 0);
    }

    public CharSequence u(CharSequence charSequence, int i6, int i7, int i8, int i9) {
        boolean z6;
        t4.j.m(m(), "Not initialized yet");
        t4.j.h(i6, "start cannot be negative");
        t4.j.h(i7, "end cannot be negative");
        t4.j.h(i8, "maxEmojiCount cannot be negative");
        t4.j.b(i6 <= i7, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        t4.j.b(i6 <= charSequence.length(), "start should be < than charSequence length");
        t4.j.b(i7 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i6 == i7) {
            return charSequence;
        }
        if (i9 != 1) {
            z6 = i9 != 2 ? this.f7931h : false;
        } else {
            z6 = true;
        }
        return this.f7928e.d(charSequence, i6, i7, i8, z6);
    }

    public void v(f fVar) {
        t4.j.k(fVar, "initCallback cannot be null");
        this.f7924a.writeLock().lock();
        try {
            if (this.f7926c == 1 || this.f7926c == 2) {
                this.f7927d.post(new g(fVar, this.f7926c));
            } else {
                this.f7925b.add(fVar);
            }
        } finally {
            this.f7924a.writeLock().unlock();
        }
    }

    public void w(f fVar) {
        t4.j.k(fVar, "initCallback cannot be null");
        this.f7924a.writeLock().lock();
        try {
            this.f7925b.remove(fVar);
        } finally {
            this.f7924a.writeLock().unlock();
        }
    }

    public void x(EditorInfo editorInfo) {
        if (!m() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f7928e.e(editorInfo);
    }
}
