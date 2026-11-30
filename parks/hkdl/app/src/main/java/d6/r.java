package d6;

import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class r implements d6.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashSet<File> f11984l = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f11985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f11986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f11987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f11988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, ArrayList<d6.a.b>> f11989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Random f11990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d6.a.C0167a f11995k;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f11996a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f11996a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (r.this) {
                this.f11996a.open();
                r.this.s();
                r.this.f11986b.c();
            }
        }
    }

    public r(File file, d dVar, b6.b bVar) {
        this(file, dVar, bVar, null, false, false);
    }

    private void B(i iVar) {
        k kVarF = this.f11987c.f(iVar.f11937a);
        if (kVarF == null || !kVarF.k(iVar)) {
            return;
        }
        this.f11993i -= iVar.f11939c;
        if (this.f11988d != null) {
            String name = ((File) com.google.common.base.p.s(iVar.f11941e)).getName();
            try {
                this.f11988d.f(name);
            } catch (IOException unused) {
                v.h("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f11987c.n(kVarF.f11954b);
        x(iVar);
    }

    private void C() {
        ArrayList arrayList = new ArrayList();
        Iterator<k> it = this.f11987c.g().iterator();
        while (it.hasNext()) {
            for (s sVar : it.next().f()) {
                if (((File) com.google.common.base.p.s(sVar.f11941e)).length() != sVar.f11939c) {
                    arrayList.add(sVar);
                }
            }
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            B((i) arrayList.get(i6));
        }
    }

    private s D(String str, s sVar) {
        boolean z6;
        if (!this.f11991g) {
            return sVar;
        }
        String name = ((File) com.google.common.base.p.s(sVar.f11941e)).getName();
        long j6 = sVar.f11939c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f fVar = this.f11988d;
        if (fVar != null) {
            try {
                fVar.h(name, j6, jCurrentTimeMillis);
            } catch (IOException unused) {
                v.h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z6 = false;
        } else {
            z6 = true;
        }
        s sVarL = ((k) com.google.common.base.p.s(this.f11987c.f(str))).l(sVar, jCurrentTimeMillis, z6);
        y(sVar, sVarL);
        return sVarL;
    }

    private static synchronized void E(File file) {
        f11984l.remove(file.getAbsoluteFile());
    }

    private void m(s sVar) {
        this.f11987c.k(sVar.f11937a).a(sVar);
        this.f11993i += sVar.f11939c;
        w(sVar);
    }

    private static void o(File file) throws d6.a.C0167a {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        v.c("SimpleCache", str);
        throw new d6.a.C0167a(str);
    }

    private static long p(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    private s r(String str, long j6, long j7) {
        s sVarE;
        k kVarF = this.f11987c.f(str);
        if (kVarF == null) {
            return s.h(str, j6, j7);
        }
        while (true) {
            sVarE = kVarF.e(j6, j7);
            if (!sVarE.f11940d || ((File) com.google.common.base.p.s(sVarE.f11941e)).length() == sVarE.f11939c) {
                break;
            }
            C();
        }
        return sVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (!this.f11985a.exists()) {
            try {
                o(this.f11985a);
            } catch (d6.a.C0167a e7) {
                this.f11995k = e7;
                return;
            }
        }
        File[] fileArrListFiles = this.f11985a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f11985a;
            v.c("SimpleCache", str);
            this.f11995k = new d6.a.C0167a(str);
            return;
        }
        long jU = u(fileArrListFiles);
        this.f11992h = jU;
        if (jU == -1) {
            try {
                this.f11992h = p(this.f11985a);
            } catch (IOException e8) {
                String str2 = "Failed to create cache UID: " + this.f11985a;
                v.d("SimpleCache", str2, e8);
                this.f11995k = new d6.a.C0167a(str2, e8);
                return;
            }
        }
        try {
            this.f11987c.l(this.f11992h);
            f fVar = this.f11988d;
            if (fVar != null) {
                fVar.e(this.f11992h);
                Map<String, e> mapB = this.f11988d.b();
                t(this.f11985a, true, fileArrListFiles, mapB);
                this.f11988d.g(mapB.keySet());
            } else {
                t(this.f11985a, true, fileArrListFiles, null);
            }
            this.f11987c.p();
            try {
                this.f11987c.q();
            } catch (IOException e9) {
                v.d("SimpleCache", "Storing index file failed", e9);
            }
        } catch (IOException e10) {
            String str3 = "Failed to initialize cache indices: " + this.f11985a;
            v.d("SimpleCache", str3, e10);
            this.f11995k = new d6.a.C0167a(str3, e10);
        }
    }

    private void t(File file, boolean z6, File[] fileArr, Map<String, e> map) {
        long j6;
        long j7;
        if (fileArr == null || fileArr.length == 0) {
            if (z6) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z6 && name.indexOf(46) == -1) {
                t(file2, false, file2.listFiles(), map);
            } else if (!z6 || (!l.m(name) && !name.endsWith(".uid"))) {
                e eVarRemove = map != null ? map.remove(name) : null;
                if (eVarRemove != null) {
                    j6 = eVarRemove.f11931a;
                    j7 = eVarRemove.f11932b;
                } else {
                    j6 = -1;
                    j7 = -9223372036854775807L;
                }
                s sVarF = s.f(file2, j6, j7, this.f11987c);
                if (sVarF != null) {
                    m(sVarF);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long u(File[] fileArr) {
        int length = fileArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            File file = fileArr[i6];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return z(name);
                } catch (NumberFormatException unused) {
                    v.c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean v(File file) {
        return f11984l.add(file.getAbsoluteFile());
    }

    private void w(s sVar) {
        ArrayList<d6.a.b> arrayList = this.f11989e.get(sVar.f11937a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).f(this, sVar);
            }
        }
        this.f11986b.f(this, sVar);
    }

    private void x(i iVar) {
        ArrayList<d6.a.b> arrayList = this.f11989e.get(iVar.f11937a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).b(this, iVar);
            }
        }
        this.f11986b.b(this, iVar);
    }

    private void y(s sVar, i iVar) {
        ArrayList<d6.a.b> arrayList = this.f11989e.get(sVar.f11937a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).e(this, sVar, iVar);
            }
        }
        this.f11986b.e(this, sVar, iVar);
    }

    private static long z(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    public synchronized void A() {
        File file;
        if (this.f11994j) {
            return;
        }
        this.f11989e.clear();
        C();
        try {
            try {
                this.f11987c.q();
                file = this.f11985a;
            } catch (IOException e7) {
                v.d("SimpleCache", "Storing index file failed", e7);
                file = this.f11985a;
            }
            E(file);
            this.f11994j = true;
        } catch (Throwable th) {
            E(this.f11985a);
            this.f11994j = true;
            throw th;
        }
    }

    @Override // d6.a
    public synchronized m a(String str) {
        com.google.common.base.p.y(!this.f11994j);
        return this.f11987c.h(str);
    }

    @Override // d6.a
    public synchronized i b(String str, long j6, long j7) throws d6.a.C0167a, InterruptedException {
        i iVarF;
        com.google.common.base.p.y(!this.f11994j);
        n();
        while (true) {
            iVarF = f(str, j6, j7);
            if (iVarF == null) {
                wait();
            }
        }
        return iVarF;
    }

    @Override // d6.a
    public synchronized void c(String str) {
        com.google.common.base.p.y(!this.f11994j);
        Iterator<i> it = q(str).iterator();
        while (it.hasNext()) {
            B(it.next());
        }
    }

    @Override // d6.a
    public synchronized File d(String str, long j6, long j7) throws Throwable {
        Throwable th;
        try {
            try {
                com.google.common.base.p.y(!this.f11994j);
                n();
                k kVarF = this.f11987c.f(str);
                com.google.common.base.p.s(kVarF);
                com.google.common.base.p.y(kVarF.h(j6, j7));
                if (!this.f11985a.exists()) {
                    try {
                        o(this.f11985a);
                        C();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f11986b.d(this, str, j6, j7);
                File file = new File(this.f11985a, Integer.toString(this.f11990f.nextInt(10)));
                if (!file.exists()) {
                    o(file);
                }
                return s.l(file, kVarF.f11953a, j6, System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // d6.a
    public synchronized long e(String str, long j6, long j7) {
        long j8;
        long j9 = j7 == -1 ? Long.MAX_VALUE : j7 + j6;
        long j10 = j9 >= 0 ? j9 : Long.MAX_VALUE;
        j8 = 0;
        while (j6 < j10) {
            long jG = g(str, j6, j10 - j6);
            if (jG > 0) {
                j8 += jG;
            } else {
                jG = -jG;
            }
            j6 += jG;
        }
        return j8;
    }

    @Override // d6.a
    public synchronized i f(String str, long j6, long j7) throws d6.a.C0167a {
        com.google.common.base.p.y(!this.f11994j);
        n();
        s sVarR = r(str, j6, j7);
        if (sVarR.f11940d) {
            return D(str, sVarR);
        }
        if (this.f11987c.k(str).j(j6, sVarR.f11939c)) {
            return sVarR;
        }
        return null;
    }

    @Override // d6.a
    public synchronized long g(String str, long j6, long j7) {
        k kVarF;
        com.google.common.base.p.y(!this.f11994j);
        if (j7 == -1) {
            j7 = Long.MAX_VALUE;
        }
        kVarF = this.f11987c.f(str);
        return kVarF != null ? kVarF.c(j6, j7) : -j7;
    }

    @Override // d6.a
    public synchronized void h(i iVar) {
        com.google.common.base.p.y(!this.f11994j);
        k kVar = (k) com.google.common.base.p.s(this.f11987c.f(iVar.f11937a));
        kVar.m(iVar.f11938b);
        this.f11987c.n(kVar.f11954b);
        notifyAll();
    }

    @Override // d6.a
    public synchronized void i(String str, n nVar) throws d6.a.C0167a {
        com.google.common.base.p.y(!this.f11994j);
        n();
        this.f11987c.d(str, nVar);
        try {
            this.f11987c.q();
        } catch (IOException e7) {
            throw new d6.a.C0167a(e7);
        }
    }

    @Override // d6.a
    public synchronized void j(File file, long j6) throws d6.a.C0167a {
        boolean z6 = true;
        com.google.common.base.p.y(!this.f11994j);
        if (file.exists()) {
            if (j6 == 0) {
                file.delete();
                return;
            }
            s sVar = (s) com.google.common.base.p.s(s.g(file, j6, this.f11987c));
            k kVar = (k) com.google.common.base.p.s(this.f11987c.f(sVar.f11937a));
            com.google.common.base.p.y(kVar.h(sVar.f11938b, sVar.f11939c));
            long jB = m.b(kVar.d());
            if (jB != -1) {
                if (sVar.f11938b + sVar.f11939c > jB) {
                    z6 = false;
                }
                com.google.common.base.p.y(z6);
            }
            if (this.f11988d == null) {
                m(sVar);
                this.f11987c.q();
                notifyAll();
                return;
            }
            try {
                this.f11988d.h(file.getName(), sVar.f11939c, sVar.f11942f);
                m(sVar);
                try {
                    this.f11987c.q();
                    notifyAll();
                    return;
                } catch (IOException e7) {
                    throw new d6.a.C0167a(e7);
                }
            } catch (IOException e8) {
                throw new d6.a.C0167a(e8);
            }
            throw th;
        }
    }

    public synchronized void n() throws d6.a.C0167a {
        d6.a.C0167a c0167a = this.f11995k;
        if (c0167a != null) {
            throw c0167a;
        }
    }

    public synchronized NavigableSet<i> q(String str) {
        k kVarF;
        try {
            com.google.common.base.p.y(!this.f11994j);
            kVarF = this.f11987c.f(str);
        } catch (Throwable th) {
            throw th;
        }
        return (kVarF == null || kVarF.g()) ? new TreeSet() : new TreeSet((Collection) kVarF.f());
    }

    public r(File file, d dVar, b6.b bVar, byte[] bArr, boolean z6, boolean z7) {
        this(file, dVar, new l(bVar, file, bArr, z6, z7), (bVar == null || z7) ? null : new f(bVar));
    }

    r(File file, d dVar, l lVar, f fVar) {
        if (v(file)) {
            this.f11985a = file;
            this.f11986b = dVar;
            this.f11987c = lVar;
            this.f11988d = fVar;
            this.f11989e = new HashMap<>();
            this.f11990f = new Random();
            this.f11991g = dVar.a();
            this.f11992h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
