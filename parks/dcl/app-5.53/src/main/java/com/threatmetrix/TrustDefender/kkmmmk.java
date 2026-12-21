package com.threatmetrix.TrustDefender;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SuppressLint({"UseSparseArrays"})
public class kkmmmk {

    /* JADX INFO: renamed from: b0423042304230423У0423, reason: contains not printable characters */
    private static final String f1613b04230423042304230423;

    /* JADX INFO: renamed from: b042304230423У04230423, reason: contains not printable characters */
    private static final String f1614b04230423042304230423;

    /* JADX INFO: renamed from: b04230423У042304230423, reason: contains not printable characters */
    private static final String f1615b04230423042304230423;

    /* JADX INFO: renamed from: b04230423УУ04230423, reason: contains not printable characters */
    private static final String f1616b0423042304230423;

    /* JADX INFO: renamed from: b0423У0423042304230423, reason: contains not printable characters */
    private static final int f1617b04230423042304230423 = 1024;

    /* JADX INFO: renamed from: b0423У0423У04230423, reason: contains not printable characters */
    private static final String f1618b0423042304230423;

    /* JADX INFO: renamed from: b0423УУ042304230423, reason: contains not printable characters */
    private static final String f1619b0423042304230423;

    /* JADX INFO: renamed from: b0423УУУ04230423, reason: contains not printable characters */
    private static final String f1620b042304230423;

    /* JADX INFO: renamed from: b042E042E042EЮЮЮ, reason: contains not printable characters */
    private static final int f1621b042E042E042E = 2;

    /* JADX INFO: renamed from: b042E042EЮЮЮ042E, reason: contains not printable characters */
    public static int f1622b042E042E042E = 2;

    /* JADX INFO: renamed from: b042E042EЮЮЮЮ, reason: contains not printable characters */
    private static final int f1623b042E042E = 9;

    /* JADX INFO: renamed from: b042EЮ042EЮЮЮ, reason: contains not printable characters */
    private static final int f1624b042E042E = 0;

    /* JADX INFO: renamed from: b042EЮЮ042EЮЮ, reason: contains not printable characters */
    private static final boolean f1625b042E042E;

    /* JADX INFO: renamed from: b042EЮЮЮЮ042E, reason: contains not printable characters */
    public static int f1626b042E042E = 0;

    /* JADX INFO: renamed from: b042EЮЮЮЮЮ, reason: contains not printable characters */
    private static final int f1627b042E = 500;

    /* JADX INFO: renamed from: bУ04230423042304230423, reason: contains not printable characters */
    private static final int f1628b04230423042304230423 = 65536;

    /* JADX INFO: renamed from: bУ04230423У04230423, reason: contains not printable characters */
    private static final String f1629b0423042304230423;

    /* JADX INFO: renamed from: bУ0423У042304230423, reason: contains not printable characters */
    private static final String f1630b0423042304230423;

    /* JADX INFO: renamed from: bУ0423УУ04230423, reason: contains not printable characters */
    private static final String f1631b042304230423;

    /* JADX INFO: renamed from: bУУ0423042304230423, reason: contains not printable characters */
    private static final String f1632b0423042304230423;

    /* JADX INFO: renamed from: bУУ0423У04230423, reason: contains not printable characters */
    private static final String f1633b042304230423;

    /* JADX INFO: renamed from: bУУУ042304230423, reason: contains not printable characters */
    private static final String f1634b042304230423;

    /* JADX INFO: renamed from: bУУУУ04230423, reason: contains not printable characters */
    private static final String f1635b04230423;

    /* JADX INFO: renamed from: bЮ042E042EЮЮЮ, reason: contains not printable characters */
    private static final int f1636b042E042E = 1;

    /* JADX INFO: renamed from: bЮ042EЮЮЮ042E, reason: contains not printable characters */
    public static int f1637b042E042E = 1;

    /* JADX INFO: renamed from: bЮ042EЮЮЮЮ, reason: contains not printable characters */
    private static final int f1638b042E = 60;

    /* JADX INFO: renamed from: bЮЮ042EЮЮЮ, reason: contains not printable characters */
    private static final int f1639b042E = 1000;

    /* JADX INFO: renamed from: bЮЮЮ042EЮЮ, reason: contains not printable characters */
    private static final Map<Integer, Long> f1640b042E;

    /* JADX INFO: renamed from: bЮЮЮЮЮ042E, reason: contains not printable characters */
    public static int f1641b042E = 76;

    /* JADX INFO: renamed from: b042E042E042E042E042EЮ, reason: contains not printable characters */
    private Handler f1642b042E042E042E042E042E;

    /* JADX INFO: renamed from: b042E042E042E042EЮЮ, reason: contains not printable characters */
    private List<String> f1643b042E042E042E042E;

    /* JADX INFO: renamed from: b042E042E042EЮ042EЮ, reason: contains not printable characters */
    private int f1644b042E042E042E042E;

    /* JADX INFO: renamed from: b042E042EЮ042E042EЮ, reason: contains not printable characters */
    private DecimalFormat f1645b042E042E042E042E;

    /* JADX INFO: renamed from: b042E042EЮ042EЮЮ, reason: contains not printable characters */
    private final kkkkkm f1646b042E042E042E;

    /* JADX INFO: renamed from: b042E042EЮЮ042EЮ, reason: contains not printable characters */
    private List<String> f1647b042E042E042E;

    /* JADX INFO: renamed from: b042EЮ042E042E042EЮ, reason: contains not printable characters */
    private SensorManager f1648b042E042E042E042E;

    /* JADX INFO: renamed from: b042EЮ042E042EЮЮ, reason: contains not printable characters */
    private List<String> f1649b042E042E042E;

    /* JADX INFO: renamed from: b042EЮ042EЮ042EЮ, reason: contains not printable characters */
    private long f1650b042E042E042E;

    /* JADX INFO: renamed from: b042EЮЮ042E042EЮ, reason: contains not printable characters */
    private int f1651b042E042E042E;

    /* JADX INFO: renamed from: b042EЮЮЮ042EЮ, reason: contains not printable characters */
    private List<String> f1652b042E042E;

    /* JADX INFO: renamed from: bЮ042E042E042E042EЮ, reason: contains not printable characters */
    private Context f1653b042E042E042E042E;

    /* JADX INFO: renamed from: bЮ042E042E042EЮЮ, reason: contains not printable characters */
    private List<String> f1654b042E042E042E;

    /* JADX INFO: renamed from: bЮ042E042EЮ042EЮ, reason: contains not printable characters */
    private int f1655b042E042E042E;

    /* JADX INFO: renamed from: bЮ042EЮ042E042EЮ, reason: contains not printable characters */
    private long f1656b042E042E042E;

    /* JADX INFO: renamed from: bЮ042EЮ042EЮЮ, reason: contains not printable characters */
    private final mmkkkm f1657b042E042E = new mmkkkm();

    /* JADX INFO: renamed from: bЮ042EЮЮ042EЮ, reason: contains not printable characters */
    private List<String> f1658b042E042E;

    /* JADX INFO: renamed from: bЮЮ042E042E042EЮ, reason: contains not printable characters */
    private Map<Integer, Long> f1659b042E042E042E;

    /* JADX INFO: renamed from: bЮЮ042E042EЮЮ, reason: contains not printable characters */
    private List<String> f1660b042E042E;

    /* JADX INFO: renamed from: bЮЮ042EЮ042EЮ, reason: contains not printable characters */
    private List<String> f1661b042E042E;

    /* JADX INFO: renamed from: bЮЮЮ042E042EЮ, reason: contains not printable characters */
    private int f1662b042E042E;

    /* JADX INFO: renamed from: bЮЮЮЮ042EЮ, reason: contains not printable characters */
    private List<String> f1663b042E;

    public class kkkkkm implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b042E042EЮЮ042E042E, reason: contains not printable characters */
        public static int f1678b042E042E042E042E = 88;

        /* JADX INFO: renamed from: b042EЮ042EЮ042E042E, reason: contains not printable characters */
        public static int f1679b042E042E042E042E = 1;

        /* JADX INFO: renamed from: bЮ042E042EЮ042E042E, reason: contains not printable characters */
        public static int f1680b042E042E042E042E = 2;

        /* JADX INFO: renamed from: bЮЮ042EЮ042E042E, reason: contains not printable characters */
        public static int f1681b042E042E042E;

        public kkkkkm() {
        }

