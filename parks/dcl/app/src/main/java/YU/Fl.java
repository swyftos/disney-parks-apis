package YU;

import android.annotation.SuppressLint;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import android.webkit.WebSettings;
import androidx.core.content.ContextCompat;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class Fl {

    /* JADX INFO: Incorrect field signature: Llong; */
    private static final String VYuAUs = Fl.class.toString();
    public static int ZDA = 3659;
    public static int bqS = 2390;
    private final TelephonyManager AzvIIa;
    private volatile Boolean FAhjLq;
    private String VgPxtM;
    private String VjOFuL;
    private String XgDjmk;
    private final Context endhjJ;
    private volatile Boolean iFDZkh;

    class Ae implements Runnable {
        Ae() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fl.this.VCaiCi(Boolean.FALSE);
            Fl fl = Fl.this;
            Boolean bool = Boolean.TRUE;
            fl.FAhjLq = bool;
            Fl.this.buildCommonDeviceInfo();
            Fl.this.iFDZkh = bool;
        }
    }

    class Fm implements Runnable {
        Fm() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fl.this.qkrGXn();
            Fl.this.VCaiCi(Boolean.TRUE);
        }
    }

    public Fl(Application application) {
        Boolean bool = Boolean.FALSE;
        this.FAhjLq = bool;
        this.iFDZkh = bool;
        this.XgDjmk = null;
        this.VgPxtM = null;
        this.VjOFuL = CircleProgressBar.zw("44");
        this.endhjJ = application;
        this.AzvIIa = (TelephonyManager) application.getSystemService(CircleProgressBar.zw("impaH"));
        qYhAZp();
    }

    @SuppressLint({"MissingPermission"})
    private String AMzHEa() {
        try {
            if (qwlJxW(this.endhjJ)) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                String str = "";
                if (defaultAdapter != null) {
                    Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
                    if (bondedDevices.size() > 0) {
                        Iterator<BluetoothDevice> it = bondedDevices.iterator();
                        while (it.hasNext()) {
                            str = str + Constants.NUMERAL + it.next().getAddress();
                        }
                        return str.substring(1);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String AOJmTb() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.isNetworkRoaming());
            }
            if ((bqS ^ 2390) != 0) {
                if ((ZDA ^ 3659) != 0) {
                    while (true) {
                        int i = ZDA;
                        int i2 = i + 39;
                        if (i2 != 8) {
                            if (i2 != 45) {
                                if (i2 == 157) {
                                    ZDA = (ZDA * OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED) % 96;
                                }
                            }
                            while (true) {
                                ZDA = ((ZDA * 65) % 96) ^ 5277;
                                ZDA = (ZDA * OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED) % 96;
                            }
                        } else {
                            ZDA = (i ^ 3578) >> 118;
                        }
                    }
                }
                while (true) {
                    int i3 = bqS;
                    int i4 = i3 + 26;
                    if (i4 != 42) {
                        if (i4 == 184) {
                            bqS = (i3 ^ 3485) % 24;
                            if ((ZDA ^ 3659) == 0) {
                                break;
                            }
                            while (true) {
                                int i5 = ZDA;
                                int i6 = i5 + 52;
                                if (i6 == 96) {
                                    ZDA = (i5 % 55) % 113;
                                } else {
                                    if (i6 == 180) {
                                        break;
                                    }
                                    if (i6 != 234) {
                                        if (i6 == 289) {
                                            ZDA = (i5 >> 59) >> 94;
                                            break;
                                        }
                                    }
                                }
                                ZDA = ((ZDA >> 42) >> 22) + i5;
                            }
                            while (true) {
                                ZDA = (ZDA >> 19) * 94;
                            }
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    bqS = (bqS * 6) >> 109;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String AbuHVT() {
        int i;
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.isVoiceCapable());
            }
            if ((ZDA ^ 3659) != 0) {
                do {
                    int i2 = ZDA;
                    i = i2 + 26;
                    if (i == 43) {
                        ZDA = (i2 ^ 2717) + i2;
                        break;
                    }
                } while (i != 76);
                while (true) {
                    ZDA = ((ZDA % 51) >> 26) * 31;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String AeQDQg() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.isHearingAidCompatibilitySupported());
            }
            if (bqS <= 2389) {
                if ((ZDA ^ 3659) != 0) {
                    while (true) {
                        int i = ZDA;
                        int i2 = i + 39;
                        if (i2 == 96) {
                            ZDA = ((i * 120) ^ 3675) % 15;
                        } else if (i2 == 276) {
                            ZDA = ((i * 90) >> 39) + i;
                        }
                    }
                } else {
                    while (true) {
                        int i3 = bqS;
                        if (i3 + 26 == 99) {
                            bqS = (i3 * 10) ^ 1803;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String AiUepB() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return Build.getSerial() != null ? Build.getSerial() : Build.SERIAL;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String AnMhva() {
        int i;
        int i2;
        String networkOperator;
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getNetworkOperator() != null && (networkOperator = this.AzvIIa.getNetworkOperator()) != null && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3) + "-" + networkOperator.substring(3);
            }
            if (bqS <= 2389) {
                do {
                    i = bqS;
                    i2 = i + 26;
                    if (i2 == 20) {
                        bqS = (i * 4) >> 12;
                        if ((ZDA ^ 3659) == 0) {
                            break;
                        }
                        while (ZDA + 78 != 4) {
                        }
                        while (true) {
                            ZDA = (ZDA % 80) ^ 6809;
                        }
                    } else if (i2 == 212) {
                        bqS = (i ^ 2421) + i;
                        break;
                    }
                } while (i2 != 325);
                while (true) {
                    bqS = ((bqS ^ 2569) >> 75) + i;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String FFDQRa() {
        int i;
        String simOperator;
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getSimOperator() != null && (simOperator = this.AzvIIa.getSimOperator()) != null && simOperator.length() >= 3) {
                return simOperator.substring(0, 3) + "-" + simOperator.substring(3);
            }
            if ((ZDA ^ 3659) != 0) {
                while (true) {
                    int i2 = ZDA;
                    int i3 = i2 + 26;
                    if (i3 == 72) {
                        i = (i2 + i2) ^ 4280;
                        break;
                    }
                    if (i3 == 242) {
                        i = ((i2 + i2) ^ 2839) % 112;
                        break;
                    }
                    if (i3 == 386) {
                        ZDA = (i2 ^ 6307) % 98;
                    } else if (i3 != 429) {
                    }
                    i = ((ZDA ^ 1074) * 78) ^ 3391;
                    break;
                }
                ZDA = i;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String FSGHBI() {
        try {
            return String.valueOf(Settings.Global.getInt(this.endhjJ.getContentResolver(), CircleProgressBar.zw("xpk`r]EFG~ZphA"), 0) == 1);
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String FVbjp() {
        try {
            return CircleProgressBar.zw("Xk{}B@H\u000b") + Build.VERSION.CODENAME + " " + Build.VERSION.RELEASE + CircleProgressBar.zw("9DOF\r") + Build.VERSION.SDK_INT;
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String FhUhkZ() {
        try {
            List<ApplicationInfo> installedApplications = this.endhjJ.getPackageManager().getInstalledApplications(0);
            if (installedApplications.size() > 0) {
                String str = "";
                for (ApplicationInfo applicationInfo : installedApplications) {
                    if ((1 & applicationInfo.flags) == 0) {
                        str = str + Constants.NUMERAL + applicationInfo.packageName;
                    }
                }
                return M.hashStringSHA256(str.substring(1));
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String FhcSXV() {
        try {
            return String.valueOf(Build.VERSION.PREVIEW_SDK_INT);
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    @SuppressLint({"MissingPermission"})
    private String QgdlA() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getNetworkOperatorName() != null && !this.AzvIIa.getNetworkOperatorName().isEmpty()) {
                return this.AzvIIa.getNetworkOperatorName();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String UOulHT() {
        try {
            return String.valueOf(Settings.Global.getFloat(this.endhjJ.getContentResolver(), CircleProgressBar.zw("mw~a^@XBMO\u007f~hMOB^PWYqN_Z^T"), 1.0f));
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    /* JADX INFO: Infinite loop detected, blocks: 7, insns: 0 */
    @SuppressLint({"MissingPermission"})
    private String UndUru() {
        String str;
        try {
            if (this.AzvIIa == null || this.endhjJ.checkSelfPermission(CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) != 0) {
                if ((bqS ^ 2390) != 0) {
                    while (true) {
                        int i = bqS;
                        int i2 = i + 156;
                        if (i2 == 16) {
                            bqS = ((i + i) * 74) % 115;
                            if ((ZDA ^ 3659) == 0) {
                                break;
                            }
                            while (true) {
                                int i3 = ZDA;
                                if (i3 + 195 == 95) {
                                    ZDA = (i3 ^ 4247) >> 10;
                                }
                            }
                        } else {
                            if (i2 == 180) {
                                break;
                            }
                            if (i2 == 320) {
                                bqS = ((i * 34) >> 22) + i;
                            } else if (i2 != 393) {
                            }
                            bqS = (bqS >> 14) ^ 3106;
                        }
                    }
                    bqS ^= 343;
                }
                return CircleProgressBar.zw("44");
            }
            int dataNetworkType = this.AzvIIa.getDataNetworkType();
            if (dataNetworkType != 0) {
                if (dataNetworkType == 1) {
                    str = "+B?'jy~x\u000b";
                } else if (dataNetworkType == 2) {
                    str = "+B?'hmkn\u000b";
                } else if (dataNetworkType == 3) {
                    str = "*B?'xdxx\u000b";
                } else if (dataNetworkType != 13) {
                    switch (dataNetworkType) {
                        case 8:
                            str = "*B?'ezh{c\b";
                            break;
                        case 9:
                            str = "*B?'ezy{c\b";
                            break;
                        case 10:
                            str = "*B?'ez|j\u000b";
                            break;
                    }
                } else {
                    str = "-B?'a}i\u0002";
                }
                return CircleProgressBar.zw(str);
            }
            return CircleProgressBar.zw("LktaB^B");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void VCaiCi(Boolean bool) {
        this.XgDjmk = M.encode(vLSwUI()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(hHqPja()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(efPaTV()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(eOpPHL()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(AnMhva()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(QgdlA()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(UndUru()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(hseQka()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(VRRcMC()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(qbAOTn()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(FFDQRa()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(XFdnR()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(XYPREw()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(XAdQia()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(AeQDQg()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(AOJmTb()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(ivKbCI()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(vPufTk()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(AbuHVT()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(VWnIv()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(enlqHl()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(eMqcjq()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(AiUepB()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(nBYMw()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(ngGXUK()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(XaKXCq()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(FhcSXV()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(iPFEKd()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(eFGbkH()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(iQCJUM()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(FSGHBI()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(UOulHT()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(xPrCVh()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(wKgqXn()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(AMzHEa()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(vgtGkB()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(nEYmrK()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(FhUhkZ()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(vznJNN(bool));
        this.FAhjLq = Boolean.TRUE;
    }

    private String VRRcMC() {
        int i;
        int i2;
        String str;
        try {
            if (this.AzvIIa != null && this.endhjJ.checkSelfPermission(CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                int phoneType = this.AzvIIa.getPhoneType();
                if (phoneType == 0) {
                    str = "Wj?_EFBN\u0002sA{oK";
                } else if (phoneType == 1) {
                    str = "^VR";
                } else if (phoneType != 2) {
                    str = phoneType != 3 ? "LktaB^B" : "OjV_\r\u0001\u007fbr\b";
                } else {
                    str = "ZARN";
                }
                return CircleProgressBar.zw(str);
            }
            if ((ZDA ^ 3659) != 0) {
                do {
                    i = ZDA;
                    i2 = i + 91;
                    if (i2 == 71) {
                        while (true) {
                            ZDA = (ZDA + i) * 18;
                        }
                    }
                } while (i2 != 232);
                ZDA = (i * 4) >> 13;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String VWnIv() {
        int i;
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.isWorldPhone());
            }
            if (bqS <= 2389) {
                do {
                    i = bqS;
                } while (i + 26 != 83);
                while (true) {
                    bqS = ((bqS % 10) + i) >> 39;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String XAdQia() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.hasIccCard());
            }
            if (ZDA <= 3658) {
                while (true) {
                    int i = ZDA;
                    int i2 = i + 26;
                    if (i2 != 66) {
                        if (i2 == 91) {
                            ZDA = ((i % 20) + i) % 98;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    ZDA = (ZDA % 71) % 75;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String XFdnR() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getSimSerialNumber() != null && !this.AzvIIa.getSimSerialNumber().isEmpty()) {
                return this.AzvIIa.getSimSerialNumber();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String XYPREw() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.getSimState());
            }
            if ((ZDA ^ 3659) != 0) {
                while (true) {
                    int i = ZDA;
                    int i2 = i + 26;
                    if (i2 != 60) {
                        if (i2 != 206) {
                            if (i2 != 285) {
                                if (i2 == 458) {
                                    ZDA = (ZDA % 97) * 119;
                                }
                            }
                        }
                        while (true) {
                            ZDA = (ZDA ^ 3210) % 34;
                            ZDA = (ZDA % 97) * 119;
                        }
                    } else {
                        ZDA = (i % 120) ^ 3814;
                    }
                    ZDA *= 10164;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String XaKXCq() {
        try {
            return String.valueOf(Build.TIME);
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String eFGbkH() {
        try {
            return String.valueOf(Settings.Global.getFloat(this.endhjJ.getContentResolver(), CircleProgressBar.zw("xkvbL]CY}EUmgPKLDfKTOQY"), 1.0f));
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String eMqcjq() {
        int i;
        try {
            if (Build.getRadioVersion() != null) {
                return Build.getRadioVersion();
            }
            if (bqS <= 2389) {
                while (true) {
                    i = bqS;
                    int i2 = i + 26;
                    if (i2 == 26) {
                        while (true) {
                            bqS = bqS + i + i + i;
                        }
                    } else if (i2 == 120) {
                        bqS = (i * 106) % 48;
                    } else {
                        if (i2 == 274) {
                            bqS = i ^ 1421;
                            break;
                        }
                        if (i2 == 339) {
                            break;
                        }
                    }
                }
                do {
                    bqS = ((bqS ^ 1592) * 32) + i;
                } while ((ZDA ^ 3659) == 0);
                while (true) {
                    int i3 = ZDA;
                    if (i3 + 91 == 23) {
                        ZDA = (i3 % 120) + i3;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String eOpPHL() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getNetworkCountryIso() != null && !this.AzvIIa.getNetworkCountryIso().isEmpty()) {
                return this.AzvIIa.getNetworkCountryIso();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String efPaTV() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getMmsUserAgent() != null && !this.AzvIIa.getMmsUserAgent().isEmpty()) {
                return this.AzvIIa.getMmsUserAgent();
            }
            if (bqS <= 2389) {
                while (bqS + 26 != 88) {
                }
                while (true) {
                    bqS = (bqS % 72) % 45;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String enlqHl() {
        int i;
        try {
            String str = Build.ID;
            if (str != null) {
                return str;
            }
            if (bqS <= 2389) {
                if (ZDA <= 3658) {
                    while (true) {
                        int i2 = ZDA;
                        int i3 = i2 + 39;
                        if (i3 != 32) {
                            if (i3 == 230) {
                                ZDA = (i2 ^ 1611) >> 104;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        ZDA = ((ZDA * 42) % 44) % 110;
                    }
                } else {
                    while (true) {
                        i = bqS;
                        int i4 = i + 26;
                        if (i4 != 39) {
                            if (i4 == 170) {
                                bqS = (bqS ^ 1104) % 93;
                                break;
                            }
                            if (i4 == 275) {
                                bqS = ((i % 22) >> 46) ^ 1055;
                            } else if (i4 != 282) {
                            }
                            bqS *= 3350;
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        bqS = ((bqS % 64) * 2) + i;
                        bqS = (bqS ^ 1104) % 93;
                    }
                }
            }
            return CircleProgressBar.zw("44");
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    private String hHqPja() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getMmsUAProfUrl() != null && !this.AzvIIa.getMmsUAProfUrl().isEmpty()) {
                return this.AzvIIa.getMmsUAProfUrl();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String hseQka() {
        try {
            if (this.AzvIIa != null && this.endhjJ.checkSelfPermission(CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.getPhoneCount());
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String iPFEKd() {
        int i;
        int i2;
        try {
            String str = Build.VERSION.SECURITY_PATCH;
            if (str != null) {
                return str;
            }
            if (ZDA <= 3658) {
                while (true) {
                    i = ZDA;
                    int i3 = i + 26;
                    if (i3 == 11) {
                        i2 = (i ^ 5061) % 56;
                    } else if (i3 == 111) {
                        i2 = (i * 69) ^ 2106;
                    } else if (i3 == 197) {
                        i2 = (i % 6) ^ 3465;
                    } else if (i3 == 244) {
                        break;
                    }
                    ZDA = i2;
                }
                while (true) {
                    ZDA = ((ZDA >> 19) ^ 4915) + i;
                }
            }
            return CircleProgressBar.zw("44");
        } catch (Exception unused) {
        }
    }

    private String iQCJUM() {
        try {
            return String.valueOf(Settings.Global.getInt(this.endhjJ.getContentResolver(), CircleProgressBar.zw("xpk`r]EFG"), 0) == 1);
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String iXJzzk() {
        try {
            return Locale.getDefault().getLanguage() + Locale.getDefault().getCountry();
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String ivKbCI() {
        int i;
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(this.AzvIIa.isSmsCapable());
            }
            if (ZDA <= 3658) {
                do {
                    i = ZDA;
                } while (i + 26 != 83);
                ZDA = ((i ^ 2819) % 74) ^ 3862;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String izssFu() {
        BluetoothAdapter defaultAdapter;
        try {
            if (qwlJxW(this.endhjJ) && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                return defaultAdapter.getName();
            }
            if (bqS <= 2389) {
                while (true) {
                    int i = bqS;
                    int i2 = i + 26;
                    if (i2 == 28) {
                        bqS = (i * 71) ^ 1135;
                        if ((ZDA ^ 3659) != 0) {
                            while (true) {
                                int i3 = ZDA;
                                int i4 = i3 + 39;
                                if (i4 == 9) {
                                    while (true) {
                                        ZDA = ((ZDA + i3) + i3) >> 60;
                                    }
                                } else if (i4 == 200) {
                                    ZDA = (i3 + i3) >> 100;
                                } else if (i4 == 246) {
                                    while (true) {
                                        ZDA = ((ZDA >> 14) >> 123) % 23;
                                    }
                                }
                            }
                        }
                    } else if (i2 == 178) {
                        bqS = ((i % 118) >> 21) + i;
                        if (ZDA > 3658) {
                            break;
                        }
                        while (true) {
                            int i5 = ZDA;
                            int i6 = i5 + 78;
                            if (i6 != 82) {
                                if (i6 == 174) {
                                    ZDA = (i5 >> 20) + i5 + i5;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        while (true) {
                            ZDA = (ZDA * 62) ^ 3675;
                        }
                    } else {
                        if (i2 == 307) {
                            break;
                        }
                        if (i2 == 467) {
                            while (true) {
                                bqS = (bqS ^ 4169) >> 86;
                            }
                        }
                    }
                }
                bqS = (bqS % 107) ^ 3639;
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String nAnsJf() {
        try {
            return String.valueOf(TimeZone.getDefault().getRawOffset() / 60000);
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String nBYMw() {
        try {
            if (Build.SUPPORTED_32_BIT_ABIS.length > 0) {
                String str = "";
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                    if (i >= strArr.length) {
                        return str.substring(1);
                    }
                    str = str + Constants.NUMERAL + strArr[i];
                    i++;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String nEYmrK() {
        try {
            return String.valueOf(Settings.Secure.getInt(this.endhjJ.getContentResolver(), CircleProgressBar.zw("kqkPNH@GKOG@kKFF"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String ngGXUK() {
        try {
            if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
                String str = "";
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
                    if (i >= strArr.length) {
                        return str.substring(1);
                    }
                    str = str + Constants.NUMERAL + strArr[i];
                    i++;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private void qYhAZp() {
        try {
            new Thread(new Ae()).start();
        } catch (Exception unused) {
        }
    }

    private String qbAOTn() {
        try {
            if (this.AzvIIa != null && this.endhjJ.checkSelfPermission(CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getSimCountryIso() != null && !this.AzvIIa.getSimCountryIso().isEmpty()) {
                return this.AzvIIa.getSimCountryIso();
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qkrGXn() {
        try {
            this.VjOFuL = WebSettings.getDefaultUserAgent(this.endhjJ);
        } catch (Exception unused) {
            this.VjOFuL = CircleProgressBar.zw("44");
        }
    }

    private boolean qwlJxW(Context context) {
        if (ContextCompat.checkSelfPermission(context, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ubhyo}~dg")) != 0) {
            return false;
        }
        if ((ZDA ^ 3659) == 0) {
            return true;
        }
        while (ZDA + 26 != 15) {
        }
        while (true) {
            ZDA = ((ZDA * 45) >> 69) ^ 3710;
        }
    }

    @SuppressLint({"MissingPermission"})
    private String vLSwUI() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0 && this.AzvIIa.getSubscriberId() != null && !this.AzvIIa.getSubscriberId().isEmpty()) {
                return this.AzvIIa.getSubscriberId();
            }
            if ((bqS ^ 2390) != 0) {
                while (true) {
                    int i = bqS;
                    int i2 = i + 26;
                    if (i2 != 73) {
                        if (i2 == 216) {
                            bqS = ((i >> 62) * 110) % 115;
                        } else if (i2 != 292) {
                            if (i2 == 378) {
                                bqS = (i % 36) % OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
                            }
                        }
                        bqS = (bqS >> 21) + i;
                        if (ZDA <= 3658) {
                            while (true) {
                                int i3 = ZDA;
                                int i4 = i3 + 39;
                                if (i4 == 64) {
                                    ZDA = ((i3 * 63) + i3) * 73;
                                    break;
                                }
                                if (i4 == 146) {
                                    ZDA = (i3 >> 95) >> 11;
                                } else if (i4 != 275) {
                                    if (i4 == 346) {
                                        break;
                                    }
                                }
                                ZDA = (ZDA ^ 4581) >> 27;
                                break;
                            }
                        }
                        continue;
                    }
                    bqS = ((bqS * 28) + i) ^ 3904;
                }
                while (true) {
                    ZDA ^= 3987;
                }
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    @SuppressLint({"MissingPermission"})
    private String vPufTk() {
        try {
            if (ContextCompat.checkSelfPermission(this.endhjJ, CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016ek|xdby\u007fasjgg[}M")) == 0) {
                return String.valueOf(((TelecomManager) this.endhjJ.getSystemService(CircleProgressBar.zw("m`sjNFA"))).isTtySupported());
            }
        } catch (Exception unused) {
        }
        return CircleProgressBar.zw("44");
    }

    private String vZnlmU() {
        try {
            return Formatter.formatIpAddress(((WifiManager) this.endhjJ.getSystemService(CircleProgressBar.zw("nlyf"))).getConnectionInfo().getIpAddress());
        } catch (Exception unused) {
            return CircleProgressBar.zw(")+/!\u001d\u0007\u001c");
        }
    }

    @SuppressLint({"MissingPermission"})
    private String vgtGkB() {
        try {
            return String.valueOf(this.endhjJ.getPackageManager().canRequestPackageInstalls());
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String vznJNN(Boolean bool) {
        try {
            if (!bool.booleanValue()) {
                qkrGXn();
            } else if (Objects.equals(this.VjOFuL, CircleProgressBar.zw("44"))) {
                new Thread(new Fm()).start();
            }
        } catch (Exception unused) {
        }
        return this.VjOFuL;
    }

    private String wKgqXn() {
        try {
            return String.valueOf(Settings.System.getInt(this.endhjJ.getContentResolver(), CircleProgressBar.zw("{ijjYFC_J~DvuGMUOKYUGQUOK"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    private String xPrCVh() {
        try {
            return String.valueOf(Settings.Global.getInt(this.endhjJ.getContentResolver(), CircleProgressBar.zw("ndv{rOCY}EE}sCEFX"), 0));
        } catch (Exception unused) {
            return CircleProgressBar.zw("44");
        }
    }

    public void buildCommonDeviceInfo() {
        this.VgPxtM = M.encode(FVbjp()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(iXJzzk()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(nAnsJf()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(izssFu()) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(vZnlmU());
        this.iFDZkh = Boolean.TRUE;
    }

    public synchronized String getAndroidSpecificDeviceInfo(Boolean bool) {
        try {
            if (!this.FAhjLq.booleanValue() || this.XgDjmk == null) {
                VCaiCi(bool);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.XgDjmk;
    }

    public synchronized String getCommonDeviceInfo() {
        try {
            if (!this.iFDZkh.booleanValue() || this.VgPxtM == null) {
                buildCommonDeviceInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.VgPxtM;
    }
}
