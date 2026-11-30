package com.threatmetrix.TrustDefender;

import android.content.Context;
import android.os.Bundle;
import com.threatmetrix.TrustDefender.Profile.Result;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class TrustDefender extends dddgdg implements ddgggd {

    /* JADX INFO: renamed from: b04340434д0434д0434, reason: contains not printable characters */
    public static int f1029b0434043404340434 = 2;

    /* JADX INFO: renamed from: b0434д043404340434д, reason: contains not printable characters */
    private static final boolean f1030b0434043404340434;

    /* JADX INFO: renamed from: b0434дд0434д0434, reason: contains not printable characters */
    public static int f1031b043404340434 = 76;

    /* JADX INFO: renamed from: bд0434043404340434д, reason: contains not printable characters */
    private static final boolean f1032b0434043404340434;

    /* JADX INFO: renamed from: bд0434д0434д0434, reason: contains not printable characters */
    public static int f1033b043404340434 = 0;

    /* JADX INFO: renamed from: bдд043404340434д, reason: contains not printable characters */
    private static final String f1034b043404340434 = kkmkkk.m6355b041D041D041D(TrustDefender.class);

    /* JADX INFO: renamed from: bдд04340434д0434, reason: contains not printable characters */
    public static int f1035b043404340434 = 1;

    /* JADX INFO: renamed from: bддд0434д0434, reason: contains not printable characters */
    private static volatile TrustDefender f1036b04340434;

    /* JADX INFO: renamed from: b04340434043404340434д, reason: contains not printable characters */
    private int f1037b04340434043404340434;

    /* JADX INFO: renamed from: b043404340434дд0434, reason: contains not printable characters */
    private int f1038b0434043404340434;

    /* JADX INFO: renamed from: b04340434ддд0434, reason: contains not printable characters */
    private volatile int f1039b043404340434;

    /* JADX INFO: renamed from: b0434д0434дд0434, reason: contains not printable characters */
    private volatile boolean f1040b043404340434;

    /* JADX INFO: renamed from: b0434дддд0434, reason: contains not printable characters */
    private boolean f1041b04340434;

    /* JADX INFO: renamed from: bд04340434дд0434, reason: contains not printable characters */
    private Timer f1042b043404340434;

    /* JADX INFO: renamed from: bд0434ддд0434, reason: contains not printable characters */
    private volatile int f1043b04340434;

    /* JADX INFO: renamed from: bдд0434дд0434, reason: contains not printable characters */
    private volatile boolean f1044b04340434;

    /* JADX INFO: renamed from: bддддд0434, reason: contains not printable characters */
    private int f1045b0434;

    static {
        boolean z = false;
        f1030b0434043404340434 = dggdgd.m6142b0413041304130413(dggdgd.gdgdgd.OKHTTP3) != null;
        dggdgd.gdgdgd gdgdgdVar = dggdgd.gdgdgd.OKIO;
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = 58;
            f1033b043404340434 = 82;
        }
        if (dggdgd.m6142b0413041304130413(gdgdgdVar) != null) {
            int i2 = f1031b043404340434;
            if (((f1035b043404340434 + i2) * i2) % f1029b0434043404340434 != f1033b043404340434) {
                f1031b043404340434 = m5975b044B044B044B044B();
                f1033b043404340434 = m5975b044B044B044B044B();
            }
            z = true;
        }
        f1032b0434043404340434 = z;
        f1036b04340434 = null;
    }

    private TrustDefender() {
        super(new kkkmmk(), new dddggg(), new kkkxkx());
        this.f1037b04340434043404340434 = 0;
        this.f1045b0434 = 30000;
        this.f1041b04340434 = false;
        this.f1043b04340434 = 10000;
        this.f1039b043404340434 = 0;
        this.f1044b04340434 = false;
        this.f1040b043404340434 = true;
    }

    /* JADX INFO: renamed from: b044B044B044B044Bы044B044B, reason: contains not printable characters */
    private String m5967b044B044B044B044B044B044B(String str, String str2, String str3, String str4, String str5, boolean z, StrongAuth.StrongAuthCallback strongAuthCallback, EndNotifier endNotifier, String str6) throws Exception {
        boolean z2 = false;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("a͍-0/>͈͇͆&)(7́", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 3);
        Class cls = Character.TYPE;
        try {
            try {
                if (((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "RFILWYKY", (char) 222, (char) 0)).equals(str6)) {
                    z2 = true;
                } else {
                    try {
                        if (!((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("$ҏsxy\u000bҔҕҖz\u007f\u0001\u0012қ", 'A', (char) 0), String.class, cls, cls).invoke(null, "57)5;7", 'A', (char) 0)).equals(str6)) {
                            try {
                                kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(".ҙ}\u0003\u0004\u0015ҞҟҠ\u0005\n\u000b\u001cҥ", (char) 15, Typography.less, (char) 3), String.class, cls, cls).invoke(null, "`sqdZ[\\l`ec\u0014\\e\u0011]Xa`UYQ\u0015\bJGS\u000bW\u0002QRNABA?", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 3));
                                m5969b044B044B044B044B044B(str, THMStatusCode.THM_StrongAuth_Failed, endNotifier);
                                return str;
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        }
                        while (true) {
                            try {
                                int[] iArr = new int[-1];
                            } catch (Exception unused) {
                                f1031b043404340434 = 60;
                            }
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
                boolean z3 = z2;
                if (((f1031b043404340434 + m5972b044B044B044B044B()) * f1031b043404340434) % f1029b0434043404340434 != f1033b043404340434) {
                    f1031b043404340434 = 92;
                    f1033b043404340434 = m5975b044B044B044B044B();
                }
                return m5979b044B044B044B(str, str2, str3, str4, str5, z, strongAuthCallback, endNotifier, z3);
            } catch (Exception e4) {
                throw e4;
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX INFO: renamed from: b044B044B044Bыы044B044B, reason: contains not printable characters */
    public static int m5968b044B044B044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: b044B044Bы044Bы044B044B, reason: contains not printable characters */
    private THMStatusCode m5969b044B044B044B044B044B(final String str, final THMStatusCode tHMStatusCode, final EndNotifier endNotifier) {
        int i = f1031b043404340434;
        int i2 = f1035b043404340434;
        if (((i + i2) * i) % f1029b0434043404340434 != f1033b043404340434) {
            if (((i2 + i) * i) % m5978b044B044B044B() != f1033b043404340434) {
                f1031b043404340434 = m5975b044B044B044B044B();
                f1033b043404340434 = 52;
            }
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        if (endNotifier != null) {
            kkmmkk.f1638b044A044A.execute(new Runnable() { // from class: com.threatmetrix.TrustDefender.TrustDefender.4

                /* JADX INFO: renamed from: b04360436ж0436жж, reason: contains not printable characters */
                public static int f1067b043604360436 = 2;

                /* JADX INFO: renamed from: b0436жж0436жж, reason: contains not printable characters */
                public static int f1068b04360436 = 0;

                /* JADX INFO: renamed from: bж0436ж0436жж, reason: contains not printable characters */
                public static int f1069b04360436 = 1;

                /* JADX INFO: renamed from: bжжж0436жж, reason: contains not printable characters */
                public static int f1070b0436 = 48;

                /* JADX INFO: renamed from: b044Bыыыы044B044B, reason: contains not printable characters */
                public static int m5992b044B044B044B() {
                    return 71;
                }

                /* JADX INFO: renamed from: bы044Bыыы044B044B, reason: contains not printable characters */
                public static int m5993b044B044B044B() {
                    return 1;
                }

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    try {
                        endNotifier.complete(new Profile().new Result(str, tHMStatusCode));
                    } catch (Throwable th) {
                        String strM5977b044B044B044B = TrustDefender.m5977b044B044B044B();
                        StringBuilder sb = new StringBuilder();
                        int i3 = f1070b0436;
                        if (((f1069b04360436 + i3) * i3) % f1067b043604360436 != f1068b04360436) {
                            f1070b0436 = 38;
                            f1068b04360436 = m5992b044B044B044B();
                        }
                        String strM6267b043704370437 = wjjjjj.m6267b043704370437("?Щ\u000b\u000e\r\u001cФУТ\u0004\u0007\u0006\u0015Н", (char) 231, (char) 196, (char) 1);
                        Class cls = Character.TYPE;
                        try {
                            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "%?7KD:9K==y@T@COTJQQ\u0004TIJ][\\PP\reWU_\u0012VUab`f`\u001aNpbnTpOqwmkolz)", (char) 206, (char) 0));
                            if (((f1070b0436 + m5993b044B044B044B()) * f1070b0436) % f1067b043604360436 != f1068b04360436) {
                                f1070b0436 = 61;
                                f1068b04360436 = 0;
                            }
                            sb.append(th.toString());
                            kkmkkk.e(strM5977b044B044B044B, sb.toString());
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    }
                }
            });
        }
        return tHMStatusCode;
    }

    /* JADX INFO: renamed from: b044B044Bыы044B044B044B, reason: contains not printable characters */
    private ddgggg m5970b044B044B044B044B044B(List<String> list, List<String> list2) throws Exception {
        String str = f1034b043404340434;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0013Ѿbghy҃҄҅ino\u0001Ҋ", (char) 16, (char) 4);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "7{~\r\u0010\u0006\u0004\b\u0003\u0002\u0016\bC\r\u0007\u001a\u0010\u000e\u001dJ \u001cM\u001f\u0019\u001fQoS", '2', (char) 4));
            sb.append(list);
            kkmkkk.mkmkkk.d(str, sb.toString());
            StringBuilder sb2 = new StringBuilder();
            try {
                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("d͐032A͉͋͊),+:̈́", (char) 252, (char) 2), String.class, cls, cls).invoke(null, "\"quajf_\u001be^q\u0017^Vg[Wd\u0010c]\r\\TX\t%\u0007", (char) 252, (char) 2));
                sb2.append(list2);
                kkmkkk.mkmkkk.d(str, sb2.toString());
                if (f1030b0434043404340434 && f1032b0434043404340434) {
                    mmmmkk mmmmkkVar = new mmmmkk(list, list2);
                    int i = f1031b043404340434;
                    int i2 = f1035b043404340434;
                    int i3 = f1029b0434043404340434;
                    int i4 = ((i + i2) * i) % i3;
                    int i5 = f1033b043404340434;
                    if (((i2 + i) * i) % i3 != i5) {
                        f1031b043404340434 = 49;
                        f1033b043404340434 = 7;
                    }
                    if (i4 != i5) {
                        f1031b043404340434 = 73;
                        f1033b043404340434 = 21;
                    }
                    try {
                        mmmmkkVar.init(this.f1093b04110411041104110411, true, true);
                        return mmmmkkVar;
                    } catch (IllegalStateException unused) {
                        try {
                            try {
                                try {
                                    kkmkkk.e(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Nι\u001a\u001d\u001c+δγβ\u0013\u0016\u0015$έ", Typography.section, (char) 20, (char) 1), String.class, cls, cls).invoke(null, "v\u0013\u001c \u001a\u001aV,(Y\u001d1&*#_\u0010-\u000b896yg,641;Bzo>AFHtFIG;;=HV}AEDCXWJ\u0006VN\t>7?\rTPSeaem", (char) 16, (char) 4));
                                    mmmmkkVar.init(this.f1093b04110411041104110411, true, false);
                                    return mmmmkkVar;
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (RuntimeException unused2) {
                                try {
                                    kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("fђѓ7<=Nјљ=BCTў", (char) 4, (char) 0), String.class, cls, cls, cls).invoke(null, "2LSUMK\u0006YS\u0003DVIKB|+F\"MLG\tt7?;6>Cm2B08h?0:-386`\u0014\u000b\u0011\\\"\u001c\u001d-')/", Character.valueOf(Typography.section), (char) 20, (char) 1));
                                    return null;
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            }
                        } catch (RuntimeException unused3) {
                        }
                    }
                }
                return null;
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    /* JADX INFO: renamed from: b044Bы044Bыы044B044B, reason: contains not printable characters */
    public static /* synthetic */ boolean m5971b044B044B044B044B(TrustDefender trustDefender) {
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
            int iM5975b044B044B044B044B = m5975b044B044B044B044B();
            int i2 = f1031b043404340434;
            if (((f1035b043404340434 + i2) * i2) % f1029b0434043404340434 != f1033b043404340434) {
                f1031b043404340434 = m5975b044B044B044B044B();
                f1033b043404340434 = m5975b044B044B044B044B();
            }
            f1031b043404340434 = iM5975b044B044B044B044B;
            f1033b043404340434 = 4;
        }
        return trustDefender.f1040b043404340434;
    }

    /* JADX INFO: renamed from: b044Bыы044Bы044B044B, reason: contains not printable characters */
    public static int m5972b044B044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bы044B044Bы044B044B044B, reason: contains not printable characters */
    private static synchronized TrustDefender m5973b044B044B044B044B044B() {
        int i = f1031b043404340434;
        if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != m5968b044B044B044B044B044B()) {
            f1031b043404340434 = 5;
            f1033b043404340434 = 15;
        }
        try {
            TrustDefender trustDefender = f1036b04340434;
            if (trustDefender != null) {
                return trustDefender;
            }
            TrustDefender trustDefender2 = new TrustDefender();
            if (((f1031b043404340434 + m5972b044B044B044B044B()) * f1031b043404340434) % f1029b0434043404340434 != f1033b043404340434) {
                f1031b043404340434 = 65;
                f1033b043404340434 = m5975b044B044B044B044B();
            }
            f1036b04340434 = trustDefender2;
            return trustDefender2;
        } catch (Exception e) {
            throw e;
        }
        throw th;
    }

    /* JADX INFO: renamed from: bы044B044Bыы044B044B, reason: contains not printable characters */
    public static /* synthetic */ void m5974b044B044B044B044B(TrustDefender trustDefender, String str, String str2, String str3, String str4, mkkkmm.mmkkmm mmkkmmVar, boolean z, StrongAuth.StrongAuthCallback strongAuthCallback, EndNotifier endNotifier, boolean z2) throws Throwable {
        int i = f1031b043404340434;
        if (((f1035b043404340434 + i) * i) % m5978b044B044B044B() != f1033b043404340434) {
            f1031b043404340434 = 95;
            f1033b043404340434 = m5975b044B044B044B044B();
            int iM5975b044B044B044B044B = m5975b044B044B044B044B();
            if ((iM5975b044B044B044B044B * (f1035b043404340434 + iM5975b044B044B044B044B)) % f1029b0434043404340434 != 0) {
                f1031b043404340434 = 36;
                f1033b043404340434 = m5975b044B044B044B044B();
            }
        }
        trustDefender.m5976b044B044B044B044B(str, str2, str3, str4, mmkkmmVar, z, strongAuthCallback, endNotifier, z2);
    }

    /* JADX INFO: renamed from: bы044Bы044Bы044B044B, reason: contains not printable characters */
    public static int m5975b044B044B044B044B() {
        return 40;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0354  */
    /* JADX INFO: renamed from: bыы044B044Bы044B044B, reason: contains not printable characters */
    private void m5976b044B044B044B044B(String str, String str2, String str3, String str4, mkkkmm.mmkkmm mmkkmmVar, boolean z, StrongAuth.StrongAuthCallback strongAuthCallback, EndNotifier endNotifier, boolean z2) throws Throwable {
        THMStatusCode tHMStatusCode;
        THMStatusCode tHMStatusCode2;
        int i;
        mkkkmm.kkmkmm kkmkmmVarM6680b042F042F042F042F;
        String str5;
        String str6 = str;
        Class cls = Character.TYPE;
        THMStatusCode tHMStatusCode3 = null;
        try {
            try {
                try {
                    try {
                        try {
                            if (!this.f1095b0411041104110411.m6751b041F041F()) {
                                try {
                                    kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(",җ{\u0001\u0002\u0013ҜҝҞ\u0003\b\t\u001aң", (char) 128, '7', (char) 0), String.class, cls, cls).invoke(null, "Kms jplxjj", Character.valueOf(Typography.half), (char) 1));
                                    m5969b044B044B044B044B044B(str6, THMStatusCode.THM_Internal_Error, endNotifier);
                                    return;
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            }
                            if (!this.f1095b0411041104110411.m6742b041F041F041F(this.f1093b04110411041104110411)) {
                                m5969b044B044B044B044B044B(str6, THMStatusCode.THM_Internal_Error, endNotifier);
                                return;
                            }
                            kkxkxx.kkkxxx kkkxxxVar = this.f1109b041104110411;
                            if (kkkxxxVar == null) {
                                m5969b044B044B044B044B044B(str6, THMStatusCode.THM_Internal_Error, endNotifier);
                                return;
                            }
                            System.currentTimeMillis();
                            kkmmkk kkmmkkVar = new kkmmkk();
                            int i2 = f1031b043404340434;
                            if ((i2 * (i2 + f1035b043404340434)) % f1029b0434043404340434 != 0) {
                                f1031b043404340434 = 38;
                                f1033b043404340434 = 88;
                            }
                            mmkmmm mmkmmmVarM6029b0413041304130413 = m6029b0413041304130413(str6, kkmmkkVar);
                            String str7 = mmkmmmVarM6029b0413041304130413.f2285b041704170417;
                            ggdgdg.dgdgdg scanData = getScanData(mmkmmmVarM6029b0413041304130413);
                            String str8 = str2 == null ? "" : str2;
                            byte[] bArrM6755b042F042F042F042F = mkmmkm.m6755b042F042F042F042F(mmkmmmVarM6029b0413041304130413.f2290b04170417);
                            if (str3 == null || str4 == null) {
                                kkmkmmVarM6680b042F042F042F042F = mkkkmm.m6680b042F042F042F042F(mkkkmm.mkmkmm.MISSING_PARAMETER, null);
                            } else {
                                kkmkmmVarM6680b042F042F042F042F = z2 ? mkkkmm.m6686b042F042F042F(kkkxxxVar, mmkkmmVar, str8, str3, str4, bArrM6755b042F042F042F042F, strongAuthCallback) : mkkkmm.m6694b042F042F042F(kkkxxxVar, mmkkmmVar, str8, str3, str4, bArrM6755b042F042F042F042F, strongAuthCallback);
                            }
                            kkkkxx kkkkxxVar = new kkkkxx();
                            if (!z) {
                                try {
                                    try {
                                        kkkkxxVar.put((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("yǨǧDGFUǢǡ>A@Oǜ", (char) 204, (char) 3), String.class, cls, cls, cls).invoke(null, "=,+@B", (char) 128, '7', (char) 0), kkmkmmVarM6680b042F042F042F042F.f2119b0448044804480448.f2129b0448044804480448);
                                    } catch (InvocationTargetException e2) {
                                        throw e2.getCause();
                                    }
                                } catch (dddgdg.dddddg e3) {
                                    e = e3;
                                    str6 = str;
                                    tHMStatusCode2 = e.f1130b042704270427;
                                    m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                } catch (IllegalArgumentException unused) {
                                    str6 = str;
                                    tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Unsupported;
                                    m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                } catch (InterruptedException e4) {
                                    e = e4;
                                    str6 = str;
                                    tHMStatusCode = null;
                                    try {
                                        try {
                                            kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\\Ӈ,12CӌӍӎ389Jӓ", 'y', (char) 0), String.class, cls, cls).invoke(null, ":NQT_aSa\u0010cWdiZik\u0018bhoaoptpugg", 's', (char) 1), e);
                                            tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Cancelled;
                                            i = f1031b043404340434;
                                            if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != f1033b043404340434) {
                                                f1031b043404340434 = 41;
                                                f1033b043404340434 = m5975b044B044B044B044B();
                                            }
                                            m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                        } catch (InvocationTargetException e5) {
                                            throw e5.getCause();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        tHMStatusCode3 = tHMStatusCode;
                                        m5969b044B044B044B044B044B(str6, tHMStatusCode3, endNotifier);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str6 = str;
                                    tHMStatusCode3 = null;
                                    try {
                                        kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(" ̌̋jml{̆̅dgfù", (char) 148, (char) 172, (char) 2), String.class, cls, cls, cls).invoke(null, "?SVYdfXf\u0015h\\in_np\u001dd`imgg", (char) 202, (char) 221, (char) 0), th);
                                        tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Failed;
                                        m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                    } catch (InvocationTargetException e6) {
                                        throw e6.getCause();
                                    }
                                }
                            } else if (kkmkmmVarM6680b042F042F042F042F.f2119b0448044804480448.f2130b0448044804480448 != THMStatusCode.THM_OK) {
                                try {
                                    kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Oл\u001f$%6рст&+,=ч", (char) 202, (char) 221, (char) 0), String.class, cls, cls).invoke(null, "b\u0003\u007f{yq)I|zm$icjldb", 'p', (char) 2));
                                    m5969b044B044B044B044B044B(str6, kkmkmmVarM6680b042F042F042F042F.f2119b0448044804480448.f2130b0448044804480448, endNotifier);
                                    return;
                                } catch (InvocationTargetException e7) {
                                    throw e7.getCause();
                                }
                            }
                            char c = 129;
                            if (kkmkmmVarM6680b042F042F042F042F.f2120b044804480448 != null) {
                                if (z2) {
                                    try {
                                        str5 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("fՐ6;<MՕՖ\u0557=BCT՜", (char) 129, (char) 1), String.class, cls, cls).invoke(null, "m\\[mi", 'y', (char) 0);
                                    } catch (InvocationTargetException e8) {
                                        throw e8.getCause();
                                    }
                                } else {
                                    try {
                                        str5 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("JԴԵ\u001b !2ԺԻ!&'8Հ", 's', (char) 1), String.class, cls, cls, cls).invoke(null, "1\u001e\u001b.# ", (char) 148, (char) 172, (char) 2);
                                    } catch (InvocationTargetException e9) {
                                        throw e9.getCause();
                                    }
                                }
                                String str9 = kkmkmmVarM6680b042F042F042F042F.f2120b044804480448;
                                kkkkxxVar.m6283b042D(str5, str9, Integer.valueOf(str9.length() + 1));
                                String str10 = f1034b043404340434;
                                StringBuilder sb = new StringBuilder();
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3Ξ~\u0002\u0001\u0010ΙΘΗwzy\tΒ", AbstractJsonLexerKt.COLON, (char) 3), String.class, cls, cls).invoke(null, "^{\u0004y\u0006s\u0006us.\u007fqrs||ygymrp!cqcaainbYc\u0016^g-", (char) 204, (char) 3));
                                    sb.append(kkmkmmVarM6680b042F042F042F042F.f2120b044804480448);
                                    kkmkkk.i(str10, sb.toString());
                                } catch (InvocationTargetException e10) {
                                    throw e10.getCause();
                                }
                            } else {
                                c = 129;
                            }
                            dddgdg.ddgddg ddgddgVar = this.m_TDLocationManager;
                            String str11 = this.f1100b042704270427.f1622b04450445;
                            int i3 = f1031b043404340434;
                            if (((f1035b043404340434 + i3) * i3) % f1029b0434043404340434 != f1033b043404340434) {
                                f1031b043404340434 = 97;
                                f1033b043404340434 = m5975b044B044B044B044B();
                            }
                            try {
                                kkkkxx kkkkxxVarM6182b0413 = scanData.m6182b0413(mmkmmmVarM6029b0413041304130413, str11, str, ddgddgVar == null ? null : ddgddgVar.getLocation(), kkkkxxVar);
                                str6 = str;
                                THMStatusCode tHMStatusCodeM6027b0413041304130413 = m6027b0413041304130413(str7, kkkkxxVarM6182b0413, kkmmkkVar);
                                try {
                                    kkmmkkVar.m6395b0419041904190419();
                                    if (tHMStatusCodeM6027b0413041304130413 == THMStatusCode.THM_OK) {
                                        tHMStatusCodeM6027b0413041304130413 = kkmkmmVarM6680b042F042F042F042F.f2119b0448044804480448.f2130b0448044804480448;
                                    }
                                    try {
                                        kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("tӟDIJ[ӤӥӦKPQbӫ", 'e', AbstractJsonLexerKt.COMMA, (char) 3), String.class, cls, cls).invoke(null, "Vjmp{}o},\u007fs\u0001\u0006v\u0006\b4x\u0006\u0005\t\u0006\u007f\u0010\u0002", Character.valueOf(c), (char) 1));
                                        m5969b044B044B044B044B044B(str6, tHMStatusCodeM6027b0413041304130413, endNotifier);
                                    } catch (InvocationTargetException e11) {
                                        throw e11.getCause();
                                    }
                                } catch (dddgdg.dddddg e12) {
                                    e = e12;
                                    tHMStatusCode2 = e.f1130b042704270427;
                                    m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                } catch (IllegalArgumentException unused2) {
                                    tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Unsupported;
                                    m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                } catch (InterruptedException e13) {
                                    e = e13;
                                    tHMStatusCode = tHMStatusCodeM6027b0413041304130413;
                                    kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\\Ӈ,12CӌӍӎ389Jӓ", 'y', (char) 0), String.class, cls, cls).invoke(null, ":NQT_aSa\u0010cWdiZik\u0018bhoaoptpugg", 's', (char) 1), e);
                                    tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Cancelled;
                                    i = f1031b043404340434;
                                    if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != f1033b043404340434) {
                                        f1031b043404340434 = 41;
                                        f1033b043404340434 = m5975b044B044B044B044B();
                                    }
                                    m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                } catch (Throwable th3) {
                                    th = th3;
                                    tHMStatusCode3 = tHMStatusCodeM6027b0413041304130413;
                                    kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(" ̌̋jml{̆̅dgfù", (char) 148, (char) 172, (char) 2), String.class, cls, cls, cls).invoke(null, "?SVYdfXf\u0015h\\in_np\u001dd`imgg", (char) 202, (char) 221, (char) 0), th);
                                    tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Failed;
                                    m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                                }
                            } catch (dddgdg.dddddg e14) {
                                e = e14;
                                str6 = str;
                                tHMStatusCode2 = e.f1130b042704270427;
                                m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                            } catch (IllegalArgumentException unused3) {
                                str6 = str;
                                tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Unsupported;
                                m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                            } catch (InterruptedException e15) {
                                e = e15;
                                str6 = str;
                                tHMStatusCode = null;
                                kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\\Ӈ,12CӌӍӎ389Jӓ", 'y', (char) 0), String.class, cls, cls).invoke(null, ":NQT_aSa\u0010cWdiZik\u0018bhoaoptpugg", 's', (char) 1), e);
                                tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Cancelled;
                                i = f1031b043404340434;
                                if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != f1033b043404340434) {
                                    f1031b043404340434 = 41;
                                    f1033b043404340434 = m5975b044B044B044B044B();
                                }
                                m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                            } catch (Throwable th4) {
                                th = th4;
                                str6 = str;
                                tHMStatusCode3 = null;
                                kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(" ̌̋jml{̆̅dgfù", (char) 148, (char) 172, (char) 2), String.class, cls, cls, cls).invoke(null, "?SVYdfXf\u0015h\\in_np\u001dd`imgg", (char) 202, (char) 221, (char) 0), th);
                                tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Failed;
                                m5969b044B044B044B044B044B(str6, tHMStatusCode2, endNotifier);
                            }
                        } catch (IllegalArgumentException unused4) {
                        } catch (InterruptedException e16) {
                            e = e16;
                            tHMStatusCode = null;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (dddgdg.dddddg e17) {
                        e = e17;
                    }
                } catch (dddgdg.dddddg e18) {
                    e = e18;
                }
            } catch (IllegalArgumentException unused5) {
            } catch (InterruptedException e19) {
                e = e19;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            m5969b044B044B044B044B044B(str6, tHMStatusCode3, endNotifier);
            throw th;
        }
    }

    /* JADX INFO: renamed from: bыы044Bыы044B044B, reason: contains not printable characters */
    public static /* synthetic */ String m5977b044B044B044B() {
        int iM5975b044B044B044B044B = m5975b044B044B044B044B();
        int i = f1035b043404340434;
        int i2 = f1031b043404340434;
        if ((i2 * (i2 + i)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = 71;
        }
        if (((iM5975b044B044B044B044B + i) * m5975b044B044B044B044B()) % f1029b0434043404340434 != f1033b043404340434) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        return f1034b043404340434;
    }

    /* JADX INFO: renamed from: bыыы044Bы044B044B, reason: contains not printable characters */
    public static int m5978b044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: bыыыы044B044B044B, reason: contains not printable characters */
    private String m5979b044B044B044B(String str, final String str2, final String str3, final String str4, String str5, final boolean z, final StrongAuth.StrongAuthCallback strongAuthCallback, final EndNotifier endNotifier, final boolean z2) throws Throwable {
        final String strM6762b042F042F042F042F = mkmmkm.m6762b042F042F042F042F(str);
        if (strM6762b042F042F042F042F.equals(str)) {
            final mkkkmm.mmkkmm mmkkmmVarM6707b042F042F042F042F042F = mkkkmm.mmkkmm.m6707b042F042F042F042F042F(str5);
            try {
                Thread.class.getMethod(wjjjjj.m6266b043704370437("pr`ru", Typography.half, (char) 1), null).invoke(new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.TrustDefender.3

                    /* JADX INFO: renamed from: b04360436жжжж, reason: contains not printable characters */
                    public static int f1055b04360436 = 2;

                    /* JADX INFO: renamed from: bж0436жжжж, reason: contains not printable characters */
                    public static int f1056b0436 = 1;

                    /* JADX INFO: renamed from: bыыыыы044B044B, reason: contains not printable characters */
                    public static int m5991b044B044B() {
                        return 59;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        TrustDefender.m5974b044B044B044B044B(TrustDefender.this, strM6762b042F042F042F042F, str2, str3, str4, mmkkmmVarM6707b042F042F042F042F042F, z, strongAuthCallback, endNotifier, z2);
                        try {
                            throw null;
                        } catch (Exception unused) {
                        }
                    }
                }), null);
                return strM6762b042F042F042F042F;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        String str6 = f1034b043404340434;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("qϜϛ<?>Mϖϕ698Gϐ", 'p', (char) 2);
        Class cls = Character.TYPE;
        try {
            kkmkkk.i(str6, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u001fA@>>8\u0013HH=u\u001d9BFPNB\u0018~3FUVMTT\u0007QM\nfi\rWb\u0010_ag\u0014kWca]&\u001b_^l&t!rushkll7", (char) 15, Character.valueOf(Typography.less), (char) 3), str);
            m5969b044B044B044B044B044B(str, THMStatusCode.THM_StrongAuth_Failed, endNotifier);
            int i = f1031b043404340434;
            int i2 = f1035b043404340434 + i;
            int iM5975b044B044B044B044B = m5975b044B044B044B044B();
            int iM5972b044B044B044B044B = iM5975b044B044B044B044B * (m5972b044B044B044B044B() + iM5975b044B044B044B044B);
            int i3 = f1029b0434043404340434;
            if (iM5972b044B044B044B044B % i3 != 0) {
                f1031b043404340434 = 30;
                f1033b043404340434 = 39;
            }
            if ((i2 * i) % i3 != f1033b043404340434) {
                f1031b043404340434 = 89;
                f1033b043404340434 = 33;
            }
            return str;
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    public static TrustDefender getInstance() {
        TrustDefender trustDefender = f1036b04340434;
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        return trustDefender != null ? trustDefender : m5973b044B044B044B044B044B();
    }

    /* JADX INFO: renamed from: b044B044B044Bы044B044B044B, reason: contains not printable characters */
    public void m5980b044B044B044B044B044B044B() {
        this.f1040b043404340434 = false;
        String str = f1034b043404340434;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("%Ґtyz\fҕҖҗ{\u0001\u0002\u0013Ҝ", '!', (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "%4B43;k4=h7-,pc$0:_%311-\u001fX()%\u001b\u001d\u001f\u001b\u001f\u0017N%\u0016\u0018\u0017I\u000b\rF\b\u0011\u0013\u0006\r\u0006\u0004>~\u0003\u0010\u007f\f8", (char) 227, (char) 3));
                sb.append(this.f1038b0434043404340434);
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("BԬ\u0012\u0017\u0018)ԱԲԳ\u0019\u001e\u001f0Ը", (char) 222, (char) 0), String.class, cls, cls).invoke(null, "b1.231</.;;2B}", '!', (char) 1));
                    kkmkkk.i(str, sb.toString());
                    Timer timer = this.f1042b043404340434;
                    if (timer != null) {
                        timer.cancel();
                    }
                    this.f1042b043404340434 = new Timer();
                    this.f1042b043404340434.schedule(new TimerTask() { // from class: com.threatmetrix.TrustDefender.TrustDefender.2
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            synchronized (this) {
                                try {
                                    if (!TrustDefender.m5971b044B044B044B044B(TrustDefender.this)) {
                                        TrustDefender.this.f1103b0427 = false;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }, this.f1038b0434043404340434);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Exception e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b044Bы044B044Bы044B044B, reason: contains not printable characters */
    public String m5981b044B044B044B044B044B(final String str, String str2, final String str3, final String str4, final StrongAuth.StrongAuthPromptCallback strongAuthPromptCallback, final EndNotifier endNotifier) throws Exception {
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % m5978b044B044B044B() != 0) {
            int iM5975b044B044B044B044B = m5975b044B044B044B044B();
            f1031b043404340434 = iM5975b044B044B044B044B;
            f1033b043404340434 = 72;
            if (((f1035b043404340434 + iM5975b044B044B044B044B) * iM5975b044B044B044B044B) % f1029b0434043404340434 != 72) {
                f1031b043404340434 = m5975b044B044B044B044B();
                f1033b043404340434 = 77;
            }
        }
        final String strM6757b042F042F042F042F = mkmmkm.m6757b042F042F042F042F();
        try {
            Thread.class.getMethod(wjjjjj.m6266b043704370437("35#58", '?', (char) 0), null).invoke(new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.TrustDefender.5

                /* JADX INFO: renamed from: b04360436жж0436ж, reason: contains not printable characters */
                public static int f1075b043604360436 = 29;

                /* JADX INFO: renamed from: b0436ж0436ж0436ж, reason: contains not printable characters */
                public static int f1076b043604360436 = 1;

                /* JADX INFO: renamed from: bж04360436ж0436ж, reason: contains not printable characters */
                public static int f1077b043604360436 = 2;

                /* JADX INFO: renamed from: bжж0436ж0436ж, reason: contains not printable characters */
                public static int f1078b04360436;

                /* JADX INFO: renamed from: b044B044Bыыы044B044B, reason: contains not printable characters */
                public static int m5994b044B044B044B044B() {
                    return 93;
                }

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    TrustDefender trustDefender = TrustDefender.this;
                    String str5 = strM6757b042F042F042F042F;
                    int i2 = f1075b043604360436;
                    if (((f1076b043604360436 + i2) * i2) % f1077b043604360436 != f1078b04360436) {
                        int iM5994b044B044B044B044B = m5994b044B044B044B044B();
                        f1075b043604360436 = iM5994b044B044B044B044B;
                        f1078b04360436 = 51;
                        if (((f1076b043604360436 + iM5994b044B044B044B044B) * iM5994b044B044B044B044B) % f1077b043604360436 != 51) {
                            f1075b043604360436 = 81;
                            f1078b04360436 = m5994b044B044B044B044B();
                        }
                    }
                    TrustDefender.m5974b044B044B044B044B(trustDefender, str5, str3, str4, str, mkkkmm.mmkkmm.THM_USER_PRESENCE, true, strongAuthPromptCallback, endNotifier, true);
                }
            }), null);
            return strM6757b042F042F042F042F;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg
    /* JADX INFO: renamed from: b044Bы044Bы044B044B044B, reason: contains not printable characters */
    public xxxkkk mo5982b044B044B044B044B044B(kkxkxx.kkkxxx kkkxxxVar) {
        kkkxkk kkkxkkVar;
        int iM5975b044B044B044B044B = m5975b044B044B044B044B();
        if ((iM5975b044B044B044B044B * (f1035b043404340434 + iM5975b044B044B044B044B)) % m5978b044B044B044B() != 0) {
            f1031b043404340434 = 13;
            f1033b043404340434 = 64;
        }
        mmmkkm.m6857b043D043D();
        boolean z = (this.f1112b04270427.get() & 38) != 0;
        if (xxxxkk.xxkkkx.m7047b0435() && z) {
            try {
                kkkxkkVar = new kkkxkk(kkkxxxVar, this.f1112b04270427.get());
                int i = f1031b043404340434;
                if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != f1033b043404340434) {
                    f1031b043404340434 = 89;
                    f1033b043404340434 = m5975b044B044B044B044B();
                }
            } catch (InterruptedException | RuntimeException unused) {
                kkkxkkVar = null;
            }
        } else {
            kkkxkkVar = null;
        }
        if (kkkxkkVar != null) {
            return kkkxkkVar;
        }
        xxxkkk xxxkkkVar = new xxxkkk();
        xxxkkkVar.f2424b043304330433 = xkxxxx.m6920b041304130413(kkkxxxVar);
        return xxxkkkVar;
    }

    /* JADX INFO: renamed from: b044Bыы044B044B044B044B, reason: contains not printable characters */
    public void m5983b044B044B044B044B044B() throws Exception {
        this.f1095b0411041104110411.m6742b041F041F041F(this.f1093b04110411041104110411);
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        m6024b0413041304130413();
        int i2 = f1031b043404340434;
        if ((i2 * (f1035b043404340434 + i2)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = 97;
            f1033b043404340434 = 46;
        }
        this.f1095b0411041104110411.m6738b041F041F041F041F();
        f1036b04340434 = null;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg
    /* JADX INFO: renamed from: b044Bыыы044B044B044B, reason: contains not printable characters */
    public void mo5984b044B044B044B044B(kkxkxx.kkkxxx kkkxxxVar) throws Exception {
        int i = this.f1038b0434043404340434;
        int i2 = f1031b043404340434;
        if (((f1035b043404340434 + i2) * i2) % m5978b044B044B044B() != m5968b044B044B044B044B044B()) {
            int i3 = f1031b043404340434;
            if ((i3 * (f1035b043404340434 + i3)) % f1029b0434043404340434 != 0) {
                f1031b043404340434 = 71;
                f1033b043404340434 = m5975b044B044B044B044B();
            }
            f1031b043404340434 = 75;
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        if (i > 0) {
            kmkmmm.m6564b042F042F042F(this, kkkxxxVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x013e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:60:0x017d  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    @Override // com.threatmetrix.TrustDefender.dddgdg
    /* JADX INFO: renamed from: bы044B044B044Bы044B044B, reason: contains not printable characters */
    public boolean mo5985b044B044B044B044B044B(int i, boolean z, final dddgdg.dgdddg dgdddgVar) throws Throwable {
        final int i2;
        int i3;
        String str;
        Class cls;
        long j;
        int i4;
        int i5;
        boolean z2;
        dddgdg.dgdddg dgdddgVar2 = dddgdg.dgdddg.init;
        try {
            try {
                try {
                    try {
                        if (dgdddgVar != dgdddgVar2) {
                            if (dgdddgVar == dddgdg.dgdddg.doProfileRequest) {
                                mmkmkk.m6819b041904190419(this.f1109b041104110411.f1802b041B041B041B);
                                if (this.f1044b04340434) {
                                    return false;
                                }
                                i3 = this.f1043b04340434;
                            } else {
                                i2 = i;
                            }
                            str = f1034b043404340434;
                            StringBuilder sb = new StringBuilder();
                            String strM6267b043704370437 = wjjjjj.m6267b043704370437("6̢̡\u0001\u0004\u0003\u0012̛̜z}|\f̖", (char) 192, 'j', (char) 2);
                            cls = Character.TYPE;
                            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "8B\"23:/41\u001e-*6n", (char) 192, 'j', (char) 2));
                            sb.append(dgdddgVar);
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("LԶԷ\u001d\"#4ԼԽ#():Ղ", (char) 232, (char) 0), String.class, cls, cls, cls).invoke(null, "\\nU$\u0019+%$*$]2#\"0b%8e:<*<?11", (char) 228, '2', (char) 0));
                            kkmkkk.i(str, sb.toString());
                            if ((!z && !this.f1095b0411041104110411.m6745b041F041F041F()) || (!z && !this.f1095b0411041104110411.m6751b041F041F())) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0016Ԁԁfkl}Ԇԇlqr\u0004Ԍ", (char) 228, '2', (char) 0), String.class, cls, cls, cls).invoke(null, "w\u0004ewz\u0004z\u0002\u0001o\u0001\u007f\u000eH", Character.valueOf(Typography.amp), 'l', (char) 3));
                                sb2.append(dgdddgVar);
                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("uӠEJK\\ӥӦӧLQRcӬ", Typography.amp, 'l', (char) 3), String.class, cls, cls).invoke(null, "\u0013%\fNP^beWW\u0015\u0015dfl\u0019cieqcc", (char) 232, (char) 0));
                                kkmkkk.e(str, sb2.toString());
                                return false;
                            }
                            if (dgdddgVar != dddgdg.dgdddg.doProfileRequest || dgdddgVar == dgdddgVar2) {
                                j = this.f1112b04270427.get() & 16384;
                                i4 = 5;
                                while (true) {
                                    try {
                                        i4 /= 0;
                                    } catch (Exception unused) {
                                        f1031b043404340434 = 19;
                                        i5 = dgdddgVar == dddgdg.dgdddg.init ? this.f1037b04340434043404340434 : this.f1039b043404340434;
                                        z2 = true;
                                    }
                                }
                            } else {
                                j = this.f1112b04270427.get();
                                i5 = 0;
                                z2 = false;
                            }
                            if ((j & 28672) != 0) {
                                if (!this.f1095b0411041104110411.m6752b041F041F(z2)) {
                                    try {
                                        kkmkkk.w(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("IҴ\u0019\u001e\u001f0ҹҺһ %&7Ӏ", 'f', (char) 0), String.class, cls, cls).invoke(null, ":KJX\u000bMY`TQUk\u0013]c\u0016gjhamapq\u001fos\"fesilt)|p}\u0003s\u0003\u0005vv?4vx\u0007\u000b\u000e\u0004\n\u0004", 'f', (char) 0));
                                        return false;
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    }
                                }
                                final long j2 = j;
                                final boolean z3 = z2;
                                final int i6 = i5;
                                try {
                                    Thread.class.getMethod(wjjjjj.m6266b043704370437("\u000b\rz\r\u0010", '2', (char) 4), null).invoke(new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.TrustDefender.1

                                        /* JADX INFO: renamed from: b04340434дд04340434, reason: contains not printable characters */
                                        public static int f1046b0434043404340434 = 1;

                                        /* JADX INFO: renamed from: bдд0434д04340434, reason: contains not printable characters */
                                        public static int f1047b043404340434 = 2;

                                        /* JADX INFO: renamed from: b044B044B044B044B044Bы044B, reason: contains not printable characters */
                                        public static int m5989b044B044B044B044B044B044B() {
                                            return 1;
                                        }

                                        /* JADX INFO: renamed from: bы044B044B044B044Bы044B, reason: contains not printable characters */
                                        public static int m5990b044B044B044B044B044B() {
                                            return 62;
                                        }

                                        /* JADX WARN: Code duplicated, block: B:55:0x018b  */
                                        @Override // java.lang.Runnable
                                        public void run() throws Exception {
                                            char c;
                                            char c2;
                                            char c3;
                                            char c4;
                                            int i7;
                                            Class cls2 = Character.TYPE;
                                            try {
                                                try {
                                                    try {
                                                        long j3 = j2;
                                                        int i8 = (j3 & kxxkkk.f2038b0433043304330433) != 0 ? 2 : 0;
                                                        if ((j3 & 16384) != 0 || (j3 & kxxkkk.f2024b04100410041004100410) != 0) {
                                                            i8 |= 1;
                                                        }
                                                        if ((j3 & 524288) != 0) {
                                                            i8 |= 32;
                                                        }
                                                        if (!z3) {
                                                            i8 |= 16;
                                                        }
                                                        int i9 = i8;
                                                        c = 170;
                                                        try {
                                                            c2 = 30;
                                                            try {
                                                                kmmkkk.m6567b041D041D041D041D().m6607b041D041D(TrustDefender.this.f1109b041104110411, i9, i6, i2);
                                                                String strM5977b044B044B044B = TrustDefender.m5977b044B044B044B();
                                                                StringBuilder sb3 = new StringBuilder();
                                                                int i10 = f1046b0434043404340434;
                                                                if ((i10 * (m5989b044B044B044B044B044B044B() + i10)) % f1047b043404340434 != 0) {
                                                                    f1046b0434043404340434 = 90;
                                                                    f1047b043404340434 = m5990b044B044B044B044B044B();
                                                                }
                                                                try {
                                                                    sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2Ԝԝ\u0003\b\t\u001aԢԣ\t\u000e\u000f Ԩ", (char) 206, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "NX8HIPEJG4C@L\u0005", Character.valueOf(Typography.copyright), (char) 147, (char) 1));
                                                                    sb3.append(dgdddgVar);
                                                                    try {
                                                                        sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("aы-0/>цхф&)(7п", 'a', '`', (char) 1), String.class, cls2, cls2).invoke(null, "SeL\u0011\u001e\u001d!\u001e\u0018(\u001a", (char) 148, (char) 1));
                                                                        kkmkkk.i(strM5977b044B044B044B, sb3.toString());
                                                                        TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                    } catch (InvocationTargetException e2) {
                                                                        throw e2.getCause();
                                                                    }
                                                                } catch (InvocationTargetException e3) {
                                                                    throw e3.getCause();
                                                                }
                                                            } catch (InterruptedException unused2) {
                                                                String strM5977b044B044B044B2 = TrustDefender.m5977b044B044B044B();
                                                                StringBuilder sb4 = new StringBuilder();
                                                                try {
                                                                    sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019΄dgfuͿ;ͽ]`_n\u0378", c2, c, (char) 2), String.class, cls2, cls2).invoke(null, "V`@PQXMRO<KHT\r", (char) 141, (char) 2));
                                                                    sb4.append(dgdddgVar);
                                                                    try {
                                                                        sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("7\u03a2Ρ\u0002\u0005\u0004\u0013ΜΛ{~}\rΖ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 5), String.class, cls2, cls2, cls2).invoke(null, "(8\u001d_jgid\\jZ", 'a', '`', (char) 1));
                                                                        kkmkkk.i(strM5977b044B044B044B2, sb4.toString());
                                                                        TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                    } catch (InvocationTargetException e4) {
                                                                        throw e4.getCause();
                                                                    }
                                                                } catch (InvocationTargetException e5) {
                                                                    throw e5.getCause();
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                try {
                                                                    String strM5977b044B044B044B3 = TrustDefender.m5977b044B044B044B();
                                                                    StringBuilder sb5 = new StringBuilder();
                                                                    c3 = 242;
                                                                    c4 = 221;
                                                                    try {
                                                                        try {
                                                                            sb5.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ҫҬ\u0011\u0016\u0017(ұҲ\u0017\u001c\u001d.ҷ", AbstractJsonLexerKt.END_LIST, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "c\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u00055}\u00072\u0002qrynsp*|kht", 'z', (char) 152, (char) 1));
                                                                            sb5.append(th.toString());
                                                                            kkmkkk.w(strM5977b044B044B044B3, sb5.toString());
                                                                            String strM5977b044B044B044B4 = TrustDefender.m5977b044B044B044B();
                                                                            StringBuilder sb6 = new StringBuilder();
                                                                            try {
                                                                                sb6.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ґҒv{|\u000eҗҘ|\u0002\u0003\u0014ҝ", (char) 232, (char) 165, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "\u001b%\u0005\u0015\u0016\u001d\u0012\u0017\u0014\u0001\u0010\r\u0019Q", Character.valueOf(c2), Character.valueOf(c), (char) 2));
                                                                                dddgdg.dgdddg dgdddgVar3 = dgdddgVar;
                                                                                i7 = f1046b0434043404340434;
                                                                                if ((i7 * (m5989b044B044B044B044B044B044B() + i7)) % f1047b043404340434 != 0) {
                                                                                    f1046b0434043404340434 = m5990b044B044B044B044B044B();
                                                                                    f1047b043404340434 = 58;
                                                                                }
                                                                                sb6.append(dgdddgVar3);
                                                                                try {
                                                                                    sb6.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0001ѪѩKNM\\ѤѣEHGVў", 'z', (char) 152, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "VfK\u000e\u0019\u0016\u0018\u0013\u000b\u0019\t", (char) 221, (char) 242, (char) 2));
                                                                                    kkmkkk.i(strM5977b044B044B044B4, sb6.toString());
                                                                                    TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                                } catch (InvocationTargetException e6) {
                                                                                    throw e6.getCause();
                                                                                }
                                                                            } catch (InvocationTargetException e7) {
                                                                                throw e7.getCause();
                                                                            }
                                                                        } catch (InvocationTargetException e8) {
                                                                            throw e8.getCause();
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        String strM5977b044B044B044B5 = TrustDefender.m5977b044B044B044B();
                                                                        StringBuilder sb7 = new StringBuilder();
                                                                        try {
                                                                            sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0010ɽɼZ]\\kɷɶTWVeɱ", c4, c3, (char) 2), String.class, cls2, cls2, cls2).invoke(null, "akK[\\cX]ZGVS_\u0018", (char) 26, (char) 150, (char) 1));
                                                                            sb7.append(dgdddgVar);
                                                                            try {
                                                                                sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("_ӈ+.-<ӃӂӁ$'&5Ҽ", (char) 26, (char) 150, (char) 1), String.class, cls2, cls2).invoke(null, "}\u000er5@=?:2@0", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 5));
                                                                                kkmkkk.i(strM5977b044B044B044B5, sb7.toString());
                                                                                TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                                throw th;
                                                                            } catch (InvocationTargetException e9) {
                                                                                throw e9.getCause();
                                                                            }
                                                                        } catch (InvocationTargetException e10) {
                                                                            throw e10.getCause();
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    c3 = 242;
                                                                    c4 = 221;
                                                                }
                                                            }
                                                        } catch (InterruptedException unused3) {
                                                            c2 = 30;
                                                            String strM5977b044B044B044B6 = TrustDefender.m5977b044B044B044B();
                                                            StringBuilder sb8 = new StringBuilder();
                                                            sb8.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019΄dgfuͿ;ͽ]`_n\u0378", c2, c, (char) 2), String.class, cls2, cls2).invoke(null, "V`@PQXMRO<KHT\r", (char) 141, (char) 2));
                                                            sb8.append(dgdddgVar);
                                                            sb8.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("7\u03a2Ρ\u0002\u0005\u0004\u0013ΜΛ{~}\rΖ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 5), String.class, cls2, cls2, cls2).invoke(null, "(8\u001d_jgid\\jZ", 'a', '`', (char) 1));
                                                            kkmkkk.i(strM5977b044B044B044B6, sb8.toString());
                                                            TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            c2 = 30;
                                                            String strM5977b044B044B044B7 = TrustDefender.m5977b044B044B044B();
                                                            StringBuilder sb9 = new StringBuilder();
                                                            c3 = 242;
                                                            c4 = 221;
                                                            sb9.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ҫҬ\u0011\u0016\u0017(ұҲ\u0017\u001c\u001d.ҷ", AbstractJsonLexerKt.END_LIST, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "c\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u00055}\u00072\u0002qrynsp*|kht", 'z', (char) 152, (char) 1));
                                                            sb9.append(th.toString());
                                                            kkmkkk.w(strM5977b044B044B044B7, sb9.toString());
                                                            String strM5977b044B044B044B8 = TrustDefender.m5977b044B044B044B();
                                                            StringBuilder sb10 = new StringBuilder();
                                                            sb10.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ґҒv{|\u000eҗҘ|\u0002\u0003\u0014ҝ", (char) 232, (char) 165, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "\u001b%\u0005\u0015\u0016\u001d\u0012\u0017\u0014\u0001\u0010\r\u0019Q", Character.valueOf(c2), Character.valueOf(c), (char) 2));
                                                            dddgdg.dgdddg dgdddgVar4 = dgdddgVar;
                                                            i7 = f1046b0434043404340434;
                                                            if ((i7 * (m5989b044B044B044B044B044B044B() + i7)) % f1047b043404340434 != 0) {
                                                                f1046b0434043404340434 = m5990b044B044B044B044B044B();
                                                                f1047b043404340434 = 58;
                                                            }
                                                            sb10.append(dgdddgVar4);
                                                            sb10.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0001ѪѩKNM\\ѤѣEHGVў", 'z', (char) 152, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "VfK\u000e\u0019\u0016\u0018\u0013\u000b\u0019\t", (char) 221, (char) 242, (char) 2));
                                                            kkmkkk.i(strM5977b044B044B044B8, sb10.toString());
                                                            TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                        }
                                                    } catch (Exception e11) {
                                                        throw e11;
                                                    }
                                                } catch (InterruptedException unused4) {
                                                    c = 170;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    c = 170;
                                                }
                                            } catch (Exception e12) {
                                                throw e12;
                                            }
                                        }
                                    }), null);
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            }
                            return true;
                        }
                        if (this.f1041b04340434) {
                            return false;
                        }
                        i3 = this.f1045b0434;
                        int i7 = f1031b043404340434;
                        if (((f1035b043404340434 + i7) * i7) % f1029b0434043404340434 != f1033b043404340434) {
                            f1031b043404340434 = 48;
                            f1033b043404340434 = 85;
                        }
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("uӠEJK\\ӥӦӧLQRcӬ", Typography.amp, 'l', (char) 3), String.class, cls, cls).invoke(null, "\u0013%\fNP^beWW\u0015\u0015dfl\u0019cieqcc", (char) 232, (char) 0));
                        kkmkkk.e(str, sb2.toString());
                        return false;
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0016Ԁԁfkl}Ԇԇlqr\u0004Ԍ", (char) 228, '2', (char) 0), String.class, cls, cls, cls).invoke(null, "w\u0004ewz\u0004z\u0002\u0001o\u0001\u007f\u000eH", Character.valueOf(Typography.amp), 'l', (char) 3));
                    sb2.append(dgdddgVar);
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("LԶԷ\u001d\"#4ԼԽ#():Ղ", (char) 232, (char) 0), String.class, cls, cls, cls).invoke(null, "\\nU$\u0019+%$*$]2#\"0b%8e:<*<?11", (char) 228, '2', (char) 0));
                kkmkkk.i(str, sb.toString());
                if (!z) {
                    if (dgdddgVar != dddgdg.dgdddg.doProfileRequest) {
                        j = this.f1112b04270427.get() & 16384;
                        i4 = 5;
                        while (true) {
                            i4 /= 0;
                        }
                    } else {
                        j = this.f1112b04270427.get() & 16384;
                        i4 = 5;
                        while (true) {
                            i4 /= 0;
                        }
                    }
                    if ((j & 28672) != 0) {
                        if (!this.f1095b0411041104110411.m6752b041F041F(z2)) {
                            kkmkkk.w(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("IҴ\u0019\u001e\u001f0ҹҺһ %&7Ӏ", 'f', (char) 0), String.class, cls, cls).invoke(null, ":KJX\u000bMY`TQUk\u0013]c\u0016gjhamapq\u001fos\"fesilt)|p}\u0003s\u0003\u0005vv?4vx\u0007\u000b\u000e\u0004\n\u0004", 'f', (char) 0));
                            return false;
                        }
                        final long j3 = j;
                        final boolean z4 = z2;
                        final int i8 = i5;
                        Thread.class.getMethod(wjjjjj.m6266b043704370437("\u000b\rz\r\u0010", '2', (char) 4), null).invoke(new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.TrustDefender.1

                            /* JADX INFO: renamed from: b04340434дд04340434, reason: contains not printable characters */
                            public static int f1046b0434043404340434 = 1;

                            /* JADX INFO: renamed from: bдд0434д04340434, reason: contains not printable characters */
                            public static int f1047b043404340434 = 2;

                            /* JADX INFO: renamed from: b044B044B044B044B044Bы044B, reason: contains not printable characters */
                            public static int m5989b044B044B044B044B044B044B() {
                                return 1;
                            }

                            /* JADX INFO: renamed from: bы044B044B044B044Bы044B, reason: contains not printable characters */
                            public static int m5990b044B044B044B044B044B() {
                                return 62;
                            }

                            /* JADX WARN: Code duplicated, block: B:55:0x018b  */
                            @Override // java.lang.Runnable
                            public void run() throws Exception {
                                char c;
                                char c2;
                                char c3;
                                char c4;
                                int i9;
                                Class cls2 = Character.TYPE;
                                try {
                                    try {
                                        try {
                                            long j4 = j3;
                                            int i10 = (j4 & kxxkkk.f2038b0433043304330433) != 0 ? 2 : 0;
                                            if ((j4 & 16384) != 0 || (j4 & kxxkkk.f2024b04100410041004100410) != 0) {
                                                i10 |= 1;
                                            }
                                            if ((j4 & 524288) != 0) {
                                                i10 |= 32;
                                            }
                                            if (!z4) {
                                                i10 |= 16;
                                            }
                                            int i11 = i10;
                                            c = 170;
                                            try {
                                                c2 = 30;
                                                try {
                                                    kmmkkk.m6567b041D041D041D041D().m6607b041D041D(TrustDefender.this.f1109b041104110411, i11, i8, i2);
                                                    String strM5977b044B044B044B = TrustDefender.m5977b044B044B044B();
                                                    StringBuilder sb3 = new StringBuilder();
                                                    int i12 = f1046b0434043404340434;
                                                    if ((i12 * (m5989b044B044B044B044B044B044B() + i12)) % f1047b043404340434 != 0) {
                                                        f1046b0434043404340434 = 90;
                                                        f1047b043404340434 = m5990b044B044B044B044B044B();
                                                    }
                                                    try {
                                                        sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2Ԝԝ\u0003\b\t\u001aԢԣ\t\u000e\u000f Ԩ", (char) 206, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "NX8HIPEJG4C@L\u0005", Character.valueOf(Typography.copyright), (char) 147, (char) 1));
                                                        sb3.append(dgdddgVar);
                                                        try {
                                                            sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("aы-0/>цхф&)(7п", 'a', '`', (char) 1), String.class, cls2, cls2).invoke(null, "SeL\u0011\u001e\u001d!\u001e\u0018(\u001a", (char) 148, (char) 1));
                                                            kkmkkk.i(strM5977b044B044B044B, sb3.toString());
                                                            TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                        } catch (InvocationTargetException e5) {
                                                            throw e5.getCause();
                                                        }
                                                    } catch (InvocationTargetException e6) {
                                                        throw e6.getCause();
                                                    }
                                                } catch (InterruptedException unused2) {
                                                    String strM5977b044B044B044B6 = TrustDefender.m5977b044B044B044B();
                                                    StringBuilder sb8 = new StringBuilder();
                                                    try {
                                                        sb8.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019΄dgfuͿ;ͽ]`_n\u0378", c2, c, (char) 2), String.class, cls2, cls2).invoke(null, "V`@PQXMRO<KHT\r", (char) 141, (char) 2));
                                                        sb8.append(dgdddgVar);
                                                        try {
                                                            sb8.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("7\u03a2Ρ\u0002\u0005\u0004\u0013ΜΛ{~}\rΖ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 5), String.class, cls2, cls2, cls2).invoke(null, "(8\u001d_jgid\\jZ", 'a', '`', (char) 1));
                                                            kkmkkk.i(strM5977b044B044B044B6, sb8.toString());
                                                            TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                        } catch (InvocationTargetException e7) {
                                                            throw e7.getCause();
                                                        }
                                                    } catch (InvocationTargetException e8) {
                                                        throw e8.getCause();
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    try {
                                                        String strM5977b044B044B044B7 = TrustDefender.m5977b044B044B044B();
                                                        StringBuilder sb9 = new StringBuilder();
                                                        c3 = 242;
                                                        c4 = 221;
                                                        try {
                                                            try {
                                                                sb9.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ҫҬ\u0011\u0016\u0017(ұҲ\u0017\u001c\u001d.ҷ", AbstractJsonLexerKt.END_LIST, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "c\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u00055}\u00072\u0002qrynsp*|kht", 'z', (char) 152, (char) 1));
                                                                sb9.append(th.toString());
                                                                kkmkkk.w(strM5977b044B044B044B7, sb9.toString());
                                                                String strM5977b044B044B044B8 = TrustDefender.m5977b044B044B044B();
                                                                StringBuilder sb10 = new StringBuilder();
                                                                try {
                                                                    sb10.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ґҒv{|\u000eҗҘ|\u0002\u0003\u0014ҝ", (char) 232, (char) 165, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "\u001b%\u0005\u0015\u0016\u001d\u0012\u0017\u0014\u0001\u0010\r\u0019Q", Character.valueOf(c2), Character.valueOf(c), (char) 2));
                                                                    dddgdg.dgdddg dgdddgVar4 = dgdddgVar;
                                                                    i9 = f1046b0434043404340434;
                                                                    if ((i9 * (m5989b044B044B044B044B044B044B() + i9)) % f1047b043404340434 != 0) {
                                                                        f1046b0434043404340434 = m5990b044B044B044B044B044B();
                                                                        f1047b043404340434 = 58;
                                                                    }
                                                                    sb10.append(dgdddgVar4);
                                                                    try {
                                                                        sb10.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0001ѪѩKNM\\ѤѣEHGVў", 'z', (char) 152, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "VfK\u000e\u0019\u0016\u0018\u0013\u000b\u0019\t", (char) 221, (char) 242, (char) 2));
                                                                        kkmkkk.i(strM5977b044B044B044B8, sb10.toString());
                                                                        TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                    } catch (InvocationTargetException e9) {
                                                                        throw e9.getCause();
                                                                    }
                                                                } catch (InvocationTargetException e10) {
                                                                    throw e10.getCause();
                                                                }
                                                            } catch (InvocationTargetException e11) {
                                                                throw e11.getCause();
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            String strM5977b044B044B044B5 = TrustDefender.m5977b044B044B044B();
                                                            StringBuilder sb7 = new StringBuilder();
                                                            try {
                                                                sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0010ɽɼZ]\\kɷɶTWVeɱ", c4, c3, (char) 2), String.class, cls2, cls2, cls2).invoke(null, "akK[\\cX]ZGVS_\u0018", (char) 26, (char) 150, (char) 1));
                                                                sb7.append(dgdddgVar);
                                                                try {
                                                                    sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("_ӈ+.-<ӃӂӁ$'&5Ҽ", (char) 26, (char) 150, (char) 1), String.class, cls2, cls2).invoke(null, "}\u000er5@=?:2@0", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 5));
                                                                    kkmkkk.i(strM5977b044B044B044B5, sb7.toString());
                                                                    TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                    throw th;
                                                                } catch (InvocationTargetException e12) {
                                                                    throw e12.getCause();
                                                                }
                                                            } catch (InvocationTargetException e13) {
                                                                throw e13.getCause();
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        c3 = 242;
                                                        c4 = 221;
                                                    }
                                                }
                                            } catch (InterruptedException unused3) {
                                                c2 = 30;
                                                String strM5977b044B044B044B9 = TrustDefender.m5977b044B044B044B();
                                                StringBuilder sb11 = new StringBuilder();
                                                sb11.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019΄dgfuͿ;ͽ]`_n\u0378", c2, c, (char) 2), String.class, cls2, cls2).invoke(null, "V`@PQXMRO<KHT\r", (char) 141, (char) 2));
                                                sb11.append(dgdddgVar);
                                                sb11.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("7\u03a2Ρ\u0002\u0005\u0004\u0013ΜΛ{~}\rΖ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 5), String.class, cls2, cls2, cls2).invoke(null, "(8\u001d_jgid\\jZ", 'a', '`', (char) 1));
                                                kkmkkk.i(strM5977b044B044B044B9, sb11.toString());
                                                TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                            } catch (Throwable th4) {
                                                th = th4;
                                                c2 = 30;
                                                String strM5977b044B044B044B10 = TrustDefender.m5977b044B044B044B();
                                                StringBuilder sb12 = new StringBuilder();
                                                c3 = 242;
                                                c4 = 221;
                                                sb12.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ҫҬ\u0011\u0016\u0017(ұҲ\u0017\u001c\u001d.ҷ", AbstractJsonLexerKt.END_LIST, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "c\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u00055}\u00072\u0002qrynsp*|kht", 'z', (char) 152, (char) 1));
                                                sb12.append(th.toString());
                                                kkmkkk.w(strM5977b044B044B044B10, sb12.toString());
                                                String strM5977b044B044B044B11 = TrustDefender.m5977b044B044B044B();
                                                StringBuilder sb13 = new StringBuilder();
                                                sb13.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ґҒv{|\u000eҗҘ|\u0002\u0003\u0014ҝ", (char) 232, (char) 165, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "\u001b%\u0005\u0015\u0016\u001d\u0012\u0017\u0014\u0001\u0010\r\u0019Q", Character.valueOf(c2), Character.valueOf(c), (char) 2));
                                                dddgdg.dgdddg dgdddgVar5 = dgdddgVar;
                                                i9 = f1046b0434043404340434;
                                                if ((i9 * (m5989b044B044B044B044B044B044B() + i9)) % f1047b043404340434 != 0) {
                                                    f1046b0434043404340434 = m5990b044B044B044B044B044B();
                                                    f1047b043404340434 = 58;
                                                }
                                                sb13.append(dgdddgVar5);
                                                sb13.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0001ѪѩKNM\\ѤѣEHGVў", 'z', (char) 152, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "VfK\u000e\u0019\u0016\u0018\u0013\u000b\u0019\t", (char) 221, (char) 242, (char) 2));
                                                kkmkkk.i(strM5977b044B044B044B11, sb13.toString());
                                                TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                            }
                                        } catch (Exception e14) {
                                            throw e14;
                                        }
                                    } catch (InterruptedException unused4) {
                                        c = 170;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        c = 170;
                                    }
                                } catch (Exception e15) {
                                    throw e15;
                                }
                            }
                        }), null);
                    }
                    return true;
                }
                if (dgdddgVar != dddgdg.dgdddg.doProfileRequest) {
                    j = this.f1112b04270427.get() & 16384;
                    i4 = 5;
                    while (true) {
                        i4 /= 0;
                    }
                } else {
                    j = this.f1112b04270427.get() & 16384;
                    i4 = 5;
                    while (true) {
                        i4 /= 0;
                    }
                }
                if ((j & 28672) != 0) {
                    if (!this.f1095b0411041104110411.m6752b041F041F(z2)) {
                        kkmkkk.w(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("IҴ\u0019\u001e\u001f0ҹҺһ %&7Ӏ", 'f', (char) 0), String.class, cls, cls).invoke(null, ":KJX\u000bMY`TQUk\u0013]c\u0016gjhamapq\u001fos\"fesilt)|p}\u0003s\u0003\u0005vv?4vx\u0007\u000b\u000e\u0004\n\u0004", 'f', (char) 0));
                        return false;
                    }
                    final long j4 = j;
                    final boolean z5 = z2;
                    final int i9 = i5;
                    Thread.class.getMethod(wjjjjj.m6266b043704370437("\u000b\rz\r\u0010", '2', (char) 4), null).invoke(new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.TrustDefender.1

                        /* JADX INFO: renamed from: b04340434дд04340434, reason: contains not printable characters */
                        public static int f1046b0434043404340434 = 1;

                        /* JADX INFO: renamed from: bдд0434д04340434, reason: contains not printable characters */
                        public static int f1047b043404340434 = 2;

                        /* JADX INFO: renamed from: b044B044B044B044B044Bы044B, reason: contains not printable characters */
                        public static int m5989b044B044B044B044B044B044B() {
                            return 1;
                        }

                        /* JADX INFO: renamed from: bы044B044B044B044Bы044B, reason: contains not printable characters */
                        public static int m5990b044B044B044B044B044B() {
                            return 62;
                        }

                        /* JADX WARN: Code duplicated, block: B:55:0x018b  */
                        @Override // java.lang.Runnable
                        public void run() throws Exception {
                            char c;
                            char c2;
                            char c3;
                            char c4;
                            int i10;
                            Class cls2 = Character.TYPE;
                            try {
                                try {
                                    try {
                                        long j5 = j4;
                                        int i11 = (j5 & kxxkkk.f2038b0433043304330433) != 0 ? 2 : 0;
                                        if ((j5 & 16384) != 0 || (j5 & kxxkkk.f2024b04100410041004100410) != 0) {
                                            i11 |= 1;
                                        }
                                        if ((j5 & 524288) != 0) {
                                            i11 |= 32;
                                        }
                                        if (!z5) {
                                            i11 |= 16;
                                        }
                                        int i12 = i11;
                                        c = 170;
                                        try {
                                            c2 = 30;
                                            try {
                                                kmmkkk.m6567b041D041D041D041D().m6607b041D041D(TrustDefender.this.f1109b041104110411, i12, i9, i2);
                                                String strM5977b044B044B044B = TrustDefender.m5977b044B044B044B();
                                                StringBuilder sb3 = new StringBuilder();
                                                int i13 = f1046b0434043404340434;
                                                if ((i13 * (m5989b044B044B044B044B044B044B() + i13)) % f1047b043404340434 != 0) {
                                                    f1046b0434043404340434 = 90;
                                                    f1047b043404340434 = m5990b044B044B044B044B044B();
                                                }
                                                try {
                                                    sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2Ԝԝ\u0003\b\t\u001aԢԣ\t\u000e\u000f Ԩ", (char) 206, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "NX8HIPEJG4C@L\u0005", Character.valueOf(Typography.copyright), (char) 147, (char) 1));
                                                    sb3.append(dgdddgVar);
                                                    try {
                                                        sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("aы-0/>цхф&)(7п", 'a', '`', (char) 1), String.class, cls2, cls2).invoke(null, "SeL\u0011\u001e\u001d!\u001e\u0018(\u001a", (char) 148, (char) 1));
                                                        kkmkkk.i(strM5977b044B044B044B, sb3.toString());
                                                        TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                    } catch (InvocationTargetException e5) {
                                                        throw e5.getCause();
                                                    }
                                                } catch (InvocationTargetException e6) {
                                                    throw e6.getCause();
                                                }
                                            } catch (InterruptedException unused2) {
                                                String strM5977b044B044B044B9 = TrustDefender.m5977b044B044B044B();
                                                StringBuilder sb11 = new StringBuilder();
                                                try {
                                                    sb11.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019΄dgfuͿ;ͽ]`_n\u0378", c2, c, (char) 2), String.class, cls2, cls2).invoke(null, "V`@PQXMRO<KHT\r", (char) 141, (char) 2));
                                                    sb11.append(dgdddgVar);
                                                    try {
                                                        sb11.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("7\u03a2Ρ\u0002\u0005\u0004\u0013ΜΛ{~}\rΖ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 5), String.class, cls2, cls2, cls2).invoke(null, "(8\u001d_jgid\\jZ", 'a', '`', (char) 1));
                                                        kkmkkk.i(strM5977b044B044B044B9, sb11.toString());
                                                        TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                    } catch (InvocationTargetException e7) {
                                                        throw e7.getCause();
                                                    }
                                                } catch (InvocationTargetException e8) {
                                                    throw e8.getCause();
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    String strM5977b044B044B044B10 = TrustDefender.m5977b044B044B044B();
                                                    StringBuilder sb12 = new StringBuilder();
                                                    c3 = 242;
                                                    c4 = 221;
                                                    try {
                                                        try {
                                                            sb12.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ҫҬ\u0011\u0016\u0017(ұҲ\u0017\u001c\u001d.ҷ", AbstractJsonLexerKt.END_LIST, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "c\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u00055}\u00072\u0002qrynsp*|kht", 'z', (char) 152, (char) 1));
                                                            sb12.append(th.toString());
                                                            kkmkkk.w(strM5977b044B044B044B10, sb12.toString());
                                                            String strM5977b044B044B044B11 = TrustDefender.m5977b044B044B044B();
                                                            StringBuilder sb13 = new StringBuilder();
                                                            try {
                                                                sb13.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ґҒv{|\u000eҗҘ|\u0002\u0003\u0014ҝ", (char) 232, (char) 165, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "\u001b%\u0005\u0015\u0016\u001d\u0012\u0017\u0014\u0001\u0010\r\u0019Q", Character.valueOf(c2), Character.valueOf(c), (char) 2));
                                                                dddgdg.dgdddg dgdddgVar5 = dgdddgVar;
                                                                i10 = f1046b0434043404340434;
                                                                if ((i10 * (m5989b044B044B044B044B044B044B() + i10)) % f1047b043404340434 != 0) {
                                                                    f1046b0434043404340434 = m5990b044B044B044B044B044B();
                                                                    f1047b043404340434 = 58;
                                                                }
                                                                sb13.append(dgdddgVar5);
                                                                try {
                                                                    sb13.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0001ѪѩKNM\\ѤѣEHGVў", 'z', (char) 152, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "VfK\u000e\u0019\u0016\u0018\u0013\u000b\u0019\t", (char) 221, (char) 242, (char) 2));
                                                                    kkmkkk.i(strM5977b044B044B044B11, sb13.toString());
                                                                    TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                } catch (InvocationTargetException e9) {
                                                                    throw e9.getCause();
                                                                }
                                                            } catch (InvocationTargetException e10) {
                                                                throw e10.getCause();
                                                            }
                                                        } catch (InvocationTargetException e11) {
                                                            throw e11.getCause();
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        String strM5977b044B044B044B5 = TrustDefender.m5977b044B044B044B();
                                                        StringBuilder sb7 = new StringBuilder();
                                                        try {
                                                            sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0010ɽɼZ]\\kɷɶTWVeɱ", c4, c3, (char) 2), String.class, cls2, cls2, cls2).invoke(null, "akK[\\cX]ZGVS_\u0018", (char) 26, (char) 150, (char) 1));
                                                            sb7.append(dgdddgVar);
                                                            try {
                                                                sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("_ӈ+.-<ӃӂӁ$'&5Ҽ", (char) 26, (char) 150, (char) 1), String.class, cls2, cls2).invoke(null, "}\u000er5@=?:2@0", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 5));
                                                                kkmkkk.i(strM5977b044B044B044B5, sb7.toString());
                                                                TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                                                throw th;
                                                            } catch (InvocationTargetException e12) {
                                                                throw e12.getCause();
                                                            }
                                                        } catch (InvocationTargetException e13) {
                                                            throw e13.getCause();
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    c3 = 242;
                                                    c4 = 221;
                                                }
                                            }
                                        } catch (InterruptedException unused3) {
                                            c2 = 30;
                                            String strM5977b044B044B044B12 = TrustDefender.m5977b044B044B044B();
                                            StringBuilder sb14 = new StringBuilder();
                                            sb14.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019΄dgfuͿ;ͽ]`_n\u0378", c2, c, (char) 2), String.class, cls2, cls2).invoke(null, "V`@PQXMRO<KHT\r", (char) 141, (char) 2));
                                            sb14.append(dgdddgVar);
                                            sb14.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("7\u03a2Ρ\u0002\u0005\u0004\u0013ΜΛ{~}\rΖ", Matrix.MATRIX_TYPE_RANDOM_UT, (char) 5), String.class, cls2, cls2, cls2).invoke(null, "(8\u001d_jgid\\jZ", 'a', '`', (char) 1));
                                            kkmkkk.i(strM5977b044B044B044B12, sb14.toString());
                                            TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c2 = 30;
                                            String strM5977b044B044B044B13 = TrustDefender.m5977b044B044B044B();
                                            StringBuilder sb15 = new StringBuilder();
                                            c3 = 242;
                                            c4 = 221;
                                            sb15.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("@ҫҬ\u0011\u0016\u0017(ұҲ\u0017\u001c\u001d.ҷ", AbstractJsonLexerKt.END_LIST, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "c\u0016\u007f\u0001\u000b\u000e\u0002\u0007\u00055}\u00072\u0002qrynsp*|kht", 'z', (char) 152, (char) 1));
                                            sb15.append(th.toString());
                                            kkmkkk.w(strM5977b044B044B044B13, sb15.toString());
                                            String strM5977b044B044B044B14 = TrustDefender.m5977b044B044B044B();
                                            StringBuilder sb16 = new StringBuilder();
                                            sb16.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ґҒv{|\u000eҗҘ|\u0002\u0003\u0014ҝ", (char) 232, (char) 165, (char) 0), String.class, cls2, cls2, cls2).invoke(null, "\u001b%\u0005\u0015\u0016\u001d\u0012\u0017\u0014\u0001\u0010\r\u0019Q", Character.valueOf(c2), Character.valueOf(c), (char) 2));
                                            dddgdg.dgdddg dgdddgVar6 = dgdddgVar;
                                            i10 = f1046b0434043404340434;
                                            if ((i10 * (m5989b044B044B044B044B044B044B() + i10)) % f1047b043404340434 != 0) {
                                                f1046b0434043404340434 = m5990b044B044B044B044B044B();
                                                f1047b043404340434 = 58;
                                            }
                                            sb16.append(dgdddgVar6);
                                            sb16.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0001ѪѩKNM\\ѤѣEHGVў", 'z', (char) 152, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "VfK\u000e\u0019\u0016\u0018\u0013\u000b\u0019\t", (char) 221, (char) 242, (char) 2));
                                            kkmkkk.i(strM5977b044B044B044B14, sb16.toString());
                                            TrustDefender.this.f1095b0411041104110411.m6750b041F041F();
                                        }
                                    } catch (Exception e14) {
                                        throw e14;
                                    }
                                } catch (InterruptedException unused4) {
                                    c = 170;
                                } catch (Throwable th5) {
                                    th = th5;
                                    c = 170;
                                }
                            } catch (Exception e15) {
                                throw e15;
                            }
                        }
                    }), null);
                }
                return true;
                StringBuilder sb3 = new StringBuilder();
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "8B\"23:/41\u001e-*6n", (char) 192, 'j', (char) 2));
            sb.append(dgdddgVar);
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
        i2 = i3;
        str = f1034b043404340434;
        StringBuilder sb4 = new StringBuilder();
        String strM6267b043704370438 = wjjjjj.m6267b043704370437("6̢̡\u0001\u0004\u0003\u0012̛̜z}|\f̖", (char) 192, 'j', (char) 2);
        cls = Character.TYPE;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg
    /* JADX INFO: renamed from: bы044Bыы044B044B044B, reason: contains not printable characters */
    public ddgggg mo5986b044B044B044B044B(Config config) {
        if (config.m5932b04350435043504350435()) {
            return m5970b044B044B044B044B044B(config.m5928b043504350435(), config.m5924b04350435043504350435());
        }
        List<String> listM5928b043504350435 = config.m5928b043504350435();
        List<String> listM5924b04350435043504350435 = config.m5924b04350435043504350435();
        int i = f1031b043404340434;
        if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != f1033b043404340434) {
            f1031b043404340434 = 84;
            f1033b043404340434 = 19;
        }
        ddgggg ddggggVarM6028b0413041304130413 = m6028b0413041304130413(listM5928b043504350435, listM5924b04350435043504350435);
        int i2 = f1031b043404340434;
        if (((f1035b043404340434 + i2) * i2) % f1029b0434043404340434 != f1033b043404340434) {
            f1031b043404340434 = 7;
            f1033b043404340434 = 33;
        }
        return ddggggVarM6028b0413041304130413;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg
    /* JADX INFO: renamed from: bыы044Bы044B044B044B, reason: contains not printable characters */
    public void mo5987b044B044B044B044B(Config config) throws Exception {
        boolean z = f1030b0434043404340434;
        Class cls = Character.TYPE;
        try {
            if (!(z && f1032b0434043404340434) && config.m5932b04350435043504350435()) {
                try {
                    kkmkkk.e(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0010ͻ[^]lͶ͵ʹTWVeͯ", 'i', 'h', (char) 2), String.class, cls, cls).invoke(null, "`{W\u0003\u0002|+vrjygw}#ppt\u001f_s]dfZZc[!\u0014c^VQbS\rUYMU]KK\u0005XKG\u0001LH@O=MS\u0007w\u001dEGs<@7?A;.@497g((497a)/6]1+Z#'\u001b#+\u0019\u0019R&\u0019\u0015N\u001a\u0016\u000e\u001d\u000b\u001b!F\u0019\n\tB\n\u0015\u0014\u000fWKJ\u000e\u000b\u000ex\tzBz{\u0006x\u0005p;uz9xsozyt2", (char) 206, (char) 3));
                    try {
                        throw new IllegalStateException((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("0қҜ\u0001\u0006\u0007\u0018ҡҢ\u0007\f\r\u001eҧ", (char) 5, 'H', (char) 3), String.class, cls, cls, cls).invoke(null, "Uqz~xx5\u000b\u00078\u0003\t\u0005\u0011W>s\t\u000b\u0015\bD\u0016\b\u001a\u001d#JS{\u0019v$%\"Rf_^V$\"\u001c-\u001d/7^)4a139e-7>8/", Character.valueOf(Typography.nbsp), (char) 145, (char) 0));
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            try {
                this.f1039b043404340434 = dddgdg.m6002b041304130413(config.m5920b04350435043504350435(), 0, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("sǢ?BAPǝǜǛ8;:Iǖ", (char) 206, (char) 3), String.class, cls, cls).invoke(null, "\tz}\u0007}\u0005\u0004?\u0014\u0005\u0004\u0012D\u0012\u0010\u0015\u0012\u001e", (char) 24, (char) 0));
                int iM5941b043504350435 = config.m5941b043504350435();
                int i = f1031b043404340434;
                if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
                    f1031b043404340434 = m5975b044B044B044B044B();
                    f1033b043404340434 = m5975b044B044B044B044B();
                }
                if (((m5975b044B044B044B044B() + f1035b043404340434) * m5975b044B044B044B044B()) % f1029b0434043404340434 != f1033b043404340434) {
                    f1031b043404340434 = m5975b044B044B044B044B();
                    f1033b043404340434 = m5975b044B044B044B044B();
                }
                try {
                    try {
                        this.f1043b04340434 = dddgdg.m6002b041304130413(iM5941b043504350435, 0, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("#\u058crwx\n֑֒֓y~\u007f\u0011֘", (char) 150, (char) 168, (char) 3), String.class, cls, cls).invoke(null, "UEFMBGD}P?<HxL@C:CHF", '\t', (char) 3));
                        try {
                            this.f1045b0434 = dddgdg.m6002b041304130413(config.m5937b043504350435(), 0, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("qѝўBGHYѣѤHMN_ѩ", Typography.nbsp, (char) 145, (char) 0), String.class, cls, cls, cls).invoke(null, "\u0017\u001b\u0015\u001fI\u0019\t\n\u0011\u0006\u000b\bA\u0014\u0003\u007f\f<\u0010\u0004\u0007}\u0007\f\n", 'i', 'h', (char) 2));
                            this.f1106b0411041104110411 = config.m5918b0428();
                            try {
                                this.f1037b04340434043404340434 = dddgdg.m6002b041304130413(config.m5929b043504350435(), 0, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Gба\u0012\u0015\u0014#ЫЪ\f\u000f\u000e\u001dХ", '\t', (char) 3), String.class, cls, cls, cls).invoke(null, "7=9EqC58A8?>yN?>L~LJOLX", (char) 5, 'H', (char) 3));
                                this.f1044b04340434 = config.m5933b0435043504350435();
                                this.f1041b04340434 = config.m5939b043504350435();
                                this.f1040b043404340434 = true;
                                try {
                                    this.f1038b0434043404340434 = dddgdg.m6002b041304130413(config.m5938b0435043504350435(), Config.f964b043204320432, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ϬMPO^ϧϦϥFIHWϠ", '0', (char) 5), String.class, cls, cls).invoke(null, "\u0011\u0002\u0012\u0006\u0007\u0011r\u000b\fz\u0011\u0016\u000f\u001a!!", (char) 179, (char) 4));
                                    Timer timer = this.f1042b043404340434;
                                    if (timer != null) {
                                        timer.cancel();
                                    }
                                    try {
                                        dddgdg.m6019b04130413(config.m5940b043504350435(), 0L, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("zѦѧKPQbѬѭQVWhѲ", (char) 24, (char) 0), String.class, cls, cls, cls).invoke(null, "\u0018<E\u001f?H7E)E:8L>.DIB", (char) 254, 'K', (char) 3));
                                        try {
                                            dddgdg.m6019b04130413(config.m5943b04350435(), 0L, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u007f٧OTUf٬٭ٮV[\\mٳ", (char) 179, (char) 4), String.class, cls, cls).invoke(null, "g\b\u0005\u0005k\n\u0011}\nk\u0006xt\u0007vdx{r", '0', (char) 5));
                                            try {
                                                dddgdg.m6002b041304130413(config.m5923b0435043504350435(), 2, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(".֗֘~\u0004\u0005\u0016֝֞\u0005\n\u000b\u001c֣", (char) 254, 'K', (char) 3), String.class, cls, cls, cls).invoke(null, "-1&%9/66h+./B@03J", (char) 150, (char) 168, (char) 3));
                                                if ((config.m5926b0435043504350435() & kxxkkk.f2056b0433043304330433) != 0) {
                                                    dgdggd.m6100b0413041304130413(config.m5922b0435043504350435(), config.m5926b0435043504350435() & kxxkkk.f2056b0433043304330433);
                                                }
                                            } catch (InvocationTargetException e3) {
                                                throw e3.getCause();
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
                    } catch (Exception e9) {
                        throw e9;
                    }
                } catch (InvocationTargetException e10) {
                    throw e10.getCause();
                }
            } catch (InvocationTargetException e11) {
                throw e11.getCause();
            }
        } catch (Exception e12) {
            throw e12;
        }
    }

    /* JADX INFO: renamed from: bыыы044B044B044B044B, reason: contains not printable characters */
    public void m5988b044B044B044B044B() {
        synchronized (this) {
            try {
                this.f1040b043404340434 = true;
                this.f1103b0427 = true;
                Timer timer = this.f1042b043404340434;
                if (timer != null) {
                    timer.cancel();
                }
                String str = f1034b043404340434;
                String strM6266b043704370437 = wjjjjj.m6266b043704370437("4ƣ\u007f\u0003\u0002\u0011ƞƝƜx{z\nƗ", (char) 227, (char) 3);
                Class cls = Character.TYPE;
                try {
                    kkmkkk.i(str, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "Whxlmw*t\u007f-}}0\u0002\u0005\u0003z~\u0003\u0001\u0007\u0001:\u0005\u0010=\u0014\u000e\u0003\u000e\u0012\u0007\u0010\u000b\u000bU", (char) 4, (char) 0));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ boolean doPackageScan() {
        int i = f1031b043404340434;
        int i2 = f1035b043404340434;
        if (((i + i2) * i) % f1029b0434043404340434 != f1033b043404340434) {
            if ((i * (i2 + i)) % m5978b044B044B044B() != 0) {
                f1031b043404340434 = m5975b044B044B044B044B();
                f1033b043404340434 = 80;
            }
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        return super.doPackageScan();
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ boolean doPackageScan(int i, TimeUnit timeUnit) {
        boolean zDoPackageScan = super.doPackageScan(i, timeUnit);
        int i2 = f1031b043404340434;
        if (((f1035b043404340434 + i2) * i2) % f1029b0434043404340434 != f1033b043404340434) {
            f1031b043404340434 = 33;
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        int i3 = f1031b043404340434;
        if (((f1035b043404340434 + i3) * i3) % f1029b0434043404340434 != f1033b043404340434) {
            f1031b043404340434 = 4;
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        return zDoPackageScan;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ Profile.Handle doProfileRequest(EndNotifier endNotifier) {
        int iM5975b044B044B044B044B = m5975b044B044B044B044B();
        if ((iM5975b044B044B044B044B * (f1035b043404340434 + iM5975b044B044B044B044B)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        int i = f1031b043404340434;
        if (((f1035b043404340434 + i) * i) % f1029b0434043404340434 != f1033b043404340434) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        return super.doProfileRequest(endNotifier);
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ Profile.Handle doProfileRequest(ProfilingOptions profilingOptions, EndNotifier endNotifier) throws Exception {
        Profile.Handle handleDoProfileRequest = super.doProfileRequest(profilingOptions, endNotifier);
        int i = f1031b043404340434;
        int i2 = f1035b043404340434;
        int i3 = f1029b0434043404340434;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1033b043404340434;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1031b043404340434 = 12;
                f1033b043404340434 = 37;
            }
            f1031b043404340434 = 83;
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        return handleDoProfileRequest;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ Profile.Handle doProfileRequest(String str, EndNotifier endNotifier) {
        int i = f1031b043404340434;
        if (((m5975b044B044B044B044B() + f1035b043404340434) * m5975b044B044B044B044B()) % m5978b044B044B044B() != f1033b043404340434) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = 38;
        }
        if (((i + m5972b044B044B044B044B()) * f1031b043404340434) % m5978b044B044B044B() != f1033b043404340434) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = 58;
        }
        return super.doProfileRequest(str, endNotifier);
    }

    @Override // com.threatmetrix.TrustDefender.ddgggd
    public void init(Context context, String str) throws Throwable {
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = m5975b044B044B044B044B();
        }
        init(new Config().setContext(context).setOrgId(str));
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ void init(Config config) throws Throwable {
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = 18;
            f1033b043404340434 = 96;
            int iM5975b044B044B044B044B = m5975b044B044B044B044B();
            if ((iM5975b044B044B044B044B * (f1035b043404340434 + iM5975b044B044B044B044B)) % f1029b0434043404340434 != 0) {
                f1031b043404340434 = 28;
                f1033b043404340434 = m5975b044B044B044B044B();
            }
        }
        super.init(config);
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg, com.threatmetrix.TrustDefender.ddgggd
    public /* bridge */ /* synthetic */ void pauseLocationServices(boolean z) {
        int iM5975b044B044B044B044B = m5975b044B044B044B044B();
        if ((iM5975b044B044B044B044B * (f1035b043404340434 + iM5975b044B044B044B044B)) % f1029b0434043404340434 != 0) {
            f1031b043404340434 = m5975b044B044B044B044B();
            f1033b043404340434 = 16;
        }
        super.pauseLocationServices(z);
    }

    @Override // com.threatmetrix.TrustDefender.ddgggd
    public String processStrongAuthMessage(StrongAuth.StrongAuthConfiguration strongAuthConfiguration, StrongAuth.StrongAuthCallback strongAuthCallback, EndNotifier endNotifier) throws Throwable {
        boolean z;
        String str = strongAuthConfiguration.f1022b044904490449;
        String str2 = strongAuthConfiguration.f1025b04490449;
        String str3 = strongAuthConfiguration.f1021b0449044904490449;
        String str4 = strongAuthConfiguration.f1024b044904490449;
        String str5 = strongAuthConfiguration.f1020b0449044904490449;
        String str6 = strongAuthConfiguration.f1023b044904490449;
        if (mkmmkm.m6774b042F042F042F(str2) || mkmmkm.m6774b042F042F042F(str3) || mkmmkm.m6774b042F042F042F(str6) || mkmmkm.m6774b042F042F042F(str5) || mkmmkm.m6774b042F042F042F(str)) {
            m5969b044B044B044B044B044B(str, THMStatusCode.THM_StrongAuth_Failed, endNotifier);
            return str;
        }
        int i = f1031b043404340434;
        if ((i * (f1035b043404340434 + i)) % m5978b044B044B044B() != 0) {
            f1031b043404340434 = 15;
            f1033b043404340434 = 42;
        }
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("Pظع!&'8ؾؿ',->ل", (char) 245, (char) 1);
        Class cls = Character.TYPE;
        try {
            if (((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u0005x{~\n\f}\f", 'e', Character.valueOf(AbstractJsonLexerKt.COMMA), (char) 3)).equals(str2)) {
                z = true;
            } else {
                try {
                    if (!((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("n˛:=<K˖˕˔365Dˏ", (char) 165, (char) 204, (char) 2), String.class, cls, cls).invoke(null, "DD4>B<", Character.valueOf(AbstractJsonLexerKt.COLON), (char) 3)).equals(str2)) {
                        try {
                            kkmkkk.i(f1034b043404340434, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("uӠEJK\\ӥӦӧLQRcӬ", AbstractJsonLexerKt.COLON, 'X', (char) 3), String.class, cls, cls).invoke(null, "!66+#&);188j5@m8>G3?=9\u0002v;:H\u0002P|NQODGHH", '?', (char) 0));
                            m5969b044B044B044B044B044B(null, THMStatusCode.THM_StrongAuth_Failed, endNotifier);
                            return str;
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    }
                    int i2 = f1031b043404340434;
                    if (((f1035b043404340434 + i2) * i2) % f1029b0434043404340434 != f1033b043404340434) {
                        f1031b043404340434 = m5975b044B044B044B044B();
                        f1033b043404340434 = m5975b044B044B044B044B();
                    }
                    z = false;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            return m5979b044B044B044B(str, str4, str5, str6, str3, false, strongAuthCallback, endNotifier, z);
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgggd
    public String processStrongAuthMessage(Object obj, StrongAuth.StrongAuthCallback strongAuthCallback, EndNotifier endNotifier) throws Exception {
        String str;
        String str2;
        Object objInvoke;
        boolean z = obj instanceof Bundle;
        Class cls = Character.TYPE;
        if (z) {
            Bundle bundle = (Bundle) obj;
            StrongAuth.StrongAuthConfiguration strongAuthConfiguration = new StrongAuth.StrongAuthConfiguration();
            try {
                strongAuthConfiguration.setAuthMethod(bundle.getString((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("V͂\"%$3̼̻̽\u001b\u001e\u001d,̶", (char) 147, 'w', (char) 2), String.class, cls, cls).invoke(null, "OddYQ`Yi^f\\", (char) 245, (char) 1)));
                try {
                    strongAuthConfiguration.setAuthAction(bundle.getString((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001d҈҉mrs\u0005Ҏҏsxy\u000bҔ", (char) 165, 'k', (char) 0), String.class, cls, cls, cls).invoke(null, "t\n\n~vy|\u000f\u0005\f\f", Character.valueOf(AbstractJsonLexerKt.COLON), 'X', (char) 3)));
                    try {
                        strongAuthConfiguration.setAuthContext(bundle.getString((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u000eϸϷX[ZiϲϱRUTcϬ", 'Q', (char) 3, (char) 2), String.class, cls, cls, cls).invoke(null, "m\u0001~qgjusxhzu", (char) 165, (char) 204, (char) 2)));
                        try {
                            strongAuthConfiguration.setAuthSession(bundle.getString((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-֖֗}\u0003\u0004\u0015֜֝\u0004\t\n\u001b֢", (char) 164, (char) 1), String.class, cls, cls, cls).invoke(null, "\u001c11&\u001e3&56-44", (char) 165, 'k', (char) 0)));
                            try {
                                strongAuthConfiguration.setAuthPrompt(bundle.getString((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("*֓֔z\u007f\u0001\u0012֚֙\u0001\u0006\u0007\u0018֟", (char) 193, (char) 132, (char) 3), String.class, cls, cls, cls).invoke(null, ")<:-#340-/2", 'W', (char) 223, (char) 2)));
                                try {
                                    strongAuthConfiguration.setAuthTitle(bundle.getString((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("cՍ389JՒՓՔ:?@Qՙ", 'P', (char) 175, (char) 3), String.class, cls, cls).invoke(null, "?5A:4", (char) 164, (char) 1)));
                                    return processStrongAuthMessage(strongAuthConfiguration, strongAuthCallback, endNotifier);
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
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
        }
        try {
            Method methodM6141b04130413041304130413 = dggdgd.m6141b04130413041304130413(obj.getClass(), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0005ϯϮORQ`ϩϨILKZϣ", (char) 31, (char) 3), String.class, cls, cls, cls).invoke(null, "/.>\u000f-A/", (char) 193, (char) 132, (char) 3), new Class[0]);
            if (methodM6141b04130413041304130413 == null) {
                str = f1034b043404340434;
                str2 = null;
                try {
                    objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("*̖uxw\u0007̑̐̏nqp\u007f̊", 'W', (char) 223, (char) 2), String.class, cls, cls).invoke(null, "o\u0007\u0014\u0013\u007f\u0005\u0002;\u000bz\u000bx\u0004z\tx\u00051t~s\u0001,yy}(og{i#$hesB^p\\\u001c\u0019e\\j]cW", (char) 31, (char) 3);
                } catch (InvocationTargetException e7) {
                    throw e7.getCause();
                }
            } else {
                Object objM6135b041304130413041304130413 = dggdgd.m6135b041304130413041304130413(obj, methodM6141b04130413041304130413, new Object[0]);
                if (objM6135b041304130413041304130413 instanceof Map) {
                    Map map = (Map) objM6135b041304130413041304130413;
                    try {
                        String str3 = (String) map.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\rն\\absջռսchizւ", (char) 148, (char) 1), String.class, cls, cls).invoke(null, "bwwldyl{|szz", (char) 255, (char) 0));
                        try {
                            String str4 = (String) map.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Tο #\"1κιθ\u0019\u001c\u001b*γ", (char) 141, (char) 2), String.class, cls, cls).invoke(null, "*??4,/2D:AA", 'H', (char) 0));
                            try {
                                String str5 = (String) map.get((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("6ҟҞ\u0001\u0004\u0003\u0012ҙҘz}|\fғ", (char) 1, 'T', (char) 1), String.class, cls, cls, cls).invoke(null, "bwwldivv}o\u0004\u0001", 'P', (char) 175, (char) 3));
                                if (((m5975b044B044B044B044B() + f1035b043404340434) * m5975b044B044B044B044B()) % f1029b0434043404340434 != f1033b043404340434) {
                                    f1031b043404340434 = m5975b044B044B044B044B();
                                    f1033b043404340434 = 10;
                                }
                                try {
                                    String str6 = (String) map.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\tղX]^oշոչ_devվ", (char) 146, (char) 1), String.class, cls, cls).invoke(null, "\b\u001d\u001d\u0012\n\u0019\u0012\"\u0017\u001f\u0015", (char) 146, (char) 1));
                                    try {
                                        String str7 = (String) map.get((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Lже\u0017\u001a\u0019(аЯ\u0011\u0014\u0013\"Ъ", Typography.copyright, (char) 147, (char) 1), String.class, cls, cls, cls).invoke(null, "5HF9/?@<9;>", (char) 1, 'T', (char) 1));
                                        try {
                                            String str8 = (String) map.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("+Җҗ{\u0001\u0002\u0013Ҝҝ\u0002\u0007\b\u0019Ң", 'H', (char) 0), String.class, cls, cls, cls).invoke(null, "h\\f]U", (char) 147, 'w', (char) 2));
                                            if (!mkmmkm.m6774b042F042F042F(str4) && !mkmmkm.m6774b042F042F042F(str6) && !mkmmkm.m6774b042F042F042F(str5) && !mkmmkm.m6774b042F042F042F(str7) && !mkmmkm.m6774b042F042F042F(str3)) {
                                                return m5967b044B044B044B044B044B044B(str3, str8, str7, str5, str6, false, strongAuthCallback, endNotifier, str4);
                                            }
                                            m5969b044B044B044B044B044B(str3, THMStatusCode.THM_StrongAuth_Failed, endNotifier);
                                            return str3;
                                        } catch (InvocationTargetException e8) {
                                            throw e8.getCause();
                                        }
                                    } catch (InvocationTargetException e9) {
                                        throw e9.getCause();
                                    }
                                } catch (InvocationTargetException e10) {
                                    throw e10.getCause();
                                }
                            } catch (InvocationTargetException e11) {
                                throw e11.getCause();
                            }
                        } catch (InvocationTargetException e12) {
                            throw e12.getCause();
                        }
                    } catch (InvocationTargetException e13) {
                        throw e13.getCause();
                    }
                }
                int i = f1031b043404340434;
                if ((i * (f1035b043404340434 + i)) % f1029b0434043404340434 != 0) {
                    f1031b043404340434 = 38;
                    f1033b043404340434 = 48;
                }
                str = f1034b043404340434;
                str2 = null;
                try {
                    objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("cՍՎ49:KՓՔ:?@Qՙ", (char) 255, (char) 0), String.class, cls, cls, cls).invoke(null, "M\u0012\u000f\u001dk\b\u001a\u0006EB\u0014\u0006\u0014\u0014\u0010\u000b\u000f:\u0011\u000b\u0007\u0005|4\b\f\u0002u", 'Q', (char) 3, (char) 2);
                } catch (InvocationTargetException e14) {
                    throw e14.getCause();
                }
            }
            kkmkkk.i(str, (String) objInvoke);
            m5969b044B044B044B044B044B(str2, THMStatusCode.THM_StrongAuth_Failed, endNotifier);
            return str2;
        } catch (InvocationTargetException e15) {
            throw e15.getCause();
        }
    }
}
