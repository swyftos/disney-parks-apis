package com.threatmetrix.TrustDefender;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.HandlerThread;
import android.os.Looper;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import com.threatmetrix.TrustDefender.xxxxkk.kkxxxk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class dddggg implements dddgdg.ddgddg {

    /* JADX INFO: renamed from: b04120412В0412В0412, reason: contains not printable characters */
    public static int f1156b0412041204120412 = 0;

    /* JADX INFO: renamed from: b0412В041204120412В, reason: contains not printable characters */
    private static final String f1157b0412041204120412 = kkmkkk.m6355b041D041D041D(dddggg.class);

    /* JADX INFO: renamed from: b0412В04120412В0412, reason: contains not printable characters */
    public static int f1158b0412041204120412 = 2;

    /* JADX INFO: renamed from: bВ041204120412В0412, reason: contains not printable characters */
    public static int f1159b0412041204120412 = 49;

    /* JADX INFO: renamed from: bВВ04120412В0412, reason: contains not printable characters */
    public static int f1160b041204120412 = 1;

    /* JADX INFO: renamed from: b04120412041204120412В, reason: contains not printable characters */
    private long f1161b04120412041204120412;

    /* JADX INFO: renamed from: b041204120412ВВ0412, reason: contains not printable characters */
    private gddggg f1162b0412041204120412;

    /* JADX INFO: renamed from: b0412В0412ВВ0412, reason: contains not printable characters */
    private ggdgdg.GenericLocation f1164b041204120412;

    /* JADX INFO: renamed from: bВ0412041204120412В, reason: contains not printable characters */
    private int f1167b0412041204120412;

    /* JADX INFO: renamed from: bВ04120412ВВ0412, reason: contains not printable characters */
    private LocationManager f1168b041204120412;

    /* JADX INFO: renamed from: bВ0412В0412В0412, reason: contains not printable characters */
    private final HandlerThread f1169b041204120412;

    /* JADX INFO: renamed from: bВВ0412ВВ0412, reason: contains not printable characters */
    private Context f1171b04120412;

    /* JADX INFO: renamed from: bВВВ0412В0412, reason: contains not printable characters */
    private mkmmmm f1172b04120412;

    /* JADX INFO: renamed from: bВВВВВ0412, reason: contains not printable characters */
    private long f1173b0412;

    /* JADX INFO: renamed from: b0412ВВВВ0412, reason: contains not printable characters */
    private boolean f1166b04120412 = false;

    /* JADX INFO: renamed from: bВ0412ВВВ0412, reason: contains not printable characters */
    private boolean f1170b04120412 = false;

    /* JADX INFO: renamed from: b04120412ВВВ0412, reason: contains not printable characters */
    private boolean f1163b041204120412 = false;

    /* JADX INFO: renamed from: b0412ВВ0412В0412, reason: contains not printable characters */
    private gggdgg f1165b041204120412 = gggdgg.NONE;

    public class dggdgg extends BroadcastReceiver {

        /* JADX INFO: renamed from: b04120412ВВ04120412, reason: contains not printable characters */
        public static int f1174b0412041204120412 = 2;

        /* JADX INFO: renamed from: b0412ВВВ04120412, reason: contains not printable characters */
        public static int f1175b041204120412 = 40;

        /* JADX INFO: renamed from: bВ0412ВВ04120412, reason: contains not printable characters */
        public static int f1176b041204120412 = 1;

        /* JADX INFO: renamed from: bВВ0412В04120412, reason: contains not printable characters */
        public static int f1177b041204120412;

        public dggdgg() {
        }

        /* JADX INFO: renamed from: b044B044Bыы044B044Bы, reason: contains not printable characters */
        public static int m6061b044B044B044B044B() {
            return 26;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Exception {
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("Jдг\u0015\u0018\u0017&ЮЭ\u000f\u0012\u0011 Ш", Matrix.MATRIX_TYPE_RANDOM_REGULAR, AbstractJsonLexerKt.COLON, (char) 1);
            Class cls = Character.TYPE;
            try {
                boolean zEquals = ((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "IUJWSLF\u000fIMRBJO\b:;K?DB\u0001\u0014\u0012$#\u0013\u001f%*\u0016\u0018\u001f", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR), Character.valueOf(AbstractJsonLexerKt.COLON), (char) 1)).equals(intent.getAction());
                dddggg dddgggVar = dddggg.this;
                if (!zEquals) {
                    dddgggVar.resume();
                    return;
                }
                dddgggVar.pause();
                int i = f1175b041204120412;
                int i2 = f1176b041204120412;
                int i3 = f1174b0412041204120412;
                if (((i + i2) * i) % i3 != 0) {
                    if (((i2 + i) * i) % i3 != f1177b041204120412) {
                        f1175b041204120412 = m6061b044B044B044B044B();
                        f1177b041204120412 = m6061b044B044B044B044B();
                    }
                    f1175b041204120412 = m6061b044B044B044B044B();
                    f1176b041204120412 = m6061b044B044B044B044B();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
    }

    public class gdgdgg extends BroadcastReceiver {

        /* JADX INFO: renamed from: b041204120412В04120412, reason: contains not printable characters */
        public static int f1179b04120412041204120412 = 0;

        /* JADX INFO: renamed from: b0412ВВ041204120412, reason: contains not printable characters */
        public static int f1180b0412041204120412 = 2;

        /* JADX INFO: renamed from: bВ04120412В04120412, reason: contains not printable characters */
        public static int f1181b0412041204120412 = 89;

        /* JADX INFO: renamed from: bВВВ041204120412, reason: contains not printable characters */
        public static int f1182b041204120412 = 1;

        public gdgdgg() {
        }

        /* JADX INFO: renamed from: b044Bы044Bы044B044Bы, reason: contains not printable characters */
        public static int m6062b044B044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: bыы044Bы044B044Bы, reason: contains not printable characters */
        public static int m6063b044B044B044B() {
            return 28;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006b A[Catch: SecurityException -> 0x0069, Exception -> 0x0090, TRY_LEAVE, TryCatch #4 {SecurityException -> 0x0069, Exception -> 0x0090, blocks: (B:8:0x002e, B:10:0x0034, B:12:0x003a, B:14:0x003e, B:16:0x0046, B:21:0x0063, B:24:0x006b, B:30:0x008b, B:31:0x008f), top: B:43:0x002e }] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Exception {
            Class cls = Character.TYPE;
            if (xxxxkk.kxkxxk.m7007b041E041E041E()) {
                try {
                    try {
                        Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("r՜BGHYաբգINO`ը", (char) 135, (char) 1), String.class, cls, cls).invoke(null, "s\u0001\u0001\u0002yx\u000b\u0001\u000f\u0003\u000f\u0015", (char) 135, (char) 1));
                        if (systemService != null && (systemService instanceof ConnectivityManager)) {
                            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                            if (activeNetworkInfo != null) {
                                boolean zIsConnectedOrConnecting = activeNetworkInfo.isConnectedOrConnecting();
                                int i = f1181b0412041204120412;
                                if ((i * (f1182b041204120412 + i)) % m6062b044B044B044B044B() != 0) {
                                    f1181b0412041204120412 = 14;
                                    f1179b04120412041204120412 = m6063b044B044B044B();
                                }
                                if (zIsConnectedOrConnecting) {
                                    dddggg.this.resume();
                                } else {
                                    dddggg.this.pause();
                                }
                            } else {
                                dddggg.this.pause();
                            }
                        }
                        int i2 = f1181b0412041204120412;
                        if (((f1182b041204120412 + i2) * i2) % f1180b0412041204120412 != f1179b04120412041204120412) {
                            f1181b0412041204120412 = m6063b044B044B044B();
                            f1179b04120412041204120412 = m6063b044B044B044B();
                        }
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (SecurityException e2) {
                    try {
                        kkmkkk.mkmkkk.d(dddggg.m6051b044B044B044B044B(), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("LԶ\u001c!\"3ԻԼԽ#():Ղ", (char) 232, (char) 0), String.class, cls, cls).invoke(null, "?^Q_\u000eaUWgfY\u0015]iYgndjd\u001eoesolwxovv)\u0006\t", (char) 232, (char) 0), e2.toString());
                        xkxkkx.m6903b0428(e2);
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    } catch (Exception e4) {
                        throw e4;
                    }
                } catch (Exception e5) {
                    kkmkkk.i(dddggg.m6051b044B044B044B044B(), e5.toString());
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public private static final class gggdgg {
        public static final gggdgg COARSE;
        public static final gggdgg FINE;
        public static final gggdgg NONE;

        /* JADX INFO: renamed from: b0412041204120412В0412, reason: contains not printable characters */
        private static final /* synthetic */ gggdgg[] f1184b04120412041204120412;

        static {
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("#ΐrwx\nΕΖΗy~\u007f\u0011Μ", '*', (char) 232, (char) 0);
            Class cls = Character.TYPE;
            try {
                try {
                    gggdgg gggdggVar = new gggdgg((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "CEE=", (char) 185, (char) 1), 0);
                    NONE = gggdggVar;
                    try {
                        gggdgg gggdggVar2 = new gggdgg((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Zυ&)(7ποξ\u001f\"!0ι", '-', (char) 3), String.class, cls, cls).invoke(null, ">@D:", '-', (char) 3), 1);
                        FINE = gggdggVar2;
                        try {
                            gggdgg gggdggVar3 = new gggdgg((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("W׀ׁ(-.?׆ׇ.34E\u05cc", (char) 185, (char) 1), String.class, cls, cls, cls).invoke(null, "\u0004\u0011\u0004\u0016\u0018\u000b", '*', (char) 232, (char) 0), 2);
                            COARSE = gggdggVar3;
                            f1184b04120412041204120412 = new gggdgg[]{gggdggVar, gggdggVar2, gggdggVar3};
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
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

        private gggdgg(String str, int i) {
            super(str, i);
        }

        /* JADX INFO: renamed from: b044B044B044B044Bы044Bы, reason: contains not printable characters */
        public static int m6064b044B044B044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: b044Bыыы044B044Bы, reason: contains not printable characters */
        public static int m6065b044B044B044B() {
            return 1;
        }

        /* JADX INFO: renamed from: bы044Bыы044B044Bы, reason: contains not printable characters */
        public static int m6066b044B044B044B() {
            return 29;
        }

        /* JADX INFO: renamed from: bыыыы044B044Bы, reason: contains not printable characters */
        public static int m6067b044B044B() {
            return 0;
        }

        public static gggdgg valueOf(String str) {
            Enum enumValueOf = Enum.valueOf(gggdgg.class, str);
            int iM6066b044B044B044B = ((m6066b044B044B044B() + m6065b044B044B044B()) * m6066b044B044B044B()) % m6064b044B044B044B044B044B();
            m6067b044B044B();
            return (gggdgg) enumValueOf;
        }

        public static gggdgg[] values() throws CloneNotSupportedException {
            Object objClone = f1184b04120412041204120412.clone();
            if (((m6066b044B044B044B() + m6065b044B044B044B()) * m6066b044B044B044B()) % m6064b044B044B044B044B044B() != m6067b044B044B()) {
                int iM6066b044B044B044B = m6066b044B044B044B();
                int iM6065b044B044B044B = (iM6066b044B044B044B * (m6065b044B044B044B() + iM6066b044B044B044B)) % m6064b044B044B044B044B044B();
            }
            return (gggdgg[]) objClone;
        }
    }

    public dddggg() throws Throwable {
        String strM6267b043704370437 = wjjjjj.m6267b043704370437(",֖֕|\u0002\u0003\u0014֛֜\u0003\b\t\u001a֡", (char) 233, '^', (char) 3);
        Class cls = Character.TYPE;
        try {
            this.f1169b041204120412 = new HandlerThread((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "\u001e\u0013\u0019\u0019=21E;BB\u001d7E<E?M", (char) 233, '^', (char) 3));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: b044B044B044Bы044B044Bы, reason: contains not printable characters */
    public static int m6046b044B044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: b044Bы044B044B044B044Bы, reason: contains not printable characters */
    private boolean m6047b044B044B044B044B044B() {
        int i = f1159b0412041204120412;
        if (((f1160b041204120412 + i) * i) % f1158b0412041204120412 != m6048b044B044B044B044B()) {
            f1159b0412041204120412 = 17;
            f1156b0412041204120412 = m6052b044B044B044B044B();
        }
        mkmmmm mkmmmmVar = this.f1172b04120412;
        return mkmmmmVar != null && mkmmmmVar.m6801b044B044B044B();
    }

    /* JADX INFO: renamed from: b044Bыы044B044B044Bы, reason: contains not printable characters */
    public static int m6048b044B044B044B044B() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:195:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:200:0x04f2 A[Catch: Exception -> 0x01a8, SecurityException -> 0x0496, TryCatch #17 {Exception -> 0x01a8, blocks: (B:16:0x00df, B:18:0x00fd, B:20:0x0103, B:22:0x0109, B:25:0x0112, B:31:0x0166, B:33:0x0191, B:35:0x0199, B:45:0x01bf, B:47:0x01c5, B:52:0x0202, B:54:0x0208, B:65:0x023a, B:67:0x0261, B:69:0x0267, B:72:0x026c, B:73:0x0270, B:74:0x0271, B:77:0x0279, B:80:0x0281, B:81:0x0286, B:85:0x0290, B:87:0x0293, B:89:0x02a3, B:91:0x02aa, B:93:0x02cf, B:95:0x02d5, B:140:0x03ca, B:143:0x03d1, B:145:0x03d9, B:147:0x03ec, B:149:0x0419, B:151:0x041f, B:153:0x0423, B:200:0x04f2, B:175:0x045b, B:177:0x047b, B:179:0x0481, B:183:0x049c, B:184:0x04a0, B:187:0x04a4, B:189:0x04c9, B:191:0x04cf, B:193:0x04e2, B:194:0x04e6, B:163:0x0440, B:164:0x0445, B:118:0x0322, B:120:0x0347, B:122:0x034d, B:126:0x0368, B:127:0x036c, B:130:0x0377, B:132:0x03a0, B:134:0x03a6, B:136:0x03bb, B:137:0x03bf, B:101:0x02fd, B:102:0x0301, B:56:0x0217, B:57:0x021b, B:42:0x01b0, B:43:0x01b4, B:205:0x051c, B:207:0x0522, B:210:0x0527, B:211:0x052b, B:213:0x052d, B:214:0x0532), top: B:255:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:257:0x03ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX INFO: renamed from: b044Bыыыыы044B, reason: contains not printable characters */
    private void m6049b044B044B() throws Throwable {
        LocationManager locationManager;
        ?? r12;
        ?? r9;
        String str;
        char c;
        Character ch;
        boolean z;
        boolean z2;
        ?? r3;
        ?? r4;
        Method method;
        ?? r5;
        boolean z3;
        Character ch2 = 23;
        Character ch3 = 5;
        if (!this.f1163b041204120412 || this.f1162b0412041204120412 == null || m6047b044B044B044B044B044B()) {
            return;
        }
        String str2 = f1157b0412041204120412;
        StringBuilder sb = new StringBuilder();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("hבג9>?Pחט?DEVם", (char) 185, (char) 202, (char) 3);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "xlor}\u007fq\u007fZ~sr\u0007|\u0004\u0004i|\u000b\u0010\u0004~\u0002\u0011X?\r\u0011\u001aC\u0015\u0015\u001e\r\u001bI", (char) 185, (char) 202, (char) 3));
            sb.append(this.f1161b04120412041204120412);
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("7ʤʣ\u0002\u0005\u0004\u0013ʞʝ{~}\rʘ", (char) 172, (char) 252, (char) 2), String.class, cls, cls, cls).invoke(null, "t<<99o?=D1=i", (char) 172, (char) 252, (char) 2));
                sb.append(this.f1173b0412);
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("m˚9<;J˕˔˓254Cˎ", Typography.times, (char) 155, (char) 2), String.class, cls, cls).invoke(null, "sL?K@x;>?RP@CZ\u0002", 'F', 4));
                    sb.append(this.f1167b0412041204120412);
                    kkmkkk.i(str2, sb.toString());
                    try {
                        try {
                            try {
                                try {
                                    Object systemService = this.f1171b04120412.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("g͓365D͎͍͌,/.=͇", (char) 249, (char) 2), String.class, cls, cls).invoke(null, "qsfcuinl", (char) 249, (char) 2));
                                    if (systemService != null) {
                                        try {
                                            if (systemService instanceof LocationManager) {
                                                LocationManager locationManager2 = (LocationManager) systemService;
                                                this.f1168b041204120412 = locationManager2;
                                                locationManager2.removeUpdates(this.f1162b0412041204120412);
                                                Criteria criteria = new Criteria();
                                                criteria.setAccuracy(this.f1167b0412041204120412);
                                                criteria.setAltitudeRequired(false);
                                                criteria.setBearingAccuracy(0);
                                                criteria.setCostAllowed(false);
                                                criteria.setSpeedAccuracy(0);
                                                criteria.setSpeedRequired(false);
                                                criteria.setVerticalAccuracy(0);
                                                Criteria criteria2 = new Criteria();
                                                criteria2.setPowerRequirement(1);
                                                criteria2.setAccuracy(2);
                                                String bestProvider = locationManager2.getBestProvider(criteria, true);
                                                if (bestProvider != null) {
                                                    int i = f1159b0412041204120412;
                                                    if ((i * (i + m6055b044B044B044B())) % f1158b0412041204120412 != 0) {
                                                        f1159b0412041204120412 = 3;
                                                        f1156b0412041204120412 = m6052b044B044B044B044B();
                                                    }
                                                    c = 206;
                                                    StringBuilder sb2 = new StringBuilder();
                                                    try {
                                                        str = bestProvider;
                                                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001a΅ehgv\u0380Ϳ;^a`o\u0379", Matrix.MATRIX_TYPE_ZERO, 'm', (char) 2), String.class, cls, cls).invoke(null, "6:@8sEHFNB>@N\u0017}", (char) 206, (char) 0));
                                                        sb2.append(str);
                                                        kkmkkk.i(str2, sb2.toString());
                                                    } catch (InvocationTargetException e) {
                                                        throw e.getCause();
                                                    }
                                                } else {
                                                    str = bestProvider;
                                                    c = 206;
                                                }
                                                String bestProvider2 = locationManager2.getBestProvider(criteria2, true);
                                                if (bestProvider2 != null) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    int i2 = f1159b0412041204120412;
                                                    if (((i2 + f1160b041204120412) * i2) % f1158b0412041204120412 != f1156b0412041204120412) {
                                                        f1159b0412041204120412 = 95;
                                                        f1156b0412041204120412 = 85;
                                                    }
                                                    try {
                                                        sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("pϛ<?>Mϖϕϔ587FϏ", 'q', (char) 2), String.class, cls, cls).invoke(null, "Wdkik^\u001aknlthdft=$", (char) 250, 4));
                                                        sb3.append(bestProvider2);
                                                        kkmkkk.i(str2, sb3.toString());
                                                    } catch (InvocationTargetException e2) {
                                                        throw e2.getCause();
                                                    }
                                                }
                                                if (str == null && bestProvider2 == null) {
                                                    int i3 = f1159b0412041204120412;
                                                    if (((f1160b041204120412 + i3) * i3) % f1158b0412041204120412 != f1156b0412041204120412) {
                                                        f1159b0412041204120412 = 91;
                                                        f1156b0412041204120412 = m6052b044B044B044B044B();
                                                    }
                                                    this.f1168b041204120412 = null;
                                                    try {
                                                        kkmkkk.e(str2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("y١٢JOPa٧٨PUVg٭", Typography.plusMinus, (char) 4), String.class, cls, cls, cls).invoke(null, "\r%\u0017\u0017 \u0018Q%\u001fN\u0014\u0016\u001a\u000fI\u0015\u0017\n\u0007\u0019\r\u0012\u0010@\u0010\u0011\r\u0013\u0005~~\u000bC6\u0006\u0004\u0007\u0006zr{\b-uymxzykhx#rfrlgpodigk%\u00168\\XU\\\u0010cVN`\u000bKWLYUNH\u0011RFRLGPODIG\u0006\u0018\u0019\u0018\u0019&%0\u0013\u001e\u000f\u001f\u001f\u0010)\u0015\u0017\n\u0007\u0019\r\u0012\u0010`/1]\u001e*\u001f,(!\u001bc%\u0019%\u001f\u001a#\"\u0017\u001c\u001aXjkjkxw\u0003hjnd}ik^[mafd5}\u00072\u0005u\u0004", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), 'm', (char) 2));
                                                        return;
                                                    } catch (InvocationTargetException e3) {
                                                        throw e3.getCause();
                                                    }
                                                }
                                                Location locationM6054b044B044B044B044B = m6054b044B044B044B044B();
                                                boolean zEquals = (str == null || bestProvider2 == null) ? false : str.equals(bestProvider2);
                                                if (locationM6054b044B044B044B044B != null) {
                                                    this.f1162b0412041204120412.onLocationChanged(locationM6054b044B044B044B044B);
                                                }
                                                Class cls2 = cls;
                                                if (this.f1165b041204120412 != gggdgg.NONE) {
                                                    Character ch4 = (char) 2;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    locationManager2.requestLocationUpdates(this.f1161b04120412041204120412, 0L, criteria2, this.f1162b0412041204120412, this.f1169b041204120412.getLooper());
                                                                    locationManager2 = locationManager2;
                                                                    try {
                                                                        StringBuilder sb4 = new StringBuilder();
                                                                        ch3 = ch3;
                                                                        try {
                                                                            try {
                                                                                sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2Ԝ\u0002\u0007\b\u0019ԡԢԣ\t\u000e\u000f Ԩ", c, (char) 0), String.class, cls2, cls2).invoke(null, ",IQGSIB*L?<NBGE#6B496Bn1?1,>.,\u0001e", (char) 204, ch3));
                                                                                sb4.append(locationManager2.getBestProvider(criteria2, true));
                                                                                kkmkkk.i(str2, sb4.toString());
                                                                                zEquals = zEquals;
                                                                                ch = 2;
                                                                                ch2 = ch2;
                                                                                z = true;
                                                                            } catch (InvocationTargetException e4) {
                                                                                throw e4.getCause();
                                                                            }
                                                                        } catch (IllegalArgumentException e5) {
                                                                            e = e5;
                                                                            zEquals = zEquals;
                                                                            ch4 = 2;
                                                                            ch2 = ch2;
                                                                            z3 = true;
                                                                            String str3 = f1157b0412041204120412;
                                                                            StringBuilder sb5 = new StringBuilder();
                                                                            boolean z4 = z3;
                                                                            ch = ch4;
                                                                            try {
                                                                                sb5.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Gʴ\u0013\u0016\u0015$ʯʮʭ\f\u000f\u000e\u001dʨ", (char) 204, (char) 5), String.class, cls2, cls2).invoke(null, "Tnuwom({u%vhijssco\u001cgi\\Yk_dbFWcfXQR_%\n", 'q', ch));
                                                                                sb5.append(e.toString());
                                                                                kkmkkk.w(str3, sb5.toString());
                                                                                z = z4;
                                                                            } catch (InvocationTargetException e6) {
                                                                                throw e6.getCause();
                                                                            }
                                                                        } catch (SecurityException e7) {
                                                                            e = e7;
                                                                            z = true;
                                                                            String str4 = f1157b0412041204120412;
                                                                            StringBuilder sb6 = new StringBuilder();
                                                                            zEquals = zEquals;
                                                                            ch2 = ch2;
                                                                            try {
                                                                                sb6.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("6Ԡ\u0006\u000b\f\u001dԥԦԧ\r\u0012\u0013$Ԭ", 'F', (char) 4), String.class, cls2, cls2).invoke(null, "\u001829;31k?9h:,-.77'3_+- \u001d/#(&\n\u001b'*\u001c\u0015\u0016#hM", ch2, ch3));
                                                                                sb6.append(e.toString());
                                                                                kkmkkk.w(str4, sb6.toString());
                                                                                xkxkkx.m6903b0428(e);
                                                                                ch = 2;
                                                                            } catch (InvocationTargetException e8) {
                                                                                throw e8.getCause();
                                                                            }
                                                                        }
                                                                    } catch (IllegalArgumentException e9) {
                                                                        e = e9;
                                                                        ch3 = ch3;
                                                                    } catch (SecurityException e10) {
                                                                        e = e10;
                                                                        ch3 = ch3;
                                                                    }
                                                                } catch (IllegalArgumentException e11) {
                                                                    e = e11;
                                                                    locationManager2 = locationManager2;
                                                                    z3 = false;
                                                                    String str5 = f1157b0412041204120412;
                                                                    StringBuilder sb7 = new StringBuilder();
                                                                    boolean z5 = z3;
                                                                    ch = ch4;
                                                                    sb7.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Gʴ\u0013\u0016\u0015$ʯʮʭ\f\u000f\u000e\u001dʨ", (char) 204, (char) 5), String.class, cls2, cls2).invoke(null, "Tnuwom({u%vhijssco\u001cgi\\Yk_dbFWcfXQR_%\n", 'q', ch));
                                                                    sb7.append(e.toString());
                                                                    kkmkkk.w(str5, sb7.toString());
                                                                    z = z5;
                                                                    if (zEquals) {
                                                                        r5 = z;
                                                                    } else {
                                                                        try {
                                                                            if (this.f1165b041204120412 != gggdgg.NONE) {
                                                                                Character ch5 = ch;
                                                                                try {
                                                                                    LocationManager locationManager3 = locationManager2;
                                                                                    z2 = z;
                                                                                    try {
                                                                                        locationManager3.requestLocationUpdates(this.f1173b0412, 0L, criteria, this.f1162b0412041204120412, (Looper) null);
                                                                                        try {
                                                                                            String str6 = f1157b0412041204120412;
                                                                                            StringBuilder sb8 = new StringBuilder();
                                                                                            method = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vܼܽ',->݂݃-23D݈", (char) 250, (char) 4), String.class, cls2, cls2, cls2);
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        sb8.append((String) method.invoke(null, "RowmyohPrebthmkI\\hZ_\\h\u0015WeWRdTR'\f", Character.valueOf(Typography.times), (char) 155, ch5));
                                                                                                        r5 = 1;
                                                                                                        sb8.append(locationManager3.getBestProvider(criteria, true));
                                                                                                        kkmkkk.i(str6, sb8.toString());
                                                                                                    } catch (InvocationTargetException e12) {
                                                                                                        throw e12.getCause();
                                                                                                    }
                                                                                                } catch (IllegalArgumentException e13) {
                                                                                                    e = e13;
                                                                                                    r4 = 1;
                                                                                                    String str7 = f1157b0412041204120412;
                                                                                                    StringBuilder sb9 = new StringBuilder();
                                                                                                    try {
                                                                                                        sb9.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Ẍ́$'&5̿̾̽\u001d \u001f.̸", (char) 132, (char) 5), String.class, cls2, cls2).invoke(null, "<V]_WU\u0010c]\r^PQR[[KW\u0004OQDASGLJ.?KN@9:G\rq", (char) 132, ch3));
                                                                                                        sb9.append(e.toString());
                                                                                                        kkmkkk.w(str7, sb9.toString());
                                                                                                        r5 = r4;
                                                                                                    } catch (InvocationTargetException e14) {
                                                                                                        throw e14.getCause();
                                                                                                    }
                                                                                                } catch (SecurityException e15) {
                                                                                                    e = e15;
                                                                                                    r3 = 1;
                                                                                                    String str8 = f1157b0412041204120412;
                                                                                                    StringBuilder sb10 = new StringBuilder();
                                                                                                    try {
                                                                                                        sb10.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("yѥINO`ѪѫѬPUVgѱ", (char) 23, (char) 0), String.class, cls2, cls2).invoke(null, "]y\u0003\u0007\u0001\u0001=\u0013\u000f@\u0014\b\u000b\u000e\u0019\u001b\r\u001bI\u0017\u001b\u0010\u000f#\u0019  \u0006\u0019', \u001b\u001e-t[", ch2, (char) 0));
                                                                                                        sb10.append(e.toString());
                                                                                                        kkmkkk.w(str8, sb10.toString());
                                                                                                        xkxkkx.m6903b0428(e);
                                                                                                        r5 = r3;
                                                                                                    } catch (InvocationTargetException e16) {
                                                                                                        throw e16.getCause();
                                                                                                    }
                                                                                                }
                                                                                            } catch (IllegalArgumentException e17) {
                                                                                                e = e17;
                                                                                                r4 = method;
                                                                                                String str9 = f1157b0412041204120412;
                                                                                                StringBuilder sb11 = new StringBuilder();
                                                                                                sb11.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Ẍ́$'&5̿̾̽\u001d \u001f.̸", (char) 132, (char) 5), String.class, cls2, cls2).invoke(null, "<V]_WU\u0010c]\r^PQR[[KW\u0004OQDASGLJ.?KN@9:G\rq", (char) 132, ch3));
                                                                                                sb11.append(e.toString());
                                                                                                kkmkkk.w(str9, sb11.toString());
                                                                                                r5 = r4;
                                                                                            } catch (SecurityException e18) {
                                                                                                e = e18;
                                                                                                r3 = method;
                                                                                                String str10 = f1157b0412041204120412;
                                                                                                StringBuilder sb12 = new StringBuilder();
                                                                                                sb12.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("yѥINO`ѪѫѬPUVgѱ", (char) 23, (char) 0), String.class, cls2, cls2).invoke(null, "]y\u0003\u0007\u0001\u0001=\u0013\u000f@\u0014\b\u000b\u000e\u0019\u001b\r\u001bI\u0017\u001b\u0010\u000f#\u0019  \u0006\u0019', \u001b\u001e-t[", ch2, (char) 0));
                                                                                                sb12.append(e.toString());
                                                                                                kkmkkk.w(str10, sb12.toString());
                                                                                                xkxkkx.m6903b0428(e);
                                                                                                r5 = r3;
                                                                                            }
                                                                                        } catch (IllegalArgumentException e19) {
                                                                                            e = e19;
                                                                                        } catch (SecurityException e20) {
                                                                                            e = e20;
                                                                                        }
                                                                                    } catch (IllegalArgumentException e21) {
                                                                                        e = e21;
                                                                                        r4 = z2;
                                                                                        String str11 = f1157b0412041204120412;
                                                                                        StringBuilder sb13 = new StringBuilder();
                                                                                        sb13.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Ẍ́$'&5̿̾̽\u001d \u001f.̸", (char) 132, (char) 5), String.class, cls2, cls2).invoke(null, "<V]_WU\u0010c]\r^PQR[[KW\u0004OQDASGLJ.?KN@9:G\rq", (char) 132, ch3));
                                                                                        sb13.append(e.toString());
                                                                                        kkmkkk.w(str11, sb13.toString());
                                                                                        r5 = r4;
                                                                                        if (r5 == 0) {
                                                                                            this.f1168b041204120412 = null;
                                                                                            return;
                                                                                        }
                                                                                        return;
                                                                                    } catch (SecurityException e22) {
                                                                                        e = e22;
                                                                                        r3 = z2;
                                                                                        String str12 = f1157b0412041204120412;
                                                                                        StringBuilder sb14 = new StringBuilder();
                                                                                        sb14.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("yѥINO`ѪѫѬPUVgѱ", (char) 23, (char) 0), String.class, cls2, cls2).invoke(null, "]y\u0003\u0007\u0001\u0001=\u0013\u000f@\u0014\b\u000b\u000e\u0019\u001b\r\u001bI\u0017\u001b\u0010\u000f#\u0019  \u0006\u0019', \u001b\u001e-t[", ch2, (char) 0));
                                                                                        sb14.append(e.toString());
                                                                                        kkmkkk.w(str12, sb14.toString());
                                                                                        xkxkkx.m6903b0428(e);
                                                                                        r5 = r3;
                                                                                        if (r5 == 0) {
                                                                                            this.f1168b041204120412 = null;
                                                                                            return;
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                } catch (IllegalArgumentException e23) {
                                                                                    e = e23;
                                                                                    z2 = z;
                                                                                } catch (SecurityException e24) {
                                                                                    e = e24;
                                                                                    z2 = z;
                                                                                }
                                                                            } else {
                                                                                r5 = z;
                                                                            }
                                                                        } catch (SecurityException e25) {
                                                                            e = e25;
                                                                            r9 = 4;
                                                                            r12 = cls2;
                                                                        }
                                                                    }
                                                                    if (r5 == 0) {
                                                                        this.f1168b041204120412 = null;
                                                                        return;
                                                                    }
                                                                    return;
                                                                } catch (SecurityException e26) {
                                                                    e = e26;
                                                                    locationManager2 = locationManager2;
                                                                    ch3 = ch3;
                                                                    z = false;
                                                                    String str13 = f1157b0412041204120412;
                                                                    StringBuilder sb15 = new StringBuilder();
                                                                    zEquals = zEquals;
                                                                    ch2 = ch2;
                                                                    sb15.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("6Ԡ\u0006\u000b\f\u001dԥԦԧ\r\u0012\u0013$Ԭ", 'F', (char) 4), String.class, cls2, cls2).invoke(null, "\u001829;31k?9h:,-.77'3_+- \u001d/#(&\n\u001b'*\u001c\u0015\u0016#hM", ch2, ch3));
                                                                    sb15.append(e.toString());
                                                                    kkmkkk.w(str13, sb15.toString());
                                                                    xkxkkx.m6903b0428(e);
                                                                    ch = 2;
                                                                    if (zEquals) {
                                                                        r5 = z;
                                                                    } else if (this.f1165b041204120412 != gggdgg.NONE) {
                                                                        Character ch6 = ch;
                                                                        LocationManager locationManager4 = locationManager2;
                                                                        z2 = z;
                                                                        locationManager4.requestLocationUpdates(this.f1173b0412, 0L, criteria, this.f1162b0412041204120412, (Looper) null);
                                                                        String str14 = f1157b0412041204120412;
                                                                        StringBuilder sb16 = new StringBuilder();
                                                                        method = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vܼܽ',->݂݃-23D݈", (char) 250, (char) 4), String.class, cls2, cls2, cls2);
                                                                        sb16.append((String) method.invoke(null, "RowmyohPrebthmkI\\hZ_\\h\u0015WeWRdTR'\f", Character.valueOf(Typography.times), (char) 155, ch6));
                                                                        r5 = 1;
                                                                        sb16.append(locationManager4.getBestProvider(criteria, true));
                                                                        kkmkkk.i(str14, sb16.toString());
                                                                    } else {
                                                                        r5 = z;
                                                                    }
                                                                    if (r5 == 0) {
                                                                        this.f1168b041204120412 = null;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                            } catch (IllegalArgumentException e27) {
                                                                e = e27;
                                                            }
                                                        } catch (SecurityException e28) {
                                                            e = e28;
                                                        }
                                                    } catch (IllegalArgumentException e29) {
                                                        e = e29;
                                                    }
                                                } else {
                                                    zEquals = zEquals;
                                                    ch = (char) 2;
                                                    ch2 = ch2;
                                                    ch3 = ch3;
                                                    z = false;
                                                }
                                                try {
                                                    if (zEquals) {
                                                        r5 = z;
                                                    } else if (this.f1165b041204120412 != gggdgg.NONE) {
                                                        Character ch7 = ch;
                                                        LocationManager locationManager5 = locationManager2;
                                                        z2 = z;
                                                        locationManager5.requestLocationUpdates(this.f1173b0412, 0L, criteria, this.f1162b0412041204120412, (Looper) null);
                                                        String str15 = f1157b0412041204120412;
                                                        StringBuilder sb17 = new StringBuilder();
                                                        method = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vܼܽ',->݂݃-23D݈", (char) 250, (char) 4), String.class, cls2, cls2, cls2);
                                                        sb17.append((String) method.invoke(null, "RowmyohPrebthmkI\\hZ_\\h\u0015WeWRdTR'\f", Character.valueOf(Typography.times), (char) 155, ch7));
                                                        r5 = 1;
                                                        sb17.append(locationManager5.getBestProvider(criteria, true));
                                                        kkmkkk.i(str15, sb17.toString());
                                                    } else {
                                                        r5 = z;
                                                    }
                                                    if (r5 == 0) {
                                                        this.f1168b041204120412 = null;
                                                        return;
                                                    }
                                                    return;
                                                } catch (SecurityException e30) {
                                                    e = e30;
                                                    r9 = 215;
                                                    r12 = cls2;
                                                }
                                                locationManager = null;
                                                try {
                                                    kkmkkk.mkmkkk.d(f1157b0412041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("fђ6;<Mїјљ=BCTў", (char) 4, (char) 0), String.class, r12, r12).invoke(null, "Yxky({oq\u0002\u0001s/w\u0004s\u0002\t~\u0005~8\n\u007f\u000e\n\u0007\u0012\u0013\n\u0011\u0011C #", r9, (char) 0), e.toString());
                                                    xkxkkx.m6903b0428(e);
                                                    this.f1168b041204120412 = locationManager;
                                                    return;
                                                } catch (InvocationTargetException e31) {
                                                    throw e31.getCause();
                                                }
                                            }
                                        } catch (SecurityException e32) {
                                            e = e32;
                                            r12 = cls;
                                            r9 = 4;
                                        }
                                    }
                                    try {
                                        kkmkkk.e(str2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("4О\u007f\u0003\u0002\u0011ЙИЗx{z\nВ", (char) 23, (char) 5), String.class, cls, cls).invoke(null, "c\b|{\u0010\u0006\r\r?m\u0003\u0011\u0005\f\u000b\u0019G\u0012\u001dJ\u001a\u001c\"N\u0011'\u0013\u001c \u0016\u0018#\u001d", Character.valueOf(Typography.plusMinus), 4));
                                    } catch (InvocationTargetException e33) {
                                        throw e33.getCause();
                                    }
                                } catch (SecurityException e34) {
                                    e = e34;
                                    r9 = 4;
                                    r12 = (char) 249;
                                }
                            } catch (InvocationTargetException e35) {
                                throw e35.getCause();
                            }
                        } catch (Exception e36) {
                            kkmkkk.i(f1157b0412041204120412, e36.toString());
                            locationManager = null;
                        }
                    } catch (SecurityException e37) {
                        e = e37;
                    }
                } catch (InvocationTargetException e38) {
                    throw e38.getCause();
                }
            } catch (InvocationTargetException e39) {
                throw e39.getCause();
            }
        } catch (InvocationTargetException e40) {
            throw e40.getCause();
        }
    }

    /* JADX INFO: renamed from: bы044B044B044B044B044Bы, reason: contains not printable characters */
    private boolean m6050b044B044B044B044B044B() {
        if (this.f1168b041204120412 == null || this.f1162b0412041204120412 == null) {
            return false;
        }
        int i = f1159b0412041204120412;
        int iM6055b044B044B044B = i * (m6055b044B044B044B() + i);
        int i2 = f1158b0412041204120412;
        if (iM6055b044B044B044B % i2 == 0) {
            return true;
        }
        int i3 = f1159b0412041204120412;
        if (((f1160b041204120412 + i3) * i3) % i2 != f1156b0412041204120412) {
            f1159b0412041204120412 = m6052b044B044B044B044B();
            f1156b0412041204120412 = m6052b044B044B044B044B();
        }
        f1159b0412041204120412 = 14;
        f1156b0412041204120412 = 24;
        return true;
    }

    /* JADX INFO: renamed from: bы044B044Bы044B044Bы, reason: contains not printable characters */
    public static /* synthetic */ String m6051b044B044B044B044B() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1159b0412041204120412 = m6052b044B044B044B044B();
                if (((f1159b0412041204120412 + f1160b041204120412) * f1159b0412041204120412) % f1158b0412041204120412 != f1156b0412041204120412) {
                    f1159b0412041204120412 = 59;
                    f1156b0412041204120412 = m6052b044B044B044B044B();
                }
                try {
                    throw null;
                } catch (Exception unused2) {
                    f1159b0412041204120412 = m6052b044B044B044B044B();
                    int i = 4;
                    while (true) {
                        try {
                            i /= 0;
                        } catch (Exception unused3) {
                            f1159b0412041204120412 = 78;
                            return f1157b0412041204120412;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: bы044Bы044B044B044Bы, reason: contains not printable characters */
    public static int m6052b044B044B044B044B() {
        return 41;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX INFO: renamed from: bы044Bыыыы044B, reason: contains not printable characters */
    private void m6053b044B044B(Context context, long j, long j2, int i) throws Exception {
        char c;
        char c2;
        int i2;
        if (!xxxxkk.xkkxxk.m7037b041E041E()) {
            this.f1163b041204120412 = false;
        }
        if (!this.f1163b041204120412) {
            return;
        }
        this.f1169b041204120412.start();
        this.f1171b04120412 = context;
        this.f1161b04120412041204120412 = j;
        this.f1173b0412 = j2;
        this.f1167b0412041204120412 = i;
        gddggg gddgggVar = new gddggg();
        int i3 = f1159b0412041204120412;
        if (((f1160b041204120412 + i3) * i3) % f1158b0412041204120412 != f1156b0412041204120412) {
            f1159b0412041204120412 = 55;
            f1156b0412041204120412 = 64;
        }
        this.f1162b0412041204120412 = gddgggVar;
        xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(context);
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("?ԩԪ\u0010\u0015\u0016'ԯ\u0530\u0016\u001b\u001c-Ե", AbstractJsonLexerKt.COLON, (char) 161, (char) 3);
        Class cls = Character.TYPE;
        try {
            try {
                if (kkxxxkVar.m6984b041E041E((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, ">LCRPKG\u0012UKYUR]^U\\\\\u001d1458GHU:G:LNA\\JNCBVLSS", Character.valueOf(AbstractJsonLexerKt.COLON), (char) 161, (char) 3), context.getPackageName())) {
                    this.f1165b041204120412 = gggdgg.COARSE;
                }
                try {
                    if (kkxxxkVar.m6984b041E041E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("uѡEJK\\ѦѧѨLQRcѭ", (char) 19, (char) 0), String.class, cls, cls).invoke(null, "'5,;940z>4B>;FG>EE\u0006\u001a\u001d\u001e!01>&*0(C15*)=3::", (char) 196, (char) 0), context.getPackageName())) {
                        this.f1165b041204120412 = gggdgg.FINE;
                    }
                    try {
                        try {
                            mkmmmm mkmmmmVar = new mkmmmm();
                            this.f1172b04120412 = mkmmmmVar;
                            try {
                                try {
                                    try {
                                        try {
                                            c = 19;
                                            try {
                                                c2 = 196;
                                                try {
                                                    boolean zM6804b044B044B = mkmmmmVar.m6804b044B044B(this.f1171b04120412, this.f1173b0412, this.f1161b04120412041204120412, this.f1167b0412041204120412, this.f1162b0412041204120412, this, this.f1169b041204120412);
                                                    m6049b044B044B();
                                                    if (!zM6804b044B044B && !m6050b044B044B044B044B044B()) {
                                                        return;
                                                    }
                                                    m6056b044B();
                                                } catch (SecurityException e) {
                                                    e = e;
                                                    String str = f1157b0412041204120412;
                                                    try {
                                                        String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("(Ԓw|}\u000fԗԘԙ~\u0004\u0005\u0016Ԟ", c2, (char) 0), String.class, cls, cls).invoke(null, "h\bz\t7\u000b~\u0001\u0011\u0010\u0003>\u0007\u0013\u0003\u0011\u0018\u000e\u0014\u000eG\u0019\u000f\u001d\u0019\u0016!\"\u0019  R/2", Character.valueOf(c), (char) 0);
                                                        i2 = f1159b0412041204120412;
                                                        if ((i2 * (m6055b044B044B044B() + i2)) % f1158b0412041204120412 != 0) {
                                                            f1159b0412041204120412 = 41;
                                                            f1156b0412041204120412 = m6052b044B044B044B044B();
                                                        }
                                                        kkmkkk.mkmkkk.d(str, str2, e.toString());
                                                        xkxkkx.m6903b0428(e);
                                                        this.f1163b041204120412 = false;
                                                    } catch (InvocationTargetException e2) {
                                                        throw e2.getCause();
                                                    }
                                                }
                                            } catch (SecurityException e3) {
                                                e = e3;
                                                c2 = 196;
                                                String str3 = f1157b0412041204120412;
                                                String str4 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("(Ԓw|}\u000fԗԘԙ~\u0004\u0005\u0016Ԟ", c2, (char) 0), String.class, cls, cls).invoke(null, "h\bz\t7\u000b~\u0001\u0011\u0010\u0003>\u0007\u0013\u0003\u0011\u0018\u000e\u0014\u000eG\u0019\u000f\u001d\u0019\u0016!\"\u0019  R/2", Character.valueOf(c), (char) 0);
                                                i2 = f1159b0412041204120412;
                                                if ((i2 * (m6055b044B044B044B() + i2)) % f1158b0412041204120412 != 0) {
                                                    f1159b0412041204120412 = 41;
                                                    f1156b0412041204120412 = m6052b044B044B044B044B();
                                                }
                                                kkmkkk.mkmkkk.d(str3, str4, e.toString());
                                                xkxkkx.m6903b0428(e);
                                                this.f1163b041204120412 = false;
                                            }
                                        } catch (SecurityException e4) {
                                            e = e4;
                                            c = 19;
                                        }
                                    } catch (SecurityException e5) {
                                        e = e5;
                                        c2 = 196;
                                        c = 19;
                                    }
                                } catch (SecurityException e6) {
                                    e = e6;
                                    c = 19;
                                    c2 = 196;
                                }
                            } catch (SecurityException e7) {
                                e = e7;
                                c2 = 196;
                                c = 19;
                            }
                        } catch (Exception e8) {
                            kkmkkk.i(f1157b0412041204120412, e8.toString());
                            this.f1163b041204120412 = false;
                        }
                    } catch (SecurityException e9) {
                        e = e9;
                        c = 19;
                        c2 = 196;
                    }
                } catch (InvocationTargetException e10) {
                    throw e10.getCause();
                }
            } catch (Exception e11) {
                throw e11;
            }
        } catch (InvocationTargetException e12) {
            throw e12.getCause();
        }
    }

    /* JADX INFO: renamed from: bыы044B044B044B044Bы, reason: contains not printable characters */
    private Location m6054b044B044B044B044B() throws Throwable {
        Location location;
        Class<gdddgd> cls;
        Location location2;
        Location location3;
        Iterator<String> it;
        char c;
        LocationManager locationManager;
        String str = f1157b0412041204120412;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("Uπο #\"1κι\u001a\u001d\u001c+δ", 'F', (char) 5);
        Class cls2 = Character.TYPE;
        Class<gdddgd> cls3 = gdddgd.class;
        char c2 = 241;
        char c3 = 138;
        char c4 = 3;
        try {
            kkmkkk.i(str, (String) cls3.getMethod(strM6266b043704370437, String.class, cls2, cls2, cls2).invoke(null, "?stfosxntn(}y+rv|s0r\u00013y\u000e\u007f\u000b\r\u0003\t\u0003<\n\u000e\u0003\u0002\u0016\f\u0013\u0013E\u001b\u0017H\u001a\u001d\u0015\u001a\u0013N$\u0019\u001b!\u001b(", (char) 241, (char) 138, (char) 3));
            LocationManager locationManager2 = this.f1168b041204120412;
            if (locationManager2 == null) {
                return null;
            }
            try {
                Iterator<String> it2 = locationManager2.getAllProviders().iterator();
                long j = 0;
                location2 = null;
                float f = Float.MAX_VALUE;
                while (it2.hasNext()) {
                    try {
                        String next = it2.next();
                        if (next == null) {
                            try {
                                it = it2;
                                try {
                                    kkmkkk.mkmkkk.e(f1157b0412041204120412, (String) cls3.getMethod(wjjjjj.m6267b043704370437("`\u05c9056G\u05ce\u05cfא7<=Nו", c2, c3, c4), String.class, cls2, cls2).invoke(null, "Y_UT\u0007VWSYKEEQ}\u0005SPN\u0018\u0001", (char) 148, (char) 2));
                                    location3 = location2;
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (SecurityException e2) {
                                e = e2;
                                cls = cls3;
                                try {
                                    kkmkkk.mkmkkk.d(f1157b0412041204120412, (String) cls.getMethod(wjjjjj.m6266b043704370437("Pһ %&7ӀӁӂ',->Ӈ", 'm', (char) 0), String.class, cls2, cls2).invoke(null, "CbUc\u0012eY[kj]\u0019am]krhnh\"siwsp{|szz-\n\r", 'm', (char) 0), e.toString());
                                    xkxkkx.m6903b0428(e);
                                    return location2;
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                            } catch (Exception e4) {
                                e = e4;
                                location = location2;
                                kkmkkk.i(f1157b0412041204120412, e.toString());
                                return location;
                            }
                        } else {
                            it = it2;
                            String str2 = f1157b0412041204120412;
                            StringBuilder sb = new StringBuilder();
                            location3 = location2;
                            try {
                                try {
                                    try {
                                        sb.append((String) cls3.getMethod(wjjjjj.m6266b043704370437("Mθη\u0018\u001b\u001a)βα\u0012\u0015\u0014#ά", (char) 148, (char) 2), String.class, cls2, cls2, cls2).invoke(null, "FCQ(<MM$F96H<A?wwm\u0007k", (char) 243, (char) 171, (char) 2));
                                        sb.append(next);
                                        kkmkkk.i(str2, sb.toString());
                                        if (this.f1165b041204120412 == gggdgg.COARSE) {
                                            c = 223;
                                            try {
                                                if (!next.equals((String) cls3.getMethod(wjjjjj.m6267b043704370437("Aʮ\r\u0010\u000f\u001eʩʨʧ\u0006\t\b\u0017ʢ", (char) 243, (char) 171, (char) 2), String.class, cls2, cls2).invoke(null, "-#13*,$", (char) 223, (char) 5))) {
                                                }
                                                c4 = 3;
                                                c2 = 241;
                                                c3 = 138;
                                            } catch (InvocationTargetException e5) {
                                                throw e5.getCause();
                                            }
                                        } else {
                                            c = 223;
                                        }
                                        Location lastKnownLocation = locationManager2.getLastKnownLocation(next);
                                        if (lastKnownLocation != null) {
                                            StringBuilder sb2 = new StringBuilder();
                                            try {
                                                sb2.append((String) cls3.getMethod(wjjjjj.m6266b043704370437("!ʎlon}ʉʈʇehgvʂ", c, (char) 5), String.class, cls2, cls2).invoke(null, "ZWe<Paa8ZMJ\\PUS\f\f\u0002\u001b\u007f", 'F', (char) 5));
                                                sb2.append(lastKnownLocation.getProvider());
                                                try {
                                                    sb2.append((String) cls3.getMethod(wjjjjj.m6266b043704370437("qӜAFGXӡӢӣHMN_Ө", (char) 142, (char) 0), String.class, cls2, cls2).invoke(null, "f", 'S', (char) 2));
                                                    sb2.append(lastKnownLocation.getLatitude());
                                                    locationManager = locationManager2;
                                                    try {
                                                        sb2.append((String) cls3.getMethod(wjjjjj.m6267b043704370437(",ЖЕvyx\bАЏpsr\u0002Њ", (char) 20, '\"', (char) 2), String.class, cls2, cls2, cls2).invoke(null, "\u0004", (char) 20, '\"', (char) 2));
                                                        sb2.append(lastKnownLocation.getLongitude());
                                                        try {
                                                            sb2.append((String) cls3.getMethod(wjjjjj.m6266b043704370437("\u000fϹZ]\\kϴϳϲSVUdϭ", 'S', (char) 2), String.class, cls2, cls2).invoke(null, "I", (char) 142, (char) 0));
                                                            sb2.append(lastKnownLocation.getAccuracy());
                                                            kkmkkk.i(str2, sb2.toString());
                                                            float accuracy = lastKnownLocation.getAccuracy();
                                                            long time = lastKnownLocation.getTime();
                                                            cls = cls3;
                                                            try {
                                                                long j2 = this.f1161b04120412041204120412;
                                                                if (time > j2 && accuracy < f) {
                                                                    f = accuracy;
                                                                } else if (time < j2) {
                                                                    int i = f1159b0412041204120412;
                                                                    if (((f1160b041204120412 + i) * i) % m6046b044B044B044B044B044B() != f1156b0412041204120412) {
                                                                        f1159b0412041204120412 = m6052b044B044B044B044B();
                                                                        f1156b0412041204120412 = 46;
                                                                    }
                                                                    int i2 = f1159b0412041204120412;
                                                                    if ((i2 * (f1160b041204120412 + i2)) % f1158b0412041204120412 != 0) {
                                                                        f1159b0412041204120412 = m6052b044B044B044B044B();
                                                                        f1156b0412041204120412 = 13;
                                                                    }
                                                                    if (f != Float.MAX_VALUE || time <= j) {
                                                                    }
                                                                    cls3 = cls;
                                                                    it2 = it;
                                                                    locationManager2 = locationManager;
                                                                    c4 = 3;
                                                                    c2 = 241;
                                                                    c3 = 138;
                                                                }
                                                                j = time;
                                                                location2 = lastKnownLocation;
                                                                cls3 = cls;
                                                                it2 = it;
                                                                locationManager2 = locationManager;
                                                                c4 = 3;
                                                                c2 = 241;
                                                                c3 = 138;
                                                            } catch (SecurityException e6) {
                                                                e = e6;
                                                                location2 = location3;
                                                                kkmkkk.mkmkkk.d(f1157b0412041204120412, (String) cls.getMethod(wjjjjj.m6266b043704370437("Pһ %&7ӀӁӂ',->Ӈ", 'm', (char) 0), String.class, cls2, cls2).invoke(null, "CbUc\u0012eY[kj]\u0019am]krhnh\"siwsp{|szz-\n\r", 'm', (char) 0), e.toString());
                                                                xkxkkx.m6903b0428(e);
                                                                return location2;
                                                            }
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
                                        } else {
                                            locationManager = locationManager2;
                                            cls = cls3;
                                        }
                                        location2 = location3;
                                        cls3 = cls;
                                        it2 = it;
                                        locationManager2 = locationManager;
                                        c4 = 3;
                                        c2 = 241;
                                        c3 = 138;
                                    } catch (Exception e11) {
                                        e = e11;
                                        location = location3;
                                        kkmkkk.i(f1157b0412041204120412, e.toString());
                                        return location;
                                    }
                                } catch (SecurityException e12) {
                                    e = e12;
                                    cls = cls3;
                                }
                            } catch (InvocationTargetException e13) {
                                throw e13.getCause();
                            }
                        }
                        location2 = location3;
                        it2 = it;
                        c4 = 3;
                        c2 = 241;
                        c3 = 138;
                    } catch (SecurityException e14) {
                        e = e14;
                    } catch (Exception e15) {
                        e = e15;
                        location3 = location2;
                    }
                }
                return location2;
            } catch (SecurityException e16) {
                e = e16;
                cls = cls3;
                location2 = null;
            } catch (Exception e17) {
                e = e17;
                location = null;
            }
        } catch (InvocationTargetException e18) {
            throw e18.getCause();
        }
    }

    /* JADX INFO: renamed from: bыыы044B044B044Bы, reason: contains not printable characters */
    public static int m6055b044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bыыыыыы044B, reason: contains not printable characters */
    private void m6056b044B() throws Exception {
        IntentFilter intentFilter = new IntentFilter();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("3Ҟ\u0003\b\t\u001aңҤҥ\n\u000f\u0010!Ҫ", '(', (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                intentFilter.addAction((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, ")5*73,&n.$2j\u001f*('ey\u0005\u0003\u0002wt\u0005x\u0005v\u0001\u0005\nlphtli", (char) 28, (char) 5));
                this.f1171b04120412.registerReceiver(new gdgdgg(), intentFilter);
                if (this.f1170b04120412) {
                    IntentFilter intentFilter2 = new IntentFilter();
                    try {
                        intentFilter2.addAction((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("*ДГtwv\u0006ЎЍnqp\u007fЈ", (char) 28, (char) 5), String.class, cls, cls, cls).invoke(null, "\u0012 \u0017&$\u001f\u001be\"(/!+2l!$6,33s\t\t\u001d\u001e\u0010\u001e&-\u001b\u001f(", (char) 234, 'D', (char) 3));
                        try {
                            intentFilter2.addAction((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0013ռbghyցւփino\u0001ֈ", (char) 234, 'D', (char) 3), String.class, cls, cls).invoke(null, "8D9FB;5}8<A19>v)*:.31o\u0003\u0001\u0013\u0012\u0002\u000e\u0014\u0019\b\u0003w\u000f", ')', (char) 2));
                            try {
                                intentFilter2.addAction((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("9У\u0005\b\u0007\u0016ОНМ}\u0001\u007f\u000fЗ", ')', (char) 2), String.class, cls, cls).invoke(null, "2@7FD?;\u0006BHOAKR\rADVLSS\u0014(+=3::L>>G6DR7DDE=<N@@", '(', (char) 1));
                                dggdgg dggdggVar = new dggdgg();
                                int i = f1159b0412041204120412;
                                if (((f1160b041204120412 + i) * i) % f1158b0412041204120412 != f1156b0412041204120412) {
                                    f1159b0412041204120412 = 90;
                                    f1156b0412041204120412 = 56;
                                }
                                this.f1171b04120412.registerReceiver(dggdggVar, intentFilter2);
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
            } catch (Exception e4) {
                throw e4;
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX INFO: renamed from: b044B044B044B044B044B044Bы, reason: contains not printable characters */
    public boolean m6057b044B044B044B044B044B044B() {
        boolean z = this.f1163b041204120412;
        int i = f1159b0412041204120412;
        int i2 = f1160b041204120412;
        int i3 = i + i2;
        if ((i * (i2 + i)) % f1158b0412041204120412 != 0) {
            f1159b0412041204120412 = m6052b044B044B044B044B();
            f1156b0412041204120412 = 14;
        }
        if ((i3 * f1159b0412041204120412) % f1158b0412041204120412 != f1156b0412041204120412) {
            f1159b0412041204120412 = m6052b044B044B044B044B();
            f1156b0412041204120412 = m6052b044B044B044B044B();
        }
        return z;
    }

    /* JADX INFO: renamed from: b044B044Bы044B044B044Bы, reason: contains not printable characters */
    public void m6058b044B044B044B044B044B() {
        LocationManager locationManager = this.f1168b041204120412;
        if (!m6050b044B044B044B044B044B() || locationManager == null) {
            return;
        }
        try {
            locationManager.removeUpdates(this.f1162b0412041204120412);
            int i = f1159b0412041204120412;
            if ((i * (f1160b041204120412 + i)) % f1158b0412041204120412 != 0) {
                f1159b0412041204120412 = m6052b044B044B044B044B();
                f1156b0412041204120412 = 85;
            }
        } catch (SecurityException e) {
            String str = f1157b0412041204120412;
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("{եKPQbժիլRWXiձ", AbstractJsonLexerKt.END_LIST, (char) 4);
            Class cls = Character.TYPE;
            try {
                kkmkkk.mkmkkk.d(str, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "n\u000e\u0001\u000f=\u0011\u0005\u0007\u0017\u0016\tD\r\u0019\t\u0017\u001e\u0014\u001a\u0014M\u001f\u0015#\u001f\u001c'(\u001f&&X58", Character.valueOf(AbstractJsonLexerKt.END_LIST), (char) 4), e.toString());
                xkxkkx.m6903b0428(e);
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (Exception e3) {
            String str2 = f1157b0412041204120412;
            String string = e3.toString();
            int i2 = f1159b0412041204120412;
            if ((i2 * (f1160b041204120412 + i2)) % f1158b0412041204120412 != 0) {
                f1159b0412041204120412 = 91;
                f1156b0412041204120412 = 26;
            }
            kkmkkk.i(str2, string);
        }
    }

    /* JADX INFO: renamed from: b044B044Bыыыы044B, reason: contains not printable characters */
    public void m6059b044B044B044B(boolean z) {
        try {
            throw null;
        } catch (Exception unused) {
            int iM6052b044B044B044B044B = m6052b044B044B044B044B();
            f1159b0412041204120412 = iM6052b044B044B044B044B;
            this.f1170b04120412 = z;
            if ((iM6052b044B044B044B044B * (f1160b041204120412 + iM6052b044B044B044B044B)) % f1158b0412041204120412 != 0) {
                f1159b0412041204120412 = 39;
                f1156b0412041204120412 = 94;
            }
        }
    }

    /* JADX INFO: renamed from: bыы044Bыыы044B, reason: contains not printable characters */
    public void m6060b044B044B(boolean z) {
        if (!xxxxkk.xkkxxk.m7034b041E041E041E() || !xxxxkk.xkkxxk.m7037b041E041E()) {
            this.f1163b041204120412 = false;
            int i = f1159b0412041204120412;
            if (((f1160b041204120412 + i) * i) % f1158b0412041204120412 != f1156b0412041204120412) {
                f1159b0412041204120412 = 61;
                f1156b0412041204120412 = m6052b044B044B044B044B();
            }
            if ((i * (f1160b041204120412 + i)) % f1158b0412041204120412 != 0) {
                f1159b0412041204120412 = m6052b044B044B044B044B();
                f1156b0412041204120412 = 32;
            }
        }
        this.f1163b041204120412 = z;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ddgddg
    public void config(Config config) throws Exception {
        Context context;
        int i = f1159b0412041204120412;
        if (((f1160b041204120412 + i) * i) % f1158b0412041204120412 != f1156b0412041204120412) {
            f1159b0412041204120412 = 71;
            f1156b0412041204120412 = m6052b044B044B044B044B();
        }
        m6060b044B044B(config.m5930b0428());
        m6059b044B044B044B(config.m5925b0435043504350435());
        long jM5940b043504350435 = config.m5940b043504350435();
        long jM5943b04350435 = config.m5943b04350435();
        int iM5923b0435043504350435 = config.m5923b0435043504350435();
        kkxkxx.kkkxxx kkkxxxVarM5922b0435043504350435 = config.m5922b0435043504350435();
        if (kkkxxxVarM5922b0435043504350435 == null || (context = kkkxxxVarM5922b0435043504350435.f1802b041B041B041B) == null) {
            return;
        }
        if (((m6052b044B044B044B044B() + f1160b041204120412) * m6052b044B044B044B044B()) % f1158b0412041204120412 != f1156b0412041204120412) {
            f1156b0412041204120412 = m6052b044B044B044B044B();
        }
        m6053b044B044B(context, jM5940b043504350435, jM5943b04350435, iM5923b0435043504350435);
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ddgddg
    public ggdgdg.GenericLocation getLocation() {
        Location locationM6156b044B044B044B;
        ggdgdg.GenericLocation genericLocation = this.f1164b041204120412;
        if (genericLocation != null) {
            return genericLocation;
        }
        if (this.f1162b0412041204120412 != null) {
            boolean z = this.f1163b041204120412;
            int iM6052b044B044B044B044B = (m6052b044B044B044B044B() + f1160b041204120412) * m6052b044B044B044B044B();
            int i = f1158b0412041204120412;
            if (iM6052b044B044B044B044B % i != f1156b0412041204120412) {
                int i2 = f1159b0412041204120412;
                if (((f1160b041204120412 + i2) * i2) % i != m6048b044B044B044B044B()) {
                    f1159b0412041204120412 = m6052b044B044B044B044B();
                    f1156b0412041204120412 = 72;
                }
                f1159b0412041204120412 = 79;
                f1156b0412041204120412 = 35;
            }
            if (z && (locationM6156b044B044B044B = this.f1162b0412041204120412.m6156b044B044B044B()) != null && (locationM6156b044B044B044B.getLatitude() != FolioConstants.AMOUNT_ZERO || locationM6156b044B044B044B.getLongitude() != FolioConstants.AMOUNT_ZERO)) {
                return kkxkxx.m6530b042D042D042D042D(locationM6156b044B044B044B, false);
            }
        }
        return null;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ddgddg
    public void pause() throws Exception {
        if (!this.f1163b041204120412 || this.f1166b04120412) {
            return;
        }
        boolean zM6047b044B044B044B044B044B = m6047b044B044B044B044B044B();
        Class cls = Character.TYPE;
        if (zM6047b044B044B044B044B044B) {
            this.f1172b04120412.m6803b044B044B(true);
            try {
                kkmkkk.i(f1157b0412041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Aʮ\r\u0010\u000f\u001eʩʨʧ\u0006\t\b\u0017ʢ", (char) 235, (char) 179, (char) 2), String.class, cls, cls).invoke(null, ">.A>/-g\r\u001b\u0018\t\u0007a-/\"\u001f1%*(X+\u001c(+\u001d\u0016\u0017$", (char) 152, (char) 5));
                int i = f1159b0412041204120412;
                if ((i * (f1160b041204120412 + i)) % f1158b0412041204120412 != 0) {
                    f1159b0412041204120412 = 12;
                    f1156b0412041204120412 = m6052b044B044B044B044B();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } else {
            m6058b044B044B044B044B044B();
            String str = f1157b0412041204120412;
            int iM6052b044B044B044B044B = m6052b044B044B044B044B();
            if ((iM6052b044B044B044B044B * (f1160b041204120412 + iM6052b044B044B044B044B)) % f1158b0412041204120412 != 0) {
                f1159b0412041204120412 = 64;
                f1156b0412041204120412 = 70;
            }
            try {
                kkmkkk.i(str, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("0̛̜z}|\f̖̕twv\u0006̐", (char) 152, (char) 5), String.class, cls, cls, cls).invoke(null, "O?RO@>x&&$\u0002\u001a(%\u0016\u0014n:</,>275e8)58*#$1", (char) 235, (char) 179, (char) 2));
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        this.f1166b04120412 = true;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ddgddg
    public void resume() throws Exception {
        if (this.f1163b041204120412 && this.f1166b04120412) {
            int i = f1159b0412041204120412;
            if (((f1160b041204120412 + i) * i) % f1158b0412041204120412 != f1156b0412041204120412) {
                f1159b0412041204120412 = 25;
                f1156b0412041204120412 = m6052b044B044B044B044B();
            }
            boolean zM6047b044B044B044B044B044B = m6047b044B044B044B044B044B();
            Class cls = Character.TYPE;
            if (zM6047b044B044B044B044B044B) {
                try {
                    kkmkkk.i(f1157b0412041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("RԼԽ#():ՂՃ)./@Ո", (char) 238, (char) 0), String.class, cls, cls, cls).invoke(null, "3%23*%)!X}\f\tywR\u001e \u0013\u0010\"\u0016\u001b\u0019I\u001c\r\u0019\u001c\u000e\u0007\b\u0015", 'f', 'X', (char) 2));
                    int i2 = f1159b0412041204120412;
                    if ((i2 * (f1160b041204120412 + i2)) % f1158b0412041204120412 != 0) {
                        f1159b0412041204120412 = m6052b044B044B044B044B();
                        f1156b0412041204120412 = m6052b044B044B044B044B();
                    }
                    this.f1172b04120412.m6803b044B044B(false);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            } else {
                try {
                    kkmkkk.i(f1157b0412041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("#Ύnqp\u007fΉΈ·gjix\u0382", 'f', 'X', (char) 2), String.class, cls, cls).invoke(null, "bVeha^d^\u0018GII)CSREE\"oshg{qxx+\u007fr\u0001\u0006ytw\u0007", (char) 238, (char) 0));
                    m6049b044B044B();
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                } catch (Exception e4) {
                    throw e4;
                }
            }
            this.f1166b04120412 = false;
        }
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ddgddg
    public void setLocation(ggdgdg.GenericLocation genericLocation) {
        if (genericLocation == null) {
            this.f1164b041204120412 = null;
            return;
        }
        int i = f1159b0412041204120412;
        if (((f1160b041204120412 + i) * i) % m6046b044B044B044B044B044B() != f1156b0412041204120412) {
            int iM6052b044B044B044B044B = m6052b044B044B044B044B();
            f1159b0412041204120412 = iM6052b044B044B044B044B;
            if ((iM6052b044B044B044B044B * (f1160b041204120412 + iM6052b044B044B044B044B)) % f1158b0412041204120412 != 0) {
                f1159b0412041204120412 = 36;
                f1156b0412041204120412 = 58;
            }
            f1156b0412041204120412 = m6052b044B044B044B044B();
        }
        this.f1164b041204120412 = genericLocation;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ddgddg
    public void unregister() throws Exception {
        boolean z = this.f1163b041204120412;
        int iM6052b044B044B044B044B = m6052b044B044B044B044B();
        if ((iM6052b044B044B044B044B * (f1160b041204120412 + iM6052b044B044B044B044B)) % f1158b0412041204120412 != 0) {
            f1159b0412041204120412 = m6052b044B044B044B044B();
            f1156b0412041204120412 = 71;
        }
        if (z) {
            m6058b044B044B044B044B044B();
            int i = f1159b0412041204120412;
            if (((f1160b041204120412 + i) * i) % f1158b0412041204120412 != f1156b0412041204120412) {
                f1159b0412041204120412 = 35;
                f1156b0412041204120412 = m6052b044B044B044B044B();
            }
            this.f1162b0412041204120412 = null;
            mkmmmm mkmmmmVar = this.f1172b04120412;
            if (!m6047b044B044B044B044B044B() || mkmmmmVar == null) {
                return;
            }
            mkmmmmVar.m6802b044B044B();
        }
    }
}
