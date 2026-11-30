package com.assaabloy.mobilekeys.api.internal.q;

import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import org.bouncycastle.crypto.digests.MD5Digest;

/* JADX INFO: loaded from: classes13.dex */
class a extends q {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int[] a;
    private static char b;
    private static char e;
    private static char f;
    private static int g;
    private static long h;
    private static int i;
    private static char j;
    private static int l;
    private static int o;
    private final Context d;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(short r7, int r8, int r9) {
        /*
            int r7 = r7 + 66
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.a.$$c
            int r9 = r9 * 3
            int r9 = 1 - r9
            int r8 = r8 * 2
            int r8 = 4 - r8
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r5 = r2
            r0 = r8
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2a:
            int r7 = r7 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.a.$$g(short, int, int):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        l = 0;
        o = 1;
        i = 0;
        g = 1;
        c();
        e();
        TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
        int i2 = l + 11;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    a(Context context) {
        this.d = context;
    }

    protected static byte[] b() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        g = (i + 43) % 128;
        return bArr;
    }

    static void c() {
        h = 167786073721684683L;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
    private void e(byte[] bArr) throws Throwable {
        OutputStream outputStream = null;
        try {
            try {
                Context context = this.d;
                Object[] objArr = new Object[1];
                p("夳錏얄ⶉ悀ﺰ퇕渉\ueecc뒚휕\ue844", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 11, objArr);
                String strIntern = ((String) objArr[0]).intern();
                i = (g + 93) % 128;
                try {
                    Object[] objArr2 = {strIntern, 0};
                    Object[] objArr3 = new Object[1];
                    n("跕\u0a50趴㝈氊פּဳ⋝ᕪ\uf53d刔\udb71밖鷫줮瑻䟀㪚ꇤ\ued11\ueed6썋ᢎ薛熠桬ｄ", 1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr3);
                    Class<?> cls = Class.forName((String) objArr3[0]);
                    Object[] objArr4 = new Object[1];
                    n("褍⪸襢䴩䳼脤猜䇮ᆛ헕⡽렕룢봙덕ᝐ䌈ᩨ", ViewConfiguration.getTouchSlop() >> 8, objArr4);
                    OutputStream outputStream2 = (OutputStream) cls.getMethod((String) objArr4[0], String.class, Integer.TYPE).invoke(context, objArr2);
                    try {
                        outputStream2.write(bArr);
                        try {
                            outputStream2.close();
                        } catch (IOException unused) {
                        }
                    } catch (IOException unused2) {
                        outputStream = outputStream2;
                        InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
                        try {
                            Object[] objArr5 = new Object[1];
                            m(new int[]{-1193451258, 878491182, 1776357740, -384904710, -105214043, -1950130065, 1977535619, 1148877941, -227087679, -753123834}, 20 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr5);
                            throw new ApiException(internalErrorCode, ((String) objArr5[0]).intern(), MobileKeysApiAdditionalErrorCode.WRITE_FILE_FAILED);
                        } catch (Throwable th2) {
                            th = th2;
                            if (outputStream != null) {
                                throw th;
                            }
                            try {
                                outputStream.close();
                                i = (g + 31) % 128;
                                throw th;
                            } catch (IOException unused3) {
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        outputStream = outputStream2;
                        if (outputStream != null) {
                            throw th;
                        }
                        outputStream.close();
                        i = (g + 31) % 128;
                        throw th;
                    }
                } catch (Throwable th4) {
                    Throwable cause = th4.getCause();
                    if (cause == null) {
                        throw th4;
                    }
                    throw cause;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException unused4) {
        }
    }

    private byte[] f() throws Throwable {
        String strH = h();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (byteArrayOutputStream.size() < 16) {
            int i2 = g + 79;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                byte[] bytes = HexUtils.toBytes(strH);
                byteArrayOutputStream.write(bytes, 0, bytes.length);
            } else {
                byte[] bytes2 = HexUtils.toBytes(strH);
                byteArrayOutputStream.write(bytes2, 0, bytes2.length);
            }
        }
        byte[] bArrCopyOf = Arrays.copyOf(byteArrayOutputStream.toByteArray(), 16);
        i = (g + 19) % 128;
        return bArrCopyOf;
    }

    private static byte[] g() throws Throwable {
        i = (g + 37) % 128;
        try {
            Object[] objArr = new Object[1];
            m(new int[]{-1504879944, 668108722, -672395221, -760881000, 1805873563, 1697851184, -1033800585, 172582620}, Color.blue(0) + 14, objArr);
            Class<?> cls = Class.forName(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            m(new int[]{1793135553, 1213346900}, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 3, objArr2);
            Double d = (Double) cls.getDeclaredField(((String) objArr2[0]).intern()).get(null);
            Object[] objArr3 = new Object[1];
            m(new int[]{-1504879944, 668108722, -672395221, -760881000, -203589141, 733881875, 1515111308, -1302853052}, 16 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr3);
            Class<?> cls2 = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            p("ꅢ鞀癤\ued8d漣䖤㓙잇寙⮗", 9 - Color.argb(0, 0, 0, 0), objArr4);
            double dLongBitsToDouble = Double.longBitsToDouble(Double.doubleToRawLongBits(d.doubleValue()) ^ Double.doubleToRawLongBits(((Double) cls2.getDeclaredField(((String) objArr4[0]).intern()).get(null)).doubleValue()));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(32);
            g = (i + 41) % 128;
            while (byteBufferAllocate.position() < 16) {
                byteBufferAllocate.putDouble(d.doubleValue()).putDouble(dLongBitsToDouble);
            }
            Object[] objArr5 = new Object[1];
            p("·㸪ɡ啶壙챖㣞ꐥ펹텰鼁웝쉋䊹\ueb77ᱵ\uf7d2ꃹ둬\udd99", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20, objArr5);
            Class<?> cls3 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            p("ࣧ刎倱\udc76둬\udd99", 5 - Color.blue(0), objArr6);
            String strIntern = ((String) objArr6[0]).intern();
            Object[] objArr7 = new Object[1];
            m(new int[]{-1504879944, 668108722, -1534859178, 195121782, 1045181230, 1188832205, 1679570785, -1930561565, -1325082255, -1911066434}, 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr7);
            Method method = cls3.getMethod(strIntern, Class.forName(((String) objArr7[0]).intern()));
            Object[] objArr8 = new Object[1];
            m(new int[]{-1504879944, 668108722, -1534859178, 195121782, 1045181230, 1188832205, 1679570785, -1930561565, -1325082255, -1911066434}, (ViewConfiguration.getPressedStateDuration() >> 16) + 18, objArr8);
            Class<?> cls4 = Class.forName(((String) objArr8[0]).intern());
            Object[] objArr9 = new Object[1];
            p("\u0adf쒳䄸Ｔꝇല뢴︃掺ꇕ幗執市띲", KeyEvent.normalizeMetaState(0) + 13, objArr9);
            method.invoke(byteBufferAllocate, cls4.getField(((String) objArr9[0]).intern()).get(null));
            return Arrays.copyOf(byteBufferAllocate.array(), 16);
        } catch (Exception unused) {
            InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
            Object[] objArr10 = new Object[1];
            m(new int[]{-1193451258, 878491182, 1776357740, -384904710, 412584546, -1650686755, 1789499062, 1174649271, -180351416, -270255739, 1675662081, -1315549646, -340048527, 911278538, -828466474, 1368859935, -839752049, -1231457352, -1833816939, 729463071}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 39, objArr10);
            throw new ApiException(internalErrorCode, ((String) objArr10[0]).intern(), MobileKeysApiAdditionalErrorCode.GENERATING_WRAPPING_KEY_FAILED);
        }
    }

    private String h() throws Throwable {
        i = (g + 109) % 128;
        ContentResolver contentResolver = this.d.getContentResolver();
        Object[] objArr = new Object[1];
        m(new int[]{-2097666322, 807618173, 151025206, -1255112387, 1685459870, 141473724}, 10 - (KeyEvent.getMaxKeyCode() >> 16), objArr);
        String strIntern = ((String) objArr[0]).intern();
        g = (i + 17) % 128;
        try {
            Object[] objArr2 = {contentResolver, strIntern};
            Object[] objArr3 = new Object[1];
            n("湤뎝清伆헇茊씳\uf7dd\uf6db䳰⩚\u0e71徴\u243b녡ꅹꑽ荝\ud9bb㡍ഊ窺惋傛鈀톰蜐\uebf8\ufaf7䢭⸝Ȫ䎷\u200c땬ꔚ", ExpandableListView.getPackedPositionGroup(0L), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            n("ꑔ\ue083ꐳ폰蛒Ῥ칹ﲶ㳰\u1ff5뚡ջ間", Process.myTid() >> 22, objArr4);
            String str = (String) cls.getMethod((String) objArr4[0], ContentResolver.class, String.class).invoke(null, objArr2);
            if (str.length() % 2 == 0) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            Object[] objArr5 = new Object[1];
            p("੫늼", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1, objArr5);
            sb.append(((String) objArr5[0]).intern());
            sb.append(str);
            return sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    static void init$0() {
        $$a = new byte[]{18, 37, -110, -110};
        $$b = 74;
    }

    static void init$1() {
        $$d = new byte[]{24, -63, -23, 94, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -72, 11, -13, -7, 66, -56, 50, -63, 57, -57, 51, -56, 60, -66, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -54, -18, 4, 56, -62, -8, -9, 12, -16, 1, 10, -14, 59, -71, SeosApduFactory.INS_AMR, -58, -15, -1, 60, -54, -21, -3, 15, -3, -4, -13, -6, -13, 72, -66, -5, 10, -10, -6, 4, -9, 3, -23, 3, 66, -56, -15, -1, -3, -5, -2, 61, -56, 50, -56, 50, -58, 62, -66};
        $$e = 98;
    }

    static void init$2() {
        $$c = new byte[]{91, -36, -2, 23};
        $$f = 152;
    }

    private static void m(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = a;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i11 = 0;
            while (i11 < length) {
                $11 = ($10 + 109) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        i3 = i4;
                        int iLastIndexOf = 2216 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i10, i10);
                        int scrollBarSize = 20 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        byte b2 = (byte) (-$$c[i3]);
                        byte b3 = (byte) (b2 - 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, scrollBarSize, doubleTapTimeout, -1131886286, false, $$g(b2, b3, b3), new Class[]{cls});
                    } else {
                        i3 = i4;
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = i3;
                    i5 = i5;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int i12 = i4;
        int i13 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = a;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            $11 = ($10 + 5) % 128;
            int i14 = 0;
            while (i14 < length3) {
                int i15 = $10 + 11;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        int scrollDefaultDelay = 2217 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int trimmedLength = 20 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                        byte b4 = (byte) (-$$c[i12]);
                        byte b5 = (byte) (b4 - 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, trimmedLength, cIndexOf, -1131886286, false, $$g(b4, b5, b5), new Class[]{cls});
                    }
                    iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i14 %= 1;
                } else {
                    cArr = cArr;
                    iArr5 = iArr5;
                    Object[] objArr4 = {Integer.valueOf(iArr5[i14])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE3 == null) {
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 2217;
                        int edgeSlop = 20 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        byte b10 = (byte) (-$$c[i12]);
                        byte b11 = (byte) (b10 - 2);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, edgeSlop, minimumFlingVelocity, -1131886286, false, $$g(b10, b11, b11), new Class[]{cls});
                    }
                    iArr6[i14] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    i14++;
                }
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i17 = iArr[i16];
            char c2 = (char) (i17 >> 16);
            cArr3[c] = c2;
            char c3 = (char) i17;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i16 + 1] >> 16);
            cArr3[i12] = c4;
            char c5 = (char) iArr[i16 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            com.e.b.n.a(iArr4);
            $11 = ($10 + 101) % 128;
            int i18 = 0;
            while (i18 < i13) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = com.e.b.n.d(i19);
                Object[] objArr5 = new Object[4];
                objArr5[3] = nVar;
                objArr5[i12] = nVar;
                objArr5[1] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 18 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1545368315, false, $$g(b12, b13, b13), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                i13 = 16;
            }
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[1] = (char) i23;
            cArr3[i12] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            com.e.b.n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[1];
            cArr2[(i24 * 2) + 2] = cArr3[i12];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            int i25 = i12;
            Object[] objArr6 = new Object[i25];
            objArr6[1] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                i13 = 16;
                byte b14 = (byte) 1;
                byte b15 = (byte) (b14 - 1);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1199, 18 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (ViewConfiguration.getEdgeSlop() >> 16), -898472669, false, $$g(b14, b15, b15), new Class[]{Object.class, Object.class});
            } else {
                i13 = 16;
            }
            ((Method) objE5).invoke(null, objArr6);
            $11 = ($10 + 35) % 128;
            i12 = i25;
            c = 0;
        }
    }

    private static void n(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(h ^ (-8505602535158831873L), charArray, i2);
        qVar.b = 4;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(h)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 1982;
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                    char c = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    byte b2 = (byte) 0;
                    String str$$g = $$g((byte) 42, b2, b2);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, jumpTapTimeout, c, 1999382606, false, str$$g, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2078, (ViewConfiguration.getPressedStateDuration() >> 16) + 20, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 56878), 1600006126, false, $$g((byte) 41, b3, b3), new Class[]{Object.class, Object.class});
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

    private static void p(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr = new char[charArray.length];
        int i3 = 0;
        kVar.c = 0;
        int i4 = 2;
        char[] cArr2 = new char[2];
        $10 = ($11 + 119) % 128;
        while (true) {
            int i5 = kVar.c;
            if (i5 >= charArray.length) {
                objArr[0] = new String(cArr, 0, i2);
                return;
            }
            int i10 = $10 + 117;
            $11 = i10 % 128;
            int i11 = 58224;
            char c = 1;
            if (i10 % i4 == 0) {
                cArr2[i3] = charArray[i5];
                cArr2[i3] = charArray[i5];
            } else {
                cArr2[i3] = charArray[i5];
                cArr2[1] = charArray[i5 + 1];
            }
            int i12 = i3;
            while (i12 < 16) {
                $10 = ($11 + 39) % 128;
                char c2 = cArr2[c];
                char c3 = cArr2[i3];
                char c4 = c;
                int i13 = (c3 + i11) ^ ((c3 << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                int i14 = c3 >>> 5;
                int i15 = i4;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(j);
                    objArr2[i15] = Integer.valueOf(i14);
                    objArr2[c4] = Integer.valueOf(i13);
                    objArr2[i3] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 18, (char) (36921 - View.MeasureSpec.getMode(i3)), -1173732311, false, $$g((byte) 48, b2, b2), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    cArr2[c4] = cCharValue;
                    char c5 = cArr2[i3];
                    int i16 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(e);
                    objArr3[i15] = Integer.valueOf(i17);
                    objArr3[c4] = Integer.valueOf(i16);
                    objArr3[i3] = Integer.valueOf(c5);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i18 = i3;
                        byte b3 = (byte) i18;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (ViewConfiguration.getWindowTouchSlop() >> 8), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18, (char) (Gravity.getAbsoluteGravity(i18, i18) + 36921), -1173732311, false, $$g((byte) 48, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    $11 = ($10 + 107) % 128;
                    c = c4;
                    i4 = i15;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i19 = i4;
            char c10 = c;
            int i20 = kVar.c;
            cArr[i20] = cArr2[0];
            cArr[i20 + 1] = cArr2[c10];
            Object[] objArr4 = new Object[i19];
            objArr4[c10] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - ExpandableListView.getPackedPositionType(0L), 16 - View.MeasureSpec.getMode(0), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 52122), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i4 = i19;
            i3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void q(short r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = 105 - r7
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r5 = r5 * 4
            int r5 = r5 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.q.a.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r4 = r5
            r7 = r6
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r5]
        L29:
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.a.q(short, int, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void r(int r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 97
            int r8 = 41 - r8
            int r6 = r6 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.a.$$d
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L11
            r7 = r6
            r4 = r8
            r3 = r2
            goto L28
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            int r6 = r6 + 1
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            int r6 = r6 + (-3)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.a.r(int, int, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0170  */
    /* JADX WARN: Code duplicated, block: B:16:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:22:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:26:0x0296  */
    /* JADX WARN: Code duplicated, block: B:28:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x0303  */
    /* JADX WARN: Code duplicated, block: B:88:0x091b  */
    @Override // com.assaabloy.mobilekeys.api.internal.q.q
    final byte[] a() throws Throwable {
        int i2;
        Context applicationContext;
        Object[] objArr;
        Object objE;
        Object objE2;
        Object[] objArr2;
        int i3;
        char c;
        Object[] objArr3;
        Object[] objArr4;
        int i4;
        Object[] objArr5;
        char c2;
        Object[] objArr6 = new Object[1];
        m(new int[]{-2097666322, 807618173, -956253378, 708653098, -433852371, -336767662, -561488139, 831610060, 1429893478, 67470459, -1550653205, -1883431979}, 22 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        p("갷涫얄ⶉ讒䠴蒴㚘掼\u20c9\ue654혎\uf8aaᶬ㱃庺", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 16, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE3 == null) {
            int maximumDrawingCacheSize = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int tapTimeout = 18 - (ViewConfiguration.getTapTimeout() >> 16);
            char maximumDrawingCacheSize2 = (char) (3186 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
            byte b2 = (byte) 0;
            byte b3 = b2;
            Object[] objArr8 = new Object[1];
            q(b2, b3, (byte) (b3 | 8), objArr8);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, tapTimeout, maximumDrawingCacheSize2, -335408735, false, (String) objArr8[0], null);
        }
        long j2 = ((Field) objE3).getLong(null);
        Class cls = Integer.TYPE;
        if (j2 != -1) {
            i = (g + 53) % 128;
            if (j2 + 1960 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                g = (i + 97) % 128;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE4 == null) {
                    int i5 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1104;
                    int iAlpha = 18 - Color.alpha(0);
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 3187);
                    byte b4 = (byte) 0;
                    i2 = 3;
                    byte b5 = b4;
                    c2 = 0;
                    Object[] objArr9 = new Object[1];
                    q(b4, b5, (byte) (b5 + 5), objArr9);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i5, iAlpha, cIndexOf, -319531486, false, (String) objArr9[0], null);
                } else {
                    c2 = 0;
                    i2 = 3;
                }
                Object[] objArr10 = (Object[]) ((Field) objE4).get(null);
                objArr = new Object[4];
                int[] iArr = new int[1];
                objArr[c2] = iArr;
                int[] iArr2 = new int[1];
                objArr[1] = iArr2;
                objArr[i2] = new int[1];
                int i10 = ((int[]) objArr10[c2])[c2];
                int i11 = ((int[]) objArr10[1])[c2];
                String str = (String) objArr10[2];
                iArr[c2] = i10;
                iArr2[c2] = i11;
                objArr[2] = str;
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int i12 = ~startElapsedRealtime;
                int i13 = (~((-1028207376) | i12)) | 290005002;
                int i14 = ~(startElapsedRealtime | 1038696303);
                int i15 = ((((-1096027794) + ((i13 | i14) * (-713))) + (i14 * 1426)) + ((~(300493930 | i12)) * 713)) - 1377908103;
                int i16 = (i15 << 13) ^ i15;
                int i17 = i16 ^ (i16 >>> 17);
                ((int[]) objArr[i2])[c2] = i17 ^ (i17 << 5);
            } else {
                i2 = 3;
                Object[] objArr11 = new Object[1];
                m(new int[]{-2097666322, 807618173, -956253378, 708653098, 1762031186, -985276077, 460035984, -96543310, -1508175233, 1200553180, 1919532284, 850919440, -1588495047, 891546286}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 26, objArr11);
                Class<?> cls2 = Class.forName(((String) objArr11[0]).intern());
                Object[] objArr12 = new Object[1];
                p("ᱧ\u2d76佷怡在欖掭Ӥ魑㛮ࠫ\u0bde꧰⅚崨䏙搙볽", 18 - ExpandableListView.getPackedPositionGroup(0L), objArr12);
                applicationContext = (Context) cls2.getMethod(((String) objArr12[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    g = (i + 71) % 128;
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                Object[] objArr13 = new Object[1];
                m(new int[]{-1504879944, 668108722, -672395221, -760881000, -860046998, -382627686, 1497663267, 342155042}, KeyEvent.normalizeMetaState(0) + 16, objArr13);
                Class<?> cls3 = Class.forName(((String) objArr13[0]).intern());
                Object[] objArr14 = new Object[1];
                p("孑郷在欖崨䏙\u0b65蹺령᱓ʭ仢䄧\uf87b倱\udc76", 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr14);
                int iIntValue = ((Integer) cls3.getMethod(((String) objArr14[0]).intern(), Object.class).invoke(null, this)).intValue();
                g = (i + 79) % 128;
                try {
                    Object[] objArr15 = {applicationContext, Integer.valueOf(iIntValue), 0, -1377908103};
                    byte[] bArr = $$d;
                    Object[] objArr16 = new Object[1];
                    r(bArr[5], (byte) (-bArr[100]), (byte) (-bArr[13]), objArr16);
                    Class<?> cls4 = Class.forName((String) objArr16[0]);
                    byte b10 = (byte) (bArr[64] - 1);
                    Object[] objArr17 = new Object[1];
                    r((byte) 26, b10, (byte) (b10 | 40), objArr17);
                    String str2 = (String) objArr17[0];
                    Object[] objArr18 = new Object[1];
                    n("跕\u0a50趴㝈氊פּဳ⋝ᕪ\uf53d刔\udb71밖鷫줮瑻䟀㪚ꇤ\ued11\ueed6썋ᢎ薛熠桬ｄ", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr18);
                    objArr = (Object[]) cls4.getMethod(str2, Class.forName((String) objArr18[0]), cls, cls, cls).invoke(null, objArr15);
                    if (applicationContext != null) {
                        i = (g + 41) % 128;
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE == null) {
                            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                            int i18 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17;
                            char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 3186);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            Object[] objArr19 = new Object[1];
                            q(b11, b12, (byte) (b12 + 5), objArr19);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout, i18, cResolveSizeAndState, -319531486, false, (String) objArr19[0], null);
                        }
                        ((Field) objE).set(null, objArr);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE2 == null) {
                                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 1105;
                                int iAlpha2 = 18 - Color.alpha(0);
                                char gidForName = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                                byte b13 = (byte) 0;
                                byte b14 = b13;
                                Object[] objArr20 = new Object[1];
                                q(b13, b14, (byte) (b14 | 8), objArr20);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, iAlpha2, gidForName, -335408735, false, (String) objArr20[0], null);
                            }
                            ((Field) objE2).set(null, lValueOf);
                            g = (i + 77) % 128;
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
        } else {
            i2 = 3;
            Object[] objArr110 = new Object[1];
            m(new int[]{-2097666322, 807618173, -956253378, 708653098, 1762031186, -985276077, 460035984, -96543310, -1508175233, 1200553180, 1919532284, 850919440, -1588495047, 891546286}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 26, objArr110);
            Class<?> cls5 = Class.forName(((String) objArr110[0]).intern());
            Object[] objArr111 = new Object[1];
            p("ᱧ\u2d76佷怡在欖掭Ӥ魑㛮ࠫ\u0bde꧰⅚崨䏙搙볽", 18 - ExpandableListView.getPackedPositionGroup(0L), objArr111);
            applicationContext = (Context) cls5.getMethod(((String) objArr111[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                g = (i + 71) % 128;
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr112 = new Object[1];
            m(new int[]{-1504879944, 668108722, -672395221, -760881000, -860046998, -382627686, 1497663267, 342155042}, KeyEvent.normalizeMetaState(0) + 16, objArr112);
            Class<?> cls6 = Class.forName(((String) objArr112[0]).intern());
            Object[] objArr113 = new Object[1];
            p("孑郷在欖崨䏙\u0b65蹺령᱓ʭ仢䄧\uf87b倱\udc76", 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr113);
            int iIntValue2 = ((Integer) cls6.getMethod(((String) objArr113[0]).intern(), Object.class).invoke(null, this)).intValue();
            g = (i + 79) % 128;
            Object[] objArr114 = {applicationContext, Integer.valueOf(iIntValue2), 0, -1377908103};
            byte[] bArr2 = $$d;
            Object[] objArr115 = new Object[1];
            r(bArr2[5], (byte) (-bArr2[100]), (byte) (-bArr2[13]), objArr115);
            Class<?> cls7 = Class.forName((String) objArr115[0]);
            byte b15 = (byte) (bArr2[64] - 1);
            Object[] objArr116 = new Object[1];
            r((byte) 26, b15, (byte) (b15 | 40), objArr116);
            String str3 = (String) objArr116[0];
            Object[] objArr117 = new Object[1];
            n("跕\u0a50趴㝈氊פּဳ⋝ᕪ\uf53d刔\udb71밖鷫줮瑻䟀㪚ꇤ\ued11\ueed6썋ᢎ薛熠桬ｄ", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr117);
            objArr = (Object[]) cls7.getMethod(str3, Class.forName((String) objArr117[0]), cls, cls, cls).invoke(null, objArr114);
            if (applicationContext != null) {
                i = (g + 41) % 128;
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE == null) {
                    int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1105;
                    int i19 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17;
                    char cResolveSizeAndState2 = (char) (View.resolveSizeAndState(0, 0, 0) + 3186);
                    byte b16 = (byte) 0;
                    byte b17 = b16;
                    Object[] objArr118 = new Object[1];
                    q(b16, b17, (byte) (b17 + 5), objArr118);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(jumpTapTimeout2, i19, cResolveSizeAndState2, -319531486, false, (String) objArr118[0], null);
                }
                ((Field) objE).set(null, objArr);
                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE2 == null) {
                    int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 1105;
                    int iAlpha3 = 18 - Color.alpha(0);
                    char gidForName2 = (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 3187);
                    byte b18 = (byte) 0;
                    byte b19 = b18;
                    Object[] objArr21 = new Object[1];
                    q(b18, b19, (byte) (b19 | 8), objArr21);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType2, iAlpha3, gidForName2, -335408735, false, (String) objArr21[0], null);
                }
                ((Field) objE2).set(null, lValueOf2);
                g = (i + 77) % 128;
            }
        }
        int i20 = ((int[]) objArr[1])[0];
        int i21 = ((int[]) objArr[0])[0];
        if (i21 == i20) {
            i = (g + 41) % 128;
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i2] = new int[1];
            int i22 = ((int[]) objArr[i2])[0];
            int i23 = ((int[]) objArr[0])[0];
            int i24 = ((int[]) objArr[1])[0];
            objArr2[2] = (String) objArr[2];
            int i25 = ~Process.myPid();
            int i26 = i22 + ((((-27574076) + (((~(i25 | (-10027281))) | (~((-604374091) | i25))) * (-184))) + (((56656037 | (~((-661030128) | i25))) | (~((-66683318) | i25))) * 184)) - 1079488696);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr2[i2])[0] = i28 ^ (i28 << 5);
            i3 = 0;
        } else {
            int[] iArr3 = new int[i21];
            int i29 = i21 - 1;
            iArr3[i29] = 1;
            Toast.makeText((Context) null, iArr3[((i21 * i29) % 2) - 1], 1).show();
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[i2] = new int[1];
            int i30 = ((int[]) objArr[i2])[0];
            int i31 = ((int[]) objArr[0])[0];
            int i32 = ((int[]) objArr[1])[0];
            objArr2[2] = (String) objArr[2];
            int iIdentityHashCode = System.identityHashCode(this);
            int i33 = ~iIdentityHashCode;
            int i34 = i30 + 1586899832 + (((~((-684816489) | i33)) | (~(719322748 | iIdentityHashCode))) * (-831)) + ((~((-676425793) | iIdentityHashCode)) * (-1662)) + (((~(iIdentityHashCode | 684816488)) | (~(i33 | (-42896957))) | (~(42896956 | iIdentityHashCode))) * 831);
            int i35 = (i34 << 13) ^ i34;
            int i36 = i35 ^ (i35 >>> 17);
            i3 = 0;
            ((int[]) objArr2[i2])[0] = i36 ^ (i36 << 5);
        }
        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE5 == null) {
            int iArgb = 1105 - Color.argb(i3, i3, i3, i3);
            int iMyPid = 18 - (Process.myPid() >> 22);
            char offsetBefore = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i3) + 3186);
            byte b20 = (byte) i3;
            byte b21 = b20;
            Object[] objArr22 = new Object[1];
            q(b20, b21, (byte) (b21 | 6), objArr22);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, iMyPid, offsetBefore, -320442717, false, (String) objArr22[i3], null);
        }
        long j3 = ((Field) objE5).getLong(null);
        if (j3 == -1 || j3 + 1915 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c = 21;
            Object[] objArr23 = new Object[1];
            m(new int[]{-1504879944, 668108722, -672395221, -760881000, -860046998, -382627686, 1497663267, 342155042}, (-16777200) - Color.rgb(0, 0, 0), objArr23);
            Class<?> cls8 = Class.forName(((String) objArr23[0]).intern());
            Object[] objArr24 = new Object[1];
            p("孑郷在欖崨䏙\u0b65蹺령᱓ʭ仢䄧\uf87b倱\udc76", 16 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr24);
            Object[] objArr25 = {Integer.valueOf(((Integer) cls8.getMethod(((String) objArr24[0]).intern(), Object.class).invoke(null, this)).intValue()), 507707892};
            byte[] bArr3 = $$d;
            byte b22 = (byte) (-bArr3[100]);
            Object[] objArr26 = new Object[1];
            r((byte) 26, b22, (byte) (b22 - 2), objArr26);
            Class<?> cls9 = Class.forName((String) objArr26[0]);
            Object[] objArr27 = new Object[1];
            r(bArr3[21], bArr3[64], (byte) 40, objArr27);
            objArr3 = (Object[]) cls9.getMethod((String) objArr27[0], cls, cls).invoke(null, objArr25);
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE6 == null) {
                int iIndexOf = 1105 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                int i37 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18;
                char deadChar = (char) (3186 - KeyEvent.getDeadChar(0, 0));
                byte b23 = (byte) 0;
                byte b24 = b23;
                Object[] objArr28 = new Object[1];
                q(b23, b24, b24, objArr28);
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i37, deadChar, -323822119, false, (String) objArr28[0], null);
            }
            ((Field) objE6).set(null, objArr3);
            try {
                Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE7 == null) {
                    int iGreen = 1105 - Color.green(0);
                    int mode = View.MeasureSpec.getMode(0) + 18;
                    char c3 = (char) (3187 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                    byte b25 = (byte) 0;
                    byte b26 = b25;
                    Object[] objArr29 = new Object[1];
                    q(b25, b26, (byte) (b26 | 6), objArr29);
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, mode, c3, -320442717, false, (String) objArr29[0], null);
                }
                ((Field) objE7).set(null, lValueOf3);
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        } else {
            Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE8 == null) {
                int scrollBarFadeDuration = 1105 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                int iIndexOf2 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 3186);
                byte b27 = (byte) 0;
                byte b28 = b27;
                c = 21;
                Object[] objArr30 = new Object[1];
                q(b27, b28, b28, objArr30);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iIndexOf2, cNormalizeMetaState, -323822119, false, (String) objArr30[0], null);
            } else {
                c = 21;
            }
            Object[] objArr31 = (Object[]) ((Field) objE8).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{i};
            objArr3[1] = new int[]{i};
            objArr3[i2] = new int[1];
            int i38 = ((int[]) objArr31[0])[0];
            int i39 = ((int[]) objArr31[1])[0];
            objArr3[2] = (String) objArr31[2];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i40 = 1088337516 + ((~(1073024943 | iUptimeMillis)) * 623) + (((~iUptimeMillis) | 320143624) * (-623)) + (((~(iUptimeMillis | 1060441006)) | (~(332727561 | iUptimeMillis)) | (-1073024944)) * 623) + 507707892;
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr3[i2])[0] = i42 ^ (i42 << 5);
        }
        int i43 = ((int[]) objArr3[1])[0];
        int i44 = ((int[]) objArr3[0])[0];
        if (i44 == i43) {
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i2] = new int[1];
            int i45 = ((int[]) objArr3[i2])[0];
            int i46 = ((int[]) objArr3[0])[0];
            int i47 = ((int[]) objArr3[1])[0];
            objArr4[2] = (String) objArr3[2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i48 = i45 + ((((~((-607707475) | iIdentityHashCode2)) | 589284352) * 398) - 1968781016) + (((~((~iIdentityHashCode2) | (-607707475))) | 589284352) * 398);
            int i49 = (i48 << 13) ^ i48;
            int i50 = i49 ^ (i49 >>> 17);
            ((int[]) objArr4[i2])[0] = i50 ^ (i50 << 5);
            i4 = 0;
        } else {
            new ArrayList().add((String) objArr3[2]);
            Toast.makeText((Context) null, i44 / (((i44 - 1) * i44) % 2), 0).show();
            objArr4 = new Object[4];
            objArr4[0] = new int[]{i};
            objArr4[1] = new int[]{i};
            objArr4[i2] = new int[1];
            int i51 = ((int[]) objArr3[i2])[0];
            int i52 = ((int[]) objArr3[0])[0];
            int i53 = ((int[]) objArr3[1])[0];
            objArr4[2] = (String) objArr3[2];
            int id = (int) Thread.currentThread().getId();
            int i54 = (-1823286604) + ((~(id | 934590757)) * 216);
            int i55 = ~id;
            int i56 = i51 + i54 + ((1073003429 | i55) * (-216)) + (((~(i55 | 934590757)) | (-206877313)) * 216);
            int i57 = (i56 << 13) ^ i56;
            int i58 = i57 ^ (i57 >>> 17);
            i4 = 0;
            ((int[]) objArr4[i2])[0] = i58 ^ (i58 << 5);
        }
        Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE9 == null) {
            int absoluteGravity = Gravity.getAbsoluteGravity(i4, i4) + 1105;
            int iIndexOf3 = 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4, i4);
            char edgeSlop = (char) (3186 - (ViewConfiguration.getEdgeSlop() >> 16));
            byte b29 = (byte) i4;
            byte b30 = b29;
            Object[] objArr32 = new Object[1];
            q(b29, b30, (byte) (b30 | 7), objArr32);
            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iIndexOf3, edgeSlop, -334464736, false, (String) objArr32[i4], null);
        }
        long j4 = ((Field) objE9).getLong(null);
        if (j4 == -1 || j4 + 1930 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr33 = new Object[1];
            m(new int[]{-2097666322, 807618173, -956253378, 708653098, 1762031186, -985276077, 460035984, -96543310, -1508175233, 1200553180, 1919532284, 850919440, -1588495047, 891546286}, View.getDefaultSize(0, 0) + 26, objArr33);
            Class<?> cls10 = Class.forName(((String) objArr33[0]).intern());
            Object[] objArr34 = new Object[1];
            p("ᱧ\u2d76佷怡在欖掭Ӥ魑㛮ࠫ\u0bde꧰⅚崨䏙搙볽", Color.alpha(0) + 18, objArr34);
            Context applicationContext2 = (Context) cls10.getMethod(((String) objArr34[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                if (applicationContext2 instanceof ContextWrapper) {
                    i = (g + 109) % 128;
                    if (((ContextWrapper) applicationContext2).getBaseContext() != null) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = null;
                    }
                } else {
                    applicationContext2 = applicationContext2.getApplicationContext();
                }
            }
            Object[] objArr35 = new Object[1];
            m(new int[]{-1504879944, 668108722, -672395221, -760881000, -860046998, -382627686, 1497663267, 342155042}, View.resolveSizeAndState(0, 0, 0) + 16, objArr35);
            Class<?> cls11 = Class.forName(((String) objArr35[0]).intern());
            Object[] objArr36 = new Object[1];
            p("孑郷在欖崨䏙\u0b65蹺령᱓ʭ仢䄧\uf87b倱\udc76", 16 - KeyEvent.normalizeMetaState(0), objArr36);
            int iIntValue3 = ((Integer) cls11.getMethod(((String) objArr36[0]).intern(), Object.class).invoke(null, this)).intValue();
            Object[] objArr37 = new Object[i2];
            objArr37[2] = 921991914;
            objArr37[1] = Integer.valueOf(iIntValue3);
            objArr37[0] = applicationContext2;
            byte[] bArr4 = $$d;
            byte b31 = bArr4[c];
            byte b32 = (byte) (-bArr4[100]);
            Object[] objArr38 = new Object[1];
            r(b31, b32, b32, objArr38);
            Class<?> cls12 = Class.forName((String) objArr38[0]);
            Object[] objArr39 = new Object[1];
            r((byte) 104, (byte) (-bArr4[100]), (byte) 40, objArr39);
            String str4 = (String) objArr39[0];
            Object[] objArr40 = new Object[1];
            n("跕\u0a50趴㝈氊פּဳ⋝ᕪ\uf53d刔\udb71밖鷫줮瑻䟀㪚ꇤ\ued11\ueed6썋ᢎ薛熠桬ｄ", KeyEvent.normalizeMetaState(0), objArr40);
            Object[] objArr41 = (Object[]) cls12.getMethod(str4, Class.forName((String) objArr40[0]), cls, cls).invoke(null, objArr37);
            if (applicationContext2 != null) {
                Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE10 == null) {
                    int i59 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1106;
                    int i60 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17;
                    char scrollBarSize = (char) (3186 - (ViewConfiguration.getScrollBarSize() >> 8));
                    byte b33 = (byte) 0;
                    Object[] objArr42 = new Object[1];
                    q(b33, b33, (byte) $$a.length, objArr42);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(i59, i60, scrollBarSize, -319111259, false, (String) objArr42[0], null);
                }
                ((Field) objE10).set(null, objArr41);
                try {
                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE11 == null) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                        int i61 = 19 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        char doubleTapTimeout = (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 3186);
                        byte b34 = (byte) 0;
                        byte b35 = b34;
                        Object[] objArr43 = new Object[1];
                        q(b34, b35, (byte) (b35 | 7), objArr43);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, i61, doubleTapTimeout, -334464736, false, (String) objArr43[0], null);
                    }
                    ((Field) objE11).set(null, lValueOf4);
                } catch (Exception unused3) {
                    throw new RuntimeException();
                }
            }
            objArr5 = objArr41;
        } else {
            i = (g + 115) % 128;
            Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE12 == null) {
                int i62 = 1105 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int jumpTapTimeout3 = 18 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3186);
                byte b36 = (byte) 0;
                Object[] objArr44 = new Object[1];
                q(b36, b36, (byte) $$a.length, objArr44);
                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(i62, jumpTapTimeout3, keyRepeatDelay, -319111259, false, (String) objArr44[0], null);
            }
            Object[] objArr45 = (Object[]) ((Field) objE12).get(null);
            objArr5 = new Object[4];
            objArr5[0] = new int[]{i};
            objArr5[1] = new int[]{i};
            objArr5[i2] = new int[1];
            int i63 = ((int[]) objArr45[0])[0];
            int i64 = ((int[]) objArr45[1])[0];
            objArr5[2] = (String) objArr45[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i65 = (-1903873036) + (((~((-190849067) | (~iIdentityHashCode3))) | (-536864379)) * (-591)) + ((iIdentityHashCode3 | (-190849067)) * 591) + 921991914;
            int i66 = (i65 << 13) ^ i65;
            int i67 = i66 ^ (i66 >>> 17);
            ((int[]) objArr5[i2])[0] = i67 ^ (i67 << 5);
        }
        if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
            throw null;
        }
        Object[] objArr46 = {new int[]{i}, new int[]{i}, str, new int[1]};
        int i68 = ((int[]) objArr5[3])[0];
        int i69 = ((int[]) objArr5[0])[0];
        int i70 = ((int[]) objArr5[1])[0];
        String str5 = (String) objArr5[2];
        int iActiveCount = Thread.activeCount();
        int i71 = i68 + (-1584400324) + (((~((-899679943) | (~iActiveCount))) | 171966497) * (-591)) + ((iActiveCount | (-899679943)) * 591);
        int i72 = (i71 << 13) ^ i71;
        int i73 = i72 ^ (i72 >>> 17);
        ((int[]) objArr46[3])[0] = i73 ^ (i73 << 5);
        MD5Digest mD5Digest = new MD5Digest();
        byte[] bArrF = f();
        int i74 = ((int[]) objArr4[3])[0];
        int i75 = ((i74 * i74) - (~(-(1649236875 * i74)))) - 1;
        int i76 = -(i74 * (-2030936085));
        int i77 = ((i75 | i76) << 1) - (i76 ^ i75);
        int i78 = ((i77 | (-1504287079)) << 1) - ((-1504287079) ^ i77);
        int i79 = i78 >> 22;
        int i80 = ((i79 & (-2047)) + (i79 | (-2047))) / 1024;
        int i81 = (i80 & 1) + (i80 | 1);
        int i82 = (i78 ^ i81) + ((i81 & i78) << 1);
        int i83 = ((i78 >> 21) - 4095) / RecyclerView.n.FLAG_MOVED;
        int i84 = -(i82 ^ (((i83 | 1) << 1) - (i83 ^ 1)));
        int i85 = (i84 & 2) + (i84 | 2);
        int i86 = i85 >> 28;
        int i87 = ((i86 & (-31)) + (i86 | (-31))) / 16;
        int i88 = (i87 & 1) + (i87 | 1);
        mD5Digest.update(bArrF, 0 / (((-((i88 & 1) + (i88 | 1))) & i85) * 1016), 16);
        byte[] bArrG = g();
        int i89 = ((int[]) objArr46[3])[0];
        int i90 = i89 * i89;
        int i91 = -(906153293 * i89);
        int i92 = (i90 & i91) + (i90 | i91);
        int i93 = -(i89 * 1218535249);
        int i94 = (i92 ^ i93) + ((i93 & i92) << 1);
        int i95 = (i94 ^ 781036641) + ((781036641 & i94) << 1);
        int i96 = i95 >> 15;
        int i97 = (((i96 ^ (-262143)) + ((i96 & (-262143)) << 1)) / 131072) + 1;
        int i98 = (i95 ^ i97) + ((i97 & i95) << 1);
        int i99 = i95 >> 17;
        int i100 = (((i99 | (-65535)) << 1) - (i99 ^ (-65535))) / 32768;
        int i101 = -(i98 ^ (((i100 | 1) << 1) - (i100 ^ 1)));
        int i102 = (i101 ^ 2) + ((i101 & 2) << 1);
        int i103 = ((i102 >> 22) - 2047) / 1024;
        mD5Digest.update(bArrG, 0, 352 / (((-(((i103 ^ 1) + ((i103 & 1) << 1)) + 1)) & i102) * 11));
        mD5Digest.update(d(), 0, 16);
        int i104 = ((int[]) objArr2[3])[0];
        int i105 = i104 * i104;
        int i106 = -(724106045 * i104);
        int i107 = (i105 & i106) + (i105 | i106);
        int i108 = -(i104 * 1595193489);
        int i109 = (i107 ^ i108) + ((i108 & i107) << 1);
        int i110 = ((i109 | 1369271921) << 1) - (1369271921 ^ i109);
        int i111 = i110 >> 15;
        int i112 = (((i111 & (-262143)) + (i111 | (-262143))) / 131072) + 1;
        int i113 = ((i110 | i112) << 1) - (i112 ^ i110);
        int i114 = i110 >> 17;
        int i115 = ((i114 ^ (-65535)) + ((i114 & (-65535)) << 1)) / 32768;
        int i116 = -(i113 ^ ((i115 & 1) + (i115 | 1)));
        int i117 = ((i116 | 1) << 1) - (i116 ^ 1);
        int i118 = i117 >> 17;
        int i119 = ((i118 & (-65535)) + (i118 | (-65535))) / 32768;
        int i120 = (i119 & 1) + (i119 | 1);
        byte[] bArr5 = new byte[20704 / (((-((i120 & 1) + (i120 | 1))) & i117) * 1294)];
        mD5Digest.doFinal(bArr5, 0);
        return bArr5;
    }

    byte[] d() throws Throwable {
        i = (g + 53) % 128;
        InputStream inputStream = null;
        try {
            try {
                Context context = this.d;
                Object[] objArr = new Object[1];
                p("夳錏얄ⶉ悀ﺰ퇕渉\ueecc뒚휕\ue844", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 11, objArr);
                String strIntern = ((String) objArr[0]).intern();
                i = (g + 89) % 128;
                try {
                    Object[] objArr2 = new Object[1];
                    n("跕\u0a50趴㝈氊פּဳ⋝ᕪ\uf53d刔\udb71밖鷫줮瑻䟀㪚ꇤ\ued11\ueed6썋ᢎ薛熠桬ｄ", 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr2);
                    Class<?> cls = Class.forName((String) objArr2[0]);
                    Object[] objArr3 = new Object[1];
                    n("㑣⼞㐌ೇ䥚샊ﲵ칇공큳榓㞼֊뢤\uf2bf飼\ufe67", (-1) - ExpandableListView.getPackedPositionChild(0L), objArr3);
                    InputStream inputStream2 = (InputStream) cls.getMethod((String) objArr3[0], String.class).invoke(context, strIntern);
                    try {
                        byte[] bArr = new byte[16];
                        if (inputStream2.read(bArr) == 16) {
                            i = (g + 113) % 128;
                            try {
                                inputStream2.close();
                            } catch (IOException unused) {
                            }
                            return bArr;
                        }
                        Object[] objArr4 = new Object[1];
                        m(new int[]{-1193451258, 878491182, 1776357740, -384904710, -1277131684, 469535316, 1596925672, 1889180143, -1224234478, -1323372253, 1889183060, 1771608790, -326039731, 421960188, 930209184, 1533203023, -1766673635, -39602444, -929695323, 639517254, 1788994790, -1500984258, -539830047, 2020077735}, 45 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr4);
                        throw new IOException(((String) objArr4[0]).intern());
                    } catch (FileNotFoundException unused2) {
                        inputStream = inputStream2;
                        byte[] bArrB = b();
                        e(bArrB);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        return bArrB;
                    } catch (IOException unused4) {
                        InternalErrorCode internalErrorCode = InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED;
                        Object[] objArr5 = new Object[1];
                        m(new int[]{-1193451258, 878491182, 1776357740, -384904710, -1277131684, 469535316, 1863123128, -1768917124, -1701369114, 193939987, -146853622, 2124053292, -946573318, 375562057, 1423597215, -297161170, -169516083, 1027661261}, 33 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr5);
                        throw new ApiException(internalErrorCode, ((String) objArr5[0]).intern(), MobileKeysApiAdditionalErrorCode.READ_FRAGMENT_FAILURE);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    Throwable cause = th3.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (FileNotFoundException unused6) {
        } catch (IOException unused7) {
        }
    }

    static void e() {
        a = new int[]{-260336279, -25082888, -1721345658, -1989717723, 59756797, 87213243, 1966691949, -1194041737, 626651712, 932224465, -1255887501, 811994311, -1288538538, -1902434414, -480007912, -1697267799, 2080224444, 893827298};
        b = (char) 25261;
        e = (char) 35242;
        f = (char) 57884;
        j = (char) 2710;
    }
}
