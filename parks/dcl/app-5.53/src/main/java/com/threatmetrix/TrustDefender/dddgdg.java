package com.threatmetrix.TrustDefender;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.threatmetrix.TrustDefender.Profile.Result;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class dddgdg {

    /* JADX INFO: renamed from: b0411041104110411Б0411, reason: contains not printable characters */
    public static final int f1045b04110411041104110411 = 40;

    /* JADX INFO: renamed from: b0411Б04110411Б0411, reason: contains not printable characters */
    private static final String f1046b0411041104110411;

    /* JADX INFO: renamed from: b04270427Ч0427ЧЧ, reason: contains not printable characters */
    public static int f1047b042704270427 = 2;

    /* JADX INFO: renamed from: b0427ЧЧ0427ЧЧ, reason: contains not printable characters */
    public static int f1048b04270427 = 0;

    /* JADX INFO: renamed from: bБ041104110411Б0411, reason: contains not printable characters */
    private static final int f1049b0411041104110411 = 10;

    /* JADX INFO: renamed from: bЧ0427Ч0427ЧЧ, reason: contains not printable characters */
    public static int f1050b04270427 = 1;

    /* JADX INFO: renamed from: bЧЧЧ0427ЧЧ, reason: contains not printable characters */
    public static int f1051b0427 = 16;
    public static final String version = "5.4-73";

    /* JADX INFO: renamed from: b0411БББ04110411, reason: contains not printable characters */
    private final gggggd f1058b041104110411;

    /* JADX INFO: renamed from: bББББ04110411, reason: contains not printable characters */
    private final ggdddg f1070b04110411;
    public final ddgddg m_TDLocationManager;

    /* JADX INFO: renamed from: bБ0411ББ04110411, reason: contains not printable characters */
    public ggdgdg f1066b041104110411 = null;

    /* JADX INFO: renamed from: b04110411ББ04110411, reason: contains not printable characters */
    public final mkmkmk f1054b0411041104110411 = new mkmkmk();

    /* JADX INFO: renamed from: bББ0411Б04110411, reason: contains not printable characters */
    public kkxkxx.kkkxxx f1068b041104110411 = null;

    /* JADX INFO: renamed from: b0411Б0411Б04110411, reason: contains not printable characters */
    public volatile ddgggg f1056b0411041104110411 = null;

    /* JADX INFO: renamed from: bБ04110411Б04110411, reason: contains not printable characters */
    public kkmmkk f1064b0411041104110411 = new kkmmkk();

    /* JADX INFO: renamed from: b041104110411Б04110411, reason: contains not printable characters */
    public volatile int f1052b04110411041104110411 = 10000;

    /* JADX INFO: renamed from: bБББ041104110411, reason: contains not printable characters */
    public volatile int f1069b041104110411 = 0;

    /* JADX INFO: renamed from: b0411ББ041104110411, reason: contains not printable characters */
    public volatile int f1057b0411041104110411 = 1;

    /* JADX INFO: renamed from: bБ0411Б041104110411, reason: contains not printable characters */
    public volatile boolean f1065b0411041104110411 = false;

    /* JADX INFO: renamed from: b04110411Б041104110411, reason: contains not printable characters */
    private volatile String f1053b04110411041104110411 = null;

    /* JADX INFO: renamed from: bББ0411041104110411, reason: contains not printable characters */
    private volatile Thread f1067b0411041104110411 = null;

    /* JADX INFO: renamed from: b0411Б0411041104110411, reason: contains not printable characters */
    private volatile Thread f1055b04110411041104110411 = null;

    /* JADX INFO: renamed from: bБ04110411041104110411, reason: contains not printable characters */
    private volatile kkmmmm f1063b04110411041104110411 = null;

    /* JADX INFO: renamed from: b0427ЧЧЧЧЧ, reason: contains not printable characters */
    public volatile boolean f1062b0427 = true;

    /* JADX INFO: renamed from: bЧ0427ЧЧЧЧ, reason: contains not printable characters */
    private volatile long f1072b0427 = 0;

    /* JADX INFO: renamed from: b04270427ЧЧЧЧ, reason: contains not printable characters */
    private volatile int f1060b04270427 = 0;

    /* JADX INFO: renamed from: bЧЧ0427ЧЧЧ, reason: contains not printable characters */
    private volatile boolean f1073b0427 = false;

    /* JADX INFO: renamed from: b0427Ч0427ЧЧЧ, reason: contains not printable characters */
    private final ReentrantLock f1061b04270427 = new ReentrantLock();

    /* JADX INFO: renamed from: bЧ04270427ЧЧЧ, reason: contains not printable characters */
    public final AtomicLong f1071b04270427 = new AtomicLong(0);

    /* JADX INFO: renamed from: b042704270427ЧЧЧ, reason: contains not printable characters */
    public kkmkkm f1059b042704270427 = null;

    public static class dddddg extends Exception {

        /* JADX INFO: renamed from: b0427ЧЧ0427Ч0427, reason: contains not printable characters */
        public final THMStatusCode f1089b042704270427;

        public dddddg(THMStatusCode tHMStatusCode) {
            this.f1089b042704270427 = tHMStatusCode;
        }
    }

    public interface ddgddg {
        void config(Config config);

        ggdgdg.GenericLocation getLocation();

        void pause();

        void resume();

        void setLocation(ggdgdg.GenericLocation genericLocation);

        void unregister();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class dgdddg {

        /* JADX INFO: renamed from: bЧ0427ЧЧЧ0427, reason: contains not printable characters */
        private static final /* synthetic */ dgdddg[] f1090b04270427;
        public static final dgdddg doPackageScan;
        public static final dgdddg doProfileRequest;
        public static final dgdddg init;

        static {
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("#\u058c֍sxy\u000b֒֓y~\u007f\u0011֘", 'w', (char) 199, (char) 3);
            Class cls = Character.TYPE;
            try {
                dgdddg dgdddgVar = new dgdddg((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "lvVwsikmeQcnq`mm", (char) 30, 'Y', (char) 2), 0);
                doProfileRequest = dgdddgVar;
                try {
                    dgdddg dgdddgVar2 = new dgdddg((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Gܭ\u0017\u001c\u001d.ܴܲܳ\u001e#$5ܹ", (char) 245, (char) 4), String.class, cls, cls).invoke(null, "}\nk}\u0001\n\u0001\b\u0007u\u0007\u0006\u0014", ']', (char) 4), 1);
                    doPackageScan = dgdddgVar2;
                    try {
                        dgdddg dgdddgVar3 = new dgdddg((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("$Ԏԏtyz\fԔԕz\u007f\u0001\u0012Ԛ", (char) 192, (char) 0), String.class, cls, cls, cls).invoke(null, "gmiu", (char) 4, 'y', (char) 3), 2);
                        init = dgdddgVar3;
                        if (((m1193b041304130413() + m1195b04130413()) * m1193b041304130413()) % m1194b041304130413() != m1192b0413041304130413()) {
                            int iM1193b041304130413 = m1193b041304130413();
                            int iM1195b04130413 = (iM1193b041304130413 * (m1195b04130413() + iM1193b041304130413)) % m1194b041304130413();
                        }
                        f1090b04270427 = new dgdddg[]{dgdddgVar, dgdddgVar2, dgdddgVar3};
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }

        private dgdddg(String str, int i) {
            super(str, i);
        }

        /* JADX INFO: renamed from: b041304130413Г0413ГГ, reason: contains not printable characters */
        public static int m1192b0413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: b0413ГГ04130413ГГ, reason: contains not printable characters */
        public static int m1193b041304130413() {
            return 43;
        }

        /* JADX INFO: renamed from: bГ04130413Г0413ГГ, reason: contains not printable characters */
        public static int m1194b041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: bГГГ04130413ГГ, reason: contains not printable characters */
        public static int m1195b04130413() {
            return 1;
        }

        public static dgdddg valueOf(String str) {
            Enum enumValueOf = Enum.valueOf(dgdddg.class, str);
            if (((m1193b041304130413() + m1195b04130413()) * m1193b041304130413()) % m1194b041304130413() != m1192b0413041304130413()) {
                int iM1193b041304130413 = ((m1193b041304130413() + m1195b04130413()) * m1193b041304130413()) % m1194b041304130413();
                m1192b0413041304130413();
            }
            return (dgdddg) enumValueOf;
        }

        public static dgdddg[] values() throws CloneNotSupportedException {
            Object objClone = f1090b04270427.clone();
            if (((m1193b041304130413() + m1195b04130413()) * m1193b041304130413()) % m1194b041304130413() != m1192b0413041304130413()) {
                int iM1193b041304130413 = m1193b041304130413();
                int iM1195b04130413 = (iM1193b041304130413 * (m1195b04130413() + iM1193b041304130413)) % m1194b041304130413();
            }
            return (dgdddg[]) objClone;
        }
    }

    public private final class dggggd implements Runnable {

        /* JADX INFO: renamed from: b0427042704270427Ч0427, reason: contains not printable characters */
        public static int f1091b04270427042704270427 = 2;

        /* JADX INFO: renamed from: b0427Ч04270427Ч0427, reason: contains not printable characters */
        public static int f1092b0427042704270427 = 0;

        /* JADX INFO: renamed from: bЧ042704270427Ч0427, reason: contains not printable characters */
        public static int f1093b0427042704270427 = 1;

        /* JADX INFO: renamed from: bЧЧ04270427Ч0427, reason: contains not printable characters */
        public static int f1094b042704270427 = 21;

        /* JADX INFO: renamed from: bЧ0427Ч0427Ч0427, reason: contains not printable characters */
        private boolean f1096b042704270427 = false;

        public dggggd() {
        }

        /* JADX INFO: renamed from: b0413Г041304130413ГГ, reason: contains not printable characters */
        public static int m1196b0413041304130413() {
            return 94;
        }

        /* JADX INFO: renamed from: bГГ041304130413ГГ, reason: contains not printable characters */
        public static int m1197b041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: bГ0413041304130413ГГ, reason: contains not printable characters */
        public boolean m1198b0413041304130413() {
            int i = f1094b042704270427;
            if (((f1093b0427042704270427 + i) * i) % f1091b04270427042704270427 != f1092b0427042704270427) {
                if ((i * (m1197b041304130413() + i)) % f1091b04270427042704270427 != 0) {
                    f1094b042704270427 = m1196b0413041304130413();
                    f1092b0427042704270427 = 36;
                }
                f1094b042704270427 = m1196b0413041304130413();
                f1092b0427042704270427 = m1196b0413041304130413();
            }
            return this.f1096b042704270427;
        }

        @Override // java.lang.Runnable
        public void run() {
            dddgdg dddgdgVar;
            try {
                if (!dddgdg.m1159b0413041304130413(dddgdg.this).tryLock()) {
                    return;
                }
                try {
                    ggdddg ggdddgVarM1157b0413041304130413 = dddgdg.m1157b0413041304130413(dddgdg.this);
                    String advertisingId = (ggdddgVarM1157b0413041304130413 == null || !dddgdg.m1180b04130413(dddgdg.this) || (dddgdg.this.f1071b04270427.get() & kxxkkk.f2005b0433) == 0) ? null : ggdddgVarM1157b0413041304130413.getAdvertisingId(dddgdg.this.f1052b04110411041104110411 / 10);
                    if (dddgdg.this.f1054b0411041104110411.isCancelled() || Thread.currentThread().isInterrupted()) {
                        throw new InterruptedException();
                    }
                    dddgdg dddgdgVar2 = dddgdg.this;
                    ggdgdg ggdgdgVar = dddgdgVar2.f1066b041104110411;
                    mkmkmk mkmkmkVar = dddgdgVar2.f1054b0411041104110411;
                    int i = f1094b042704270427;
                    if (((f1093b0427042704270427 + i) * i) % f1091b04270427042704270427 != f1092b0427042704270427) {
                        f1094b042704270427 = m1196b0413041304130413();
                        f1092b0427042704270427 = m1196b0413041304130413();
                    }
                    ggdgdgVar.m1329b0413041304130413(advertisingId, mkmkmkVar, dddgdg.m1175b041304130413(dddgdg.this));
                    dddgdgVar = dddgdg.this;
                    int i2 = f1094b042704270427;
                    if (((f1093b0427042704270427 + i2) * i2) % f1091b04270427042704270427 != f1092b0427042704270427) {
                        f1094b042704270427 = 73;
                        f1092b0427042704270427 = m1196b0413041304130413();
                    }
                    dddgdg.m1159b0413041304130413(dddgdgVar).unlock();
                } catch (InterruptedException unused) {
                    this.f1096b042704270427 = true;
                    dddgdgVar = dddgdg.this;
                }
            } catch (Throwable th) {
                dddgdg.m1159b0413041304130413(dddgdg.this).unlock();
                throw th;
            }
        }
    }

    public private class gddddg implements Profile.Handle {

        /* JADX INFO: renamed from: b042704270427ЧЧ0427, reason: contains not printable characters */
        public static int f1097b0427042704270427 = 2;

        /* JADX INFO: renamed from: b0427Ч0427ЧЧ0427, reason: contains not printable characters */
        public static int f1098b042704270427 = 0;

        /* JADX INFO: renamed from: bЧ04270427ЧЧ0427, reason: contains not printable characters */
        public static int f1099b042704270427 = 1;

        /* JADX INFO: renamed from: bЧЧЧ0427Ч0427, reason: contains not printable characters */
        public static int f1100b04270427 = 62;

        /* JADX INFO: renamed from: b04270427ЧЧЧ0427, reason: contains not printable characters */
        private String f1101b042704270427;

        public gddddg(String str) {
            this.f1101b042704270427 = str;
        }

        /* JADX INFO: renamed from: b04130413Г04130413ГГ, reason: contains not printable characters */
        public static int m1199b0413041304130413() {
            return 84;
        }

        /* JADX INFO: renamed from: bГ0413Г04130413ГГ, reason: contains not printable characters */
        public static int m1200b041304130413() {
            return 1;
        }

        @Override // com.threatmetrix.TrustDefender.Profile.Handle
        public void cancel() {
            if (dddgdg.this.f1054b0411041104110411.m1900b041F041F041F()) {
                dddgdg dddgdgVar = dddgdg.this;
                int i = f1100b04270427;
                int i2 = f1099b042704270427;
                int i3 = f1097b0427042704270427;
                if (((i + i2) * i) % i3 != 0) {
                    if (((i2 + i) * i) % i3 != f1098b042704270427) {
                        f1100b04270427 = 72;
                        f1098b042704270427 = m1199b0413041304130413();
                    }
                    f1100b04270427 = 41;
                    f1098b042704270427 = m1199b0413041304130413();
                }
                dddgdgVar.m1183b0413041304130413();
            }
        }

        @Override // com.threatmetrix.TrustDefender.Profile.Handle
        public String getSessionID() {
            if (((f1100b04270427 + m1200b041304130413()) * f1100b04270427) % f1097b0427042704270427 != f1098b042704270427) {
                f1100b04270427 = 97;
                f1098b042704270427 = 11;
            }
            if (((m1199b0413041304130413() + f1099b042704270427) * m1199b0413041304130413()) % f1097b0427042704270427 != f1098b042704270427) {
                f1098b042704270427 = m1199b0413041304130413();
            }
            return this.f1101b042704270427;
        }
    }

    public private final class gdgddg implements Runnable {

        /* JADX INFO: renamed from: b04270427042704270427Ч, reason: contains not printable characters */
        public static int f1103b04270427042704270427 = 1;

        /* JADX INFO: renamed from: b0427ЧЧЧЧ0427, reason: contains not printable characters */
        public static int f1104b04270427 = 0;

        /* JADX INFO: renamed from: bЧ0427042704270427Ч, reason: contains not printable characters */
        public static int f1105b0427042704270427 = 86;

        /* JADX INFO: renamed from: bЧЧЧЧЧ0427, reason: contains not printable characters */
        public static int f1106b0427 = 2;

        /* JADX INFO: renamed from: b04270427Ч04270427Ч, reason: contains not printable characters */
        public final Profile.Result f1107b0427042704270427;

        /* JADX INFO: renamed from: bЧЧ042704270427Ч, reason: contains not printable characters */
        public final EndNotifier f1109b042704270427;

        public gdgddg(Profile.Result result, EndNotifier endNotifier) {
            this.f1107b0427042704270427 = result;
            this.f1109b042704270427 = endNotifier;
        }

        /* JADX INFO: renamed from: b0413Г0413Г0413ГГ, reason: contains not printable characters */
        public static int m1201b041304130413() {
            return 21;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            EndNotifier endNotifier = this.f1109b042704270427;
            if (endNotifier != null) {
                try {
                    endNotifier.complete(this.f1107b0427042704270427);
                    int i = f1105b0427042704270427;
                    if ((i * (f1103b04270427042704270427 + i)) % f1106b0427 != 0) {
                        f1105b0427042704270427 = m1201b041304130413();
                        int iM1201b041304130413 = m1201b041304130413();
                        f1103b04270427042704270427 = iM1201b041304130413;
                        int i2 = f1105b0427042704270427;
                        if (((iM1201b041304130413 + i2) * i2) % f1106b0427 != f1104b04270427) {
                            f1105b0427042704270427 = m1201b041304130413();
                            f1104b04270427 = m1201b041304130413();
                        }
                    }
                } catch (Throwable th) {
                    String strM1172b04130413 = dddgdg.m1172b04130413();
                    StringBuilder sb = new StringBuilder();
                    String strM1426b043704370437 = wjjjjj.m1426b043704370437("ZՄՅ+01BՊՋ167HՐ", (char) 199, '/', (char) 3);
                    Class cls = Character.TYPE;
                    try {
                        sb.append((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "f\u0001x\r\u0006{z\r~~;\u0002\u0016\u0002\u0005\u0011\u0016\f\u0013\u0013E\u0016\u000b\f\u001f\u001d\u001e\u0012\u0012N'\u0019\u0017!S\u0018\u0017#$\"(\"[\u0002,#\u000e06,*.+9g", (char) 188, (char) 210, (char) 3));
                        sb.append(th.toString());
                        kkmkkk.e(strM1172b04130413, sb.toString());
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
            }
        }
    }

    public private final class gdgggd extends Thread {

        /* JADX INFO: renamed from: b04270427ЧЧ04270427, reason: contains not printable characters */
        public static int f1110b0427042704270427 = 1;

        /* JADX INFO: renamed from: b0427ЧЧЧ04270427, reason: contains not printable characters */
        public static int f1111b042704270427 = 19;

        /* JADX INFO: renamed from: bЧ0427ЧЧ04270427, reason: contains not printable characters */
        public static int f1112b042704270427 = 2;

        /* JADX INFO: renamed from: bЧЧ0427Ч04270427, reason: contains not printable characters */
        public static int f1113b042704270427;
        public final Runnable m_runnable;

        public gdgggd(Runnable runnable) {
            this.m_runnable = runnable;
        }

        /* JADX INFO: renamed from: b04130413041304130413ГГ, reason: contains not printable characters */
        public static int m1202b04130413041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: b0413ГГГГ0413Г, reason: contains not printable characters */
        public static int m1203b04130413() {
            return 2;
        }

        /* JADX INFO: renamed from: bГГГГГ0413Г, reason: contains not printable characters */
        public static int m1204b0413() {
            return 56;
        }

        @Override // java.lang.Thread
        public void interrupt() {
            super.interrupt();
            int i = f1111b042704270427;
            if (((f1110b0427042704270427 + i) * i) % f1112b042704270427 != f1113b042704270427) {
                f1111b042704270427 = m1204b0413();
                f1113b042704270427 = m1204b0413();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.m_runnable.run();
            int i = f1111b042704270427;
            int iM1202b04130413041304130413 = i * (m1202b04130413041304130413() + i);
            int i2 = f1111b042704270427;
            if ((i2 * (f1110b0427042704270427 + i2)) % f1112b042704270427 != 0) {
                f1111b042704270427 = 5;
                f1110b0427042704270427 = m1204b0413();
            }
            if (iM1202b04130413041304130413 % f1112b042704270427 != 0) {
                f1111b042704270427 = 7;
                f1112b042704270427 = 30;
            }
        }
    }

    public interface ggdddg {
        boolean bindToGooglePlayService(kkxkxx.kkkxxx kkkxxxVar);

        String getAdvertisingId(int i);
    }

    public interface gggggd {
        void attest(kkxkxx.kkkxxx kkkxxxVar, String str);

        String getNonce();

        String getResult();
    }

    static {
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
        f1046b0411041104110411 = kkmkkk.m1514b041D041D041D(dddgdg.class);
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % m1155b04130413041304130413() != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 29;
        }
    }

    public dddgdg(gggggd gggggdVar, ddgddg ddgddgVar, ggdddg ggdddgVar) {
        this.f1058b041104110411 = gggggdVar;
        this.m_TDLocationManager = ddgddgVar;
        this.f1070b04110411 = ggdddgVar;
    }

    /* JADX INFO: renamed from: b041304130413041304130413Г, reason: contains not printable characters */
    private boolean m1154b041304130413041304130413(String str, String str2) throws Exception {
        String str3 = this.f1066b041104110411.f1257b0436043604360436.f1312b0411;
        if (str3 != null && str3.equalsIgnoreCase(str)) {
            String strM1653b04130413 = kkxkxx.m1653b04130413();
            if (strM1653b04130413 == null) {
                return false;
            }
            kkkkxx kkkkxxVar = new kkkkxx();
            kkkkxxVar.m1440b042D("sa_pt", strM1653b04130413);
            int i = f1051b0427;
            if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = 19;
                f1048b04270427 = 50;
            }
            String strM1437b042D042D042D = kkkkxxVar.m1437b042D042D042D();
            kkkkxxVar.clear();
            kkkkxxVar.m1440b042D("org_id", this.f1059b042704270427.f1581b04450445);
            kkkkxxVar.m1440b042D("session_id", str);
            kkkkxxVar.m1440b042D("ja", mkmmkm.m1919b042F042F042F(strM1437b042D042D042D, str));
            kkmmkk kkmmkkVar = new kkmmkk();
            xkkkxx xkkkxxVar = new xkkkxx(this.f1056b0411041104110411, xkkkxx.kxkkxx.POST_CONSUME, this.f1059b042704270427.m1533b043D043D043D(str2, "clear2.png"), kkkkxxVar, kkmkkm.f1569b044504450445, null);
            int i2 = f1051b0427;
            if (((f1050b04270427 + i2) * i2) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 36;
            }
            kkmmkkVar.m1551b0419041904190419(xkkkxxVar);
            kkmkkk.mkmkkk.d(f1046b0411041104110411, "Finished sending push token to backend");
            this.f1066b041104110411.f1257b0436043604360436.f1312b0411 = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: b0413041304130413Г0413Г, reason: contains not printable characters */
    public static int m1155b04130413041304130413() {
        return 2;
    }

    /* JADX INFO: renamed from: b041304130413Г04130413Г, reason: contains not printable characters */
    private Profile.Handle m1156b04130413041304130413(Profile.Result result, EndNotifier endNotifier, Profile.Handle handle) {
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % m1155b04130413041304130413() != 0) {
            f1051b0427 = 73;
            f1048b04270427 = 4;
        }
        this.f1054b0411041104110411.m1898b041F041F041F();
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
            f1051b0427 = 49;
            f1048b04270427 = 77;
        }
        return m1171b041304130413(result, endNotifier, handle);
    }

    /* JADX INFO: renamed from: b041304130413ГГ0413Г, reason: contains not printable characters */
    public static /* synthetic */ ggdddg m1157b0413041304130413(dddgdg dddgdgVar) {
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
        return dddgdgVar.f1070b04110411;
    }

    /* JADX INFO: renamed from: b04130413Г041304130413Г, reason: contains not printable characters */
    private boolean m1158b04130413041304130413() {
        kkxkxx.kkkxxx kkkxxxVar = this.f1068b041104110411;
        boolean z = kkkxxxVar == null || kkxkxx.m1650b0413041304130413(kkkxxxVar);
        if (this.f1072b0427 == 0) {
            return z;
        }
        if (!z && !this.f1062b0427) {
            return false;
        }
        int i = f1051b0427;
        int i2 = f1050b04270427;
        int i3 = f1047b042704270427;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f1048b04270427) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = m1164b041304130413();
            }
            f1051b0427 = 11;
            f1048b04270427 = m1164b041304130413();
        }
        return true;
    }

    /* JADX INFO: renamed from: b04130413Г0413Г0413Г, reason: contains not printable characters */
    public static /* synthetic */ ReentrantLock m1159b0413041304130413(dddgdg dddgdgVar) {
        int iM1164b041304130413 = m1164b041304130413();
        if ((iM1164b041304130413 * (f1050b04270427 + iM1164b041304130413)) % f1047b042704270427 != 0) {
            f1051b0427 = 66;
            f1048b04270427 = m1164b041304130413();
            int i = f1051b0427;
            if ((i * (m1167b0413041304130413() + i)) % f1047b042704270427 != 0) {
                f1051b0427 = 63;
                f1048b04270427 = 91;
            }
        }
        return dddgdgVar.f1061b04270427;
    }

    /* JADX INFO: renamed from: b04130413ГГГГ0413, reason: contains not printable characters */
    public static int m1161b041304130413(int i, int i2, String str) throws Exception {
        long jM1178b04130413 = m1178b04130413(i, i2, str);
        int i3 = f1051b0427;
        if ((i3 * (f1050b04270427 + i3)) % f1047b042704270427 != 0) {
            f1051b0427 = 39;
            f1048b04270427 = m1164b041304130413();
            int i4 = f1051b0427;
            if ((i4 * (m1167b0413041304130413() + i4)) % f1047b042704270427 != 0) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = m1164b041304130413();
            }
        }
        return (int) jM1178b04130413;
    }

    /* JADX INFO: renamed from: b0413Г0413ГГ0413Г, reason: contains not printable characters */
    public static /* synthetic */ kkmmmm m1162b041304130413(dddgdg dddgdgVar, kkmmmm kkmmmmVar) {
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % m1155b04130413041304130413() != f1048b04270427) {
            f1051b0427 = 65;
            f1048b04270427 = 92;
            if ((65 * (m1167b0413041304130413() + 65)) % f1047b042704270427 != 0) {
                f1051b0427 = 24;
                f1048b04270427 = m1164b041304130413();
            }
        }
        dddgdgVar.f1063b04110411041104110411 = kkmmmmVar;
        return kkmmmmVar;
    }

    /* JADX INFO: renamed from: b0413ГГ0413Г0413Г, reason: contains not printable characters */
    public static /* synthetic */ boolean m1163b041304130413(dddgdg dddgdgVar, boolean z) {
        dddgdgVar.f1073b0427 = z;
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
            f1051b0427 = 99;
            f1048b04270427 = 83;
        }
        return z;
    }

    /* JADX INFO: renamed from: b0413ГГГ04130413Г, reason: contains not printable characters */
    public static int m1164b041304130413() {
        return 71;
    }

    /* JADX INFO: renamed from: b0413ГГГГГ0413, reason: contains not printable characters */
    private boolean m1165b04130413(mmkmmm mmkmmmVar) throws Exception {
        kkmmmm kkmmmmVar = this.f1063b04110411041104110411;
        kkxkxx.kkkxxx kkkxxxVar = this.f1068b041104110411;
        String str = this.f1053b04110411041104110411;
        if (kkmmmmVar != null && !kkmmmmVar.m1623b042F042F042F042F042F(mmkmmmVar.f2237b04170417, mmkmmmVar.f2250b0417, "5.4-73", mmkmmmVar.f2241b04170417)) {
            return false;
        }
        dgddgg dgddggVar = new dgddgg();
        if (kkmmmmVar != null) {
            kkmkkk.mkmkkk.d(f1046b0411041104110411, "dynamic enableOptions / disableOptions (" + mmkmmmVar.f2237b04170417 + " / " + mmkmmmVar.f2250b0417 + ") != saved: m_default values enableOptions / disableOptions / sdk_version / quietPeriod (" + kkmmmmVar.m1619b042F042F042F042F042F() + " / " + kkmmmmVar.m1624b042F042F042F042F() + " / " + kkmmmmVar.m1617b042F042F042F042F042F042F() + " / " + kkmmmmVar.m1621b042F042F042F042F042F() + ")");
        } else {
            kkmkkk.mkmkkk.d(f1046b0411041104110411, "dynamic enableOptions / disableOptions (" + mmkmmmVar.f2237b04170417 + " / " + mmkmmmVar.f2250b0417 + ") != saved: m_default is null");
            kkmmmmVar = new kkmmmm();
            this.f1063b04110411041104110411 = kkmmmmVar;
        }
        kkmmmmVar.m1620b042F042F042F042F042F(mmkmmmVar.f2237b04170417);
        kkmmmmVar.m1625b042F042F042F042F(mmkmmmVar.f2250b0417);
        kkmmmmVar.m1618b042F042F042F042F042F042F("5.4-73");
        kkmmmmVar.m1622b042F042F042F042F042F(mmkmmmVar.f2241b04170417);
        kmmkkk.m1726b041D041D041D041D().m1750b0419("enableOptions", String.valueOf(mmkmmmVar.f2237b04170417));
        kmmkkk.m1726b041D041D041D041D().m1750b0419("disableOptions", String.valueOf(mmkmmmVar.f2250b0417));
        kmmkkk.m1726b041D041D041D041D().m1750b0419("sdkVersion", "5.4-73");
        kmmkkk.m1726b041D041D041D041D().m1750b0419("quietPeriod", String.valueOf(mmkmmmVar.f2241b04170417));
        if (kkkxxxVar != null && str != null) {
            kkmmkm.m1557b042F(kkkxxxVar, str, kkmmmmVar);
        }
        dgddggVar.m1253b044B044B044B("Processed stored options", "pso");
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % m1155b04130413041304130413() != f1048b04270427) {
            int iM1164b041304130413 = m1164b041304130413();
            f1051b0427 = iM1164b041304130413;
            f1048b04270427 = 21;
            if (((iM1164b041304130413 + m1167b0413041304130413()) * f1051b0427) % m1155b04130413041304130413() != f1048b04270427) {
                f1051b0427 = 2;
                f1048b04270427 = 87;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: bГ04130413041304130413Г, reason: contains not printable characters */
    private void m1166b04130413041304130413(mmkmmm mmkmmmVar, String str, kkmmkk kkmmkkVar) throws Exception {
        if ((this.f1071b04270427.get() & kxxkkk.f2006b04100410041004100410) != 0 && mkmmkm.m1925b042F042F042F(mmkmmmVar.f2251b0417)) {
            String str2 = mmkmmmVar.f2251b0417;
            Map<String, String> map = kkmkkm.f1569b044504450445;
            int i = f1051b0427;
            if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = 95;
                f1048b04270427 = m1164b041304130413();
            }
            m1185b0413041304130413(str2, map, str, kkmmkkVar);
        }
        if ((this.f1071b04270427.get() & kxxkkk.f2013b041004100410) != 0) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    f1051b0427 = m1164b041304130413();
                    dgddgg dgddggVar = new dgddgg();
                    kkmmkkVar.m1551b0419041904190419(new kkxkkx(this.f1059b042704270427.m1535b043D043D(str)));
                    dgddggVar.m1253b044B044B044B("Started DNS request", "sdr");
                }
            }
        }
        if ((this.f1071b04270427.get() & 64) != 0) {
            kkmkkm kkmkkmVar = this.f1059b042704270427;
            kkmmkkVar.m1551b0419041904190419(new mmmkmk(kkmkkmVar.f1579b044504450445, kkmkkmVar.f1581b04450445, str, mmkmmmVar.f2240b04170417, this.f1052b04110411041104110411));
        }
    }

    /* JADX INFO: renamed from: bГ041304130413Г0413Г, reason: contains not printable characters */
    public static int m1167b0413041304130413() {
        return 1;
    }

    /* JADX INFO: renamed from: bГ04130413ГГ0413Г, reason: contains not printable characters */
    public static /* synthetic */ int m1168b041304130413(dddgdg dddgdgVar, int i) {
        dddgdgVar.f1060b04270427 = i;
        int i2 = f1051b0427;
        if (((f1050b04270427 + i2) * i2) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = 25;
            int iM1164b041304130413 = m1164b041304130413();
            f1048b04270427 = iM1164b041304130413;
            int i3 = f1051b0427;
            if (((f1050b04270427 + i3) * i3) % f1047b042704270427 != iM1164b041304130413) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 65;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: bГ0413Г041304130413Г, reason: contains not printable characters */
    private boolean m1169b0413041304130413() {
        if (this.f1072b0427 != 0 && this.f1060b04270427 != 0) {
            return this.f1072b0427 + TimeUnit.MILLISECONDS.convert((long) this.f1060b04270427, TimeUnit.MINUTES) > System.currentTimeMillis();
        }
        int iM1167b0413041304130413 = f1051b0427 + m1167b0413041304130413();
        int i = f1051b0427;
        int i2 = f1047b042704270427;
        int i3 = (iM1167b0413041304130413 * i) % i2;
        int i4 = f1048b04270427;
        if (i3 != i4) {
            if (((f1050b04270427 + i) * i) % i2 != i4) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 79;
            }
            f1051b0427 = 59;
            f1048b04270427 = m1164b041304130413();
        }
        return false;
    }

    /* JADX INFO: renamed from: bГ0413ГГ04130413Г, reason: contains not printable characters */
    private Profile.Handle m1171b041304130413(Profile.Result result, EndNotifier endNotifier, Profile.Handle handle) {
        if (endNotifier != null) {
            kkmmkk.f1597b044A044A.execute(new gdgddg(result, endNotifier));
        }
        if (((f1051b0427 + m1167b0413041304130413()) * f1051b0427) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = 71;
            f1048b04270427 = m1164b041304130413();
        }
        return handle;
    }

    /* JADX INFO: renamed from: bГ0413ГГГ0413Г, reason: contains not printable characters */
    public static /* synthetic */ String m1172b04130413() {
        String str = f1046b0411041104110411;
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = m1164b041304130413();
            int iM1164b041304130413 = m1164b041304130413();
            f1048b04270427 = iM1164b041304130413;
            int i2 = f1051b0427;
            if (((f1050b04270427 + i2) * i2) % f1047b042704270427 != iM1164b041304130413) {
                f1051b0427 = 93;
                f1048b04270427 = 35;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: bГ0413ГГГГ0413, reason: contains not printable characters */
    private void m1173b04130413(List<String> list, boolean z) throws Exception {
        if (list != null) {
            int i = 0;
            int length = 0;
            while (i < list.size()) {
                String str = list.get(i);
                if (i == 0 && str != null && (length = str.length()) == 40) {
                    if (z) {
                        throw new IllegalArgumentException("Failed to init: SHA1 is not supported please use SHA256 hash");
                    }
                    kkmkkk.e(f1046b0411041104110411, "SHA1 hash pinning is deprecated and will be removed in the next major release. Please consider switching to SHA256 hash");
                }
                if (str == null || !mkmmkm.m1936b042F042F(str) || length != str.length()) {
                    kkmkkk.e(f1046b0411041104110411, "Invalid certificate/PublicKey fingerprint {} only SHA1/SHA256 are accepted", str);
                    int iM1164b041304130413 = m1164b041304130413();
                    if ((iM1164b041304130413 * (m1167b0413041304130413() + iM1164b041304130413)) % f1047b042704270427 != 0) {
                        f1051b0427 = 96;
                        f1048b04270427 = m1164b041304130413();
                    }
                    this.f1054b0411041104110411.m1907b041F041F(false);
                    throw new IllegalArgumentException("Failed to init: Invalid certificate/publicKey hash.");
                }
                i++;
                int i2 = f1051b0427;
                if (((f1050b04270427 + i2) * i2) % f1047b042704270427 != f1048b04270427) {
                    f1051b0427 = 37;
                    f1048b04270427 = m1164b041304130413();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX INFO: renamed from: bГГ0413041304130413Г, reason: contains not printable characters */
    public kkmmmm m1174b0413041304130413() throws Exception {
        kkmmmm kkmmmmVar;
        if (kmmkkk.m1726b041D041D041D041D().m1761b041D041D041D041D()) {
            kkmmmmVar = new kkmmmm();
            try {
                String strM1767b041D041D = kmmkkk.m1726b041D041D041D041D().m1767b041D041D("enableOptions");
                if (strM1767b041D041D != null) {
                    kkmmmmVar.m1620b042F042F042F042F042F(Long.parseLong(strM1767b041D041D));
                }
                String strM1767b041D041D2 = kmmkkk.m1726b041D041D041D041D().m1767b041D041D("disableOptions");
                if (strM1767b041D041D2 != null) {
                    kkmmmmVar.m1625b042F042F042F042F(Long.parseLong(strM1767b041D041D2));
                }
                String strM1767b041D041D3 = kmmkkk.m1726b041D041D041D041D().m1767b041D041D("quietPeriod");
                if (strM1767b041D041D3 != null) {
                    kkmmmmVar.m1622b042F042F042F042F042F(Integer.parseInt(strM1767b041D041D3));
                    int i = f1051b0427;
                    if ((i * (m1167b0413041304130413() + i)) % f1047b042704270427 != 0) {
                        f1051b0427 = 47;
                        f1048b04270427 = 68;
                    }
                }
                String strM1767b041D041D4 = kmmkkk.m1726b041D041D041D041D().m1767b041D041D("sdkVersion");
                if (strM1767b041D041D4 != null) {
                    kkmmmmVar.m1618b042F042F042F042F042F042F(strM1767b041D041D4);
                    int i2 = f1051b0427;
                    if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
                        f1051b0427 = 36;
                        f1048b04270427 = 74;
                    }
                } else {
                    kkmmmmVar = null;
                }
            } catch (NumberFormatException e) {
                kkmkkk.i(f1046b0411041104110411, "Options/ quietPeriod are not a number", e);
            }
        } else {
            kkmmmmVar = null;
        }
        kkxkxx.kkkxxx kkkxxxVar = this.f1068b041104110411;
        String str = this.f1053b04110411041104110411;
        if (kkmmmmVar == null || (!kkmmmmVar.m1617b042F042F042F042F042F042F().equals("5.4-73") && kkkxxxVar != null && str != null)) {
            kkmmkm.m1560b043D043D043D043D043D(kkkxxxVar, str);
        }
        if (kkmmmmVar == null || kkmmmmVar.m1617b042F042F042F042F042F042F().equals("5.4-73")) {
            return kkmmmmVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: bГГ04130413Г0413Г, reason: contains not printable characters */
    public static /* synthetic */ String m1175b041304130413(dddgdg dddgdgVar) {
        String str = dddgdgVar.f1053b04110411041104110411;
        int iM1164b041304130413 = m1164b041304130413();
        int i = f1050b04270427;
        int i2 = iM1164b041304130413 * (iM1164b041304130413 + i);
        int i3 = f1047b042704270427;
        if (i2 % i3 != 0) {
            int i4 = f1051b0427;
            if ((i4 * (i + i4)) % i3 != 0) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 36;
            }
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 60;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x050e: INVOKE (r12 I:boolean) = (r1v0 ?? I:com.threatmetrix.TrustDefender.dddgdg), (r2v0 ?? I:java.lang.String), (r11 I:java.lang.String) DIRECT call: com.threatmetrix.TrustDefender.dddgdg.b041304130413041304130413Г(java.lang.String, java.lang.String):boolean A[MD:(java.lang.String, java.lang.String):boolean (m)], block:B:233:0x050e */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
    /* JADX INFO: renamed from: bГГ0413Г04130413Г, reason: contains not printable characters */
    public void m1176b041304130413(String str, ProfilingOptions profilingOptions, EndNotifier endNotifier, gddddg gddddgVar) throws Exception {
        String str2;
        ?? M1154b041304130413041304130413;
        THMStatusCode tHMStatusCode;
        int iM1164b041304130413;
        Class cls = Long.TYPE;
        THMStatusCode tHMStatusCode2 = THMStatusCode.THM_NotYet;
        try {
            try {
                String str3 = f1046b0411041104110411;
                StringBuilder sb = new StringBuilder();
                sb.append("continuing profile request ");
                sb.append(this.f1054b0411041104110411.m1910b041F041F() ? "inited already" : " needs init");
                kkmkkk.i(str3, sb.toString());
                if (!this.f1054b0411041104110411.isCancelled() && !Thread.currentThread().isInterrupted()) {
                    if (!this.f1054b0411041104110411.m1910b041F041F()) {
                        kkmkkk.i(str3, "Not inited");
                        throw new IllegalArgumentException("Not inited");
                    }
                    if (!this.f1054b0411041104110411.m1901b041F041F041F(this.f1052b04110411041104110411)) {
                        if (this.f1054b0411041104110411.isCancelled()) {
                            kkmkkk.e(str3, "Thread interrupted, returning");
                        } else {
                            kkmkkk.e(str3, "Timed out waiting for init thread, aborting");
                            tHMStatusCode2 = THMStatusCode.THM_Internal_Error;
                        }
                        dgddgg.m1248b044B044B044B044B044B();
                        if (this.f1054b0411041104110411.isCancelled()) {
                            tHMStatusCode2 = THMStatusCode.THM_Interrupted_Error;
                            Thread.interrupted();
                        }
                        this.f1055b04110411041104110411 = null;
                        m1156b04130413041304130413(new Profile().new Result(str, tHMStatusCode2), endNotifier, gddddgVar);
                        if (kkxkxx.m1648b0413041304130413() && kkxkxx.m1685b04130413(this.f1068b041104110411) && !this.f1054b0411041104110411.m1900b041F041F041F() && tHMStatusCode2 == THMStatusCode.THM_OK) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.f1072b0427;
                            while (true) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                                if (timeUnit.convert(jCurrentTimeMillis, timeUnit2) >= 10 || m1154b041304130413041304130413(str, null)) {
                                    break;
                                }
                                try {
                                    try {
                                        Thread.class.getMethod(wjjjjj.m1425b043704370437("=5-,6", (char) 145, (char) 3), cls).invoke(null, Long.valueOf(timeUnit2.convert(2L, timeUnit)));
                                        jCurrentTimeMillis = System.currentTimeMillis() - this.f1072b0427;
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    }
                                } catch (InterruptedException unused) {
                                    kkmkkk.mkmkkk.i(f1046b0411041104110411, "Interrupted while waiting for push token");
                                }
                            }
                        }
                        kmmkmk.m1774b041F041F041F041F041F().m1783b041F041F041F041F041F(str, tHMStatusCode2);
                        return;
                    }
                    xkxkkx.m2059b042804280428();
                    boolean zMo1144b044B044B044B044B044B = mo1144b044B044B044B044B044B(0, true, dgdddg.doProfileRequest);
                    gdgggd gdgggdVar = new gdgggd(new dggggd());
                    this.f1055b04110411041104110411 = gdgggdVar;
                    gdgggdVar.start();
                    if (!this.f1054b0411041104110411.isCancelled() && !Thread.currentThread().isInterrupted()) {
                        mmkmmm mmkmmmVarM1188b0413041304130413 = m1188b0413041304130413(str, this.f1064b0411041104110411);
                        if (!this.f1054b0411041104110411.isCancelled() && !Thread.currentThread().isInterrupted()) {
                            str2 = mmkmmmVarM1188b0413041304130413.f2244b041704170417;
                            try {
                                kkkkxx kkkkxxVarM1179b041304130413 = m1179b041304130413(str, zMo1144b044B044B044B044B044B, profilingOptions, mmkmmmVarM1188b0413041304130413);
                                if (this.f1054b0411041104110411.isCancelled() || Thread.currentThread().isInterrupted()) {
                                    throw new InterruptedException();
                                }
                                THMStatusCode tHMStatusCodeM1186b0413041304130413 = m1186b0413041304130413(str2, kkkkxxVarM1179b041304130413, this.f1064b0411041104110411);
                                THMStatusCode tHMStatusCode3 = THMStatusCode.THM_OK;
                                if (tHMStatusCodeM1186b0413041304130413 != tHMStatusCode3) {
                                    kkmkkk.w(str3, "Received " + tHMStatusCode2.getDesc() + " error, profiling will be incomplete");
                                    tHMStatusCode = THMStatusCode.THM_PartialProfile;
                                } else {
                                    this.f1072b0427 = System.currentTimeMillis();
                                    tHMStatusCode = tHMStatusCode3;
                                }
                                this.f1064b0411041104110411.m1554b0419041904190419();
                                kkmkkk.i(str3, "profile request complete");
                                dgddgg.m1248b044B044B044B044B044B();
                                if (this.f1054b0411041104110411.isCancelled()) {
                                    tHMStatusCode = THMStatusCode.THM_Interrupted_Error;
                                    Thread.interrupted();
                                }
                                this.f1055b04110411041104110411 = null;
                                m1156b04130413041304130413(new Profile().new Result(str, tHMStatusCode), endNotifier, gddddgVar);
                                if (kkxkxx.m1648b0413041304130413() && kkxkxx.m1685b04130413(this.f1068b041104110411) && !this.f1054b0411041104110411.m1900b041F041F041F() && tHMStatusCode == tHMStatusCode3) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f1072b0427;
                                    while (true) {
                                        TimeUnit timeUnit3 = TimeUnit.SECONDS;
                                        TimeUnit timeUnit4 = TimeUnit.MILLISECONDS;
                                        if (timeUnit3.convert(jCurrentTimeMillis2, timeUnit4) < 10 && !m1154b041304130413041304130413(str, str2)) {
                                            try {
                                                try {
                                                    Thread.class.getMethod(wjjjjj.m1426b043704370437("%\u001f\u0019\u001a&", (char) 207, (char) 31, (char) 0), cls).invoke(null, Long.valueOf(timeUnit4.convert(2L, timeUnit3)));
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - this.f1072b0427;
                                                } catch (InvocationTargetException e2) {
                                                    throw e2.getCause();
                                                }
                                            } catch (InterruptedException unused2) {
                                                kkmkkk.mkmkkk.i(f1046b0411041104110411, "Interrupted while waiting for push token");
                                            }
                                        }
                                    }
                                }
                                kmmkmk.m1774b041F041F041F041F041F().m1783b041F041F041F041F041F(str, tHMStatusCode);
                                return;
                            } catch (dddddg e3) {
                                e = e3;
                                THMStatusCode tHMStatusCode4 = e.f1089b042704270427;
                                dgddgg.m1248b044B044B044B044B044B();
                                if (this.f1054b0411041104110411.isCancelled()) {
                                    tHMStatusCode4 = THMStatusCode.THM_Interrupted_Error;
                                    Thread.interrupted();
                                }
                                THMStatusCode tHMStatusCode5 = tHMStatusCode4;
                                this.f1055b04110411041104110411 = null;
                                m1156b04130413041304130413(new Profile().new Result(str, tHMStatusCode5), endNotifier, gddddgVar);
                                if (kkxkxx.m1648b0413041304130413() && kkxkxx.m1685b04130413(this.f1068b041104110411) && !this.f1054b0411041104110411.m1900b041F041F041F() && tHMStatusCode5 == THMStatusCode.THM_OK) {
                                    long jCurrentTimeMillis3 = System.currentTimeMillis() - this.f1072b0427;
                                    while (true) {
                                        TimeUnit timeUnit5 = TimeUnit.SECONDS;
                                        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
                                        if (timeUnit5.convert(jCurrentTimeMillis3, timeUnit6) >= 10 || m1154b041304130413041304130413(str, str2)) {
                                            break;
                                        }
                                        try {
                                            try {
                                                try {
                                                    Thread.class.getMethod(wjjjjj.m1425b043704370437("MGABN", (char) 216, (char) 0), cls).invoke(null, Long.valueOf(timeUnit6.convert(2L, timeUnit5)));
                                                    jCurrentTimeMillis3 = System.currentTimeMillis() - this.f1072b0427;
                                                } catch (InvocationTargetException e4) {
                                                    throw e4.getCause();
                                                }
                                            } catch (InterruptedException unused3) {
                                                kkmkkk.mkmkkk.i(f1046b0411041104110411, "Interrupted while waiting for push token");
                                            }
                                        } catch (InterruptedException unused4) {
                                        }
                                    }
                                }
                                kmmkmk.m1774b041F041F041F041F041F().m1783b041F041F041F041F041F(str, tHMStatusCode5);
                                int i = f1051b0427;
                                if (((f1050b04270427 + i) * i) % m1155b04130413041304130413() != m1181b04130413()) {
                                    f1051b0427 = m1164b041304130413();
                                    iM1164b041304130413 = m1164b041304130413();
                                    f1048b04270427 = iM1164b041304130413;
                                    return;
                                }
                                return;
                            } catch (InterruptedException e5) {
                                e = e5;
                                if (this.f1054b0411041104110411.isCancelled()) {
                                    kkmkkk.i(f1046b0411041104110411, "profile request interrupted due to cancel");
                                } else {
                                    kkmkkk.i(f1046b0411041104110411, "profile request interrupted", e);
                                }
                                THMStatusCode tHMStatusCode6 = THMStatusCode.THM_Interrupted_Error;
                                dgddgg.m1248b044B044B044B044B044B();
                                if (this.f1054b0411041104110411.isCancelled()) {
                                    Thread.interrupted();
                                }
                                this.f1055b04110411041104110411 = null;
                                m1156b04130413041304130413(new Profile().new Result(str, tHMStatusCode6), endNotifier, gddddgVar);
                                if (kkxkxx.m1648b0413041304130413() && kkxkxx.m1685b04130413(this.f1068b041104110411) && !this.f1054b0411041104110411.m1900b041F041F041F() && tHMStatusCode6 == THMStatusCode.THM_OK) {
                                    long jCurrentTimeMillis4 = System.currentTimeMillis() - this.f1072b0427;
                                    while (true) {
                                        TimeUnit timeUnit7 = TimeUnit.SECONDS;
                                        int i2 = f1051b0427;
                                        if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
                                            f1051b0427 = 76;
                                            f1048b04270427 = 85;
                                        }
                                        TimeUnit timeUnit8 = TimeUnit.MILLISECONDS;
                                        if (timeUnit7.convert(jCurrentTimeMillis4, timeUnit8) >= 10 || m1154b041304130413041304130413(str, str2)) {
                                            break;
                                        }
                                        try {
                                            try {
                                                try {
                                                    Thread.class.getMethod(wjjjjj.m1426b043704370437("me]\\f", (char) 151, (char) 145, (char) 1), cls).invoke(null, Long.valueOf(timeUnit8.convert(2L, timeUnit7)));
                                                    jCurrentTimeMillis4 = System.currentTimeMillis() - this.f1072b0427;
                                                } catch (InvocationTargetException e6) {
                                                    throw e6.getCause();
                                                }
                                            } catch (InterruptedException unused5) {
                                                kkmkkk.mkmkkk.i(f1046b0411041104110411, "Interrupted while waiting for push token");
                                            }
                                        } catch (InterruptedException unused6) {
                                        }
                                    }
                                }
                                kmmkmk.m1774b041F041F041F041F041F().m1783b041F041F041F041F041F(str, tHMStatusCode6);
                                if (((f1051b0427 + m1167b0413041304130413()) * f1051b0427) % f1047b042704270427 != m1181b04130413()) {
                                    f1051b0427 = 54;
                                    iM1164b041304130413 = 81;
                                    f1048b04270427 = iM1164b041304130413;
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                tHMStatusCode = THMStatusCode.THM_Internal_Error;
                                kkmkkk.w(f1046b0411041104110411, "profile request failed", th);
                                dgddgg.m1248b044B044B044B044B044B();
                                if (this.f1054b0411041104110411.isCancelled()) {
                                    tHMStatusCode = THMStatusCode.THM_Interrupted_Error;
                                    Thread.interrupted();
                                }
                                this.f1055b04110411041104110411 = null;
                                m1156b04130413041304130413(new Profile().new Result(str, tHMStatusCode), endNotifier, gddddgVar);
                                if (kkxkxx.m1648b0413041304130413() && kkxkxx.m1685b04130413(this.f1068b041104110411) && !this.f1054b0411041104110411.m1900b041F041F041F() && tHMStatusCode == THMStatusCode.THM_OK) {
                                    long jCurrentTimeMillis5 = System.currentTimeMillis() - this.f1072b0427;
                                    while (true) {
                                        TimeUnit timeUnit9 = TimeUnit.SECONDS;
                                        TimeUnit timeUnit10 = TimeUnit.MILLISECONDS;
                                        if (timeUnit9.convert(jCurrentTimeMillis5, timeUnit10) >= 10) {
                                            break;
                                        }
                                        boolean zM1154b041304130413041304130413 = m1154b041304130413041304130413(str, str2);
                                        int i3 = f1051b0427;
                                        if (((f1050b04270427 + i3) * i3) % f1047b042704270427 != f1048b04270427) {
                                            f1051b0427 = m1164b041304130413();
                                            f1048b04270427 = 86;
                                        }
                                        if (zM1154b041304130413041304130413) {
                                            break;
                                        }
                                        try {
                                            try {
                                                Thread.class.getMethod(wjjjjj.m1426b043704370437("KC;:D", ',', (char) 250, (char) 2), cls).invoke(null, Long.valueOf(timeUnit10.convert(2L, timeUnit9)));
                                                jCurrentTimeMillis5 = System.currentTimeMillis() - this.f1072b0427;
                                            } catch (InvocationTargetException e7) {
                                                throw e7.getCause();
                                            }
                                        } catch (InterruptedException unused7) {
                                            kkmkkk.mkmkkk.i(f1046b0411041104110411, "Interrupted while waiting for push token");
                                        }
                                    }
                                }
                            }
                        } else {
                            throw new InterruptedException();
                        }
                    } else {
                        throw new InterruptedException();
                    }
                }
                InterruptedException interruptedException = new InterruptedException();
                int i4 = f1051b0427;
                if ((i4 * (f1050b04270427 + i4)) % f1047b042704270427 == 0) {
                    throw interruptedException;
                }
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 90;
                throw interruptedException;
            } catch (Throwable th2) {
                THMStatusCode tHMStatusCode7 = tHMStatusCode2;
                dgddgg.m1248b044B044B044B044B044B();
                if (this.f1054b0411041104110411.isCancelled()) {
                    tHMStatusCode7 = THMStatusCode.THM_Interrupted_Error;
                    Thread.interrupted();
                }
                THMStatusCode tHMStatusCode8 = tHMStatusCode7;
                this.f1055b04110411041104110411 = null;
                m1156b04130413041304130413(new Profile().new Result(str, tHMStatusCode8), endNotifier, gddddgVar);
                if (kkxkxx.m1648b0413041304130413() && kkxkxx.m1685b04130413(this.f1068b041104110411) && !this.f1054b0411041104110411.m1900b041F041F041F() && tHMStatusCode8 == THMStatusCode.THM_OK) {
                    long jCurrentTimeMillis6 = System.currentTimeMillis() - this.f1072b0427;
                    while (true) {
                        TimeUnit timeUnit11 = TimeUnit.SECONDS;
                        TimeUnit timeUnit12 = TimeUnit.MILLISECONDS;
                        if (timeUnit11.convert(jCurrentTimeMillis6, timeUnit12) >= 10 || m1154b041304130413041304130413(str, M1154b041304130413041304130413)) {
                            break;
                        }
                        try {
                            try {
                                try {
                                    Thread.class.getMethod(wjjjjj.m1426b043704370437("XPHGQ", '.', (char) 146, (char) 1), cls).invoke(null, Long.valueOf(timeUnit12.convert(2L, timeUnit11)));
                                    jCurrentTimeMillis6 = System.currentTimeMillis() - this.f1072b0427;
                                } catch (InvocationTargetException e8) {
                                    throw e8.getCause();
                                }
                            } catch (InterruptedException unused8) {
                                kkmkkk.mkmkkk.i(f1046b0411041104110411, "Interrupted while waiting for push token");
                            }
                        } catch (InterruptedException unused9) {
                        }
                    }
                }
                kmmkmk.m1774b041F041F041F041F041F().m1783b041F041F041F041F041F(str, tHMStatusCode8);
                throw th2;
            }
        } catch (dddddg e9) {
            e = e9;
            str2 = null;
        } catch (InterruptedException e10) {
            e = e10;
            str2 = null;
        } catch (Throwable th3) {
            th = th3;
            str2 = null;
        }
    }

    /* JADX INFO: renamed from: bГГ0413ГГ0413Г, reason: contains not printable characters */
    public static /* synthetic */ void m1177b04130413(dddgdg dddgdgVar, long j, long j2) {
        dddgdgVar.m1182b0413(j, j2);
        if (((m1164b041304130413() + f1050b04270427) * m1164b041304130413()) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = 99;
            f1048b04270427 = 48;
        }
    }

    /* JADX INFO: renamed from: bГГ0413ГГГ0413, reason: contains not printable characters */
    public static long m1178b04130413(long j, long j2, String str) throws Exception {
        if (j >= 0 && (j2 == 0 || j <= j2)) {
            return j;
        }
        String str2 = f1046b0411041104110411;
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
        kkmkkk.e(str2, "Invalid value for {}, {}", str, String.valueOf(j));
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
            f1051b0427 = 91;
            f1048b04270427 = 0;
        }
        throw new IllegalArgumentException("Invalid value for {" + str + "}");
    }

    /* JADX INFO: renamed from: bГГГ041304130413Г, reason: contains not printable characters */
    private kkkkxx m1179b041304130413(String str, boolean z, ProfilingOptions profilingOptions, mmkmmm mmkmmmVar) throws Exception {
        dgddgg dgddggVar = new dgddgg();
        gggggd gggggdVar = this.f1058b041104110411;
        if ((this.f1071b04270427.get() & kxxkkk.f2028b0433) != 0 && gggggdVar != null) {
            gggggdVar.attest(this.f1068b041104110411, mmkmmmVar.f2239b041704170417);
        }
        ggdgdg.dgdgdg scanData = getScanData(mmkmmmVar);
        dgddggVar.m1253b044B044B044B("ScanDataS finished", "sdf");
        m1166b04130413041304130413(mmkmmmVar, str, this.f1064b0411041104110411);
        this.f1054b0411041104110411.m1906b041F041F041F(true, (this.f1065b0411041104110411 || z) ? Long.valueOf(((long) (this.f1069b041104110411 > 0 ? this.f1069b041104110411 : this.f1052b04110411041104110411)) - kmmkmk.m1774b041F041F041F041F041F().m1779b041F041F041F041F041F()) : null);
        dgddggVar.m1253b044B044B044B("Scan packages finished", "spf");
        kkkkxx kkkkxxVar = new kkkkxx();
        if (profilingOptions.m1112b044D044D() != null) {
            int i = 0;
            for (String str2 : profilingOptions.m1112b044D044D()) {
                StringBuilder sb = new StringBuilder();
                sb.append("aca");
                int i2 = i + 1;
                sb.append(i);
                kkkkxxVar.m1438b042D042D(sb.toString(), str2, true);
                if (i2 < 5) {
                    i = i2;
                } else {
                    try {
                        throw null;
                    } catch (Exception unused) {
                        f1051b0427 = m1164b041304130413();
                        try {
                            throw null;
                        } catch (Exception unused2) {
                            f1051b0427 = m1164b041304130413();
                            int i3 = 2;
                            while (true) {
                                try {
                                    i3 /= 0;
                                } catch (Exception unused3) {
                                    f1051b0427 = 72;
                                }
                            }
                        }
                    }
                }
            }
        }
        String result = gggggdVar == null ? null : this.f1058b041104110411.getResult();
        String nonce = gggggdVar == null ? null : this.f1058b041104110411.getNonce();
        if (mkmmkm.m1925b042F042F042F(result) && mkmmkm.m1925b042F042F042F(nonce)) {
            if (((m1164b041304130413() + f1050b04270427) * m1164b041304130413()) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = 62;
                f1048b04270427 = 3;
            }
            kkkkxxVar.m1442b042D("snet", result, 5000);
            kkkkxxVar.m1440b042D("snetn", nonce);
        }
        ddgddg ddgddgVar = this.m_TDLocationManager;
        kkkkxx kkkkxxVarM1341b0413 = scanData.m1341b0413(mmkmmmVar, this.f1059b042704270427.f1581b04450445, str, ddgddgVar != null ? ddgddgVar.getLocation() : null, kkkkxxVar);
        dgddggVar.m1253b044B044B044B("Risk Body formed", "rbf");
        return kkkkxxVarM1341b0413;
    }

    /* JADX INFO: renamed from: bГГГ0413Г0413Г, reason: contains not printable characters */
    public static /* synthetic */ boolean m1180b04130413(dddgdg dddgdgVar) {
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = 64;
            f1048b04270427 = m1164b041304130413();
        }
        boolean z = dddgdgVar.f1073b0427;
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 32;
        }
        return z;
    }

    /* JADX INFO: renamed from: bГГГГ04130413Г, reason: contains not printable characters */
    public static int m1181b04130413() {
        return 0;
    }

    /* JADX INFO: renamed from: bГГГГГГ0413, reason: contains not printable characters */
    private void m1182b0413(long j, long j2) {
        this.f1071b04270427.set(((~j) & this.f1066b041104110411.f1266b04360436) | j2);
    }

    /* JADX INFO: renamed from: b04130413ГГ04130413Г, reason: contains not printable characters */
    public synchronized void m1183b0413041304130413() {
        try {
            String str = f1046b0411041104110411;
            kkmkkk.i(str, "cancel()");
            if (!this.f1054b0411041104110411.m1908b041F041F041F()) {
                kkmkkk.w(str, "Cancel already happened");
                return;
            }
            boolean zM1899b041F041F041F041F = this.f1054b0411041104110411.m1899b041F041F041F041F();
            if (zM1899b041F041F041F041F) {
                kkmkkk.i(str, "Cancelling package scan");
            }
            try {
                boolean zM1900b041F041F041F = this.f1054b0411041104110411.m1900b041F041F041F();
                if (zM1899b041F041F041F041F || zM1900b041F041F041F) {
                    kkmkkk.i(str, "cancelling any outstanding JNI calls");
                    kmmkkk.m1726b041D041D041D041D().m1741b041D041D041D();
                }
                if (zM1900b041F041F041F) {
                    kkmkkk.i(str, "cancelling active profiling request");
                    this.f1064b0411041104110411.m1555b0419041904190419();
                    Thread thread = this.f1067b0411041104110411;
                    int i = f1051b0427;
                    if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
                        f1051b0427 = m1164b041304130413();
                        f1048b04270427 = 81;
                    }
                    if (thread != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("sending interrupt to profile thread TID: ");
                        sb.append(thread.getId());
                        kkmkkk.i(str, sb.toString());
                        thread.interrupt();
                    }
                    Thread thread2 = this.f1055b04110411041104110411;
                    if (thread2 != null) {
                        thread2.interrupt();
                    }
                    this.f1064b0411041104110411 = new kkmmkk();
                    if (thread != null && thread.isAlive()) {
                        kkmkkk.i(str, "waiting for profile thread to complete");
                        kkmmkk.m1550b041F(thread, false, this.f1052b04110411041104110411);
                    }
                }
                if (zM1899b041F041F041F041F) {
                    kkmkkk.i(str, "Waiting for package scan");
                    this.f1054b0411041104110411.m1906b041F041F041F(false, null);
                }
                if (zM1899b041F041F041F041F || zM1900b041F041F041F) {
                    kkmkkk.i(str, "Waiting for any outstanding JNI calls");
                    kmmkkk.m1726b041D041D041D041D().m1734b04190419();
                }
                ggdgdg ggdgdgVar = this.f1066b041104110411;
                if (ggdgdgVar != null) {
                    ggdgdgVar.f1264b043604360436.m1596b043D043D();
                }
                if (((m1164b041304130413() + f1050b04270427) * m1164b041304130413()) % f1047b042704270427 != f1048b04270427) {
                    f1051b0427 = 22;
                    f1048b04270427 = m1164b041304130413();
                }
                this.f1054b0411041104110411.m1902b041F041F();
                kkmkkk.i(str, "Cancelled");
            } catch (Exception e) {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b0413Г0413041304130413Г, reason: contains not printable characters */
    public THMStatusCode m1184b04130413041304130413(boolean z, xkkkxx xkkkxxVar, kkmmkk kkmmkkVar) throws Exception {
        THMStatusCode tHMStatusCodeM1553b04190419041904190419 = THMStatusCode.THM_NotYet;
        int i = 0;
        while (i < this.f1057b0411041104110411) {
            if (this.f1054b0411041104110411.isCancelled() || Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            if (kkmmkkVar.m1551b0419041904190419(xkkkxxVar) == null) {
                tHMStatusCodeM1553b04190419041904190419 = THMStatusCode.THM_Connection_Error;
                break;
            }
            tHMStatusCodeM1553b04190419041904190419 = kkmmkkVar.m1553b04190419041904190419(z, this.f1054b0411041104110411, this.f1052b04110411041104110411);
            THMStatusCode tHMStatusCode = THMStatusCode.THM_OK;
            int i2 = f1051b0427;
            if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 33;
            }
            if (tHMStatusCodeM1553b04190419041904190419 == tHMStatusCode || tHMStatusCodeM1553b04190419041904190419 == THMStatusCode.THM_Certificate_Mismatch || tHMStatusCodeM1553b04190419041904190419 == THMStatusCode.THM_HostVerification_Error) {
                break;
            }
            String str = f1046b0411041104110411;
            kkmkkk.e(str, "Failed connection: " + xkkkxxVar.f2318b044C044C044C + ", status: " + tHMStatusCodeM1553b04190419041904190419.toString());
            if (this.f1069b041104110411 > 0) {
                long jM1779b041F041F041F041F041F = kmmkmk.m1774b041F041F041F041F041F().m1779b041F041F041F041F041F();
                if (jM1779b041F041F041F041F041F > this.f1069b041104110411) {
                    kkmkkk.e(str, "Failed connection: " + xkkkxxVar.f2318b044C044C044C + ", profiling timeout: time elapsed[" + jM1779b041F041F041F041F041F + "], timeout[" + this.f1069b041104110411 + "]");
                    tHMStatusCodeM1553b04190419041904190419 = THMStatusCode.THM_ProfileTimeout_Error;
                    break;
                }
            }
            if (!z) {
                kkmmkkVar.m1554b0419041904190419();
            }
            i++;
            int i3 = f1051b0427;
            if (((f1050b04270427 + i3) * i3) % f1047b042704270427 != m1181b04130413()) {
                f1051b0427 = 55;
                f1048b04270427 = 94;
            }
        }
        if (!z) {
            kkmmkkVar.m1554b0419041904190419();
        }
        return tHMStatusCodeM1553b04190419041904190419;
    }

    /* JADX INFO: renamed from: b0413Г04130413Г0413Г, reason: contains not printable characters */
    public kmmmkk m1185b0413041304130413(String str, Map<String, String> map, String str2, kkmmkk kkmmkkVar) {
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 56;
        }
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % m1155b04130413041304130413() != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 19;
        }
        return kkmmkkVar.m1551b0419041904190419(new xkkkxx(this.f1056b0411041104110411, xkkkxx.kxkkxx.GET_CONSUME, str, new kkkkxx(), map, this.f1054b0411041104110411));
    }

    /* JADX INFO: renamed from: b0413Г0413Г04130413Г, reason: contains not printable characters */
    public THMStatusCode m1186b0413041304130413(String str, kkkkxx kkkkxxVar, kkmmkk kkmmkkVar) throws Throwable {
        Map<String, String> mapM1530b043D043D = kkmkkm.m1530b043D043D(this.f1066b041104110411, null);
        xkkkxx xkkkxxVar = new xkkkxx(this.f1056b0411041104110411, xkkkxx.kxkkxx.POST_CONSUME, this.f1059b042704270427.m1533b043D043D043D(str, "clear.png"), kkkkxxVar, mapM1530b043D043D, this.f1054b0411041104110411);
        int i = f1051b0427;
        int i2 = f1050b04270427;
        int i3 = f1047b042704270427;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f1048b04270427;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 2;
            }
            f1051b0427 = 87;
            f1048b04270427 = 49;
        }
        return m1184b04130413041304130413(true, xkkkxxVar, kkmmkkVar);
    }

    /* JADX INFO: renamed from: b0413ГГ041304130413Г, reason: contains not printable characters */
    public ddgggg m1187b0413041304130413(List<String> list, List<String> list2) {
        String str = f1046b0411041104110411;
        kkmkkk.mkmkkk.d(str, "certificate hashes to pin = " + list);
        kkmkkk.mkmkkk.d(str, "public key hashes to pin = " + list2);
        kxxxxx kxxxxxVar = new kxxxxx(list, list2);
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
            f1051b0427 = 80;
            f1048b04270427 = 51;
        }
        kxxxxxVar.init(this.f1052b04110411041104110411, true, true);
        return kxxxxxVar;
    }

    /* JADX INFO: renamed from: b044Bы044Bы044B044B044B */
    public abstract xxxkkk mo1141b044B044B044B044B044B(kkxkxx.kkkxxx kkkxxxVar);

    /* JADX INFO: renamed from: b044Bыыы044B044B044B */
    public abstract void mo1143b044B044B044B044B(kkxkxx.kkkxxx kkkxxxVar);

    /* JADX INFO: renamed from: bГ04130413Г04130413Г, reason: contains not printable characters */
    public mmkmmm m1188b0413041304130413(String str, kkmmkk kkmmkkVar) throws Exception {
        String strM1532b043D043D043D043D = this.f1059b042704270427.m1532b043D043D043D043D();
        dgddgg dgddggVar = new dgddgg();
        int i = f1051b0427;
        if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 69;
        }
        xxxxkx xxxxkxVar = new xxxxkx(this.f1056b0411041104110411, strM1532b043D043D043D043D, this.f1059b042704270427.m1534b043D043D043D(str), kkmkkm.m1526b043D043D043D(this.f1066b041104110411, null), this.f1054b0411041104110411);
        int i2 = f1051b0427;
        if ((i2 * (m1167b0413041304130413() + i2)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
        THMStatusCode tHMStatusCodeM1184b04130413041304130413 = m1184b04130413041304130413(false, xxxxkxVar, kkmmkkVar);
        dgddggVar.m1253b044B044B044B("Wait for configure request finished", "wfcrf");
        if (tHMStatusCodeM1184b04130413041304130413 == THMStatusCode.THM_OK) {
            mmkmmm mmkmmmVar = xxxxkxVar.m_config;
            if (mmkmmmVar != null) {
                return mmkmmmVar;
            }
            kkmkkk.e(f1046b0411041104110411, "Failed to get config, bailing out");
            throw new dddddg(THMStatusCode.THM_ConfigurationError);
        }
        kkmkkk.e(f1046b0411041104110411, "ConfigStatus is wrong: " + tHMStatusCodeM1184b04130413041304130413.toString());
        throw new dddddg(tHMStatusCodeM1184b04130413041304130413);
    }

    /* JADX INFO: renamed from: bы044B044B044Bы044B044B */
    public boolean mo1144b044B044B044B044B044B(int i, boolean z, dgdddg dgdddgVar) {
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % m1155b04130413041304130413() != 0) {
            f1051b0427 = 93;
            f1048b04270427 = 21;
        }
        int i3 = f1051b0427;
        if (((f1050b04270427 + i3) * i3) % f1047b042704270427 != m1181b04130413()) {
            f1051b0427 = 89;
            f1048b04270427 = m1164b041304130413();
        }
        return false;
    }

    /* JADX INFO: renamed from: bы044Bыы044B044B044B */
    public abstract ddgggg mo1145b044B044B044B044B(Config config);

    /* JADX INFO: renamed from: bыы044Bы044B044B044B */
    public abstract void mo1146b044B044B044B044B(Config config) throws IllegalStateException, IllegalArgumentException;

    public boolean doPackageScan() {
        int i = f1051b0427;
        int i2 = f1050b04270427;
        int i3 = f1047b042704270427;
        int i4 = ((i + i2) * i) % i3;
        if (((i2 + i) * i) % i3 != f1048b04270427) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
        if (i4 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 84;
        }
        return mo1144b044B044B044B044B044B(0, true, dgdddg.doPackageScan);
    }

    public boolean doPackageScan(int i, TimeUnit timeUnit) {
        int millis = (int) timeUnit.toMillis(i);
        if (millis == 0 && i != 0) {
            millis = 1;
        }
        return mo1144b044B044B044B044B044B(millis, true, dgdddg.doPackageScan);
    }

    public Profile.Handle doProfileRequest(EndNotifier endNotifier) {
        ProfilingOptions profilingOptions = new ProfilingOptions();
        int i = f1051b0427;
        int i2 = f1050b04270427;
        int i3 = (i + i2) * i;
        int i4 = f1047b042704270427;
        if ((i * (i2 + i)) % i4 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 12;
        }
        if (i3 % i4 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 6;
        }
        return doProfileRequest(profilingOptions, endNotifier);
    }

    public Profile.Handle doProfileRequest(final ProfilingOptions profilingOptions, final EndNotifier endNotifier) throws Exception {
        String str;
        kmmkmk.m1774b041F041F041F041F041F().m1782b044D();
        final String strM1938b042F042F042F = mkmmkm.m1925b042F042F042F(profilingOptions.m1113b044D()) ? mkmmkm.m1938b042F042F042F(profilingOptions.m1113b044D()) : mkmmkm.m1916b042F042F042F042F();
        if (!this.f1054b0411041104110411.m1910b041F041F()) {
            return m1171b041304130413(new Profile().new Result(strM1938b042F042F042F, THMStatusCode.THM_Internal_Error), endNotifier, new gddddg(strM1938b042F042F042F));
        }
        if (!this.f1054b0411041104110411.m1895b041F041F041F041F041F()) {
            return m1171b041304130413(new Profile().new Result(strM1938b042F042F042F, THMStatusCode.THM_NotYet), endNotifier, new gddddg(strM1938b042F042F042F));
        }
        if ((this.f1071b04270427.get() & kxxkkk.f2026b0433) == 0 && !m1158b04130413041304130413()) {
            this.f1054b0411041104110411.m1898b041F041F041F();
            return m1171b041304130413(new Profile().new Result(strM1938b042F042F042F, THMStatusCode.THM_Blocked), endNotifier, new gddddg(strM1938b042F042F042F));
        }
        if (m1169b0413041304130413()) {
            this.f1054b0411041104110411.m1898b041F041F041F();
            return m1171b041304130413(new Profile().new Result(strM1938b042F042F042F, THMStatusCode.THM_In_Quiet_Period), endNotifier, new gddddg(strM1938b042F042F042F));
        }
        if (endNotifier == null) {
            this.f1054b0411041104110411.m1898b041F041F041F();
            return m1171b041304130413(new Profile().new Result(strM1938b042F042F042F, THMStatusCode.THM_EndNotifier_NotFound), null, new gddddg(strM1938b042F042F042F));
        }
        kkmkkk.m1508b041D041D041D041D();
        String str2 = f1046b0411041104110411;
        StringBuilder sb = new StringBuilder();
        sb.append("starting profile request using - 5.4-73 options ");
        sb.append(this.f1071b04270427.get());
        sb.append(" connectionTimeout ");
        sb.append(this.f1052b04110411041104110411);
        sb.append("ms tryingCount ");
        sb.append(this.f1057b0411041104110411);
        sb.append("ms profileTimeout ");
        sb.append(this.f1069b041104110411);
        sb.append("ms fp ");
        kkmkkm kkmkkmVar = this.f1059b042704270427;
        if (kkmkkmVar != null) {
            int i = f1051b0427;
            if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = 45;
                f1048b04270427 = 1;
            }
            str = kkmkkmVar.f1579b044504450445;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(" java.vm.version ");
        sb.append(System.getProperty("java.vm.version"));
        kkmkkk.i(str2, sb.toString());
        final gddddg gddddgVar = new gddddg(strM1938b042F042F042F);
        this.f1064b0411041104110411.m1555b0419041904190419();
        ddgddg ddgddgVar = this.m_TDLocationManager;
        if (ddgddgVar != null) {
            ddgddgVar.setLocation(profilingOptions.m1111b044D044D044D());
        }
        Thread thread = new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.dddgdg.2

            /* JADX INFO: renamed from: b0427ЧЧ04270427Ч, reason: contains not printable characters */
            public static int f1081b042704270427 = 2;

            /* JADX INFO: renamed from: bЧ0427Ч04270427Ч, reason: contains not printable characters */
            public static int f1082b042704270427 = 1;

            /* JADX INFO: renamed from: bЧЧЧ04270427Ч, reason: contains not printable characters */
            public static int f1083b04270427 = 23;

            /* JADX INFO: renamed from: b04130413ГГ0413ГГ, reason: contains not printable characters */
            public static int m1190b041304130413() {
                return 1;
            }

            /* JADX INFO: renamed from: bГГ0413Г0413ГГ, reason: contains not printable characters */
            public static int m1191b04130413() {
                return 64;
            }

            @Override // java.lang.Runnable
            public void run() throws Exception {
                int i2 = f1083b04270427;
                if ((i2 * (m1190b041304130413() + i2)) % f1081b042704270427 != 0) {
                    f1083b04270427 = m1191b04130413();
                    f1081b042704270427 = 73;
                }
                dddgdg dddgdgVar = dddgdg.this;
                String str3 = strM1938b042F042F042F;
                int i3 = f1083b04270427;
                if ((i3 * (f1082b042704270427 + i3)) % f1081b042704270427 != 0) {
                    f1083b04270427 = m1191b04130413();
                    f1082b042704270427 = m1191b04130413();
                }
                dddgdgVar.m1176b041304130413(str3, profilingOptions, endNotifier, gddddgVar);
            }
        });
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
        this.f1067b0411041104110411 = thread;
        try {
            Thread.class.getMethod(wjjjjj.m1425b043704370437("((\u0014$%", 'K', (char) 2), null).invoke(thread, null);
            return gddddgVar;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public Profile.Handle doProfileRequest(String str, EndNotifier endNotifier) throws Exception {
        Profile.Handle handleDoProfileRequest = doProfileRequest(new ProfilingOptions().setSessionID(str), endNotifier);
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 34;
        }
        return handleDoProfileRequest;
    }

    public ggdgdg.dgdgdg getScanData(mmkmmm mmkmmmVar) throws Throwable {
        gdgggd gdgggdVar = (gdgggd) this.f1055b04110411041104110411;
        if (gdgggdVar != null) {
            gdgggdVar.join(this.f1069b041104110411);
            if (gdgggdVar.getState() != Thread.State.TERMINATED) {
                kkmkkk.e(f1046b0411041104110411, "ScanData hasn't completed before the timeout expired, aborting");
                gdgggdVar.interrupt();
                throw new dddddg(THMStatusCode.THM_ProfileTimeout_Error);
            }
            if (((dggggd) gdgggdVar.m_runnable).m1198b0413041304130413()) {
                throw new InterruptedException();
            }
        }
        this.f1061b04270427.lock();
        ggdgdg.dgdgdg dgdgdgVarM1330b04130413 = this.f1066b041104110411.m1330b04130413();
        this.f1061b04270427.unlock();
        if (m1165b04130413(mmkmmmVar)) {
            long j = mmkmmmVar.f2250b0417 & kxxkkk.f2030b0433;
            long j2 = mmkmmmVar.f2237b04170417;
            int i = f1051b0427;
            if (((f1050b04270427 + i) * i) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = 4;
                f1048b04270427 = m1164b041304130413();
                int i2 = f1051b0427;
                if ((i2 * (m1167b0413041304130413() + i2)) % f1047b042704270427 != 0) {
                    f1051b0427 = 38;
                    f1048b04270427 = 88;
                }
            }
            m1182b0413(j, kxxkkk.f2030b0433 & j2);
        }
        this.f1060b04270427 = mmkmmmVar.f2241b04170417;
        dgddgg.m1252b044B044B044B044B(mmkmmmVar.f2246b04170417);
        if ((this.f1071b04270427.get() & kxxkkk.f2015b0433043304330433) != 0) {
            dgdggd.m1259b0413041304130413(this.f1068b041104110411, this.f1071b04270427.get() & kxxkkk.f2015b0433043304330433);
            dgdggd.m1255b04130413041304130413(this.f1071b04270427.get() & kxxkkk.f2015b0433043304330433, mmkmmmVar.f2235b041704170417, mmkmmmVar.f2248b04170417, mmkmmmVar.f2238b041704170417, mmkmmmVar.f2243b041704170417);
        }
        return dgdgdgVarM1330b04130413;
    }

    public void init(final Config config) throws Exception {
        final kkxkxx.kkkxxx kkkxxxVarM1081b0435043504350435 = config.m1081b0435043504350435();
        if (kkkxxxVarM1081b0435043504350435 == null) {
            throw new IllegalArgumentException("Failed to init: Invalid Context");
        }
        kkmkkk.setSuppressNonFatalLog(0 == (config.m1085b0435043504350435() & kxxkkk.f2024b04330433));
        if (!this.f1054b0411041104110411.m1903b041F041F041F041F()) {
            kkmkkk.i(f1046b0411041104110411, "Already init'd");
            return;
        }
        xkxkkx.m2059b042804280428();
        try {
            mo1146b044B044B044B044B(config);
            if (!kkmkkm.m1525b043D043D043D(config.m1093b0435043504350435())) {
                this.f1054b0411041104110411.m1907b041F041F(false);
                throw new IllegalArgumentException("Failed to init: Invalid format for org id");
            }
            if (kkmkkm.m1528b043D043D043D(config.m1078b04350435043504350435())) {
                this.f1054b0411041104110411.m1907b041F041F(false);
                throw new IllegalArgumentException("Failed to init: Invalid format for fingerprint server");
            }
            this.f1059b042704270427 = new kkmkkm(config.m1078b04350435043504350435(), config.m1093b0435043504350435(), config.m1101b04350435());
            m1173b04130413(config.m1087b043504350435(), false);
            m1173b04130413(config.m1083b04350435043504350435(), true);
            String str = f1046b0411041104110411;
            kkmkkk.i(str, "Creating HTTP Client");
            this.f1056b0411041104110411 = mo1145b044B044B044B044B(config);
            if (this.f1056b0411041104110411 == null) {
                this.f1054b0411041104110411.m1907b041F041F(false);
                kkmkkk.e(str, "Failed to instantiate Okhttp client, is the right version linked? Please consider either using another version or disabling Okhttpby adding .setDisableOKHTTP(true) to Config object.");
                throw new IllegalStateException("Failed to init: failed to instantiate OkHttp");
            }
            kkmkkk.i(str, "Starting init()");
            this.f1062b0427 = true;
            final ddgddg ddgddgVar = this.m_TDLocationManager;
            if (ddgddgVar != null) {
                ddgddgVar.pause();
            }
            this.f1068b041104110411 = kkkxxxVarM1081b0435043504350435;
            this.f1052b04110411041104110411 = m1161b041304130413(config.m1095b043504350435(), Reader.READ_DONE, "connectionTimeout");
            this.f1069b041104110411 = m1161b041304130413(config.m1086b0435043504350435(), Reader.READ_DONE, "profileTimeout");
            if (this.f1069b041104110411 > 0 && this.f1052b04110411041104110411 > this.f1069b041104110411) {
                this.f1052b04110411041104110411 = this.f1069b041104110411;
            }
            this.f1057b0411041104110411 = m1161b041304130413(config.m1080b04350435043504350435(), Reader.READ_DONE, "retryCount") + 1;
            int i = f1051b0427;
            if (((f1050b04270427 + i) * i) % m1155b04130413041304130413() != f1048b04270427) {
                f1051b0427 = m1164b041304130413();
                f1048b04270427 = 28;
            }
            String strM1704b042D042D = kkkxxxVarM1081b0435043504350435.m1704b042D042D();
            int i2 = f1051b0427;
            if (((f1050b04270427 + i2) * i2) % f1047b042704270427 != f1048b04270427) {
                f1051b0427 = 72;
                f1048b04270427 = m1164b041304130413();
            }
            this.f1053b04110411041104110411 = strM1704b042D042D + "TDM" + config.m1093b0435043504350435();
            this.f1071b04270427.set(config.m1085b0435043504350435());
            try {
                Thread.class.getMethod(wjjjjj.m1425b043704370437("\u0018\u0018\u0004\u0014\u0015", '[', (char) 2), null).invoke(new Thread(new Runnable() { // from class: com.threatmetrix.TrustDefender.dddgdg.1

                    /* JADX INFO: renamed from: b0427ЧЧЧ0427Ч, reason: contains not printable characters */
                    public static int f1074b04270427 = 1;

                    /* JADX INFO: renamed from: bЧ0427ЧЧ0427Ч, reason: contains not printable characters */
                    public static int f1075b04270427 = 2;

                    /* JADX INFO: renamed from: bЧЧЧЧ0427Ч, reason: contains not printable characters */
                    public static int f1076b0427 = 37;

                    /* JADX INFO: renamed from: bГ0413ГГ0413ГГ, reason: contains not printable characters */
                    public static int m1189b04130413() {
                        return 72;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Exception {
                        String str2;
                        char c;
                        Class cls = Character.TYPE;
                        try {
                            dgddgg dgddggVar = new dgddgg();
                            try {
                                kkmkkk.i(dddgdg.m1172b04130413(), (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0014Ϳ_bapͺ\u0379\u0378X[Ziͳ", (char) 168, '%', (char) 2), String.class, cls, cls).invoke(null, "\u000f926.e8029`)-'1[...\u001e\u001d", (char) 180, (char) 2));
                                ddgddg ddgddgVar2 = ddgddgVar;
                                if (ddgddgVar2 != null) {
                                    ddgddgVar2.config(config);
                                }
                                kmmkkk kmmkkkVarM1726b041D041D041D041D = kmmkkk.m1726b041D041D041D041D();
                                int i3 = f1076b0427;
                                if ((i3 * (f1074b04270427 + i3)) % f1075b04270427 != 0) {
                                    f1076b0427 = 81;
                                    f1074b04270427 = 40;
                                    int iM1189b04130413 = m1189b04130413();
                                    if ((iM1189b04130413 * (f1074b04270427 + iM1189b04130413)) % f1075b04270427 != 0) {
                                        f1076b0427 = 87;
                                        f1074b04270427 = m1189b04130413();
                                    }
                                }
                                kmmkkkVarM1726b041D041D041D041D.m1758b041D041D041D041D(kkkxxxVarM1081b0435043504350435, kkmkkk.m1508b041D041D041D041D(), kkmkkk.m1518b041D041D());
                                String strM1172b04130413 = dddgdg.m1172b04130413();
                                StringBuilder sb = new StringBuilder();
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0006ϰQTSbϫϪϩJML[Ϥ", '.', (char) 5), String.class, cls, cls).invoke(null, "Qeyo}m)vtn\u0001H/", (char) 1, (char) 4));
                                    if (kmmkkk.m1726b041D041D041D041D().m1761b041D041D041D041D()) {
                                        try {
                                            str2 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("kϘ;@ARϝϞϟBGHYϤ", 'H', (char) 190, (char) 0), String.class, cls, cls).invoke(null, "\u0006\u001a\u0004\u000b\r\u0001\u0001\n\u0002", '[', (char) 2);
                                        } catch (InvocationTargetException e) {
                                            throw e.getCause();
                                        }
                                    } else {
                                        try {
                                            str2 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("{ϦGJIXϡϠϟ@CBQϚ", '3', (char) 5), String.class, cls, cls).invoke(null, "*\"\u0014(\u0012\u0019\u001b\u000f\u000f\u0018\u0010", 'K', (char) 2);
                                        } catch (InvocationTargetException e2) {
                                            throw e2.getCause();
                                        }
                                    }
                                    sb.append(str2);
                                    kkmkkk.w(strM1172b04130413, sb.toString());
                                    ggdgdg ggdgdgVar = new ggdgdg(config.m1081b0435043504350435(), "", config.m1085b0435043504350435(), dddgdg.this.f1071b04270427, config.m1094b0435043504350435(), dddgdg.this.mo1141b044B044B044B044B044B(kkkxxxVarM1081b0435043504350435));
                                    dddgdg dddgdgVar = dddgdg.this;
                                    dddgdgVar.f1066b041104110411 = ggdgdgVar;
                                    kkmmmm kkmmmmVarM1174b0413041304130413 = dddgdgVar.m1174b0413041304130413();
                                    if (kkmmmmVarM1174b0413041304130413 != null) {
                                        String strM1172b04130414 = dddgdg.m1172b04130413();
                                        StringBuilder sb2 = new StringBuilder();
                                        try {
                                            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("sלםDIJ[עףJOPaר", (char) 188, (char) 210, (char) 3), String.class, cls, cls, cls).invoke(null, "9GFAM<@8oB/C1/i88;/426ah", ',', (char) 250, (char) 2));
                                            sb2.append(kkmmmmVarM1174b0413041304130413.m1619b042F042F042F042F042F());
                                            c = 3;
                                            try {
                                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("jϕ698GϐϏώ/21@ω", (char) 30, 'Y', (char) 2), String.class, cls, cls).invoke(null, "iwg", (char) 145, (char) 3));
                                                sb2.append(kkmmmmVarM1174b0413041304130413.m1624b042F042F042F042F());
                                                try {
                                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("EЯЮ\u0010\u0013\u0012!ЩШ\n\r\f\u001bУ", (char) 29, (char) 2), String.class, cls, cls, cls).invoke(null, "ZR($U", (char) 207, (char) 31, (char) 0));
                                                    sb2.append(dddgdg.this.f1071b04270427.get());
                                                    kkmkkk.i(strM1172b04130414, sb2.toString());
                                                    dddgdg.m1177b04130413(dddgdg.this, kkmmmmVarM1174b0413041304130413.m1624b042F042F042F042F(), kkmmmmVarM1174b0413041304130413.m1619b042F042F042F042F042F());
                                                    try {
                                                        kkmkkk.mkmkkk.d(dddgdg.m1172b04130413(), (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Bҭ\u0012\u0017\u0018)ҲҳҴ\u0019\u001e\u001f0ҹ", (char) 178, 'S', (char) 0), String.class, cls, cls).invoke(null, "!JP|OTIFV\u0003TJXPWM\nQ^\\[\u000fcRhXX\u0015fi]__makads!}\u0001", (char) 216, (char) 0), Integer.valueOf(kkmmmmVarM1174b0413041304130413.m1621b042F042F042F042F042F()));
                                                        dddgdg.m1162b041304130413(dddgdg.this, kkmmmmVarM1174b0413041304130413);
                                                        dddgdg.m1168b041304130413(dddgdg.this, kkmmmmVarM1174b0413041304130413.m1621b042F042F042F042F042F());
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
                                    } else {
                                        c = 3;
                                    }
                                    if ((dddgdg.this.f1071b04270427.get() & kxxkkk.f2026b0433) == 0) {
                                        dddgdg.this.mo1143b044B044B044B044B(kkkxxxVarM1081b0435043504350435);
                                    }
                                    ggdddg ggdddgVarM1157b0413041304130413 = dddgdg.m1157b0413041304130413(dddgdg.this);
                                    if ((dddgdg.this.f1071b04270427.get() & kxxkkk.f2005b0433) != 0 && ggdddgVarM1157b0413041304130413 != null) {
                                        dddgdg.m1163b041304130413(dddgdg.this, ggdddgVarM1157b0413041304130413.bindToGooglePlayService(kkkxxxVarM1081b0435043504350435));
                                    }
                                    dddgdg.this.f1056b0411041104110411.m_userAgent = ggdgdgVar.m1331b0413();
                                    try {
                                        try {
                                            dgddggVar.m1253b044B044B044B((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("`Ӌӌ167HӑӒ7<=Nӗ", (char) 4, 'y', c), String.class, cls, cls, cls).invoke(null, "a^lLiZf4YV^c", (char) 151, (char) 145, (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("-̙̘wzy\t̓̒qts\u0003̍", (char) 140, (char) 167, (char) 2), String.class, cls, cls, cls).invoke(null, "LYD", '.', (char) 146, (char) 1));
                                            try {
                                                kkmkkk.i(dddgdg.m1172b04130413(), (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("h˕˔365Dˏˎ-0/>ˉ", (char) 141, (char) 234, (char) 2), String.class, cls, cls, cls).invoke(null, "y\u0005\u0004~Mo\u0018\u0014\u000f\u0017\u001cF\t\u0017\t\u0004\u0016\u0006\u0004>~\u000b\u007f:\u000f\f|\t5uzw\u007f\u0005/\u0002r\u0001", (char) 168, '%', (char) 2));
                                                mkmmkm.m1941b042F(null);
                                                dddgdg.this.mo1144b044B044B044B044B044B(0, false, dgdddg.init);
                                                dddgdg.this.f1054b0411041104110411.m1907b041F041F(true);
                                                try {
                                                    kkmkkk.i(dddgdg.m1172b04130413(), (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u001e҉Ҋnst\u0006ҏҐtyz\fҕ", 'T', (char) 25, (char) 0), String.class, cls, cls, cls).invoke(null, "rxt\u0001-q~}\u0002~x\tzz7\f\u000f}~\u0002\u0011\u0012\u0006\u0016\u000e\u000f\u001d", 'H', (char) 190, (char) 0));
                                                } catch (InvocationTargetException e7) {
                                                    throw e7.getCause();
                                                }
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
                        } catch (Throwable th) {
                            dddgdg.this.f1054b0411041104110411.m1907b041F041F(false);
                            String strM1172b04130415 = dddgdg.m1172b04130413();
                            StringBuilder sb3 = new StringBuilder();
                            try {
                                sb3.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("{եKPQbժիլRWXiձ", ']', (char) 4), String.class, cls, cls).invoke(null, "^\u0011z{\u0006\t|\u0002\u007f0x|-uys}", '3', (char) 5));
                                sb3.append(th.toString());
                                kkmkkk.i(strM1172b04130415, sb3.toString());
                            } catch (InvocationTargetException e13) {
                                throw e13.getCause();
                            } catch (Exception e14) {
                                throw e14;
                            }
                        }
                    }
                }), null);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (RuntimeException e2) {
            if ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) {
                this.f1054b0411041104110411.m1907b041F041F(false);
            }
            throw e2;
        }
    }

    public void pauseLocationServices(boolean z) {
        ddgddg ddgddgVar = this.m_TDLocationManager;
        int i = f1051b0427;
        if ((i * (f1050b04270427 + i)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = 29;
        }
        if (ddgddgVar == null) {
            return;
        }
        if (z) {
            ddgddgVar.pause();
            return;
        }
        ddgddgVar.resume();
        int i2 = f1051b0427;
        if ((i2 * (f1050b04270427 + i2)) % f1047b042704270427 != 0) {
            f1051b0427 = m1164b041304130413();
            f1048b04270427 = m1164b041304130413();
        }
    }
}
