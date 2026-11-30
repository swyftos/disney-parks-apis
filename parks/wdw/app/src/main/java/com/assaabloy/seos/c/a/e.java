package com.assaabloy.seos.c.a;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.EccKeyPairImpl;
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class e extends EccKeyPairImpl {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int d;
    private static long e;
    private final EccPrivateKey b;
    private final EccPublicKey c;

    private static String $$e(short s, short s2, int i) {
        int i2 = i + 107;
        int i3 = 3 - (s2 * 4);
        byte[] bArr = $$c;
        int i4 = s * 4;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 = i3 + i4;
            i3 = i3;
            bArr = bArr;
            i5 = -1;
        }
        while (true) {
            int i10 = i3 + 1;
            int i11 = i5 + 1;
            bArr2[i11] = (byte) i2;
            if (i11 == i4) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i2 = bArr[i10] + i2;
            i3 = i10;
            bArr = bArr3;
            i5 = i11;
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        d = 1;
        e = -6060329653520455557L;
    }

    public e(EccPublicKey eccPublicKey, EccPrivateKey eccPrivateKey) {
        this.c = eccPublicKey;
        this.b = eccPrivateKey;
    }

    public static Object[] a(int i, int i2) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        int i3;
        String str;
        boolean zEquals;
        boolean zEquals2;
        try {
            Object[] objArr3 = new Object[1];
            f("䇩빤䆀윶\uece4㊓\ude7a䤍玛\u0085豉㬟▬亲멝\ue527ힷ鲾桫휻觝\ueac5☚", Drawable.resolveOpacity(0, 0), objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            f("瘞㨀癩雪ᴯ뛥辋룗䑧蓺\udd95쫵ቑ쫖\ueb86ᓦ\ue04cᣁ㦵⛴븻溶", ViewConfiguration.getKeyRepeatDelay() >> 16, objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i4 = 0;
            while (true) {
                if (i4 >= 2) {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int id = (int) Thread.currentThread().getId();
                    int i5 = ~id;
                    int i10 = i2 + 383138211 + (((~((-900080878) | i5)) | (-172367433)) * (-602)) + (((~(id | (-900080878))) | 899686565 | (~((-171973121) | i5))) * (-301)) + ((~(i5 | (-172367433))) * 301);
                    int i11 = (i10 << 13) ^ i10;
                    int i12 = i11 ^ (i11 >>> 17);
                    ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                    break;
                }
                String str2 = strArr[i4];
                Object[] objArr5 = new Object[1];
                f("ᮄ긧ᯥ\ue131ħ⋍\uf85dꓙ⧻ლꩍ횕翋廰鰷࣏跑賱乼㫼", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    a = (d + 29) % 128;
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                    int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                    int i13 = i2 + (-559069366) + (((~((-392636750) | iFreeMemory)) | 335076695) * (-366)) + (((~(iFreeMemory | (-67575817))) | 10015762) * 366) + 16;
                    int i14 = (i13 << 13) ^ i13;
                    int i15 = i14 ^ (i14 >>> 17);
                    ((int[]) objArr[3])[0] = i15 ^ (i15 << 5);
                    break;
                }
                i4++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
            int i16 = ~i;
            int i17 = i2 + 1531352578 + (((~((-888158306) | i16)) | 160444860) * (-865)) + ((~(i | 888158305)) * 865) + (((~(i16 | 888158305)) | (~(160444860 | i16))) * 865) + 16;
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
        }
        if (i != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int i20 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1915;
                int packedPositionType = 19 - ExpandableListView.getPackedPositionType(0L);
                char cRed = (char) (51163 - Color.red(0));
                byte b = (byte) 0;
                byte b2 = b;
                Object[] objArr6 = new Object[1];
                g(b, b2, b2, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(i20, packedPositionType, cRed, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = -309304036;
            long j2 = 881;
            long j3 = -880;
            long j4 = -1;
            long j5 = j ^ j4;
            long j10 = jLongValue ^ j4;
            long startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            long j11 = (j2 * j) + (j2 * jLongValue) + ((((j5 | j10) ^ j4) | ((j5 | startElapsedRealtime) ^ j4) | ((j10 | startElapsedRealtime) ^ j4)) * j3);
            long j12 = jLongValue | ((j5 | (startElapsedRealtime ^ j4)) ^ j4);
            long j13 = j4 ^ (startElapsedRealtime | j);
            long j14 = j11 + ((j12 | j13) * j3) + (((long) 880) * j13) + ((long) 658502859);
            int i21 = ~i;
            int i22 = ((int) (j14 >> 32)) & (1520786966 + (((~(i21 | 390090545)) | (-1063931770)) * 529) + (((~(390090545 | i)) | (-1047135866)) * 529));
            int iMyPid = Process.myPid();
            if (((((int) j14) & ((((~((-2001330437) | iMyPid)) | 1145053188) * (-283)) + 490278593 + ((~(iMyPid | (-856277249))) * 283))) | i22) == 1) {
                d = (a + 17) % 128;
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                int i23 = 1165417060 + (((~((-793500249) | i)) | 738199624 | (~(65786803 | i))) * (-880));
                int i24 = (~((-793500249) | i21)) | (-65786804);
                int i25 = ~(793500248 | i);
                int i26 = i2 + i23 + ((i24 | i25) * (-880)) + (i25 * 880) + 16;
                int i27 = (i26 << 13) ^ i26;
                int i28 = i27 ^ (i27 >>> 17);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int iMyPid2 = Process.myPid();
                int i29 = ~iMyPid2;
                int i30 = i2 + (-924085122) + ((967011435 | i29) * (-757)) + ((~(1071869423 | iMyPid2)) * 1514) + (((~(iMyPid2 | (-104857989))) | (~(i29 | 239297990)) | 832571433) * 757);
                int i31 = (i30 << 13) ^ i30;
                int i32 = i31 ^ (i31 >>> 17);
                ((int[]) objArr2[r4])[0] = i32 ^ (i32 << 5);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                f("⭪덥⭅垩서㾒付擣ᥕක᳔ᛲ伤䎤⫭좟봾醴\uf8f3𥉉\ue34d\ue78e뚕겢텛㗒䒘庮ݭமኢႅ畨姣₴슎뮞긾﹕\uf762\ue99bﰒ豔ꥲ", (AudioTrack.getMaxVolume() > 0 ? 1 : (AudioTrack.getMaxVolume() == 0 ? 0 : -1)) - 1, objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        f("⿴⡙⾚덿쨢꒲ꨇ", ViewConfiguration.getMinimumFlingVelocity() >> 16, objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            i3 = d + 89;
                            a = i3 % 128;
                            str = null;
                        } else {
                            int i33 = a + 67;
                            d = i33 % 128;
                            if (i33 % 2 == 0) {
                                fileReader.close();
                                bufferedReader.close();
                                throw null;
                            }
                            fileReader.close();
                            bufferedReader.close();
                            str = line;
                        }
                    } catch (Throwable th2) {
                        fileReader.close();
                        bufferedReader.close();
                        throw th2;
                    }
                } else {
                    i3 = d + 93;
                    a = i3 % 128;
                    str = null;
                }
            } catch (Exception unused2) {
            }
            try {
                Object[] objArr9 = new Object[1];
                f("篱ࣝ篞깃\u0a77萩뜹꾔䦂뙦\ue528\udd92ᾢ\uf856팀ξ\uedb3⨇Ğㆧ뎞屿使柉臀蹪뵾间埴끗\ueb4a\udbf9◭\ue24c\ud95f", Color.argb(0, 0, 0, 0), objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        f("뿦ᥗ뿗\uedd3⨻", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    zEquals = false;
                }
            } catch (Exception unused3) {
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    f("璙⸳璶ृ\ue513ꋄဲ䃬䚦郌䈾㋽თ\udef2琇\uec90\ue2cdೢꘙ\udeda벾竘\ue87f袭躨ꢄᩲ窡增雸䱟㒍⪈쒤繒\ue681\ue47e㍨ꂤ퍱", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            f("뿦ᥗ뿗\uedd3⨻", ViewConfiguration.getMinimumFlingVelocity() >> 16, objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader3.close();
                            bufferedReader3.close();
                            a = (d + 119) % 128;
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        zEquals2 = false;
                    }
                } catch (Exception unused4) {
                }
                if (zEquals2) {
                    d = (a + 43) % 128;
                    if (str != null) {
                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                        int i34 = i2 + 205616832 + ((i | 229786737) * (-50)) + (((~(i | (-228606002))) | (~((-269320707) | i21))) * 50) + (((~(229786737 | i21)) | (~((-497926708) | i21)) | 269320706) * 50) + 16;
                        int i35 = i34 ^ (i34 << 13);
                        int i36 = i35 ^ (i35 >>> 17);
                        return objArr13;
                    }
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
            int i37 = ~(670638480 | i21);
            int i38 = i2 + ((614006912 | i37) * (-970)) + 215917828 + ((i37 | 56631568) * 970);
            int i39 = i38 ^ (i38 << 13);
            int i40 = i39 ^ (i39 >>> 17);
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $10 + 23;
        $11 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(e ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1982;
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    byte b = (byte) 0;
                    byte b2 = b;
                    String str$$e = $$e(b, b2, (byte) (b2 + 1));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, capsMode, bitsPerPixel, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - View.resolveSize(0, 0), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (56879 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 1600006126, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $11 = ($10 + 9) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(int r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 4
            int r6 = r6 + 99
            int r7 = r7 * 3
            int r0 = 1 - r7
            byte[] r1 = com.assaabloy.seos.c.a.e.$$a
            int r5 = r5 * 2
            int r5 = r5 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L18
            r4 = r7
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r5]
        L2a:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.g(int, short, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{49, 8, 92, -15};
        $$b = 195;
    }

    static void init$1() {
        $$c = new byte[]{110, 110, 92, -83};
        $$d = 247;
    }

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public EccPrivateKey getPrivateKey() {
        int i = d + 113;
        a = i % 128;
        if (i % 2 == 0) {
            return this.b;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.crypto.EccKeyPair
    public EccPublicKey getPublicKey() {
        int i = d;
        int i2 = i + 39;
        a = i2 % 128;
        int i3 = i2 % 2;
        EccPublicKey eccPublicKey = this.c;
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        int i5 = i + 11;
        a = i5 % 128;
        if (i5 % 2 == 0) {
            return eccPublicKey;
        }
        throw null;
    }
}
