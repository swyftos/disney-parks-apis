package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public interface z {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long A;
        private static final /* synthetic */ b[] B;
        private static long C;
        private static int D;
        private static int E;
        private static int H;
        private static int I;
        public static final b a;
        public static final b b;
        public static final b c;
        public static final b d;
        public static final b e;
        public static final b f;
        public static final b g;
        public static final b h;
        public static final b i;
        public static final b j;
        public static final b k;
        public static final b l;
        public static final b m;
        public static final b n;
        public static final b o;
        public static final b p;
        public static final b q;
        public static final b r;
        public static final b s;
        public static final b t;
        public static final b v;
        public static final b w;
        private static b x;
        private static b y;
        private static char[] z;

        @NotNull
        private final String u;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r7, int r8, int r9) {
            /*
                int r8 = r8 * 2
                int r8 = 4 - r8
                int r9 = 111 - r9
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.z.b.$$a
                int r7 = r7 * 2
                int r7 = 1 - r7
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r0
                r5 = r2
                r0 = r9
                r9 = r8
                goto L2b
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r9
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r7) goto L24
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L24:
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r3
                r3 = r0
                r0 = r6
            L2b:
                int r8 = r8 + r0
                int r9 = r9 + 1
                r0 = r9
                r9 = r8
                r8 = r0
                r0 = r3
                r3 = r5
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.z.b.$$c(byte, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            H = 0;
            I = 1;
            D = 0;
            E = 1;
            e();
            Object[] objArr = new Object[1];
            F("郮邻辷魟쒔\ued94揌幱숵ﰪ", View.combineMeasuredStates(0, 0), objArr);
            String strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            G(5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) View.MeasureSpec.getMode(0), ViewConfiguration.getMinimumFlingVelocity() >> 16, objArr2);
            b = new b(strIntern, 0, ((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            F("藣薶ꪤ빌讷ꊷﯣ왞휸\ud939\uf00c欯ₒߓ䖇ᢄ牯", ViewConfiguration.getTouchSlop() >> 8, objArr3);
            String strIntern2 = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            F("㊢㋷㸏⫇ꭟ艿왂ﯟ恙䶒킛嚮音鍸敏┅씎", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr4);
            c = new b(strIntern2, 1, ((String) objArr4[0]).intern());
            Object[] objArr5 = new Object[1];
            F("㮰㯻뵶ꦕ럏黚\uf151쳼楡컸챸憎黅ဇ", ViewConfiguration.getKeyRepeatDelay() >> 16, objArr5);
            String strIntern3 = ((String) objArr5[0]).intern();
            Object[] objArr6 = new Object[1];
            F("㨆㩍쨅\udec6\ue7e0컕㫌ܞ棷릋鱷ꨳ齓杴", ViewConfiguration.getWindowTouchSlop() >> 8, objArr6);
            a = new b(strIntern3, 2, ((String) objArr6[0]).intern());
            Object[] objArr7 = new Object[1];
            F("茾荵\ue2cd\uf62e갟蔊䢦甋퇴酕\ud7ad\ud863♅侽戧", ImageFormat.getBitsPerPixel(0) + 1, objArr7);
            String strIntern4 = ((String) objArr7[0]).intern();
            Object[] objArr8 = new Object[1];
            F("书中߿ጼ\uf715\ude20邬굾\u1c8c瑧貇I\ueb3dꪏ㤍", Color.blue(0), objArr8);
            e = new b(strIntern4, 3, ((String) objArr8[0]).intern());
            Object[] objArr9 = new Object[1];
            G(11 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (7771 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 7 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr9);
            String strIntern5 = ((String) objArr9[0]).intern();
            Object[] objArr10 = new Object[1];
            F("쁵쀾䮌彏⻨ߝ謌뛞銘㠁啨ᯧ攱\ue6fc\ue0f0", (-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr10);
            d = new b(strIntern5, 4, ((String) objArr10[0]).intern());
            Object[] objArr11 = new Object[1];
            G(21 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (32642 - Gravity.getAbsoluteGravity(0, 0)), 17 - Drawable.resolveOpacity(0, 0), objArr11);
            String strIntern6 = ((String) objArr11[0]).intern();
            Object[] objArr12 = new Object[1];
            F("壺墹嵣䦪惈䧶혁\ueb81ਗ⻤᭘䚫ﶯ\uf012껗㕑꽋䖴䆨\ue3d2ድᛂፄ常쑧\uf84d", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr12);
            g = new b(strIntern6, 5, ((String) objArr12[0]).intern());
            Object[] objArr13 = new Object[1];
            F("鼽齮㧞\u2d2c瑾嵳կ㣏췱䩗\u0fde", '0' - AndroidCharacter.getMirror('0'), objArr13);
            String strIntern7 = ((String) objArr13[0]).intern();
            Object[] objArr14 = new Object[1];
            G(Color.rgb(0, 0, 0) + 16777223, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 'W' - AndroidCharacter.getMirror('0'), objArr14);
            i = new b(strIntern7, 6, ((String) objArr14[0]).intern());
            Object[] objArr15 = new Object[1];
            F("蜥蝵뤾귝ԵⰫᮤ★헲쪭纐譢≜ᑑ쬈\uf8d2炤ꇼ⑯", KeyEvent.getDeadChar(0, 0), objArr15);
            String strIntern8 = ((String) objArr15[0]).intern();
            Object[] objArr16 = new Object[1];
            G(Drawable.resolveOpacity(0, 0) + 15, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 46 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr16);
            h = new b(strIntern8, 7, ((String) objArr16[0]).intern());
            Object[] objArr17 = new Object[1];
            G((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 22, (char) (27951 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 61, objArr17);
            String strIntern9 = ((String) objArr17[0]).intern();
            Object[] objArr18 = new Object[1];
            F("≇∗俒嬑ꥏ聱鰺ꆻ炰㱁틊\u0cdc蜞\ue2bd杒罬헦圐蠵ꦠ桁Ѷ\uda8aᐄ뻚\ueaeb", ViewConfiguration.getPressedStateDuration() >> 16, objArr18);
            j = new b(strIntern9, 8, ((String) objArr18[0]).intern());
            Object[] objArr19 = new Object[1];
            G(10 - (Process.myPid() >> 22), (char) (View.MeasureSpec.getSize(0) + 35216), View.MeasureSpec.makeMeasureSpec(0, 0) + 83, objArr19);
            String strIntern10 = ((String) objArr19[0]).intern();
            Object[] objArr20 = new Object[1];
            G(10 - Color.green(0), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), Color.red(0) + 93, objArr20);
            f = new b(strIntern10, 9, ((String) objArr20[0]).intern());
            Object[] objArr21 = new Object[1];
            G(9 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (35632 - Gravity.getAbsoluteGravity(0, 0)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 103, objArr21);
            String strIntern11 = ((String) objArr21[0]).intern();
            Object[] objArr22 = new Object[1];
            F("ὖἅ撝灞쏩\uead1ﴹ삾䶾ᝀ롎混먫", TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr22);
            o = new b(strIntern11, 10, ((String) objArr22[0]).intern());
            Object[] objArr23 = new Object[1];
            G(11 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (31657 - Drawable.resolveOpacity(0, 0)), 112 - ((Process.getThreadPriority(0) + 20) >> 6), objArr23);
            String strIntern12 = ((String) objArr23[0]).intern();
            Object[] objArr24 = new Object[1];
            G(19 - Color.blue(0), (char) View.MeasureSpec.getSize(0), 123 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr24);
            x = new b(strIntern12, 11, ((String) objArr24[0]).intern());
            Object[] objArr25 = new Object[1];
            F("쵋촘飢谁䙱潩㔦ࢁ龃\ueb60㷔ꗧ栾㖈蠿", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, objArr25);
            String strIntern13 = ((String) objArr25[0]).intern();
            Object[] objArr26 = new Object[1];
            G(View.resolveSizeAndState(0, 0, 0) + 13, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 142 - Color.blue(0), objArr26);
            y = new b(strIntern13, 12, ((String) objArr26[0]).intern());
            Object[] objArr27 = new Object[1];
            G(19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 154, objArr27);
            String strIntern14 = ((String) objArr27[0]).intern();
            Object[] objArr28 = new Object[1];
            F("쨾쩭Ṷવ猅娽瀷䶰飖涫ࢠ\ue0f6潋덃봶鍣㶓ک剷䗡耱嗄", 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr28);
            k = new b(strIntern14, 13, ((String) objArr28[0]).intern());
            Object[] objArr29 = new Object[1];
            G(17 - Color.green(0), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 174, objArr29);
            String strIntern15 = ((String) objArr29[0]).intern();
            Object[] objArr30 = new Object[1];
            G((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 16, (char) (28146 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), 190 - (Process.myPid() >> 22), objArr30);
            l = new b(strIntern15, 14, ((String) objArr30[0]).intern());
            Object[] objArr31 = new Object[1];
            F("\u000bM氝磲쐎\ued0e輸익勌ᾟ뾳樛ꕯ셡ਿᦿ\uf793瓎\ue555켬䨮➷럶狙鲼줢ȕ\u206e\uefda粍\udc9e휅䉧", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr31);
            String strIntern16 = ((String) objArr31[0]).intern();
            Object[] objArr32 = new Object[1];
            F("ᯂᮄ靰莿\ue592첲\udb80\ue617䤩\ue4f8鸅䭾뺗㨄⯎㣒\uec78达쓲\uee5f凁\udccd陗厽蝔㈁⎰ċ\uf43b蟥ﴫ\uf666", View.resolveSize(0, 0), objArr32);
            m = new b(strIntern16, 15, ((String) objArr32[0]).intern());
            Object[] objArr33 = new Object[1];
            G((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 20, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 42152), (ViewConfiguration.getFadingEdgeLength() >> 16) + 207, objArr33);
            String strIntern17 = ((String) objArr33[0]).intern();
            Object[] objArr34 = new Object[1];
            F("ꡛꠝ扰皿釳룓ฉ㎞練ᇸ\uea64黷എ켄徯\ued46忺窶낕㯒\ue24f⧜\ue23b", '0' - AndroidCharacter.getMirror('0'), objArr34);
            n = new b(strIntern17, 16, ((String) objArr34[0]).intern());
            Object[] objArr35 = new Object[1];
            G(View.MeasureSpec.getMode(0) + 28, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 228 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr35);
            String strIntern18 = ((String) objArr35[0]).intern();
            Object[] objArr36 = new Object[1];
            G((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 26, (char) (46161 - ExpandableListView.getPackedPositionChild(0L)), 256 - Color.alpha(0), objArr36);
            r = new b(strIntern18, 17, ((String) objArr36[0]).intern());
            Object[] objArr37 = new Object[1];
            F("\uea0d\uea4b턨엇괖萖鬐ꚧ룊ꊪ횫\u0bc9佩籔挧硭ᶀ짧豁껸ꀴ骑\udeeeጇ皱", Color.alpha(0), objArr37);
            String strIntern19 = ((String) objArr37[0]).intern();
            Object[] objArr38 = new Object[1];
            G(27 - (Process.myPid() >> 22), (char) (2965 - (ViewConfiguration.getPressedStateDuration() >> 16)), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 284, objArr38);
            q = new b(strIntern19, 18, ((String) objArr38[0]).intern());
            Object[] objArr39 = new Object[1];
            G(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 18, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 311, objArr39);
            String strIntern20 = ((String) objArr39[0]).intern();
            Object[] objArr40 = new Object[1];
            G(View.resolveSizeAndState(0, 0, 0) + 18, (char) (View.resolveSize(0, 0) + 19712), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 328, objArr40);
            s = new b(strIntern20, 19, ((String) objArr40[0]).intern());
            Object[] objArr41 = new Object[1];
            F("ꛓꚒ戭盛蝡깽㜗\u0aba\uf408ᆷﳄ\ua7ceΫ", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1, objArr41);
            String strIntern21 = ((String) objArr41[0]).intern();
            Object[] objArr42 = new Object[1];
            G(Color.rgb(0, 0, 0) + 16777225, (char) (15202 - KeyEvent.normalizeMetaState(0)), 346 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr42);
            t = new b(strIntern21, 20, ((String) objArr42[0]).intern());
            Object[] objArr43 = new Object[1];
            F("\ue2ae\ue2eb㴢⧊죨\ue1e7\ueadc흼끯交던稓䟚遃ۇশᔧ◶\ue9b9\udf22ꢑ皜묖拋縐頑\u0efeび൰\u2dbf큱윍ꃙ罂ꏝ檏瘢胩皠", 1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr43);
            String strIntern22 = ((String) objArr43[0]).intern();
            Object[] objArr44 = new Object[1];
            G(36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) + 355, objArr44);
            p = new b(strIntern22, 21, ((String) objArr44[0]).intern());
            Object[] objArr45 = new Object[1];
            F("峂岀꿧묈퇌\uf8c4\ue6ea\udb51จ\udc73ꩫ瘴僚ʑ῾։ꭆ뜹\uf09b팘ᛣ\ue440ꈮ滽쁶ૉះ㱐댗뽰", Color.rgb(0, 0, 0) + 16777216, objArr45);
            String strIntern23 = ((String) objArr45[0]).intern();
            Object[] objArr46 = new Object[1];
            G(25 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (View.resolveSizeAndState(0, 0, 0) + 39667), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 391, objArr46);
            w = new b(strIntern23, 22, ((String) objArr46[0]).intern());
            Object[] objArr47 = new Object[1];
            G(27 - View.getDefaultSize(0, 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 61761), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 416, objArr47);
            String strIntern24 = ((String) objArr47[0]).intern();
            Object[] objArr48 = new Object[1];
            F("ﴄ﵆ꎫ띤ᮐ㊘ӭ㥶꿮퀿怗鐓塝ໝ햂\ue7aeઠ뭉㫬ㄶ뜊\ue80c桙賓憿ږ\uddbb\ude74ዱ댶", (-1) - ((byte) KeyEvent.getModifierMetaStateMask()), objArr48);
            v = new b(strIntern24, 23, ((String) objArr48[0]).intern());
            B = d();
            int i2 = H + 117;
            I = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        private b(String str, int i2, String str2) {
            super(str, i2);
            this.u = str2;
        }

        private static void F(String str, int i2, Object[] objArr) throws Throwable {
            int i3 = $11 + 85;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.q qVar = new com.e.b.q();
            char[] cArrA = com.e.b.q.a(A ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            $10 = ($11 + 29) % 128;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                $10 = ($11 + 91) % 128;
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(A)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int iAlpha = 1982 - Color.alpha(0);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 20;
                        char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, (byte) (b3 + 3));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, packedPositionChild, offsetBefore, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((KeyEvent.getMaxKeyCode() >> 16) + 2079, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 20, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 56879), 1600006126, false, $$c(b4, b4, (byte) $$a.length), new Class[]{Object.class, Object.class});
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

        /* JADX WARN: Code duplicated, block: B:52:0x027e  */
        /* JADX WARN: Code duplicated, block: B:53:0x027f  */
        private static void G(int i2, char c2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            char c3;
            char c4;
            int i4;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i2];
            int i5 = 0;
            oVar.a = 0;
            $11 = ($10 + 83) % 128;
            while (true) {
                int i10 = oVar.a;
                if (i10 >= i2) {
                    break;
                }
                int i11 = $10 + 121;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                Class cls = Long.TYPE;
                Class cls2 = Integer.TYPE;
                if (i12 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(z[i3 / i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                        if (objE == null) {
                            i4 = 1318219869;
                            c3 = 3;
                            c4 = '0';
                            byte b2 = (byte) i5;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19, (char) View.MeasureSpec.makeMeasureSpec(i5, i5), 1794125508, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls2});
                        } else {
                            c3 = 3;
                            c4 = '0';
                            i4 = 1318219869;
                        }
                        Long l2 = (Long) ((Method) objE).invoke(null, objArr2);
                        l2.longValue();
                        long j2 = i10;
                        long j3 = C;
                        Object[] objArr3 = new Object[4];
                        objArr3[c3] = Integer.valueOf(c2);
                        objArr3[r7] = Long.valueOf(j3);
                        objArr3[1] = Long.valueOf(j2);
                        objArr3[i5] = l2;
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE2 == null) {
                            int mirror = 2147 - AndroidCharacter.getMirror(c4);
                            int tapTimeout = 19 - (ViewConfiguration.getTapTimeout() >> 16);
                            int i13 = i5;
                            char offsetBefore = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i13) + 60986);
                            byte b4 = (byte) i13;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, tapTimeout, offsetBefore, -386512572, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls2});
                        }
                        jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = {oVar, oVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                        if (objE3 == null) {
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2386, (Process.myPid() >> 22) + 17, (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } catch (Throwable th2) {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr5 = {Integer.valueOf(z[i3 + i10])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE4 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1217, 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) Color.argb(0, 0, 0, 0), 1794125508, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{cls2});
                    }
                    Long l3 = (Long) ((Method) objE4).invoke(null, objArr5);
                    l3.longValue();
                    Object[] objArr6 = {l3, Long.valueOf(i10), Long.valueOf(C), Integer.valueOf(c2)};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE5 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2100, View.combineMeasuredStates(0, 0) + 19, (char) (KeyEvent.normalizeMetaState(0) + 60986), -386512572, false, $$c(b12, b13, b13), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                    Object[] objArr7 = {oVar, oVar};
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((Process.myPid() >> 22) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
                i5 = 0;
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            char[] cArr = new char[i2];
            oVar.a = 0;
            while (true) {
                int i14 = oVar.a;
                if (i14 >= i2) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i14] = (char) jArr[i14];
                Object[] objArr8 = {oVar, oVar};
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE7 == null) {
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionGroup(0L) + 2386, ImageFormat.getBitsPerPixel(0) + 18, (char) (4679 - View.MeasureSpec.getSize(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE7).invoke(null, objArr8);
            }
        }

        private static final /* synthetic */ b[] d() {
            int i2 = E;
            b[] bVarArr = {b, c, a, e, d, g, i, h, j, f, o, x, y, k, l, m, n, r, q, s, t, p, w, v};
            int i3 = i2 + 81;
            D = i3 % 128;
            if (i3 % 2 == 0) {
                return bVarArr;
            }
            throw null;
        }

        static void e() {
            A = 6914298779482796121L;
            z = new char[]{62614, 30188, 63021, 30575, 61860, 29421, 60116, 27547, 59460, 26883, 61390, 27786, 60765, 25113, 57539, 24979, 58961, 35586, 2639, 35217, 2256, 36368, 3412, 35987, 985, 33036, 'F', 34696, 1752, 33812, 7004, 39579, 6599, 40734, 7774, 40332, 7385, 37392, 4429, 62608, 30198, 63008, 30578, 61875, 29411, 62241, 62611, 30183, 63027, 30579, 61864, 29416, 62244, 31848, 65186, 32752, 63528, 31100, 64422, 25825, 58659, 39331, 6391, 39715, 6755, 40120, 8184, 40500, 4472, 37810, 4832, 38200, 5228, 38582, 2545, 34867, 2915, 36261, 3299, 36648, 3692, 32930, 994, 32000, 64599, 32645, 65221, 30727, 64329, 31388, 62938, 30482, 63054, 62608, 30183, 63029, 30581, 61879, 29350, 62220, 31818, 65154, 32734, 32672, 65271, 32037, 64613, 31399, 63977, 30774, 63344, 30134, 36665, 3694, 36284, 3324, 35390, 2416, 34989, 2022, 34087, 1148, 33745, 62608, 30183, 63029, 30581, 61879, 29350, 62212, 31823, 65166, 32682, 63498, 31072, 64430, 25826, 58657, 26217, 57533, 25077, 57908, 62608, 30183, 63029, 30581, 61879, 29350, 62212, 31823, 65166, 32682, 63502, 31052, 64393, 62608, 30151, 62997, 30549, 61847, 29401, 62212, 31823, 65166, 32725, 63494, 31070, 64394, 25820, 58635, 26176, 57500, 25029, 62608, 30151, 62997, 30549, 61847, 29401, 62229, 31809, 65177, 32729, 63494, 31046, 64398, 25794, 58628, 26198, 57494, 39266, 6165, 39879, 6791, 40005, 8020, 40679, 4531, 37739, 4651, 38388, 5300, 38524, 2352, 35062, 2980, 36196, 20524, 53602, 21156, 54252, 21809, 54908, 22453, 55550, 23094, 56166, 23725, 56830, 24363, 49262, 16803, 49911, 17467, 50543, 18097, 51190, 18736, 62597, 30155, 62989, 30533, 61848, 29397, 62236, 31831, 65183, 32719, 63492, 31063, 64386, 25799, 58634, 26206, 57490, 25030, 57880, 25439, 60825, 28361, 61203, 26709, 60050, 27606, 54300, 21852, 16599, 49593, 17023, 49975, 17894, 50861, 18276, 51234, 19196, 52149, 19515, 52535, 20468, 53435, 20845, 53823, 21749, 54697, 22124, 55084, 22949, 55970, 23398, 56367, 24293, 57261, 24687, 65296, 32382, 64952, 31984, 64033, 31082, 63651, 30693, 62779, 29810, 62460, 29422, 61475, 28520, 61100, 28156, 60203, 27175, 59809, 26859, 58913, 25969, 58553, 25585, 57658, 24682, 57256, 62594, 30162, 62981, 30549, 61848, 29398, 62212, 31830, 65176, 32719, 63510, 31054, 64398, 25799, 58625, 26201, 57473, 25047, 47490, 14546, 47877, 14933, 48359, 16374, 48676, 12662, 46008, 13039, 46441, 13422, 46766, 10727, 43041, 11129, 44449, 11511, 53216, 20112, 52563, 19522, 51910, 18838, 51270, 18197, 50625, 62598, 30188, 63010, 30578, 61886, 29430, 62257, 31841, 65199, 32682, 63546, 31072, 64430, 25852, 58664, 26216, 57587, 25058, 57891, 25461, 60849, 28403, 61223, 26737, 60085, 27641, 54332, 21867, 55295, 20728, 53564, 21109, 56463, 24007, 56837, 28274, 61208, 27894, 60826, 27462, 59408, 27093, 59011, 25681, 58646, 25300, 58266, 24912, 65086, 32726, 64670, 31310, 64271, 30919, 63887, 30571, 62485, 30147, 62089, 28749, 61709, 1475, 33929, 1863, 34315, 215, 33665, 580, 36114, 4032, 36487, 2373, 34827, 2753, 38291, 5196, 38662, 4560, 37022, 4957, 37399, 7385, 40843, 7764, 39194, 7126, 39563, 9566};
            C = 3942776016963532162L;
        }

        static void init$0() {
            $$a = new byte[]{85, -66, 11, 93};
            $$b = 13;
        }

        public static b valueOf(String str) {
            E = (D + 69) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            E = (D + 65) % 128;
            return bVar;
        }

        public static b[] values() {
            E = (D + 81) % 128;
            b[] bVarArr = (b[]) B.clone();
            E = (D + 121) % 128;
            return bVarArr;
        }

        @NotNull
        public final String a() {
            int i2 = D;
            String str = this.u;
            E = (i2 + 7) % 128;
            return str;
        }
    }

    @NotNull
    Map<String, Object> h();

    @NotNull
    b i();
}
