package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ra4 extends dx2 {
    public int c = 0;
    public Object d = null;

    public ra4() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if (this.c == 1) {
            iA += py4.b(1, ((Integer) this.d).intValue());
        }
        if (this.c == 2) {
            iA += py4.e(2, ((Long) this.d).longValue());
        }
        if (this.c == 3) {
            ((Float) this.d).getClass();
            iA += py4.n(3) + 4;
        }
        if (this.c == 4) {
            ((Boolean) this.d).getClass();
            iA += py4.n(4) + 1;
        }
        if (this.c == 5) {
            iA += py4.g(5, (String) this.d);
        }
        if (this.c == 6) {
            iA += py4.f(6, (dx2) this.d);
        }
        if (this.c == 7) {
            iA += py4.f(7, (dx2) this.d);
        }
        if (this.c == 8) {
            ((Long) this.d).getClass();
            iA += py4.n(8) + 8;
        }
        if (this.c == 9) {
            ((Double) this.d).getClass();
            iA += py4.n(9) + 8;
        }
        return this.c == 10 ? py4.f(10, (dx2) this.d) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            switch (iP) {
                case 0:
                    break;
                case 8:
                    this.d = Integer.valueOf(sw2Var.m());
                    this.c = 1;
                    break;
                case 16:
                    this.d = Long.valueOf(sw2Var.n());
                    this.c = 2;
                    break;
                case 29:
                    this.d = Float.valueOf(Float.intBitsToFloat(sw2Var.j()));
                    this.c = 3;
                    break;
                case 32:
                    this.d = Boolean.valueOf(sw2Var.d());
                    this.c = 4;
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    this.d = sw2Var.o();
                    this.c = 5;
                    break;
                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                    if (this.c != 6) {
                        this.d = new x95();
                    }
                    sw2Var.c((dx2) this.d);
                    this.c = 6;
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (this.c != 7) {
                        this.d = new do1();
                    }
                    sw2Var.c((dx2) this.d);
                    this.c = 7;
                    break;
                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                    this.d = Long.valueOf(sw2Var.l());
                    this.c = 8;
                    break;
                case n36.BITMOJI_KIT_STICKER_PICKER_MOUNT_FIELD_NUMBER /* 73 */:
                    this.d = Double.valueOf(Double.longBitsToDouble(sw2Var.l()));
                    this.c = 9;
                    break;
                case n36.FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER /* 82 */:
                    if (this.c != 10) {
                        this.d = new am3();
                    }
                    sw2Var.c((dx2) this.d);
                    this.c = 10;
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
        if (this.c == 1) {
            int iIntValue = ((Integer) this.d).intValue();
            py4Var.w(1, 0);
            py4Var.z(iIntValue);
        }
        if (this.c == 2) {
            py4Var.x(2, ((Long) this.d).longValue());
        }
        if (this.c == 3) {
            float fFloatValue = ((Float) this.d).floatValue();
            py4Var.w(3, 5);
            py4Var.E(Float.floatToIntBits(fFloatValue));
        }
        if (this.c == 4) {
            py4Var.k(4, ((Boolean) this.d).booleanValue());
        }
        if (this.c == 5) {
            String str = (String) this.d;
            py4Var.w(5, 2);
            py4Var.t(str);
        }
        if (this.c == 6) {
            py4Var.s(6, (dx2) this.d);
        }
        if (this.c == 7) {
            py4Var.s(7, (dx2) this.d);
        }
        if (this.c == 8) {
            long jLongValue = ((Long) this.d).longValue();
            py4Var.w(8, 1);
            py4Var.y(jLongValue);
        }
        if (this.c == 9) {
            double dDoubleValue = ((Double) this.d).doubleValue();
            py4Var.w(9, 1);
            py4Var.y(Double.doubleToLongBits(dDoubleValue));
        }
        if (this.c == 10) {
            py4Var.s(10, (dx2) this.d);
        }
        super.c(py4Var);
    }
}
