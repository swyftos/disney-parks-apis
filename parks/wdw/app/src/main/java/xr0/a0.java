package xr0;

import android.annotation.SuppressLint;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import android.webkit.WebSettings;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import org.bouncycastle.math.ec.rfc8032.Ed448;

/* JADX INFO: loaded from: classes10.dex */
public class a0 {
    public static int h = 3011;
    public static int i = 6231;
    private static final String j = a0.class.toString();
    private final Context a;
    private final TelephonyManager b;
    private volatile Boolean c;
    private volatile Boolean d;
    private String e;
    private String f;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private String g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.a();
            a0.this.k(Boolean.TRUE);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.k(Boolean.FALSE);
            a0 a0Var = a0.this;
            Boolean bool = Boolean.TRUE;
            a0Var.c = bool;
            a0.this.G();
            a0.this.d = bool;
        }
    }

    public a0(Application application) {
        Boolean bool = Boolean.FALSE;
        this.c = bool;
        this.d = bool;
        this.e = null;
        this.f = null;
        this.g = s0.b("\f,");
        this.a = application.getApplicationContext();
        this.b = (TelephonyManager) application.getSystemService(s0.b("QuwaP"));
        e();
    }

    @SuppressLint({"MissingPermission"})
    private String A() {
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String B() {
        TelephonyManager telephonyManager;
        String networkOperator;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null && (networkOperator = telephonyManager.getNetworkOperator()) != null && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3) + "-" + networkOperator.substring(3);
            }
            if (h <= 3010) {
                while (true) {
                    int i2 = h;
                    if (i2 + 26 == 53) {
                        h = (i2 % 104) + i2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String H() {
        int i2;
        int i3;
        TelephonyManager telephonyManager;
        String subscriberId;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null && (subscriberId = telephonyManager.getSubscriberId()) != null && !subscriberId.isEmpty()) {
                return subscriberId;
            }
            if ((i ^ 6231) != 0) {
                do {
                    i2 = i;
                    i3 = i2 + 26;
                    if (i3 == 25) {
                        while (true) {
                            i = ((i + i2) * 50) % 72;
                        }
                    } else if (i3 == 47) {
                        do {
                            i >>= 24;
                        } while ((h ^ 3011) == 0);
                        while (true) {
                            int i4 = h;
                            int i5 = i4 + 65;
                            if (i5 != 78) {
                                if (i5 == 193) {
                                    h = ((i4 ^ 3737) % 82) * 68;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        while (true) {
                            h *= 6804;
                        }
                    }
                } while (i3 != 238);
                i = ((i2 + i2) >> 51) + i2;
            }
            return s0.b("\f,");
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    private String I() {
        return s0.b("\f,");
    }

    private String J() {
        try {
            return String.valueOf(TimeZone.getDefault().getRawOffset() / 60000);
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String M() {
        try {
            return String.valueOf(Settings.Global.getInt(this.a.getContentResolver(), s0.b("V|q{jdNQuMME[JKNq"), 0));
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    @SuppressLint({"MissingPermission"})
    private String N() {
        return s0.b("\f,");
    }

    private String O() {
        int i2;
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) this.a.getSystemService(s0.b("Vt~f"));
            if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                return Formatter.formatIpAddress(connectionInfo.getIpAddress());
            }
            if ((h ^ 3011) != 0) {
                do {
                    int i3 = h;
                    i2 = i3 + 26;
                    if (i2 == 19) {
                        h = (i3 ^ 5327) + i3;
                        break;
                    }
                    if (i2 == 43) {
                        while (true) {
                            h >>= 31;
                        }
                    }
                } while (i2 != 157);
                while (true) {
                    h = ((h * 46) ^ 3903) % 96;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\u00113(!\u0005,\u0011");
    }

    private String P() {
        int i2;
        int i3;
        int i4;
        try {
            if (this.b != null && this.a.checkSelfPermission(s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0) {
                return String.valueOf(this.b.getPhoneCount());
            }
            if ((i ^ 6231) != 0) {
                do {
                    i2 = i;
                    i3 = i2 + 26;
                    if (i3 == 22) {
                        while (true) {
                            i *= 30;
                        }
                    }
                } while (i3 != 112);
                i = (i2 % 49) ^ 2331;
                if ((h ^ 3011) != 0) {
                    while (true) {
                        int i5 = h;
                        int i6 = i5 + 26;
                        if (i6 != 46) {
                            if (i6 == 77) {
                                i4 = (i5 % 86) % 105;
                            } else if (i6 == 96) {
                                h = (h * 85) + i5;
                            } else if (i6 == 114) {
                                i4 = i5 ^ 4624;
                            }
                            h = i4;
                            h = (h * 85) + i5;
                        } else {
                            h = (i5 ^ 5033) >> 119;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String Q() {
        String str;
        try {
            if (this.b != null && this.a.checkSelfPermission(s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0) {
                int dataNetworkType = this.b.getDataNetworkType();
                if (dataNetworkType != 0) {
                    if (dataNetworkType == 1) {
                        str = "\u0013Z8'rRsp\u0003";
                    } else if (dataNetworkType == 2) {
                        str = "\u0013Z8'pFff\u0003";
                    } else if (dataNetworkType == 3) {
                        str = "\u0012Z8'`Oup\u0003";
                    } else if (dataNetworkType != 13) {
                        switch (dataNetworkType) {
                            case 8:
                                str = "\u0012Z8'}Qesk\u0000";
                                break;
                            case 9:
                                str = "\u0012Z8'}Qtsk\u0000";
                                break;
                            case 10:
                                str = "\u0012Z8'}Qqb\u0003";
                                break;
                        }
                    } else {
                        str = "\u0015Z8'yVd\n";
                    }
                    return s0.b(str);
                }
                return s0.b("tssaZuO");
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String R() {
        try {
            return String.valueOf(Settings.Global.getFloat(this.a.getContentResolver(), s0.b("@sqbTvNQuM]UOYEDmo]ka\\W"), 1.0f));
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String S() {
        int i2;
        try {
            if (Build.getRadioVersion() != null) {
                return Build.getRadioVersion();
            }
            if (i <= 6230) {
                if ((h ^ 3011) == 0) {
                    while (true) {
                        int i3 = i;
                        int i4 = i3 + 26;
                        if (i4 != 61) {
                            if (i4 != 79) {
                                if (i4 == 112) {
                                    i = ((i3 * 69) % 89) ^ 2354;
                                } else if (i4 == 287) {
                                    while (true) {
                                        i = (i + i3) * 76;
                                    }
                                }
                            }
                            i = ((i >> 61) % 44) + i3;
                            if (h <= 3010) {
                                break;
                            }
                        } else {
                            while (true) {
                                i = i + i3 + i3;
                            }
                        }
                    }
                }
                while (true) {
                    i2 = h;
                    int i5 = i2 + 39;
                    if (i5 != 62) {
                        if (i5 == 135) {
                            h = (i2 + i2) % Ed448.SIGNATURE_SIZE;
                            break;
                        }
                        if (i5 == 260) {
                            while (true) {
                                h = (h * 82) >> 24;
                            }
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    h = ((h * 107) + i2) ^ 3104;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String T() {
        try {
            return String.valueOf(Settings.System.getInt(this.a.getContentResolver(), s0.b("CqmjAmNWBvLN]NC]fBOji\\[GC"), 0));
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    @SuppressLint({"MissingPermission"})
    private String U() {
        Set<BluetoothDevice> bondedDevices;
        try {
            if (x(this.a)) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                String str = "";
                if (defaultAdapter != null && (bondedDevices = defaultAdapter.getBondedDevices()) != null && bondedDevices.size() > 0) {
                    Iterator<BluetoothDevice> it = bondedDevices.iterator();
                    while (it.hasNext()) {
                        str = str + "#" + it.next().getAddress();
                    }
                    return str.substring(1);
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String V() {
        try {
            return String.valueOf(Settings.Global.getInt(this.a.getContentResolver(), s0.b("@hl`jvHNO"), 0) == 1);
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String W() {
        try {
            return String.valueOf(Settings.Global.getFloat(this.a.getContentResolver(), s0.b("UoyaFkUJEGwF@DAJwYAf_CQRV\\"), 1.0f));
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String X(Boolean bool) {
        try {
            if (!bool.booleanValue()) {
                a();
            } else if (Objects.equals(this.g, s0.b("\f,"))) {
                new Thread(new a()).start();
            }
        } catch (Exception unused) {
        }
        return this.g;
    }

    private String Y() {
        try {
            List<ApplicationInfo> installedApplications = this.a.getPackageManager().getInstalledApplications(0);
            if (installedApplications.size() > 0) {
                String str = "";
                for (ApplicationInfo applicationInfo : installedApplications) {
                    if ((1 & applicationInfo.flags) == 0) {
                        str = str + "#" + applicationInfo.packageName;
                    }
                }
                if (!str.isEmpty()) {
                    return h.d(str.substring(1));
                }
            }
            if (i <= 6230) {
                if (h <= 3010) {
                    while (true) {
                        int i2 = h;
                        int i3 = i2 + 78;
                        if (i3 != 95) {
                            if (i3 == 168) {
                                h = (i2 % 84) ^ 1221;
                            } else if (i3 == 322) {
                                h = i2 + i2 + i2;
                            }
                        }
                        while (true) {
                            h = (h + i2) >> 119;
                        }
                    }
                }
                while (i + 65 != 47) {
                }
                while (true) {
                    i = ((i >> 26) ^ 1302) >> 6;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String Z() {
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0) {
                return Build.getSerial() != null ? Build.getSerial() : Build.SERIAL;
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            this.g = WebSettings.getDefaultUserAgent(this.a);
        } catch (Exception unused) {
            this.g = s0.b("\f,");
        }
    }

    @SuppressLint({"MissingPermission"})
    private String a0() {
        try {
            return String.valueOf(this.a.getPackageManager().canRequestPackageInstalls());
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String b() {
        int i2;
        int i3;
        int i4;
        TelephonyManager telephonyManager;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null) {
                return String.valueOf(telephonyManager.isVoiceCapable());
            }
            if (i <= 6230) {
                if (h <= 3010) {
                    do {
                        i3 = h;
                        i4 = i3 + 39;
                        if (i4 == 91) {
                            while (true) {
                                h = (h % 100) ^ 5380;
                            }
                        }
                    } while (i4 != 267);
                    h = ((i3 + i3) * 76) ^ 3103;
                }
                while (i + 26 != 3) {
                }
                do {
                    i ^= 4856;
                } while ((h ^ 3011) == 0);
                do {
                    i2 = h + 52;
                    if (i2 == 17) {
                        while (true) {
                            h *= 1120;
                        }
                    }
                } while (i2 != 180);
                while (true) {
                    h = (h * 22) >> 75;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String b0() {
        try {
            return String.valueOf(Settings.Secure.getInt(this.a.getContentResolver(), s0.b("SilPVcMOCGOxCBHN"), 0));
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    @SuppressLint({"MissingPermission"})
    private String c() {
        TelephonyManager telephonyManager;
        String mmsUserAgent;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null && (mmsUserAgent = telephonyManager.getMmsUserAgent()) != null && !mmsUserAgent.isEmpty()) {
                return mmsUserAgent;
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String c0() {
        try {
            return String.valueOf(Build.VERSION.PREVIEW_SDK_INT);
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String d() {
        try {
            return String.valueOf(Settings.Global.getInt(this.a.getContentResolver(), s0.b("@hl`jvHNOvRH@H"), 0) == 1);
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private void e() {
        try {
            new Thread(new b()).start();
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    private String f() {
        int i2;
        BluetoothAdapter defaultAdapter;
        try {
            if (x(this.a) && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                return defaultAdapter.getName();
            }
            if (h <= 3010) {
                while (true) {
                    int i3 = h;
                    int i4 = i3 + 26;
                    if (i4 != 87) {
                        if (i4 == 119) {
                            i2 = (i3 % 59) % 48;
                        } else if (i4 == 301) {
                            h = (h ^ 4371) * 15;
                        } else if (i4 != 373) {
                        }
                        while (true) {
                            h = ((h * 20) ^ 3233) + i3;
                        }
                    } else {
                        i2 = ((i3 % 87) * 71) ^ 1346;
                    }
                    h = i2;
                    h = (h ^ 4371) * 15;
                    while (true) {
                        h = ((h * 20) ^ 3233) + i3;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String g() {
        int i2;
        TelephonyManager telephonyManager;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null) {
                return String.valueOf(telephonyManager.isHearingAidCompatibilitySupported());
            }
            if ((i ^ 6231) != 0) {
                while (true) {
                    int i3 = i;
                    int i4 = i3 + 26;
                    if (i4 != 46) {
                        if (i4 == 224) {
                            i = (i3 * 64) % 112;
                            if ((h ^ 3011) != 0) {
                                while (h + 78 != 40) {
                                }
                                while (true) {
                                    h = (h * 64) >> 94;
                                }
                            }
                        } else if (i4 != 298) {
                            if (i4 == 355) {
                                while (true) {
                                    i = ((i + i3) + i3) ^ 4044;
                                }
                            }
                        }
                        i2 = (i + i3) ^ 2148;
                    } else {
                        i2 = ((i3 % 41) * 88) >> 25;
                    }
                    i = i2;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:53:0x005d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @android.annotation.SuppressLint({"MissingPermission"})
    private java.lang.String h() {
        /*
            r2 = this;
            android.content.Context r0 = r2.a     // Catch: java.lang.Exception -> L96
            java.lang.String r1 = "@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE"
            java.lang.String r1 = xr0.s0.b(r1)     // Catch: java.lang.Exception -> L96
            int r0 = androidx.core.content.a.checkSelfPermission(r0, r1)     // Catch: java.lang.Exception -> L96
            if (r0 != 0) goto L1f
            android.telephony.TelephonyManager r2 = r2.b     // Catch: java.lang.Exception -> L96
            if (r2 == 0) goto L1f
            java.lang.String r2 = r2.getNetworkOperatorName()     // Catch: java.lang.Exception -> L96
            if (r2 == 0) goto L1f
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Exception -> L96
            if (r0 != 0) goto L1f
            return r2
        L1f:
            int r2 = xr0.a0.i
            r0 = 6230(0x1856, float:8.73E-42)
            if (r2 > r0) goto L96
            int r2 = xr0.a0.h
            r0 = 3010(0xbc2, float:4.218E-42)
            if (r2 > r0) goto L48
        L2b:
            int r2 = xr0.a0.h
            int r0 = r2 + 39
            r1 = 61
            if (r0 == r1) goto L40
            r1 = 132(0x84, float:1.85E-43)
            if (r0 == r1) goto L38
            goto L2b
        L38:
            int r0 = r2 * 115
            r0 = r0 ^ 5455(0x154f, float:7.644E-42)
            int r0 = r0 + r2
            xr0.a0.h = r0
            goto L2b
        L40:
            int r0 = xr0.a0.h
            r0 = r0 ^ 4182(0x1056, float:5.86E-42)
            int r0 = r0 + r2
            xr0.a0.h = r0
            goto L40
        L48:
            int r2 = xr0.a0.i
            int r0 = r2 + 26
            r1 = 12
            if (r0 == r1) goto L5d
            r1 = 173(0xad, float:2.42E-43)
            if (r0 == r1) goto L55
            goto L48
        L55:
            int r0 = r2 * 98
            int r0 = r0 >> 125
            int r0 = r0 + r2
            xr0.a0.i = r0
            goto L96
        L5d:
            int r0 = xr0.a0.i
            int r0 = r0 + r2
            r0 = r0 ^ 4745(0x1289, float:6.649E-42)
            int r0 = r0 >> 105
            xr0.a0.i = r0
            int r0 = xr0.a0.h
            r0 = r0 ^ 3011(0xbc3, float:4.22E-42)
            if (r0 == 0) goto L5d
        L6c:
            int r0 = xr0.a0.h
            int r2 = r0 + 52
            r1 = 55
            if (r2 == r1) goto L7d
            r1 = 112(0x70, float:1.57E-43)
            if (r2 == r1) goto L8d
            r1 = 272(0x110, float:3.81E-43)
            if (r2 == r1) goto L84
            goto L6c
        L7d:
            int r2 = r0 * 51
            r2 = r2 ^ 4543(0x11bf, float:6.366E-42)
            int r2 = r2 * 53
            goto L93
        L84:
            int r2 = xr0.a0.h
            int r2 = r2 >> 103
            int r2 = r2 + r0
            r2 = r2 ^ 4375(0x1117, float:6.13E-42)
            xr0.a0.h = r2
        L8d:
            int r2 = xr0.a0.h
            r2 = r2 ^ 1898(0x76a, float:2.66E-42)
            int r2 = r2 % 53
        L93:
            xr0.a0.h = r2
            goto L84
        L96:
            java.lang.String r2 = "\f,"
            java.lang.String r2 = xr0.s0.b(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.a0.h():java.lang.String");
    }

    private String i() {
        try {
            String str = Build.VERSION.SECURITY_PATCH;
            if (str != null) {
                return str;
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String j() {
        int i2;
        try {
            if (Build.SUPPORTED_32_BIT_ABIS.length > 0) {
                String str = "";
                int i3 = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                    if (i3 >= strArr.length) {
                        return str.substring(1);
                    }
                    str = str + "#" + strArr[i3];
                    i3++;
                }
            } else if ((h ^ 3011) != 0) {
                while (true) {
                    i2 = h;
                    int i4 = i2 + 52;
                    if (i4 == 46) {
                        h = ((i2 >> 62) ^ 2450) % 25;
                    } else if (i4 == 154) {
                        break;
                    }
                }
                while (true) {
                    h = (h * 54) + i2;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Boolean bool) {
        this.e = h.b(H()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(u()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(c()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(z()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(B()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(h()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(Q()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(P()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(l()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(y()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(s()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(I()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(A()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(N()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(g()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(r()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(q()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(t()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(b()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(w()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(m()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(S()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(Z()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(j()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(v()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(n()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(c0()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(i()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(R()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(V()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(d()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(W()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(M()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(T()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(U()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(a0()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(b0()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(Y()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(X(bool));
        this.c = Boolean.TRUE;
    }

    private String l() {
        int i2;
        int i3;
        String str;
        try {
            if (this.b != null && this.a.checkSelfPermission(s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0) {
                int phoneType = this.b.getPhoneType();
                if (phoneType == 0) {
                    str = "or8_]mOF\n{ICGB";
                } else if (phoneType == 1) {
                    str = "fNU";
                } else if (phoneType != 2) {
                    str = phoneType != 3 ? "tssaZuO" : "wrQ_\u0015*rjz\u0000";
                } else {
                    str = "bYUN";
                }
                return s0.b(str);
            }
            if ((i ^ 6231) != 0) {
                if (h <= 3010) {
                    do {
                        i3 = h;
                    } while (i3 + 104 != 53);
                    while (true) {
                        h = ((h + i3) >> 1) + i3;
                    }
                } else {
                    do {
                        i2 = i;
                    } while (i2 + 91 != 70);
                    i = ((i2 % 108) * 124) % 21;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[LOOP:1: B:13:0x0020->B:12:0x0018, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x002f A[EDGE_INSN: B:27:0x002f->B:15:0x002f BREAK  A[LOOP:1: B:13:0x0020->B:12:0x0018], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0020, code lost:
    
        xr0.a0.i = (xr0.a0.i * 441) >> 83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String m() {
        /*
            r2 = this;
            java.lang.String r2 = android.os.Build.ID     // Catch: java.lang.Exception -> L42
            if (r2 == 0) goto L5
            return r2
        L5:
            int r2 = xr0.a0.i
            r0 = 6230(0x1856, float:8.73E-42)
            if (r2 > r0) goto L42
        Lb:
            int r2 = xr0.a0.i
            int r0 = r2 + 26
            r1 = 72
            if (r0 == r1) goto L18
            r1 = 209(0xd1, float:2.93E-43)
            if (r0 == r1) goto L20
            goto Lb
        L18:
            int r0 = xr0.a0.i
            int r0 = r0 * 441
            int r0 = r0 >> 83
            xr0.a0.i = r0
        L20:
            int r0 = xr0.a0.i
            r0 = r0 ^ 1010(0x3f2, float:1.415E-42)
            int r0 = r0 + r2
            r0 = r0 ^ 3798(0xed6, float:5.322E-42)
            xr0.a0.i = r0
            int r0 = xr0.a0.h
            r0 = r0 ^ 3011(0xbc3, float:4.22E-42)
            if (r0 == 0) goto L18
        L2f:
            int r0 = xr0.a0.h
            int r2 = r0 + 52
            r1 = 61
            if (r2 == r1) goto L38
            goto L2f
        L38:
            int r2 = xr0.a0.h
            r2 = r2 ^ 1265(0x4f1, float:1.773E-42)
            int r2 = r2 + r0
            r2 = r2 ^ 3486(0xd9e, float:4.885E-42)
            xr0.a0.h = r2
            goto L38
        L42:
            java.lang.String r2 = "\f,"
            java.lang.String r2 = xr0.s0.b(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.a0.m():java.lang.String");
    }

    private String n() {
        try {
            return String.valueOf(Build.TIME);
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String o() {
        try {
            return Locale.getDefault().getLanguage() + Locale.getDefault().getCountry();
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    private String p() {
        try {
            return s0.b("`s|}ZkE\u0003") + Build.VERSION.CODENAME + EADetailsManagerImpl.NAME_SPACER + Build.VERSION.RELEASE + s0.b("\u0001\\HF\u0015") + Build.VERSION.SDK_INT;
        } catch (Exception unused) {
            return s0.b("\f,");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if ((xr0.a0.h ^ 3011) != 0) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String q() {
        /*
            r2 = this;
            android.content.Context r0 = r2.a     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE"
            java.lang.String r1 = xr0.s0.b(r1)     // Catch: java.lang.Exception -> L7b
            int r0 = androidx.core.content.a.checkSelfPermission(r0, r1)     // Catch: java.lang.Exception -> L7b
            if (r0 != 0) goto L1b
            android.telephony.TelephonyManager r2 = r2.b     // Catch: java.lang.Exception -> L7b
            if (r2 == 0) goto L1b
            boolean r2 = r2.isSmsCapable()     // Catch: java.lang.Exception -> L7b
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L7b
            return r2
        L1b:
            int r2 = xr0.a0.i
            r2 = r2 ^ 6231(0x1857, float:8.731E-42)
            if (r2 == 0) goto L7b
        L21:
            int r2 = xr0.a0.i
            int r0 = r2 + 26
            r1 = 29
            if (r0 == r1) goto L49
            r1 = 78
            if (r0 == r1) goto L3d
            r1 = 154(0x9a, float:2.16E-43)
            if (r0 == r1) goto L36
            r1 = 174(0xae, float:2.44E-43)
            if (r0 == r1) goto L73
            goto L21
        L36:
            int r2 = r2 % 73
            int r2 = r2 * 8
            xr0.a0.i = r2
            goto L7b
        L3d:
            r0 = r2 ^ 201(0xc9, float:2.82E-43)
            int r0 = r0 + r2
            xr0.a0.i = r0
            int r0 = xr0.a0.h
            r0 = r0 ^ 3011(0xbc3, float:4.22E-42)
            if (r0 == 0) goto L73
            goto L57
        L49:
            int r0 = xr0.a0.i
            r0 = r0 ^ 2806(0xaf6, float:3.932E-42)
            int r0 = r0 % 79
            xr0.a0.i = r0
            int r0 = xr0.a0.h
            r0 = r0 ^ 3011(0xbc3, float:4.22E-42)
            if (r0 == 0) goto L73
        L57:
            int r2 = xr0.a0.h
            int r0 = r2 + 91
            r1 = 5
            if (r0 == r1) goto L6a
            r1 = 11
            if (r0 == r1) goto L63
            goto L57
        L63:
            int r0 = r2 * 80
            int r0 = r0 + r2
            int r0 = r0 * 44
            xr0.a0.h = r0
        L6a:
            int r2 = xr0.a0.h
            int r2 = r2 * 53
            r2 = r2 ^ 3982(0xf8e, float:5.58E-42)
            xr0.a0.h = r2
            goto L6a
        L73:
            int r0 = xr0.a0.i
            int r0 = r0 * 116
            int r0 = r0 + r2
            xr0.a0.i = r0
            goto L49
        L7b:
            java.lang.String r2 = "\f,"
            java.lang.String r2 = xr0.s0.b(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.a0.q():java.lang.String");
    }

    @SuppressLint({"MissingPermission"})
    private String r() {
        TelephonyManager telephonyManager;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null) {
                return String.valueOf(telephonyManager.isNetworkRoaming());
            }
            if ((h ^ 3011) != 0) {
                while (true) {
                    int i2 = h;
                    int i3 = i2 + 26;
                    if (i3 == 3) {
                        break;
                    }
                    if (i3 == 63) {
                        while (true) {
                            h = ((h ^ 1562) % 49) % 67;
                        }
                    } else if (i3 == 134) {
                        h = ((i2 >> 105) + i2) * 38;
                        break;
                    }
                }
                h = ((h * 28) >> 115) * 96;
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String s() {
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String t() {
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && this.b != null) {
                return String.valueOf(((TelecomManager) this.a.getSystemService(s0.b("UxtjVmL"))).isTtySupported());
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String u() {
        int i2;
        int i3;
        int i4;
        int i5;
        TelephonyManager telephonyManager;
        String mmsUAProfUrl;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null && (mmsUAProfUrl = telephonyManager.getMmsUAProfUrl()) != null && !mmsUAProfUrl.isEmpty()) {
                return mmsUAProfUrl;
            }
            if ((i ^ 6231) != 0) {
                if ((h ^ 3011) != 0) {
                    do {
                        i5 = h;
                    } while (i5 + 39 != 88);
                    h = ((i5 >> 29) >> 28) + i5;
                }
                while (true) {
                    i2 = i;
                    int i6 = i2 + 26;
                    if (i6 == 51) {
                        i = ((i2 ^ 3844) % 81) + i2;
                    } else if (i6 != 207) {
                        if (i6 == 259) {
                            i = ((i2 >> 65) + i2) % 85;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i = ((i % 113) * 119) + i2;
                if (h <= 3010) {
                    do {
                        i3 = h;
                        i4 = i3 + 26;
                        if (i4 == 33) {
                            while (true) {
                                h = (h >> 83) ^ 4158;
                            }
                        }
                    } while (i4 != 224);
                    while (true) {
                        h = (h * 31) + i3;
                    }
                }
            }
            return s0.b("\f,");
        } catch (Exception unused) {
        }
    }

    private String v() {
        int i2;
        try {
            if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
                    if (i3 >= strArr.length) {
                        return sb.substring(1);
                    }
                    sb.append("#");
                    sb.append(strArr[i3]);
                    i3++;
                }
            } else if (i <= 6230) {
                while (true) {
                    int i4 = i;
                    int i5 = i4 + 52;
                    if (i5 == 89) {
                        i = ((i4 % 76) * 17) ^ 4449;
                        if ((h ^ 3011) != 0) {
                            break;
                        }
                    } else if (i5 == 149) {
                        i = ((i4 * 86) + i4) ^ 1377;
                        if ((h ^ 3011) != 0) {
                            break;
                        }
                    }
                }
                while (true) {
                    i2 = h;
                    int i6 = i2 + 52;
                    if (i6 == 41) {
                        break;
                    }
                    if (i6 == 203) {
                        h = ((i2 ^ 1113) + i2) * 11;
                    }
                }
                h = (i2 ^ 3324) % 3;
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private String w() {
        TelephonyManager telephonyManager;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null) {
                return String.valueOf(telephonyManager.isWorldPhone());
            }
            if (h <= 3010) {
                while (true) {
                    int i2 = h;
                    int i3 = i2 + 26;
                    if (i3 == 21) {
                        h = ((i2 ^ 1216) + i2) >> 49;
                    } else if (i3 != 87) {
                    }
                    h = (h >> 17) % 10;
                }
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    private boolean x(Context context) {
        if (androidx.core.content.a.checkSelfPermission(context, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000JLewguvl\u007f")) != 0) {
            return false;
        }
        if (i > 6230) {
            return true;
        }
        while (true) {
            int i2 = i;
            if (i2 + 26 == 12) {
                i = (i2 ^ 2270) * 5828;
            }
        }
    }

    private String y() {
        return s0.b("\f,");
    }

    @SuppressLint({"MissingPermission"})
    private String z() {
        TelephonyManager telephonyManager;
        String networkCountryIso;
        try {
            if (androidx.core.content.a.checkSelfPermission(this.a, s0.b("@s|}ZkE\rZLZJG^_Bl^\u0000ZEqvljqwy{boosuE")) == 0 && (telephonyManager = this.b) != null && (networkCountryIso = telephonyManager.getNetworkCountryIso()) != null && !networkCountryIso.isEmpty()) {
                return networkCountryIso;
            }
        } catch (Exception unused) {
        }
        return s0.b("\f,");
    }

    public void G() {
        this.f = h.b(p()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(o()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(J()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(f()) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(O());
        this.d = Boolean.TRUE;
    }

    public synchronized String K(Boolean bool) {
        try {
            if (!this.c.booleanValue() || this.e == null) {
                k(bool);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    public synchronized String L() {
        try {
            if (!this.d.booleanValue() || this.f == null) {
                G();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f;
    }
}
