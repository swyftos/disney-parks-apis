package d8;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.i3;
import com.google.common.collect.y0;
import h6.c0;
import j7.f0;

/* JADX INFO: loaded from: classes13.dex */
final class j {
    private static x7.e a(int i, c0 c0Var) {
        int iZ = c0Var.z();
        if (c0Var.z() == 1684108385) {
            c0Var.g0(8);
            String strL = c0Var.L(iZ - 16);
            return new x7.e("und", strL, strL);
        }
        h6.t.h("MetadataUtil", "Failed to parse comment attribute: " + i6.d.a(i));
        return null;
    }

    private static x7.a b(c0 c0Var) {
        String str;
        int iZ = c0Var.z();
        if (c0Var.z() != 1684108385) {
            h6.t.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iP = b.p(c0Var.z());
        if (iP == 13) {
            str = "image/jpeg";
        } else {
            str = iP == 14 ? "image/png" : null;
        }
        if (str == null) {
            h6.t.h("MetadataUtil", "Unrecognized cover art flags: " + iP);
            return null;
        }
        c0Var.g0(4);
        int i = iZ - 16;
        byte[] bArr = new byte[i];
        c0Var.u(bArr, 0, i);
        return new x7.a(str, null, 3, bArr);
    }

    public static e6.u.a c(c0 c0Var) {
        int iG = c0Var.g() + c0Var.z();
        int iZ = c0Var.z();
        int i = (iZ >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iZ;
                if (i2 == 6516084) {
                    x7.e eVarA = a(iZ, c0Var);
                    c0Var.f0(iG);
                    return eVarA;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    x7.n nVarJ = j(iZ, "TIT2", c0Var);
                    c0Var.f0(iG);
                    return nVarJ;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    x7.n nVarJ2 = j(iZ, "TCOM", c0Var);
                    c0Var.f0(iG);
                    return nVarJ2;
                }
                if (i2 == 6578553) {
                    x7.n nVarJ3 = j(iZ, "TDRC", c0Var);
                    c0Var.f0(iG);
                    return nVarJ3;
                }
                if (i2 == 4280916) {
                    x7.n nVarJ4 = j(iZ, "TPE1", c0Var);
                    c0Var.f0(iG);
                    return nVarJ4;
                }
                if (i2 == 7630703) {
                    x7.n nVarJ5 = j(iZ, "TSSE", c0Var);
                    c0Var.f0(iG);
                    return nVarJ5;
                }
                if (i2 == 6384738) {
                    x7.n nVarJ6 = j(iZ, "TALB", c0Var);
                    c0Var.f0(iG);
                    return nVarJ6;
                }
                if (i2 == 7108978) {
                    x7.n nVarJ7 = j(iZ, "USLT", c0Var);
                    c0Var.f0(iG);
                    return nVarJ7;
                }
                if (i2 == 6776174) {
                    x7.n nVarJ8 = j(iZ, "TCON", c0Var);
                    c0Var.f0(iG);
                    return nVarJ8;
                }
                if (i2 == 6779504) {
                    x7.n nVarJ9 = j(iZ, "TIT1", c0Var);
                    c0Var.f0(iG);
                    return nVarJ9;
                }
                if (i2 == 7173742) {
                    x7.n nVarJ10 = j(iZ, "MVNM", c0Var);
                    c0Var.f0(iG);
                    return nVarJ10;
                }
                if (i2 == 7173737) {
                    x7.i iVarF = f(iZ, "MVIN", c0Var, true, false);
                    c0Var.f0(iG);
                    return iVarF;
                }
            } else {
                if (iZ == 1735291493) {
                    x7.n nVarI = i(c0Var);
                    c0Var.f0(iG);
                    return nVarI;
                }
                if (iZ == 1684632427) {
                    x7.n nVarD = d(iZ, "TPOS", c0Var);
                    c0Var.f0(iG);
                    return nVarD;
                }
                if (iZ == 1953655662) {
                    x7.n nVarD2 = d(iZ, "TRCK", c0Var);
                    c0Var.f0(iG);
                    return nVarD2;
                }
                if (iZ == 1953329263) {
                    x7.i iVarF2 = f(iZ, "TBPM", c0Var, true, false);
                    c0Var.f0(iG);
                    return iVarF2;
                }
                if (iZ == 1668311404) {
                    x7.i iVarF3 = f(iZ, "TCMP", c0Var, true, true);
                    c0Var.f0(iG);
                    return iVarF3;
                }
                if (iZ == 1668249202) {
                    x7.a aVarB = b(c0Var);
                    c0Var.f0(iG);
                    return aVarB;
                }
                if (iZ == 1631670868) {
                    x7.n nVarJ11 = j(iZ, "TPE2", c0Var);
                    c0Var.f0(iG);
                    return nVarJ11;
                }
                if (iZ == 1936682605) {
                    x7.n nVarJ12 = j(iZ, "TSOT", c0Var);
                    c0Var.f0(iG);
                    return nVarJ12;
                }
                if (iZ == 1936679276) {
                    x7.n nVarJ13 = j(iZ, "TSOA", c0Var);
                    c0Var.f0(iG);
                    return nVarJ13;
                }
                if (iZ == 1936679282) {
                    x7.n nVarJ14 = j(iZ, "TSOP", c0Var);
                    c0Var.f0(iG);
                    return nVarJ14;
                }
                if (iZ == 1936679265) {
                    x7.n nVarJ15 = j(iZ, "TSO2", c0Var);
                    c0Var.f0(iG);
                    return nVarJ15;
                }
                if (iZ == 1936679791) {
                    x7.n nVarJ16 = j(iZ, "TSOC", c0Var);
                    c0Var.f0(iG);
                    return nVarJ16;
                }
                if (iZ == 1920233063) {
                    x7.i iVarF4 = f(iZ, "ITUNESADVISORY", c0Var, false, false);
                    c0Var.f0(iG);
                    return iVarF4;
                }
                if (iZ == 1885823344) {
                    x7.i iVarF5 = f(iZ, "ITUNESGAPLESS", c0Var, false, true);
                    c0Var.f0(iG);
                    return iVarF5;
                }
                if (iZ == 1936683886) {
                    x7.n nVarJ17 = j(iZ, "TVSHOWSORT", c0Var);
                    c0Var.f0(iG);
                    return nVarJ17;
                }
                if (iZ == 1953919848) {
                    x7.n nVarJ18 = j(iZ, "TVSHOW", c0Var);
                    c0Var.f0(iG);
                    return nVarJ18;
                }
                if (iZ == 757935405) {
                    x7.i iVarG = g(c0Var, iG);
                    c0Var.f0(iG);
                    return iVarG;
                }
            }
            h6.t.b("MetadataUtil", "Skipped unknown metadata entry: " + i6.d.a(iZ));
            c0Var.f0(iG);
            return null;
        } catch (Throwable th2) {
            c0Var.f0(iG);
            throw th2;
        }
    }

