package com.threatmetrix.TrustDefender;

import com.newrelic.agent.android.util.Constants;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class xkkkxx implements Runnable {

    /* JADX INFO: renamed from: b044C044Cь044Cьь, reason: contains not printable characters */
    public static int f2354b044C044C044C = 0;

    /* JADX INFO: renamed from: b044Cь044C044Cьь, reason: contains not printable characters */
    public static int f2355b044C044C044C = 2;

    /* JADX INFO: renamed from: bь044C044C044Cьь, reason: contains not printable characters */
    public static int f2356b044C044C044C = 28;

    /* JADX INFO: renamed from: bь044Cь044Cьь, reason: contains not printable characters */
    private static final String f2357b044C044C;

    /* JADX INFO: renamed from: bьь044C044Cьь, reason: contains not printable characters */
    public static int f2358b044C044C = 1;

    /* JADX INFO: renamed from: b044C044C044Cььь, reason: contains not printable characters */
    public final String f2359b044C044C044C;

    /* JADX INFO: renamed from: b044Cь044Cььь, reason: contains not printable characters */
    public final ddgdgg f2360b044C044C;

    /* JADX INFO: renamed from: b044Cьь044Cьь, reason: contains not printable characters */
    private final kkxxkk f2361b044C044C;

    /* JADX INFO: renamed from: bь044C044Cььь, reason: contains not printable characters */
    private final kxkkxx f2362b044C044C;

    /* JADX INFO: renamed from: bььь044Cьь, reason: contains not printable characters */
    public final kkkkxx f2363b044C;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class kxkkxx {
        public static final kxkkxx GET;
        public static final kxkkxx GET_CONSUME;
        public static final kxkkxx POST;
        public static final kxkkxx POST_CONSUME;

        /* JADX INFO: renamed from: b044C044C044C044Cьь, reason: contains not printable characters */
        private static final /* synthetic */ kxkkxx[] f2364b044C044C044C044C;

        static {
            String strM6266b043704370437 = wjjjjj.m6266b043704370437(",ЖЕvyx\bАЏpsr\u0002Њ", '6', (char) 2);
            Class cls = Character.TYPE;
            try {
                kxkkxx kxkkxxVar = new kxkkxx((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "&%5", (char) 11, 'S', (char) 3), 0);
                GET = kxkkxxVar;
                try {
                    kxkkxx kxkkxxVar2 = new kxkkxx((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0014Ӿӿdij{Ԅԅjop\u0002Ԋ", 'X', (char) 1), String.class, cls, cls, cls).invoke(null, "ift~aljnof]", '!', Character.valueOf(Typography.less), (char) 2), 1);
                    GET_CONSUME = kxkkxxVar2;
                    try {
                        kxkkxx kxkkxxVar3 = new kxkkxx((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("d͐032A͉͋͊),+:̈́", 'i', (char) 147, (char) 2), String.class, cls, cls).invoke(null, "\u0002\u0002\u0007\t", 'X', (char) 1), 2);
                        POST = kxkkxxVar3;
                        int iM6893b042D042D042D042D = ((m6893b042D042D042D042D() + m6895b042D042D042D()) * m6893b042D042D042D042D()) % m6896b042D();
                        m6894b042D042D042D();
                        try {
                            kxkkxx kxkkxxVar4 = new kxkkxx((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0012˾˽\\_^m˸˷VYXg˲", (char) 161, (char) 173, (char) 2), String.class, cls, cls, cls).invoke(null, "RPSS]@KIMNE<", 'i', (char) 147, (char) 2), 3);
                            POST_CONSUME = kxkkxxVar4;
                            int iM6893b042D042D042D042D2 = ((m6893b042D042D042D042D() + m6895b042D042D042D()) * m6893b042D042D042D042D()) % m6896b042D();
                            m6894b042D042D042D();
                            f2364b044C044C044C044C = new kxkkxx[]{kxkkxxVar, kxkkxxVar2, kxkkxxVar3, kxkkxxVar4};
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
        }

        private kxkkxx(String str, int i) {
            super(str, i);
        }

        /* JADX INFO: renamed from: b042D042D042D042DЭЭ, reason: contains not printable characters */
        public static int m6893b042D042D042D042D() {
            return 68;
        }

        /* JADX INFO: renamed from: b042DЭ042D042DЭЭ, reason: contains not printable characters */
        public static int m6894b042D042D042D() {
            return 0;
        }

        /* JADX INFO: renamed from: bЭ042D042D042DЭЭ, reason: contains not printable characters */
        public static int m6895b042D042D042D() {
            return 1;
        }

        /* JADX INFO: renamed from: bЭЭЭЭ042DЭ, reason: contains not printable characters */
        public static int m6896b042D() {
            return 2;
        }

        public static kxkkxx valueOf(String str) {
            int iM6893b042D042D042D042D = ((m6893b042D042D042D042D() + m6895b042D042D042D()) * m6893b042D042D042D042D()) % m6896b042D();
            m6894b042D042D042D();
            Enum enumValueOf = Enum.valueOf(kxkkxx.class, str);
            int iM6893b042D042D042D042D2 = ((m6893b042D042D042D042D() + m6895b042D042D042D()) * m6893b042D042D042D042D()) % m6896b042D();
            m6894b042D042D042D();
            return (kxkkxx) enumValueOf;
        }

        public static kxkkxx[] values() throws CloneNotSupportedException {
            Object objClone = f2364b044C044C044C044C.clone();
            int iM6893b042D042D042D042D = m6893b042D042D042D042D();
            int iM6895b042D042D042D = (iM6893b042D042D042D042D * (m6895b042D042D042D() + iM6893b042D042D042D042D)) % m6896b042D();
            return (kxkkxx[]) objClone;
        }
    }

    static {
        int i = f2356b044C044C044C;
        if ((i * (f2358b044C044C + i)) % f2355b044C044C044C != 0) {
            f2356b044C044C044C = m6887b042D042D042D();
            f2354b044C044C044C = m6887b042D042D042D();
        }
        f2357b044C044C = kkmkkk.m6355b041D041D041D(xkkkxx.class);
    }

    public xkkkxx(ddgggg ddggggVar, kxkkxx kxkkxxVar, String str, kkkkxx kkkkxxVar, Map<String, String> map, kkxxkk kkxxkkVar) {
        this.f2361b044C044C = kkxxkkVar;
        ddgdgg uRLConnection = ddggggVar.getURLConnection(kkxxkkVar);
        this.f2360b044C044C = uRLConnection;
        uRLConnection.m6077b044B044B044B(map);
        this.f2362b044C044C = kxkkxxVar;
        this.f2359b044C044C044C = str;
        this.f2363b044C = kkkkxxVar;
    }

    public xkkkxx(ddgggg ddggggVar, kxkkxx kxkkxxVar, String str, kkxxkk kkxxkkVar) {
        this.f2361b044C044C = kkxxkkVar;
        this.f2360b044C044C = ddggggVar.getURLConnection(kkxxkkVar);
        this.f2362b044C044C = kxkkxxVar;
        this.f2359b044C044C044C = str;
        this.f2363b044C = new kkkkxx();
    }

    /* JADX INFO: renamed from: b042D042DЭЭ042DЭ, reason: contains not printable characters */
    public static int m6887b042D042D042D() {
        return 97;
    }

    /* JADX INFO: renamed from: b042DЭЭЭ042DЭ, reason: contains not printable characters */
    public static int m6888b042D042D() {
        return 1;
    }

    /* JADX INFO: renamed from: bЭ042DЭЭ042DЭ, reason: contains not printable characters */
    public static int m6889b042D042D() {
        return 0;
    }

    /* JADX INFO: renamed from: bЭЭ042DЭ042DЭ, reason: contains not printable characters */
    public static int m6890b042D042D() {
        return 2;
    }

    public void abort() {
        ddgdgg ddgdggVar = this.f2360b044C044C;
        int i = f2356b044C044C044C;
        if ((i * (f2358b044C044C + i)) % f2355b044C044C044C != 0) {
            f2356b044C044C044C = m6887b042D042D042D();
            f2354b044C044C044C = m6887b042D042D042D();
            int i2 = f2356b044C044C044C;
            if (((f2358b044C044C + i2) * i2) % f2355b044C044C044C != m6889b042D042D()) {
                f2356b044C044C044C = 21;
                f2354b044C044C044C = m6887b042D042D042D();
            }
        }
        ddgdggVar.mo6081b041304130413();
    }

    /* JADX INFO: renamed from: b042DЭ042DЭ042DЭ, reason: contains not printable characters */
    public ddgdgg m6891b042D042D042D() {
        return this.f2360b044C044C;
    }

    /* JADX INFO: renamed from: bЭ042D042DЭ042DЭ, reason: contains not printable characters */
    public int m6892b042D042D042D() {
        int i = f2356b044C044C044C;
        if ((i * (m6888b042D042D() + i)) % f2355b044C044C044C != 0) {
            f2356b044C044C044C = 19;
            f2354b044C044C044C = 83;
        }
        return this.f2360b044C044C.mo6079b04130413041304130413();
    }

    public THMStatusCode getStatusCode() {
        int i = f2356b044C044C044C;
        if (((f2358b044C044C + i) * i) % f2355b044C044C044C != f2354b044C044C044C) {
            f2356b044C044C044C = 49;
            f2354b044C044C044C = m6887b042D042D042D();
        }
        THMStatusCode tHMStatusCodeM6085b044B044B044B = this.f2360b044C044C.m6085b044B044B044B();
        int i2 = f2356b044C044C044C;
        if (((f2358b044C044C + i2) * i2) % m6890b042D042D() != f2354b044C044C044C) {
            f2356b044C044C044C = m6887b042D042D042D();
            f2354b044C044C044C = 19;
        }
        return tHMStatusCodeM6085b044B044B044B;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String string;
        long jMo6071b04130413041304130413;
        kxkkxx kxkkxxVar;
        long jNanoTime = System.nanoTime();
        String str = f2357b044C044C;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\"؊qvw\t؏ؐؑx}~\u0010ؖ", (char) 222, (char) 1);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u000b\rz\r\u0010\u0006\f\u0006?\u0013\u0007\u0017\u0016\u000e\u000b\u001d\t\u0015cJ", (char) 202, (char) 1));
            sb.append(this.f2359b044C044C044C);
            kkmkkk.i(str, sb.toString());
            kxkkxx kxkkxxVar2 = this.f2362b044C044C;
            char c = 136;
            if (kxkkxxVar2 == kxkkxx.GET || kxkkxxVar2 == kxkkxx.GET_CONSUME) {
                if (this.f2363b044C.isEmpty()) {
                    string = this.f2359b044C044C044C;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    if (((m6887b042D042D042D() + f2358b044C044C) * m6887b042D042D042D()) % f2355b044C044C044C != f2354b044C044C044C) {
                        f2354b044C044C044C = m6887b042D042D042D();
                    }
                    sb2.append(this.f2359b044C044C044C);
                    try {
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("t՞՟EJK\\դեKPQbժ", (char) 136, (char) 1), String.class, cls, cls, cls).invoke(null, "&", 'I', 'O', (char) 2));
                        sb2.append(this.f2363b044C.m6278b042D042D042D());
                        string = sb2.toString();
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                jMo6071b04130413041304130413 = this.f2360b044C044C.mo6071b04130413041304130413(string);
            } else if (kxkkxxVar2 == kxkkxx.POST || kxkkxxVar2 == kxkkxx.POST_CONSUME) {
                jMo6071b04130413041304130413 = this.f2360b044C044C.mo6073b041D041D(this.f2359b044C044C044C, this.f2363b044C);
                c = 136;
            } else {
                c = 136;
                jMo6071b04130413041304130413 = -1;
            }
            long jNanoTime2 = (System.nanoTime() - jNanoTime) / Constants.Network.MAX_PAYLOAD_SIZE;
            if (jMo6071b04130413041304130413 < 0) {
                StringBuilder sb3 = new StringBuilder();
                try {
                    sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u007fѫOTUfѰѱѲV[\\mѷ", '\"', (char) 5, (char) 0), String.class, cls, cls).invoke(null, "~z\u0004\b\u0002\u0002>\u0014\u0010A\u0015\t\u0019\u0018\u0010\r\u001f\u000fJ\u0012\u001f\u001d\u001cO", '\f', (char) 1));
                    sb3.append(this.f2360b044C044C.mo6072b04130413041304130413());
                    try {
                        sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("k͗7:9H͒͑͐032A͋", (char) 245, (char) 2), String.class, cls, cls).invoke(null, "O(\u001b'\u001cT", 'W', (char) 1));
                        sb3.append(this.f2360b044C044C.m6085b044B044B044B().toString());
                        try {
                            sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0012ӼafgxԁԂԃhmn\u007fԈ", 'W', (char) 1), String.class, cls, cls).invoke(null, "\"jn\u001f", (char) 253, (char) 5));
                            sb3.append(jNanoTime2);
                            try {
                                sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("dɒ032AɍɌɋ),+:Ɇ", (char) 253, (char) 5), String.class, cls, cls).invoke(null, "\u007f\u0007", Character.valueOf(c), (char) 1));
                                kkmkkk.w(str, sb3.toString());
                                return;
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
            }
            StringBuilder sb4 = new StringBuilder();
            try {
                sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("zѦJOPaѫѬѭQVWhѲ", '\f', (char) 1), String.class, cls, cls).invoke(null, "&\u0018&#\u0019\u0014$\u0012\u0010dI", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT), (char) 2));
                sb4.append(this.f2360b044C044C.mo6082b041D());
                try {
                    sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0016ЀϿ`cbqϺϹZ]\\kϴ", Matrix.MATRIX_TYPE_RANDOM_LT, (char) 2), String.class, cls, cls, cls).invoke(null, "=\b\u000e@", '\"', (char) 5, (char) 0));
                    sb4.append(jNanoTime2);
                    try {
                        sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0005ϯPSRaϪϩϨILKZϣ", '!', Typography.less, (char) 2), String.class, cls, cls).invoke(null, "v{", (char) 245, (char) 2));
                        kkmkkk.i(str, sb4.toString());
                        if (jMo6071b04130413041304130413 != 200) {
                            StringBuilder sb5 = new StringBuilder();
                            try {
                                sb5.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(",֖֕|\u0002\u0003\u0014֛֜\u0003\b\t\u001a֡", (char) 170, (char) 157, (char) 3), String.class, cls, cls, cls).invoke(null, "/=><@nw", (char) 170, (char) 157, (char) 3));
                                sb5.append(jMo6071b04130413041304130413);
                                try {
                                    sb5.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("hɖɕ365Dɐɏ-0/>Ɋ", (char) 255, (char) 247, (char) 2), String.class, cls, cls, cls).invoke(null, "/%wwcuur\u001elj\u001bl^il[hh\u0013f`\u0010", (char) 255, (char) 247, (char) 2));
                                    sb5.append(this.f2360b044C044C.mo6072b04130413041304130413());
                                    String string2 = sb5.toString();
                                    if (((f2356b044C044C044C + m6888b042D042D()) * f2356b044C044C044C) % f2355b044C044C044C != f2354b044C044C044C) {
                                        f2356b044C044C044C = 36;
                                        f2354b044C044C044C = 29;
                                    }
                                    kkmkkk.w(str, string2);
                                } catch (InvocationTargetException e6) {
                                    throw e6.getCause();
                                }
                            } catch (InvocationTargetException e7) {
                                throw e7.getCause();
                            }
                        }
                        if (jMo6071b04130413041304130413 != 200 || (kxkkxxVar = this.f2362b044C044C) == kxkkxx.GET_CONSUME || kxkkxxVar == kxkkxx.POST_CONSUME) {
                            try {
                                kkmkkk.i(str, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("AҬ\u0011\u0016\u0017(ұҲҳ\u0018\u001d\u001e/Ҹ", (char) 11, 'S', (char) 3), String.class, cls, cls).invoke(null, "#00692/5/h-::A3=D", (char) 222, (char) 1));
                                this.f2360b044C044C.mo6080b0413041304130413();
                            } catch (InvocationTargetException e8) {
                                throw e8.getCause();
                            }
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
    }
}
