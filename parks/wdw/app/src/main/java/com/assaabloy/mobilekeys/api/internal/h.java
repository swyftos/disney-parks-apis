package com.assaabloy.mobilekeys.api.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.EndpointOptionFlags;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.api.util.InputValidator;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.assaabloy.seos.access.domain.EndpointParameters;
import com.assaabloy.seos.access.domain.SelectionResult;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class h extends n implements EndpointInfo {
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int p;
    private static long q;
    private static char r;
    private static int u;
    private static int v;
    private static int w;
    private static int x;
    private static long y;
    private final boolean a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final EncryptionAlgorithm k;
    private final String l;
    private final HashAlgorithm m;
    private final EndpointOptionFlags n;
    private final String o;
    private String s;
    private final Environment t;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r5, short r6, short r7) {
        /*
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.h.$$c
            int r5 = r5 + 107
            int r6 = r6 * 4
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L15
            r4 = r6
            r5 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r7
            r7 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            int r5 = r5 + 1
            int r3 = r3 + 1
            r4 = r0[r5]
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.h.$$e(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        u = 0;
        v = 1;
        x = 0;
        w = 1;
        d();
        KeyEvent.normalizeMetaState(0);
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        u = (v + 61) % 128;
    }

    public h(t tVar, Environment environment, EndpointParameters endpointParameters, SelectionResult selectionResult, String str, com.assaabloy.mobilekeys.api.internal.b.a aVar) throws Throwable {
        this.b = str;
        this.i = InputValidator.nullSafeToString(endpointParameters.allocatedFileSystemSize());
        this.l = InputValidator.nullSafeToString(endpointParameters.remainingTransientObjectSpace());
        this.g = InputValidator.nullSafeToString(endpointParameters.currentTopOfFileSystem());
        this.c = endpointParameters.seosAppletVersion();
        this.h = endpointParameters.fileSystemAppletVersion();
        this.j = endpointParameters.javaCardVersion();
        this.n = new EndpointOptionFlags(endpointParameters.optionFlags());
        this.o = InputValidator.nullSafeToString(endpointParameters.remainingEpromSize());
        this.f = endpointParameters.toolsAppletVersion();
        this.m = selectionResult.hashAlgorithm();
        this.k = selectionResult.encryptionAlgorithm();
        if (tVar.e()) {
            this.a = true;
            this.d = tVar.c();
            this.t = environment;
            c(environment.code());
            this.e = null;
        } else {
            this.a = false;
            this.t = null;
            Object[] objArr = new Object[1];
            z((ViewConfiguration.getJumpTapTimeout() >> 16) + 696914634, "\u0000\u0000\u0000\u0000", "✱", (char) (8577 - Color.green(0)), "쩩訒脩\uf421", objArr);
            this.d = ((String) objArr[0]).intern();
            this.e = null;
        }
        c(aVar.e(this.d));
    }

    private static void A(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 93) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(y ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 21) % 128;
            int i3 = i2 - 4;
            qVar.e = i3;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(y)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 1982;
                    int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                    byte b = (byte) 1;
                    byte b2 = (byte) (b - 1);
                    String str$$e = $$e(b, b2, (byte) (b2 - 1));
                    Class cls = Long.TYPE;
                    objE = e.a(iResolveOpacity, packedPositionChild, cLastIndexOf, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = e.a(2080 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) (56878 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 1600006126, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        h hVar = (h) objArr[0];
        int i = x;
        w = (i + 69) % 128;
        String str = hVar.g;
        int i2 = i + 13;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return str;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i3;
        int i12 = i | i11 | (~i10);
        int i13 = ~i;
        int i14 = (~(i10 | i11)) | (~(i11 | i13));
        int i15 = i3 + i + i5 + ((-92689393) * i2) + (1942122663 * i4);
        int i16 = i15 * i15;
        int i17 = (((-665130586) * i3) - 357761024) + ((-674687396) * i) + (4778405 * i12) + (i13 * (-4778405)) + ((-4778405) * i14) + ((-669908992) * i5) + ((-1056047104) * i2) + ((-742522880) * i4) + ((-592117760) * i16);
        int i18 = (i3 * 1048061654) + 1366922925 + (i * 1048062268) + (i12 * (-307)) + (i13 * 307) + (i14 * 307) + (i5 * 1048061961) + (i2 * 439444615) + (i4 * (-1279783457)) + (i16 * 173867008);
        int i19 = i17 + (i18 * i18 * (-1898250240));
        if (i19 == 1) {
            return a(objArr);
        }
        if (i19 != 2) {
            return i19 != 3 ? e(objArr) : d(objArr);
        }
        h hVar = (h) objArr[0];
        int i20 = w;
        x = (i20 + 119) % 128;
        EndpointOptionFlags endpointOptionFlags = hVar.n;
        x = (i20 + 105) % 128;
        return endpointOptionFlags;
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        String strIntern;
        String strIntern2;
        h hVar = (h) objArr[0];
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        A("ⱙਠⰜ橪ᬍ쎪阮䛑\u0ba6\ufb3d템鹅挰ፊ裤랮媒䫙恽켳뉰扨堇\ue0aa\ue9ec藭㎁㠰셩봭\ueb14偤㣛풇슻槾Ⴗ౹먅", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(hVar.b);
        sb.append('\'');
        Object[] objArr3 = new Object[1];
        z(ImageFormat.getBitsPerPixel(0) + 1, "\u0000\u0000\u0000\u0000", "ᡪ䊫ꤖ旭炄읹\uecdcᓋ潔癝", (char) (ViewConfiguration.getWindowTouchSlop() >> 8), "똙ၪ쏟竉", objArr3);
        sb.append(((String) objArr3[0]).intern());
        Environment environment = hVar.t;
        if (environment != null) {
            int i = x + 121;
            w = i % 128;
            if (i % 2 == 0) {
                environment.displayName();
                throw null;
            }
            strIntern = environment.displayName();
            w = (x + 47) % 128;
        } else {
            Object[] objArr4 = new Object[1];
            z(ViewConfiguration.getWindowTouchSlop() >> 8, "\u0000\u0000\u0000\u0000", "\ue7ac㛵Մ퉎", (char) (57558 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), "\uf34c㋊\ud7a4淠", objArr4);
            strIntern = ((String) objArr4[0]).intern();
        }
        sb.append(strIntern);
        sb.append('\'');
        Object[] objArr5 = new Object[1];
        z(View.MeasureSpec.makeMeasureSpec(0, 0), "\u0000\u0000\u0000\u0000", "禥\u2064衵記\ue866㋄㬠㗌︬嗖", (char) ExpandableListView.getPackedPositionGroup(0L), "〿鼠賢淓", objArr5);
        sb.append(((String) objArr5[0]).intern());
        sb.append(hVar.d);
        sb.append('\'');
        Object[] objArr6 = new Object[1];
        z(ImageFormat.getBitsPerPixel(0) + 1, "\u0000\u0000\u0000\u0000", "䣋˰ꓸꦘḢΥ긊ᗽ\ue552㛻雼턣\uf7c5ᚬ蠚ᦹ┈䶛피ഉ훯众", (char) (ViewConfiguration.getScrollBarSize() >> 8), "摏䗇삌鵰", objArr6);
        sb.append(((String) objArr6[0]).intern());
        sb.append(hVar.c);
        sb.append('\'');
        Object[] objArr7 = new Object[1];
        A("۽፰ۑ哋\udfb7\udab4읳艾℟\ue277\ueffc嫥䦼ਘ뙊猁瀨厀庎", Process.myPid() >> 22, objArr7);
        sb.append(((String) objArr7[0]).intern());
        sb.append(hVar.a);
        Object[] objArr8 = new Object[1];
        z(ViewConfiguration.getScrollBarFadeDuration() >> 16, "\u0000\u0000\u0000\u0000", "↺靁뾘紓ᒫᛖ靐ϔ\u171e℠ᯛ匇", (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), "ꂑ⪤줙߁", objArr8);
        sb.append(((String) objArr8[0]).intern());
        sb.append(hVar.e);
        sb.append('\'');
        Object[] objArr9 = new Object[1];
        A("\uf3ccꙢ\uf3e0轘₍澦᳴絈퐮坳㑣ꗅ벨뼉淇谯蔐\ue699蕁\uf4b5淙츔봜\udb5c㘻", ViewConfiguration.getPressedStateDuration() >> 16, objArr9);
        sb.append(((String) objArr9[0]).intern());
        Environment environment2 = hVar.t;
        if (environment2 != null) {
            strIntern2 = environment2.url();
        } else {
            Object[] objArr10 = new Object[1];
            z((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, "\u0000\u0000\u0000\u0000", "\ue7ac㛵Մ퉎", (char) ((ViewConfiguration.getTapTimeout() >> 16) + 57559), "\uf34c㋊\ud7a4淠", objArr10);
            strIntern2 = ((String) objArr10[0]).intern();
        }
        sb.append(strIntern2);
        sb.append('\'');
        Object[] objArr11 = new Object[1];
        z(ViewConfiguration.getTapTimeout() >> 16, "\u0000\u0000\u0000\u0000", "줔Ԟᵱ홒䉈ꯅ\udfa8꧂붳\uf4feᣑ\u20f9\ueed8⺅춺짋", (char) (30712 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "㫲⤐\uf76a遷", objArr11);
        sb.append(((String) objArr11[0]).intern());
        sb.append(hVar.f);
        sb.append('\'');
        Object[] objArr12 = new Object[1];
        z((-280890049) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "\u0000\u0000\u0000\u0000", "ꃺ瞐䛙\ueaa3㬓㯟뇾\ue2d1శ瀈\u2d9dᇞ殗꺵뾌獊香\uf636坲솭ޗ", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "䂳䇵绯츈", objArr12);
        sb.append(((String) objArr12[0]).intern());
        sb.append(hVar.h);
        sb.append('\'');
        Object[] objArr13 = new Object[1];
        A("鴹唬鴕፬Ť鳨胎岩뫟ꐹ꡷萹퉫䱌\uf1d2귍\uebfbᗋ\u197d핗̗㴵⅃", View.getDefaultSize(0, 0), objArr13);
        sb.append(((String) objArr13[0]).intern());
        sb.append(hVar.j);
        sb.append('\'');
        Object[] objArr14 = new Object[1];
        A("\uf397嵕\uf3bb頄琷钑\u0bad⧷푫걎⌿\uf16a볃䐴窈\ud8bd蕎ᶭ鈙ꀸ涮㔂꩸达㘪튲쇵圱Ẓ\uea2cᤋ", View.getDefaultSize(0, 0), objArr14);
        sb.append(((String) objArr14[0]).intern());
        sb.append(hVar.i);
        sb.append('\'');
        Object[] objArr15 = new Object[1];
        A("ꦉ\udd66ꦥ谟\ued87ᒢᾴ끞蹫Ⱡ㜢棕\ue6dd쐶溘䄻\udf76鶔蘡㦲㞥딧비ᘒ氪劦헢캖䓔樅", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr15);
        sb.append(((String) objArr15[0]).intern());
        sb.append(hVar.g);
        sb.append('\'');
        Object[] objArr16 = new Object[1];
        A("甫㯢甇澩謯\uf226ﰓ훦勖쫷풘\u0e7d㩢⊈账➰ϫ笗斲弖\ueb22厨巤炓납됙㙼ꡮ顬", KeyEvent.getDeadChar(0, 0), objArr16);
        sb.append(((String) objArr16[0]).intern());
        sb.append(hVar.o);
        sb.append('\'');
        Object[] objArr17 = new Object[1];
        z((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 563732754, "\u0000\u0000\u0000\u0000", "婺럣䂣湩\ue816붙鑶喉\u1718퀕\u2e5f툄蟖슏꾰〆韔뉽ᤵ搋ᶨ轢ꃒ\uecf1胵﹛娳暣嗀ӂ秵ⱁΆ", (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), "Ꮶ駡㘡䵡", objArr17);
        sb.append(((String) objArr17[0]).intern());
        sb.append(hVar.l);
        sb.append('\'');
        Object[] objArr18 = new Object[1];
        A("듋묪듧䩘ꦮ狮\ud9ff\uf472錯䨷\uf16f⳼ﮭꉂ꣑ԅ숈ﮃ", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr18);
        sb.append(((String) objArr18[0]).intern());
        sb.append(hVar.n.toString());
        Object[] objArr19 = new Object[1];
        A("郄ᣎ部ഈ䍊턊麨ẇ뜧\ue9d2똑옚\udf83ƥ\uef92\uefef\ue600堲ܝ霫", ExpandableListView.getPackedPositionType(0L), objArr19);
        sb.append(((String) objArr19[0]).intern());
        sb.append(hVar.m);
        Object[] objArr20 = new Object[1];
        z((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), "\u0000\u0000\u0000\u0000", "셵ԟ\ue42c궵횠䓳\ued0d\ue992䭂魪ᄜꃂ⅃屓륑ਯ倫揳탌\uea68娡탯", (char) Drawable.resolveOpacity(0, 0), "뻷\ue20e\udf37᫊", objArr20);
        sb.append(((String) objArr20[0]).intern());
        sb.append(hVar.k);
        sb.append('}');
        return sb.toString();
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        h hVar = (h) objArr[0];
        int i = x;
        w = (i + 71) % 128;
        EncryptionAlgorithm encryptionAlgorithm = hVar.k;
        int i2 = i + 105;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 97 / 0;
        }
        return encryptionAlgorithm;
    }

    static void init$0() {
        $$c = new byte[]{9, 36, 11, -12};
        $$d = 144;
    }

    private static void z(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        $10 = ($11 + 67) % 128;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        int i2 = 2;
        Object obj = null;
        if (str2 != null) {
            int i3 = $10 + 59;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str2.toCharArray();
                throw null;
            }
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            int i4 = $11 + 11;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        com.e.b.h hVar = new com.e.b.h();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        int i5 = 0;
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 839, 16 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (59308 - (ViewConfiguration.getWindowTouchSlop() >> 8)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b = (byte) i5;
                    objE2 = e.a(1199 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5) + 18, (char) KeyEvent.normalizeMetaState(i5), 1884845281, false, $$e((byte) 6, b, (byte) (b - 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b2 = (byte) 5;
                    byte b3 = (byte) (b2 - 5);
                    objE3 = e.a((TypedValue.complexToFloat(i5) > 0.0f ? 1 : (TypedValue.complexToFloat(i5) == 0.0f ? 0 : -1)) + 2138, Color.blue(i5) + 20, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5) + 1), -668933860, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr3[iIntValue2] * 32718;
                int i12 = i2;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b4 = (byte) 0;
                    objE4 = e.a((-16775176) - Color.rgb(0, 0, 0), (ViewConfiguration.getScrollBarSize() >> 8) + 20, (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1), 1325999519, false, $$e((byte) 14, b4, (byte) (b4 - 1)), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c2 = hVar.e;
                cArr3[iIntValue2] = c2;
                int i13 = hVar.d;
                cArr5[i13] = (char) (((((long) (c2 ^ cArr[i13])) ^ (q ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) p) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) r) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                obj = null;
                i2 = i12;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr5);
        $11 = ($10 + 9) % 128;
        objArr[0] = str4;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final boolean equals(Object obj) {
        int i = x + 51;
        int i2 = i % 128;
        w = i2;
        if (i % 2 == 0) {
            throw null;
        }
        if (obj != this) {
            if (!(obj instanceof h)) {
                return false;
            }
            int i3 = i2 + 113;
            x = i3 % 128;
            if (i3 % 2 != 0) {
                toString().equals(obj.toString());
                throw null;
            }
            if (!toString().equals(obj.toString())) {
                return false;
            }
        }
        int i4 = w + 125;
        x = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getAllocatedFileSystemSize() {
        int i = (x + 9) % 128;
        w = i;
        String str = this.i;
        x = (i + 97) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getAvailableTransientObjectSpace() {
        int i = (w + 89) % 128;
        x = i;
        String str = this.l;
        int i2 = i + 41;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getCurrentTopOfFileSystem() {
        Object[] objArr = {this};
        int i = (int) Runtime.getRuntime().totalMemory();
        return (String) c(objArr, -801205032, Process.myPid(), 801205033, Process.myUid(), new Random().nextInt(1413064848), i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return r3.t.url();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r1 = r1 + 19;
        com.assaabloy.mobilekeys.api.internal.h.x = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if ((r1 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r3.t != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r3.t != null) goto L9;
     */
    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getDirectDownloadURL() {
        /*
            r3 = this;
            int r0 = com.assaabloy.mobilekeys.api.internal.h.x
            int r0 = r0 + 113
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.h.w = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L15
            com.assaabloy.mobilekeys.api.tsm.Environment r0 = r3.t
            r2 = 33
            int r2 = r2 / 0
            if (r0 == 0) goto L20
            goto L19
        L15:
            com.assaabloy.mobilekeys.api.tsm.Environment r0 = r3.t
            if (r0 == 0) goto L20
        L19:
            com.assaabloy.mobilekeys.api.tsm.Environment r3 = r3.t
            java.lang.String r3 = r3.url()
            return r3
        L20:
            int r1 = r1 + 19
            int r3 = r1 % 128
            com.assaabloy.mobilekeys.api.internal.h.x = r3
            int r1 = r1 % 2
            r3 = 0
            if (r1 != 0) goto L2c
            return r3
        L2c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.h.getDirectDownloadURL():java.lang.String");
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final EncryptionAlgorithm getEncryptionAlgorithm() {
        Object[] objArr = {this};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return (EncryptionAlgorithm) c(objArr, 1881490825, (int) Process.getElapsedCpuTime(), -1881490825, (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), startUptimeMillis);
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getEndpointAppVersion() {
        int i = (w + 49) % 128;
        x = i;
        String str = this.c;
        int i2 = i + 35;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 61 / 0;
        }
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getFileSystemVersion() {
        int i = w + 1;
        int i2 = i % 128;
        x = i2;
        if (i % 2 != 0) {
            throw null;
        }
        String str = this.h;
        w = (i2 + 91) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final HashAlgorithm getHashAlgorithm() {
        int i = w;
        int i2 = i + 15;
        x = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        HashAlgorithm hashAlgorithm = this.m;
        x = (i + 15) % 128;
        return hashAlgorithm;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getJavaCardVersion() {
        int i = w;
        String str = this.j;
        x = (i + 63) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.n, com.assaabloy.mobilekeys.api.EndpointInfo
    public final Date getLastServerSyncDate() {
        int i = w + 53;
        x = i % 128;
        if (i % 2 != 0) {
            super.getLastServerSyncDate();
            throw null;
        }
        Date lastServerSyncDate = super.getLastServerSyncDate();
        x = (w + 53) % 128;
        return lastServerSyncDate;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getMobileKeysAPIVersion() {
        int i = (x + 73) % 128;
        w = i;
        String str = this.b;
        int i2 = i + 33;
        x = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final EndpointOptionFlags getOptionFlags() {
        Object[] objArr = {this};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        return (EndpointOptionFlags) c(objArr, 687222708, (int) Runtime.getRuntime().freeMemory(), -687222706, (int) SystemClock.uptimeMillis(), (int) SystemClock.uptimeMillis(), iMaxMemory);
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getRemainingSpaceInEPROM() {
        int i = (x + 107) % 128;
        w = i;
        String str = this.o;
        x = (i + 57) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getSeosId() {
        int i = w;
        String str = this.d;
        int i2 = i + 101;
        x = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 10 / 0;
        }
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getServer() {
        int i = (w + 31) % 128;
        x = i;
        Environment environment = this.t;
        if (environment == null) {
            return null;
        }
        int i2 = i + 67;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            environment.displayName();
            throw null;
        }
        String strDisplayName = environment.displayName();
        w = (x + 55) % 128;
        return strDisplayName;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getToolsVersion() {
        int i = w;
        String str = this.f;
        x = (i + 15) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String getUsername() {
        int i = (w + 107) % 128;
        x = i;
        String str = this.e;
        w = (i + 115) % 128;
        return str;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final int hashCode() {
        int i = x + 109;
        w = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if (this.s == null) {
            int iMyUid = Process.myUid();
            this.s = (String) c(new Object[]{this}, 461704625, Thread.activeCount(), -461704622, Thread.activeCount(), (int) Process.getStartElapsedRealtime(), iMyUid);
            x = (w + 43) % 128;
        }
        return this.s.hashCode();
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final boolean isPersonalized() {
        int i = x;
        int i2 = i + 13;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.a;
        int i3 = i + 23;
        w = i3 % 128;
        if (i3 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.EndpointInfo
    public final String toString() {
        x = (w + 107) % 128;
        if (this.s == null) {
            int iMyUid = Process.myUid();
            this.s = (String) c(new Object[]{this}, 461704625, Thread.activeCount(), -461704622, Thread.activeCount(), (int) Process.getStartElapsedRealtime(), iMyUid);
        }
        String str = this.s;
        int i = x + 19;
        w = i % 128;
        if (i % 2 != 0) {
            return str;
        }
        throw null;
    }

    private String c() {
        int iMyUid = Process.myUid();
        return (String) c(new Object[]{this}, 461704625, Thread.activeCount(), -461704622, Thread.activeCount(), (int) Process.getStartElapsedRealtime(), iMyUid);
    }

    static void d() {
        q = -5063132714524906105L;
        p = 739601799;
        r = (char) 16326;
        y = -8463036290873299685L;
    }
}
