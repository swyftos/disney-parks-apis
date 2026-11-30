package YU;

import HwE.Kii.Esn.JsM;
import LZT.Gsr;
import NFA.Grm.NiS.QEY;
import SbM.Mzq;
import Stv.ERk.MEp;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.util.Patterns;
import com.cyberfend.cyfsecurity.CYFIntegrityChecker$DebugMode;
import com.cyberfend.cyfsecurity.CYFIntegrityChecker$IntegrityCheckState;
import com.cyberfend.cyfsecurity.CYFIntegrityChecker$LoggingMode;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class Ue {
    static String APHrGS = null;
    static JsM AVBdEM = null;
    static String AhxjFU = null;
    static IXX AjtTXH = null;
    static String AzWRTh = null;
    static QAQ FLeCfc = null;
    static String FguOT = null;
    static String FuqNlQ = null;
    static String TfGuZ = null;
    static String UClDSJ = null;
    static String UNNlYK = null;
    static IQJ UYlNBz = null;
    static String UbfRtb = null;
    static String VGJxxZ = null;
    static String VPzQPs = null;
    static String XRufmu = null;
    static String XThDBS = null;
    static String XfNJni = null;
    static String ZAmqM = null;
    private static NfT eBnLPV = null;
    static String eIhLDU = null;
    static Mzq eJrTEU = null;
    static String eMQWvV = null;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String eWwpkt = null;
    public static int fSs = 4678;
    static String hFXMne;
    static String heACSe;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String hgLBcV;
    static Gsr hiJxNc;
    static String iDJcXr;
    static String iORWUU;
    static String iPiijH;
    static String iTREDT;
    static String iUvcLL;
    static String ivpJqD;
    static String nYmRka;
    static String nussfP;
    static String nzEXFC;
    static MEp qQAOzl;
    static String qULqek;
    static String qwsuAY;
    static String qxGnDq;
    static String qzYdjL;
    static String vHLJSx;
    static String vNaZkE;
    static TSO vNbgWi;
    static String vkBMX;
    static String wKBEXF;
    static String wafuYx;
    static String wsYQkD;
    static String wwGTse;
    static QEY xJrzVt;

    /* JADX INFO: Incorrect field signature: LQmd/SXV; */
    private boolean FVBsUR;

    /* JADX INFO: Incorrect field signature: LKXf/Izq; */
    private boolean XwchMI;
    private boolean eGmbNZ;
    private CYFIntegrityChecker$LoggingMode eiePWE;
    private CYFIntegrityChecker$DebugMode mBwhk;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private boolean qhVPW;
    private boolean qnFarE;
    private final List vpVEkG;
    private TZV vtHJRB;
    private CYFIntegrityChecker$IntegrityCheckState wsvbhw;

    /* synthetic */ class FB {

        /* JADX INFO: Incorrect field signature: LIuN/NXk/IXM; */
        static final /* synthetic */ int[] XAlbhA;

        static {
            CYFIntegrityChecker$IntegrityCheckState.WLW = 8612;
            CYFIntegrityChecker$IntegrityCheckState.blI = 4169;
            int[] iArr = new int[CYFIntegrityChecker$IntegrityCheckState.values().length];
            XAlbhA = iArr;
            try {
                iArr[CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_BACKGROUND_THREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_INVALID_URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_NO_NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_VALIDATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.CONFIG_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.CONFIG_VALIDATED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.EVENT_LISTENER_VALIDATED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.DEVICE_MOTION_VALIDATED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.DEVICE_ORIENTATION_VALIDATED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.SENSOR_DATA_VALIDATED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.EVENT_LISTENER_FAILED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.DEVICE_MOTION_FAILED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.CCA_FAILED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.DEVICE_ORIENTATION_FAILED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.SENSOR_DATA_FAILED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.JS_FETCH_FAILED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                XAlbhA[CYFIntegrityChecker$IntegrityCheckState.JS_FETCH_SUCCESS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static {
        UKv(false);
    }

    private Ue(Application application) {
        CYFIntegrityChecker$DebugMode cYFIntegrityChecker$DebugMode = CYFIntegrityChecker$DebugMode.NONE;
        this.mBwhk = cYFIntegrityChecker$DebugMode;
        CYFIntegrityChecker$LoggingMode cYFIntegrityChecker$LoggingMode = CYFIntegrityChecker$LoggingMode.CONSOLE;
        this.eiePWE = cYFIntegrityChecker$LoggingMode;
        this.vpVEkG = new ArrayList();
        if (application != null) {
            try {
                setApplicationContext(application);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        if (hjwiBX()) {
            this.mBwhk = CYFIntegrityChecker$DebugMode.DEFAULT;
        } else {
            this.mBwhk = cYFIntegrityChecker$DebugMode;
        }
        this.eiePWE = cYFIntegrityChecker$LoggingMode;
    }

    private boolean PYFlq() {
        try {
            return N.isConnectedToInternet().booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ void UKv(boolean z) {
        if (z) {
            UKv(false);
        }
        TfGuZ = CircleProgressBar.zw("ZjqiDNYYCUIph\u0004qJMWY[\u000e[YOQY\u0010IW\\XV~");
        wKBEXF = CircleProgressBar.zw("Pkv{DH@BX@TviJ\u0002NOMPXJ\u001dZZ[]UK");
        VPzQPs = CircleProgressBar.zw("[HO/~mg\u000bkotZAvkws\u0019{\u007fk~w");
        nzEXFC = CircleProgressBar.zw("Lk~mAL\f_M\u0001Rzg@\u0002EXVU\u0017ZUY\u001bVTFFUP\u0014^u]ahS\t\u007fnlroL\n");
        hiJxNc = CircleProgressBar.zw("Wj?FC]IYLDT?eKLMOZL^AS\u001c_WEULBPP\u001d");
        iUvcLL = CircleProgressBar.zw("PkkjJ[E_[\u0001CwcGI\u0003YL[TKNO");
        AzWRTh = CircleProgressBar.zw("Lk~mAL\f_M\u0001RzaMQWOK\u0018CFX\u001c^DT^[\u0016Y]@nLfbOZ\"");
        qzYdjL = CircleProgressBar.zw("Wj?FC]IYLDT?EKLMOZL^AS");
        nussfP = CircleProgressBar.zw("TjkfBG\fGKRTzhAP\u0003K]\\^ZTSU\u0012WQFZPP");
        eMQWvV = CircleProgressBar.zw("]`ifNL\fDPHEqrEVJEW\u0018AOQU_SEY@X\u0015RRsEmc");
        VGJxxZ = CircleProgressBar.zw("N`?n_L\fYGLOioJE\u0003^QQD\u000e[YZFDBJ\u0016F[\\t\u0007(WQLmxg!uMA!mmcmqvbtf~AU['Wed\u007fShI\\@EE\u0000\u0005uSZHLD\r\rSeSGQ_\u001c\\XDLTSW\u001a");
        wsYQkD = CircleProgressBar.zw("PkinA@H\u000bwsl?ELG@A\u0019~VGQY_");
        UClDSJ = CircleProgressBar.zw("PkkjJ[E_[\u0001CwcGI\u000bY\u0010\u0018QOTP^V\u001f\u0010\u007fZPU@\u007f\tkoXJg+kot[Csmws9{\u007fk~w;\u007ftc|wrq`\u001abF\b]BN\fFII[NNF\n");
        XThDBS = CircleProgressBar.zw("Pkv{DH@BX@TviJ\u0002nOMPXJ\u001d\u007fSWR[\u000fpT]_\u007fM");
        heACSe = CircleProgressBar.zw("5%");
        APHrGS = CircleProgressBar.zw("ZjqiDNYYCUIph\u0004csc\u0019^VGQY_");
        eJrTEU = CircleProgressBar.zw("ZjqiDNYYCUIph\u0004csc\u0019NVBTXZFTT");
        iDJcXr = CircleProgressBar.zw("Pkv{DH@BX@TviJ\u0002NOMPXJ\u001dJZ^XTNBPP");
        ivpJqD = CircleProgressBar.zw("PkinA@H\u000bwsl?bQPJD^\u0018^@THRS]YUWA]\\t");
        nYmRka = CircleProgressBar.zw("Mmz/x{`\u000bDNRrgP\u0002JY\u0019QYMRNIWRD\u0001\u0016x[A\u007f\tlbIHegq; VPutp067ck~t\u007f}rc!w~u~[b\u0006KFG\u0004BDRN^D\u000fBT]\u0013tUNX]UV\u001bGJ^FVWi\u0003|tr\u0005ocfu(aovfc\u007f\u007fkE$tzh|`r5pbc9IbVd{bN\u0000[{a");
        ZAmqM = CircleProgressBar.zw("Pkv{DH@BX@TviJ\u0002LD\u0019Y\u0017L\\_PUC_ZXQ\u0014Gr[mfY");
        xJrzVt = CircleProgressBar.zw("Pkv{DH@BX@TviJ\u0002`B\\[\\\u000e{]R^TT");
        UNNlYK = CircleProgressBar.zw("Mmz/NFBMKFUmgPKLD\u0019ygg\u001dZ^FRX\u000fPT]_\u007fM&'mEijqd [Jrqqo9l\u007fk=\u007ft`culb5vrIn\b}{f\u000bEV\u0006WZNTJ@HZ;\u0007@JSYGA^KT\u001e\u0013Y|D`b9Nnx`esanl#bxp|T`uu}y\u007fca1\u007frm\u001d~Xv=|B_C1*mMUC\u0005TBFHUWM\u0007\u0018GNED@\f\u001a\u000fBE[Bkan{\u0010Ijengl>d}d3u\u007fiqy\u007f<ucf8ueb\u007fkBL\u0003[VFVBKQ\u000b@Hi\u0006YS^M\u0014]WFR_GWW^\u0006dndtXn)hrw%qtrjGc|\r~zp");
        UbfRtb = CircleProgressBar.zw("Lk~mAL\f_M\u0001Rzg@\u0002EXVU\u0017ZUY\u001bVTFFUP\u0014\\h@miIHxbmo MAowlx7");
        AjtTXH = CircleProgressBar.zw("ZF^/DZ\fEMU\u0000zhE@OO]\u0018^@\u001dHSW\u0011YABPSA{]ahS\tocgbkM\n!Me*`wb.j}uf1d`6|zpV~LM\t^CI\u0005edi\u0001ROALMe\u0007L_WP\u0015B_QB\u0012^QiF`t9X~bLhsmfpbpdqqca\u007fxwfA~lyQPUx~V`qnI\u0005\u0001?~O\u0002TCQ\u0010RB\t\u007fx\u007f\u001d^@H\u0011]]BPGDALC``-kVMbo-&H\u007fuw)x~j|qci+4{baqd96\"_JMC@FAT\u0006DMRAc@\u0013_RS\u0014ZXF^NP\u001bBK['{b|Hmmj/wzjrvoU'lDf1\u007f{za8q{baGhjEX<Pl\\KUO\u0004IWF\u0018@ASWVF]\u0010O_Q");
        wafuYx = CircleProgressBar.zw("\\szaY\t@BQUEqcV\u0002BN]]S\u000eNIXQTC\\P@X_c");
        qULqek = CircleProgressBar.zw("\\szaY\t`BQUEqcV\u0002qO^QDZO]O[^^\u000fpT]_\u007fM");
        vNbgWi = CircleProgressBar.zw("]`ifNL\fdPHEqrEVJEW\u0018tFX_P\u0012wQFZPP");
        vNaZkE = CircleProgressBar.zw("]`ifNL\fFMUIph\u0004NJYM]YKO\u001cZVUUK\u0016FAPyL{t[\\`g{");
        AVBdEM = CircleProgressBar.zw("_lqnA\teEVDGmoP[\u0003iQ]TE\u001dzZ[]UK");
        qxGnDq = CircleProgressBar.zw("]`ifNL\ffMUIph\u0004aKOZS\u0017h\\UWWU");
        iTREDT = CircleProgressBar.zw("9lq{HN^BVX\u0000|nAAH\u0002J\u0011\u0017H\\UWWU\u0010\u0002\u0016");
        FuqNlQ = CircleProgressBar.zw("Lk~mAL\f_M\u0001GzhAPB^\\\u0018CFX\u001cHW_C@D\u0015PRnH&");
        UYlNBz = CircleProgressBar.zw("#%");
        iORWUU = CircleProgressBar.zw("J`q|B[\foCUA?EVGB^PWY\u000e~T^QZ\u0010iW\\XV~");
        hFXMne = CircleProgressBar.zw("\\szaY\t@BQUEqcV\u0002BN]QCGRR\u001bTPYCSQ");
        wwGTse = CircleProgressBar.zw("Wj?aH][DPJ\u0000{sVKMM\u0019QYGIUZ^XJNB\\[]");
        qwsuAY = CircleProgressBar.zw("ZF^/KHEGGE");
        FguOT = CircleProgressBar.zw("SV?iH]OC\u0002RU|eAGGO]");
        AhxjFU = CircleProgressBar.zw("J`q|B[\fOCUA?pENJNXL^AS\u001c]SX\\JR");
        FLeCfc = CircleProgressBar.zw("Tdva\r}DYG@D?ELG@A\u0019~VGQY_");
        eWwpkt = CircleProgressBar.zw("ZjqiDNYYCUIph\u0004csc\u0019~RZ^T\u001b|^D\u000fuZYCvL|bY");
        XfNJni = CircleProgressBar.zw("]`ifNL\fDPHEqrEVJEW\u0018AOQU_SEUK");
        hgLBcV = CircleProgressBar.zw("ZF^/DZ\fEMU\u0000zhE@OO]\u0016\u0017cRN^\u0012UU[W\\X@ \t`sIY\u007f1-.t[Gi`lij6ve|qz{?s`{:zrNb^M\u0004K[\\\bRUIGDJG\u0000NrH[[XH\u0018ESS\u001eV\\Wn\u0001f~mOl~drb%ocwm{{2Ayj6hgwq~xq>gY{");
        XRufmu = CircleProgressBar.zw("ZjqiDNYYCUIph\u0004csc\u0019~RZ^T\u001btPYCSQ");
        vkBMX = CircleProgressBar.zw("7%OcHH_N\u0002BHzeO\u0002JDM]P\\THB\u0012RXJU^\u0014^\u007fZ{fZL\u007f+ko JLd$`ewkxbx2");
        eIhLDU = CircleProgressBar.zw("Iizn^L\fBLHTvgHKYO\u0019L_K\u001do\u007fy\u0011YA\u0016A\\V:DinS\txcpdaZ\n");
        iPiijH = CircleProgressBar.zw("J`q|B[\fOCUA?pENJNXL^AS\u001cHGRSJSQQW");
        qQAOzl = CircleProgressBar.zw("Mmz/NFBMKFUmgPKLD\u0019ygg\u001dZ^FRX\u000fXZ@\u0013yFewQLxnf/ sEkkq*}}ck~hr}\u007f0ic{wgSdFIEC_U\u0005KFQ\u0001LLP\rIoUD");
        vHLJSx = CircleProgressBar.zw("LktaB^B\u000bGSRpt");
    }

    private String UiNsHp(CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState) {
        switch (FB.XAlbhA[cYFIntegrityChecker$IntegrityCheckState.ordinal()]) {
            case 1:
                return ZAmqM;
            case 2:
                return ivpJqD;
            case 3:
                return wKBEXF;
            case 4:
                return wwGTse;
            case 5:
                return iDJcXr;
            case 6:
                return APHrGS;
            case 7:
                return eJrTEU;
            case 8:
                return wafuYx;
            case 9:
                return vNaZkE;
            case 10:
                return XfNJni;
            case 11:
                return iPiijH;
            case 12:
                return hFXMne;
            case 13:
                return nussfP;
            case 14:
                return qwsuAY;
            case 15:
                return eMQWvV;
            case 16:
                return AhxjFU;
            case 17:
                return TfGuZ;
            case 18:
                return FguOT;
            default:
                return vHLJSx;
        }
    }

    public static synchronized Ue getInstance() {
        try {
            if (eBnLPV == null) {
                eBnLPV = new Ue(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return eBnLPV;
    }

    public static synchronized Ue getInstance(Application application) {
        try {
            if (eBnLPV == null) {
                eBnLPV = new Ue(application);
            }
        } catch (Throwable th) {
            throw th;
        }
        return eBnLPV;
    }

    private boolean hZRrSm(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.trim().isEmpty()) {
                return false;
            }
            new URL(str);
            return Patterns.WEB_URL.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean hjwiBX() {
        try {
            TZV tzv = this.vtHJRB;
            return (tzv == null || tzv.get() == null || (((Context) this.vtHJRB.get()).getApplicationInfo().flags & 2) == 0) ? false : true;
        } catch (Exception unused) {
        }
    }

    private boolean vJBpNW() {
        try {
            return !this.vpVEkG.isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        r3 = (YU.Ue.fSs ^ 1368) % 38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void vTqgEJ() {
        int i;
        this.FVBsUR = false;
        this.qnFarE = false;
        if (fSs > 4677) {
            this.eGmbNZ = false;
            this.XwchMI = false;
            return;
        }
        while (true) {
            int i2 = fSs;
            int i3 = i2 + 13;
            if (i3 != 62) {
                if (i3 == 113) {
                    i = (fSs ^ 1368) % 38;
                } else if (i3 == 222) {
                    fSs = (i2 + i2) * 123;
                } else if (i3 == 270) {
                    fSs = (i2 * 12221) % 52;
                }
                while (true) {
                    fSs = i;
                    i = (fSs ^ 1368) % 38;
                }
            }
            i = (fSs % 36) ^ 540;
            break;
        }
        while (true) {
            fSs = i;
            i = (fSs ^ 1368) % 38;
        }
    }

    private void vibbEA(String str, String str2) {
        try {
            if (this.eiePWE == CYFIntegrityChecker$LoggingMode.NONE) {
                return;
            }
            if (str2.equals(UClDSJ)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.vpVEkG.iterator();
                while (it.hasNext()) {
                    arrayList.add(UiNsHp((CYFIntegrityChecker$IntegrityCheckState) it.next()));
                }
                str2 = this.vpVEkG.size() + iTREDT + String.join(heACSe, arrayList) + vkBMX;
            }
            if (this.eiePWE == CYFIntegrityChecker$LoggingMode.CONSOLE) {
                LogInstrumentation.e(VPzQPs, str + ((String) UYlNBz) + str2);
            }
            if (this.eiePWE != CYFIntegrityChecker$LoggingMode.EXCEPTION) {
                return;
            }
            throw new RuntimeException(str + ":" + str2);
        } catch (Exception unused) {
        }
    }

    public void checkForConfigAPIIntegrity(boolean z) {
        try {
            if (this.mBwhk == CYFIntegrityChecker$DebugMode.NONE) {
                return;
            }
            if (z) {
                this.vpVEkG.remove(CYFIntegrityChecker$IntegrityCheckState.CONFIG_FAILED);
                this.vpVEkG.remove(CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_NO_NETWORK);
                if (vJBpNW()) {
                    return;
                }
                this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.CONFIG_VALIDATED;
                return;
            }
            CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.CONFIG_FAILED;
            this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
            if (!this.vpVEkG.contains(cYFIntegrityChecker$IntegrityCheckState)) {
                this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
            }
            vibbEA(XRufmu, UNNlYK);
        } catch (Exception unused) {
        }
    }

    public void checkForDeviceMotionIntegrity(Boolean bool) {
        try {
            if (this.mBwhk != CYFIntegrityChecker$DebugMode.NONE && !this.qnFarE) {
                this.qnFarE = true;
                if (!bool.booleanValue()) {
                    CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.DEVICE_MOTION_FAILED;
                    this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
                    vibbEA(qxGnDq, nzEXFC);
                }
                if (vJBpNW()) {
                    return;
                }
                this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.DEVICE_MOTION_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void checkForDeviceOrientationIntegrity(Boolean bool) {
        try {
            if (this.mBwhk != CYFIntegrityChecker$DebugMode.NONE && !this.eGmbNZ) {
                this.eGmbNZ = true;
                if (!bool.booleanValue()) {
                    CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.DEVICE_ORIENTATION_FAILED;
                    this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
                    vibbEA(vNbgWi, UbfRtb);
                }
                if (vJBpNW()) {
                    return;
                }
                this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.DEVICE_ORIENTATION_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void checkForEventListenerIntegrity(Boolean bool) {
        try {
            if (this.mBwhk != CYFIntegrityChecker$DebugMode.NONE && !this.FVBsUR) {
                this.FVBsUR = true;
                if (!bool.booleanValue()) {
                    CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.EVENT_LISTENER_FAILED;
                    this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
                    vibbEA(qULqek, AzWRTh);
                }
                if (vJBpNW()) {
                    return;
                }
                this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.EVENT_LISTENER_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void checkForFinalIntegrity() {
        CYFIntegrityChecker$DebugMode cYFIntegrityChecker$DebugMode;
        try {
            CYFIntegrityChecker$DebugMode cYFIntegrityChecker$DebugMode2 = this.mBwhk;
            if (cYFIntegrityChecker$DebugMode2 == CYFIntegrityChecker$DebugMode.NONE) {
                return;
            }
            CYFIntegrityChecker$DebugMode cYFIntegrityChecker$DebugMode3 = CYFIntegrityChecker$DebugMode.POW_WITH_CCA;
            if ((cYFIntegrityChecker$DebugMode2 == cYFIntegrityChecker$DebugMode3 || cYFIntegrityChecker$DebugMode2 == CYFIntegrityChecker$DebugMode.CCA) && !this.qhVPW) {
                List list = this.vpVEkG;
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.CCA_FAILED;
                if (!list.contains(cYFIntegrityChecker$IntegrityCheckState)) {
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
                }
                vibbEA(xJrzVt, hgLBcV);
            }
            if (this.qhVPW && (cYFIntegrityChecker$DebugMode = this.mBwhk) != cYFIntegrityChecker$DebugMode3 && cYFIntegrityChecker$DebugMode != CYFIntegrityChecker$DebugMode.CCA) {
                List list2 = this.vpVEkG;
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState2 = CYFIntegrityChecker$IntegrityCheckState.CCA_FAILED;
                if (!list2.contains(cYFIntegrityChecker$IntegrityCheckState2)) {
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState2);
                }
                vibbEA(xJrzVt, AjtTXH);
            }
            if (!this.XwchMI) {
                List list3 = this.vpVEkG;
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState3 = CYFIntegrityChecker$IntegrityCheckState.JS_FETCH_FAILED;
                if (!list3.contains(cYFIntegrityChecker$IntegrityCheckState3)) {
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState3);
                    vibbEA(eWwpkt, qQAOzl);
                }
            }
            if (vJBpNW()) {
                vibbEA(AVBdEM, UClDSJ);
            } else {
                LogInstrumentation.e(VPzQPs, iUvcLL);
            }
        } catch (Exception unused) {
        }
    }

    public void checkForSensorDataIntegrity(Boolean bool) {
        try {
            if (this.mBwhk == CYFIntegrityChecker$DebugMode.NONE) {
                return;
            }
            if (!bool.booleanValue()) {
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.SENSOR_DATA_FAILED;
                this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
                if (!this.vpVEkG.contains(cYFIntegrityChecker$IntegrityCheckState)) {
                    this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
                }
                vibbEA(iORWUU, FuqNlQ);
            }
            this.vpVEkG.remove(CYFIntegrityChecker$IntegrityCheckState.SENSOR_DATA_FAILED);
            if (vJBpNW()) {
                return;
            }
            this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.SENSOR_DATA_VALIDATED;
        } catch (Exception unused) {
        }
    }

    public void checkInitialization(String str, boolean z) {
        QAQ qaq;
        String str2;
        try {
            if (this.mBwhk == CYFIntegrityChecker$DebugMode.NONE) {
                return;
            }
            vTqgEJ();
            this.vpVEkG.clear();
            this.qhVPW = false;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_BACKGROUND_THREAD;
                this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
                this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
                qaq = FLeCfc;
                str2 = eIhLDU;
            } else if (!hZRrSm(str)) {
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState2 = CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_INVALID_URL;
                this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState2;
                this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState2);
                qaq = wsYQkD;
                str2 = nYmRka;
            } else if (z) {
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState3 = CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_FAILED;
                this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState3;
                this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState3);
                qaq = XThDBS;
                str2 = VGJxxZ;
            } else {
                if (PYFlq()) {
                    this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_VALIDATED;
                    return;
                }
                CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState4 = CYFIntegrityChecker$IntegrityCheckState.INITIALIZATION_NO_NETWORK;
                this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState4;
                this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState4);
                qaq = qzYdjL;
                str2 = hiJxNc;
            }
            vibbEA(qaq, str2);
        } catch (Exception unused) {
        }
    }

    public void checkJSFetchIntegrity(Boolean bool) {
        try {
            if (this.mBwhk == CYFIntegrityChecker$DebugMode.NONE) {
                return;
            }
            if (bool.booleanValue()) {
                this.vpVEkG.remove(CYFIntegrityChecker$IntegrityCheckState.JS_FETCH_FAILED);
                if (!vJBpNW()) {
                    this.wsvbhw = CYFIntegrityChecker$IntegrityCheckState.JS_FETCH_SUCCESS;
                }
                this.XwchMI = true;
                return;
            }
            CYFIntegrityChecker$IntegrityCheckState cYFIntegrityChecker$IntegrityCheckState = CYFIntegrityChecker$IntegrityCheckState.JS_FETCH_FAILED;
            this.wsvbhw = cYFIntegrityChecker$IntegrityCheckState;
            if (!this.vpVEkG.contains(cYFIntegrityChecker$IntegrityCheckState)) {
                this.vpVEkG.add(cYFIntegrityChecker$IntegrityCheckState);
            }
            vibbEA(XRufmu, UNNlYK);
        } catch (Exception unused) {
        }
    }

    public void setApplicationContext(Application application) {
        try {
            this.vtHJRB = new WeakReference(application);
        } catch (Exception unused) {
        }
    }
}
