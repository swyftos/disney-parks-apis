package com.assaabloy.seos.c.a.e;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKey;
import com.assaabloy.seos.access.crypto.SymmetricKeyWrapProvider;
import com.assaabloy.seos.c.j.j;
import com.assaabloy.seos.c.j.x;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import com.e.b.q;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements SymmetricKey, com.assaabloy.seos.c.a.c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long f;
    private static int g;
    private static int h;
    private static long i;
    private static char[] j;
    private Cipher a;
    private Cipher b;
    private final Key c;
    private final byte[] d;
    private final EncryptionAlgorithm e;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, byte r6, int r7) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r5 = r5 + 107
            int r7 = r7 * 4
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.c.a.e.c.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r5
            r5 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L21:
            int r3 = r3 + 1
            r4 = r1[r6]
        L25:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.a.e.c.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        h = 1;
        i = 8142165634756103598L;
        j = new char[]{29842, 9768, 53680, 33543, 16007, 59419, 39911, 13615, 57587, 37455, 19919, 65364, 43572, 17855, 63293, 41604, 23558, 62631, 42537, 20897, 771, 48847, 26648, 7140, 46432, 24828, 4692, 52677, 32512, 10855, 48945, 60915, 6772, 18576, 62803, 9161, 20519, 65276, 11048, 22994, 34322, 13469, 25081, 36458, 15586, 26948, 38861, 50255, 29431, 40751, 52651, 31318, 43144, 54537, 608, 45265, 56678, 3010, 47168, 59022, 62602, 42534, 20899, 771, 48771, 26653, 7141, 46382, 24811, 4673, 52681, 32606, 10798, 50594, 30526, 60489, 48869, 18805, 7118, 42590, 28869, 807, 44462, 30764, 2755, 54540, 26517, 13035, 56684, 28657, 14853, 50371, 38738, 8636, 52276, 62593, 42537, 20913, 834, 48799, 26645, 7141, 46442, 24818, 4686, 52682};
        f = 3109865435020043848L;
    }

    public c(EncryptionAlgorithm encryptionAlgorithm, Key key) {
        this.e = encryptionAlgorithm;
        this.d = null;
        this.c = key;
    }

    private static void a(byte[] bArr, byte[] bArr2) {
        int i2 = h + 31;
        g = i2 % 128;
        for (int i3 = i2 % 2 != 0 ? 1 : 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ bArr2[i3]);
        }
        int i4 = h + 117;
        g = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void c(Cipher cipher, boolean z, byte[] bArr) throws Throwable {
        int i2;
        int i3 = h;
        g = (i3 + 45) % 128;
        if (z) {
            i2 = 1;
        } else {
            g = (i3 + 119) % 128;
            i2 = 2;
        }
        try {
            cipher.init(i2, this.c, new IvParameterSpec(bArr));
        } catch (InvalidAlgorithmParameterException | InvalidKeyException unused) {
            Object[] objArr = new Object[1];
            k("侖俟\uedbb싌҄얊ဘ\ueabe縘詸枚Ἇյ㜸ോ硃ꀾ\uddf8툂헆", KeyEvent.getDeadChar(0, 0) + 1, objArr);
            throw x.b(((String) objArr[0]).intern());
        }
    }

    private synchronized byte[] d(boolean z, byte[] bArr, byte[] bArr2, boolean z2) {
        try {
            if (this.a == null) {
                this.a = e();
            }
            c(this.a, z, bArr);
            int iBlockSize = this.e.blockSize();
            try {
                try {
                    if (!z2) {
                        return this.a.doFinal(bArr2);
                    }
                    int i2 = h + 93;
                    g = i2 % 128;
                    if (i2 % 2 != 0) {
                        throw null;
                    }
                    if (z) {
                        byte[] bArrUpdate = this.a.update(bArr2);
                        int length = iBlockSize - (bArr2.length % iBlockSize);
                        byte[] bArr3 = new byte[iBlockSize];
                        bArr3[0] = -128;
                        byte[] bArrDoFinal = this.a.doFinal(bArr3, 0, length);
                        if (bArrUpdate == null) {
                            return bArrDoFinal;
                        }
                        byte[] bArrB = j.b(bArrUpdate, bArrDoFinal);
                        h = (g + 89) % 128;
                        return bArrB;
                    }
                    byte[] bArrDoFinal2 = this.a.doFinal(bArr2);
                    int length2 = bArrDoFinal2.length - 1;
                    while (length2 > 0) {
                        int i3 = (h + 123) % 128;
                        g = i3;
                        if (bArrDoFinal2[length2] != 0) {
                            break;
                        }
                        int i4 = i3 + 67;
                        h = i4 % 128;
                        length2 = i4 % 2 == 0 ? length2 + 123 : length2 - 1;
                    }
                    if (bArrDoFinal2[length2] == -128) {
                        return Arrays.copyOf(bArrDoFinal2, length2);
                    }
                    g = (h + 81) % 128;
                    Object[] objArr = new Object[1];
                    l((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 15, (char) ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 60, objArr);
                    throw x.d(((String) objArr[0]).intern());
                } catch (IllegalBlockSizeException unused) {
                    Object[] objArr2 = new Object[1];
                    l(View.combineMeasuredStates(0, 0) + 20, (char) (6339 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), 74 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr2);
                    throw x.d(((String) objArr2[0]).intern());
                }
            } catch (BadPaddingException unused2) {
                Object[] objArr3 = new Object[1];
                l(11 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 95 - View.MeasureSpec.getSize(0), objArr3);
                throw x.d(((String) objArr3[0]).intern());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static /* synthetic */ Object e(int i2, int i3, int i4, int i5, Object[] objArr, int i10, int i11) {
        int i12 = ~i3;
        int i13 = i12 | i5;
        int i14 = ~(i13 | i4);
        int i15 = (~i4) | (~((~i5) | i3));
        int i16 = (~(i4 | i5)) | (~(i12 | i4)) | (~i13);
        int i17 = i3 + i5 + i11 + ((-953487067) * i10) + ((-1992133889) * i2);
        int i18 = i17 * i17;
        int i19 = (1737059190 * i3) + 1765277696 + (1051104396 * i5) + (i14 * (-342977397)) + (342977397 * i15) + ((-342977397) * i16) + (1394081792 * i11) + ((-1703411712) * i10) + (1961361408 * i2) + (907935744 * i18);
        int i20 = ((i3 * 272661978) - 2115615402) + (i5 * 272662804) + (i14 * 413) + (i15 * (-413)) + (i16 * 413) + (i11 * 272662391) + (i10 * 2077717299) + (i2 * 1957688713) + (i18 * 166854656);
        int i21 = i19 + (i20 * i20 * (-213778432));
        byte b = 0;
        if (i21 == 1) {
            c cVar = (c) objArr[0];
            c cVar2 = new c(cVar.e, com.assaabloy.seos.c.a.d.d(cVar, (byte[]) objArr[1], ((Number) objArr[2]).intValue(), (byte[]) objArr[3]));
            h = (g + 121) % 128;
            return cVar2;
        }
        if (i21 == 2) {
            c cVar3 = (c) objArr[0];
            int i22 = (g + 109) % 128;
            h = i22;
            EncryptionAlgorithm encryptionAlgorithm = cVar3.e;
            g = (i22 + 21) % 128;
            return encryptionAlgorithm;
        }
        byte[] bArr = (byte[]) objArr[0];
        int length = bArr.length - 1;
        h = (g + 37) % 128;
        while (length >= 0) {
            h = (g + 87) % 128;
            byte b2 = bArr[length];
            byte b3 = (byte) ((b2 & 255) >>> 7);
            byte b4 = (byte) (b2 << 1);
            bArr[length] = b4;
            bArr[length] = (byte) (b | b4);
            length--;
            b = b3;
        }
        return null;
    }

    static void init$0() {
        $$a = new byte[]{15, -17, 118, -113};
        $$b = 27;
    }

    private static void k(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i3 = $11 + 99;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(i ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                break;
            }
            $10 = ($11 + 13) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(i)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int edgeSlop = 1982 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int i10 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b = (byte) ($$b & 5);
                    byte b2 = (byte) (b - 1);
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Long.TYPE;
                    objE = e.a(edgeSlop, i10, threadPriority, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2079, 20 - Color.red(0), (char) (View.MeasureSpec.getSize(0) + 56878), 1600006126, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 125) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        String str2 = new String(cArrA, 4, cArrA.length - 4);
        int i11 = $10 + 33;
        $11 = i11 % 128;
        if (i11 % 2 != 0) {
            objArr[0] = str2;
        } else {
            int i12 = 52 / 0;
            objArr[0] = str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ce  */
    private static void l(int i2, char c, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char c2;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(j[i3 + i5])};
                Object objE = e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1218;
                    int i10 = 20 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    byte b = (byte) ($$b & 7);
                    i4 = -171558535;
                    byte b2 = (byte) (b - 3);
                    c2 = 1;
                    objE = e.a(iIndexOf, i10, scrollBarSize, 1794125508, false, $$c(b, b2, b2), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    c2 = 1;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i5;
                long j3 = f;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[2] = Long.valueOf(j3);
                objArr3[c2] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = e.e(1318219869);
                if (objE2 == null) {
                    int gidForName = 2098 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int iBlue = Color.blue(0) + 19;
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 60987);
                    byte length = (byte) $$a.length;
                    byte b3 = (byte) (length - 4);
                    String str$$c = $$c(length, b3, b3);
                    Class cls2 = Long.TYPE;
                    objE2 = e.a(gidForName, iBlue, bitsPerPixel, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[2];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = e.e(i4);
                if (objE3 == null) {
                    objE3 = e.a(2386 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i2];
        oVar.a = 0;
        $11 = ($10 + 87) % 128;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                String str = new String(cArr);
                $10 = ($11 + 63) % 128;
                objArr[0] = str;
                return;
            }
            int i12 = $10 + 113;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                cArr[i11] = (char) jArr[i11];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = e.e(-171558535);
                if (objE4 == null) {
                    objE4 = e.a(2387 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 'A' - AndroidCharacter.getMirror('0'), (char) (4679 - KeyEvent.getDeadChar(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                throw null;
            }
            cArr[i11] = (char) jArr[i11];
            Object[] objArr6 = {oVar, oVar};
            Object objE5 = e.e(-171558535);
            if (objE5 == null) {
                objE5 = e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2387, 17 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (4679 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final EncryptionAlgorithm algorithm() {
        Object[] objArr = {this};
        int iNextInt = new Random().nextInt();
        int iMyPid = Process.myPid();
        return (EncryptionAlgorithm) e(Thread.activeCount(), 60698131, iNextInt, -60698129, objArr, (int) Thread.currentThread().getId(), iMyPid);
    }

    public final byte[] b(byte[] bArr) throws Throwable {
        int i2;
        g = (h + 101) % 128;
        int iBlockSize = this.e.blockSize();
        int length = bArr.length % iBlockSize;
        int i3 = length == 0 ? 1 : 0;
        int length2 = (bArr.length / iBlockSize) + (i3 ^ 1);
        Cipher cipherE = e();
        c(cipherE, false, new byte[iBlockSize]);
        try {
            if (i3 != 0) {
                g = (h + 109) % 128;
                return cipherE.doFinal(bArr);
            }
            if (length2 == 1) {
                int i4 = h + 29;
                g = i4 % 128;
                if (i4 % 2 != 0) {
                    Object[] objArr = new Object[1];
                    k("\uf05c\uf01fī\udfe6\ue81b\uf1c8പ啷䩕曺竬⬆못\udbe2၃䱺ῃㄦ켫\ue184敬阖櫽ᬥ쩻쮞ƨ뱺⾥ₜ뼰톱瓮虓婴\u0af8\uda10ﬅ\uf18b갭", 1 - View.combineMeasuredStates(1, 0), objArr);
                    throw x.d(((String) objArr[0]).intern());
                }
                Object[] objArr2 = new Object[1];
                k("\uf05c\uf01fī\udfe6\ue81b\uf1c8പ啷䩕曺竬⬆못\udbe2၃䱺ῃㄦ켫\ue184敬阖櫽ᬥ쩻쮞ƨ뱺⾥ₜ뼰톱瓮虓婴\u0af8\uda10ﬅ\uf18b갭", View.combineMeasuredStates(0, 0) + 1, objArr2);
                throw x.d(((String) objArr2[0]).intern());
            }
            byte[] bArrDoFinal = cipherE.doFinal(bArr, bArr.length - iBlockSize, iBlockSize);
            c(cipherE, false, new byte[iBlockSize]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            int i5 = 0;
            while (true) {
                i2 = length2 - 2;
                if (i5 >= i2) {
                    break;
                }
                h = (g + 17) % 128;
                byteBufferAllocate.put(cipherE.update(bArr, i5 * iBlockSize, iBlockSize));
                i5++;
            }
            int i10 = i2 * iBlockSize;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i10 + length);
            byte[] bArrUpdate = cipherE.update(bArrCopyOfRange);
            if (bArrUpdate != null) {
                byteBufferAllocate.put(bArrUpdate);
            }
            int i11 = iBlockSize - length;
            byteBufferAllocate.put(cipherE.doFinal(bArrDoFinal, length, i11));
            a(bArrCopyOfRange, Arrays.copyOfRange(bArrDoFinal, 0, i11));
            byteBufferAllocate.put(bArrCopyOfRange);
            return byteBufferAllocate.array();
        } catch (BadPaddingException | IllegalBlockSizeException unused) {
            Object[] objArr3 = new Object[1];
            l((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 17, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 32769), KeyEvent.getMaxKeyCode() >> 16, objArr3);
            throw x.d(((String) objArr3[0]).intern());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a A[Catch: all -> 0x0023, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x001d, B:18:0x0033, B:20:0x003a, B:22:0x0045, B:24:0x004b, B:26:0x0058, B:28:0x005e, B:29:0x006c, B:32:0x0082, B:34:0x008d, B:35:0x0094, B:25:0x0056, B:16:0x0029, B:17:0x002a, B:14:0x0027), top: B:40:0x0001, inners: #1 }] */
    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final synchronized byte[] cmac(byte[] bArr) {
        int iBlockSize;
        int i2;
        byte[] bArr2;
        int i3;
        byte b;
        iBlockSize = this.e.blockSize();
        byte[] bArr3 = new byte[iBlockSize];
        int length = bArr.length / iBlockSize;
        int length2 = bArr.length % iBlockSize;
        if (length2 <= 0) {
            int i4 = g + 97;
            h = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (bArr.length == 0) {
                h = (g + 89) % 128;
                i2 = 1;
            } else {
                i2 = 0;
            }
        } else {
            h = (g + 89) % 128;
            i2 = 1;
        }
        int i5 = length - (i2 ^ 1);
        bArr2 = new byte[iBlockSize];
        if (i2 != 0) {
            h = (g + 21) % 128;
            i3 = length2;
        } else {
            i3 = iBlockSize;
        }
        int i10 = i5 * iBlockSize;
        System.arraycopy(bArr, i10, bArr2, 0, i3);
        if (i2 != 0) {
            g = (h + 67) % 128;
            b = -128;
        } else {
            b = bArr2[length2];
        }
        bArr2[length2] = b;
        if (this.b == null) {
            g = (h + 61) % 128;
            this.b = e();
        }
        c(this.b, true, bArr3);
        byte[] bArrE = e(this.b.update(bArr3));
        byte[] bArrE2 = e(bArrE);
        if (i2 != 0) {
            bArrE = bArrE2;
        }
        a(bArr2, bArrE);
        c(this.b, true, bArr3);
        for (int i11 = 0; i11 < i10; i11 += iBlockSize) {
            this.b.update(bArr, i11, iBlockSize);
        }
        return this.b.update(bArr2, 0, iBlockSize);
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final byte[] decrypt(byte[] bArr, byte[] bArr2, boolean z) {
        h = (g + 83) % 128;
        byte[] bArrD = d(false, bArr2, bArr, z);
        int i2 = h + 83;
        g = i2 % 128;
        if (i2 % 2 == 0) {
            return bArrD;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final SymmetricKey deriveNIST_800_108(byte[] bArr, int i2, byte[] bArr2) {
        Object[] objArr = {this, bArr, Integer.valueOf(i2), bArr2};
        int iMyTid = Process.myTid();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        return (SymmetricKey) e((int) Process.getStartElapsedRealtime(), -1767348091, iMyTid, 1767348092, objArr, (int) Process.getStartUptimeMillis(), startElapsedRealtime);
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final void destroy() {
        g = (h + 31) % 128;
        if (this.d != null) {
            new Random().nextBytes(this.d);
            h = (g + 121) % 128;
        }
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final byte[] encrypt(byte[] bArr, byte[] bArr2, boolean z) {
        int i2 = g + 7;
        h = i2 % 128;
        int i3 = i2 % 2;
        return d(true, bArr2, bArr, z);
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final byte[] getBytes() throws Throwable {
        byte[] bArr = this.d;
        if (bArr == null) {
            Object[] objArr = new Object[1];
            k("⯻⮰\ue9b7ହ\u0083뮕\ud9e2軛F蹷깰愐慓㌴쒧ى쐗\ud9ff\u1bfaꮘ뺂纎븱儧ᇃ⍃", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1, objArr);
            throw new IllegalStateException(((String) objArr[0]).intern());
        }
        h = (g + 35) % 128;
        byte[] bArr2 = (byte[]) bArr.clone();
        g = (h + 83) % 128;
        return bArr2;
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final byte[] protect(List<SymmetricKey> list) throws Throwable {
        Object[] objArr = new Object[1];
        k("︶ﹸ\udbfb聆㋅\ue53e劐嬇廭밣┓㾾뒞ŵ俔墶ᆩ\uebbd邑\uf521欆䳧㕍ྜ쐇ᅀ帬\ua8cb⇘祉", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, objArr);
        throw new UnsupportedOperationException(((String) objArr[0]).intern());
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKey
    public final List<SymmetricKey> unprotect(byte[] bArr, SymmetricKeyWrapProvider symmetricKeyWrapProvider) throws Throwable {
        h = (g + 103) % 128;
        int iKeySize = this.e.keySize();
        int i2 = 0;
        if (bArr.length % iKeySize == 0) {
            ArrayList arrayList = new ArrayList();
            g = (h + 61) % 128;
            while (i2 < bArr.length) {
                int i3 = i2 + iKeySize;
                arrayList.add(symmetricKeyWrapProvider.wrap(this.e, b(Arrays.copyOfRange(bArr, i2, i3))));
                i2 = i3;
            }
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        l(13 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) Color.argb(0, 0, 0, 0), 17 - (ViewConfiguration.getTouchSlop() >> 8), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(bArr.length);
        Object[] objArr2 = new Object[1];
        l((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 30, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 19409), 31 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(iKeySize);
        throw x.b(sb.toString());
    }

    public c(EncryptionAlgorithm encryptionAlgorithm, byte[] bArr) {
        this.e = encryptionAlgorithm;
        this.d = bArr;
        this.c = new SecretKeySpec(bArr, encryptionAlgorithm.algorithmName());
    }

    public c(EncryptionAlgorithm encryptionAlgorithm, String str, byte[] bArr) {
        this.e = encryptionAlgorithm;
        this.d = bArr;
        this.c = new SecretKeySpec(bArr, str);
    }

    private static byte[] e(byte[] bArr) {
        h = (g + 79) % 128;
        byte[] bArr2 = (byte[]) bArr.clone();
        boolean zBooleanValue = ((Boolean) com.assaabloy.seos.c.j.d.c((int) SystemClock.elapsedRealtime(), new Object[]{Byte.valueOf(bArr2[0]), 7}, Process.myUid(), Thread.currentThread().getPriority(), -582689382, (int) SystemClock.uptimeMillis(), 582689382)).booleanValue();
        int priority = Thread.currentThread().getPriority();
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        e(new Random().nextInt(), -768787157, priority, 768787157, new Object[]{bArr2}, (int) Process.getStartUptimeMillis(), iFreeMemory);
        if (zBooleanValue) {
            int i2 = h;
            int i3 = i2 + 31;
            g = i3 % 128;
            if (i3 % 2 != 0) {
                int length = bArr2.length % 0;
                bArr2[length] = (byte) (bArr2[length] ^ 108);
            } else {
                int length2 = bArr2.length - 1;
                bArr2[length2] = (byte) (bArr2[length2] ^ SeosApduFactory.INS_AUTHENTICATE);
            }
            g = (i2 + 21) % 128;
        }
        return bArr2;
    }

    private Cipher e() throws Throwable {
        g = (h + 21) % 128;
        try {
            Cipher cipher = Cipher.getInstance(this.e.algorithmTransformation());
            h = (g + 11) % 128;
            return cipher;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            k("\ued72\ued33\ue6a2眖ྟ쭹ꗓ䡄烥腣퉁ᆺꞗ㱦뢗盱ˊ횢柎\udb2f砒熎숎↔흒ⱟꥁ蚘㋊", (ViewConfiguration.getJumpTapTimeout() >> 16) + 1, objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.e.algorithmTransformation());
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    @Override // com.assaabloy.seos.c.a.c
    public final Key b() {
        int i2 = (h + 31) % 128;
        g = i2;
        Key key = this.c;
        h = (i2 + 19) % 128;
        return key;
    }

    private static void d(byte[] bArr) {
        int priority = Thread.currentThread().getPriority();
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        e(new Random().nextInt(), -768787157, priority, 768787157, new Object[]{bArr}, (int) Process.getStartUptimeMillis(), iFreeMemory);
    }
}
