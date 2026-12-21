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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f18389n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f18390o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile e f18391p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<AbstractC0214e> f18393b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f18396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g f18397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f18398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f18399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int[] f18400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f18401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f18402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f18403l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f18404m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f18392a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f18394c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f18395d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.h f18405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile m f18406c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmojiCompat.java */
        class C0213a extends h {
            C0213a() {
            }

            @Override // androidx.emoji2.text.e.h
            public void a(Throwable th) {
                a.this.f18408a.m(th);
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
                this.f18408a.f18397f.a(new C0213a());
            } catch (Throwable th) {
                this.f18408a.m(th);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f18405b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.e.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f18406c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f18408a.f18398g);
        }

        void d(m mVar) {
            if (mVar == null) {
                this.f18408a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f18406c = mVar;
            m mVar2 = this.f18406c;
            i iVar = new i();
            d dVar = this.f18408a.f18404m;
            e eVar = this.f18408a;
            this.f18405b = new androidx.emoji2.text.h(mVar2, iVar, dVar, eVar.f18399h, eVar.f18400i);
            this.f18408a.n();
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e f18408a;

        b(e eVar) {
            this.f18408a = eVar;
        }

        void a() {
            throw null;
        }

        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            throw null;
        }

        void c(EditorInfo editorInfo) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f18409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f18410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f18411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f18412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Set<AbstractC0214e> f18413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f18414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f18415g = -16711936;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f18416h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        d f18417i = new androidx.emoji2.text.d();

        protected c(g gVar) {
            p146l0.h.h(gVar, "metadataLoader cannot be null.");
            this.f18409a = gVar;
        }

        protected final g a() {
            return this.f18409a;
        }

        public c b(int i10) {
            this.f18416h = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface d {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<AbstractC0214e> f18418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f18419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18420c;

        f(AbstractC0214e abstractC0214e, int i10) {
            this(Arrays.asList((AbstractC0214e) p146l0.h.h(abstractC0214e, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f18418a.size();
            int i10 = 0;
            if (this.f18420c != 1) {
                while (i10 < size) {
                    this.f18418a.get(i10).a(this.f18419b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    this.f18418a.get(i10).b();
                    i10++;
                }
            }
        }

        f(Collection<AbstractC0214e> collection, int i10) {
            this(collection, i10, null);
        }

        f(Collection<AbstractC0214e> collection, int i10, Throwable th) {
            p146l0.h.h(collection, "initCallbacks cannot be null");
            this.f18418a = new ArrayList(collection);
            this.f18420c = i10;
            this.f18419b = th;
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
        this.f18398g = cVar.f18410b;
        this.f18399h = cVar.f18411c;
        this.f18400i = cVar.f18412d;
        this.f18401j = cVar.f18414f;
        this.f18402k = cVar.f18415g;
        this.f18397f = cVar.f18409a;
        this.f18403l = cVar.f18416h;
        this.f18404m = cVar.f18417i;
        S.b bVar = new S.b();
        this.f18393b = bVar;
        Set<AbstractC0214e> set = cVar.f18413e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f18413e);
        }
        this.f18396e = new a(this);
        l();
    }

    public static e b() {
        e eVar;
        synchronized (f18389n) {
            eVar = f18391p;
            p146l0.h.j(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.h.c(inputConnection, editable, i10, i11, z10);
    }

    public static boolean f(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.d(editable, i10, keyEvent);
    }

    public static e g(c cVar) {
        e eVar;
        e eVar2 = f18391p;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (f18389n) {
            try {
                eVar = f18391p;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f18391p = eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static boolean h() {
        return f18391p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    private void l() {
        this.f18392a.writeLock().lock();
        try {
            if (this.f18403l == 0) {
                this.f18394c = 0;
            }
            this.f18392a.writeLock().unlock();
            if (d() == 0) {
                this.f18396e.a();
            }
        } catch (Throwable th) {
            this.f18392a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f18402k;
    }

    public int d() {
        this.f18392a.readLock().lock();
        try {
            return this.f18394c;
        } finally {
            this.f18392a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f18401j;
    }

    public void k() {
        p146l0.h.j(this.f18403l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f18392a.writeLock().lock();
        try {
            if (this.f18394c == 0) {
                this.f18392a.writeLock().unlock();
                return;
            }
            this.f18394c = 0;
            this.f18392a.writeLock().unlock();
            this.f18396e.a();
        } catch (Throwable th) {
            this.f18392a.writeLock().unlock();
            throw th;
        }
    }

    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f18392a.writeLock().lock();
        try {
            this.f18394c = 2;
            arrayList.addAll(this.f18393b);
            this.f18393b.clear();
            this.f18392a.writeLock().unlock();
            this.f18395d.post(new f(arrayList, this.f18394c, th));
        } catch (Throwable th2) {
            this.f18392a.writeLock().unlock();
            throw th2;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f18392a.writeLock().lock();
        try {
            this.f18394c = 1;
            arrayList.addAll(this.f18393b);
            this.f18393b.clear();
            this.f18392a.writeLock().unlock();
            this.f18395d.post(new f(arrayList, this.f18394c));
        } catch (Throwable th) {
            this.f18392a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i10, int i11) {
        return q(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11, int i12) {
        return r(charSequence, i10, i11, i12, 0);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        p146l0.h.j(j(), "Not initialized yet");
        p146l0.h.e(i10, "start cannot be negative");
        p146l0.h.e(i11, "end cannot be negative");
        p146l0.h.e(i12, "maxEmojiCount cannot be negative");
        p146l0.h.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        p146l0.h.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        p146l0.h.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f18398g : false;
        } else {
            z10 = true;
        }
        return this.f18396e.b(charSequence, i10, i11, i12, z10);
    }

    public void s(AbstractC0214e abstractC0214e) {
        p146l0.h.h(abstractC0214e, "initCallback cannot be null");
        this.f18392a.writeLock().lock();
        try {
            if (this.f18394c == 1 || this.f18394c == 2) {
                this.f18395d.post(new f(abstractC0214e, this.f18394c));
            } else {
                this.f18393b.add(abstractC0214e);
            }
        } finally {
            this.f18392a.writeLock().unlock();
        }
    }

    public void t(AbstractC0214e abstractC0214e) {
        p146l0.h.h(abstractC0214e, "initCallback cannot be null");
        this.f18392a.writeLock().lock();
        try {
            this.f18393b.remove(abstractC0214e);
        } finally {
            this.f18392a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (!j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f18396e.c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class AbstractC0214e {
        public void b() {
        }

        public void a(Throwable th) {
        }
    }
}
