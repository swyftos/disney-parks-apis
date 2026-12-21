package J1;

import M0.C1469d;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: renamed from: J1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultTsPayloadReaderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0903j implements K.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<J0.r> f3948b;

    public C0903j(int i10) {
        this(i10, AbstractC5173t.B());
    }

    private F c(K.b bVar) {
        return new F(e(bVar));
    }

    private M d(K.b bVar) {
        return new M(e(bVar));
    }

    private List<J0.r> e(K.b bVar) {
        String str;
        int i10;
        if (f(32)) {
            return this.f3948b;
        }
        M0.v vVar = new M0.v(bVar.f3868e);
        List<J0.r> arrayList = this.f3948b;
        while (vVar.a() > 0) {
            int iH = vVar.H();
            int iF = vVar.f() + vVar.H();
            if (iH == 134) {
                arrayList = new ArrayList<>();
                int iH2 = vVar.H() & 31;
                for (int i11 = 0; i11 < iH2; i11++) {
                    String strE = vVar.E(3);
                    int iH3 = vVar.H();
                    boolean z10 = (iH3 & 128) != 0;
                    if (z10) {
                        i10 = iH3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bH = (byte) vVar.H();
                    vVar.V(1);
                    arrayList.add(new J0.r.b().o0(str).e0(strE).L(i10).b0(z10 ? C1469d.b((bH & 64) != 0) : null).K());
                }
            }
            vVar.U(iF);
        }
        return arrayList;
    }

    private boolean f(int i10) {
        return (this.f3947a & i10) != 0;
    }

    @Override // J1.K.c
    public SparseArray<K> a() {
        return new SparseArray<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    @Override // J1.K.c
    public K b(int i10, K.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new y(new t(bVar.f3865b, bVar.a()));
            }
            if (i10 == 21) {
                return new y(new r());
            }
            if (i10 == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8)));
            }
            if (i10 == 36) {
                return new y(new q(c(bVar)));
            }
            if (i10 == 45) {
                return new y(new u());
            }
            if (i10 == 89) {
                return new y(new C0905l(bVar.f3867d));
            }
            if (i10 == 172) {
                return new y(new C0899f(bVar.f3865b, bVar.a()));
            }
            if (i10 == 257) {
                return new E(new x("application/vnd.dvb.ait"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new y(new C0904k(bVar.f3865b, bVar.a(), 5408));
                }
                switch (i10) {
                    case 15:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new C0902i(false, bVar.f3865b, bVar.a()));
                    case 16:
                        return new y(new o(d(bVar)));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new s(bVar.f3865b, bVar.a()));
                    default:
                        switch (i10) {
                            case 128:
                                break;
                            case 129:
                                return new y(new C0896c(bVar.f3865b, bVar.a()));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new E(new x("application/x-scte35"));
                                    case 135:
                                        return new y(new C0896c(bVar.f3865b, bVar.a()));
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
            return new y(new C0904k(bVar.f3865b, bVar.a(), 4096));
        }
        return new y(new n(d(bVar)));
    }

    public C0903j(int i10, List<J0.r> list) {
        this.f3947a = i10;
        this.f3948b = list;
    }
}
