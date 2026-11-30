package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class q2 {
    private final Context a;
    private final b b;
    private final z5.g<c> c;
    private AudioManager d;
    private d e;
    private int f;

    public interface b {
        void q(int i);

        void t(int i, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {
        public final int a;
        public final int b;
        public final boolean c;
        public final int d;
        public final int e;

        public c(int i, int i2, boolean z, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = i3;
            this.e = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d extends BroadcastReceiver {
        private d() {
        }

        public static /* synthetic */ void a(d dVar) {
            if (q2.this.e == null) {
                return;
            }
            q2.this.c.g(q2.this.j(((c) q2.this.c.d()).a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            q2.this.c.e(new Runnable() { // from class: androidx.media3.exoplayer.r2
                @Override // java.lang.Runnable
                public final void run() {
                    q2.d.a(this.a);
                }
            });
        }
    }

    public q2(Context context, b bVar, final int i, Looper looper, Looper looper2, z5.i iVar) {
        this.a = context.getApplicationContext();
        this.b = bVar;
        z5.g<c> gVar = new z5.g<>(new c(i, 0, false, 0, 0), looper, looper2, iVar, new z5.g.a() { // from class: androidx.media3.exoplayer.k2
            public final void a(Object obj, Object obj2) {
                this.a.m((q2.c) obj, (q2.c) obj2);
            }
        });
        this.c = gVar;
        gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.l2
            @Override // java.lang.Runnable
            public final void run() {
                q2.f(this.a, i);
            }
        });
    }

    public static /* synthetic */ c a(int i, c cVar) {
        return new c(i, cVar.b, cVar.c, cVar.d, cVar.e);
    }

    public static /* synthetic */ c b(c cVar) {
        return cVar;
    }

    public static /* synthetic */ c c(q2 q2Var, int i, c cVar) {
        q2Var.getClass();
        return cVar.a == i ? cVar : q2Var.j(i);
    }

    public static /* synthetic */ c d(q2 q2Var, c cVar) {
        d dVar = q2Var.e;
        if (dVar != null) {
            try {
                q2Var.a.unregisterReceiver(dVar);
            } catch (RuntimeException e) {
                z5.v.i("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            q2Var.e = null;
        }
        return cVar;
    }

    public static /* synthetic */ void f(q2 q2Var, int i) {
        q2Var.d = (AudioManager) com.google.common.base.p.s((AudioManager) q2Var.a.getSystemService("audio"));
        d dVar = new d();
        try {
            q2Var.a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            q2Var.e = dVar;
        } catch (RuntimeException e) {
            z5.v.i("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
        q2Var.c.g(q2Var.j(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c j(int i) {
        com.google.common.base.p.s(this.d);
        return new c(i, androidx.media3.common.audio.j.f(this.d, i), androidx.media3.common.audio.j.g(this.d, i), androidx.media3.common.audio.j.e(this.d, i), androidx.media3.common.audio.j.d(this.d, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(c cVar, c cVar2) {
        boolean z = cVar.c;
        if (!z && cVar2.c) {
            this.f = cVar.b;
        }
        int i = cVar.b;
        int i2 = cVar2.b;
        if (i != i2 || z != cVar2.c) {
            this.b.t(i2, cVar2.c);
        }
        int i3 = cVar.a;
        int i4 = cVar2.a;
        if (i3 == i4 && cVar.d == cVar2.d && cVar.e == cVar2.e) {
            return;
        }
        this.b.q(i4);
    }

    public int k() {
        return ((c) this.c.d()).e;
    }

    public int l() {
        return ((c) this.c.d()).d;
    }

    public void n() {
        this.c.h(new com.google.common.base.h() { // from class: androidx.media3.exoplayer.o2
            public final Object apply(Object obj) {
                return q2.b((q2.c) obj);
            }
        }, new com.google.common.base.h() { // from class: androidx.media3.exoplayer.p2
            public final Object apply(Object obj) {
                return q2.d(this.a, (q2.c) obj);
            }
        });
    }

    public void o(final int i) {
        this.c.h(new com.google.common.base.h() { // from class: androidx.media3.exoplayer.m2
            public final Object apply(Object obj) {
                return q2.a(i, (q2.c) obj);
            }
        }, new com.google.common.base.h() { // from class: androidx.media3.exoplayer.n2
            public final Object apply(Object obj) {
                return q2.c(this.a, i, (q2.c) obj);
            }
        });
    }
}
