package l8;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e0 implements l0 {
    private final d0 a;
    private final z5.e0 b = new z5.e0(32);
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public e0(d0 d0Var) {
        this.a = d0Var;
    }

    @Override // l8.l0
    public void a(z5.o0 o0Var, e7.s sVar, l0.d dVar) {
        this.a.a(o0Var, sVar, dVar);
        this.f = true;
    }

    @Override // l8.l0
    public void b(z5.e0 e0Var, int i) {
        int iG;
        boolean z = (i & 1) != 0;
        if (z) {
            iG = e0Var.g() + e0Var.Q();
        } else {
            iG = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            e0Var.f0(iG);
            this.d = 0;
        }
        while (e0Var.a() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iQ = e0Var.Q();
                    e0Var.f0(e0Var.g() - 1);
                    if (iQ == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(e0Var.a(), 3 - this.d);
                e0Var.u(this.b.f(), this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    this.b.f0(0);
                    this.b.e0(3);
                    this.b.g0(1);
                    int iQ2 = this.b.Q();
                    int iQ3 = this.b.Q();
                    this.e = (iQ2 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
                    this.c = (((iQ2 & 15) << 8) | iQ3) + 3;
                    int iB = this.b.b();
                    int i4 = this.c;
                    if (iB < i4) {
                        this.b.d(Math.min(4098, Math.max(i4, this.b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(e0Var.a(), this.c - this.d);
                e0Var.u(this.b.f(), this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i10 = this.c;
                if (i5 != i10) {
                    continue;
                } else {
                    if (!this.e) {
                        this.b.e0(i10);
                    } else {
                        if (t0.w(this.b.f(), 0, this.c, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.e0(this.c - 4);
                    }
                    this.b.f0(0);
                    this.a.b(this.b);
                    this.d = 0;
                }
            }
        }
    }

    @Override // l8.l0
    public void c() {
        this.f = true;
    }
}
