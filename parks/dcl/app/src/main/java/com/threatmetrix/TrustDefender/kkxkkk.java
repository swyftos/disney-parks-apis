package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes6.dex */
public class kkxkkk {

    /* JADX INFO: renamed from: b04100410041004100410А, reason: contains not printable characters */
    public static final byte[] f1746b04100410041004100410;

    /* JADX INFO: renamed from: b041004100410А0410А, reason: contains not printable characters */
    private static final int f1747b0410041004100410 = 5;

    /* JADX INFO: renamed from: b041004100410АА0410, reason: contains not printable characters */
    public static int f1748b0410041004100410 = 0;

    /* JADX INFO: renamed from: b04100410А04100410А, reason: contains not printable characters */
    private static final int f1749b0410041004100410 = 128;

    /* JADX INFO: renamed from: b04100410ААА0410, reason: contains not printable characters */
    public static final byte[] f1750b041004100410;

    /* JADX INFO: renamed from: b0410А041004100410А, reason: contains not printable characters */
    public static final byte[] f1751b0410041004100410;

    /* JADX INFO: renamed from: b0410А0410А0410А, reason: contains not printable characters */
    private static final int f1752b041004100410 = 3;

    /* JADX INFO: renamed from: b0410А0410АА0410, reason: contains not printable characters */
    public static final byte[] f1753b041004100410;

    /* JADX INFO: renamed from: b0410АА04100410А, reason: contains not printable characters */
    private static final int f1754b041004100410 = 48;

    /* JADX INFO: renamed from: b0410АА0410А0410, reason: contains not printable characters */
    public static int f1755b041004100410 = 2;

    /* JADX INFO: renamed from: b0410АААА0410, reason: contains not printable characters */
    public static final byte[] f1756b04100410;

    /* JADX INFO: renamed from: bА0410041004100410А, reason: contains not printable characters */
    public static final byte[] f1757b0410041004100410;

    /* JADX INFO: renamed from: bА04100410А0410А, reason: contains not printable characters */
    private static final int f1758b041004100410 = 4;

    /* JADX INFO: renamed from: bА04100410АА0410, reason: contains not printable characters */
    public static int f1759b041004100410 = 60;

    /* JADX INFO: renamed from: bА0410А04100410А, reason: contains not printable characters */
    private static final int f1760b041004100410 = 49;

    /* JADX INFO: renamed from: bА0410ААА0410, reason: contains not printable characters */
    public static final byte[] f1761b04100410;

    /* JADX INFO: renamed from: bАА041004100410А, reason: contains not printable characters */
    public static final byte[] f1762b041004100410;

    /* JADX INFO: renamed from: bАА0410А0410А, reason: contains not printable characters */
    private static final int f1763b04100410 = 2;

    /* JADX INFO: renamed from: bАА0410АА0410, reason: contains not printable characters */
    public static final byte[] f1764b04100410;

    /* JADX INFO: renamed from: bААА04100410А, reason: contains not printable characters */
    private static final int f1765b04100410 = 12;

    /* JADX INFO: renamed from: bААА0410А0410, reason: contains not printable characters */
    public static int f1766b04100410 = 1;

    /* JADX INFO: renamed from: bААААА0410, reason: contains not printable characters */
    public static final byte[] f1767b0410;

