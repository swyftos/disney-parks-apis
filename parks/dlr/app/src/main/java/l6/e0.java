package l6;

import h6.q0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e0 implements y {
    private final h6.g a;
    private boolean b;
    private long c;
    private long d;
    private e6.y e = e6.y.d;

    public e0(h6.g gVar) {
        this.a = gVar;
    }

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.elapsedRealtime();
        }
    }

    @Override // l6.y
    public void b(e6.y yVar) {
        if (this.b) {
            a(getPositionUs());
        }
        this.e = yVar;
    }

    public void c() {
        if (this.b) {
            return;
        }
        this.d = this.a.elapsedRealtime();
        this.b = true;
    }

    public void e() {
        if (this.b) {
            a(getPositionUs());
            this.b = false;
        }
    }

    @Override // l6.y
    public e6.y getPlaybackParameters() {
        return this.e;
    }

    @Override // l6.y
    public long getPositionUs() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = this.a.elapsedRealtime() - this.d;
        e6.y yVar = this.e;
        return j + (yVar.a == 1.0f ? q0.U0(jElapsedRealtime) : yVar.a(jElapsedRealtime));
    }
}
