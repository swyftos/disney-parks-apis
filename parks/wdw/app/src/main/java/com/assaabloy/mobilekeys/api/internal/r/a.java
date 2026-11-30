package com.assaabloy.mobilekeys.api.internal.r;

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
import com.assaabloy.mobilekeys.api.Region;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.tsm.Environment;
import com.assaabloy.mobilekeys.common.invitation.InvitationCode;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class a extends Environment {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final a a;
    private static final a b;
    public static final List<Environment> c;
    private static final a d;
    private static final a e;
    private static final a f;
    private static char g;
    private static int h;
    private static long i;
    private static long j;
    private static int k;
    private static int m;
    private static int n;
    private static int o;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, byte r6, int r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.a.$$a
            int r7 = r7 + 107
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r5 = r5 * 4
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r6 = r6 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            int r3 = r3 + 1
            r4 = r0[r6]
        L28:
            int r4 = -r4
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.a.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        m = 0;
        n = 1;
        k = 0;
        o = 1;
        e();
        Object[] objArr = new Object[1];
        p("\uf09f㨖絜楪\uf0f7킍ꣶ꧗子겇ﳩ\u05ccꞃ研偧煀\uf386푁ꐼ괊币ꎺ梨ڸꩁ翹䷸牾\uf698쬣ꅳ긳䋞Ꝯ\uf53bᯢ괌狷亃瞴殺컼ꉇꍡ䖫騾\uf613ὡ釥癰䯚䢤ﰛ췛龓꒙䡠餝\uf359၁钣畲䜟䰍\ue0ed삌飝맞䭰", -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        l(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "䱮询፲폅", (char) (35187 - Drawable.resolveOpacity(0, 0)), "啯妆猊ຉ", objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        l((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1968954907, "\u0000\u0000\u0000\u0000", "㏺\u2d26\udb7a碱犤瞺肝ਂ옳∹ᗉ볆＃퓥锰\uf7de蔱騁뫔삊\uf04d浪䏽薊\ue72fᔴ䉴\udb2c巴㻄揋掐兢髗벵묞儑\uedb5እᔚJ跈䲺䱴鉓\ue8fa╶쀩㟫촴ᚙ", (char) View.resolveSizeAndState(0, 0, 0), "\ue681ꐡ㚊魝", objArr3);
        a aVar = new a(strIntern, strIntern2, 1, ((String) objArr3[0]).intern());
        d = aVar;
        Object[] objArr4 = new Object[1];
        l(109584193 - Color.red(0), "\u0000\u0000\u0000\u0000", "ҡꋎ뵑榯\uf065⬱ﴮǱ闟㯛鵧릯⺟黰ኮ᪫畓먣慪\udd92髩ꮱꂇ흿ᢡ쁱盃肊靔⧫뾭쌥镫嫯ય㻧醻篻\u1adcㄽꂮ\uf0ceꚷ汬唻흺冑쟙餂㴙畎\uf685砾⎨\ueca0쁻\uf524\uf249箍㬝⬄㔏㾽ᭂ苦", (char) (32789 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "䅹蠟ᐆ\ue280", objArr4);
        String strIntern3 = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        p("᧶\uf835\ue0df༞ᦢ\u12bf㕲쾧", View.combineMeasuredStates(0, 0) + 1, objArr5);
        String strIntern4 = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        l((-1968954906) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "\u0000\u0000\u0000\u0000", "㏺\u2d26\udb7a碱犤瞺肝ਂ옳∹ᗉ볆＃퓥锰\uf7de蔱騁뫔삊\uf04d浪䏽薊\ue72fᔴ䉴\udb2c巴㻄揋掐兢髗벵묞儑\uedb5እᔚJ跈䲺䱴鉓\ue8fa╶쀩㟫촴ᚙ", (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), "\ue681ꐡ㚊魝", objArr6);
        a aVar2 = new a(strIntern3, strIntern4, 2, ((String) objArr6[0]).intern());
        e = aVar2;
        Object[] objArr7 = new Object[1];
        p("㶍䌉箁\ue21b㷥ꦒ긫⊦陂햘勤躽檑ċ嚡侀㻉굆ꋲ♮錛\udab9］跋朏ۿ䭤豈㮌눲Ꞣ╅迌\ude63\uf3f0郄怌வ䡌ﳗ㑰럠꒗⠝袬\ue360\uf0d9鑛峭༥䴧쎈ㄼ듘饜⿶蕮\ue000\uf59f鬑妠ౌ䇑읧ⷪ릟鹌", -TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr7);
        String strIntern5 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        l(Color.green(0) + 712283889, "\u0000\u0000\u0000\u0000", "흻\uf0d2\ue049", (char) (24729 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\uf137璖頪끠", objArr8);
        String strIntern6 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        l((-1968954906) - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0000\u0000\u0000\u0000", "㏺\u2d26\udb7a碱犤瞺肝ਂ옳∹ᗉ볆＃퓥锰\uf7de蔱騁뫔삊\uf04d浪䏽薊\ue72fᔴ䉴\udb2c巴㻄揋掐兢髗벵묞儑\uedb5እᔚJ跈䲺䱴鉓\ue8fa╶쀩㟫촴ᚙ", (char) ((-16777216) - Color.rgb(0, 0, 0)), "\ue681ꐡ㚊魝", objArr9);
        a aVar3 = new a(strIntern5, strIntern6, 3, ((String) objArr9[0]).intern());
        a = aVar3;
        Object[] objArr10 = new Object[1];
        l(196676188 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0000\u0000\u0000\u0000", "닒뮪팒ઌ馺땒ቱ䤗⧬\udbbeㅜ\udc2b䷿匷鲯㥾쓁鄯谯谿ニ宜\uf6bd料\uf440晓\ue74f馞በ䫟ᥒ䒕掦\ue5ad嫿ꮣ靣\uf7aaᴇ⿉쵛寵\ua4c8尒䫄徱럧\ueecf칆蠊圚堘㎉艺䞳᚛島鸸⎩㑫荽", (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "峿뤊븋麣", objArr10);
        String strIntern7 = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        l((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, "\u0000\u0000\u0000\u0000", "至ض\uef5f\uf669⹒옵䋔杂\u31ed䃃", (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), "蟌ৢ髕䚮", objArr11);
        String strIntern8 = ((String) objArr11[0]).intern();
        Object[] objArr12 = new Object[1];
        l(Color.rgb(0, 0, 0) - 1952177690, "\u0000\u0000\u0000\u0000", "㏺\u2d26\udb7a碱犤瞺肝ਂ옳∹ᗉ볆＃퓥锰\uf7de蔱騁뫔삊\uf04d浪䏽薊\ue72fᔴ䉴\udb2c巴㻄揋掐兢髗벵묞儑\uedb5እᔚJ跈䲺䱴鉓\ue8fa╶쀩㟫촴ᚙ", (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), "\ue681ꐡ㚊魝", objArr12);
        a aVar4 = new a(strIntern7, strIntern8, 6, ((String) objArr12[0]).intern());
        b = aVar4;
        Object[] objArr13 = new Object[1];
        l((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "\u0000\u0000\u0000\u0000", "ၯ鹼㯊镤뺴㘱⺛歹欝⫣㝃ၾ䟭좨㨡⼴\uf62c깭\"丒̩皉௭\uddfa\uf6d9\ueade쑘怓岸昺▖熲૯\u0bfd霝㻹歷㶂㋂䷏釐ﮮ䞭\udbcbᰈ핾㛬빺\uebdb은", (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), "圆燻쟓壳", objArr13);
        String strIntern9 = ((String) objArr13[0]).intern();
        Object[] objArr14 = new Object[1];
        l(712283889 - View.MeasureSpec.getMode(0), "\u0000\u0000\u0000\u0000", "흻\uf0d2\ue049", (char) (24728 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), "\uf137璖頪끠", objArr14);
        String strIntern10 = ((String) objArr14[0]).intern();
        Object[] objArr15 = new Object[1];
        l((ViewConfiguration.getEdgeSlop() >> 16) + 2003779738, "\u0000\u0000\u0000\u0000", "\ue68fﭧ嘴垧蘑혶떃除噮ත㮗ﶄ胣\u0b5e鄵㍅᭵揩隬\u09c5䉱▙\uf112屉ꗐ⥧폷ᗩ믙嘪펄ၧ㟿쵶↿験嚡沈\ueb0d偁λꏭ錍ℌ\uf6efＱꞃ⇒\uef42舠鷰", (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "骟潀衷铃", objArr15);
        a aVar5 = new a(strIntern9, strIntern10, ((String) objArr15[0]).intern(), Region.CN);
        f = aVar5;
        c = Collections.unmodifiableList(Arrays.asList(Environment.PROD, Environment.INTEGRATION, aVar4, aVar, aVar2, aVar3, aVar5, Environment.PROD_CN));
        int i2 = n + 19;
        m = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private a(String str, String str2, int i2, String str3) {
        super(str, str2, i2, str3);
    }

    private static void b(int i2, Environment environment) throws ApiException {
        int i3 = o + 39;
        k = i3 % 128;
        if (i3 % 2 != 0) {
            environment.code();
            throw null;
        }
        if (i2 != environment.code()) {
            throw new ApiException(InternalErrorCode.UNKNOWN_INVITATION_CODE, null);
        }
        int i4 = k + 29;
        o = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static Environment c(int i2, Region region) throws Throwable {
        if (i2 == 4) {
            Object[] objArr = new Object[1];
            l(1172067674 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u0000\u0000\u0000\u0000", "볕੪뒁㡺듫\ueea7\uf8c8渨盶腐뀁儽뫆낶畔ഇ䚠㍟拉푵鱆ᾀ⊔惕ヽ挿⭆⣞盁쎥頮ꆄ⍺写뷢ｾ㜔쓍亩ꪾﰥ\uefe1\uefce〬\ue9f0嫿ꭈⶳ麻谜\uf3df\ue07d쪪ꂂ\uf454蜁鹢ߢꆉ뵮\uf156\ue97e⍋ꥠ봗玀⚔꿄\ude4f꭪돨洣㙀鰌꤃ﺶಅ逗貰\ue365⒳쾷ᛍ랻檏絥䊴穙ⅻံ㮻ꊜꄇ⬂\uda69⇏\uee77", (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1552), "娦\udc55၅ꈆ", objArr);
            throw new IllegalArgumentException(((String) objArr[0]).intern());
        }
        if (i2 < 0 || i2 > 15) {
            Object[] objArr2 = new Object[1];
            l(2107327930 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "㌳䆇ल\ue076햦笸鹌受錑뉶쁫챑ඵ뜴\ue9bf学긩\uf77d爯ᶩ弉鋞娡쫴𧻓䐰ꇱ猪ｂ扃様뾗鹆ﴸ誒汣巐䳱朚퐄檊", (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16491), "뮆魅歽݀", objArr2);
            throw new IllegalArgumentException(((String) objArr2[0]).intern());
        }
        Environment environment = null;
        for (Environment environment2 : c) {
            o = (k + 23) % 128;
            if (environment2.code() == i2 && environment2.region() == region) {
                o = (k + 9) % 128;
                environment = environment2;
            }
        }
        if (environment != null) {
            o = (k + 61) % 128;
            return environment;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr3 = new Object[1];
        l((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, "\u0000\u0000\u0000\u0000", "ꫨ\ue1ef䔂\uf3ab쁭溭\uf04e䦕勦쐠喡왭ﾊ牃ꫨ\udc03洺都\uec25ꆜἤ퉔彖⧊\u0ab4\ue8cb訍Ṩퟗ崭\uf5e0蜚", (char) (26553 - ImageFormat.getBitsPerPixel(0)), "䦯\ufb10뫇퍧", objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(i2);
        Object[] objArr4 = new Object[1];
        p("늩\u0fea↜랩늉\ue523\uf462眖ᥰ餦ꁯ\udb4f\ue5bf䶷೪", 1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr4);
        sb.append(((String) objArr4[0]).intern());
        sb.append(region);
        throw new IllegalArgumentException(sb.toString());
    }

    public static Environment d(String str) {
        Environment environment = Environment.NONE;
        for (Environment environment2 : c) {
            k = (o + 95) % 128;
            if (environment2.url().equals(str)) {
                k = (o + 17) % 128;
                environment = environment2;
            }
        }
        return environment;
    }

    public static Environment e(String str, Region region) {
        Environment environment = Environment.NONE;
        for (Environment environment2 : c) {
            if (environment2.displayName().equals(str) && environment2.region() == region) {
                k = (o + 97) % 128;
                environment = environment2;
            }
        }
        return environment;
    }

    static void init$0() {
        $$a = new byte[]{102, -23, -93, -18};
        $$b = 26;
    }

    private static void l(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            charArray = str2.toCharArray();
            $11 = ($10 + 3) % 128;
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        boolean z = true;
        if (str != null) {
            $11 = ($10 + 1) % 128;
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
        int i3 = 0;
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        int i4 = 2;
        cArr4[2] = (char) (cArr4[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(((Process.getThreadPriority(i3) + 20) >> 6) + 840, 16 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (59307 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i3;
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (Process.myTid() >> 22), 19 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 1884845281, false, $$c(b2, b3, (byte) (b3 | 6)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[z] = Integer.valueOf(i5);
                objArr4[i3] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i3;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 2138, 20 - Color.green(i3), (char) (KeyEvent.getMaxKeyCode() >> 16), -668933860, false, $$c(b4, b5, (byte) (b5 + 5)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i10 = cArr3[iIntValue2] * 32718;
                char c3 = cArr4[iIntValue];
                int i11 = i4;
                Object[] objArr5 = new Object[i11];
                objArr5[z] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i10);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 20 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) Color.green(0), 1325999519, false, $$c(b10, b11, (byte) (b11 | 14)), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i12 = hVar.d;
                cArr5[i12] = (char) (((((long) (c4 ^ cArr[i12])) ^ (i ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) h) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) g) ^ (-5063132714524906105L)))));
                hVar.d = i12 + 1;
                z = z;
                i4 = i11;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    private static void p(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i3 = $11 + 79;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                charArray = str.toCharArray();
                int i4 = 52 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(j ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i5 = qVar.b;
            if (i5 >= cArrA.length) {
                break;
            }
            $10 = ($11 + 107) % 128;
            int i10 = i5 - 4;
            qVar.e = i10;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i5] ^ cArrA[i5 % 4]), Long.valueOf(i10), Long.valueOf(j)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int size = 1982 - View.MeasureSpec.getSize(0);
                    int iBlue = Color.blue(0) + 19;
                    char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(size, iBlue, c2, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2078, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 21, (char) (View.getDefaultSize(0, 0) + 56878), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        String str2 = new String(cArrA, 4, cArrA.length - 4);
        int i11 = $11 + 69;
        $10 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private a(String str, String str2, String str3, Region region) {
        super(str, str2, 3, str3, region);
    }

    public static void e(Environment environment, EndpointInfo endpointInfo) throws ApiException {
        int i2 = o + 115;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            endpointInfo.isPersonalized();
            throw null;
        }
        if (endpointInfo.isPersonalized() && ((com.assaabloy.mobilekeys.api.internal.h) endpointInfo).b() != environment.code()) {
            throw new ApiException(InternalErrorCode.UNKNOWN_INVITATION_CODE, null);
        }
        int i3 = o + 107;
        k = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public static void b(Environment environment, String str) throws ApiException {
        k = (o + 49) % 128;
        b(InvitationCode.environmentFromCode(str), environment);
        o = (k + 113) % 128;
    }

    public static Environment d(String str, Region region) throws Throwable {
        int i2 = k + 107;
        o = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Environment environmentC = c(InvitationCode.environmentFromCode(str), region);
                k = (o + 79) % 128;
                return environmentC;
            }
            c(InvitationCode.environmentFromCode(str), region);
            throw null;
        } catch (IllegalArgumentException unused) {
            throw new ApiException(InternalErrorCode.UNKNOWN_INVITATION_CODE, null);
        }
    }

    static void e() {
        i = -5063132714524906105L;
        h = 739601799;
        g = (char) 20934;
        j = 3466509822707551760L;
    }
}
