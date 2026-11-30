package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.TelephonyManager;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class xkxxkk {

    /* JADX INFO: renamed from: b0418041804180418ИИ, reason: contains not printable characters */
    public static int f2373b0418041804180418 = 0;

    /* JADX INFO: renamed from: b0418И04180418ИИ, reason: contains not printable characters */
    private static final String f2374b041804180418;

    /* JADX INFO: renamed from: b0418ИИИ0418И, reason: contains not printable characters */
    public static int f2375b04180418 = 2;

    /* JADX INFO: renamed from: bИ041804180418ИИ, reason: contains not printable characters */
    public static int f2376b041804180418 = 43;

    /* JADX INFO: renamed from: bИИИИ0418И, reason: contains not printable characters */
    public static int f2377b0418 = 1;

    /* JADX INFO: renamed from: com.threatmetrix.TrustDefender.xkxxkk$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: b04180418ИИ0418И, reason: contains not printable characters */
        public static int f2378b041804180418 = 28;

        /* JADX INFO: renamed from: b0418И0418И0418И, reason: contains not printable characters */
        public static int f2379b041804180418 = 2;

        /* JADX INFO: renamed from: bИ0418ИИ0418И, reason: contains not printable characters */
        public static final /* synthetic */ int[] f2380b04180418;

        /* JADX INFO: renamed from: bИИ0418И0418И, reason: contains not printable characters */
        public static int f2381b04180418 = 1;

        static {
            int[] iArr = new int[kkxkxx.kxxkxx.values().length];
            f2380b04180418 = iArr;
            try {
                try {
                    iArr[kkxkxx.kxxkxx.WCDMA.ordinal()] = 1;
                } catch (Exception e) {
                    throw e;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                try {
                    f2380b04180418[kkxkxx.kxxkxx.GSM.ordinal()] = 2;
                    try {
                        f2380b04180418[kkxkxx.kxxkxx.LTE.ordinal()] = 3;
                        int i = f2378b041804180418;
                        if ((i * (f2381b04180418 + i)) % f2379b041804180418 != 0) {
                            f2378b041804180418 = 93;
                            f2381b04180418 = m6914b044E044E();
                        }
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        f2380b04180418[kkxkxx.kxxkxx.CDMA.ordinal()] = 4;
                    } catch (NoSuchFieldError unused3) {
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (NoSuchFieldError unused4) {
                int iM6914b044E044E = m6914b044E044E();
                if ((iM6914b044E044E * (m6913b044E044E() + iM6914b044E044E)) % f2379b041804180418 != 0) {
                    f2378b041804180418 = 96;
                    f2381b04180418 = 97;
                }
            }
        }

        /* JADX INFO: renamed from: b044Eююю044Eю, reason: contains not printable characters */
        public static int m6913b044E044E() {
            return 1;
        }

        /* JADX INFO: renamed from: bю044Eюю044Eю, reason: contains not printable characters */
        public static int m6914b044E044E() {
            return 46;
        }
    }

    static {
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(xkxxkk.class);
        int i = f2376b041804180418;
        if (((f2377b0418 + i) * i) % f2375b04180418 != f2373b0418041804180418) {
            f2376b041804180418 = m6907b044E044E044E();
            f2373b0418041804180418 = m6907b044E044E044E();
        }
        f2374b041804180418 = strM6355b041D041D041D;
    }

    /* JADX INFO: renamed from: b044E044E044Eю044Eю, reason: contains not printable characters */
    private static kkxkxx.kxxkxx m6904b044E044E044E044E(CellInfo cellInfo) {
        if (xxxxkk.kxkkkx.m6990b043504350435() && (cellInfo instanceof CellInfoWcdma)) {
            return kkxkxx.kxxkxx.WCDMA;
        }
        if (xxxxkk.kxkkkx.m6988b043504350435() && (cellInfo instanceof CellInfoGsm)) {
            return kkxkxx.kxxkxx.GSM;
        }
        if (xxxxkk.kxkkkx.m6998b04350435() && (cellInfo instanceof CellInfoLte)) {
            return kkxkxx.kxxkxx.LTE;
        }
        boolean zM6996b04350435 = xxxxkk.kxkkkx.m6996b04350435();
        int iM6907b044E044E044E = m6907b044E044E044E();
        if ((iM6907b044E044E044E * (f2377b0418 + iM6907b044E044E044E)) % f2375b04180418 != 0) {
            f2376b041804180418 = m6907b044E044E044E();
            f2373b0418041804180418 = 96;
        }
        if (zM6996b04350435 && (cellInfo instanceof CellInfoCdma)) {
            return kkxkxx.kxxkxx.CDMA;
        }
        kkxkxx.kxxkxx kxxkxxVar = kkxkxx.kxxkxx.UNKOWN;
        int i = f2376b041804180418;
        if ((i * (f2377b0418 + i)) % f2375b04180418 != 0) {
            f2376b041804180418 = 18;
            f2373b0418041804180418 = 62;
        }
        return kxxkxxVar;
    }

    /* JADX INFO: renamed from: b044E044Eю044E044Eю, reason: contains not printable characters */
    private static boolean m6905b044E044E044E044E(int i, int i2, int i3, int i4) {
        if (i == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            return false;
        }
        int i5 = f2376b041804180418;
        if (((f2377b0418 + i5) * i5) % f2375b04180418 != f2373b0418041804180418) {
            if (((m6907b044E044E044E() + f2377b0418) * m6907b044E044E044E()) % f2375b04180418 != f2373b0418041804180418) {
                f2376b041804180418 = m6907b044E044E044E();
                f2373b0418041804180418 = m6907b044E044E044E();
            }
            f2376b041804180418 = m6907b044E044E044E();
            f2373b0418041804180418 = m6907b044E044E044E();
        }
        return (i2 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE) ? false : true;
    }

    @TargetApi(18)
    /* JADX INFO: renamed from: b044E044Eюю044Eю, reason: contains not printable characters */
    private static void m6906b044E044E044E(CellSignalStrength cellSignalStrength, String str, Map<String, String> map) throws Throwable {
        int asuLevel = cellSignalStrength.getAsuLevel();
        Class cls = Character.TYPE;
        if (asuLevel != 99) {
            try {
                map.put((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Yˆ˅$'&5ˀʿ\u001e! /ʺ", (char) 195, (char) 5), String.class, cls, cls, cls).invoke(null, "PJ>!47", (char) 23, Character.valueOf(AbstractJsonLexerKt.COLON), (char) 0), String.valueOf(cellSignalStrength.getAsuLevel()));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        try {
            String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("(ғw|}\u000fҘҙҚ~\u0004\u0005\u0016ҟ", (char) 23, (char) 4), String.class, cls, cls).invoke(null, "jiTX5_", (char) 195, (char) 5);
            String strValueOf = String.valueOf(cellSignalStrength.getDbm());
            int i = f2376b041804180418;
            if (((f2377b0418 + i) * i) % f2375b04180418 != m6909b044E044E044E()) {
                f2376b041804180418 = 58;
                f2373b0418041804180418 = m6907b044E044E044E();
                int i2 = f2376b041804180418;
                if ((i2 * (f2377b0418 + i2)) % f2375b04180418 != 0) {
                    f2376b041804180418 = m6907b044E044E044E();
                    f2373b0418041804180418 = 0;
                }
            }
            map.put(str2, strValueOf);
            try {
                map.put((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("?Ы\u000f\u0014\u0015&абв\u0016\u001b\u001c-з", (char) 23, AbstractJsonLexerKt.COLON, (char) 0), String.class, cls, cls).invoke(null, "93'28?", (char) 23, (char) 4), String.valueOf(cellSignalStrength.getLevel()));
                try {
                    map.put((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("9ԣ\t\u000e\u000f ԨԩԪ\u0010\u0015\u0016'ԯ", 'G', (char) 4), String.class, cls, cls).invoke(null, ":AB", 'G', (char) 4), str);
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

    /* JADX INFO: renamed from: b044Eю044Eю044Eю, reason: contains not printable characters */
    public static int m6907b044E044E044E() {
        return 84;
    }

    @TargetApi(18)
    /* JADX INFO: renamed from: b044Eюю044E044Eю, reason: contains not printable characters */
    private static List<CellInfo> m6908b044E044E044E(Context context) throws Exception {
        Class cls = Character.TYPE;
        if (!xxxxkk.kxkkkx.m6997b043504350435()) {
            return null;
        }
        try {
            try {
                Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-Θx{z\nΓΒΑqts\u0003Ό", Matrix.MATRIX_TYPE_ZERO, (char) 5), String.class, cls, cls).invoke(null, ";286,", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), (char) 5));
                if (systemService != null) {
                    boolean z = systemService instanceof TelephonyManager;
                    int i = f2376b041804180418;
                    if (((f2377b0418 + i) * i) % f2375b04180418 != f2373b0418041804180418) {
                        f2376b041804180418 = 28;
                        f2373b0418041804180418 = 62;
                    }
                    if (z) {
                        TelephonyManager telephonyManager = (TelephonyManager) systemService;
                        if (xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 >= xxxxkk.xkkkxk.xxkkxk.f2607b0416) {
                            return telephonyManager.getAllCellInfo();
                        }
                        return null;
                    }
                }
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (SecurityException e2) {
            try {
                kkmkkk.mkmkkk.d(f2374b041804180418, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("|զLQRcիլխSXYjղ", (char) 140, (char) 1), String.class, cls, cls).invoke(null, "o\u000f\u0002\u0010>\u0012\u0006\b\u0018\u0017\nE\u000e\u001a\n\u0018\u001f\u0015\u001b\u0015N \u0016$ \u001d() ''Y69", (char) 140, (char) 1), e2.toString());
                xkxkkx.m6903b0428(e2);
                try {
                    throw null;
                } catch (Exception unused) {
                    f2376b041804180418 = m6907b044E044E044E();
                }
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Exception e5) {
            kkmkkk.i(f2374b041804180418, e5.toString());
        }
    }

    /* JADX INFO: renamed from: bю044E044Eю044Eю, reason: contains not printable characters */
    public static int m6909b044E044E044E() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x002a A[SYNTHETIC] */
    @TargetApi(18)
    /* JADX INFO: renamed from: bю044Eю044E044Eю, reason: contains not printable characters */
    public static Map<String, String> m6910b044E044E044E(Context context) throws Exception {
        CellSignalStrength cellSignalStrength;
        String string;
        HashMap map = new HashMap();
        List<CellInfo> listM6908b044E044E044E = m6908b044E044E044E(context);
        if (listM6908b044E044E044E != null && listM6908b044E044E044E.size() > 0) {
            int i = f2376b041804180418;
            if (((f2377b0418 + i) * i) % f2375b04180418 != f2373b0418041804180418) {
                f2376b041804180418 = 84;
                f2373b0418041804180418 = 63;
            }
            for (CellInfo cellInfo : listM6908b044E044E044E) {
                if (cellInfo.isRegistered()) {
                    int i2 = AnonymousClass1.f2380b04180418[m6904b044E044E044E044E(cellInfo).ordinal()];
                    if (i2 == 1) {
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                        int i3 = f2376b041804180418;
                        if (((f2377b0418 + i3) * i3) % m6911b044E044E() != f2373b0418041804180418) {
                            f2376b041804180418 = 67;
                            f2373b0418041804180418 = m6907b044E044E044E();
                        }
                        cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
                        string = ((CellInfoWcdma) cellInfo).getCellIdentity().toString();
                    } else if (i2 == 2) {
                        cellSignalStrength = ((CellInfoGsm) cellInfo).getCellSignalStrength();
                        string = ((CellInfoGsm) cellInfo).getCellIdentity().toString();
                    } else if (i2 != 3) {
                        if (i2 == 4) {
                            cellSignalStrength = ((CellInfoCdma) cellInfo).getCellSignalStrength();
                            string = ((CellInfoCdma) cellInfo).getCellIdentity().toString();
                        }
                        if (map.size() < 3) {
                            return null;
                        }
                    } else {
                        cellSignalStrength = ((CellInfoLte) cellInfo).getCellSignalStrength();
                        string = ((CellInfoLte) cellInfo).getCellIdentity().toString();
                    }
                    m6906b044E044E044E(cellSignalStrength, string, map);
                    if (map.size() < 3) {
                        return null;
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: bюю044Eю044Eю, reason: contains not printable characters */
    public static int m6911b044E044E() {
        return 2;
    }

    @TargetApi(18)
    /* JADX INFO: renamed from: bююю044E044Eю, reason: contains not printable characters */
    public static String m6912b044E044E(Context context) throws Exception {
        int i;
        Iterator<CellInfo> it;
        int i2;
        char c;
        String strValueOf;
        Character ch = (char) 4;
        boolean z = false;
        Character ch2 = (char) 0;
        int i3 = 1;
        char c2 = 3;
        int i4 = 2;
        StringBuilder sb = new StringBuilder();
        List<CellInfo> listM6908b044E044E044E = m6908b044E044E044E(context);
        kkxkxx.kxxkxx kxxkxxVar = kkxkxx.kxxkxx.LTE;
        if (listM6908b044E044E044E != null && listM6908b044E044E044E.size() > 0) {
            Iterator<CellInfo> it2 = listM6908b044E044E044E.iterator();
            boolean z2 = true;
            while (it2.hasNext()) {
                CellInfo next = it2.next();
                if (next.isRegistered()) {
                    kkxkxx.kxxkxx kxxkxxVarM6904b044E044E044E044E = m6904b044E044E044E044E(next);
                    if (z2) {
                        z2 = z;
                    } else {
                        if (kxxkxxVar.getPriority() <= kxxkxxVarM6904b044E044E044E044E.getPriority()) {
                            continue;
                        }
                        z = false;
                    }
                    int i5 = AnonymousClass1.f2380b04180418[kxxkxxVarM6904b044E044E044E044E.ordinal()];
                    Class cls = Character.TYPE;
                    if (i5 != i3) {
                        if (i5 == i4) {
                            it = it2;
                            CellIdentityGsm cellIdentity = ((CellInfoGsm) next).getCellIdentity();
                            int cid = cellIdentity.getCid();
                            int mcc = cellIdentity.getMcc();
                            int mnc = cellIdentity.getMnc();
                            int lac = cellIdentity.getLac();
                            if (m6905b044E044E044E044E(cid, mnc, mcc, lac)) {
                                sb.append(kxxkxxVarM6904b044E044E044E044E.getLabel());
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("xբHMN_էըթOTUfծ", 'e', (char) 175, (char) 3), String.class, cls, cls).invoke(null, "\u0006", 'K', ch2));
                                    sb.append(String.valueOf(cid));
                                    try {
                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Bέ\u000e\u0011\u0010\u001fΨΧΦ\u0007\n\t\u0018Ρ", (char) 159, (char) 2), String.class, cls, cls).invoke(null, "(", (char) 248, ch));
                                        sb.append(String.valueOf(mcc));
                                        try {
                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Bت\u0012\u0017\u0018)دذر\u0019\u001e\u001f0ض", (char) 238, (char) 1), String.class, cls, cls).invoke(null, ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR, '!', (char) 1));
                                            sb.append(String.valueOf(mnc));
                                            try {
                                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("{ӦKPQbӫӬӭRWXiӲ", Matrix.MATRIX_TYPE_RANDOM_LT, (char) 1), String.class, cls, cls).invoke(null, "/", (char) 243, ch2));
                                                sb.append(String.valueOf(lac));
                                                int i6 = f2376b041804180418;
                                                if ((i6 * (f2377b0418 + i6)) % f2375b04180418 != 0) {
                                                    f2376b041804180418 = m6907b044E044E044E();
                                                    f2373b0418041804180418 = 19;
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
                            }
                        } else if (i5 == 3) {
                            it = it2;
                            CellIdentityLte cellIdentity2 = ((CellInfoLte) next).getCellIdentity();
                            int ci = cellIdentity2.getCi();
                            int mcc2 = cellIdentity2.getMcc();
                            int mnc2 = cellIdentity2.getMnc();
                            int tac = cellIdentity2.getTac();
                            if (m6905b044E044E044E044E(ci, mnc2, mcc2, tac)) {
                                sb.append(kxxkxxVarM6904b044E044E044E044E.getLabel());
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("gՑ7<=NՖ\u0557\u0558>CDU՝", 'J', (char) 185, (char) 3), String.class, cls, cls).invoke(null, "j", (char) 175, ch2));
                                    sb.append(String.valueOf(ci));
                                    try {
                                        try {
                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("'Ғv{|\u000eҗҘҙ}\u0003\u0004\u0015Ҟ", 'D', (char) 0), String.class, cls, cls).invoke(null, "\u0013", 'r', ch));
                                            sb.append(String.valueOf(mcc2));
                                            try {
                                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\"\u058bqvw\t\u0590֑֒x}~\u0010֗", 'n', (char) 207, (char) 3), String.class, cls, cls).invoke(null, "b", (char) 20, (char) 1));
                                                sb.append(String.valueOf(mnc2));
                                                try {
                                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0004ͯORQ`ͪͩͨHKJYͣ", (char) 221, (char) 2), String.class, cls, cls).invoke(null, "~", 'D', ch2));
                                                    strValueOf = String.valueOf(tac);
                                                    sb.append(strValueOf);
                                                } catch (InvocationTargetException e5) {
                                                    throw e5.getCause();
                                                }
                                            } catch (InvocationTargetException e6) {
                                                throw e6.getCause();
                                            }
                                        } catch (InvocationTargetException e7) {
                                            throw e7.getCause();
                                        }
                                    } catch (Exception e8) {
                                        throw e8;
                                    }
                                } catch (InvocationTargetException e9) {
                                    throw e9.getCause();
                                }
                            }
                        } else if (i5 != 4) {
                            i = i4;
                            it = it2;
                            c = 3;
                            i2 = 1;
                        } else {
                            CellIdentityCdma cellIdentity3 = ((CellInfoCdma) next).getCellIdentity();
                            int basestationId = cellIdentity3.getBasestationId();
                            int systemId = cellIdentity3.getSystemId();
                            int networkId = cellIdentity3.getNetworkId();
                            if (m6905b044E044E044E044E(basestationId, systemId, 0, networkId)) {
                                sb.append(kxxkxxVarM6904b044E044E044E044E.getLabel());
                                it = it2;
                                try {
                                    try {
                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0018\u0383\u0382bedsͽͼ\\_^mͷ", (char) 201, (char) 2), String.class, cls, cls, cls).invoke(null, "\u0011", '\f', (char) 201, (char) 3));
                                        sb.append(String.valueOf(basestationId));
                                        try {
                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("FƵ\u0012\u0015\u0014#ưƯƮ\u000b\u000e\r\u001cƩ", (char) 221, (char) 3), String.class, cls, cls).invoke(null, "\u001a", (char) 159, (char) 2));
                                            int i7 = f2376b041804180418;
                                            if ((i7 * (f2377b0418 + i7)) % f2375b04180418 != 0) {
                                                f2376b041804180418 = 5;
                                                f2373b0418041804180418 = m6907b044E044E044E();
                                            }
                                            sb.append(String.valueOf(systemId));
                                            try {
                                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Wс#&%4млк\u001c\u001f\u001e-е", (char) 11, (char) 2), String.class, cls, cls).invoke(null, Constants.NUMERAL, (char) 202, (char) 5));
                                                strValueOf = String.valueOf(networkId);
                                                sb.append(strValueOf);
                                            } catch (InvocationTargetException e10) {
                                                throw e10.getCause();
                                            }
                                        } catch (InvocationTargetException e11) {
                                            throw e11.getCause();
                                        }
                                    } catch (Exception e12) {
                                        throw e12;
                                    }
                                } catch (InvocationTargetException e13) {
                                    throw e13.getCause();
                                }
                            } else {
                                it = it2;
                            }
                        }
                        c = 3;
                        i2 = 1;
                        i = 2;
                    } else {
                        it = it2;
                        CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) next).getCellIdentity();
                        int cid2 = cellIdentity4.getCid();
                        int mcc3 = cellIdentity4.getMcc();
                        int mnc3 = cellIdentity4.getMnc();
                        int lac2 = cellIdentity4.getLac();
                        if (m6905b044E044E044E044E(cid2, mnc3, mcc3, lac2)) {
                            sb.append(kxxkxxVarM6904b044E044E044E044E.getLabel());
                            try {
                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("p˝˜;>=L˗˖587Fˑ", 't', (char) 251, (char) 2), String.class, cls, cls, cls).invoke(null, "y", 'n', (char) 207, (char) 3));
                                sb.append(String.valueOf(cid2));
                                c = 3;
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("8ТС\u0003\u0006\u0005\u0014МЛ|\u007f~\u000eЖ", (char) 14, (char) 3), String.class, cls, cls, cls).invoke(null, "H", 't', (char) 251, (char) 2));
                                    sb.append(String.valueOf(mcc3));
                                    i2 = 1;
                                    try {
                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0019ւhmn\u007fևֈ։otu\u0007֎", (char) 154, (char) 1), String.class, cls, cls).invoke(null, "\u0010", (char) 14, (char) 3));
                                        sb.append(String.valueOf(mnc3));
                                        i = 2;
                                        try {
                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("1Μ|\u007f~\u000eΗΖΕuxw\u0007ΐ", (char) 164, '\f', (char) 2), String.class, cls, cls).invoke(null, "p", (char) 154, (char) 1));
                                            sb.append(String.valueOf(lac2));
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
                        } else {
                            c = 3;
                            i2 = 1;
                            i = 2;
                        }
                    }
                    kxxkxxVar = kxxkxxVarM6904b044E044E044E044E;
                } else {
                    ch = ch;
                    ch2 = ch2;
                    i = i4;
                    it = it2;
                    i2 = i3;
                    c = c2;
                }
                c2 = c;
                i3 = i2;
                i4 = i;
                ch = ch;
                ch2 = ch2;
                it2 = it;
                z = false;
            }
        }
        return sb.toString();
    }
}
