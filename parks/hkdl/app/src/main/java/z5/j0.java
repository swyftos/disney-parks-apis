package z5;

import android.os.Handler;
import android.os.Message;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.z f24795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.z.d f24796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f24797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f24798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x5.d0.b f24799e = new x5.d0.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f24800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f24801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f24802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e f24803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f24804j;

    class a implements x5.z.d {
        a() {
        }

        @Override // x5.z.d
        public void onEvents(x5.z zVar, x5.z.c cVar) {
            j0.this.i();
        }
    }

    public interface b {
        void a(k0 k0Var);
    }

    private final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f24807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f24810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f24811f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f24812g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f24813h;

        public c(int i6) {
            this.f24806a = i6;
        }

        public void a() {
            if (j0.this.f24795a.i0() != 2 || !j0.this.f24795a.r() || j0.this.f24795a.S() != 0) {
                if (this.f24812g) {
                    j0.this.f24800f.n(1);
                }
                this.f24812g = false;
                return;
            }
            x5.d0 d0VarT = j0.this.f24795a.T();
            Object objM = d0VarT.q() ? null : d0VarT.m(j0.this.f24795a.w());
            int iO = j0.this.f24795a.o();
            int iZ = j0.this.f24795a.z();
            long bufferedPosition = j0.this.f24795a.getBufferedPosition();
            long jMax = Math.max(0L, j0.this.f24795a.i() - Math.max(0L, bufferedPosition - j0.this.f24795a.getCurrentPosition()));
            if (objM != null && iO == -1) {
                bufferedPosition -= d0VarT.h(objM, j0.this.f24799e).n();
            }
            long jElapsedRealtime = j0.this.f24798d.elapsedRealtime();
            if (this.f24812g && Objects.equals(objM, this.f24807b) && iO == this.f24808c && iZ == this.f24809d && bufferedPosition == this.f24810e && jMax == this.f24811f) {
                if (jElapsedRealtime - this.f24813h >= this.f24806a) {
                    j0.this.f24797c.a(new k0(1, this.f24806a));
                    return;
                }
                return;
            }
            this.f24812g = true;
            this.f24813h = jElapsedRealtime;
            this.f24807b = objM;
            this.f24808c = iO;
            this.f24809d = iZ;
            this.f24810e = bufferedPosition;
            this.f24811f = jMax;
            j0.this.f24800f.n(1);
            j0.this.f24800f.a(1, this.f24806a);
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f24816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24818d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f24819e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f24820f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f24821g;

        public d(int i6) {
            this.f24815a = i6;
        }

        public void a() {
            if (!j0.this.f24795a.isPlaying()) {
                if (this.f24820f) {
                    j0.this.f24800f.n(2);
                }
                this.f24820f = false;
                return;
            }
            x5.d0 d0VarT = j0.this.f24795a.T();
            Object objM = d0VarT.q() ? null : d0VarT.m(j0.this.f24795a.w());
            int iO = j0.this.f24795a.o();
            int iZ = j0.this.f24795a.z();
            long currentPosition = j0.this.f24795a.getCurrentPosition();
            if (objM != null && iO == -1) {
                currentPosition -= d0VarT.h(objM, j0.this.f24799e).n();
            }
            long jElapsedRealtime = j0.this.f24798d.elapsedRealtime();
            if (this.f24820f && Objects.equals(objM, this.f24816b) && iO == this.f24817c && iZ == this.f24818d && currentPosition == this.f24819e) {
                if (jElapsedRealtime - this.f24821g >= this.f24815a) {
                    j0.this.f24797c.a(new k0(2, this.f24815a));
                    return;
                }
                return;
            }
            this.f24820f = true;
            this.f24821g = jElapsedRealtime;
            this.f24816b = objM;
            this.f24817c = iO;
            this.f24818d = iZ;
            this.f24819e = currentPosition;
            j0.this.f24800f.n(2);
            j0.this.f24800f.a(2, this.f24815a);
        }
    }

    private final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f24824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f24827e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f24828f;

        public e(int i6) {
            this.f24823a = i6;
        }

        public void a() {
            long duration;
            x5.d0 d0VarT = j0.this.f24795a.T();
            Object objM = d0VarT.q() ? null : d0VarT.m(j0.this.f24795a.w());
            int iO = j0.this.f24795a.o();
            int iZ = j0.this.f24795a.z();
            long currentPosition = j0.this.f24795a.getCurrentPosition();
            if (objM == null || iO != -1) {
                duration = iO != -1 ? j0.this.f24795a.getDuration() : -9223372036854775807L;
            } else {
                d0VarT.h(objM, j0.this.f24799e);
                currentPosition -= j0.this.f24799e.n();
                duration = j0.this.f24799e.j();
            }
            boolean zIsPlaying = j0.this.f24795a.isPlaying();
            if (!zIsPlaying || duration == -9223372036854775807L || currentPosition < duration) {
                j0.this.f24800f.n(3);
                if (zIsPlaying && duration != -9223372036854775807L) {
                    j0.this.f24800f.a(3, (int) Math.ceil((duration - currentPosition) / j0.this.f24795a.c().f23420a));
                }
                this.f24827e = false;
                return;
            }
            long jElapsedRealtime = j0.this.f24798d.elapsedRealtime();
            if (this.f24827e && Objects.equals(objM, this.f24824b) && iO == this.f24825c && iZ == this.f24826d) {
                if (jElapsedRealtime - this.f24828f >= this.f24823a) {
                    j0.this.f24797c.a(new k0(3, this.f24823a));
                    return;
                }
                return;
            }
            this.f24827e = true;
            this.f24828f = jElapsedRealtime;
            this.f24824b = objM;
            this.f24825c = iO;
            this.f24826d = iZ;
            j0.this.f24800f.n(3);
            j0.this.f24800f.a(3, this.f24823a);
        }
    }

    private final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f24833d;

        public f(int i6) {
            this.f24830a = i6;
        }

        public void a() {
            int iS = j0.this.f24795a.S();
            if (!j0.this.f24795a.r() || j0.this.f24795a.i0() == 1 || j0.this.f24795a.i0() == 4 || iS == 0 || iS == 1) {
                if (this.f24832c) {
                    j0.this.f24800f.n(4);
                }
                this.f24832c = false;
                return;
            }
            long jElapsedRealtime = j0.this.f24798d.elapsedRealtime();
            if (this.f24832c && this.f24831b == iS) {
                if (jElapsedRealtime - this.f24833d >= this.f24830a) {
                    j0.this.f24797c.a(new k0(4, this.f24830a));
                }
            } else {
                this.f24832c = true;
                this.f24833d = jElapsedRealtime;
                this.f24831b = iS;
                j0.this.f24800f.n(4);
                j0.this.f24800f.a(4, this.f24830a);
            }
        }
    }

    public j0(x5.z zVar, b bVar, i iVar, int i6, int i7, int i8, int i9) {
        this.f24795a = zVar;
        this.f24797c = bVar;
        this.f24798d = iVar;
        this.f24800f = iVar.c(zVar.U(), new Handler.Callback() { // from class: z5.i0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f24791a.h(message);
            }
        });
        this.f24801g = new c(i6);
        this.f24802h = new d(i7);
        this.f24803i = new e(i8);
        this.f24804j = new f(i9);
        a aVar = new a();
        this.f24796b = aVar;
        zVar.e0(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(Message message) {
        int i6 = message.what;
        if (i6 == 1) {
            this.f24801g.a();
            return true;
        }
        if (i6 == 2) {
            this.f24802h.a();
            return true;
        }
        if (i6 == 3) {
            this.f24803i.a();
            return true;
        }
        if (i6 != 4) {
            return false;
        }
        this.f24804j.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f24801g.a();
        this.f24802h.a();
        this.f24803i.a();
        this.f24804j.a();
    }

    public void j() {
        this.f24800f.e(null);
        this.f24795a.J(this.f24796b);
    }
}
