package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.EOFException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yj2 {
    public String a;
    public String b;
    public int c = -1;

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0165  */
    /* JADX WARN: Code duplicated, block: B:105:0x016a  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:119:0x018b  */
    /* JADX WARN: Code duplicated, block: B:125:0x019b  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f9 A[EDGE_INSN: B:147:0x01f9->B:148:0x01fa BREAK  A[LOOP:9: B:135:0x01d8->B:145:0x01f4]] */
    /* JADX WARN: Code duplicated, block: B:173:0x0121 A[EDGE_INSN: B:173:0x0121->B:86:0x0121 BREAK  A[LOOP:3: B:81:0x010e->B:85:0x011b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fb A[LOOP:7: B:50:0x00bb->B:75:0x00fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b A[LOOP:3: B:81:0x010e->B:85:0x011b, LOOP_END] */
    public final yj2 a(String str) throws EOFException {
        int i;
        String strSubstring;
        String strW;
        int i2;
        InetAddress byAddress;
        byte[] address;
        int i3;
        int i4;
        ox3 ox3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        int i10;
        int iA;
        int i11;
        if (str == null) {
            throw new IllegalArgumentException("host == null");
        }
        int length = str.length();
        int i12 = 0;
        int iCharCount = 0;
        while (true) {
            i = -1;
            if (iCharCount >= length) {
                strSubstring = str.substring(0, length);
                break;
            }
            if (str.charAt(iCharCount) == '%') {
                ox3 ox3Var2 = new ox3();
                ox3Var2.u(str, 0, iCharCount);
                while (iCharCount < length) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt != 37 || (i11 = iCharCount + 2) >= length) {
                        ox3Var2.A0(iCodePointAt);
                    } else {
                        int iA2 = je3.a(str.charAt(iCharCount + 1));
                        int iA3 = je3.a(str.charAt(i11));
                        if (iA2 == -1 || iA3 == -1) {
                            ox3Var2.A0(iCodePointAt);
                        } else {
                            ox3Var2.b0((iA2 << 4) + iA3);
                            iCharCount = i11;
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = ox3Var2.w(ox3Var2.b, hn0.a);
                break;
            }
            iCharCount++;
        }
        if (!strSubstring.startsWith("[") || !strSubstring.endsWith("]")) {
            try {
                String lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (true) {
                        if (i12 >= lowerCase.length()) {
                            strW = lowerCase;
                            break;
                        }
                        char cCharAt2 = lowerCase.charAt(i12);
                        i12 = (cCharAt2 > 31 && cCharAt2 < 127 && " #%/:?@[\\]".indexOf(cCharAt2) == -1) ? i12 + 1 : 0;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            strW = null;
            break;
        }
        int length2 = strSubstring.length() - 1;
        byte[] bArr = new byte[16];
        int i13 = 0;
        int i14 = -1;
        int i15 = -1;
        int i16 = 1;
        while (true) {
            try {
                if (i16 < length2) {
                    if (i13 != 16) {
                        int i17 = i16 + 2;
                        if (i17 > length2 || !strSubstring.regionMatches(i16, "::", i12, 2)) {
                            if (i13 != 0) {
                                if (strSubstring.regionMatches(i16, ":", i12, 1)) {
                                    i16++;
                                } else if (strSubstring.regionMatches(i16, ".", i12, 1)) {
                                    int i18 = i13 - 2;
                                    int i19 = i18;
                                    while (true) {
                                        if (i15 >= length2) {
                                            if (i19 == i13 + 2) {
                                                i13 += 2;
                                            }
                                            if (byAddress == null) {
                                                strW = null;
                                                break;
                                            }
                                            address = byAddress.getAddress();
                                            if (address.length == 16) {
                                                throw new AssertionError();
                                            }
                                            i3 = i2;
                                            i4 = i3;
                                            while (i3 < address.length) {
                                                i5 = i3;
                                                while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                                                    i5 += 2;
                                                }
                                                i6 = i5 - i3;
                                                if (i6 > i4) {
                                                    i = i3;
                                                    i4 = i6;
                                                }
                                                i3 = i5 + 2;
                                            }
                                            ox3Var = new ox3();
                                            while (i2 < address.length) {
                                                if (i2 == i) {
                                                    ox3Var.b0(58);
                                                    i2 += i4;
                                                    if (i2 == 16) {
                                                        ox3Var.b0(58);
                                                    }
                                                } else {
                                                    if (i2 > 0) {
                                                        ox3Var.b0(58);
                                                    }
                                                    ox3Var.z0(((address[i2] & UByte.MAX_VALUE) << 8) | (address[i2 + 1] & UByte.MAX_VALUE));
                                                    i2 += 2;
                                                }
                                            }
                                            strW = ox3Var.w(ox3Var.b, hn0.a);
                                        } else if (i19 != 16) {
                                            if (i19 == i18) {
                                                i7 = i12;
                                                i8 = i15;
                                                while (true) {
                                                    if (i8 >= length2) {
                                                        cCharAt = strSubstring.charAt(i8);
                                                        if (cCharAt < '0' && cCharAt <= '9') {
                                                            if ((i7 != 0 || i15 == i8) && (i7 = ((i7 * 10) + cCharAt) - 48) <= 255) {
                                                                i8++;
                                                            }
                                                        }
                                                    }
                                                    if (i8 - i15 == 0) {
                                                        bArr[i19] = (byte) i7;
                                                        i19++;
                                                        i15 = i8;
                                                        i12 = 0;
                                                    }
                                                }
                                            } else if (strSubstring.charAt(i15) == '.') {
                                                i15++;
                                                i7 = i12;
                                                i8 = i15;
                                                while (true) {
                                                    if (i8 >= length2) {
                                                        cCharAt = strSubstring.charAt(i8);
                                                        if (cCharAt < '0') {
                                                        }
                                                    }
                                                    if (i8 - i15 == 0) {
                                                        bArr[i19] = (byte) i7;
                                                        i19++;
                                                        i15 = i8;
                                                        i12 = 0;
                                                    }
                                                    i8++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i15 = i16;
                            i16 = i15;
                            i9 = 0;
                            while (i16 < length2) {
                                iA = je3.a(strSubstring.charAt(i16));
                                if (iA == -1) {
                                    break;
                                }
                                i9 = (i9 << 4) + iA;
                                i16++;
                            }
                            i10 = i16 - i15;
                            if (i10 == 0 && i10 <= 4) {
                                int i20 = i13 + 1;
                                bArr[i13] = (byte) (255 & (i9 >>> 8));
                                i13 += 2;
                                bArr[i20] = (byte) (i9 & 255);
                                i12 = 0;
                            }
                        } else if (i14 == -1) {
                            i13 += 2;
                            i14 = i13;
                            if (i17 != length2) {
                                i15 = i17;
                                i16 = i15;
                                i9 = 0;
                                while (i16 < length2) {
                                    iA = je3.a(strSubstring.charAt(i16));
                                    if (iA == -1) {
                                        break;
                                        break;
                                    }
                                    i9 = (i9 << 4) + iA;
                                    i16++;
                                }
                                i10 = i16 - i15;
                                if (i10 == 0) {
                                }
                            }
                        }
                    }
                    byAddress = null;
                    i2 = 0;
                    if (byAddress == null) {
                        strW = null;
                        break;
                    }
                    address = byAddress.getAddress();
                    if (address.length == 16) {
                        throw new AssertionError();
                    }
                    i3 = i2;
                    i4 = i3;
                    while (i3 < address.length) {
                        i5 = i3;
                        while (i5 < 16) {
                            i5 += 2;
                        }
                        i6 = i5 - i3;
                        if (i6 > i4) {
                            i = i3;
                            i4 = i6;
                        }
                        i3 = i5 + 2;
                    }
                    ox3Var = new ox3();
                    while (i2 < address.length) {
                        if (i2 == i) {
                            ox3Var.b0(58);
                            i2 += i4;
                            if (i2 == 16) {
                                ox3Var.b0(58);
                            }
                        } else {
                            if (i2 > 0) {
                                ox3Var.b0(58);
                            }
                            ox3Var.z0(((address[i2] & UByte.MAX_VALUE) << 8) | (address[i2 + 1] & UByte.MAX_VALUE));
                            i2 += 2;
                        }
                    }
                    strW = ox3Var.w(ox3Var.b, hn0.a);
                }
                if (i13 != 16) {
                    if (i14 == -1) {
                        byAddress = null;
                        i2 = 0;
                    } else {
                        int i21 = i13 - i14;
                        System.arraycopy(bArr, i14, bArr, 16 - i21, i21);
                        i2 = 0;
                        Arrays.fill(bArr, i14, (16 - i13) + i14, (byte) 0);
                    }
                    if (byAddress == null) {
                        strW = null;
                        break;
                    }
                    address = byAddress.getAddress();
                    if (address.length == 16) {
                        throw new AssertionError();
                    }
                    i3 = i2;
                    i4 = i3;
                    while (i3 < address.length) {
                        i5 = i3;
                        while (i5 < 16) {
                            i5 += 2;
                        }
                        i6 = i5 - i3;
                        if (i6 > i4) {
                            i = i3;
                            i4 = i6;
                        }
                        i3 = i5 + 2;
                    }
                    ox3Var = new ox3();
                    while (i2 < address.length) {
                        if (i2 == i) {
                            ox3Var.b0(58);
                            i2 += i4;
                            if (i2 == 16) {
                                ox3Var.b0(58);
                            }
                        } else {
                            if (i2 > 0) {
                                ox3Var.b0(58);
                            }
                            ox3Var.z0(((address[i2] & UByte.MAX_VALUE) << 8) | (address[i2 + 1] & UByte.MAX_VALUE));
                            i2 += 2;
                        }
                    }
                    strW = ox3Var.w(ox3Var.b, hn0.a);
                } else {
                    i2 = 0;
                }
                byAddress = InetAddress.getByAddress(bArr);
                if (byAddress == null) {
                    strW = null;
                    break;
                }
                address = byAddress.getAddress();
                if (address.length == 16) {
                    throw new AssertionError();
                }
                i3 = i2;
                i4 = i3;
                while (i3 < address.length) {
                    i5 = i3;
                    while (i5 < 16) {
                        i5 += 2;
                    }
                    i6 = i5 - i3;
                    if (i6 > i4) {
                        i = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                ox3Var = new ox3();
                while (i2 < address.length) {
                    if (i2 == i) {
                        ox3Var.b0(58);
                        i2 += i4;
                        if (i2 == 16) {
                            ox3Var.b0(58);
                        }
                    } else {
                        if (i2 > 0) {
                            ox3Var.b0(58);
                        }
                        ox3Var.z0(((address[i2] & UByte.MAX_VALUE) << 8) | (address[i2 + 1] & UByte.MAX_VALUE));
                        i2 += 2;
                    }
                }
                strW = ox3Var.w(ox3Var.b, hn0.a);
            } catch (UnknownHostException unused2) {
                throw new AssertionError();
            }
        }
        if (strW == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        this.b = strW;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("://");
        int i = -1;
        if (this.b.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.b);
            sb.append(']');
        } else {
            sb.append(this.b);
        }
        int i2 = this.c;
        if (i2 == -1) {
            String str = this.a;
            if (str.equals(Constants.HTTP_SCHEME)) {
                i2 = 80;
            } else {
                i2 = str.equals(Constants.HTTPS_SCHEME) ? 443 : -1;
            }
        }
        String str2 = this.a;
        if (str2.equals(Constants.HTTP_SCHEME)) {
            i = 80;
        } else if (str2.equals(Constants.HTTPS_SCHEME)) {
            i = 443;
        }
        if (i2 != i) {
            sb.append(':');
            sb.append(i2);
        }
        return sb.toString();
    }
}
