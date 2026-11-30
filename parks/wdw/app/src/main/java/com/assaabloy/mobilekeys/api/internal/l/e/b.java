package com.assaabloy.mobilekeys.api.internal.l.e;

import android.content.Context;
import android.content.ContextWrapper;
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
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementListener;
import com.assaabloy.mobilekeys.api.securesession.SeosSecureSession;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.seos.access.ApduConnection;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.c.h;
import com.assaabloy.seos.c.m;
import com.assaabloy.seos.c.n;
import com.assaabloy.seos.c.o;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b implements ReaderSession, ApduConnection {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int k;
    private static byte[] l;
    private static short[] m;
    private static int n;
    private static int o;
    private static int[] p;
    private static boolean q;
    private static char[] r;
    private static int s;
    private static boolean t;
    private static int u;
    private static int x;

    @NotNull
    private final Function1<com.assaabloy.mobilekeys.api.securesession.c, Unit> a;

    @NotNull
    private final Log4KeysLogger b;

    @NotNull
    private final h c;

    @NotNull
    private final com.assaabloy.seos.c.c.d d;

    @NotNull
    private final SecureElementListener e;

    @Nullable
    private ApduResult f;
    private final com.assaabloy.seos.c.j g;

    @Nullable
    private SeosSecureSession h;
    private boolean i;

    @Nullable
    private ue.a j;

    private static String $$g(int i, byte b, int i2) {
        int i3 = i + 66;
        byte[] bArr = $$c;
        int i4 = 4 - (i2 * 3);
        int i5 = b * 3;
        byte[] bArr2 = new byte[i5 + 1];
        int i10 = -1;
        if (bArr == null) {
            i4++;
            i3 = i5 + i3;
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i3;
            if (i10 == i5) {
                return new String(bArr2, 0);
            }
            int i11 = bArr[i4];
            i4++;
            i3 += i11;
        }
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        x = 0;
        u = 1;
        e();
        k = -51323831;
        n = 1280141400;
        o = -1311783061;
        l = new byte[]{-114, 36, -40, 47, 5, -6, 36, -35, 45, -42, 10, 9, -105, 40, 109, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -118, 47, -48, -33, 38, 56, -9, 41, 39, -33, 33, -39, 61, 14, 63, -110, 44, 35, 31, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, -112, 36, SeosApduFactory.INS_PUT_DATA, 46, 34, 63, -62, -38, 33, -40, 44, -46, 0, 57, -105, 35, -38, 33, -40, 44, -46, 32, 25, -105, 44, 34, 46, 44, 46, 31, -105, 40, 38, -34, 105, -103, 38, 47, 38, 45, 44, -62, 44, 62, 31, SeosApduFactory.INS_REMOVE, -46, 32, -78, 37, -44, 9, -9, -45, 42, -39, 63, -46, -42, -47, -48, 44, 3, -31, 35, -46, -124, -35, 104, -27, -43, 38, 45, -42, 44, -34, 63, -47, 45, 27, -27, -43, -45, 44, 17, -105, 39, -41, 41, 22, -32, -61, 35, 26};
        r = new char[]{10696, 10545, 10692, 10549, 10554, 10697, 10715, 10553, 10700, 10544, 10698, 10552, 10555, 10551, 10724, 10550, 10547, 10559, 10743, 10702, 10714, 10556, 10733, 10701, 10730, 10699, 10703, 10711, 10729, 10735, 10557, 10732, 10740};
        s = 359803301;
        t = true;
        q = true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x097e  */
    /* JADX WARN: Code duplicated, block: B:102:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:106:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:109:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:115:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:124:0x0c83  */
    /* JADX WARN: Code duplicated, block: B:125:0x0cc0  */
    /* JADX WARN: Code duplicated, block: B:129:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:131:0x0d58  */
    /* JADX WARN: Code duplicated, block: B:132:0x0d97  */
    /* JADX WARN: Code duplicated, block: B:135:0x0da4  */
    /* JADX WARN: Code duplicated, block: B:141:0x0e7b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0ee8  */
    /* JADX WARN: Code duplicated, block: B:145:0x0eec  */
    /* JADX WARN: Code duplicated, block: B:150:0x0ef9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0f74  */
    /* JADX WARN: Code duplicated, block: B:155:0x0f7d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0fe0  */
    /* JADX WARN: Code duplicated, block: B:166:0x1038  */
    /* JADX WARN: Code duplicated, block: B:169:0x1193 A[Catch: all -> 0x1344, TryCatch #2 {all -> 0x1344, blocks: (B:167:0x1186, B:169:0x1193, B:170:0x11c1, B:48:0x05a2, B:50:0x05b8, B:51:0x05f4, B:17:0x01f1, B:19:0x0206, B:20:0x0244), top: B:199:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x12fd  */
    /* JADX WARN: Code duplicated, block: B:175:0x1307  */
    /* JADX WARN: Code duplicated, block: B:184:0x132e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0304  */
    /* JADX WARN: Code duplicated, block: B:34:0x039a  */
    /* JADX WARN: Code duplicated, block: B:37:0x047b  */
    /* JADX WARN: Code duplicated, block: B:38:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x059e  */
    /* JADX WARN: Code duplicated, block: B:50:0x05b8 A[Catch: all -> 0x1344, TryCatch #2 {all -> 0x1344, blocks: (B:167:0x1186, B:169:0x1193, B:170:0x11c1, B:48:0x05a2, B:50:0x05b8, B:51:0x05f4, B:17:0x01f1, B:19:0x0206, B:20:0x0244), top: B:199:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0607  */
    /* JADX WARN: Code duplicated, block: B:59:0x0662  */
    /* JADX WARN: Code duplicated, block: B:60:0x069f  */
    /* JADX WARN: Code duplicated, block: B:64:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0721  */
    /* JADX WARN: Code duplicated, block: B:75:0x0832 A[PHI: r12
  0x0832: PHI (r12v147 java.lang.Object[]) = (r12v64 java.lang.Object[]), (r12v148 java.lang.Object[]) binds: [B:86:0x08b6, B:74:0x07c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0836  */
    /* JADX WARN: Code duplicated, block: B:78:0x089a  */
    /* JADX WARN: Code duplicated, block: B:80:0x089e  */
    /* JADX WARN: Code duplicated, block: B:84:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:89:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:90:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0924  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v81, types: [boolean, int] */
    public b(@NotNull h hVar, @NotNull com.assaabloy.seos.c.c.d dVar, @NotNull SecureElementListener secureElementListener, @NotNull Function1<? super com.assaabloy.mobilekeys.api.securesession.c, Unit> function1, @NotNull n nVar) throws Throwable {
        int i;
        int i2;
        Object[] objArr;
        Object[] objArr2;
        int i3;
        int i4;
        Object[] objArr3;
        int i5;
        Object objE;
        long j;
        Object objE2;
        Object objE3;
        Object objE4;
        Object[] objArr4;
        Object obj;
        int i10;
        Object obj2;
        int i11;
        Object[] objArr5;
        Object objE5;
        long j2;
        Context applicationContext;
        Object[] objArrC;
        Object objE6;
        Object objE7;
        int i12;
        int i13;
        Object[] objArr6;
        Object objE8;
        long j3;
        Object objE9;
        Object objE10;
        Object[] objArr7;
        int i14;
        int i15;
        Object[] objArr8;
        Object objE11;
        long j4;
        Context applicationContext2;
        Context context;
        Object[] objArr9;
        Object objE12;
        Object objE13;
        int i16;
        int i17;
        Object[] objArr10 = new Object[1];
        v((byte) KeyEvent.normalizeMetaState(0), 41767194 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1329744795 + (ViewConfiguration.getTapTimeout() >> 16), (short) View.MeasureSpec.getSize(0), (-117) - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr10);
        String strIntern = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        w(null, 127 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), null, "\u0081\u008a\u0089\u0088\u0082\u0083\u0081\u0087\u0086\u0081\u0085\u0084\u0083\u0082\u0081", objArr11);
        String strIntern2 = ((String) objArr11[0]).intern();
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(secureElementListener, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(nVar, ResidentOffersDataFactory.EMPTY_STRING);
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE14 == null) {
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 1217;
            int i18 = 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            byte b = (byte) 0;
            i = 0;
            Object[] objArr12 = new Object[1];
            y($$a[1], b, b, objArr12);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, i18, edgeSlop, 1663354293, false, (String) objArr12[0], null);
        } else {
            i = 0;
        }
        long j5 = ((Field) objE14).getLong(null);
        Class cls = Integer.TYPE;
        try {
            try {
                if (j5 != -1) {
                    i2 = 2;
                    if (j5 + 2022 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                        if (objE15 == null) {
                            int i19 = 1217 - (TypedValue.complexToFloat(i) > r14 ? 1 : (TypedValue.complexToFloat(i) == r14 ? 0 : -1));
                            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 19;
                            char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                            byte length = (byte) $$a.length;
                            byte b2 = (byte) (length - 4);
                            Object[] objArr13 = new Object[1];
                            y(length, b2, b2, objArr13);
                            objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i19, windowTouchSlop, packedPositionChild, 1662870441, false, (String) objArr13[i], null);
                        }
                        Object[] objArr14 = (Object[]) ((Field) objE15).get(null);
                        objArr2 = new Object[10];
                        int[] iArr = new int[1];
                        objArr2[4] = iArr;
                        int[] iArr2 = new int[1];
                        objArr2[8] = iArr2;
                        objArr2[9] = new int[1];
                        int i20 = ((int[]) objArr14[4])[i];
                        int i21 = ((int[]) objArr14[8])[i];
                        String str = (String) objArr14[5];
                        String str2 = (String) objArr14[3];
                        String str3 = (String) objArr14[7];
                        String str4 = (String) objArr14[1];
                        String str5 = (String) objArr14[i];
                        String str6 = (String) objArr14[6];
                        String str7 = (String) objArr14[2];
                        iArr[i] = i20;
                        iArr2[i] = i21;
                        objArr2[5] = str;
                        objArr2[3] = str2;
                        objArr2[7] = str3;
                        objArr2[1] = str4;
                        objArr2[i] = str5;
                        objArr2[6] = str6;
                        objArr2[2] = str7;
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        int i22 = ~elapsedCpuTime;
                        int i23 = 2113105125 + (((~((-17072260) | i22)) | (~((-138413085) | elapsedCpuTime)) | (~((-815811425) | elapsedCpuTime))) * 765) + ((17072259 | (~((-155485344) | i22))) * 1530) + (((~((-155485344) | elapsedCpuTime)) | (~(i22 | (-815811425)))) * 765) + 1897158541;
                        int i24 = (i23 << 13) ^ i23;
                        int i25 = i24 ^ (i24 >>> 17);
                        ((int[]) objArr2[9])[i] = i25 ^ (i25 << 5);
                    }
                    i3 = ((int[]) objArr2[8])[0];
                    i4 = ((int[]) objArr2[4])[0];
                    if (i4 == i3) {
                        objArr3 = new Object[10];
                        objArr3[4] = new int[]{i};
                        objArr3[8] = new int[]{i};
                        objArr3[9] = new int[1];
                        int i26 = ((int[]) objArr2[9])[0];
                        int i27 = ((int[]) objArr2[4])[0];
                        int i28 = ((int[]) objArr2[8])[0];
                        String str8 = (String) objArr2[5];
                        String str9 = (String) objArr2[3];
                        String str10 = (String) objArr2[7];
                        String str11 = (String) objArr2[1];
                        String str12 = (String) objArr2[0];
                        String str13 = (String) objArr2[6];
                        String str14 = (String) objArr2[i2];
                        objArr3[5] = str8;
                        objArr3[3] = str9;
                        objArr3[7] = str10;
                        objArr3[1] = str11;
                        objArr3[0] = str12;
                        objArr3[6] = str13;
                        objArr3[i2] = str14;
                        int iMyTid = Process.myTid();
                        int i29 = ~iMyTid;
                        int i30 = i26 + 1804250718 + ((55014071 | i29) * (-757)) + ((~((-882937161) | iMyTid)) * 1514) + (((~(iMyTid | 937951231)) | (~(i29 | (-933354956))) | 50417795) * 757);
                        int i31 = (i30 << 13) ^ i30;
                        int i32 = i31 ^ (i31 >>> 17);
                        ((int[]) objArr3[9])[0] = i32 ^ (i32 << 5);
                        i5 = 0;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((String) objArr2[5]);
                        arrayList.add((String) objArr2[3]);
                        arrayList.add((String) objArr2[7]);
                        arrayList.add((String) objArr2[1]);
                        arrayList.add((String) objArr2[0]);
                        arrayList.add((String) objArr2[6]);
                        arrayList.add((String) objArr2[i2]);
                        int[] iArr3 = new int[i4];
                        int i33 = i4 - 1;
                        iArr3[i33] = 1;
                        Toast.makeText((Context) null, iArr3[((i4 * i33) % 2) - 1], 1).show();
                        objArr3 = new Object[10];
                        objArr3[4] = new int[]{i};
                        objArr3[8] = new int[]{i};
                        objArr3[9] = new int[1];
                        int i34 = ((int[]) objArr2[9])[0];
                        int i35 = ((int[]) objArr2[4])[0];
                        int i36 = ((int[]) objArr2[8])[0];
                        String str15 = (String) objArr2[5];
                        String str16 = (String) objArr2[3];
                        String str17 = (String) objArr2[7];
                        String str18 = (String) objArr2[1];
                        String str19 = (String) objArr2[0];
                        String str20 = (String) objArr2[6];
                        String str21 = (String) objArr2[i2];
                        objArr3[5] = str15;
                        objArr3[3] = str16;
                        objArr3[7] = str17;
                        objArr3[1] = str18;
                        objArr3[0] = str19;
                        objArr3[6] = str20;
                        objArr3[i2] = str21;
                        int iActiveCount = Thread.activeCount();
                        int i37 = i34 + 764203682 + (((~((-20006218) | iActiveCount)) | 19923209) * 1504) + ((~(iActiveCount | (-83009))) * (-1504)) + 324430080;
                        int i38 = (i37 << 13) ^ i37;
                        int i39 = i38 ^ (i38 >>> 17);
                        i5 = 0;
                        ((int[]) objArr3[9])[0] = i39 ^ (i39 << 5);
                    }
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE == null) {
                        int i40 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                        int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i5) + 19;
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(i5, i5);
                        byte length2 = (byte) $$a.length;
                        byte b3 = (byte) (length2 - 4);
                        Object[] objArr15 = new Object[1];
                        y(length2, b3, b3, objArr15);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i40, offsetAfter, cCombineMeasuredStates, 844058451, false, (String) objArr15[i5], null);
                    }
                    j = ((Field) objE).getLong(null);
                    if (j != -1 || j + 1854 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        Object[] objArr16 = new Object[i2];
                        objArr16[1] = -663425410;
                        objArr16[0] = r7;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                        if (objE2 == null) {
                            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1293;
                            int i41 = 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                            byte b4 = (byte) 0;
                            Object[] objArr17 = new Object[1];
                            y((byte) ($$a[1] - 1), b4, b4, objArr17);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, i41, cResolveSizeAndState, -753260241, false, (String) objArr17[0], new Class[]{cls, cls});
                        }
                        Object[] objArr18 = (Object[]) ((Method) objE2).invoke(null, objArr16);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE3 == null) {
                            int iLastIndexOf = 1292 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                            int iLastIndexOf2 = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                            char gidForName = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b5 = (byte) 0;
                            Object[] objArr19 = new Object[1];
                            y($$a[1], b5, b5, objArr19);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iLastIndexOf2, gidForName, 899096927, false, (String) objArr19[0], null);
                        }
                        ((Field) objE3).set(null, objArr18);
                        try {
                            Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                            if (objE4 == null) {
                                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 1293;
                                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                                char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                                byte length3 = (byte) $$a.length;
                                byte b10 = (byte) (length3 - 4);
                                Object[] objArr20 = new Object[1];
                                y(length3, b10, b10, objArr20);
                                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, minimumFlingVelocity, cIndexOf, 844058451, false, (String) objArr20[0], null);
                            }
                            ((Field) objE4).set(null, lValueOf);
                            objArr4 = objArr18;
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    } else {
                        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                        if (objE16 == null) {
                            int i42 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1292;
                            int i43 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                            char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                            byte b11 = (byte) 0;
                            Object[] objArr21 = new Object[1];
                            y($$a[1], b11, b11, objArr21);
                            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(i42, i43, c, 899096927, false, (String) objArr21[0], null);
                        }
                        Object[] objArr22 = (Object[]) ((Field) objE16).get(null);
                        objArr4 = new Object[3];
                        objArr4[0] = new int[]{i};
                        objArr4[1] = new int[]{i};
                        objArr4[i2] = new int[1];
                        int i44 = ((int[]) objArr22[0])[0];
                        int i45 = ((int[]) objArr22[1])[0];
                        int iMyUid = Process.myUid();
                        int i46 = ~iMyUid;
                        int i47 = (((950082924 + ((137364042 | i46) * (-192))) + (((~(175178478 | i46)) | 621333777) * (-384))) + (((~(iMyUid | (-37814437))) | ((~(i46 | 796512255)) | (~((-621333778) | iMyUid)))) * 192)) - 663425410;
                        int i48 = (i47 << 13) ^ i47;
                        int i49 = i48 ^ (i48 >>> 17);
                        ((int[]) objArr4[i2])[0] = i49 ^ (i49 << 5);
                    }
                    obj = objArr4[1];
                    i10 = ((int[]) obj)[0];
                    obj2 = objArr4[0];
                    i11 = ((int[]) obj2)[0];
                    if (i11 == i10) {
                        throw new RuntimeException(String.valueOf(i11));
                    }
                    objArr5 = new Object[]{new int[1], new int[1], new int[1]};
                    int i50 = ((int[]) objArr4[2])[0];
                    int i51 = ((int[]) obj2)[0];
                    int i52 = ((int[]) obj)[0];
                    ((int[]) objArr5[0])[0] = i51;
                    ((int[]) objArr5[1])[0] = i52;
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i53 = ~((-816539950) | (~startUptimeMillis));
                    int i54 = i50 + (((-1038876142) | i53 | (~(816539949 | startUptimeMillis))) * (-338)) + 1630701616 + (((~(startUptimeMillis | (-222336193))) | i53) * 338);
                    int i55 = (i54 << 13) ^ i54;
                    int i56 = i55 ^ (i55 >>> 17);
                    ((int[]) objArr5[2])[0] = i56 ^ (i56 << 5);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE5 == null) {
                        int i57 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1104;
                        int offsetAfter2 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                        char c2 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                        byte b12 = (byte) 0;
                        Object[] objArr23 = new Object[1];
                        y($$a[1], b12, b12, objArr23);
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i57, offsetAfter2, c2, -335408735, false, (String) objArr23[0], null);
                    }
                    j2 = ((Field) objE5).getLong(null);
                    if (j2 != -1 || j2 + 1913 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                        Object[] objArr24 = new Object[1];
                        v((byte) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 41767194 - (KeyEvent.getMaxKeyCode() >> 16), 1329744817 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) Color.argb(0, 0, 0, 0), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) - 117, objArr24);
                        Class<?> cls2 = Class.forName(((String) objArr24[0]).intern());
                        Object[] objArr25 = new Object[1];
                        w(null, 127 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr25);
                        applicationContext = (Context) cls2.getMethod(((String) objArr25[0]).intern(), null).invoke(null, null);
                        if (applicationContext != null) {
                            if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                                applicationContext = applicationContext.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                        }
                        objArrC = c(applicationContext, 0, 0, -1859240558);
                        if (applicationContext != null) {
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                            if (objE6 == null) {
                                int fadingEdgeLength = 1105 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                                int i58 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                char cKeyCodeFromString = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                                byte b13 = (byte) 5;
                                byte b14 = (byte) (b13 - 5);
                                Object[] objArr26 = new Object[1];
                                y(b13, b14, b14, objArr26);
                                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, i58, cKeyCodeFromString, -319531486, false, (String) objArr26[0], null);
                            }
                            ((Field) objE6).set(null, objArrC);
                            try {
                                Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                                if (objE7 == null) {
                                    int i59 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                                    int iArgb = Color.argb(0, 0, 0, 0) + 18;
                                    char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                                    byte b15 = (byte) 0;
                                    Object[] objArr27 = new Object[1];
                                    y($$a[1], b15, b15, objArr27);
                                    objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i59, iArgb, scrollBarFadeDuration, -335408735, false, (String) objArr27[0], null);
                                }
                                ((Field) objE7).set(null, lValueOf2);
                            } catch (Exception unused2) {
                                throw new RuntimeException();
                            }
                        }
                        i12 = ((int[]) objArrC[1])[0];
                        i13 = ((int[]) objArrC[0])[0];
                        if (i13 == i12) {
                            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i60 = ((int[]) objArrC[3])[0];
                            int i61 = ((int[]) objArrC[0])[0];
                            int i62 = ((int[]) objArrC[1])[0];
                            String str22 = (String) objArrC[2];
                            int i63 = (int) Runtime.getRuntime().totalMemory();
                            int i64 = i60 + (-1976802312) + (((~(4970065 | i63)) | 732683510) * (-366)) + (((~(i63 | 736878327)) | 775248) * 366);
                            int i65 = (i64 << 13) ^ i64;
                            int i66 = i65 ^ (i65 >>> 17);
                            ((int[]) objArr6[3])[0] = i66 ^ (i66 << 5);
                        } else {
                            int[] iArr4 = new int[i13];
                            int i67 = i13 - 1;
                            iArr4[i67] = 1;
                            Toast.makeText((Context) null, iArr4[((i13 * i67) % 2) - 1], 1).show();
                            objArr6 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i68 = ((int[]) objArrC[3])[0];
                            int i69 = ((int[]) objArrC[0])[0];
                            int i70 = ((int[]) objArrC[1])[0];
                            String str23 = (String) objArrC[2];
                            int i71 = (int) Runtime.getRuntime().totalMemory();
                            int i72 = ~i71;
                            int i73 = i68 + ((((~(i72 | 484046132)) | ((~((-243667313) | i72)) | 33947712)) * (-397)) - 805737360) + ((i71 | 308274244) * 397);
                            int i74 = (i73 << 13) ^ i73;
                            int i75 = i74 ^ (i74 >>> 17);
                            ((int[]) objArr6[3])[0] = i75 ^ (i75 << 5);
                        }
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE8 == null) {
                            int i76 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                            char fadingEdgeLength2 = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 3186);
                            byte b16 = (byte) 0;
                            Object[] objArr28 = new Object[1];
                            y((byte) 6, b16, b16, objArr28);
                            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i76, maximumFlingVelocity, fadingEdgeLength2, -320442717, false, (String) objArr28[0], null);
                        }
                        j3 = ((Field) objE8).getLong(null);
                        if (j3 != -1 || j3 + 1907 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            try {
                                Object[] objArr29 = new Object[1];
                                v((byte) (ViewConfiguration.getTouchSlop() >> 8), 41767197 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1329744844 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (-116) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr29);
                                Class<?> cls3 = Class.forName(((String) objArr29[0]).intern());
                                byte[] bArr = $$d;
                                Object[] objArr30 = new Object[1];
                                z((byte) 88, bArr[5], bArr[80], objArr30);
                                Object[] objArr31 = (Object[]) cls3.getMethod((String) objArr30[0], cls, cls).invoke(null, r7, -715941168);
                                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                                if (objE9 == null) {
                                    int iLastIndexOf3 = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                                    int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                                    char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 3186);
                                    byte b17 = (byte) 0;
                                    byte b18 = b17;
                                    Object[] objArr32 = new Object[1];
                                    y(b17, b18, b18, objArr32);
                                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf3, offsetBefore, longPressTimeout, -323822119, false, (String) objArr32[0], null);
                                }
                                ((Field) objE9).set(null, objArr31);
                                try {
                                    Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                                    if (objE10 == null) {
                                        int maximumDrawingCacheSize = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                        int i77 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17;
                                        char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
                                        byte b19 = (byte) 0;
                                        Object[] objArr33 = new Object[1];
                                        y((byte) 6, b19, b19, objArr33);
                                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, i77, touchSlop, -320442717, false, (String) objArr33[0], null);
                                    }
                                    ((Field) objE10).set(null, lValueOf3);
                                    objArr7 = objArr31;
                                } catch (Exception unused3) {
                                    throw new RuntimeException();
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause == null) {
                                    throw th2;
                                }
                                throw cause;
                            }
                        } else {
                            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                            if (objE17 == null) {
                                int offsetBefore2 = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                                int iLastIndexOf4 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                                char pressedStateDuration = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 3186);
                                byte b20 = (byte) 0;
                                byte b21 = b20;
                                Object[] objArr34 = new Object[1];
                                y(b20, b21, b21, objArr34);
                                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore2, iLastIndexOf4, pressedStateDuration, -323822119, false, (String) objArr34[0], null);
                            }
                            Object[] objArr35 = (Object[]) ((Field) objE17).get(null);
                            objArr7 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i78 = ((int[]) objArr35[0])[0];
                            int i79 = ((int[]) objArr35[1])[0];
                            String str24 = (String) objArr35[2];
                            int iMyTid2 = Process.myTid();
                            int i80 = 1699454776 + (((~((-824594958) | iMyTid2)) | 96881512) * (-318));
                            int i81 = ~(96881512 | iMyTid2);
                            int i82 = ~iMyTid2;
                            int i83 = ((i80 + ((i81 | (~((-79694177) | i82))) * 318)) + (((~(iMyTid2 | (-79694177))) | (~(904289133 | i82))) * 318)) - 715941168;
                            int i84 = (i83 << 13) ^ i83;
                            int i85 = i84 ^ (i84 >>> 17);
                            ((int[]) objArr7[3])[0] = i85 ^ (i85 << 5);
                        }
                        i14 = ((int[]) objArr7[1])[0];
                        i15 = ((int[]) objArr7[0])[0];
                        if (i15 != i14) {
                            new ArrayList().add((String) objArr7[2]);
                            throw new RuntimeException(String.valueOf(i15));
                        }
                        objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                        int i86 = ((int[]) objArr7[3])[0];
                        int i87 = ((int[]) objArr7[0])[0];
                        int i88 = ((int[]) objArr7[1])[0];
                        String str25 = (String) objArr7[2];
                        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                        int i89 = 1165417060 + (((~((-1018767966) | startElapsedRealtime)) | 748685381 | (~(291054520 | startElapsedRealtime))) * (-880));
                        int i90 = (~((-1018767966) | (~startElapsedRealtime))) | (-291054521);
                        int i91 = ~(startElapsedRealtime | 1018767965);
                        int i92 = i86 + i89 + ((i90 | i91) * (-880)) + (i91 * 880);
                        int i93 = (i92 << 13) ^ i92;
                        int i94 = i93 ^ (i93 >>> 17);
                        ((int[]) objArr8[3])[0] = i94 ^ (i94 << 5);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE11 == null) {
                            int iMakeMeasureSpec = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                            int minimumFlingVelocity2 = 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                            char maxKeyCode2 = (char) (3186 - (KeyEvent.getMaxKeyCode() >> 16));
                            byte b22 = (byte) 0;
                            Object[] objArr36 = new Object[1];
                            y((byte) ($$a[1] - 1), b22, b22, objArr36);
                            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, minimumFlingVelocity2, maxKeyCode2, -334464736, false, (String) objArr36[0], null);
                        }
                        j4 = ((Field) objE11).getLong(null);
                        if (j4 != -1 || j4 + 2026 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                            Object[] objArr37 = new Object[1];
                            v((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 41767194 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1329744817, (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-117) - (KeyEvent.getMaxKeyCode() >> 16), objArr37);
                            Class<?> cls4 = Class.forName(((String) objArr37[0]).intern());
                            Object[] objArr38 = new Object[1];
                            w(null, 127 - (Process.myTid() >> 22), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr38);
                            applicationContext2 = (Context) cls4.getMethod(((String) objArr38[0]).intern(), null).invoke(null, null);
                            if (applicationContext2 != null) {
                                if ((applicationContext2 instanceof ContextWrapper) || ((ContextWrapper) applicationContext2).getBaseContext() != null) {
                                    applicationContext2 = applicationContext2.getApplicationContext();
                                } else {
                                    applicationContext2 = null;
                                }
                            }
                            Object[] objArr39 = {applicationContext2, 0, -19925982};
                            byte[] bArr2 = $$d;
                            byte b23 = (byte) (-bArr2[22]);
                            context = applicationContext2;
                            Object[] objArr40 = new Object[1];
                            z((byte) 88, b23, (byte) (b23 | 41), objArr40);
                            Class<?> cls5 = Class.forName((String) objArr40[0]);
                            byte b24 = (byte) 45;
                            Object[] objArr41 = new Object[1];
                            z(b24, (byte) (b24 & 22), bArr2[80], objArr41);
                            String str26 = (String) objArr41[0];
                            Object[] objArr42 = new Object[1];
                            A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr42);
                            objArr9 = (Object[]) cls5.getMethod(str26, Class.forName((String) objArr42[0]), cls, cls).invoke(null, objArr39);
                            if (context != null) {
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                                if (objE12 == null) {
                                    int iMyTid3 = 1105 - (Process.myTid() >> 22);
                                    int iLastIndexOf5 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                                    char c3 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3186);
                                    byte length4 = (byte) $$a.length;
                                    byte b25 = (byte) (length4 - 4);
                                    Object[] objArr43 = new Object[1];
                                    y(length4, b25, b25, objArr43);
                                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid3, iLastIndexOf5, c3, -319111259, false, (String) objArr43[0], null);
                                }
                                ((Field) objE12).set(null, objArr9);
                                try {
                                    Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                                    objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                                    if (objE13 == null) {
                                        int defaultSize = 1105 - View.getDefaultSize(0, 0);
                                        int tapTimeout = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                        char gidForName2 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                                        byte b26 = (byte) 0;
                                        Object[] objArr44 = new Object[1];
                                        y((byte) ($$a[1] - 1), b26, b26, objArr44);
                                        objE13 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, tapTimeout, gidForName2, -334464736, false, (String) objArr44[0], null);
                                    }
                                    ((Field) objE13).set(null, lValueOf4);
                                } catch (Exception unused4) {
                                    throw new RuntimeException();
                                }
                            }
                        } else {
                            Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                            if (objE18 == null) {
                                int windowTouchSlop2 = 1105 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                                int jumpTapTimeout = 18 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                                char c4 = (char) (3187 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                                byte length5 = (byte) $$a.length;
                                byte b27 = (byte) (length5 - 4);
                                Object[] objArr45 = new Object[1];
                                y(length5, b27, b27, objArr45);
                                objE18 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop2, jumpTapTimeout, c4, -319111259, false, (String) objArr45[0], null);
                            }
                            Object[] objArr46 = (Object[]) ((Field) objE18).get(null);
                            objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                            int i95 = ((int[]) objArr46[0])[0];
                            int i96 = ((int[]) objArr46[1])[0];
                            String str27 = (String) objArr46[2];
                            int iMyUid2 = Process.myUid();
                            int i97 = ~iMyUid2;
                            int i98 = (((177149124 + (((~(i97 | 367891639)) | ((~((-359821806) | i97)) | 1204552)) * 464)) + (((-358617254) | iMyUid2) * (-464))) + (((~(iMyUid2 | 367891639)) | 1204552) * 464)) - 19925982;
                            int i99 = (i98 << 13) ^ i98;
                            int i100 = i99 ^ (i99 >>> 17);
                            ((int[]) objArr9[3])[0] = i100 ^ (i100 << 5);
                        }
                        i16 = ((int[]) objArr9[1])[0];
                        i17 = ((int[]) objArr9[0])[0];
                        if (i17 != i16) {
                            throw new RuntimeException(String.valueOf(i17));
                        }
                        Object[] objArr47 = {new int[]{i}, new int[]{i}, str, new int[1]};
                        int i101 = ((int[]) objArr9[3])[0];
                        int i102 = ((int[]) objArr9[0])[0];
                        int i103 = ((int[]) objArr9[1])[0];
                        String str28 = (String) objArr9[2];
                        int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                        int i104 = ~startElapsedRealtime2;
                        int i105 = i101 + 1744040996 + (((~((-1009711561) | i104)) | (-281998116)) * (-602)) + (((~(startElapsedRealtime2 | (-1009711561))) | 740296904 | (~((-12583460) | i104))) * (-301)) + ((~(i104 | (-281998116))) * 301);
                        int i106 = (i105 << 13) ^ i105;
                        int i107 = i106 ^ (i106 >>> 17);
                        Object obj3 = objArr47[3];
                        ((int[]) obj3)[0] = i107 ^ (i107 << 5);
                        this.c = hVar;
                        this.d = dVar;
                        this.e = secureElementListener;
                        this.a = function1;
                        int i108 = ((int[]) objArr6[3])[0];
                        int i109 = i108 * i108;
                        int i110 = -(695395293 * i108);
                        int i111 = (((i109 ^ i110) + ((i109 & i110) << 1)) - (~(-(i108 * 1322951635)))) - 1;
                        int i112 = (i111 ^ (-101530048)) + (((-101530048) & i111) << 1);
                        int i113 = i112 >> 29;
                        int i114 = ((i113 ^ (-15)) + ((i113 & (-15)) << 1)) / 8;
                        int i115 = (i112 - (~((i114 ^ 1) + ((i114 & 1) << 1)))) - 1;
                        int i116 = i112 >> 15;
                        int i117 = ((i116 ^ (-262143)) + ((i116 & (-262143)) << 1)) / 131072;
                        int i118 = -(i115 ^ (((i117 | 1) << 1) - (i117 ^ 1)));
                        int i119 = ((i118 | 4) << 1) - (i118 ^ 4);
                        int i120 = i119 >> 15;
                        int i121 = (((i120 | (-262143)) << 1) - (i120 ^ (-262143))) / 131072;
                        int i122 = 4306956 / (((-((((i121 | 1) << 1) - (i121 ^ 1)) + 1)) & i119) * 1137);
                        int i123 = ((int[]) obj3)[0];
                        int i124 = ((i123 * i123) - (~(-(413018661 * i123)))) - 1;
                        int i125 = -(i123 * (-2039727927));
                        int i126 = (i124 & i125) + (i125 | i124);
                        int i127 = (i126 ^ (-516635311)) + (((-516635311) & i126) << 1);
                        int i128 = i127 >> 26;
                        int i129 = ((i128 & SignalFilter.MIN_RSSI) + (i128 | SignalFilter.MIN_RSSI)) / 64;
                        int i130 = (i127 - (~((i129 & 1) + (i129 | 1)))) - 1;
                        int i131 = i127 >> 15;
                        int i132 = (((i131 | (-262143)) << 1) - (i131 ^ (-262143))) / 131072;
                        int i133 = -(i130 ^ ((i132 & 1) + (i132 | 1)));
                        int i134 = ((i133 | 8) << 1) - (i133 ^ 8);
                        int i135 = i134 >> 16;
                        int i136 = ((((-131071) | i135) << 1) - (i135 ^ (-131071))) / 65536;
                        int i137 = (i136 & 1) + (i136 | 1);
                        int i138 = (-13417096) / (((-((i137 ^ 1) + ((i137 & 1) << 1))) & i134) * 1771);
                        Object[] objArr48 = {b.class};
                        Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
                        this.b = (Log4KeysLogger) ((Method) (objE19 == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 704, 41 - ImageFormat.getBitsPerPixel(0), (char) (4769 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1006623861, false, "b", new Class[]{Class.class}) : objE19)).invoke(null, objArr48);
                        dVar.g();
                        int i139 = ((int[]) objArr3[9])[0];
                        int i140 = i139 * i139;
                        int i141 = -(1655379262 * i139);
                        int i142 = (i140 ^ i141) + ((i140 & i141) << 1);
                        int i143 = -(i139 * (-59354238));
                        int i144 = (((i142 | i143) << 1) - (i143 ^ i142)) - 1424546816;
                        int i145 = i144 >> 21;
                        int i146 = ((i145 ^ (-4095)) + ((i145 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                        int i147 = ((i146 | 1) << 1) - (i146 ^ 1);
                        int i148 = ((i144 | i147) << 1) - (i147 ^ i144);
                        int i149 = ((i144 >> 17) - 65535) / 32768;
                        int i150 = (-(i148 ^ ((i149 & 1) + (i149 | 1)))) + 3;
                        int i151 = 3293703 / ((i150 & (-((((i150 >> 15) - 262143) / 131072) + 2))) * 1099);
                        int i152 = ((int[]) objArr5[2])[0];
                        int i153 = i152 * i152;
                        int i154 = -(1697424749 * i152);
                        int i155 = (((i153 & i154) + (i153 | i154)) - (~(-(i152 * (-2108975937))))) - 1;
                        int i156 = ((i155 | 2141060580) << 1) - (2141060580 ^ i155);
                        int i157 = i156 >> 15;
                        int i158 = ((i157 & (-262143)) + (i157 | (-262143))) / 131072;
                        int i159 = (i158 & 1) + (i158 | 1);
                        int i160 = (i156 & i159) + (i159 | i156);
                        int i161 = i156 >> 24;
                        int i162 = (-(i160 ^ ((((i161 ^ (-511)) + ((i161 & (-511)) << 1)) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1))) + 6;
                        int i163 = i162 >> 20;
                        int i164 = ((i163 & (-8191)) + (i163 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                        int i165 = (i164 & 1) + (i164 | 1);
                        int i166 = i151 + (9969120 / ((i162 & (-((i165 ^ 1) + ((i165 & 1) << 1)))) * 1720));
                        int i167 = ((int[]) objArr8[3])[0];
                        int i168 = i167 * i167;
                        int i169 = -(690058366 * i167);
                        int i170 = (((i168 ^ i169) + ((i168 & i169) << 1)) - (~(-(i167 * 294742082)))) - 1;
                        int i171 = (i170 & (-1370053632)) + ((-1370053632) | i170);
                        int i172 = i171 >> 18;
                        int i173 = ((i172 & (-32767)) + (i172 | (-32767))) / 16384;
                        int i174 = ((i173 | 1) << 1) - (i173 ^ 1);
                        int i175 = (i171 ^ i174) + ((i174 & i171) << 1);
                        int i176 = i171 >> 23;
                        int i177 = -(i175 ^ ((((i176 ^ (-1023)) + ((i176 & (-1023)) << 1)) / 512) + 1));
                        int i178 = (i177 & 6) + (i177 | 6);
                        int i179 = i178 >> 25;
                        int i180 = ((i179 ^ (-255)) + ((i179 & (-255)) << 1)) / 128;
                        int i181 = (i180 ^ 1) + ((i180 & 1) << 1);
                        this.i = i166 + ((-3228816) / (((-((i181 & 1) + (i181 | 1))) & i178) * 274));
                        this.g = hVar.e(nVar);
                        return;
                    }
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE20 == null) {
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 1105;
                        int scrollBarFadeDuration2 = 18 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        char doubleTapTimeout = (char) (3186 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                        byte b28 = (byte) 5;
                        byte b29 = (byte) (b28 - 5);
                        Object[] objArr49 = new Object[1];
                        y(b28, b29, b29, objArr49);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration2, scrollBarFadeDuration2, doubleTapTimeout, -319531486, false, (String) objArr49[0], null);
                    }
                    Object[] objArr50 = (Object[]) ((Field) objE20).get(null);
                    objArrC = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i182 = ((int[]) objArr50[0])[0];
                    int i183 = ((int[]) objArr50[1])[0];
                    String str29 = (String) objArr50[2];
                    int i184 = ~((~Process.myUid()) | 174451546);
                    int i185 = ((((168157200 | i184) * (-374)) + 1134878696) + ((i184 | 6294346) * 374)) - 1859240558;
                    int i186 = (i185 << 13) ^ i185;
                    int i187 = i186 ^ (i186 >>> 17);
                    ((int[]) objArrC[3])[0] = i187 ^ (i187 << 5);
                    objArr5 = objArr5;
                    i12 = ((int[]) objArrC[1])[0];
                    i13 = ((int[]) objArrC[0])[0];
                    if (i13 == i12) {
                        objArr6 = new Object[]{new int[]{i61}, new int[]{i62}, str22, new int[1]};
                        int i610 = ((int[]) objArrC[3])[0];
                        int i611 = ((int[]) objArrC[0])[0];
                        int i612 = ((int[]) objArrC[1])[0];
                        String str210 = (String) objArrC[2];
                        int i613 = (int) Runtime.getRuntime().totalMemory();
                        int i614 = i610 + (-1976802312) + (((~(4970065 | i613)) | 732683510) * (-366)) + (((~(i613 | 736878327)) | 775248) * 366);
                        int i615 = (i614 << 13) ^ i614;
                        int i616 = i615 ^ (i615 >>> 17);
                        ((int[]) objArr6[3])[0] = i616 ^ (i616 << 5);
                    } else {
                        int[] iArr5 = new int[i13];
                        int i617 = i13 - 1;
                        iArr5[i617] = 1;
                        Toast.makeText((Context) null, iArr5[((i13 * i617) % 2) - 1], 1).show();
                        objArr6 = new Object[]{new int[]{i69}, new int[]{i70}, str23, new int[1]};
                        int i618 = ((int[]) objArrC[3])[0];
                        int i619 = ((int[]) objArrC[0])[0];
                        int i710 = ((int[]) objArrC[1])[0];
                        String str211 = (String) objArrC[2];
                        int i711 = (int) Runtime.getRuntime().totalMemory();
                        int i712 = ~i711;
                        int i713 = i618 + ((((~(i712 | 484046132)) | ((~((-243667313) | i712)) | 33947712)) * (-397)) - 805737360) + ((i711 | 308274244) * 397);
                        int i714 = (i713 << 13) ^ i713;
                        int i715 = i714 ^ (i714 >>> 17);
                        ((int[]) objArr6[3])[0] = i715 ^ (i715 << 5);
                    }
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE8 == null) {
                        int i716 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                        char fadingEdgeLength3 = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 3186);
                        byte b110 = (byte) 0;
                        Object[] objArr210 = new Object[1];
                        y((byte) 6, b110, b110, objArr210);
                        objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i716, maximumFlingVelocity2, fadingEdgeLength3, -320442717, false, (String) objArr210[0], null);
                    }
                    j3 = ((Field) objE8).getLong(null);
                    if (j3 != -1) {
                        Object[] objArr211 = new Object[1];
                        v((byte) (ViewConfiguration.getTouchSlop() >> 8), 41767197 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1329744844 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (-116) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr211);
                        Class<?> cls6 = Class.forName(((String) objArr211[0]).intern());
                        byte[] bArr3 = $$d;
                        Object[] objArr310 = new Object[1];
                        z((byte) 88, bArr3[5], bArr3[80], objArr310);
                        Object[] objArr311 = (Object[]) cls6.getMethod((String) objArr310[0], cls, cls).invoke(null, r7, -715941168);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE9 == null) {
                            int iLastIndexOf6 = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            int offsetBefore3 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                            char longPressTimeout2 = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 3186);
                            byte b111 = (byte) 0;
                            byte b112 = b111;
                            Object[] objArr312 = new Object[1];
                            y(b111, b112, b112, objArr312);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf6, offsetBefore3, longPressTimeout2, -323822119, false, (String) objArr312[0], null);
                        }
                        ((Field) objE9).set(null, objArr311);
                        Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE10 == null) {
                            int maximumDrawingCacheSize2 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            int i717 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17;
                            char touchSlop2 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
                            byte b113 = (byte) 0;
                            Object[] objArr313 = new Object[1];
                            y((byte) 6, b113, b113, objArr313);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize2, i717, touchSlop2, -320442717, false, (String) objArr313[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf5);
                        objArr7 = objArr311;
                    } else {
                        Object[] objArr212 = new Object[1];
                        v((byte) (ViewConfiguration.getTouchSlop() >> 8), 41767197 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1329744844 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (-116) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr212);
                        Class<?> cls7 = Class.forName(((String) objArr212[0]).intern());
                        byte[] bArr4 = $$d;
                        Object[] objArr314 = new Object[1];
                        z((byte) 88, bArr4[5], bArr4[80], objArr314);
                        Object[] objArr315 = (Object[]) cls7.getMethod((String) objArr314[0], cls, cls).invoke(null, r7, -715941168);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                        if (objE9 == null) {
                            int iLastIndexOf7 = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                            int offsetBefore4 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                            char longPressTimeout3 = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 3186);
                            byte b114 = (byte) 0;
                            byte b115 = b114;
                            Object[] objArr316 = new Object[1];
                            y(b114, b115, b115, objArr316);
                            objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf7, offsetBefore4, longPressTimeout3, -323822119, false, (String) objArr316[0], null);
                        }
                        ((Field) objE9).set(null, objArr315);
                        Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE10 == null) {
                            int maximumDrawingCacheSize3 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            int i718 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17;
                            char touchSlop3 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
                            byte b116 = (byte) 0;
                            Object[] objArr317 = new Object[1];
                            y((byte) 6, b116, b116, objArr317);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize3, i718, touchSlop3, -320442717, false, (String) objArr317[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf6);
                        objArr7 = objArr315;
                    }
                    i14 = ((int[]) objArr7[1])[0];
                    i15 = ((int[]) objArr7[0])[0];
                    if (i15 != i14) {
                        new ArrayList().add((String) objArr7[2]);
                        throw new RuntimeException(String.valueOf(i15));
                    }
                    objArr8 = new Object[]{new int[]{i87}, new int[]{i88}, str25, new int[1]};
                    int i810 = ((int[]) objArr7[3])[0];
                    int i811 = ((int[]) objArr7[0])[0];
                    int i812 = ((int[]) objArr7[1])[0];
                    String str212 = (String) objArr7[2];
                    int startElapsedRealtime3 = (int) Process.getStartElapsedRealtime();
                    int i813 = 1165417060 + (((~((-1018767966) | startElapsedRealtime3)) | 748685381 | (~(291054520 | startElapsedRealtime3))) * (-880));
                    int i910 = (~((-1018767966) | (~startElapsedRealtime3))) | (-291054521);
                    int i911 = ~(startElapsedRealtime3 | 1018767965);
                    int i912 = i810 + i813 + ((i910 | i911) * (-880)) + (i911 * 880);
                    int i913 = (i912 << 13) ^ i912;
                    int i914 = i913 ^ (i913 >>> 17);
                    ((int[]) objArr8[3])[0] = i914 ^ (i914 << 5);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE11 == null) {
                        int iMakeMeasureSpec2 = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int minimumFlingVelocity3 = 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        char maxKeyCode3 = (char) (3186 - (KeyEvent.getMaxKeyCode() >> 16));
                        byte b210 = (byte) 0;
                        Object[] objArr318 = new Object[1];
                        y((byte) ($$a[1] - 1), b210, b210, objArr318);
                        objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, minimumFlingVelocity3, maxKeyCode3, -334464736, false, (String) objArr318[0], null);
                    }
                    j4 = ((Field) objE11).getLong(null);
                    if (j4 != -1) {
                        Object[] objArr319 = new Object[1];
                        v((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 41767194 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1329744817, (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-117) - (KeyEvent.getMaxKeyCode() >> 16), objArr319);
                        Class<?> cls8 = Class.forName(((String) objArr319[0]).intern());
                        Object[] objArr320 = new Object[1];
                        w(null, 127 - (Process.myTid() >> 22), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr320);
                        applicationContext2 = (Context) cls8.getMethod(((String) objArr320[0]).intern(), null).invoke(null, null);
                        if (applicationContext2 != null) {
                            if (applicationContext2 instanceof ContextWrapper) {
                                applicationContext2 = applicationContext2.getApplicationContext();
                            } else {
                                applicationContext2 = applicationContext2.getApplicationContext();
                            }
                        }
                        Object[] objArr321 = {applicationContext2, 0, -19925982};
                        byte[] bArr5 = $$d;
                        byte b211 = (byte) (-bArr5[22]);
                        context = applicationContext2;
                        Object[] objArr410 = new Object[1];
                        z((byte) 88, b211, (byte) (b211 | 41), objArr410);
                        Class<?> cls9 = Class.forName((String) objArr410[0]);
                        byte b212 = (byte) 45;
                        Object[] objArr411 = new Object[1];
                        z(b212, (byte) (b212 & 22), bArr5[80], objArr411);
                        String str213 = (String) objArr411[0];
                        Object[] objArr412 = new Object[1];
                        A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr412);
                        objArr9 = (Object[]) cls9.getMethod(str213, Class.forName((String) objArr412[0]), cls, cls).invoke(null, objArr321);
                        if (context != null) {
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                            if (objE12 == null) {
                                int iMyTid4 = 1105 - (Process.myTid() >> 22);
                                int iLastIndexOf8 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                                char c5 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3186);
                                byte length6 = (byte) $$a.length;
                                byte b213 = (byte) (length6 - 4);
                                Object[] objArr413 = new Object[1];
                                y(length6, b213, b213, objArr413);
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid4, iLastIndexOf8, c5, -319111259, false, (String) objArr413[0], null);
                            }
                            ((Field) objE12).set(null, objArr9);
                            Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE13 == null) {
                                int defaultSize2 = 1105 - View.getDefaultSize(0, 0);
                                int tapTimeout2 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                char gidForName3 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                                byte b214 = (byte) 0;
                                Object[] objArr414 = new Object[1];
                                y((byte) ($$a[1] - 1), b214, b214, objArr414);
                                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize2, tapTimeout2, gidForName3, -334464736, false, (String) objArr414[0], null);
                            }
                            ((Field) objE13).set(null, lValueOf7);
                        }
                    } else {
                        Object[] objArr3110 = new Object[1];
                        v((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 41767194 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1329744817, (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-117) - (KeyEvent.getMaxKeyCode() >> 16), objArr3110);
                        Class<?> cls10 = Class.forName(((String) objArr3110[0]).intern());
                        Object[] objArr322 = new Object[1];
                        w(null, 127 - (Process.myTid() >> 22), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr322);
                        applicationContext2 = (Context) cls10.getMethod(((String) objArr322[0]).intern(), null).invoke(null, null);
                        if (applicationContext2 != null) {
                            if (applicationContext2 instanceof ContextWrapper) {
                                applicationContext2 = applicationContext2.getApplicationContext();
                            } else {
                                applicationContext2 = applicationContext2.getApplicationContext();
                            }
                        }
                        Object[] objArr323 = {applicationContext2, 0, -19925982};
                        byte[] bArr6 = $$d;
                        byte b215 = (byte) (-bArr6[22]);
                        context = applicationContext2;
                        Object[] objArr415 = new Object[1];
                        z((byte) 88, b215, (byte) (b215 | 41), objArr415);
                        Class<?> cls11 = Class.forName((String) objArr415[0]);
                        byte b216 = (byte) 45;
                        Object[] objArr416 = new Object[1];
                        z(b216, (byte) (b216 & 22), bArr6[80], objArr416);
                        String str214 = (String) objArr416[0];
                        Object[] objArr417 = new Object[1];
                        A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr417);
                        objArr9 = (Object[]) cls11.getMethod(str214, Class.forName((String) objArr417[0]), cls, cls).invoke(null, objArr323);
                        if (context != null) {
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                            if (objE12 == null) {
                                int iMyTid5 = 1105 - (Process.myTid() >> 22);
                                int iLastIndexOf9 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                                char c10 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3186);
                                byte length7 = (byte) $$a.length;
                                byte b217 = (byte) (length7 - 4);
                                Object[] objArr418 = new Object[1];
                                y(length7, b217, b217, objArr418);
                                objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid5, iLastIndexOf9, c10, -319111259, false, (String) objArr418[0], null);
                            }
                            ((Field) objE12).set(null, objArr9);
                            Long lValueOf8 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                            if (objE13 == null) {
                                int defaultSize3 = 1105 - View.getDefaultSize(0, 0);
                                int tapTimeout3 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                                char gidForName4 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                                byte b218 = (byte) 0;
                                Object[] objArr419 = new Object[1];
                                y((byte) ($$a[1] - 1), b218, b218, objArr419);
                                objE13 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize3, tapTimeout3, gidForName4, -334464736, false, (String) objArr419[0], null);
                            }
                            ((Field) objE13).set(null, lValueOf8);
                        }
                    }
                    i16 = ((int[]) objArr9[1])[0];
                    i17 = ((int[]) objArr9[0])[0];
                    if (i17 != i16) {
                        throw new RuntimeException(String.valueOf(i17));
                    }
                    Object[] objArr420 = {new int[]{i102}, new int[]{i103}, str28, new int[1]};
                    int i1010 = ((int[]) objArr9[3])[0];
                    int i1011 = ((int[]) objArr9[0])[0];
                    int i1012 = ((int[]) objArr9[1])[0];
                    String str215 = (String) objArr9[2];
                    int startElapsedRealtime4 = (int) Process.getStartElapsedRealtime();
                    int i1013 = ~startElapsedRealtime4;
                    int i1014 = i1010 + 1744040996 + (((~((-1009711561) | i1013)) | (-281998116)) * (-602)) + (((~(startElapsedRealtime4 | (-1009711561))) | 740296904 | (~((-12583460) | i1013))) * (-301)) + ((~(i1013 | (-281998116))) * 301);
                    int i1015 = (i1014 << 13) ^ i1014;
                    int i1016 = i1015 ^ (i1015 >>> 17);
                    Object obj4 = objArr420[3];
                    ((int[]) obj4)[0] = i1016 ^ (i1016 << 5);
                    this.c = hVar;
                    this.d = dVar;
                    this.e = secureElementListener;
                    this.a = function1;
                    int i1017 = ((int[]) objArr6[3])[0];
                    int i1018 = i1017 * i1017;
                    int i1110 = -(695395293 * i1017);
                    int i1111 = (((i1018 ^ i1110) + ((i1018 & i1110) << 1)) - (~(-(i1017 * 1322951635)))) - 1;
                    int i1112 = (i1111 ^ (-101530048)) + (((-101530048) & i1111) << 1);
                    int i1113 = i1112 >> 29;
                    int i1114 = ((i1113 ^ (-15)) + ((i1113 & (-15)) << 1)) / 8;
                    int i1115 = (i1112 - (~((i1114 ^ 1) + ((i1114 & 1) << 1)))) - 1;
                    int i1116 = i1112 >> 15;
                    int i1117 = ((i1116 ^ (-262143)) + ((i1116 & (-262143)) << 1)) / 131072;
                    int i1118 = -(i1115 ^ (((i1117 | 1) << 1) - (i1117 ^ 1)));
                    int i1119 = ((i1118 | 4) << 1) - (i1118 ^ 4);
                    int i1210 = i1119 >> 15;
                    int i1211 = (((i1210 | (-262143)) << 1) - (i1210 ^ (-262143))) / 131072;
                    int i1212 = 4306956 / (((-((((i1211 | 1) << 1) - (i1211 ^ 1)) + 1)) & i1119) * 1137);
                    int i1213 = ((int[]) obj4)[0];
                    int i1214 = ((i1213 * i1213) - (~(-(413018661 * i1213)))) - 1;
                    int i1215 = -(i1213 * (-2039727927));
                    int i1216 = (i1214 & i1215) + (i1215 | i1214);
                    int i1217 = (i1216 ^ (-516635311)) + (((-516635311) & i1216) << 1);
                    int i1218 = i1217 >> 26;
                    int i1219 = ((i1218 & SignalFilter.MIN_RSSI) + (i1218 | SignalFilter.MIN_RSSI)) / 64;
                    int i1310 = (i1217 - (~((i1219 & 1) + (i1219 | 1)))) - 1;
                    int i1311 = i1217 >> 15;
                    int i1312 = (((i1311 | (-262143)) << 1) - (i1311 ^ (-262143))) / 131072;
                    int i1313 = -(i1310 ^ ((i1312 & 1) + (i1312 | 1)));
                    int i1314 = ((i1313 | 8) << 1) - (i1313 ^ 8);
                    int i1315 = i1314 >> 16;
                    int i1316 = ((((-131071) | i1315) << 1) - (i1315 ^ (-131071))) / 65536;
                    int i1317 = (i1316 & 1) + (i1316 | 1);
                    int i1318 = (-13417096) / (((-((i1317 ^ 1) + ((i1317 & 1) << 1))) & i1314) * 1771);
                    Object[] objArr421 = {b.class};
                    Object objE110 = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
                    this.b = (Log4KeysLogger) ((Method) (objE110 == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 704, 41 - ImageFormat.getBitsPerPixel(0), (char) (4769 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1006623861, false, "b", new Class[]{Class.class}) : objE110)).invoke(null, objArr421);
                    dVar.g();
                    int i1319 = ((int[]) objArr3[9])[0];
                    int i1410 = i1319 * i1319;
                    int i1411 = -(1655379262 * i1319);
                    int i1412 = (i1410 ^ i1411) + ((i1410 & i1411) << 1);
                    int i1413 = -(i1319 * (-59354238));
                    int i1414 = (((i1412 | i1413) << 1) - (i1413 ^ i1412)) - 1424546816;
                    int i1415 = i1414 >> 21;
                    int i1416 = ((i1415 ^ (-4095)) + ((i1415 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                    int i1417 = ((i1416 | 1) << 1) - (i1416 ^ 1);
                    int i1418 = ((i1414 | i1417) << 1) - (i1417 ^ i1414);
                    int i1419 = ((i1414 >> 17) - 65535) / 32768;
                    int i1510 = (-(i1418 ^ ((i1419 & 1) + (i1419 | 1)))) + 3;
                    int i1511 = 3293703 / ((i1510 & (-((((i1510 >> 15) - 262143) / 131072) + 2))) * 1099);
                    int i1512 = ((int[]) objArr5[2])[0];
                    int i1513 = i1512 * i1512;
                    int i1514 = -(1697424749 * i1512);
                    int i1515 = (((i1513 & i1514) + (i1513 | i1514)) - (~(-(i1512 * (-2108975937))))) - 1;
                    int i1516 = ((i1515 | 2141060580) << 1) - (2141060580 ^ i1515);
                    int i1517 = i1516 >> 15;
                    int i1518 = ((i1517 & (-262143)) + (i1517 | (-262143))) / 131072;
                    int i1519 = (i1518 & 1) + (i1518 | 1);
                    int i1610 = (i1516 & i1519) + (i1519 | i1516);
                    int i1611 = i1516 >> 24;
                    int i1612 = (-(i1610 ^ ((((i1611 ^ (-511)) + ((i1611 & (-511)) << 1)) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1))) + 6;
                    int i1613 = i1612 >> 20;
                    int i1614 = ((i1613 & (-8191)) + (i1613 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                    int i1615 = (i1614 & 1) + (i1614 | 1);
                    int i1616 = i1511 + (9969120 / ((i1612 & (-((i1615 ^ 1) + ((i1615 & 1) << 1)))) * 1720));
                    int i1617 = ((int[]) objArr8[3])[0];
                    int i1618 = i1617 * i1617;
                    int i1619 = -(690058366 * i1617);
                    int i1710 = (((i1618 ^ i1619) + ((i1618 & i1619) << 1)) - (~(-(i1617 * 294742082)))) - 1;
                    int i1711 = (i1710 & (-1370053632)) + ((-1370053632) | i1710);
                    int i1712 = i1711 >> 18;
                    int i1713 = ((i1712 & (-32767)) + (i1712 | (-32767))) / 16384;
                    int i1714 = ((i1713 | 1) << 1) - (i1713 ^ 1);
                    int i1715 = (i1711 ^ i1714) + ((i1714 & i1711) << 1);
                    int i1716 = i1711 >> 23;
                    int i1717 = -(i1715 ^ ((((i1716 ^ (-1023)) + ((i1716 & (-1023)) << 1)) / 512) + 1));
                    int i1718 = (i1717 & 6) + (i1717 | 6);
                    int i1719 = i1718 >> 25;
                    int i188 = ((i1719 ^ (-255)) + ((i1719 & (-255)) << 1)) / 128;
                    int i189 = (i188 ^ 1) + ((i188 & 1) << 1);
                    this.i = i1616 + ((-3228816) / (((-((i189 & 1) + (i189 | 1))) & i1718) * 274));
                    this.g = hVar.e(nVar);
                    return;
                }
                i2 = 2;
                Long lValueOf9 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE21 == null) {
                    int offsetBefore5 = 1217 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int absoluteGravity = 19 - Gravity.getAbsoluteGravity(0, 0);
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    byte b30 = (byte) 0;
                    Object[] objArr51 = new Object[1];
                    y($$a[1], b30, b30, objArr51);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore5, absoluteGravity, keyRepeatTimeout, 1663354293, false, (String) objArr51[0], null);
                }
                ((Field) objE21).set(null, lValueOf9);
                objArr2 = objArr;
                i3 = ((int[]) objArr2[8])[0];
                i4 = ((int[]) objArr2[4])[0];
                if (i4 == i3) {
                    objArr3 = new Object[10];
                    objArr3[4] = new int[]{i27};
                    objArr3[8] = new int[]{i28};
                    objArr3[9] = new int[1];
                    int i210 = ((int[]) objArr2[9])[0];
                    int i211 = ((int[]) objArr2[4])[0];
                    int i212 = ((int[]) objArr2[8])[0];
                    String str30 = (String) objArr2[5];
                    String str31 = (String) objArr2[3];
                    String str110 = (String) objArr2[7];
                    String str111 = (String) objArr2[1];
                    String str112 = (String) objArr2[0];
                    String str113 = (String) objArr2[6];
                    String str114 = (String) objArr2[i2];
                    objArr3[5] = str30;
                    objArr3[3] = str31;
                    objArr3[7] = str110;
                    objArr3[1] = str111;
                    objArr3[0] = str112;
                    objArr3[6] = str113;
                    objArr3[i2] = str114;
                    int iMyTid6 = Process.myTid();
                    int i213 = ~iMyTid6;
                    int i310 = i210 + 1804250718 + ((55014071 | i213) * (-757)) + ((~((-882937161) | iMyTid6)) * 1514) + (((~(iMyTid6 | 937951231)) | (~(i213 | (-933354956))) | 50417795) * 757);
                    int i311 = (i310 << 13) ^ i310;
                    int i312 = i311 ^ (i311 >>> 17);
                    ((int[]) objArr3[9])[0] = i312 ^ (i312 << 5);
                    i5 = 0;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add((String) objArr2[5]);
                    arrayList2.add((String) objArr2[3]);
                    arrayList2.add((String) objArr2[7]);
                    arrayList2.add((String) objArr2[1]);
                    arrayList2.add((String) objArr2[0]);
                    arrayList2.add((String) objArr2[6]);
                    arrayList2.add((String) objArr2[i2]);
                    int[] iArr6 = new int[i4];
                    int i313 = i4 - 1;
                    iArr6[i313] = 1;
                    Toast.makeText((Context) null, iArr6[((i4 * i313) % 2) - 1], 1).show();
                    objArr3 = new Object[10];
                    objArr3[4] = new int[]{i35};
                    objArr3[8] = new int[]{i36};
                    objArr3[9] = new int[1];
                    int i314 = ((int[]) objArr2[9])[0];
                    int i315 = ((int[]) objArr2[4])[0];
                    int i316 = ((int[]) objArr2[8])[0];
                    String str115 = (String) objArr2[5];
                    String str116 = (String) objArr2[3];
                    String str117 = (String) objArr2[7];
                    String str118 = (String) objArr2[1];
                    String str119 = (String) objArr2[0];
                    String str216 = (String) objArr2[6];
                    String str217 = (String) objArr2[i2];
                    objArr3[5] = str115;
                    objArr3[3] = str116;
                    objArr3[7] = str117;
                    objArr3[1] = str118;
                    objArr3[0] = str119;
                    objArr3[6] = str216;
                    objArr3[i2] = str217;
                    int iActiveCount2 = Thread.activeCount();
                    int i317 = i314 + 764203682 + (((~((-20006218) | iActiveCount2)) | 19923209) * 1504) + ((~(iActiveCount2 | (-83009))) * (-1504)) + 324430080;
                    int i318 = (i317 << 13) ^ i317;
                    int i319 = i318 ^ (i318 >>> 17);
                    i5 = 0;
                    ((int[]) objArr3[9])[0] = i319 ^ (i319 << 5);
                }
                objE = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE == null) {
                    int i410 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                    int offsetAfter3 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i5) + 19;
                    char cCombineMeasuredStates2 = (char) View.combineMeasuredStates(i5, i5);
                    byte length8 = (byte) $$a.length;
                    byte b31 = (byte) (length8 - 4);
                    Object[] objArr110 = new Object[1];
                    y(length8, b31, b31, objArr110);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i410, offsetAfter3, cCombineMeasuredStates2, 844058451, false, (String) objArr110[i5], null);
                }
                j = ((Field) objE).getLong(null);
                if (j != -1) {
                    Object[] objArr111 = new Object[i2];
                    objArr111[1] = -663425410;
                    objArr111[0] = r7;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE2 == null) {
                        int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1293;
                        int i411 = 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        char cResolveSizeAndState2 = (char) View.resolveSizeAndState(0, 0, 0);
                        byte b32 = (byte) 0;
                        Object[] objArr112 = new Object[1];
                        y((byte) ($$a[1] - 1), b32, b32, objArr112);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay2, i411, cResolveSizeAndState2, -753260241, false, (String) objArr112[0], new Class[]{cls, cls});
                    }
                    Object[] objArr113 = (Object[]) ((Method) objE2).invoke(null, objArr111);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE3 == null) {
                        int iLastIndexOf10 = 1292 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int iLastIndexOf11 = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char gidForName5 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b33 = (byte) 0;
                        Object[] objArr114 = new Object[1];
                        y($$a[1], b33, b33, objArr114);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf10, iLastIndexOf11, gidForName5, 899096927, false, (String) objArr114[0], null);
                    }
                    ((Field) objE3).set(null, objArr113);
                    Long lValueOf10 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE4 == null) {
                        int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 1293;
                        int minimumFlingVelocity4 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                        char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                        byte length9 = (byte) $$a.length;
                        byte b117 = (byte) (length9 - 4);
                        Object[] objArr213 = new Object[1];
                        y(length9, b117, b117, objArr213);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup2, minimumFlingVelocity4, cIndexOf2, 844058451, false, (String) objArr213[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf10);
                    objArr4 = objArr113;
                } else {
                    Object[] objArr115 = new Object[i2];
                    objArr115[1] = -663425410;
                    objArr115[0] = r7;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                    if (objE2 == null) {
                        int scrollDefaultDelay3 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1293;
                        int i412 = 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        char cResolveSizeAndState3 = (char) View.resolveSizeAndState(0, 0, 0);
                        byte b34 = (byte) 0;
                        Object[] objArr116 = new Object[1];
                        y((byte) ($$a[1] - 1), b34, b34, objArr116);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay3, i412, cResolveSizeAndState3, -753260241, false, (String) objArr116[0], new Class[]{cls, cls});
                    }
                    Object[] objArr117 = (Object[]) ((Method) objE2).invoke(null, objArr115);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                    if (objE3 == null) {
                        int iLastIndexOf12 = 1292 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                        int iLastIndexOf13 = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                        char gidForName6 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b35 = (byte) 0;
                        Object[] objArr118 = new Object[1];
                        y($$a[1], b35, b35, objArr118);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf12, iLastIndexOf13, gidForName6, 899096927, false, (String) objArr118[0], null);
                    }
                    ((Field) objE3).set(null, objArr117);
                    Long lValueOf11 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE4 == null) {
                        int packedPositionGroup3 = ExpandableListView.getPackedPositionGroup(0L) + 1293;
                        int minimumFlingVelocity5 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                        char cIndexOf3 = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                        byte length10 = (byte) $$a.length;
                        byte b118 = (byte) (length10 - 4);
                        Object[] objArr214 = new Object[1];
                        y(length10, b118, b118, objArr214);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup3, minimumFlingVelocity5, cIndexOf3, 844058451, false, (String) objArr214[0], null);
                    }
                    ((Field) objE4).set(null, lValueOf11);
                    objArr4 = objArr117;
                }
                obj = objArr4[1];
                i10 = ((int[]) obj)[0];
                obj2 = objArr4[0];
                i11 = ((int[]) obj2)[0];
                if (i11 == i10) {
                    throw new RuntimeException(String.valueOf(i11));
                }
                objArr5 = new Object[]{new int[1], new int[1], new int[1]};
                int i510 = ((int[]) objArr4[2])[0];
                int i511 = ((int[]) obj2)[0];
                int i512 = ((int[]) obj)[0];
                ((int[]) objArr5[0])[0] = i511;
                ((int[]) objArr5[1])[0] = i512;
                int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
                int i513 = ~((-816539950) | (~startUptimeMillis2));
                int i514 = i510 + (((-1038876142) | i513 | (~(816539949 | startUptimeMillis2))) * (-338)) + 1630701616 + (((~(startUptimeMillis2 | (-222336193))) | i513) * 338);
                int i515 = (i514 << 13) ^ i514;
                int i516 = i515 ^ (i515 >>> 17);
                ((int[]) objArr5[2])[0] = i516 ^ (i516 << 5);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE5 == null) {
                    int i517 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1104;
                    int offsetAfter4 = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                    char c11 = (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3185);
                    byte b119 = (byte) 0;
                    Object[] objArr215 = new Object[1];
                    y($$a[1], b119, b119, objArr215);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i517, offsetAfter4, c11, -335408735, false, (String) objArr215[0], null);
                }
                j2 = ((Field) objE5).getLong(null);
                if (j2 != -1) {
                    Object[] objArr216 = new Object[1];
                    v((byte) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 41767194 - (KeyEvent.getMaxKeyCode() >> 16), 1329744817 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) Color.argb(0, 0, 0, 0), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) - 117, objArr216);
                    Class<?> cls12 = Class.forName(((String) objArr216[0]).intern());
                    Object[] objArr217 = new Object[1];
                    w(null, 127 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr217);
                    applicationContext = (Context) cls12.getMethod(((String) objArr217[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if (applicationContext instanceof ContextWrapper) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = applicationContext.getApplicationContext();
                        }
                    }
                    objArrC = c(applicationContext, 0, 0, -1859240558);
                    if (applicationContext != null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE6 == null) {
                            int fadingEdgeLength4 = 1105 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                            int i518 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                            char cKeyCodeFromString2 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b120 = (byte) 5;
                            byte b121 = (byte) (b120 - 5);
                            Object[] objArr218 = new Object[1];
                            y(b120, b121, b121, objArr218);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength4, i518, cKeyCodeFromString2, -319531486, false, (String) objArr218[0], null);
                        }
                        ((Field) objE6).set(null, objArrC);
                        Long lValueOf12 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE7 == null) {
                            int i519 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            int iArgb2 = Color.argb(0, 0, 0, 0) + 18;
                            char scrollBarFadeDuration3 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                            byte b122 = (byte) 0;
                            Object[] objArr219 = new Object[1];
                            y($$a[1], b122, b122, objArr219);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i519, iArgb2, scrollBarFadeDuration3, -335408735, false, (String) objArr219[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf12);
                    } else {
                        objArr5 = objArr5;
                    }
                } else {
                    Object[] objArr2110 = new Object[1];
                    v((byte) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 41767194 - (KeyEvent.getMaxKeyCode() >> 16), 1329744817 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) Color.argb(0, 0, 0, 0), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) - 117, objArr2110);
                    Class<?> cls13 = Class.forName(((String) objArr2110[0]).intern());
                    Object[] objArr2111 = new Object[1];
                    w(null, 127 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr2111);
                    applicationContext = (Context) cls13.getMethod(((String) objArr2111[0]).intern(), null).invoke(null, null);
                    if (applicationContext != null) {
                        if (applicationContext instanceof ContextWrapper) {
                            applicationContext = applicationContext.getApplicationContext();
                        } else {
                            applicationContext = applicationContext.getApplicationContext();
                        }
                    }
                    objArrC = c(applicationContext, 0, 0, -1859240558);
                    if (applicationContext != null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE6 == null) {
                            int fadingEdgeLength5 = 1105 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                            int i5110 = 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                            char cKeyCodeFromString3 = (char) (3186 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b123 = (byte) 5;
                            byte b124 = (byte) (b123 - 5);
                            Object[] objArr2112 = new Object[1];
                            y(b123, b124, b124, objArr2112);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength5, i5110, cKeyCodeFromString3, -319531486, false, (String) objArr2112[0], null);
                        }
                        ((Field) objE6).set(null, objArrC);
                        Long lValueOf13 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE7 == null) {
                            int i5111 = 1106 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                            int iArgb3 = Color.argb(0, 0, 0, 0) + 18;
                            char scrollBarFadeDuration4 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                            byte b125 = (byte) 0;
                            Object[] objArr2113 = new Object[1];
                            y($$a[1], b125, b125, objArr2113);
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.a(i5111, iArgb3, scrollBarFadeDuration4, -335408735, false, (String) objArr2113[0], null);
                        }
                        ((Field) objE7).set(null, lValueOf13);
                    } else {
                        objArr5 = objArr5;
                    }
                }
                i12 = ((int[]) objArrC[1])[0];
                i13 = ((int[]) objArrC[0])[0];
                if (i13 == i12) {
                    objArr6 = new Object[]{new int[]{i611}, new int[]{i612}, str210, new int[1]};
                    int i6110 = ((int[]) objArrC[3])[0];
                    int i6111 = ((int[]) objArrC[0])[0];
                    int i6112 = ((int[]) objArrC[1])[0];
                    String str218 = (String) objArrC[2];
                    int i6113 = (int) Runtime.getRuntime().totalMemory();
                    int i6114 = i6110 + (-1976802312) + (((~(4970065 | i6113)) | 732683510) * (-366)) + (((~(i6113 | 736878327)) | 775248) * 366);
                    int i6115 = (i6114 << 13) ^ i6114;
                    int i6116 = i6115 ^ (i6115 >>> 17);
                    ((int[]) objArr6[3])[0] = i6116 ^ (i6116 << 5);
                } else {
                    int[] iArr7 = new int[i13];
                    int i6117 = i13 - 1;
                    iArr7[i6117] = 1;
                    Toast.makeText((Context) null, iArr7[((i13 * i6117) % 2) - 1], 1).show();
                    objArr6 = new Object[]{new int[]{i619}, new int[]{i710}, str211, new int[1]};
                    int i6118 = ((int[]) objArrC[3])[0];
                    int i6119 = ((int[]) objArrC[0])[0];
                    int i719 = ((int[]) objArrC[1])[0];
                    String str219 = (String) objArrC[2];
                    int i7110 = (int) Runtime.getRuntime().totalMemory();
                    int i7111 = ~i7110;
                    int i7112 = i6118 + ((((~(i7111 | 484046132)) | ((~((-243667313) | i7111)) | 33947712)) * (-397)) - 805737360) + ((i7110 | 308274244) * 397);
                    int i7113 = (i7112 << 13) ^ i7112;
                    int i7114 = i7113 ^ (i7113 >>> 17);
                    ((int[]) objArr6[3])[0] = i7114 ^ (i7114 << 5);
                }
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE8 == null) {
                    int i7115 = 1106 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int maximumFlingVelocity3 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18;
                    char fadingEdgeLength6 = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 3186);
                    byte b1110 = (byte) 0;
                    Object[] objArr2114 = new Object[1];
                    y((byte) 6, b1110, b1110, objArr2114);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i7115, maximumFlingVelocity3, fadingEdgeLength6, -320442717, false, (String) objArr2114[0], null);
                }
                j3 = ((Field) objE8).getLong(null);
                if (j3 != -1) {
                    Object[] objArr2115 = new Object[1];
                    v((byte) (ViewConfiguration.getTouchSlop() >> 8), 41767197 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1329744844 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (-116) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr2115);
                    Class<?> cls14 = Class.forName(((String) objArr2115[0]).intern());
                    byte[] bArr7 = $$d;
                    Object[] objArr3111 = new Object[1];
                    z((byte) 88, bArr7[5], bArr7[80], objArr3111);
                    Object[] objArr3112 = (Object[]) cls14.getMethod((String) objArr3111[0], cls, cls).invoke(null, r7, -715941168);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE9 == null) {
                        int iLastIndexOf14 = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int offsetBefore6 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                        char longPressTimeout4 = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 3186);
                        byte b1111 = (byte) 0;
                        byte b1112 = b1111;
                        Object[] objArr3113 = new Object[1];
                        y(b1111, b1112, b1112, objArr3113);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf14, offsetBefore6, longPressTimeout4, -323822119, false, (String) objArr3113[0], null);
                    }
                    ((Field) objE9).set(null, objArr3112);
                    Long lValueOf14 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE10 == null) {
                        int maximumDrawingCacheSize4 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int i7116 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17;
                        char touchSlop4 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
                        byte b1113 = (byte) 0;
                        Object[] objArr3114 = new Object[1];
                        y((byte) 6, b1113, b1113, objArr3114);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize4, i7116, touchSlop4, -320442717, false, (String) objArr3114[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf14);
                    objArr7 = objArr3112;
                } else {
                    Object[] objArr2116 = new Object[1];
                    v((byte) (ViewConfiguration.getTouchSlop() >> 8), 41767197 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1329744844 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (-116) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr2116);
                    Class<?> cls15 = Class.forName(((String) objArr2116[0]).intern());
                    byte[] bArr8 = $$d;
                    Object[] objArr3115 = new Object[1];
                    z((byte) 88, bArr8[5], bArr8[80], objArr3115);
                    Object[] objArr3116 = (Object[]) cls15.getMethod((String) objArr3115[0], cls, cls).invoke(null, r7, -715941168);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE9 == null) {
                        int iLastIndexOf15 = 1104 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        int offsetBefore7 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18;
                        char longPressTimeout5 = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 3186);
                        byte b1114 = (byte) 0;
                        byte b1115 = b1114;
                        Object[] objArr3117 = new Object[1];
                        y(b1114, b1115, b1115, objArr3117);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf15, offsetBefore7, longPressTimeout5, -323822119, false, (String) objArr3117[0], null);
                    }
                    ((Field) objE9).set(null, objArr3116);
                    Long lValueOf15 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE10 == null) {
                        int maximumDrawingCacheSize5 = 1105 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int i7117 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 17;
                        char touchSlop5 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 3186);
                        byte b1116 = (byte) 0;
                        Object[] objArr3118 = new Object[1];
                        y((byte) 6, b1116, b1116, objArr3118);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize5, i7117, touchSlop5, -320442717, false, (String) objArr3118[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf15);
                    objArr7 = objArr3116;
                }
                i14 = ((int[]) objArr7[1])[0];
                i15 = ((int[]) objArr7[0])[0];
                if (i15 != i14) {
                    new ArrayList().add((String) objArr7[2]);
                    throw new RuntimeException(String.valueOf(i15));
                }
                objArr8 = new Object[]{new int[]{i811}, new int[]{i812}, str212, new int[1]};
                int i814 = ((int[]) objArr7[3])[0];
                int i815 = ((int[]) objArr7[0])[0];
                int i816 = ((int[]) objArr7[1])[0];
                String str2110 = (String) objArr7[2];
                int startElapsedRealtime5 = (int) Process.getStartElapsedRealtime();
                int i817 = 1165417060 + (((~((-1018767966) | startElapsedRealtime5)) | 748685381 | (~(291054520 | startElapsedRealtime5))) * (-880));
                int i915 = (~((-1018767966) | (~startElapsedRealtime5))) | (-291054521);
                int i916 = ~(startElapsedRealtime5 | 1018767965);
                int i917 = i814 + i817 + ((i915 | i916) * (-880)) + (i916 * 880);
                int i918 = (i917 << 13) ^ i917;
                int i919 = i918 ^ (i918 >>> 17);
                ((int[]) objArr8[3])[0] = i919 ^ (i919 << 5);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                if (objE11 == null) {
                    int iMakeMeasureSpec3 = 1105 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int minimumFlingVelocity6 = 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    char maxKeyCode4 = (char) (3186 - (KeyEvent.getMaxKeyCode() >> 16));
                    byte b219 = (byte) 0;
                    Object[] objArr3119 = new Object[1];
                    y((byte) ($$a[1] - 1), b219, b219, objArr3119);
                    objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec3, minimumFlingVelocity6, maxKeyCode4, -334464736, false, (String) objArr3119[0], null);
                }
                j4 = ((Field) objE11).getLong(null);
                if (j4 != -1) {
                    Object[] objArr31110 = new Object[1];
                    v((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 41767194 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1329744817, (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-117) - (KeyEvent.getMaxKeyCode() >> 16), objArr31110);
                    Class<?> cls16 = Class.forName(((String) objArr31110[0]).intern());
                    Object[] objArr324 = new Object[1];
                    w(null, 127 - (Process.myTid() >> 22), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr324);
                    applicationContext2 = (Context) cls16.getMethod(((String) objArr324[0]).intern(), null).invoke(null, null);
                    if (applicationContext2 != null) {
                        if (applicationContext2 instanceof ContextWrapper) {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        } else {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        }
                    }
                    Object[] objArr325 = {applicationContext2, 0, -19925982};
                    byte[] bArr9 = $$d;
                    byte b2110 = (byte) (-bArr9[22]);
                    context = applicationContext2;
                    Object[] objArr4110 = new Object[1];
                    z((byte) 88, b2110, (byte) (b2110 | 41), objArr4110);
                    Class<?> cls17 = Class.forName((String) objArr4110[0]);
                    byte b2111 = (byte) 45;
                    Object[] objArr4111 = new Object[1];
                    z(b2111, (byte) (b2111 & 22), bArr9[80], objArr4111);
                    String str2111 = (String) objArr4111[0];
                    Object[] objArr4112 = new Object[1];
                    A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr4112);
                    objArr9 = (Object[]) cls17.getMethod(str2111, Class.forName((String) objArr4112[0]), cls, cls).invoke(null, objArr325);
                    if (context != null) {
                        objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE12 == null) {
                            int iMyTid7 = 1105 - (Process.myTid() >> 22);
                            int iLastIndexOf16 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                            char c12 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3186);
                            byte length11 = (byte) $$a.length;
                            byte b2112 = (byte) (length11 - 4);
                            Object[] objArr4113 = new Object[1];
                            y(length11, b2112, b2112, objArr4113);
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid7, iLastIndexOf16, c12, -319111259, false, (String) objArr4113[0], null);
                        }
                        ((Field) objE12).set(null, objArr9);
                        Long lValueOf16 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE13 == null) {
                            int defaultSize4 = 1105 - View.getDefaultSize(0, 0);
                            int tapTimeout4 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                            char gidForName7 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b2113 = (byte) 0;
                            Object[] objArr4114 = new Object[1];
                            y((byte) ($$a[1] - 1), b2113, b2113, objArr4114);
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize4, tapTimeout4, gidForName7, -334464736, false, (String) objArr4114[0], null);
                        }
                        ((Field) objE13).set(null, lValueOf16);
                    }
                } else {
                    Object[] objArr31111 = new Object[1];
                    v((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), 41767194 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1329744817, (short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (-117) - (KeyEvent.getMaxKeyCode() >> 16), objArr31111);
                    Class<?> cls18 = Class.forName(((String) objArr31111[0]).intern());
                    Object[] objArr326 = new Object[1];
                    w(null, 127 - (Process.myTid() >> 22), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr326);
                    applicationContext2 = (Context) cls18.getMethod(((String) objArr326[0]).intern(), null).invoke(null, null);
                    if (applicationContext2 != null) {
                        if (applicationContext2 instanceof ContextWrapper) {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        } else {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        }
                    }
                    Object[] objArr327 = {applicationContext2, 0, -19925982};
                    byte[] bArr10 = $$d;
                    byte b2114 = (byte) (-bArr10[22]);
                    context = applicationContext2;
                    Object[] objArr4115 = new Object[1];
                    z((byte) 88, b2114, (byte) (b2114 | 41), objArr4115);
                    Class<?> cls19 = Class.forName((String) objArr4115[0]);
                    byte b2115 = (byte) 45;
                    Object[] objArr4116 = new Object[1];
                    z(b2115, (byte) (b2115 & 22), bArr10[80], objArr4116);
                    String str2112 = (String) objArr4116[0];
                    Object[] objArr4117 = new Object[1];
                    A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 22 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr4117);
                    objArr9 = (Object[]) cls19.getMethod(str2112, Class.forName((String) objArr4117[0]), cls, cls).invoke(null, objArr327);
                    if (context != null) {
                        objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                        if (objE12 == null) {
                            int iMyTid8 = 1105 - (Process.myTid() >> 22);
                            int iLastIndexOf17 = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19;
                            char c13 = (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3186);
                            byte length12 = (byte) $$a.length;
                            byte b2116 = (byte) (length12 - 4);
                            Object[] objArr4118 = new Object[1];
                            y(length12, b2116, b2116, objArr4118);
                            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid8, iLastIndexOf17, c13, -319111259, false, (String) objArr4118[0], null);
                        }
                        ((Field) objE12).set(null, objArr9);
                        Long lValueOf17 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                        if (objE13 == null) {
                            int defaultSize5 = 1105 - View.getDefaultSize(0, 0);
                            int tapTimeout5 = 18 - (ViewConfiguration.getTapTimeout() >> 16);
                            char gidForName8 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b2117 = (byte) 0;
                            Object[] objArr4119 = new Object[1];
                            y((byte) ($$a[1] - 1), b2117, b2117, objArr4119);
                            objE13 = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize5, tapTimeout5, gidForName8, -334464736, false, (String) objArr4119[0], null);
                        }
                        ((Field) objE13).set(null, lValueOf17);
                    }
                }
                i16 = ((int[]) objArr9[1])[0];
                i17 = ((int[]) objArr9[0])[0];
                if (i17 != i16) {
                    throw new RuntimeException(String.valueOf(i17));
                }
                Object[] objArr422 = {new int[]{i1011}, new int[]{i1012}, str215, new int[1]};
                int i1019 = ((int[]) objArr9[3])[0];
                int i10110 = ((int[]) objArr9[0])[0];
                int i10111 = ((int[]) objArr9[1])[0];
                String str2113 = (String) objArr9[2];
                int startElapsedRealtime6 = (int) Process.getStartElapsedRealtime();
                int i10112 = ~startElapsedRealtime6;
                int i10113 = i1019 + 1744040996 + (((~((-1009711561) | i10112)) | (-281998116)) * (-602)) + (((~(startElapsedRealtime6 | (-1009711561))) | 740296904 | (~((-12583460) | i10112))) * (-301)) + ((~(i10112 | (-281998116))) * 301);
                int i10114 = (i10113 << 13) ^ i10113;
                int i10115 = i10114 ^ (i10114 >>> 17);
                Object obj5 = objArr422[3];
                ((int[]) obj5)[0] = i10115 ^ (i10115 << 5);
                this.c = hVar;
                this.d = dVar;
                this.e = secureElementListener;
                this.a = function1;
                int i10116 = ((int[]) objArr6[3])[0];
                int i10117 = i10116 * i10116;
                int i11110 = -(695395293 * i10116);
                int i11111 = (((i10117 ^ i11110) + ((i10117 & i11110) << 1)) - (~(-(i10116 * 1322951635)))) - 1;
                int i11112 = (i11111 ^ (-101530048)) + (((-101530048) & i11111) << 1);
                int i11113 = i11112 >> 29;
                int i11114 = ((i11113 ^ (-15)) + ((i11113 & (-15)) << 1)) / 8;
                int i11115 = (i11112 - (~((i11114 ^ 1) + ((i11114 & 1) << 1)))) - 1;
                int i11116 = i11112 >> 15;
                int i11117 = ((i11116 ^ (-262143)) + ((i11116 & (-262143)) << 1)) / 131072;
                int i11118 = -(i11115 ^ (((i11117 | 1) << 1) - (i11117 ^ 1)));
                int i11119 = ((i11118 | 4) << 1) - (i11118 ^ 4);
                int i12110 = i11119 >> 15;
                int i12111 = (((i12110 | (-262143)) << 1) - (i12110 ^ (-262143))) / 131072;
                int i12112 = 4306956 / (((-((((i12111 | 1) << 1) - (i12111 ^ 1)) + 1)) & i11119) * 1137);
                int i12113 = ((int[]) obj5)[0];
                int i12114 = ((i12113 * i12113) - (~(-(413018661 * i12113)))) - 1;
                int i12115 = -(i12113 * (-2039727927));
                int i12116 = (i12114 & i12115) + (i12115 | i12114);
                int i12117 = (i12116 ^ (-516635311)) + (((-516635311) & i12116) << 1);
                int i12118 = i12117 >> 26;
                int i12119 = ((i12118 & SignalFilter.MIN_RSSI) + (i12118 | SignalFilter.MIN_RSSI)) / 64;
                int i13110 = (i12117 - (~((i12119 & 1) + (i12119 | 1)))) - 1;
                int i13111 = i12117 >> 15;
                int i13112 = (((i13111 | (-262143)) << 1) - (i13111 ^ (-262143))) / 131072;
                int i13113 = -(i13110 ^ ((i13112 & 1) + (i13112 | 1)));
                int i13114 = ((i13113 | 8) << 1) - (i13113 ^ 8);
                int i13115 = i13114 >> 16;
                int i13116 = ((((-131071) | i13115) << 1) - (i13115 ^ (-131071))) / 65536;
                int i13117 = (i13116 & 1) + (i13116 | 1);
                int i13118 = (-13417096) / (((-((i13117 ^ 1) + ((i13117 & 1) << 1))) & i13114) * 1771);
                Object[] objArr423 = {b.class};
                Object objE111 = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
                this.b = (Log4KeysLogger) ((Method) (objE111 == null ? com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getLongPressTimeout() >> 16) + 704, 41 - ImageFormat.getBitsPerPixel(0), (char) (4769 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1006623861, false, "b", new Class[]{Class.class}) : objE111)).invoke(null, objArr423);
                dVar.g();
                int i13119 = ((int[]) objArr3[9])[0];
                int i14110 = i13119 * i13119;
                int i14111 = -(1655379262 * i13119);
                int i14112 = (i14110 ^ i14111) + ((i14110 & i14111) << 1);
                int i14113 = -(i13119 * (-59354238));
                int i14114 = (((i14112 | i14113) << 1) - (i14113 ^ i14112)) - 1424546816;
                int i14115 = i14114 >> 21;
                int i14116 = ((i14115 ^ (-4095)) + ((i14115 & (-4095)) << 1)) / RecyclerView.n.FLAG_MOVED;
                int i14117 = ((i14116 | 1) << 1) - (i14116 ^ 1);
                int i14118 = ((i14114 | i14117) << 1) - (i14117 ^ i14114);
                int i14119 = ((i14114 >> 17) - 65535) / 32768;
                int i15110 = (-(i14118 ^ ((i14119 & 1) + (i14119 | 1)))) + 3;
                int i15111 = 3293703 / ((i15110 & (-((((i15110 >> 15) - 262143) / 131072) + 2))) * 1099);
                int i15112 = ((int[]) objArr5[2])[0];
                int i15113 = i15112 * i15112;
                int i15114 = -(1697424749 * i15112);
                int i15115 = (((i15113 & i15114) + (i15113 | i15114)) - (~(-(i15112 * (-2108975937))))) - 1;
                int i15116 = ((i15115 | 2141060580) << 1) - (2141060580 ^ i15115);
                int i15117 = i15116 >> 15;
                int i15118 = ((i15117 & (-262143)) + (i15117 | (-262143))) / 131072;
                int i15119 = (i15118 & 1) + (i15118 | 1);
                int i16110 = (i15116 & i15119) + (i15119 | i15116);
                int i16111 = i15116 >> 24;
                int i16112 = (-(i16110 ^ ((((i16111 ^ (-511)) + ((i16111 & (-511)) << 1)) / MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) + 1))) + 6;
                int i16113 = i16112 >> 20;
                int i16114 = ((i16113 & (-8191)) + (i16113 | (-8191))) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                int i16115 = (i16114 & 1) + (i16114 | 1);
                int i16116 = i15111 + (9969120 / ((i16112 & (-((i16115 ^ 1) + ((i16115 & 1) << 1)))) * 1720));
                int i16117 = ((int[]) objArr8[3])[0];
                int i16118 = i16117 * i16117;
                int i16119 = -(690058366 * i16117);
                int i17110 = (((i16118 ^ i16119) + ((i16118 & i16119) << 1)) - (~(-(i16117 * 294742082)))) - 1;
                int i17111 = (i17110 & (-1370053632)) + ((-1370053632) | i17110);
                int i17112 = i17111 >> 18;
                int i17113 = ((i17112 & (-32767)) + (i17112 | (-32767))) / 16384;
                int i17114 = ((i17113 | 1) << 1) - (i17113 ^ 1);
                int i17115 = (i17111 ^ i17114) + ((i17114 & i17111) << 1);
                int i17116 = i17111 >> 23;
                int i17117 = -(i17115 ^ ((((i17116 ^ (-1023)) + ((i17116 & (-1023)) << 1)) / 512) + 1));
                int i17118 = (i17117 & 6) + (i17117 | 6);
                int i17119 = i17118 >> 25;
                int i1810 = ((i17119 ^ (-255)) + ((i17119 & (-255)) << 1)) / 128;
                int i1811 = (i1810 ^ 1) + ((i1810 & 1) << 1);
                this.i = i16116 + ((-3228816) / (((-((i1811 & 1) + (i1811 | 1))) & i17118) * 274));
                this.g = hVar.e(nVar);
                return;
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
            Object[] objArr52 = new Object[3];
            objArr52[i2] = 1897158541;
            objArr52[1] = r7;
            objArr52[i] = r7;
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
            if (objE22 == null) {
                int i190 = i;
                int offsetBefore8 = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i190) + 1217;
                int i191 = (ExpandableListView.getPackedPositionForChild(i190, i190) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i190, i190) == 0L ? 0 : -1)) + 20;
                char keyRepeatTimeout2 = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                byte b36 = (byte) 0;
                Object[] objArr53 = new Object[1];
                y((byte) ($$a[1] - 1), b36, b36, objArr53);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore8, i191, keyRepeatTimeout2, -1463968880, false, (String) objArr53[0], new Class[]{cls, cls, cls});
            }
            objArr = (Object[]) ((Method) objE22).invoke(null, objArr52);
            Object objE23 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE23 == null) {
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 1217;
                int i192 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                char scrollDefaultDelay4 = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                byte length13 = (byte) $$a.length;
                byte b37 = (byte) (length13 - 4);
                Object[] objArr54 = new Object[1];
                y(length13, b37, b37, objArr54);
                objE23 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, i192, scrollDefaultDelay4, 1662870441, false, (String) objArr54[0], null);
            }
            ((Field) objE23).set(null, objArr);
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 == null) {
                throw th3;
            }
            throw cause2;
        }
        strIntern = strIntern;
    }

    private static void A(int[] iArr, int i, Object[] objArr) throws Throwable {
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = p;
        int i3 = 451735595;
        Class cls = Integer.TYPE;
        int i4 = 16;
        int i5 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        byte b = (byte) i2;
                        byte b2 = (byte) (b - 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i5) + 2217, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 20, (char) (Process.myPid() >> 22), -1131886286, false, $$g(b, b2, b2), new Class[]{cls});
                    }
                    iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i10++;
                    i3 = i3;
                    i4 = i4;
                    i2 = 2;
                    i5 = 0;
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
        int i11 = i3;
        int i12 = i4;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = p;
        float f = 0.0f;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
                if (objE2 == null) {
                    byte b3 = (byte) 2;
                    byte b4 = (byte) (b3 - 2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)) + 2216, 20 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) (Process.myTid() >> 22), -1131886286, false, $$g(b3, b4, b4), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i13++;
                f = f;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        float f2 = f;
        char c = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i14 = nVar.d;
            if (i14 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i15 = iArr[i14];
            char c2 = (char) (i15 >> 16);
            cArr3[c] = c2;
            char c3 = (char) i15;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i14 + 1] >> 16);
            cArr3[2] = c4;
            char c5 = (char) iArr[i14 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            com.e.b.n.a(iArr4);
            int i16 = 0;
            while (i16 < i12) {
                int i17 = nVar.e ^ iArr4[i16];
                nVar.e = i17;
                Object[] objArr4 = {nVar, Integer.valueOf(com.e.b.n.d(i17)), nVar, nVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1)) + 18, (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1), -1545368315, false, $$g(b5, b10, b10), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i16++;
                i12 = 16;
            }
            int i18 = nVar.e;
            int i19 = nVar.b;
            nVar.e = i19;
            nVar.b = i18;
            i12 = 16;
            int i20 = i18 ^ iArr4[16];
            nVar.b = i20;
            int i21 = i19 ^ iArr4[17];
            nVar.e = i21;
            cArr3[0] = (char) (i21 >>> 16);
            cArr3[1] = (char) i21;
            cArr3[2] = (char) (i20 >>> 16);
            cArr3[3] = (char) i20;
            com.e.b.n.a(iArr4);
            int i22 = nVar.d;
            cArr2[i22 * 2] = cArr3[0];
            cArr2[(i22 * 2) + 1] = cArr3[1];
            cArr2[(i22 * 2) + 2] = cArr3[2];
            cArr2[(i22 * 2) + 3] = cArr3[3];
            Object[] objArr5 = {nVar, nVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b11 = (byte) 1;
                byte b12 = (byte) (b11 - 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1198, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 18, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -898472669, false, $$g(b11, b12, b12), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            c = 0;
        }
    }

    public static /* synthetic */ Object a(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i;
        int i12 = ~i3;
        int i13 = (~i4) | i12;
        int i14 = ~(i4 | i12);
        int i15 = i3 + i + i10 + ((-714989572) * i5) + (1142003473 * i2);
        int i16 = i15 * i15;
        int i17 = (((-190873766) * i3) - 1983905792) + (1136689320 * i) + (i11 * (-1483702105)) + (1483702105 * i13) + ((-1483702105) * i14) + ((-1674575872) * i10) + ((-1891631104) * i5) + ((-1355808768) * i2) + ((-1882259456) * i16);
        int i18 = (i3 * (-1158907614)) + 1427560840 + (i * (-1158905656)) + (i11 * 979) + (i13 * (-979)) + (i14 * 979) + (i10 * (-1158906635)) + (i5 * 1387703340) + (i2 * 1202573125) + (i16 * (-451215360));
        return i17 + ((i18 * i18) * (-310837248)) != 1 ? a(objArr) : b(objArr);
    }

    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        boolean z = false;
        b bVar = (b) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        o oVar = (o) a(new Object[]{bVar}, 255960275, (int) Process.getElapsedCpuTime(), -255960275, (int) SystemClock.uptimeMillis(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        byte[] bArrE = bVar.c.e(bVar.g, bArr);
        o oVar2 = (o) a(new Object[]{bVar}, 255960275, (int) Process.getElapsedCpuTime(), -255960275, (int) SystemClock.uptimeMillis(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority());
        if (oVar == o.e) {
            int i = u + 103;
            x = i % 128;
            if (i % 2 != 0) {
                o oVar3 = o.e;
                throw null;
            }
            if (oVar2 == o.d) {
                ue.a aVar = bVar.j;
                if (aVar != null) {
                    h hVar = bVar.c;
                    com.assaabloy.seos.c.j jVar = bVar.g;
                    Intrinsics.checkNotNullExpressionValue(jVar, ResidentOffersDataFactory.EMPTY_STRING);
                    j jVar2 = new j(hVar, jVar, aVar);
                    Function1<com.assaabloy.mobilekeys.api.securesession.c, Unit> function1 = bVar.a;
                    Intrinsics.checkNotNullParameter(jVar2, ResidentOffersDataFactory.EMPTY_STRING);
                    new com.assaabloy.mobilekeys.api.internal.k.a();
                    function1.invoke(new com.assaabloy.mobilekeys.api.securesession.c(com.assaabloy.mobilekeys.api.securesession.a.SECURE_SESSION_OPENED, jVar2));
                    bVar.h = jVar2;
                } else {
                    u = (x + 109) % 128;
                }
            }
        }
        if (oVar2 != o.b) {
            u = (x + 45) % 128;
            z = true;
        }
        bVar.i = z;
        Intrinsics.checkNotNullExpressionValue(bArrE, ResidentOffersDataFactory.EMPTY_STRING);
        return bArrE;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(android.content.Context r29, int r30, int r31, int r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.b.c(android.content.Context, int, int, int):java.lang.Object[]");
    }

    static void e() {
        p = new int[]{326738861, -1091462600, -114020537, -1798298141, 298813358, -170912627, 707503589, -1725642421, 1301054183, -1579420953, 1007779370, 252114746, 1021035184, 1558233758, -58391002, -1876240267, -1377491587, -1789418409};
    }

    static void init$0() {
        $$a = new byte[]{46, 8, 38, 105};
        $$b = 107;
    }

    static void init$1() {
        $$d = new byte[]{107, 8, -89, -111, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 59, -49, 57, -47, 58, -48, 59, -59, 70, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 56, 18, -8, 16, 18, 0, -6, -1, SeosApduFactory.INS_CORE_ADMINISTRATION, SeosApduFactory.INS_RESPONSE, 58, -48, 59, -49, 56, -56, 69, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 68, -58, 60};
        $$e = 143;
    }

    static void init$2() {
        $$c = new byte[]{53, 95, -118, -67};
        $$f = 44;
    }

    private static void v(byte b, int i, int i2, short s2, int i3, Object[] objArr) throws Throwable {
        int i4;
        int i5;
        long j;
        long j2;
        int i10;
        int i11;
        byte b2;
        long j3;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i12 = 2;
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(n)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) View.resolveSizeAndState(0, 0, 0), -1683136635, false, $$g((byte) 34, b3, b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                int i15 = ($11 + 103) % 128;
                $10 = i15;
                $11 = (i15 + 83) % 128;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                int i16 = $10 + 55;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    throw null;
                }
                byte[] bArr = l;
                if (bArr != null) {
                    int length = bArr.length;
                    j = 0;
                    byte[] bArr2 = new byte[length];
                    int i17 = 0;
                    while (i17 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i17])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b4 = (byte) i14;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - (ViewConfiguration.getJumpTapTimeout() >> 16), View.resolveSize(i14, i14) + 19, (char) (View.MeasureSpec.getMode(i14) + 40574), 174696306, false, $$g((byte) 35, b4, b4), new Class[]{cls});
                        }
                        bArr2[i17] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i17++;
                        i13 = i13;
                        i12 = i12;
                        i14 = i14;
                    }
                    bArr = bArr2;
                } else {
                    j = 0;
                }
                int i18 = i12;
                i5 = i13;
                int i19 = i14;
                j2 = -4629929882874451924L;
                if (bArr != null) {
                    int i20 = $11 + 15;
                    $10 = i20 % 128;
                    if (i20 % 2 != 0) {
                        byte[] bArr3 = l;
                        Object[] objArr4 = new Object[i18];
                        objArr4[i5] = Integer.valueOf(k);
                        objArr4[i19] = Integer.valueOf(i2);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b5 = (byte) i19;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(j) + 1142, 19 - View.getDefaultSize(i19, i19), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1683136635, false, $$g((byte) 34, b5, b5), new Class[]{cls, cls});
                        }
                        b2 = (byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) & (-4629929882874451924L));
                        j3 = ((long) n) & (-4629929882874451924L);
                    } else {
                        byte[] bArr4 = l;
                        Object[] objArr5 = new Object[2];
                        objArr5[i5] = Integer.valueOf(k);
                        objArr5[0] = Integer.valueOf(i2);
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(r3);
                        if (objE4 == null) {
                            byte b10 = (byte) 0;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 1142, (-16777197) - Color.rgb(0, 0, 0), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), -1683136635, false, $$g((byte) 34, b10, b10), new Class[]{cls, cls});
                        }
                        b2 = (byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ (-4629929882874451924L));
                        j3 = ((long) n) ^ (-4629929882874451924L);
                    }
                    iIntValue = (byte) (b2 + ((int) j3));
                } else {
                    iIntValue = (short) (((short) (((long) m[i2 + ((int) (((long) k) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) n) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                j = 0;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i2 + iIntValue) - 2) + ((int) (((long) k) ^ j2)) + i4;
                int i21 = o;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i21);
                objArr6[i5] = Integer.valueOf(i);
                objArr6[0] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b11 = (byte) 0;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - ((Process.getThreadPriority(0) + 20) >> 6), (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 19, (char) (9700 - View.combineMeasuredStates(0, 0)), 936435359, false, $$g((byte) ($$f & 240), b11, b11), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = l;
                if (bArr5 != null) {
                    int length2 = bArr5.length;
                    byte[] bArr6 = new byte[length2];
                    for (int i22 = 0; i22 < length2; i22++) {
                        $11 = ($10 + 97) % 128;
                        bArr6[i22] = (byte) (((long) bArr5[i22]) ^ j2);
                    }
                    bArr5 = bArr6;
                }
                if (bArr5 != null) {
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    int i23 = $11 + 27;
                    $10 = i23 % 128;
                    if (i23 % 2 != 0) {
                        throw null;
                    }
                    if (i11 != 0) {
                        byte[] bArr7 = l;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i24]) ^ j2)) + s2)) ^ b));
                    } else {
                        short[] sArr = m;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s2)) ^ b));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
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

    private static void w(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        boolean z = true;
        $11 = ($10 + 1) % 128;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 87) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 101) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        i iVar = new i();
        char[] cArr2 = r;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i2 = 0;
            while (i2 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i2])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - Color.alpha(0), ((Process.getThreadPriority(0) + 20) >> 6) + 46, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i2++;
                    z = z;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        boolean z2 = z;
        Object[] objArr3 = {Integer.valueOf(s)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 1678, MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 21, (char) (8385 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 716742762, false, $$g((byte) 37, b, b), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (q) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i3 = iVar.a;
                int i4 = iVar.d;
                if (i3 >= i4) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i3] = (char) (cArr2[bArr[(i4 - 1) - i3] + i] - iIntValue);
                Object[] objArr4 = new Object[2];
                objArr4[z2 ? 1 : 0] = iVar;
                objArr4[0] = iVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 45 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (KeyEvent.normalizeMetaState(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (t) {
            int length3 = cArr.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i5] = (char) (cArr2[cArr[(i10 - 1) - i5] - i] - iIntValue);
                Object[] objArr5 = new Object[2];
                objArr5[z2 ? 1 : 0] = iVar;
                objArr5[0] = iVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 235, 46 - (Process.myTid() >> 22), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i11] = (char) (cArr2[iArr[(i12 - 1) - i11] - i] - iIntValue);
                    iVar.a = i11 + 1;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void y(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.e.b.$$a
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r1 = 1 - r8
            int r6 = 105 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            r3 = -1
            if (r0 != 0) goto L17
            r6 = r7
            r4 = r8
            goto L2b
        L17:
            r5 = r7
            r7 = r6
            r6 = r5
        L1a:
            int r3 = r3 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L29:
            r4 = r0[r6]
        L2b:
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.b.y(short, byte, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x001f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void z(byte r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 97
            int r0 = r8 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.l.e.b.$$d
            int r6 = 91 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L11
            r7 = r6
            r4 = r8
            r3 = r2
            goto L28
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L1f
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L1f:
            int r6 = r6 + 1
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r5
        L28:
            int r6 = r6 + r4
            int r6 = r6 + (-5)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.e.b.z(byte, int, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:80:0x0954  */
    /* JADX WARN: Code duplicated, block: B:82:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:84:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:91:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:97:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:99:0x0a81  */
    /* JADX WARN: Type inference failed for: r5v76, types: [boolean, int] */
    @Override // com.assaabloy.mobilekeys.api.session.SessionBase, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        int i;
        int i2;
        Object[] objArr;
        char c;
        Object[] objArr2;
        Object[] objArr3;
        Context applicationContext;
        Object[] objArr4;
        Object objE;
        Object objE2;
        int i3;
        int i4;
        Object[] objArr5;
        Object[] objArr6;
        Object[] objArr7 = new Object[1];
        v((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), Drawable.resolveOpacity(0, 0) + 41767194, 1329744796 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (short) KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), AndroidCharacter.getMirror('0') - 165, objArr7);
        String strIntern = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        w(null, KeyEvent.getDeadChar(0, 0) + SignalFilter.MAX_RSSI, null, "\u0081\u008a\u0089\u0088\u0082\u0083\u0081\u0087\u0086\u0081\u0085\u0084\u0083\u0082\u0081", objArr8);
        String strIntern2 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        w(null, 127 - Color.argb(0, 0, 0, 0), null, "\u008a\u0081\u0088\u0085\u0096\u0095\u0093\u0094\u008e\u0083\u0082\u0093\u0083\u0092\u0083\u0091", objArr9);
        String strIntern3 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        w(null, AndroidCharacter.getMirror('0') + 'O', null, "\u0081\u0086\u0090\u0099\u0098\u0085\u0083\u0097\u0096\u0088\u0089\u0088\u008e\u0081\u0086\u0089", objArr10);
        String strIntern4 = ((String) objArr10[0]).intern();
        m mVarC = this.c.c(this.g);
        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
        if (objE3 == null) {
            int iIndexOf = 1217 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0));
            byte b = (byte) 0;
            i = 0;
            Object[] objArr11 = new Object[1];
            y($$a[1], b, b, objArr11);
            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iNormalizeMetaState, cLastIndexOf, 1663354293, false, (String) objArr11[0], null);
        } else {
            i = 0;
        }
        long j = ((Field) objE3).getLong(null);
        Class cls = Integer.TYPE;
        if (j == -1 || j + 1973 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            i2 = 2;
            try {
                Object[] objArr12 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, -1842465852};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE4 == null) {
                    int i5 = (SystemClock.elapsedRealtime() > r13 ? 1 : (SystemClock.elapsedRealtime() == r13 ? 0 : -1)) + 1216;
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(r13) + 20;
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b2 = (byte) 0;
                    Object[] objArr13 = new Object[1];
                    y((byte) ($$a[1] - 1), b2, b2, objArr13);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i5, packedPositionChild, edgeSlop, -1463968880, false, (String) objArr13[0], new Class[]{cls, cls, cls});
                }
                objArr = (Object[]) ((Method) objE4).invoke(null, objArr12);
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE5 == null) {
                    int iAxisFromString = 1216 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                    int iMyTid = 19 - (Process.myTid() >> 22);
                    char cBlue = (char) Color.blue(0);
                    byte length = (byte) $$a.length;
                    byte b3 = (byte) (length - 4);
                    Object[] objArr14 = new Object[1];
                    y(length, b3, b3, objArr14);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, iMyTid, cBlue, 1662870441, false, (String) objArr14[0], null);
                }
                ((Field) objE5).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                    if (objE6 == null) {
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 1217;
                        int i10 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        char gidForName = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b4 = (byte) 0;
                        Object[] objArr15 = new Object[1];
                        y($$a[1], b4, b4, objArr15);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, i10, gidForName, 1663354293, false, (String) objArr15[0], null);
                    }
                    ((Field) objE6).set(null, lValueOf);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        } else {
            x = (u + 67) % 128;
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
            if (objE7 == null) {
                int i11 = i;
                int iIndexOf2 = 1216 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i11);
                int iIndexOf3 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i11);
                byte length2 = (byte) $$a.length;
                i2 = 2;
                byte b5 = (byte) (length2 - 4);
                Object[] objArr16 = new Object[1];
                y(length2, b5, b5, objArr16);
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf2, iIndexOf3, offsetAfter, 1662870441, false, (String) objArr16[i], null);
            } else {
                i2 = 2;
            }
            Object[] objArr17 = (Object[]) ((Field) objE7).get(null);
            objArr = new Object[10];
            objArr[4] = new int[]{i};
            objArr[8] = new int[]{i};
            objArr[9] = new int[1];
            int i12 = ((int[]) objArr17[4])[0];
            int i13 = ((int[]) objArr17[8])[0];
            String str = (String) objArr17[5];
            String str2 = (String) objArr17[3];
            String str3 = (String) objArr17[7];
            String str4 = (String) objArr17[1];
            String str5 = (String) objArr17[0];
            String str6 = (String) objArr17[6];
            String str7 = (String) objArr17[i2];
            objArr[5] = str;
            objArr[3] = str2;
            objArr[7] = str3;
            objArr[1] = str4;
            objArr[0] = str5;
            objArr[6] = str6;
            objArr[i2] = str7;
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i14 = ~iUptimeMillis;
            int i15 = ((((-1826130078) + ((~(653923940 | i14)) * (-560))) + ((~(iUptimeMillis | (-285550619))) * (-560))) + (((~(334445086 | i14)) | 605029472) * 560)) - 1842465852;
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr[9])[0] = i17 ^ (i17 << 5);
            strIntern = strIntern;
        }
        int i18 = ((int[]) objArr[8])[0];
        int i19 = ((int[]) objArr[4])[0];
        if (i19 != i18) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) objArr[5]);
            arrayList.add((String) objArr[3]);
            arrayList.add((String) objArr[7]);
            arrayList.add((String) objArr[1]);
            arrayList.add((String) objArr[0]);
            arrayList.add((String) objArr[6]);
            arrayList.add((String) objArr[2]);
            throw new RuntimeException(String.valueOf(i19));
        }
        Object[] objArr18 = new Object[10];
        objArr18[4] = new int[]{i};
        objArr18[8] = new int[]{i};
        objArr18[9] = new int[1];
        int i20 = ((int[]) objArr[9])[0];
        int i21 = ((int[]) objArr[4])[0];
        int i22 = ((int[]) objArr[8])[0];
        String str8 = (String) objArr[5];
        String str9 = (String) objArr[3];
        String str10 = (String) objArr[7];
        String str11 = (String) objArr[1];
        String str12 = (String) objArr[0];
        String str13 = (String) objArr[6];
        String str14 = (String) objArr[i2];
        objArr18[5] = str8;
        objArr18[3] = str9;
        objArr18[7] = str10;
        objArr18[1] = str11;
        objArr18[0] = str12;
        objArr18[6] = str13;
        objArr18[i2] = str14;
        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
        int i23 = ~iUptimeMillis2;
        int i24 = i20 + (((~((-354232633) | iUptimeMillis2)) | (~((-634136395) | i23)) | (~(i23 | 354232632))) * 959) + 1383700297 + (((~(iUptimeMillis2 | 354232632)) | (~(i23 | (-354232633))) | (~((-634136395) | iUptimeMillis2))) * 959);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr18[9])[0] = i26 ^ (i26 << 5);
        this.d.j();
        Object objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
        if (objE8 == null) {
            int iAlpha = Color.alpha(0) + 1105;
            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 18;
            char mirror = (char) (3234 - AndroidCharacter.getMirror('0'));
            byte b10 = (byte) 0;
            Object[] objArr19 = new Object[1];
            y((byte) 6, b10, b10, objArr19);
            objE8 = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, keyRepeatTimeout, mirror, -320442717, false, (String) objArr19[0], null);
        }
        long j2 = ((Field) objE8).getLong(null);
        if (j2 == -1 || j2 + 2008 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            c = 'P';
            int iIntValue = ((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr20 = new Object[i2];
                objArr20[1] = 1272317918;
                objArr20[0] = Integer.valueOf(iIntValue);
                byte b11 = (byte) 45;
                byte[] bArr = $$d;
                Object[] objArr21 = new Object[1];
                z(b11, (byte) (-bArr[22]), b11, objArr21);
                Class<?> cls2 = Class.forName((String) objArr21[0]);
                Object[] objArr22 = new Object[1];
                z((byte) 88, bArr[5], bArr[80], objArr22);
                objArr2 = (Object[]) cls2.getMethod((String) objArr22[0], cls, cls).invoke(null, objArr20);
                Object objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE9 == null) {
                    int iResolveSize = 1105 - View.resolveSize(0, 0);
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 18;
                    char cMakeMeasureSpec = (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 3186);
                    byte b12 = (byte) 0;
                    byte b13 = b12;
                    Object[] objArr23 = new Object[1];
                    y(b12, b13, b13, objArr23);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, scrollBarFadeDuration, cMakeMeasureSpec, -323822119, false, (String) objArr23[0], null);
                }
                ((Field) objE9).set(null, objArr2);
                try {
                    Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                    if (objE10 == null) {
                        int iIndexOf4 = 1104 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int size = View.MeasureSpec.getSize(0) + 18;
                        char c2 = (char) (3187 - (SystemClock.uptimeMillis() > r13 ? 1 : (SystemClock.uptimeMillis() == r13 ? 0 : -1)));
                        byte b14 = (byte) 0;
                        Object[] objArr24 = new Object[1];
                        y((byte) 6, b14, b14, objArr24);
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf4, size, c2, -320442717, false, (String) objArr24[0], null);
                    }
                    ((Field) objE10).set(null, lValueOf2);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        } else {
            u = (x + 107) % 128;
            Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
            if (objE11 == null) {
                int offsetBefore = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 18;
                char capsMode = (char) (3186 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                byte b15 = (byte) 0;
                byte b16 = b15;
                c = 'P';
                Object[] objArr25 = new Object[1];
                y(b15, b16, b16, objArr25);
                objE11 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore, scrollBarSize, capsMode, -323822119, false, (String) objArr25[0], null);
            } else {
                c = 'P';
            }
            Object[] objArr26 = (Object[]) ((Field) objE11).get(null);
            objArr2 = new Object[4];
            objArr2[0] = new int[]{i};
            objArr2[1] = new int[]{i};
            objArr2[3] = new int[1];
            int i27 = ((int[]) objArr26[0])[0];
            int i28 = ((int[]) objArr26[1])[0];
            objArr2[i2] = (String) objArr26[i2];
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int i29 = (-38945280) + (((~((-96137463) | startUptimeMillis)) | (-631575983)) * (-964)) + (((~((~startUptimeMillis) | (-96137463))) | 1761360) * (-964)) + 1272317918;
            int i30 = (i29 << 13) ^ i29;
            int i31 = i30 ^ (i30 >>> 17);
            ((int[]) objArr2[3])[0] = i31 ^ (i31 << 5);
            objArr18 = objArr18;
        }
        int i32 = ((int[]) objArr2[1])[0];
        int i33 = ((int[]) objArr2[0])[0];
        if (i33 == i32) {
            u = (x + 5) % 128;
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i34 = ((int[]) objArr2[3])[0];
            int i35 = ((int[]) objArr2[0])[0];
            int i36 = ((int[]) objArr2[1])[0];
            String str15 = (String) objArr2[2];
            int iIdentityHashCode = System.identityHashCode(this);
            int i37 = 457601924 + (((~((-685515339) | iIdentityHashCode)) | 677118464 | (~(42198106 | iIdentityHashCode))) * (-754));
            int i38 = ~((-677118465) | iIdentityHashCode);
            int i39 = ~iIdentityHashCode;
            int i40 = i34 + i37 + ((i38 | (~(719316570 | i39))) * (-754)) + ((i39 | (-685515339)) * 754);
            int i41 = (i40 << 13) ^ i40;
            int i42 = i41 ^ (i41 >>> 17);
            ((int[]) objArr3[3])[0] = i42 ^ (i42 << 5);
        } else {
            new ArrayList().add((String) objArr2[2]);
            int[] iArr = new int[i33];
            int i43 = i33 - 1;
            iArr[i43] = 1;
            Toast.makeText((Context) null, iArr[((i33 * i43) % 2) - 1], 1).show();
            objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i44 = ((int[]) objArr2[3])[0];
            int i45 = ((int[]) objArr2[0])[0];
            int i46 = ((int[]) objArr2[1])[0];
            String str16 = (String) objArr2[2];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i47 = (-1689974652) + (((~(937726793 | iIdentityHashCode2)) | (-210013349)) * 672);
            int i48 = ~iIdentityHashCode2;
            int i49 = i44 + i47 + (((~(iIdentityHashCode2 | (-210013349))) | (~((-937726794) | i48))) * (-672)) + (((~(210013348 | i48)) | (-1071947758)) * 672);
            int i50 = (i49 << 13) ^ i49;
            int i51 = i50 ^ (i50 >>> 17);
            ((int[]) objArr3[3])[0] = i51 ^ (i51 << 5);
        }
        SeosSecureSession seosSecureSession = this.h;
        if (seosSecureSession != null) {
            Function1<com.assaabloy.mobilekeys.api.securesession.c, Unit> function1 = this.a;
            Intrinsics.checkNotNullParameter(seosSecureSession, ResidentOffersDataFactory.EMPTY_STRING);
            new com.assaabloy.mobilekeys.api.internal.k.a();
            function1.invoke(new com.assaabloy.mobilekeys.api.securesession.c(com.assaabloy.mobilekeys.api.securesession.a.SECURE_SESSION_CLOSED, seosSecureSession));
        }
        int i52 = ((int[]) objArr18[9])[0];
        int i53 = ((((i52 * i52) - (~(-(905099196 * i52)))) - 1) - (~(-(i52 * 1036030866)))) - 1639009552;
        int i54 = i53 >> 23;
        int i55 = (((i54 & (-1023)) + (i54 | (-1023))) / 512) + 1;
        int i56 = (i53 ^ i55) + ((i55 & i53) << 1);
        int i57 = i53 >> 27;
        int i58 = ((i57 ^ (-63)) + ((i57 & (-63)) << 1)) / 32;
        int i59 = -(i56 ^ (((i58 | 1) << 1) - (i58 ^ 1)));
        int i60 = (i59 ^ 5) + ((i59 & 5) << 1);
        int i61 = i60 >> 29;
        int i62 = (((i61 | (-15)) << 1) - (i61 ^ (-15))) / 8;
        int i63 = (i62 ^ 1) + ((i62 & 1) << 1);
        int i64 = 4048110 / (((-((i63 ^ 1) + ((i63 & 1) << 1))) & i60) * 1034);
        int i65 = ((int[]) objArr3[3])[0];
        int i66 = i65 * i65;
        int i67 = -(782669117 * i65);
        int i68 = (i66 ^ i67) + ((i66 & i67) << 1);
        int i69 = -(i65 * (-966119965));
        int i70 = (i68 ^ i69) + ((i69 & i68) << 1);
        int i71 = ((i70 | 237924608) << 1) - (237924608 ^ i70);
        int i72 = (i71 - (~((((i71 >> 28) - 31) / 16) + 1))) - 1;
        int i73 = i71 >> 26;
        int i74 = ((i73 & SignalFilter.MIN_RSSI) + (i73 | SignalFilter.MIN_RSSI)) / 64;
        int i75 = -(i72 ^ ((i74 & 1) + (i74 | 1)));
        int i76 = ((i75 | 8) << 1) - (i75 ^ 8);
        int i77 = (((i76 >> 17) - 65535) / 32768) + 1;
        this.i = i64 + ((-7410312) / (((-((i77 ^ 1) + ((i77 & 1) << 1))) & i76) * 1183));
        if (mVarC != null && mVarC.b) {
            this.e.onSecureElementChange();
            u = (x + 91) % 128;
        }
        Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
        if (objE12 == null) {
            int iIndexOf5 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 1105;
            int absoluteGravity = 18 - Gravity.getAbsoluteGravity(0, 0);
            char scrollBarSize2 = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
            byte b17 = (byte) 0;
            Object[] objArr27 = new Object[1];
            y($$a[1], b17, b17, objArr27);
            objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, absoluteGravity, scrollBarSize2, -335408735, false, (String) objArr27[0], null);
        }
        long j3 = ((Field) objE12).getLong(null);
        if (j3 != -1) {
            u = (x + 77) % 128;
            if (j3 + 2042 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                u = (x + 81) % 128;
                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE13 == null) {
                    int i78 = (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 1104;
                    int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 18;
                    char cResolveOpacity = (char) (Drawable.resolveOpacity(0, 0) + 3186);
                    byte b18 = (byte) 5;
                    byte b19 = (byte) (b18 - 5);
                    Object[] objArr28 = new Object[1];
                    y(b18, b19, b19, objArr28);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(i78, iResolveOpacity, cResolveOpacity, -319531486, false, (String) objArr28[0], null);
                }
                Object[] objArr29 = (Object[]) ((Field) objE13).get(null);
                objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                int i79 = ((int[]) objArr29[0])[0];
                int i80 = ((int[]) objArr29[1])[0];
                String str17 = (String) objArr29[2];
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int i81 = ~startElapsedRealtime;
                int i82 = 1547076118 + (((~((-152443994) | i81)) | (~(727711323 | startElapsedRealtime))) * (-831)) + ((~((-152441873) | startElapsedRealtime)) * (-1662)) + (((~(startElapsedRealtime | 152443993)) | (~(i81 | (-575269452))) | (~(575269451 | startElapsedRealtime))) * 831) + 234168249;
                int i83 = (i82 << 13) ^ i82;
                int i84 = i83 ^ (i83 >>> 17);
                ((int[]) objArr4[3])[0] = i84 ^ (i84 << 5);
            } else {
                Object[] objArr30 = new Object[1];
                v((byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 41767193, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1329744817, (short) (ViewConfiguration.getScrollBarSize() >> 8), ((Process.getThreadPriority(0) + 20) >> 6) - 117, objArr30);
                Class<?> cls3 = Class.forName(((String) objArr30[0]).intern());
                Object[] objArr31 = new Object[1];
                w(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr31);
                applicationContext = (Context) cls3.getMethod(((String) objArr31[0]).intern(), null).invoke(null, null);
                if (applicationContext != null) {
                    i3 = u + 33;
                    x = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    if ((applicationContext instanceof ContextWrapper) || ((ContextWrapper) applicationContext).getBaseContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                }
                Object[] objArr32 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 234168249};
                Object[] objArr33 = new Object[1];
                w(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), null, "\u008d\u0081\u0088\u0082\u0089\u009e\u0083\u0088\u0083\u009d\u0085\u0090\u0081\u0095\u0081\u009b\u0083\u0095\u0082\u0082\u008c\u009c\u0093\u0088\u0089\u008c\u008d\u009b\u0081\u0084\u0083\u008d\u0094\u0093\u0085\u0085\u0081\u008b\u008b\u0083\u0093\u0085\u0090\u0081\u0085\u0093\u0096\u0090\u0082\u009a\u0083\u0083\u0085\u0085\u0083\u0093\u008a\u0090\u008b", objArr33);
                Class<?> cls4 = Class.forName(((String) objArr33[0]).intern());
                byte b20 = $$d[c];
                byte b21 = b20;
                Object[] objArr34 = new Object[1];
                z(b20, b21, b21, objArr34);
                String str18 = (String) objArr34[0];
                Object[] objArr35 = new Object[1];
                A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 23 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr35);
                objArr4 = (Object[]) cls4.getMethod(str18, Class.forName((String) objArr35[0]), cls, cls, cls).invoke(null, objArr32);
                if (applicationContext != null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE == null) {
                        int i85 = 1105 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int i86 = (SystemClock.elapsedRealtime() > r13 ? 1 : (SystemClock.elapsedRealtime() == r13 ? 0 : -1)) + 17;
                        char mode = (char) (View.MeasureSpec.getMode(0) + 3186);
                        byte b22 = (byte) 5;
                        byte b23 = (byte) (b22 - 5);
                        Object[] objArr36 = new Object[1];
                        y(b22, b23, b23, objArr36);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i85, i86, mode, -319531486, false, (String) objArr36[0], null);
                    }
                    ((Field) objE).set(null, objArr4);
                    try {
                        Long lValueOf3 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                        if (objE2 == null) {
                            int iArgb = Color.argb(0, 0, 0, 0) + 1105;
                            int packedPositionType = 18 - ExpandableListView.getPackedPositionType(r13);
                            char tapTimeout = (char) (3186 - (ViewConfiguration.getTapTimeout() >> 16));
                            byte b24 = (byte) 0;
                            Object[] objArr37 = new Object[1];
                            y($$a[1], b24, b24, objArr37);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, packedPositionType, tapTimeout, -335408735, false, (String) objArr37[0], null);
                        }
                        ((Field) objE2).set(null, lValueOf3);
                    } catch (Exception unused3) {
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            Object[] objArr38 = new Object[1];
            v((byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 41767193, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1329744817, (short) (ViewConfiguration.getScrollBarSize() >> 8), ((Process.getThreadPriority(0) + 20) >> 6) - 117, objArr38);
            Class<?> cls5 = Class.forName(((String) objArr38[0]).intern());
            Object[] objArr39 = new Object[1];
            w(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr39);
            applicationContext = (Context) cls5.getMethod(((String) objArr39[0]).intern(), null).invoke(null, null);
            if (applicationContext != null) {
                i3 = u + 33;
                x = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                if (applicationContext instanceof ContextWrapper) {
                    applicationContext = applicationContext.getApplicationContext();
                } else {
                    applicationContext = applicationContext.getApplicationContext();
                }
            }
            Object[] objArr310 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 0, 234168249};
            Object[] objArr311 = new Object[1];
            w(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), null, "\u008d\u0081\u0088\u0082\u0089\u009e\u0083\u0088\u0083\u009d\u0085\u0090\u0081\u0095\u0081\u009b\u0083\u0095\u0082\u0082\u008c\u009c\u0093\u0088\u0089\u008c\u008d\u009b\u0081\u0084\u0083\u008d\u0094\u0093\u0085\u0085\u0081\u008b\u008b\u0083\u0093\u0085\u0090\u0081\u0085\u0093\u0096\u0090\u0082\u009a\u0083\u0083\u0085\u0085\u0083\u0093\u008a\u0090\u008b", objArr311);
            Class<?> cls6 = Class.forName(((String) objArr311[0]).intern());
            byte b25 = $$d[c];
            byte b26 = b25;
            Object[] objArr312 = new Object[1];
            z(b25, b26, b26, objArr312);
            String str19 = (String) objArr312[0];
            Object[] objArr313 = new Object[1];
            A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 23 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr313);
            objArr4 = (Object[]) cls6.getMethod(str19, Class.forName((String) objArr313[0]), cls, cls, cls).invoke(null, objArr310);
            if (applicationContext != null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                if (objE == null) {
                    int i87 = 1105 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i88 = (SystemClock.elapsedRealtime() > r13 ? 1 : (SystemClock.elapsedRealtime() == r13 ? 0 : -1)) + 17;
                    char mode2 = (char) (View.MeasureSpec.getMode(0) + 3186);
                    byte b27 = (byte) 5;
                    byte b28 = (byte) (b27 - 5);
                    Object[] objArr314 = new Object[1];
                    y(b27, b28, b28, objArr314);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i87, i88, mode2, -319531486, false, (String) objArr314[0], null);
                }
                ((Field) objE).set(null, objArr4);
                Long lValueOf4 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE2 == null) {
                    int iArgb2 = Color.argb(0, 0, 0, 0) + 1105;
                    int packedPositionType2 = 18 - ExpandableListView.getPackedPositionType(r13);
                    char tapTimeout2 = (char) (3186 - (ViewConfiguration.getTapTimeout() >> 16));
                    byte b29 = (byte) 0;
                    Object[] objArr315 = new Object[1];
                    y($$a[1], b29, b29, objArr315);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb2, packedPositionType2, tapTimeout2, -335408735, false, (String) objArr315[0], null);
                }
                ((Field) objE2).set(null, lValueOf4);
            }
        }
        int i89 = ((int[]) objArr4[1])[0];
        int i90 = ((int[]) objArr4[0])[0];
        if (i90 == i89) {
            Object[] objArr40 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i91 = ((int[]) objArr4[3])[0];
            int i92 = ((int[]) objArr4[0])[0];
            int i93 = ((int[]) objArr4[1])[0];
            String str20 = (String) objArr4[2];
            int iMyTid2 = Process.myTid();
            int i94 = i91 + 806259616 + (((~((-761267890) | iMyTid2)) | (~((~iMyTid2) | (-33554445)))) * (-318)) + (((~(1039042545 | iMyTid2)) | (-1072596990)) * (-318)) + (((~(iMyTid2 | (-1039042546))) | 311329100) * 318);
            int i95 = (i94 << 13) ^ i94;
            int i96 = i95 ^ (i95 >>> 17);
            ((int[]) objArr40[3])[0] = i96 ^ (i96 << 5);
            i4 = 0;
        } else {
            int[] iArr2 = new int[i90];
            int i97 = i90 - 1;
            iArr2[i97] = 1;
            Toast.makeText((Context) null, iArr2[((i90 * i97) % 2) - 1], 1).show();
            Object[] objArr41 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i98 = ((int[]) objArr4[3])[0];
            int i99 = ((int[]) objArr4[0])[0];
            int i100 = ((int[]) objArr4[1])[0];
            String str21 = (String) objArr4[2];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i101 = (~((-122731299) | iElapsedRealtime)) | 67111682;
            int i102 = ~((~iElapsedRealtime) | 660601762);
            int i103 = i98 + (-2089534384) + ((i101 | i102) * (-470)) + (((~(iElapsedRealtime | (-55619617))) | i102) * 470);
            int i104 = (i103 << 13) ^ i103;
            int i105 = i104 ^ (i104 >>> 17);
            i4 = 0;
            ((int[]) objArr41[3])[0] = i105 ^ (i105 << 5);
        }
        Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE14 == null) {
            int offsetBefore2 = 1105 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i4);
            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 18;
            char scrollBarSize3 = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
            byte b30 = (byte) 0;
            Object[] objArr42 = new Object[1];
            y((byte) ($$a[1] - 1), b30, b30, objArr42);
            objE14 = com.assaabloy.mobilekeys.api.internal.e.a(offsetBefore2, keyRepeatDelay, scrollBarSize3, -334464736, false, (String) objArr42[0], null);
        }
        long j4 = ((Field) objE14).getLong(null);
        if (j4 == -1 || j4 + 1903 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr43 = new Object[1];
            v((byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 41767194 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getPressedStateDuration() >> 16) + 1329744817, (short) (Process.myTid() >> 22), (-118) - ImageFormat.getBitsPerPixel(0), objArr43);
            Class<?> cls7 = Class.forName(((String) objArr43[0]).intern());
            Object[] objArr44 = new Object[1];
            w(null, (ViewConfiguration.getZoomControlsTimeout() > r13 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r13 ? 0 : -1)) + 126, null, "\u008e\u0090\u0089\u0088\u0083\u008b\u0089\u0082\u0084\u0084\u008f\u0088\u008e\u0081\u008d\u008d\u008c\u008b", objArr44);
            Context applicationContext2 = (Context) cls7.getMethod(((String) objArr44[0]).intern(), null).invoke(null, null);
            if (applicationContext2 != null) {
                int i106 = u + 89;
                x = i106 % 128;
                if (i106 % 2 != 0) {
                    throw null;
                }
                applicationContext2 = ((applicationContext2 instanceof ContextWrapper) && ((ContextWrapper) applicationContext2).getBaseContext() == null) ? null : applicationContext2.getApplicationContext();
            }
            Object[] objArr45 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), -1545734428};
            byte[] bArr2 = $$d;
            Object[] objArr46 = new Object[1];
            z(bArr2[c], (byte) (-bArr2[22]), (byte) 40, objArr46);
            Class<?> cls8 = Class.forName((String) objArr46[0]);
            byte b31 = (byte) 45;
            Object[] objArr47 = new Object[1];
            z(b31, (byte) (b31 & 22), bArr2[c], objArr47);
            String str22 = (String) objArr47[0];
            Object[] objArr48 = new Object[1];
            A(new int[]{1657441031, 1080695716, 1099542447, -549090117, -937991405, -709612477, -1434481199, -1269055181, -1041422268, -1695806997, 171119575, -807374300}, 23 - View.resolveSizeAndState(0, 0, 0), objArr48);
            objArr5 = (Object[]) cls8.getMethod(str22, Class.forName((String) objArr48[0]), cls, cls).invoke(null, objArr45);
            if (applicationContext2 != null) {
                Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE15 == null) {
                    int i107 = 1104 - (ExpandableListView.getPackedPositionForChild(0, 0) > r13 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r13 ? 0 : -1));
                    int i108 = 19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char c3 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3185);
                    byte length3 = (byte) $$a.length;
                    byte b32 = (byte) (length3 - 4);
                    Object[] objArr49 = new Object[1];
                    y(length3, b32, b32, objArr49);
                    objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i107, i108, c3, -319111259, false, (String) objArr49[0], null);
                }
                ((Field) objE15).set(null, objArr5);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE16 == null) {
                        int iResolveOpacity2 = 1105 - Drawable.resolveOpacity(0, 0);
                        int iIndexOf6 = 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        char cLastIndexOf2 = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 3187);
                        byte b33 = (byte) 0;
                        Object[] objArr50 = new Object[1];
                        y((byte) ($$a[1] - 1), b33, b33, objArr50);
                        objE16 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity2, iIndexOf6, cLastIndexOf2, -334464736, false, (String) objArr50[0], null);
                    }
                    ((Field) objE16).set(null, lValueOf5);
                } catch (Exception unused4) {
                    throw new RuntimeException();
                }
            }
        } else {
            Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
            if (objE17 == null) {
                int i109 = 1106 - (ViewConfiguration.getZoomControlsTimeout() > r13 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r13 ? 0 : -1));
                int iAlpha2 = Color.alpha(0) + 18;
                char gidForName2 = (char) (3185 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                byte length4 = (byte) $$a.length;
                byte b34 = (byte) (length4 - 4);
                Object[] objArr51 = new Object[1];
                y(length4, b34, b34, objArr51);
                objE17 = com.assaabloy.mobilekeys.api.internal.e.a(i109, iAlpha2, gidForName2, -319111259, false, (String) objArr51[0], null);
            }
            Object[] objArr52 = (Object[]) ((Field) objE17).get(null);
            objArr5 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
            int i110 = ((int[]) objArr52[0])[0];
            int i111 = ((int[]) objArr52[1])[0];
            String str23 = (String) objArr52[2];
            int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
            int i112 = (-1823402588) + (((~((-418133890) | startElapsedRealtime2)) | 274728705) * 576) + (((~((~startElapsedRealtime2) | (-143405185))) | 34850850) * 576) + 2079176996;
            int i113 = (i112 << 13) ^ i112;
            int i114 = i113 ^ (i113 >>> 17);
            ((int[]) objArr5[3])[0] = i114 ^ (i114 << 5);
        }
        int i115 = ((int[]) objArr5[1])[0];
        int i116 = ((int[]) objArr5[0])[0];
        if (i116 == i115) {
            u = (x + 65) % 128;
            Object[] objArr53 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i117 = ((int[]) objArr5[3])[0];
            int i118 = ((int[]) objArr5[0])[0];
            int i119 = ((int[]) objArr5[1])[0];
            String str24 = (String) objArr5[2];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i120 = i117 + 474790404 + (((~(827006977 | iIdentityHashCode3)) | 77601116 | (~((-99293533) | iIdentityHashCode3))) * (-744)) + (((~iIdentityHashCode3) | 805314561) * 744) + ((iIdentityHashCode3 | (-77601117)) * 744);
            int i121 = (i120 << 13) ^ i120;
            int i122 = i121 ^ (i121 >>> 17);
            ((int[]) objArr53[3])[0] = i122 ^ (i122 << 5);
        } else {
            Toast.makeText((Context) null, i116 / (((i116 - 1) * i116) % 2), 0).show();
            Object[] objArr54 = {new int[]{i}, new int[]{i}, str, new int[1]};
            int i123 = ((int[]) objArr5[3])[0];
            int i124 = ((int[]) objArr5[0])[0];
            int i125 = ((int[]) objArr5[1])[0];
            String str25 = (String) objArr5[2];
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i126 = i123 + (-657984918) + (((~(iIdentityHashCode4 | 355908686)) | (-390069855)) * 305) + (((~((~iIdentityHashCode4) | 355908686)) | (-371804759)) * 305);
            int i127 = (i126 << 13) ^ i126;
            int i128 = i127 ^ (i127 >>> 17);
            ((int[]) objArr54[3])[0] = i128 ^ (i128 << 5);
        }
        Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE18 == null) {
            int i129 = 1294 - (ViewConfiguration.getZoomControlsTimeout() > r13 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r13 ? 0 : -1));
            int i130 = 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > r13 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r13 ? 0 : -1));
            char c4 = (char) (ExpandableListView.getPackedPositionForGroup(0) > r13 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r13 ? 0 : -1));
            byte length5 = (byte) $$a.length;
            byte b35 = (byte) (length5 - 4);
            Object[] objArr55 = new Object[1];
            y(length5, b35, b35, objArr55);
            objE18 = com.assaabloy.mobilekeys.api.internal.e.a(i129, i130, c4, 844058451, false, (String) objArr55[0], null);
        }
        long j5 = ((Field) objE18).getLong(null);
        if (j5 == -1 || j5 + 2022 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            Object[] objArr56 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 680286536};
            Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
            if (objE19 == null) {
                int i131 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                int i132 = 20 - (SystemClock.elapsedRealtime() > r13 ? 1 : (SystemClock.elapsedRealtime() == r13 ? 0 : -1));
                char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                byte b36 = (byte) 0;
                Object[] objArr57 = new Object[1];
                y((byte) ($$a[1] - 1), b36, b36, objArr57);
                objE19 = com.assaabloy.mobilekeys.api.internal.e.a(i131, i132, maximumFlingVelocity, -753260241, false, (String) objArr57[0], new Class[]{cls, cls});
            }
            objArr6 = (Object[]) ((Method) objE19).invoke(null, objArr56);
            Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE20 == null) {
                int i133 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1293;
                int iResolveOpacity3 = Drawable.resolveOpacity(0, 0) + 19;
                char c5 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                byte b37 = (byte) 0;
                Object[] objArr58 = new Object[1];
                y($$a[1], b37, b37, objArr58);
                objE20 = com.assaabloy.mobilekeys.api.internal.e.a(i133, iResolveOpacity3, c5, 899096927, false, (String) objArr58[0], null);
            }
            ((Field) objE20).set(null, objArr6);
            try {
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                if (objE21 == null) {
                    int iRgb = (-16775923) - Color.rgb(0, 0, 0);
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char gidForName3 = (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING));
                    byte length6 = (byte) $$a.length;
                    byte b38 = (byte) (length6 - 4);
                    Object[] objArr59 = new Object[1];
                    y(length6, b38, b38, objArr59);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, iKeyCodeFromString, gidForName3, 844058451, false, (String) objArr59[0], null);
                }
                ((Field) objE21).set(null, lValueOf6);
            } catch (Exception unused5) {
                throw new RuntimeException();
            }
        } else {
            Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE22 == null) {
                int iMyTid3 = (Process.myTid() >> 22) + 1293;
                int i134 = (ExpandableListView.getPackedPositionForGroup(0) > r13 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == r13 ? 0 : -1)) + 19;
                char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                byte b39 = (byte) 0;
                Object[] objArr60 = new Object[1];
                y($$a[1], b39, b39, objArr60);
                objE22 = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid3, i134, cCombineMeasuredStates, 899096927, false, (String) objArr60[0], null);
            }
            Object[] objArr61 = (Object[]) ((Field) objE22).get(null);
            objArr6 = new Object[]{new int[]{i}, new int[]{i}, new int[1]};
            int i135 = ((int[]) objArr61[0])[0];
            int i136 = ((int[]) objArr61[1])[0];
            int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
            int i137 = (-1011080532) + (((-633886624) | startUptimeMillis2) * 614);
            int i138 = ~startUptimeMillis2;
            int i139 = i137 + (((~((-913021543) | i138)) | 304318560 | (~((-329502202) | i138))) * (-1228)) + (((~(i138 | (-25183642))) | (~((-608702983) | i138))) * 614) + 680286536;
            int i140 = (i139 << 13) ^ i139;
            int i141 = i140 ^ (i140 >>> 17);
            ((int[]) objArr6[2])[0] = i141 ^ (i141 << 5);
        }
        Object obj = objArr6[1];
        int i142 = ((int[]) obj)[0];
        Object obj2 = objArr6[0];
        int i143 = ((int[]) obj2)[0];
        if (i143 != i142) {
            throw new RuntimeException(String.valueOf(i143));
        }
        u = (x + 23) % 128;
        Object[] objArr62 = {new int[1], new int[1], new int[1]};
        int i144 = ((int[]) objArr6[2])[0];
        int i145 = ((int[]) obj2)[0];
        int i146 = ((int[]) obj)[0];
        ((int[]) objArr62[0])[0] = i145;
        ((int[]) objArr62[1])[0] = i146;
        int iIdentityHashCode5 = System.identityHashCode(this);
        int i147 = i144 + (-2025300556) + (((~((-514646244) | iIdentityHashCode5)) | (-68873098)) * (-948)) + ((~((~iIdentityHashCode5) | (-67690626))) * (-948)) + 1487835492;
        int i148 = (i147 << 13) ^ i147;
        int i149 = i148 ^ (i148 >>> 17);
        ((int[]) objArr62[2])[0] = i149 ^ (i149 << 5);
    }

    @NotNull
    public final ApduResult d(@NotNull byte[] bArr) {
        int i = u + 19;
        x = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            ApduCommand apduCommandSelectAidCommand = SeosApduFactory.selectAidCommand(bArr);
            Intrinsics.checkNotNullExpressionValue(apduCommandSelectAidCommand, ResidentOffersDataFactory.EMPTY_STRING);
            ApduResult apduResultProcess = process(apduCommandSelectAidCommand);
            this.f = apduResultProcess;
            return apduResultProcess;
        }
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        ApduCommand apduCommandSelectAidCommand2 = SeosApduFactory.selectAidCommand(bArr);
        Intrinsics.checkNotNullExpressionValue(apduCommandSelectAidCommand2, ResidentOffersDataFactory.EMPTY_STRING);
        ApduResult apduResultProcess2 = process(apduCommandSelectAidCommand2);
        this.f = apduResultProcess2;
        int i2 = 92 / 0;
        return apduResultProcess2;
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    public final boolean isBidirectional() {
        x = (u + 15) % 128;
        Object[] objArr = {this};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int priority = Thread.currentThread().getPriority();
        if (((o) a(objArr, 255960275, (int) Process.getElapsedCpuTime(), -255960275, iUptimeMillis, (int) Process.getStartUptimeMillis(), priority)) == o.d) {
            x = (u + 83) % 128;
            return true;
        }
        x = (u + 61) % 128;
        return false;
    }

    @Override // com.assaabloy.mobilekeys.api.session.SessionBase
    public final boolean isSessionOpen() {
        int i = u + 83;
        x = i % 128;
        if (i % 2 == 0) {
            return this.i;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    @NotNull
    public final ApduResult process(@NotNull ApduCommand apduCommand) {
        Intrinsics.checkNotNullParameter(apduCommand, ResidentOffersDataFactory.EMPTY_STRING);
        byte[] bytes = apduCommand.toBytes();
        Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
        int i = (int) Runtime.getRuntime().totalMemory();
        int iMyPid = Process.myPid();
        ApduResult apduResult = new ApduResult((byte[]) a(new Object[]{this, bytes}, -2048767047, (int) Runtime.getRuntime().maxMemory(), 2048767048, i, (int) Runtime.getRuntime().maxMemory(), iMyPid));
        x = (u + 71) % 128;
        return apduResult;
    }

    @Override // com.assaabloy.seos.access.ApduConnection
    public final boolean requiresSelectAid() {
        int i = (x + 73) % 128;
        u = i;
        int i2 = i + 89;
        x = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.ApduConnection
    @NotNull
    public final ApduResult send(@NotNull ApduCommand apduCommand) {
        Intrinsics.checkNotNullParameter(apduCommand, ResidentOffersDataFactory.EMPTY_STRING);
        ApduResult apduResult = new ApduResult(this.c.e(this.g, apduCommand.toBytes()));
        int i = u + 107;
        x = i % 128;
        if (i % 2 == 0) {
            return apduResult;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    public final void setCommunicationChannel(@Nullable ue.a aVar) {
        int i = x + 7;
        int i2 = i % 128;
        u = i2;
        if (i % 2 == 0) {
            this.j = aVar;
            int i3 = 79 / 0;
        } else {
            this.j = aVar;
        }
        x = (i2 + 19) % 128;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        b bVar = (b) objArr[0];
        x = (u + 49) % 128;
        o oVarD = bVar.c.d(bVar.g);
        Intrinsics.checkNotNullExpressionValue(oVarD, ResidentOffersDataFactory.EMPTY_STRING);
        int i = x + 3;
        u = i % 128;
        if (i % 2 == 0) {
            int i2 = 38 / 0;
        }
        return oVarD;
    }

    @Override // com.assaabloy.mobilekeys.api.session.ReaderSession
    @NotNull
    public final byte[] process(@NotNull byte[] bArr) {
        Object[] objArr = {this, bArr};
        int i = (int) Runtime.getRuntime().totalMemory();
        int iMyPid = Process.myPid();
        return (byte[]) a(objArr, -2048767047, (int) Runtime.getRuntime().maxMemory(), 2048767048, i, (int) Runtime.getRuntime().maxMemory(), iMyPid);
    }

    @NotNull
    private o b() {
        Object[] objArr = {this};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int priority = Thread.currentThread().getPriority();
        return (o) a(objArr, 255960275, (int) Process.getElapsedCpuTime(), -255960275, iUptimeMillis, (int) Process.getStartUptimeMillis(), priority);
    }
}
