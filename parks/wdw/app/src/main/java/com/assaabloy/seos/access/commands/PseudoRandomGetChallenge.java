package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.auth.SymmetricAuthenticationKeyset;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class PseudoRandomGetChallenge extends GetChallenge {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$f = null;
    private static final int $$g = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static int d;
    private final SymmetricKeyPair authenticationCrypto;
    private final short counter;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$h(int r5, byte r6, byte r7) {
        /*
            int r7 = r7 * 2
            int r7 = 104 - r7
            byte[] r0 = com.assaabloy.seos.access.commands.PseudoRandomGetChallenge.$$f
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r5 = r5 * 4
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r5
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            int r6 = r6 + 1
            r3 = r0[r6]
        L28:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.PseudoRandomGetChallenge.$$h(int, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        a = 1;
        d = -2108220269;
    }

    PseudoRandomGetChallenge(SymmetricAuthenticationKeyset symmetricAuthenticationKeyset, short s, SelectionResult selectionResult) {
        super(symmetricAuthenticationKeyset);
        this.counter = s;
        this.authenticationCrypto = symmetricAuthenticationKeyset.authenticationKeys(selectionResult);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0640  */
    /* JADX WARN: Code duplicated, block: B:45:0x0646  */
    /* JADX WARN: Code duplicated, block: B:47:0x06f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x07d0 A[Catch: all -> 0x0813, TryCatch #1 {all -> 0x0813, blocks: (B:60:0x07c3, B:62:0x07d0, B:65:0x0816), top: B:110:0x07c3, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x08db  */
    /* JADX WARN: Code duplicated, block: B:76:0x08e6 A[Catch: Exception -> 0x08db, TRY_LEAVE, TryCatch #3 {Exception -> 0x08db, blocks: (B:54:0x070b, B:59:0x0718, B:67:0x0871, B:72:0x08de, B:74:0x08e4, B:75:0x08e5, B:76:0x08e6, B:83:0x095a, B:85:0x0a25, B:87:0x0a2b, B:88:0x0a2c, B:57:0x0712, B:77:0x090e, B:79:0x091b, B:82:0x0953, B:60:0x07c3, B:62:0x07d0, B:65:0x0816), top: B:114:0x0709, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x091b A[Catch: all -> 0x0950, TryCatch #0 {all -> 0x0950, blocks: (B:77:0x090e, B:79:0x091b, B:82:0x0953), top: B:108:0x090e, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0ae1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0ae2  */
    public static Object[] c(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        int i4;
        boolean zEquals;
        Object[] objArr3;
        int i5;
        Object objE;
        Object objE2;
        int i10;
        int i11;
        if (context == null) {
            a = (c + 53) % 128;
            Object[] objArr4 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int id = (int) Thread.currentThread().getId();
            int i12 = (-2107234304) + (((~((-805308426) | id)) | (~((~id) | (-77594981)))) * (-318)) + (((~(861289993 | id)) | (-938884974)) * (-318)) + (((~(id | (-861289994))) | 133576548) * 318);
            int i13 = ((((i12 * (-271)) - (~((~(i12 | i)) * (-272)))) - 1) - (~((~(((-1) ^ i12) | i12)) * (-272)))) - 1;
            int i14 = ~i;
            int i15 = i3 + i13 + (((i14 & i12) | (i12 ^ i14)) * 272);
            int i16 = i15 << 13;
            int i17 = (i15 | i16) & (~(i15 & i16));
            int i18 = i17 >>> 17;
            int i19 = ((~i17) & i18) | ((~i18) & i17);
            int i20 = i19 << 5;
            ((int[]) objArr4[3])[0] = ((~i19) & i20) | ((~i20) & i19);
            c = (a + 57) % 128;
            return objArr4;
        }
        try {
            int i21 = -Color.blue(0);
            int iMyPid = Process.myPid();
            int i22 = i21 * (-344);
            int i23 = (i22 ^ (-7912)) + ((i22 & (-7912)) << 1);
            int i24 = ~i21;
            int i25 = ((~((i24 ^ iMyPid) | (i24 & iMyPid))) | (~((i24 ^ (-24)) | (i24 & (-24))))) * 345;
            int i26 = ((i23 | i25) << 1) - (i25 ^ i23);
            int i27 = ~iMyPid;
            int i28 = ~((i27 & i24) | (i24 ^ i27));
            int i29 = ~(((-24) & i21) | ((-24) ^ i21));
            int i30 = (i26 - (~(((i28 & i29) | (i28 ^ i29)) * 345))) - 1;
            int i31 = ~i21;
            int i32 = (i31 & (-24)) | (i31 ^ (-24));
            int i33 = (~((i32 & iMyPid) | (i32 ^ iMyPid))) * 345;
            int i34 = (i30 ^ i33) + ((i33 & i30) << 1);
            int i35 = -(ViewConfiguration.getJumpTapTimeout() >> 16);
            int i36 = ((i35 | 23) << 1) - (i35 ^ 23);
            int i37 = -Color.blue(0);
            int i38 = (i37 * (-589)) - (-94560);
            int i39 = ~i;
            int i40 = ~(((-161) ^ i39) | ((-161) & i39));
            int i41 = ~((-161) | i37);
            int i42 = (i40 ^ i41) | (i41 & i40);
            int i43 = ~((i39 ^ i37) | (i39 & i37));
            int i44 = (i42 ^ i43) | (i42 & i43);
            int i45 = ~i37;
            int i46 = ~((i45 ^ 160) | (i45 & 160) | i);
            int i47 = -(-(((i46 & i44) | (i44 ^ i46)) * 590));
            int i48 = (i38 & i47) + (i47 | i38);
            int i49 = (~(((-161) ^ i39) | ((-161) & i39))) | (~((-161) | i37));
            int i50 = ~i;
            int i51 = ~((i50 ^ i37) | (i50 & i37));
            int i52 = ((i49 ^ i51) | (i49 & i51)) * (-1180);
            int i53 = (i48 ^ i52) + ((i52 & i48) << 1);
            int i54 = ~((~i37) | i50);
            int i55 = ~(i50 | 160);
            int i56 = -(-(((i54 & i55) | (i54 ^ i55)) * 590));
            int i57 = (i53 ^ i56) + ((i56 & i53) << 1);
            Object[] objArr5 = new Object[1];
            j("\u000f\u0013\u0000\u000f\t\n\uffde\uffc9\u000f\t\u0000\u000f\t\n\ufffe\uffc9\uffff\u0004\n\r\uffff\t￼", i34, true, i36, i57, objArr5);
            Class<?> cls = Class.forName((String) objArr5[0]);
            int i58 = -(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i59 = i58 * (-559);
            int i60 = (i59 & 10098) + (i59 | 10098);
            int i61 = ~startUptimeMillis;
            int i62 = i60 + ((~((i61 ^ i58) | (i61 & i58))) * (-560));
            int i63 = ((-19) ^ i58) | ((-19) & i58);
            int i64 = (i62 - (~(-(-((~((i63 ^ startUptimeMillis) | (i63 & startUptimeMillis))) * (-560)))))) - 1;
            int i65 = ~i58;
            int i66 = ~((i65 & 18) | (i65 ^ 18));
            int i67 = ~startUptimeMillis;
            int i68 = ~((i67 & 18) | (i67 ^ 18));
            int i69 = (i64 - (~(-(-(((i66 & i68) | (i66 ^ i68)) * 560))))) - 1;
            int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 2;
            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int iMyPid2 = Process.myPid();
            int i70 = iIndexOf * (-129);
            int i71 = (i70 ^ 21353) + ((i70 & 21353) << 1);
            int i72 = ~iMyPid2;
            int i73 = ((-164) ^ i72) | ((-164) & i72);
            int i74 = (~((i73 ^ iIndexOf) | (i73 & iIndexOf))) * 130;
            int i75 = ((i71 | i74) << 1) - (i71 ^ i74);
            int i76 = (~(((-164) ^ iIndexOf) | ((-164) & iIndexOf))) * (-260);
            int i77 = (i75 & i76) + (i75 | i76);
            int i78 = ~iIndexOf;
            int i79 = ~((i78 ^ 163) | (i78 & 163));
            int i80 = ~(iMyPid2 | ((-164) ^ iIndexOf) | ((-164) & iIndexOf));
            int i81 = ((i80 & i79) | (i79 ^ i80)) * 130;
            int i82 = ((i77 | i81) << 1) - (i81 ^ i77);
            Object[] objArr6 = new Object[1];
            j("\ufffe\u0000\b\uffff\u0007￢\u0007\b\u0002\r\ufffa￼\u0002\u0005\t\tￚ\r", i69, true, iCombineMeasuredStates, i82, objArr6);
            Object objInvoke = cls.getMethod((String) objArr6[0], null).invoke(context, null);
            int i83 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 33;
            int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
            int i84 = (tapTimeout ^ 20) + ((tapTimeout & 20) << 1);
            int i85 = -TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
            int i86 = (int) Runtime.getRuntime().totalMemory();
            int i87 = i85 * (-183);
            int i88 = (i87 & 29230) + (i87 | 29230);
            int i89 = ~i85;
            int i90 = ~((i89 & 158) | (i89 ^ 158));
            int i91 = ~i86;
            int i92 = ~((i91 & 158) | (i91 ^ 158));
            int i93 = ((i90 & i92) | (i90 ^ i92)) * 184;
            int i94 = (i88 ^ i93) + ((i93 & i88) << 1);
            int i95 = -(-(((~(((-159) & i85) | ((-159) ^ i85))) | i86) * (-184)));
            int i96 = (i94 ^ i95) + ((i95 & i94) << 1);
            int i97 = ~i85;
            int i98 = ~i86;
            int i99 = (~((i97 & i98) | (i97 ^ i98))) * 184;
            int i100 = (i96 & i99) + (i99 | i96);
            Object[] objArr7 = new Object[1];
            j("\uffdeￋ\n\rￋ\u0011\u000b\u0002\u0011\u000b\f\u0000ￋ\u0001\u0006\f\u000f\u0001\u000b\ufffe\f\u0003\u000b￦\u000b\f\u0006\u0011\ufffe\u0000\u0006\t\r\r", i83, true, i84, i100, objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            int i101 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
            int i102 = (i101 * 69) - 268;
            int i103 = ~i101;
            int i104 = (i103 ^ (-5)) | (i103 & (-5));
            int i105 = -(-(((~((i104 & i39) | (i104 ^ i39))) | (~((i101 ^ 4) | (i101 & 4))) | (~((i ^ 4) | (i & 4)))) * (-68)));
            int i106 = ((i102 | i105) << 1) - (i102 ^ i105);
            int i107 = ~i101;
            int i108 = (i107 & i50) | (i107 ^ i50);
            int i109 = -(-((~((i108 & 4) | (i108 ^ 4))) * (-68)));
            int i110 = (i106 & i109) + (i109 | i106);
            int i111 = ~(((-5) & i50) | ((-5) ^ i50));
            Object[] objArr8 = new Object[1];
            j("�\n\ufffe\ufff8\u0003", (i110 - (~(-(-(((i111 & i103) | (i103 ^ i111)) * 68))))) - 1, true, '1' - AndroidCharacter.getMirror('0'), View.getDefaultSize(0, 0) + 164, objArr8);
            if ((cls2.getField((String) objArr8[0]).getInt(objInvoke) & 2) != 0) {
                objArr = new Object[]{new int[]{i}, new int[]{(i & (-2)) | (i50 & 1)}, null, new int[]{i ^ (i << 5)}};
                int i112 = 284449206 + (((~((-446528320) | i)) | 276826917 | (~(450886527 | i50))) * 886) + (((~(446528319 | i50)) | 281185125) * (-1772)) + ((~(i50 | 281185125)) * 886);
                int i113 = -(-((i112 & 16) + (i112 | 16)));
                int i114 = (i3 & i113) + (i113 | i3);
                int i115 = i114 << 13;
                int i116 = (i115 & (~i114)) | ((~i115) & i114);
                int i117 = i116 >>> 17;
                int i118 = (i116 | i117) & (~(i116 & i117));
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int priority = Thread.currentThread().getPriority();
                int i119 = ~priority;
                int i120 = 1152422148 + ((1038598079 | priority) * (-676)) + (((~(1028111806 | i119)) | (-1038598080)) * 676) + (((~(priority | (-10486274))) | (~(i119 | 300398361)) | 738199718) * 676);
                int i121 = ((((i120 * (-559)) - (~(i3 * 561))) - 1) - (~(-(-((~(i39 | i120)) * (-560)))))) - 1;
                int i122 = ~i3;
                int i123 = -(-((~((i122 & i120) | (i122 ^ i120) | i)) * (-560)));
                int i124 = ((i121 | i123) << 1) - (i121 ^ i123);
                int i125 = -(-(((~((~i120) | i3)) | (~((i50 ^ i3) | (i50 & i3)))) * 560));
                int i126 = (i124 & i125) + (i125 | i124);
                int i127 = i126 << 13;
                int i128 = (i127 | i126) & (~(i126 & i127));
                int i129 = i128 >>> 17;
                int i130 = ((~i128) & i129) | ((~i129) & i128);
                int i131 = i130 << 5;
                ((int[]) objArr[3])[0] = (i130 | i131) & (~(i130 & i131));
                int i132 = a;
                c = (((i132 | 109) << 1) - (i132 ^ 109)) % 128;
            }
            if (((int[]) objArr[1])[0] != i) {
                int i133 = (~((-337675285) | i50)) * 130;
                int i134 = ((1506992882 | i133) << 1) - (i133 ^ 1506992882);
                int i135 = (((i134 ^ (-1896227920)) + (((-1896227920) & i134) << 1)) - (~(((~((-337675285) | i)) | 173088906) * 130))) - 1;
                int iMyUid = Process.myUid();
                int i136 = ~((145484371 & iMyUid) | (145484371 ^ iMyUid));
                int i137 = ~iMyUid;
                int i138 = ~(((-1463696115) & i137) | (i137 ^ (-1463696115)));
                int i139 = (i136 & i138) | (i136 ^ i138);
                int i140 = ~iMyUid;
                int i141 = (-16753868) - (~((i139 | (~((i140 & (-145484372)) | (i140 ^ (-145484372))))) * (-516)));
                int i142 = ~((iMyUid & 1606417139) | (1606417139 ^ iMyUid));
                int i143 = ~((1463696114 & i137) | (1463696114 ^ i137) | (-145484372));
                int i144 = (i141 - (~(-(-(((i142 & i143) | (i142 ^ i143)) * 516))))) - 1;
                int i145 = ~((i137 ^ (-145484372)) | (i137 & (-145484372)));
                if (i135 <= i144 + (((i145 & 142721025) | (142721025 ^ i145)) * 516)) {
                    throw null;
                }
                int i146 = a;
                c = (((i146 | 77) << 1) - (i146 ^ 77)) % 128;
                return objArr;
            }
            try {
                Object objE3 = e.e(1423865670);
                if (objE3 == null) {
                    int defaultSize = 1796 - View.getDefaultSize(0, 0);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 20;
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b = (byte) ($$b & 3);
                    byte b2 = (byte) (b - 1);
                    Object[] objArr9 = new Object[1];
                    k(b, b2, b2, objArr9);
                    objE3 = e.a(defaultSize, edgeSlop, threadPriority, -222671265, false, (String) objArr9[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE3).invoke(null, null);
                Object objE4 = e.e(-1759989526);
                if (objE4 == null) {
                    int i147 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1797;
                    int keyRepeatDelay = 20 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    Object[] objArr10 = new Object[1];
                    k(b3, b4, b4, objArr10);
                    objE4 = e.a(i147, keyRepeatDelay, cNormalizeMetaState, 830245363, false, (String) objArr10[0], null);
                }
                if (!set.contains(((Field) objE4).get(null))) {
                    int i148 = a + 97;
                    c = i148 % 128;
                    if (i148 % 2 != 0) {
                        Object objE5 = e.e(-1758142484);
                        if (objE5 == null) {
                            int scrollDefaultDelay = 1796 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            int size = 20 - View.MeasureSpec.getSize(0);
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                            byte b5 = (byte) 2;
                            byte b10 = (byte) (b5 - 2);
                            Object[] objArr11 = new Object[1];
                            k(b5, b10, b10, objArr11);
                            objE5 = e.a(scrollDefaultDelay, size, cIndexOf, 827385589, false, (String) objArr11[0], null);
                        }
                        boolean zContains = set.contains(((Field) objE5).get(null));
                        int i149 = 25 / 0;
                        if (zContains) {
                            if (Build.VERSION.SDK_INT == 30) {
                                a = (c + 27) % 128;
                                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                                int id2 = (int) Thread.currentThread().getId();
                                int i150 = ((~((~id2) | (-33794187))) * 130) + 1965279344 + (((~(id2 | (-33794187))) | 287068176) * 130);
                                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                                int i151 = i150 * 284;
                                int i152 = i3 * (-282);
                                int i153 = ((i151 | i152) << 1) - (i151 ^ i152);
                                int i154 = ~i150;
                                int i155 = ~((i154 & i3) | (i154 ^ i3));
                                int i156 = ~i150;
                                int i157 = ~((i156 ^ startElapsedRealtime) | (i156 & startElapsedRealtime));
                                int i158 = (i153 - (~(-(-(((i155 & i157) | (i155 ^ i157)) * (-283)))))) - 1;
                                int i159 = ~i3;
                                int i160 = i158 + ((~(i150 | i159)) * 283);
                                int i161 = i159 | i156;
                                int i162 = (i160 - (~(-(-((~((startElapsedRealtime & i161) | (i161 ^ startElapsedRealtime))) * 283))))) - 1;
                                int i163 = i162 << 13;
                                int i164 = (i163 & (~i162)) | ((~i163) & i162);
                                int i165 = i164 >>> 17;
                                int i166 = ((~i164) & i165) | ((~i165) & i164);
                                int i167 = i166 << 5;
                                ((int[]) objArr2[3])[0] = (i166 | i167) & (~(i166 & i167));
                                int i168 = a;
                                i4 = (i168 & 83) + (i168 | 83);
                                c = i4 % 128;
                                if (i4 % 2 == 0) {
                                    return objArr2;
                                }
                                throw null;
                            }
                        }
                    } else {
                        Object objE6 = e.e(-1758142484);
                        if (objE6 == null) {
                            int iNormalizeMetaState = 1796 - KeyEvent.normalizeMetaState(0);
                            int i169 = (ViewConfiguration.getGlobalActionKeyTimeout() > r8 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r8 ? 0 : -1)) + 19;
                            char c2 = (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1);
                            byte b11 = (byte) 2;
                            byte b12 = (byte) (b11 - 2);
                            Object[] objArr12 = new Object[1];
                            k(b11, b12, b12, objArr12);
                            objE6 = e.a(iNormalizeMetaState, i169, c2, 827385589, false, (String) objArr12[0], null);
                        }
                        if (set.contains(((Field) objE6).get(null))) {
                            if (Build.VERSION.SDK_INT == 30) {
                                a = (c + 27) % 128;
                                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                                int id3 = (int) Thread.currentThread().getId();
                                int i1510 = ((~((~id3) | (-33794187))) * 130) + 1965279344 + (((~(id3 | (-33794187))) | 287068176) * 130);
                                int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                                int i1511 = i1510 * 284;
                                int i1512 = i3 * (-282);
                                int i1513 = ((i1511 | i1512) << 1) - (i1511 ^ i1512);
                                int i1514 = ~i1510;
                                int i1515 = ~((i1514 & i3) | (i1514 ^ i3));
                                int i1516 = ~i1510;
                                int i1517 = ~((i1516 ^ startElapsedRealtime2) | (i1516 & startElapsedRealtime2));
                                int i1518 = (i1513 - (~(-(-(((i1515 & i1517) | (i1515 ^ i1517)) * (-283)))))) - 1;
                                int i1519 = ~i3;
                                int i1610 = i1518 + ((~(i1510 | i1519)) * 283);
                                int i1611 = i1519 | i1516;
                                int i1612 = (i1610 - (~(-(-((~((startElapsedRealtime2 & i1611) | (i1611 ^ startElapsedRealtime2))) * 283))))) - 1;
                                int i1613 = i1612 << 13;
                                int i1614 = (i1613 & (~i1612)) | ((~i1613) & i1612);
                                int i1615 = i1614 >>> 17;
                                int i1616 = ((~i1614) & i1615) | ((~i1615) & i1614);
                                int i1617 = i1616 << 5;
                                ((int[]) objArr2[3])[0] = (i1616 | i1617) & (~(i1616 & i1617));
                                int i1618 = a;
                                i4 = (i1618 & 83) + (i1618 | 83);
                                c = i4 % 128;
                                if (i4 % 2 == 0) {
                                    return objArr2;
                                }
                                throw null;
                            }
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    a = (c + 27) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int id4 = (int) Thread.currentThread().getId();
                    int i15110 = ((~((~id4) | (-33794187))) * 130) + 1965279344 + (((~(id4 | (-33794187))) | 287068176) * 130);
                    int startElapsedRealtime3 = (int) Process.getStartElapsedRealtime();
                    int i15111 = i15110 * 284;
                    int i15112 = i3 * (-282);
                    int i15113 = ((i15111 | i15112) << 1) - (i15111 ^ i15112);
                    int i15114 = ~i15110;
                    int i15115 = ~((i15114 & i3) | (i15114 ^ i3));
                    int i15116 = ~i15110;
                    int i15117 = ~((i15116 ^ startElapsedRealtime3) | (i15116 & startElapsedRealtime3));
                    int i15118 = (i15113 - (~(-(-(((i15115 & i15117) | (i15115 ^ i15117)) * (-283)))))) - 1;
                    int i15119 = ~i3;
                    int i1619 = i15118 + ((~(i15110 | i15119)) * 283);
                    int i16110 = i15119 | i15116;
                    int i16111 = (i1619 - (~(-(-((~((startElapsedRealtime3 & i16110) | (i16110 ^ startElapsedRealtime3))) * 283))))) - 1;
                    int i16112 = i16111 << 13;
                    int i16113 = (i16112 & (~i16111)) | ((~i16112) & i16111);
                    int i16114 = i16113 >>> 17;
                    int i16115 = ((~i16113) & i16114) | ((~i16114) & i16113);
                    int i16116 = i16115 << 5;
                    ((int[]) objArr2[3])[0] = (i16115 | i16116) & (~(i16115 & i16116));
                    int i16117 = a;
                    i4 = (i16117 & 83) + (i16117 | 83);
                    c = i4 % 128;
                    if (i4 % 2 == 0) {
                        return objArr2;
                    }
                    throw null;
                }
                if ((i2 & 32) == 0) {
                    int i170 = c + 27;
                    a = i170 % 128;
                    try {
                        if (i170 % 2 == 0) {
                            if (Build.VERSION.SDK_INT > 97) {
                                int iIndexOf2 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 29;
                                int i171 = -ExpandableListView.getPackedPositionGroup(r8);
                                int i172 = (i171 * (-1939)) + 13594;
                                int i173 = ~((-15) | i171);
                                int i174 = ~((i39 ^ 14) | (i39 & 14));
                                int i175 = -(-(((i173 & i174) | (i173 ^ i174)) * (-970)));
                                int i176 = (i172 ^ i175) + ((i172 & i175) << 1);
                                int i177 = ~i171;
                                int i178 = (~(i177 | 14)) * 1940;
                                int i179 = ((i176 | i178) << 1) - (i178 ^ i176);
                                int i180 = ~(i177 | (-15));
                                int i181 = ~((i50 ^ 14) | (i50 & 14));
                                int i182 = ((i180 & i181) | (i180 ^ i181)) * 970;
                                int i183 = (i179 ^ i182) + ((i182 & i179) << 1);
                                int i184 = -(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                int i185 = i184 * (-433);
                                int i186 = (i185 ^ (-33048)) + ((i185 & (-33048)) << 1);
                                int i187 = ~i184;
                                int i188 = ~elapsedCpuTime;
                                int i189 = ~((i188 & i187) | (i187 ^ i188));
                                int i190 = ~(((-154) ^ elapsedCpuTime) | ((-154) & elapsedCpuTime));
                                int i191 = ((i189 ^ i190) | (i189 & i190)) * 217;
                                int i192 = (i186 & i191) + (i191 | i186) + (((~((i187 & (-154)) | (i187 ^ (-154)))) | (~((~i184) | elapsedCpuTime))) * 217);
                                int i193 = ~elapsedCpuTime;
                                int i194 = ~((i193 & (-154)) | ((-154) ^ i193));
                                int i195 = -(-(((i184 & i194) | (i184 ^ i194)) * 217));
                                int i196 = (i192 ^ i195) + ((i195 & i192) << 1);
                                Object[] objArr13 = new Object[1];
                                j("ￏ\u0006\u0007\u0004\u0017\t\t\u0003\u0004\u000e\u0007\uffd0\u0014\u0005\uffd1\u0007\u0016\u0005\uffd1\u000b\u0010\u000b\u0016\uffd1\u000e\u000e\r\u0006", iIndexOf2, false, i183, i196, objArr13);
                                try {
                                    Object[] objArr14 = {(String) objArr13[0]};
                                    objE2 = e.e(773850162);
                                    if (objE2 == null) {
                                        int i197 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2099;
                                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                                        char cIndexOf2 = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 60986);
                                        byte b13 = (byte) ($$b & 3);
                                        byte b14 = (byte) (b13 - 1);
                                        Object[] objArr15 = new Object[1];
                                        k(b13, b14, b14, objArr15);
                                        objE2 = e.a(i197, iLastIndexOf, cIndexOf2, -2008793813, false, (String) objArr15[0], new Class[]{String.class});
                                    }
                                    long jLongValue = ((Long) ((Method) objE2).invoke(null, objArr14)).longValue();
                                    long j = 229317072;
                                    long j2 = (((long) 55) * j) + (((long) (-107)) * jLongValue);
                                    long j3 = -1;
                                    long j4 = j ^ j3;
                                    long j5 = (j4 | jLongValue) ^ j3;
                                    long j10 = i;
                                    long j11 = j10 ^ j3;
                                    long j12 = 54;
                                    long j13 = (j4 | j10) ^ j3;
                                    long j14 = ((jLongValue ^ j3) | j) ^ j3;
                                    long j15 = j2 + (((long) (-108)) * (j5 | ((j11 | jLongValue) ^ j3))) + ((j13 | j14 | ((j11 | j) ^ j3)) * j12) + (j12 * (j10 | j14)) + ((long) 679217376);
                                    int i198 = (int) (j15 >> 32);
                                    int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                                    int i199 = (-709777150) + (((~((-828266204) | startUptimeMillis2)) | 286523408 | (~(608960207 | startUptimeMillis2))) * (-754));
                                    int i200 = ~((-286523409) | startUptimeMillis2);
                                    int i201 = ~startUptimeMillis2;
                                    i10 = i198 & (i199 + ((i200 | (~(895483615 | i201))) * (-754)) + ((i201 | (-828266204)) * 754));
                                    i11 = ((int) j15) & (947379749 + ((i | (-1476394879)) * 988) + (((~((-1473924381) | i50)) | 34227472) * (-1976)) + (((-1476394879) | (~((-36697971) | i)) | (~(36697970 | i50))) * 988));
                                    if (((i10 & i11) | (i10 ^ i11)) == 1) {
                                        a = (c + 65) % 128;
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
                                Object[] objArr16 = new Object[1];
                                j("\uffff\u0002\u0001ￋ\f\u000f\u0002\t\uffff\ufffe\u0004\u0004\u0012", ExpandableListView.getPackedPositionChild(r8) + 14, true, 6 - Gravity.getAbsoluteGravity(0, 0), 157 - (~(-(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))), objArr16);
                                try {
                                    Object[] objArr17 = {(String) objArr16[0]};
                                    objE = e.e(-1308941490);
                                    if (objE == null) {
                                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 976;
                                        int iIndexOf3 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                        char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 8785);
                                        byte b15 = (byte) 0;
                                        byte b16 = b15;
                                        Object[] objArr18 = new Object[1];
                                        k(b15, b16, b16, objArr18);
                                        objE = e.a(scrollBarSize, iIndexOf3, c3, 396302935, false, (String) objArr18[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE).invoke(null, objArr17);
                                    int longPressTimeout = ViewConfiguration.getLongPressTimeout() >> 16;
                                    int i202 = longPressTimeout * (-813);
                                    int i203 = ((i202 | 408) << 1) - (i202 ^ 408);
                                    int i204 = (longPressTimeout ^ i) | (longPressTimeout & i);
                                    int i205 = ((~(((-2) ^ longPressTimeout) | ((-2) & longPressTimeout))) | (~i204)) * (-814);
                                    int i206 = ((i203 | i205) << 1) - (i203 ^ i205);
                                    int i207 = ~(((-2) & i39) | ((-2) ^ i39));
                                    int i208 = ~longPressTimeout;
                                    int i209 = i207 | (~(i208 | 1));
                                    int i210 = ~i204;
                                    int i211 = ((i209 & i210) | (i209 ^ i210)) * 407;
                                    int i212 = ((i206 | i211) << 1) - (i211 ^ i206);
                                    int i213 = ~longPressTimeout;
                                    int i214 = ~((i213 & 1) | (i213 ^ 1));
                                    int i215 = ~(i208 | i);
                                    int i216 = (i214 & i215) | (i214 ^ i215);
                                    int i217 = ~((i ^ 1) | (i & 1));
                                    int i218 = ((i216 & i217) | (i216 ^ i217)) * 407;
                                    int i219 = (i212 & i218) + (i218 | i212);
                                    int i220 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                    int i221 = (i220 ^ 1) + ((i220 & 1) << 1);
                                    int iIndexOf4 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                    int iMyTid = Process.myTid();
                                    int i222 = 1057 - (~(iIndexOf4 * 530));
                                    int i223 = (i222 & 57770) + (i222 | 57770);
                                    int i224 = ~iMyTid;
                                    int i225 = ~((i224 & iIndexOf4) | (i224 ^ iIndexOf4));
                                    int i226 = ~((iIndexOf4 ^ 109) | (iIndexOf4 & 109));
                                    int i227 = (i223 - (~(((i225 & i226) | (i225 ^ i226)) * 529))) - 1;
                                    int i228 = ~((iIndexOf4 & iMyTid) | (iIndexOf4 ^ iMyTid));
                                    int i229 = -(-(((i228 & (-110)) | ((-110) ^ i228)) * 529));
                                    int i230 = ((i227 | i229) << 1) - (i229 ^ i227);
                                    Object[] objArr19 = new Object[1];
                                    j("\u0000", i219, true, i221, i230, objArr19);
                                    zEquals = objInvoke2.equals((String) objArr19[0]);
                                    int i231 = c;
                                    a = ((i231 & 113) + (i231 | 113)) % 128;
                                } catch (Throwable th3) {
                                    Throwable cause2 = th3.getCause();
                                    if (cause2 != null) {
                                        throw cause2;
                                    }
                                    throw th3;
                                }
                            }
                            if (zEquals) {
                                a = (c + 67) % 128;
                                objArr3 = new Object[]{new int[]{i}, new int[]{(~(i & 10)) & (i | 10)}, null, new int[1]};
                                int iNextInt = new Random().nextInt();
                                int i232 = ((((~((-353514656) | iNextInt)) | 56616602) * 262) - 888955314) + (((~((~iNextInt) | (-353514656))) | 56616602) * 262) + 16;
                                int i233 = (i232 * (-380)) + (i3 * 382);
                                int i234 = (i3 ^ i) | (i3 & i);
                                int i235 = ~i232;
                                int i236 = -(-(((i234 & i235) | (i234 ^ i235)) * (-381)));
                                int i237 = ((i233 | i236) << 1) - (i233 ^ i236);
                                int i238 = ~i3;
                                int i239 = ~((i238 & i235) | (i235 ^ i238));
                                int i240 = ~((i39 ^ i3) | (i39 & i3));
                                int i241 = (i239 & i240) | (i239 ^ i240);
                                int i242 = ~(i232 | i3);
                                int i243 = i237 + (((i241 & i242) | (i241 ^ i242)) * 381) + ((~((~i232) | i3)) * 381);
                                int i244 = (i243 << 13) ^ i243;
                                int i245 = i244 >>> 17;
                                int i246 = ((~i244) & i245) | ((~i245) & i244);
                                int i247 = i246 << 5;
                                ((int[]) objArr3[3])[0] = ((~i246) & i247) | ((~i247) & i246);
                                i5 = a + 81;
                                c = i5 % 128;
                                if (i5 % 2 == 0) {
                                    return objArr3;
                                }
                                throw null;
                            }
                        } else {
                            if (Build.VERSION.SDK_INT > 33) {
                                int iIndexOf5 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 29;
                                int i1710 = -ExpandableListView.getPackedPositionGroup(r8);
                                int i1711 = (i1710 * (-1939)) + 13594;
                                int i1712 = ~((-15) | i1710);
                                int i1713 = ~((i39 ^ 14) | (i39 & 14));
                                int i1714 = -(-(((i1712 & i1713) | (i1712 ^ i1713)) * (-970)));
                                int i1715 = (i1711 ^ i1714) + ((i1711 & i1714) << 1);
                                int i1716 = ~i1710;
                                int i1717 = (~(i1716 | 14)) * 1940;
                                int i1718 = ((i1715 | i1717) << 1) - (i1717 ^ i1715);
                                int i1810 = ~(i1716 | (-15));
                                int i1811 = ~((i50 ^ 14) | (i50 & 14));
                                int i1812 = ((i1810 & i1811) | (i1810 ^ i1811)) * 970;
                                int i1813 = (i1718 ^ i1812) + ((i1812 & i1718) << 1);
                                int i1814 = -(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
                                int i1815 = i1814 * (-433);
                                int i1816 = (i1815 ^ (-33048)) + ((i1815 & (-33048)) << 1);
                                int i1817 = ~i1814;
                                int i1818 = ~elapsedCpuTime2;
                                int i1819 = ~((i1818 & i1817) | (i1817 ^ i1818));
                                int i1910 = ~(((-154) ^ elapsedCpuTime2) | ((-154) & elapsedCpuTime2));
                                int i1911 = ((i1819 ^ i1910) | (i1819 & i1910)) * 217;
                                int i1912 = (i1816 & i1911) + (i1911 | i1816) + (((~((i1817 & (-154)) | (i1817 ^ (-154)))) | (~((~i1814) | elapsedCpuTime2))) * 217);
                                int i1913 = ~elapsedCpuTime2;
                                int i1914 = ~((i1913 & (-154)) | ((-154) ^ i1913));
                                int i1915 = -(-(((i1814 & i1914) | (i1814 ^ i1914)) * 217));
                                int i1916 = (i1912 ^ i1915) + ((i1915 & i1912) << 1);
                                Object[] objArr110 = new Object[1];
                                j("ￏ\u0006\u0007\u0004\u0017\t\t\u0003\u0004\u000e\u0007\uffd0\u0014\u0005\uffd1\u0007\u0016\u0005\uffd1\u000b\u0010\u000b\u0016\uffd1\u000e\u000e\r\u0006", iIndexOf5, false, i1813, i1916, objArr110);
                                Object[] objArr111 = {(String) objArr110[0]};
                                objE2 = e.e(773850162);
                                if (objE2 == null) {
                                    int i1917 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2099;
                                    int iLastIndexOf2 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                                    char cIndexOf3 = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 60986);
                                    byte b17 = (byte) ($$b & 3);
                                    byte b18 = (byte) (b17 - 1);
                                    Object[] objArr112 = new Object[1];
                                    k(b17, b18, b18, objArr112);
                                    objE2 = e.a(i1917, iLastIndexOf2, cIndexOf3, -2008793813, false, (String) objArr112[0], new Class[]{String.class});
                                }
                                long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr111)).longValue();
                                long j16 = 229317072;
                                long j17 = (((long) 55) * j16) + (((long) (-107)) * jLongValue2);
                                long j18 = -1;
                                long j19 = j16 ^ j18;
                                long j20 = (j19 | jLongValue2) ^ j18;
                                long j110 = i;
                                long j111 = j110 ^ j18;
                                long j112 = 54;
                                long j113 = (j19 | j110) ^ j18;
                                long j114 = ((jLongValue2 ^ j18) | j16) ^ j18;
                                long j115 = j17 + (((long) (-108)) * (j20 | ((j111 | jLongValue2) ^ j18))) + ((j113 | j114 | ((j111 | j16) ^ j18)) * j112) + (j112 * (j110 | j114)) + ((long) 679217376);
                                int i1918 = (int) (j115 >> 32);
                                int startUptimeMillis3 = (int) Process.getStartUptimeMillis();
                                int i1919 = (-709777150) + (((~((-828266204) | startUptimeMillis3)) | 286523408 | (~(608960207 | startUptimeMillis3))) * (-754));
                                int i2010 = ~((-286523409) | startUptimeMillis3);
                                int i2011 = ~startUptimeMillis3;
                                i10 = i1918 & (i1919 + ((i2010 | (~(895483615 | i2011))) * (-754)) + ((i2011 | (-828266204)) * 754));
                                i11 = ((int) j115) & (947379749 + ((i | (-1476394879)) * 988) + (((~((-1473924381) | i50)) | 34227472) * (-1976)) + (((-1476394879) | (~((-36697971) | i)) | (~(36697970 | i50))) * 988));
                                if (((i10 & i11) | (i10 ^ i11)) == 1) {
                                    a = (c + 65) % 128;
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else {
                                Object[] objArr113 = new Object[1];
                                j("\uffff\u0002\u0001ￋ\f\u000f\u0002\t\uffff\ufffe\u0004\u0004\u0012", ExpandableListView.getPackedPositionChild(r8) + 14, true, 6 - Gravity.getAbsoluteGravity(0, 0), 157 - (~(-(TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))), objArr113);
                                Object[] objArr114 = {(String) objArr113[0]};
                                objE = e.e(-1308941490);
                                if (objE == null) {
                                    int scrollBarSize2 = (ViewConfiguration.getScrollBarSize() >> 8) + 976;
                                    int iIndexOf6 = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                                    char c4 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > r8 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r8 ? 0 : -1)) + 8785);
                                    byte b19 = (byte) 0;
                                    byte b110 = b19;
                                    Object[] objArr115 = new Object[1];
                                    k(b19, b110, b110, objArr115);
                                    objE = e.a(scrollBarSize2, iIndexOf6, c4, 396302935, false, (String) objArr115[0], new Class[]{String.class});
                                }
                                Object objInvoke3 = ((Method) objE).invoke(null, objArr114);
                                int longPressTimeout2 = ViewConfiguration.getLongPressTimeout() >> 16;
                                int i2012 = longPressTimeout2 * (-813);
                                int i2013 = ((i2012 | 408) << 1) - (i2012 ^ 408);
                                int i2014 = (longPressTimeout2 ^ i) | (longPressTimeout2 & i);
                                int i2015 = ((~(((-2) ^ longPressTimeout2) | ((-2) & longPressTimeout2))) | (~i2014)) * (-814);
                                int i2016 = ((i2013 | i2015) << 1) - (i2013 ^ i2015);
                                int i2017 = ~(((-2) & i39) | ((-2) ^ i39));
                                int i2018 = ~longPressTimeout2;
                                int i2019 = i2017 | (~(i2018 | 1));
                                int i2110 = ~i2014;
                                int i2111 = ((i2019 & i2110) | (i2019 ^ i2110)) * 407;
                                int i2112 = ((i2016 | i2111) << 1) - (i2111 ^ i2016);
                                int i2113 = ~longPressTimeout2;
                                int i2114 = ~((i2113 & 1) | (i2113 ^ 1));
                                int i2115 = ~(i2018 | i);
                                int i2116 = (i2114 & i2115) | (i2114 ^ i2115);
                                int i2117 = ~((i ^ 1) | (i & 1));
                                int i2118 = ((i2116 & i2117) | (i2116 ^ i2117)) * 407;
                                int i2119 = (i2112 & i2118) + (i2118 | i2112);
                                int i2210 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                int i2211 = (i2210 ^ 1) + ((i2210 & 1) << 1);
                                int iIndexOf7 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                                int iMyTid2 = Process.myTid();
                                int i2212 = 1057 - (~(iIndexOf7 * 530));
                                int i2213 = (i2212 & 57770) + (i2212 | 57770);
                                int i2214 = ~iMyTid2;
                                int i2215 = ~((i2214 & iIndexOf7) | (i2214 ^ iIndexOf7));
                                int i2216 = ~((iIndexOf7 ^ 109) | (iIndexOf7 & 109));
                                int i2217 = (i2213 - (~(((i2215 & i2216) | (i2215 ^ i2216)) * 529))) - 1;
                                int i2218 = ~((iIndexOf7 & iMyTid2) | (iIndexOf7 ^ iMyTid2));
                                int i2219 = -(-(((i2218 & (-110)) | ((-110) ^ i2218)) * 529));
                                int i2310 = ((i2217 | i2219) << 1) - (i2219 ^ i2217);
                                Object[] objArr116 = new Object[1];
                                j("\u0000", i2119, true, i2211, i2310, objArr116);
                                zEquals = objInvoke3.equals((String) objArr116[0]);
                                int i2311 = c;
                                a = ((i2311 & 113) + (i2311 | 113)) % 128;
                            }
                            if (zEquals) {
                                a = (c + 67) % 128;
                                objArr3 = new Object[]{new int[]{i}, new int[]{(~(i & 10)) & (i | 10)}, null, new int[1]};
                                int iNextInt2 = new Random().nextInt();
                                int i2312 = ((((~((-353514656) | iNextInt2)) | 56616602) * 262) - 888955314) + (((~((~iNextInt2) | (-353514656))) | 56616602) * 262) + 16;
                                int i2313 = (i2312 * (-380)) + (i3 * 382);
                                int i2314 = (i3 ^ i) | (i3 & i);
                                int i2315 = ~i2312;
                                int i2316 = -(-(((i2314 & i2315) | (i2314 ^ i2315)) * (-381)));
                                int i2317 = ((i2313 | i2316) << 1) - (i2313 ^ i2316);
                                int i2318 = ~i3;
                                int i2319 = ~((i2318 & i2315) | (i2315 ^ i2318));
                                int i248 = ~((i39 ^ i3) | (i39 & i3));
                                int i249 = (i2319 & i248) | (i2319 ^ i248);
                                int i2410 = ~(i2312 | i3);
                                int i2411 = i2317 + (((i249 & i2410) | (i249 ^ i2410)) * 381) + ((~((~i2312) | i3)) * 381);
                                int i2412 = (i2411 << 13) ^ i2411;
                                int i2413 = i2412 >>> 17;
                                int i2414 = ((~i2412) & i2413) | ((~i2413) & i2412);
                                int i2415 = i2414 << 5;
                                ((int[]) objArr3[3])[0] = ((~i2414) & i2415) | ((~i2415) & i2414);
                                i5 = a + 81;
                                c = i5 % 128;
                                if (i5 % 2 == 0) {
                                    return objArr3;
                                }
                                throw null;
                            }
                        }
                    } catch (Exception unused) {
                        zEquals = false;
                    }
                }
                Object[] objArr20 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int i250 = ((~(939011055 | i50)) * 130) + 86347632 + (((~(939011055 | i)) | 51912970) * 130);
                int id5 = (int) Thread.currentThread().getId();
                int i251 = i250 * 407;
                int i252 = ~i250;
                int i253 = ~((i252 & id5) | (i252 ^ id5));
                int i254 = ~id5;
                int i255 = ~(i254 | i250);
                int i256 = -(-(((i253 & i255) | (i253 ^ i255)) * (-406)));
                int i257 = ((i251 | i256) << 1) - (i251 ^ i256);
                int i258 = ~i250;
                int i259 = -(-((~((i258 & i254) | (i258 ^ i254))) * (-406)));
                int i260 = (i257 & i259) + (i259 | i257);
                int i261 = ~(((-1) ^ id5) | id5);
                int i262 = ~id5;
                int i263 = ~((i250 & i262) | (i262 ^ i250));
                int i264 = -(-(((i263 & i261) | (i261 ^ i263)) * 406));
                int i265 = ((i260 | i264) << 1) - (i264 ^ i260);
                int i266 = i265 * 615;
                int i267 = i3 * (-613);
                int i268 = (i266 & i267) + (i266 | i267);
                int i269 = ~i265;
                int i270 = (i269 ^ i3) | (i269 & i3);
                int i271 = ~i270;
                int i272 = (i & i271) | (i ^ i271);
                int i273 = ~i3;
                int i274 = ~(i273 | i265);
                int i275 = -(-(((i272 & i274) | (i272 ^ i274)) * 614));
                int i276 = (i268 ^ i275) + ((i268 & i275) << 1);
                int i277 = ~((i269 & i50) | (i269 ^ i50));
                int i278 = ~i270;
                int i279 = (i277 & i278) | (i277 ^ i278);
                int i280 = ~((i39 ^ i3) | (i39 & i3));
                int i281 = -(-(((i279 & i280) | (i279 ^ i280)) * (-1228)));
                int i282 = ((i276 | i281) << 1) - (i281 ^ i276);
                int i283 = (~i265) | i273;
                int i284 = ~((i283 & i50) | (i283 ^ i50));
                int i285 = ~(i3 | (i265 & i50) | (i50 ^ i265));
                int i286 = ((i284 & i285) | (i284 ^ i285)) * 614;
                int i287 = ((i282 | i286) << 1) - (i286 ^ i282);
                int i288 = i287 << 13;
                int i289 = (i288 | i287) & (~(i287 & i288));
                int i290 = i289 ^ (i289 >>> 17);
                ((int[]) objArr20[3])[0] = i290 ^ (i290 << 5);
                return objArr20;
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

    static void init$0() {
        $$a = new byte[]{32, 60, 4, SeosApduFactory.INS_FS_OPS};
        $$b = 181;
    }

    static void init$1() {
        $$f = new byte[]{22, 69, 123, -67};
        $$g = 87;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d4  */
    private static void j(String str, int i, boolean z, int i2, int i3, Object[] objArr) throws Throwable {
        char[] cArr;
        Throwable cause;
        int i4 = $10 + 101;
        $11 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr2 = new char[i];
        int i5 = 0;
        mVar.d = 0;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i) {
                break;
            }
            char c2 = charArray[i10];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i10] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(d);
                objArr2[i5] = Integer.valueOf(c3);
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    int capsMode = 1274 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i5, i5);
                    int i11 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18;
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5));
                    byte b = (byte) i5;
                    byte b2 = b;
                    String str$$h = $$h(b, b2, (byte) (b2 + 1));
                    Class cls = Integer.TYPE;
                    objE = e.a(capsMode, i11, cIndexOf, 852698796, false, str$$h, new Class[]{cls, cls});
                }
                cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i5] = mVar;
                Object objE2 = e.e(224540892);
                if (objE2 == null) {
                    int i12 = i5;
                    byte b3 = (byte) i12;
                    byte b4 = b3;
                    objE2 = e.a(1161 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i12, i12), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 4787), -1425669691, false, $$h(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i5 = 0;
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        if (i2 > 0) {
            $10 = ($11 + 101) % 128;
            mVar.c = i2;
            char[] cArr3 = new char[i];
            System.arraycopy(cArr2, 0, cArr3, 0, i);
            int i13 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i14, cArr2, 0, i - i14);
        }
        if (z) {
            int i15 = $10 + 21;
            $11 = i15 % 128;
            if (i15 % 2 == 0) {
                cArr = new char[i];
                mVar.d = 1;
            } else {
                cArr = new char[i];
                mVar.d = 0;
            }
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i) {
                    break;
                }
                int i17 = $11 + 107;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    cArr[i16] = cArr2[i - i16];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = e.e(224540892);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = e.a(1160 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 19, (char) (4786 - Color.blue(0)), -1425669691, false, $$h(b5, b10, b10), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr[i16] = cArr2[(i - i16) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = e.e(224540892);
                    if (objE4 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE4 = e.a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1160, View.combineMeasuredStates(0, 0) + 19, (char) (View.combineMeasuredStates(0, 0) + 4786), -1425669691, false, $$h(b11, b12, b12), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            $11 = ($10 + 61) % 128;
            cArr2 = cArr;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void k(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.seos.access.commands.PseudoRandomGetChallenge.$$a
            int r6 = r6 + 98
            int r8 = r8 * 2
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r6 = r8
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r8 = r8 + r4
            int r6 = r6 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.PseudoRandomGetChallenge.k(int, short, int, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.seos.access.commands.GetChallenge, com.assaabloy.seos.access.commands.Command
    public /* synthetic */ byte[] parseResponse(byte[] bArr) {
        a = (c + 21) % 128;
        byte[] response = parseResponse(bArr);
        int i = a + 115;
        c = i % 128;
        if (i % 2 == 0) {
            return response;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.commands.GetChallenge, com.assaabloy.seos.access.commands.Command
    public byte[] parseResponse(byte[] bArr) {
        int i = a + 105;
        c = i % 128;
        if (i % 2 != 0) {
            com.assaabloy.seos.access.internal.b.e.c(this.authenticationCrypto, a.c(bArr).d(a.a), this.counter, "R.ICC");
            super.parseResponse(bArr);
            throw null;
        }
        com.assaabloy.seos.access.internal.b.e.c(this.authenticationCrypto, a.c(bArr).d(a.a), this.counter, "R.ICC");
        byte[] response = super.parseResponse(bArr);
        a = (c + 65) % 128;
        return response;
    }
}
