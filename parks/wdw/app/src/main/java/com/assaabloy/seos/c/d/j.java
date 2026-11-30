package com.assaabloy.seos.c.d;

import android.graphics.Color;
import android.graphics.PointF;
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
import com.assaabloy.seos.access.crypto.EccPrivateKey;
import com.assaabloy.seos.access.crypto.EccPublicKey;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AkeCertificate;
import com.assaabloy.seos.access.domain.AkeKeysetObject;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.Diversifier;
import com.assaabloy.seos.access.domain.InterfacePermission;
import com.assaabloy.seos.access.domain.KeyNumber;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.PrivacyKeysetFlags;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class j implements a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int c;
    private static long d;
    private static int g;
    private final AkeKeysetObject b;
    private final com.assaabloy.seos.c.c.a e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, byte r8, int r9) {
        /*
            int r7 = r7 * 2
            int r7 = 1 - r7
            int r8 = r8 + 4
            int r9 = 111 - r9
            byte[] r0 = com.assaabloy.seos.c.d.j.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r8
            goto L2b
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L24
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
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.d.j.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        g = 1;
        char[] cArr = new char[1015];
        ByteBuffer.wrap("ô\u0093>æ`\u0002«°Ýö\u0007\u0014J¬|Æ¦[é\u008d\u0013îE;\u0088÷²Ûäd/®QÆ\u009btÎýðÝ:jm\u0099\u0097\u0099Ù{\f\u00856\u009cx|£\u0080Õ1\u001fyB\u009dt#¾GáÔ++]I\u0080\u008dÊ=üH'öô\u0093>æ`\u0002«°Ýö\u0007\u0014J¬|Æ¦[é\u008d\u0013îE;\u0088÷²Ûäd/®QÆ\u009btÎýðÝ:jm\u0099\u0097\u0099Ùv\f\u00846Ùxf£\u0080Õ`\u001flBÑt)¾Lá\u009a+9]G\u0080\u0096Ê>ü\t'öi:\u0093KÆö\b~2\u0010e°¯QÑ\u001d\u0004¿NDp\u001a»×í^\u0010çZµ\u008cR·ìù¤#GVé\u0098\u0087Â\u0011õ¿?\u008aal\u0094¦ÞÉ\u0000cK\u00adô\u0087>Ñ`,«\u0082ÝÞ\u00074J\u008f|\u0092ô\u0085>¡`^«÷Ý¯\u00073J\u0088|ç¦?éú\u0013áE8\u0088ä²îä0/\u0099Qð\u009b4Îîð\u0083:LmÑ\u0097øÙ \f¯6\u008dxW£ÙÕ\u0005\u001f)B°t\f¾\u0017áÅ+\f]\u001e\u0080ºÊaüo'Ãin\u0093\u0014ÆÁ\bf2\u0006eÍ¯'Ñ~\u0004¢N%p\r»Ðí)\u0010ðZß\u008c7·ùù®#0Vû\u0098ãÂ=õ\u0094?\u0093ôô>Ò`_«÷Ý§\u0007AJð|ã¦Lé\u008a\u0013\u0091E;\u0088â²\u009cä5/èQ\u0083\u009b6Îìð\u0087:=mÒ\u0097\u008eÙT\fß6\u0085x!£ªÕw\u001f.BÁtr¾\u0011áµ+u]\u0010\u0080ËÊhüj'Çih\u0093hÆµ\bm2\u0007e¹¯QÑ\r\u0004«NRp\t»§í_\u0010ôZØ\u008c7·òù¤#FVþ\u0098âÂJõà?\u009ca;\u0094æÞ\u0095\u0000BK\u009c}\u0084§:ê§\u001cúFO\u0089¤³üå!(«R\u0004\u0084.ÏÂñ\u0005;$nÅ\u0090\u007fÚ\u0019\rÏ7eyh¬ÍÖ\u0016\u0018\u0018C¾u\u0019¿\tâ³\u0014!^\u0000\u0081ÉËUý\u0007  j/\u009d\u0081ÇÚ\t.<üfÝ¨4Óú\u0005\u0090OHr\u0092¤\u0090î8\u0011á[\u009d\u008d4°àúð,JWä\u0099\u0083Ã6öÕ8üb!\u0095Ûßp\u0001P4«~s YëÂ\u001dyG\u0016\u008aÈ¼\u000eæ\u0012)»S\u0011\u0085\u001dÈ±òm$uoÀ\u0091\u0019Û\u000f\u000e¸0Sz\u000f\u00adÐ×-\u0019\u007fL¦v^¹ðã®\u00152X\u008c\u0082à´Cÿú!\u0096k>\u009eèÀ\u0098\nG=égí©2Ü\u009c\u0006\u008fH;s§¥ûïR\u0012ÓD\u0088\u008e/±Úû\u0001-,P´\u009axÌ+÷Á9~c\u0017\u0096ÏØ`\u0002k5º\u007f\u0012¡\u001cÔ¿\u001ef@\u0003\u008b¿½Qç\t*Ï\\&\u0086\rÉ¯ó)&\u0084h¨\u00926Å\u0085\u000f\u00ad1Cdú®\u0091Ð=\u001b\u0094M\u0093wHºãì\u009c\u00160Yï\u0083\u0080µ>øÛ\"ñT4\u009fÖÁ\u0089\u000bR>\u00ad`\u0007ª_ÝØ\u0007\u0007I)|Î¦{è\u0018\u0013¿E\u0015\u008f\u0015²Íä`.kQ¸\u009bjÍwð¿:kl\u0000\u0097¶ÙQ\u0003\u00016¢x[£\u0080Õ¡\u001fZBÿtÜ¾Cá\u008f+ã]M\u0080\u008dÊ\u0091ü<'îiì\u00934Æê\b\u008726eé¯\u0080Ñ=\u0004£N\u008fpS»Óíú\u0017,ZÜ\u008c\u0002¶-ù°#\u000fUg\u0098°Â\bô\u0012?Æac«\u0010ÞÄ\u0000kJ\u0015}´§gé\u0003\u001cÌFP\u0088{³¥åT/\u000bR®\u0084XÏõñÜ;Gnþ\u0090ÚÚ@\r\u008bôó> `)«ñÝ\u00ad\u00076Jð|\u009b¦Iéþ\u0013ãEH\u0088\u0091²\u0091ä7/ëQ\u0080\u009bFÎ\u009bðó:LmÑ\u0097øÙ'\fØ6\u008dx,£ÙÕq\u001f.BÂtr¾\u001bá²+y]\u001f\u0080ËÊ\u0011ül'»i\u0019\u0093nÆ¼\bl2\u0007e¾¯ Ñ\u007f\u0004¢NWp\r»Òí\\\u0010óZÚ\u008cG·þùÞ#3V\u0088\u0098\u0095Â=õ\u0090?\u0098a0\u0094æÞî\u0000DKî}ô§JêÛ\u001c\u008fFM\u0089Ü³\u0087å/(ÙR\u0000\u0084_ÏËñ\u0000;/nÄ\u0090\u007fÚ\u0014\r»7`yj¬¸Ö\u0013\u0018\u0016C¿ul¿\u0005âÏ\u0014W^\u0007\u0081ÌËTýz Öj\\\u009döÇÙ\tY<ôf¬¨DÓú\u0005\u0094OOr\u0096¤\u0094î;\u0011å[\u0099\u008dC°íú\u0082,8Wå\u0099ðÃOöÑ8þbT\u0095ßßp\u0001,ô\u0085>¡`_«\u0084ÝÜ\u00072Jð|á¦Hé\u008a\u0013\u0093EJ\u0088\u0092²\u009dä1/ìQ\u0087\u009b=Îéðõ:8m£\u0097\u008dÙ*\f®6\u0088x-£¯Õ\u007f\u001f-BÉt\u007f¾aáÌ+\b]\u0016\u0080»Ê\u0014ü\u001d'µij\u0093\u001aÆ±\b\u001b2\u0001e»¯XÑx\u0004ÑNVp\u000b»×í]\u0010\u0084ZÛ\u008c3·ùù®#AV\u0088\u0098\u0093ÂIõ\u0090?\u009fôó> `\\«öÝ\u00ad\u0007EJñ|\u0090¦Ié\u0088\u0013áEJ\u0088\u0092²êä1/êQ\u0085\u009b=Îíð÷:=mÓ\u0097ÿÙT\f¯6\u008cxT£ÙÕ~\u001f+Bµt\b¾\u0013á¶+{]\u0017\u0080ÌÊaüj'³im\u0093\u001aÆ·\bl2\u0001eË¯UÑ\n\u0004×N]p\u000f»§íW\u0010ñZ¬\u008c1·\u008eùß#FV\u008d\u0098\u0091ÂJõ\u0092?\u0098a5\u0094ìÞ\u009e\u00000Kí}\u0083§=ê¤\u001cþF=\u0089Ð³\u0087å%(©Rt\u0084\\ÏÁñ|;Yn´\u0090\tÚ\u0016\r½7dy\u001a¬ÄÖm\u0018mCÅuh¿\u0003â»\u0014 ^\f\u0081¹Ë_ý\u000b ¦jP\u009dûÇ\u00ad\t]<ñfß¨5Ó\u008b\u0005\u0097O8râ¤\u0090î>\u0011\u0095[\u009d\u008d7°\u0098úó,IW\u009a\u0099ñÃJöÕ8\u0089bU\u0095Úßw\u0001#\u0004\u0097ÎÂ\u0090H[\u0095-Ë÷!ºè\u008c\u0081V^\u0019ïã\u0083µ,x\u0085Bü\u0014Wß\u008f¡ãkP>ü\u0000àÊX\u009d±gæ)@ü»Æë\u0088DS¹%\u0018ï<²Ô\u0084kNt\u0011«Û\u001e\u00ad\u0003pÚ:\u0000\f\n×Ý\u0099~c}6Õø\nÂe\u0095Ø_B!dô·¾6\u0080mKÄ\u001dNà\u0096ªÈ|$G\u009e\tºÓ#¦\u0099h\u00822^\u0005\u0087ÏþÔ\t\u001eZ@ó\u008bZý\u0007'¾j\u0006\\i\u0086¸É\u00003fe²¨\u0014\u0092gÄÊ\u000f\u0015q|»Éî\u001fÐ|\u001aÄM*·vùÝ,&\u0016uX\u008c\u0083-õÜ?\u0087bjT\u0080\u009eìÁo\u000bÓ}¹ 3ê\u009dÜ¶\u0007MI\u0093³âæM(Á\u0012®E\u0013\u008fýñ¦$Pn«Pþ\u009b\rÍð0\u0002zR¬î\u0097RÙQ\u0003év\u0003¸?â·Õ\u0019\u001fbAÍ´\u0019þg Ïk\u0015](\u0087\u0090Ê~<xfÇ©'\u0093}ÅØ\b r\u008f¤Ñï:Ñ\u0086\u001b\u0083Nh°×úã-;\u0017ÎYâ\u008c6ö\u00978æc\u0019UÃ\u009fúÂ@4¨~¯¡\u0012ëªÝõ\u0000]Jð½\tç\u0002)¥\u001c]F\u0000\u0088ïó\u0001%?oáR\u0018\u0084?Î¿1\u001b{a\u00ad\u009b\u0090\u0013Ú,\fÇwC¹{ã\u0095Ö%\u0018pB\u008aµ'ÿ\u008a!Ù".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1015);
        a = cArr;
        d = -6135382776500044140L;
    }

    public j(com.assaabloy.seos.c.c.a aVar, AkeKeysetObject akeKeysetObject) {
        this.e = aVar;
        this.b = akeKeysetObject;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        Map map = Collections.EMPTY_MAP;
        int i = g + 83;
        c = i % 128;
        if (i % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        com.assaabloy.seos.c.c.a aVar = (com.assaabloy.seos.c.c.a) objArr[0];
        KeyNumber keyNumber = KeyNumber.KEY_0;
        AuthenticationKeysetFlags authenticationKeysetFlagsBuild = new AuthenticationKeysetFlags.Builder().withContact(true).withContactless(true).withKekMode(AuthenticationKeysetFlags.KekMode.DYNAMIC).build();
        Object[] objArr2 = new Object[1];
        f(65 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (ExpandableListView.getPackedPositionChild(0L) + 1), 117 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr2);
        f fVar = new f(HexUtils.toBytes(((String) objArr2[0]).intern()));
        Object[] objArr3 = new Object[1];
        f(316 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), KeyEvent.getDeadChar(0, 0) + 181, objArr3);
        AkeCertificate akeCertificate = AkeCertificate.parse(HexUtils.toBytes(((String) objArr3[0]).intern()));
        Object[] objArr4 = new Object[1];
        f(178 - AndroidCharacter.getMirror('0'), (char) (Process.myTid() >> 22), 497 - View.getDefaultSize(0, 0), objArr4);
        AkeKeysetObject akeKeysetObject = new AkeKeysetObject(keyNumber, authenticationKeysetFlagsBuild, fVar, akeCertificate, aVar.a(HexUtils.toBytes(((String) objArr4[0]).intern())));
        int i = g + 27;
        c = i % 128;
        if (i % 2 == 0) {
            return akeKeysetObject;
        }
        throw null;
    }

    public static /* synthetic */ Object d(int i, int i2, int i3, int i4, int i5, int i10, Object[] objArr) {
        int i11 = ~((~i) | i2 | i3);
        int i12 = i | i2 | i3;
        int i13 = (~((~i2) | (~i3))) | i11;
        int i14 = i2 + i3 + i4 + (1512347918 * i10) + (2033855975 * i5);
        int i15 = i14 * i14;
        int i16 = ((i2 * 1295388527) - 26148864) + (1295388527 * i3) + (2139102940 * i11) + (i12 * 1077932178) + (1077932178 * i13) + ((-1921646592) * i4) + (1114898432 * i10) + (1668939776 * i5) + (346619904 * i15);
        int i17 = ((i2 * 1848112433) - 751391395) + (i3 * 1848112433) + (i11 * (-92)) + (i12 * 46) + (i13 * 46) + (i4 * 1848112479) + (i10 * (-818859470)) + (i5 * (-357164103)) + (i15 * 1740046336);
        return i16 + ((i17 * i17) * 1721171968) != 1 ? a(objArr) : b(objArr);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0181  */
    /* JADX WARN: Code duplicated, block: B:38:0x0182  */
    private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i];
        oVar.a = 0;
        $11 = ($10 + 97) % 128;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            $11 = ($10 + 29) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(a[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i3 = -171558535;
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ExpandableListView.getPackedPositionType(0L), 1794125508, false, $$c(b, b2, (byte) (-b2)), new Class[]{cls});
                } else {
                    i3 = -171558535;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                Object[] objArr3 = {l, Long.valueOf(i4), Long.valueOf(d), Integer.valueOf(c2)};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int i5 = (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 2098;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 60986);
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    String str$$c = $$c(b3, b4, (byte) (b4 + 1));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i5, iLastIndexOf, longPressTimeout, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {oVar, oVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 2386, 17 - Gravity.getAbsoluteGravity(0, 0), (char) (4679 - (ViewConfiguration.getLongPressTimeout() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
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
        char[] cArr = new char[i];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                break;
            }
            cArr[i10] = (char) jArr[i10];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - View.MeasureSpec.getSize(0), ExpandableListView.getPackedPositionChild(0L) + 18, (char) (View.MeasureSpec.getSize(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
        }
        String str = new String(cArr);
        int i11 = $10 + 7;
        $11 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        objArr[0] = str;
    }

    static void init$0() {
        $$a = new byte[]{88, 57, -60, -3};
        $$b = 122;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<AkeKeysetObject> akeKey(KeyNumber keyNumber) {
        if (keyNumber != KeyNumber.KEY_GENESIS_AKE) {
            return com.assaabloy.seos.c.j.r.e();
        }
        c = (g + 101) % 128;
        com.assaabloy.seos.c.j.r<AkeKeysetObject> rVarD = d();
        int i = c + 85;
        g = i % 128;
        if (i % 2 == 0) {
            int i2 = 89 / 0;
        }
        return rVarD;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<d> authenticationKey(KeyNumber keyNumber) {
        int i = c + 53;
        g = i % 128;
        if (i % 2 != 0) {
            return com.assaabloy.seos.c.j.r.e();
        }
        com.assaabloy.seos.c.j.r.e();
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final Diversifier diversifier() {
        Diversifier diversifier = new Diversifier(com.assaabloy.seos.c.j.f.c);
        g = (c + 119) % 128;
        return diversifier;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<WritableSeosObject> getDataForTag(SeosTag seosTag) {
        c = (g + 89) % 128;
        com.assaabloy.seos.c.j.r<WritableSeosObject> rVarE = com.assaabloy.seos.c.j.r.e();
        int i = g + 13;
        c = i % 128;
        if (i % 2 == 0) {
            return rVarE;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final AccessListObject getPermissions() {
        AccessListObject accessListObject = new AccessListObject(AccessListObject.AccessType.GET);
        g = (c + 61) % 128;
        return accessListObject;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final Map<SeosTag, WritableSeosObject> getSeosObjects() {
        Object[] objArr = {this};
        return (Map) d(Process.myUid(), 530116124, -530116124, (int) Process.getStartUptimeMillis(), (int) Process.getStartUptimeMillis(), (int) Runtime.getRuntime().maxMemory(), objArr);
    }

    @Override // com.assaabloy.seos.c.d.a
    public final Oid oid() throws Throwable {
        Object[] objArr = new Object[1];
        f(8 - Color.green(0), (char) (ViewConfiguration.getTapTimeout() >> 16), 109 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr);
        Oid oid = new Oid(HexUtils.toBytes(((String) objArr[0]).intern()));
        int i = g + 41;
        c = i % 128;
        if (i % 2 == 0) {
            return oid;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final com.assaabloy.seos.c.j.r<g> privacyKey(KeyNumber keyNumber) {
        int i = g + 43;
        c = i % 128;
        if (i % 2 != 0) {
            KeyNumber keyNumber2 = KeyNumber.KEY_0;
            throw null;
        }
        KeyNumber keyNumber3 = KeyNumber.KEY_0;
        if (keyNumber != keyNumber3) {
            return com.assaabloy.seos.c.j.r.e();
        }
        EncryptionAlgorithm encryptionAlgorithm = EncryptionAlgorithm.AES_128;
        byte[] bArrE = com.assaabloy.seos.c.j.l.e(encryptionAlgorithm.blockSize());
        com.assaabloy.seos.c.j.r<g> rVarA = com.assaabloy.seos.c.j.r.a(new g(keyNumber3, new PrivacyKeysetFlags.Builder().withContact(true).withContactless(false).build(), encryptionAlgorithm, bArrE, bArrE, bArrE, this.e, com.assaabloy.seos.c.c.i.b));
        int i2 = g + 7;
        c = i2 % 128;
        if (i2 % 2 == 0) {
            return rVarA;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final AccessListObject putPermissions() {
        AccessListObject accessListObject = new AccessListObject(AccessListObject.AccessType.PUT);
        accessListObject.setPermissionsForTag(new SeosTag(com.assaabloy.seos.c.j.g.c.e.c), Collections.singletonList(InterfacePermission.ALWAYS_ACCESS));
        c = (g + 33) % 128;
        return accessListObject;
    }

    @Override // com.assaabloy.seos.c.d.a
    public final a updateState(Oid.State state) {
        g = (c + 23) % 128;
        return this;
    }

    public static AkeKeysetObject a(com.assaabloy.seos.c.c.a aVar) {
        Object[] objArr = {aVar};
        return (AkeKeysetObject) d(new Random().nextInt(30794216), -1527912557, 1527912558, Thread.currentThread().getPriority(), (int) Process.getStartElapsedRealtime(), new Random().nextInt(1803827524), objArr);
    }

    public static a d(com.assaabloy.seos.c.c.a aVar, byte[] bArr) throws Throwable {
        com.assaabloy.seos.c.j.r<List<com.assaabloy.seos.c.j.d.c.a>> rVarB = com.assaabloy.seos.c.j.d.c.b(bArr, bArr.length, 160);
        if (!rVarB.b()) {
            Object[] objArr = new Object[1];
            f(40 - View.MeasureSpec.getMode(0), (char) ((Process.getThreadPriority(0) + 20) >> 6), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
            throw new IllegalArgumentException(((String) objArr[0]).intern());
        }
        List<com.assaabloy.seos.c.j.d.c.a> listC = rVarB.c();
        if (listC.size() == 3) {
            int i = g + 87;
            c = i % 128;
            if (i % 2 == 0 ? listC.get(0).d == 128 : listC.get(0).d == 13719) {
                if (listC.get(1).d == 161) {
                    c = (g + 89) % 128;
                    if (listC.get(2).d == 130) {
                        return new j(aVar, new AkeKeysetObject(KeyNumber.KEY_0, new AuthenticationKeysetFlags.Builder().withContact(true).withContactless(true).withKekMode(AuthenticationKeysetFlags.KekMode.DYNAMIC).build(), new f(listC.get(0).b(bArr)), AkeCertificate.parse(listC.get(1).b(bArr)), aVar.a(listC.get(2).b(bArr))));
                    }
                }
            }
        }
        Object[] objArr2 = new Object[1];
        f(69 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) (ViewConfiguration.getPressedStateDuration() >> 16), 40 - Gravity.getAbsoluteGravity(0, 0), objArr2);
        throw new IllegalArgumentException(((String) objArr2[0]).intern());
    }

    public static AkeKeysetObject b(com.assaabloy.seos.c.c.a aVar) throws Throwable {
        Object[] objArr = new Object[1];
        f((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 64, (char) View.MeasureSpec.makeMeasureSpec(0, 0), ExpandableListView.getPackedPositionType(0L) + 627, objArr);
        EccPrivateKey eccPrivateKeyE = aVar.e(HexUtils.toBytes(((String) objArr[0]).intern()));
        Object[] objArr2 = new Object[1];
        f(130 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 691, objArr2);
        EccPublicKey eccPublicKeyA = aVar.a(HexUtils.toBytes(((String) objArr2[0]).intern()));
        Object[] objArr3 = new Object[1];
        f(64 - KeyEvent.normalizeMetaState(0), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 61544), 821 - (ViewConfiguration.getEdgeSlop() >> 16), objArr3);
        f fVar = new f(HexUtils.toBytes(((String) objArr3[0]).intern()));
        Object[] objArr4 = new Object[1];
        f(131 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (8442 - (Process.myPid() >> 22)), 885 - View.resolveSize(0, 0), objArr4);
        byte[] bytes = HexUtils.toBytes(((String) objArr4[0]).intern());
        AkeKeysetObject akeKeysetObject = new AkeKeysetObject(KeyNumber.KEY_4, new AuthenticationKeysetFlags.AkeBuilder().withContact(true).withContactless(true).withDynamicKek(true).build(), fVar, AkeCertificate.create(eccPublicKeyA, eccPrivateKeyE), aVar.a(bytes));
        int i = g + 71;
        c = i % 128;
        if (i % 2 == 0) {
            return akeKeysetObject;
        }
        throw null;
    }

    private com.assaabloy.seos.c.j.r<AkeKeysetObject> d() {
        g = (c + 55) % 128;
        com.assaabloy.seos.c.j.r<AkeKeysetObject> rVarA = com.assaabloy.seos.c.j.r.a(this.b);
        c = (g + 43) % 128;
        return rVarA;
    }
}
