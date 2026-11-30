package com.assaabloy.mobilekeys.api.internal.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public final class b extends AbstractQueue<i> implements Queue<i> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static long c;
    private static char[] d;
    private static int h;
    private static int i;
    private final Context e;

    private static String $$c(int i2, byte b2, byte b3) {
        int i3 = i2 + 110;
        int i4 = 4 - (b2 * 4);
        int i5 = b3 * 4;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i5 + 1];
        int i10 = -1;
        if (bArr == null) {
            i4++;
            i3 = i4 + (-i5);
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i3;
            if (i10 == i5) {
                return new String(bArr2, 0);
            }
            byte b4 = bArr[i4];
            i4++;
            i3 += -b4;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        i = 1;
        a = 0;
        b = 1;
        b();
        ExpandableListView.getPackedPositionForGroup(0);
        Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
        ViewConfiguration.getJumpTapTimeout();
        ExpandableListView.getPackedPositionType(0L);
        ImageFormat.getBitsPerPixel(0);
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
        ViewConfiguration.getFadingEdgeLength();
        Color.blue(0);
        TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
        ExpandableListView.getPackedPositionType(0L);
        View.MeasureSpec.makeMeasureSpec(0, 0);
        View.combineMeasuredStates(0, 0);
        h = (i + 29) % 128;
    }

    public b(Context context) {
        this.e = context;
    }

    private i a() {
        Object[] objArr = {this};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int iMyUid = Process.myUid();
        return (i) b((int) Thread.currentThread().getId(), 1314449775, -1314449775, new Random().nextInt(1513501613), iMyUid, objArr, startUptimeMillis);
    }

    public static /* synthetic */ Object b(int i2, int i3, int i4, int i5, int i10, Object[] objArr, int i11) {
        int i12 = ~i3;
        int i13 = ~i4;
        int i14 = (~((~i11) | i13)) | i12;
        int i15 = i3 | i13;
        int i16 = (~(i11 | i12 | i13)) | (~(i4 | i3));
        int i17 = i4 + i3 + i10 + (2049387148 * i5) + ((-609071723) * i2);
        int i18 = i17 * i17;
        int i19 = ((1483459036 * i4) - 1284505600) + (2005429323 * i3) + (i14 * 1605645861) + (1083675574 * i15) + (1605645861 * i16) + ((-1205862400) * i10) + ((-243269632) * i5) + ((-895483904) * i2) + ((-1334837248) * i18);
        int i20 = ((i4 * 335895516) - 1139737737) + (i3 * 335898315) + (i14 * 933) + (i15 * (-1866)) + (i16 * 933) + (i10 * 335896449) + (i5 * (-616405876)) + (i2 * 126640917) + (i18 * 2020605952);
        return i19 + ((i20 * i20) * (-544210944)) != 1 ? d(objArr) : e(objArr);
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        b bVar = (b) objArr[0];
        a = (b + 87) % 128;
        SharedPreferences sharedPreferencesD = bVar.d();
        Object[] objArr2 = new Object[1];
        f(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 17, (char) (Color.rgb(0, 0, 0) + 16777216), ViewConfiguration.getTapTimeout() >> 16, objArr2);
        String string = sharedPreferencesD.getString(((String) objArr2[0]).intern(), null);
        SharedPreferences sharedPreferencesD2 = bVar.d();
        Object[] objArr3 = new Object[1];
        f(12 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) Drawable.resolveOpacity(0, 0), 48 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr3);
        String string2 = sharedPreferencesD2.getString(((String) objArr3[0]).intern(), null);
        SharedPreferences sharedPreferencesD3 = bVar.d();
        Object[] objArr4 = new Object[1];
        f(19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) KeyEvent.getDeadChar(0, 0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 61, objArr4);
        String string3 = sharedPreferencesD3.getString(((String) objArr4[0]).intern(), null);
        if (string == null) {
            return null;
        }
        i iVar = new i(string2, string, c.e.valueOf(string3));
        int i2 = b + 59;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
        return iVar;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        b bVar = (b) objArr[0];
        b = (a + 37) % 128;
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int iMyUid = Process.myUid();
        int iNextInt = new Random().nextInt(1513501613);
        i iVar = (i) b((int) Thread.currentThread().getId(), 1314449775, -1314449775, iNextInt, iMyUid, new Object[]{bVar}, startUptimeMillis);
        int i2 = b + 91;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            return iVar;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0283  */
    /* JADX WARN: Code duplicated, block: B:53:0x0284  */
    private static void f(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        char c3;
        int i4;
        o oVar = new o();
        long[] jArr = new long[i2];
        int i5 = 0;
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            int i11 = $10 + 93;
            $11 = i11 % 128;
            int i12 = i11 % 2;
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            if (i12 == 0) {
                try {
                    Object[] objArr2 = {Integer.valueOf(d[i3 / i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    if (objE == null) {
                        c3 = 1;
                        i4 = 1318219869;
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - View.resolveSize(i5, i5), 18 - ImageFormat.getBitsPerPixel(i5), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1794125508, false, $$c(b2, b3, b3), new Class[]{cls2});
                    } else {
                        c3 = 1;
                        i4 = 1318219869;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i10;
                    long j2 = c;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[r8] = Long.valueOf(j2);
                    objArr3[c3] = Long.valueOf(j);
                    objArr3[i5] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 2100;
                        int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19;
                        char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 60986);
                        byte b4 = (byte) ($$b & 3);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, maximumFlingVelocity, touchSlop, -386512572, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls2});
                    }
                    jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c3] = oVar;
                    objArr4[i5] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        int i13 = i5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - View.resolveSizeAndState(i13, i13, i13), (ViewConfiguration.getScrollBarSize() >> 8) + 17, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i13) + 4680), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                Object[] objArr5 = {Integer.valueOf(d[i3 + i10])};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1218, 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 1794125508, false, $$c(b10, b11, b11), new Class[]{cls2});
                }
                Long l2 = (Long) ((Method) objE4).invoke(null, objArr5);
                l2.longValue();
                Object[] objArr6 = {l2, Long.valueOf(i10), Long.valueOf(c), Integer.valueOf(c2)};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE5 == null) {
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 2099;
                    int packedPositionChild2 = 18 - ExpandableListView.getPackedPositionChild(0L);
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 60987);
                    byte b12 = (byte) ($$b & 3);
                    byte b13 = (byte) (b12 - 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(threadPriority, packedPositionChild2, modifierMetaStateMask, -386512572, false, $$c(b12, b13, b13), new Class[]{cls, cls, cls, cls2});
                }
                jArr[i10] = ((Long) ((Method) objE5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {oVar, oVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 17, (char) (4679 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
            }
            $11 = ($10 + 101) % 128;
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
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2386, 17 - View.combineMeasuredStates(0, 0), (char) (Color.argb(0, 0, 0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE7).invoke(null, objArr8);
        }
    }

    static void init$0() {
        $$a = new byte[]{88, -42, SeosApduFactory.INS_GET_DATA, 62};
        $$b = 125;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        a = (b + 123) % 128;
        d().edit().clear().commit();
        a = (b + 123) % 128;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<i> iterator() {
        List listAsList;
        b = (a + 77) % 128;
        if (isEmpty()) {
            b = (a + 13) % 128;
            listAsList = Collections.EMPTY_LIST;
        } else {
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int iMyUid = Process.myUid();
            int iNextInt = new Random().nextInt(1513501613);
            listAsList = Arrays.asList((i) b((int) Thread.currentThread().getId(), 1314449775, -1314449775, iNextInt, iMyUid, new Object[]{this}, startUptimeMillis));
        }
        return listAsList.iterator();
    }

    @Override // java.util.Queue
    public final /* synthetic */ boolean offer(i iVar) throws Throwable {
        int i2 = b + 123;
        a = i2 % 128;
        i iVar2 = iVar;
        if (i2 % 2 != 0) {
            e(iVar2);
            throw null;
        }
        boolean zE = e(iVar2);
        int i3 = a + 3;
        b = i3 % 128;
        if (i3 % 2 != 0) {
            return zE;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [com.assaabloy.mobilekeys.api.internal.f.i, java.lang.Object] */
    @Override // java.util.Queue
    public final /* synthetic */ i peek() {
        Object[] objArr = {this};
        int iMyUid = Process.myUid();
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return b((int) Runtime.getRuntime().freeMemory(), -1145487101, 1145487102, new Random().nextInt(), iFreeMemory, objArr, iMyUid);
    }

    @Override // java.util.Queue
    public final /* synthetic */ i poll() throws Throwable {
        int i2 = a + 37;
        b = i2 % 128;
        int i3 = i2 % 2;
        i iVarE = e();
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        b = (a + 125) % 128;
        return iVarE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() throws Throwable {
        b = (a + 79) % 128;
        SharedPreferences sharedPreferencesD = d();
        Object[] objArr = new Object[1];
        f(16 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (Process.myTid() >> 22), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr);
        if (sharedPreferencesD.getString(((String) objArr[0]).intern(), null) == null) {
            return 0;
        }
        int i2 = b + 13;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return 1;
    }

    static void b() {
        d = new char[]{62636, 33085, 8097, 37893, 8832, 48925, 13807, 49769, 22709, 54595, 25538, 63575, 30250, 3245, 39223, 6018, 54508, 41291, 16340, 46179, 738, 40822, 5513, 57922, 30852, 62761, 17328, 55331, 22094, 11470, 47446, 14319, 35903, 6903, 38664, 28048, 64083, 28838, 52530, 23462, 53639, 44638, 9428, 45350, 4085, 33893, 4745, 61206, 62636, 33085, 8097, 37893, 8832, 48925, 13807, 49769, 22709, 54613, 25567, 63574, 62636, 33085, 8097, 37893, 8832, 48925, 13807, 49769, 22709, 54600, 25561, 63566, 30263, 3201, 39228, 6034, 44059, 14999, 46945, 3586, 31647, 58625};
        c = -548054382886551224L;
    }

    private boolean e(i iVar) throws Throwable {
        b = (a + 77) % 128;
        if (iVar == null) {
            Object[] objArr = new Object[1];
            f(32 - View.resolveSizeAndState(0, 0, 0), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 8300), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 15, objArr);
            throw new IllegalArgumentException(((String) objArr[0]).intern());
        }
        if (!isEmpty()) {
            a = (b + 99) % 128;
            return false;
        }
        SharedPreferences.Editor editorEdit = d().edit();
        Object[] objArr2 = new Object[1];
        f(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 17, (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), View.resolveSize(0, 0), objArr2);
        SharedPreferences.Editor editorPutString = editorEdit.putString(((String) objArr2[0]).intern(), iVar.e);
        Object[] objArr3 = new Object[1];
        f((ViewConfiguration.getDoubleTapTimeout() >> 16) + 12, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), 48 - (ViewConfiguration.getTapTimeout() >> 16), objArr3);
        SharedPreferences.Editor editorPutString2 = editorPutString.putString(((String) objArr3[0]).intern(), iVar.d);
        Object[] objArr4 = new Object[1];
        f((ViewConfiguration.getWindowTouchSlop() >> 8) + 19, (char) KeyEvent.normalizeMetaState(0), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 61, objArr4);
        editorPutString2.putString(((String) objArr4[0]).intern(), iVar.b.toString()).commit();
        return true;
    }

    private SharedPreferences d() throws Throwable {
        Object obj;
        int i2 = a + 5;
        b = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.e;
        if (i3 == 0) {
            Object[] objArr = new Object[1];
            f(4 % (ViewConfiguration.getScrollDefaultDelay() * 44), (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 1.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 1.0d ? 0 : -1)) + 64164), 40 - (ViewConfiguration.getJumpTapTimeout() << 50), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            f(3 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (64164 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), 79 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr2);
            obj = objArr2[0];
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) obj).intern(), 0);
        int i4 = a + 103;
        b = i4 % 128;
        if (i4 % 2 != 0) {
            return sharedPreferences;
        }
        throw null;
    }

    private i e() throws Throwable {
        int i2 = b + 97;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            int startUptimeMillis = (int) Process.getStartUptimeMillis();
            int iMyUid = Process.myUid();
            int iNextInt = new Random().nextInt(1513501613);
            i iVar = (i) b((int) Thread.currentThread().getId(), 1314449775, -1314449775, iNextInt, iMyUid, new Object[]{this}, startUptimeMillis);
            if (iVar != null) {
                SharedPreferences.Editor editorEdit = d().edit();
                Object[] objArr = new Object[1];
                f(16 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (char) KeyEvent.getDeadChar(0, 0), View.resolveSizeAndState(0, 0, 0), objArr);
                SharedPreferences.Editor editorRemove = editorEdit.remove(((String) objArr[0]).intern());
                Object[] objArr2 = new Object[1];
                f(11 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 47 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr2);
                editorRemove.remove(((String) objArr2[0]).intern()).commit();
            }
            b = (a + 17) % 128;
            return iVar;
        }
        int startUptimeMillis2 = (int) Process.getStartUptimeMillis();
        int iMyUid2 = Process.myUid();
        int iNextInt2 = new Random().nextInt(1513501613);
        throw null;
    }
}