    private static x7.n d(int i, String str, c0 c0Var) {
        int iZ = c0Var.z();
        if (c0Var.z() == 1684108385 && iZ >= 22) {
            c0Var.g0(10);
            int iY = c0Var.Y();
            if (iY > 0) {
                String str2 = ResidentOffersDataFactory.EMPTY_STRING + iY;
                int iY2 = c0Var.Y();
                if (iY2 > 0) {
                    str2 = str2 + "/" + iY2;
                }
                return new x7.n(str, null, y0.y(str2));
            }
        }
        h6.t.h("MetadataUtil", "Failed to parse index/count attribute: " + i6.d.a(i));
        return null;
    }

    private static int e(c0 c0Var) {
        int iZ = c0Var.z();
        if (c0Var.z() == 1684108385) {
            c0Var.g0(8);
            int i = iZ - 16;
            if (i == 1) {
                return c0Var.Q();
            }
            if (i == 2) {
                return c0Var.Y();
            }
            if (i == 3) {
                return c0Var.T();
            }
            if (i == 4 && (c0Var.q() & 128) == 0) {
                return c0Var.U();
            }
        }
        h6.t.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static x7.i f(int i, String str, c0 c0Var, boolean z, boolean z2) {
        int iE = e(c0Var);
        if (z2) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z ? new x7.n(str, null, y0.y(Integer.toString(iE))) : new x7.e("und", str, Integer.toString(iE));
        }
        h6.t.h("MetadataUtil", "Failed to parse uint8 attribute: " + i6.d.a(i));
        return null;
    }

