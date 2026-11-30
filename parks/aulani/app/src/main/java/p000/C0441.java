package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.χχχχξχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0441 {

    /* JADX INFO: renamed from: ц044604460446ц0446ц, reason: contains not printable characters */
    public static boolean f14880446044604460446 = false;

    /* JADX INFO: renamed from: ц04460446ц04460446ц, reason: contains not printable characters */
    private static char[] f14890446044604460446 = null;

    /* JADX INFO: renamed from: ц0446цц04460446ц, reason: contains not printable characters */
    private static List<AbstractC0432> f1490044604460446 = null;

    /* JADX INFO: renamed from: цц0446ц04460446ц, reason: contains not printable characters */
    private static int f1491044604460446 = 0;

    /* JADX INFO: renamed from: цццц04460446ц, reason: contains not printable characters */
    private static List<AbstractC0422> f149204460446 = null;

    /* JADX INFO: renamed from: Ѯ046E046E046EѮ046E046E, reason: contains not printable characters */
    public static int f1493046E046E046E046E046E = 2;

    /* JADX INFO: renamed from: Ѯ046EѮ046EѮ046E046E, reason: contains not printable characters */
    public static int f1494046E046E046E046E = 0;

    /* JADX INFO: renamed from: ѮѮ046E046EѮ046E046E, reason: contains not printable characters */
    public static int f1495046E046E046E046E = 1;

    /* JADX INFO: renamed from: ѮѮѮ046EѮ046E046E, reason: contains not printable characters */
    public static int f1496046E046E046E = 76;

    static {
        int i = f1496046E046E046E;
        if (((f1495046E046E046E046E + i) * i) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
            int iM1563046E046E046E = m1563046E046E046E();
            f1496046E046E046E = iM1563046E046E046E;
            f1494046E046E046E046E = 34;
            if ((iM1563046E046E046E * (f1495046E046E046E046E + iM1563046E046E046E)) % f1493046E046E046E046E046E != 0) {
                f1496046E046E046E = 29;
                f1494046E046E046E046E = 16;
            }
        }
        f14880446044604460446 = true;
        f1491044604460446 = 114;
    }

    /* JADX INFO: renamed from: Џ040F040F040FЏ040F040F, reason: contains not printable characters */
    private static String m1553040F040F040F040F040F(String str, char c, char c2, char c3) {
        int i = f1496046E046E046E;
        if (((f1495046E046E046E046E + i) * i) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
            f1496046E046E046E = 0;
            f1494046E046E046E046E = 98;
        }
        m1555040F040F040F040F();
        try {
            AbstractC0432 abstractC0432 = f1490044604460446.get(c3);
            int i2 = f1496046E046E046E;
            if (((f1495046E046E046E046E + i2) * i2) % m1560046E046E046E046E046E() != f1494046E046E046E046E) {
                f1496046E046E046E = 51;
                f1494046E046E046E046E = m1563046E046E046E();
            }
            return abstractC0432.mo1351040F040F040F040F(str, c, c2);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: Џ040FЏ040FЏ040F040F, reason: contains not printable characters */
    public static void m1554040F040F040F040F(int i) {
        if (i > 128 || i < 0) {
            int i2 = f1496046E046E046E;
            if (((f1495046E046E046E046E + i2) * i2) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
                int iM1563046E046E046E = m1563046E046E046E();
                f1496046E046E046E = iM1563046E046E046E;
                if ((iM1563046E046E046E * (f1495046E046E046E046E + iM1563046E046E046E)) % f1493046E046E046E046E046E != 0) {
                    f1496046E046E046E = 39;
                    f1494046E046E046E046E = 29;
                }
                f1494046E046E046E046E = m1563046E046E046E();
            }
            i = 0;
        }
        f1491044604460446 = i;
    }

    /* JADX INFO: renamed from: Џ040FЏЏ040F040F040F, reason: contains not printable characters */
    private static synchronized void m1555040F040F040F040F() {
        try {
            if (f14880446044604460446) {
                f14880446044604460446 = false;
                f14890446044604460446 = new char[]{0, 25237, 25127, 25031, 24443, 24359, 24203, 23671, 23593, 22993, 22871, 22769, 22691, 22573, 21683, 21589, 21517, 21407, 21319, 20183, 20113, 19267, 19181, 18541, 18451, 18367, 18269, 17419, 17341, 17231, 17123, 17029, 16937, 16843, 15803, 15733, 15643, 15551, 14249, 14143, 14011, 13907, 13829, 13723, 13669, 13553};
                f149204460446 = new ArrayList(10);
                f1490044604460446 = new ArrayList(8);
                f149204460446.add(new C0436());
                f149204460446.add(new C0440());
                f149204460446.add(new C0424());
                List<AbstractC0422> list = f149204460446;
                int i = f1496046E046E046E;
                if ((i * (f1495046E046E046E046E + i)) % f1493046E046E046E046E046E != 0) {
                    f1496046E046E046E = 98;
                    f1494046E046E046E046E = 15;
                }
                try {
                    list.add(new C0363());
                    f149204460446.add(new C0439());
                    f149204460446.add(new C0434());
                    f149204460446.add(new C0430());
                    f149204460446.add(new C0379());
                    f149204460446.add(new C0428());
                    f149204460446.add(new C0423());
                    f1490044604460446.add(new C0427());
                    f1490044604460446.add(new C0371());
                    f1490044604460446.add(new C0442());
                    f1490044604460446.add(new C0437());
                    f1490044604460446.add(new C0433());
                    f1490044604460446.add(new C0387());
                    f1490044604460446.add(new C0431());
                    int i2 = f1496046E046E046E;
                    if ((i2 * (f1495046E046E046E046E + i2)) % f1493046E046E046E046E046E != 0) {
                        f1496046E046E046E = 61;
                        f1494046E046E046E046E = m1563046E046E046E();
                    }
                    f1490044604460446.add(new C0426());
                    List<AbstractC0422> list2 = f149204460446;
                    Random random = new Random(f1491044604460446);
                    if (((m1563046E046E046E() + m1561046E046E046E046E()) * m1563046E046E046E()) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
                        f1496046E046E046E = 6;
                        f1494046E046E046E046E = m1563046E046E046E();
                    }
                    Collections.shuffle(list2, random);
                    Collections.shuffle(f1490044604460446, new Random(f1491044604460446));
                } catch (Exception e) {
                    throw e;
                }
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: ЏЏ040F040FЏ040F040F, reason: contains not printable characters */
    public static /* synthetic */ char[] m1556040F040F040F040F() {
        int i = f1496046E046E046E;
        if (((f1495046E046E046E046E + i) * i) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
            f1496046E046E046E = m1563046E046E046E();
            f1494046E046E046E046E = 53;
        }
        return f14890446044604460446;
    }

    /* JADX INFO: renamed from: ЏЏ040FЏ040F040F040F, reason: contains not printable characters */
    public static String m1557040F040F040F040F(String str, char c, char c2, char c3) {
        int i = f1496046E046E046E;
        if (((f1495046E046E046E046E + i) * i) % f1493046E046E046E046E046E != m1562046E046E046E046E()) {
            int i2 = f1496046E046E046E;
            if ((i2 * (f1495046E046E046E046E + i2)) % f1493046E046E046E046E046E != 0) {
                f1496046E046E046E = 86;
                f1494046E046E046E046E = 50;
            }
            f1496046E046E046E = 33;
            f1494046E046E046E046E = 31;
        }
        return m1553040F040F040F040F040F(str, c, c2, c3).intern();
    }

    /* JADX INFO: renamed from: ЏЏЏ040FЏ040F040F, reason: contains not printable characters */
    private static String m1558040F040F040F(String str, char c, char c2) {
        m1555040F040F040F040F();
        try {
            List<AbstractC0422> list = f149204460446;
            int iM1563046E046E046E = m1563046E046E046E();
            if ((iM1563046E046E046E * (f1495046E046E046E046E + iM1563046E046E046E)) % f1493046E046E046E046E046E != 0) {
                f1496046E046E046E = m1563046E046E046E();
                f1494046E046E046E046E = m1563046E046E046E();
            }
            if (((f1496046E046E046E + m1561046E046E046E046E()) * f1496046E046E046E) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
                f1496046E046E046E = m1563046E046E046E();
                f1494046E046E046E046E = 99;
            }
            return list.get(c2).mo1331040F040F040F(str, c);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: ЏЏЏЏ040F040F040F, reason: contains not printable characters */
    public static String m1559040F040F040F(String str, char c, char c2) {
        if (((f1496046E046E046E + m1561046E046E046E046E()) * f1496046E046E046E) % f1493046E046E046E046E046E != f1494046E046E046E046E) {
            f1496046E046E046E = m1563046E046E046E();
            f1494046E046E046E046E = 87;
            int iM1563046E046E046E = m1563046E046E046E();
            if ((iM1563046E046E046E * (f1495046E046E046E046E + iM1563046E046E046E)) % f1493046E046E046E046E046E != 0) {
                f1496046E046E046E = m1563046E046E046E();
                f1494046E046E046E046E = 87;
            }
        }
        return m1558040F040F040F(str, c, c2).intern();
    }

    /* JADX INFO: renamed from: Ѯ046E046EѮ046E046E046E, reason: contains not printable characters */
    public static int m1560046E046E046E046E046E() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѯ046EѮѮ046E046E046E, reason: contains not printable characters */
    public static int m1561046E046E046E046E() {
        return 1;
    }

    /* JADX INFO: renamed from: ѮѮ046EѮ046E046E046E, reason: contains not printable characters */
    public static int m1562046E046E046E046E() {
        return 0;
    }

    /* JADX INFO: renamed from: ѮѮѮѮ046E046E046E, reason: contains not printable characters */
    public static int m1563046E046E046E() {
        return 39;
    }
}
