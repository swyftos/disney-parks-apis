package com.assaabloy.seos.access.commands;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.assaabloy.seos.access.internal.b.a;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class AkeInTerminalModeCertificateExchangeToCard implements Command<byte[]> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static int c;
    private static short[] d;
    private static byte[] e;
    private static int h;
    private static int j;
    private final KeyNumber cardKeyNumber;
    private final boolean isCardGlobalKey;
    private final byte[] terminalEncryptedCertificateResponse;

    private static String $$e(byte b2, int i, int i2) {
        int i3 = b2 * 4;
        int i4 = 101 - i2;
        byte[] bArr = $$c;
        int i5 = (i * 4) + 4;
        byte[] bArr2 = new byte[i3 + 1];
        int i10 = -1;
        if (bArr == null) {
            i4 = (-i5) + i3;
            i5++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i4;
            if (i11 == i3) {
                return new String(bArr2, 0);
            }
            int i12 = i4;
            byte[] bArr3 = bArr;
            i4 = (-bArr[i5]) + i12;
            i5++;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        h = 0;
        j = 1;
        c = -393718543;
        a = 1280141343;
        b = 683251257;
        e = new byte[]{-56, -48, 63, -35, 42, -45, 0, 57, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -13, 37, -44, 9, -9, -45, 42, -39, 63, -46, -42, -47, -48, 44, 3, -31, 35, -46, -61, 37, -44, 9, -9, -45, 42, -39, 63, -46, -42, -47, -48, 44, 3, 63, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -2, 32, 42, -39, 42, -59, -35, 104, -27, -43, 38, 45, -42, 44, -34, 63, -47, 45, 27, -27, -43, -45, 44, 17, -105, 39, -41, 41, 22, -32, -61, 35, 26, -10, -43, 38, 45, -42, 44, -34, 63, -47, 45, 26, -109, -47, -30};
    }

    AkeInTerminalModeCertificateExchangeToCard(byte[] bArr, KeyNumber keyNumber, boolean z) {
        this.terminalEncryptedCertificateResponse = bArr;
        this.cardKeyNumber = keyNumber;
        this.isCardGlobalKey = z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0662  */
    /* JADX WARN: Code duplicated, block: B:31:0x0668  */
    public static Object[] a(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        char c2;
        boolean zEquals;
        if (context == null) {
            h = (j + 101) % 128;
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int i4 = ~i;
            int i5 = 1073571596 + ((~((-4194477) | i4)) * 52) + (((~(732211025 | i4)) | (~(4497580 | i4)) | (-736405502)) * (-52)) + (((~(i4 | (-732211026))) | 303104) * 52);
            int iActiveCount = Thread.activeCount();
            int i10 = -(-(i5 * 193));
            int i11 = (i10 << 1) - i10;
            int i12 = -(-((~iActiveCount) * (-192)));
            int i13 = (i11 & i12) + (i12 | i11);
            int i14 = ~i5;
            int i15 = ~(((-1) ^ i14) | i14);
            int i16 = ~i5;
            int i17 = ~iActiveCount;
            int i18 = ~((i16 & i17) | (i16 ^ i17));
            int i19 = -(-(((i15 & i18) | (i15 ^ i18)) * (-384)));
            int i20 = (i13 & i19) + (i19 | i13);
            int i21 = ((-1) ^ i14) | i14;
            int i22 = (~(i14 | i17)) | (~((i21 & iActiveCount) | (i21 ^ iActiveCount)));
            int i23 = ~((iActiveCount & i5) | (i5 ^ iActiveCount));
            int i24 = -(-(((i23 & i22) | (i22 ^ i23)) * 192));
            int i25 = (i20 ^ i24) + ((i24 & i20) << 1);
            int iMyPid = Process.myPid();
            int i26 = ~i3;
            int i27 = ~i25;
            int i28 = ~iMyPid;
            int i29 = ~((i27 & i28) | (i27 ^ i28));
            int i30 = (((i25 * 934) + (i3 * (-932))) - (~(((i26 & i29) | (i26 ^ i29)) * (-933)))) - 1;
            int i31 = ~i3;
            int i32 = ~(i28 | i31);
            int i33 = ~((i31 & i25) | (i31 ^ i25));
            int i34 = i30 + (((i32 & i33) | (i32 ^ i33)) * 933) + ((~((i25 ^ i3) | (i3 & i25))) * 933);
            int i35 = i34 << 13;
            int i36 = (i35 | i34) & (~(i34 & i35));
            int i37 = i36 >>> 17;
            int i38 = ((~i36) & i37) | ((~i37) & i36);
            int i39 = i38 << 5;
            ((int[]) objArr2[3])[0] = ((~i38) & i39) | ((~i39) & i38);
            return objArr2;
        }
        try {
            int i40 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
            int i41 = -AndroidCharacter.getMirror('0');
            int iMyUid = Process.myUid();
            int i42 = (i41 * 1773) - 42480;
            int i43 = ~i41;
            int i44 = ~((i43 ^ (-49)) | (i43 & (-49)));
            int i45 = ~(((-49) ^ iMyUid) | ((-49) & iMyUid));
            int i46 = (i44 ^ i45) | (i44 & i45);
            int i47 = ~iMyUid;
            int i48 = (i47 ^ i41) | (i47 & i41);
            int i49 = ~((i48 ^ 48) | (i48 & 48));
            int i50 = ((i46 ^ i49) | (i49 & i46)) * 886;
            int i51 = (i42 & i50) + (i42 | i50);
            int i52 = -(-(((~((~iMyUid) | 48)) | i41) * (-1772)));
            int i53 = (i51 ^ i52) + ((i52 & i51) << 1);
            int i54 = -(-((~(i47 | i41)) * 886));
            short s = (short) (((i53 | i54) << 1) - (i54 ^ i53));
            int i55 = -(ViewConfiguration.getScrollBarSize() >> 8);
            Object[] objArr3 = new Object[1];
            f((i40 ^ 1530577699) + ((i40 & 1530577699) << 1), s, (i55 ^ (-1693777332)) + ((i55 & (-1693777332)) << 1), (byte) (ViewConfiguration.getTouchSlop() >> 8), (-53) - (~(-ExpandableListView.getPackedPositionType(0L))), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            int i56 = 1530577721 - (~(-(-(ViewConfiguration.getEdgeSlop() >> 16))));
            short offsetAfter = (short) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0);
            int i57 = -View.combineMeasuredStates(0, 0);
            int i58 = i57 * 714;
            int i59 = (i58 & (-916354064)) + (i58 | (-916354064));
            int i60 = ~i57;
            int i61 = ~i;
            int i62 = ~((i60 ^ i61) | (i60 & i61));
            int i63 = ~((i60 ^ (-1693777326)) | (i60 & (-1693777326)));
            int i64 = (1693777325 ^ i57) | (1693777325 & i57);
            int i65 = (i57 & 1693777325) | (1693777325 ^ i57);
            int i66 = ((i59 - (~(-(-((((i62 ^ i63) | (i62 & i63)) | (~((i64 ^ i) | (i64 & i)))) * (-713)))))) - 1) + ((~((i65 & i) | (i65 ^ i))) * 1426);
            int i67 = ~i;
            int i68 = -(-((~(1693777325 | i67)) * 713));
            int i69 = (i66 ^ i68) + ((i66 & i68) << 1);
            int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i70 = ~iFreeMemory;
            int i71 = (i70 ^ gidForName) | (i70 & gidForName);
            int i72 = (((gidForName * (-115)) - 115) - (~((~((i71 ^ 1) | (i71 & 1))) * (-116)))) - 1;
            int i73 = ((gidForName ^ iFreeMemory) | (gidForName & iFreeMemory)) * 116;
            int i74 = (i72 & i73) + (i72 | i73);
            int i75 = ~gidForName;
            int i76 = -(-(((~((iFreeMemory & (-2)) | ((-2) ^ iFreeMemory))) | (~((i75 & (-2)) | (i75 ^ (-2))))) * 116));
            int i77 = -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
            int priority = Thread.currentThread().getPriority();
            int i78 = i77 * (-515);
            int i79 = (i78 ^ (-27401)) + ((i78 & (-27401)) << 1);
            int i80 = ~((52 ^ priority) | (52 & priority));
            int i81 = ~priority;
            int i82 = ~((i81 ^ i77) | (i81 & i77));
            int i83 = (i80 ^ i82) | (i82 & i80);
            int i84 = ~((i81 ^ (-53)) | (i81 & (-53)));
            int i85 = -(-(((i83 ^ i84) | (i83 & i84)) * (-516)));
            int i86 = ((i79 | i85) << 1) - (i85 ^ i79);
            int i87 = ~i77;
            int i88 = ~((i87 ^ 52) | (i87 & 52) | priority);
            int i89 = ~(i81 | i87 | (-53));
            int i90 = ~((i87 & (-53)) | (i87 ^ (-53)));
            int i91 = ~priority;
            int i92 = i86 + (((i88 & i89) | (i88 ^ i89)) * 516) + ((i90 | (~((i91 & (-53)) | (i91 ^ (-53))))) * 516);
            Object[] objArr4 = new Object[1];
            f(i56, offsetAfter, i69, (byte) (((i74 | i76) << 1) - (i74 ^ i76)), i92, objArr4);
            Object objInvoke = cls.getMethod((String) objArr4[0], null).invoke(context, null);
            int i93 = 1530577739 - (~(-(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))));
            short scrollDefaultDelay = (short) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int i94 = -(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
            int i95 = ((i94 | (-1693777331)) << 1) - (i94 ^ (-1693777331));
            byte b2 = (byte) ((-2) - ((-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')) ^ (-1)));
            byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
            int iNextInt = new Random().nextInt();
            int i96 = modifierMetaStateMask * (-563);
            int i97 = (i96 ^ (-28815)) + ((i96 & (-28815)) << 1);
            int i98 = ~modifierMetaStateMask;
            int i99 = ~iNextInt;
            int i100 = ~((50 ^ i99) | (50 & i99));
            int i101 = (i98 ^ i100) | (i100 & i98);
            int i102 = ~((iNextInt ^ (-51)) | (iNextInt & (-51)));
            int i103 = i97 + (((i101 ^ i102) | (i102 & i101)) * (-564));
            int i104 = (~((i98 ^ (-51)) | (i98 & (-51)) | iNextInt)) * 1128;
            int i105 = (i103 ^ i104) + ((i104 & i103) << 1);
            int i106 = ~modifierMetaStateMask;
            int i107 = ~iNextInt;
            int i108 = ((~((i106 & i107) | (i106 ^ i107))) | (~((modifierMetaStateMask & (-51)) | (modifierMetaStateMask ^ (-51))))) * 564;
            int i109 = (i105 ^ i108) + ((i108 & i105) << 1);
            Object[] objArr5 = new Object[1];
            f(i93, scrollDefaultDelay, i95, b2, i109, objArr5);
            Class<?> cls2 = Class.forName((String) objArr5[0]);
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 1530577774;
            int i110 = -((byte) KeyEvent.getModifierMetaStateMask());
            int iMyTid = Process.myTid();
            int i111 = i110 * 595;
            int i112 = ((i111 | 1187) << 1) - (i111 ^ 1187);
            int i113 = ~i110;
            int i114 = ~(i113 | (~i113));
            int i115 = ~iMyTid;
            int i116 = (i114 | (~((~i115) | i115))) * (-1188);
            int i117 = (((i112 ^ i116) + ((i116 & i112) << 1)) - (~(-(-(((~iMyTid) | (~((i115 ^ i110) | (i115 & i110)))) * 594))))) - 1;
            int i118 = ~i115;
            int i119 = ~i110;
            int i120 = ~iMyTid;
            short s2 = (short) ((i117 - (~(-(-(((~((i110 & i120) | (i120 ^ i110))) | ((i118 & i119) | (i118 ^ i119))) * 594))))) - 1);
            int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
            int i121 = iIndexOf * 881;
            int i122 = (i121 & (-1864172494)) + (i121 | (-1864172494));
            int i123 = ~iIndexOf;
            int i124 = ~((i123 ^ 1693777325) | (i123 & 1693777325));
            int i125 = ~((i123 ^ i) | (i123 & i));
            int i126 = (i124 & i125) | (i124 ^ i125);
            int i127 = ~((1693777325 ^ i) | (1693777325 & i));
            int i128 = i122 + (((i126 & i127) | (i126 ^ i127)) * (-880));
            int i129 = ~(i123 | i61);
            int i130 = (i129 & (-1693777326)) | (i129 ^ (-1693777326));
            int i131 = ~((iIndexOf ^ i) | (iIndexOf & i));
            int i132 = -(-(((i130 & i131) | (i130 ^ i131)) * (-880)));
            int i133 = (i128 ^ i132) + ((i132 & i128) << 1);
            int i134 = -(-(i131 * 880));
            byte packedPositionGroup = (byte) ExpandableListView.getPackedPositionGroup(0L);
            int i135 = -(-View.resolveSize(0, 0));
            int i136 = ((i135 | (-52)) << 1) - (i135 ^ (-52));
            Object[] objArr6 = new Object[1];
            f(touchSlop, s2, (i133 ^ i134) + ((i134 & i133) << 1), packedPositionGroup, i136, objArr6);
            if ((cls2.getField((String) objArr6[0]).getInt(objInvoke) & 2) != 0) {
                j = (h + 65) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{(i & (-2)) | (i67 & 1)}, null, new int[1]};
                int iMyPid2 = Process.myPid();
                int i137 = (((-695383012) + (((~iMyPid2) | 882915821) * 1444)) + (((~(iMyPid2 | (-217128357))) | ((~(944841801 | iMyPid2)) | 77601188)) * (-1444))) - 1810063676;
                int i138 = (i137 & 16) + (i137 | 16) + i3;
                int i139 = i138 << 13;
                int i140 = ((~i138) & i139) | ((~i139) & i138);
                int i141 = i140 >>> 17;
                int i142 = ((~i140) & i141) | ((~i141) & i140);
                int i143 = i142 << 5;
                c2 = 0;
                ((int[]) objArr[3])[0] = (i142 | i143) & (~(i142 & i143));
            } else {
                h = (j + 35) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i144 = 909523348 + (((~((-746418418) | i)) | (~(i67 | (-18704973)))) * (-1808)) + (((~((-744493234) | i)) | (~(i67 | (-16779789)))) * 904) + (((~(18704972 | i)) | 1925184 | (~(i67 | 746418417))) * 904);
                int id = (int) Thread.currentThread().getId();
                int i145 = -(-(i144 * 881));
                int i146 = (i145 << 1) - i145;
                int i147 = ~i144;
                int i148 = ~(((-1) ^ i147) | i147);
                int i149 = ~(((-1) ^ id) | id);
                int i150 = (i148 & i149) | (i148 ^ i149);
                int i151 = ~((i147 & id) | (i147 ^ id));
                int i152 = i146 + (((i151 & i150) | (i150 ^ i151)) * (-880));
                int i153 = ~id;
                int i154 = ~(i153 | ((-1) ^ i153));
                int i155 = (i144 & i154) | (i144 ^ i154);
                int i156 = ~id;
                int i157 = (i152 - (~(((i155 & i156) | (i155 ^ i156)) * (-880)))) - 1;
                int i158 = i156 * 880;
                int i159 = -(-(((i157 | i158) << 1) - (i158 ^ i157)));
                int i160 = (i3 & i159) + (i159 | i3);
                int i161 = i160 << 13;
                int i162 = (i161 | i160) & (~(i160 & i161));
                int i163 = i162 >>> 17;
                int i164 = (i162 | i163) & (~(i162 & i163));
                c2 = 0;
                ((int[]) objArr[3])[0] = i164 ^ (i164 << 5);
            }
            if (((int[]) objArr[1])[c2] != i) {
                return objArr;
            }
            try {
                Object objE = e.e(1423865670);
                if (objE == null) {
                    int modifierMetaStateMask2 = ((byte) KeyEvent.getModifierMetaStateMask()) + 1797;
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 21;
                    char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    byte b3 = (byte) 1;
                    byte b4 = (byte) (-b3);
                    Object[] objArr7 = new Object[1];
                    g(b3, b4, (byte) (b4 + 1), objArr7);
                    objE = e.a(modifierMetaStateMask2, packedPositionChild, cIndexOf, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = e.e(-1759989526);
                if (objE2 == null) {
                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1796;
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 20;
                    char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b5 = (byte) ($$b & 11);
                    byte b10 = (byte) (b5 - 3);
                    Object[] objArr8 = new Object[1];
                    g(b5, b10, (byte) (b10 + 1), objArr8);
                    objE2 = e.a(offsetBefore, longPressTimeout, c3, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    int i165 = h;
                    j = ((i165 ^ 101) + ((i165 & 101) << 1)) % 128;
                    Object objE3 = e.e(-1758142484);
                    if (objE3 == null) {
                        int i166 = 1797 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int iIndexOf2 = 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        byte b11 = (byte) 0;
                        byte b12 = (byte) (b11 - 1);
                        Object[] objArr9 = new Object[1];
                        g(b11, b12, (byte) (b12 + 1), objArr9);
                        objE3 = e.a(i166, iIndexOf2, deadChar, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            h = (j + 87) % 128;
                            Object[] objArr10 = {new int[]{i}, new int[]{i}, null, new int[1]};
                            int iMyUid2 = Process.myUid();
                            int i167 = (((~((-745556139) | iMyUid2)) | 1064960) * (-566)) + 1330480804 + ((~(iMyUid2 | (-744491179))) * 566);
                            int id2 = (int) Thread.currentThread().getId();
                            int i168 = -(-(i167 * (-667)));
                            int i169 = ~i167;
                            int i170 = (((i168 << 1) - i168) - (~(((~id2) | i169) * (-668)))) - 1;
                            int i171 = (~(i169 | id2)) * 1336;
                            int i172 = ((((i170 | i171) << 1) - (i171 ^ i170)) - (~(-(-(((id2 & i169) | (id2 ^ i169)) * 668))))) - 1;
                            int i173 = i172 * 530;
                            int i174 = (((((i173 | 1058) << 1) - (i173 ^ 1058)) - (~(i3 * 530))) - 1) + (((~(i61 | i172)) | (~(i172 | i3))) * 529);
                            int i175 = ~i3;
                            int i176 = ~(i | i172);
                            int i177 = i174 + (((i176 & i175) | (i175 ^ i176)) * 529);
                            int i178 = i177 << 13;
                            int i179 = (i178 | i177) & (~(i177 & i178));
                            int i180 = i179 >>> 17;
                            int i181 = ((~i179) & i180) | ((~i180) & i179);
                            int i182 = i181 << 5;
                            ((int[]) objArr10[3])[0] = ((~i181) & i182) | ((~i182) & i181);
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    h = (j + 87) % 128;
                    Object[] objArr11 = {new int[]{i}, new int[]{i}, null, new int[1]};
                    int iMyUid3 = Process.myUid();
                    int i1610 = (((~((-745556139) | iMyUid3)) | 1064960) * (-566)) + 1330480804 + ((~(iMyUid3 | (-744491179))) * 566);
                    int id3 = (int) Thread.currentThread().getId();
                    int i1611 = -(-(i1610 * (-667)));
                    int i1612 = ~i1610;
                    int i1710 = (((i1611 << 1) - i1611) - (~(((~id3) | i1612) * (-668)))) - 1;
                    int i1711 = (~(i1612 | id3)) * 1336;
                    int i1712 = ((((i1710 | i1711) << 1) - (i1711 ^ i1710)) - (~(-(-(((id3 & i1612) | (id3 ^ i1612)) * 668))))) - 1;
                    int i1713 = i1712 * 530;
                    int i1714 = (((((i1713 | 1058) << 1) - (i1713 ^ 1058)) - (~(i3 * 530))) - 1) + (((~(i61 | i1712)) | (~(i1712 | i3))) * 529);
                    int i1715 = ~i3;
                    int i1716 = ~(i | i1712);
                    int i1717 = i1714 + (((i1716 & i1715) | (i1715 ^ i1716)) * 529);
                    int i1718 = i1717 << 13;
                    int i1719 = (i1718 | i1717) & (~(i1717 & i1718));
                    int i183 = i1719 >>> 17;
                    int i184 = ((~i1719) & i183) | ((~i183) & i1719);
                    int i185 = i184 << 5;
                    ((int[]) objArr11[3])[0] = ((~i184) & i185) | ((~i185) & i184);
                    return objArr11;
                }
                if ((i2 & 32) == 0) {
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            int gidForName2 = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                            int i186 = gidForName2 * 989;
                            int i187 = (i186 & 1148219332) + (i186 | 1148219332);
                            int i188 = ~iElapsedRealtime;
                            int i189 = ~((i188 & (-1530577781)) | ((-1530577781) ^ i188) | gidForName2);
                            int i190 = ~((gidForName2 ^ 1530577780) | (gidForName2 & 1530577780) | iElapsedRealtime);
                            int i191 = ((i189 & i190) | (i189 ^ i190)) * 988;
                            int i192 = (((i187 & i191) + (i191 | i187)) - (~(-(-(((gidForName2 ^ (-1530577781)) | (gidForName2 & (-1530577781))) * (-988)))))) - 1;
                            int i193 = ~gidForName2;
                            int i194 = ~((i193 & (-1530577781)) | (i193 ^ (-1530577781)));
                            int i195 = ~((-1530577781) | iElapsedRealtime);
                            int i196 = (i194 & i195) | (i194 ^ i195);
                            int i197 = ~iElapsedRealtime;
                            int i198 = (gidForName2 & i197) | (i197 ^ gidForName2);
                            int i199 = ~((i198 & 1530577780) | (i198 ^ 1530577780));
                            int i200 = ((i199 & i196) | (i196 ^ i199)) * 988;
                            int i201 = (i192 ^ i200) + ((i200 & i192) << 1);
                            short sResolveOpacity = (short) Drawable.resolveOpacity(0, 0);
                            int scrollBarSize = ViewConfiguration.getScrollBarSize() >> 8;
                            int iMyPid3 = Process.myPid();
                            int i202 = scrollBarSize * 1773;
                            int i203 = (i202 & 49396766) + (i202 | 49396766);
                            int i204 = ~scrollBarSize;
                            int i205 = ~((i204 & 1693777381) | (i204 ^ 1693777381));
                            int i206 = ~((1693777381 & iMyPid3) | (1693777381 ^ iMyPid3));
                            int i207 = (i205 & i206) | (i205 ^ i206);
                            int i208 = ~iMyPid3;
                            int i209 = (i208 ^ scrollBarSize) | (i208 & scrollBarSize);
                            int i210 = ~((i209 & (-1693777382)) | (i209 ^ (-1693777382)));
                            int i211 = i203 + (((i207 & i210) | (i207 ^ i210)) * 886);
                            int i212 = -(-(((~((i208 ^ (-1693777382)) | (i208 & (-1693777382)))) | scrollBarSize) * (-1772)));
                            int i213 = (i211 & i212) + (i212 | i211);
                            int i214 = -(-((~(scrollBarSize | i208)) * 886));
                            int i215 = (i213 & i214) + (i214 | i213);
                            char mirror = AndroidCharacter.getMirror('0');
                            byte b13 = (byte) ((mirror ^ (-48)) + ((mirror & (-48)) << 1));
                            int i216 = -(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            int i217 = (i216 ^ (-51)) + ((i216 & (-51)) << 1);
                            Object[] objArr12 = new Object[1];
                            f(i201, sResolveOpacity, i215, b13, i217, objArr12);
                            try {
                                Object[] objArr13 = {(String) objArr12[0]};
                                Object objE4 = e.e(773850162);
                                if (objE4 == null) {
                                    int mirror2 = 2147 - AndroidCharacter.getMirror('0');
                                    int iRed = 19 - Color.red(0);
                                    char offsetAfter2 = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 60986);
                                    byte b14 = (byte) 1;
                                    byte b15 = (byte) (-b14);
                                    Object[] objArr14 = new Object[1];
                                    g(b14, b15, (byte) (b15 + 1), objArr14);
                                    objE4 = e.a(mirror2, iRed, offsetAfter2, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr13)).longValue();
                                long j2 = 797786303;
                                long j3 = -167;
                                long j4 = -1;
                                long j5 = jLongValue ^ j4;
                                long startUptimeMillis = (int) Process.getStartUptimeMillis();
                                long j10 = (j3 * j2) + (j3 * jLongValue) + (((long) 336) * ((((j2 ^ j4) | j5) ^ j4) | ((j5 | startUptimeMillis) ^ j4))) + (((long) (-168)) * (((jLongValue | j2) ^ j4) | ((j2 | startUptimeMillis) ^ j4))) + (((long) 168) * (j5 | ((j2 | (startUptimeMillis ^ j4)) ^ j4))) + ((long) 110748145);
                                int i218 = ~Process.myPid();
                                int i219 = ((int) (j10 >> 32)) & ((-483073726) + (((-1344815123) | i218) * 494) + (((~(i218 | (-2084435060))) | (-1378501011)) * 494));
                                int i220 = (int) j10;
                                int iMyUid4 = Process.myUid();
                                int i221 = i220 & ((((~(1381515277 | iMyUid4)) * 420) - 1437223891) + (((~((~iMyUid4) | 1381515277)) | 1381515272) * 420));
                                if (((i219 & i221) | (i219 ^ i221)) == 1) {
                                    zEquals = true;
                                } else {
                                    int i222 = j;
                                    h = (((i222 | 57) << 1) - (i222 ^ 57)) % 128;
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
                            int i223 = -(ViewConfiguration.getScrollBarSize() >> 8);
                            int i224 = (i223 * (-300)) - 1621970254;
                            int i225 = 1530577807 | i223;
                            int i226 = (~((i225 & i) | (i225 ^ i))) * (-301);
                            int i227 = ((i224 | i226) << 1) - (i224 ^ i226);
                            int i228 = ~(((-1530577808) & i) | ((-1530577808) ^ i));
                            int i229 = ~((i61 ^ i223) | (i61 & i223));
                            int i230 = ((i228 & i229) | (i228 ^ i229)) * (-301);
                            int i231 = ((i227 | i230) << 1) - (i230 ^ i227);
                            int i232 = ~i223;
                            int i233 = ((~((i232 & i) | (i232 ^ i))) | (-1530577808)) * 301;
                            int i234 = (i231 ^ i233) + ((i233 & i231) << 1);
                            int threadPriority = Process.getThreadPriority(0);
                            short s3 = (short) ((((threadPriority | 20) << 1) - (threadPriority ^ 20)) >> 6);
                            int iMyPid4 = (Process.myPid() >> 22) - 1693777315;
                            int i235 = -(SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                            byte b16 = (byte) ((i235 & 1) + (i235 | 1));
                            int i236 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            int i237 = (i236 * (-813)) - 21624;
                            int i238 = i236 | i;
                            int i239 = -(-(((~((52 ^ i236) | (52 & i236))) | (~i238)) * (-814)));
                            int i240 = ((i237 | i239) << 1) - (i237 ^ i239);
                            int i241 = ~((52 ^ i67) | (52 & i67));
                            int i242 = (~i236) | (-53);
                            int i243 = ~i242;
                            int i244 = i240 + (((i241 & i243) | (i241 ^ i243) | (~i238)) * 407);
                            int i245 = ~i242;
                            int i246 = ~i236;
                            int i247 = -(-(((~((i246 & i) | (i246 ^ i))) | i245 | (~((i ^ (-53)) | (i & (-53))))) * 407));
                            int i248 = (i244 ^ i247) + ((i247 & i244) << 1);
                            Object[] objArr15 = new Object[1];
                            f(i234, s3, iMyPid4, b16, i248, objArr15);
                            try {
                                Object[] objArr16 = {(String) objArr15[0]};
                                Object objE5 = e.e(-1308941490);
                                if (objE5 == null) {
                                    int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 976;
                                    int iRgb = Color.rgb(0, 0, 0) + 16777235;
                                    char cMyPid = (char) ((Process.myPid() >> 22) + 8784);
                                    byte b17 = (byte) ($$b & 11);
                                    byte b18 = (byte) (b17 - 3);
                                    Object[] objArr17 = new Object[1];
                                    g(b17, b18, (byte) (b18 + 1), objArr17);
                                    objE5 = e.a(iIndexOf3, iRgb, cMyPid, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE5).invoke(null, objArr16);
                                int iMyPid5 = (Process.myPid() >> 22) + 1530577820;
                                short trimmedLength = (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                                int i249 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                                int iActiveCount2 = Thread.activeCount();
                                int i250 = (i249 * (-445)) - (-2111657300);
                                int i251 = ~i249;
                                int i252 = ~(i251 | 1693777379);
                                int i253 = ~(1693777379 | (~iActiveCount2));
                                int i254 = -(-(((i252 & i253) | (i252 ^ i253)) * 446));
                                int i255 = (i250 & i254) + (i250 | i254);
                                int i256 = ~((-1693777380) | i251);
                                int i257 = (1693777379 ^ i249) | (1693777379 & i249);
                                int i258 = i255 + (((~((iActiveCount2 & i257) | (i257 ^ iActiveCount2))) | i256) * 446);
                                int i259 = ~i249;
                                int i260 = i258 + ((~((i259 & 1693777379) | (i259 ^ 1693777379))) * 446);
                                byte b19 = (byte) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                                int i261 = -KeyEvent.getDeadChar(0, 0);
                                int iMyUid5 = Process.myUid();
                                int i262 = (i261 * 989) + 51324;
                                int i263 = ~iMyUid5;
                                int i264 = (i263 & 51) | (51 ^ i263);
                                int i265 = ~((i264 & i261) | (i264 ^ i261));
                                int i266 = i261 | (-52);
                                int i267 = ~((i266 & iMyUid5) | (i266 ^ iMyUid5));
                                int i268 = -(-(((i265 & i267) | (i265 ^ i267)) * 988));
                                int i269 = (i262 & i268) + (i262 | i268) + ((i261 | 51) * (-988));
                                int i270 = ~((~i261) | 51);
                                int i271 = ~(51 | iMyUid5);
                                int i272 = ~iMyUid5;
                                int i273 = (i261 & i272) | (i272 ^ i261);
                                int i274 = (i269 - (~(-(-(((~((i273 & (-52)) | (i273 ^ (-52)))) | ((i270 & i271) | (i270 ^ i271))) * 988))))) - 1;
                                Object[] objArr18 = new Object[1];
                                f(iMyPid5, trimmedLength, i260, b19, i274, objArr18);
                                zEquals = objInvoke2.equals((String) objArr18[0]);
                            } catch (Throwable th3) {
                                Throwable cause2 = th3.getCause();
                                if (cause2 != null) {
                                    throw cause2;
                                }
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                        zEquals = false;
                    }
                    if (zEquals) {
                        int i275 = j;
                        int i276 = (((i275 | 107) << 1) - (i275 ^ 107)) % 128;
                        h = i276;
                        int[] iArr = new int[1];
                        Object[] objArr19 = {new int[]{i}, new int[]{(~(i & 10)) & (i | 10)}, null, iArr};
                        int i277 = (((~(i | 538809255)) | 188904189) * 56) + 727446212 + ((538809255 | (~(i67 | 188904189))) * 56);
                        int i278 = ((i277 | 16) << 1) - (i277 ^ 16);
                        int i279 = (i3 ^ i278) + ((i278 & i3) << 1);
                        int i280 = i279 << 13;
                        int i281 = (i280 | i279) & (~(i279 & i280));
                        int i282 = i281 >>> 17;
                        int i283 = ((~i281) & i282) | ((~i282) & i281);
                        int i284 = i283 << 5;
                        iArr[0] = ((~i283) & i284) | ((~i284) & i283);
                        j = (i276 + 21) % 128;
                        return objArr19;
                    }
                }
                Object[] objArr20 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                int i285 = ~iUptimeMillis;
                int i286 = (-610130956) + (((-148497) | iUptimeMillis) * (-676)) + (((~(448639468 | i285)) | 148496) * 676) + (((~(iUptimeMillis | 448787964)) | (~(i285 | (-279073977))) | 278925480) * 676);
                int i287 = ((i286 * (-1965)) - (~(i3 * 984))) - 1;
                int i288 = ~i3;
                int i289 = i287 + (((i286 ^ i288) | (i286 & i288)) * 983);
                int i290 = ~i286;
                int i291 = ~((i288 & i67) | (i288 ^ i67));
                int i292 = ((i291 & i290) | (i290 ^ i291)) * (-983);
                int i293 = ((i289 | i292) << 1) - (i289 ^ i292);
                int i294 = ~(i290 | i61);
                int i295 = ~i286;
                int i296 = ~((i3 & i295) | (i295 ^ i3));
                int i297 = i293 + (((i294 & i296) | (i294 ^ i296)) * 983);
                int i298 = i297 << 13;
                int i299 = (i298 | i297) & (~(i297 & i298));
                int i300 = i299 >>> 17;
                int i301 = (i299 | i300) & (~(i299 & i300));
                int i302 = i301 << 5;
                ((int[]) objArr20[3])[0] = (i301 | i302) & (~(i301 & i302));
                int i303 = j;
                int i304 = (i303 & 9) + (i303 | 9);
                h = i304 % 128;
                if (i304 % 2 != 0) {
                    int i305 = 67 / 0;
                }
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

    /* JADX WARN: Code duplicated, block: B:44:0x01b8 A[PHI: r3
  0x01b8: PHI (r3v11 int) = (r3v10 int), (r3v39 int) binds: [B:43:0x01b6, B:40:0x01a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x01bb A[PHI: r3
  0x01bb: PHI (r3v36 int) = (r3v10 int), (r3v39 int) binds: [B:43:0x01b6, B:40:0x01a6] A[DONT_GENERATE, DONT_INLINE]] */
    private static void f(int i, short s, int i2, byte b2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j2;
        int i5;
        int i10;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(a)};
            int i14 = 0;
            Object objE = e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objE = e.a(1143 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), -1683136635, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                byte[] bArr = e;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    j2 = -4629929882874451924L;
                    while (i15 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            byte b5 = (byte) i14;
                            byte b10 = b5;
                            objE2 = e.a(Color.blue(i14) + 1348, View.combineMeasuredStates(i14, i14) + 19, (char) (ExpandableListView.getPackedPositionChild(0L) + 40575), 174696306, false, $$e(b5, b10, b10), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i13 = i13;
                        i14 = i14;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i4 = i13;
                int i16 = i14;
                if (bArr != null) {
                    byte[] bArr3 = e;
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = Integer.valueOf(c);
                    objArr4[i16] = Integer.valueOf(i);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        byte b11 = (byte) i16;
                        byte b12 = b11;
                        objE3 = e.a(1142 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getZoomControlsTimeout() > r12 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r12 ? 0 : -1)) + 18, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i16, i16)), -1683136635, false, $$e(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) a) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) d[i + ((int) (((long) c) ^ j2))]) ^ j2)) + ((int) (((long) a) ^ j2)));
                }
            } else {
                i4 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i17 = $10 + 75;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    i5 = ((i - iIntValue) / 5) * ((int) (((long) c) % j2));
                    if (z) {
                        i10 = i4;
                    } else {
                        i10 = 0;
                    }
                } else {
                    i5 = ((i + iIntValue) - 2) + ((int) (((long) c) ^ j2));
                    if (z) {
                        i10 = i4;
                    } else {
                        i10 = 0;
                    }
                }
                lVar.c = i5 + i10;
                int i18 = b;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i18);
                objArr5[i4] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = b13;
                    objE4 = e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2159, 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 9700), 936435359, false, $$e(b13, b14, (byte) (b14 + 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = e;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i19 = 0; i19 < length2; i19++) {
                        bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i11 = i4;
                    i12 = i11;
                } else {
                    i11 = i4;
                    i12 = 0;
                }
                lVar.e = i11;
                $10 = ($11 + 69) % 128;
                while (lVar.e < iIntValue) {
                    if (i12 != 0) {
                        byte[] bArr6 = e;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i20]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = d;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i21]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = 100 - r6
            byte[] r0 = com.assaabloy.seos.access.commands.AkeInTerminalModeCertificateExchangeToCard.$$a
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L13:
            r3 = r2
        L14:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.commands.AkeInTerminalModeCertificateExchangeToCard.g(int, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{16, -75, -60, -113};
        $$b = 134;
    }

    static void init$1() {
        $$c = new byte[]{46, 8, 38, 105};
        $$d = 16;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public ApduCommand createCommand(SelectionResult selectionResult) {
        int i = j + 77;
        h = i % 128;
        if (i % 2 != 0) {
            SeosApduFactory.generalAuthenticateEcc(this.cardKeyNumber.keyReference(this.isCardGlobalKey)).setData(this.terminalEncryptedCertificateResponse);
            throw null;
        }
        ApduCommand apduCommandGeneralAuthenticateEcc = SeosApduFactory.generalAuthenticateEcc(this.cardKeyNumber.keyReference(this.isCardGlobalKey));
        apduCommandGeneralAuthenticateEcc.setData(this.terminalEncryptedCertificateResponse);
        h = (j + 105) % 128;
        return apduCommandGeneralAuthenticateEcc;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public /* bridge */ /* synthetic */ byte[] parseResponse(byte[] bArr) {
        j = (h + 87) % 128;
        byte[] response2 = parseResponse2(bArr);
        j = (h + 117) % 128;
        return response2;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    public boolean supportsSecureMessaging() {
        int i = h + 47;
        j = i % 128;
        return i % 2 == 0;
    }

    @Override // com.assaabloy.seos.access.commands.Command
    /* JADX INFO: renamed from: parseResponse, reason: avoid collision after fix types in other method */
    public byte[] parseResponse2(byte[] bArr) {
        j = (h + 75) % 128;
        if (!a.c(bArr).c(a.e)) {
            throw new SeosException("Invalid response, expected encrypted certificate tag in the authentication template");
        }
        j = (h + 61) % 128;
        return bArr;
    }
}
