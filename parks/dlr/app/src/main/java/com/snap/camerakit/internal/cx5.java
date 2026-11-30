package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cx5 extends dx2 {
    public static volatile cx5[] f;
    public int c = 0;
    public int d = 0;
    public w66 e = null;

    public cx5() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        w66 w66Var = this.e;
        return w66Var != null ? py4.f(2, w66Var) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 8) {
                    int iM = sw2Var.m();
                    switch (iM) {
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
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                        case 38:
                        case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                        case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                        case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                        case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                        case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                        case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                        case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                            this.d = iM;
                            this.c |= 1;
                            break;
                    }
                } else if (iP == 18) {
                    if (this.e == null) {
                        this.e = new w66();
                    }
                    sw2Var.c(this.e);
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            int i = this.d;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        w66 w66Var = this.e;
        if (w66Var != null) {
            py4Var.s(2, w66Var);
        }
        super.c(py4Var);
    }
}
