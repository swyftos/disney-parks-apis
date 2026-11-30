package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.exoplayer.scheduler.Requirements;
import com.google.common.base.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import s6.l;
import s6.r;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f {
    public static final Requirements q = new Requirements(1);
    private final Context a;
    private final r b;
    private final Handler c;
    private final c d;
    private final v6.a.c e;
    private final CopyOnWriteArraySet<d> f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private List<androidx.media3.exoplayer.offline.c> o;
    private v6.a p;

    private static final class b {
        public final androidx.media3.exoplayer.offline.c a;
        public final boolean b;
        public final List<androidx.media3.exoplayer.offline.c> c;
        public final Exception d;

        public b(androidx.media3.exoplayer.offline.c cVar, boolean z, List<androidx.media3.exoplayer.offline.c> list, Exception exc) {
            this.a = cVar;
            this.b = z;
            this.c = list;
            this.d = exc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends Handler {
        public boolean a;
        private final HandlerThread b;
        private final r c;
        private final l d;
        private final Handler e;
        private final ArrayList<androidx.media3.exoplayer.offline.c> f;
        private final HashMap<String, e> g;
        private int h;
        private boolean i;
        private int j;
        private int k;
        private int l;
        private boolean m;

        public c(HandlerThread handlerThread, r rVar, l lVar, Handler handler, int i, int i2, boolean z) {
            super(handlerThread.getLooper());
            this.b = handlerThread;
            this.c = rVar;
            this.d = lVar;
            this.e = handler;
            this.j = i;
            this.k = i2;
            this.i = z;
            this.f = new ArrayList<>();
            this.g = new HashMap<>();
        }

        private void A(e eVar) {
            if (eVar != null) {
                p.y(!eVar.d);
                eVar.f(false);
            }
        }

        private void B() {
            int i = 0;
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                androidx.media3.exoplayer.offline.c cVar = this.f.get(i2);
                e eVarY = this.g.get(cVar.a.a);
                int i3 = cVar.b;
                if (i3 == 0) {
                    eVarY = y(eVarY, cVar);
                } else if (i3 == 1) {
                    A(eVarY);
                } else if (i3 == 2) {
                    p.s(eVarY);
                    x(eVarY, cVar, i);
                } else {
                    if (i3 != 5 && i3 != 7) {
                        throw new IllegalStateException();
                    }
                    z(eVarY, cVar);
                }
                if (eVarY != null && !eVarY.d) {
                    i++;
                }
            }
        }

        private void C() {
            for (int i = 0; i < this.f.size(); i++) {
                androidx.media3.exoplayer.offline.c cVar = this.f.get(i);
                if (cVar.b == 2) {
                    try {
                        this.c.b(cVar);
                    } catch (IOException e) {
                        v.d("DownloadManager", "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(12, 5000L);
        }

        private void b(DownloadRequest downloadRequest, int i) {
            androidx.media3.exoplayer.offline.c cVarF = f(downloadRequest.a, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (cVarF != null) {
                m(f.i(cVarF, downloadRequest, i, jCurrentTimeMillis));
            } else {
                m(new androidx.media3.exoplayer.offline.c(downloadRequest, i == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i, 0));
            }
            B();
        }

        private boolean c() {
            return !this.i && this.h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int d(androidx.media3.exoplayer.offline.c cVar, androidx.media3.exoplayer.offline.c cVar2) {
            return Long.compare(cVar.c, cVar2.c);
        }

        private static androidx.media3.exoplayer.offline.c e(androidx.media3.exoplayer.offline.c cVar, int i, int i2) {
            return new androidx.media3.exoplayer.offline.c(cVar.a, i, cVar.c, System.currentTimeMillis(), cVar.e, i2, 0, cVar.h);
        }

        private androidx.media3.exoplayer.offline.c f(String str, boolean z) {
            int iG = g(str);
            if (iG != -1) {
                return this.f.get(iG);
            }
            if (!z) {
                return null;
            }
            try {
                return this.c.e(str);
            } catch (IOException e) {
                v.d("DownloadManager", "Failed to load download: " + str, e);
                return null;
            }
        }

        private int g(String str) {
            for (int i = 0; i < this.f.size(); i++) {
                if (this.f.get(i).a.a.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        private void h(int i) {
            this.h = i;
            s6.a aVarD = null;
            try {
                try {
                    this.c.h();
                    aVarD = this.c.d(0, 1, 2, 5, 7);
                    while (aVarD.moveToNext()) {
                        this.f.add(aVarD.C());
                    }
                } catch (IOException e) {
                    v.d("DownloadManager", "Failed to load index.", e);
                    this.f.clear();
                }
                t0.m(aVarD);
                this.e.obtainMessage(1, new ArrayList(this.f)).sendToTarget();
                B();
            } catch (Throwable th2) {
                t0.m(aVarD);
                throw th2;
            }
        }

        private void i(e eVar, long j) {
            androidx.media3.exoplayer.offline.c cVar = (androidx.media3.exoplayer.offline.c) p.s(f(eVar.a.a, false));
            if (j == cVar.e || j == -1) {
                return;
            }
            m(new androidx.media3.exoplayer.offline.c(cVar.a, cVar.b, cVar.c, System.currentTimeMillis(), j, cVar.f, cVar.g, cVar.h));
        }

        private void j(androidx.media3.exoplayer.offline.c cVar, Exception exc) {
            androidx.media3.exoplayer.offline.c cVar2 = new androidx.media3.exoplayer.offline.c(cVar.a, exc == null ? 3 : 4, cVar.c, System.currentTimeMillis(), cVar.e, cVar.f, exc == null ? 0 : 1, cVar.h);
            this.f.remove(g(cVar2.a.a));
            try {
                this.c.b(cVar2);
            } catch (IOException e) {
                v.d("DownloadManager", "Failed to update index.", e);
            }
            this.e.obtainMessage(3, new b(cVar2, false, new ArrayList(this.f), exc)).sendToTarget();
        }

        private void k(androidx.media3.exoplayer.offline.c cVar) {
            if (cVar.b == 7) {
                int i = cVar.f;
                n(cVar, i == 0 ? 0 : 1, i);
                B();
            } else {
                this.f.remove(g(cVar.a.a));
                try {
                    this.c.c(cVar.a.a);
                } catch (IOException unused) {
                    v.c("DownloadManager", "Failed to remove from database");
                }
                this.e.obtainMessage(3, new b(cVar, true, new ArrayList(this.f), null)).sendToTarget();
            }
        }

        private void l(e eVar) {
            String str = eVar.a.a;
            this.g.remove(str);
            boolean z = eVar.d;
            if (z) {
                this.m = false;
            } else {
                int i = this.l - 1;
                this.l = i;
                if (i == 0) {
                    removeMessages(12);
                }
            }
            if (eVar.g) {
                B();
                return;
            }
            Exception exc = eVar.h;
            if (exc != null) {
                v.d("DownloadManager", "Task failed: " + eVar.a + ", " + z, exc);
            }
            androidx.media3.exoplayer.offline.c cVar = (androidx.media3.exoplayer.offline.c) p.s(f(str, false));
            int i2 = cVar.b;
            if (i2 == 2) {
                p.y(!z);
                j(cVar, exc);
            } else {
                if (i2 != 5 && i2 != 7) {
                    throw new IllegalStateException();
                }
                p.y(z);
                k(cVar);
            }
            B();
        }

        private androidx.media3.exoplayer.offline.c m(androidx.media3.exoplayer.offline.c cVar) {
            int i = cVar.b;
            p.y((i == 3 || i == 4) ? false : true);
            int iG = g(cVar.a.a);
            if (iG == -1) {
                this.f.add(cVar);
                Collections.sort(this.f, new g());
            } else {
                boolean z = cVar.c != this.f.get(iG).c;
                this.f.set(iG, cVar);
                if (z) {
                    Collections.sort(this.f, new g());
                }
            }
            try {
                this.c.b(cVar);
            } catch (IOException e) {
                v.d("DownloadManager", "Failed to update index.", e);
            }
            this.e.obtainMessage(3, new b(cVar, false, new ArrayList(this.f), null)).sendToTarget();
            return cVar;
        }

        private androidx.media3.exoplayer.offline.c n(androidx.media3.exoplayer.offline.c cVar, int i, int i2) {
            p.y((i == 3 || i == 4) ? false : true);
            return m(e(cVar, i, i2));
        }

        private void o() {
            Iterator<e> it = this.g.values().iterator();
            while (it.hasNext()) {
                it.next().f(true);
            }
            try {
                this.c.h();
            } catch (IOException e) {
                v.d("DownloadManager", "Failed to update index.", e);
            }
            this.f.clear();
            this.b.quit();
            synchronized (this) {
                this.a = true;
                notifyAll();
            }
        }

        private void p() {
            ArrayList arrayList = new ArrayList();
            try {
                s6.a aVarD = this.c.d(3, 4);
                while (aVarD.moveToNext()) {
                    try {
                        arrayList.add(aVarD.C());
                    } catch (Throwable th2) {
                        if (aVarD != null) {
                            try {
                                aVarD.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                aVarD.close();
            } catch (IOException unused) {
                v.c("DownloadManager", "Failed to load downloads.");
            }
            for (int i = 0; i < this.f.size(); i++) {
                ArrayList<androidx.media3.exoplayer.offline.c> arrayList2 = this.f;
                arrayList2.set(i, e(arrayList2.get(i), 5, 0));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f.add(e((androidx.media3.exoplayer.offline.c) arrayList.get(i2), 5, 0));
            }
            Collections.sort(this.f, new g());
            try {
                this.c.g();
            } catch (IOException e) {
                v.d("DownloadManager", "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f);
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                this.e.obtainMessage(3, new b(this.f.get(i3), false, arrayList3, null)).sendToTarget();
            }
            B();
        }

        private void q(String str) {
            androidx.media3.exoplayer.offline.c cVarF = f(str, true);
            if (cVarF != null) {
                n(cVarF, 5, 0);
                B();
            } else {
                v.c("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        private void r(boolean z) {
            this.i = z;
            B();
        }

        private void s(int i) {
            this.j = i;
            B();
        }

        private void t(int i) {
            this.k = i;
        }

        private void u(int i) {
            this.h = i;
            B();
        }

        private void v(androidx.media3.exoplayer.offline.c cVar, int i) {
            if (i == 0) {
                if (cVar.b == 1) {
                    n(cVar, 0, 0);
                }
            } else if (i != cVar.f) {
                int i2 = cVar.b;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                m(new androidx.media3.exoplayer.offline.c(cVar.a, i2, cVar.c, System.currentTimeMillis(), cVar.e, i, 0, cVar.h));
            }
        }

        private void w(String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f.size(); i2++) {
                    v(this.f.get(i2), i);
                }
                try {
                    this.c.f(i);
                } catch (IOException e) {
                    v.d("DownloadManager", "Failed to set manual stop reason", e);
                }
            } else {
                androidx.media3.exoplayer.offline.c cVarF = f(str, false);
                if (cVarF != null) {
                    v(cVarF, i);
                } else {
                    try {
                        this.c.a(str, i);
                    } catch (IOException e2) {
                        v.d("DownloadManager", "Failed to set manual stop reason: " + str, e2);
                    }
                }
            }
            B();
        }

        private void x(e eVar, androidx.media3.exoplayer.offline.c cVar, int i) {
            p.y(!eVar.d);
            if (!c() || i >= this.j) {
                n(cVar, 0, 0);
                eVar.f(false);
            }
        }

        private e y(e eVar, androidx.media3.exoplayer.offline.c cVar) {
            if (eVar != null) {
                p.y(!eVar.d);
                eVar.f(false);
                return eVar;
            }
            if (!c() || this.l >= this.j) {
                return null;
            }
            androidx.media3.exoplayer.offline.c cVarN = n(cVar, 2, 0);
            e eVar2 = new e(cVarN.a, this.d.a(cVarN.a), cVarN.h, false, this.k, this);
            this.g.put(cVarN.a.a, eVar2);
            int i = this.l;
            this.l = i + 1;
            if (i == 0) {
                sendEmptyMessageDelayed(12, 5000L);
            }
            eVar2.start();
            return eVar2;
        }

        private void z(e eVar, androidx.media3.exoplayer.offline.c cVar) {
            if (eVar != null) {
                if (eVar.d) {
                    return;
                }
                eVar.f(false);
            } else {
                if (this.m) {
                    return;
                }
                e eVar2 = new e(cVar.a, this.d.a(cVar.a), cVar.h, true, this.k, this);
                this.g.put(cVar.a.a, eVar2);
                this.m = true;
                eVar2.start();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = 0;
            switch (message.what) {
                case 1:
                    h(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 2:
                    r(message.arg1 != 0);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 3:
                    u(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 4:
                    w((String) message.obj, message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 5:
                    s(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 6:
                    t(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 7:
                    b((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 8:
                    q((String) message.obj);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 9:
                    p();
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 10:
                    l((e) message.obj);
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 11:
                    i((e) message.obj, t0.C1(message.arg1, message.arg2));
                    return;
                case 12:
                    C();
                    return;
                case 13:
                    o();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public interface d {
        default void onDownloadChanged(f fVar, androidx.media3.exoplayer.offline.c cVar, Exception exc) {
        }

        default void onDownloadRemoved(f fVar, androidx.media3.exoplayer.offline.c cVar) {
        }

        default void onDownloadsPausedChanged(f fVar, boolean z) {
        }

        default void onIdle(f fVar) {
        }

        default void onInitialized(f fVar) {
        }

        default void onRequirementsStateChanged(f fVar, Requirements requirements, int i) {
        }

        default void onWaitingForRequirementsChanged(f fVar, boolean z) {
        }
    }

    private static class e extends Thread implements h.a {
        private final DownloadRequest a;
        private final h b;
        private final s6.k c;
        private final boolean d;
        private final int e;
        private volatile c f;
        private volatile boolean g;
        private Exception h;
        private long i;

        private static int g(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        @Override // androidx.media3.exoplayer.offline.h.a
        public void a(long j, long j2, float f) {
            this.c.a = j2;
            this.c.b = f;
            if (j != this.i) {
                this.i = j;
                c cVar = this.f;
                if (cVar != null) {
                    cVar.obtainMessage(11, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }

        public void f(boolean z) {
            if (z) {
                this.f = null;
            }
            if (this.g) {
                return;
            }
            this.g = true;
            this.b.cancel();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.d) {
                    this.b.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.g) {
                        try {
                            this.b.a(this);
                            break;
                        } catch (IOException e) {
                            if (!this.g) {
                                long j2 = this.c.a;
                                if (j2 != j) {
                                    i = 0;
                                    j = j2;
                                }
                                i++;
                                if (i > this.e) {
                                    throw e;
                                }
                                Thread.sleep(g(i));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.h = e2;
            }
            c cVar = this.f;
            if (cVar != null) {
                cVar.obtainMessage(10, this).sendToTarget();
            }
        }

        private e(DownloadRequest downloadRequest, h hVar, s6.k kVar, boolean z, int i, c cVar) {
            this.a = downloadRequest;
            this.b = hVar;
            this.c = kVar;
            this.d = z;
            this.e = i;
            this.f = cVar;
            this.i = -1L;
        }
    }

    public f(Context context, b6.b bVar, d6.a aVar, c6.g.a aVar2, Executor executor) {
        this(context, new androidx.media3.exoplayer.offline.a(bVar), new androidx.media3.exoplayer.offline.b(new d6.c.c().h(aVar).i(aVar2), executor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        int i = message.what;
        if (i == 1) {
            l((List) message.obj);
        } else if (i == 2) {
            m(message.arg1, message.arg2);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            k((b) message.obj);
        }
        return true;
    }

    static androidx.media3.exoplayer.offline.c i(androidx.media3.exoplayer.offline.c cVar, DownloadRequest downloadRequest, int i, long j) {
        int i2 = cVar.b;
        long j2 = (i2 == 5 || cVar.c()) ? j : cVar.c;
        int i3 = 7;
        if (i2 != 5 && i2 != 7) {
            i3 = i != 0 ? 1 : 0;
        }
        return new androidx.media3.exoplayer.offline.c(cVar.a.a(downloadRequest), i3, j2, j, -1L, i, 0);
    }

    private void j() {
        Iterator<d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onWaitingForRequirementsChanged(this, this.n);
        }
    }

    private void k(b bVar) {
        this.o = Collections.unmodifiableList(bVar.c);
        androidx.media3.exoplayer.offline.c cVar = bVar.a;
        boolean zU = u();
        if (bVar.b) {
            Iterator<d> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onDownloadRemoved(this, cVar);
            }
        } else {
            Iterator<d> it2 = this.f.iterator();
            while (it2.hasNext()) {
                it2.next().onDownloadChanged(this, cVar, bVar.d);
            }
        }
        if (zU) {
            j();
        }
    }

    private void l(List<androidx.media3.exoplayer.offline.c> list) {
        this.i = true;
        this.o = Collections.unmodifiableList(list);
        boolean zU = u();
        Iterator<d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onInitialized(this);
        }
        if (zU) {
            j();
        }
    }

    private void m(int i, int i2) {
        this.g -= i;
        this.h = i2;
        if (h()) {
            Iterator<d> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onIdle(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(v6.a aVar, int i) {
        Requirements requirementsF = aVar.f();
        if (this.m != i) {
            this.m = i;
            this.g++;
            this.d.obtainMessage(3, i, 0).sendToTarget();
        }
        boolean zU = u();
        Iterator<d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onRequirementsStateChanged(this, requirementsF, i);
        }
        if (zU) {
            j();
        }
    }

    private void s(boolean z) {
        if (this.j == z) {
            return;
        }
        this.j = z;
        this.g++;
        this.d.obtainMessage(2, z ? 1 : 0, 0).sendToTarget();
        boolean zU = u();
        Iterator<d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onDownloadsPausedChanged(this, z);
        }
        if (zU) {
            j();
        }
    }

    private boolean u() {
        boolean z;
        if (!this.j && this.m != 0) {
            int i = 0;
            while (true) {
                if (i >= this.o.size()) {
                    z = false;
                    break;
                }
                if (this.o.get(i).b == 0) {
                    z = true;
                    break;
                }
                i++;
            }
        } else {
            z = false;
            break;
        }
        boolean z2 = this.n != z;
        this.n = z;
        return z2;
    }

    public void c(DownloadRequest downloadRequest) {
        d(downloadRequest, 0);
    }

    public void d(DownloadRequest downloadRequest, int i) {
        this.g++;
        this.d.obtainMessage(7, i, 0, downloadRequest).sendToTarget();
    }

    public void e(d dVar) {
        p.s(dVar);
        this.f.add(dVar);
    }

    public s6.h f() {
        return this.b;
    }

    public boolean h() {
        return this.h == 0 && this.g == 0;
    }

    public void o() {
        synchronized (this.d) {
            try {
                c cVar = this.d;
                if (cVar.a) {
                    return;
                }
                cVar.sendEmptyMessage(13);
                boolean z = false;
                while (true) {
                    c cVar2 = this.d;
                    if (cVar2.a) {
                        break;
                    }
                    try {
                        cVar2.wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
                this.c.removeCallbacksAndMessages(null);
                this.p.j();
                this.o = Collections.EMPTY_LIST;
                this.g = 0;
                this.h = 0;
                this.i = false;
                this.m = 0;
                this.n = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void p(String str) {
        this.g++;
        this.d.obtainMessage(8, str).sendToTarget();
    }

    public void q(d dVar) {
        this.f.remove(dVar);
    }

    public void r() {
        s(false);
    }

    public void t(String str, int i) {
        this.g++;
        this.d.obtainMessage(4, i, 0, str).sendToTarget();
    }

    public f(Context context, r rVar, l lVar) {
        this.a = context.getApplicationContext();
        this.b = rVar;
        this.k = 3;
        this.l = 5;
        this.j = true;
        this.o = Collections.EMPTY_LIST;
        this.f = new CopyOnWriteArraySet<>();
        Handler handlerC = t0.C(new Handler.Callback() { // from class: s6.i
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.g(message);
            }
        });
        this.c = handlerC;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        c cVar = new c(handlerThread, rVar, lVar, handlerC, this.k, this.l, this.j);
        this.d = cVar;
        v6.a.c cVar2 = new v6.a.c() { // from class: s6.j
            @Override // v6.a.c
            public final void a(v6.a aVar, int i) {
                this.a.n(aVar, i);
            }
        };
        this.e = cVar2;
        v6.a aVar = new v6.a(context, cVar2, q);
        this.p = aVar;
        int i = aVar.i();
        this.m = i;
        this.g = 1;
        cVar.obtainMessage(1, i, 0).sendToTarget();
    }
}
