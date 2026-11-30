package p000;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άρρρράά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0058 {

    /* JADX INFO: renamed from: ь044C044Cь044C044C044C, reason: contains not printable characters */
    private static final String[] f339044C044C044C044C044C;

    /* JADX INFO: renamed from: ь044Cь044C044C044C044C, reason: contains not printable characters */
    private static final Object f340044C044C044C044C044C;

    /* JADX INFO: renamed from: ьь044C044C044C044C044C, reason: contains not printable characters */
    private static String f341044C044C044C044C044C = null;

    /* JADX INFO: renamed from: ььь044C044C044C044C, reason: contains not printable characters */
    private static final Set<C0045> f342044C044C044C044C;

    /* JADX INFO: renamed from: ѝ045D045D045Dѝ045Dѝ, reason: contains not printable characters */
    public static int f343045D045D045D045D = 1;

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝ045Dѝ, reason: contains not printable characters */
    public static int f344045D045D045D = 26;

    /* JADX INFO: renamed from: ѝѝ045Dѝ045D045Dѝ, reason: contains not printable characters */
    public static int f345045D045D045D = 0;

    /* JADX INFO: renamed from: ѝѝѝѝ045D045Dѝ, reason: contains not printable characters */
    public static int f346045D045D = 2;

    /* JADX INFO: renamed from: Ѫ046A046AѪ046AѪѪ, reason: contains not printable characters */
    private static byte[] f348046A046A046A;

    /* JADX INFO: renamed from: Ѫ046A046AѪѪѪѪ, reason: contains not printable characters */
    private static Set<String> f349046A046A;

    /* JADX INFO: renamed from: Ѫ046AѪ046AѪѪѪ, reason: contains not printable characters */
    private static String f350046A046A;

    /* JADX INFO: renamed from: Ѫ046AѪѪ046AѪѪ, reason: contains not printable characters */
    private static C0045[] f351046A046A;

    /* JADX INFO: renamed from: Ѫ046AѪѪѪѪѪ, reason: contains not printable characters */
    private static int[] f352046A;

    /* JADX INFO: renamed from: ѪѪ046AѪ046AѪѪ, reason: contains not printable characters */
    private static Set<C0045> f354046A046A;

    /* JADX INFO: renamed from: ѪѪ046AѪѪѪѪ, reason: contains not printable characters */
    private static Context f355046A;

    /* JADX INFO: renamed from: ѪѪѪ046A046AѪѪ, reason: contains not printable characters */
    private static List<Class<?>> f356046A046A;

    /* JADX INFO: renamed from: ѪѪѪ046AѪѪѪ, reason: contains not printable characters */
    private static String f357046A;

    /* JADX INFO: renamed from: ѪѪ046A046AѪѪѪ, reason: contains not printable characters */
    private static String f353046A046A = C0441.m1559040F040F040F("ϪϣϡϢϲϭϰϯϴЋϪІϬϲϳjϩϿЀЁЂϮϯ", (char) (C0418.m1516046D046D046D() ^ 1672317499), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828)));

    /* JADX INFO: renamed from: Ѫ046A046A046AѪѪѪ, reason: contains not printable characters */
    private static String f347046A046A046A = C0441.m1557040F040F040F040F("̪̞\fD\u0005:ɒʆrg(a!U\u0016O", (char) (C0420.m1522046D046D() ^ 831683035), (char) (C0419.m1520046D046D046D() ^ 402053607), (char) (C0420.m1522046D046D() ^ 831682822));

    /* JADX INFO: renamed from: ѪѪѪѪ046AѪѪ, reason: contains not printable characters */
    private static boolean f358046A = true;

    static {
        String[] strArr = new String[2];
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 57;
            f345045D045D045D = 10;
        }
        strArr[0] = C0441.m1557040F040F040F040F("/-S\u000e]", (char) (C0418.m1516046D046D046D() ^ 1672317564), (char) (C0421.m1523046D046D046D046D() ^ (-2116079813)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)));
        strArr[1] = C0441.m1559040F040F040F("8\u0003\f1o\ft[", (char) (C0418.m1516046D046D046D() ^ 1672317486), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)));
        f339044C044C044C044C044C = strArr;
        f342044C044C044C044C = new HashSet();
        Object obj = new Object();
        int i2 = f344045D045D045D;
        if (((f343045D045D045D045D + i2) * i2) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 47;
            f345045D045D045D = 38;
        }
        f340044C044C044C044C044C = obj;
        f354046A046A = new HashSet();
        m5130405();
    }

    /* JADX INFO: renamed from: Ѕ04050405040504050405Ѕ, reason: contains not printable characters */
    private static void m47204050405040504050405() {
    }

    /* JADX INFO: renamed from: Ѕ0405040504050405Ѕ0405, reason: contains not printable characters */
    private static List<String> m47304050405040504050405() {
        ArrayList arrayList = new ArrayList(500);
        try {
            FileReader fileReader = new FileReader(new File(C0441.m1559040F040F040F("$figT!fYid.mZjn", (char) (C0421.m1523046D046D046D046D() ^ (-2116079826)), (char) (C0418.m1516046D046D046D() ^ 1672317492))));
            try {
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            fileReader.close();
                            return arrayList;
                        }
                        if (line.endsWith(C0441.m1559040F040F040F("g.+", (char) (C0418.m1516046D046D046D() ^ 1672317679), (char) (C0420.m1522046D046D() ^ 831682822))) && (line.contains(C0441.m1557040F040F040F040F("sn:k*b )$X\u0017", (char) (C0419.m1520046D046D046D() ^ 402053535), (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0419.m1520046D046D046D() ^ 402053596))) || line.contains(C0441.m1559040F040F040F("\u0019$pO\u000ef\u0018G}jh\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079697)), (char) (C0418.m1516046D046D046D() ^ 1672317500))))) {
                            arrayList.add(line);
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
            } catch (Throwable th4) {
                if (((m515045D045D045D() + f343045D045D045D045D) * m515045D045D045D()) % f346045D045D != f345045D045D045D) {
                    f344045D045D045D = m515045D045D045D();
                    f345045D045D045D = m515045D045D045D();
                }
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        fileReader.close();
                        int i = f344045D045D045D;
                        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
                            f344045D045D045D = 35;
                            f345045D045D045D = 10;
                        }
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        } catch (Throwable unused) {
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: Ѕ0405040504050405ЅЅ, reason: contains not printable characters */
    private static void m4740405040504050405(C0035 c0035, C0031 c0031) throws Exception {
        List<String> listM47304050405040504050405 = m47304050405040504050405();
        CRC32 crc32 = new CRC32();
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 12;
            f345045D045D045D = 46;
        }
        Iterator<String> it = listM47304050405040504050405.iterator();
        while (it.hasNext()) {
            m50704050405(c0035, crc32, it.next(), c0031);
            int i2 = f344045D045D045D;
            if (((f343045D045D045D045D + i2) * i2) % f346045D045D != f345045D045D045D) {
                f344045D045D045D = m515045D045D045D();
                f345045D045D045D = m515045D045D045D();
            }
        }
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("ѐЩӗͶȠǭ߃ڜ٥̖ͱȱǣȹԿP\u05cfќԘܨۭҍ˻", (char) (C0419.m1520046D046D046D() ^ 402053448), (char) (C0420.m1522046D046D() ^ 831682821))).getMethod(C0441.m1557040F040F040F040F("ҡҢ@ECGDIGKҫINLPMRPT", (char) (C0419.m1520046D046D046D() ^ 402053533), (char) (C0418.m1516046D046D046D() ^ 1672317555), (char) (C0420.m1522046D046D() ^ 831682816)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1557040F040F040F040F("̑˿̚ː˽\u038d\u038dΡ̓ΏȋȜȟƺǸ\u0002ʠʖɉɿĝĞı", (char) (C0419.m1520046D046D046D() ^ 402053495), (char) (C0420.m1522046D046D() ^ 831682842), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).getMethod(C0441.m1557040F040F040F040F("Ε1648Κ6;9=Ο;@>B?DBF", (char) (C0421.m1523046D046D046D046D() ^ (-2116079831)), (char) (C0419.m1520046D046D046D() ^ 402053456), (char) (C0419.m1520046D046D046D() ^ 402053599)), new Class[0]).invoke(c0031, new Object[0])).intValue() | 2));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: Ѕ040504050405Ѕ0405Ѕ, reason: contains not printable characters */
    private static void m4750405040504050405() {
    }

    /* JADX INFO: renamed from: Ѕ040504050405ЅЅ0405, reason: contains not printable characters */
    private static void m4760405040504050405(byte[] bArr) {
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 54;
            f345045D045D045D = m515045D045D045D();
        }
        bArr[0] = -64;
        bArr[1] = -8;
        int i2 = f344045D045D045D;
        if (((f343045D045D045D045D + i2) * i2) % m514045D045D045D045D() != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = 85;
        }
        bArr[2] = -27;
        bArr[3] = C0444.f1666040C040C040C;
    }

    /* JADX INFO: renamed from: Ѕ04050405Ѕ04050405Ѕ, reason: contains not printable characters */
    private static void m4770405040504050405() {
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = 60;
        }
    }

    /* JADX INFO: renamed from: Ѕ04050405Ѕ0405Ѕ0405, reason: contains not printable characters */
    public static void m4780405040504050405(Context context) throws Exception {
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("ƃźŶŵƃżŽźŽƒůƉŭűŰ`ŢŶŵşųŝű", (char) (C0418.m1516046D046D046D() ^ 1672317578), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getMethod(C0441.m1557040F040F040F040F("ψχad`bς\\_[]X[WYι", (char) (C0421.m1523046D046D046D046D() ^ (-2116079738)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079758)), (char) (C0420.m1522046D046D() ^ 831682817)), new Class[0]).invoke(null, new Object[0]);
                if (!f358046A) {
                    try {
                        Class.forName(C0441.m1557040F040F040F040F("ЯλьӠգױڇܙޑºĬÛĴǍɡy͝ІҚԮ֢ءֵ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079785)), (char) (C0419.m1520046D046D046D() ^ 402053551), (char) (C0419.m1520046D046D046D() ^ 402053596))).getMethod(C0441.m1559040F040F040F("̡̠HKFJ̛̚BE@D>A<@", (char) (C0421.m1523046D046D046D046D() ^ (-2116079767)), (char) (C0419.m1520046D046D046D() ^ 402053599)), Class.forName(C0441.m1559040F040F040F("\u0010oA.x=b*<\u000b\u0012o16.@ 8\u001d)W\u00104", (char) (C0419.m1520046D046D046D() ^ 402053621), (char) (1672317489 ^ C0418.m1516046D046D046D())))).invoke(null, context);
                        return;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                try {
                    Class.forName(C0441.m1557040F040F040F040F("ѦѢѓїѺѸѮѰшѢдѓьѕщDҕҮҢґҺҩҲ", (char) (C0420.m1522046D046D() ^ 831682985), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)), (char) (C0420.m1522046D046D() ^ 831682823))).getMethod(C0441.m1557040F040F040F040F("Ϭ\u0015p8{mAV Ո\t5\u0005@O=O@ϲ", (char) (C0418.m1516046D046D046D() ^ 1672317472), (char) (C0421.m1523046D046D046D046D() ^ (-2116079812)), (char) (C0420.m1522046D046D() ^ 831682821)), Class.forName(C0441.m1559040F040F040F("*}#+&\u0010nY\u0010{%b\u000e|\u0018,", (char) (C0419.m1520046D046D046D() ^ 402053604), (char) (C0418.m1516046D046D046D() ^ 1672317489))), Class.forName(C0441.m1557040F040F040F040F("}\u000f0\u0011[o`\u0002C\u000b\u0014q@Z\u0018\u0013", (char) (C0420.m1522046D046D() ^ 831682962), (char) (C0418.m1516046D046D046D() ^ 1672317675), (char) (C0420.m1522046D046D() ^ 831682819))), Class.forName(C0441.m1557040F040F040F040F("zK\u0004EF\\UE$\u0006t6K/) \u0011uWN!\u00065", (char) (C0419.m1520046D046D046D() ^ 402053608), (char) (C0420.m1522046D046D() ^ 831683049), (char) (1672317489 ^ C0418.m1516046D046D046D())))).invoke(null, f353046A046A, f347046A046A046A, context);
                    int i = f344045D045D045D;
                    int i2 = f343045D045D045D045D;
                    int i3 = f346045D045D;
                    int i4 = ((i + i2) * i) % i3;
                    int i5 = f345045D045D045D;
                    if (i4 != i5) {
                        if (((i2 + i) * i) % i3 != i5) {
                            f344045D045D045D = m515045D045D045D();
                            f345045D045D045D = m515045D045D045D();
                        }
                        f344045D045D045D = m515045D045D045D();
                        f345045D045D045D = m515045D045D045D();
                        return;
                    }
                    return;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (Exception e4) {
            Class.forName(C0441.m1559040F040F040F("ȥȶƂӣ٧ڎصݠ߃ձӊ҈ҸмĮ\u000f\u0092Ж͟ېۺψΈ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079639)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)))).getMethod(C0441.m1557040F040F040F040F("҆҇҈&+)-*/-1ґҒ", (char) (C0418.m1516046D046D046D() ^ 1672317529), (char) (831682821 ^ C0420.m1522046D046D()), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), Class.forName(C0441.m1557040F040F040F040F("'8`eE\u001f&NZ;t$@Xsw\f1<", (char) (C0421.m1523046D046D046D046D() ^ (-2116079847)), (char) (C0418.m1516046D046D046D() ^ 1672317534), (char) (C0418.m1516046D046D046D() ^ 1672317491)))).invoke(null, e4);
        }
        try {
            Class.forName(C0441.m1559040F040F040F("ȥȶƂӣ٧ڎصݠ߃ձӊ҈ҸмĮ\u000f\u0092Ж͟ېۺψΈ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079639)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827)))).getMethod(C0441.m1557040F040F040F040F("҆҇҈&+)-*/-1ґҒ", (char) (C0418.m1516046D046D046D() ^ 1672317529), (char) (831682821 ^ C0420.m1522046D046D()), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), Class.forName(C0441.m1557040F040F040F040F("'8`eE\u001f&NZ;t$@Xsw\f1<", (char) (C0421.m1523046D046D046D046D() ^ (-2116079847)), (char) (C0418.m1516046D046D046D() ^ 1672317534), (char) (C0418.m1516046D046D046D() ^ 1672317491)))).invoke(null, e4);
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        } catch (Exception e6) {
            throw e6;
        }
    }

    /* JADX INFO: renamed from: Ѕ04050405Ѕ0405ЅЅ, reason: contains not printable characters */
    private static void m479040504050405(String str, C0035 c0035, C0031 c0031) throws Exception {
        File file = new File(str);
        if (!file.exists() || new C0012().m1360414041404140414(file, new C0045[]{new C0045(C0441.m1559040F040F040F("Ĺ@+\u0001L+R5g%\u000f'[dj\u001bQ", (char) (C0418.m1516046D046D046D() ^ 1672317582), (char) (C0419.m1520046D046D046D() ^ 402053598)).getBytes())}) == -1) {
            return;
        }
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("ǵǬǨǧǵǮǯǬǯȄǡǻǟǣǢSǔǓǧǦǥǏǣ", (char) (C0418.m1516046D046D046D() ^ 1672317612), (char) (C0420.m1522046D046D() ^ 831682820))).getMethod(C0441.m1559040F040F040F("ɒɋ\u0004p5\u0015-9\u0011hօ@\u0013\u001a%\u007f(?z", (char) (C0419.m1520046D046D046D() ^ 402053434), (char) (C0419.m1520046D046D046D() ^ 402053587)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1559040F040F040F("ͼ͵ͯͰͼͷͶ͵Ͷ\u038dͨ΄ͦͬͩ_͛ͮͯͬͪ͘͜", (char) (C0418.m1516046D046D046D() ^ 1672317557), (char) (C0420.m1522046D046D() ^ 831682816))).getMethod(C0441.m1557040F040F040F040F("Ӯ\r\u0012\u0010\u0014ӳ\u0012\u0017\u0015\u0019Ӹ\u0017\u001c\u001a\u001e\u001b \u001e\"", (char) (C0418.m1516046D046D046D() ^ 1672317477), (char) (C0418.m1516046D046D046D() ^ 1672317693), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), new Class[0]).invoke(c0031, new Object[0])).intValue() | 12));
                C0018 c0018M3480405040504050405 = c0035.m3480405040504050405(EnumC0049.f313046A046A);
                EnumC0001 enumC0001 = EnumC0001.f0046A046A046A046A;
                int i = f344045D045D045D;
                int i2 = f343045D045D045D045D;
                int i3 = (i + i2) * i;
                int i4 = f346045D045D;
                if (i3 % i4 != f345045D045D045D) {
                    f344045D045D045D = 67;
                    f345045D045D045D = 0;
                    if (((i2 + 67) * 67) % i4 != 0) {
                        f344045D045D045D = 41;
                        f345045D045D045D = m515045D045D045D();
                    }
                }
                c0018M3480405040504050405.m18704050405040504050405(enumC0001, null);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: Ѕ04050405ЅЅ04050405, reason: contains not printable characters */
    private static void m4800405040504050405(InterfaceC0016 interfaceC0016) throws Exception {
        try {
            Class.forName(C0441.m1559040F040F040F("ѕюьэѝјћњяѦхѡчэюFєўіїѡѢњ", (char) (C0420.m1522046D046D() ^ 831682968), (char) (C0418.m1516046D046D046D() ^ 1672317493))).getMethod(C0441.m1559040F040F040F("գՄQ1z\u001dze\u001c@ʮ\\\r\u000f\u001fܼ", (char) (C0419.m1520046D046D046D() ^ 402053408), (char) (C0419.m1520046D046D046D() ^ 402053598)), new Class[0]).invoke(null, new Object[0]);
            int i = f344045D045D045D;
            if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
                f344045D045D045D = m515045D045D045D();
                f345045D045D045D = m515045D045D045D();
            }
            int i2 = f344045D045D045D;
            if (((f343045D045D045D045D + i2) * i2) % f346045D045D != m516045D045D045D()) {
                f344045D045D045D = 46;
                f343045D045D045D045D = m515045D045D045D();
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01de A[EDGE_INSN: B:80:0x01de->B:42:0x01de BREAK  A[LOOP:1: B:16:0x00c8->B:41:0x01d6], PHI: r3 r5
  0x01de: PHI (r3v40 int) = (r3v23 int), (r3v24 int), (r3v23 int), (r3v25 int) binds: [B:9:0x007c, B:63:0x01de, B:11:0x00a6, B:80:0x01de] A[DONT_GENERATE, DONT_INLINE]
  0x01de: PHI (r5v31 int) = (r5v14 int), (r5v15 int), (r5v14 int), (r5v16 int) binds: [B:9:0x007c, B:63:0x01de, B:11:0x00a6, B:80:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: Ѕ04050405ЅЅ0405Ѕ, reason: contains not printable characters */
    private static void m481040504050405(C0035 c0035, C0031 c0031) throws Throwable {
        int i;
        int i2;
        File[] fileArrListFiles = new File(C0441.m1559040F040F040F("\u0007GHD7", (char) (C0421.m1523046D046D046D046D() ^ (-2116079758)), (char) (C0420.m1522046D046D() ^ 831682817))).listFiles();
        int i3 = 831682821;
        int i4 = 0;
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i5 = 0;
            while (i5 < length) {
                File file = fileArrListFiles[i5];
                try {
                    if (((Boolean) Class.forName(C0441.m1557040F040F040F040F("f\u001a&\u001d?h9\n^,\u0015\u0003", (char) (C0418.m1516046D046D046D() ^ 1672317621), (char) (C0418.m1516046D046D046D() ^ 1672317607), (char) (C0420.m1522046D046D() ^ i3))).getMethod(C0441.m1559040F040F040F("V_/S[MJZTV\\", (char) (C0419.m1520046D046D046D() ^ 402053449), (char) (C0419.m1520046D046D046D() ^ 402053596)), new Class[i4]).invoke(file, new Object[i4])).booleanValue()) {
                        try {
                            Integer.parseInt(file.getName());
                            File file2 = new File(file, C0441.m1559040F040F040F("gpfmimc", (char) (C0421.m1523046D046D046D046D() ^ (-2116079655)), (char) (C0420.m1522046D046D() ^ 831682819)));
                            if (file2.exists()) {
                                int iM515045D045D045D = m515045D045D045D();
                                if ((iM515045D045D045D * (f343045D045D045D045D + iM515045D045D045D)) % f346045D045D != 0) {
                                    f344045D045D045D = m515045D045D045D();
                                    f345045D045D045D = 7;
                                }
                                BufferedReader bufferedReader = new BufferedReader(new FileReader(file2));
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    String[] strArr = f339044C044C044C044C044C;
                                    int i6 = f344045D045D045D;
                                    if (((f343045D045D045D045D + i6) * i6) % f346045D045D != m516045D045D045D()) {
                                        f344045D045D045D = m515045D045D045D();
                                        f345045D045D045D = 77;
                                    }
                                    int length2 = strArr.length;
                                    int i7 = i4;
                                    while (i7 < length2) {
                                        if (m486040504050405(line, strArr[i7])) {
                                            i2 = i3;
                                            try {
                                                int iIntValue = ((Integer) Class.forName(C0441.m1559040F040F040F("̗̙̮̩̘̏̆̆̅̐̒̏̑̕̕\fˮ˭̅̄̇˱̉", (char) (C0418.m1516046D046D046D() ^ 1672317594), (char) (C0418.m1516046D046D046D() ^ 1672317492))).getMethod(C0441.m1557040F040F040F040F("пYc^WеWYlmѓmgbke?:C", (char) (C0421.m1523046D046D046D046D() ^ (-2116079858)), (char) (C0418.m1516046D046D046D() ^ 1672317494), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))), new Class[i4]).invoke(c0031, new Object[i4])).intValue() | 69;
                                                Class<?> cls = Class.forName(C0441.m1557040F040F040F040F("ӼӵӳӴԄӿԂԁԆԝӼԘӾԄԅ~ӻӼԒԓԔԀԖ", (char) (C0418.m1516046D046D046D() ^ 1672317563), (char) (C0418.m1516046D046D046D() ^ 1672317636), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
                                                i = i4;
                                                String strM1557040F040F040F040F = C0441.m1557040F040F040F040F("͙͘qtprmpln͏hkgidgce", (char) (C0420.m1522046D046D() ^ 831682880), (char) (C0421.m1523046D046D046D046D() ^ (-2116079778)), (char) (C0420.m1522046D046D() ^ 831682818));
                                                Class<?>[] clsArr = new Class[1];
                                                clsArr[i] = Integer.TYPE;
                                                try {
                                                    try {
                                                        cls.getMethod(strM1557040F040F040F040F, clsArr).invoke(c0031, Integer.valueOf(iIntValue));
                                                        try {
                                                            c0035.m3480405040504050405(EnumC0049.f313046A046A).m18704050405040504050405(EnumC0001.f4046A046A, null);
                                                        } catch (IOException | NumberFormatException unused) {
                                                        }
                                                    } catch (InvocationTargetException e) {
                                                        throw e.getCause();
                                                    }
                                                } catch (IOException | NumberFormatException unused2) {
                                                }
                                            } catch (IOException | NumberFormatException unused3) {
                                                i = i4;
                                            } catch (InvocationTargetException e2) {
                                                throw e2.getCause();
                                            }
                                        } else {
                                            i2 = i3;
                                            i = i4;
                                        }
                                        i7++;
                                        i3 = i2;
                                        i4 = i;
                                    }
                                    i = i4;
                                    i4 = i;
                                }
                                i2 = i3;
                                i = i4;
                            } else {
                                i2 = i3;
                                i = i4;
                            }
                        } catch (IOException | NumberFormatException unused4) {
                        }
                    } else {
                        i2 = i3;
                        i = i4;
                    }
                    i5++;
                    i3 = i2;
                    i4 = i;
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
        }
        int i8 = i4;
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("ąüø÷ąþÿüÿĔñċïóòaäã÷öõßó", (char) (C0420.m1522046D046D() ^ 831683048), (char) (C0420.m1522046D046D() ^ 831682820))).getMethod(C0441.m1559040F040F040F("ѹպ6(\u0003AO\t/(̀c9B\u001fzVC\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079808)), (char) (C0420.m1522046D046D() ^ i3)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1557040F040F040F040F("Эцդڅ\u07b5ߐŲʑζϭӬبܮݔô(̫̊ѡւڣگߥ", (char) (C0418.m1516046D046D046D() ^ 1672317508), (char) (C0419.m1520046D046D046D() ^ 402053434), (char) (C0418.m1516046D046D046D() ^ 1672317491))).getMethod(C0441.m1559040F040F040F("мY^\\`с^cQUжSXVZWljn", (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))), new Class[i8]).invoke(c0031, new Object[i8])).intValue() | 2));
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX INFO: renamed from: Ѕ04050405ЅЅЅ0405, reason: contains not printable characters */
    private static void m482040504050405() {
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ040504050405Ѕ, reason: contains not printable characters */
    private static void m4830405040504050405() {
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ04050405Ѕ0405, reason: contains not printable characters */
    private static void m4840405040504050405() {
        if (((m515045D045D045D() + f343045D045D045D045D) * m515045D045D045D()) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 27;
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ04050405ЅЅ, reason: contains not printable characters */
    public static void m485040504050405(C0035 c0035, C0031 c0031) {
        if (((m515045D045D045D() + f343045D045D045D045D) * m515045D045D045D()) % f346045D045D != m516045D045D045D()) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ0405Ѕ0405Ѕ, reason: contains not printable characters */
    public static boolean m486040504050405(String str, String str2) {
        int i = f344045D045D045D;
        if ((i * (f343045D045D045D045D + i)) % f346045D045D != 0) {
            f344045D045D045D = 13;
            f345045D045D045D = m515045D045D045D();
        }
        String lowerCase = str.toLowerCase();
        StringBuilder sb = new StringBuilder();
        char cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079625));
        int i2 = f344045D045D045D;
        if (((f343045D045D045D045D + i2) * i2) % f346045D045D != m516045D045D045D()) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
        return Pattern.matches(sb.append(C0441.m1557040F040F040F040F("Z>\u0005](", cM1523046D046D046D046D, (char) (C0421.m1523046D046D046D046D() ^ (-2116079716)), (char) (C0419.m1520046D046D046D() ^ 402053597))).append(str2).append(C0441.m1557040F040F040F040F("guX}\u0016", (char) (C0419.m1520046D046D046D() ^ 402053416), (char) (C0420.m1522046D046D() ^ 831682975), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).toString(), lowerCase);
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ0405ЅЅ0405, reason: contains not printable characters */
    private static void m487040504050405() {
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: Ѕ0405ЅЅ04050405Ѕ, reason: contains not printable characters */
    private static void m488040504050405() {
        if (((f344045D045D045D + m517045D045D045D()) * f344045D045D045D) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 32;
            f345045D045D045D = 28;
        }
    }

    /* JADX INFO: renamed from: Ѕ0405ЅЅ0405Ѕ0405, reason: contains not printable characters */
    private static void m489040504050405(byte[] bArr) {
        int iM515045D045D045D = m515045D045D045D();
        if ((iM515045D045D045D * (f343045D045D045D045D + iM515045D045D045D)) % f346045D045D != 0) {
            f344045D045D045D = 38;
            f345045D045D045D = m515045D045D045D();
        }
        if (((f344045D045D045D + m517045D045D045D()) * f344045D045D045D) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
        bArr[0] = -33;
        bArr[1] = 44;
        bArr[2] = -26;
        bArr[3] = -85;
    }

    /* JADX INFO: renamed from: Ѕ0405ЅЅЅ04050405, reason: contains not printable characters */
    public static void m490040504050405() throws Exception {
        try {
            Class.forName(C0441.m1557040F040F040F040F("ͳ˭ȮӔߵމ߅Օչ߁ޏޮߏ۠ж%ʐȎǼ۰\u07b8Ѻڲ", (char) (C0419.m1520046D046D046D() ^ 402053630), (char) (C0420.m1522046D046D() ^ 831682934), (char) (C0419.m1520046D046D046D() ^ 402053598))).getMethod(C0441.m1559040F040F040F("ɻɴ<({Nٷެ8@:\u001dGEY<", (char) (C0418.m1516046D046D046D() ^ 1672317681), (char) (C0419.m1520046D046D046D() ^ 402053587)), Class.forName(C0441.m1557040F040F040F040F("^t!\u0002\u0001$))\u000e\t\u0010E6'\b24\u0019\u0003\u0014j`*", (char) (C0419.m1520046D046D046D() ^ 402053543), (char) (C0421.m1523046D046D046D046D() ^ (-2116079735)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))))).invoke(null, null);
            int i = f344045D045D045D;
            int iM514045D045D045D045D = ((f343045D045D045D045D + i) * i) % m514045D045D045D045D();
            int i2 = f345045D045D045D;
            if (iM514045D045D045D045D != i2) {
                int i3 = f344045D045D045D;
                if (((f343045D045D045D045D + i3) * i3) % f346045D045D != i2) {
                    f344045D045D045D = 98;
                    f345045D045D045D = 22;
                }
                f344045D045D045D = m515045D045D045D();
                f345045D045D045D = 87;
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: Ѕ0405ЅЅЅ0405Ѕ, reason: contains not printable characters */
    private static void m49104050405(C0035 c0035, C0031 c0031) throws Exception {
        if (C0040.m372047D047D047D047D047D()) {
            return;
        }
        try {
            C0010 c0010 = new C0010(c0035, f352046A, ((Integer) Class.forName(C0441.m1559040F040F040F("ӻӴӲӳԃӾԁԀԅԜӻԗӽԃԄ}ӺӻԑԒԓӿԕ", (char) (C0418.m1516046D046D046D() ^ 1672317611), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).getMethod(C0441.m1559040F040F040F("Е2759К7<:>П<A?C@ECG", (char) (C0420.m1522046D046D() ^ 831682817), (char) (C0420.m1522046D046D() ^ 831682818)), new Class[0]).invoke(c0031, new Object[0])).intValue());
            c0010.setPriority(10);
            c0010.start();
            c0010.join();
            if (((f344045D045D045D + m517045D045D045D()) * f344045D045D045D) % f346045D045D != f345045D045D045D) {
                int iM515045D045D045D = m515045D045D045D();
                f344045D045D045D = iM515045D045D045D;
                f345045D045D045D = 36;
                if (((f343045D045D045D045D + iM515045D045D045D) * iM515045D045D045D) % f346045D045D != 36) {
                    f344045D045D045D = 20;
                    f345045D045D045D = m515045D045D045D();
                }
            }
            try {
                Class.forName(C0441.m1557040F040F040F040F("̪˃͡ȂʪɅèƇޥݜߛڗܕڻ՜gҪыԁ\u03a2лχɽ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079690)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0418.m1516046D046D046D() ^ 1672317490))).getMethod(C0441.m1557040F040F040F040F("Аϓ!g\u001fT\u0013I\u0001FŞ7u%j\u0019W\u0017L", (char) (C0420.m1522046D046D() ^ 831682820), (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (1672317490 ^ C0418.m1516046D046D046D())), Integer.TYPE).invoke(c0031, Integer.valueOf(c0010.m1170405040504050405()));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: Ѕ0405ЅЅЅЅ0405, reason: contains not printable characters */
    private static void m49204050405() {
        int i = f344045D045D045D;
        if ((i * (m517045D045D045D() + i)) % f346045D045D != 0) {
            f344045D045D045D = 6;
            f345045D045D045D = 92;
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405040504050405Ѕ, reason: contains not printable characters */
    private static void m4930405040504050405() {
        if (((m515045D045D045D() + f343045D045D045D045D) * m515045D045D045D()) % m514045D045D045D045D() != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: ЅЅ040504050405Ѕ0405, reason: contains not printable characters */
    private static ZipInputStream m4940405040504050405(ZipInputStream zipInputStream, String str) throws IOException {
        ZipEntry nextEntry;
        do {
            int i = f344045D045D045D;
            int i2 = f343045D045D045D045D;
            int i3 = (i + i2) * i;
            int i4 = f346045D045D;
            if (i3 % i4 != f345045D045D045D) {
                f344045D045D045D = 51;
                f345045D045D045D = 88;
                if ((51 * (i2 + 51)) % i4 != 0) {
                    f344045D045D045D = m515045D045D045D();
                    f345045D045D045D = 86;
                }
            }
            nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return null;
            }
        } while (!nextEntry.getName().equals(str));
        return zipInputStream;
    }

    /* JADX INFO: renamed from: ЅЅ040504050405ЅЅ, reason: contains not printable characters */
    private static void m495040504050405(C0035 c0035, C0031 c0031) {
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 24;
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: ЅЅ04050405Ѕ0405Ѕ, reason: contains not printable characters */
    private static String m496040504050405() {
        String[] strArrM344047D047D047D047D = C0034.m344047D047D047D047D(C0441.m1559040F040F040F("\u0011QRNA\fO@F?\u0007JJ6HHE", (char) (C0418.m1516046D046D046D() ^ 1672317499), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        int i = f344045D045D045D;
        if ((i * (f343045D045D045D045D + i)) % f346045D045D != 0) {
            f344045D045D045D = 31;
            f345045D045D045D = m515045D045D045D();
        }
        if (strArrM344047D047D047D047D == null) {
            return null;
        }
        int i2 = f344045D045D045D;
        if (((f343045D045D045D045D + i2) * i2) % f346045D045D != m516045D045D045D()) {
            f344045D045D045D = 10;
            f345045D045D045D = 22;
        }
        for (String str : strArrM344047D047D047D047D) {
            if (str.toLowerCase().contains(C0441.m1559040F040F040F("klb^", (char) (C0419.m1520046D046D046D() ^ 402053598), (char) (C0419.m1520046D046D046D() ^ 402053595)))) {
                return str.substring(str.indexOf(C0441.m1559040F040F040F(" ", (char) (C0419.m1520046D046D046D() ^ 402053463), (char) (C0419.m1520046D046D046D() ^ 402053587))) + 1).trim();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ЅЅ04050405ЅЅ0405, reason: contains not printable characters */
    private static void m497040504050405() {
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % m514045D045D045D045D() != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = 12;
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405Ѕ04050405Ѕ, reason: contains not printable characters */
    private static void m498040504050405() {
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 4;
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405Ѕ0405Ѕ0405, reason: contains not printable characters */
    public static void m499040504050405() throws Exception {
        try {
            Class.forName(C0441.m1559040F040F040F("͚͍͚͓͔͔͈͇͑͌͑ͩ͆̈́͠;̴̹͍̳͌͋͊", (char) (C0419.m1520046D046D046D() ^ 402053560), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("Ҍ7:59361Eғ>A<@Ҏ9LGK", (char) (C0420.m1522046D046D() ^ 831682951), (char) (C0419.m1520046D046D046D() ^ 402053594)), Class.forName(C0441.m1557040F040F040F040F("2>3@<5/w,75:*27o\u0004/-2\"4/", (char) (C0418.m1516046D046D046D() ^ 1672317464), (char) (C0418.m1516046D046D046D() ^ 1672317512), (char) (C0420.m1522046D046D() ^ 831682817)))).invoke(null, null);
            int i = f344045D045D045D;
            int i2 = f343045D045D045D045D;
            int i3 = (i + i2) * i;
            int i4 = f346045D045D;
            if (i3 % i4 != f345045D045D045D) {
                f344045D045D045D = 23;
                f345045D045D045D = 87;
            }
            int i5 = f344045D045D045D;
            if ((i5 * (i2 + i5)) % i4 != 0) {
                f344045D045D045D = m515045D045D045D();
                f345045D045D045D = 87;
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405Ѕ0405ЅЅ, reason: contains not printable characters */
    private static void m50004050405(File file, C0035 c0035, C0031 c0031) throws Exception {
        if (file != null) {
            try {
                if (((Boolean) Class.forName(C0441.m1557040F040F040F040F("9,ONDvI >\u001cj\u001f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079747)), (char) (C0420.m1522046D046D() ^ 831683017), (char) (C0418.m1516046D046D046D() ^ 1672317489))).getMethod(C0441.m1559040F040F040F("{\u0007Tz\t|w\n\n\u000e\u0012", (char) (C0420.m1522046D046D() ^ 831682925), (char) (C0420.m1522046D046D() ^ 831682816)), new Class[0]).invoke(file, new Object[0])).booleanValue()) {
                    File[] fileArrListFiles = file.listFiles();
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file2 = fileArrListFiles[i];
                        try {
                            try {
                                if (((Boolean) Class.forName(C0441.m1557040F040F040F040F("+xj)PdBWKC!q", (char) (C0421.m1523046D046D046D046D() ^ (-2116079717)), (char) (C0420.m1522046D046D() ^ 831682905), (char) (C0420.m1522046D046D() ^ 831682822))).getMethod(C0441.m1559040F040F040F("s|Pt\u0001rs\u0004qs}", (char) (C0420.m1522046D046D() ^ 831682953), (char) (C0419.m1520046D046D046D() ^ 402053594)), new Class[0]).invoke(file2, new Object[0])).booleanValue()) {
                                    m50004050405(file2, c0035, c0031);
                                } else {
                                    String lowerCase = file2.getName().toLowerCase();
                                    char cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079738));
                                    int iM1520046D046D046D = C0419.m1520046D046D046D();
                                    int i2 = f344045D045D045D;
                                    if (((f343045D045D045D045D + i2) * i2) % f346045D045D != m516045D045D045D()) {
                                        f344045D045D045D = 90;
                                        f345045D045D045D = m515045D045D045D();
                                    }
                                    if (lowerCase.endsWith(C0441.m1557040F040F040F040F("eT\u0015", cM1523046D046D046D046D, (char) (iM1520046D046D046D ^ 402053543), (char) (C0420.m1522046D046D() ^ 831682821)))) {
                                        m479040504050405(file2.getAbsolutePath(), c0035, c0031);
                                    }
                                }
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } catch (Exception unused) {
                        }
                        i++;
                        int i3 = f344045D045D045D;
                        if (((f343045D045D045D045D + i3) * i3) % f346045D045D != f345045D045D045D) {
                            f344045D045D045D = 91;
                            f345045D045D045D = 24;
                        }
                    }
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            } catch (Exception e3) {
                throw e3;
            }
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405ЅЅ04050405, reason: contains not printable characters */
    public static void m501040504050405(Context context) throws Exception {
        C0031 c0031 = new C0031(0);
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = 44;
        }
        if (context == null) {
            context = m51104050405();
        }
        f355046A = context;
        C0035 c0035 = new C0035();
        try {
            m49104050405(c0035, c0031);
        } catch (Exception unused) {
        }
        m50604050405(c0035, c0031);
        m481040504050405(c0035, c0031);
        m5120405(c0035, c0031);
        m50204050405(c0035, c0031);
        m4740405040504050405(c0035, c0031);
        try {
            if ((((Integer) Class.forName(C0441.m1559040F040F040F("ѸѯѫѪҀѹѺѷѲ҇ѤѾѪѮѭcїіѪѩѰњѮ", (char) (C0418.m1516046D046D046D() ^ 1672317583), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)))).getMethod(C0441.m1559040F040F040F("ˈ`c_a˃[^Z\\ʾVYUWRUQS", (char) (C0421.m1523046D046D046D046D() ^ (-2116079741)), (char) (C0418.m1516046D046D046D() ^ 1672317495)), new Class[0]).invoke(c0031, new Object[0])).intValue() & 4) > 0) {
                try {
                    Class.forName(C0441.m1559040F040F040F("ПИВГЧТСРЩрЛзСЧФ\u001cОдбвзУР", (char) (C0418.m1516046D046D046D() ^ 1672317526), (char) (C0420.m1522046D046D() ^ 831682817))).getDeclaredMethod(C0441.m1559040F040F040F("י\t\u000e\u000b\u0011\r\u0012\u000f\u0015עף\u0013\u0018\u0015\u001b\u0017\u001c\u0019\u001f", (char) (C0419.m1520046D046D046D() ^ 402053425), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), Class.forName(C0441.m1559040F040F040F("ԭԦԤԥԵ\u0530ԳԲԷՎԭՉԯԵԶ0ԬԭՃԯ\u0530ԱԲ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079715)), (char) ((-2116079837) ^ C0421.m1523046D046D046D046D())))).invoke(null, c0035);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } else {
                try {
                    Class.forName(C0441.m1557040F040F040F040F("ΪΣΡ\u03a2βέΰίδϋΪφάβγ*Ωοπρςήί", (char) (C0418.m1516046D046D046D() ^ 1672317511), (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getDeclaredMethod(C0441.m1557040F040F040F040F("ʭVfX\u0002ʄ\u0018vxsF;\u00189ݻU}3l", (char) (C0418.m1516046D046D046D() ^ 1672317592), (char) (C0419.m1520046D046D046D() ^ 402053489), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), new Class[0]).invoke(null, new Object[0]);
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405ЅЅ0405Ѕ, reason: contains not printable characters */
    private static void m50204050405(C0035 c0035, C0031 c0031) throws Exception {
        try {
            try {
                for (Map.Entry entry : ((Map) Class.forName(C0441.m1559040F040F040F(">6L8}=3AC\u000b1XKM?H", (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0419.m1520046D046D046D() ^ 402053595))).getMethod(C0441.m1557040F040F040F040F("\u0013\u0012\"\u0014\u001e'", (char) (C0418.m1516046D046D046D() ^ 1672317457), (char) (C0420.m1522046D046D() ^ 831682949), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), new Class[0]).invoke(null, new Object[0])).entrySet()) {
                    String[] strArr = f339044C044C044C044C044C;
                    int length = strArr.length;
                    int i = 0;
                    while (i < length) {
                        String str = strArr[i];
                        if (entry.getValue() != null && m486040504050405((String) entry.getValue(), str)) {
                            try {
                                try {
                                    Class.forName(C0441.m1557040F040F040F040F("˧ΰɂăިٳܚةӲΙɌƈȂØݞ\nӈϙӃ̈́șĕݐ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079629)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079626)), (char) (C0419.m1520046D046D046D() ^ 402053597))).getMethod(C0441.m1559040F040F040F("͖͗ornpknjl͍fiegbeac", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0419.m1520046D046D046D() ^ 402053599)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1557040F040F040F040F("дЕЋϤϬοҺґҎҍфјԖԔӭ^ҳ֪֜փռՀՎ", (char) (C0419.m1520046D046D046D() ^ 402053548), (char) (C0419.m1520046D046D046D() ^ 402053580), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("ӬBx\u0011\u001cʁC\u00175\u0018νs-,3\rDO\n", (char) (C0420.m1522046D046D() ^ 831683032), (char) (C0420.m1522046D046D() ^ 831682821)), new Class[0]).invoke(c0031, new Object[0])).intValue() | 20));
                                    c0035.m3480405040504050405(EnumC0049.f313046A046A).m18704050405040504050405(EnumC0001.f5046A046A046A, null);
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        }
                        i++;
                        int i2 = f344045D045D045D;
                        if (((f343045D045D045D045D + i2) * i2) % f346045D045D != f345045D045D045D) {
                            f344045D045D045D = m515045D045D045D();
                            f345045D045D045D = m515045D045D045D();
                        }
                    }
                }
                try {
                    int iIntValue = ((Integer) Class.forName(C0441.m1559040F040F040F("ьхуфєяђёіѭьѨюєѕMыьѢѣѤѐѦ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079702)), (char) (C0419.m1520046D046D046D() ^ 402053593))).getMethod(C0441.m1559040F040F040F("А+.*,Ћ&)%'І!$ \"\u001d \u001c\u001e", (char) (C0419.m1520046D046D046D() ^ 402053593), (char) (C0418.m1516046D046D046D() ^ 1672317495)), new Class[0]).invoke(c0031, new Object[0])).intValue();
                    int i3 = f344045D045D045D;
                    if ((i3 * (f343045D045D045D045D + i3)) % f346045D045D != 0) {
                        f344045D045D045D = m515045D045D045D();
                        f345045D045D045D = 80;
                    }
                    try {
                        Class.forName(C0441.m1557040F040F040F040F("ɭɤɠɟɭɦɧɤɧɼəɳɗɛɚLɌɋɟɞɝɇɛ", (char) (C0418.m1516046D046D046D() ^ 1672317511), (char) (C0420.m1522046D046D() ^ 831683037), (char) (C0418.m1516046D046D046D() ^ 1672317494))).getMethod(C0441.m1559040F040F040F("βʫ'MT4\u000e\\4Eӥa4=Fb\u000b\u001cY", (char) (C0419.m1520046D046D046D() ^ 402053610), (char) (C0420.m1522046D046D() ^ 831682824)), Integer.TYPE).invoke(c0031, Integer.valueOf(iIntValue | 2));
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (Exception e5) {
                throw e5;
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    /* JADX INFO: renamed from: ЅЅ0405ЅЅЅ0405, reason: contains not printable characters */
    private static void m50304050405() {
        int i = f344045D045D045D;
        if ((i * (m517045D045D045D() + i)) % m514045D045D045D045D() != 0) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
    }

    /* JADX INFO: renamed from: ЅЅЅ040504050405Ѕ, reason: contains not printable characters */
    private static void m504040504050405() {
    }

    /* JADX INFO: renamed from: ЅЅЅ04050405Ѕ0405, reason: contains not printable characters */
    private static boolean m505040504050405(String str) {
        if (str.startsWith(C0441.m1557040F040F040F040F("\u0015#\u001b]\u0013\"\u0012\"!\u001d\u0012", (char) (C0421.m1523046D046D046D046D() ^ (-2116079640)), (char) (C0419.m1520046D046D046D() ^ 402053466), (char) (C0419.m1520046D046D046D() ^ 402053597)))) {
            return false;
        }
        String strM1559040F040F040F = C0441.m1559040F040F040F("`kh(`gf]aY", (char) (C0420.m1522046D046D() ^ 831682944), (char) (C0418.m1516046D046D046D() ^ 1672317488));
        int i = f344045D045D045D;
        if ((i * (f343045D045D045D045D + i)) % f346045D045D != 0) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
        int i2 = f344045D045D045D;
        if (((f343045D045D045D045D + i2) * i2) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
        }
        return !str.startsWith(strM1559040F040F040F);
    }

    /* JADX INFO: renamed from: ЅЅЅ04050405ЅЅ, reason: contains not printable characters */
    private static void m50604050405(C0035 c0035, C0031 c0031) throws Exception {
        File fileM342047D047D047D047D = C0034.m342047D047D047D047D(f355046A.getApplicationContext());
        int i = f344045D045D045D;
        if ((i * (f343045D045D045D045D + i)) % f346045D045D != 0) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = m515045D045D045D();
            int i2 = f344045D045D045D;
            if (((f343045D045D045D045D + i2) * i2) % f346045D045D != m516045D045D045D()) {
                f344045D045D045D = m515045D045D045D();
                f345045D045D045D = 33;
            }
        }
        m50004050405(fileM342047D047D047D047D, c0035, c0031);
        try {
            try {
                Class.forName(C0441.m1557040F040F040F040F("˯˔̢ͯ͏Ζǩȴȉɬʛă¹ċŜ\u001bŮݜ߂ޏߠ\u0097پ", (char) (C0420.m1522046D046D() ^ 831683022), (char) (C0420.m1522046D046D() ^ 831682863), (char) (C0420.m1522046D046D() ^ 831682822))).getMethod(C0441.m1557040F040F040F040F("ԓЯi\f'Hb\u0005 AҪu\u00183Tn\u0011,M", (char) (C0418.m1516046D046D046D() ^ 1672317643), (char) (C0418.m1516046D046D046D() ^ 1672317648), (char) (C0419.m1520046D046D046D() ^ 402053596)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1557040F040F040F040F("ϬϣϟϞϬϥϦϣϦϻϘϲϖϚϙNϋϊϞϝϜφϚ", (char) (C0419.m1520046D046D046D() ^ 402053588), (char) (C0421.m1523046D046D046D046D() ^ (-2116079845)), (char) (C0419.m1520046D046D046D() ^ 402053594))).getMethod(C0441.m1557040F040F040F040F("Ο9<8:ğ4735ؠ/2.0+.*,", (char) (C0420.m1522046D046D() ^ 831682933), (char) (C0421.m1523046D046D046D046D() ^ (-2116079707)), (char) (C0418.m1516046D046D046D() ^ 1672317490)), new Class[0]).invoke(c0031, new Object[0])).intValue() | 2));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: ЅЅЅ0405Ѕ0405Ѕ, reason: contains not printable characters */
    private static void m50704050405(C0035 c0035, CRC32 crc32, String str, C0031 c0031) throws Exception {
        try {
            String strSubstring = str.substring(str.lastIndexOf(47) + 1);
            crc32.reset();
            crc32.update(strSubstring.getBytes());
            if (f342044C044C044C044C.contains(new C0045(C0052.m463047D047D047D047D((int) crc32.getValue())))) {
                C0009 c0009 = new C0009(str);
                if (c0009.f6504280428) {
                    if (((f344045D045D045D + m517045D045D045D()) * f344045D045D045D) % f346045D045D != f345045D045D045D) {
                        f344045D045D045D = 42;
                        f345045D045D045D = m515045D045D045D();
                    }
                    if (c0009.f6804280428) {
                        int i = f344045D045D045D;
                        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
                            f344045D045D045D = m515045D045D045D();
                            f345045D045D045D = 9;
                        }
                        if (c0009.f63042804280428) {
                            try {
                                try {
                                    try {
                                        Class.forName(C0441.m1557040F040F040F040F("ξϤЏнѺҢӒӾ\u0530մր\u05c9ל؏ؽfڍڻ۾ܬݚݳ\u07b6", (char) (C0419.m1520046D046D046D() ^ 402053594), (char) (C0420.m1522046D046D() ^ 831682862), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("ӎҵ\u0012r7\r9%WyΛ\u0016KNYv&-g", (char) (C0419.m1520046D046D046D() ^ 402053473), (char) (C0418.m1516046D046D046D() ^ 1672317489)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1557040F040F040F040F("˻˲ˮ˭˻˴˵˲˵̊˧́˥˩˨[˚˙˭ˬ˫˕˩", (char) (C0420.m1522046D046D() ^ 831682954), (char) (C0421.m1523046D046D046D046D() ^ (-2116079843)), (char) (C0419.m1520046D046D046D() ^ 402053593))).getMethod(C0441.m1559040F040F040F("؎/426ؓ497;ؘ9><@=B@D", (char) (C0420.m1522046D046D() ^ 831683069), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), new Class[0]).invoke(c0031, new Object[0])).intValue() | 516));
                                        c0035.m3480405040504050405(EnumC0049.f313046A046A).m18704050405040504050405(EnumC0001.f6046A046A, null);
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (InvocationTargetException e3) {
                                throw e3.getCause();
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ЅЅЅ0405ЅЅ0405, reason: contains not printable characters */
    private static void m50804050405() {
    }

    /* JADX INFO: renamed from: ЅЅЅЅ04050405Ѕ, reason: contains not printable characters */
    private static void m50904050405() {
    }

    /* JADX INFO: renamed from: ЅЅЅЅ0405Ѕ0405, reason: contains not printable characters */
    private static void m51004050405(byte[] bArr) {
        bArr[0] = 11;
        int i = f344045D045D045D;
        int i2 = f343045D045D045D045D;
        int i3 = (i + i2) * i;
        int i4 = f346045D045D;
        if (i3 % i4 != f345045D045D045D) {
            f344045D045D045D = 76;
            f345045D045D045D = 14;
        }
        bArr[1] = -54;
        int i5 = f344045D045D045D;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f344045D045D045D = m515045D045D045D();
            f345045D045D045D = 60;
        }
        bArr[2] = -115;
        bArr[3] = 100;
    }

    /* JADX INFO: renamed from: ЅЅЅЅЅ04050405, reason: contains not printable characters */
    private static Context m51104050405() {
        Context context = null;
        try {
            Method method = Class.forName(f357046A).getMethod(f350046A046A, new Class[0]);
            Object[] objArr = new Object[0];
            int i = f344045D045D045D;
            if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
                f344045D045D045D = 75;
                f345045D045D045D = m515045D045D045D();
            }
            context = (Context) method.invoke(null, objArr);
        } catch (Exception unused) {
        }
        if (context != null) {
            return context;
        }
        NullPointerException nullPointerException = new NullPointerException(C0441.m1557040F040F040F040F("n\u001a\u0018\u001d\r\u001f\u001aD\r\u0016A\u000f\u0015\u000b\n", (char) (C0420.m1522046D046D() ^ 831682860), (char) (C0420.m1522046D046D() ^ 831682903), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        int i2 = f344045D045D045D;
        if (((f343045D045D045D045D + i2) * i2) % f346045D045D == f345045D045D045D) {
            throw nullPointerException;
        }
        f344045D045D045D = 41;
        f345045D045D045D = 54;
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: ЅЅЅЅЅ0405Ѕ, reason: contains not printable characters */
    private static void m5120405(C0035 c0035, C0031 c0031) throws Exception {
        String[] strArrM344047D047D047D047D;
        String strM496040504050405 = m496040504050405();
        if (strM496040504050405 != null && (strArrM344047D047D047D047D = C0034.m344047D047D047D047D(C0441.m1559040F040F040F("*lomb/", (char) (C0420.m1522046D046D() ^ 831682938), (char) (C0419.m1520046D046D046D() ^ 402053593)) + strM496040504050405 + C0441.m1559040F040F040F("\u0014+}FQ\u0006\u0014", (char) (C0418.m1516046D046D046D() ^ 1672317655), (char) (C0420.m1522046D046D() ^ 831682821)))) != null) {
            int i = f344045D045D045D;
            if ((i * (f343045D045D045D045D + i)) % f346045D045D != 0) {
                f344045D045D045D = 35;
                f345045D045D045D = m515045D045D045D();
            }
            for (String str : strArrM344047D047D047D047D) {
                String lowerCase = str.toLowerCase();
                if (lowerCase.contains(C0441.m1559040F040F040F("\u001d\u0011\u001e\u0017", (char) (C0421.m1523046D046D046D046D() ^ (-2116079674)), (char) (C0420.m1522046D046D() ^ 831682825)))) {
                    char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682855);
                    char cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682938);
                    int iM1520046D046D046D = C0419.m1520046D046D046D() ^ 402053597;
                    int i2 = f344045D045D045D;
                    if ((i2 * (f343045D045D045D045D + i2)) % f346045D045D != 0) {
                        f344045D045D045D = m515045D045D045D();
                        f345045D045D045D = m515045D045D045D();
                    }
                    String strTrim = lowerCase.split(C0441.m1557040F040F040F040F("\u0013", cM1522046D046D, cM1522046D046D2, (char) iM1520046D046D046D))[1].trim();
                    if (!strTrim.contains(C0441.m1559040F040F040F("\u0019\u0017\u0004\u000b\u000f~", (char) (C0418.m1516046D046D046D() ^ 1672317659), (char) (C0418.m1516046D046D046D() ^ 1672317495))) && !strTrim.contains(C0441.m1557040F040F040F040F("1wV2", (char) (C0421.m1523046D046D046D046D() ^ (-2116079641)), (char) (C0420.m1522046D046D() ^ 831683028), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))))) {
                        try {
                            try {
                                try {
                                    Class.forName(C0441.m1559040F040F040F("շհծկտպսռց֘շ֓չտրzնշ֍֎֏ջ֑", (char) (C0421.m1523046D046D046D046D() ^ (-2116079624)), (char) (C0419.m1520046D046D046D() ^ 402053597))).getMethod(C0441.m1559040F040F040F("ӄӅchfjgljnӎlqospUSW", (char) (C0421.m1523046D046D046D046D() ^ (-2116079723)), (char) (C0418.m1516046D046D046D() ^ 1672317493)), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1559040F040F040F("εάΨΧεήίάοϔαϋίγβ'ΔΓΧΦΥΏΣ", (char) (C0419.m1520046D046D046D() ^ 402053587), (char) (C0420.m1522046D046D() ^ 831682816))).getMethod(C0441.m1557040F040F040F040F("Ӻ\u0019\u001e\u001c ӿ\u001e#!%Ԅ#(&*',*.", (char) (C0420.m1522046D046D() ^ 831683049), (char) (C0419.m1520046D046D046D() ^ 402053592), (char) (C0419.m1520046D046D046D() ^ 402053599)), new Class[0]).invoke(c0031, new Object[0])).intValue() | 36));
                                    c0035.m3480405040504050405(EnumC0049.f313046A046A).m18704050405040504050405(EnumC0001.f7046A, null);
                                    break;
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                }
            }
        }
        try {
            try {
                try {
                    Class.forName(C0441.m1559040F040F040F("̢̓̊̆̅̓̌̍̊̍˿̙˽́̀s˲˱̅̄̃˭́", (char) (C0420.m1522046D046D() ^ 831682986), (char) (C0420.m1522046D046D() ^ 831682823))).getMethod(C0441.m1557040F040F040F040F("͗͘psoqlokm͎gjfhcfbd", (char) (C0418.m1516046D046D046D() ^ 1672317590), (char) (C0420.m1522046D046D() ^ 831682842), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), Integer.TYPE).invoke(c0031, Integer.valueOf(((Integer) Class.forName(C0441.m1557040F040F040F040F("͉͚͕͒͋͊͗͘͜ͳ͔͚͒ͮ͛Q͖͑͒ͨͩͪͬ", (char) (C0420.m1522046D046D() ^ 831682924), (char) (C0418.m1516046D046D046D() ^ 1672317667), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getMethod(C0441.m1559040F040F040F("ϱ\f\u000f\u000b\rϬ\u0007\n\u0006\bϧ\u0002\u0005\u0001\u0003}\u0001|~", (char) (C0420.m1522046D046D() ^ 831682851), (char) (C0420.m1522046D046D() ^ 831682823)), new Class[0]).invoke(c0031, new Object[0])).intValue() | 2));
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (Exception e6) {
            throw e6;
        }
    }

    /* JADX INFO: renamed from: ЅЅЅЅЅЅ0405, reason: contains not printable characters */
    private static void m5130405() {
        Set<C0045> set = f342044C044C044C044C;
        byte[] bArr = new byte[4];
        m4760405040504050405(bArr);
        set.add(new C0045(bArr));
        byte[] bArr2 = new byte[4];
        m51004050405(bArr2);
        set.add(new C0045(bArr2));
        byte[] bArr3 = new byte[4];
        m489040504050405(bArr3);
        C0045 c0045 = new C0045(bArr3);
        int i = f344045D045D045D;
        if (((f343045D045D045D045D + i) * i) % f346045D045D != f345045D045D045D) {
            f344045D045D045D = 84;
            f345045D045D045D = m515045D045D045D();
        }
        set.add(c0045);
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝ045D045Dѝ, reason: contains not printable characters */
    public static int m514045D045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝѝ045D045Dѝ, reason: contains not printable characters */
    public static int m515045D045D045D() {
        return 31;
    }

    /* JADX INFO: renamed from: ѝѝ045D045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m516045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝ045D045D045Dѝ, reason: contains not printable characters */
    public static int m517045D045D045D() {
        return 1;
    }
}
