package q8;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j implements l0.c {
    private final int a;
    private final List<androidx.media3.common.a> b;

    public j(int i) {
        this(i, v0.y());
    }

    private g0 b(l0.b bVar) {
        return new g0(d(bVar), "video/mp2t");
    }

    private o0 c(l0.b bVar) {
        return new o0(d(bVar), "video/mp2t");
    }

    private List<androidx.media3.common.a> d(l0.b bVar) {
        String str;
        int i;
        if (e(32)) {
            return this.b;
        }
        h6.c0 c0Var = new h6.c0(bVar.e);
        List<androidx.media3.common.a> arrayList = this.b;
        while (c0Var.a() > 0) {
            int iQ = c0Var.Q();
            int iG = c0Var.g() + c0Var.Q();
            if (iQ == 134) {
                arrayList = new ArrayList<>();
                int iQ2 = c0Var.Q() & 31;
                for (int i2 = 0; i2 < iQ2; i2++) {
                    String strN = c0Var.N(3);
                    int iQ3 = c0Var.Q();
                    boolean z = (iQ3 & 128) != 0;
                    if (z) {
                        i = iQ3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bQ = (byte) c0Var.Q();
                    c0Var.g0(1);
                    arrayList.add(new androidx.media3.common.a.b().y0(str).n0(strN).Q(i).k0(z ? h6.h.h((bQ & 64) != 0) : null).P());
                }
            }
            c0Var.f0(iG);
        }
        return arrayList;
    }

    private boolean e(int i) {
        return (this.a & i) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x005a  */
    @Override // q8.l0.c
    public l0 a(int i, l0.b bVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new y(new t(bVar.b, bVar.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new y(new r("video/mp2t"));
            }
            if (i == 27) {
                if (e(4)) {
                    return null;
                }
                return new y(new p(b(bVar), e(1), e(8), "video/mp2t"));
            }
            if (i == 36) {
                return new y(new q(b(bVar), "video/mp2t"));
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
                        if (e(2)) {
                            return null;
                        }
                        return new y(new i(false, bVar.b, bVar.a(), "video/mp2t"));
                    case 16:
                        return new y(new o(c(bVar), "video/mp2t"));
                    case 17:
                        if (e(2)) {
                            return null;
                        }
                        return new y(new s(bVar.b, bVar.a(), "video/mp2t"));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case 129:
                                return new y(new c(bVar.b, bVar.a(), "video/mp2t"));
                            case 130:
                                if (!e(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (e(16)) {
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
            return new y(new k(bVar.b, bVar.a(), RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT, "video/mp2t"));
        }
        return new y(new n(c(bVar), "video/mp2t"));
    }

    @Override // q8.l0.c
    public SparseArray<l0> createInitialPayloadReaders() {
        return new SparseArray<>();
    }

    public j(int i, List<androidx.media3.common.a> list) {
        this.a = i;
        this.b = list;
    }
}
