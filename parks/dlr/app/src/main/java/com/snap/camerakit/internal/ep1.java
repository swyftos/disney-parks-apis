package com.snap.camerakit.internal;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ep1 {
    public static final String a(String str) {
        int i;
        vc0.j(str, "<this>");
        int i2 = -1;
        int i3 = 0;
        if (!rn.n(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                vc0.i(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                vc0.i(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                vc0.i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (0; i < length; i + 1) {
                    char cCharAt = lowerCase.charAt(i);
                    i = (vc0.a(cCharAt, 31) > 0 && vc0.a(cCharAt, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER) < 0 && rn.b(" #%/:?@[\\]", cCharAt, 0, false, 6) == -1) ? i + 1 : 0;
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressB = (rn.r(str, "[", false) && str.endsWith("]")) ? b(str, 1, str.length() - 1) : b(str, 0, str.length());
        if (inetAddressB == null) {
            return null;
        }
        byte[] address = inetAddressB.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressB.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        ox3 ox3Var = new ox3();
        while (i3 < address.length) {
            if (i3 == i2) {
                ox3Var.b0(58);
                i3 += i5;
                if (i3 == 16) {
                    ox3Var.b0(58);
                }
            } else {
                if (i3 > 0) {
                    ox3Var.b0(58);
                }
                byte b = address[i3];
                byte[] bArr = bf3.a;
                ox3Var.z0(((b & UByte.MAX_VALUE) << 8) | (address[i3 + 1] & UByte.MAX_VALUE));
                i3 += 2;
            }
        }
        return ox3Var.w(ox3Var.b, hn0.a);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9 A[LOOP:1: B:59:0x00bd->B:62:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x00cf A[EDGE_INSN: B:85:0x00cf->B:63:0x00cf BREAK  A[LOOP:1: B:59:0x00bd->B:62:0x00c9], SYNTHETIC] */
    public static final InetAddress b(String str, int i, int i2) {
        InetAddress inetAddress;
        InetAddress inetAddress2;
        int i3;
        int i4;
        int iA;
        byte[] bArr = new byte[16];
        int i5 = i;
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (true) {
            InetAddress inetAddress3 = null;
            if (i5 >= i2) {
                inetAddress = null;
                break;
            }
            if (i6 == 16) {
                return null;
            }
            int i9 = i5 + 2;
            if (i9 <= i2) {
                vc0.j(str, "<this>");
                if (str.startsWith("::", i5)) {
                    if (i7 != -1) {
                        return null;
                    }
                    i6 += 2;
                    i7 = i6;
                    inetAddress = null;
                    if (i9 == i2) {
                        break;
                    }
                    i8 = i9;
                    i3 = 0;
                    i5 = i8;
                    while (i5 < i2) {
                        iA = bf3.a(str.charAt(i5));
                        if (iA != -1) {
                            break;
                        }
                        i3 = (i3 << 4) + iA;
                        i5++;
                    }
                    i4 = i5 - i8;
                    if (i4 != 0 || i4 > 4) {
                        return inetAddress;
                    }
                    int i10 = i6 + 1;
                    bArr[i6] = (byte) ((i3 >>> 8) & 255);
                    i6 += 2;
                    bArr[i10] = (byte) (i3 & 255);
                }
            }
            if (i6 != 0) {
                vc0.j(str, "<this>");
                if (!str.startsWith(":", i5)) {
                    if (!str.startsWith(".", i5)) {
                        return null;
                    }
                    int i11 = i6 - 2;
                    int i12 = i11;
                    while (i8 < i2) {
                        if (i12 != 16) {
                            if (i12 != i11) {
                                if (str.charAt(i8) == '.') {
                                    i8++;
                                }
                            }
                            int i13 = 0;
                            int i14 = i8;
                            while (true) {
                                if (i14 >= i2) {
                                    inetAddress2 = inetAddress3;
                                    break;
                                }
                                char cCharAt = str.charAt(i14);
                                inetAddress2 = inetAddress3;
                                if (vc0.a(cCharAt, 48) < 0 || vc0.a(cCharAt, 57) > 0) {
                                    break;
                                }
                                if ((i13 == 0 && i8 != i14) || (i13 = ((i13 * 10) + cCharAt) - 48) > 255) {
                                    return inetAddress2;
                                }
                                i14++;
                                inetAddress3 = inetAddress2;
                            }
                            if (i14 - i8 == 0) {
                                return inetAddress2;
                            }
                            bArr[i12] = (byte) i13;
                            inetAddress3 = inetAddress2;
                            i12++;
                            i8 = i14;
                        }
                        return inetAddress3;
                    }
                    inetAddress = inetAddress3;
                    if (i12 != i6 + 2) {
                        return inetAddress;
                    }
                    i6 += 2;
                    break;
                }
                i8 = i5 + 1;
                inetAddress = null;
            } else {
                inetAddress = null;
                i8 = i5;
            }
            i3 = 0;
            i5 = i8;
            while (i5 < i2) {
                iA = bf3.a(str.charAt(i5));
                if (iA != -1) {
                    break;
                    break;
                }
                i3 = (i3 << 4) + iA;
                i5++;
            }
            i4 = i5 - i8;
            if (i4 != 0) {
            }
            return inetAddress;
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return inetAddress;
            }
            int i15 = i6 - i7;
            System.arraycopy(bArr, i7, bArr, 16 - i15, i15);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }
}