    static {
        int iM6478b04380438 = m6478b04380438();
        int i = f1766b04100410;
        if ((iM6478b04380438 * (iM6478b04380438 + i)) % f1755b041004100410 != 0) {
            f1759b041004100410 = 79;
            f1748b0410041004100410 = 68;
        }
        f1762b041004100410 = new byte[]{6, 8, 42, -122, 72, -50, Base64.padSymbol, 4, 3, 2};
        f1751b0410041004100410 = new byte[]{6, 9, 42, -122, 72, -122, -9, 13, 1, 1, 11};
        int i2 = f1759b041004100410;
        if (((i + i2) * i2) % m6474b04380438() != f1748b0410041004100410) {
            if (((m6478b04380438() + f1766b04100410) * m6478b04380438()) % f1755b041004100410 != f1748b0410041004100410) {
                f1759b041004100410 = m6478b04380438();
                f1748b0410041004100410 = 34;
            }
            f1759b041004100410 = m6478b04380438();
            f1748b0410041004100410 = 49;
        }
        f1757b0410041004100410 = new byte[]{6, 3, 85, 4, 3};
        f1746b04100410041004100410 = new byte[]{6, 9, 42, -122, 72, -122, -9, 13, 1, 9, 4};
        f1767b0410 = new byte[]{6, 10, 42, -122, 72, -122, -9, 13, 1, 9, 25, 3};
        int i3 = f1759b041004100410;
        if (((i3 + f1766b04100410) * i3) % f1755b041004100410 != f1748b0410041004100410) {
            f1759b041004100410 = 55;
            f1748b0410041004100410 = m6478b04380438();
        }
        f1756b04100410 = new byte[]{6, 9, 42, -122, 72, -122, -9, 13, 1, 9, 3};
        f1761b04100410 = new byte[]{6, 9, 42, -122, 72, -122, -9, 13, 1, 9, 21};
        f1750b041004100410 = new byte[]{6, 9, 42, -122, 72, -122, -9, 13, 1, 7, 1};
        f1764b04100410 = new byte[]{6, 9, 42, -122, 72, -122, -9, 13, 1, 7, 2};
        f1753b041004100410 = new byte[]{6, 9, 96, -122, 72, 1, 101, 3, 4, 2, 1};
    }

