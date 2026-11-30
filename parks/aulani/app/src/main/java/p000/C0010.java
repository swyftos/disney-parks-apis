package p000;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάράρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0010 extends Thread {

    /* JADX INFO: renamed from: ѝ045D045Dѝѝ045D045D, reason: contains not printable characters */
    public static int f73045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝ045D045D, reason: contains not printable characters */
    public static int f74045D045D045D045D = 0;

    /* JADX INFO: renamed from: ѝ045Dѝѝѝ045D045D, reason: contains not printable characters */
    public static int f75045D045D045D = 19;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝ045D045D, reason: contains not printable characters */
    public static int f76045D045D045D = 1;

    /* JADX INFO: renamed from: ѪѪѪ046A046A046AѪ, reason: contains not printable characters */
    private static final int f77046A046A046A = 38493;

    /* JADX INFO: renamed from: Ѫ046A046A046A046A046AѪ, reason: contains not printable characters */
    private int f78046A046A046A046A046A;

    /* JADX INFO: renamed from: Ѫ046AѪ046A046A046AѪ, reason: contains not printable characters */
    private final C0035 f79046A046A046A046A;

    /* JADX INFO: renamed from: ѪѪ046A046A046A046AѪ, reason: contains not printable characters */
    private final int[] f80046A046A046A046A;

    public C0010(C0035 c0035, int[] iArr, int i) {
        this.f79046A046A046A046A = c0035;
        this.f80046A046A046A046A = iArr;
        this.f78046A046A046A046A046A = i;
    }

    /* JADX INFO: renamed from: Ѕ04050405Ѕ040504050405, reason: contains not printable characters */
    private void m10704050405040504050405(Set<Integer> set) {
        HashSet hashSet = new HashSet();
        for (Integer num : set) {
            int iIntValue = num.intValue() ^ 65535;
            for (int i = 32000; i <= 32011; i++) {
                if (iIntValue == i) {
                    int i2 = f75045D045D045D;
                    int i3 = f76045D045D045D;
                    int i4 = f73045D045D045D045D;
                    int i5 = ((i2 + i3) * i2) % i4;
                    int i6 = f74045D045D045D045D;
                    if ((i2 * (i3 + i2)) % i4 != 0) {
                        f75045D045D045D = 25;
                        f74045D045D045D045D = m114045D045D045D();
                    }
                    if (i5 != i6) {
                        f75045D045D045D = 84;
                        f74045D045D045D045D = 68;
                    }
                    hashSet.add(num);
                }
            }
            for (int i7 = 50010; i7 <= 50060; i7++) {
                if (iIntValue == i7) {
                    hashSet.add(num);
                }
            }
        }
        if (hashSet.size() == 63 || hashSet.size() == 126) {
            set.removeAll(hashSet);
        }
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ0405040504050405, reason: contains not printable characters */
    private boolean m10804050405040504050405(int i) throws Exception {
        try {
            Socket socket = new Socket();
            try {
                try {
                    Class.forName(C0441.m1559040F040F040F("7-E/v60>r\u00176),%7", (char) (C0419.m1520046D046D046D() ^ 402053481), (char) (C0419.m1520046D046D046D() ^ 402053595))).getMethod(C0441.m1557040F040F040F040F("7?E<", (char) (C0420.m1522046D046D() ^ 831682996), (char) (C0420.m1522046D046D() ^ 831682847), (char) (C0418.m1516046D046D046D() ^ 1672317492)), Class.forName(C0441.m1559040F040F040F("w4]ja^3-!t\u0011%[a\u0018B+!\u0007u?\u0017", (char) (C0421.m1523046D046D046D046D() ^ (-2116079844)), (char) (C0420.m1522046D046D() ^ 831682824)))).invoke(socket, new InetSocketAddress(InetAddress.getLocalHost(), i));
                    try {
                        Class.forName(C0441.m1557040F040F040F040F("$bB\u0003`P\u001cO7\u0017HQ=*F", (char) (C0418.m1516046D046D046D() ^ 1672317453), (char) (C0420.m1522046D046D() ^ 831682933), (char) (C0418.m1516046D046D046D() ^ 1672317495))).getMethod(C0441.m1557040F040F040F040F("\u0005\r\u000f\u0012\u0003", (char) (C0421.m1523046D046D046D046D() ^ (-2116079814)), (char) (C0420.m1522046D046D() ^ 831683007), (char) (C0418.m1516046D046D046D() ^ 1672317493)), new Class[0]).invoke(socket, new Object[0]);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        try {
                            Class.forName(C0441.m1557040F040F040F040F("h^r\\(g]k$HcV]Vd", (char) (C0418.m1516046D046D046D() ^ 1672317561), (char) (C0418.m1516046D046D046D() ^ 1672317694), (char) (C0419.m1520046D046D046D() ^ 402053594))).getMethod(C0441.m1559040F040F040F("$,.1\"", (char) (C0420.m1522046D046D() ^ 831683006), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), new Class[0]).invoke(socket, new Object[0]);
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e4) {
            String message = e4.getMessage();
            int i2 = f75045D045D045D;
            if (((f76045D045D045D + i2) * i2) % f73045D045D045D045D != f74045D045D045D045D) {
                f75045D045D045D = 56;
                f74045D045D045D045D = m114045D045D045D();
            }
            if (message.contains(C0441.m1559040F040F040F("tR\u0012\u0004*N", (char) (C0421.m1523046D046D046D046D() ^ (-2116079697)), (char) (C0420.m1522046D046D() ^ 831682821)))) {
                return true;
            }
        } catch (Exception e5) {
            throw e5;
        }
        return false;
    }

    /* JADX INFO: renamed from: Ѕ0405ЅЅ040504050405, reason: contains not printable characters */
    private void m1090405040504050405(int i, boolean z) throws Exception {
        boolean zBooleanValue;
        int i2 = i ^ 65535;
        try {
            try {
                if (((Boolean) Class.forName(C0441.m1557040F040F040F040F("ɒɉɅɄɒɋɌɉɌɡȾɘȼɀȿ1ȱȰȯɃȭɁȫ", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0419.m1520046D046D046D() ^ 402053409), (char) (C0420.m1522046D046D() ^ 831682818))).getDeclaredMethod(C0441.m1557040F040F040F040F("ʋ2504ʆ-0+/),'+%(#'!$\u001f#", (char) (C0419.m1520046D046D046D() ^ 402053453), (char) (C0421.m1523046D046D046D046D() ^ (-2116079679)), (char) (C0418.m1516046D046D046D() ^ 1672317494)), Integer.TYPE).invoke(this, Integer.valueOf(i2))).booleanValue()) {
                    if (z) {
                        zBooleanValue = m116047D(i2);
                    } else {
                        try {
                            zBooleanValue = ((Boolean) Class.forName(C0441.m1557040F040F040F040F("ҰЖ։ӷټפݜۈ¡ȥŹ̂ɝϐ͆<\u05feլۢ٥߆݉ĩ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079658)), (char) (C0418.m1516046D046D046D() ^ 1672317606), (char) (C0420.m1522046D046D() ^ 831682823))).getDeclaredMethod(C0441.m1559040F040F040F("ҟSX\\jҤҥҦҧҨ", (char) (C0419.m1520046D046D046D() ^ 402053625), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), Integer.TYPE).invoke(this, Integer.valueOf(i2))).booleanValue();
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    }
                    if (zBooleanValue) {
                        this.f78046A046A046A046A046A |= 133;
                        C0035 c0035 = this.f79046A046A046A046A;
                        int i3 = f75045D045D045D;
                        if (((f76045D045D045D + i3) * i3) % f73045D045D045D045D != m113045D045D045D045D()) {
                            f75045D045D045D = m114045D045D045D();
                            f74045D045D045D045D = m114045D045D045D();
                        }
                        c0035.m3480405040504050405(EnumC0049.f313046A046A).m1880405040504050405(EnumC0001.f2046A046A046A, Integer.valueOf(i2));
                    }
                    int i4 = f75045D045D045D;
                    if (((f76045D045D045D + i4) * i4) % f73045D045D045D045D != f74045D045D045D045D) {
                        f75045D045D045D = 33;
                        f74045D045D045D045D = m114045D045D045D();
                    }
                }
                this.f78046A046A046A046A046A |= 2;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Exception e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: ЅЅ04050405040504050405, reason: contains not printable characters */
    private void m11004050405040504050405(Set<Integer> set, String str) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return;
                    }
                    if (!line.trim().startsWith(C0441.m1559040F040F040F("NF", (char) (C0418.m1516046D046D046D() ^ 1672317525), (char) (C0419.m1520046D046D046D() ^ 402053599)))) {
                        if (line.trim().length() == 0) {
                            int i = f75045D045D045D;
                            if (((f76045D045D045D + i) * i) % f73045D045D045D045D != m113045D045D045D045D()) {
                                f75045D045D045D = m114045D045D045D();
                                f74045D045D045D045D = m114045D045D045D();
                            }
                        } else {
                            String[] strArrSplit = line.trim().split(C0441.m1559040F040F040F("Ld\u001d", (char) (C0418.m1516046D046D046D() ^ 1672317584), (char) (C0419.m1520046D046D046D() ^ 402053586)));
                            if (strArrSplit.length > 1) {
                                String[] strArrSplit2 = strArrSplit[1].split(C0441.m1559040F040F040F("\u0003", (char) (C0418.m1516046D046D046D() ^ 1672317564), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
                                if (strArrSplit2.length == 2) {
                                    String[] strArrSplit3 = strArrSplit[2].split(C0441.m1559040F040F040F("j", (char) (C0418.m1516046D046D046D() ^ 1672317563), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
                                    try {
                                        if (Integer.parseInt(strArrSplit3[0], 16) == 0 && Integer.parseInt(strArrSplit3[1], 16) == 0) {
                                            String str2 = strArrSplit2[0];
                                            int length = str2.length() / 2;
                                            byte[] bArr = new byte[length];
                                            for (int i2 = 0; i2 < str2.length(); i2 += 2) {
                                                bArr[i2 / 2] = (byte) ((Character.digit(str2.charAt(i2), 16) << 4) + Character.digit(str2.charAt(i2 + 1), 16));
                                            }
                                            if (length == 4) {
                                                for (int i3 = 0; i3 < length / 2; i3++) {
                                                    byte b = bArr[i3];
                                                    int i4 = (length - i3) - 1;
                                                    bArr[i3] = bArr[i4];
                                                    bArr[i4] = b;
                                                }
                                            }
                                            try {
                                                if (((InetAddress) Class.forName(C0441.m1559040F040F040F("[QiS#b\\j'Ai_q=cbSEVU", (char) (C0421.m1523046D046D046D046D() ^ (-2116079701)), (char) (C0419.m1520046D046D046D() ^ 402053595))).getMethod(C0441.m1559040F040F040F("YXh7o8\\]l`op", (char) (C0419.m1520046D046D046D() ^ 402053396), (char) (C0420.m1522046D046D() ^ 831682825)), Class.forName(C0441.m1557040F040F040F040F(")\u000f", (char) (C0419.m1520046D046D046D() ^ 402053486), (char) (C0419.m1520046D046D046D() ^ 402053536), (char) (C0420.m1522046D046D() ^ 831682818)))).invoke(null, bArr)).isAnyLocalAddress()) {
                                                    int i5 = f75045D045D045D;
                                                    if ((i5 * (f76045D045D045D + i5)) % f73045D045D045D045D != 0) {
                                                        f75045D045D045D = m114045D045D045D();
                                                        f74045D045D045D045D = m114045D045D045D();
                                                    }
                                                    set.add(Integer.valueOf(Integer.parseInt(strArrSplit2[1], 16) ^ 65535));
                                                }
                                            } catch (InvocationTargetException e) {
                                                throw e.getCause();
                                            }
                                        }
                                    } catch (NumberFormatException unused) {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405Ѕ040504050405, reason: contains not printable characters */
    private void m1110405040504050405() throws Exception {
        HashSet hashSet = new HashSet();
        m10704050405040504050405(hashSet);
        int i = f75045D045D045D;
        if (((f76045D045D045D + i) * i) % f73045D045D045D045D != f74045D045D045D045D) {
            f75045D045D045D = m114045D045D045D();
            f74045D045D045D045D = 11;
        }
        if (this.f80046A046A046A046A != null) {
            Iterator<Integer> it = hashSet.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iM114045D045D045D = m114045D045D045D();
                if ((iM114045D045D045D * (f76045D045D045D + iM114045D045D045D)) % f73045D045D045D045D != 0) {
                    f75045D045D045D = 89;
                    f74045D045D045D045D = 64;
                }
                for (int i2 : this.f80046A046A046A046A) {
                    if (next.intValue() == i2) {
                        it.remove();
                        break;
                    }
                }
            }
        }
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("ѢљљјѢћѠѝѬҁѢѼќѠѣYѡѠѣѷѝѱџ", (char) (C0418.m1516046D046D046D() ^ 1672317585), (char) (C0418.m1516046D046D046D() ^ 1672317493))).getDeclaredMethod(C0441.m1557040F040F040F040F("͆nqlṕ̀hkfjdgbf`c^b", (char) (C0420.m1522046D046D() ^ 831682844), (char) (C0421.m1523046D046D046D046D() ^ (-2116079738)), (char) (C0420.m1522046D046D() ^ 831682818)), Integer.TYPE, Boolean.TYPE).invoke(this, Integer.valueOf(f77046A046A046A), false);
                try {
                    Class.forName(C0441.m1559040F040F040F("ϲϫϩϪϺϵϸϷϼГϲЎϴϺϻrϱϲϳЉϵЋϷ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079856)), (char) (C0418.m1516046D046D046D() ^ 1672317494))).getDeclaredMethod(C0441.m1559040F040F040F("ӥ\u0013\u0018\u0015\u001bӪӫ\u0019\u001e\u001b!\u001d\"\u001f%!&#)", (char) (C0421.m1523046D046D046D046D() ^ (-2116079675)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), Integer.TYPE, Boolean.TYPE).invoke(this, Integer.valueOf(f77046A046A046A), true);
                    Iterator<Integer> it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        try {
                            Class.forName(C0441.m1559040F040F040F("̛̤̌̈̇̎̏̌̏́̕̕˿̃̂u˴˳˲̆˰̄ˮ", (char) (C0420.m1522046D046D() ^ 831682900), (char) (C0418.m1516046D046D046D() ^ 1672317495))).getDeclaredMethod(C0441.m1557040F040F040F040F("В>C@FЗИDIFLHMJPLQNT", (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0418.m1516046D046D046D() ^ 1672317462), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), Integer.TYPE, Boolean.TYPE).invoke(this, Integer.valueOf(it2.next().intValue()), true);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    }
                    this.f78046A046A046A046A046A |= 2;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    /* JADX INFO: renamed from: ѝ045D045D045Dѝ045D045D, reason: contains not printable characters */
    public static int m112045D045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝ045D045Dѝ045D045D, reason: contains not printable characters */
    public static int m113045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝ045D045D, reason: contains not printable characters */
    public static int m114045D045D045D() {
        return 5;
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽѽѽѽ, reason: contains not printable characters */
    private boolean m115047D(int i) throws Throwable {
        try {
            Socket socket = new Socket(InetAddress.getLocalHost(), i);
            try {
                socket.setSoTimeout(10);
                byte[] bArr = new byte[6144];
                try {
                    OutputStream outputStream = (OutputStream) Class.forName(C0441.m1557040F040F040F040F("!NI\u0019I.7\u0015\u001dN\u0005\u001bOQk", (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0419.m1520046D046D046D() ^ 402053543), (char) (C0418.m1516046D046D046D() ^ 1672317495))).getMethod(C0441.m1557040F040F040F040F("\u001cO}\u0011Xo+Edz<s\u0006\u001ac", (char) (C0420.m1522046D046D() ^ 831682995), (char) (C0419.m1520046D046D046D() ^ 402053377), (char) (C0420.m1522046D046D() ^ 831682823)), new Class[0]).invoke(socket, new Object[0]);
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream) Class.forName(C0441.m1559040F040F040F("\u0010\u0006\u001a\u0004O\u000f\u0005\u0013Ko\u000b}\u0005}\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079620)), (char) (C0419.m1520046D046D046D() ^ 402053596))).getMethod(C0441.m1559040F040F040F("\u0017\u0014\"u\u001a\u001b\u001f\u001dz\u001b\u0018\n\u0005\u0010", (char) (C0421.m1523046D046D046D046D() ^ (-2116079755)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), new Class[0]).invoke(socket, new Object[0]));
                        outputStream.write(C0441.m1559040F040F040F("e\u000bH8\u0018p\u000fd3\bs'urkJO]B\u0007Q\u0006 \u00033Xy\u000fz5Ln5\u0017AyW8\u001dz2'ix\u000f{U'TL<;wGgZnF}{\u00199\r?l#Lbv|\u00102U+;n\u0001(JqS\u001b6PMa[\u0005,1tS\u0015t\u0003q^AXcF\u001d)zT\u00150\u001c\u0006z;7\r\u0013H_X\u0011=\t{W }h\"@Tp\b:&\u0014F\u0013\u000e\u0014Q\u0007\u001e_@na)-]eK\u000eh[l\n\f&Tc \\3\td", (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0419.m1520046D046D046D() ^ 402053587)).getBytes());
                        outputStream.flush();
                        boolean zContains = new String(bArr, 0, bufferedInputStream.read(bArr)).contains(C0441.m1559040F040F040F("\u0018;,6$((,$[\u000b,(,&\u0019$ &", (char) (C0420.m1522046D046D() ^ 831682878), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
                        try {
                            try {
                                Class.forName(C0441.m1559040F040F040F("H>V@\bGAO\u0004(G:=6H", (char) (C0421.m1523046D046D046D046D() ^ (-2116079752)), (char) (C0420.m1522046D046D() ^ 831682817))).getMethod(C0441.m1557040F040F040F040F("izT'.", (char) (C0419.m1520046D046D046D() ^ 402053408), (char) (C0421.m1523046D046D046D046D() ^ (-2116079775)), (char) (C0418.m1516046D046D046D() ^ 1672317489)), new Class[0]).invoke(socket, new Object[0]);
                                return zContains;
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } catch (Exception unused) {
                            return zContains;
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        try {
                            Class.forName(C0441.m1559040F040F040F("\\TjV$e]m(Nk`idt", (char) (C0419.m1520046D046D046D() ^ 402053419), (char) (C0418.m1516046D046D046D() ^ 1672317494))).getMethod(C0441.m1557040F040F040F040F(">\u00043T<", (char) (C0418.m1516046D046D046D() ^ 1672317677), (char) (C0421.m1523046D046D046D046D() ^ (-2116079705)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), new Class[0]).invoke(socket, new Object[0]);
                            int i2 = f75045D045D045D;
                            if ((i2 * (f76045D045D045D + i2)) % f73045D045D045D045D != 0) {
                                f75045D045D045D = 35;
                                f74045D045D045D045D = 37;
                            }
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0140  */
    /* JADX INFO: renamed from: ѽѽ047Dѽѽѽѽ, reason: contains not printable characters */
    private boolean m116047D(int i) throws Exception {
        boolean z;
        try {
            Socket socket = new Socket(InetAddress.getLocalHost(), i);
            try {
                socket.setTcpNoDelay(true);
                try {
                    PrintStream printStream = new PrintStream((OutputStream) Class.forName(C0441.m1557040F040F040F040F("9/C-x8.<t\u00194'.'5", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0421.m1523046D046D046D046D() ^ (-2116079797)), (char) (C0420.m1522046D046D() ^ 831682818))).getMethod(C0441.m1557040F040F040F040F("}Jd\u001aK\u0015\f\u001cu_KDB\t0", (char) (C0418.m1516046D046D046D() ^ 1672317660), (char) (C0418.m1516046D046D046D() ^ 1672317639), (char) (C0420.m1522046D046D() ^ 831682822)), new Class[0]).invoke(socket, new Object[0]));
                    printStream.write(0);
                    printStream.print(C0441.m1559040F040F040F("Ynnc)'", (char) (C0421.m1523046D046D046D046D() ^ (-2116079694)), (char) (831682818 ^ C0420.m1522046D046D())));
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream) Class.forName(C0441.m1559040F040F040F("5+?)t4*8p\u00150#*#1", (char) (C0419.m1520046D046D046D() ^ 402053487), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("EBP$HIMK)IF83>", (char) (C0418.m1516046D046D046D() ^ 1672317675), (char) (C0418.m1516046D046D046D() ^ 1672317488)), new Class[0]).invoke(socket, new Object[0]));
                        byte[] bArr = new byte[2048];
                        socket.setSoTimeout(10);
                        if (bufferedInputStream.read(bArr) > 0 && new String(bArr).startsWith(C0441.m1559040F040F040F("\u001bh}\u0016:~I6Sy\u0011)o|^lK\u000f\u0006x;\u0004#\u0011TD\"\u0012&s`<&i\u001dh>\u0016|\u001f\rW&\u0006", (char) (C0421.m1523046D046D046D046D() ^ (-2116079763)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))))) {
                            printStream.print(C0441.m1559040F040F040F("H[YL#COO]gZ[`])8GFEDCBA@ONMLKJIHW3/", (char) (C0419.m1520046D046D046D() ^ 402053539), (char) (C0420.m1522046D046D() ^ 831682816)));
                            z = bufferedInputStream.read(bArr) > 0 && new String(bArr).startsWith(C0441.m1559040F040F040F("sp", (char) (C0418.m1516046D046D046D() ^ 1672317551), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
                        }
                        try {
                            try {
                                Class.forName(C0441.m1557040F040F040F040F("( 6\"o1)9s\u001a7,50@", (char) (C0419.m1520046D046D046D() ^ 402053405), (char) (C0421.m1523046D046D046D046D() ^ (-2116079825)), (char) (1672317488 ^ C0418.m1516046D046D046D()))).getMethod(C0441.m1559040F040F040F("&005,", (char) (C0420.m1522046D046D() ^ 831682877), (char) (C0419.m1520046D046D046D() ^ 402053595)), new Class[0]).invoke(socket, new Object[0]);
                                int iM114045D045D045D = m114045D045D045D();
                                if ((iM114045D045D045D * (m112045D045D045D045D045D() + iM114045D045D045D)) % f73045D045D045D045D != 0) {
                                    f75045D045D045D = m114045D045D045D();
                                    f74045D045D045D045D = 80;
                                }
                                return z;
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } catch (IOException unused) {
                            return z;
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        try {
                            Class.forName(C0441.m1559040F040F040F("\u000b\u0001\u0015~J\n\u007f\u000eFj\u0006x\u007fx\u0007", (char) (C0421.m1523046D046D046D046D() ^ (-2116079761)), (char) (1672317488 ^ C0418.m1516046D046D046D()))).getMethod(C0441.m1559040F040F040F("+358)", (char) (C0420.m1522046D046D() ^ 831682872), (char) (831682816 ^ C0420.m1522046D046D())), new Class[0]).invoke(socket, new Object[0]);
                        } catch (InvocationTargetException e5) {
                            throw e5.getCause();
                        }
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException unused2) {
            return false;
        } catch (Exception e6) {
            throw e6;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Exception {
        try {
            Class.forName(C0441.m1559040F040F040F("˽ˮɚл֏զ۽ėêӉТ֠ՐӤǆiŚ˩ʢÇ̵߲ѻ", (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0419.m1520046D046D046D() ^ 402053587))).getDeclaredMethod(C0441.m1559040F040F040F("͛͜\u0004\u0007\u0002\u0006͖~\u0002|\u0001z}x|vytx", (char) (C0421.m1523046D046D046D046D() ^ (-2116079732)), (char) (C0419.m1520046D046D046D() ^ 402053596)), new Class[0]).invoke(this, new Object[0]);
            int i = f75045D045D045D;
            if ((i * (f76045D045D045D + i)) % f73045D045D045D045D != 0) {
                f75045D045D045D = 36;
                int iM114045D045D045D = m114045D045D045D();
                int i2 = f75045D045D045D;
                if (((f76045D045D045D + i2) * i2) % f73045D045D045D045D != f74045D045D045D045D) {
                    f75045D045D045D = 17;
                    f74045D045D045D045D = 69;
                }
                f76045D045D045D = iM114045D045D045D;
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: ЅЅЅ0405040504050405, reason: contains not printable characters */
    public int m1170405040504050405() {
        return this.f78046A046A046A046A046A;
    }
}
