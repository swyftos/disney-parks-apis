package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vf extends dx2 {
    public a43 A;
    public int c;
    public dx2 d;
    public int e;
    public Object f;
    public int g = 0;
    public int h = 0;
    public c96 i = null;
    public int j = 0;
    public ze1 k = null;
    public t5 l = null;
    public t5 m = null;
    public t5 n = null;
    public int o = 0;
    public n61 p = null;
    public t00[] q;
    public int r;
    public ds4 s;
    public d02 t;
    public bq3 u;
    public int v;
    public String w;
    public boolean x;
    public boolean y;
    public boolean z;

    public vf() {
        this.c = 0;
        this.e = 0;
        if (t00.e == null) {
            synchronized (a12.b) {
                try {
                    if (t00.e == null) {
                        t00.e = new t00[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.q = t00.e;
        this.r = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = 0;
        this.w = Utils.Str.EMPTY_STRING;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = null;
        this.c = 0;
        this.d = null;
        this.e = 0;
        this.f = null;
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.g & 16) != 0) {
            iA += py4.b(2, this.v);
        }
        if ((this.g & 1) != 0) {
            iA += py4.b(3, this.h);
        }
        t5 t5Var = this.l;
        if (t5Var != null) {
            iA += py4.f(4, t5Var);
        }
        c96 c96Var = this.i;
        if (c96Var != null) {
            iA += py4.f(5, c96Var);
        }
        if (this.e == 6) {
            iA += py4.f(6, (dx2) this.f);
        }
        if (this.e == 7) {
            iA += py4.j((byte[]) this.f, 7);
        }
        if ((this.g & 32) != 0) {
            iA += py4.g(9, this.w);
        }
        if ((this.g & 64) != 0) {
            iA = s90.a(12, 1, iA);
        }
        if ((this.g & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            iA = s90.a(13, 1, iA);
        }
        if ((this.g & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            iA = s90.a(14, 1, iA);
        }
        if ((this.g & 2) != 0) {
            iA += py4.o(15, this.j);
        }
        a43 a43Var = this.A;
        if (a43Var != null) {
            iA += py4.f(17, a43Var);
        }
        ze1 ze1Var = this.k;
        if (ze1Var != null) {
            iA += py4.f(18, ze1Var);
        }
        t5 t5Var2 = this.m;
        if (t5Var2 != null) {
            iA += py4.f(19, t5Var2);
        }
        if ((this.g & 4) != 0) {
            iA += py4.b(20, this.o);
        }
        n61 n61Var = this.p;
        if (n61Var != null) {
            iA += py4.f(21, n61Var);
        }
        if ((this.g & 8) != 0) {
            iA += py4.b(22, this.r);
        }
        ds4 ds4Var = this.s;
        if (ds4Var != null) {
            iA += py4.f(23, ds4Var);
        }
        d02 d02Var = this.t;
        if (d02Var != null) {
            iA += py4.f(24, d02Var);
        }
        bq3 bq3Var = this.u;
        if (bq3Var != null) {
            iA += py4.f(25, bq3Var);
        }
        if (this.c == 26) {
            iA += py4.f(26, this.d);
        }
        if (this.c == 27) {
            iA += py4.f(27, this.d);
        }
        if (this.c == 28) {
            iA += py4.f(28, this.d);
        }
        if (this.c == 29) {
            iA += py4.f(29, this.d);
        }
        if (this.c == 30) {
            iA += py4.f(30, this.d);
        }
        t5 t5Var3 = this.n;
        if (t5Var3 != null) {
            iA += py4.f(31, t5Var3);
        }
        if (this.c == 32) {
            iA += py4.f(32, this.d);
        }
        t00[] t00VarArr = this.q;
        if (t00VarArr != null && t00VarArr.length > 0) {
            int i = 0;
            while (true) {
                t00[] t00VarArr2 = this.q;
                if (i >= t00VarArr2.length) {
                    break;
                }
                t00 t00Var = t00VarArr2[i];
                if (t00Var != null) {
                    iA = py4.f(33, t00Var) + iA;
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
                case 16:
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1 || iM == 2 || iM == 3 || iM == 4) {
                        this.v = iM;
                        this.g |= 16;
                    }
                    break;
                case 24:
                    int iM2 = sw2Var.m();
                    if (iM2 == 0 || iM2 == 1) {
                        this.h = iM2;
                        this.g |= 1;
                    }
                    break;
                case 34:
                    if (this.l == null) {
                        this.l = new t5();
                    }
                    sw2Var.c(this.l);
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    if (this.i == null) {
                        this.i = new c96();
                    }
                    sw2Var.c(this.i);
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    if (this.e != 6) {
                        this.f = new kz5();
                    }
                    sw2Var.c((dx2) this.f);
                    this.e = 6;
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    this.f = sw2Var.g();
                    this.e = 7;
                    break;
                case n36.SPECTACLES_IDLE_STATE_FIELD_NUMBER /* 74 */:
                    this.w = sw2Var.o();
                    this.g |= 32;
                    break;
                case 96:
                    this.x = sw2Var.d();
                    this.g |= 64;
                    break;
                case 104:
                    this.y = sw2Var.d();
                    this.g |= n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                    break;
                case 112:
                    this.z = sw2Var.d();
                    this.g |= n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                    break;
                case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                    this.j = sw2Var.m();
                    this.g |= 2;
                    break;
                case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                    if (this.A == null) {
                        this.A = new a43();
                    }
                    sw2Var.c(this.A);
                    break;
                case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                    if (this.k == null) {
                        this.k = new ze1();
                    }
                    sw2Var.c(this.k);
                    break;
                case n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER /* 154 */:
                    if (this.m == null) {
                        this.m = new t5();
                    }
                    sw2Var.c(this.m);
                    break;
                case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                    int iM3 = sw2Var.m();
                    switch (iM3) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                            this.o = iM3;
                            this.g |= 4;
                            break;
                    }
                    break;
                case n36.SNAP_KIT_DOCS_PAGE_HELPFUL_FIELD_NUMBER /* 170 */:
                    if (this.p == null) {
                        this.p = new n61();
                    }
                    sw2Var.c(this.p);
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                    int iM4 = sw2Var.m();
                    switch (iM4) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            this.r = iM4;
                            this.g |= 8;
                            break;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER /* 186 */:
                    if (this.s == null) {
                        this.s = new ds4();
                    }
                    sw2Var.c(this.s);
                    break;
                case n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER /* 194 */:
                    if (this.t == null) {
                        this.t = new d02();
                    }
                    sw2Var.c(this.t);
                    break;
                case n36.BITMOJI_APP_KEYBOARD_SWITCH_FIELD_NUMBER /* 202 */:
                    if (this.u == null) {
                        this.u = new bq3();
                    }
                    sw2Var.c(this.u);
                    break;
                case n36.BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER /* 210 */:
                    if (this.c != 26) {
                        this.d = new yk0();
                    }
                    sw2Var.c(this.d);
                    this.c = 26;
                    break;
                case n36.REGISTRATION_SERVER_DNU_FIELD_NUMBER /* 218 */:
                    if (this.c != 27) {
                        this.d = new mv0();
                    }
                    sw2Var.c(this.d);
                    this.c = 27;
                    break;
                case 226:
                    if (this.c != 28) {
                        this.d = new g51();
                    }
                    sw2Var.c(this.d);
                    this.c = 28;
                    break;
                case n36.CAMERA_KIT_LENS_SPIN_FIELD_NUMBER /* 234 */:
                    if (this.c != 29) {
                        this.d = new gf1();
                    }
                    sw2Var.c(this.d);
                    this.c = 29;
                    break;
                case n36.CAMERA_KIT_ASSET_VALIDATION_FAILED_FIELD_NUMBER /* 242 */:
                    if (this.c != 30) {
                        this.d = new ab0();
                    }
                    sw2Var.c(this.d);
                    this.c = 30;
                    break;
                case n36.TALK_STREAMER_SESSION_FIELD_NUMBER /* 250 */:
                    if (this.n == null) {
                        this.n = new t5();
                    }
                    sw2Var.c(this.n);
                    break;
                case n36.LENSSTUDIO_MYLENSES_ADJUST_FIELD_NUMBER /* 258 */:
                    if (this.c != 32) {
                        this.d = new of3();
                    }
                    sw2Var.c(this.d);
                    this.c = 32;
                    break;
                case n36.CAMERA_KIT_SESSION_FIELD_NUMBER /* 266 */:
                    int iA = vr5.a(sw2Var, n36.CAMERA_KIT_SESSION_FIELD_NUMBER);
                    t00[] t00VarArr = this.q;
                    int length = t00VarArr == null ? 0 : t00VarArr.length;
                    int i = iA + length;
                    t00[] t00VarArr2 = new t00[i];
                    if (length != 0) {
                        System.arraycopy(t00VarArr, 0, t00VarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        t00 t00Var = new t00();
                        t00VarArr2[length] = t00Var;
                        sw2Var.c(t00Var);
                        sw2Var.p();
                        length++;
                    }
                    t00 t00Var2 = new t00();
                    t00VarArr2[length] = t00Var2;
                    sw2Var.c(t00Var2);
                    this.q = t00VarArr2;
                    break;
                default:
                    if (!d(sw2Var, iP)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        int i = 0;
        if ((this.g & 16) != 0) {
            int i2 = this.v;
            py4Var.w(2, 0);
            py4Var.z(i2);
        }
        if ((this.g & 1) != 0) {
            int i3 = this.h;
            py4Var.w(3, 0);
            py4Var.z(i3);
        }
        t5 t5Var = this.l;
        if (t5Var != null) {
            py4Var.s(4, t5Var);
        }
        c96 c96Var = this.i;
        if (c96Var != null) {
            py4Var.s(5, c96Var);
        }
        if (this.e == 6) {
            py4Var.s(6, (dx2) this.f);
        }
        if (this.e == 7) {
            py4Var.u((byte[]) this.f, 7);
        }
        if ((this.g & 32) != 0) {
            String str = this.w;
            py4Var.w(9, 2);
            py4Var.t(str);
        }
        if ((this.g & 64) != 0) {
            py4Var.k(12, this.x);
        }
        if ((this.g & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            py4Var.k(13, this.y);
        }
        if ((this.g & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            py4Var.k(14, this.z);
        }
        if ((this.g & 2) != 0) {
            py4Var.A(15, this.j);
        }
        a43 a43Var = this.A;
        if (a43Var != null) {
            py4Var.s(17, a43Var);
        }
        ze1 ze1Var = this.k;
        if (ze1Var != null) {
            py4Var.s(18, ze1Var);
        }
        t5 t5Var2 = this.m;
        if (t5Var2 != null) {
            py4Var.s(19, t5Var2);
        }
        if ((this.g & 4) != 0) {
            int i4 = this.o;
            py4Var.w(20, 0);
            py4Var.z(i4);
        }
        n61 n61Var = this.p;
        if (n61Var != null) {
            py4Var.s(21, n61Var);
        }
        if ((this.g & 8) != 0) {
            int i5 = this.r;
            py4Var.w(22, 0);
            py4Var.z(i5);
        }
        ds4 ds4Var = this.s;
        if (ds4Var != null) {
            py4Var.s(23, ds4Var);
        }
        d02 d02Var = this.t;
        if (d02Var != null) {
            py4Var.s(24, d02Var);
        }
        bq3 bq3Var = this.u;
        if (bq3Var != null) {
            py4Var.s(25, bq3Var);
        }
        if (this.c == 26) {
            py4Var.s(26, this.d);
        }
        if (this.c == 27) {
            py4Var.s(27, this.d);
        }
        if (this.c == 28) {
            py4Var.s(28, this.d);
        }
        if (this.c == 29) {
            py4Var.s(29, this.d);
        }
        if (this.c == 30) {
            py4Var.s(30, this.d);
        }
        t5 t5Var3 = this.n;
        if (t5Var3 != null) {
            py4Var.s(31, t5Var3);
        }
        if (this.c == 32) {
            py4Var.s(32, this.d);
        }
        t00[] t00VarArr = this.q;
        if (t00VarArr != null && t00VarArr.length > 0) {
            while (true) {
                t00[] t00VarArr2 = this.q;
                if (i >= t00VarArr2.length) {
                    break;
                }
                t00 t00Var = t00VarArr2[i];
                if (t00Var != null) {
                    py4Var.s(33, t00Var);
                }
                i++;
            }
        }
        super.c(py4Var);
    }
}
