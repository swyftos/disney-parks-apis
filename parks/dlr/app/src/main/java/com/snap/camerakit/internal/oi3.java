package com.snap.camerakit.internal;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oi3 extends dx2 {
    public int c = 0;
    public vf d = null;
    public l73 e = null;
    public u6 f = null;
    public int g = 0;
    public c60 h = null;
    public sx2 i = null;
    public nz j = null;
    public tb5 k = null;
    public ap2 l = null;
    public int m = 0;
    public xb6 n = null;
    public g00 o = null;
    public int p = 0;
    public q96 q = null;
    public is4 r = null;
    public nv1 s = null;
    public dq t = null;
    public sn u = null;
    public v63 v = null;
    public mn2 w = null;
    public Map x = null;
    public c03 y = null;
    public me3 z = null;
    public p8[] A = p8.f();

    public oi3() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        vf vfVar = this.d;
        if (vfVar != null) {
            iA += py4.f(1, vfVar);
        }
        l73 l73Var = this.e;
        if (l73Var != null) {
            iA += py4.f(2, l73Var);
        }
        u6 u6Var = this.f;
        if (u6Var != null) {
            iA += py4.f(3, u6Var);
        }
        if ((this.c & 1) != 0) {
            iA += py4.b(4, this.g);
        }
        c60 c60Var = this.h;
        if (c60Var != null) {
            iA += py4.f(5, c60Var);
        }
        sx2 sx2Var = this.i;
        if (sx2Var != null) {
            iA += py4.f(6, sx2Var);
        }
        nz nzVar = this.j;
        if (nzVar != null) {
            iA += py4.f(7, nzVar);
        }
        tb5 tb5Var = this.k;
        if (tb5Var != null) {
            iA += py4.f(8, tb5Var);
        }
        ap2 ap2Var = this.l;
        if (ap2Var != null) {
            iA += py4.f(9, ap2Var);
        }
        if ((this.c & 2) != 0) {
            iA += py4.o(10, this.m);
        }
        xb6 xb6Var = this.n;
        if (xb6Var != null) {
            iA += py4.f(11, xb6Var);
        }
        g00 g00Var = this.o;
        if (g00Var != null) {
            iA += py4.f(12, g00Var);
        }
        if ((this.c & 4) != 0) {
            iA += py4.o(13, this.p);
        }
        q96 q96Var = this.q;
        if (q96Var != null) {
            iA += py4.f(14, q96Var);
        }
        is4 is4Var = this.r;
        if (is4Var != null) {
            iA += py4.f(15, is4Var);
        }
        nv1 nv1Var = this.s;
        if (nv1Var != null) {
            iA += py4.f(16, nv1Var);
        }
        dq dqVar = this.t;
        if (dqVar != null) {
            iA += py4.f(17, dqVar);
        }
        sn snVar = this.u;
        if (snVar != null) {
            iA += py4.f(18, snVar);
        }
        v63 v63Var = this.v;
        if (v63Var != null) {
            iA += py4.f(19, v63Var);
        }
        mn2 mn2Var = this.w;
        if (mn2Var != null) {
            iA += py4.f(20, mn2Var);
        }
        Map map = this.x;
        int i = 0;
        if (map != null) {
            Charset charset = a12.a;
            int iN = py4.n(21);
            int iA2 = 0;
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key == null || value == null) {
                    throw new IllegalStateException("keys and values in maps cannot be null");
                }
                int iC = py4.c(2, 11, value) + py4.c(1, 5, key);
                iA2 += py4.a(iC) + iN + iC;
            }
            iA += iA2;
        }
        c03 c03Var = this.y;
        if (c03Var != null) {
            iA += py4.f(22, c03Var);
        }
        me3 me3Var = this.z;
        if (me3Var != null) {
            iA += py4.f(23, me3Var);
        }
        p8[] p8VarArr = this.A;
        if (p8VarArr != null && p8VarArr.length > 0) {
            while (true) {
                p8[] p8VarArr2 = this.A;
                if (i >= p8VarArr2.length) {
                    break;
                }
                p8 p8Var = p8VarArr2[i];
                if (p8Var != null) {
                    iA = py4.f(24, p8Var) + iA;
                }
                i++;
            }
        }
        return iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            switch (iP) {
                case 0:
                    break;
                case 10:
                    if (this.d == null) {
                        this.d = new vf();
                    }
                    sw2Var.c(this.d);
                    continue;
                case 18:
                    if (this.e == null) {
                        this.e = new l73();
                    }
                    sw2Var.c(this.e);
                    continue;
                case 26:
                    if (this.f == null) {
                        this.f = new u6();
                    }
                    sw2Var.c(this.f);
                    continue;
                case 32:
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1 || iM == 3 || iM == 5 || iM == 10 || iM == 33 || iM == 66 || iM == 13 || iM == 14) {
                        this.g = iM;
                        this.c |= 1;
                    } else {
                        continue;
                    }
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    if (this.h == null) {
                        this.h = new c60();
                    }
                    sw2Var.c(this.h);
                    continue;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    if (this.i == null) {
                        this.i = new sx2();
                    }
                    sw2Var.c(this.i);
                    continue;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (this.j == null) {
                        this.j = new nz();
                    }
                    sw2Var.c(this.j);
                    continue;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    if (this.k == null) {
                        this.k = new tb5();
                    }
                    sw2Var.c(this.k);
                    continue;
                case n36.SPECTACLES_IDLE_STATE_FIELD_NUMBER /* 74 */:
                    if (this.l == null) {
                        this.l = new ap2();
                    }
                    sw2Var.c(this.l);
                    continue;
                case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                    this.m = sw2Var.m();
                    this.c |= 2;
                    continue;
                case 90:
                    if (this.n == null) {
                        this.n = new xb6();
                    }
                    sw2Var.c(this.n);
                    continue;
                case 98:
                    if (this.o == null) {
                        this.o = new g00();
                    }
                    sw2Var.c(this.o);
                    continue;
                case 104:
                    this.p = sw2Var.m();
                    this.c |= 4;
                    continue;
                case pf4.APP_TYPE_FIELD_NUMBER /* 114 */:
                    if (this.q == null) {
                        this.q = new q96();
                    }
                    sw2Var.c(this.q);
                    continue;
                case n36.SERVER_REQUEST_COF_FIELD_NUMBER /* 122 */:
                    if (this.r == null) {
                        this.r = new is4();
                    }
                    sw2Var.c(this.r);
                    continue;
                case 130:
                    if (this.s == null) {
                        this.s = new nv1();
                    }
                    sw2Var.c(this.s);
                    continue;
                case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                    if (this.t == null) {
                        this.t = new dq();
                    }
                    sw2Var.c(this.t);
                    continue;
                case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                    if (this.u == null) {
                        this.u = new sn();
                    }
                    sw2Var.c(this.u);
                    continue;
                case n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER /* 154 */:
                    if (this.v == null) {
                        this.v = new v63();
                    }
                    sw2Var.c(this.v);
                    continue;
                case n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER /* 162 */:
                    if (this.w == null) {
                        this.w = new mn2();
                    }
                    sw2Var.c(this.w);
                    continue;
                case n36.SNAP_KIT_DOCS_PAGE_HELPFUL_FIELD_NUMBER /* 170 */:
                    Map map = this.x;
                    ra4 ra4Var = new ra4();
                    Charset charset = a12.a;
                    if (map == null) {
                        map = new HashMap();
                    }
                    int iB = sw2Var.b(sw2Var.m());
                    Integer numValueOf = null;
                    while (true) {
                        int iP2 = sw2Var.p();
                        if (iP2 != 0) {
                            if (iP2 == 8) {
                                numValueOf = Integer.valueOf(sw2Var.m());
                            } else if (iP2 == 18) {
                                sw2Var.c(ra4Var);
                            } else if (!sw2Var.i(iP2)) {
                            }
                        }
                    }
                    if (sw2Var.e != 0) {
                        throw new k12("Protocol message end-group tag did not match expected tag.");
                    }
                    sw2Var.f = iB;
                    sw2Var.q();
                    if (numValueOf == null) {
                        Charset charset2 = a12.a;
                        numValueOf = 0;
                    }
                    map.put(numValueOf, ra4Var);
                    this.x = map;
                    continue;
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FIELD_NUMBER /* 178 */:
                    if (this.y == null) {
                        this.y = new c03();
                    }
                    sw2Var.c(this.y);
                    continue;
                case n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER /* 186 */:
                    if (this.z == null) {
                        this.z = new me3();
                    }
                    sw2Var.c(this.z);
                    continue;
                case n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER /* 194 */:
                    int iA = vr5.a(sw2Var, n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER);
                    p8[] p8VarArr = this.A;
                    int length = p8VarArr == null ? 0 : p8VarArr.length;
                    int i = iA + length;
                    p8[] p8VarArr2 = new p8[i];
                    if (length != 0) {
                        System.arraycopy(p8VarArr, 0, p8VarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        p8 p8Var = new p8();
                        p8VarArr2[length] = p8Var;
                        sw2Var.c(p8Var);
                        sw2Var.p();
                        length++;
                    }
                    p8 p8Var2 = new p8();
                    p8VarArr2[length] = p8Var2;
                    sw2Var.c(p8Var2);
                    this.A = p8VarArr2;
                    continue;
                default:
                    if (!d(sw2Var, iP)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws IOException {
        vf vfVar = this.d;
        if (vfVar != null) {
            py4Var.s(1, vfVar);
        }
        l73 l73Var = this.e;
        if (l73Var != null) {
            py4Var.s(2, l73Var);
        }
        u6 u6Var = this.f;
        if (u6Var != null) {
            py4Var.s(3, u6Var);
        }
        int i = 0;
        if ((this.c & 1) != 0) {
            int i2 = this.g;
            py4Var.w(4, 0);
            py4Var.z(i2);
        }
        c60 c60Var = this.h;
        if (c60Var != null) {
            py4Var.s(5, c60Var);
        }
        sx2 sx2Var = this.i;
        if (sx2Var != null) {
            py4Var.s(6, sx2Var);
        }
        nz nzVar = this.j;
        if (nzVar != null) {
            py4Var.s(7, nzVar);
        }
        tb5 tb5Var = this.k;
        if (tb5Var != null) {
            py4Var.s(8, tb5Var);
        }
        ap2 ap2Var = this.l;
        if (ap2Var != null) {
            py4Var.s(9, ap2Var);
        }
        if ((this.c & 2) != 0) {
            py4Var.A(10, this.m);
        }
        xb6 xb6Var = this.n;
        if (xb6Var != null) {
            py4Var.s(11, xb6Var);
        }
        g00 g00Var = this.o;
        if (g00Var != null) {
            py4Var.s(12, g00Var);
        }
        if ((this.c & 4) != 0) {
            py4Var.A(13, this.p);
        }
        q96 q96Var = this.q;
        if (q96Var != null) {
            py4Var.s(14, q96Var);
        }
        is4 is4Var = this.r;
        if (is4Var != null) {
            py4Var.s(15, is4Var);
        }
        nv1 nv1Var = this.s;
        if (nv1Var != null) {
            py4Var.s(16, nv1Var);
        }
        dq dqVar = this.t;
        if (dqVar != null) {
            py4Var.s(17, dqVar);
        }
        sn snVar = this.u;
        if (snVar != null) {
            py4Var.s(18, snVar);
        }
        v63 v63Var = this.v;
        if (v63Var != null) {
            py4Var.s(19, v63Var);
        }
        mn2 mn2Var = this.w;
        if (mn2Var != null) {
            py4Var.s(20, mn2Var);
        }
        Map map = this.x;
        if (map != null) {
            Charset charset = a12.a;
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key == null || value == null) {
                    throw new IllegalStateException("keys and values in maps cannot be null");
                }
                int iC = py4.c(2, 11, value) + py4.c(1, 5, key);
                py4Var.w(21, 2);
                py4Var.F(iC);
                py4Var.r(1, 5, key);
                py4Var.r(2, 11, value);
            }
        }
        c03 c03Var = this.y;
        if (c03Var != null) {
            py4Var.s(22, c03Var);
        }
        me3 me3Var = this.z;
        if (me3Var != null) {
            py4Var.s(23, me3Var);
        }
        p8[] p8VarArr = this.A;
        if (p8VarArr != null && p8VarArr.length > 0) {
            while (true) {
                p8[] p8VarArr2 = this.A;
                if (i >= p8VarArr2.length) {
                    break;
                }
                p8 p8Var = p8VarArr2[i];
                if (p8Var != null) {
                    py4Var.s(24, p8Var);
                }
                i++;
            }
        }
        super.c(py4Var);
    }
}