    private static x7.i g(c0 c0Var, int i) {
        String strL = null;
        String strL2 = null;
        int i2 = -1;
        int i3 = -1;
        while (c0Var.g() < i) {
            int iG = c0Var.g();
            int iZ = c0Var.z();
            int iZ2 = c0Var.z();
            c0Var.g0(4);
            if (iZ2 == 1835360622) {
                strL = c0Var.L(iZ - 12);
            } else if (iZ2 == 1851878757) {
                strL2 = c0Var.L(iZ - 12);
            } else {
                if (iZ2 == 1684108385) {
                    i2 = iG;
                    i3 = iZ;
                }
                c0Var.g0(iZ - 12);
            }
        }
        if (strL == null || strL2 == null || i2 == -1) {
            return null;
        }
        c0Var.f0(i2);
        c0Var.g0(16);
        return new x7.k(strL, strL2, c0Var.L(i3 - 16));
    }

    public static i6.b h(c0 c0Var, int i, String str) {
        while (true) {
            int iG = c0Var.g();
            if (iG >= i) {
                return null;
            }
            int iZ = c0Var.z();
            if (c0Var.z() == 1684108385) {
                int iZ2 = c0Var.z();
                int iZ3 = c0Var.z();
                int i2 = iZ - 16;
                byte[] bArr = new byte[i2];
                c0Var.u(bArr, 0, i2);
                return new i6.b(str, bArr, iZ3, iZ2);
            }
            c0Var.f0(iG + iZ);
        }
    }

    private static x7.n i(c0 c0Var) {
        String strA = x7.j.a(e(c0Var) - 1);
        if (strA != null) {
            return new x7.n("TCON", null, y0.y(strA));
        }
        h6.t.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static x7.n j(int i, String str, c0 c0Var) {
        int iZ = c0Var.z();
        if (c0Var.z() == 1684108385) {
            c0Var.g0(8);
            return new x7.n(str, null, y0.y(c0Var.L(iZ - 16)));
        }
        h6.t.h("MetadataUtil", "Failed to parse text attribute: " + i6.d.a(i));
        return null;
    }

    public static void k(int i, f0 f0Var, androidx.media3.common.a.b bVar) {
        if (i == 1 && f0Var.c()) {
            bVar.d0(f0Var.a).e0(f0Var.b);
        }
    }

    public static void l(int i, e6.u uVar, androidx.media3.common.a.b bVar, e6.u uVar2, e6.u... uVarArr) {
        if (uVar2 == null) {
            uVar2 = new e6.u(new e6.u.a[0]);
        }
        if (uVar != null) {
            i3 i3VarJ = uVar.f(i6.b.class).j();
            while (i3VarJ.hasNext()) {
                i6.b bVar2 = (i6.b) i3VarJ.next();
                if (!bVar2.a.equals("com.android.capture.fps") || i == 2) {
                    uVar2 = uVar2.a(bVar2);
                }
            }
        }
        for (e6.u uVar3 : uVarArr) {
            uVar2 = uVar2.b(uVar3);
        }
        if (uVar2.j() > 0) {
            bVar.r0(uVar2);
        }
    }
}
