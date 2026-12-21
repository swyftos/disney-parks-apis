package p302x1;

import J0.r;
import J0.x;
import M0.m;
import M0.v;
import p042d1.B;
import p224r1.a;
import p224r1.e;
import p224r1.i;
import p224r1.k;
import p224r1.n;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: MetadataUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j {
    private static e a(int i10, v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385) {
            vVar.V(8);
            String strC = vVar.C(iQ - 16);
            return new e("und", strC, strC);
        }
        m.h("MetadataUtil", "Failed to parse comment attribute: " + a.a(i10));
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
        int i10 = iQ - 16;
        byte[] bArr = new byte[i10];
        vVar.l(bArr, 0, i10);
        return new a(str, null, 3, bArr);
    }

    public static x.b c(v vVar) {
        int iF = vVar.f() + vVar.q();
        int iQ = vVar.q();
        int i10 = (iQ >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iQ;
                if (i11 == 6516084) {
                    e eVarA = a(iQ, vVar);
                    vVar.U(iF);
                    return eVarA;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    n nVarJ = j(iQ, "TIT2", vVar);
                    vVar.U(iF);
                    return nVarJ;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    n nVarJ2 = j(iQ, "TCOM", vVar);
                    vVar.U(iF);
                    return nVarJ2;
                }
                if (i11 == 6578553) {
                    n nVarJ3 = j(iQ, "TDRC", vVar);
                    vVar.U(iF);
                    return nVarJ3;
                }
                if (i11 == 4280916) {
                    n nVarJ4 = j(iQ, "TPE1", vVar);
                    vVar.U(iF);
                    return nVarJ4;
                }
                if (i11 == 7630703) {
                    n nVarJ5 = j(iQ, "TSSE", vVar);
                    vVar.U(iF);
                    return nVarJ5;
                }
                if (i11 == 6384738) {
                    n nVarJ6 = j(iQ, "TALB", vVar);
                    vVar.U(iF);
                    return nVarJ6;
                }
                if (i11 == 7108978) {
                    n nVarJ7 = j(iQ, "USLT", vVar);
                    vVar.U(iF);
                    return nVarJ7;
                }
                if (i11 == 6776174) {
                    n nVarJ8 = j(iQ, "TCON", vVar);
                    vVar.U(iF);
                    return nVarJ8;
                }
                if (i11 == 6779504) {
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

    private static n d(int i10, String str, v vVar) {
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
                return new n(str, null, AbstractC5173t.C(str2));
            }
        }
        m.h("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i10));
        return null;
    }

    private static int e(v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385) {
            vVar.V(8);
            int i10 = iQ - 16;
            if (i10 == 1) {
                return vVar.H();
            }
            if (i10 == 2) {
                return vVar.N();
            }
            if (i10 == 3) {
                return vVar.K();
            }
            if (i10 == 4 && (vVar.j() & 128) == 0) {
                return vVar.L();
            }
        }
        m.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static i f(int i10, String str, v vVar, boolean z10, boolean z11) {
        int iE = e(vVar);
        if (z11) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z10 ? new n(str, null, AbstractC5173t.C(Integer.toString(iE))) : new e("und", str, Integer.toString(iE));
        }
        m.h("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i10));
        return null;
    }

    private static i g(v vVar, int i10) {
        String strC = null;
        String strC2 = null;
        int i11 = -1;
        int i12 = -1;
        while (vVar.f() < i10) {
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
                    i11 = iF;
                    i12 = iQ;
                }
                vVar.V(iQ - 12);
            }
        }
        if (strC == null || strC2 == null || i11 == -1) {
            return null;
        }
        vVar.U(i11);
        vVar.V(16);
        return new k(strC, strC2, vVar.C(i12 - 16));
    }

    public static N0.a h(v vVar, int i10, String str) {
        while (true) {
            int iF = vVar.f();
            if (iF >= i10) {
                return null;
            }
            int iQ = vVar.q();
            if (vVar.q() == 1684108385) {
                int iQ2 = vVar.q();
                int iQ3 = vVar.q();
                int i11 = iQ - 16;
                byte[] bArr = new byte[i11];
                vVar.l(bArr, 0, i11);
                return new N0.a(str, bArr, iQ3, iQ2);
            }
            vVar.U(iF + iQ);
        }
    }

    private static n i(v vVar) {
        String strA = p224r1.j.a(e(vVar) - 1);
        if (strA != null) {
            return new n("TCON", null, AbstractC5173t.C(strA));
        }
        m.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static n j(int i10, String str, v vVar) {
        int iQ = vVar.q();
        if (vVar.q() == 1684108385) {
            vVar.V(8);
            return new n(str, null, AbstractC5173t.C(vVar.C(iQ - 16)));
        }
        m.h("MetadataUtil", "Failed to parse text attribute: " + a.a(i10));
        return null;
    }

    public static void k(int i10, B b10, r.b bVar) {
        if (i10 == 1 && b10.a()) {
            bVar.V(b10.f32468a).W(b10.f32469b);
        }
    }

    public static void l(int i10, x xVar, r.b bVar, x... xVarArr) {
        x xVar2 = new x(new x.b[0]);
        if (xVar != null) {
            for (int i11 = 0; i11 < xVar.e(); i11++) {
                x.b bVarD = xVar.d(i11);
                if (bVarD instanceof N0.a) {
                    N0.a aVar = (N0.a) bVarD;
                    if (!aVar.f8915a.equals("com.android.capture.fps")) {
                        xVar2 = xVar2.a(aVar);
                    } else if (i10 == 2) {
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
