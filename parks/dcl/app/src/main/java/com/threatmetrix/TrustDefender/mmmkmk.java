package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.net.UnknownHostException;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class mmmkmk implements Runnable {

    /* JADX INFO: renamed from: b042304230423У0423У, reason: contains not printable characters */
    private static final String f2305b0423042304230423 = kkmkkk.m6355b041D041D041D(mmmkmk.class);

    /* JADX INFO: renamed from: b0423УУ04230423У, reason: contains not printable characters */
    public static int f2306b042304230423 = 1;

    /* JADX INFO: renamed from: bУ0423У04230423У, reason: contains not printable characters */
    public static int f2307b042304230423 = 2;

    /* JADX INFO: renamed from: bУУУ04230423У, reason: contains not printable characters */
    public static int f2308b04230423 = 35;

    /* JADX INFO: renamed from: b04230423УУ0423У, reason: contains not printable characters */
    private final String f2309b042304230423;

    /* JADX INFO: renamed from: b0423У0423У0423У, reason: contains not printable characters */
    private final String f2310b042304230423;

    /* JADX INFO: renamed from: bУ04230423У0423У, reason: contains not printable characters */
    private final int f2311b042304230423;

    /* JADX INFO: renamed from: bУ0423УУ0423У, reason: contains not printable characters */
    private final String f2312b04230423;

    /* JADX INFO: renamed from: bУУ0423У0423У, reason: contains not printable characters */
    private final String f2313b04230423;

    static {
        int i = f2308b04230423;
        if (((f2306b042304230423 + i) * i) % f2307b042304230423 != 0) {
            f2308b04230423 = m6859b044D044D044D();
            f2306b042304230423 = 2;
        }
        if ((i * (f2306b042304230423 + i)) % f2307b042304230423 != 0) {
            f2308b04230423 = 81;
            f2306b042304230423 = m6859b044D044D044D();
        }
    }

    public mmmkmk(String str, String str2, String str3, String str4, int i) {
        this.f2312b04230423 = str;
        this.f2309b042304230423 = str2;
        this.f2313b04230423 = str3;
        this.f2310b042304230423 = str4;
        this.f2311b042304230423 = i;
    }

    /* JADX INFO: renamed from: b044D044Dэ044Dээ, reason: contains not printable characters */
    public static int m6859b044D044D044D() {
        return 33;
    }

    /* JADX INFO: renamed from: b044Dээ044Dээ, reason: contains not printable characters */
    public static int m6860b044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bэ044Dэ044Dээ, reason: contains not printable characters */
    public static int m6861b044D044D() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:265:0x0647  */
    /* JADX WARN: Code duplicated, block: B:271:0x03f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0383 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0611 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x058f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x050d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x04a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x03bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x05dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x04d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() throws Exception {
        Character ch;
        BufferedWriter bufferedWriter;
        Socket socket;
        BufferedReader bufferedReader;
        BufferedWriter bufferedWriter2;
        Character ch2;
        Character ch3 = (char) 192;
        Character ch4 = 'O';
        Character ch5 = (char) 4;
        Character ch6 = (char) 1;
        Class cls = Character.TYPE;
        try {
            try {
                try {
                    try {
                        try {
                            Socket socket2 = new Socket(this.f2312b04230423, 8080);
                            try {
                                socket2.setSoTimeout(this.f2311b042304230423);
                                socket = socket2;
                                try {
                                    bufferedWriter = new BufferedWriter(new PrintWriter(socket2.getOutputStream()));
                                    try {
                                        ch4 = ch4;
                                        try {
                                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                bufferedReader = bufferedReader2;
                                                ch3 = ch3;
                                                ch5 = ch5;
                                                ch6 = ch6;
                                                try {
                                                    try {
                                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\f˸WZYh˳˲˱PSRaˬ", (char) 192, (char) 148, (char) 2), String.class, cls, cls).invoke(null, "Gtn|s|v2\u0007}|S]^MN`aRS?\u0014\u0007\u0016\u0017\u000e\u0015\u0015\u0007\u0012\u000eg", (char) 138, (char) 0));
                                                        sb.append(this.f2313b04230423);
                                                        try {
                                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("B̮\u000e\u0011\u0010\u001f̨̧̩\u0007\n\t\u0018̢", (char) 192, '^', (char) 2), String.class, cls, cls).invoke(null, "\u0005SUI@IC\u001b", (char) 204, (char) 5));
                                                            sb.append(this.f2309b042304230423);
                                                            try {
                                                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("<ҧ\f\u0011\u0012#ҬҭҮ\u0013\u0018\u0019*ҳ", (char) 133, AbstractJsonLexerKt.COMMA, (char) 0), String.class, cls, cls).invoke(null, "pI\u0010", (char) 207, (char) 0));
                                                                sb.append(this.f2310b042304230423);
                                                                try {
                                                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("8ңҤ\t\u000e\u000f ҩҪ\u000f\u0014\u0015&ү", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 0), String.class, cls, cls, cls).invoke(null, "\"2B", '!', (char) 223, (char) 3));
                                                                    bufferedWriter.write(sb.toString());
                                                                    bufferedWriter.flush();
                                                                    if (bufferedReader.read() != -1) {
                                                                        char[] cArr = {0};
                                                                        for (int i = 0; i < 15; i++) {
                                                                            bufferedWriter.write(cArr);
                                                                        }
                                                                        bufferedReader.read();
                                                                    }
                                                                    try {
                                                                        kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u000bѶѷ[`arѼѽafgx҂", (char) 213, (char) 173, (char) 0), String.class, cls, cls, cls).invoke(null, ".D@VGMG\u0001WS", (char) 133, Character.valueOf(AbstractJsonLexerKt.COMMA), (char) 0));
                                                                        try {
                                                                            socket.close();
                                                                        } catch (IOException unused) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\rӷ\\absӼӽӾchizԃ", Typography.copyright, (char) 0), String.class, cls, cls).invoke(null, "\u0011)\u001b\u001b$\u001cU)#R\u0015\u001d\u001f\"\u0013L\u001f\u001a\r\u0014\r\u001b", 'A', (char) 3));
                                                                            } catch (InvocationTargetException e) {
                                                                                throw e.getCause();
                                                                            }
                                                                        }
                                                                        try {
                                                                            bufferedWriter.close();
                                                                        } catch (IOException unused2) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001eΉilkz΄\u0383\u0382bedsͽ", 'A', (char) 3), String.class, cls, cls).invoke(null, "+E9;F@{QM~CMQVI\u0005(\\NOO]C_WcUc", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 0));
                                                                            } catch (InvocationTargetException e2) {
                                                                                throw e2.getCause();
                                                                            }
                                                                        }
                                                                        try {
                                                                            bufferedReader.close();
                                                                        } catch (IOException unused3) {
                                                                            String str = f2305b0423042304230423;
                                                                            int i2 = f2308b04230423;
                                                                            if ((i2 * (f2306b042304230423 + i2)) % f2307b042304230423 != 0) {
                                                                                f2308b04230423 = 5;
                                                                                f2306b042304230423 = m6859b044D044D044D();
                                                                            }
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(str, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0006ϲϳV[\\mϸϹ\\absϾ", '+', (char) 135, (char) 0), String.class, cls, cls, cls).invoke(null, "x\u0013\u0007\t\u0014\u000eI\u001f\u001bL\u0011\u001b\u001f$\u0017Ru*\u001c\u001d\u001d+\f \u001d!#1", '+', (char) 135, (char) 0));
                                                                                int i3 = f2308b04230423;
                                                                                if (((f2306b042304230423 + i3) * i3) % m6860b044D044D() != m6861b044D044D()) {
                                                                                    f2308b04230423 = 39;
                                                                                    f2306b042304230423 = 79;
                                                                                }
                                                                            } catch (InvocationTargetException e3) {
                                                                                throw e3.getCause();
                                                                            }
                                                                        }
                                                                    } catch (InvocationTargetException e4) {
                                                                        throw e4.getCause();
                                                                    }
                                                                } catch (InvocationTargetException e5) {
                                                                    throw e5.getCause();
                                                                }
                                                            } catch (InvocationTargetException e6) {
                                                                throw e6.getCause();
                                                            }
                                                        } catch (InvocationTargetException e7) {
                                                            throw e7.getCause();
                                                        }
                                                    } catch (InvocationTargetException e8) {
                                                        throw e8.getCause();
                                                    }
                                                } catch (UnknownHostException e9) {
                                                    e = e9;
                                                    ch3 = ch3;
                                                    ch = ch6;
                                                    try {
                                                        String str2 = f2305b0423042304230423;
                                                        bufferedWriter2 = bufferedWriter;
                                                        try {
                                                            try {
                                                                kkmkkk.mkmkkk.i(str2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-ԗԘ}\u0003\u0004\u0015ԝԞ\u0004\t\n\u001bԣ", 'C', (char) 4), String.class, cls, cls, cls).invoke(null, "n\u000b\u0014\u0018\u0012\u0012N$ Q\u0016##$\u001c\u001b-Y/+\\2'%`(3c8+9>.<", (char) 213, (char) 173, (char) 0), (Throwable) e);
                                                                ch2 = ch5;
                                                                try {
                                                                    kkmkkk.i(str2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("QԻ!&'8ՀՁՂ(-.?Շ", 'O', (char) 4), String.class, cls, cls).invoke(null, "l\u0003~\u0015\u0006\f\u0006?\u0016\u0012", (char) 135, ch2));
                                                                    if (socket != null) {
                                                                        try {
                                                                            socket.close();
                                                                        } catch (IOException unused4) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("YӄӅ*/0AӊӋ056GӐ", ';', (char) 1), String.class, cls, cls, cls).invoke(null, "5M??H@yMGv9ACF7pC>181?", ch3, '^', (char) 2));
                                                                            } catch (InvocationTargetException e10) {
                                                                                throw e10.getCause();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (bufferedWriter2 != null) {
                                                                        try {
                                                                            bufferedWriter2.close();
                                                                        } catch (IOException unused5) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("zףJOPaרשתQVWhׯ", (char) 135, (char) 4), String.class, cls, cls).invoke(null, "5M??H@yMGv9ACF7p\u0012D431=!;1;+7", (char) 16, (char) 5));
                                                                            } catch (InvocationTargetException e11) {
                                                                                throw e11.getCause();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (bufferedReader != null) {
                                                                        try {
                                                                            bufferedReader.close();
                                                                        } catch (IOException unused6) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0004ϮORQ`ϩϨϧHKJYϢ", '?', (char) 31, (char) 2), String.class, cls, cls).invoke(null, "D^RT_Y\u0015jf\u0018\\fjob\u001eAughhvWkhln|", ch4, ch2));
                                                                            } catch (InvocationTargetException e12) {
                                                                                throw e12.getCause();
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (InvocationTargetException e13) {
                                                                    throw e13.getCause();
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                bufferedWriter = bufferedWriter2;
                                                                try {
                                                                    kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                                                    if (socket != null) {
                                                                        try {
                                                                            socket.close();
                                                                        } catch (IOException unused7) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("u՟EJK\\դեզLQRcի", 'O', (char) 194, (char) 3), String.class, cls, cls).invoke(null, " :.0;5pFBs8BFK>yNK@IDT", 'C', ch5));
                                                                                int i4 = f2308b04230423;
                                                                                if ((i4 * (f2306b042304230423 + i4)) % f2307b042304230423 != 0) {
                                                                                    f2308b04230423 = m6859b044D044D044D();
                                                                                    f2306b042304230423 = m6859b044D044D044D();
                                                                                }
                                                                            } catch (InvocationTargetException e14) {
                                                                                throw e14.getCause();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (bufferedWriter != null) {
                                                                        try {
                                                                            bufferedWriter.close();
                                                                        } catch (IOException unused8) {
                                                                            try {
                                                                                kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("BЬЫ\r\u0010\u000f\u001eЦХ\u0007\n\t\u0018Р", (char) 16, (char) 5), String.class, cls, cls, cls).invoke(null, "h\u0003vx\u0004}9\u000f\u000b<\u0001\u000b\u000f\u0014\u0007Be\u001a\f\r\r\u001b\u0001\u001d\u0015!\u0013!", ch4, (char) 194, (char) 3));
                                                                            } catch (InvocationTargetException e15) {
                                                                                throw e15.getCause();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (bufferedReader == null) {
                                                                        throw th;
                                                                    }
                                                                    try {
                                                                        bufferedReader.close();
                                                                        throw th;
                                                                    } catch (IOException unused9) {
                                                                        try {
                                                                            kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("7\u03a2\u0003\u0006\u0005\u0014ΝΜΛ{~}\rΖ", (char) 212, '*', (char) 1), String.class, cls, cls).invoke(null, "LfZ\\ga\u001drn dnrwj&I}opp~_sptv\u0005", ';', ch));
                                                                            throw th;
                                                                        } catch (InvocationTargetException e16) {
                                                                            throw e16.getCause();
                                                                        }
                                                                    }
                                                                } catch (InvocationTargetException e17) {
                                                                    throw e17.getCause();
                                                                }
                                                            }
                                                        } catch (InvocationTargetException e18) {
                                                            try {
                                                                throw e18.getCause();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                bufferedWriter = bufferedWriter2;
                                                                kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                                                if (socket != null) {
                                                                    socket.close();
                                                                }
                                                                if (bufferedWriter != null) {
                                                                    bufferedWriter.close();
                                                                }
                                                                if (bufferedReader == null) {
                                                                    throw th;
                                                                }
                                                                bufferedReader.close();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        ch4 = ch4;
                                                        ch5 = ch5;
                                                        kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                                        if (socket != null) {
                                                            socket.close();
                                                        }
                                                        if (bufferedWriter != null) {
                                                            bufferedWriter.close();
                                                        }
                                                        if (bufferedReader == null) {
                                                            throw th;
                                                        }
                                                        bufferedReader.close();
                                                        throw th;
                                                    }
                                                } catch (IOException e19) {
                                                    e = e19;
                                                    try {
                                                        String str3 = f2305b0423042304230423;
                                                        try {
                                                            kkmkkk.mkmkkk.i(str3, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("XӁӀ#&%4һҺ\u001d \u001f.ҵ", (char) 128, (char) 245, (char) 1), String.class, cls, cls, cls).invoke(null, "g\u0002\t\u000b\u0003\u0001;\u000f\t8\n{vxB\n\u0004y\u0004s-\u0001z*}pl&kt#ufruco", '?', (char) 31, (char) 2), (Throwable) e);
                                                            try {
                                                                kkmkkk.i(str3, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Gб\u0013\u0016\u0015$ЬЫЪ\f\u000f\u000e\u001dХ", (char) 27, (char) 2), String.class, cls, cls).invoke(null, "9MG[JNF}RL", (char) 27, (char) 2));
                                                                if (socket != null) {
                                                                    try {
                                                                        socket.close();
                                                                    } catch (IOException unused10) {
                                                                        try {
                                                                            kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0007ɴRUTcɯɮɭKNM\\ɨ", (char) 236, (char) 5), String.class, cls, cls).invoke(null, "y\u0012\u0004\u0004\r\u0005>\u0012\f;}\u0006\b\u000b{5\b\u0003u|u\u0004", (char) 236, (char) 5));
                                                                        } catch (InvocationTargetException e20) {
                                                                            throw e20.getCause();
                                                                        }
                                                                    }
                                                                }
                                                                if (bufferedWriter != null) {
                                                                    try {
                                                                        bufferedWriter.close();
                                                                    } catch (IOException unused11) {
                                                                        try {
                                                                            kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("dՎ49:KՓՔՕ;@AR՚", '!', (char) 223, (char) 3), String.class, cls, cls).invoke(null, "\u007f\u001a\u000e\u0010\u001b\u0015P&\"S\u0018\"&+\u001eY|1#$$2\u00184,8*8", (char) 21, ch6));
                                                                        } catch (InvocationTargetException e21) {
                                                                            throw e21.getCause();
                                                                        }
                                                                    }
                                                                }
                                                                if (bufferedReader != null) {
                                                                    try {
                                                                        bufferedReader.close();
                                                                    } catch (IOException unused12) {
                                                                        try {
                                                                            kkmkkk.mkmkkk.e(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\rѸѹ]bctѾѿchiz҄", (char) 21, (char) 1), String.class, cls, cls, cls).invoke(null, "~\u0017\t\t\u0012\nC\u0017\u0011@\u0003\u000b\r\u0010\u0001:[\u000e}|z\u0007ewrtt\u0001", ch3, (char) 148, (char) 2));
                                                                        } catch (InvocationTargetException e22) {
                                                                            throw e22.getCause();
                                                                        }
                                                                    }
                                                                }
                                                            } catch (InvocationTargetException e23) {
                                                                throw e23.getCause();
                                                            }
                                                        } catch (InvocationTargetException e24) {
                                                            ch = ch6;
                                                            try {
                                                                throw e24.getCause();
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                ch4 = ch4;
                                                                ch5 = ch5;
                                                                kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                                                if (socket != null) {
                                                                    socket.close();
                                                                }
                                                                if (bufferedWriter != null) {
                                                                    bufferedWriter.close();
                                                                }
                                                                if (bufferedReader == null) {
                                                                    throw th;
                                                                }
                                                                bufferedReader.close();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        ch = ch6;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    ch5 = ch5;
                                                    ch = ch6;
                                                    kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                                    if (socket != null) {
                                                        socket.close();
                                                    }
                                                    if (bufferedWriter != null) {
                                                        bufferedWriter.close();
                                                    }
                                                    if (bufferedReader == null) {
                                                        throw th;
                                                    }
                                                    bufferedReader.close();
                                                    throw th;
                                                }
                                            } catch (UnknownHostException e25) {
                                                e = e25;
                                                bufferedReader = bufferedReader2;
                                                ch5 = ch5;
                                                ch6 = ch6;
                                            } catch (IOException e26) {
                                                e = e26;
                                                bufferedReader = bufferedReader2;
                                                ch3 = ch3;
                                                ch5 = ch5;
                                                ch6 = ch6;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                bufferedReader = bufferedReader2;
                                                ch6 = ch6;
                                            }
                                        } catch (UnknownHostException e27) {
                                            e = e27;
                                            ch5 = ch5;
                                            ch = ch6;
                                            bufferedReader = null;
                                            String str4 = f2305b0423042304230423;
                                            bufferedWriter2 = bufferedWriter;
                                            kkmkkk.mkmkkk.i(str4, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-ԗԘ}\u0003\u0004\u0015ԝԞ\u0004\t\n\u001bԣ", 'C', (char) 4), String.class, cls, cls, cls).invoke(null, "n\u000b\u0014\u0018\u0012\u0012N$ Q\u0016##$\u001c\u001b-Y/+\\2'%`(3c8+9>.<", (char) 213, (char) 173, (char) 0), (Throwable) e);
                                            ch2 = ch5;
                                            kkmkkk.i(str4, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("QԻ!&'8ՀՁՂ(-.?Շ", 'O', (char) 4), String.class, cls, cls).invoke(null, "l\u0003~\u0015\u0006\f\u0006?\u0016\u0012", (char) 135, ch2));
                                            if (socket != null) {
                                                socket.close();
                                            }
                                            if (bufferedWriter2 != null) {
                                                bufferedWriter2.close();
                                            }
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                        } catch (IOException e28) {
                                            e = e28;
                                            bufferedReader = null;
                                            String str5 = f2305b0423042304230423;
                                            kkmkkk.mkmkkk.i(str5, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("XӁӀ#&%4һҺ\u001d \u001f.ҵ", (char) 128, (char) 245, (char) 1), String.class, cls, cls, cls).invoke(null, "g\u0002\t\u000b\u0003\u0001;\u000f\t8\n{vxB\n\u0004y\u0004s-\u0001z*}pl&kt#ufruco", '?', (char) 31, (char) 2), (Throwable) e);
                                            kkmkkk.i(str5, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Gб\u0013\u0016\u0015$ЬЫЪ\f\u000f\u000e\u001dХ", (char) 27, (char) 2), String.class, cls, cls).invoke(null, "9MG[JNF}RL", (char) 27, (char) 2));
                                            if (socket != null) {
                                                socket.close();
                                            }
                                            if (bufferedWriter != null) {
                                                bufferedWriter.close();
                                            }
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            ch4 = ch4;
                                            ch = ch6;
                                            bufferedReader = null;
                                            kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                            if (socket != null) {
                                                socket.close();
                                            }
                                            if (bufferedWriter != null) {
                                                bufferedWriter.close();
                                            }
                                            if (bufferedReader == null) {
                                                throw th;
                                            }
                                            bufferedReader.close();
                                            throw th;
                                        }
                                    } catch (UnknownHostException e29) {
                                        e = e29;
                                        ch4 = ch4;
                                    } catch (IOException e30) {
                                        e = e30;
                                        ch4 = ch4;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        ch4 = ch4;
                                    }
                                } catch (UnknownHostException e31) {
                                    e = e31;
                                    ch4 = ch4;
                                    ch5 = ch5;
                                    ch = ch6;
                                    bufferedWriter = null;
                                    bufferedReader = null;
                                    String str6 = f2305b0423042304230423;
                                    bufferedWriter2 = bufferedWriter;
                                    kkmkkk.mkmkkk.i(str6, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-ԗԘ}\u0003\u0004\u0015ԝԞ\u0004\t\n\u001bԣ", 'C', (char) 4), String.class, cls, cls, cls).invoke(null, "n\u000b\u0014\u0018\u0012\u0012N$ Q\u0016##$\u001c\u001b-Y/+\\2'%`(3c8+9>.<", (char) 213, (char) 173, (char) 0), (Throwable) e);
                                    ch2 = ch5;
                                    kkmkkk.i(str6, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("QԻ!&'8ՀՁՂ(-.?Շ", 'O', (char) 4), String.class, cls, cls).invoke(null, "l\u0003~\u0015\u0006\f\u0006?\u0016\u0012", (char) 135, ch2));
                                    if (socket != null) {
                                        socket.close();
                                    }
                                    if (bufferedWriter2 != null) {
                                        bufferedWriter2.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (IOException e32) {
                                    e = e32;
                                    ch3 = ch3;
                                    ch4 = ch4;
                                    bufferedWriter = null;
                                    bufferedReader = null;
                                    String str7 = f2305b0423042304230423;
                                    kkmkkk.mkmkkk.i(str7, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("XӁӀ#&%4һҺ\u001d \u001f.ҵ", (char) 128, (char) 245, (char) 1), String.class, cls, cls, cls).invoke(null, "g\u0002\t\u000b\u0003\u0001;\u000f\t8\n{vxB\n\u0004y\u0004s-\u0001z*}pl&kt#ufruco", '?', (char) 31, (char) 2), (Throwable) e);
                                    kkmkkk.i(str7, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Gб\u0013\u0016\u0015$ЬЫЪ\f\u000f\u000e\u001dХ", (char) 27, (char) 2), String.class, cls, cls).invoke(null, "9MG[JNF}RL", (char) 27, (char) 2));
                                    if (socket != null) {
                                        socket.close();
                                    }
                                    if (bufferedWriter != null) {
                                        bufferedWriter.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    ch4 = ch4;
                                    ch = ch6;
                                    bufferedWriter = null;
                                    bufferedReader = null;
                                    kkmkkk.i(f2305b0423042304230423, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "~\u0015\u0011'\u0018\u001e\u0018Q($", Character.valueOf(Typography.copyright), (char) 0));
                                    if (socket != null) {
                                        socket.close();
                                    }
                                    if (bufferedWriter != null) {
                                        bufferedWriter.close();
                                    }
                                    if (bufferedReader == null) {
                                        throw th;
                                    }
                                    bufferedReader.close();
                                    throw th;
                                }
                            } catch (UnknownHostException e33) {
                                e = e33;
                                socket = socket2;
                            } catch (IOException e34) {
                                e = e34;
                                socket = socket2;
                            } catch (Throwable th11) {
                                th = th11;
                                socket = socket2;
                            }
                        } catch (UnknownHostException e35) {
                            e = e35;
                            ch = ch6;
                            bufferedWriter = null;
                            socket = null;
                            bufferedReader = null;
                            String str8 = f2305b0423042304230423;
                            bufferedWriter2 = bufferedWriter;
                            kkmkkk.mkmkkk.i(str8, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-ԗԘ}\u0003\u0004\u0015ԝԞ\u0004\t\n\u001bԣ", 'C', (char) 4), String.class, cls, cls, cls).invoke(null, "n\u000b\u0014\u0018\u0012\u0012N$ Q\u0016##$\u001c\u001b-Y/+\\2'%`(3c8+9>.<", (char) 213, (char) 173, (char) 0), (Throwable) e);
                            ch2 = ch5;
                            kkmkkk.i(str8, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("QԻ!&'8ՀՁՂ(-.?Շ", 'O', (char) 4), String.class, cls, cls).invoke(null, "l\u0003~\u0015\u0006\f\u0006?\u0016\u0012", (char) 135, ch2));
                            if (socket != null) {
                                socket.close();
                            }
                            if (bufferedWriter2 != null) {
                                bufferedWriter2.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        }
                    } catch (UnknownHostException e36) {
                        e = e36;
                        ch = ch6;
                    }
                } catch (Exception e37) {
                    throw e37;
                }
            } catch (IOException e38) {
                e = e38;
                ch3 = ch3;
                ch4 = ch4;
                bufferedWriter = null;
                socket = null;
            } catch (Throwable th12) {
                th = th12;
                ch4 = ch4;
                ch = ch6;
                bufferedWriter = null;
                socket = null;
            }
        } catch (Exception e39) {
            throw e39;
        }
    }
}
