package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xm5 extends dx2 {
    public int[] c = vr5.a;
    public i84 d = null;

    public xm5() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int[] iArr;
        int iA = super.a();
        int[] iArr2 = this.c;
        if (iArr2 != null && iArr2.length > 0) {
            int i = 0;
            int iA2 = 0;
            while (true) {
                iArr = this.c;
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                iA2 += i2 >= 0 ? py4.a(i2) : 10;
                i++;
            }
            iA = iA + iA2 + iArr.length;
        }
        i84 i84Var = this.d;
        return i84Var != null ? py4.f(2, i84Var) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 8) {
                    int iA = vr5.a(sw2Var, 8);
                    int[] iArr = new int[iA];
                    int i = 0;
                    for (int i2 = 0; i2 < iA; i2++) {
                        if (i2 != 0) {
                            sw2Var.p();
                        }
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
                                iArr[i] = iM;
                                i++;
                                break;
                        }
                    }
                    if (i != 0) {
                        int[] iArr2 = this.c;
                        int length = iArr2.length;
                        if (length == 0 && i == iA) {
                            this.c = iArr;
                        } else {
                            int[] iArr3 = new int[length + i];
                            if (length != 0) {
                                System.arraycopy(iArr2, 0, iArr3, 0, length);
                            }
                            System.arraycopy(iArr, 0, iArr3, length, i);
                            this.c = iArr3;
                        }
                    }
                } else if (iP == 10) {
                    int iB = sw2Var.b(sw2Var.m());
                    int i3 = sw2Var.d;
                    int i4 = 0;
                    while (sw2Var.a() > 0) {
                        switch (sw2Var.m()) {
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
                                i4++;
                                break;
                        }
                    }
                    if (i4 != 0) {
                        sw2Var.f(i3);
                        int[] iArr4 = this.c;
                        int length2 = iArr4.length;
                        int[] iArr5 = new int[i4 + length2];
                        if (length2 != 0) {
                            System.arraycopy(iArr4, 0, iArr5, 0, length2);
                        }
                        while (sw2Var.a() > 0) {
                            int iM2 = sw2Var.m();
                            switch (iM2) {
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
                                    iArr5[length2] = iM2;
                                    length2++;
                                    break;
                            }
                        }
                        this.c = iArr5;
                    }
                    sw2Var.f = iB;
                    sw2Var.q();
                } else if (iP == 18) {
                    if (this.d == null) {
                        this.d = new i84();
                    }
                    sw2Var.c(this.d);
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        int[] iArr = this.c;
        if (iArr != null && iArr.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr2 = this.c;
                if (i >= iArr2.length) {
                    break;
                }
                int i2 = iArr2[i];
                py4Var.w(1, 0);
                py4Var.z(i2);
                i++;
            }
        }
        i84 i84Var = this.d;
        if (i84Var != null) {
            py4Var.s(2, i84Var);
        }
        super.c(py4Var);
    }
}
