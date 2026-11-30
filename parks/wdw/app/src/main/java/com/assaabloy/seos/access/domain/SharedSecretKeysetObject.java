package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.s;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class SharedSecretKeysetObject extends SymmetricKeysetObject<SharedSecretKeysetFlags> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char[] b;
    private static int c;
    private static char d;
    private static int e;
    private static int i;
    private final SymmetricKey sharedSecret;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, byte r6, byte r7) {
        /*
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.seos.access.domain.SharedSecretKeysetObject.$$a
            int r5 = 121 - r5
            int r7 = r7 * 2
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r5 = r6
            r4 = r7
            r3 = r2
            goto L28
        L13:
            r3 = r6
            r6 = r5
            r5 = r3
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            int r5 = r5 + 1
            r4 = r0[r5]
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SharedSecretKeysetObject.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        i = 1;
        a = -5063132714524906105L;
        e = 739601799;
        d = (char) 49631;
        b = new char[]{31672, 31614, 31591, 31570, 31593, 31590, 31587, 31613, 31573, 31559, 31561, 31566, 31562, 31556, 31584, 31600, 31570, 31553, 31561, 31564, 31591, 31611, 31588, 31613, 31573, 31559, 31561, 31566, 31562, 31556, 31590, 31663, 31564, 31541, 31520, 31563, 31561, 31538, 31563, 31523, 31509, 31511, 31516, 31512, 31506, 31540, 31555, 31540, 31537, 31563, 31523, 31509, 31511, 31516, 31512, 31506, 31566, 31582, 31520, 31535, 31511, 31514, 31648, 31570, 31594, 31592, 31597, 31594, 31605, 31636, 31629, 31597, 31589, 31592, 31597, 31594, 31589, 31620, 31621, 31586, 31592, 31596, 31591, 31589, 31587, 31609, 31458, 31464, 31486, 31476, 31486, 31459, 31458, 31456, 31458, 31477, 31475, 31459, 31461, 31600, 31503, 31477, 31499, 31489, 31499, 31472, 31503, 31501, 31503, 31488, 31492, 31475, 31475, 31684, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31679, 31646, 31677, 31695, 31656, 31634, 31639, 31638, 31636, 31638, 31655, 31659, 31642, 31642, 31640, 31639, 31641, 31643, 31616, 31690, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31688, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31653, 31651, 31634, 31643, 31617, 31616, 31621, 31617, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31688, 31616, 31620, 31619, 31622, 31631, 31628, 31639, 31642, 31624, 31618, 31705, 31662, 31640, 31642, 31639, 31642, 31620, 31619, 31643, 31635, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31679, 31646, 31677, 31683, 31638, 31641, 31641, 31643, 31641, 31642, 31644, 31652, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31682, 31644, 31635, 31636, 31643, 31638, 31639, 31636, 31643, 31638, 31670, 31682, 31680, 31664, 31633, 31645, 31643, 31640, 31638, 31644, 31640, 31638, 31641};
    }

    public SharedSecretKeysetObject(KeyNumber keyNumber, SymmetricKey symmetricKey) {
        super(keyNumber, SharedSecretKeysetFlags.build());
        this.sharedSecret = symmetricKey;
    }

    public static Object[] d(Context context, int i2, int i3) {
        char c2;
        boolean z = false;
        if (context == null) {
            int[] iArr = new int[1];
            Object[] objArr = {new int[]{i2}, new int[]{i2}, null, iArr};
            int i4 = 1222896432 + (((~((-405153872) | i2)) | (-322559574)) * (-318));
            int i5 = ~((-322559574) | i2);
            int i10 = ~i2;
            int i11 = i4 + ((i5 | (~(i10 | 457178719))) * 318) + (((~(i2 | 457178719)) | (~((-52024849) | i10))) * 318);
            int i12 = (i3 ^ i11) + ((i3 & i11) << 1);
            int i13 = i12 ^ (i12 << 13);
            int i14 = i13 >>> 17;
            int i15 = ((~i13) & i14) | ((~i14) & i13);
            int i16 = i15 << 5;
            iArr[0] = (i15 | i16) & (~(i15 & i16));
            return objArr;
        }
        try {
            c2 = 3;
            try {
                Object[] objArr2 = new Object[1];
                h("鿖䝔莠댢돇䮟巡산\u1bf7\ue302婄䊑쪧ᥬ꼜謪䒶☞\ue07f⯸\uf69b麦ꊇ뚷崗昒쭚睫嚯꽃➉駭\ue660儨㮡䨮\u07bc窒", (char) ExpandableListView.getPackedPositionGroup(0L), "\u0000\u0000\u0000\u0000", View.resolveSize(0, 0), "誖侖䭭鸻", objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                Object[] objArr4 = new Object[1];
                j(new int[]{0, 31, 78, 4}, false, "\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000", objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    int i17 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int i18 = (int) Runtime.getRuntime().totalMemory();
                    int i19 = i17 * (-464);
                    int i20 = (i19 & (-929)) + (i19 | (-929));
                    int i21 = ~i17;
                    int i22 = (i18 ^ 1) | (i18 & 1);
                    int i23 = ~i22;
                    int i24 = ((i21 ^ i23) | (i23 & i21)) * (-465);
                    int i25 = ((i20 | i24) << 1) - (i20 ^ i24);
                    int i26 = ~(i21 | i18);
                    int i27 = i25 + (((i26 & 1) | (i26 ^ 1)) * 930);
                    int i28 = ~i17;
                    Object[] objArr6 = new Object[1];
                    h("鿖䝔莠댢돇䮟巡산\u1bf7\ue302婄䊑쪧ᥬ꼜謪䒶☞\ue07f⯸\uf69b麦ꊇ뚷崗昒쭚睫嚯꽃➉駭\ue660儨㮡䨮\u07bc窒", (char) (i27 + (((i28 & i22) | (i22 ^ i28)) * 465)), "\u0000\u0000\u0000\u0000", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "誖侖䭭鸻", objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    j(new int[]{31, 31, 124, 0}, false, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000", objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int iRgb = Color.rgb(0, 0, 0);
                        int i29 = iRgb * (-432);
                        int i30 = (i29 ^ (-1308622848)) + ((i29 & (-1308622848)) << 1);
                        int i31 = ~iRgb;
                        int i32 = (~i2) | i31;
                        int i33 = (i30 - (~(-(-((~((i32 & 16777216) | (i32 ^ 16777216))) * 433))))) - 1;
                        int i34 = ~((-16777217) | i2);
                        int i35 = -(-(((i34 & i31) | (i31 ^ i34)) * (-433)));
                        int i36 = ~((i31 & i2) | (i31 ^ i2));
                        int i37 = ~((iRgb & 16777216) | (iRgb ^ 16777216));
                        int i38 = (((i33 | i35) << 1) - (i35 ^ i33)) + (((i37 & i36) | (i36 ^ i37)) * 433);
                        Object[] objArr9 = new Object[1];
                        h("鿖䝔莠댢돇䮟巡산\u1bf7\ue302婄䊑쪧ᥬ꼜謪䒶☞\ue07f⯸\uf69b麦ꊇ뚷崗昒쭚睫嚯꽃➉駭\ue660儨㮡䨮\u07bc窒", deadChar, "\u0000\u0000\u0000\u0000", i38, "誖侖䭭鸻", objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            j(new int[]{62, 23, 44, 0}, true, "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", objArr10);
                            Class<?> cls = Class.forName((String) objArr10[0]);
                            int i39 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                            int priority = Thread.currentThread().getPriority();
                            int i40 = packedPositionGroup * (-375);
                            int i41 = ((i40 | 853033806) << 1) - (i40 ^ 853033806);
                            int i42 = ~packedPositionGroup;
                            int i43 = ~(i42 | (-2128029023));
                            int i44 = (priority ^ i43) | (i43 & priority);
                            int i45 = ~(packedPositionGroup | 2128029022);
                            int i46 = (i41 - (~(-(-(((i44 ^ i45) | (i44 & i45)) * 376))))) - 1;
                            int i47 = ~priority;
                            int i48 = ~((i47 & packedPositionGroup) | (i47 ^ packedPositionGroup));
                            int i49 = ~((packedPositionGroup ^ 2128029022) | (packedPositionGroup & 2128029022));
                            int i50 = -(-(((i48 & i49) | (i48 ^ i49)) * (-376)));
                            int i51 = (i46 ^ i50) + ((i46 & i50) << 1);
                            int i52 = ~((i42 ^ priority) | (i42 & priority));
                            int i53 = -(-(((i52 & 2128029022) | (i52 ^ 2128029022)) * 376));
                            int i54 = ((i51 | i53) << 1) - (i53 ^ i51);
                            Object[] objArr11 = new Object[1];
                            h("Ⳮ\ue8b3\ue62f⺽倝\udc96\uf013쿵守Ƣ䀮毒덄\ue22c芨쵢暚", (char) ((i39 & 2170) + (i39 | 2170)), "\u0000\u0000\u0000\u0000", i54, "幩휥签봈", objArr11);
                            Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                j(new int[]{62, 23, 44, 0}, true, "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", objArr12);
                                Class<?> cls2 = Class.forName((String) objArr12[0]);
                                Object[] objArr13 = new Object[1];
                                j(new int[]{85, 14, 172, 0}, false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                    int iNextInt = new Random().nextInt(1969918641);
                                    int i55 = iIndexOf * (-1529);
                                    int i56 = (i55 & (-764)) + (i55 | (-764));
                                    int i57 = ~iIndexOf;
                                    int i58 = (i57 ^ (-2)) | (i57 & (-2));
                                    int i59 = ~iNextInt;
                                    int i60 = ~((i58 ^ i59) | (i58 & i59));
                                    int i61 = (i57 ^ 1) | (i57 & 1);
                                    int i62 = ~((i61 ^ iNextInt) | (i61 & iNextInt));
                                    int i63 = (i60 ^ i62) | (i60 & i62);
                                    int i64 = ((-2) ^ iIndexOf) | ((-2) & iIndexOf);
                                    int i65 = ~((i64 ^ iNextInt) | (i64 & iNextInt));
                                    int i66 = ((i63 ^ i65) | (i63 & i65)) * 765;
                                    int i67 = (i56 & i66) + (i56 | i66);
                                    int i68 = ~iIndexOf;
                                    int i69 = ~((i68 ^ (-2)) | (i68 & (-2)));
                                    int i70 = ~iNextInt;
                                    int i71 = (i67 - (~(-(-(((~((i57 ^ i70) | (i57 & i70))) | i69) * 1530))))) - 1;
                                    int i72 = ~((iNextInt & i68) | (i68 ^ iNextInt));
                                    int i73 = ((-2) & i70) | ((-2) ^ i70);
                                    int i74 = ~((iIndexOf & i73) | (i73 ^ iIndexOf));
                                    char c3 = (char) ((i71 - (~(-(-(((i74 & i72) | (i72 ^ i74)) * 765))))) - 1);
                                    int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize() >> 24;
                                    int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                                    int i75 = ~elapsedCpuTime;
                                    int i76 = ((maximumDrawingCacheSize * (-559)) - 1092937803) + ((~((i75 ^ maximumDrawingCacheSize) | (i75 & maximumDrawingCacheSize))) * (-560));
                                    int i77 = ((-778954950) & maximumDrawingCacheSize) | ((-778954950) ^ maximumDrawingCacheSize);
                                    int i78 = (~((elapsedCpuTime & i77) | (i77 ^ elapsedCpuTime))) * (-560);
                                    int i79 = (i76 ^ i78) + ((i78 & i76) << 1);
                                    int i80 = ~((~maximumDrawingCacheSize) | 778954949);
                                    int i81 = ~(778954949 | i75);
                                    int i82 = -(-(((i80 & i81) | (i80 ^ i81)) * 560));
                                    int i83 = ((i79 | i82) << 1) - (i82 ^ i79);
                                    Object[] objArr15 = new Object[1];
                                    h("\ue1ef櫓鷊藅넕퇰殱\udaae\ue83e咗\uefdbႷ萈펢⠯矗Ớꅐ\ueb93௲瘟庻➋좐쏒謳⹅赡लꥩೋ\uf495ꖆ", c3, "\u0000\u0000\u0000\u0000", i83, "씑淨┮າ", objArr15);
                                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                                    Object[] objArr16 = new Object[1];
                                    j(new int[]{99, 14, 153, 0}, false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001", objArr16);
                                    Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    j(new int[]{113, 30, 0, 25}, false, "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", objArr17);
                                    Class<?> cls4 = Class.forName((String) objArr17[0]);
                                    char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                                    int i84 = -(-(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                                    int i85 = (i84 ^ (-1)) + (i84 << 1);
                                    Object[] objArr18 = new Object[1];
                                    h("휁\uee1eﬦ\udeefᒪ䨺쟓囀៕홟", cResolveSizeAndState, "\u0000\u0000\u0000\u0000", i85, "啮蝖ॲ\udb29", objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i86 = 0;
                                    while (i86 < length) {
                                        Object obj = objArr19[i86];
                                        int i87 = -(ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                                        int i88 = -(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                        int i89 = (i88 * 398) - (-988397204);
                                        int i90 = ~i88;
                                        int i91 = ~((~iFreeMemory) | i90);
                                        int i92 = z;
                                        int i93 = ~((i90 ^ 1646077353) | (i90 & 1646077353));
                                        int i94 = -(-(((i91 ^ i93) | (i93 & i91) | (~((~iFreeMemory) | 1646077353))) * (-397)));
                                        int i95 = (i89 & i94) + (i94 | i89);
                                        int i96 = ~i88;
                                        int i97 = i95 + ((~((i96 & 1646077353) | (i96 ^ 1646077353))) * (-397));
                                        int i98 = ~((i90 ^ 1646077353) | (i90 & 1646077353));
                                        int i99 = (i98 & iFreeMemory) | (iFreeMemory ^ i98);
                                        int i100 = ~(i88 | (-1646077354));
                                        int i101 = ((i99 & i100) | (i99 ^ i100)) * 397;
                                        int i102 = (i97 & i101) + (i101 | i97);
                                        Object[] objArr20 = new Object[1];
                                        h("ꒌꡱ⌔쬐变", (char) ((i87 & 34703) + (i87 | 34703)), "\u0000\u0000\u0000\u0000", i102, "ꢬᴥ蹢䶇", objArr20);
                                        try {
                                            Object[] objArr21 = {(String) objArr20[i92]};
                                            Object[] objArr22 = new Object[1];
                                            j(new int[]{143, 37, i92, 29}, i92, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", objArr22);
                                            Class<?> cls5 = Class.forName((String) objArr22[i92]);
                                            Object[] objArr23 = new Object[1];
                                            j(new int[]{180, 11, 12, i92}, true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", objArr23);
                                            Object objInvoke3 = cls5.getMethod((String) objArr23[i92], String.class).invoke(null, objArr21);
                                            try {
                                                Object[] objArr24 = new Object[1];
                                                j(new int[]{191, 28, 0, 9}, false, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001", objArr24);
                                                Class<?> cls6 = Class.forName((String) objArr24[0]);
                                                char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                                                int i103 = -(-(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                                                int i104 = ((i103 | (-197181122)) << 1) - (i103 ^ (-197181122));
                                                Object[] objArr25 = new Object[1];
                                                h("\ud87b씼\u206c貊킋봔콃ޗ鋴ꑸｅ", longPressTimeout, "\u0000\u0000\u0000\u0000", i104, "㾝㽁飴䡯", objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr25[0], null).invoke(obj, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    j(new int[]{143, 37, 0, 29}, false, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000", objArr27);
                                                    Class<?> cls7 = Class.forName((String) objArr27[0]);
                                                    Object[] objArr28 = new Object[1];
                                                    j(new int[]{219, 19, 0, 0}, false, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001", objArr28);
                                                    Object objInvoke4 = cls7.getMethod((String) objArr28[0], InputStream.class).invoke(objInvoke3, objArr26);
                                                    int i105 = 0;
                                                    while (i105 < 2) {
                                                        Object obj2 = objArr3[i105];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            h("玾䩍譗随\u0cfa\ue186듬꒿㑡꾓ⴎ㖿柘戶揪\ue384윎\u1aef탕ᰵﲘ㞈撽뫑頷\ufd90䦒\uf87f釧ơ瞜儉㚱觖", (char) View.MeasureSpec.makeMeasureSpec(0, 0), "\u0000\u0000\u0000\u0000", ExpandableListView.getPackedPositionGroup(0L), "鯎\ue940恳ą", objArr29);
                                                            Class<?> cls8 = Class.forName((String) objArr29[0]);
                                                            Object[] objArr30 = new Object[1];
                                                            j(new int[]{238, 23, 0, 22}, false, "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", objArr30);
                                                            if (obj2.equals(cls8.getMethod((String) objArr30[0], null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i2}, new int[]{(~(i2 & 1)) & (i2 | 1)}, null, new int[1]};
                                                                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                                                                int i106 = ((367823310 + (((~((-10487874) | iUptimeMillis)) | (~(717225571 | iUptimeMillis))) * 69)) + (((~(iUptimeMillis | 179726913)) | ((~((-547986532) | iUptimeMillis)) | 537498658)) * (-69))) - 1207408128;
                                                                int iNextInt2 = new Random().nextInt();
                                                                int i107 = i106 * 984;
                                                                int i108 = ((-31440) & i107) + (i107 | (-31440));
                                                                int i109 = ~i106;
                                                                int i110 = ((i109 & 16) | (i109 ^ 16)) * 983;
                                                                int i111 = (i108 & i110) + (i110 | i108);
                                                                int i112 = ~i106;
                                                                int i113 = ~iNextInt2;
                                                                int i114 = ~((i112 & i113) | (i112 ^ i113));
                                                                int i115 = (i111 - (~(((i114 & (-17)) | ((-17) ^ i114)) * (-983)))) - 1;
                                                                int i116 = ~((~iNextInt2) | (-17));
                                                                int i117 = ~((-17) | i106);
                                                                int i118 = -(-(((i116 & i117) | (i116 ^ i117)) * 983));
                                                                int i119 = -(-(((i115 | i118) << 1) - (i118 ^ i115)));
                                                                int i120 = ((i3 | i119) << 1) - (i119 ^ i3);
                                                                int i121 = i120 << 13;
                                                                int i122 = (i121 | i120) & (~(i120 & i121));
                                                                int i123 = i122 >>> 17;
                                                                int i124 = ((~i122) & i123) | ((~i123) & i122);
                                                                ((int[]) objArr31[3])[0] = i124 ^ (i124 << 5);
                                                                return objArr31;
                                                            }
                                                            int i125 = (i105 & (-16)) + (i105 | (-16));
                                                            i105 = ((i125 | 17) << 1) - (i125 ^ 17);
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i86 = (((i86 | (-3)) << 1) - (i86 ^ (-3))) + 4;
                                                    z = false;
                                                } catch (Throwable th3) {
                                                    Throwable cause2 = th3.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th3;
                                                }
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
                                } catch (Throwable th6) {
                                    Throwable cause5 = th6.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                Throwable cause6 = th7.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            Throwable cause7 = th8.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        Throwable cause8 = th9.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th9;
                    }
                } catch (Throwable th10) {
                    Throwable cause9 = th10.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th10;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            c2 = 3;
        }
        Object[] objArr32 = new Object[4];
        objArr32[0] = new int[]{i2};
        objArr32[1] = new int[]{i2};
        objArr32[c2] = new int[1];
        objArr32[2] = null;
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int i126 = ~iElapsedRealtime;
        int i127 = (((~(i126 | (-323783628))) | (~((-1051497073) | i126)) | 302809664) * (-397)) + 1296952432 + ((iElapsedRealtime | (-769661372)) * 397);
        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
        int i128 = i127 * 829;
        int i129 = -(-(i3 * 829));
        int i130 = (i128 & i129) + (i128 | i129);
        int i131 = ~i127;
        int i132 = ~i3;
        int i133 = ~((i131 & i132) | (i131 ^ i132));
        int i134 = ~iUptimeMillis2;
        int i135 = ~((i134 ^ i127) | (i134 & i127) | i3);
        int i136 = (i130 - (~(((i133 & i135) | (i133 ^ i135)) * (-828)))) - 1;
        int i137 = (i127 ^ i3) | (i127 & i3);
        int i138 = -(-(((i134 & i137) | (i137 ^ i134)) * (-828)));
        int i139 = (i136 ^ i138) + ((i138 & i136) << 1);
        int i140 = (~(i127 | i3)) * 828;
        int i141 = (i139 & i140) + (i140 | i139);
        int i142 = i141 << 13;
        int i143 = (i142 & (~i141)) | ((~i142) & i141);
        int i144 = i143 >>> 17;
        int i145 = (i143 | i144) & (~(i143 & i144));
        ((int[]) objArr32[c2])[0] = i145 ^ (i145 << 5);
        return objArr32;
    }

    private static void h(String str, char c2, String str2, int i2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        int i3 = 2;
        Object obj = null;
        if (str != null) {
            int i4 = $10 + 111;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        h hVar = new h();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 47) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(839 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), 16 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) ((TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) (-1);
                    objE2 = e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 1199, Gravity.getAbsoluteGravity(i5, i5) + 18, (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 1884845281, false, $$c((byte) 8, b2, (byte) (b2 + 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b3 = (byte) (-1);
                    objE3 = e.a(2138 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5), 20 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -668933860, false, $$c((byte) 9, b3, (byte) (b3 + 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr2[iIntValue2] * 32718;
                char c3 = cArr3[iIntValue];
                int i12 = i3;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objE4 = e.a(2040 - ExpandableListView.getPackedPositionType(0L), 'D' - AndroidCharacter.getMirror('0'), (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 1325999519, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                }
                obj = null;
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i13 = hVar.d;
                cArr4[i13] = (char) (((((long) (c4 ^ cArr[i13])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) d) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                length3 = length3;
                i3 = i12;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{120, 33, -85, -3};
        $$b = 80;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e1 A[PHI: r9
  0x00e1: PHI (r9v4 char) = (r9v3 char), (r9v16 char) binds: [B:34:0x00df, B:31:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fd A[Catch: all -> 0x01f4, TryCatch #0 {all -> 0x01f4, blocks: (B:14:0x0042, B:16:0x0055, B:18:0x008c, B:42:0x0147, B:44:0x0162, B:45:0x0198, B:48:0x01ac, B:50:0x01bf, B:51:0x01ea, B:36:0x00e5, B:38:0x00fd, B:39:0x0134), top: B:81:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    /* JADX WARN: Code duplicated, block: B:44:0x0162 A[Catch: all -> 0x01f4, TryCatch #0 {all -> 0x01f4, blocks: (B:14:0x0042, B:16:0x0055, B:18:0x008c, B:42:0x0147, B:44:0x0162, B:45:0x0198, B:48:0x01ac, B:50:0x01bf, B:51:0x01ea, B:36:0x00e5, B:38:0x00fd, B:39:0x0134), top: B:81:0x0042 }] */
    private static void j(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        float f;
        int i2;
        char[] cArr;
        char c2;
        Object objE;
        Object objE2;
        int length;
        char[] cArr2;
        int i3;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i4 = 0;
        int i5 = iArr[0];
        int i10 = 1;
        int i11 = iArr[1];
        int i12 = 2;
        int i13 = iArr[2];
        int i14 = iArr[3];
        char[] cArr3 = b;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i15 = $11 + 33;
            $10 = i15 % 128;
            if (i15 % 2 != 0) {
                length = cArr3.length;
                cArr2 = new char[length];
                i3 = 1;
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
                i3 = 0;
            }
            f = 0.0f;
            while (i3 < length) {
                try {
                    int i16 = i12;
                    Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                    Object objE3 = e.e(150973853);
                    if (objE3 == null) {
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (-b2);
                        objE3 = e.a((TypedValue.complexToFloat(i4) > 0.0f ? 1 : (TypedValue.complexToFloat(i4) == 0.0f ? 0 : -1)) + 1934, 20 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ViewConfiguration.getTouchSlop() >> 8), -1365535612, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i3++;
                    i12 = i16;
                    bArr = bArr;
                    i4 = 0;
                    i10 = 1;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        } else {
            f = 0.0f;
        }
        byte[] bArr2 = bArr;
        int i17 = i12;
        char[] cArr4 = new char[i11];
        System.arraycopy(cArr3, i5, cArr4, 0, i11);
        if (bArr2 != null) {
            char[] cArr5 = new char[i11];
            sVar.e = 0;
            $11 = ($10 + 53) % 128;
            char c3 = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i11) {
                    break;
                }
                int i19 = $11 + 55;
                $10 = i19 % 128;
                if (i19 % 2 != 0) {
                    c2 = 1;
                    if (bArr2[i18] == 1) {
                        char c4 = cArr4[i18];
                        Object[] objArr3 = new Object[i17];
                        objArr3[c2] = Integer.valueOf(c3);
                        objArr3[0] = Integer.valueOf(c4);
                        objE = e.e(-755456832);
                        if (objE == null) {
                            int iResolveSize = 1659 - View.resolveSize(0, 0);
                            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                            char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                            byte b4 = (byte) (-$$a[3]);
                            byte b5 = (byte) (b4 - 4);
                            objE = e.a(iResolveSize, maximumFlingVelocity, modifierMetaStateMask, 1956421081, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                        }
                        cArr5[i18] = ((Character) ((Method) objE).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr4[i18]), Integer.valueOf(c3)};
                        objE2 = e.e(511204739);
                        if (objE2 == null) {
                            int i20 = 1621 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1));
                            int fadingEdgeLength = 18 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            byte length2 = (byte) $$a.length;
                            byte b10 = (byte) (length2 - 5);
                            objE2 = e.a(i20, fadingEdgeLength, scrollDefaultDelay, -1206098790, false, $$c(length2, b10, (byte) (b10 + 1)), new Class[]{cls, cls});
                        }
                        cArr5[i18] = ((Character) ((Method) objE2).invoke(null, objArr4)).charValue();
                    }
                } else {
                    c2 = 1;
                    if (bArr2[i18] == 1) {
                        char c5 = cArr4[i18];
                        Object[] objArr5 = new Object[i17];
                        objArr5[c2] = Integer.valueOf(c3);
                        objArr5[0] = Integer.valueOf(c5);
                        objE = e.e(-755456832);
                        if (objE == null) {
                            int iResolveSize2 = 1659 - View.resolveSize(0, 0);
                            int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                            char modifierMetaStateMask2 = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                            byte b11 = (byte) (-$$a[3]);
                            byte b12 = (byte) (b11 - 4);
                            objE = e.a(iResolveSize2, maximumFlingVelocity2, modifierMetaStateMask2, 1956421081, false, $$c(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls});
                        }
                        cArr5[i18] = ((Character) ((Method) objE).invoke(null, objArr5)).charValue();
                    } else {
                        Object[] objArr6 = {Integer.valueOf(cArr4[i18]), Integer.valueOf(c3)};
                        objE2 = e.e(511204739);
                        if (objE2 == null) {
                            int i21 = 1621 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1));
                            int fadingEdgeLength2 = 18 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                            char scrollDefaultDelay2 = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                            byte length3 = (byte) $$a.length;
                            byte b13 = (byte) (length3 - 5);
                            objE2 = e.a(i21, fadingEdgeLength2, scrollDefaultDelay2, -1206098790, false, $$c(length3, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                        }
                        cArr5[i18] = ((Character) ((Method) objE2).invoke(null, objArr6)).charValue();
                    }
                }
                c3 = cArr5[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a((ViewConfiguration.getTapTimeout() >> 16) + 421, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 55, (char) (Process.myTid() >> 22), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                i17 = 2;
            }
            $11 = ($10 + 65) % 128;
            cArr4 = cArr5;
        }
        if (i14 > 0) {
            int i22 = $11 + 13;
            $10 = i22 % 128;
            if (i22 % 2 != 0) {
                char[] cArr6 = new char[i11];
                System.arraycopy(cArr4, 0, cArr6, 1, i11);
                System.arraycopy(cArr6, 1, cArr4, i11 >>> i14, i14);
                System.arraycopy(cArr6, i14, cArr4, 0, i11 * i14);
            } else {
                char[] cArr7 = new char[i11];
                System.arraycopy(cArr4, 0, cArr7, 0, i11);
                int i23 = i11 - i14;
                System.arraycopy(cArr7, 0, cArr4, i23, i14);
                System.arraycopy(cArr7, i14, cArr4, 0, i23);
            }
        }
        if (z) {
            int i24 = $10 + 95;
            $11 = i24 % 128;
            if (i24 % 2 == 0) {
                cArr = new char[i11];
                i2 = 0;
            } else {
                i2 = 0;
                cArr = new char[i11];
            }
            while (true) {
                sVar.e = i2;
                int i25 = sVar.e;
                if (i25 >= i11) {
                    break;
                }
                $11 = ($10 + 81) % 128;
                cArr[i25] = cArr4[(i11 - i25) - 1];
                i2 = i25 + 1;
            }
            cArr4 = cArr;
        }
        if (i13 > 0) {
            sVar.e = 0;
            while (true) {
                int i26 = sVar.e;
                if (i26 >= i11) {
                    break;
                }
                cArr4[i26] = (char) (cArr4[i26] - iArr[2]);
                sVar.e = i26 + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    @Override // com.assaabloy.seos.access.domain.SymmetricKeysetObject
    protected List<SymmetricKey> keys(EncryptionAlgorithm encryptionAlgorithm) {
        int i2 = c + 37;
        i = i2 % 128;
        int i3 = i2 % 2;
        SymmetricKey symmetricKey = this.sharedSecret;
        if (i3 != 0) {
            return Collections.singletonList(symmetricKey);
        }
        Collections.singletonList(symmetricKey);
        throw null;
    }
}
