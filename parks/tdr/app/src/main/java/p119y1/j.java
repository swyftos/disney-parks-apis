package p119y1;

import K0.r;
import K0.x;
import N0.m;
import N0.v;
import p023e1.B;
import p091s1.a;
import p091s1.e;
import p091s1.i;
import p091s1.k;
import p091s1.n;
import v5.t;

/* JADX INFO: compiled from: MetadataUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j {
    private static e a(int i5, v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385) {
            vVar.V(8);
            String strC = vVar.C(iQ - 16);
            return new e("und", strC, strC);
        }
        m.h("MetadataUtil", "Failed to parse comment attribute: " + a.a(i5));
        return null;
    }

    private static a b(v vVar) {
        String str;
        int iQ = vVar.q();
        if (vVar.q() != 1684108385) {
            m.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iB = a.b(vVar.q());
        if (iB == 13) {
            str = "image/jpeg";
        } else {
            str = iB == 14 ? "image/png" : null;
        }
        if (str == null) {
            m.h("MetadataUtil", "Unrecognized cover art flags: " + iB);
            return null;
        }
        vVar.V(4);
        int i5 = iQ - 16;
        byte[] bArr = new byte[i5];
        vVar.l(bArr, 0, i5);
        return new a(str, null, 3, bArr);
    }

    public static x.b c(v vVar) {
        int iF = vVar.f() + vVar.q();
        int iQ = vVar.q();
        int i5 = (iQ >> 24) & 255;
        try {
            if (i5 == 169 || i5 == 253) {
                int i6 = 16777215 & iQ;
                if (i6 == 6516084) {
                    e eVarA = a(iQ, vVar);
                    vVar.U(iF);
                    return eVarA;
                }
                if (i6 == 7233901 || i6 == 7631467) {
                    n nVarJ = j(iQ, "TIT2", vVar);
                    vVar.U(iF);
                    return nVarJ;
                }
                if (i6 == 6516589 || i6 == 7828084) {
                    n nVarJ2 = j(iQ, "TCOM", vVar);
                    vVar.U(iF);
                    return nVarJ2;
                }
                if (i6 == 6578553) {
                    n nVarJ3 = j(iQ, "TDRC", vVar);
                    vVar.U(iF);
                    return nVarJ3;
                }
                if (i6 == 4280916) {
                    n nVarJ4 = j(iQ, "TPE1", vVar);
                    vVar.U(iF);
                    return nVarJ4;
                }
                if (i6 == 7630703) {
                    n nVarJ5 = j(iQ, "TSSE", vVar);
                    vVar.U(iF);
                    return nVarJ5;
                }
                if (i6 == 6384738) {
                    n nVarJ6 = j(iQ, "TALB", vVar);
                    vVar.U(iF);
                    return nVarJ6;
                }
                if (i6 == 7108978) {
                    n nVarJ7 = j(iQ, "USLT", vVar);
                    vVar.U(iF);
                    return nVarJ7;
                }
                if (i6 == 6776174) {
                    n nVarJ8 = j(iQ, "TCON", vVar);
                    vVar.U(iF);
                    return nVarJ8;
                }
                if (i6 == 6779504) {
                    n nVarJ9 = j(iQ, "TIT1", vVar);
                    vVar.U(iF);
                    return nVarJ9;
                }
            } else {
                if (iQ == 1735291493) {
                    n nVarI = i(vVar);
                    vVar.U(iF);
                    return nVarI;
                }
                if (iQ == 1684632427) {
                    n nVarD = d(iQ, "TPOS", vVar);
                    vVar.U(iF);
                    return nVarD;
                }
                if (iQ == 1953655662) {
                    n nVarD2 = d(iQ, "TRCK", vVar);
                    vVar.U(iF);
                    return nVarD2;
                }
                if (iQ == 1953329263) {
                    i iVarF = f(iQ, "TBPM", vVar, true, false);
                    vVar.U(iF);
                    return iVarF;
                }
                if (iQ == 1668311404) {
                    i iVarF2 = f(iQ, "TCMP", vVar, true, true);
                    vVar.U(iF);
                    return iVarF2;
                }
                if (iQ == 1668249202) {
                    a aVarB = b(vVar);
                    vVar.U(iF);
                    return aVarB;
                }
                if (iQ == 1631670868) {
                    n nVarJ10 = j(iQ, "TPE2", vVar);
                    vVar.U(iF);
                    return nVarJ10;
                }
                if (iQ == 1936682605) {
                    n nVarJ11 = j(iQ, "TSOT", vVar);
                    vVar.U(iF);
                    return nVarJ11;
                }
                if (iQ == 1936679276) {
                    n nVarJ12 = j(iQ, "TSOA", vVar);
                    vVar.U(iF);
                    return nVarJ12;
                }
                if (iQ == 1936679282) {
                    n nVarJ13 = j(iQ, "TSOP", vVar);
                    vVar.U(iF);
                    return nVarJ13;
                }
                if (iQ == 1936679265) {
                    n nVarJ14 = j(iQ, "TSO2", vVar);
                    vVar.U(iF);
                    return nVarJ14;
                }
                if (iQ == 1936679791) {
                    n nVarJ15 = j(iQ, "TSOC", vVar);
                    vVar.U(iF);
                    return nVarJ15;
                }
                if (iQ == 1920233063) {
                    i iVarF3 = f(iQ, "ITUNESADVISORY", vVar, false, false);
                    vVar.U(iF);
                    return iVarF3;
                }
                if (iQ == 1885823344) {
                    i iVarF4 = f(iQ, "ITUNESGAPLESS", vVar, false, true);
                    vVar.U(iF);
                    return iVarF4;
                }
                if (iQ == 1936683886) {
                    n nVarJ16 = j(iQ, "TVSHOWSORT", vVar);
                    vVar.U(iF);
                    return nVarJ16;
                }
                if (iQ == 1953919848) {
                    n nVarJ17 = j(iQ, "TVSHOW", vVar);
                    vVar.U(iF);
                    return nVarJ17;
                }
                if (iQ == 757935405) {
                    i iVarG = g(vVar, iF);
                    vVar.U(iF);
                    return iVarG;
                }
            }
            m.b("MetadataUtil", "Skipped unknown metadata entry: " + a.a(iQ));
            vVar.U(iF);
            return null;
        } catch (Throwable th) {
            vVar.U(iF);
            throw th;
        }
    }

    private static n d(int i5, String str, v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385 && iQ >= 22) {
            vVar.V(10);
            int iN = vVar.N();
            if (iN > 0) {
                String str2 = "" + iN;
                int iN2 = vVar.N();
                if (iN2 > 0) {
                    str2 = str2 + "/" + iN2;
                }
                return new n(str, null, t.C(str2));
            }
        }
        m.h("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i5));
        return null;
    }

    private static int e(v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385) {
            vVar.V(8);
            int i5 = iQ - 16;
            if (i5 == 1) {
                return vVar.H();
            }
            if (i5 == 2) {
                return vVar.N();
            }
            if (i5 == 3) {
                return vVar.K();
            }
            if (i5 == 4 && (vVar.j() & 128) == 0) {
                return vVar.L();
            }
        }
        m.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static i f(int i5, String str, v vVar, boolean z4, boolean z5) {
        int iE = e(vVar);
        if (z5) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z4 ? new n(str, null, t.C(Integer.toString(iE))) : new e("und", str, Integer.toString(iE));
        }
        m.h("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i5));
        return null;
    }

    private static i g(v vVar, int i5) {
        String strC = null;
        String strC2 = null;
        int i6 = -1;
        int i7 = -1;
        while (vVar.f() < i5) {
            int iF = vVar.f();
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            vVar.V(4);
            if (iQ2 == 1835360622) {
                strC = vVar.C(iQ - 12);
            } else if (iQ2 == 1851878757) {
                strC2 = vVar.C(iQ - 12);
            } else {
                if (iQ2 == 1684108385) {
                    i6 = iF;
                    i7 = iQ;
                }
                vVar.V(iQ - 12);
            }
        }
        if (strC == null || strC2 == null || i6 == -1) {
            return null;
        }
        vVar.U(i6);
        vVar.V(16);
        return new k(strC, strC2, vVar.C(i7 - 16));
    }

    public static O0.a h(v vVar, int i5, String str) {
        while (true) {
            int iF = vVar.f();
            if (iF >= i5) {
                return null;
            }
            int iQ = vVar.q();
            if (vVar.q() == 1684108385) {
                int iQ2 = vVar.q();
                int iQ3 = vVar.q();
                int i6 = iQ - 16;
                byte[] bArr = new byte[i6];
                vVar.l(bArr, 0, i6);
                return new O0.a(str, bArr, iQ3, iQ2);
            }
            vVar.U(iF + iQ);
        }
    }

    private static n i(v vVar) {
        String strA = p091s1.j.a(e(vVar) - 1);
        if (strA != null) {
            return new n("TCON", null, t.C(strA));
        }
        m.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static n j(int i5, String str, v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385) {
            vVar.V(8);
            return new n(str, null, t.C(vVar.C(iQ - 16)));
        }
        m.h("MetadataUtil", "Failed to parse text attribute: " + a.a(i5));
        return null;
    }

    public static void k(int i5, B b5, r.b bVar) {
        if (i5 == 1 && b5.a()) {
            bVar.V(b5.f16961a).W(b5.f16962b);
        }
    }

    public static void l(int i5, x xVar, r.b bVar, x... xVarArr) {
        x xVar2 = new x(new x.b[0]);
        if (xVar != null) {
            for (int i6 = 0; i6 < xVar.e(); i6++) {
                x.b bVarD = xVar.d(i6);
                if (bVarD instanceof O0.a) {
                    O0.a aVar = (O0.a) bVarD;
                    if (!aVar.f3277a.equals("com.android.capture.fps")) {
                        xVar2 = xVar2.a(aVar);
                    } else if (i5 == 2) {
                        xVar2 = xVar2.a(aVar);
                    }
                }
            }
        }
        for (x xVar3 : xVarArr) {
            xVar2 = xVar2.b(xVar3);
        }
        if (xVar2.e() > 0) {
            bVar.h0(xVar2);
        }
    }
}
