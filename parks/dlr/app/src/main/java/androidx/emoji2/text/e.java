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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f7883o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f7884p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile e f7885q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<f> f7887b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f7890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final h f7891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f7892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f7893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f7894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f7895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f7896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final InterfaceC0104e f7899n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f7886a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f7888c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f7889d = new Handler(Looper.getMainLooper());

    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.h f7900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile m f7901c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        class C0103a extends i {
            C0103a() {
            }

            @Override // androidx.emoji2.text.e.i
            public void a(Throwable th) {
                a.this.f7903a.p(th);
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
            return this.f7900b.b(charSequence, i6);
        }

        @Override // androidx.emoji2.text.e.b
        int b(CharSequence charSequence, int i6) {
            return this.f7900b.c(charSequence, i6);
        }

        @Override // androidx.emoji2.text.e.b
        void c() {
            try {
                this.f7903a.f7891f.a(new C0103a());
            } catch (Throwable th) {
                this.f7903a.p(th);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence d(CharSequence charSequence, int i6, int i7, int i8, boolean z5) {
            return this.f7900b.j(charSequence, i6, i7, i8, z5);
        }

        @Override // androidx.emoji2.text.e.b
        void e(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f7901c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f7903a.f7893h);
        }

        void f(m mVar) {
            if (mVar == null) {
                this.f7903a.p(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f7901c = mVar;
            m mVar2 = this.f7901c;
            j jVar = this.f7903a.f7892g;
            InterfaceC0104e interfaceC0104e = this.f7903a.f7899n;
            e eVar = this.f7903a;
            this.f7900b = new androidx.emoji2.text.h(mVar2, jVar, interfaceC0104e, eVar.f7894i, eVar.f7895j, androidx.emoji2.text.g.a());
            this.f7903a.q();
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e f7903a;

        b(e eVar) {
            this.f7903a = eVar;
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

        CharSequence d(CharSequence charSequence, int i6, int i7, int i8, boolean z5) {
            throw null;
        }

        void e(EditorInfo editorInfo) {
            throw null;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f7904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f7905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f7907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f7908e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set<f> f7909f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f7910g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f7911h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f7912i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        InterfaceC0104e f7913j = new androidx.emoji2.text.d();

        protected c(h hVar) {
            x4.j.k(hVar, "metadataLoader cannot be null.");
            this.f7904a = hVar;
        }

        protected final h a() {
            return this.f7904a;
        }

        public c b(int i6) {
            this.f7912i = i6;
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
    public interface InterfaceC0104e {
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
        private final List<f> f7914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f7915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7916c;

        g(f fVar, int i6) {
            this(Arrays.asList((f) x4.j.k(fVar, "initCallback cannot be null")), i6, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f7914a.size();
            int i6 = 0;
            if (this.f7916c != 1) {
                while (i6 < size) {
                    this.f7914a.get(i6).a(this.f7915b);
                    i6++;
                }
            } else {
                while (i6 < size) {
                    this.f7914a.get(i6).b();
                    i6++;
                }
            }
        }

        g(Collection<f> collection, int i6) {
            this(collection, i6, null);
        }

        g(Collection<f> collection, int i6, Throwable th) {
            x4.j.k(collection, "initCallbacks cannot be null");
            this.f7914a = new ArrayList(collection);
            this.f7916c = i6;
            this.f7915b = th;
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
        this.f7893h = cVar.f7906c;
        this.f7894i = cVar.f7907d;
        this.f7895j = cVar.f7908e;
        this.f7896k = cVar.f7910g;
        this.f7897l = cVar.f7911h;
        this.f7891f = cVar.f7904a;
        this.f7898m = cVar.f7912i;
        this.f7899n = cVar.f7913j;
        androidx.collection.b bVar = new androidx.collection.b();
        this.f7887b = bVar;
        j jVar = cVar.f7905b;
        this.f7892g = jVar == null ? new d() : jVar;
        Set<f> set = cVar.f7909f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f7909f);
        }
        this.f7890e = new a(this);
        o();
    }

    public static e c() {
        e eVar;
        synchronized (f7883o) {
            eVar = f7885q;
            x4.j.m(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean h(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z5) {
        return androidx.emoji2.text.h.d(inputConnection, editable, i6, i7, z5);
    }

    public static boolean i(Editable editable, int i6, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.e(editable, i6, keyEvent);
    }

    public static e j(c cVar) {
        e eVar;
        e eVar2 = f7885q;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (f7883o) {
            try {
                eVar = f7885q;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f7885q = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static boolean k() {
        return f7885q != null;
    }

    private boolean m() {
        return g() == 1;
    }

    private void o() {
        this.f7886a.writeLock().lock();
        try {
            if (this.f7898m == 0) {
                this.f7888c = 0;
            }
            this.f7886a.writeLock().unlock();
            if (g() == 0) {
                this.f7890e.c();
            }
        } catch (Throwable th) {
            this.f7886a.writeLock().unlock();
            throw th;
        }
    }

    public int d(CharSequence charSequence, int i6) {
        x4.j.m(m(), "Not initialized yet");
        x4.j.k(charSequence, "charSequence cannot be null");
        return this.f7890e.a(charSequence, i6);
    }

    public int e() {
        return this.f7897l;
    }

    public int f(CharSequence charSequence, int i6) {
        x4.j.m(m(), "Not initialized yet");
        x4.j.k(charSequence, "charSequence cannot be null");
        return this.f7890e.b(charSequence, i6);
    }

    public int g() {
        this.f7886a.readLock().lock();
        try {
            return this.f7888c;
        } finally {
            this.f7886a.readLock().unlock();
        }
    }

    public boolean l() {
        return this.f7896k;
    }

    public void n() {
        x4.j.m(this.f7898m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m()) {
            return;
        }
        this.f7886a.writeLock().lock();
        try {
            if (this.f7888c == 0) {
                this.f7886a.writeLock().unlock();
                return;
            }
            this.f7888c = 0;
            this.f7886a.writeLock().unlock();
            this.f7890e.c();
        } catch (Throwable th) {
            this.f7886a.writeLock().unlock();
            throw th;
        }
    }

    void p(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f7886a.writeLock().lock();
        try {
            this.f7888c = 2;
            arrayList.addAll(this.f7887b);
            this.f7887b.clear();
            this.f7886a.writeLock().unlock();
            this.f7889d.post(new g(arrayList, this.f7888c, th));
        } catch (Throwable th2) {
            this.f7886a.writeLock().unlock();
            throw th2;
        }
    }

    void q() {
        ArrayList arrayList = new ArrayList();
        this.f7886a.writeLock().lock();
        try {
            this.f7888c = 1;
            arrayList.addAll(this.f7887b);
            this.f7887b.clear();
            this.f7886a.writeLock().unlock();
            this.f7889d.post(new g(arrayList, this.f7888c));
        } catch (Throwable th) {
            this.f7886a.writeLock().unlock();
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
        boolean z5;
        x4.j.m(m(), "Not initialized yet");
        x4.j.h(i6, "start cannot be negative");
        x4.j.h(i7, "end cannot be negative");
        x4.j.h(i8, "maxEmojiCount cannot be negative");
        x4.j.b(i6 <= i7, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        x4.j.b(i6 <= charSequence.length(), "start should be < than charSequence length");
        x4.j.b(i7 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i6 == i7) {
            return charSequence;
        }
        if (i9 != 1) {
            z5 = i9 != 2 ? this.f7893h : false;
        } else {
            z5 = true;
        }
        return this.f7890e.d(charSequence, i6, i7, i8, z5);
    }

    public void v(f fVar) {
        x4.j.k(fVar, "initCallback cannot be null");
        this.f7886a.writeLock().lock();
        try {
            if (this.f7888c == 1 || this.f7888c == 2) {
                this.f7889d.post(new g(fVar, this.f7888c));
            } else {
                this.f7887b.add(fVar);
            }
        } finally {
            this.f7886a.writeLock().unlock();
        }
    }

    public void w(f fVar) {
        x4.j.k(fVar, "initCallback cannot be null");
        this.f7886a.writeLock().lock();
        try {
            this.f7887b.remove(fVar);
        } finally {
            this.f7886a.writeLock().unlock();
        }
    }

    public void x(EditorInfo editorInfo) {
        if (!m() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f7890e.e(editorInfo);
    }
}
