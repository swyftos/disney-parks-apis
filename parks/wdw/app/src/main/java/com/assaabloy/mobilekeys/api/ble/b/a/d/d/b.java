package com.assaabloy.mobilekeys.api.ble.b.a.d.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.k;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Log4KeysLogger a;
    private static char d;
    private static char e;
    private static char f;
    private static int g;
    private static char h;
    private static int i;
    private static int j;
    private static int k;
    private int b;
    private int c;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, byte r7, short r8) {
        /*
            int r8 = r8 + 4
            int r7 = r7 * 3
            int r7 = r7 + 114
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.$$a
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L30
        L15:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L30:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.b.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        k = 1;
        j = 0;
        i = 1;
        b();
        Intrinsics.checkNotNullParameter(b.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(703 - ExpandableListView.getPackedPositionChild(0L), 42 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (4770 - Gravity.getAbsoluteGravity(0, 0)), -1006623861, false, "b", new Class[]{Class.class});
            }
            a = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            int i2 = g + 49;
            k = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public b() throws Throwable {
        e(23);
    }

    private static List<byte[]> a(byte[] bArr, int i2) throws Throwable {
        byte[] bArr2;
        ArrayList arrayList = new ArrayList();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            int i3 = i + 119;
            j = i3 % 128;
            if (i3 % 2 != 0) {
                int iMin = Math.min(i2, byteArrayInputStream.available());
                bArr2 = new byte[iMin];
                if (byteArrayInputStream.read(bArr2, 1, iMin) != iMin) {
                    Object[] objArr = new Object[1];
                    l("톌胡⊊\ud83e脑ᰋ剕\ue577窮퐃䇷혥䘜\uefa5尪ꕭꏧ涆』䧄ࢬฎ\ue21e촼냳D˫総曤럈倕\udbab퐐윍䇷혥\uf708י攽\ue48b㺜ฒᤲ鮅䯛\ue945옔臚㯠\uf185긤ﴍ\ue613쇨㼬\uea79혭瀐ଜ瑰", View.MeasureSpec.getSize(0) + 59, objArr);
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr[0]).intern());
                }
                arrayList.add(bArr2);
            } else {
                int iMin2 = Math.min(i2, byteArrayInputStream.available());
                bArr2 = new byte[iMin2];
                if (byteArrayInputStream.read(bArr2, 0, iMin2) != iMin2) {
                    Object[] objArr2 = new Object[1];
                    l("톌胡⊊\ud83e脑ᰋ剕\ue577窮퐃䇷혥䘜\uefa5尪ꕭꏧ涆』䧄ࢬฎ\ue21e촼냳D˫総曤럈倕\udbab퐐윍䇷혥\uf708י攽\ue48b㺜ฒᤲ鮅䯛\ue945옔臚㯠\uf185긤ﴍ\ue613쇨㼬\uea79혭瀐ଜ瑰", View.MeasureSpec.getSize(0) + 59, objArr2);
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(((String) objArr2[0]).intern());
                }
                arrayList.add(bArr2);
            }
        }
        int i4 = i + 121;
        j = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return arrayList;
    }

    static void b() {
        d = (char) 14390;
        e = (char) 37080;
        h = (char) 45174;
        f = (char) 32659;
    }

    static void init$0() {
        $$a = new byte[]{78, 74, -83, -43};
        $$b = 109;
    }

    private static void l(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = $11 + 79;
        int i4 = i3 % 128;
        $10 = i4;
        int i5 = 2;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            $11 = (i4 + 89) % 128;
            charArray = str.toCharArray();
            $11 = ($10 + 79) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        k kVar = new k();
        char[] cArr2 = new char[cArr.length];
        int i10 = 0;
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i11 = kVar.c;
            if (i11 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            cArr3[i10] = cArr[i11];
            char c = 1;
            cArr3[1] = cArr[i11 + 1];
            int i12 = 58224;
            int i13 = i10;
            while (i13 < 16) {
                char c2 = cArr3[c];
                char c3 = cArr3[i10];
                char c4 = c;
                int i14 = (c3 + i12) ^ ((c3 << 4) + ((char) (((long) h) ^ (-6802317001536085062L))));
                int i15 = c3 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(f);
                    objArr2[i5] = Integer.valueOf(i15);
                    objArr2[c4] = Integer.valueOf(i14);
                    objArr2[i10] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b = (byte) i10;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2002 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(i10) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i10) == 0.0d ? 0 : -1)), (char) (Color.red(i10) + 36921), -1173732311, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(obj, objArr2)).charValue();
                    cArr3[c4] = cCharValue;
                    char c5 = cArr3[i10];
                    char[] cArr4 = cArr2;
                    int i16 = (cCharValue + i12) ^ ((cCharValue << 4) + ((char) (((long) d) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i5] = Integer.valueOf(i17);
                    objArr3[c4] = Integer.valueOf(i16);
                    objArr3[i10] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i18 = i10;
                        int iLastIndexOf = 2000 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i18, i18);
                        int i19 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                        char c10 = (char) ((TypedValue.complexToFloat(i18) > 0.0f ? 1 : (TypedValue.complexToFloat(i18) == 0.0f ? 0 : -1)) + 36921);
                        byte b3 = (byte) i18;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, i19, c10, -1173732311, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i12 -= 40503;
                    i13++;
                    $11 = ($10 + 67) % 128;
                    c = c4;
                    cArr2 = cArr4;
                    i5 = i5;
                    obj = null;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i20 = i5;
            char[] cArr5 = cArr2;
            char c11 = c;
            int i21 = kVar.c;
            cArr5[i21] = cArr3[0];
            cArr5[i21 + 1] = cArr3[c11];
            i5 = i20;
            Object[] objArr4 = new Object[i5];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 16, (char) (52121 - Color.blue(0)), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            cArr2 = cArr5;
            obj = null;
            i10 = 0;
        }
    }

    public final e c(byte[] bArr) throws Throwable {
        if (bArr.length <= this.c) {
            return new e(e.b.d(bArr[0]), (byte) (bArr[0] & 31), bArr.length > 1 ? Arrays.copyOfRange(bArr, 1, bArr.length) : new byte[0]);
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        l("챏휛\ue39e뺯ꆡ\udf5a䒞俨尪ꕭ呎鏤펩葳災붴樓\uf2e0吸磡蹩\u180e搯魼悽怷၊\ued47㠕瘳꺠\u139a㼬\uea79莕춅ې诖脑ᰋ넷溍", ImageFormat.getBitsPerPixel(0) + 43, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.c);
        Object[] objArr2 = new Object[1];
        l("呬鞙䇷혥⢽ᓑⰧ捳脑ᰋ넷溍", MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 13, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(bArr.length);
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final List<e> d(a aVar) throws Throwable {
        int i2 = i + 23;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 17 / 0;
            if (aVar.b != null) {
                if (aVar.b.length > this.b) {
                    StringBuilder sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    l("챏휛\ue39e뺯ꆡ\udf5a䒞俨尪ꕭ呎鏤펩葳災붴樓\uf2e0吸磡蹩\u180e搯魼悽怷၊\ued47㠕瘳꺠\u139a㼬\uea79莕춅ې诖脑ᰋ넷溍", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 43, objArr);
                    sb.append(((String) objArr[0]).intern());
                    sb.append(this.b);
                    Object[] objArr2 = new Object[1];
                    l("呬鞙䇷혥⢽ᓑⰧ捳脑ᰋ넷溍", View.resolveSize(0, 0) + 12, objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    sb.append(aVar.b.length);
                    throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb.toString());
                }
            }
        } else if (aVar.b != null) {
            if (aVar.b.length > this.b) {
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr3 = new Object[1];
                l("챏휛\ue39e뺯ꆡ\udf5a䒞俨尪ꕭ呎鏤펩葳災붴樓\uf2e0吸磡蹩\u180e搯魼悽怷၊\ued47㠕瘳꺠\u139a㼬\uea79莕춅ې诖脑ᰋ넷溍", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 43, objArr3);
                sb2.append(((String) objArr3[0]).intern());
                sb2.append(this.b);
                Object[] objArr4 = new Object[1];
                l("呬鞙䇷혥⢽ᓑⰧ捳脑ᰋ넷溍", View.resolveSize(0, 0) + 12, objArr4);
                sb2.append(((String) objArr4[0]).intern());
                sb2.append(aVar.b.length);
                throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb2.toString());
            }
        }
        List<e> listSingletonList = Collections.singletonList(new e(e.b.b, 1, d(aVar.b, aVar.a)));
        int i4 = j + 53;
        i = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return listSingletonList;
    }

    public final void e(int i2) throws Throwable {
        int i3 = (j + 43) % 128;
        i = i3;
        if (i2 >= 23) {
            int i4 = i3 + 125;
            j = i4 % 128;
            if (i4 % 2 == 0 ? i2 <= 517 : i2 <= 31416) {
                this.c = i2 - 3;
                this.b = i2 - 4;
                Log4KeysLogger log4KeysLogger = a;
                Object[] objArr = new Object[1];
                l("챏휛\ue39e뺯ꆡ\udf5a䒞俨䯛\ue945ᖻ닐쭒泖셋綀\ue758✆\ue756⑩䰛獖④ᅾ쉔ꫜ", 24 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr);
                log4KeysLogger.debug(((String) objArr[0]).intern(), Integer.valueOf(this.b));
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        l("鲵\u1978ᤲ鮅囼⠘騴廦椽\uf6e4逄剺吸磡蹩\u180e넷溍", 'B' - AndroidCharacter.getMirror('0'), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(i2);
        throw new com.assaabloy.mobilekeys.api.ble.b.a.c(sb.toString());
    }

    public final List<e> e(byte[] bArr) throws Throwable {
        ArrayList arrayList = new ArrayList();
        List<byte[]> listA = a(bArr, this.b);
        int size = listA.size();
        if (size == 1) {
            arrayList.add(new e(e.b.c, 0, bArr));
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = i + 81;
                j = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                if (i2 == 0) {
                    arrayList.add(new e(e.b.a, (size - 1) & 31, listA.get(i2)));
                } else {
                    int i4 = size - 1;
                    if (i2 == i4) {
                        arrayList.add(new e(e.b.e, 0, listA.get(i2)));
                    } else {
                        arrayList.add(new e(e.b.d, (i4 - i2) & 31, listA.get(i2)));
                    }
                }
            }
        }
        int i5 = i + 65;
        j = i5 % 128;
        if (i5 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    private static byte[] d(byte[] bArr, byte b) {
        int i2 = (j + 59) % 128;
        i = i2;
        if (bArr == null) {
            int i3 = i2 + 27;
            j = i3 % 128;
            return i3 % 2 != 0 ? new byte[]{b} : new byte[]{b};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        int i4 = 0;
        int i5 = 1;
        while (i4 < length) {
            bArr2[i5] = bArr[i4];
            i4++;
            i5++;
        }
        bArr2[0] = b;
        return bArr2;
    }
}
