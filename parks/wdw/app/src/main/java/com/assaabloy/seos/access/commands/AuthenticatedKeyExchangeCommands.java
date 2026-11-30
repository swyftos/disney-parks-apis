package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.auth.AsymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.internal.b.o;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class AuthenticatedKeyExchangeCommands {

    public static class NoTerminalPrivacy {
        public static Command<o> command(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
            return new AkeCommand(asymmetricAuthenticationKeyset, z);
        }
    }

    public static class ReverseTerminalPrivacy {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int c;
        private static long d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, byte r7, short r8) {
            /*
                int r7 = 108 - r7
                int r8 = r8 * 3
                int r0 = r8 + 1
                byte[] r1 = com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands.ReverseTerminalPrivacy.$$c
                int r6 = r6 + 4
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L13
                r4 = r7
                r3 = r2
                r7 = r6
                goto L28
            L13:
                r3 = r2
            L14:
                int r6 = r6 + 1
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r8) goto L21
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L21:
                int r3 = r3 + 1
                r4 = r1[r6]
                r5 = r7
                r7 = r6
                r6 = r5
            L28:
                int r6 = r6 + r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands.ReverseTerminalPrivacy.$$e(short, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            c = 0;
            e = 1;
            d = -1757726284168350215L;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x044c A[PHI: r21
  0x044c: PHI (r21v2 int) = (r21v1 int), (r21v19 int) binds: [B:29:0x03b6, B:41:0x044a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x0452  */
        public static Object[] a(Context context, int i, int i2, int i3) throws Throwable {
            Object[] objArr;
            int iLastIndexOf;
            boolean zEquals;
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i4 = ~((451555690 & iElapsedRealtime) | (451555690 ^ iElapsedRealtime));
            int i5 = ~iElapsedRealtime;
            int i10 = i4 | (~((i5 & 1878523325) | (i5 ^ 1878523325)));
            int i11 = ~iElapsedRealtime;
            int i12 = ~((i11 ^ (-451555691)) | (i11 & (-451555691)));
            int i13 = 1697038257 - (~(((i10 & i12) | (i10 ^ i12)) * (-516)));
            int i14 = ~((iElapsedRealtime & (-1695927446)) | ((-1695927446) ^ iElapsedRealtime));
            int i15 = ((-1878523326) & i11) | ((-1878523326) ^ i11);
            int i16 = ~((i15 & (-451555691)) | (i15 ^ (-451555691)));
            int i17 = i13 + (((i14 & i16) | (i14 ^ i16)) * 516);
            int i18 = ~(i11 | (-451555691));
            int i19 = ((i18 & 182595880) | (182595880 ^ i18)) * 516;
            int i20 = ((i17 | i19) << 1) - (i19 ^ i17);
            int iMyUid = Process.myUid();
            int i21 = ~((-268476561) | iMyUid);
            int i22 = ~iMyUid;
            int i23 = ~((-1623199849) | i22);
            int i24 = (-214528857) + (((i21 & i23) | (i21 ^ i23)) * 920);
            int i25 = ~((~iMyUid) | 1774604904);
            int i26 = -(-(((i25 & 268476560) | (268476560 ^ i25)) * 920));
            int i27 = ((i24 | i26) << 1) - (i26 ^ i24);
            int i28 = ~(((-268476561) & i22) | ((-268476561) ^ i22));
            int i29 = ~((2043081464 & iMyUid) | (2043081464 ^ iMyUid));
            int i30 = ((~((iMyUid & (-1623199849)) | ((-1623199849) ^ iMyUid))) | (i28 & i29) | (i28 ^ i29)) * 920;
            if (i20 <= (i27 & i30) + (i30 | i27)) {
                throw null;
            }
            if (context == null) {
                Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int i31 = ~i;
                int i32 = 1276409432 + ((~((-17433603) | i31)) * (-783)) + (((~(i31 | 441778585)) | (-285934860)) * 783);
                int iNextInt = new Random().nextInt();
                int i33 = ((i32 * 624) - (~(-(-(i3 * (-622)))))) - 1;
                int i34 = ~i3;
                int i35 = i34 | i32;
                int i36 = (i33 - (~(-(-((~((i35 & iNextInt) | (i35 ^ iNextInt))) * 623))))) - 1;
                int i37 = ~iNextInt;
                int i38 = ~i32;
                int i39 = ~((i38 & i3) | (i38 ^ i3));
                int i40 = -(-(((i37 & i39) | (i37 ^ i39)) * (-623)));
                int i41 = (i36 ^ i40) + ((i36 & i40) << 1);
                int i42 = ~((i34 ^ i32) | (i34 & i32));
                int i43 = ~i3;
                int i44 = (i41 - (~(((~((iNextInt & i32) | (i32 ^ iNextInt))) | ((~((i43 & iNextInt) | (i43 ^ iNextInt))) | i42)) * 623))) - 1;
                int i45 = i44 << 13;
                int i46 = (i45 | i44) & (~(i44 & i45));
                int i47 = i46 ^ (i46 >>> 17);
                int i48 = i47 << 5;
                ((int[]) objArr2[3])[0] = (i47 | i48) & (~(i47 & i48));
                int i49 = c;
                int i50 = (i49 & 121) + (i49 | 121);
                e = i50 % 128;
                if (i50 % 2 == 0) {
                    int i51 = 44 / 0;
                }
                return objArr2;
            }
            try {
                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                int i52 = iIndexOf * (-337);
                int i53 = (i52 & 339) + (i52 | 339);
                int i54 = ~iIndexOf;
                int i55 = ~iElapsedRealtime2;
                int i56 = ~((i54 ^ i55) | (i54 & i55));
                int i57 = ~(((-2) ^ iIndexOf) | ((-2) & iIndexOf));
                int i58 = ((i56 ^ i57) | (i57 & i56) | (~((iIndexOf ^ iElapsedRealtime2) | (iIndexOf & iElapsedRealtime2)))) * (-338);
                int i59 = ((i53 | i58) << 1) - (i58 ^ i53);
                int i60 = ~iIndexOf;
                int i61 = -(-((~((i60 ^ 1) | (i60 & 1))) * 338));
                int i62 = (i59 ^ i61) + ((i59 & i61) << 1);
                int i63 = ~(i55 | i60);
                int i64 = (iIndexOf ^ 1) | (iIndexOf & 1);
                int i65 = (i63 | (~((i64 & iElapsedRealtime2) | (i64 ^ iElapsedRealtime2)))) * 338;
                int i66 = ((i62 | i65) << 1) - (i62 ^ i65);
                Object[] objArr3 = new Object[1];
                b("쒣쓂쬀\uda68ﯚࠡ\ud9b2㭁胔輟鶚缥䳰䌱冈댗ࢎ݈ᗺ\uf755풀ﭡ짘䬧邾뽮贪", i66, objArr3);
                Class<?> cls = Class.forName((String) objArr3[0]);
                Object[] objArr4 = new Object[1];
                b("蛯蚈뮜\uaaff㶚彃ῢ氐슇ﾑ寒⠀ຼ㎨韒\ue468䫈矟펇ꁷ雩诶", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr4);
                Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
                Object[] objArr5 = new Object[1];
                b("젅졤ꋳ뎛\uf316\ud81d텾\ueb7d豲\ue6ec镖꼙䁖⫂奄挫Ш溻ᴶ❩\ud815銐셔鬮鰍횕藾忾僶ᩬ䧾Ꮦᓂ幛෫\ud7c9\ue8a3舲", ViewConfiguration.getDoubleTapTimeout() >> 16, objArr5);
                Class<?> cls2 = Class.forName((String) objArr5[0]);
                Object[] objArr6 = new Object[1];
                b("븩빏꼲빘共獶猜䀃既", View.getDefaultSize(0, 0), objArr6);
                if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                    int i67 = e;
                    c = ((i67 & 107) + (i67 | 107)) % 128;
                    objArr = new Object[]{new int[]{i}, new int[]{(~(i & 1)) & (i | 1)}, null, new int[1]};
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i68 = ~startUptimeMillis;
                    int i69 = (((~(326939307 | i68)) | (~((-1054652753) | startUptimeMillis)) | (~(i68 | 1054652752))) * 959) + 2008885171 + (((~(startUptimeMillis | 1054652752)) | (~(i68 | (-1054652753))) | (~(326939307 | startUptimeMillis))) * 959);
                    int i70 = (i69 & 16) + (i69 | 16);
                    int i71 = ((i3 | i70) << 1) - (i70 ^ i3);
                    int i72 = i71 << 13;
                    int i73 = (i72 & (~i71)) | ((~i72) & i71);
                    int i74 = i73 >>> 17;
                    int i75 = ((~i73) & i74) | ((~i74) & i73);
                    int i76 = i75 << 5;
                    ((int[]) objArr[3])[0] = (i75 | i76) & (~(i75 & i76));
                } else {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int iElapsedRealtime3 = (int) SystemClock.elapsedRealtime();
                    int i77 = 1159666520 + (((~((-756215302) | iElapsedRealtime3)) | 28501856) * (-318));
                    int i78 = ~(28501856 | iElapsedRealtime3);
                    int i79 = ~iElapsedRealtime3;
                    int i80 = i77 + ((i78 | (~((-10486113) | i79))) * 318) + (((~(iElapsedRealtime3 | (-10486113))) | (~(766701413 | i79))) * 318);
                    int i81 = (i80 << 1) - i80;
                    int i82 = (i3 & i81) + (i81 | i3);
                    int i83 = i82 << 13;
                    int i84 = (i83 | i82) & (~(i82 & i83));
                    int i85 = i84 >>> 17;
                    int i86 = ((~i84) & i85) | ((~i85) & i84);
                    int i87 = i86 << 5;
                    ((int[]) objArr[3])[0] = ((~i86) & i87) | ((~i87) & i86);
                }
                if (((int[]) objArr[1])[0] != i) {
                    int i88 = c;
                    e = ((i88 ^ 109) + ((i88 & 109) << 1)) % 128;
                    return objArr;
                }
                try {
                    Object objE = e.e(1423865670);
                    if (objE == null) {
                        int i89 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1796;
                        iLastIndexOf = 20 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        byte b = (byte) ($$b & 5);
                        byte b2 = (byte) (b - 1);
                        Object[] objArr7 = new Object[1];
                        f(b, b2, (byte) (b2 - 1), objArr7);
                        objE = e.a(i89, iLastIndexOf, cKeyCodeFromString, -222671265, false, (String) objArr7[0], new Class[0]);
                    }
                    Set set = (Set) ((Method) objE).invoke(null, null);
                    Object objE2 = e.e(-1759989526);
                    if (objE2 == null) {
                        int mode = 1796 - View.MeasureSpec.getMode(0);
                        iLastIndexOf = 21 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        byte b3 = (byte) ($$b & 14);
                        byte b4 = (byte) (b3 - 2);
                        Object[] objArr8 = new Object[1];
                        f(b3, b4, (byte) (b4 - 1), objArr8);
                        objE2 = e.a(mode, iLastIndexOf, c2, 830245363, false, (String) objArr8[0], null);
                    }
                    if (!set.contains(((Field) objE2).get(null))) {
                        int i90 = c + 111;
                        e = i90 % 128;
                        if (i90 % 2 == 0) {
                            Object objE3 = e.e(-1758142484);
                            if (objE3 == null) {
                                int iRed = Color.red(0) + 1796;
                                int iAlpha = 20 - Color.alpha(0);
                                char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                                byte b5 = (byte) 0;
                                byte b10 = b5;
                                Object[] objArr9 = new Object[1];
                                f(b5, b10, (byte) (b10 - 1), objArr9);
                                objE3 = e.a(iRed, iAlpha, maximumFlingVelocity, 827385589, false, (String) objArr9[0], null);
                            }
                            set.contains(((Field) objE3).get(null));
                            throw null;
                        }
                        Object objE4 = e.e(-1758142484);
                        if (objE4 == null) {
                            int iMyPid = 1796 - (Process.myPid() >> 22);
                            iLastIndexOf = 20 - ExpandableListView.getPackedPositionGroup(0L);
                            char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            Object[] objArr10 = new Object[1];
                            f(b11, b12, (byte) (b12 - 1), objArr10);
                            objE4 = e.a(iMyPid, iLastIndexOf, fadingEdgeLength, 827385589, false, (String) objArr10[0], null);
                        }
                        if (set.contains(((Field) objE4).get(null))) {
                            if (Build.VERSION.SDK_INT == 30) {
                                int i91 = e;
                                c = (((i91 | 55) << 1) - (i91 ^ 55)) % 128;
                                Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[1]};
                                int iMyTid = Process.myTid();
                                int i92 = (-761115356) + (((~((-152169907) | iMyTid)) | (-575543539)) * (-318));
                                int i93 = ~((-575543539) | iMyTid);
                                int i94 = ~iMyTid;
                                int i95 = i92 + ((i93 | (~(727711218 | i94))) * 318) + (((~(iMyTid | 727711218)) | (~((-575541313) | i94))) * 318);
                                int i96 = (-1) - (~(i95 * 713));
                                int i97 = ~i95;
                                int i98 = ~i97;
                                int i99 = ~(~i);
                                int i100 = -(-(((i98 & i99) | (i98 ^ i99)) * (-712)));
                                int i101 = (i96 & i100) + (i100 | i96);
                                int i102 = ~i;
                                int i103 = ~((i97 ^ i102) | (i97 & i102));
                                int i104 = ~((i & i95) | (i95 ^ i));
                                int i105 = (i101 - (~(-(-(((i104 & i103) | (i103 ^ i104)) * (-712)))))) - 1;
                                int i106 = ((~i102) | i97) * 712;
                                int i107 = ((i105 | i106) << 1) - (i106 ^ i105);
                                int i108 = ((i3 | i107) << 1) - (i3 ^ i107);
                                int i109 = i108 << 13;
                                int i110 = (i108 | i109) & (~(i108 & i109));
                                int i111 = i110 >>> 17;
                                int i112 = ((~i110) & i111) | ((~i111) & i110);
                                ((int[]) objArr11[3])[0] = i112 ^ (i112 << 5);
                                return objArr11;
                            }
                        }
                    } else if (Build.VERSION.SDK_INT == 30) {
                        int i910 = e;
                        c = (((i910 | 55) << 1) - (i910 ^ 55)) % 128;
                        Object[] objArr12 = {new int[]{i}, new int[]{i}, null, new int[1]};
                        int iMyTid2 = Process.myTid();
                        int i911 = (-761115356) + (((~((-152169907) | iMyTid2)) | (-575543539)) * (-318));
                        int i912 = ~((-575543539) | iMyTid2);
                        int i913 = ~iMyTid2;
                        int i914 = i911 + ((i912 | (~(727711218 | i913))) * 318) + (((~(iMyTid2 | 727711218)) | (~((-575541313) | i913))) * 318);
                        int i915 = (-1) - (~(i914 * 713));
                        int i916 = ~i914;
                        int i917 = ~i916;
                        int i918 = ~(~i);
                        int i1010 = -(-(((i917 & i918) | (i917 ^ i918)) * (-712)));
                        int i1011 = (i915 & i1010) + (i1010 | i915);
                        int i1012 = ~i;
                        int i1013 = ~((i916 ^ i1012) | (i916 & i1012));
                        int i1014 = ~((i & i914) | (i914 ^ i));
                        int i1015 = (i1011 - (~(-(-(((i1014 & i1013) | (i1013 ^ i1014)) * (-712)))))) - 1;
                        int i1016 = ((~i1012) | i916) * 712;
                        int i1017 = ((i1015 | i1016) << 1) - (i1016 ^ i1015);
                        int i1018 = ((i3 | i1017) << 1) - (i3 ^ i1017);
                        int i1019 = i1018 << 13;
                        int i113 = (i1018 | i1019) & (~(i1018 & i1019));
                        int i114 = i113 >>> 17;
                        int i115 = ((~i113) & i114) | ((~i114) & i113);
                        ((int[]) objArr12[3])[0] = i115 ^ (i115 << 5);
                        return objArr12;
                    }
                    if ((i2 & 32) == 0) {
                        try {
                            try {
                                if (Build.VERSION.SDK_INT > 33) {
                                    Object[] objArr13 = new Object[1];
                                    b("揍揢き℮樿썳䡇\uf002⟺瑙\u0c75됰\ueb89렷쁯硝꿮ﰄ葆㱍珈*堦聦㟒䐱᳙䒕טּ袖탑ࢲ", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr13);
                                    try {
                                        Object[] objArr14 = {(String) objArr13[0]};
                                        Object objE5 = e.e(773850162);
                                        if (objE5 == null) {
                                            int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2100;
                                            iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                                            char c3 = (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 60985);
                                            byte b13 = (byte) ($$b & 5);
                                            byte b14 = (byte) (b13 - 1);
                                            Object[] objArr15 = new Object[1];
                                            f(b13, b14, (byte) (b14 - 1), objArr15);
                                            objE5 = e.a(iLastIndexOf2, iLastIndexOf, c3, -2008793813, false, (String) objArr15[0], new Class[]{String.class});
                                        }
                                        long jLongValue = ((Long) ((Method) objE5).invoke(null, objArr14)).longValue();
                                        long j = -882366414;
                                        long j2 = 672;
                                        long j3 = i;
                                        long j4 = -1;
                                        iLastIndexOf = -1;
                                        long j5 = j3 ^ j4;
                                        long j10 = jLongValue ^ j4;
                                        long j11 = (((long) 673) * j) + (((long) (-1343)) * jLongValue) + ((jLongValue | ((j | j3) ^ j4)) * j2) + (((long) (-672)) * ((((j ^ j4) | j5) ^ j4) | ((jLongValue | j3) ^ j4))) + (j2 * ((j4 ^ (j10 | j)) | ((j10 | j5) ^ j4))) + ((long) 1790900862);
                                        int i116 = ~i;
                                        int i117 = ((int) (j11 >> 32)) & (1871737038 + (((~(745218029 | i116)) | (~(2112522855 | i))) * 1900) + (((~(i116 | (-2112522856))) | (~((-745218030) | i))) * (-950)) + (((~(i116 | (-745218030))) | (~((-2112522856) | i))) * 950));
                                        int i118 = (int) j11;
                                        int iActiveCount = Thread.activeCount();
                                        int i119 = ~iActiveCount;
                                        int i120 = i118 & ((((((~(823901022 | i119)) | (~(613325387 | iActiveCount))) | (~(i119 | (-613325388)))) * 959) - 1951098188) + (((~(iActiveCount | (-613325388))) | (~(i119 | 613325387)) | (~(823901022 | iActiveCount))) * 959));
                                        if (((i117 & i120) | (i117 ^ i120)) == 1) {
                                            e = (c + 81) % 128;
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } catch (Throwable th2) {
                                        Throwable cause = th2.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                        throw th2;
                                    }
                                } else {
                                    iLastIndexOf = -1;
                                    Object[] objArr16 = new Object[1];
                                    b("뽗뼥욡\ud7c8\udc23⣋︁ᮽשׁ芴멲徆㜀亟白鏥獺", View.resolveSizeAndState(0, 0, 0), objArr16);
                                    try {
                                        Object[] objArr17 = {(String) objArr16[0]};
                                        Object objE6 = e.e(-1308941490);
                                        if (objE6 == null) {
                                            int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 976;
                                            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 20;
                                            char c4 = (char) (8785 - (SystemClock.elapsedRealtimeNanos() > r12 ? 1 : (SystemClock.elapsedRealtimeNanos() == r12 ? 0 : -1)));
                                            byte b15 = (byte) ($$b & 14);
                                            byte b16 = (byte) (b15 - 2);
                                            Object[] objArr18 = new Object[1];
                                            f(b15, b16, (byte) (b16 - 1), objArr18);
                                            objE6 = e.a(trimmedLength, modifierMetaStateMask, c4, 396302935, false, (String) objArr18[0], new Class[]{String.class});
                                        }
                                        Object objInvoke2 = ((Method) objE6).invoke(null, objArr17);
                                        Object[] objArr19 = new Object[1];
                                        b("⁋⁺ﯲ苀浉", KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr19);
                                        zEquals = objInvoke2.equals((String) objArr19[0]);
                                    } catch (Throwable th3) {
                                        Throwable cause2 = th3.getCause();
                                        if (cause2 != null) {
                                            throw cause2;
                                        }
                                        throw th3;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            iLastIndexOf = -1;
                        }
                        if (zEquals) {
                            int i121 = c;
                            e = (((i121 | 43) << 1) - (i121 ^ 43)) % 128;
                            Object[] objArr20 = {new int[]{i}, new int[]{i ^ 10}, null, new int[]{(i | i) & (~(i & i))}};
                            int i122 = ~i;
                            int i123 = (-1285226076) + ((571868288 | i122) * (-192)) + (((~((-149551389) | i122)) | 6293768) * (-384)) + (((~((-6293769) | i)) | (~((-143257621) | i122)) | (~(721419676 | i))) * 192);
                            int i124 = 12239 - (~(i123 * (-1527)));
                            int i125 = ~((i122 ^ 16) | (i122 & 16));
                            int i126 = i124 + (((i125 & i123) | (i123 ^ i125)) * 764);
                            int i127 = ~(((-17) & i123) | ((-17) ^ i123));
                            int i128 = ~i;
                            int i129 = ~((i128 & i123) | (i128 ^ i123));
                            int i130 = i126 + (((i129 & i127) | (i127 ^ i129)) * (-1528));
                            int i131 = ~(((-17) & i123) | ((-17) ^ i123));
                            int i132 = ~i123;
                            int i133 = ~((i132 & 16) | (i132 ^ 16));
                            int i134 = (i131 & i133) | (i131 ^ i133);
                            int i135 = ~((i122 & 16) | (i122 ^ 16));
                            int i136 = -(-(i130 + (((i134 & i135) | (i134 ^ i135)) * 764)));
                            int i137 = ((i3 | i136) << 1) - (i136 ^ i3);
                            int i138 = i137 << 13;
                            int i139 = (i138 & (~i137)) | ((~i138) & i137);
                            int i140 = i139 >>> 17;
                            int i141 = ((~i139) & i140) | ((~i140) & i139);
                            int i142 = i141 << 5;
                            int i143 = (i121 ^ 43) + ((i121 & 43) << 1);
                            e = i143 % 128;
                            if (i143 % 2 != 0) {
                                return objArr20;
                            }
                            throw null;
                        }
                    } else {
                        iLastIndexOf = -1;
                    }
                    Object[] objArr21 = {new int[]{i}, new int[]{i}, null, new int[]{(i | i) & (~(i & i))}};
                    int i144 = 360466019 + (((~(i | 441598930)) | 286114514) * 191);
                    int i145 = ~i;
                    int i146 = i144 + (((~(441598930 | i145)) | 17661952) * 191);
                    int i147 = i146 * (-929);
                    int i148 = (i147 << 1) - i147;
                    int i149 = ~((i146 ^ i) | (i146 & i));
                    int i150 = (i149 | (iLastIndexOf ^ i149)) * (-465);
                    int i151 = ((i148 | i150) << 1) - (i150 ^ i148);
                    int i152 = -(-(((~((iLastIndexOf ^ i) | i)) | i146) * 930));
                    int i153 = (i151 ^ i152) + ((i152 & i151) << 1);
                    int i154 = i146 | i;
                    int i155 = -(-((i154 | (i154 ^ (-1))) * 465));
                    int i156 = (i153 & i155) + (i155 | i153);
                    int i157 = i156 * (-494);
                    int i158 = i3 * (-494);
                    int i159 = (i157 ^ i158) + ((i157 & i158) << 1);
                    int i160 = -(-((~((i156 ^ i3) | (i156 & i3))) * (-495)));
                    int i161 = (i159 & i160) + (i160 | i159);
                    int i162 = -(-(((i156 ^ i145) | (i145 & i156)) * 495));
                    int i163 = ((i161 | i162) << 1) - (i162 ^ i161);
                    int i164 = ~((~i3) | (~i156));
                    int i165 = ~i;
                    int i166 = ~((i165 & i156) | (i165 ^ i156));
                    int i167 = ((i166 & i164) | (i164 ^ i166)) * 495;
                    int i168 = (i163 ^ i167) + ((i167 & i163) << 1);
                    int i169 = i168 << 13;
                    int i170 = (i169 | i168) & (~(i168 & i169));
                    int i171 = i170 >>> 17;
                    int i172 = ((~i170) & i171) | ((~i171) & i170);
                    int i173 = i172 << 5;
                    return objArr21;
                } catch (Throwable th4) {
                    Throwable cause3 = th4.getCause();
                    if (cause3 != null) {
                        throw cause3;
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                Throwable cause4 = th5.getCause();
                if (cause4 != null) {
                    throw cause4;
                }
                throw th5;
            }
        }

        private static void b(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                $11 = ($10 + 23) % 128;
                charArray = str.toCharArray();
                $10 = ($11 + 83) % 128;
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(d ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            while (true) {
                int i2 = qVar.b;
                if (i2 >= cArrA.length) {
                    break;
                }
                $11 = ($10 + 17) % 128;
                int i3 = i2 - 4;
                qVar.e = i3;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(d)};
                    Object objE = e.e(-783806121);
                    if (objE == null) {
                        int i4 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1982;
                        int packedPositionGroup = 19 - ExpandableListView.getPackedPositionGroup(0L);
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b = (byte) (-1);
                        byte b2 = (byte) (b + 1);
                        String str$$e = $$e(b, b2, b2);
                        Class cls = Long.TYPE;
                        objE = e.a(i4, packedPositionGroup, keyRepeatTimeout, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                    }
                    cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (-b3);
                        objE2 = e.a(View.MeasureSpec.getMode(0) + 2079, 20 - (KeyEvent.getMaxKeyCode() >> 16), (char) (56878 - View.MeasureSpec.makeMeasureSpec(0, 0)), 1600006126, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 39) % 128;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            String str2 = new String(cArrA, 4, cArrA.length - 4);
            int i5 = $10 + 107;
            $11 = i5 % 128;
            if (i5 % 2 != 0) {
                objArr[0] = str2;
            } else {
                int i10 = 45 / 0;
                objArr[0] = str2;
            }
        }

        public static Command<byte[]> cardCertificateExchangeForward(byte[] bArr, KeyNumber keyNumber, boolean z) {
            AkeInTerminalModeCertificateExchangeToCard akeInTerminalModeCertificateExchangeToCard = new AkeInTerminalModeCertificateExchangeToCard(bArr, keyNumber, z);
            c = (e + 91) % 128;
            return akeInTerminalModeCertificateExchangeToCard;
        }

        public static Command<byte[]> cardEphemeralExchangeForward(byte[] bArr, KeyNumber keyNumber, boolean z) {
            AkeInTerminalModeEphemeralExchangeToCard akeInTerminalModeEphemeralExchangeToCard = new AkeInTerminalModeEphemeralExchangeToCard(bArr, keyNumber, z);
            int i = c + 87;
            e = i % 128;
            if (i % 2 == 0) {
                int i2 = 43 / 0;
            }
            return akeInTerminalModeEphemeralExchangeToCard;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r5, byte r6, byte r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands.ReverseTerminalPrivacy.$$a
                int r7 = r7 + 4
                int r5 = 100 - r5
                int r6 = r6 * 4
                int r6 = 1 - r6
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L13
                r4 = r6
                r5 = r7
                r3 = r2
                goto L2a
            L13:
                r3 = r7
                r7 = r5
                r5 = r3
                r3 = r2
            L17:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r3 = r3 + 1
                int r5 = r5 + 1
                if (r3 != r6) goto L28
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L28:
                r4 = r0[r5]
            L2a:
                int r4 = -r4
                int r7 = r7 + r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AuthenticatedKeyExchangeCommands.ReverseTerminalPrivacy.f(byte, byte, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{114, 93, -12, 44};
            $$b = 115;
        }

        static void init$1() {
            $$c = new byte[]{68, -28, -128, 79};
            $$d = 191;
        }

        public static Command<byte[]> terminalCertificateExchangeRequest(byte[] bArr, KeyNumber keyNumber, boolean z) {
            AkeInTerminalModeCertificateExchangeToTerminal akeInTerminalModeCertificateExchangeToTerminal = new AkeInTerminalModeCertificateExchangeToTerminal(bArr, keyNumber, z);
            e = (c + 27) % 128;
            return akeInTerminalModeCertificateExchangeToTerminal;
        }

        public static Command<byte[]> terminalEphemeralExchangeRequest(KeyNumber keyNumber, boolean z) {
            AkeInTerminalModeEphemeralExchangeToTerminal akeInTerminalModeEphemeralExchangeToTerminal = new AkeInTerminalModeEphemeralExchangeToTerminal(keyNumber, z);
            c = (e + 53) % 128;
            return akeInTerminalModeEphemeralExchangeToTerminal;
        }

        public static Command<o> terminalSessionCryptoRequest(byte[] bArr, KeyNumber keyNumber, boolean z) {
            AkeInTerminalModeSessionCrypto akeInTerminalModeSessionCrypto = new AkeInTerminalModeSessionCrypto(bArr, keyNumber, z);
            int i = c + 99;
            e = i % 128;
            if (i % 2 == 0) {
                int i2 = 11 / 0;
            }
            return akeInTerminalModeSessionCrypto;
        }
    }

    public static class TerminalPrivacy {
        public static Command<o> certificateExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z, byte[] bArr) {
            return new AkeWithPrivacyCertificateExchange(asymmetricAuthenticationKeyset, z, bArr);
        }

        public static Command<byte[]> ephemeralExchange(AsymmetricAuthenticationKeyset asymmetricAuthenticationKeyset, boolean z) {
            return new AkeWithPrivacyEphemeralExchange(asymmetricAuthenticationKeyset, z);
        }
    }
}
