package K1;

import N0.C0577d;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: K1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0415j implements K.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<K0.r> f2393b;

    public C0415j(int i5) {
        this(i5, v5.t.z());
    }

    private F c(K.b bVar) {
        return new F(e(bVar));
    }

    private M d(K.b bVar) {
        return new M(e(bVar));
    }

    private List<K0.r> e(K.b bVar) {
        String str;
        int i5;
        if (f(32)) {
            return this.f2393b;
        }
        N0.v vVar = new N0.v(bVar.f2313e);
        List<K0.r> arrayList = this.f2393b;
        while (vVar.a() > 0) {
            int iH = vVar.H();
            int iF = vVar.f() + vVar.H();
            if (iH == 134) {
                arrayList = new ArrayList<>();
                int iH2 = vVar.H() & 31;
                for (int i6 = 0; i6 < iH2; i6++) {
                    String strE = vVar.E(3);
                    int iH3 = vVar.H();
                    boolean z4 = (iH3 & 128) != 0;
                    if (z4) {
                        i5 = iH3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i5 = 1;
                    }
                    byte bH = (byte) vVar.H();
                    vVar.V(1);
                    arrayList.add(new K0.r.b().o0(str).e0(strE).L(i5).b0(z4 ? C0577d.b((bH & 64) != 0) : null).K());
                }
            }
            vVar.U(iF);
        }
        return arrayList;
    }

    private boolean f(int i5) {
        return (this.f2392a & i5) != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    @Override // K1.K.c
    public K a(int i5, K.b bVar) {
        if (i5 != 2) {
            if (i5 == 3 || i5 == 4) {
                return new y(new t(bVar.f2310b, bVar.a()));
            }
            if (i5 == 21) {
                return new y(new r());
            }
            if (i5 == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8)));
            }
            if (i5 == 36) {
                return new y(new q(c(bVar)));
            }
            if (i5 == 45) {
                return new y(new u());
            }
            if (i5 == 89) {
                return new y(new C0417l(bVar.f2312d));
            }
            if (i5 == 172) {
                return new y(new C0411f(bVar.f2310b, bVar.a()));
            }
            if (i5 == 257) {
                return new E(new x("application/vnd.dvb.ait"));
            }
            if (i5 != 138) {
                if (i5 == 139) {
                    return new y(new C0416k(bVar.f2310b, bVar.a(), 5408));
                }
                switch (i5) {
                    case 15:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new C0414i(false, bVar.f2310b, bVar.a()));
                    case 16:
                        return new y(new o(d(bVar)));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new s(bVar.f2310b, bVar.a()));
                    default:
                        switch (i5) {
                            case 128:
                                break;
                            case 129:
                                return new y(new C0408c(bVar.f2310b, bVar.a()));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i5) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new E(new x("application/x-scte35"));
                                    case 135:
                                        return new y(new C0408c(bVar.f2310b, bVar.a()));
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
            return new y(new C0416k(bVar.f2310b, bVar.a(), 4096));
        }
        return new y(new n(d(bVar)));
    }

    @Override // K1.K.c
    public SparseArray<K> b() {
        return new SparseArray<>();
    }

    public C0415j(int i5, List<K0.r> list) {
        this.f2392a = i5;
        this.f2393b = list;
    }
}
