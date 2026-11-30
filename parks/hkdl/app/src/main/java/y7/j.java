package y7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.collect.b2;
import com.google.common.collect.j0;
import e7.f0;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class j {
    private static s7.e a(int i, e0 e0Var) {
        int iZ = e0Var.z();
        if (e0Var.z() == 1684108385) {
            e0Var.g0(8);
            String strL = e0Var.L(iZ - 16);
            return new s7.e("und", strL, strL);
        }
        z5.v.h("MetadataUtil", "Failed to parse comment attribute: " + a6.d.a(i));
        return null;
    }

    private static s7.a b(e0 e0Var) {
        String str;
        int iZ = e0Var.z();
        if (e0Var.z() != 1684108385) {
            z5.v.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iP = b.p(e0Var.z());
        if (iP == 13) {
            str = "image/jpeg";
        } else {
            str = iP == 14 ? "image/png" : null;
        }
        if (str == null) {
            z5.v.h("MetadataUtil", "Unrecognized cover art flags: " + iP);
            return null;
        }
        e0Var.g0(4);
        int i = iZ - 16;
        byte[] bArr = new byte[i];
        e0Var.u(bArr, 0, i);
        return new s7.a(str, null, 3, bArr);
    }

    public static x5.u.a c(e0 e0Var) {
        int iG = e0Var.g() + e0Var.z();
        int iZ = e0Var.z();
        int i = (iZ >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iZ;
                if (i2 == 6516084) {
                    s7.e eVarA = a(iZ, e0Var);
                    e0Var.f0(iG);
                    return eVarA;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    s7.n nVarJ = j(iZ, "TIT2", e0Var);
                    e0Var.f0(iG);
                    return nVarJ;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    s7.n nVarJ2 = j(iZ, "TCOM", e0Var);
                    e0Var.f0(iG);
                    return nVarJ2;
                }
                if (i2 == 6578553) {
                    s7.n nVarJ3 = j(iZ, "TDRC", e0Var);
                    e0Var.f0(iG);
                    return nVarJ3;
                }
                if (i2 == 4280916) {
                    s7.n nVarJ4 = j(iZ, "TPE1", e0Var);
                    e0Var.f0(iG);
                    return nVarJ4;
                }
                if (i2 == 7630703) {
                    s7.n nVarJ5 = j(iZ, "TSSE", e0Var);
                    e0Var.f0(iG);
                    return nVarJ5;
                }
                if (i2 == 6384738) {
                    s7.n nVarJ6 = j(iZ, "TALB", e0Var);
                    e0Var.f0(iG);
                    return nVarJ6;
                }
                if (i2 == 7108978) {
                    s7.n nVarJ7 = j(iZ, "USLT", e0Var);
                    e0Var.f0(iG);
                    return nVarJ7;
                }
                if (i2 == 6776174) {
                    s7.n nVarJ8 = j(iZ, "TCON", e0Var);
                    e0Var.f0(iG);
                    return nVarJ8;
                }
                if (i2 == 6779504) {
                    s7.n nVarJ9 = j(iZ, "TIT1", e0Var);
                    e0Var.f0(iG);
                    return nVarJ9;
                }
                if (i2 == 7173742) {
                    s7.n nVarJ10 = j(iZ, "MVNM", e0Var);
                    e0Var.f0(iG);
                    return nVarJ10;
                }
                if (i2 == 7173737) {
                    s7.i iVarF = f(iZ, "MVIN", e0Var, true, false);
                    e0Var.f0(iG);
                    return iVarF;
                }
            } else {
                if (iZ == 1735291493) {
                    s7.n nVarI = i(e0Var);
                    e0Var.f0(iG);
                    return nVarI;
                }
                if (iZ == 1684632427) {
                    s7.n nVarD = d(iZ, "TPOS", e0Var);
                    e0Var.f0(iG);
                    return nVarD;
                }
                if (iZ == 1953655662) {
                    s7.n nVarD2 = d(iZ, "TRCK", e0Var);
                    e0Var.f0(iG);
                    return nVarD2;
                }
                if (iZ == 1953329263) {
                    s7.i iVarF2 = f(iZ, "TBPM", e0Var, true, false);
                    e0Var.f0(iG);
                    return iVarF2;
                }
                if (iZ == 1668311404) {
                    s7.i iVarF3 = f(iZ, "TCMP", e0Var, true, true);
                    e0Var.f0(iG);
                    return iVarF3;
                }
                if (iZ == 1668249202) {
                    s7.a aVarB = b(e0Var);
                    e0Var.f0(iG);
                    return aVarB;
                }
                if (iZ == 1631670868) {
                    s7.n nVarJ11 = j(iZ, "TPE2", e0Var);
                    e0Var.f0(iG);
                    return nVarJ11;
                }
                if (iZ == 1936682605) {
                    s7.n nVarJ12 = j(iZ, "TSOT", e0Var);
                    e0Var.f0(iG);
                    return nVarJ12;
                }
                if (iZ == 1936679276) {
                    s7.n nVarJ13 = j(iZ, "TSOA", e0Var);
                    e0Var.f0(iG);
                    return nVarJ13;
                }
                if (iZ == 1936679282) {
                    s7.n nVarJ14 = j(iZ, "TSOP", e0Var);
                    e0Var.f0(iG);
                    return nVarJ14;
                }
                if (iZ == 1936679265) {
                    s7.n nVarJ15 = j(iZ, "TSO2", e0Var);
                    e0Var.f0(iG);
                    return nVarJ15;
                }
                if (iZ == 1936679791) {
                    s7.n nVarJ16 = j(iZ, "TSOC", e0Var);
                    e0Var.f0(iG);
                    return nVarJ16;
                }
                if (iZ == 1920233063) {
                    s7.i iVarF4 = f(iZ, "ITUNESADVISORY", e0Var, false, false);
                    e0Var.f0(iG);
                    return iVarF4;
                }
                if (iZ == 1885823344) {
                    s7.i iVarF5 = f(iZ, "ITUNESGAPLESS", e0Var, false, true);
                    e0Var.f0(iG);
                    return iVarF5;
                }
                if (iZ == 1936683886) {
                    s7.n nVarJ17 = j(iZ, "TVSHOWSORT", e0Var);
                    e0Var.f0(iG);
                    return nVarJ17;
                }
                if (iZ == 1953919848) {
                    s7.n nVarJ18 = j(iZ, "TVSHOW", e0Var);
                    e0Var.f0(iG);
                    return nVarJ18;
                }
                if (iZ == 757935405) {
                    s7.i iVarG = g(e0Var, iG);
                    e0Var.f0(iG);
                    return iVarG;
                }
            }
            z5.v.b("MetadataUtil", "Skipped unknown metadata entry: " + a6.d.a(iZ));
            e0Var.f0(iG);
            return null;
        } catch (Throwable th2) {
            e0Var.f0(iG);
            throw th2;
        }
    }

    private static s7.n d(int i, String str, e0 e0Var) {
        int iZ = e0Var.z();
        if (e0Var.z() == 1684108385 && iZ >= 22) {
            e0Var.g0(10);
            int iY = e0Var.Y();
            if (iY > 0) {
                String str2 = "" + iY;
                int iY2 = e0Var.Y();
                if (iY2 > 0) {
                    str2 = str2 + "/" + iY2;
                }
                return new s7.n(str, null, j0.x(str2));
            }
        }
        z5.v.h("MetadataUtil", "Failed to parse index/count attribute: " + a6.d.a(i));
        return null;
    }

    private static int e(e0 e0Var) {
        int iZ = e0Var.z();
        if (e0Var.z() == 1684108385) {
            e0Var.g0(8);
            int i = iZ - 16;
            if (i == 1) {
                return e0Var.Q();
            }
            if (i == 2) {
                return e0Var.Y();
            }
            if (i == 3) {
                return e0Var.T();
            }
            if (i == 4 && (e0Var.q() & BmTrackAnimation.TRACK_MOVE_FORWARD) == 0) {
                return e0Var.U();
            }
        }
        z5.v.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static s7.i f(int i, String str, e0 e0Var, boolean z, boolean z2) {
        int iE = e(e0Var);
        if (z2) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z ? new s7.n(str, null, j0.x(Integer.toString(iE))) : new s7.e("und", str, Integer.toString(iE));
        }
        z5.v.h("MetadataUtil", "Failed to parse uint8 attribute: " + a6.d.a(i));
        return null;
    }

    private static s7.i g(e0 e0Var, int i) {
        String strL = null;
        String strL2 = null;
        int i2 = -1;
        int i3 = -1;
        while (e0Var.g() < i) {
            int iG = e0Var.g();
            int iZ = e0Var.z();
            int iZ2 = e0Var.z();
            e0Var.g0(4);
            if (iZ2 == 1835360622) {
                strL = e0Var.L(iZ - 12);
            } else if (iZ2 == 1851878757) {
                strL2 = e0Var.L(iZ - 12);
            } else {
                if (iZ2 == 1684108385) {
                    i2 = iG;
                    i3 = iZ;
                }
                e0Var.g0(iZ - 12);
            }
        }
        if (strL == null || strL2 == null || i2 == -1) {
            return null;
        }
        e0Var.f0(i2);
        e0Var.g0(16);
        return new s7.k(strL, strL2, e0Var.L(i3 - 16));
    }

    public static a6.b h(e0 e0Var, int i, String str) {
        while (true) {
            int iG = e0Var.g();
            if (iG >= i) {
                return null;
            }
            int iZ = e0Var.z();
            if (e0Var.z() == 1684108385) {
                int iZ2 = e0Var.z();
                int iZ3 = e0Var.z();
                int i2 = iZ - 16;
                byte[] bArr = new byte[i2];
                e0Var.u(bArr, 0, i2);
                return new a6.b(str, bArr, iZ3, iZ2);
            }
            e0Var.f0(iG + iZ);
        }
    }

    private static s7.n i(e0 e0Var) {
        String strA = s7.j.a(e(e0Var) - 1);
        if (strA != null) {
            return new s7.n("TCON", null, j0.x(strA));
        }
        z5.v.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static s7.n j(int i, String str, e0 e0Var) {
        int iZ = e0Var.z();
        if (e0Var.z() == 1684108385) {
            e0Var.g0(8);
            return new s7.n(str, null, j0.x(e0Var.L(iZ - 16)));
        }
        z5.v.h("MetadataUtil", "Failed to parse text attribute: " + a6.d.a(i));
        return null;
    }

    public static void k(int i, f0 f0Var, androidx.media3.common.a.b bVar) {
        if (i == 1 && f0Var.c()) {
            bVar.d0(f0Var.a).e0(f0Var.b);
        }
    }

    public static void l(int i, x5.u uVar, androidx.media3.common.a.b bVar, x5.u uVar2, x5.u... uVarArr) {
        if (uVar2 == null) {
            uVar2 = new x5.u(new x5.u.a[0]);
        }
        if (uVar != null) {
            b2 b2VarH = uVar.f(a6.b.class).h();
            while (b2VarH.hasNext()) {
                x5.u.a aVar = (a6.b) b2VarH.next();
                if (!((a6.b) aVar).a.equals("com.android.capture.fps") || i == 2) {
                    uVar2 = uVar2.a(new x5.u.a[]{aVar});
                }
            }
        }
        for (x5.u uVar3 : uVarArr) {
            uVar2 = uVar2.b(uVar3);
        }
        if (uVar2.j() > 0) {
            bVar.r0(uVar2);
        }
    }
}