        /* JADX INFO: renamed from: b044Dээээ044D, reason: contains not printable characters */
        public static int m1604b044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: bэ044Dэээ044D, reason: contains not printable characters */
        public static int m1605b044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bэээээ044D, reason: contains not printable characters */
        public static int m1606b044D() {
            return 41;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            int i = f1678b042E042E042E042E;
            if (((f1679b042E042E042E042E + i) * i) % f1680b042E042E042E042E != f1681b042E042E042E) {
                f1678b042E042E042E042E = m1606b044D();
                f1681b042E042E042E = 45;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) throws Exception {
            String strM1592b044D044D044D = kkmmmk.m1592b044D044D044D();
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("5ԟ\u0005\n\u000b\u001cԤԥԦ\f\u0011\u0012#ԫ", (char) 209, (char) 0);
            Class cls = Character.TYPE;
            try {
                kkmkkk.mkmkkk.d(strM1592b044D044D044D, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "\u00167G;G9CGl<,?<-+e8822`#.*)!\u001e.\"&\u001eU\u0016\"\u0017Q(\"\u0018\"\u0012K\u0014\u0018\u000f\u0017\u0019\u0013\u0006\u0018\f\u0011\u000f?\u0013\r<\u007f\u0004\r\u0004", 'U', (char) 5));
                int i = f1678b042E042E042E042E;
                if (((f1679b042E042E042E042E + i) * i) % f1680b042E042E042E042E != f1681b042E042E042E) {
                    f1678b042E042E042E042E = 67;
                    f1681b042E042E042E = m1606b044D();
                }
                kkmmmk.this.m1596b043D043D();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws Throwable {
            if (kkmmmk.m1571b044D044D044D044D()) {
                return;
            }
            String strM1592b044D044D044D = kkmmmk.m1592b044D044D044D();
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("7\u03a2\u0003\u0006\u0005\u0014ΝΜΛ{~}\rΖ", 'U', (char) 5);
            Class cls = Character.TYPE;
            try {
                kkmkkk.mkmkkk.d(strM1592b044D044D044D, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, ")JZNZLVZ\u007fQCPQH?=wJJ6FGq4?;:2/?37/f',%,0", (char) 139, (char) 5));
                int i = f1678b042E042E042E042E;
                if (((f1679b042E042E042E042E + i) * i) % f1680b042E042E042E042E != f1681b042E042E042E) {
                    f1678b042E042E042E042E = 36;
                    f1681b042E042E042E = 82;
                }
                Handler handlerM1574b044D044D044D044D = kkmmmk.m1574b044D044D044D044D(kkmmmk.this);
                Runnable runnable = new Runnable() { // from class: com.threatmetrix.TrustDefender.kkmmmk.kkkkkm.1

                    /* JADX INFO: renamed from: b042EЮЮ042E042E042E, reason: contains not printable characters */
                    public static int f1683b042E042E042E042E = 1;

                    /* JADX INFO: renamed from: bЮ042EЮ042E042E042E, reason: contains not printable characters */
                    public static int f1684b042E042E042E042E = 2;

                    /* JADX INFO: renamed from: bЮЮЮ042E042E042E, reason: contains not printable characters */
                    public static int f1685b042E042E042E = 58;

                    /* JADX INFO: renamed from: b044D044D044D044D044Dэ, reason: contains not printable characters */
                    public static int m1607b044D044D044D044D044D() {
                        return 67;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        int i2 = f1685b042E042E042E;
                        if ((i2 * (f1683b042E042E042E042E + i2)) % f1684b042E042E042E042E != 0) {
                            f1685b042E042E042E = 42;
                            f1683b042E042E042E042E = m1607b044D044D044D044D044D();
                        }
                        kkmmmk.m1589b044D044D044D(kkmmmk.this);
                    }
                };
                int i2 = f1678b042E042E042E042E;
                if (((f1679b042E042E042E042E + i2) * i2) % m1604b044D044D() != f1681b042E042E042E) {
                    f1678b042E042E042E042E = 56;
                    f1681b042E042E042E = m1606b044D();
                }
                handlerM1574b044D044D044D044D.post(runnable);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            int i = f1678b042E042E042E042E;
            if (((f1679b042E042E042E042E + i) * i) % f1680b042E042E042E042E != f1681b042E042E042E) {
                f1678b042E042E042E042E = m1606b044D();
                f1681b042E042E042E = 1;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class kmkkkm {
        public static final kmkkkm AFTER_END_TIME;
        public static final kmkkkm STALE;
        public static final kmkkkm TOO_EARLY;
        public static final kmkkkm VALID;

        /* JADX INFO: renamed from: b042E042EЮ042E042E042E, reason: contains not printable characters */
        private static final /* synthetic */ kmkkkm[] f1687b042E042E042E042E042E;

        static {
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("zϥFIHWϠϟϞ?BAPϙ", 'g', (char) 2);
            Class cls = Character.TYPE;
            try {
                kmkkkm kmkkkmVar = new kmkkkm((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "\u0014\u001a)\u001b)7\u001e(\u001f;1',%", (char) 209, (char) 0), 0);
                AFTER_END_TIME = kmkkkmVar;
                try {
                    kmkkkm kmkkkmVar2 = new kmkkkm((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0011Ѽ`efwҁ҂҃glm~҈", (char) 172, '~', (char) 0), String.class, cls, cls).invoke(null, "kkWaY", 'g', (char) 2), 1);
                    STALE = kmkkkmVar2;
                    try {
                        kmkkkm kmkkkmVar3 = new kmkkkm((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("zͦͥEHGV͟͠?BAP͚", '7', (char) 175, (char) 2), String.class, cls, cls, cls).invoke(null, "/)(7\u001c\u0017' ,", (char) 142, 'i', (char) 1), 2);
                        TOO_EARLY = kmkkkmVar3;
                        try {
                            kmkkkm kmkkkmVar4 = new kmkkkm((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("=ЧЦ\b\u000b\n\u0019СР\u0002\u0005\u0004\u0013Л", (char) 142, 'i', (char) 1), String.class, cls, cls, cls).invoke(null, "\u0005p|zv", (char) 172, '~', (char) 0), 3);
                            VALID = kmkkkmVar4;
                            if (((m1609b044D044D044D() + m1610b044D044D044D()) * m1609b044D044D044D()) % m1608b044D044D044D() != m1611b044D044D()) {
                                int iM1609b044D044D044D = ((m1609b044D044D044D() + m1610b044D044D044D()) * m1609b044D044D044D()) % m1608b044D044D044D();
                                m1611b044D044D();
                            }
                            f1687b042E042E042E042E042E = new kmkkkm[]{kmkkkmVar, kmkkkmVar2, kmkkkmVar3, kmkkkmVar4};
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

        private kmkkkm(String str, int i) {
            super(str, i);
        }

        /* JADX INFO: renamed from: b044D044Dэээ044D, reason: contains not printable characters */
        public static int m1608b044D044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: b044Dэ044Dээ044D, reason: contains not printable characters */
        public static int m1609b044D044D044D() {
            return 61;
        }

        /* JADX INFO: renamed from: bэ044D044Dээ044D, reason: contains not printable characters */
        public static int m1610b044D044D044D() {
            return 1;
        }

        /* JADX INFO: renamed from: bээ044Dээ044D, reason: contains not printable characters */
        public static int m1611b044D044D() {
            return 0;
        }

        public static kmkkkm valueOf(String str) {
            return (kmkkkm) Enum.valueOf(kmkkkm.class, str);
        }

        public static kmkkkm[] values() {
            kmkkkm[] kmkkkmVarArr = f1687b042E042E042E042E042E;
            if (((m1609b044D044D044D() + m1610b044D044D044D()) * m1609b044D044D044D()) % m1608b044D044D044D() != m1611b044D044D()) {
                int iM1609b044D044D044D = m1609b044D044D044D();
                int iM1610b044D044D044D = (iM1609b044D044D044D * (m1610b044D044D044D() + iM1609b044D044D044D)) % m1608b044D044D044D();
            }
            return (kmkkkm[]) kmkkkmVarArr.clone();
        }
    }

    public class mmkkkm implements SensorEventListener {

        /* JADX INFO: renamed from: b042EЮ042E042E042E042E, reason: contains not printable characters */
        public static int f1688b042E042E042E042E042E = 34;

        /* JADX INFO: renamed from: b0445ххххх, reason: contains not printable characters */
        public static int f1689b0445 = 1;

        /* JADX INFO: renamed from: bЮ042E042E042E042E042E, reason: contains not printable characters */
        public static int f1690b042E042E042E042E042E = 0;

        /* JADX INFO: renamed from: bх0445хххх, reason: contains not printable characters */
        public static int f1691b0445 = 2;

        public mmkkkm() {
        }

        /* JADX INFO: renamed from: b044D044D044Dээ044D, reason: contains not printable characters */
        public static int m1612b044D044D044D044D() {
            return 2;
        }

        /* JADX INFO: renamed from: bэээ044Dэ044D, reason: contains not printable characters */
        public static int m1613b044D044D() {
            return 1;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) throws Exception {
            String str;
            if (kkmmmk.m1595b044D044D().containsKey(Integer.valueOf(sensorEvent.sensor.getType()))) {
                if (kkmmmk.this.f1651b042E042E042E < 65536) {
                    kmkkkm kmkkkmVarM1572b044D044D044D044D = kkmmmk.m1572b044D044D044D044D(kkmmmk.this, sensorEvent.timestamp, sensorEvent.sensor.getType());
                    if (kmkkkmVarM1572b044D044D044D044D == kmkkkm.STALE || kmkkkmVarM1572b044D044D044D044D == kmkkkm.TOO_EARLY) {
                        return;
                    }
                    if (kmkkkmVarM1572b044D044D044D044D != kmkkkm.AFTER_END_TIME) {
                        synchronized (this) {
                            try {
                                List listM1593b044D044D044D = kkmmmk.m1593b044D044D044D(kkmmmk.this, sensorEvent.sensor.getType());
                                if (listM1593b044D044D044D != null) {
                                    String strM1426b043704370437 = wjjjjj.m1426b043704370437("\u001dΊ\u038bmrs\u0005ΐΑsxy\u000bΖ", '.', (char) 242, (char) 0);
                                    Class cls = Character.TYPE;
                                    try {
                                        StringBuilder sb = new StringBuilder((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "\u0015", '7', (char) 175, (char) 2));
                                        sb.append(kkmmmk.m1575b044D044D044D044D(sensorEvent.timestamp));
                                        try {
                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("?֨֩\u0010\u0015\u0016'֮֯\u0016\u001b\u001c-ִ", (char) 173, (char) 1), String.class, cls, cls, cls).invoke(null, "t", '.', (char) 242, (char) 0));
                                            float[] fArr = sensorEvent.values;
                                            if (fArr.length == 1) {
                                                str = kkmmmk.m1587b044D044D044D044D(kkmmmk.this).format(sensorEvent.values[0]);
                                            } else {
                                                if (fArr.length >= 3) {
                                                    sb.append(kkmmmk.m1587b044D044D044D044D(kkmmmk.this).format(sensorEvent.values[0]));
                                                    try {
                                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("F\u0530\u0016\u001b\u001c-ԵԶԷ\u001d\"#4Լ", 'q', (char) 1), String.class, cls, cls).invoke(null, "\u001e", 'q', (char) 1));
                                                        sb.append(kkmmmk.m1587b044D044D044D044D(kkmmmk.this).format(sensorEvent.values[1]));
                                                        try {
                                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0010ͻ[^]lͶ͵ʹTWVeͯ", (char) 209, (char) 2), String.class, cls, cls).invoke(null, "g", (char) 209, (char) 2));
                                                            str = kkmmmk.m1587b044D044D044D044D(kkmmmk.this).format(sensorEvent.values[2]);
                                                        } catch (InvocationTargetException e) {
                                                            throw e.getCause();
                                                        }
                                                    } catch (InvocationTargetException e2) {
                                                        throw e2.getCause();
                                                    }
                                                }
                                                String string = sb.toString();
                                                listM1593b044D044D044D.add(string);
                                                kkmmmk kkmmmkVar = kkmmmk.this;
                                                kkmmmk.m1590b044D044D044D(kkmmmkVar, kkmmmkVar.f1651b042E042E042E + string.length());
                                            }
                                            sb.append(str);
                                            String string2 = sb.toString();
                                            listM1593b044D044D044D.add(string2);
                                            kkmmmk kkmmmkVar2 = kkmmmk.this;
                                            kkmmmk.m1590b044D044D044D(kkmmmkVar2, kkmmmkVar2.f1651b042E042E042E + string2.length());
                                        } catch (InvocationTargetException e3) {
                                            throw e3.getCause();
                                        }
                                    } catch (InvocationTargetException e4) {
                                        throw e4.getCause();
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return;
                    }
                }
                kkmmmk.this.m1596b043D043D();
            }
        }
    }

    static {
        String str = f1635b04230423;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("&֏uz{\r֖֔֕|\u0002\u0003\u0014֛", 'k', (char) 4);
        Class cls = Character.TYPE;
        try {
            try {
                f1635b04230423 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, str, 'V', (char) 2);
                try {
                    f1620b042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("oћ?DEVѠѡѢFKL]ѧ", (char) 189, (char) 176, (char) 0), String.class, cls, cls).invoke(null, f1620b042304230423, 'b', (char) 1);
                    try {
                        f1631b042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u001c\u0604kpq\u0003؉؊؋rwx\nؐ", (char) 219, (char) 1), String.class, cls, cls).invoke(null, f1631b042304230423, 'U', (char) 2);
                        try {
                            try {
                                f1616b0423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(";Ҧ\u000b\u0010\u0011\"ҫҬҭ\u0012\u0017\u0018)Ҳ", 'X', (char) 0), String.class, cls, cls).invoke(null, f1616b0423042304230423, (char) 253, (char) 4);
                                String str2 = f1633b042304230423;
                                int i = f1641b042E;
                                if (((f1637b042E042E + i) * i) % f1622b042E042E042E != f1626b042E042E) {
                                    f1641b042E = m1570b044D044D044D044D044D();
                                    f1626b042E042E = 75;
                                }
                                try {
                                    f1633b042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Uؽؾ&+,=كل,12Cى", (char) 165, (char) 4), String.class, cls, cls, cls).invoke(null, str2, 'V', (char) 142, (char) 1);
                                    try {
                                        f1618b0423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("J̶\u0016\u0019\u0018'̱̰̯\u000f\u0012\u0011 ̪", (char) 139, (char) 5), String.class, cls, cls).invoke(null, f1618b0423042304230423, (char) 197, (char) 1);
                                        try {
                                            f1629b0423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0015Ͽ`cbqϺϹϸY\\[jϳ", '/', (char) 30, (char) 2), String.class, cls, cls).invoke(null, f1629b0423042304230423, (char) 197, (char) 5);
                                            try {
                                                f1614b04230423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Jҵ\u001a\u001f 1ҺһҼ!&'8Ӂ", 'Y', (char) 14, (char) 3), String.class, cls, cls).invoke(null, f1614b04230423042304230423, (char) 131, (char) 2);
                                                try {
                                                    f1634b042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("KҶ\u001b !2һҼҽ\"'(9ӂ", 'h', (char) 0), String.class, cls, cls).invoke(null, f1634b042304230423, (char) 135, (char) 3);
                                                    try {
                                                        f1619b0423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("$ҏsxy\u000bҔҕҖz\u007f\u0001\u0012қ", 'A', (char) 0), String.class, cls, cls).invoke(null, f1619b0423042304230423, (char) 236, (char) 5);
                                                        try {
                                                            f1630b0423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("EЯ\u0011\u0014\u0013\"ЪЩШ\n\r\f\u001bУ", (char) 29, (char) 2), String.class, cls, cls).invoke(null, f1630b0423042304230423, (char) 239, (char) 5);
                                                            try {
                                                                f1615b04230423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u000eѷѶX[ZiѱѰRUTcѫ", 'y', (char) 164, (char) 1), String.class, cls, cls, cls).invoke(null, f1615b04230423042304230423, (char) 177, (char) 30, (char) 2);
                                                                try {
                                                                    f1632b0423042304230423 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0013;^a`o\u0379\u0378ͷWZYhͲ", '\r', (char) 193, (char) 2), String.class, cls, cls).invoke(null, f1632b0423042304230423, (char) 227, (char) 2);
                                                                    f1613b04230423042304230423 = kkmkkk.m1514b041D041D041D(kkmmmk.class);
                                                                    LinkedHashMap linkedHashMap = new LinkedHashMap(9);
                                                                    f1640b042E = linkedHashMap;
                                                                    int i2 = xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418;
                                                                    f1625b042E042E = i2 < xxxxkk.xkkkxk.xxkkxk.f2560b04160416;
                                                                    linkedHashMap.put(5, Long.valueOf(kxxkkk.f2017b043304330433));
                                                                    linkedHashMap.put(6, Long.valueOf(kxxkkk.f1999b043304330433));
                                                                    linkedHashMap.put(10, Long.valueOf(kxxkkk.f2025b04330433));
                                                                    linkedHashMap.put(4, Long.valueOf(kxxkkk.f2027b04330433));
                                                                    int i3 = f1641b042E;
                                                                    if ((i3 * (f1637b042E042E + i3)) % f1622b042E042E042E != 0) {
                                                                        f1641b042E = 89;
                                                                        f1626b042E042E = m1570b044D044D044D044D044D();
                                                                    }
                                                                    linkedHashMap.put(16, Long.valueOf(kxxkkk.f1993b0433043304330433));
                                                                    linkedHashMap.put(9, Long.valueOf(kxxkkk.f1991b0433043304330433));
                                                                    linkedHashMap.put(2, Long.valueOf(kxxkkk.f2001b043304330433));
                                                                    linkedHashMap.put(14, Long.valueOf(kxxkkk.f2023b043304330433));
                                                                    if (i2 >= xxxxkk.xkkkxk.xxkkxk.f2567b0416) {
                                                                        linkedHashMap.put(35, Long.valueOf(kxxkkk.f2019b043304330433));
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
                                } catch (InvocationTargetException e9) {
                                    throw e9.getCause();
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
                } catch (InvocationTargetException e13) {
                    throw e13.getCause();
                }
            } catch (Exception e14) {
                throw e14;
            }
        } catch (InvocationTargetException e15) {
            throw e15.getCause();
        }
    }

    public kkmmmk(kkxkxx.kkkxxx kkkxxxVar) throws Throwable {
        kkkkkm kkkkkmVar = new kkkkkm();
        this.f1646b042E042E042E = kkkkkmVar;
        this.f1660b042E042E = new ArrayList(120);
        this.f1649b042E042E042E = new ArrayList(120);
        this.f1654b042E042E042E = new ArrayList(120);
        this.f1643b042E042E042E042E = new ArrayList(120);
        this.f1663b042E = new ArrayList(120);
        this.f1652b042E042E = new ArrayList(120);
        this.f1658b042E042E = new ArrayList(120);
        this.f1647b042E042E042E = new ArrayList(120);
        this.f1661b042E042E = new ArrayList(120);
        this.f1650b042E042E042E = 0L;
        this.f1655b042E042E042E = f1638b042E;
        this.f1644b042E042E042E042E = 65536;
        this.f1662b042E042E = f1627b042E;
        this.f1651b042E042E042E = 0;
        this.f1656b042E042E042E = 0L;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("qѝAFGXѢѣѤHMN_ѩ", (char) 5, (char) 4);
        Class cls = Character.TYPE;
        try {
            this.f1645b042E042E042E042E = new DecimalFormat((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "JI?@ABCD", '\r', (char) 1));
            this.f1659b042E042E042E = new HashMap(9);
            if (f1625b042E042E) {
                return;
            }
            Context context = kkkxxxVar.f1761b041B041B041B;
            this.f1653b042E042E042E042E = context;
            try {
                Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0013Ƃ^a`oŽżŻWZYhŶ", (char) 238, (char) 3), String.class, cls, cls).invoke(null, "\u000b}\b\u000e\u000b\u000f", '2', (char) 4));
                if (systemService instanceof SensorManager) {
                    this.f1648b042E042E042E042E = (SensorManager) systemService;
                    try {
                        HandlerThread handlerThread = new HandlerThread((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0019\u0601\u0602ino\u0001؇؈otu\u0007؍", (char) 145, (char) 4), String.class, cls, cls, cls).invoke(null, "`Za]", (char) 214, (char) 20, (char) 3));
                        handlerThread.start();
                        if (handlerThread.getLooper() == null) {
                            handlerThread.run();
                        }
                        this.f1642b042E042E042E042E042E = new Handler(handlerThread.getLooper());
                        ((Application) this.f1653b042E042E042E042E.getApplicationContext()).registerActivityLifecycleCallbacks(kkkkkmVar);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: b043D043D043Dннн, reason: contains not printable characters */
    private static String m1562b043D043D043D(int i) throws Exception {
        Class cls = Character.TYPE;
        try {
            if (i == 2) {
                try {
                    return (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(")ʖtwv\u0006ʑʐʏmpo~ʊ", (char) 219, (char) 5), String.class, cls, cls).invoke(null, "VPNG", (char) 29, (char) 2);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            try {
                if (i == 14) {
                    try {
                        String str = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Zфу%('6он\u001f\"!0и", '.', '&', (char) 1), String.class, cls, cls, cls).invoke(null, "$\u001e$\u001b\u0014", '\r', (char) 193, (char) 2);
                        int i2 = f1641b042E;
                        if ((i2 * (f1637b042E042E + i2)) % f1622b042E042E042E != 0) {
                            f1641b042E = m1570b044D044D044D044D044D();
                            f1626b042E042E = m1570b044D044D044D044D044D();
                        }
                        return str;
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
                if (i == 16) {
                    try {
                        return (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0001өӨKNM\\ӣӢEHGVӝ", ')', (char) 198, (char) 1), String.class, cls, cls, cls).invoke(null, "\u001f\u0019\u001f\u0010!", 'y', (char) 164, (char) 1);
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                }
                if (i == 4) {
                    try {
                        return (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Sּ#():ׁׂ׃*/0A\u05c8", 'z', (char) 4), String.class, cls, cls).invoke(null, "51+>", 'A', (char) 0);
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                }
                if (i == 5) {
                    int i3 = f1641b042E;
                    if ((i3 * (f1637b042E042E + i3)) % f1622b042E042E042E != 0) {
                        f1641b042E = m1570b044D044D044D044D044D();
                        f1626b042E042E = 9;
                    }
                    try {
                        return (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("{ͧͦFIHW͡͠@CBQ͛", (char) 229, (char) 2), String.class, cls, cls, cls).invoke(null, "[W]M", 'Y', (char) 14, (char) 3);
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                }
                if (i == 6) {
                    try {
                        return (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("FаЯ\u0011\u0014\u0013\"ЪЩ\u000b\u000e\r\u001cФ", (char) 28, (char) 2), String.class, cls, cls, cls).invoke(null, "& \u0013\"", '/', (char) 30, (char) 2);
                    } catch (InvocationTargetException e6) {
                        throw e6.getCause();
                    }
                }
                if (i == 9) {
                    try {
                        return (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Mй\u001d\"#4опр$)*;х", ':', 'O', (char) 0), String.class, cls, cls).invoke(null, "\\XR^", 'h', (char) 0);
                    } catch (InvocationTargetException e7) {
                        throw e7.getCause();
                    }
                }
                if (i == 10) {
                    try {
                        return (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("@ҫ\u0010\u0015\u0016'ҰұҲ\u0017\u001c\u001d.ҷ", (char) 239, (char) 146, (char) 0), String.class, cls, cls).invoke(null, "-)\u001d)", (char) 219, (char) 1);
                    } catch (InvocationTargetException e8) {
                        throw e8.getCause();
                    }
                }
                if (xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418 < xxxxkk.xkkkxk.xxkkxk.f2567b0416 || i != 35) {
                    return "";
                }
                try {
                    return (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(" ܆otu\u0007܋܌܍v{|\u000eܒ", (char) 232, (char) 4), String.class, cls, cls).invoke(null, "LHP=I", 'X', (char) 0);
                } catch (InvocationTargetException e9) {
                    throw e9.getCause();
                }
            } catch (Exception e10) {
                throw e10;
            }
        } catch (Exception e11) {
            throw e11;
        }
    }

    /* JADX INFO: renamed from: b043D043Dн043Dнн, reason: contains not printable characters */
    private void m1563b043D043D043D() throws Throwable {
        Sensor defaultSensor;
        if (f1625b042E042E || this.f1650b042E042E042E == 0) {
            return;
        }
        for (Map.Entry<Integer, Long> entry : f1640b042E.entrySet()) {
            if ((entry.getValue().longValue() & this.f1650b042E042E042E) != 0 && (defaultSensor = this.f1648b042E042E042E042E.getDefaultSensor(entry.getKey().intValue())) != null) {
                SensorManager sensorManager = this.f1648b042E042E042E042E;
                mmkkkm mmkkkmVar = this.f1657b042E042E;
                long micros = TimeUnit.MILLISECONDS.toMicros(this.f1662b042E042E);
                int i = f1641b042E;
                if ((i * (m1576b044D044D044D044D() + i)) % f1622b042E042E042E != 0) {
                    f1641b042E = m1570b044D044D044D044D044D();
                    f1626b042E042E = m1570b044D044D044D044D044D();
                }
                sensorManager.registerListener(mmkkkmVar, defaultSensor, 3, (int) micros, this.f1642b042E042E042E042E042E);
            }
        }
        String str = f1613b04230423042304230423;
        int i2 = f1641b042E;
        if (((f1637b042E042E + i2) * i2) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = 90;
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0010Ӻ_devӿԀԁfkl}Ԇ", 'V', (char) 1);
        Class cls = Character.TYPE;
        try {
            kkmkkk.mkmkkk.d(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "z\u001b\u0007\u0017\u0018\b\u0006@\u0003\u000e\n\t\u0001}\u000e\u0002\u0006}5}\u0002x\u0001\u0003|o\u0002uzx", (char) 215, (char) 2));
            this.f1648b042E042E042E042E.flush(this.f1657b042E042E);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: b043Dн043D043Dнн, reason: contains not printable characters */
    private void m1564b043D043D043D() throws Exception {
        int i = f1641b042E;
        int i2 = (f1637b042E042E + i) * i;
        int i3 = f1622b042E042E042E;
        if ((i * (m1576b044D044D044D044D() + i)) % f1622b042E042E042E != 0) {
            f1641b042E = 71;
            f1626b042E042E = 85;
        }
        if (i2 % i3 != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 98;
        }
        if (f1625b042E042E) {
            return;
        }
        this.f1648b042E042E042E042E.unregisterListener(this.f1657b042E042E);
        String str = f1613b04230423042304230423;
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("LԶԷ\u001d\"#4ԼԽ#():Ղ", 's', 'u', (char) 3);
        Class cls = Character.TYPE;
        try {
            kkmkkk.mkmkkk.d(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "Egcef\\\\\u0019]jhicbtjpj$ntmw{wl\u0001v}}", '\t', (char) 23, (char) 0));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b043Dн043Dннн, reason: contains not printable characters */
    private List<String> m1565b043D043D(int i) {
        if (i == 2) {
            return this.f1652b042E042E;
        }
        if (i == 14) {
            return this.f1661b042E042E;
        }
        if (i == 16) {
            return this.f1647b042E042E042E;
        }
        if (i == 4) {
            return this.f1663b042E;
        }
        if (i == 5) {
            return this.f1654b042E042E042E;
        }
        if (i == 6) {
            return this.f1649b042E042E042E;
        }
        if (i == 9) {
            return this.f1643b042E042E042E042E;
        }
        if (i == 10) {
            return this.f1660b042E042E;
        }
        if (xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418 < xxxxkk.xkkkxk.xxkkxk.f2567b0416) {
            return null;
        }
        int i2 = f1641b042E;
        if (((f1637b042E042E + i2) * i2) % f1622b042E042E042E != m1588b044D044D044D044D()) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = m1570b044D044D044D044D044D();
            int i3 = f1641b042E;
            if ((i3 * (f1637b042E042E + i3)) % f1622b042E042E042E != 0) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
        }
        if (i == 35) {
            return this.f1658b042E042E;
        }
        return null;
    }

    /* JADX INFO: renamed from: b043Dнн043Dнн, reason: contains not printable characters */
    private String m1566b043D043D(String str, List<String> list) {
        StringBuilder sb = new StringBuilder(m1581b043D043D(str));
        if (((f1641b042E + m1576b044D044D044D044D()) * f1641b042E) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        int i = f1641b042E;
        if (((f1637b042E042E + i) * i) % m1594b044D044D044D() != f1626b042E042E) {
            f1641b042E = 2;
            f1626b042E042E = 95;
        }
        if (!list.isEmpty()) {
            sb.append(TextUtils.join("", list));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b043Dннннн, reason: contains not printable characters */
    public void m1567b043D() {
        this.f1660b042E042E.clear();
        this.f1649b042E042E042E.clear();
        this.f1654b042E042E042E.clear();
        try {
            throw null;
        } catch (Exception unused) {
            f1641b042E = 95;
            this.f1643b042E042E042E042E.clear();
            this.f1663b042E.clear();
            this.f1652b042E042E.clear();
            this.f1658b042E042E.clear();
            this.f1647b042E042E042E.clear();
            this.f1661b042E042E.clear();
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused2) {
                    f1641b042E = m1570b044D044D044D044D044D();
                    this.f1651b042E042E042E = 0;
                    m1582b043D();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b044D044D044Dэ044D044D, reason: contains not printable characters */
    private static void m1569b044D044D044D044D044D(Map<String, String> map, String str, String str2) {
        if (mkmmkm.m1925b042F042F042F(str2)) {
            map.put(str, str2);
            int i = f1641b042E;
            if (((f1637b042E042E + i) * i) % f1622b042E042E042E != f1626b042E042E) {
                f1641b042E = m1570b044D044D044D044D044D();
                int iM1570b044D044D044D044D044D = m1570b044D044D044D044D044D();
                f1626b042E042E = iM1570b044D044D044D044D044D;
                int i2 = f1641b042E;
                if (((f1637b042E042E + i2) * i2) % f1622b042E042E042E != iM1570b044D044D044D044D044D) {
                    f1641b042E = m1570b044D044D044D044D044D();
                    f1626b042E042E = m1570b044D044D044D044D044D();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b044D044Dэ044D044D044D, reason: contains not printable characters */
    public static int m1570b044D044D044D044D044D() {
        return 75;
    }

    /* JADX INFO: renamed from: b044D044Dэ044Dэ044D, reason: contains not printable characters */
    public static /* synthetic */ boolean m1571b044D044D044D044D() {
        if (((m1570b044D044D044D044D044D() + f1637b042E042E) * m1570b044D044D044D044D044D()) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = 3;
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        return f1625b042E042E;
    }

    /* JADX INFO: renamed from: b044D044Dээ044D044D, reason: contains not printable characters */
    public static /* synthetic */ kmkkkm m1572b044D044D044D044D(kkmmmk kkmmmkVar, long j, int i) {
        int i2 = 4;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                f1641b042E = m1570b044D044D044D044D044D();
                int i3 = f1641b042E;
                if ((i3 * (f1637b042E042E + i3)) % f1622b042E042E042E != 0) {
                    f1641b042E = 83;
                    f1626b042E042E = m1570b044D044D044D044D044D();
                }
                return kkmmmkVar.m1573b044D044D044D044D044D(j, i);
            }
        }
    }

    /* JADX INFO: renamed from: b044Dэ044D044D044D044D, reason: contains not printable characters */
    private kmkkkm m1573b044D044D044D044D044D(long j, int i) {
        long j2 = this.f1656b042E042E042E;
        if (j2 == 0) {
            long jM2181b043504350435 = xxxxkk.xkkkkx.m2181b043504350435();
            this.f1656b042E042E042E = jM2181b043504350435;
            return jM2181b043504350435 == 0 ? kmkkkm.AFTER_END_TIME : kmkkkm.VALID;
        }
        if (j < j2) {
            return kmkkkm.STALE;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (timeUnit.toSeconds(j - j2) > this.f1655b042E042E042E) {
            return kmkkkm.AFTER_END_TIME;
        }
        Long l = this.f1659b042E042E042E.get(Integer.valueOf(i));
        int i2 = f1641b042E;
        if (((f1637b042E042E + i2) * i2) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 42;
        }
        if (l == null) {
            l = 0L;
        }
        if (timeUnit.toMillis(j - l.longValue()) < this.f1662b042E042E) {
            return kmkkkm.TOO_EARLY;
        }
        Map<Integer, Long> map = this.f1659b042E042E042E;
        Integer numValueOf = Integer.valueOf(i);
        Long lValueOf = Long.valueOf(j);
        if (((f1641b042E + m1576b044D044D044D044D()) * f1641b042E) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = 17;
            f1626b042E042E = 91;
        }
        map.put(numValueOf, lValueOf);
        return kmkkkm.VALID;
    }

    /* JADX INFO: renamed from: b044Dэ044D044Dэ044D, reason: contains not printable characters */
    public static /* synthetic */ Handler m1574b044D044D044D044D(kkmmmk kkmmmkVar) {
        int i = f1641b042E;
        int i2 = f1637b042E042E;
        int i3 = i * (i + i2);
        int i4 = f1622b042E042E042E;
        if (i3 % i4 != 0) {
            f1641b042E = 92;
            f1626b042E042E = 12;
            if (((i2 + 92) * 92) % i4 != 12) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
        }
        return kkmmmkVar.f1642b042E042E042E042E042E;
    }

    /* JADX INFO: renamed from: b044Dэ044Dэ044D044D, reason: contains not printable characters */
    public static /* synthetic */ long m1575b044D044D044D044D(long j) {
        int i = f1641b042E;
        if (((f1637b042E042E + i) * i) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 63;
        }
        return m1583b043D(j);
    }

    /* JADX INFO: renamed from: b044Dээ044D044D044D, reason: contains not printable characters */
    public static int m1576b044D044D044D044D() {
        return 1;
    }

    /* JADX INFO: renamed from: b044Dээ044Dэ044D, reason: contains not printable characters */
    public static /* synthetic */ void m1577b044D044D044D(kkmmmk kkmmmkVar) throws Exception {
        int i = f1641b042E;
        int i2 = f1637b042E042E;
        if (((i + i2) * i) % f1622b042E042E042E != f1626b042E042E) {
            if ((i * (i2 + i)) % m1594b044D044D044D() != 0) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = 48;
            }
            f1641b042E = 8;
            f1626b042E042E = 96;
        }
        kkmmmkVar.m1585b044D044D044D044D044D();
    }

    /* JADX INFO: renamed from: bн043D043D043Dнн, reason: contains not printable characters */
    private void m1579b043D043D043D() throws Exception {
        String str;
        Object objInvoke;
        SharedPreferences sharedPreferencesM1584b043D = m1584b043D(this.f1653b042E042E042E042E);
        if (sharedPreferencesM1584b043D == null) {
            str = f1613b04230423042304230423;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("V˃\"%$3ʾʽʼ\u001b\u001e\u001d,ʷ", (char) 131, (char) 3);
            Class cls = Character.TYPE;
            try {
                objInvoke = gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "\u00151)5'b*&/3=;/\u0005k6<E1=;7s(>8J>>+NBDDRFPFI\u0005Y[I]O", (char) 232, (char) 4);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } else {
            SharedPreferences.Editor editorM2224b041E041E041E041E = xxxxkk.xxxxxk.m2224b041E041E041E041E(sharedPreferencesM1584b043D);
            if (editorM2224b041E041E041E041E != null) {
                synchronized (this.f1657b042E042E) {
                    try {
                        for (Integer num : f1640b042E.keySet()) {
                            String strM1562b043D043D043D = m1562b043D043D043D(num.intValue());
                            List<String> listM1565b043D043D = m1565b043D043D(num.intValue());
                            if (listM1565b043D043D != null && !listM1565b043D043D.isEmpty()) {
                                try {
                                    editorM2224b041E041E041E041E.putString(strM1562b043D043D043D, ((String) SharedPreferences.class.getMethod(wjjjjj.m1426b043704370437(",+;\u001b=<4:4", 'B', (char) 252, (char) 0), String.class, String.class).invoke(sharedPreferencesM1584b043D, strM1562b043D043D043D, "")).concat(TextUtils.join("", listM1565b043D043D)));
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            }
                        }
                        editorM2224b041E041E041E041E.apply();
                        this.f1642b042E042E042E042E042E.post(new Runnable() { // from class: com.threatmetrix.TrustDefender.kkmmmk.3

                            /* JADX INFO: renamed from: b042E042E042E042EЮ042E, reason: contains not printable characters */
                            public static int f1674b042E042E042E042E042E = 65;

                            /* JADX INFO: renamed from: b042EЮЮЮ042E042E, reason: contains not printable characters */
                            public static int f1675b042E042E042E = 1;

                            /* JADX INFO: renamed from: bЮЮЮЮ042E042E, reason: contains not printable characters */
                            public static int f1676b042E042E;

                            /* JADX INFO: renamed from: b044Dэ044D044D044Dэ, reason: contains not printable characters */
                            public static int m1602b044D044D044D044D() {
                                return 2;
                            }

                            /* JADX INFO: renamed from: bэ044D044D044D044Dэ, reason: contains not printable characters */
                            public static int m1603b044D044D044D044D() {
                                return 51;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                int i = 1;
                                while (true) {
                                    try {
                                        i /= 0;
                                    } catch (Exception unused) {
                                        if (((f1674b042E042E042E042E042E + f1675b042E042E042E) * f1674b042E042E042E042E042E) % m1602b044D044D044D044D() != f1676b042E042E) {
                                            f1674b042E042E042E042E042E = m1603b044D044D044D044D();
                                            f1676b042E042E = 63;
                                        }
                                        kkmmmk.this.m1567b043D();
                                        return;
                                    }
                                }
                            }
                        });
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            str = f1613b04230423042304230423;
            String strM1425b043704370438 = wjjjjj.m1425b043704370437(";Φ\u0007\n\t\u0018ΡΠΟ\u007f\u0003\u0002\u0011Κ", (char) 166, (char) 2);
            Class cls2 = Character.TYPE;
            try {
                objInvoke = gdddgd.class.getMethod(strM1425b043704370438, String.class, cls2, cls2).invoke(null, "\u001b7/;-h0,59CA5\u000bq<BK7CA=y.D>PDD1THJJXLVLO\u00191QWc_c\u0012fhVj\\", 'k', (char) 4);
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }
        kkmkkk.mkmkkk.e(str, (String) objInvoke);
    }

    /* JADX INFO: renamed from: bн043D043Dннн, reason: contains not printable characters */
    private Map<String, String> m1580b043D043D() throws Exception {
        HashMap map = new HashMap(9);
        int i = f1641b042E;
        if (((f1637b042E042E + i) * i) % f1622b042E042E042E != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 77;
        }
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("Gܭ\u0017\u001c\u001d.ܴܲܳ\u001e#$5ܹ", (char) 245, (char) 4);
        Class cls = Character.TYPE;
        try {
            try {
                try {
                    m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "82$.", (char) 220, (char) 5), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("d͐032A͉͋͊),+:̈́", 'T', (char) 3), String.class, cls, cls).invoke(null, "WSGS", (char) 160, (char) 4), this.f1660b042E042E));
                    try {
                        try {
                            m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("'ʔrut\u0004ʏʎʍknm|ʈ", (char) 220, (char) 5), String.class, cls, cls).invoke(null, "C=0?", (char) 151, (char) 5), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Nк\u001e#$5прс%*+<ц", 'D', 'X', (char) 0), String.class, cls, cls).invoke(null, "uobq", 'T', (char) 3), this.f1649b042E042E042E));
                            try {
                                String str = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("?ԩ\u000f\u0014\u0015&Ԯԯ\u0530\u0016\u001b\u001c-Ե", (char) 249, (char) 30, (char) 0), String.class, cls, cls).invoke(null, "\u0019\u0013\u0017\u0005", 'Z', (char) 2);
                                int i2 = f1641b042E;
                                if ((i2 * (f1637b042E042E + i2)) % f1622b042E042E042E != 0) {
                                    f1641b042E = m1570b044D044D044D044D044D();
                                    f1626b042E042E = m1570b044D044D044D044D044D();
                                }
                                try {
                                    m1569b044D044D044D044D044D(map, str, m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("NԸ\u001e#$5ԽԾԿ%*+<Մ", (char) 221, '\r', (char) 3), String.class, cls, cls).invoke(null, "gaeS", (char) 131, (char) 3), this.f1654b042E042E042E));
                                    try {
                                        try {
                                            try {
                                                m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u000eɻɺX[ZiɵɴRUTcɯ", (char) 155, (char) 3), String.class, cls, cls, cls).invoke(null, "84.:", 'B', (char) 252, (char) 0), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("nɜ:=<Kɗɖɕ365Dɐ", (char) 248, (char) 5), String.class, cls, cls).invoke(null, "LF>H", (char) 166, (char) 2), this.f1643b042E042E042E042E));
                                                try {
                                                    try {
                                                        m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("2̞}\u0001\u007f\u000f̙̘̗vyx\b̒", (char) 151, (char) 5), String.class, cls, cls).invoke(null, "<82E", (char) 163, (char) 1), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("7؟ؠ\b\r\u000e\u001fإئ\u000e\u0013\u0014%ث", (char) 155, (char) 4), String.class, cls, cls, cls).invoke(null, "\u001f\u0019\u0011\"", (char) 156, (char) 199, (char) 1), this.f1663b042E));
                                                        try {
                                                            try {
                                                                m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Fخ\u0016\u001b\u001c-سشص\u001d\"#4غ", (char) 160, (char) 4), String.class, cls, cls).invoke(null, "\u0007\u0001~w", '6', (char) 5), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u001fҊnst\u0006ҏҐґuz{\rҖ", (char) 20, (char) 4), String.class, cls, cls).invoke(null, "\r\u0007\u0005}", (char) 229, (char) 2), this.f1652b042E042E));
                                                                try {
                                                                    try {
                                                                        m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0004ϮϭNQP_ϨϧHKJYϢ", '/', (char) 5), String.class, cls, cls, cls).invoke(null, "^ZbO[", ':', 'O', (char) 0), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0001ɮɭKNM\\ɨɧEHGVɢ", (char) 239, (char) 5), String.class, cls, cls, cls).invoke(null, "QMUBN", (char) 239, (char) 146, (char) 0), this.f1658b042E042E));
                                                                        try {
                                                                            try {
                                                                                m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Mʺ\u0019\u001c\u001b*ʵʴʳ\u0012\u0015\u0014#ʮ", (char) 201, (char) 5), String.class, cls, cls).invoke(null, "WQWHY", (char) 28, (char) 2), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0010ͻͺZ]\\k͵ʹTWVeͯ", 'J', (char) 135, (char) 2), String.class, cls, cls, cls).invoke(null, "\u0012\f\u0012\u0003\u0014", ')', (char) 198, (char) 1), this.f1647b042E042E042E));
                                                                                try {
                                                                                    try {
                                                                                        m1569b044D044D044D044D044D(map, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Iδ\u0015\u0018\u0017&ίήέ\u000e\u0011\u0010\u001fΨ", 'L', (char) 5), String.class, cls, cls).invoke(null, "d`ha\\", 'z', (char) 4), m1566b043D043D((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("xɦDGFUɡɠɟ=@?Nɚ", (char) 162, (char) 3), String.class, cls, cls).invoke(null, ":4:1*", (char) 219, (char) 5), this.f1661b042E042E));
                                                                                        m1591b044D044D044D044D(map);
                                                                                        return map;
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
                                            } catch (Exception e11) {
                                                throw e11;
                                            }
                                        } catch (InvocationTargetException e12) {
                                            throw e12.getCause();
                                        }
                                    } catch (InvocationTargetException e13) {
                                        throw e13.getCause();
                                    }
                                } catch (InvocationTargetException e14) {
                                    throw e14.getCause();
                                }
                            } catch (InvocationTargetException e15) {
                                throw e15.getCause();
                            }
                        } catch (InvocationTargetException e16) {
                            throw e16.getCause();
                        }
                    } catch (InvocationTargetException e17) {
                        throw e17.getCause();
                    }
                } catch (InvocationTargetException e18) {
                    throw e18.getCause();
                }
            } catch (InvocationTargetException e19) {
                throw e19.getCause();
            }
        } catch (Exception e20) {
            throw e20;
        }
    }

    /* JADX INFO: renamed from: bн043Dн043Dнн, reason: contains not printable characters */
    private String m1581b043D043D(String str) throws Exception {
        Context context = this.f1653b042E042E042E042E;
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 39;
        }
        SharedPreferences sharedPreferencesM1584b043D = m1584b043D(context);
        if (sharedPreferencesM1584b043D != null) {
            return xxxxkk.xxxxxk.m2235b041E041E041E(sharedPreferencesM1584b043D, str, "");
        }
        String str2 = f1613b04230423042304230423;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\bϲϱRUTcϬϫLON]Ϧ", 'Z', (char) 2);
        Class cls = Character.TYPE;
        try {
            String str3 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "J\\WY\u0014YSZ\\d`R&\u000bSW^HRNH\u00035IAQCA,M??=I;C78qDD0B2", '.', '&', (char) 1);
            int i2 = f1641b042E;
            if ((i2 * (f1637b042E042E + i2)) % f1622b042E042E042E != 0) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
            kkmkkk.mkmkkk.e(str2, str3);
            return "";
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: bн043Dнннн, reason: contains not printable characters */
    private void m1582b043D() {
        this.f1659b042E042E042E.clear();
        this.f1659b042E042E042E.put(9, 0L);
        this.f1659b042E042E042E.put(4, 0L);
        this.f1659b042E042E042E.put(16, 0L);
        this.f1659b042E042E042E.put(5, 0L);
        Map<Integer, Long> map = this.f1659b042E042E042E;
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 17;
        }
        map.put(10, 0L);
        this.f1659b042E042E042E.put(2, 0L);
        this.f1659b042E042E042E.put(14, 0L);
        this.f1659b042E042E042E.put(6, 0L);
        if (xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418 >= xxxxkk.xkkkxk.xxkkxk.f2567b0416) {
            this.f1659b042E042E042E.put(35, 0L);
        }
    }

    /* JADX INFO: renamed from: bнн043Dннн, reason: contains not printable characters */
    private static long m1583b043D(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = 86;
            f1626b042E042E = m1570b044D044D044D044D044D();
            int i2 = f1641b042E;
            if ((i2 * (f1637b042E042E + i2)) % m1594b044D044D044D() != 0) {
                f1641b042E = 77;
                f1626b042E042E = 23;
            }
        }
        return jCurrentTimeMillis + timeUnit.toMillis(j - xxxxkk.xkkkkx.m2181b043504350435());
    }

    /* JADX INFO: renamed from: bннн043Dнн, reason: contains not printable characters */
    private static SharedPreferences m1584b043D(Context context) throws Exception {
        boolean zM2231b041E041E041E041E = xxxxkk.xxxxxk.m2231b041E041E041E041E();
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % m1594b044D044D044D() != 0) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        if (zM2231b041E041E041E041E) {
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("\u000eѷY\\[jѲѱѰRUTcѫ", (char) 156, (char) 199, (char) 1);
            Class cls = Character.TYPE;
            try {
                try {
                    try {
                        return (SharedPreferences) Context.class.getMethod(wjjjjj.m1425b043704370437("zw\u0006cwo\u007fqoZ{mmkwiqefs", '6', (char) 5), String.class, Integer.TYPE).invoke(context, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "fbYj", (char) 165, (char) 4), 0);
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
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1641b042E = m1570b044D044D044D044D044D();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: bэ044D044D044D044D044D, reason: contains not printable characters */
    private void m1585b044D044D044D044D044D() throws Exception {
        SharedPreferences.Editor editorM2224b041E041E041E041E;
        this.f1656b042E042E042E = 0L;
        m1567b043D();
        SharedPreferences sharedPreferencesM1584b043D = m1584b043D(this.f1653b042E042E042E042E);
        if (sharedPreferencesM1584b043D == null || (editorM2224b041E041E041E041E = xxxxkk.xxxxxk.m2224b041E041E041E041E(sharedPreferencesM1584b043D)) == null) {
            return;
        }
        for (Integer num : f1640b042E.keySet()) {
            int i = f1641b042E;
            if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
                f1641b042E = 57;
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
            String strM1562b043D043D043D = m1562b043D043D043D(num.intValue());
            int i2 = f1641b042E;
            if ((i2 * (f1637b042E042E + i2)) % f1622b042E042E042E != 0) {
                f1641b042E = 20;
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
            editorM2224b041E041E041E041E.remove(strM1562b043D043D043D);
        }
        editorM2224b041E041E041E041E.apply();
    }

    /* JADX INFO: renamed from: bэ044D044D044Dэ044D, reason: contains not printable characters */
    public static /* synthetic */ void m1586b044D044D044D044D(kkmmmk kkmmmkVar) throws Exception {
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            int iM1570b044D044D044D044D044D = m1570b044D044D044D044D044D();
            if ((iM1570b044D044D044D044D044D * (m1576b044D044D044D044D() + iM1570b044D044D044D044D044D)) % f1622b042E042E042E != 0) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
            f1641b042E = 35;
            f1626b042E042E = 84;
        }
        kkmmmkVar.m1579b043D043D043D();
    }

    /* JADX INFO: renamed from: bэ044D044Dэ044D044D, reason: contains not printable characters */
    public static /* synthetic */ DecimalFormat m1587b044D044D044D044D(kkmmmk kkmmmkVar) {
        int i = f1641b042E;
        int i2 = f1637b042E042E;
        int i3 = f1622b042E042E042E;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = 62;
            }
            f1641b042E = 17;
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        return kkmmmkVar.f1645b042E042E042E042E;
    }

    /* JADX INFO: renamed from: bэ044Dэ044D044D044D, reason: contains not printable characters */
    public static int m1588b044D044D044D044D() {
        return 0;
    }

    /* JADX INFO: renamed from: bэ044Dэ044Dэ044D, reason: contains not printable characters */
    public static /* synthetic */ void m1589b044D044D044D(kkmmmk kkmmmkVar) throws Throwable {
        kkmmmkVar.m1563b043D043D043D();
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = 11;
            f1626b042E042E = 71;
        }
        try {
            throw null;
        } catch (Exception unused) {
            f1641b042E = m1570b044D044D044D044D044D();
        }
    }

    /* JADX INFO: renamed from: bэ044Dээ044D044D, reason: contains not printable characters */
    public static /* synthetic */ int m1590b044D044D044D(kkmmmk kkmmmkVar, int i) {
        kkmmmkVar.f1651b042E042E042E = i;
        int i2 = f1641b042E;
        if (((f1637b042E042E + i2) * i2) % m1594b044D044D044D() != f1626b042E042E) {
            f1641b042E = 22;
            f1626b042E042E = 24;
            if (((f1637b042E042E + 22) * 22) % f1622b042E042E042E != 24) {
                f1641b042E = 12;
                f1626b042E042E = m1570b044D044D044D044D044D();
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: bээ044D044D044D044D, reason: contains not printable characters */
    private void m1591b044D044D044D044D(Map<String, String> map) throws Exception {
        if (map.size() == 0) {
            return;
        }
        int size = map.size();
        int i = this.f1644b042E042E042E042E / size;
        if (i == 0) {
            map.clear();
            return;
        }
        Iterator<Integer> it = f1640b042E.keySet().iterator();
        while (it.hasNext()) {
            String strM1562b043D043D043D = m1562b043D043D043D(it.next().intValue());
            String strSubstring = map.get(strM1562b043D043D043D);
            int length = 0;
            if (strSubstring != null && strSubstring.length() > i) {
                String strM1425b043704370437 = wjjjjj.m1425b043704370437("+֔֕{\u0001\u0002\u0013֛֚\u0002\u0007\b\u0019֠", (char) 163, (char) 1);
                Class cls = Character.TYPE;
                try {
                    int iLastIndexOf = strSubstring.lastIndexOf((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "\n", (char) 189, (char) 176, (char) 0), i - 1);
                    if (iLastIndexOf < 0) {
                        map.remove(strM1562b043D043D043D);
                    } else {
                        strSubstring = strSubstring.substring(0, iLastIndexOf);
                        map.put(strM1562b043D043D043D, strSubstring);
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            }
            size--;
            if (size > 0) {
                if (strSubstring == null) {
                    int iM1576b044D044D044D044D = (f1641b042E + m1576b044D044D044D044D()) * f1641b042E;
                    int i2 = f1622b042E042E042E;
                    if (iM1576b044D044D044D044D % i2 != f1626b042E042E) {
                        f1641b042E = 43;
                        f1626b042E042E = 79;
                    }
                    int i3 = f1641b042E;
                    if ((i3 * (f1637b042E042E + i3)) % i2 != 0) {
                        f1641b042E = 31;
                        f1626b042E042E = m1570b044D044D044D044D044D();
                    }
                } else {
                    length = strSubstring.length();
                }
                i += (i - length) / size;
            }
        }
    }

    /* JADX INFO: renamed from: bээ044D044Dэ044D, reason: contains not printable characters */
    public static /* synthetic */ String m1592b044D044D044D() {
        int i = f1641b042E;
        if (((f1637b042E042E + i) * i) % m1594b044D044D044D() != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 0;
        }
        return f1613b04230423042304230423;
    }

    /* JADX INFO: renamed from: bээ044Dэ044D044D, reason: contains not printable characters */
    public static /* synthetic */ List m1593b044D044D044D(kkmmmk kkmmmkVar, int i) {
        List<String> listM1565b043D043D = kkmmmkVar.m1565b043D043D(i);
        if (((m1570b044D044D044D044D044D() + f1637b042E042E) * m1570b044D044D044D044D044D()) % m1594b044D044D044D() != f1626b042E042E) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 22;
            if (((m1570b044D044D044D044D044D() + f1637b042E042E) * m1570b044D044D044D044D044D()) % f1622b042E042E042E != f1626b042E042E) {
                f1641b042E = m1570b044D044D044D044D044D();
                f1626b042E042E = 48;
            }
        }
        return listM1565b043D043D;
    }

    /* JADX INFO: renamed from: bэээ044D044D044D, reason: contains not printable characters */
    public static int m1594b044D044D044D() {
        return 2;
    }

    /* JADX INFO: renamed from: bээээ044D044D, reason: contains not printable characters */
    public static /* synthetic */ Map m1595b044D044D() {
        try {
            throw null;
        } catch (Exception unused) {
            f1641b042E = 92;
            try {
                throw null;
            } catch (Exception unused2) {
                f1641b042E = m1570b044D044D044D044D044D();
                try {
                    throw null;
                } catch (Exception unused3) {
                    f1641b042E = m1570b044D044D044D044D044D();
                    return f1640b042E;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b043D043Dнннн, reason: contains not printable characters */
    public void m1596b043D043D() throws Exception {
        if (f1625b042E042E) {
            return;
        }
        m1564b043D043D043D();
        Handler handler = this.f1642b042E042E042E042E042E;
        Runnable runnable = new Runnable() { // from class: com.threatmetrix.TrustDefender.kkmmmk.2

            /* JADX INFO: renamed from: b042E042EЮ042EЮ042E, reason: contains not printable characters */
            public static int f1669b042E042E042E042E = 0;

            /* JADX INFO: renamed from: b042EЮ042E042EЮ042E, reason: contains not printable characters */
            public static int f1670b042E042E042E042E = 2;

            /* JADX INFO: renamed from: bЮ042EЮ042EЮ042E, reason: contains not printable characters */
            public static int f1671b042E042E042E = 53;

            /* JADX INFO: renamed from: bЮЮ042E042EЮ042E, reason: contains not printable characters */
            public static int f1672b042E042E042E = 1;

            /* JADX INFO: renamed from: b044D044Dэ044D044Dэ, reason: contains not printable characters */
            public static int m1600b044D044D044D044D() {
                return 2;
            }

            /* JADX INFO: renamed from: bээ044D044D044Dэ, reason: contains not printable characters */
            public static int m1601b044D044D044D() {
                return 66;
            }

            @Override // java.lang.Runnable
            public void run() throws Exception {
                int i = f1671b042E042E042E;
                if (((f1672b042E042E042E + i) * i) % f1670b042E042E042E042E != f1669b042E042E042E042E) {
                    f1671b042E042E042E = m1601b044D044D044D();
                    f1669b042E042E042E042E = 80;
                }
                kkmmmk.m1586b044D044D044D044D(kkmmmk.this);
            }
        };
        int i = f1641b042E;
        if (((f1637b042E042E + i) * i) % f1622b042E042E042E != 0) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = m1570b044D044D044D044D044D();
        }
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = 72;
            f1626b042E042E = 6;
        }
        handler.postAtFrontOfQueue(runnable);
    }

    /* JADX INFO: renamed from: bнн043D043Dнн, reason: contains not printable characters */
    public Map<String, String> m1597b043D043D(long j, mmkmmm mmkmmmVar) {
        int i = f1641b042E;
        if ((i * (f1637b042E042E + i)) % f1622b042E042E042E != 0) {
            f1641b042E = m1570b044D044D044D044D044D();
            f1626b042E042E = 15;
        }
        if (f1625b042E042E) {
            return null;
        }
        m1564b043D043D043D();
        this.f1650b042E042E042E = j & kxxkkk.f1989b04330433043304330433;
        int i2 = mmkmmmVar.f2232b0417041704170417;
        if (i2 == 0) {
            i2 = f1638b042E;
        } else {
            int i3 = f1641b042E;
            if (((f1637b042E042E + i3) * i3) % f1622b042E042E042E != f1626b042E042E) {
                f1641b042E = 43;
                f1626b042E042E = 8;
            }
        }
        this.f1655b042E042E042E = i2;
        int i4 = mmkmmmVar.f2252b0417;
        if (i4 == 0) {
            i4 = f1627b042E;
        }
        this.f1662b042E042E = i4;
        int i5 = mmkmmmVar.f2247b04170417;
        if (i5 == 0) {
            i5 = 65536;
        }
        this.f1644b042E042E042E042E = i5;
        int i6 = mmkmmmVar.f2242b04170417;
        if (i6 > 0) {
            this.f1645b042E042E042E042E.setMaximumFractionDigits(i6);
        }
        Map<String, String> mapM1580b043D043D = m1580b043D043D();
        if (this.f1650b042E042E042E > 0) {
            this.f1642b042E042E042E042E042E.post(new Runnable() { // from class: com.threatmetrix.TrustDefender.kkmmmk.1

                /* JADX INFO: renamed from: b042E042E042EЮЮ042E, reason: contains not printable characters */
                public static int f1664b042E042E042E042E = 1;

                /* JADX INFO: renamed from: b042EЮ042EЮЮ042E, reason: contains not printable characters */
                public static int f1665b042E042E042E = 77;

                /* JADX INFO: renamed from: bЮ042E042EЮЮ042E, reason: contains not printable characters */
                public static int f1666b042E042E042E = 0;

                /* JADX INFO: renamed from: bЮЮЮ042EЮ042E, reason: contains not printable characters */
                public static int f1667b042E042E = 2;

                /* JADX INFO: renamed from: b044Dээ044D044Dэ, reason: contains not printable characters */
                public static int m1598b044D044D044D() {
                    return 45;
                }

                /* JADX INFO: renamed from: bэ044Dэ044D044Dэ, reason: contains not printable characters */
                public static int m1599b044D044D044D() {
                    return 2;
                }

                @Override // java.lang.Runnable
                public void run() throws Exception {
                    kkmmmk.m1577b044D044D044D(kkmmmk.this);
                    kkmmmk.m1589b044D044D044D(kkmmmk.this);
                }
            });
        }
        return mapM1580b043D043D;
    }
}
