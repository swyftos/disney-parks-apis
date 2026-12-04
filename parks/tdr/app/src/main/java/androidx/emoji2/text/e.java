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

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f9037n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f9038o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile e f9039p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<AbstractC0098e> f9041b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f9044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g f9045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f9046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f9047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int[] f9048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f9049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f9051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f9052m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f9040a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f9042c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f9043d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.h f9053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile m f9054c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmojiCompat.java */
        class C0097a extends h {
            C0097a() {
            }

            @Override // androidx.emoji2.text.e.h
            public void a(Throwable th) {
                a.this.f9056a.m(th);
            }

            @Override // androidx.emoji2.text.e.h
            public void b(m mVar) {
                a.this.d(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        @Override // androidx.emoji2.text.e.b
        void a() {
            try {
                this.f9056a.f9045f.a(new C0097a());
            } catch (Throwable th) {
                this.f9056a.m(th);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence b(CharSequence charSequence, int i5, int i6, int i7, boolean z4) {
            return this.f9053b.h(charSequence, i5, i6, i7, z4);
        }

        @Override // androidx.emoji2.text.e.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f9054c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f9056a.f9046g);
        }

        void d(m mVar) {
            if (mVar == null) {
                this.f9056a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f9054c = mVar;
            m mVar2 = this.f9054c;
            i iVar = new i();
            d dVar = this.f9056a.f9052m;
            e eVar = this.f9056a;
            this.f9053b = new androidx.emoji2.text.h(mVar2, iVar, dVar, eVar.f9047h, eVar.f9048i);
            this.f9056a.n();
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e f9056a;

        b(e eVar) {
            this.f9056a = eVar;
        }

        void a() {
            throw null;
        }

        CharSequence b(CharSequence charSequence, int i5, int i6, int i7, boolean z4) {
            throw null;
        }

        void c(EditorInfo editorInfo) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f9057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f9058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f9059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f9060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Set<AbstractC0098e> f9061e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f9062f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9063g = -16711936;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9064h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        d f9065i = new androidx.emoji2.text.d();

        protected c(g gVar) {
            p062m0.h.h(gVar, "metadataLoader cannot be null.");
            this.f9057a = gVar;
        }

        protected final g a() {
            return this.f9057a;
        }

        public c b(int i5) {
            this.f9064h = i5;
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface d {
        boolean a(CharSequence charSequence, int i5, int i6, int i7);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<AbstractC0098e> f9066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f9067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9068c;

        f(AbstractC0098e abstractC0098e, int i5) {
            this(Arrays.asList((AbstractC0098e) p062m0.h.h(abstractC0098e, "initCallback cannot be null")), i5, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f9066a.size();
            int i5 = 0;
            if (this.f9068c != 1) {
                while (i5 < size) {
                    this.f9066a.get(i5).a(this.f9067b);
                    i5++;
                }
            } else {
                while (i5 < size) {
                    this.f9066a.get(i5).b();
                    i5++;
                }
            }
        }

        f(Collection<AbstractC0098e> collection, int i5) {
            this(collection, i5, null);
        }

        f(Collection<AbstractC0098e> collection, int i5, Throwable th) {
            p062m0.h.h(collection, "initCallbacks cannot be null");
            this.f9066a = new ArrayList(collection);
            this.f9068c = i5;
            this.f9067b = th;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface g {
        void a(h hVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(m mVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    static class i {
        i() {
        }

        androidx.emoji2.text.i a(androidx.emoji2.text.g gVar) {
            return new o(gVar);
        }
    }

    private e(c cVar) {
        this.f9046g = cVar.f9058b;
        this.f9047h = cVar.f9059c;
        this.f9048i = cVar.f9060d;
        this.f9049j = cVar.f9062f;
        this.f9050k = cVar.f9063g;
        this.f9045f = cVar.f9057a;
        this.f9051l = cVar.f9064h;
        this.f9052m = cVar.f9065i;
        S.b bVar = new S.b();
        this.f9041b = bVar;
        Set<AbstractC0098e> set = cVar.f9061e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f9061e);
        }
        this.f9044e = new a(this);
        l();
    }

    public static e b() {
        e eVar;
        synchronized (f9037n) {
            eVar = f9039p;
            p062m0.h.j(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i5, int i6, boolean z4) {
        return androidx.emoji2.text.h.c(inputConnection, editable, i5, i6, z4);
    }

    public static boolean f(Editable editable, int i5, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.d(editable, i5, keyEvent);
    }

    public static e g(c cVar) {
        e eVar;
        e eVar2 = f9039p;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (f9037n) {
            try {
                eVar = f9039p;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f9039p = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static boolean h() {
        return f9039p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    private void l() {
        this.f9040a.writeLock().lock();
        try {
            if (this.f9051l == 0) {
                this.f9042c = 0;
            }
            this.f9040a.writeLock().unlock();
            if (d() == 0) {
                this.f9044e.a();
            }
        } catch (Throwable th) {
            this.f9040a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f9050k;
    }

    public int d() {
        this.f9040a.readLock().lock();
        try {
            return this.f9042c;
        } finally {
            this.f9040a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f9049j;
    }

    public void k() {
        p062m0.h.j(this.f9051l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f9040a.writeLock().lock();
        try {
            if (this.f9042c == 0) {
                this.f9040a.writeLock().unlock();
                return;
            }
            this.f9042c = 0;
            this.f9040a.writeLock().unlock();
            this.f9044e.a();
        } catch (Throwable th) {
            this.f9040a.writeLock().unlock();
            throw th;
        }
    }

    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f9040a.writeLock().lock();
        try {
            this.f9042c = 2;
            arrayList.addAll(this.f9041b);
            this.f9041b.clear();
            this.f9040a.writeLock().unlock();
            this.f9043d.post(new f(arrayList, this.f9042c, th));
        } catch (Throwable th2) {
            this.f9040a.writeLock().unlock();
            throw th2;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f9040a.writeLock().lock();
        try {
            this.f9042c = 1;
            arrayList.addAll(this.f9041b);
            this.f9041b.clear();
            this.f9040a.writeLock().unlock();
            this.f9043d.post(new f(arrayList, this.f9042c));
        } catch (Throwable th) {
            this.f9040a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i5, int i6) {
        return q(charSequence, i5, i6, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i5, int i6, int i7) {
        return r(charSequence, i5, i6, i7, 0);
    }

    public CharSequence r(CharSequence charSequence, int i5, int i6, int i7, int i8) {
        boolean z4;
        p062m0.h.j(j(), "Not initialized yet");
        p062m0.h.e(i5, "start cannot be negative");
        p062m0.h.e(i6, "end cannot be negative");
        p062m0.h.e(i7, "maxEmojiCount cannot be negative");
        p062m0.h.b(i5 <= i6, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        p062m0.h.b(i5 <= charSequence.length(), "start should be < than charSequence length");
        p062m0.h.b(i6 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i5 == i6) {
            return charSequence;
        }
        if (i8 != 1) {
            z4 = i8 != 2 ? this.f9046g : false;
        } else {
            z4 = true;
        }
        return this.f9044e.b(charSequence, i5, i6, i7, z4);
    }

    public void s(AbstractC0098e abstractC0098e) {
        p062m0.h.h(abstractC0098e, "initCallback cannot be null");
        this.f9040a.writeLock().lock();
        try {
            if (this.f9042c == 1 || this.f9042c == 2) {
                this.f9043d.post(new f(abstractC0098e, this.f9042c));
            } else {
                this.f9041b.add(abstractC0098e);
            }
        } finally {
            this.f9040a.writeLock().unlock();
        }
    }

    public void t(AbstractC0098e abstractC0098e) {
        p062m0.h.h(abstractC0098e, "initCallback cannot be null");
        this.f9040a.writeLock().lock();
        try {
            this.f9041b.remove(abstractC0098e);
        } finally {
            this.f9040a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (!j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f9044e.c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class AbstractC0098e {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
