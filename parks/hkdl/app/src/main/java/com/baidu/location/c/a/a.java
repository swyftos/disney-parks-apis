package com.baidu.location.c.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.baidu.location.c.g;
import com.baidu.location.c.i;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a implements com.baidu.location.c.c.a {
    private static Class<?> c;
    public static int d;
    private b t;
    private c u;
    private d v;
    private Context w;
    private int e = 30;
    private int f = -1;
    private AtomicInteger g = new AtomicInteger(0);
    private float h = 0.2f;
    private boolean i = true;
    private boolean j = false;
    private TelephonyManager k = null;
    private TelephonyManager l = null;
    private TelephonyManager m = null;
    private SubscriptionManager n = null;
    private com.baidu.location.c.b o = new com.baidu.location.c.b();
    private com.baidu.location.c.b p = null;
    private List<com.baidu.location.c.b> q = null;
    private Executor r = null;
    private e s = null;
    private boolean x = false;
    public int y = 0;
    private boolean z = false;
    private long A = 0;
    private long B = 0;
    private boolean C = false;
    private boolean D = true;
    private boolean E = false;
    private Handler F = null;
    private int G = -1;
    private int H = -1;
    private final Object I = new Object();
    private long J = 0;
    private List<com.baidu.location.c.b> K = null;
    private List<CellInfo> L = null;
    private AtomicInteger M = new AtomicInteger(1000);

    /* JADX INFO: renamed from: com.baidu.location.c.a.a$a, reason: collision with other inner class name */
    class RunnableC0076a implements Runnable {
        RunnableC0076a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a.this.g();
                synchronized (a.this.I) {
                    try {
                        a.this.I.notifyAll();
                        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                            i.i().a("update mCellInfo completed");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e) {
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    i.i().a("handleCellInfo error = " + e);
                }
            }
        }
    }

    private class b extends TelephonyManager.CellInfoCallback {
        private b() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (!com.baidu.location.c.c.a.b || i.i().a(list)) {
                a.this.j();
            }
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i, Throwable th2) {
            if (th2 != null) {
                th2.printStackTrace();
            }
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("cell onError = " + i);
            }
        }

        /* synthetic */ b(a aVar, RunnableC0076a runnableC0076a) {
            this();
        }
    }

    private class c extends TelephonyManager.CellInfoCallback {
        private c() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            boolean z = com.baidu.location.c.c.a.a;
            if (z && com.baidu.location.c.c.a.b) {
                i.i().a("onCellInfo");
            }
            if (list == null) {
                return;
            }
            boolean z2 = com.baidu.location.c.c.a.b;
            if (!z2 || i.i().a(list)) {
                if (z && z2) {
                    i.i().a("request sim1 cellInfo");
                }
                if (a.this.C) {
                    a aVar = a.this;
                    aVar.D = !aVar.D;
                }
                if (!a.this.C || a.this.D) {
                    a.this.j();
                }
            }
        }

        /* synthetic */ c(a aVar, RunnableC0076a runnableC0076a) {
            this();
        }
    }

    private class d extends TelephonyManager.CellInfoCallback {
        private d() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            boolean z = com.baidu.location.c.c.a.b;
            if (!z || i.i().a(list)) {
                if (com.baidu.location.c.c.a.a && z) {
                    i.i().a("request sim2 cellInfo");
                }
                if (a.this.C) {
                    a aVar = a.this;
                    aVar.D = !aVar.D;
                }
                if (!a.this.C || a.this.D) {
                    a.this.j();
                }
            }
        }

        /* synthetic */ d(a aVar, RunnableC0076a runnableC0076a) {
            this();
        }
    }

    private class e extends PhoneStateListener {

        /* JADX INFO: renamed from: com.baidu.location.c.a.a$e$a, reason: collision with other inner class name */
        class RunnableC0077a implements Runnable {
            RunnableC0077a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                        i.i().a("cell received cellinfo change");
                    }
                    a.this.g();
                } catch (Exception e) {
                    if (com.baidu.location.c.c.a.a) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public e() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            a.this.F.post(new RunnableC0077a());
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            com.baidu.location.c.b bVar;
            int cdmaDbm;
            if (a.this.o != null) {
                if (a.this.o.i != 'g') {
                    if (a.this.o.i == 'c') {
                        bVar = a.this.o;
                        cdmaDbm = signalStrength.getCdmaDbm();
                    }
                    if (com.baidu.location.c.c.a.a || !com.baidu.location.c.c.a.b) {
                    }
                    i.i().a("cell strength===== cell singal strength changed : " + a.this.o.h);
                    return;
                }
                bVar = a.this.o;
                cdmaDbm = signalStrength.getGsmSignalStrength();
                bVar.h = cdmaDbm;
                if (com.baidu.location.c.c.a.a) {
                }
            }
        }
    }

    private static class f {
        private static a a = new a();
    }

    private static int a(CellIdentityNr cellIdentityNr) {
        try {
            int iA = com.baidu.location.c.c.b.a(cellIdentityNr, "getHwTac");
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a(" get hw tac = " + iA);
            }
            return iA;
        } catch (Throwable th2) {
            if (!com.baidu.location.c.c.a.a || !com.baidu.location.c.c.a.b) {
                return -1;
            }
            i.i().a(" get hw tac exception !" + th2);
            return -1;
        }
    }

    private static int b(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                        i.i().a(" pasrse mnrtac = " + strGroup);
                    }
                    try {
                        i = Integer.parseInt(strGroup);
                    } catch (Throwable th2) {
                        if (com.baidu.location.c.c.a.a) {
                            th2.printStackTrace();
                        }
                    }
                }
            }
            return i;
        }
    }

    private static int e(int i) {
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i;
    }

    private void h() {
        g gVarI;
        String str;
        String strA = com.baidu.location.c.c.b.a(this.w);
        if (strA == null) {
            return;
        }
        File file = new File(strA + File.separator + "lcvif2.dat");
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                long j = 0;
                randomAccessFile.seek(0L);
                long j2 = randomAccessFile.readLong();
                if (System.currentTimeMillis() - j2 > 60000) {
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                        i.i().a("cellbuffer System.currentTimeMillis() - time > 1 *60 *1000" + j2);
                    }
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                int i = 0;
                while (i < 3) {
                    long j3 = randomAccessFile.readLong();
                    int i2 = randomAccessFile.readInt();
                    int i3 = randomAccessFile.readInt();
                    int i4 = randomAccessFile.readInt();
                    long j4 = randomAccessFile.readLong();
                    int i5 = randomAccessFile.readInt();
                    boolean z = com.baidu.location.c.c.a.a;
                    if (z && com.baidu.location.c.c.a.b) {
                        i.i().a("cellbuffer cell info = " + j3 + " " + i2 + " " + i3 + " " + i4 + " " + j4 + " " + i5);
                    }
                    char c2 = i5 == 1 ? 'g' : (char) 0;
                    if (i5 == 2) {
                        c2 = 'c';
                    }
                    char c3 = c2;
                    if (j3 != j) {
                        com.baidu.location.c.b bVar = new com.baidu.location.c.b(i4, j4, i2, i3, 0, c3, -1);
                        bVar.g = j3;
                        if (bVar.b()) {
                            this.E = true;
                            this.q.add(bVar);
                        }
                        if (z && com.baidu.location.c.c.a.b) {
                            gVarI = i.i();
                            str = "loc cell " + b(bVar);
                            gVarI.a(str);
                        }
                    } else if (z && com.baidu.location.c.c.a.b) {
                        gVarI = i.i();
                        str = "loc cell time1 == 0";
                        gVarI.a(str);
                    }
                    i++;
                    j = j;
                }
                randomAccessFile.close();
            } catch (Exception e2) {
                if (com.baidu.location.c.c.a.a) {
                    e2.printStackTrace();
                }
                file.delete();
            }
        }
    }

    private void i() {
        List<com.baidu.location.c.b> list = this.q;
        if (list == null && this.p == null) {
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("cellbuffer mTrackList == null");
                return;
            }
            return;
        }
        if (list == null && this.p != null) {
            LinkedList linkedList = new LinkedList();
            this.q = linkedList;
            linkedList.add(this.p);
        }
        String strA = com.baidu.location.c.c.b.a(this.w);
        if (strA == null || this.q == null) {
            return;
        }
        File file = new File(strA + File.separator + "lcvif2.dat");
        int size = this.q.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.q.get(size - 1).g);
            randomAccessFile.writeInt(size);
            for (int i = 0; i < 3 - size; i++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i2 = 0; i2 < size; i2++) {
                randomAccessFile.writeLong(this.q.get(i2).g);
                randomAccessFile.writeInt(this.q.get(i2).c);
                randomAccessFile.writeInt(this.q.get(i2).d);
                randomAccessFile.writeInt(this.q.get(i2).a);
                randomAccessFile.writeLong(this.q.get(i2).b);
                if (this.q.get(i2).i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.q.get(i2).i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception e2) {
            if (com.baidu.location.c.c.a.a) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.F.post(new RunnableC0076a());
    }

    public HashSet<String> c(com.baidu.location.c.b bVar) {
        StringBuilder sb;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<com.baidu.location.c.b> listA = a(this.k, this.o);
            if (listA != null && !listA.isEmpty()) {
                for (com.baidu.location.c.b bVar2 : listA) {
                    if (!bVar2.k) {
                        int i = bVar2.a;
                        String string = "";
                        if (i != -1 && bVar2.b != -1) {
                            if (bVar.a != i) {
                                sb = new StringBuilder();
                                sb.append(bVar2.a);
                                sb.append("|");
                                sb.append(bVar2.b);
                            } else {
                                sb = new StringBuilder();
                                sb.append(bVar2.b);
                                sb.append("");
                            }
                            string = sb.toString();
                        }
                        hashSet.add(string);
                    }
                }
            } else if (com.baidu.location.c.c.a.a) {
                LogInstrumentation.d("getAllCellInfo", "=null");
            }
            return hashSet;
        } catch (Exception | NoSuchMethodError e2) {
            e2.printStackTrace();
            return hashSet;
        }
    }

    public com.baidu.location.c.b d(int i) {
        g gVarI;
        String str;
        com.baidu.location.c.b bVar;
        if (this.k != null) {
            try {
                g();
                boolean z = com.baidu.location.c.c.a.a;
                if (z && com.baidu.location.c.c.a.b) {
                    i.i().a(" lastDiffTime = " + this.B + ", diffTime = " + i);
                }
                if (this.z) {
                    if (i < Integer.MAX_VALUE) {
                        long j = i;
                        if (j != this.B) {
                            if (z && com.baidu.location.c.c.a.b) {
                                gVarI = i.i();
                                str = "diff time is changed";
                                gVarI.a(str);
                            }
                            e();
                        } else if (System.currentTimeMillis() - this.A > j) {
                            if (z && com.baidu.location.c.c.a.b) {
                                gVarI = i.i();
                                str = " over diff time";
                                gVarI.a(str);
                            }
                            e();
                        }
                    }
                    this.B = i;
                }
            } catch (Exception e2) {
                if (com.baidu.location.c.c.a.a) {
                    e2.printStackTrace();
                }
            }
        }
        com.baidu.location.c.b bVar2 = this.o;
        if (bVar2 != null && bVar2.e()) {
            this.p = null;
            this.p = new com.baidu.location.c.b(this.o);
        }
        com.baidu.location.c.b bVar3 = this.o;
        if (bVar3 != null && bVar3.d() && (bVar = this.p) != null) {
            com.baidu.location.c.b bVar4 = this.o;
            if (bVar4.i == 'g') {
                bVar4.d = bVar.d;
                bVar4.c = bVar.c;
            }
        }
        return this.o;
    }

    private int a(String str) {
        if (str == null || !str.contains("cl_s2")) {
            return -1;
        }
        try {
            Matcher matcher = Pattern.compile("cl_s2=[0-9]{1,}").matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("cl_s2=") + 6, strGroup.length()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00f5, please report this as an issue */
    @SuppressLint({"NewApi"})
    private String d(com.baidu.location.c.b bVar) {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = null;
        try {
            List<com.baidu.location.c.b> listA = a(this.k, this.o);
            if (listA != null && !listA.isEmpty()) {
                sb2.append("&nc=");
                HashSet hashSet = new HashSet();
                long j = bVar != null ? bVar.g : 0L;
                for (com.baidu.location.c.b bVar2 : listA) {
                    if (!bVar2.k) {
                        if (bVar2.a != -1 && bVar2.b != -1) {
                            String str = bVar2.a + "|" + bVar2.b;
                            if (!hashSet.contains(str)) {
                                hashSet.add(str);
                                sb2.append(bVar2.c);
                                sb2.append("|");
                                sb2.append(bVar2.d);
                                sb2.append("|");
                                sb2.append(bVar2.a);
                                sb2.append("|");
                                sb2.append(bVar2.b);
                                sb2.append("|");
                                sb2.append(bVar2.h);
                                sb2.append("|");
                                sb2.append(bVar2.g - j);
                                sb2.append(";");
                            }
                        }
                        if (bVar2.l == 6 && bVar2.p != null && bVar2.b()) {
                            if (sb3 == null) {
                                sb = new StringBuilder();
                                try {
                                    sb.append("&ncnr=");
                                    sb3 = sb;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sb3 = sb;
                                    if (com.baidu.location.c.c.a.a) {
                                        th.printStackTrace();
                                    }
                                    if (sb3 == null) {
                                        return sb2.toString();
                                    }
                                    return sb2.toString() + sb3.toString();
                                }
                            }
                            try {
                                sb3.append(f(bVar2));
                                sb3.append("_");
                                sb3.append(bVar2.p);
                                sb3.append(";");
                            } catch (Throwable th3) {
                                th = th3;
                                sb = sb3;
                                sb3 = sb;
                                if (com.baidu.location.c.c.a.a) {
                                    th.printStackTrace();
                                }
                                if (sb3 == null) {
                                    return sb2.toString();
                                }
                                return sb2.toString() + sb3.toString();
                            }
                        }
                    }
                }
            } else if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("getAllCellInfo = null");
            }
        } catch (Throwable th4) {
            th = th4;
        }
        if (sb3 == null) {
            return sb2.toString();
        }
        return sb2.toString() + sb3.toString();
    }

    private String f(com.baidu.location.c.b bVar) {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(bVar.c), Integer.valueOf(bVar.d), Integer.valueOf(bVar.a), Long.valueOf(bVar.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g() {
        CellLocation cellLocation;
        try {
            com.baidu.location.c.b bVarA = a(this.o, this.k);
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b && bVarA != null) {
                i.i().a("new cell api = " + f(bVarA));
            }
            if (bVarA != null) {
                g(bVarA);
            }
            int i = this.f;
            if (i < 0 || Build.VERSION.SDK_INT <= i) {
                if (bVarA == null || !bVarA.b()) {
                    try {
                        cellLocation = this.k.getCellLocation();
                    } catch (Throwable unused) {
                        cellLocation = null;
                    }
                    com.baidu.location.c.b bVarA2 = cellLocation != null ? a(cellLocation) : null;
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b && bVarA2 != null) {
                        i.i().a(" old cell api = " + f(bVarA2));
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public com.baidu.location.c.b b(com.baidu.location.c.b bVar, TelephonyManager telephonyManager) {
        return a(bVar, telephonyManager);
    }

    public void c(int i) {
        this.M.set(i);
    }

    public static a a() {
        return f.a;
    }

    private String e(com.baidu.location.c.b bVar) {
        StringBuffer stringBuffer = new StringBuffer(BmTrackAnimation.TRACK_MOVE_FORWARD);
        stringBuffer.append("&nw2=");
        stringBuffer.append(bVar.i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(bVar.c), Integer.valueOf(bVar.d), Integer.valueOf(bVar.a), Long.valueOf(bVar.b), Integer.valueOf(bVar.h), Integer.valueOf(bVar.l), Long.valueOf(bVar.g)));
        if (bVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(bVar.j);
        }
        if (bVar.p != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(bVar.p);
        }
        return stringBuffer.toString();
    }

    private void f() {
        if (this.t == null) {
            this.t = new b(this, null);
        }
        Executor executor = this.r;
        if (executor != null) {
            this.k.requestCellInfoUpdate(executor, this.t);
        }
    }

    private void g(com.baidu.location.c.b bVar) {
        com.baidu.location.c.b bVar2;
        com.baidu.location.c.b bVar3 = this.o;
        if (bVar.b() && ((bVar2 = this.o) == null || !bVar2.a(bVar) || a(this.o, bVar))) {
            this.o = bVar;
        }
        if (bVar.b()) {
            if (bVar3 == null || !bVar3.a(bVar)) {
                if (!bVar.b()) {
                    List<com.baidu.location.c.b> list = this.q;
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = this.q.size();
                com.baidu.location.c.b bVar4 = size == 0 ? null : this.q.get(size - 1);
                if (bVar4 != null) {
                    long j = bVar4.b;
                    com.baidu.location.c.b bVar5 = this.o;
                    if (j == bVar5.b && bVar4.a == bVar5.a) {
                        return;
                    }
                }
                this.q.add(this.o);
                if (this.q.size() > 3) {
                    this.q.remove(0);
                }
                if (this.j) {
                    i();
                }
                this.E = false;
            }
        }
    }

    public String b(com.baidu.location.c.b bVar) {
        int i;
        if (bVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(BmTrackAnimation.TRACK_MOVE_FORWARD);
        stringBuffer.append("&nw=");
        stringBuffer.append(bVar.i);
        Locale locale = Locale.CHINA;
        stringBuffer.append(String.format(locale, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(bVar.c), Integer.valueOf(bVar.d), Integer.valueOf(bVar.a), Long.valueOf(bVar.b), Integer.valueOf(bVar.h)));
        if (bVar.e < Integer.MAX_VALUE && (i = bVar.f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(locale, "&cdmall=%.6f|%.6f", Double.valueOf(((double) i) / 14400.0d), Double.valueOf(((double) bVar.e) / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(bVar.g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(bVar.m);
        stringBuffer.append("&clp=");
        stringBuffer.append(bVar.l);
        if (bVar.p != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(bVar.p);
        }
        if (bVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(bVar.j);
        }
        try {
            List<com.baidu.location.c.b> list = this.q;
            if (list != null && list.size() > 0) {
                int size = this.q.size();
                stringBuffer.append("&clt=");
                for (int i2 = 0; i2 < size; i2++) {
                    com.baidu.location.c.b bVar2 = this.q.get(i2);
                    if (bVar2 != null) {
                        int i3 = bVar2.c;
                        if (i3 != bVar.c) {
                            stringBuffer.append(i3);
                        }
                        stringBuffer.append("|");
                        int i4 = bVar2.d;
                        if (i4 != bVar.d) {
                            stringBuffer.append(i4);
                        }
                        stringBuffer.append("|");
                        int i5 = bVar2.a;
                        if (i5 != bVar.a) {
                            stringBuffer.append(i5);
                        }
                        stringBuffer.append("|");
                        long j = bVar2.b;
                        if (j != bVar.b) {
                            stringBuffer.append(j);
                        }
                        stringBuffer.append("|");
                        stringBuffer.append((System.currentTimeMillis() - bVar2.g) / 1000);
                        stringBuffer.append(";");
                    }
                }
            }
        } catch (Exception e2) {
            if (com.baidu.location.c.c.a.a) {
                e2.printStackTrace();
            }
        }
        if (this.y > 100) {
            this.y = 0;
        }
        int i10 = this.y + (d << 8);
        boolean z = com.baidu.location.c.c.a.a;
        if (z && com.baidu.location.c.c.a.b) {
            i.i().a("sim state:" + this.y + "," + i10);
        }
        stringBuffer.append("&cs=" + i10);
        String str = bVar.n;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (z && com.baidu.location.c.c.a.b) {
            i.i().a("cell sb.toString() = " + stringBuffer.toString());
        }
        return stringBuffer.toString();
    }

    public boolean c() {
        return this.E;
    }

    public synchronized List<CellInfo> d() {
        return this.L;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02df A[Catch: Exception -> 0x01df, PHI: r14
  0x02df: PHI (r14v26 android.telephony.CellIdentityNr) = 
  (r14v25 android.telephony.CellIdentityNr)
  (r14v40 android.telephony.CellIdentityNr)
  (r14v40 android.telephony.CellIdentityNr)
  (r14v40 android.telephony.CellIdentityNr)
 binds: [B:104:0x02db, B:97:0x02b6, B:99:0x02ba, B:100:0x02bc] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02e3 A[Catch: Exception -> 0x01df, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02f2 A[Catch: Exception -> 0x01df, TRY_LEAVE, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0310 A[Catch: Exception -> 0x01df, TRY_LEAVE, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x032e A[Catch: Exception -> 0x01df, TRY_LEAVE, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0342 A[Catch: all -> 0x035f, TryCatch #8 {all -> 0x035f, blocks: (B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362), top: B:227:0x033a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0370 A[Catch: Exception -> 0x01df, TRY_LEAVE, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0380 A[Catch: all -> 0x039d, TryCatch #7 {all -> 0x039d, blocks: (B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0), top: B:225:0x0374, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ca A[Catch: Exception -> 0x01df, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03f0 A[Catch: Exception -> 0x01df, TRY_LEAVE, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0443  */
    /* JADX WARN: Code duplicated, block: B:176:0x044c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0454 A[Catch: Error -> 0x04b4, TRY_ENTER, TryCatch #6 {Error -> 0x04b4, blocks: (B:179:0x0454, B:181:0x0461, B:183:0x0465, B:186:0x04b8, B:188:0x04c1, B:189:0x04d1, B:200:0x055c, B:190:0x04da, B:192:0x04eb, B:194:0x04ef, B:195:0x053d, B:197:0x0546, B:199:0x054a), top: B:223:0x0452 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x04c1 A[Catch: Error -> 0x04b4, TryCatch #6 {Error -> 0x04b4, blocks: (B:179:0x0454, B:181:0x0461, B:183:0x0465, B:186:0x04b8, B:188:0x04c1, B:189:0x04d1, B:200:0x055c, B:190:0x04da, B:192:0x04eb, B:194:0x04ef, B:195:0x053d, B:197:0x0546, B:199:0x054a), top: B:223:0x0452 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x04da A[Catch: Error -> 0x04b4, TryCatch #6 {Error -> 0x04b4, blocks: (B:179:0x0454, B:181:0x0461, B:183:0x0465, B:186:0x04b8, B:188:0x04c1, B:189:0x04d1, B:200:0x055c, B:190:0x04da, B:192:0x04eb, B:194:0x04ef, B:195:0x053d, B:197:0x0546, B:199:0x054a), top: B:223:0x0452 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0316 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x02f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x02ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0374 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x033a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0260 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c6 A[Catch: Exception -> 0x01df, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0220 A[Catch: Exception -> 0x01df, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0224 A[Catch: Exception -> 0x01df, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02a7 A[Catch: Exception -> 0x01df, TRY_LEAVE, TryCatch #1 {Exception -> 0x01df, blocks: (B:57:0x01c2, B:59:0x01c6, B:61:0x01d1, B:63:0x01d5, B:66:0x01e3, B:93:0x029f, B:67:0x0220, B:69:0x0224, B:71:0x022f, B:73:0x0233, B:74:0x023c, B:83:0x025a, B:92:0x0278, B:89:0x0271, B:91:0x0275, B:80:0x0253, B:82:0x0257, B:94:0x02a7, B:105:0x02df, B:107:0x02e3, B:109:0x02e7, B:111:0x02f2, B:120:0x0310, B:129:0x032e, B:143:0x0370, B:157:0x03ae, B:161:0x03bb, B:162:0x03bd, B:164:0x03ca, B:165:0x03d0, B:167:0x03f0, B:169:0x03f4, B:154:0x03a7, B:156:0x03ab, B:140:0x0369, B:142:0x036d, B:126:0x0327, B:128:0x032b, B:117:0x0309, B:119:0x030d, B:104:0x02db, B:76:0x0242, B:122:0x0316, B:113:0x02f8, B:96:0x02ab, B:98:0x02b8, B:100:0x02bc, B:145:0x0374, B:147:0x0380, B:149:0x0384, B:152:0x03a0, B:131:0x033a, B:133:0x0342, B:135:0x0346, B:138:0x0362, B:85:0x0260), top: B:214:0x01c2, inners: #0, #2, #3, #4, #7, #8, #9 }] */
    private com.baidu.location.c.b a(CellInfo cellInfo, com.baidu.location.c.b bVar, TelephonyManager telephonyManager) {
        boolean z;
        int iIntValue;
        g gVarI;
        StringBuilder sb;
        String str;
        int i;
        CellIdentityNr cellIdentityNr;
        int iE;
        int iA;
        int iB;
        int tac;
        CellSignalStrengthNr cellSignalStrengthNr;
        CellIdentityTdscdma cellIdentity;
        long jElapsedRealtimeNanos;
        boolean z2;
        g gVarI2;
        StringBuilder sb2;
        long j;
        long jElapsedRealtime;
        boolean z3;
        int i2 = Build.VERSION.SDK_INT;
        com.baidu.location.c.b bVar2 = new com.baidu.location.c.b();
        try {
            if (!(cellInfo instanceof CellInfoGsm)) {
                z = false;
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                    boolean z4 = com.baidu.location.c.c.a.a;
                    if (z4 && com.baidu.location.c.c.a.b) {
                        i.i().a("CellInfoCdma");
                        i.i().a("lat = " + cellIdentity2.getLatitude());
                        i.i().a("lon = " + cellIdentity2.getLongitude());
                    }
                    bVar2.e = cellIdentity2.getLatitude();
                    bVar2.f = cellIdentity2.getLongitude();
                    bVar2.d = e(cellIdentity2.getSystemId());
                    bVar2.a = e(cellIdentity2.getNetworkId());
                    bVar2.b = e(cellIdentity2.getBasestationId());
                    bVar2.i = 'c';
                    bVar2.h = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    bVar2.l = 1;
                    bVar2.j = cellInfo.getCellConnectionStatus();
                    if (bVar == null || (i = bVar.c) <= 0) {
                        try {
                            String networkOperator = telephonyManager.getNetworkOperator();
                            if (networkOperator == null || networkOperator.length() <= 0 || networkOperator.length() < 3 || (iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue()) < 0) {
                                iIntValue = -1;
                            }
                        } catch (Exception e2) {
                            if (com.baidu.location.c.c.a.a) {
                                e2.printStackTrace();
                            }
                        }
                        if (iIntValue > 0) {
                            bVar2.c = iIntValue;
                            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                gVarI = i.i();
                                sb = new StringBuilder();
                                str = "cdma set old mcc = ";
                                sb.append(str);
                                sb.append(bVar2.c);
                                gVarI.a(sb.toString());
                            }
                        }
                    } else {
                        bVar2.c = i;
                        if (z4 && com.baidu.location.c.c.a.b) {
                            gVarI = i.i();
                            sb = new StringBuilder();
                            str = "cdma set old cellinfo mcc = ";
                            sb.append(str);
                            sb.append(bVar2.c);
                            gVarI.a(sb.toString());
                        }
                    }
                    z = true;
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                        i.i().a("CellInfoLte");
                    }
                    bVar2.c = e(cellIdentity3.getMcc());
                    bVar2.d = e(cellIdentity3.getMnc());
                    bVar2.a = e(cellIdentity3.getTac());
                    bVar2.b = e(cellIdentity3.getCi());
                    bVar2.i = 'g';
                    bVar2.h = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    bVar2.l = 3;
                }
                if (!z) {
                    try {
                        if (cellInfo instanceof CellInfoWcdma) {
                            CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                i.i().a("CellInfoWcdma");
                            }
                            bVar2.c = e(cellIdentity4.getMcc());
                            bVar2.d = e(cellIdentity4.getMnc());
                            bVar2.a = e(cellIdentity4.getLac());
                            bVar2.b = e(cellIdentity4.getCid());
                            bVar2.i = 'g';
                            bVar2.h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                            bVar2.l = 4;
                        } else {
                            if (cellInfo instanceof CellInfoTdscdma) {
                                cellIdentity = ((CellInfoTdscdma) cellInfo).getCellIdentity();
                                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                    i.i().a("CellInfoTdscdma");
                                }
                                if (cellIdentity.getMccString() != null) {
                                    try {
                                        bVar2.c = Integer.valueOf(cellIdentity.getMccString()).intValue();
                                    } catch (Throwable th2) {
                                        if (com.baidu.location.c.c.a.a) {
                                            th2.printStackTrace();
                                        }
                                    }
                                }
                                if (cellIdentity.getMncString() != null) {
                                    try {
                                        bVar2.d = Integer.valueOf(cellIdentity.getMncString()).intValue();
                                    } catch (Throwable th3) {
                                        if (com.baidu.location.c.c.a.a) {
                                            th3.printStackTrace();
                                        }
                                    }
                                }
                                bVar2.a = e(cellIdentity.getLac());
                                bVar2.b = e(cellIdentity.getCid());
                                bVar2.i = 'g';
                                bVar2.h = ((CellInfoTdscdma) cellInfo).getCellSignalStrength().getAsuLevel();
                                bVar2.l = 5;
                            } else if (cellInfo instanceof CellInfoNr) {
                                try {
                                    cellIdentityNr = (CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity();
                                    if (com.baidu.location.c.c.a.a || !com.baidu.location.c.c.a.b) {
                                        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                            i.i().a("CellInfoNr");
                                        }
                                        if (cellIdentityNr != null) {
                                            if (cellIdentityNr.getMccString() != null) {
                                                try {
                                                    bVar2.c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                                } catch (Throwable th4) {
                                                    if (com.baidu.location.c.c.a.a) {
                                                        th4.printStackTrace();
                                                    }
                                                }
                                                if (cellIdentityNr.getMncString() != null) {
                                                    try {
                                                        bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                                    } catch (Throwable th5) {
                                                        if (com.baidu.location.c.c.a.a) {
                                                            th5.printStackTrace();
                                                        }
                                                    }
                                                    iE = e(cellIdentityNr.getTac());
                                                    bVar2.a = iE;
                                                    if (iE == -1) {
                                                        try {
                                                            iA = a(cellIdentityNr);
                                                            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                                                i.i().a(" get nrtac for huawei = " + iA);
                                                            }
                                                            bVar2.a = e(iA);
                                                        } catch (Throwable th6) {
                                                            if (com.baidu.location.c.c.a.a) {
                                                                th6.printStackTrace();
                                                            }
                                                        }
                                                        if (bVar2.a == -1) {
                                                            try {
                                                                iB = b(cellIdentityNr.toString());
                                                                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                                                                    i.i().a(" get nrtac for samsung = " + iB);
                                                                }
                                                                bVar2.a = e(iB);
                                                            } catch (Throwable th7) {
                                                                if (com.baidu.location.c.c.a.a) {
                                                                    th7.printStackTrace();
                                                                }
                                                            }
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1 && tac != Integer.MAX_VALUE) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    } else {
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    }
                                                } else {
                                                    iE = e(cellIdentityNr.getTac());
                                                    bVar2.a = iE;
                                                    if (iE == -1) {
                                                        iA = a(cellIdentityNr);
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for huawei = " + iA);
                                                        }
                                                        bVar2.a = e(iA);
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    } else {
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    }
                                                }
                                            } else if (cellIdentityNr.getMncString() != null) {
                                                bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                                iE = e(cellIdentityNr.getTac());
                                                bVar2.a = iE;
                                                if (iE == -1) {
                                                    iA = a(cellIdentityNr);
                                                    if (com.baidu.location.c.c.a.a) {
                                                        i.i().a(" get nrtac for huawei = " + iA);
                                                    }
                                                    bVar2.a = e(iA);
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                } else {
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                }
                                            } else {
                                                iE = e(cellIdentityNr.getTac());
                                                bVar2.a = iE;
                                                if (iE == -1) {
                                                    iA = a(cellIdentityNr);
                                                    if (com.baidu.location.c.c.a.a) {
                                                        i.i().a(" get nrtac for huawei = " + iA);
                                                    }
                                                    bVar2.a = e(iA);
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                } else {
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i.i().a(" get cell nr = " + cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a("CellInfoNr");
                                        }
                                        if (cellIdentityNr != null) {
                                            if (cellIdentityNr.getMccString() != null) {
                                                bVar2.c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                                if (cellIdentityNr.getMncString() != null) {
                                                    bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                                    iE = e(cellIdentityNr.getTac());
                                                    bVar2.a = iE;
                                                    if (iE == -1) {
                                                        iA = a(cellIdentityNr);
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for huawei = " + iA);
                                                        }
                                                        bVar2.a = e(iA);
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    } else {
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    }
                                                } else {
                                                    iE = e(cellIdentityNr.getTac());
                                                    bVar2.a = iE;
                                                    if (iE == -1) {
                                                        iA = a(cellIdentityNr);
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for huawei = " + iA);
                                                        }
                                                        bVar2.a = e(iA);
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    } else {
                                                        if (bVar2.a == -1) {
                                                            iB = b(cellIdentityNr.toString());
                                                            if (com.baidu.location.c.c.a.a) {
                                                                i.i().a(" get nrtac for samsung = " + iB);
                                                            }
                                                            bVar2.a = e(iB);
                                                        }
                                                        tac = cellIdentityNr.getTac();
                                                        if (bVar2.a == -1) {
                                                            bVar2.a = tac;
                                                        }
                                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                            bVar2.b = cellIdentityNr.getNci();
                                                        }
                                                        bVar2.i = 'g';
                                                        bVar2.l = 6;
                                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                        if (bVar2.b()) {
                                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                        }
                                                    }
                                                }
                                            } else if (cellIdentityNr.getMncString() != null) {
                                                bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                                iE = e(cellIdentityNr.getTac());
                                                bVar2.a = iE;
                                                if (iE == -1) {
                                                    iA = a(cellIdentityNr);
                                                    if (com.baidu.location.c.c.a.a) {
                                                        i.i().a(" get nrtac for huawei = " + iA);
                                                    }
                                                    bVar2.a = e(iA);
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                } else {
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                }
                                            } else {
                                                iE = e(cellIdentityNr.getTac());
                                                bVar2.a = iE;
                                                if (iE == -1) {
                                                    iA = a(cellIdentityNr);
                                                    if (com.baidu.location.c.c.a.a) {
                                                        i.i().a(" get nrtac for huawei = " + iA);
                                                    }
                                                    bVar2.a = e(iA);
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                } else {
                                                    if (bVar2.a == -1) {
                                                        iB = b(cellIdentityNr.toString());
                                                        if (com.baidu.location.c.c.a.a) {
                                                            i.i().a(" get nrtac for samsung = " + iB);
                                                        }
                                                        bVar2.a = e(iB);
                                                    }
                                                    tac = cellIdentityNr.getTac();
                                                    if (bVar2.a == -1) {
                                                        bVar2.a = tac;
                                                    }
                                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                                        bVar2.b = cellIdentityNr.getNci();
                                                    }
                                                    bVar2.i = 'g';
                                                    bVar2.l = 6;
                                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                                    if (bVar2.b()) {
                                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th8.printStackTrace();
                                    cellIdentityNr = null;
                                }
                            }
                            if (com.baidu.location.c.c.a.a) {
                                e.printStackTrace();
                            }
                        }
                        bVar2.j = cellInfo.getCellConnectionStatus();
                    } catch (Exception e3) {
                        if (com.baidu.location.c.c.a.a) {
                            e3.printStackTrace();
                        }
                    }
                }
                if (cellInfo.isRegistered()) {
                    bVar2.k = true;
                }
                if (i2 >= 30) {
                    jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                    z3 = com.baidu.location.c.c.a.a;
                    if (z3 && com.baidu.location.c.c.a.b) {
                        i.i().a("new cell delta1 time(ms) = " + SystemClock.elapsedRealtime());
                        i.i().a("new cell delta2 time(ms) = " + cellInfo.getTimestampMillis());
                        i.i().a("new cell delta3 time(ms) = " + jElapsedRealtime);
                    }
                    bVar2.g = System.currentTimeMillis() - jElapsedRealtime;
                    if (z3) {
                        gVarI2 = i.i();
                        sb2 = new StringBuilder();
                        sb2.append("new cell time apilevel up 30 (ms) = ");
                        j = bVar2.g;
                        sb2.append(j);
                        gVarI2.a(sb2.toString());
                    }
                } else {
                    jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                    z2 = com.baidu.location.c.c.a.a;
                    if (z2 && com.baidu.location.c.c.a.b) {
                        i.i().a("new cell delta1 time(ns) = " + SystemClock.elapsedRealtimeNanos());
                        i.i().a("new cell delta2 time(ns) = " + cellInfo.getTimeStamp());
                        i.i().a("new cell delta3 time(ms) = " + jElapsedRealtimeNanos);
                    }
                    bVar2.g = System.currentTimeMillis() - jElapsedRealtimeNanos;
                    if (z2 && com.baidu.location.c.c.a.b) {
                        gVarI2 = i.i();
                        sb2 = new StringBuilder();
                        sb2.append("new cell time(ms) = ");
                        j = bVar2.g;
                        sb2.append(j);
                        gVarI2.a(sb2.toString());
                    }
                }
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    i.i().a("mcc = " + bVar2.c);
                    i.i().a("mnc = " + bVar2.d);
                    i.i().a("lac = " + bVar2.a);
                    i.i().a("cid = " + bVar2.b);
                    i.i().a("cs = " + bVar2.j);
                }
                return bVar2;
            }
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity5 = cellInfoGsm.getCellIdentity();
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("CellInfoGsm");
            }
            bVar2.c = e(cellIdentity5.getMcc());
            bVar2.d = e(cellIdentity5.getMnc());
            bVar2.a = e(cellIdentity5.getLac());
            bVar2.b = e(cellIdentity5.getCid());
            bVar2.i = 'g';
            bVar2.h = cellInfoGsm.getCellSignalStrength().getAsuLevel();
            bVar2.l = 2;
            if (i2 >= 30) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                z3 = com.baidu.location.c.c.a.a;
                if (z3) {
                    i.i().a("new cell delta1 time(ms) = " + SystemClock.elapsedRealtime());
                    i.i().a("new cell delta2 time(ms) = " + cellInfo.getTimestampMillis());
                    i.i().a("new cell delta3 time(ms) = " + jElapsedRealtime);
                }
                bVar2.g = System.currentTimeMillis() - jElapsedRealtime;
                if (z3) {
                    gVarI2 = i.i();
                    sb2 = new StringBuilder();
                    sb2.append("new cell time apilevel up 30 (ms) = ");
                    j = bVar2.g;
                    sb2.append(j);
                    gVarI2.a(sb2.toString());
                }
            } else {
                jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / 1000000;
                z2 = com.baidu.location.c.c.a.a;
                if (z2) {
                    i.i().a("new cell delta1 time(ns) = " + SystemClock.elapsedRealtimeNanos());
                    i.i().a("new cell delta2 time(ns) = " + cellInfo.getTimeStamp());
                    i.i().a("new cell delta3 time(ms) = " + jElapsedRealtimeNanos);
                }
                bVar2.g = System.currentTimeMillis() - jElapsedRealtimeNanos;
                if (z2) {
                    gVarI2 = i.i();
                    sb2 = new StringBuilder();
                    sb2.append("new cell time(ms) = ");
                    j = bVar2.g;
                    sb2.append(j);
                    gVarI2.a(sb2.toString());
                }
            }
        } catch (Error e4) {
            if (com.baidu.location.c.c.a.a) {
                e4.printStackTrace();
            }
            bVar2.g = System.currentTimeMillis();
        }
        bVar2.j = cellInfo.getCellConnectionStatus();
        z = true;
        if (!z) {
            if (cellInfo instanceof CellInfoWcdma) {
                CellIdentityWcdma cellIdentity6 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                if (com.baidu.location.c.c.a.a) {
                    i.i().a("CellInfoWcdma");
                }
                bVar2.c = e(cellIdentity6.getMcc());
                bVar2.d = e(cellIdentity6.getMnc());
                bVar2.a = e(cellIdentity6.getLac());
                bVar2.b = e(cellIdentity6.getCid());
                bVar2.i = 'g';
                bVar2.h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                bVar2.l = 4;
            } else {
                if (cellInfo instanceof CellInfoTdscdma) {
                    cellIdentity = ((CellInfoTdscdma) cellInfo).getCellIdentity();
                    if (com.baidu.location.c.c.a.a) {
                        i.i().a("CellInfoTdscdma");
                    }
                    if (cellIdentity.getMccString() != null) {
                        bVar2.c = Integer.valueOf(cellIdentity.getMccString()).intValue();
                    }
                    if (cellIdentity.getMncString() != null) {
                        bVar2.d = Integer.valueOf(cellIdentity.getMncString()).intValue();
                    }
                    bVar2.a = e(cellIdentity.getLac());
                    bVar2.b = e(cellIdentity.getCid());
                    bVar2.i = 'g';
                    bVar2.h = ((CellInfoTdscdma) cellInfo).getCellSignalStrength().getAsuLevel();
                    bVar2.l = 5;
                } else if (cellInfo instanceof CellInfoNr) {
                    cellIdentityNr = (CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity();
                    if (com.baidu.location.c.c.a.a) {
                        if (com.baidu.location.c.c.a.a) {
                            i.i().a("CellInfoNr");
                        }
                        if (cellIdentityNr != null) {
                            if (cellIdentityNr.getMccString() != null) {
                                bVar2.c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                if (cellIdentityNr.getMncString() != null) {
                                    bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                    iE = e(cellIdentityNr.getTac());
                                    bVar2.a = iE;
                                    if (iE == -1) {
                                        iA = a(cellIdentityNr);
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for huawei = " + iA);
                                        }
                                        bVar2.a = e(iA);
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    } else {
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    }
                                } else {
                                    iE = e(cellIdentityNr.getTac());
                                    bVar2.a = iE;
                                    if (iE == -1) {
                                        iA = a(cellIdentityNr);
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for huawei = " + iA);
                                        }
                                        bVar2.a = e(iA);
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    } else {
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    }
                                }
                            } else if (cellIdentityNr.getMncString() != null) {
                                bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                iE = e(cellIdentityNr.getTac());
                                bVar2.a = iE;
                                if (iE == -1) {
                                    iA = a(cellIdentityNr);
                                    if (com.baidu.location.c.c.a.a) {
                                        i.i().a(" get nrtac for huawei = " + iA);
                                    }
                                    bVar2.a = e(iA);
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                } else {
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                }
                            } else {
                                iE = e(cellIdentityNr.getTac());
                                bVar2.a = iE;
                                if (iE == -1) {
                                    iA = a(cellIdentityNr);
                                    if (com.baidu.location.c.c.a.a) {
                                        i.i().a(" get nrtac for huawei = " + iA);
                                    }
                                    bVar2.a = e(iA);
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                } else {
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                }
                            }
                        }
                    } else {
                        if (com.baidu.location.c.c.a.a) {
                            i.i().a("CellInfoNr");
                        }
                        if (cellIdentityNr != null) {
                            if (cellIdentityNr.getMccString() != null) {
                                bVar2.c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                if (cellIdentityNr.getMncString() != null) {
                                    bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                    iE = e(cellIdentityNr.getTac());
                                    bVar2.a = iE;
                                    if (iE == -1) {
                                        iA = a(cellIdentityNr);
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for huawei = " + iA);
                                        }
                                        bVar2.a = e(iA);
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    } else {
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    }
                                } else {
                                    iE = e(cellIdentityNr.getTac());
                                    bVar2.a = iE;
                                    if (iE == -1) {
                                        iA = a(cellIdentityNr);
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for huawei = " + iA);
                                        }
                                        bVar2.a = e(iA);
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    } else {
                                        if (bVar2.a == -1) {
                                            iB = b(cellIdentityNr.toString());
                                            if (com.baidu.location.c.c.a.a) {
                                                i.i().a(" get nrtac for samsung = " + iB);
                                            }
                                            bVar2.a = e(iB);
                                        }
                                        tac = cellIdentityNr.getTac();
                                        if (bVar2.a == -1) {
                                            bVar2.a = tac;
                                        }
                                        if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                            bVar2.b = cellIdentityNr.getNci();
                                        }
                                        bVar2.i = 'g';
                                        bVar2.l = 6;
                                        bVar2.j = cellInfo.getCellConnectionStatus();
                                        cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                        bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                        if (bVar2.b()) {
                                            bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                        }
                                    }
                                }
                            } else if (cellIdentityNr.getMncString() != null) {
                                bVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                iE = e(cellIdentityNr.getTac());
                                bVar2.a = iE;
                                if (iE == -1) {
                                    iA = a(cellIdentityNr);
                                    if (com.baidu.location.c.c.a.a) {
                                        i.i().a(" get nrtac for huawei = " + iA);
                                    }
                                    bVar2.a = e(iA);
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                } else {
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                }
                            } else {
                                iE = e(cellIdentityNr.getTac());
                                bVar2.a = iE;
                                if (iE == -1) {
                                    iA = a(cellIdentityNr);
                                    if (com.baidu.location.c.c.a.a) {
                                        i.i().a(" get nrtac for huawei = " + iA);
                                    }
                                    bVar2.a = e(iA);
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                } else {
                                    if (bVar2.a == -1) {
                                        iB = b(cellIdentityNr.toString());
                                        if (com.baidu.location.c.c.a.a) {
                                            i.i().a(" get nrtac for samsung = " + iB);
                                        }
                                        bVar2.a = e(iB);
                                    }
                                    tac = cellIdentityNr.getTac();
                                    if (bVar2.a == -1) {
                                        bVar2.a = tac;
                                    }
                                    if (cellIdentityNr.getNci() != Long.MAX_VALUE) {
                                        bVar2.b = cellIdentityNr.getNci();
                                    }
                                    bVar2.i = 'g';
                                    bVar2.l = 6;
                                    bVar2.j = cellInfo.getCellConnectionStatus();
                                    cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                                    bVar2.h = cellSignalStrengthNr.getAsuLevel();
                                    if (bVar2.b()) {
                                        bVar2.p = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                                    }
                                }
                            }
                        }
                    }
                }
                if (com.baidu.location.c.c.a.a) {
                    e3.printStackTrace();
                }
            }
            bVar2.j = cellInfo.getCellConnectionStatus();
        }
        if (cellInfo.isRegistered()) {
            bVar2.k = true;
        }
        if (com.baidu.location.c.c.a.a) {
            i.i().a("mcc = " + bVar2.c);
            i.i().a("mnc = " + bVar2.d);
            i.i().a("lac = " + bVar2.a);
            i.i().a("cid = " + bVar2.b);
            i.i().a("cs = " + bVar2.j);
        }
        return bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e2 A[Catch: Exception -> 0x001e, TryCatch #1 {Exception -> 0x001e, blocks: (B:6:0x000d, B:8:0x0011, B:11:0x0021, B:13:0x0031, B:15:0x0034, B:18:0x003a, B:20:0x003d, B:21:0x003f, B:23:0x0045, B:25:0x004b, B:27:0x0050, B:29:0x0054, B:31:0x0058, B:32:0x008c, B:34:0x0093, B:36:0x0097, B:40:0x00a5, B:41:0x00a7, B:43:0x00ab, B:44:0x00b2, B:46:0x00b6, B:48:0x00ba, B:50:0x00c3, B:52:0x00c9, B:59:0x00d9, B:55:0x00ce, B:60:0x00dc, B:61:0x00de, B:63:0x00e2, B:64:0x00e9, B:66:0x00ed, B:68:0x00f1, B:70:0x00fa, B:56:0x00d3, B:58:0x00d7, B:69:0x00f8, B:37:0x009e, B:39:0x00a2, B:49:0x00c1, B:26:0x004e), top: B:101:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0108  */
    private void e() {
        TelephonyManager telephonyManager;
        Executor executor;
        Executor executor2;
        this.A = System.currentTimeMillis();
        if (this.i) {
            boolean z = false;
            try {
                if (this.n == null) {
                    this.n = (SubscriptionManager) this.w.getSystemService("telephony_subscription_service");
                }
                int[] subscriptionIds = this.n.getSubscriptionIds(0);
                int[] subscriptionIds2 = this.n.getSubscriptionIds(1);
                int i = -1;
                int i2 = (subscriptionIds == null || subscriptionIds.length <= 0) ? -1 : subscriptionIds[0];
                if (subscriptionIds2 != null && subscriptionIds2.length > 0) {
                    i = subscriptionIds2[0];
                }
                if (SubscriptionManager.isValidSubscriptionId(i2) && SubscriptionManager.isValidSubscriptionId(i)) {
                    this.C = true;
                } else {
                    this.C = false;
                }
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    i.i().a("getCellInfo: subId0 = " + i2 + ", subId1 = " + i + ", mLastSubId0 = " + this.G + ", mLastSubId1 = " + this.H);
                }
                RunnableC0076a runnableC0076a = null;
                if (SubscriptionManager.isValidSubscriptionId(i2)) {
                    if (this.l == null) {
                        this.l = this.k.createForSubscriptionId(i2);
                    } else if (this.G != i2) {
                        this.l = null;
                        this.l = this.k.createForSubscriptionId(i2);
                    }
                    if (this.u == null) {
                        this.u = new c(this, runnableC0076a);
                    }
                    TelephonyManager telephonyManager2 = this.l;
                    if (telephonyManager2 != null && (executor2 = this.r) != null) {
                        telephonyManager2.requestCellInfoUpdate(executor2, this.u);
                        z = true;
                    }
                } else {
                    this.l = null;
                }
                if (SubscriptionManager.isValidSubscriptionId(i)) {
                    if (this.m != null) {
                        if (this.H != i) {
                            this.m = null;
                        } else {
                            if (this.v == null) {
                                this.v = new d(this, runnableC0076a);
                            }
                            telephonyManager = this.m;
                            if (telephonyManager != null && (executor = this.r) != null) {
                                telephonyManager.requestCellInfoUpdate(executor, this.v);
                                z = true;
                            }
                        }
                    }
                    this.m = this.k.createForSubscriptionId(i);
                    if (this.v == null) {
                        this.v = new d(this, runnableC0076a);
                    }
                    telephonyManager = this.m;
                    if (telephonyManager != null) {
                        telephonyManager.requestCellInfoUpdate(executor, this.v);
                        z = true;
                    }
                } else {
                    this.m = null;
                }
                this.G = i2;
                this.H = i;
            } catch (Exception e2) {
                if (com.baidu.location.c.c.a.a) {
                    e2.printStackTrace();
                }
            }
            if (!z) {
                f();
            }
        } else {
            f();
        }
        synchronized (this.I) {
            try {
                try {
                    if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                        i.i().a("start waiting update to finish");
                    }
                    int i3 = this.g.get();
                    if (i3 != 0) {
                        this.I.wait(i3);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (InterruptedException e3) {
                if (com.baidu.location.c.c.a.a) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public void b() {
        TelephonyManager telephonyManager;
        if (this.x) {
            try {
                e eVar = this.s;
                if (eVar != null && (telephonyManager = this.k) != null) {
                    telephonyManager.listen(eVar, 0);
                }
                this.s = null;
                this.k = null;
                this.l = null;
                this.m = null;
                List<com.baidu.location.c.b> list = this.q;
                if (list != null) {
                    list.clear();
                    this.q = null;
                }
                if (this.j) {
                    i();
                }
            } catch (Exception e2) {
                if (com.baidu.location.c.c.a.a) {
                    e2.printStackTrace();
                }
            }
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("cell manager stop ...");
            }
            this.x = false;
        }
    }

    private com.baidu.location.c.b a(CellLocation cellLocation) {
        return a(cellLocation, false);
    }

    public void b(int i) {
        this.e = i;
    }

    private com.baidu.location.c.b a(CellLocation cellLocation, boolean z) {
        int iIntValue;
        if (cellLocation == null || this.k == null) {
            return null;
        }
        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
            i.i().a("set cell info..");
        }
        com.baidu.location.c.b bVar = new com.baidu.location.c.b();
        bVar.m = 1;
        if (z) {
            bVar.q = true;
        }
        bVar.g = System.currentTimeMillis();
        try {
            String networkOperator = this.k.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    bVar.c = iIntValue < 0 ? this.o.c : iIntValue;
                } else {
                    iIntValue = -1;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i = 0;
                    while (i < charArray.length && Character.isDigit(charArray[i])) {
                        i++;
                    }
                    iIntValue = Integer.valueOf(strSubstring.substring(0, i)).intValue();
                }
                if (iIntValue < 0) {
                    iIntValue = this.o.d;
                }
                bVar.d = iIntValue;
            }
            this.y = this.k.getSimState();
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("sim state:" + this.y);
            }
        } catch (Exception e2) {
            if (com.baidu.location.c.c.a.a) {
                e2.printStackTrace();
            }
            d = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            bVar.a = gsmCellLocation.getLac();
            bVar.b = gsmCellLocation.getCid();
            bVar.i = 'g';
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("bslocation mNetworkType = 'g'");
            }
        } else if (cellLocation instanceof CdmaCellLocation) {
            bVar.i = 'c';
            boolean z2 = com.baidu.location.c.c.a.a;
            if (z2 && com.baidu.location.c.c.a.b) {
                i.i().a("bslocation mNetworkType = 'c'");
            }
            if (c == null) {
                try {
                    c = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused) {
                    c = null;
                    return bVar;
                }
            }
            Class<?> cls = c;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.o.d;
                    }
                    bVar.d = systemId;
                    bVar.b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    bVar.a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (z2 && com.baidu.location.c.c.a.b) {
                        i.i().a("bslocation lat " + (((double) baseStationLatitude) / 14400.0d));
                    }
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        bVar.e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (z2 && com.baidu.location.c.c.a.b) {
                        i.i().a("bslocation lon" + (((double) baseStationLongitude) / 14400.0d));
                    }
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        bVar.f = baseStationLongitude;
                    }
                } catch (Exception e3) {
                    if (com.baidu.location.c.c.a.a) {
                        e3.printStackTrace();
                    }
                    d = 3;
                    return bVar;
                }
            }
        }
        g(bVar);
        return bVar;
    }

    public void b(boolean z) {
        this.j = z;
    }

    public com.baidu.location.c.b a(com.baidu.location.c.b bVar, TelephonyManager telephonyManager) {
        try {
            List<com.baidu.location.c.b> listA = a(telephonyManager, bVar);
            if (listA == null || listA.isEmpty()) {
                if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                    i.i().a("getAllCellInfo=null");
                }
                return null;
            }
            com.baidu.location.c.b bVar2 = null;
            for (com.baidu.location.c.b bVar3 : listA) {
                if (bVar3.k) {
                    boolean z = bVar2 != null;
                    if (bVar3.b()) {
                        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                            i.i().a(" cell res.isValid() = " + f(bVar3));
                        }
                        if (z && bVar2 != null) {
                            bVar2.n = e(bVar3);
                            bVar2.o = f(bVar3);
                        }
                    } else {
                        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                            i.i().a("res.isValid()");
                        }
                        bVar3 = null;
                    }
                    if (bVar2 == null) {
                        bVar2 = bVar3;
                    }
                }
            }
            return bVar2;
        } catch (Throwable th2) {
            if (com.baidu.location.c.c.a.a) {
                th2.printStackTrace();
            }
            return null;
        }
    }

    public String a(com.baidu.location.c.b bVar) {
        try {
            String strD = d(bVar);
            if (strD == null || "".equals(strD)) {
                return strD;
            }
            "&nc=".equals(strD);
            return strD;
        } catch (Throwable th2) {
            th2.printStackTrace();
            if ("&nc=".equals("")) {
                return null;
            }
            return "";
        }
    }

    private synchronized List<com.baidu.location.c.b> a(TelephonyManager telephonyManager, com.baidu.location.c.b bVar) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.J > this.M.get()) {
                ArrayList arrayList = new ArrayList();
                try {
                    this.y = telephonyManager.getSimState();
                    List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                    if (allCellInfo != null && !allCellInfo.isEmpty()) {
                        Iterator<CellInfo> it = allCellInfo.iterator();
                        while (it.hasNext()) {
                            com.baidu.location.c.b bVarA = a(it.next(), bVar, telephonyManager);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                    }
                    this.L = allCellInfo;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.J = jCurrentTimeMillis;
                this.K = arrayList;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.K;
    }

    public void a(int i) {
        this.g.set(i);
    }

    public void a(Context context) {
        e eVar;
        if (this.x) {
            return;
        }
        this.w = context;
        this.k = (TelephonyManager) context.getSystemService("phone");
        this.q = new LinkedList();
        if (Looper.myLooper() != null) {
            this.s = new e();
        }
        if (this.F == null) {
            this.F = new Handler(Looper.getMainLooper());
        }
        if (this.j) {
            h();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= this.e) {
            if (this.r == null) {
                this.r = this.w.getMainExecutor();
            }
            this.z = com.baidu.location.c.c.b.a("android.telephony.TelephonyManager$CellInfoCallback");
            if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
                i.i().a("isCellinfoCallbackExist = " + this.z);
            }
        }
        TelephonyManager telephonyManager = this.k;
        if (telephonyManager == null || (eVar = this.s) == null) {
            return;
        }
        if (i < this.e || !this.z) {
            try {
                telephonyManager.listen(eVar, 1280);
            } catch (Exception unused) {
            }
        }
        if (com.baidu.location.c.c.a.a && com.baidu.location.c.c.a.b) {
            i.i().a("cell manager start...");
        }
        this.x = true;
    }

    public void a(boolean z) {
        this.i = z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    public boolean a(com.baidu.location.c.b bVar, com.baidu.location.c.b bVar2) {
        boolean z;
        if (bVar == null && bVar2 == null) {
            return false;
        }
        if (bVar != null && bVar2 != null) {
            float fAbs = Math.abs(bVar.h - bVar2.h);
            int i = bVar.h;
            if (i == 0) {
                i = -1;
            }
            float f2 = fAbs / i;
            boolean z2 = com.baidu.location.c.c.a.a;
            if (z2 && com.baidu.location.c.c.a.b) {
                i.i().a("cl-cache, str, old:" + bVar.h + " new:" + bVar2.h);
                g gVarI = i.i();
                StringBuilder sb = new StringBuilder();
                sb.append("cl-cache, str, diffRate:");
                sb.append(f2);
                gVarI.a(sb.toString());
            }
            String str = bVar.n;
            if (str == null || bVar2.n == null) {
                z = false;
            } else {
                int iA = a(str);
                if (Math.abs(Math.abs(iA - a(bVar2.n)) / (iA != 0 ? iA : -1)) > this.h) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z2 && com.baidu.location.c.c.a.b) {
                i.i().a("cl-cache, isStrengthChange2:" + z);
            }
            if (f2 <= this.h && !z) {
                return false;
            }
        }
        return true;
    }
}
