package com.snap.camerakit.internal;

import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import java.io.EOFException;
import java.io.InterruptedIOException;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gn0 implements nx0 {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_SELECT_FIELD_NUMBER, n36.PUSH_NOTIFICATION_RECEIVED_IN_MESH_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_ADD_FRIENDS_TAP_FIELD_NUMBER, n36.BITMOJI_APP_ACCOUNT_PHONE_EVENT_FIELD_NUMBER, n36.LENSSTUDIO_SCRIPTNODE_ADD_FIELD_NUMBER, n36.PHONE_MESSAGE_DELIVER_RANKING_METADATA_FIELD_NUMBER, n36.CAMERA_KIT_EXTENSION_EVENT_STUB_FIELD_NUMBER, n36.CANVAS_API_BASIC_DATA_QUERY_FIELD_NUMBER, n36.CHEERIOS_CAPTURE_ERROR_FIELD_NUMBER, 408, n36.CAMERA_KIT_CONNECTED_LENSES_MODAL_SHOWN_FIELD_NUMBER, n36.ARES_PRODUCT_IMPRESSION_FIELD_NUMBER, n36.WEB_SSO_TOKEN_REFRESH_FIELD_NUMBER, n36.VERIFY_COMMUNICATION_CHANNEL_SERVER_RESULT_FIELD_NUMBER, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, TrustDefenderMobile.THM_OPTION_ALL_ASYNC, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final ct5 a;
    public final m63 b;
    public final m12 c;
    public final int d;
    public final byte[] e;
    public final t70 f;
    public final int g;
    public final th4 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public gn0(ct5 ct5Var, m63 m63Var, m12 m12Var) throws z11 {
        this.a = ct5Var;
        this.b = m63Var;
        this.c = m12Var;
        int iMax = Math.max(1, m12Var.b / 10);
        this.g = iMax;
        byte[] bArr = m12Var.e;
        int length = bArr.length;
        byte b = bArr[0];
        byte b2 = bArr[1];
        int i = ((bArr[3] & 255) << 8) | (bArr[2] & 255);
        this.d = i;
        int i2 = m12Var.a;
        int i3 = m12Var.c;
        int i4 = (((i3 - (i2 * 4)) * 8) / (m12Var.d * i2)) + 1;
        if (i != i4) {
            throw new z11("Expected frames per block: " + i4 + "; got: " + i, null, true, 1);
        }
        int i5 = up3.a;
        int i6 = ((iMax + i) - 1) / i;
        this.e = new byte[i3 * i6];
        this.f = new t70(i * 2 * i2 * i6);
        int i7 = m12Var.b;
        int i8 = ((m12Var.c * i7) * 8) / i;
        s54 s54Var = new s54();
        s54Var.k = "audio/raw";
        s54Var.f = i8;
        s54Var.g = i8;
        s54Var.l = iMax * 2 * i2;
        s54Var.x = m12Var.a;
        s54Var.y = i7;
        s54Var.z = 2;
        this.h = new th4(s54Var);
    }

    @Override // com.snap.camerakit.internal.nx0
    public final void a(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    @Override // com.snap.camerakit.internal.nx0
    public final void d(int i, long j) {
        ((a84) this.a).m(new xv2(this.c, this.d, i, j));
        this.b.a(this.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0023, code lost:
    
        r4 = true;
     */
    @Override // com.snap.camerakit.internal.nx0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(fj5 fj5Var, long j) throws EOFException, InterruptedIOException {
        boolean z;
        int i = this.g;
        int i2 = this.k;
        m12 m12Var = this.c;
        int i3 = i - (i2 / (m12Var.a * 2));
        int i4 = this.d;
        int i5 = up3.a;
        boolean z2 = true;
        int i6 = (((i3 + i4) - 1) / i4) * m12Var.c;
        if (j != 0) {
            z = false;
            while (!z) {
                int i7 = this.i;
                if (i7 >= i6) {
                    break;
                }
                int iA = ((h23) fj5Var).a(this.e, this.i, (int) Math.min(i6 - i7, j));
                if (iA == -1) {
                    z = true;
                } else {
                    this.i += iA;
                }
            }
            int i8 = this.i / this.c.c;
            if (i8 > 0) {
                byte[] bArr = this.e;
                t70 t70Var = this.f;
                for (int i9 = 0; i9 < i8; i9++) {
                    int i10 = 0;
                    while (true) {
                        m12 m12Var2 = this.c;
                        int i11 = m12Var2.a;
                        if (i10 < i11) {
                            byte[] bArr2 = t70Var.a;
                            int i12 = m12Var2.c;
                            int i13 = (i10 * 4) + (i9 * i12);
                            int i14 = (i11 * 4) + i13;
                            int i15 = (i12 / i11) - 4;
                            int iMax = (short) (((bArr[i13 + 1] & UByte.MAX_VALUE) << 8) | (bArr[i13] & UByte.MAX_VALUE));
                            int iMin = Math.min(bArr[i13 + 2] & UByte.MAX_VALUE, 88);
                            int i16 = n[iMin];
                            boolean z3 = z2;
                            int i17 = ((this.d * i9 * i11) + i10) * 2;
                            bArr2[i17] = (byte) (iMax & 255);
                            bArr2[i17 + 1] = (byte) (iMax >> 8);
                            int i18 = 0;
                            while (i18 < i15 * 2) {
                                byte b = bArr[((i18 / 8) * i11 * 4) + i14 + ((i18 / 2) % 4)];
                                int i19 = i8;
                                int i20 = i18 % 2 == 0 ? b & 15 : (b & UByte.MAX_VALUE) >> 4;
                                int i21 = ((((i20 & 7) * 2) + 1) * i16) >> 3;
                                if ((i20 & 8) != 0) {
                                    i21 = -i21;
                                }
                                int i22 = iMax + i21;
                                int i23 = up3.a;
                                iMax = Math.max(-32768, Math.min(i22, 32767));
                                i17 += i11 * 2;
                                bArr2[i17] = (byte) (iMax & 255);
                                bArr2[i17 + 1] = (byte) (iMax >> 8);
                                int i24 = iMin + m[i20];
                                int[] iArr = n;
                                iMin = Math.max(0, Math.min(i24, 88));
                                i16 = iArr[iMin];
                                i18++;
                                i8 = i19;
                            }
                            i10++;
                            z2 = z3;
                        }
                    }
                }
                int i25 = i8;
                int i26 = this.d * i25 * 2 * this.c.a;
                t70Var.l(0);
                t70Var.j(i26);
                this.i -= this.c.c * i25;
                t70 t70Var2 = this.f;
                int i27 = t70Var2.c;
                this.b.g(i27, t70Var2);
                int i28 = this.k + i27;
                this.k = i28;
                m12 m12Var3 = this.c;
                int i29 = i28 / (m12Var3.a * 2);
                int i30 = this.g;
                if (i29 >= i30) {
                    long jF = this.j + up3.f(this.l, 1000000L, m12Var3.b);
                    int i31 = i30 * 2 * this.c.a;
                    this.b.c(jF, 1, i31, this.k - i31, null);
                    this.l += (long) i30;
                    this.k -= i31;
                }
            }
            if (z) {
                int i32 = this.k;
                m12 m12Var4 = this.c;
                int i33 = i32 / (m12Var4.a * 2);
                if (i33 > 0) {
                    long jF2 = this.j + up3.f(this.l, 1000000L, m12Var4.b);
                    int i34 = i33 * 2 * this.c.a;
                    this.b.c(jF2, 1, i34, this.k - i34, null);
                    this.l += (long) i33;
                    this.k -= i34;
                }
            }
            return z;
        }
        z = true;
    }
}
