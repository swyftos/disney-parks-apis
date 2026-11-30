package l8;

import android.util.SparseArray;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j implements l0.c {
    private final int a;
    private final List<androidx.media3.common.a> b;

    public j(int i) {
        this(i, com.google.common.collect.j0.w());
    }

    private g0 c(l0.b bVar) {
        return new g0(e(bVar), "video/mp2t");
    }

    private o0 d(l0.b bVar) {
        return new o0(e(bVar), "video/mp2t");
    }

    private List<androidx.media3.common.a> e(l0.b bVar) {
        String str;
        int i;
        if (f(32)) {
            return this.b;
        }
        z5.e0 e0Var = new z5.e0(bVar.e);
        List<androidx.media3.common.a> arrayList = this.b;
        while (e0Var.a() > 0) {
            int iQ = e0Var.Q();
            int iG = e0Var.g() + e0Var.Q();
            if (iQ == 134) {
                arrayList = new ArrayList<>();
                int iQ2 = e0Var.Q() & 31;
                for (int i2 = 0; i2 < iQ2; i2++) {
                    String strN = e0Var.N(3);
                    int iQ3 = e0Var.Q();
                    boolean z = (iQ3 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
                    if (z) {
                        i = iQ3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bQ = (byte) e0Var.Q();
                    e0Var.g0(1);
                    arrayList.add(new androidx.media3.common.a.b().y0(str).n0(strN).Q(i).k0(z ? z5.j.h((bQ & 64) != 0) : null).P());
                }
            }
            e0Var.f0(iG);
        }
        return arrayList;
    }

    private boolean f(int i) {
        return (this.a & i) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    @Override // l8.l0.c
    public l0 a(int i, l0.b bVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new y(new t(bVar.b, bVar.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new y(new r("video/mp2t"));
            }
            if (i == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8), "video/mp2t"));
            }
            if (i == 36) {
                return new y(new q(c(bVar), "video/mp2t"));
            }
            if (i == 45) {
                return new y(new u("video/mp2t"));
            }
            if (i == 89) {
                return new y(new l(bVar.d, "video/mp2t"));
            }
            if (i == 172) {
                return new y(new f(bVar.b, bVar.a(), "video/mp2t"));
            }
            if (i == 257) {
                return new e0(new x("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i != 138) {
                if (i == 139) {
                    return new y(new k(bVar.b, bVar.a(), 5408, "video/mp2t"));
                }
                switch (i) {
                    case 15:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new i(false, bVar.b, bVar.a(), "video/mp2t"));
                    case 16:
                        return new y(new o(d(bVar), "video/mp2t"));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new s(bVar.b, bVar.a(), "video/mp2t"));
                    default:
                        switch (i) {
                            case BmTrackAnimation.TRACK_MOVE_FORWARD /* 128 */:
                                break;
                            case 129:
                                return new y(new c(bVar.b, bVar.a(), "video/mp2t"));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new e0(new x("application/x-scte35", "video/mp2t"));
                                    case 135:
                                        return new y(new c(bVar.b, bVar.a(), "video/mp2t"));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new y(new k(bVar.b, bVar.a(), 4096, "video/mp2t"));
        }
        return new y(new n(d(bVar), "video/mp2t"));
    }

    @Override // l8.l0.c
    public SparseArray<l0> b() {
        return new SparseArray<>();
    }

    public j(int i, List<androidx.media3.common.a> list) {
        this.a = i;
        this.b = list;
    }
}
