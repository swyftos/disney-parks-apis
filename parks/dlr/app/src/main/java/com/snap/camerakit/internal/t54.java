package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class t54 {
    /* JADX WARN: Code duplicated, block: B:101:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x020a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0300  */
    /* JADX WARN: Code duplicated, block: B:181:0x030f  */
    /* JADX WARN: Code duplicated, block: B:183:0x031e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0340  */
    /* JADX WARN: Code duplicated, block: B:186:0x034e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0352  */
    /* JADX WARN: Code duplicated, block: B:253:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.snap.camerakit.lenses.LensesComponent$Lens$Media[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.snap.camerakit.internal.gz4] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final gp0 a(ue0 ue0Var, String str) {
        kw0 tb0Var;
        LensesComponent.Lens.Media.Image.Png png;
        LensesComponent.Lens.Media.Image.Webp webp;
        gp0 gp0Var;
        Set setE;
        hz0 hz0Var;
        Object png2;
        Object deepLink;
        int i;
        d34 as3Var;
        ?? r3;
        vi2 vy1Var;
        Object next;
        kw0 tb0Var2;
        r01 r01Var;
        int i2;
        gg0 gg0Var;
        gg0 gg0Var2;
        Object obj;
        String strU;
        qa1 qa1Var;
        String strT;
        String strU2;
        ?? r6;
        String strV;
        ?? r7;
        byte[] bArr;
        vc0.j(str, "groupId");
        String strY = ue0Var.y();
        if (strY == null) {
            tb0Var = sl0.a;
        } else {
            String string = strY.toString();
            tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        }
        la5 la5VarV = ue0Var.v();
        String strA = ue0Var.A();
        String strA2 = (strA == null || rn.l(strA)) ? null : ue0Var.A();
        Map mapC = ue0Var.C();
        if (mapC == null || mapC.isEmpty()) {
            mapC = null;
        }
        String strX = la5VarV.x();
        if (strX == null) {
            png = null;
        } else {
            if (strX.length() <= 0) {
                strX = null;
            }
            if (strX != null) {
                png = new LensesComponent.Lens.Media.Image.Png(strX);
            } else {
                png = null;
            }
        }
        String strY2 = la5VarV.y();
        if (strY2 == null) {
            webp = null;
        } else {
            if (strY2.length() <= 0) {
                strY2 = null;
            }
            if (strY2 != null) {
                webp = new LensesComponent.Lens.Media.Image.Webp(strY2);
            } else {
                webp = null;
            }
        }
        int i3 = 1;
        Set set = (Set) me2.e(new LensesComponent.Lens.Media.Image[]{png, webp}, new LinkedHashSet());
        if (la5VarV.D()) {
            String strW = la5VarV.C().w();
            if (strW == null || strW.length() == 0) {
                setE = d30.a;
            } else {
                String strW2 = la5VarV.C().w();
                vc0.i(strW2, "content.preview.imageUrl");
                setE = Collections.singleton(new LensesComponent.Lens.Media.Image.Webp(strW2));
                vc0.i(setE, "singleton(element)");
            }
            String strV2 = la5VarV.C().v();
            if (strV2 == null || strV2.length() == 0 || la5VarV.C().u() <= 0) {
                gp0Var = null;
            } else {
                ev2 ev2VarB = qy1.b(0, la5VarV.C().u());
                ArrayList arrayList = new ArrayList(t26.e(ev2VarB, 10));
                Iterator it = ev2VarB.iterator();
                while (true) {
                    tk2 tk2Var = (tk2) it;
                    if (!tk2Var.c) {
                        break;
                    }
                    int iA = tk2Var.a();
                    String strV3 = la5VarV.C().v();
                    vc0.i(strV3, "content.preview.imageSequenceWebpUrlPattern");
                    arrayList.add(new LensesComponent.Lens.Media.Image.Webp(String.format(Locale.US, strV3, Arrays.copyOf(new Object[]{Integer.valueOf(iA)}, 1))));
                }
                gp0Var = null;
                String strV4 = la5VarV.C().v();
                vc0.i(strV4, "content.preview.imageSequenceWebpUrlPattern");
                setE = bu5.e(setE, new LensesComponent.Lens.Media.Sequence.WebP(strV4, arrayList));
            }
        } else {
            gp0Var = null;
            setE = d30.a;
        }
        Set set2 = setE;
        f73 f73VarU = ue0Var.u();
        int i4 = -1;
        int i5 = f73VarU == null ? -1 : su3.a[f73VarU.ordinal()];
        if (i5 == -1) {
            hz0Var = hz0.NONE;
        } else if (i5 == 1) {
            hz0Var = hz0.REAR;
        } else if (i5 == 2) {
            hz0Var = hz0.FRONT;
        } else {
            if (i5 != 3 && i5 != 4) {
                throw new vh3();
            }
            hz0Var = hz0.NONE;
        }
        b75<xj5> b75VarX = ue0Var.x();
        vc0.i(b75VarX, "this.featureMetadataList");
        int iA2 = i45.a(b75VarX.size());
        if (iA2 < 16) {
            iA2 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA2);
        for (xj5 xj5Var : b75VarX) {
            String strV5 = xj5Var.v();
            cy3 cy3VarW = xj5Var.w();
            int size = cy3VarW.size();
            if (size == 0) {
                bArr = bh5.b;
            } else {
                byte[] bArr2 = new byte[size];
                cy3VarW.e(bArr2, size);
                bArr = bArr2;
            }
            linkedHashMap.put(strV5, bArr);
            i3 = i3;
        }
        int i6 = i3;
        nt ntVarB = ue0Var.B();
        if (ntVarB == null || (strV = ntVarB.v()) == null) {
            png2 = gp0Var;
        } else {
            if (strV.length() <= 0) {
                r7 = strV;
                r7 = gp0Var;
            }
            if (r7 != 0) {
                png2 = new LensesComponent.Lens.Media.Image.Png(r7);
            } else {
                png2 = gp0Var;
            }
        }
        nt ntVarB2 = ue0Var.B();
        if (ntVarB2 == null || (strU2 = ntVarB2.u()) == null) {
            deepLink = gp0Var;
        } else {
            if (strU2.length() <= 0) {
                r6 = strU2;
                r6 = gp0Var;
            }
            if (r6 != 0) {
                deepLink = new LensesComponent.Lens.Media.DeepLink(r6);
            } else {
                deepLink = gp0Var;
            }
        }
        ?? r8 = new LensesComponent.Lens.Media[2];
        r8[0] = png2;
        r8[i6] = deepLink;
        Set set3 = (Set) me2.e(r8, new LinkedHashSet());
        if (mapC == null && set.isEmpty() && set2.isEmpty() && linkedHashMap.isEmpty() && set3.isEmpty()) {
            as3Var = ii3.a;
            i = 3;
        } else {
            if (mapC == null) {
                mapC = bi.a;
            }
            Map map = mapC;
            i = 3;
            as3Var = new as3(new sz1(map, set, set2, linkedHashMap, set3), ez1.b(sz1.class));
        }
        boolean z = ue0Var.z();
        if (!(tb0Var instanceof tb0)) {
            return gp0Var;
        }
        b75<ok> b75VarT = la5VarV.t();
        vc0.i(b75VarT, "content.assetManifestList");
        ArrayList arrayList2 = new ArrayList();
        for (ok okVar : b75VarT) {
            String strV6 = okVar.v();
            if (strV6 == null) {
                tb0Var2 = sl0.a;
            } else {
                String string2 = strV6.toString();
                tb0Var2 = rn.l(string2) ? sl0.a : new tb0(string2);
            }
            ka kaVarX = okVar.x();
            int i7 = kaVarX == null ? i4 : su3.b[kaVarX.ordinal()];
            if (i7 == i4) {
                r01Var = r01.UNRECOGNIZED;
            } else if (i7 == i6) {
                r01Var = r01.DEVICE_DEPENDENT_ASSET;
            } else if (i7 != 2) {
                if (i7 != i) {
                    throw new vh3();
                }
                r01Var = r01.UNRECOGNIZED;
            } else {
                r01Var = r01.ASSET;
            }
            r01 r01Var2 = r01Var;
            y36 y36VarW = okVar.w();
            int i8 = y36VarW == null ? -1 : su3.c[y36VarW.ordinal()];
            if (i8 != -1) {
                i2 = 1;
                if (i8 == 1) {
                    gg0Var = gg0.PRELOAD;
                } else if (i8 == 2) {
                    gg0Var = gg0.ON_DEMAND;
                } else if (i8 == i) {
                    gg0Var = gg0.REQUIRED;
                } else if (i8 != 4) {
                    throw new vh3();
                }
                gg0Var2 = gg0Var;
                if (tb0Var2 instanceof tb0) {
                    strU = okVar.u();
                    vc0.i(strU, "it.assetUrl");
                    if (strU.length() > 0) {
                        strT = okVar.t();
                        vc0.i(strT, "it.assetChecksum");
                        if (strT.length() > 0) {
                            qa1Var = new qa1((tb0) tb0Var2, gp3.a(okVar.u()), okVar.t(), r01Var2, gg0Var2, tj.b, 708);
                        } else {
                            qa1Var = new qa1((tb0) tb0Var2, null, r01Var2, gg0Var2, 50);
                        }
                    } else {
                        qa1Var = new qa1((tb0) tb0Var2, null, r01Var2, gg0Var2, 50);
                    }
                    obj = qa1Var;
                } else {
                    obj = gp0Var;
                }
                if (obj != null) {
                    arrayList2.add(obj);
                }
                i6 = i2;
                i = 3;
                i4 = -1;
            } else {
                i2 = 1;
            }
            gg0Var = gg0.UNRECOGNIZED;
            gg0Var2 = gg0Var;
            if (tb0Var2 instanceof tb0) {
                strU = okVar.u();
                vc0.i(strU, "it.assetUrl");
                if (strU.length() > 0) {
                    strT = okVar.t();
                    vc0.i(strT, "it.assetChecksum");
                    if (strT.length() > 0) {
                        qa1Var = new qa1((tb0) tb0Var2, gp3.a(okVar.u()), okVar.t(), r01Var2, gg0Var2, tj.b, 708);
                    } else {
                        qa1Var = new qa1((tb0) tb0Var2, null, r01Var2, gg0Var2, 50);
                    }
                } else {
                    qa1Var = new qa1((tb0) tb0Var2, null, r01Var2, gg0Var2, 50);
                }
                obj = qa1Var;
            } else {
                obj = gp0Var;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
            i6 = i2;
            i = 3;
            i4 = -1;
        }
        String strU3 = la5VarV.u();
        if (strU3 != null) {
            Locale locale = Locale.ROOT;
            vc0.i(locale, "ROOT");
            String lowerCase = strU3.toLowerCase(locale);
            vc0.i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            r3 = lowerCase;
        } else {
            r3 = gp0Var;
        }
        Map mapW = la5VarV.w();
        if (r3 == 0 || rn.l(r3) || r3.equals("unknown_lens_hint")) {
            vy1Var = (mapW == null || mapW.isEmpty()) ? x82.c : new vy1(sl0.a, mapW);
        } else {
            String string3 = r3.toString();
            kw0 tb0Var3 = rn.l(string3) ? sl0.a : new tb0(string3);
            if (mapW == null) {
                mapW = bi.a;
            }
            vy1Var = new vy1(tb0Var3, mapW);
        }
        vi2 vi2Var = vy1Var;
        uz4 uz4Var = z ? uz4.PUBLIC : uz4.PRIVATE;
        String strB = la5VarV.B();
        vc0.i(strB, "it");
        int length = strB.length();
        ?? A = strB;
        if (length <= 0) {
            A = gp0Var;
        }
        if (A == 0) {
            A = la5VarV.A();
        }
        Iterator it2 = set.iterator();
        do {
            if (!it2.hasNext()) {
                next = gp0Var;
                break;
            }
            next = it2.next();
        } while (!(((LensesComponent.Lens.Media.Image) next) instanceof LensesComponent.Lens.Media.Image.Webp));
        LensesComponent.Lens.Media.Image image = (LensesComponent.Lens.Media.Image) next;
        gr grVarA = gp3.a(image != null ? image.getUri() : gp0Var);
        gr grVarA2 = gp3.a(A);
        String strZ = la5VarV.z();
        hp4 hp4Var = hp4.FILE_CHECKSUM;
        return new gp0((tb0) tb0Var, grVarA2, (strZ == null || hp4Var == null || rn.l(strZ)) ? gp0Var : new gz4(strZ, hp4Var), strA2, grVarA, vi2Var, io2.c, hz0Var, new vj2(str), arrayList2, uz4Var, as3Var, 94216);
    }

    public static final gp0 b(String str, byte[] bArr) {
        vc0.j(bArr, "<this>");
        try {
            return a(ue0.s(bArr), str);
        } catch (hr1 unused) {
            return null;
        }
    }

    public static st1 c(gp0 gp0Var, t95 t95Var, h52 h52Var, int i) {
        qt5 qt5Var;
        vj1 vj1Var;
        boolean z = !vc0.f(gp0Var.c, gj5.b);
        td2 td2Var = td2.d;
        h52 h52Var2 = (i & 16) != 0 ? h52.UNRESTRICTED : h52Var;
        vc0.j(gp0Var, "<this>");
        vc0.j(t95Var, "applicationStrategy");
        vc0.j(h52Var2, "publicApiUserDataAccess");
        tb0 tb0Var = gp0Var.a;
        int i2 = su3.e[gp0Var.n.ordinal()];
        if (i2 == 1) {
            qt5Var = qt5.PUBLIC;
        } else if (i2 == 2) {
            qt5Var = qt5.PRIVATE;
        } else {
            if (i2 != 3) {
                throw new vh3();
            }
            qt5Var = qt5.DEV;
        }
        qt5 qt5Var2 = qt5Var;
        gr grVarA = gp0Var.a();
        int i3 = su3.f[h52Var2.ordinal()];
        if (i3 == 1) {
            vj1Var = vj1.UNRESTRICTED;
        } else {
            if (i3 != 2) {
                throw new vh3();
            }
            vj1Var = vj1.RESTRICTED;
        }
        return new st1(tb0Var, grVarA, z, qt5Var2, vj1Var, false, t95Var, null, null, td2Var, null, gp0Var.k.f);
    }

    public static final s43 d(gp0 gp0Var) {
        Set set;
        Map map;
        Set set2;
        LensesComponent.Lens.Facing facing;
        Set set3;
        vc0.j(gp0Var, "<this>");
        String str = gp0Var.a.a;
        String strA = gp0Var.i.a();
        String str2 = gp0Var.d;
        sz1 sz1Var = (sz1) gp0Var.p.a(ez1.b(sz1.class));
        if (sz1Var == null || (set = sz1Var.b) == null) {
            set = d30.a;
        }
        sz1 sz1Var2 = (sz1) gp0Var.p.a(ez1.b(sz1.class));
        if (sz1Var2 == null || (map = sz1Var2.a) == null) {
            map = bi.a;
        }
        sz1 sz1Var3 = (sz1) gp0Var.p.a(ez1.b(sz1.class));
        if (sz1Var3 == null || (set2 = sz1Var3.c) == null) {
            set2 = d30.a;
        }
        int i = su3.d[gp0Var.h.ordinal()];
        if (i == 1) {
            facing = LensesComponent.Lens.Facing.BACK;
        } else if (i == 2) {
            facing = LensesComponent.Lens.Facing.FRONT;
        } else {
            if (i != 3) {
                throw new vh3();
            }
            facing = null;
        }
        sz1 sz1Var4 = (sz1) gp0Var.p.a(ez1.b(sz1.class));
        if (sz1Var4 == null || (set3 = sz1Var4.e) == null) {
            set3 = d30.a;
        }
        return new s43(str, strA, str2, set, map, set2, facing, set3);
    }
}
