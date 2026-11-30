package com.threatmetrix.TrustDefender;

import android.content.Context;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class Config extends kxxkkk {

    /* JADX INFO: renamed from: b041A041A041A041A041AК, reason: contains not printable characters */
    public static int f952b041A041A041A041A041A = 2;

    /* JADX INFO: renamed from: b041AК041A041A041AК, reason: contains not printable characters */
    public static int f953b041A041A041A041A = 0;

    /* JADX INFO: renamed from: b041AККККК, reason: contains not printable characters */
    public static final int f954b041A = 1;

    /* JADX INFO: renamed from: b043204320432в04320432, reason: contains not printable characters */
    private static final String f955b04320432043204320432;

    /* JADX INFO: renamed from: b04320432в043204320432, reason: contains not printable characters */
    public static final int f956b04320432043204320432 = 0;

    /* JADX INFO: renamed from: b0432в0432043204320432, reason: contains not printable characters */
    public static final long f957b04320432043204320432;

    /* JADX INFO: renamed from: b0432вв043204320432, reason: contains not printable characters */
    public static final int f958b0432043204320432;

    /* JADX INFO: renamed from: bК041A041A041A041AК, reason: contains not printable characters */
    public static int f959b041A041A041A041A = 1;

    /* JADX INFO: renamed from: bККККК041A, reason: contains not printable characters */
    public static int f960b041A = 81;

    /* JADX INFO: renamed from: bв04320432043204320432, reason: contains not printable characters */
    public static final long f961b04320432043204320432;

    /* JADX INFO: renamed from: bв0432в043204320432, reason: contains not printable characters */
    public static final int f962b0432043204320432;

    /* JADX INFO: renamed from: bвв0432043204320432, reason: contains not printable characters */
    public static final int f963b0432043204320432;

    /* JADX INFO: renamed from: bввв043204320432, reason: contains not printable characters */
    public static final int f964b043204320432;

    /* JADX INFO: renamed from: b041A041A041A041AКК, reason: contains not printable characters */
    private boolean f965b041A041A041A041A;

    /* JADX INFO: renamed from: b041A041A041AК041AК, reason: contains not printable characters */
    private List<String> f966b041A041A041A041A;

    /* JADX INFO: renamed from: b041A041A041AККК, reason: contains not printable characters */
    private int f967b041A041A041A;

    /* JADX INFO: renamed from: b041A041AК041A041AК, reason: contains not printable characters */
    private int f968b041A041A041A041A;

    /* JADX INFO: renamed from: b041A041AК041AКК, reason: contains not printable characters */
    private long f969b041A041A041A;

    /* JADX INFO: renamed from: b041A041AКК041AК, reason: contains not printable characters */
    private String f970b041A041A041A;

    /* JADX INFO: renamed from: b041A041AКККК, reason: contains not printable characters */
    private int f971b041A041A;

    /* JADX INFO: renamed from: b041AК041A041AКК, reason: contains not printable characters */
    private long f972b041A041A041A;

    /* JADX INFO: renamed from: b041AК041AК041AК, reason: contains not printable characters */
    private String f973b041A041A041A;

    /* JADX INFO: renamed from: b041AК041AККК, reason: contains not printable characters */
    private boolean f974b041A041A;

    /* JADX INFO: renamed from: b041AКК041A041AК, reason: contains not printable characters */
    private boolean f975b041A041A041A;

    /* JADX INFO: renamed from: b041AКК041AКК, reason: contains not printable characters */
    private int f976b041A041A;

    /* JADX INFO: renamed from: b041AККК041AК, reason: contains not printable characters */
    private boolean f977b041A041A;

    /* JADX INFO: renamed from: bК041A041A041AКК, reason: contains not printable characters */
    private boolean f978b041A041A041A;

    /* JADX INFO: renamed from: bК041A041AК041AК, reason: contains not printable characters */
    private Context f979b041A041A041A;

    /* JADX INFO: renamed from: bК041A041AККК, reason: contains not printable characters */
    private int f980b041A041A;

    /* JADX INFO: renamed from: bК041AК041A041AК, reason: contains not printable characters */
    private int f981b041A041A041A;

    /* JADX INFO: renamed from: bК041AК041AКК, reason: contains not printable characters */
    private int f982b041A041A;

    /* JADX INFO: renamed from: bК041AКК041AК, reason: contains not printable characters */
    private boolean f983b041A041A;

    /* JADX INFO: renamed from: bК041AКККК, reason: contains not printable characters */
    private int f984b041A = 0;

    /* JADX INFO: renamed from: bКК041A041A041AК, reason: contains not printable characters */
    private int f985b041A041A041A;

    /* JADX INFO: renamed from: bКК041A041AКК, reason: contains not printable characters */
    private long f986b041A041A;

    /* JADX INFO: renamed from: bКК041AК041AК, reason: contains not printable characters */
    private String f987b041A041A;

    /* JADX INFO: renamed from: bКК041AККК, reason: contains not printable characters */
    private boolean f988b041A;

    /* JADX INFO: renamed from: bККК041A041AК, reason: contains not printable characters */
    private List<String> f989b041A041A;

    /* JADX INFO: renamed from: bККК041AКК, reason: contains not printable characters */
    private boolean f990b041A;

    /* JADX INFO: renamed from: bКККК041AК, reason: contains not printable characters */
    private boolean f991b041A;

    static {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        f955b04320432043204320432 = kkmkkk.m6355b041D041D041D(Config.class);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int i2 = f960b041A;
        if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 91;
        }
        f964b043204320432 = (int) timeUnit.toMillis(30L);
        f958b0432043204320432 = (int) timeUnit.toMillis(3L);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        f962b0432043204320432 = (int) timeUnit2.toMillis(30L);
        f963b0432043204320432 = (int) timeUnit2.toMillis(30L);
        f957b04320432043204320432 = timeUnit.toMillis(15L);
        f961b04320432043204320432 = timeUnit.toMillis(60L);
    }

    public Config() throws Throwable {
        int i = f963b0432043204320432;
        this.f971b041A041A = i;
        this.f988b041A = true;
        this.f974b041A041A = false;
        this.f980b041A041A = 0;
        this.f967b041A041A041A = i;
        this.f990b041A = false;
        this.f976b041A041A = f958b0432043204320432;
        this.f982b041A041A = 1;
        this.f969b041A041A041A = kxxkkk.THM_OPTION_ALL;
        this.f986b041A041A = f957b04320432043204320432;
        this.f972b041A041A041A = f961b04320432043204320432;
        this.f978b041A041A041A = false;
        this.f965b041A041A041A041A = false;
        this.f991b041A = false;
        this.f977b041A041A = false;
        this.f983b041A041A = false;
        this.f970b041A041A041A = null;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u001bʈʇehgvʂʁ_bapɼ", (char) 226, (char) 5);
        Class cls = Character.TYPE;
        try {
            this.f987b041A041A = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u001fd,\u001e&i,,+)/'o1*:91Aw91A", (char) 15, (char) 166, (char) 3);
            this.f973b041A041A041A = null;
            this.f979b041A041A041A = null;
            this.f966b041A041A041A041A = null;
            this.f989b041A041A = null;
            this.f975b041A041A041A = false;
            this.f981b041A041A041A = f962b0432043204320432;
            this.f968b041A041A041A041A = 0;
            this.f985b041A041A041A = 0;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: b043504350435ее0435, reason: contains not printable characters */
    public static int m5912b0435043504350435() {
        return 1;
    }

    /* JADX INFO: renamed from: b0435е0435ее0435, reason: contains not printable characters */
    public static int m5913b043504350435() {
        return 2;
    }

    /* JADX INFO: renamed from: bе04350435ее0435, reason: contains not printable characters */
    public static int m5914b043504350435() {
        return 53;
    }

    /* JADX INFO: renamed from: bее0435ее0435, reason: contains not printable characters */
    public static int m5915b04350435() {
        return 0;
    }

    /* JADX INFO: renamed from: b04280428ШШШШ, reason: contains not printable characters */
    public Config m5916b04280428(boolean z) {
        this.f988b041A = z;
        int i = f960b041A;
        int i2 = f959b041A041A041A041A;
        int i3 = f952b041A041A041A041A041A;
        if (((i + i2) * i) % i3 != f953b041A041A041A041A) {
            f960b041A = 28;
            f953b041A041A041A041A = 78;
        }
        if (((i + i2) * f960b041A) % i3 != f953b041A041A041A041A) {
            f960b041A = 87;
            f953b041A041A041A041A = 36;
        }
        return this;
    }

    /* JADX INFO: renamed from: b0428Ш0428ШШШ, reason: contains not printable characters */
    public Config m5917b04280428(int i) {
        int i2 = f960b041A;
        if (((f959b041A041A041A041A + i2) * i2) % f952b041A041A041A041A041A != m5915b04350435()) {
            int i3 = f960b041A;
            if (((f959b041A041A041A041A + i3) * i3) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
                f960b041A = 41;
                f953b041A041A041A041A = 2;
            }
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 64;
        }
        this.f980b041A041A = i;
        return this;
    }

    /* JADX INFO: renamed from: b0428ШШШШШ, reason: contains not printable characters */
    public boolean m5918b0428() {
        boolean z = this.f988b041A;
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % m5913b043504350435() != m5915b04350435()) {
            int iM5914b043504350435 = m5914b043504350435();
            if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
                f960b041A = 71;
                f953b041A041A041A041A = m5914b043504350435();
            }
            f960b041A = iM5914b043504350435;
            f953b041A041A041A041A = 37;
        }
        return z;
    }

    /* JADX INFO: renamed from: b0435043504350435е0435, reason: contains not printable characters */
    public String m5919b04350435043504350435() {
        String str = this.f987b041A041A;
        int i = f960b041A;
        int i2 = f959b041A041A041A041A;
        int i3 = (i + i2) * i;
        int i4 = f952b041A041A041A041A041A;
        if (i3 % i4 != f953b041A041A041A041A) {
            f960b041A = 22;
            f953b041A041A041A041A = 15;
            if (((i2 + 22) * 22) % i4 != m5915b04350435()) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = 8;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b043504350435е04350435, reason: contains not printable characters */
    public int m5920b04350435043504350435() {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % m5913b043504350435() != f953b041A041A041A041A) {
            f960b041A = 29;
            f953b041A041A041A041A = m5914b043504350435();
        }
        int i2 = this.f980b041A041A;
        if (((f960b041A + m5912b0435043504350435()) * f960b041A) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return i2;
    }

    /* JADX INFO: renamed from: b04350435е043504350435, reason: contains not printable characters */
    public int m5921b04350435043504350435() {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            int iM5914b043504350435 = m5914b043504350435();
            f960b041A = iM5914b043504350435;
            f953b041A041A041A041A = 52;
            if ((iM5914b043504350435 * (m5912b0435043504350435() + iM5914b043504350435)) % f952b041A041A041A041A041A != 0) {
                f960b041A = 51;
                f953b041A041A041A041A = 25;
            }
        }
        return this.f968b041A041A041A041A;
    }

    /* JADX INFO: renamed from: b04350435е0435е0435, reason: contains not printable characters */
    public kkxkxx.kkkxxx m5922b0435043504350435() {
        Context context = this.f979b041A041A041A;
        if (context == null) {
            return null;
        }
        kkxkxx.kkkxxx kkkxxxVar = new kkxkxx.kkkxxx(context.getApplicationContext());
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 22;
            f953b041A041A041A041A = 22;
        }
        return kkkxxxVar;
    }

    /* JADX INFO: renamed from: b04350435ее04350435, reason: contains not printable characters */
    public int m5923b0435043504350435() {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != m5915b04350435()) {
            int i2 = f960b041A;
            if ((i2 * (m5912b0435043504350435() + i2)) % f952b041A041A041A041A041A != 0) {
                f960b041A = 75;
                f953b041A041A041A041A = m5914b043504350435();
            }
            f960b041A = 92;
            f953b041A041A041A041A = m5914b043504350435();
        }
        return this.f982b041A041A;
    }

    /* JADX INFO: renamed from: b0435е0435043504350435, reason: contains not printable characters */
    public List<String> m5924b04350435043504350435() {
        try {
            throw null;
        } catch (Exception unused) {
            f960b041A = 32;
            return this.f989b041A041A;
        }
    }

    /* JADX INFO: renamed from: b0435е04350435е0435, reason: contains not printable characters */
    public boolean m5925b0435043504350435() {
        return this.f965b041A041A041A041A;
    }

    /* JADX INFO: renamed from: b0435е0435е04350435, reason: contains not printable characters */
    public long m5926b0435043504350435() {
        long j = this.f969b041A041A041A;
        boolean z = this.f991b041A;
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 32;
        }
        if (z) {
            j &= -39;
            int i = f960b041A;
            if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
                f960b041A = 27;
                f953b041A041A041A041A = 0;
            }
        }
        return this.f977b041A041A ? j & (-12289) : j;
    }

    /* JADX INFO: renamed from: b0435ее043504350435, reason: contains not printable characters */
    public int m5927b0435043504350435() {
        int iM5914b043504350435 = m5914b043504350435();
        if ((iM5914b043504350435 * (f959b041A041A041A041A + iM5914b043504350435)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 78;
        }
        int i = this.f985b041A041A041A;
        int i2 = f960b041A;
        if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = 81;
            f953b041A041A041A041A = 96;
        }
        return i;
    }

    /* JADX INFO: renamed from: b0435ее0435е0435, reason: contains not printable characters */
    public List<String> m5928b043504350435() {
        int i = 5;
        while (true) {
            try {
                i /= 0;
                int i2 = f960b041A;
                if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
                    f960b041A = 32;
                    f953b041A041A041A041A = m5914b043504350435();
                }
            } catch (Exception unused) {
                f960b041A = m5914b043504350435();
                return this.f966b041A041A041A041A;
            }
        }
    }

    /* JADX INFO: renamed from: b0435еее04350435, reason: contains not printable characters */
    public int m5929b043504350435() {
        int iM5914b043504350435 = m5914b043504350435();
        if ((iM5914b043504350435 * (f959b041A041A041A041A + iM5914b043504350435)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 50;
        }
        int i = this.f984b041A;
        if (((f960b041A + m5912b0435043504350435()) * f960b041A) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 80;
            f953b041A041A041A041A = m5914b043504350435();
        }
        return i;
    }

    /* JADX INFO: renamed from: bШ0428ШШШШ, reason: contains not printable characters */
    public boolean m5930b0428() {
        int iM5914b043504350435 = m5914b043504350435();
        if ((iM5914b043504350435 * (f959b041A041A041A041A + iM5914b043504350435)) % f952b041A041A041A041A041A != 0) {
            f960b041A = 3;
            f953b041A041A041A041A = 15;
        }
        return this.f978b041A041A041A;
    }

    /* JADX INFO: renamed from: bШШ0428ШШШ, reason: contains not printable characters */
    public Config m5931b0428(int i) {
        this.f984b041A = i;
        return this;
    }

    /* JADX INFO: renamed from: bе04350435043504350435, reason: contains not printable characters */
    public boolean m5932b04350435043504350435() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f960b041A = m5914b043504350435();
                return this.f975b041A041A041A;
            }
        }
    }

    /* JADX INFO: renamed from: bе043504350435е0435, reason: contains not printable characters */
    public boolean m5933b0435043504350435() {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 86;
        }
        int i2 = f960b041A;
        if (((f959b041A041A041A041A + i2) * i2) % f952b041A041A041A041A041A != m5915b04350435()) {
            f960b041A = 88;
            f953b041A041A041A041A = 33;
        }
        return this.f990b041A;
    }

    /* JADX INFO: renamed from: bе04350435е04350435, reason: contains not printable characters */
    public String m5934b0435043504350435() {
        if (((f960b041A + m5912b0435043504350435()) * f960b041A) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return this.f973b041A041A041A;
    }

    /* JADX INFO: renamed from: bе0435е043504350435, reason: contains not printable characters */
    public boolean m5935b0435043504350435() {
        boolean z = this.f983b041A041A;
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            int iM5914b043504350435 = m5914b043504350435();
            f960b041A = iM5914b043504350435;
            f953b041A041A041A041A = 7;
            if ((iM5914b043504350435 * (f959b041A041A041A041A + iM5914b043504350435)) % f952b041A041A041A041A041A != 0) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: bе0435е0435е0435, reason: contains not printable characters */
    public int m5936b043504350435() {
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            int i = f960b041A;
            if ((i * (m5912b0435043504350435() + i)) % f952b041A041A041A041A041A != 0) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = 20;
            }
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return this.f981b041A041A041A;
    }

    /* JADX INFO: renamed from: bе0435ее04350435, reason: contains not printable characters */
    public int m5937b043504350435() {
        return this.f971b041A041A;
    }

    /* JADX INFO: renamed from: bее0435043504350435, reason: contains not printable characters */
    public int m5938b0435043504350435() {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
            int iM5914b043504350435 = m5914b043504350435();
            if ((iM5914b043504350435 * (f959b041A041A041A041A + iM5914b043504350435)) % f952b041A041A041A041A041A != 0) {
                f960b041A = 27;
                f953b041A041A041A041A = m5914b043504350435();
            }
        }
        return this.f976b041A041A;
    }

    /* JADX INFO: renamed from: bее04350435е0435, reason: contains not printable characters */
    public boolean m5939b043504350435() {
        boolean z = this.f974b041A041A;
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 80;
        }
        if (((f960b041A + m5912b0435043504350435()) * f960b041A) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 76;
            f953b041A041A041A041A = 46;
        }
        return z;
    }

    /* JADX INFO: renamed from: bее0435е04350435, reason: contains not printable characters */
    public long m5940b043504350435() {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != 0) {
            f960b041A = 34;
            f953b041A041A041A041A = 98;
        }
        if ((i * (m5912b0435043504350435() + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = 15;
            f953b041A041A041A041A = 60;
        }
        return this.f986b041A041A;
    }

    /* JADX INFO: renamed from: bеее043504350435, reason: contains not printable characters */
    public int m5941b043504350435() {
        int i = this.f967b041A041A041A;
        int iM5912b0435043504350435 = f960b041A + m5912b0435043504350435();
        int i2 = f960b041A;
        int i3 = (iM5912b0435043504350435 * i2) % f952b041A041A041A041A041A;
        if ((i2 * (m5912b0435043504350435() + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 62;
        }
        if (i3 != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return i;
    }

    /* JADX INFO: renamed from: bеее0435е0435, reason: contains not printable characters */
    public String m5942b04350435() {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = 39;
            f953b041A041A041A041A = m5914b043504350435();
        }
        String str = this.f970b041A041A041A;
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 34;
            f953b041A041A041A041A = 41;
        }
        return str;
    }

    /* JADX INFO: renamed from: bееее04350435, reason: contains not printable characters */
    public long m5943b04350435() {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % m5913b043504350435() != 0) {
            f960b041A = 7;
            f953b041A041A041A041A = m5914b043504350435();
        }
        int i2 = f960b041A;
        if (((f959b041A041A041A041A + i2) * i2) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return this.f972b041A041A041A;
    }

    public Config disableInitPackageScanTimeLimit() {
        int iM5914b043504350435 = (m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435();
        int i = f952b041A041A041A041A041A;
        int i2 = iM5914b043504350435 % i;
        int i3 = f953b041A041A041A041A;
        if (i2 != i3) {
            int i4 = f960b041A;
            if (((f959b041A041A041A041A + i4) * i4) % i != i3) {
                f960b041A = 41;
                f953b041A041A041A041A = 33;
            }
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 42;
        }
        this.f971b041A041A = 0;
        return this;
    }

    public Config disableOption(long j) {
        long j2 = this.f969b041A041A041A;
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 14;
            f953b041A041A041A041A = m5914b043504350435();
        }
        this.f969b041A041A041A = (j ^ (-1)) & j2;
        return this;
    }

    public Config disablePackageScanTimeLimit() {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 56;
        }
        this.f967b041A041A041A = 0;
        return this;
    }

    public Config enableOption(long j) {
        this.f969b041A041A041A = j | this.f969b041A041A041A;
        return this;
    }

    public Config setApiKey(String str) {
        this.f970b041A041A041A = str;
        if (((f960b041A + m5912b0435043504350435()) * f960b041A) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 17;
            f953b041A041A041A041A = m5914b043504350435();
            if (((f960b041A + m5912b0435043504350435()) * f960b041A) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
        }
        return this;
    }

    public Config setCertificateHashes(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % m5913b043504350435() != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        this.f966b041A041A041A041A = arrayList;
        return this;
    }

    public Config setCertificateHashes(List<String> list) {
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = 69;
            f953b041A041A041A041A = m5914b043504350435();
        }
        this.f966b041A041A041A041A = list;
        return this;
    }

    public Config setConnectionTimeout(int i, TimeUnit timeUnit) {
        int millis = (int) timeUnit.toMillis(i);
        this.f981b041A041A041A = millis;
        if (millis < 1) {
            int i2 = f960b041A;
            if (((f959b041A041A041A041A + i2) * i2) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
                int iM5914b043504350435 = m5914b043504350435();
                f960b041A = iM5914b043504350435;
                f953b041A041A041A041A = 24;
                if (((f959b041A041A041A041A + iM5914b043504350435) * iM5914b043504350435) % f952b041A041A041A041A041A != 24) {
                    f960b041A = m5914b043504350435();
                    f953b041A041A041A041A = m5914b043504350435();
                }
            }
            this.f981b041A041A041A = 1;
        }
        return this;
    }

    public Config setContext(Context context) {
        this.f979b041A041A041A = context;
        int i = f960b041A;
        int i2 = f959b041A041A041A041A;
        int i3 = f952b041A041A041A041A041A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f953b041A041A041A041A;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f960b041A = 61;
                f953b041A041A041A041A = m5914b043504350435();
            }
            f960b041A = 14;
            f953b041A041A041A041A = 77;
        }
        return this;
    }

    public Config setDisableAppHashing(boolean z) {
        this.f977b041A041A = z;
        return this;
    }

    public Config setDisableInitPackageScan(boolean z) {
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f953b041A041A041A041A = 8;
        }
        this.f974b041A041A = z;
        return this;
    }

    public Config setDisableLocSerOnBatteryLow(boolean z) {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % m5913b043504350435() != 0) {
            f960b041A = m5914b043504350435();
            int iM5914b043504350435 = m5914b043504350435();
            f953b041A041A041A041A = iM5914b043504350435;
            int i2 = f960b041A;
            if (((f959b041A041A041A041A + i2) * i2) % f952b041A041A041A041A041A != iM5914b043504350435) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
        }
        this.f965b041A041A041A041A = z;
        return this;
    }

    public Config setDisableProfilePackageScan(boolean z) {
        this.f990b041A = z;
        return this;
    }

    public Config setDisableWebView(boolean z) {
        this.f991b041A = z;
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            if ((i * (m5912b0435043504350435() + i)) % f952b041A041A041A041A041A != 0) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
            f960b041A = 95;
            f953b041A041A041A041A = 15;
        }
        return this;
    }

    public Config setFPServer(String str) {
        int i = 4;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f960b041A = m5914b043504350435();
                this.f987b041A041A = str;
                return this;
            }
        }
    }

    public Config setHighPowerUpdateTime(long j, TimeUnit timeUnit) {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        this.f972b041A041A041A = timeUnit.toMillis(j);
        return this;
    }

    public Config setInitPackageScanTimeLimit(int i, TimeUnit timeUnit) {
        this.f971b041A041A = (int) timeUnit.toMillis(i);
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % m5913b043504350435() != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 50;
        }
        int i2 = this.f971b041A041A;
        int i3 = f960b041A;
        if ((i3 * (f959b041A041A041A041A + i3)) % m5913b043504350435() != 0) {
            f960b041A = 87;
            f953b041A041A041A041A = 69;
        }
        if (i2 == 0 && i != 0) {
            this.f971b041A041A = 1;
        }
        return this;
    }

    public Config setLocationAccuracy(int i) {
        int iM5912b0435043504350435 = f960b041A + m5912b0435043504350435();
        int i2 = f960b041A;
        if ((iM5912b0435043504350435 * i2) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            if ((i2 * (f959b041A041A041A041A + i2)) % m5913b043504350435() != 0) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        this.f982b041A041A = i;
        return this;
    }

    public Config setLowPowerUpdateTime(long j, TimeUnit timeUnit) {
        int i = f960b041A;
        int i2 = f959b041A041A041A041A;
        int i3 = f952b041A041A041A041A041A;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f953b041A041A041A041A;
        if ((i * (i2 + i)) % i3 != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 2;
        }
        if (i4 != i5) {
            f960b041A = 99;
            f953b041A041A041A041A = 55;
        }
        this.f986b041A041A = timeUnit.toMillis(j);
        return this;
    }

    public Config setOrgId(String str) {
        this.f973b041A041A041A = str;
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 67;
        }
        if ((i * (m5912b0435043504350435() + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return this;
    }

    public Config setPackageScanTimeLimit(int i, TimeUnit timeUnit) {
        if (((m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435()) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        this.f967b041A041A041A = (int) timeUnit.toMillis(i);
        int i2 = f960b041A;
        if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 86;
        }
        if (this.f967b041A041A041A == 0 && i != 0) {
            this.f967b041A041A041A = 1;
        }
        return this;
    }

    public Config setProfileTimeout(int i, TimeUnit timeUnit) {
        this.f985b041A041A041A = (int) timeUnit.toMillis(i);
        int iM5914b043504350435 = (m5914b043504350435() + f959b041A041A041A041A) * m5914b043504350435();
        int i2 = f952b041A041A041A041A041A;
        if (iM5914b043504350435 % i2 != f953b041A041A041A041A) {
            int i3 = f960b041A;
            if ((i3 * (f959b041A041A041A041A + i3)) % i2 != 0) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
            f960b041A = 23;
            f953b041A041A041A041A = 23;
        }
        return this;
    }

    public Config setRegisterForLocationServices(boolean z) {
        int i = f960b041A;
        int i2 = f959b041A041A041A041A;
        if ((i * (i + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = 96;
            if (((i2 + 96) * 96) % m5913b043504350435() != f953b041A041A041A041A) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
            f953b041A041A041A041A = 44;
        }
        this.f978b041A041A041A = z;
        return this;
    }

    public Config setRegisterForPush(boolean z) {
        int i = f960b041A;
        if (((f959b041A041A041A041A + i) * i) % m5913b043504350435() != m5915b04350435()) {
            f960b041A = 67;
            f953b041A041A041A041A = 29;
            if (((f959b041A041A041A041A + 67) * 67) % f952b041A041A041A041A041A != 29) {
                f960b041A = m5914b043504350435();
                f953b041A041A041A041A = m5914b043504350435();
            }
        }
        this.f983b041A041A = z;
        return this;
    }

    public Config setRetryCount(int i) {
        this.f968b041A041A041A041A = i;
        int i2 = f960b041A;
        if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        int i3 = f960b041A;
        if ((i3 * (f959b041A041A041A041A + i3)) % f952b041A041A041A041A041A != 0) {
            f960b041A = 26;
            f953b041A041A041A041A = m5914b043504350435();
        }
        return this;
    }

    public Config setScreenOffTimeout(int i, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(i);
        int i2 = f960b041A;
        if (((f959b041A041A041A041A + i2) * i2) % m5913b043504350435() != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 2;
        }
        this.f976b041A041A = (int) millis;
        return this;
    }

    public Config setSubjectPublicKeyInfoHashes(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f989b041A041A = arrayList;
        return this;
    }

    public Config setSubjectPublicKeyInfoHashes(List<String> list) {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 55;
        }
        int i2 = 1;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                f960b041A = m5914b043504350435();
                while (true) {
                    try {
                        i2 /= 0;
                    } catch (Exception unused2) {
                        f960b041A = m5914b043504350435();
                        this.f989b041A041A = list;
                        return this;
                    }
                }
            }
        }
    }

    @Deprecated
    public Config setTimeout(int i, TimeUnit timeUnit) {
        Config connectionTimeout = setConnectionTimeout(i, timeUnit);
        int i2 = f960b041A;
        if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 68;
        }
        int i3 = f960b041A;
        if (((f959b041A041A041A041A + i3) * i3) % f952b041A041A041A041A041A != f953b041A041A041A041A) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = m5914b043504350435();
        }
        return connectionTimeout;
    }

    public Config setUseOKHTTP(boolean z) {
        int i = f960b041A;
        if ((i * (f959b041A041A041A041A + i)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 58;
        }
        int i2 = f960b041A;
        if ((i2 * (f959b041A041A041A041A + i2)) % f952b041A041A041A041A041A != 0) {
            f960b041A = m5914b043504350435();
            f953b041A041A041A041A = 42;
        }
        this.f975b041A041A041A = z;
        return this;
    }
}