    /* JADX INFO: renamed from: b0438043804380438и0438, reason: contains not printable characters */
    public static byte[] m6467b04380438043804380438(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[m6475b0438043804380438(length, null, -1) + 1 + length];
        bArr2[0] = 4;
        int iM6475b0438043804380438 = 1 + m6475b0438043804380438(length, bArr2, 1);
        if (((m6478b04380438() + f1766b04100410) * m6478b04380438()) % f1755b041004100410 != f1748b0410041004100410) {
            int iM6478b04380438 = m6478b04380438();
            f1759b041004100410 = iM6478b04380438;
            f1748b0410041004100410 = 79;
            if (((f1766b04100410 + iM6478b04380438) * iM6478b04380438) % f1755b041004100410 != 79) {
                f1759b041004100410 = m6478b04380438();
                f1748b0410041004100410 = m6478b04380438();
            }
        }
        System.arraycopy(bArr, 0, bArr2, iM6475b0438043804380438, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: b043804380438ии0438, reason: contains not printable characters */
    public static byte[] m6468b0438043804380438(Object obj) {
        int i = f1759b041004100410;
        if ((i * (m6470b043804380438() + i)) % f1755b041004100410 != 0) {
            f1759b041004100410 = m6478b04380438();
            f1748b0410041004100410 = 92;
        }
        if (obj != null && (obj instanceof byte[])) {
            return (byte[]) ((byte[]) obj).clone();
        }
        byte[] bArr = new byte[m6481b04380438(obj, null, -1)];
        try {
            throw null;
        } catch (Exception unused) {
            f1759b041004100410 = 49;
            m6481b04380438(obj, bArr, 0);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: b04380438и0438и0438, reason: contains not printable characters */
    private static int m6469b0438043804380438(String str, byte[] bArr, int i) throws Exception {
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("Vрп!$#2кй\u001b\u001e\u001d,д", 'l', '`', (char) 1);
        Class cls = Character.TYPE;
        try {
            byte[] bytes = str.getBytes(Charset.forName((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "IG8)", 'l', '`', (char) 1)));
            int i2 = f1759b041004100410;
            if ((i2 * (f1766b04100410 + i2)) % f1755b041004100410 != 0) {
                f1759b041004100410 = 61;
                f1748b0410041004100410 = m6478b04380438();
            }
            int i3 = f1759b041004100410;
            if (((f1766b04100410 + i3) * i3) % f1755b041004100410 != f1748b0410041004100410) {
                f1759b041004100410 = 72;
                f1748b0410041004100410 = m6478b04380438();
            }
            return m6480b04380438(12, bytes, bArr, i);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b04380438иии0438, reason: contains not printable characters */
    public static int m6470b043804380438() {
        return 1;
    }

    /* JADX INFO: renamed from: b0438и04380438и0438, reason: contains not printable characters */
    private static int m6471b0438043804380438(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2 != null) {
            System.arraycopy(bArr, 0, bArr2, i, bArr.length);
        }
        int iM6478b04380438 = (m6478b04380438() + f1766b04100410) * m6478b04380438();
        int i2 = f1755b041004100410;
        if (iM6478b04380438 % i2 != f1748b0410041004100410) {
            int i3 = f1759b041004100410;
            if (((f1766b04100410 + i3) * i3) % i2 != m6482b0438()) {
                f1759b041004100410 = m6478b04380438();
                f1748b0410041004100410 = 69;
            }
            f1759b041004100410 = m6478b04380438();
            f1748b0410041004100410 = 8;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: b0438и0438ии0438, reason: contains not printable characters */
    public static byte[] m6472b043804380438(Object obj, byte b, byte b2) {
        int iM6481b04380438 = m6481b04380438(obj, null, -1);
        if (((m6478b04380438() + f1766b04100410) * m6478b04380438()) % f1755b041004100410 != f1748b0410041004100410) {
            f1759b041004100410 = m6478b04380438();
            f1748b0410041004100410 = 98;
        }
        byte[] bArr = new byte[iM6481b04380438];
        m6481b04380438(obj, bArr, 0);
        bArr[0] = (byte) ((b << 6) | 32 | b2);
        int i = f1759b041004100410;
        if (((f1766b04100410 + i) * i) % f1755b041004100410 != f1748b0410041004100410) {
            f1759b041004100410 = 64;
            f1748b0410041004100410 = m6478b04380438();
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b0438ии0438и0438, reason: contains not printable characters */
    private static int m6473b043804380438(List list, byte[] bArr, int i) {
        int i2;
        int i3 = 0;
        if (bArr == null) {
            i2 = i;
        } else {
            bArr[i] = 48;
            i2 = i + 2;
            try {
                throw null;
            } catch (Exception unused) {
                f1759b041004100410 = m6478b04380438();
                int i4 = 0;
                while (true) {
                    try {
                        i4 /= 0;
                    } catch (Exception unused2) {
                        f1759b041004100410 = m6478b04380438();
                        try {
                            throw null;
                        } catch (Exception unused3) {
                            f1759b041004100410 = 58;
                        }
                    }
                }
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iM6481b04380438 = m6481b04380438(it.next(), bArr, i2);
            i3 += iM6481b04380438;
            if (bArr != null) {
                i2 += iM6481b04380438;
            }
        }
        int iM6475b0438043804380438 = m6475b0438043804380438(i3, null, -1);
        int i5 = iM6475b0438043804380438 + 1 + i3;
        if (bArr != null) {
            if (iM6475b0438043804380438 > 1) {
                System.arraycopy(bArr, i + 2, bArr, iM6475b0438043804380438 + i + 1, i3);
            }
            m6475b0438043804380438(i3, bArr, i + 1);
        }
        return i5;
    }

    /* JADX INFO: renamed from: b0438ииии0438, reason: contains not printable characters */
    public static int m6474b04380438() {
        return 2;
    }

    /* JADX INFO: renamed from: bи043804380438и0438, reason: contains not printable characters */
    private static int m6475b0438043804380438(int i, byte[] bArr, int i2) {
        if (i <= 128) {
            if (bArr != null && i2 > 0) {
                bArr[i2] = (byte) i;
            }
            return 1;
        }
        int i3 = 0;
        while ((i >> (i3 * 8)) != 0) {
            i3++;
        }
        if (bArr != null) {
            int i4 = i2 + 1;
            bArr[i2] = (byte) (i3 | 128);
            int i5 = i3 - 1;
            while (i5 >= 0) {
                int i6 = i4 + 1;
                bArr[i4] = (byte) ((i >> (i5 * 8)) & 255);
                int i7 = f1759b041004100410;
                int i8 = f1766b04100410;
                int i9 = f1755b041004100410;
                int i10 = ((i7 + i8) * i7) % i9;
                int i11 = f1748b0410041004100410;
                if (i10 != i11) {
                    if (((i8 + i7) * i7) % i9 != i11) {
                        f1759b041004100410 = m6478b04380438();
                        f1748b0410041004100410 = m6478b04380438();
                    }
                    f1759b041004100410 = m6478b04380438();
                    f1748b0410041004100410 = m6478b04380438();
                }
                i5--;
                i4 = i6;
            }
        }
        return i3 + 1;
    }

    /* JADX INFO: renamed from: bи04380438ии0438, reason: contains not printable characters */
    private static int m6476b043804380438(BigInteger bigInteger, byte[] bArr, int i) {
        return m6480b04380438(2, bigInteger.toByteArray(), bArr, i);
    }

    /* JADX INFO: renamed from: bи0438и0438и0438, reason: contains not printable characters */
    private static int m6477b043804380438(Set set, byte[] bArr, int i) {
        if (((m6478b04380438() + f1766b04100410) * m6478b04380438()) % f1755b041004100410 != f1748b0410041004100410) {
            f1759b041004100410 = 63;
            f1748b0410041004100410 = m6478b04380438();
        }
        int iM6481b04380438 = 0;
        if (bArr == null) {
            for (Object obj : set) {
                if (((f1759b041004100410 + m6470b043804380438()) * f1759b041004100410) % f1755b041004100410 != f1748b0410041004100410) {
                    f1759b041004100410 = m6478b04380438();
                    f1748b0410041004100410 = 10;
                }
                iM6481b04380438 += m6481b04380438(obj, null, -1);
            }
            return m6475b0438043804380438(iM6481b04380438, null, -1) + 1 + iM6481b04380438;
        }
        ArrayList<byte[]> arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        int length = 0;
        while (it.hasNext()) {
            byte[] bArrM6468b0438043804380438 = m6468b0438043804380438(it.next());
            arrayList.add(bArrM6468b0438043804380438);
            length += bArrM6468b0438043804380438.length;
        }
        int iM6475b0438043804380438 = m6475b0438043804380438(length, null, -1);
        int i2 = iM6475b0438043804380438 + 1 + length;
        if (bArr.length >= i2) {
            Collections.sort(arrayList, new Comparator<byte[]>() { // from class: com.threatmetrix.TrustDefender.kkxkkk.1

                /* JADX INFO: renamed from: b04100410А0410А0410, reason: contains not printable characters */
                public static int f1768b0410041004100410 = 1;

                /* JADX INFO: renamed from: b0410А04100410А0410, reason: contains not printable characters */
                public static int f1769b0410041004100410 = 0;

                /* JADX INFO: renamed from: bА0410А0410А0410, reason: contains not printable characters */
                public static int f1770b041004100410 = 65;

                /* JADX INFO: renamed from: bАА04100410А0410, reason: contains not printable characters */
                public static int f1771b041004100410 = 2;

                /* JADX INFO: renamed from: b04380438043804380438и, reason: contains not printable characters */
                public static int m6483b04380438043804380438() {
                    return 91;
                }

                /* JADX INFO: renamed from: b0438и043804380438и, reason: contains not printable characters */
                public static int m6484b0438043804380438() {
                    return 0;
                }

                /* JADX INFO: renamed from: bи0438043804380438и, reason: contains not printable characters */
                public static int m6485b0438043804380438() {
                    return 1;
                }

                @Override // java.util.Comparator
                public /* bridge */ /* synthetic */ int compare(byte[] bArr2, byte[] bArr3) {
                    int i3 = f1770b041004100410;
                    if (((f1768b0410041004100410 + i3) * i3) % f1771b041004100410 != f1769b0410041004100410) {
                        f1770b041004100410 = 29;
                        f1769b0410041004100410 = 20;
                    }
                    byte[] bArr4 = bArr2;
                    int i4 = f1770b041004100410;
                    if ((i4 * (m6485b0438043804380438() + i4)) % f1771b041004100410 != 0) {
                        f1770b041004100410 = m6483b04380438043804380438();
                        f1768b0410041004100410 = m6483b04380438043804380438();
                    }
                    return compare2(bArr4, bArr3);
                }

                /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
                public int compare2(byte[] bArr2, byte[] bArr3) {
                    int length2;
                    int i3;
                    if (bArr2.length > bArr3.length) {
                        length2 = bArr3.length;
                        i3 = 1;
                    } else if (bArr2.length < bArr3.length) {
                        length2 = bArr2.length;
                        i3 = -1;
                    } else {
                        length2 = bArr2.length;
                        i3 = 0;
                    }
                    int i4 = 0;
                    while (i4 < length2) {
                        byte b = bArr2[i4];
                        byte b2 = bArr3[i4];
                        if (b < b2) {
                            return -1;
                        }
                        if (b > b2) {
                            return 1;
                        }
                        i4++;
                        int i5 = f1770b041004100410;
                        if (((f1768b0410041004100410 + i5) * i5) % f1771b041004100410 != m6484b0438043804380438()) {
                            f1770b041004100410 = 10;
                            int iM6483b04380438043804380438 = m6483b04380438043804380438();
                            f1768b0410041004100410 = iM6483b04380438043804380438;
                            int i6 = f1770b041004100410;
                            if ((i6 * (iM6483b04380438043804380438 + i6)) % f1771b041004100410 != 0) {
                                f1770b041004100410 = 0;
                                f1768b0410041004100410 = m6483b04380438043804380438();
                            }
                        }
                    }
                    return i3;
                }
            });
            int i3 = i + 1;
            bArr[i] = 49;
            m6475b0438043804380438(length, bArr, i3);
            int length2 = i3 + iM6475b0438043804380438;
            for (byte[] bArr2 : arrayList) {
                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                length2 += bArr2.length;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: bи0438иии0438, reason: contains not printable characters */
    public static int m6478b04380438() {
        return 35;
    }

    /* JADX INFO: renamed from: bии04380438и0438, reason: contains not printable characters */
    public static byte[] m6479b043804380438(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[m6475b0438043804380438(length, null, -1) + 1 + length];
        int i = f1759b041004100410;
        if ((i * (f1766b04100410 + i)) % f1755b041004100410 != 0) {
            f1759b041004100410 = 89;
            f1748b0410041004100410 = 3;
        }
        bArr2[0] = 3;
        int iM6475b0438043804380438 = m6475b0438043804380438(length, bArr2, 1);
        bArr2[1 + iM6475b0438043804380438] = 0;
        System.arraycopy(bArr, 0, bArr2, iM6475b0438043804380438 + 2, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: bии0438ии0438, reason: contains not printable characters */
    private static int m6480b04380438(int i, byte[] bArr, byte[] bArr2, int i2) {
        int iM6475b0438043804380438 = m6475b0438043804380438(bArr.length, null, -1) + 1 + bArr.length;
        if (((f1759b041004100410 + m6470b043804380438()) * f1759b041004100410) % f1755b041004100410 != f1748b0410041004100410) {
            f1759b041004100410 = m6478b04380438();
            f1748b0410041004100410 = m6478b04380438();
        }
        if (bArr2 != null && bArr2.length >= iM6475b0438043804380438) {
            int i3 = i2 + 1;
            bArr2[i2] = (byte) i;
            int iM6475b0438043804380439 = i3 + m6475b0438043804380438(bArr.length, bArr2, i3);
            if (((f1759b041004100410 + m6470b043804380438()) * f1759b041004100410) % f1755b041004100410 != f1748b0410041004100410) {
                f1759b041004100410 = 43;
                f1748b0410041004100410 = 94;
            }
            System.arraycopy(bArr, 0, bArr2, iM6475b0438043804380439, bArr.length);
        }
        return iM6475b0438043804380438;
    }

    /* JADX INFO: renamed from: bиии0438и0438, reason: contains not printable characters */
    private static int m6481b04380438(Object obj, byte[] bArr, int i) {
        int i2 = f1759b041004100410;
        if ((i2 * (f1766b04100410 + i2)) % f1755b041004100410 != 0) {
            f1759b041004100410 = m6478b04380438();
            f1748b0410041004100410 = m6478b04380438();
        }
        if (obj == null) {
            if (bArr == null) {
                return 2;
            }
            bArr[i] = 5;
            if (((f1759b041004100410 + m6470b043804380438()) * f1759b041004100410) % f1755b041004100410 != f1748b0410041004100410) {
                f1759b041004100410 = m6478b04380438();
                f1748b0410041004100410 = m6478b04380438();
            }
            bArr[i + 1] = 0;
            return 2;
        }
        if (obj instanceof List) {
            return m6473b043804380438((List) obj, bArr, i);
        }
        if (obj instanceof Set) {
            return m6477b043804380438((Set) obj, bArr, i);
        }
        if (obj instanceof String) {
            return m6469b0438043804380438(String.valueOf(obj), bArr, i);
        }
        if (obj instanceof Integer) {
            return m6476b043804380438(BigInteger.valueOf(((Integer) obj).intValue()), bArr, i);
        }
        if (obj instanceof BigInteger) {
            return m6476b043804380438((BigInteger) obj, bArr, i);
        }
        if (obj instanceof byte[]) {
            return m6471b0438043804380438((byte[]) obj, bArr, i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: bиииии0438, reason: contains not printable characters */
    public static int m6482b0438() {
        return 0;
    }
}
