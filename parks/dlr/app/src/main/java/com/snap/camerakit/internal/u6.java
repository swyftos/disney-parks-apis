package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u6 extends dx2 {
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public boolean j = false;
    public int k = 0;
    public int l = 0;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;

    public u6() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        if ((this.c & 2) != 0) {
            iA += py4.b(2, this.e);
        }
        if ((this.c & 4) != 0) {
            iA += py4.b(3, this.f);
        }
        if ((this.c & 8) != 0) {
            iA += py4.b(4, this.g);
        }
        if ((this.c & 16) != 0) {
            iA += py4.b(5, this.h);
        }
        if ((this.c & 32) != 0) {
            iA += py4.b(6, this.i);
        }
        if ((this.c & 64) != 0) {
            iA = s90.a(7, 1, iA);
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            iA += py4.b(8, this.k);
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            iA += py4.b(9, this.l);
        }
        if ((this.c & 512) != 0) {
            iA = s90.a(10, 1, iA);
        }
        if ((this.c & 1024) != 0) {
            iA = s90.a(11, 1, iA);
        }
        return (this.c & 2048) != 0 ? s90.a(12, 1, iA) : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            switch (iP) {
                case 0:
                    break;
                case 8:
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1 || iM == 2) {
                        this.d = iM;
                        this.c |= 1;
                    }
                    break;
                case 16:
                    int iM2 = sw2Var.m();
                    if (iM2 == 0 || iM2 == 1 || iM2 == 2 || iM2 == 3) {
                        this.e = iM2;
                        this.c |= 2;
                    }
                    break;
                case 24:
                    int iM3 = sw2Var.m();
                    if (iM3 == 0 || iM3 == 1 || iM3 == 2 || iM3 == 3) {
                        this.f = iM3;
                        this.c |= 4;
                    }
                    break;
                case 32:
                    int iM4 = sw2Var.m();
                    if (iM4 == 0 || iM4 == 1 || iM4 == 2) {
                        this.g = iM4;
                        this.c |= 8;
                    }
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    int iM5 = sw2Var.m();
                    if (iM5 == 0 || iM5 == 1 || iM5 == 2 || iM5 == 3 || iM5 == 4) {
                        this.h = iM5;
                        this.c |= 16;
                    }
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    int iM6 = sw2Var.m();
                    if (iM6 == 0 || iM6 == 1 || iM6 == 2) {
                        this.i = iM6;
                        this.c |= 32;
                    }
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                    this.j = sw2Var.d();
                    this.c |= 64;
                    break;
                case 64:
                    int iM7 = sw2Var.m();
                    if (iM7 == 0 || iM7 == 1 || iM7 == 2) {
                        this.k = iM7;
                        this.c |= n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                    }
                    break;
                case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                    int iM8 = sw2Var.m();
                    if (iM8 == 0 || iM8 == 1 || iM8 == 2) {
                        this.l = iM8;
                        this.c |= n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                    }
                    break;
                case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                    this.m = sw2Var.d();
                    this.c |= 512;
                    break;
                case 88:
                    this.n = sw2Var.d();
                    this.c |= 1024;
                    break;
                case 96:
                    this.o = sw2Var.d();
                    this.c |= 2048;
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
        if ((this.c & 1) != 0) {
            int i = this.d;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        if ((this.c & 2) != 0) {
            int i2 = this.e;
            py4Var.w(2, 0);
            py4Var.z(i2);
        }
        if ((this.c & 4) != 0) {
            int i3 = this.f;
            py4Var.w(3, 0);
            py4Var.z(i3);
        }
        if ((this.c & 8) != 0) {
            int i4 = this.g;
            py4Var.w(4, 0);
            py4Var.z(i4);
        }
        if ((this.c & 16) != 0) {
            int i5 = this.h;
            py4Var.w(5, 0);
            py4Var.z(i5);
        }
        if ((this.c & 32) != 0) {
            int i6 = this.i;
            py4Var.w(6, 0);
            py4Var.z(i6);
        }
        if ((this.c & 64) != 0) {
            py4Var.k(7, this.j);
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            int i7 = this.k;
            py4Var.w(8, 0);
            py4Var.z(i7);
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            int i8 = this.l;
            py4Var.w(9, 0);
            py4Var.z(i8);
        }
        if ((this.c & 512) != 0) {
            py4Var.k(10, this.m);
        }
        if ((this.c & 1024) != 0) {
            py4Var.k(11, this.n);
        }
        if ((this.c & 2048) != 0) {
            py4Var.k(12, this.o);
        }
        super.c(py4Var);
    }
}
