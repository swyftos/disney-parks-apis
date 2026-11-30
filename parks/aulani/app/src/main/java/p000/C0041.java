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

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράράρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0041 extends Thread {

    /* JADX INFO: renamed from: ѝ045D045Dѝ045D045D045D, reason: contains not printable characters */
    public static int f266045D045D045D045D045D = 3;

    /* JADX INFO: renamed from: ѝ045Dѝ045D045D045D045D, reason: contains not printable characters */
    public static int f267045D045D045D045D045D = 1;

    /* JADX INFO: renamed from: ѝѝ045Dѝ045D045D045D, reason: contains not printable characters */
    public static int f268045D045D045D045D = 2;

    /* JADX INFO: renamed from: ѝѝѝ045D045D045D045D, reason: contains not printable characters */
    public static int f269045D045D045D045D = 0;

    /* JADX INFO: renamed from: ѪѪѪѪѪѪ046A, reason: contains not printable characters */
    private static final int f270046A = 38493;

    /* JADX INFO: renamed from: Ѫ046A046AѪѪѪ046A, reason: contains not printable characters */
    private final C0027 f271046A046A046A;

    /* JADX INFO: renamed from: Ѫ046AѪѪѪѪ046A, reason: contains not printable characters */
    private final C0035 f272046A046A;

    /* JADX INFO: renamed from: ѪѪ046AѪѪѪ046A, reason: contains not printable characters */
    private final int[] f273046A046A;

    /* JADX INFO: renamed from: ѪѪѪ046AѪѪ046A, reason: contains not printable characters */
    private int f274046A046A;

    public C0041(C0035 c0035, int[] iArr, int i, C0027 c0027) {
        this.f272046A046A = c0035;
        this.f273046A046A = iArr;
        this.f274046A046A = i;
        this.f271046A046A046A = c0027;
    }

    /* JADX INFO: renamed from: ѝ045Dѝѝ045D045D045D, reason: contains not printable characters */
    public static int m374045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝѝ045D045D045D045D045D, reason: contains not printable characters */
    public static int m375045D045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝѝѝѝ045D045D045D, reason: contains not printable characters */
    public static int m376045D045D045D() {
        return 66;
    }

    /* JADX INFO: renamed from: ѽ047D047D047Dѽѽѽ, reason: contains not printable characters */
    private boolean m377047D047D047D(int i) throws Throwable {
        try {
            Socket socket = new Socket();
            try {
                try {
                    Class.forName(C0441.m1557040F040F040F040F("\u0001VJ\u0010Kj<*.2-{rK5", (char) (C0419.m1520046D046D046D() ^ 402053427), (char) (C0418.m1516046D046D046D() ^ 1672317526), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).getMethod(C0441.m1559040F040F040F("\u001c\"&\u001b", (char) (C0418.m1516046D046D046D() ^ 1672317681), (char) (C0420.m1522046D046D() ^ 831682823)), Class.forName(C0441.m1559040F040F040F("5+?)t4*8p\u00150#*#1|\u001f\u001e+\u001d*)", (char) (C0421.m1523046D046D046D046D() ^ (-2116079745)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))))).invoke(socket, new InetSocketAddress(InetAddress.getLocalHost(), i));
                    try {
                        Class.forName(C0441.m1559040F040F040F("jbxd2sk{6\\ynwr\u0003", (char) (C0418.m1516046D046D046D() ^ 1672317515), (char) (C0419.m1520046D046D046D() ^ 402053597))).getMethod(C0441.m1559040F040F040F("\u007f0a\u000e\b", (char) (C0418.m1516046D046D046D() ^ 1672317636), (char) (C0418.m1516046D046D046D() ^ 1672317500)), new Class[0]).invoke(socket, new Object[0]);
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
                            Class.forName(C0441.m1557040F040F040F040F("^ThR\u001e]Sa\u001a>YLSLZ", (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0419.m1520046D046D046D() ^ 402053506), (char) (C0419.m1520046D046D046D() ^ 402053593))).getMethod(C0441.m1557040F040F040F040F("z`6\u0018j", (char) (C0420.m1522046D046D() ^ 831682995), (char) (C0418.m1516046D046D046D() ^ 1672317634), (char) (C0419.m1520046D046D046D() ^ 402053598)), new Class[0]).invoke(socket, new Object[0]);
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        int i2 = f266045D045D045D045D045D;
                        if ((i2 * (f267045D045D045D045D045D + i2)) % f268045D045D045D045D != 0) {
                            f266045D045D045D045D045D = 65;
                            f269045D045D045D045D = m376045D045D045D();
                        }
                    }
                    throw th2;
                }
            }
        } catch (IOException e4) {
            String message = e4.getMessage();
            char cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053445);
            char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831683031);
            int iM1516046D046D046D = C0418.m1516046D046D046D();
            int i3 = f266045D045D045D045D045D;
            if (((f267045D045D045D045D045D + i3) * i3) % f268045D045D045D045D != f269045D045D045D045D) {
                f266045D045D045D045D045D = m376045D045D045D();
                f269045D045D045D045D = m376045D045D045D();
            }
            if (message.contains(C0441.m1557040F040F040F040F("+&\u0010*Wg", cM1520046D046D046D, cM1522046D046D, (char) (iM1516046D046D046D ^ 1672317489)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ѽ047D047Dѽѽѽѽ, reason: contains not printable characters */
    private void m378047D047D(int i, boolean z) throws Exception {
        boolean zBooleanValue;
        int i2 = i ^ 65535;
        try {
            if (((Boolean) Class.forName(C0441.m1557040F040F040F040F("հթէըոճնյպ֑հ\u058cղոչsկօձևճ։յ", (char) (C0419.m1520046D046D046D() ^ 402053418), (char) (C0421.m1523046D046D046D046D() ^ (-2116079641)), (char) (C0420.m1522046D046D() ^ 831682816))).getDeclaredMethod(C0441.m1559040F040F040F("ە\u000e\u0013\u0017%\u0012\u0017\u001b)\u0016\u001b\u001f-ۣۢۤ", (char) (C0418.m1516046D046D046D() ^ 1672317692), (char) (C0419.m1520046D046D046D() ^ 402053586)), Integer.TYPE).invoke(this, Integer.valueOf(i2))).booleanValue()) {
                if (z) {
                    zBooleanValue = m381047D047D(i2);
                    int i3 = f266045D045D045D045D045D;
                    if (((f267045D045D045D045D045D + i3) * i3) % f268045D045D045D045D != f269045D045D045D045D) {
                        f266045D045D045D045D045D = m376045D045D045D();
                        f269045D045D045D045D = m376045D045D045D();
                    }
                } else {
                    try {
                        zBooleanValue = ((Boolean) Class.forName(C0441.m1557040F040F040F040F("Π̽˛ʀȸǗźÝ\u008a߆݅܅ړ\u05fd֞,ӠҚЦϠ̴ˮɺ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079816)), (char) (C0420.m1522046D046D() ^ 831682917), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).getDeclaredMethod(C0441.m1559040F040F040F("ԭbgkyԲԳhmq\u007fԸԹ", (char) (C0419.m1520046D046D046D() ^ 402053483), (char) (C0419.m1520046D046D046D() ^ 402053594)), Integer.TYPE).invoke(this, Integer.valueOf(i2))).booleanValue();
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                if (zBooleanValue) {
                    this.f274046A046A |= 133;
                    this.f272046A046A.m3480405040504050405(EnumC0049.f313046A046A).m1880405040504050405(EnumC0001.f2046A046A046A, Integer.valueOf(i2));
                    int i4 = f266045D045D045D045D045D;
                    if (((f267045D045D045D045D045D + i4) * i4) % f268045D045D045D045D != f269045D045D045D045D) {
                        f266045D045D045D045D045D = 53;
                        f269045D045D045D045D = 28;
                    }
                    this.f271046A046A046A.m3020414(C0441.m1559040F040F040F("\"MC=9vI:FI7Co?@2?08,-f**8(%5%#", (char) (C0418.m1516046D046D046D() ^ 1672317456), (char) (C0420.m1522046D046D() ^ 831682823)));
                }
            }
            this.f274046A046A |= 2;
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: ѽ047Dѽ047Dѽѽѽ, reason: contains not printable characters */
    private void m379047D047D(Set<Integer> set) {
        HashSet hashSet = new HashSet();
        for (Integer num : set) {
            int i = f266045D045D045D045D045D;
            if (((f267045D045D045D045D045D + i) * i) % f268045D045D045D045D != f269045D045D045D045D) {
                f266045D045D045D045D045D = m376045D045D045D();
                f269045D045D045D045D = 1;
            }
            int iIntValue = num.intValue() ^ 65535;
            for (int i2 = 32000; i2 <= 32011; i2++) {
                if (iIntValue == i2) {
                    hashSet.add(num);
                }
            }
            int i3 = 50010;
            while (i3 <= 50060) {
                if (iIntValue == i3) {
                    hashSet.add(num);
                }
                i3++;
                int i4 = f266045D045D045D045D045D;
                if ((i4 * (f267045D045D045D045D045D + i4)) % f268045D045D045D045D != 0) {
                    f266045D045D045D045D045D = 47;
                    f269045D045D045D045D = m376045D045D045D();
                }
            }
        }
        if (hashSet.size() == 63 || hashSet.size() == 126) {
            set.removeAll(hashSet);
        }
    }

    /* JADX INFO: renamed from: ѽ047Dѽѽ047Dѽѽ, reason: contains not printable characters */
    private boolean m380047D047D(int i) throws Throwable {
        try {
            Socket socket = new Socket(InetAddress.getLocalHost(), i);
            try {
                socket.setSoTimeout(10);
                byte[] bArr = new byte[6144];
                try {
                    OutputStream outputStream = (OutputStream) Class.forName(C0441.m1557040F040F040F040F("\u000f\u0005\u0019\u0003N\u000e\u0004\u0012Jn\n|\u0004|\u000b", (char) (C0419.m1520046D046D046D() ^ 402053588), (char) (C0418.m1516046D046D046D() ^ 1672317574), (char) (C0420.m1522046D046D() ^ 831682817))).getMethod(C0441.m1557040F040F040F040F("]\\lHoolrrRtsgdq", (char) (C0419.m1520046D046D046D() ^ 402053538), (char) (C0419.m1520046D046D046D() ^ 402053599), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), new Class[0]).invoke(socket, new Object[0]);
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream) Class.forName(C0441.m1557040F040F040F040F("PFZD\u0010OES\f0K>E>L", (char) (C0418.m1516046D046D046D() ^ 1672317588), (char) (C0421.m1523046D046D046D046D() ^ (-2116079709)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)))).getMethod(C0441.m1559040F040F040F("NKY-QRVT2ROA<G", (char) (C0418.m1516046D046D046D() ^ 1672317545), (char) (C0418.m1516046D046D046D() ^ 1672317488)), new Class[0]).invoke(socket, new Object[0]));
                        outputStream.write(C0441.m1559040F040F040F("WVf3\f\tPFG\r\u007f\u000e\u0013\u0003\u0011N\u0018\u0015BkxyvVYW[5o\u001d\u001d\u001e\u0016\u0015'\u001d$$pW\u000e*\".\u001e\"$I\u0014'&p\u001c+)\u001b8-61Az\u001a5J\fr,-./0123456789:;<=>?@A'(u@SR\u001dHWUGdYb]m'Qaoqhoo<#58\u0010\\xp|lprH/\bvt\u0007\u0004x\u0002|\r#o\u000f\u0002\u0010K`\b\u0007\u0011\u0018^El\u001a\u0012\u000e\fZ]b\\_^i<=", (char) (C0418.m1516046D046D046D() ^ 1672317627), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))).getBytes());
                        outputStream.flush();
                        boolean zContains = new String(bArr, 0, bufferedInputStream.read(bArr)).contains(C0441.m1557040F040F040F040F("j|\u001d\u0016C6eXmTrC>qZ~)\u0014I", (char) (C0418.m1516046D046D046D() ^ 1672317602), (char) (C0419.m1520046D046D046D() ^ 402053577), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
                        try {
                            try {
                                Class.forName(C0441.m1559040F040F040F("VNdP\u001e_Wg\"HeZc^n", (char) (C0419.m1520046D046D046D() ^ 402053525), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828)))).getMethod(C0441.m1559040F040F040F("\u000eqB#|", (char) (C0420.m1522046D046D() ^ 831682985), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), new Class[0]).invoke(socket, new Object[0]);
                                return zContains;
                            } catch (Exception unused) {
                                return zContains;
                            }
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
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
                    int i2 = f266045D045D045D045D045D;
                    if ((i2 * (f267045D045D045D045D045D + i2)) % f268045D045D045D045D != 0) {
                        f266045D045D045D045D045D = m376045D045D045D();
                        f269045D045D045D045D = m376045D045D045D();
                        int i3 = f266045D045D045D045D045D;
                        if ((i3 * (f267045D045D045D045D045D + i3)) % f268045D045D045D045D != 0) {
                            f266045D045D045D045D045D = 65;
                            f269045D045D045D045D = 67;
                        }
                    }
                    try {
                        try {
                            Class.forName(C0441.m1557040F040F040F040F("C;Q=\u000bLDT\u000f5RGPK[", (char) (C0419.m1520046D046D046D() ^ 402053512), (char) (C0419.m1520046D046D046D() ^ 402053410), (char) ((-2116079839) ^ C0421.m1523046D046D046D046D()))).getMethod(C0441.m1559040F040F040F("s}\u0002\u0007y", (char) (C0418.m1516046D046D046D() ^ 1672317476), (char) (C0420.m1522046D046D() ^ 831682818)), new Class[0]).invoke(socket, new Object[0]);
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

    /* JADX WARN: Code duplicated, block: B:26:0x0150  */
    /* JADX INFO: renamed from: ѽѽ047Dѽ047Dѽѽ, reason: contains not printable characters */
    private boolean m381047D047D(int i) throws Exception {
        boolean z;
        try {
            try {
                Socket socket = new Socket(InetAddress.getLocalHost(), i);
                try {
                    try {
                        socket.setTcpNoDelay(true);
                        try {
                            PrintStream printStream = new PrintStream((OutputStream) Class.forName(C0441.m1557040F040F040F040F("\\5,x)K$\u0015\u0012\u0019\u0017lX4%", (char) (C0419.m1520046D046D046D() ^ 402053546), (char) (C0420.m1522046D046D() ^ 831682850), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("\u0010\u000f\u001fz\"\"\u001f%%\u0005'&\u001a\u0017$", (char) (C0421.m1523046D046D046D046D() ^ (-2116079676)), (char) (C0418.m1516046D046D046D() ^ 1672317501)), new Class[0]).invoke(socket, new Object[0]));
                            printStream.write(0);
                            printStream.print(C0441.m1559040F040F040F("\u001de\u0015&p\u0011", (char) (C0418.m1516046D046D046D() ^ 1672317551), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
                            try {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream) Class.forName(C0441.m1559040F040F040F(",$6\"s5)9w\u001e7,94@", (char) (C0420.m1522046D046D() ^ 831683005), (char) (C0418.m1516046D046D046D() ^ 1672317492))).getMethod(C0441.m1559040F040F040F("\u001e\u001b-\u0001!\"*(\u001223%\u001c'", (char) (C0419.m1520046D046D046D() ^ 402053486), (char) (C0418.m1516046D046D046D() ^ 1672317493)), new Class[0]).invoke(socket, new Object[0]));
                                byte[] bArr = new byte[2048];
                                socket.setSoTimeout(10);
                                if (bufferedInputStream.read(bArr) > 0 && new String(bArr).startsWith(C0441.m1559040F040F040F("m_c]ZjZX3WidT`[MW*JVVT^QRWT C@ROZ=HGB?:SF:2!", (char) (C0419.m1520046D046D046D() ^ 402053482), (char) (C0418.m1516046D046D046D() ^ 1672317495)))) {
                                    printStream.print(C0441.m1559040F040F040F("1DB5\f,886@3496\u0002\u0011\u0010\u000f\u000e\r\f\u000b\n\t\b\u0007\u0006\u0005\u0004\u0003\u0002\u0001\u007f[W", (char) (C0421.m1523046D046D046D046D() ^ (-2116079702)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
                                    if (bufferedInputStream.read(bArr) > 0) {
                                        String str = new String(bArr);
                                        int i2 = f266045D045D045D045D045D;
                                        if (((f267045D045D045D045D045D + i2) * i2) % f268045D045D045D045D != f269045D045D045D045D) {
                                            f266045D045D045D045D045D = m376045D045D045D();
                                            f269045D045D045D045D = m376045D045D045D();
                                        }
                                        z = str.startsWith(C0441.m1559040F040F040F("GD", (char) (C0419.m1520046D046D046D() ^ 402053421), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
                                    }
                                }
                                try {
                                    try {
                                        Class.forName(C0441.m1559040F040F040F("um\u0004o=~v\u0007Ag\u0005y\u0003}\u000e", (char) (C0420.m1522046D046D() ^ 831682827), (char) (C0419.m1520046D046D046D() ^ 402053593))).getMethod(C0441.m1559040F040F040F("y\u0002\u0004\u0007w", (char) (C0421.m1523046D046D046D046D() ^ (-2116079667)), (char) (1672317492 ^ C0418.m1516046D046D046D())), new Class[0]).invoke(socket, new Object[0]);
                                        int i3 = f266045D045D045D045D045D;
                                        if (((f267045D045D045D045D045D + i3) * i3) % f268045D045D045D045D != f269045D045D045D045D) {
                                            f266045D045D045D045D045D = 93;
                                            f269045D045D045D045D = m376045D045D045D();
                                        }
                                        return z;
                                    } catch (IOException unused) {
                                        return z;
                                    }
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (Exception e4) {
                        throw e4;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            try {
                                Class.forName(C0441.m1557040F040F040F040F("ZRhT\"c[k&Li^gbr", (char) (C0418.m1516046D046D046D() ^ 1672317482), (char) (C0418.m1516046D046D046D() ^ 1672317541), (char) (1672317492 ^ C0418.m1516046D046D046D()))).getMethod(C0441.m1559040F040F040F("\u0019#',\u001f", (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0419.m1520046D046D046D() ^ 402053597)), new Class[0]).invoke(socket, new Object[0]);
                            } catch (InvocationTargetException e5) {
                                throw e5.getCause();
                            }
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (Exception e6) {
                throw e6;
            }
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ѽѽѽ047Dѽѽѽ, reason: contains not printable characters */
    private void m382047D() throws Throwable {
        HashSet hashSet = new HashSet();
        m379047D047D(hashSet);
        if (this.f273046A046A != null) {
            Iterator<Integer> it = hashSet.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                for (int i : this.f273046A046A) {
                    if (next.intValue() == i) {
                        it.remove();
                        C0027 c0027 = this.f271046A046A046A;
                        StringBuilder sb = new StringBuilder();
                        if (((f266045D045D045D045D045D + m374045D045D045D045D()) * f266045D045D045D045D045D) % f268045D045D045D045D != f269045D045D045D045D) {
                            f266045D045D045D045D045D = 0;
                            f269045D045D045D045D = 37;
                        }
                        c0027.m30004140414(sb.append(C0441.m1557040F040F040F040F("W\fw\u0002\f{\u0002\b\u0002;\r\r\u0011\u0014ZA", (char) (C0418.m1516046D046D046D() ^ 1672317450), (char) (C0419.m1520046D046D046D() ^ 402053623), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)))).append(i).toString());
                        break;
                    }
                }
            }
        }
        try {
            Class.forName(C0441.m1557040F040F040F040F("к҆գ˅ĂۓڋĖöҳ҅Өح؊Ɵ,ɱݪߟŇ¦ٗپ", (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0421.m1523046D046D046D046D() ^ (-2116079765)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)))).getDeclaredMethod(C0441.m1557040F040F040F040F("пrw{\nv{\u007f\u000eшщъы", (char) (C0419.m1520046D046D046D() ^ 402053467), (char) (C0421.m1523046D046D046D046D() ^ (-2116079717)), (char) (C0418.m1516046D046D046D() ^ 1672317488)), Integer.TYPE, Boolean.TYPE).invoke(this, Integer.valueOf(f270046A), false);
            try {
                Class.forName(C0441.m1559040F040F040F("эцфхѕѐѓђїѮэѩяѕіNьѢюѤѐѦђ", (char) (C0419.m1520046D046D046D() ^ 402053523), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).getDeclaredMethod(C0441.m1557040F040F040F040F("ӕ\b\u000b\r\u0019\u0004\u0007\t\u0015ӌӋӊӉ", (char) (C0419.m1520046D046D046D() ^ 402053441), (char) (C0419.m1520046D046D046D() ^ 402053417), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))), Integer.TYPE, Boolean.TYPE).invoke(this, Integer.valueOf(f270046A), true);
                Iterator<Integer> it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    try {
                        Class.forName(C0441.m1559040F040F040F("ǵǦŒԳڗٞ\u0605ސݓסԺҸшόÞ\u007fߣІΚ۪݀Э\u0383", (char) (C0421.m1523046D046D046D046D() ^ (-2116079679)), (char) (C0420.m1522046D046D() ^ 831682824))).getDeclaredMethod(C0441.m1557040F040F040F040F("̱\f\u0011kO[LDsȩڑްٿ", (char) (C0418.m1516046D046D046D() ^ 1672317586), (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0420.m1522046D046D() ^ 831682821)), Integer.TYPE, Boolean.TYPE).invoke(this, Integer.valueOf(it2.next().intValue()), true);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                this.f274046A046A |= 2;
                int i2 = f266045D045D045D045D045D;
                if (((f267045D045D045D045D045D + i2) * i2) % f268045D045D045D045D != f269045D045D045D045D) {
                    f266045D045D045D045D045D = m376045D045D045D();
                    f269045D045D045D045D = m376045D045D045D();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: ѽѽѽѽ047Dѽѽ, reason: contains not printable characters */
    private void m383047D(Set<Integer> set, String str) {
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
                    if (!line.trim().startsWith(C0441.m1557040F040F040F040F("J)", (char) (C0420.m1522046D046D() ^ 831682902), (char) (C0419.m1520046D046D046D() ^ 402053430), (char) (C0419.m1520046D046D046D() ^ 402053596))) && line.trim().length() != 0) {
                        String[] strArrSplit = line.trim().split(C0441.m1559040F040F040F("{\u0012H", (char) (C0421.m1523046D046D046D046D() ^ (-2116079814)), (char) (C0420.m1522046D046D() ^ 831682817)));
                        if (strArrSplit.length > 1) {
                            String[] strArrSplit2 = strArrSplit[1].split(C0441.m1557040F040F040F040F("m", (char) (C0418.m1516046D046D046D() ^ 1672317695), (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0420.m1522046D046D() ^ 831682822)));
                            int i = f266045D045D045D045D045D;
                            if (((f267045D045D045D045D045D + i) * i) % m375045D045D045D045D045D() != f269045D045D045D045D) {
                                int i2 = f266045D045D045D045D045D;
                                if ((i2 * (f267045D045D045D045D045D + i2)) % f268045D045D045D045D != 0) {
                                    f266045D045D045D045D045D = 3;
                                    f269045D045D045D045D = m376045D045D045D();
                                }
                                f266045D045D045D045D045D = m376045D045D045D();
                                f269045D045D045D045D = m376045D045D045D();
                            }
                            if (strArrSplit2.length == 2) {
                                String[] strArrSplit3 = strArrSplit[2].split(C0441.m1557040F040F040F040F("M", (char) (C0419.m1520046D046D046D() ^ 402053424), (char) (C0419.m1520046D046D046D() ^ 402053513), (char) (831682822 ^ C0420.m1522046D046D())));
                                try {
                                    if (Integer.parseInt(strArrSplit3[0], 16) == 0 && Integer.parseInt(strArrSplit3[1], 16) == 0) {
                                        String str2 = strArrSplit2[0];
                                        int length = str2.length() / 2;
                                        byte[] bArr = new byte[length];
                                        for (int i3 = 0; i3 < str2.length(); i3 += 2) {
                                            bArr[i3 / 2] = (byte) ((Character.digit(str2.charAt(i3), 16) << 4) + Character.digit(str2.charAt(i3 + 1), 16));
                                        }
                                        if (length == 4) {
                                            for (int i4 = 0; i4 < length / 2; i4++) {
                                                byte b = bArr[i4];
                                                int i5 = (length - i4) - 1;
                                                bArr[i4] = bArr[i5];
                                                bArr[i5] = b;
                                            }
                                        }
                                        try {
                                            if (((InetAddress) Class.forName(C0441.m1557040F040F040F040F("\r\u0004\u0016z0j#kUZ/d\n\u0014\u0019_P>MI", (char) (C0420.m1522046D046D() ^ 831682850), (char) (C0420.m1522046D046D() ^ 831682983), (char) (C0420.m1522046D046D() ^ 831682819))).getMethod(C0441.m1557040F040F040F040F("\u0007\u0004\u0012^\u0015[}|\n{\t\b", (char) (C0420.m1522046D046D() ^ 831682993), (char) (C0420.m1522046D046D() ^ 831682897), (char) (C0418.m1516046D046D046D() ^ 1672317493)), Class.forName(C0441.m1559040F040F040F(" Y", (char) (C0419.m1520046D046D046D() ^ 402053535), (char) (C0420.m1522046D046D() ^ 831682821)))).invoke(null, bArr)).isAnyLocalAddress()) {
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
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                            int i6 = f266045D045D045D045D045D;
                            if ((i6 * (f267045D045D045D045D045D + i6)) % m375045D045D045D045D045D() != 0) {
                                f266045D045D045D045D045D = 63;
                                f269045D045D045D045D = 63;
                            }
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

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        int iM376045D045D045D = m376045D045D045D();
        if ((iM376045D045D045D * (m374045D045D045D045D() + iM376045D045D045D)) % f268045D045D045D045D != 0) {
            f268045D045D045D045D = 30;
            if (((f266045D045D045D045D045D + m374045D045D045D045D()) * f266045D045D045D045D045D) % f268045D045D045D045D != f269045D045D045D045D) {
                f266045D045D045D045D045D = m376045D045D045D();
                f269045D045D045D045D = 15;
            }
        }
        try {
            Class.forName(C0441.m1559040F040F040F("͙ͦͦ͘͟͝͠͝͠͵͔͓͒ͬ͐G͙͕̓͗́̿ͅ", (char) (C0419.m1520046D046D046D() ^ 402053516), (char) (C0418.m1516046D046D046D() ^ 1672317491))).getDeclaredMethod(C0441.m1559040F040F040F("ЧЦХVY[gРПО", (char) (C0419.m1520046D046D046D() ^ 402053616), (char) (C0419.m1520046D046D046D() ^ 402053592)), new Class[0]).invoke(this, new Object[0]);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: ѽѽ047D047Dѽѽѽ, reason: contains not printable characters */
    public int m384047D047D() {
        int i = this.f274046A046A;
        int i2 = f266045D045D045D045D045D;
        if (((f267045D045D045D045D045D + i2) * i2) % m375045D045D045D045D045D() != f269045D045D045D045D) {
            int i3 = f266045D045D045D045D045D;
            if ((i3 * (f267045D045D045D045D045D + i3)) % f268045D045D045D045D != 0) {
                f266045D045D045D045D045D = m376045D045D045D();
                f269045D045D045D045D = m376045D045D045D();
            }
            f266045D045D045D045D045D = m376045D045D045D();
            f269045D045D045D045D = m376045D045D045D();
        }
        return i;
    }
}
