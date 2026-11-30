package com.assaabloy.mobilekeys.api.ble.b;

import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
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
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.R;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleHandover;
import com.assaabloy.mobilekeys.api.ble.BleScanner;
import com.assaabloy.mobilekeys.api.ble.BleSessionReport;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.NetworkTriggerHelper;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerAction;
import com.assaabloy.mobilekeys.api.ble.OpeningTriggerMediator;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener;
import com.assaabloy.mobilekeys.api.ble.ReaderVisibilityEvent;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ScanStateEvent;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.ble.SignalFilterCreator;
import com.assaabloy.mobilekeys.api.ble.util.ScanParametersKtKt;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.network.NetworkReaderController;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements BleScanner, ReaderConnectionListener, com.assaabloy.mobilekeys.api.ble.b.a.b, com.assaabloy.mobilekeys.api.ble.b.c.d.b.b, com.assaabloy.mobilekeys.api.ble.b.c.d.b.d, com.assaabloy.mobilekeys.api.ble.b.c.d.g, com.assaabloy.mobilekeys.api.ble.b.d.d.a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int p;
    private static char[] q;
    private static long r;
    private static int s;
    private static int t;
    private static int v;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.a a;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.e.c b;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.a c;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.b.d d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.d.d.c e;

    @NotNull
    private final ReaderConnectionListener f;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.a.g g;

    @NotNull
    private com.assaabloy.mobilekeys.api.ble.b.d.C0091d h;
    private long i;

    @NotNull
    private final Log4KeysLogger j;
    private BleSessionReport k;

    @Nullable
    private OpeningTriggerAction l;

    @Nullable
    private Function0<Unit> m;
    private a n;
    private boolean o;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int j;
        private static int m;
        private static int n;
        private static char[] o;

        @NotNull
        private final com.assaabloy.mobilekeys.api.ble.b.e.b a;

        @NotNull
        private final com.assaabloy.mobilekeys.api.internal.util.i b;

        @NotNull
        private final v c;

        @NotNull
        private final Context d;

        @NotNull
        private final OpeningTriggerMediator e;

        @NotNull
        private final com.assaabloy.mobilekeys.api.ble.b.c.d.e f;

        @NotNull
        private final ScanConfiguration g;

        @NotNull
        private final com.assaabloy.mobilekeys.api.ble.b.d.d.b h;
        private boolean i;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, int r7, short r8) {
            /*
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.e.a.$$a
                int r6 = r6 * 3
                int r6 = 4 - r6
                int r8 = 120 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r6
                r4 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r6]
            L24:
                int r6 = r6 + 1
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.e.a.$$c(short, int, short):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            n = 0;
            m = 1;
            j = -2108220177;
            o = new char[]{31718, 31702, 31665, 31641, 31646, 31617, 31644, 31646, 31622, 31656, 31719, 31704, 31675, 31645, 31646, 31622, 31618, 31618, 31634, 31632, 31616, 31645, 31616, 31619, 31618, 31657, 31688, 31642, 31659, 31635, 31617, 31641, 31645, 31661, 31656, 31639, 31641, 31645, 31645, 31617, 31674, 31702, 31684, 31655, 31643, 31644, 31619, 31616, 31726, 31653, 31646, 31644, 31646, 31642, 31641, 31619, 31646, 31640, 31639, 31642, 31646, 31657, 31656, 31639, 31634, 31643, 31673, 31702, 31686, 31660, 31655, 31639, 31639, 31636, 31638, 31643, 31655, 31684, 31702, 31665, 31636, 31641, 31617, 31619, 31641, 31617, 31532, 31534, 31506, 31532, 31534, 31505, 31507, 31527, 31558, 31574, 31576, 31564, 31561, 31573, 31574, 31576, 31548, 31545, 31537, 31508, 31514, 31505, 31565, 31545, 31516, 31508, 31507, 31513, 31506, 31530, 31506, 31542, 31545, 31506, 31505, 31505, 31531, 31703, 31672, 31675, 31652, 31673, 31664, 31687, 31672, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31670, 31693, 31673, 31646, 31643, 31635, 31652, 31682, 31666, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31697, 31664, 31673, 31652, 31695, 31693, 31670, 31695, 31655, 31641, 31643, 31616, 31644, 31638, 31672, 31687, 31672, 31669, 31695, 31655, 31641, 31643, 31616, 31644, 31638, 31666, 31682, 31652, 31635, 31643, 31646, 31682, 31643, 31616, 31644, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31688, 31657, 31646, 31617, 31644, 31646, 31622, 31642, 31639, 31683, 31638, 31644, 31634, 31656, 31634, 31639, 31638, 31636, 31638, 31657, 31655, 31639, 31639, 31636, 31638, 31643, 31683, 31638, 31644, 31634, 31656, 31634, 31639, 31638, 31636, 31638, 31657, 31655, 31639, 31641, 31683, 31638, 31644, 31634, 31656, 31634, 31639, 31638, 31636, 31638, 31655, 31659, 31642, 31642, 31689, 31646, 31640, 31642, 31639, 31642, 31620, 31619, 31643, 31644, 31685, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31688, 31652, 31643, 31619, 31646, 31639, 31639, 31638, 31634, 31642, 31644, 31653, 31651, 31634, 31643, 31617, 31616, 31621, 31680, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31679, 31646, 31677, 31664, 31662, 31640, 31642, 31639, 31642, 31620, 31619, 31643, 31690, 31617, 31656, 31661, 31622, 31644, 31651, 31657, 31618, 31641, 31645, 31668, 31585, 31587, 31627, 31627, 31586, 31594, 31589, 31614, 31614, 31613, 31609, 31585, 31587, 31613, 31613, 31584, 31584, 31586, 31633, 31546, 31544, 31536, 31540, 31541, 31541, 31548, 31521, 31545, 31554, 31596, 31586, 31584, 31572, 31569, 31583, 31521, 31545, 31538, 31574, 31553, 31524, 31548, 31547, 31521, 31546, 31538, 31546, 31582, 31573, 31545, 31545, 31539};
        }

        public /* synthetic */ a(com.assaabloy.mobilekeys.api.ble.b.e.b bVar, Context context, v vVar, OpeningTriggerMediator openingTriggerMediator, com.assaabloy.mobilekeys.api.internal.util.i iVar, ScanConfiguration scanConfiguration, com.assaabloy.mobilekeys.api.ble.b.c.d.e eVar, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar2) {
            this(bVar, context, vVar, openingTriggerMediator, iVar, scanConfiguration, eVar, bVar2, (byte) 0);
        }

        private static /* synthetic */ Object a(Object[] objArr) {
            a aVar = (a) objArr[0];
            int i = m;
            n = (i + 49) % 128;
            OpeningTriggerMediator openingTriggerMediator = aVar.e;
            int i2 = i + 115;
            n = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 6 / 0;
            }
            return openingTriggerMediator;
        }

        public static /* synthetic */ Object c(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i10) {
            int i11 = ~i10;
            int i12 = ~i;
            int i13 = (~i4) | i12;
            int i14 = ~(i4 | i12);
            int i15 = i + i10 + i5 + ((-714989572) * i3) + (1142003473 * i2);
            int i16 = i15 * i15;
            int i17 = (((-190873766) * i) - 1983905792) + (1136689320 * i10) + (i11 * (-1483702105)) + (1483702105 * i13) + ((-1483702105) * i14) + ((-1674575872) * i5) + ((-1891631104) * i3) + ((-1355808768) * i2) + ((-1882259456) * i16);
            int i18 = (i * (-1158907614)) + 1427560840 + (i10 * (-1158905656)) + (i11 * 979) + (i13 * (-979)) + (i14 * 979) + (i5 * (-1158906635)) + (i3 * 1387703340) + (i2 * 1202573125) + (i16 * (-451215360));
            if (i17 + (i18 * i18 * (-310837248)) != 1) {
                return a(objArr);
            }
            a aVar = (a) objArr[0];
            int i19 = m;
            n = (i19 + 61) % 128;
            com.assaabloy.mobilekeys.api.ble.b.c.d.e eVar = aVar.f;
            n = (i19 + 5) % 128;
            return eVar;
        }

        static void init$0() {
            $$a = new byte[]{29, -127, -46, 6};
            $$b = 106;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0181  */
        /* JADX WARN: Code duplicated, block: B:40:0x0182  */
        private static void k(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            char[] charArray;
            int i4;
            Throwable cause;
            long j2;
            if (str != null) {
                $11 = ($10 + 101) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr2 = new char[i2];
            int i5 = 0;
            mVar.d = 0;
            while (true) {
                int i10 = mVar.d;
                if (i10 >= i2) {
                    break;
                }
                $10 = ($11 + 83) % 128;
                char c = cArr[i10];
                mVar.e = c;
                char c2 = (char) (i3 + c);
                cArr2[i10] = c2;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(j);
                    objArr2[i5] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1275;
                        int iIndexOf = 19 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i5, i5);
                        j2 = 0;
                        char mode = (char) View.MeasureSpec.getMode(i5);
                        byte b = (byte) i5;
                        byte b2 = b;
                        String str$$c = $$c(b, b2, (byte) (b2 | 18));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, iIndexOf, mode, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        j2 = 0;
                    }
                    cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i5] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE2 == null) {
                        byte b3 = (byte) i5;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) + 1160, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19, (char) (4786 - View.MeasureSpec.getSize(i5)), -1425669691, false, $$c(b3, b4, (byte) (b4 | 16)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i5 = 0;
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
            if (i > 0) {
                $10 = ($11 + 59) % 128;
                mVar.c = i;
                char[] cArr3 = new char[i2];
                i4 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i11 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i2 - i11, i11);
                int i12 = mVar.c;
                System.arraycopy(cArr3, i12, cArr2, 0, i2 - i12);
                $10 = ($11 + 17) % 128;
            } else {
                i4 = 0;
            }
            if (z) {
                char[] cArr4 = new char[i2];
                mVar.d = i4;
                $10 = ($11 + 49) % 128;
                while (true) {
                    int i13 = mVar.d;
                    if (i13 >= i2) {
                        break;
                    }
                    $11 = ($10 + 123) % 128;
                    cArr4[i13] = cArr2[(i2 - i13) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1162, 19 - ExpandableListView.getPackedPositionType(0L), (char) (4786 - (ViewConfiguration.getEdgeSlop() >> 16)), -1425669691, false, $$c(b5, b10, (byte) (b10 | 16)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr4;
            }
            String str2 = new String(cArr2);
            $10 = ($11 + 111) % 128;
            objArr[0] = str2;
        }

        private static void l(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i;
            String str2 = str;
            Object bytes = str2;
            if (str2 != null) {
                $10 = ($11 + 41) % 128;
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = 2;
            int i10 = iArr[2];
            int i11 = iArr[3];
            char[] cArr = o;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i12 = 0;
                while (i12 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b = (byte) i2;
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1935, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 19, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1365535612, false, $$c(b, b2, b2), new Class[]{cls});
                        }
                        cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i12++;
                        bArr = bArr;
                        i2 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            }
            byte[] bArr2 = bArr;
            char[] cArr3 = new char[i4];
            System.arraycopy(cArr, i3, cArr3, 0, i4);
            if (bArr2 != null) {
                int i13 = ($11 + 89) % 128;
                $10 = i13;
                char[] cArr4 = new char[i4];
                sVar.e = 0;
                $11 = (i13 + 57) % 128;
                char c = 0;
                while (true) {
                    int i14 = sVar.e;
                    if (i14 >= i4) {
                        break;
                    }
                    int i15 = $11 + 83;
                    int i16 = i15 % 128;
                    $10 = i16;
                    if (i15 % 2 == 0 ? bArr2[i14] != 1 : bArr2[i14] != 0) {
                        Object[] objArr3 = {Integer.valueOf(cArr3[i14]), Integer.valueOf(c)};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1622 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 18 - (ViewConfiguration.getTapTimeout() >> 16), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -1206098790, false, $$c(b3, b4, (byte) (b4 + 3)), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        $11 = (i16 + 31) % 128;
                        char c2 = cArr3[i14];
                        Object[] objArr4 = new Object[i5];
                        objArr4[1] = Integer.valueOf(c);
                        objArr4[0] = Integer.valueOf(c2);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            byte b5 = (byte) 0;
                            byte b10 = b5;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getTouchSlop() >> 8) + 19, (char) View.combineMeasuredStates(0, 0), 1956421081, false, $$c(b5, b10, (byte) (b10 + 2)), new Class[]{cls, cls});
                        }
                        cArr4[i14] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - View.MeasureSpec.getMode(0), 54 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    i5 = 2;
                }
                cArr3 = cArr4;
            }
            if (i11 > 0) {
                $10 = ($11 + 35) % 128;
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i4);
                int i17 = i4 - i11;
                System.arraycopy(cArr5, 0, cArr3, i17, i11);
                System.arraycopy(cArr5, i11, cArr3, 0, i17);
            } else {
                i = 0;
            }
            if (z) {
                $11 = ($10 + 59) % 128;
                char[] cArr6 = new char[i4];
                while (true) {
                    sVar.e = i;
                    int i18 = sVar.e;
                    if (i18 >= i4) {
                        break;
                    }
                    cArr6[i18] = cArr3[(i4 - i18) - 1];
                    i = i18 + 1;
                }
                cArr3 = cArr6;
            }
            if (i10 > 0) {
                sVar.e = 0;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i4) {
                        break;
                    }
                    cArr3[i19] = (char) (cArr3[i19] - iArr[2]);
                    sVar.e = i19 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        @NotNull
        public final Context b() {
            int i = (m + 123) % 128;
            n = i;
            Context context = this.d;
            m = (i + 117) % 128;
            return context;
        }

        @NotNull
        public final ScanConfiguration d() {
            int i = (m + 81) % 128;
            n = i;
            ScanConfiguration scanConfiguration = this.g;
            m = (i + 49) % 128;
            return scanConfiguration;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.internal.util.i e() {
            int i = n + 15;
            m = i % 128;
            if (i % 2 != 0) {
                return this.b;
            }
            throw null;
        }

        public final boolean equals(@Nullable Object obj) {
            int i;
            if (this == obj) {
                n = (m + 113) % 128;
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!Intrinsics.areEqual(this.a, aVar.a)) {
                i = n + 91;
            } else {
                if (!Intrinsics.areEqual(this.d, aVar.d) || !Intrinsics.areEqual(this.c, aVar.c) || !Intrinsics.areEqual(this.e, aVar.e) || !Intrinsics.areEqual(this.b, aVar.b) || !Intrinsics.areEqual(this.g, aVar.g)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.f, aVar.f)) {
                    if (!Intrinsics.areEqual(this.h, aVar.h)) {
                        return false;
                    }
                    if (this.i == aVar.i) {
                        return true;
                    }
                    int i2 = n + 59;
                    m = i2 % 128;
                    return i2 % 2 == 0;
                }
                i = n + 33;
            }
            m = i % 128;
            return false;
        }

        public final boolean f() {
            int i = n + 1;
            int i2 = i % 128;
            m = i2;
            if (i % 2 == 0) {
                throw null;
            }
            boolean z = this.i;
            n = (i2 + 71) % 128;
            return z;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.ble.b.d.d.b g() {
            int i = n + 43;
            int i2 = i % 128;
            m = i2;
            if (i % 2 == 0) {
                throw null;
            }
            com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar = this.h;
            n = (i2 + 65) % 128;
            return bVar;
        }

        public final void h() {
            int i = m;
            this.i = true;
            n = (i + 85) % 128;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v20, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8 */
        public final int hashCode() {
            n = (m + 33) % 128;
            int iHashCode = ((((((((((((((this.a.hashCode() * 31) + this.d.hashCode()) * 31) + this.c.hashCode()) * 31) + this.e.hashCode()) * 31) + this.b.hashCode()) * 31) + this.g.hashCode()) * 31) + this.f.hashCode()) * 31) + this.h.hashCode()) * 31;
            boolean z = this.i;
            ?? r2 = z;
            if (z) {
                int i = m + 109;
                n = i % 128;
                r2 = i % 2 != 0 ? 0 : 1;
            }
            return iHashCode + r2;
        }

        @NotNull
        public final com.assaabloy.mobilekeys.api.ble.b.c.d.e j() {
            Object[] objArr = {this};
            int priority = Thread.currentThread().getPriority();
            int iMyUid = Process.myUid();
            return (com.assaabloy.mobilekeys.api.ble.b.c.d.e) c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr, priority, iMyUid, 585544245);
        }

        @NotNull
        public final String toString() throws Throwable {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            k((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 20, true, "\u0011\f\r\u0007\u0012\u000e\uffff\u0002\uffdf\u0003\u0001\u0007\u0014\u0003\u0002ￆ\u0003\u0012\uffff\u0012\ufff1ￛ", 22 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 169 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append(this.a);
            Object[] objArr2 = new Object[1];
            l(false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{0, 10, 0, 0}, objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(this.d);
            Object[] objArr3 = new Object[1];
            l(false, "\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{10, 16, 2, 0}, objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(this.c);
            Object[] objArr4 = new Object[1];
            k(18 - (ViewConfiguration.getJumpTapTimeout() >> 16), true, "\u0004￬\u0011\u0004\u0006\u0006\b\u0011\ufff3\u0006\r\b\r\u0004\u000f\u000e\uffbfￋￜ\u0011\u000e\u0013\u0000\b\u0003", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 25, 168 - KeyEvent.normalizeMetaState(0), objArr4);
            sb.append(((String) objArr4[0]).intern());
            sb.append(this.e);
            Object[] objArr5 = new Object[1];
            l(true, "\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{26, 22, 0, 16}, objArr5);
            sb.append(((String) objArr5[0]).intern());
            sb.append(this.b);
            Object[] objArr6 = new Object[1];
            l(true, "\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000", new int[]{48, 20, 0, 0}, objArr6);
            sb.append(((String) objArr6[0]).intern());
            sb.append(this.g);
            Object[] objArr7 = new Object[1];
            l(false, "\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{68, 17, 0, 9}, objArr7);
            sb.append(((String) objArr7[0]).intern());
            sb.append(this.f);
            Object[] objArr8 = new Object[1];
            k(3 - (ViewConfiguration.getFadingEdgeLength() >> 16), false, "\u0014\u001a￣ￒￆ\r\u0007\u001a\u001a￩\u0012\u000f\u000b", TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 13, 161 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr8);
            sb.append(((String) objArr8[0]).intern());
            sb.append(this.h);
            Object[] objArr9 = new Object[1];
            k(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 14, true, "￢\u0013\u001c\u0014￩\u0019\u001a\r\ufff8\u0018\u000eￅ\uffd1", 14 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 162 - View.MeasureSpec.getMode(0), objArr9);
            sb.append(((String) objArr9[0]).intern());
            sb.append(this.i);
            sb.append(')');
            String string = sb.toString();
            m = (n + 95) % 128;
            return string;
        }

        private a(@NotNull com.assaabloy.mobilekeys.api.ble.b.e.b bVar, @NotNull Context context, @NotNull v vVar, @NotNull OpeningTriggerMediator openingTriggerMediator, @NotNull com.assaabloy.mobilekeys.api.internal.util.i iVar, @NotNull ScanConfiguration scanConfiguration, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.e eVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar2, byte b) {
            Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(vVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(openingTriggerMediator, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bVar2, ResidentOffersDataFactory.EMPTY_STRING);
            this.a = bVar;
            this.d = context;
            this.c = vVar;
            this.e = openingTriggerMediator;
            this.b = iVar;
            this.g = scanConfiguration;
            this.f = eVar;
            this.h = bVar2;
            this.i = false;
        }

        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v7 */
        public static Object[] e(Context context, int i, int i2) {
            char c;
            int i3 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i4 = i2 + (-1428118353) + (((~(i | 628054060)) | 99659384) * 191) + (((~((~i) | 628054060)) | 9479760) * 191);
                int i5 = i4 ^ (i4 << 13);
                int i10 = i5 ^ (i5 >>> 17);
                return objArr;
            }
            try {
                c = 3;
                try {
                    Object[] objArr2 = new Object[1];
                    l(true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{85, 38, 118, 0}, objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                    Object[] objArr4 = new Object[1];
                    l(true, "\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000", new int[]{123, 31, 0, 2}, objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        Object[] objArr6 = new Object[1];
                        l(true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{85, 38, 118, 0}, objArr6);
                        objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                        Object[] objArr7 = new Object[1];
                        l(false, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000", new int[]{154, 31, 0, 0}, objArr7);
                        try {
                            Object[] objArr8 = {((String) objArr7[0]).intern()};
                            Object[] objArr9 = new Object[1];
                            l(true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{85, 38, 118, 0}, objArr9);
                            objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                            char c2 = 23;
                            try {
                                Object[] objArr10 = new Object[1];
                                l(false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001", new int[]{185, 23, 0, 21}, objArr10);
                                Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                Object[] objArr11 = new Object[1];
                                l(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{208, 17, 0, 0}, objArr11);
                                Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                try {
                                    Object[] objArr12 = new Object[1];
                                    l(false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001", new int[]{185, 23, 0, 21}, objArr12);
                                    Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                    Object[] objArr13 = new Object[1];
                                    l(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{225, 14, 0, 0}, objArr13);
                                    try {
                                        Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                        Object[] objArr15 = new Object[1];
                                        k(25 - Color.alpha(0), true, "\u0005\uffff\t\u0001\uffff￮ￌ\u000b\u000eￌ\u0012\f\u0003\u0012\f\r\u0001ￌ\u0002\u0007\r\u0010\u0002\f\uffff\u0010\u0003\u0005\uffff\f\uffff￫\u0003", 33 - View.combineMeasuredStates(0, 0), 169 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr15);
                                        Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                        Object[] objArr16 = new Object[1];
                                        l(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{239, 14, 0, 0}, objArr16);
                                        Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                        Object[] objArr17 = new Object[1];
                                        k(View.combineMeasuredStates(0, 0) + 16, true, "ￍ\u0013\r\u0004\u0013\r\u000e\u0002ￍ\u0003\b\u000e\u0011\u0003\r\u0000\u000e\u0005\r￨\u0004\u0006\u0000\n\u0002\u0000\uffefￍ\f\u000f", TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 30, View.MeasureSpec.getMode(0) + 168, objArr17);
                                        Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                        Object[] objArr18 = new Object[1];
                                        l(false, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{253, 10, 0, 0}, objArr18);
                                        Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                        int length = objArr19.length;
                                        int i11 = 0;
                                        while (i11 < length) {
                                            Object obj = objArr19[i11];
                                            Object[] objArr20 = new Object[1];
                                            k(-ImageFormat.getBitsPerPixel(i3), true, "\u001e\uffff\ufff6\ufffb\ufff4", Color.blue(i3) + 5, (ViewConfiguration.getLongPressTimeout() >> 16) + 129, objArr20);
                                            try {
                                                Object[] objArr21 = {((String) objArr20[i3]).intern()};
                                                Object[] objArr22 = new Object[1];
                                                l(i3, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{263, 37, i3, i3}, objArr22);
                                                Class<?> cls5 = Class.forName(((String) objArr22[i3]).intern());
                                                Object[] objArr23 = new Object[1];
                                                k((ViewConfiguration.getWindowTouchSlop() >> 8) + 8, false, "￢\u0007\f\r\ufffa\u0007￼\ufffe\u0000\ufffe\r", 11 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i3), Color.red(i3) + 174, objArr23);
                                                Object objInvoke3 = cls5.getMethod(((String) objArr23[i3]).intern(), String.class).invoke(null, objArr21);
                                                try {
                                                    char c3 = c2;
                                                    Object[] objArr24 = new Object[1];
                                                    l(i3, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{300, 28, i3, i3}, objArr24);
                                                    Class<?> cls6 = Class.forName(((String) objArr24[i3]).intern());
                                                    Object[] objArr25 = new Object[1];
                                                    l(i3, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{328, 11, i3, i3}, objArr25);
                                                    try {
                                                        Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i3]).intern(), null).invoke(obj, null))};
                                                        Object[] objArr27 = new Object[1];
                                                        l(i3, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{263, 37, i3, i3}, objArr27);
                                                        Class<?> cls7 = Class.forName(((String) objArr27[i3]).intern());
                                                        Object[] objArr28 = new Object[1];
                                                        l(false, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001", new int[]{339, 19, 39, 14}, objArr28);
                                                        Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                        for (int i12 = 0; i12 < 2; i12++) {
                                                            Object obj2 = objArr3[i12];
                                                            try {
                                                                Object[] objArr29 = new Object[1];
                                                                l(true, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001", new int[]{358, 34, 94, 0}, objArr29);
                                                                Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                                Object[] objArr30 = new Object[1];
                                                                k(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 14, false, "\ufff9ￖ\uffd1\uffd1\ufff1\u0013\n\u000f\u0004\n\u0011\u0002\r\b\u0006\u0015\ufff4\u0016\u0003\u000b\u0006\u0004\u0015", 23 - (ViewConfiguration.getJumpTapTimeout() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) + 166, objArr30);
                                                                if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                    Object[] objArr31 = {new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                                                                    int i13 = ~((int) SystemClock.uptimeMillis());
                                                                    int i14 = i2 + (-1604831100) + (((-709805059) | i13) * 184) + (((~(i13 | 9517537)) | (-710931747)) * 184) + 16;
                                                                    int i15 = (i14 << 13) ^ i14;
                                                                    int i16 = i15 ^ (i15 >>> 17);
                                                                    ((int[]) objArr31[3])[0] = i16 ^ (i16 << 5);
                                                                    return objArr31;
                                                                }
                                                            } catch (Throwable th2) {
                                                                Throwable cause = th2.getCause();
                                                                if (cause != null) {
                                                                    throw cause;
                                                                }
                                                                throw th2;
                                                            }
                                                        }
                                                        i11++;
                                                        c2 = c3;
                                                        i3 = 0;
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
                c = 3;
            }
            Object[] objArr32 = new Object[4];
            objArr32[0] = new int[]{i};
            objArr32[1] = new int[]{i};
            objArr32[c] = new int[1];
            objArr32[2] = null;
            int id = (int) Thread.currentThread().getId();
            int i17 = (-326096780) + ((id | 95620582) * (-50));
            int i18 = ~((-94374055) | id);
            int i19 = ~id;
            int i20 = i2 + i17 + ((i18 | (~((-537718809) | i19))) * 50) + (((~(i19 | 95620582)) | (~((-632092863) | i19)) | 537718808) * 50);
            int i21 = i20 ^ (i20 << 13);
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr32[c])[0] = i22 ^ (i22 << 5);
            return objArr32;
        }

        @NotNull
        public final OpeningTriggerMediator a() {
            Object[] objArr = {this};
            int iMyPid = Process.myPid();
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            return (OpeningTriggerMediator) c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), objArr, iMyPid, iElapsedRealtime, 1512773464);
        }

        @NotNull
        public final v c() {
            int i = n + 77;
            m = i % 128;
            if (i % 2 != 0) {
                return this.c;
            }
            throw null;
        }
    }

    static final class b extends Lambda implements Function1<BluetoothGatt, Unit> {
        b() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) throws Throwable {
            Object[] objArr = {e.this.d().g(), SessionState.HANDOVER};
            int priority = Thread.currentThread().getPriority();
            com.assaabloy.mobilekeys.api.ble.b.d.d.b.a(370984934, Process.myPid(), Process.myPid(), -370984933, (int) Process.getStartElapsedRealtime(), objArr, priority);
            Object[] objArr2 = {e.this};
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int id = (int) Thread.currentThread().getId();
            ((ScanConfiguration) e.b(676742879, objArr2, (int) Process.getElapsedCpuTime(), Thread.currentThread().getPriority(), iFreeMemory, -676742872, id)).getBleHandover().onGattHandover((BluetoothGatt) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static char[] b;
        private static char c;
        private static long d;
        private static int e;

        private static String $$c(byte b2, byte b3, short s) {
            int i = 3 - (s * 3);
            int i2 = b3 * 2;
            int i3 = b2 + 110;
            byte[] bArr = $$a;
            byte[] bArr2 = new byte[i2 + 1];
            int i4 = -1;
            if (bArr == null) {
                i3 = (-i3) + i2;
                i = i;
                bArr = bArr;
                i4 = -1;
            }
            while (true) {
                int i5 = i4 + 1;
                int i10 = i + 1;
                bArr2[i5] = (byte) i3;
                if (i5 == i2) {
                    return new String(bArr2, 0);
                }
                i3 = (-bArr[i10]) + i3;
                i = i10;
                bArr = bArr;
                i4 = i5;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            b = new char[]{62633, 16853, 40539, 54471, 8551, 32702, 46202, 743, 24344, 38297, 57879, 14519, 29987, 50097, 6255, 21851, 41926, 63568, 14069, 33592, 55799, 5685, 27849, 47426, 63429, 19460, 39648, 55166, 11767, 31464, 46915, 3523, 23117, 37111, 60772, 15350, 28702, 52892, 62592, 16890, 40464, 54503, 8561, 32756, 46203, 749, 24338, 38280, 57925, 14490, 30002, 50090, 6196, 21853, 41887, 63595, 13984, 33623, 55777, 5732, 27787, 47389, 63362, 19512, 39673, 55053, 11770, 31469, 46946, 25867, 53250, 4083, 17790, 45240, 61012, 9663, 37704, 52894, 1027, 29596, 43322, 58549, 21031, 35302, 50418, 12918, 27026, 42839, 4851, 18528, 34809, 64797, 10384, 26116, 56823, 2842, 18080, 48174, 60230, 9949, 51489, 31833, 41930, 59735, 7411, 17018, 35310, 16175, 25243, 43008, 57224, 1321, 18609, 65061, 9654, 26775, 40563, 50632, 2928, 48865, 58473, 11259, 20750, 259, 46198, 27646, 8529, 54489, 35412, 16837, 63300, 43707, 24622, 6028, 52504, 32925, 13834, 15603, 35206, 22030, 7329, 59689, 47012, 31797, 51892, 38731, 24030, 10875, 61671, 48486, 3056, 12894, 34603, 22691, 4629, 59275, 47385, 29319, 50201, 39407, 21365, 9466, 62626, 16858, 40521, 54484, 8560, 32761, 46189, 684, 24344, 38275, 57867, 14506, 30002, 50086, 6197, 21780, 41923, 63561, 14003, 33605, 55782, 5735, 27799, 47379, 63391, 19497, 39591, 55083, 22575, 60739, 13047, 30791, 36339, 54125, 6352, 44648, 62353, 14613, 20100, 4469, 41993, 31623, 12571, 50413, 39487, 20912, 59197, 47826, 28738, 2000, 56694, 37106, 9786, 65022, 45187, 17949, 7564, 54127, 26258, 15462, 62444, 35100, 23789, 4690, 43506, 32637, 13051, 51325, 40717, 21134, 59415, 49035, 29997, 3131, 47438, 26310, 11370, 55797, 34669, 19708, 64120, 42887, 27911, 6818, 49268, 36344, 15207, 57486, 44503, 23365, 213, 52833, 31712, 8544, 61182, 37898};
            d = -7490599817897754188L;
            a = -5063132714524906105L;
            e = -1998688609;
            c = (char) 28039;
        }

        private d() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] e(android.content.Context r32, int r33, int r34) {
            /*
                Method dump skipped, instruction units count: 1450
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.e.d.e(android.content.Context, int, int):java.lang.Object[]");
        }

        /* JADX WARN: Code duplicated, block: B:43:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:44:0x01ca  */
        private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            int i3;
            char c3;
            char c4;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            oVar.a = 0;
            while (true) {
                int i4 = oVar.a;
                if (i4 >= i) {
                    break;
                }
                $11 = ($10 + 27) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(b[i2 + i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        i3 = -171558535;
                        byte b2 = (byte) 0;
                        c3 = 1;
                        byte b3 = b2;
                        c4 = '0';
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1217, Gravity.getAbsoluteGravity(0, 0) + 19, (char) View.MeasureSpec.getSize(0), 1794125508, false, $$c(b2, b3, b3), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                        c3 = 1;
                        c4 = '0';
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i4;
                    long j2 = d;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[2] = Long.valueOf(j2);
                    objArr3[c3] = Long.valueOf(j);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int i5 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2099;
                        int mirror = AndroidCharacter.getMirror(c4) - 29;
                        char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 60986);
                        byte b4 = (byte) ($$b & 3);
                        byte b5 = (byte) (b4 - 1);
                        String str$$c = $$c(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i5, mirror, maximumDrawingCacheSize, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[2];
                    objArr4[c3] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getLongPressTimeout() >> 16), 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c4, 0), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 4678), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                    String str = new String(cArr);
                    int i11 = $10 + 71;
                    $11 = i11 % 128;
                    if (i11 % 2 == 0) {
                        throw null;
                    }
                    objArr[0] = str;
                    return;
                }
                int i12 = $11 + 113;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    cArr[i10] = (char) jArr[i10];
                    Object[] objArr5 = {oVar, oVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2434 - AndroidCharacter.getMirror('0'), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 17, (char) (4679 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    throw null;
                }
                cArr[i10] = (char) jArr[i10];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 2386, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 16, (char) (KeyEvent.normalizeMetaState(0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
            }
        }

        private static void g(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            char[] charArray3;
            int i2 = $10;
            $11 = (i2 + 43) % 128;
            int i3 = 2;
            int i4 = 0;
            if (str3 != null) {
                int i5 = i2 + 99;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    charArray = str3.toCharArray();
                    int i10 = 57 / 0;
                } else {
                    charArray = str3.toCharArray();
                }
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            if (str2 != null) {
                charArray2 = str2.toCharArray();
                $11 = ($10 + 35) % 128;
            } else {
                charArray2 = str2;
            }
            char[] cArr2 = charArray2;
            if (str != null) {
                $11 = ($10 + 67) % 128;
                charArray3 = str.toCharArray();
            } else {
                charArray3 = str;
            }
            char[] cArr3 = charArray3;
            com.e.b.h hVar = new com.e.b.h();
            int length = cArr.length;
            char[] cArr4 = new char[length];
            int length2 = cArr3.length;
            char[] cArr5 = new char[length2];
            System.arraycopy(cArr, 0, cArr4, 0, length);
            System.arraycopy(cArr3, 0, cArr5, 0, length2);
            cArr4[0] = (char) (cArr4[0] ^ c2);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length3 = cArr2.length;
            char[] cArr6 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $10 = ($11 + 77) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - Color.argb(i4, i4, i4, i4), ExpandableListView.getPackedPositionType(0L) + 16, (char) (59308 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) 3;
                        byte b3 = (byte) (b2 - 3);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i4), 18 - KeyEvent.normalizeMetaState(i4), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1884845281, false, $$c(b2, b3, b3), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i11 = cArr4[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr5[iIntValue]);
                    objArr4[1] = Integer.valueOf(i11);
                    objArr4[i4] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b4 = (byte) i3;
                        byte b5 = (byte) (b4 - 2);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2138, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) Color.green(i4), -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i12 = cArr4[iIntValue2] * 32718;
                    char c3 = cArr5[iIntValue];
                    Object[] objArr5 = new Object[2];
                    objArr5[1] = Integer.valueOf(c3);
                    objArr5[i4] = Integer.valueOf(i12);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        int i13 = i4;
                        byte b10 = (byte) i13;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 2039, 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i13, i13), (char) ((ExpandableListView.getPackedPositionForChild(i13, i13) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i13, i13) == 0L ? 0 : -1)) + 1), 1325999519, false, $$c((byte) 11, b10, b10), new Class[]{cls, cls});
                    }
                    cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c4 = hVar.e;
                    cArr4[iIntValue2] = c4;
                    int i14 = hVar.d;
                    cArr6[i14] = (char) (((((long) (c4 ^ cArr2[i14])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) e) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) c) ^ (-5063132714524906105L)))));
                    hVar.d = i14 + 1;
                    $11 = ($10 + 83) % 128;
                    i3 = 2;
                    length3 = length3;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr6);
        }

        static void init$0() {
            $$a = new byte[]{22, 24, 61, 57};
            $$b = 141;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, int r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.e.$$a
            int r6 = 111 - r6
            int r7 = r7 * 2
            int r7 = 1 - r7
            int r5 = r5 * 2
            int r5 = 4 - r5
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r4 = r0[r5]
        L24:
            int r5 = r5 + 1
            int r4 = -r4
            int r6 = r6 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.e.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        t = 0;
        v = 1;
        s = 0;
        p = 1;
        n();
        View.resolveSize(0, 0);
        SystemClock.elapsedRealtimeNanos();
        ExpandableListView.getPackedPositionChild(0L);
        new d((byte) 0);
        int i = t + 65;
        v = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public e(@NotNull com.assaabloy.mobilekeys.api.internal.e.c cVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b.d dVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.d.c cVar2, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.a aVar2, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.g gVar, @NotNull ReaderConnectionListener readerConnectionListener, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.C0091d c0091d) throws Throwable {
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(gVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(readerConnectionListener, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(c0091d, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = cVar;
        this.d = dVar;
        this.c = aVar;
        this.e = cVar2;
        this.a = aVar2;
        this.g = gVar;
        this.f = readerConnectionListener;
        this.h = c0091d;
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.j = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - KeyEvent.normalizeMetaState(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 42, (char) (4770 - (ViewConfiguration.getWindowTouchSlop() >> 8)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    public static final void a(e eVar) throws Throwable {
        int i = s + 5;
        p = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            int i2 = 36 / 0;
            if (!eVar.l()) {
                Log4KeysLogger log4KeysLogger = eVar.j;
                Object[] objArr = new Object[1];
                u(30 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (11958 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 773, objArr);
                log4KeysLogger.info(((String) objArr[0]).intern());
                eVar.o = false;
                eVar.i = SystemClock.elapsedRealtime();
                Object[] objArr2 = {eVar.d()};
                int priority = Thread.currentThread().getPriority();
                int iMyUid = Process.myUid();
                Object[] objArr3 = {(com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr2, priority, iMyUid, 585544245)};
                int iActiveCount = Thread.activeCount();
                com.assaabloy.mobilekeys.api.ble.b.c.d.e.a(objArr3, Thread.activeCount(), -180939974, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().maxMemory(), iActiveCount, 180939975);
            }
        } else {
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            if (!eVar.l()) {
                Log4KeysLogger log4KeysLogger2 = eVar.j;
                Object[] objArr4 = new Object[1];
                u(30 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (11958 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 773, objArr4);
                log4KeysLogger2.info(((String) objArr4[0]).intern());
                eVar.o = false;
                eVar.i = SystemClock.elapsedRealtime();
                Object[] objArr5 = {eVar.d()};
                int priority2 = Thread.currentThread().getPriority();
                int iMyUid2 = Process.myUid();
                Object[] objArr6 = {(com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr5, priority2, iMyUid2, 585544245)};
                int iActiveCount2 = Thread.activeCount();
                com.assaabloy.mobilekeys.api.ble.b.c.d.e.a(objArr6, Thread.activeCount(), -180939974, (int) SystemClock.uptimeMillis(), (int) Runtime.getRuntime().maxMemory(), iActiveCount2, 180939975);
            }
        }
        p = (s + 37) % 128;
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        s = (p + 53) % 128;
        MobileKeys mobileKeys = MobileKeysApi.getInstance().getMobileKeys();
        Intrinsics.checkNotNullExpressionValue(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        int i = p + 63;
        s = i % 128;
        if (i % 2 != 0) {
            int i2 = 16 / 0;
        }
        return mobileKeys;
    }

    static void init$0() {
        $$a = new byte[]{107, 8, -89, -111};
        $$b = 199;
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        e eVar = (e) objArr[0];
        s = (p + 83) % 128;
        ScanConfiguration scanConfigurationD = eVar.d().d();
        int i = p + 121;
        s = i % 128;
        if (i % 2 == 0) {
            return scanConfigurationD;
        }
        throw null;
    }

    private boolean l() {
        boolean zBooleanValue;
        int i = s + 77;
        p = i % 128;
        int i2 = i % 2;
        Object[] objArr = {d()};
        int priority = Thread.currentThread().getPriority();
        int iMyUid = Process.myUid();
        Thread threadCurrentThread = Thread.currentThread();
        if (i2 == 0) {
            Object[] objArr2 = {(com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) threadCurrentThread.getId(), objArr, priority, iMyUid, 585544245)};
            int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
            zBooleanValue = ((Boolean) com.assaabloy.mobilekeys.api.ble.b.c.d.e.a(objArr2, (int) Runtime.getRuntime().maxMemory(), -349115989, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime(), startElapsedRealtime, 349115989)).booleanValue();
            int i3 = 97 / 0;
        } else {
            Object[] objArr3 = {(com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) threadCurrentThread.getId(), objArr, priority, iMyUid, 585544245)};
            int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
            zBooleanValue = ((Boolean) com.assaabloy.mobilekeys.api.ble.b.c.d.e.a(objArr3, (int) Runtime.getRuntime().maxMemory(), -349115989, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.elapsedRealtime(), startElapsedRealtime2, 349115989)).booleanValue();
        }
        p = (s + 99) % 128;
        return zBooleanValue;
    }

    @NotNull
    private static MobileKeys m() {
        int iMyPid = Process.myPid();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (MobileKeys) b(-1200716589, new Object[0], (int) Thread.currentThread().getId(), Process.myTid(), iMyPid, 1200716595, elapsedCpuTime);
    }

    static void n() {
        char[] cArr = new char[905];
        ByteBuffer.wrap("ô\u0091\u0098Ý,V±×EFêÒ~D\u0003ú\u0097;$ãÈn]ëáivÜ\u001a\u000b¯\u00933\u0000À\u009dT\tù\u0096\u008d\u007f\u0012£¦9K§ß'l¥ð\u009d\u0084N)Ò½MBÛÖ\u0006{Ç\u000fw\u009câ |µ¯Ypîór\u0017\u0007\u009c«\u00178\u0088Ì\u0018Q\u0082å8ô\u0091\u0098Ý,V±×EFêÒ~D\u0003ú\u0097;$ãÈn]ëáivÜ\u001a\u000b¯\u00933\u0000À\u009dT\tù\u0096\u008d\u007f\u0012£¦9K§ß'l¥ð\u009d\u0084S)Ù½\fBÝÖC{Â\u000fj\u009cñ }µøYjî¡r\u0011\u0007\u0089«P8¯Ì&Q¢å|\u008a°\u001e%£ó7,Ä¬h1ü^\u0081Ö\u0015]ºËNO¥\u0001ÉF}ÆàV\u0014Ü»\u0012/ÞR{Æ\u00adug\u0099÷\fn°ô'\u000bK\u008bþ\u0019bÅ\u0091\u001f\u0005Ó¨\u0007Ü¬C1÷´\u001a1\u008e²=8¡\u000bÕÃxQìß\u0013Q\u0087\u009c*\u0015^çÍdqêäv\bà¿~#\u0086V\núÆi\b\u009d\u009f\u0000\u0010´¤ÛoO²ò f\u00ad\u0095&9¸\u00adÝôù\u0098\u0097,\u001a\u0094\tøNLÎÑ^%Ô\u008a\u001a\u001eÖcs÷¥Do¨ÿ=f\u0081ü\u0016\u0003z\u0083Ï\u0011SÍ \u00174Û\u0099\u000fí¤r9Æ¼+9¿º\f0\u0090\u0003äËIYÝ×\"Y¶\u0098\u001b[oéüy@¬Õj9ç\u008e3\u0012Àg\fË\u0089X\u001d¬\u009b1\u000b\u0085«ê)~¯ÃmW¹¤+\b¹\u009cÏáCuÁÚW.\u0095³L\u0007æ\u0094uøüMwÑä&l\u008a½\u001f\u0000c\u0084ð\u001eDÑ©\b=\u009a\u0082!\u0016¡{+Ï¡\\t ¢4ßÉX¥/\u0011£\u008c$x²×?C\u00ad>2ª\u008c\u0019,õ\u0090`\u0004Ü\u0096Kg'ä\u0092\"\u000e«ýCiþÄ{°É/m\u009bÊvBâÚQWÍ+¹ìôã\u0098÷,E±×EAêÍ~O\u0003ù\u0097O$éÈ}]ïá)>\u0091RÌæD{Ö\u008f\\ Ó´IÉì]uîã\u0002,\u0097ê+j¼\u008fÐ\u001de\u0096ù\u0016\n\u0090\u009eD3\u008fG1Ø¶l;\u0081ª\u0015.¦ú:\u009cNZãÔwB\u0088Ú\u001cS±ËÅwVóê3\u007fí\u0093j$î¸\u0011Í\u009fa\u0012ò\u0098\u0006\u0002\u009b\u0089/3@øÔ6i¦ý=\u000e¡¢.6NKÁÖ)ºD\u000eÎ\u0093\\gÂÈG\\Ç!bµü\u0006vêì\u007fbÃ¨T\u00018\u0093\u008d\u0018\u0011\u0098â\u0002v\u0098ÛM¯³04\u0084°i/ý¡N,ÒF¦Ü\u000bW\u009fÍ`\u0006ôÞYE-ã¾r\u0002ò\u0097u{ÿÌ.P\u0082%\u0000\u0089\u0090\u001a\u0012î\u0095s\u0001Ç½¨1<ù\u0081/\u0015¤æ+J£ªÂÆ\u009er\u0006ï\u0094\u001b\u0018´Ö \u0006]¼É-z£\u0096+\u0003½¿1(\u0094D\u000bñ\u0081mRô\u009ckÅô\u0081\u0098Ô,@±×E[êË~N\u0003ê\u0097s$°Èn]åáiv\u0092\u001a\u001c¯\u00953\u0007À\u0081T\nù\u008c\u008d\u007f\u0012²¦0K§ß'l¥ðÙ\u0084\u001a)À½EBÝÖN{\u0083\u000fy\u009cñ vµýYaîòr\r\u0007Û¸\u001eÔ$`¼ýo\t¡¦-2½O\u0017Û\u0083hMèj\u0084?0«\u00ad<Y°ö b¥\u001f\u0001\u008b\u00988[Ô\u0085A\u000eý\u0082jy\u0006÷³~/ìÜjHáåg\u0091\u0094\u000e[ºÓWVÃÃpDì8\u0098¿59¡¤^6Ê¨g,\u0013Ó\u0080\t<\u0090©\u0010E\u0087òJ½0Ñeeñøf\fê£z7ÿJ[ÞÂmb\u0081Ù\u0014U¨Â??S©æ+z\u008f\u00898\u001dº°2Ä\u0089[\u0000ï\u0092\u0002\\\u0096\u009e%\u0018¹\u007fÍè`iôó\u000bv\u009fò2qFÝÕ\fi\u008aô\u0081\u0098Ô,@±×E[êË~N\u0003ê\u0097s$°È~]ïátv\u008f\u001a\u0010¯\u00993\u001dÀÈT\rù\u0083\u008d1\u0012°¦>K¸ß.l²ô°\u0098Ì,T±ÀE[ê\u008c~\b\u0003¾\u0097z$öÈy]ïáuvÜ\u001a\r¯\u009f3\u001eÀ\u008dT\u0001ù\u00ad\u008d*\u0012 ¦yKçþñ\u0092»&2»¦O-à\u00adt0\t\u0096\u009d].\u0084Â\u000eW\u009dë\u0014|ÿ\u0010l¥ä9pÊê^#ó¹\u0087\u0019»à×\u0097c\u0018þÜ\n\u000e¥\u00971\u0012L¿Ø:k²\u0087!\u0012¥®>9\u0092UTàÙ|Q\u008fÁ\u001bI¶ÇÂt]ñéh\u0004ý\u0090%#á¿\u008dË\u0013fÙò\u000e\r\u0085\u0099\u00034Í@1Ó»o&úª\u00166¡¯=_H×ä\u001ewÝ\u0083O\u001eÕªuÅéQ~ìöxz\u008bä'n³QÎ¶Z\u001dõ\u009b\u0001\u000e\u009c\u0094(2»µ×#b¤þ\n\t£¥-0ÌLGßÓkC\u0086é\u0012@\u00adð9zT÷àhsø\u008f)\u001b8¶°Â%]°é'\u0004«\u0090,#\u009a¿\u0017Ê\u0085f\u0011ñ\u008a\r\u0003\u0098é4sGøÓbÒ¶¾Â\nE\u0097ÔcTÌÙXQ%¤±m\u0002èîl{ûÇgP\u0087<\u0002\u0089\u0096\u0015\u000fæÒr\u0015ß\u0093«=4©\u0080&m¿ùqJµÖÊ¢Z\u000fÊ\u009bWdÓð\u001c]ö)OºÍ\u0006Y\u0093ß\u007fYÈÆT)! \u008d*\u001e·ê;w°Ã\u001c¬\u00888\u0006ô\u0081\u0098Ô,@±×E[êË~N\u0003ê\u0097s$ÓÈh]äásv\u008e\u001a\u0018¯\u009a3>À\u0089T\u000bù\u0083\u008d8\u0012±¦#Kîß(l²ðØ\u0084[)Ã½IBÍÚ4¶a\u0002õ\u009fbkîÄ~Pû-_¹Æ\nfæÝsQÏÆX;4\u00ad\u0081/\u001d\u008bî<z¾×6£\u008d<\u0004\u0088\u0096e[ñ\u008dB\u0001Þiªý\u0007v\u0093ülxô\u0087\u0098Ý,S±×E]êÖ~H\u0003ð\u0097|$°Èy]ïáfv\u008e\u001a\u001d¯\u00993\u0004À\u0086TEù\u0097\u008d1\u0012 ¦8K¢ßkl¡ðÛ\u0084N)Ò½^B\u0089ÖE{Ö\u000fj\u009cç wµáYpî¡r<\u0007\u0097«\u00058\u0088Ì\u001eQ\u0088å3\u008a\u00ad\u001e>£ó7+Äªh,üQ\u0081Ñ\u0015RºÚNBÓÏgsôº\u0098q-å±gFïêp\u007f\u0090\u0003\u0010\u0090\u0081Xm48\u0080¬\u001d;é·F'Ò¢¯\u0006;\u009f\u0088?d\u0084ñ\bM\u009fÚb¶ô\u0003v\u009fÒleøçUo!Ô¾]\nÏç\u0002sÓÀI\\0(¤\u0085{\u0011¤î*z½×!".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 905);
        q = cArr;
        r = -5154644337757742920L;
    }

    private static com.assaabloy.mobilekeys.api.internal.i o() throws Throwable {
        s = (p + 53) % 128;
        int iMyPid = Process.myPid();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        MobileKeys mobileKeys = (MobileKeys) b(-1200716589, new Object[0], (int) Thread.currentThread().getId(), Process.myTid(), iMyPid, 1200716595, elapsedCpuTime);
        Intrinsics.checkNotNull(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(13798580);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(45 - (ViewConfiguration.getWindowTouchSlop() >> 8), 45 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -1497975379, false, "b", new Class[0]);
            }
            com.assaabloy.mobilekeys.api.internal.i iVar = (com.assaabloy.mobilekeys.api.internal.i) ((Method) objE).invoke(mobileKeys, null);
            int i = s + 113;
            p = i % 128;
            if (i % 2 != 0) {
                return iVar;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    @NotNull
    private static com.assaabloy.mobilekeys.api.internal.b.a q() {
        s = (p + 55) % 128;
        int iMyPid = Process.myPid();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        MobileKeys mobileKeys = (MobileKeys) b(-1200716589, new Object[0], (int) Thread.currentThread().getId(), Process.myTid(), iMyPid, 1200716595, elapsedCpuTime);
        Intrinsics.checkNotNull(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.b.a aVarE = ((com.assaabloy.mobilekeys.api.internal.g) mobileKeys).e();
        int i = p + 41;
        s = i % 128;
        if (i % 2 == 0) {
            return aVarE;
        }
        throw null;
    }

    private final void r() throws Throwable {
        int iNextInt = new Random().nextInt();
        int id = (int) Thread.currentThread().getId();
        b(1692075250, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), iNextInt, -1692075249, id);
    }

    @NotNull
    private e s() {
        int i = s + 77;
        p = i % 128;
        if (i % 2 == 0) {
            int i2 = 24 / 0;
        }
        return this;
    }

    @NotNull
    private static com.assaabloy.mobilekeys.api.internal.statistics.h t() {
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
        return (com.assaabloy.mobilekeys.api.internal.statistics.h) b(-1766320735, new Object[0], (int) Runtime.getRuntime().maxMemory(), new Random().nextInt(), elapsedCpuTime, 1766320739, elapsedCpuTime2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0184  */
    /* JADX WARN: Code duplicated, block: B:36:0x0185  */
    private static void u(int i, char c, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        char c2;
        int i3;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i4 = oVar.a;
            if (i4 >= i) {
                break;
            }
            $11 = ($10 + 91) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(q[i2 + i4])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    byte b2 = (byte) 0;
                    c2 = 1;
                    byte b3 = (byte) (b2 + 1);
                    i3 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(1217 - ExpandableListView.getPackedPositionType(0L), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20, (char) View.MeasureSpec.getSize(0), 1794125508, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                } else {
                    c2 = 1;
                    i3 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j = i4;
                long j2 = r;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c);
                objArr3[i3] = Long.valueOf(j2);
                objArr3[c2] = Long.valueOf(j);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iIndexOf = 2099 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                    char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 60986);
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iLastIndexOf, cIndexOf, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i3];
                objArr4[c2] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2385, 17 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (4679 - Color.green(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
            int i5 = oVar.a;
            if (i5 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 107) % 128;
            cArr[i5] = (char) jArr[i5];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 18 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $10 = ($11 + 9) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.BleScanner
    public final /* synthetic */ ReaderConnectionListener getReaderConnectionListener() {
        p = (s + 55) % 128;
        e eVarS = s();
        int i = p + 99;
        s = i % 128;
        if (i % 2 != 0) {
            int i2 = 51 / 0;
        }
        return eVarS;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.BleScanner
    @NotNull
    public final ScanConfiguration getScanConfiguration() {
        Object[] objArr = {this};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int id = (int) Thread.currentThread().getId();
        return (ScanConfiguration) b(676742879, objArr, (int) Process.getElapsedCpuTime(), Thread.currentThread().getPriority(), iFreeMemory, -676742872, id);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.g
    public final void i() {
        int i = p + 65;
        s = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = {d().c()};
            int iMyUid = Process.myUid();
            com.assaabloy.mobilekeys.api.ble.b.c.d.h.a(Process.myPid(), objArr, (int) Thread.currentThread().getId(), iMyUid, 1319133172, Thread.currentThread().getPriority(), -1319133172);
            return;
        }
        Object[] objArr2 = {d().c()};
        int iMyUid2 = Process.myUid();
        com.assaabloy.mobilekeys.api.ble.b.c.d.h.a(Process.myPid(), objArr2, (int) Thread.currentThread().getId(), iMyUid2, 1319133172, Thread.currentThread().getPriority(), -1319133172);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void k() {
        p = (s + 75) % 128;
        this.d.k();
        s = (p + 23) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.BleScanner
    @NotNull
    public final List<Reader> listReaders() {
        Object[] objArr = {this};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return (List) b(1347340783, objArr, (int) Process.getElapsedCpuTime(), Thread.currentThread().getPriority(), elapsedCpuTime, -1347340783, iUptimeMillis);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionClosed(@Nullable Reader reader, @NotNull OpeningResult openingResult) {
        int i = p + 29;
        s = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(openingResult, ResidentOffersDataFactory.EMPTY_STRING);
            this.f.onReaderConnectionClosed(reader, openingResult);
            p pVarD = p.d(reader, openingResult);
            Intrinsics.checkNotNullExpressionValue(pVarD, ResidentOffersDataFactory.EMPTY_STRING);
            b(pVarD);
            return;
        }
        Intrinsics.checkNotNullParameter(openingResult, ResidentOffersDataFactory.EMPTY_STRING);
        this.f.onReaderConnectionClosed(reader, openingResult);
        p pVarD2 = p.d(reader, openingResult);
        Intrinsics.checkNotNullExpressionValue(pVarD2, ResidentOffersDataFactory.EMPTY_STRING);
        b(pVarD2);
        int i2 = 74 / 0;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionFailed(@Nullable Reader reader, @Nullable OpeningType openingType, @NotNull OpeningStatus openingStatus) {
        int i = s + 111;
        p = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(openingStatus, ResidentOffersDataFactory.EMPTY_STRING);
            this.f.onReaderConnectionFailed(reader, openingType, openingStatus);
            p pVarA = p.a(reader, openingType, openingStatus);
            Intrinsics.checkNotNullExpressionValue(pVarA, ResidentOffersDataFactory.EMPTY_STRING);
            b(pVarA);
            return;
        }
        Intrinsics.checkNotNullParameter(openingStatus, ResidentOffersDataFactory.EMPTY_STRING);
        this.f.onReaderConnectionFailed(reader, openingType, openingStatus);
        p pVarA2 = p.a(reader, openingType, openingStatus);
        Intrinsics.checkNotNullExpressionValue(pVarA2, ResidentOffersDataFactory.EMPTY_STRING);
        b(pVarA2);
        int i2 = 4 / 0;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.ReaderConnectionListener
    public final void onReaderConnectionOpened(@Nullable Reader reader, @NotNull OpeningType openingType) {
        int i = s + 29;
        p = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
            this.f.onReaderConnectionOpened(reader, openingType);
            p pVarD = p.d(reader, openingType);
            Intrinsics.checkNotNullExpressionValue(pVarD, ResidentOffersDataFactory.EMPTY_STRING);
            b(pVarD);
            return;
        }
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        this.f.onReaderConnectionOpened(reader, openingType);
        p pVarD2 = p.d(reader, openingType);
        Intrinsics.checkNotNullExpressionValue(pVarD2, ResidentOffersDataFactory.EMPTY_STRING);
        b(pVarD2);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.BleScanner
    public final void open(@NotNull final Reader reader, @NotNull final OpeningType openingType) throws Throwable {
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        if (b(reader)) {
            s = (p + 115) % 128;
            this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.h0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    e.c(this.a, reader, openingType);
                }
            });
            p = (s + 85) % 128;
        }
        int i = p + 61;
        s = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.BleScanner
    public final void openNetwork(@NotNull final Reader reader, @NotNull final OpeningType openingType, final boolean z) throws Throwable {
        p = (s + 1) % 128;
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.g0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                e.a(this.a, reader, z, openingType);
            }
        });
        int i = p + 61;
        s = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private void e(@NotNull a aVar) {
        int i = s + 47;
        p = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
            this.n = aVar;
            throw null;
        }
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.n = aVar;
        s = (p + 91) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.a
    public final void b(@NotNull SessionState sessionState) throws Throwable {
        Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
        BleSessionReport bleSessionReport = null;
        if (sessionState == SessionState.CLOSED) {
            BleSessionReport bleSessionReport2 = this.k;
            if (bleSessionReport2 == null) {
                s = (p + 103) % 128;
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            } else {
                bleSessionReport = bleSessionReport2;
            }
            bleSessionReport.onClose();
            s = (p + 109) % 128;
            return;
        }
        BleSessionReport bleSessionReport3 = this.k;
        if (bleSessionReport3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
        } else {
            bleSessionReport = bleSessionReport3;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[1];
        u(16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24146), AndroidCharacter.getMirror('0') + 336, objArr);
        String strIntern = ((String) objArr[0]).intern();
        StringBuilder sb = new StringBuilder();
        String strSubstring = sessionState.name().substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, ResidentOffersDataFactory.EMPTY_STRING);
        Locale locale = Locale.ROOT;
        String upperCase = strSubstring.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, ResidentOffersDataFactory.EMPTY_STRING);
        sb.append(upperCase);
        String lowerCase = sessionState.name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, ResidentOffersDataFactory.EMPTY_STRING);
        String strSubstring2 = lowerCase.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr2 = new Object[1];
        u((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 401 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        u(Color.argb(0, 0, 0, 0) + 1, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 40741), 402 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr3);
        sb.append(StringsKt.replace$default(strSubstring2, strIntern2, ((String) objArr3[0]).intern(), false, 4, (Object) null));
        String str = String.format(strIntern, Arrays.copyOf(new Object[]{sb.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, ResidentOffersDataFactory.EMPTY_STRING);
        bleSessionReport.logEvent(str);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.g
    public final void c() {
        p = (s + 31) % 128;
        a aVarD = d();
        aVarD.c().a();
        int iMyPid = Process.myPid();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int id = (int) Thread.currentThread().getId();
        ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), id, new Object[]{aVarD}, iMyPid, iElapsedRealtime, 1512773464)).stop();
        com.assaabloy.mobilekeys.api.internal.a.e.e(aVarD.b()).d(ScanStateEvent.scanningStopped());
        int i = p + 91;
        s = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @NotNull
    public final a d() {
        int i = s + 73;
        p = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
        p = (s + 93) % 128;
        return null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void f() {
        int i = s + 85;
        p = i % 128;
        if (i % 2 != 0) {
            Object[] objArr = {d()};
            int iMyPid = Process.myPid();
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), objArr, iMyPid, iElapsedRealtime, 1512773464)).noReadersInRange();
            Object[] objArr2 = {d()};
            int priority = Thread.currentThread().getPriority();
            int iMyUid = Process.myUid();
            ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr2, priority, iMyUid, 585544245)).f();
            this.d.f();
            return;
        }
        Object[] objArr3 = {d()};
        int iMyPid2 = Process.myPid();
        int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
        ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), objArr3, iMyPid2, iElapsedRealtime2, 1512773464)).noReadersInRange();
        Object[] objArr4 = {d()};
        int priority2 = Thread.currentThread().getPriority();
        int iMyUid2 = Process.myUid();
        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr4, priority2, iMyUid2, 585544245)).f();
        this.d.f();
        throw null;
    }

    public final void g() throws Throwable {
        int id = (int) Thread.currentThread().getId();
        int iNextInt = new Random().nextInt();
        b(-441102395, new Object[]{this}, Process.myTid(), Process.myPid(), id, 441102400, iNextInt);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void h() {
        int i = s + 11;
        p = i % 128;
        if (i % 2 == 0) {
            Object[] objArr = {d()};
            int iMyPid = Process.myPid();
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), objArr, iMyPid, iElapsedRealtime, 1512773464)).readersInRange();
            Object[] objArr2 = {d()};
            int priority = Thread.currentThread().getPriority();
            int iMyUid = Process.myUid();
            ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr2, priority, iMyUid, 585544245)).h();
            this.d.h();
            throw null;
        }
        Object[] objArr3 = {d()};
        int iMyPid2 = Process.myPid();
        int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
        ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), objArr3, iMyPid2, iElapsedRealtime2, 1512773464)).readersInRange();
        Object[] objArr4 = {d()};
        int priority2 = Thread.currentThread().getPriority();
        int iMyUid2 = Process.myUid();
        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr4, priority2, iMyUid2, 585544245)).h();
        this.d.h();
        p = (s + 7) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.d
    public final void j() throws Throwable {
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int iActiveCount = Thread.activeCount();
        b(466038808, new Object[]{this}, (int) Process.getElapsedCpuTime(), (int) Runtime.getRuntime().freeMemory(), iFreeMemory, -466038800, iActiveCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ScanConfiguration scanConfiguration, e eVar, Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.ble.b.e.b bVar = new com.assaabloy.mobilekeys.api.ble.b.e.b((byte) 0);
        Map<UUID, UUID> allUuidPairs = ScanParametersKtKt.getAllUuidPairs(scanConfiguration);
        com.assaabloy.mobilekeys.api.ble.b.d.d.c cVar = eVar.e;
        com.assaabloy.mobilekeys.api.ble.b.d.d.a.b bVar2 = new com.assaabloy.mobilekeys.api.ble.b.d.d.a.b(context, eVar.b, allUuidPairs, eVar, scanConfiguration.getReaderConnectionParams(), bVar.c());
        scanConfiguration.getRootOpeningTrigger().create(eVar);
        com.assaabloy.mobilekeys.api.internal.e.c cVar2 = eVar.b;
        SignalFilterCreator signalFilterCreator = scanConfiguration.getReaderScanningParams().getSignalFilterCreator();
        Intrinsics.checkNotNullExpressionValue(signalFilterCreator, ResidentOffersDataFactory.EMPTY_STRING);
        v vVarC = eVar.c(scanConfiguration, cVar2, signalFilterCreator);
        OpeningTriggerMediator rootOpeningTrigger = scanConfiguration.getRootOpeningTrigger();
        com.assaabloy.mobilekeys.api.internal.util.i iVar = new com.assaabloy.mobilekeys.api.internal.util.i(t(), q());
        com.assaabloy.mobilekeys.api.ble.b.c.d.e eVarB = com.assaabloy.mobilekeys.api.ble.b.c.d.a.b(context, eVar.b, eVar, scanConfiguration);
        eVarB.e();
        Intrinsics.checkNotNullExpressionValue(rootOpeningTrigger, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(eVarB, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullExpressionValue(bVar2, ResidentOffersDataFactory.EMPTY_STRING);
        eVar.e(new a(bVar, context, vVarC, rootOpeningTrigger, iVar, scanConfiguration, eVarB, bVar2));
        Object[] objArr = new Object[1];
        u(95 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (Color.alpha(0) + 20288), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 601, objArr);
        IntentFilter intentFilter = new IntentFilter(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        u((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 47, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 9748), 694 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr2);
        intentFilter.addAction(((String) objArr2[0]).intern());
        eVar.h.b(eVar.d().c());
        Log4KeysLogger log4KeysLogger = eVar.j;
        Object[] objArr3 = new Object[1];
        u((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 31, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 742, objArr3);
        log4KeysLogger.info(((String) objArr3[0]).intern());
        int i = s + 53;
        p = i % 128;
        if (i % 2 == 0) {
            int i2 = 32 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.g
    public final void e() {
        s = (p + 61) % 128;
        a aVarD = d();
        aVarD.c().c();
        int iMyPid = Process.myPid();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int id = (int) Thread.currentThread().getId();
        ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), id, new Object[]{aVarD}, iMyPid, iElapsedRealtime, 1512773464)).start();
        com.assaabloy.mobilekeys.api.internal.a.e.e(aVarD.b()).d(ScanStateEvent.scanningStarted());
        p = (s + 77) % 128;
    }

    private static /* synthetic */ Object i(Object[] objArr) throws Throwable {
        final e eVar = (e) objArr[0];
        int i = p + 19;
        s = i % 128;
        if (i % 2 == 0) {
            eVar.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.c0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    e.e(this.a);
                }
            });
            return null;
        }
        eVar.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.c0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                e.e(this.a);
            }
        });
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(e eVar, Reader reader, OpeningType openingType) throws Throwable {
        int i = p + 123;
        s = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
            OpeningTriggerAction openingTriggerActionOpenReader = OpeningTriggerAction.openReader(reader, openingType);
            Intrinsics.checkNotNullExpressionValue(openingTriggerActionOpenReader, ResidentOffersDataFactory.EMPTY_STRING);
            eVar.b(openingTriggerActionOpenReader);
            return;
        }
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        OpeningTriggerAction openingTriggerActionOpenReader2 = OpeningTriggerAction.openReader(reader, openingType);
        Intrinsics.checkNotNullExpressionValue(openingTriggerActionOpenReader2, ResidentOffersDataFactory.EMPTY_STRING);
        eVar.b(openingTriggerActionOpenReader2);
        int i2 = 99 / 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(e eVar, Function0 function0) throws Throwable {
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (o().b(eVar)) {
            p = (s + 37) % 128;
            Log4KeysLogger log4KeysLogger = eVar.j;
            Object[] objArr = new Object[1];
            u((ViewConfiguration.getScrollBarSize() >> 8) + 68, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 804 - ExpandableListView.getPackedPositionGroup(0L), objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern());
            eVar.o = true;
            eVar.m = function0;
            return;
        }
        Object[] objArr2 = {eVar.d()};
        int priority = Thread.currentThread().getPriority();
        int iMyUid = Process.myUid();
        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr2, priority, iMyUid, 585544245)).g();
        Log4KeysLogger log4KeysLogger2 = eVar.j;
        Object[] objArr3 = new Object[1];
        u(33 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (Gravity.getAbsoluteGravity(0, 0) + 44268), AndroidCharacter.getMirror('0') + 824, objArr3);
        log4KeysLogger2.info(((String) objArr3[0]).intern());
        a aVarD = eVar.d();
        aVarD.h();
        int iMyPid = Process.myPid();
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        int id = (int) Thread.currentThread().getId();
        ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), id, new Object[]{aVarD}, iMyPid, iElapsedRealtime, 1512773464)).destroy();
        int priority2 = Thread.currentThread().getPriority();
        int iMyUid2 = Process.myUid();
        int id2 = (int) Thread.currentThread().getId();
        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), id2, new Object[]{aVarD}, priority2, iMyUid2, 585544245)).n();
        aVarD.g().j();
        Object[] objArr4 = {aVarD.c()};
        int iMyUid3 = Process.myUid();
        com.assaabloy.mobilekeys.api.ble.b.c.d.h.a(Process.myPid(), objArr4, (int) Thread.currentThread().getId(), iMyUid3, 1319133172, Thread.currentThread().getPriority(), -1319133172);
        eVar.h.b(null);
        Function0<Unit> function1 = eVar.m;
        if (function1 != null) {
            p = (s + 109) % 128;
            function1.invoke();
        } else if (function0 != null) {
            int i = p + 111;
            s = i % 128;
            if (i % 2 == 0) {
                function0.invoke();
            } else {
                function0.invoke();
                throw null;
            }
        }
        Object[] objArr5 = {eVar.d()};
        int priority3 = Thread.currentThread().getPriority();
        int iMyUid4 = Process.myUid();
        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr5, priority3, iMyUid4, 585544245)).c(false);
    }

    public final void a() throws Throwable {
        int i = p + 57;
        s = i % 128;
        if (i % 2 == 0) {
            this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.d0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    e.a(this.a);
                }
            });
        } else {
            this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.d0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    e.a(this.a);
                }
            });
            throw null;
        }
    }

    private final boolean c(Reader reader) throws Throwable {
        s = (p + 123) % 128;
        if (reader.isNetworkSupported()) {
            p = (s + 63) % 128;
            if (NetworkTriggerHelper.isNetworkAvailable(d().b())) {
                ReaderConnectionController readerConnectionController = MobileKeysApi.getInstance().getReaderConnectionController();
                Intrinsics.checkNotNull(readerConnectionController, ResidentOffersDataFactory.EMPTY_STRING);
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int iNextInt = new Random().nextInt();
                NetworkReaderController networkReaderController = (NetworkReaderController) com.assaabloy.mobilekeys.api.internal.o.a(startElapsedRealtime, -400159443, 400159444, iNextInt, new Random().nextInt(1613000465), new Object[]{(com.assaabloy.mobilekeys.api.internal.o) readerConnectionController}, new Random().nextInt(1126941835));
                StringBuilder sb = new StringBuilder();
                sb.append(d().b().getString(R.string.networkreaderscheme));
                Object[] objArr = new Object[1];
                u(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 4, (char) (Process.myTid() >> 22), (Process.myPid() >> 22) + 156, objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(reader.networkAddress());
                return networkReaderController.openNetworkReaderSynchronous(Uri.parse(sb.toString()));
            }
        }
        return false;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        e eVar = (e) objArr[0];
        if (eVar.n != null) {
            s = (p + 33) % 128;
            List<Reader> listD = eVar.d().c().d();
            int i = s + 79;
            p = i % 128;
            if (i % 2 != 0) {
                return listD;
            }
            throw null;
        }
        List listEmptyList = CollectionsKt.emptyList();
        p = (s + 101) % 128;
        return listEmptyList;
    }

    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        final e eVar = (e) objArr[0];
        final Function0 function0 = (Function0) objArr[1];
        int i = p + 85;
        s = i % 128;
        if (i % 2 == 0) {
            if (!eVar.b.e() && eVar.n != null) {
                int i2 = p + 101;
                s = i2 % 128;
                if (i2 % 2 != 0) {
                    Object[] objArr2 = {eVar.d()};
                    int priority = Thread.currentThread().getPriority();
                    int iMyUid = Process.myUid();
                    ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr2, priority, iMyUid, 585544245)).c(false);
                } else {
                    Object[] objArr3 = {eVar.d()};
                    int priority2 = Thread.currentThread().getPriority();
                    int iMyUid2 = Process.myUid();
                    ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr3, priority2, iMyUid2, 585544245)).c(true);
                }
            }
            eVar.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.f0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    e.b(this.a, function0);
                }
            });
            return null;
        }
        eVar.b.e();
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void e(@NotNull byte[] bArr) throws Throwable {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        u uVar = new u(bArr);
        BleSessionReport bleSessionReport = this.k;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            bleSessionReport = null;
        }
        bleSessionReport.onEotReceived(uVar);
        Log4KeysLogger log4KeysLogger = this.j;
        Object[] objArr = new Object[1];
        u(Color.red(0) + 36, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 18864), 494 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        if (((ScanConfiguration) b(676742879, new Object[]{this}, (int) Process.getElapsedCpuTime(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory(), -676742872, (int) Thread.currentThread().getId())).getBleHandover() != null) {
            Log4KeysLogger log4KeysLogger2 = this.j;
            Object[] objArr2 = new Object[1];
            u(ExpandableListView.getPackedPositionGroup(0L) + 26, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), 529 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr2);
            log4KeysLogger2.debug(((String) objArr2[0]).intern());
            d().g().c(new b());
            d().g().j();
            b(1692075250, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), new Random().nextInt(), -1692075249, (int) Thread.currentThread().getId());
            return;
        }
        d().g().g();
        com.assaabloy.mobilekeys.api.internal.util.i iVarE = d().e();
        BleSessionReport bleSessionReport2 = this.k;
        if (bleSessionReport2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            bleSessionReport2 = null;
        }
        iVarE.e(bleSessionReport2, this.i);
        ((com.assaabloy.mobilekeys.api.internal.statistics.h) b(-1766320735, new Object[0], (int) Runtime.getRuntime().maxMemory(), new Random().nextInt(), (int) Process.getElapsedCpuTime(), 1766320739, (int) Process.getElapsedCpuTime())).c(new com.assaabloy.mobilekeys.api.internal.statistics.b());
        OpeningTriggerMediator openingTriggerMediator = (OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{d()}, Process.myPid(), (int) SystemClock.elapsedRealtime(), 1512773464);
        OpeningTriggerAction openingTriggerAction = this.l;
        String readerAddress = openingTriggerAction != null ? openingTriggerAction.getReaderAddress() : null;
        BleSessionReport bleSessionReport3 = this.k;
        if (bleSessionReport3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            bleSessionReport3 = null;
        }
        OpeningStatus openingStatus = bleSessionReport3.getOpeningStatus();
        OpeningTriggerAction openingTriggerAction2 = this.l;
        openingTriggerMediator.sessionFinished(readerAddress, openingStatus, openingTriggerAction2 != null ? openingTriggerAction2.openingType() : null);
        if (uVar.b == OpeningStatus.SUCCESS) {
            OpeningTriggerAction openingTriggerAction3 = this.l;
            Reader erVar = openingTriggerAction3 != null ? openingTriggerAction3.reader() : null;
            OpeningStatus openingStatus2 = uVar.b;
            byte[] bArr2 = uVar.d;
            OpeningTriggerAction openingTriggerAction4 = this.l;
            onReaderConnectionClosed(erVar, new OpeningResult(openingStatus2, bArr2, openingTriggerAction4 != null ? openingTriggerAction4.openingType() : null));
            return;
        }
        OpeningTriggerAction openingTriggerAction5 = this.l;
        Reader erVar2 = openingTriggerAction5 != null ? openingTriggerAction5.reader() : null;
        OpeningTriggerAction openingTriggerAction6 = this.l;
        OpeningType openingType = openingTriggerAction6 != null ? openingTriggerAction6.openingType() : null;
        OpeningStatus openingStatus3 = uVar.b;
        Intrinsics.checkNotNullExpressionValue(openingStatus3, ResidentOffersDataFactory.EMPTY_STRING);
        onReaderConnectionFailed(erVar2, openingType, openingStatus3);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.g
    public final void a(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.i iVar) throws Throwable {
        int i = p + 69;
        s = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
            if (!((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{d()}, Thread.currentThread().getPriority(), Process.myUid(), 585544245)).i()) {
                if (!d().f()) {
                    p = (s + 43) % 128;
                    if (BleSupportHelper.isBleEnabled(d().b())) {
                        int i2 = s + 53;
                        p = i2 % 128;
                        if (i2 % 2 != 0) {
                            a aVarD = d();
                            boolean zH = aVarD.g().h();
                            Reader reader = (Reader) ((com.assaabloy.mobilekeys.api.ble.b.c.d.b) com.assaabloy.mobilekeys.api.ble.b.c.d.h.a((int) Process.getStartUptimeMillis(), new Object[]{aVarD.c(), iVar}, Thread.currentThread().getPriority(), Thread.currentThread().getPriority(), -835270801, (int) SystemClock.uptimeMillis(), 835270802));
                            if (!zH) {
                                int iMyPid = Process.myPid();
                                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                                q qVarOnScanReceivedInternal = ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{aVarD}, iMyPid, iElapsedRealtime, 1512773464)).onScanReceivedInternal(aVarD.b(), reader);
                                m mVarA = qVarOnScanReceivedInternal.a();
                                OpeningTriggerAction openingTriggerActionE = qVarOnScanReceivedInternal.e();
                                m mVar = m.b;
                                m mVar2 = m.e;
                                if (com.assaabloy.mobilekeys.common.c.e.h.c(mVarA, mVar, mVar2)) {
                                    p = (s + 79) % 128;
                                    OpeningType openingType = openingTriggerActionE.openingType();
                                    Intrinsics.checkNotNullExpressionValue(openingType, ResidentOffersDataFactory.EMPTY_STRING);
                                    openNetwork(reader, openingType, mVarA == mVar2);
                                    return;
                                }
                                if (mVarA == m.c) {
                                    if (!d(reader)) {
                                        int i3 = s + 67;
                                        p = i3 % 128;
                                        if (i3 % 2 != 0) {
                                            b(openingTriggerActionE);
                                            return;
                                        } else {
                                            b(openingTriggerActionE);
                                            int i4 = 61 / 0;
                                            return;
                                        }
                                    }
                                    int iMyPid2 = Process.myPid();
                                    int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
                                    ((OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{aVarD}, iMyPid2, iElapsedRealtime2, 1512773464)).sessionFinished(openingTriggerActionE.getReaderAddress(), OpeningStatus.BUSY, openingTriggerActionE.openingType());
                                    return;
                                }
                                return;
                            }
                            int i5 = p + 51;
                            s = i5 % 128;
                            if (i5 % 2 != 0) {
                                Log4KeysLogger log4KeysLogger = this.j;
                                Object[] objArr = new Object[1];
                                u(71 >>> KeyEvent.normalizeMetaState(1), (char) (6266 << TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 96 >>> (CdmaCellLocation.convertQuartSecToDecDegrees(1) > 1.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(1) == 1.0d ? 0 : -1)), objArr);
                                log4KeysLogger.warn(((String) objArr[0]).intern());
                                return;
                            }
                            Log4KeysLogger log4KeysLogger2 = this.j;
                            Object[] objArr2 = new Object[1];
                            u(KeyEvent.normalizeMetaState(0) + 53, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 20886), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 103, objArr2);
                            log4KeysLogger2.warn(((String) objArr2[0]).intern());
                            return;
                        }
                    }
                }
                Log4KeysLogger log4KeysLogger3 = this.j;
                Object[] objArr3 = new Object[1];
                u(56 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (ViewConfiguration.getPressedStateDuration() >> 16), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 46, objArr3);
                log4KeysLogger3.warn(((String) objArr3[0]).intern());
                return;
            }
            p = (s + 41) % 128;
            Log4KeysLogger log4KeysLogger4 = this.j;
            Object[] objArr4 = new Object[1];
            u(46 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr4);
            log4KeysLogger4.warn(((String) objArr4[0]).intern());
            return;
        }
        Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{d()}, Thread.currentThread().getPriority(), Process.myUid(), 585544245)).i();
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        e eVar = (e) objArr[0];
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = (com.assaabloy.mobilekeys.api.ble.b.c.d.b) objArr[1];
        SessionState sessionState = (SessionState) objArr[2];
        Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
        String strA = g.a(bVar);
        Log4KeysLogger log4KeysLogger = eVar.j;
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        u((ViewConfiguration.getLongPressTimeout() >> 16) + 39, (char) (Color.alpha(0) + 7403), Gravity.getAbsoluteGravity(0, 0) + 454, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(strA);
        Object[] objArr3 = new Object[1];
        u(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 10, (char) (19708 - ImageFormat.getBitsPerPixel(0)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 444, objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(sessionState.name());
        log4KeysLogger.debug(sb.toString());
        BleSessionReport bleSessionReport = eVar.k;
        if (bleSessionReport == null) {
            int i = s + 47;
            p = i % 128;
            if (i % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                bleSessionReport = null;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                throw null;
            }
        }
        bleSessionReport.onDisconnect(sessionState);
        b(1692075250, new Object[]{eVar}, (int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), new Random().nextInt(), -1692075249, (int) Thread.currentThread().getId());
        return null;
    }

    public final void d(@NotNull final Context context, @NotNull final ScanConfiguration scanConfiguration) throws Throwable {
        s = (p + 107) % 128;
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        this.b.c(new Runnable() { // from class: com.assaabloy.mobilekeys.api.ble.b.e0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                e.d(scanConfiguration, this, context);
            }
        });
        s = (p + 63) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.b
    public final void c(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar) {
        s = (p + 101) % 128;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        ReaderVisibilityEvent readerVisibilityEvent = ReaderVisibilityEvent.readerUpdated((Reader) bVar);
        Intrinsics.checkNotNullExpressionValue(readerVisibilityEvent, ResidentOffersDataFactory.EMPTY_STRING);
        b(readerVisibilityEvent);
        int i = s + 77;
        p = i % 128;
        if (i % 2 == 0) {
            int i2 = 61 / 0;
        }
    }

    private static /* synthetic */ void d(e eVar) throws Throwable {
        int i = s + 113;
        p = i % 128;
        if (i % 2 != 0) {
            int iMyPid = Process.myPid();
            int iMyTid = Process.myTid();
            b(-1914734286, new Object[]{eVar, null}, Thread.currentThread().getPriority(), Thread.activeCount(), iMyPid, 1914734289, iMyTid);
            return;
        }
        int iMyPid2 = Process.myPid();
        int iMyTid2 = Process.myTid();
        b(-1914734286, new Object[]{eVar, null}, Thread.currentThread().getPriority(), Thread.activeCount(), iMyPid2, 1914734289, iMyTid2);
        throw null;
    }

    private final boolean d(Reader reader) throws Throwable {
        Reader reader2;
        com.assaabloy.mobilekeys.api.ble.b.c.d.b bVarA = d().g().a();
        if (bVarA instanceof Reader) {
            int i = p;
            s = (i + 23) % 128;
            reader2 = (Reader) bVarA;
            s = (i + 21) % 128;
        } else {
            reader2 = null;
        }
        if (reader2 == null) {
            return false;
        }
        boolean zH = d().g().h();
        if (zH) {
            s = (p + 115) % 128;
            Log4KeysLogger log4KeysLogger = this.j;
            Object[] objArr = new Object[1];
            u(79 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 24734), (ViewConfiguration.getTouchSlop() >> 8) + 159, objArr);
            log4KeysLogger.warn(((String) objArr[0]).intern(), reader2, reader);
        }
        return zH;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.a
    public final boolean b(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        BleSessionReport bleSessionReport = this.k;
        if (bleSessionReport == null) {
            s = (p + 53) % 128;
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            s = (p + 81) % 128;
            bleSessionReport = null;
        }
        bleSessionReport.onConnect(i);
        return true;
    }

    @NotNull
    private v c(@NotNull ScanConfiguration scanConfiguration, @NotNull com.assaabloy.mobilekeys.api.internal.e.h hVar, @NotNull SignalFilterCreator signalFilterCreator) {
        Intrinsics.checkNotNullParameter(scanConfiguration, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(signalFilterCreator, ResidentOffersDataFactory.EMPTY_STRING);
        v vVar = new v(scanConfiguration, hVar, this, this, signalFilterCreator);
        int i = p + 7;
        s = i % 128;
        if (i % 2 != 0) {
            int i2 = 25 / 0;
        }
        return vVar;
    }

    public final void c(@Nullable Function0<Unit> function0) throws Throwable {
        int iMyPid = Process.myPid();
        int iMyTid = Process.myTid();
        b(-1914734286, new Object[]{this, function0}, Thread.currentThread().getPriority(), Thread.activeCount(), iMyPid, 1914734289, iMyTid);
    }

    public static /* synthetic */ Object b(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) throws Throwable {
        OpeningType openingType;
        OpeningType openingType2;
        int i11 = ~i4;
        int i12 = (~(i11 | i)) | i5;
        int i13 = ~i;
        int i14 = i11 | i5;
        int i15 = (~(i4 | i13 | i5)) | (~(i14 | i));
        int i16 = (~i14) | (~(i13 | (~i5)));
        int i17 = i5 + i + i10 + (1353909401 * i3) + ((-1351514252) * i2);
        int i18 = i17 * i17;
        int i19 = (1883508457 * i5) + 799145984 + ((-1483212659) * i) + (2050486552 * i12) + (i15 * 1122240372) + (1122240372 * i16) + ((-360972288) * i10) + (337379328 * i3) + ((-1540358144) * i2) + (669122560 * i18);
        int i20 = ((i5 * 521834465) - 1171472169) + (i * 521833829) + (i12 * (-424)) + (i15 * 212) + (i16 * 212) + (i10 * 521834041) + (i3 * 1123214353) + (i2 * (-684621612)) + (i18 * 1028784128);
        switch (i19 + (i20 * i20 * 1635647488)) {
            case 1:
                return d(objArr);
            case 2:
                return c(objArr);
            case 3:
                return a(objArr);
            case 4:
                return b(objArr);
            case 5:
                return i(objArr);
            case 6:
                return h(objArr);
            case 7:
                return j(objArr);
            case 8:
                e eVar = (e) objArr[0];
                p = (s + 91) % 128;
                eVar.d.j();
                p = (s + 93) % 128;
                return null;
            case 9:
                e eVar2 = (e) objArr[0];
                com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar = (com.assaabloy.mobilekeys.api.ble.b.c.d.b) objArr[1];
                SessionState sessionState = (SessionState) objArr[2];
                Intrinsics.checkNotNullParameter(sessionState, ResidentOffersDataFactory.EMPTY_STRING);
                String strA = g.a(bVar);
                Log4KeysLogger log4KeysLogger = eVar2.j;
                StringBuilder sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                u(41 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 403 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(strA);
                Object[] objArr3 = new Object[1];
                u((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 10, (char) (19709 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 444, objArr3);
                sb.append(((String) objArr3[0]).intern());
                sb.append(sessionState.name());
                log4KeysLogger.warn(sb.toString());
                Intrinsics.checkNotNull(bVar, ResidentOffersDataFactory.EMPTY_STRING);
                Reader reader = (Reader) bVar;
                OpeningTriggerAction openingTriggerAction = eVar2.l;
                if (openingTriggerAction != null) {
                    p = (s + 41) % 128;
                    openingType = openingTriggerAction.openingType();
                } else {
                    openingType = null;
                }
                OpeningStatus openingStatus = OpeningStatus.BLUETOOTH_COMMUNICATION_FAILED;
                eVar2.onReaderConnectionFailed(reader, openingType, openingStatus);
                BleSessionReport bleSessionReport = eVar2.k;
                if (bleSessionReport == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    p = (s + 21) % 128;
                    bleSessionReport = null;
                }
                bleSessionReport.onDisconnect(sessionState);
                BleSessionReport bleSessionReport2 = eVar2.k;
                if (bleSessionReport2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    s = (p + 105) % 128;
                    bleSessionReport2 = null;
                }
                bleSessionReport2.onClose(openingStatus);
                com.assaabloy.mobilekeys.api.internal.util.i iVarE = eVar2.d().e();
                BleSessionReport bleSessionReport3 = eVar2.k;
                if (bleSessionReport3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                    bleSessionReport3 = null;
                }
                iVarE.e(bleSessionReport3, eVar2.i);
                OpeningTriggerMediator openingTriggerMediator = (OpeningTriggerMediator) a.c(-1512773464, (int) Process.getStartUptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{eVar2.d()}, Process.myPid(), (int) SystemClock.elapsedRealtime(), 1512773464);
                OpeningTriggerAction openingTriggerAction2 = eVar2.l;
                if (openingTriggerAction2 != null) {
                    s = (p + 53) % 128;
                    openingType2 = openingTriggerAction2.openingType();
                } else {
                    openingType2 = null;
                }
                openingTriggerMediator.sessionFinished(strA, openingStatus, openingType2);
                b(1692075250, new Object[]{eVar2}, (int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), new Random().nextInt(), -1692075249, (int) Thread.currentThread().getId());
                return null;
            default:
                return e(objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(e eVar) throws Throwable {
        s = (p + 73) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (!eVar.d().g().h()) {
            Object[] objArr = {eVar.d()};
            int priority = Thread.currentThread().getPriority();
            int iMyUid = Process.myUid();
            ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), objArr, priority, iMyUid, 585544245)).a();
            p = (s + 23) % 128;
        }
        s = (p + 27) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void d(@NotNull byte[] bArr) {
        int i = s + 83;
        p = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            BleSessionReport bleSessionReport = this.k;
            if (bleSessionReport == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                bleSessionReport = null;
            }
            bleSessionReport.sendingFragment(bArr);
            int i2 = p + 121;
            s = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void d(@NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.c.c cVar) throws Throwable {
        Reader erVar;
        p = (s + 51) % 128;
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        BleSessionReport bleSessionReport = this.k;
        if (bleSessionReport == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
            bleSessionReport = null;
        }
        bleSessionReport.onTimeout(cVar);
        d().g().g();
        d().g().j();
        OpeningTriggerAction openingTriggerAction = this.l;
        if (openingTriggerAction != null) {
            erVar = openingTriggerAction.reader();
        } else {
            s = (p + 77) % 128;
            erVar = null;
        }
        OpeningTriggerAction openingTriggerAction2 = this.l;
        onReaderConnectionFailed(erVar, openingTriggerAction2 != null ? openingTriggerAction2.openingType() : null, OpeningStatus.TIMED_OUT);
        Log4KeysLogger log4KeysLogger = this.j;
        Object[] objArr = new Object[1];
        u(24 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 555 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        b(1692075250, new Object[]{this}, (int) Runtime.getRuntime().totalMemory(), Thread.activeCount(), new Random().nextInt(), -1692075249, (int) Thread.currentThread().getId());
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.b
    public final void e(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar) {
        s = (p + 91) % 128;
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        ReaderVisibilityEvent readerVisibilityEvent = ReaderVisibilityEvent.readerAppeared((Reader) bVar);
        Intrinsics.checkNotNullExpressionValue(readerVisibilityEvent, ResidentOffersDataFactory.EMPTY_STRING);
        b(readerVisibilityEvent);
        int i = s + 69;
        p = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(e eVar, Reader reader, boolean z, OpeningType openingType) throws Throwable {
        p = (s + 97) % 128;
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(reader, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(openingType, ResidentOffersDataFactory.EMPTY_STRING);
        if (eVar.c(reader)) {
            return;
        }
        int i = s;
        int i2 = i + 83;
        p = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (z) {
            int i3 = i + 57;
            p = i3 % 128;
            if (i3 % 2 != 0) {
                eVar.open(reader, openingType);
                p = (s + 119) % 128;
            } else {
                eVar.open(reader, openingType);
                throw null;
            }
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        e eVar = (e) objArr[0];
        com.assaabloy.mobilekeys.api.internal.i.d(o(), eVar);
        Log4KeysLogger log4KeysLogger = eVar.j;
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        u(21 - View.MeasureSpec.getSize(0), (char) (2661 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), ExpandableListView.getPackedPositionType(0L) + 579, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(eVar.o);
        log4KeysLogger.debug(sb.toString());
        if (eVar.o) {
            s = (p + 113) % 128;
            d(eVar);
            return null;
        }
        eVar.a();
        int i = s + 73;
        p = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.b.b
    public final void a(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar) {
        int i = p + 121;
        s = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
            ReaderVisibilityEvent readerVisibilityEvent = ReaderVisibilityEvent.readerDisappeared((Reader) bVar);
            Intrinsics.checkNotNullExpressionValue(readerVisibilityEvent, ResidentOffersDataFactory.EMPTY_STRING);
            b(readerVisibilityEvent);
            return;
        }
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        ReaderVisibilityEvent readerVisibilityEvent2 = ReaderVisibilityEvent.readerDisappeared((Reader) bVar);
        Intrinsics.checkNotNullExpressionValue(readerVisibilityEvent2, ResidentOffersDataFactory.EMPTY_STRING);
        b(readerVisibilityEvent2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:12:0x003c->B:24:?, LOOP_END, SYNTHETIC] */
    public final boolean b() {
        Iterator<T> it;
        int i;
        List<Reader> listD = d().c().d();
        if (listD instanceof Collection) {
            int i2 = s + 111;
            p = i2 % 128;
            if (i2 % 2 != 0) {
                if (!listD.isEmpty()) {
                    it = listD.iterator();
                    p = (s + 61) % 128;
                    while (it.hasNext()) {
                        if (((Reader) it.next()).isEnhancedTapSupported()) {
                            i = s + 5;
                            p = i % 128;
                            if (i % 2 == 0) {
                                return false;
                            }
                            return true;
                        }
                    }
                }
            } else {
                listD.isEmpty();
                throw null;
            }
        } else {
            it = listD.iterator();
            p = (s + 61) % 128;
            while (it.hasNext()) {
                if (((Reader) it.next()).isEnhancedTapSupported()) {
                    i = s + 5;
                    p = i % 128;
                    if (i % 2 == 0) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.a
    public final void d(@Nullable com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar, @NotNull SessionState sessionState) throws Throwable {
        int i = (int) Runtime.getRuntime().totalMemory();
        int priority = Thread.currentThread().getPriority();
        b(-199101788, new Object[]{this, bVar, sessionState}, (int) SystemClock.elapsedRealtime(), (int) Process.getElapsedCpuTime(), i, 199101790, priority);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        r2 = com.assaabloy.mobilekeys.api.ble.b.e.p + 59;
        com.assaabloy.mobilekeys.api.ble.b.e.s = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if ((r2 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r2 == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.e.s = (com.assaabloy.mobilekeys.api.ble.b.e.p + 35) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean b(com.assaabloy.mobilekeys.api.ble.Reader r3) throws java.lang.Throwable {
        /*
            r2 = this;
            int r0 = com.assaabloy.mobilekeys.api.ble.b.e.p
            int r0 = r0 + 9
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.ble.b.e.s = r1
            int r0 = r0 % 2
            r1 = 0
            boolean r2 = r2.d(r3)
            if (r0 == 0) goto L17
            r3 = 37
            int r3 = r3 / r1
            if (r2 != 0) goto L23
            goto L19
        L17:
            if (r2 != 0) goto L23
        L19:
            int r2 = com.assaabloy.mobilekeys.api.ble.b.e.p
            int r2 = r2 + 35
            int r2 = r2 % 128
            com.assaabloy.mobilekeys.api.ble.b.e.s = r2
            r2 = 1
            return r2
        L23:
            int r2 = com.assaabloy.mobilekeys.api.ble.b.e.p
            int r2 = r2 + 59
            int r3 = r2 % 128
            com.assaabloy.mobilekeys.api.ble.b.e.s = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L30
            return r1
        L30:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.e.b(com.assaabloy.mobilekeys.api.ble.Reader):boolean");
    }

    private final void b(OpeningTriggerAction openingTriggerAction) throws Throwable {
        Reader erVar = openingTriggerAction.reader();
        OpeningType openingType = openingTriggerAction.openingType();
        Log4KeysLogger log4KeysLogger = this.j;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        u(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 28, (char) (15864 - Drawable.resolveOpacity(0, 0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 236, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(openingTriggerAction.action());
        Object[] objArr2 = new Object[1];
        u((ViewConfiguration.getTapTimeout() >> 16) + 13, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 265, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(openingType);
        log4KeysLogger.debug(sb.toString());
        if (!o().c(this)) {
            Log4KeysLogger log4KeysLogger2 = this.j;
            Object[] objArr3 = new Object[1];
            u(View.resolveSizeAndState(0, 0, 0) + 54, (char) (51713 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 326 - AndroidCharacter.getMirror('0'), objArr3);
            log4KeysLogger2.warn(((String) objArr3[0]).intern());
            onReaderConnectionFailed(erVar, openingType, OpeningStatus.BUSY);
            int i = s + 33;
            p = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            return;
        }
        Intrinsics.checkNotNullExpressionValue(erVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (b(erVar)) {
            if (((ScanConfiguration) b(676742879, new Object[]{this}, (int) Process.getElapsedCpuTime(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory(), -676742872, (int) Thread.currentThread().getId())).attemptBlePredicate().attemptBle(erVar, openingType)) {
                if (d().d().connectingToReaderStopsScanning()) {
                    int i2 = p + 65;
                    s = i2 % 128;
                    if (i2 % 2 != 0) {
                        ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{d()}, Thread.currentThread().getPriority(), Process.myUid(), 585544245)).c();
                        throw null;
                    }
                    ((com.assaabloy.mobilekeys.api.ble.b.c.d.e) a.c(-585544244, (int) SystemClock.uptimeMillis(), (int) Thread.currentThread().getId(), new Object[]{d()}, Thread.currentThread().getPriority(), Process.myUid(), 585544245)).c();
                } else {
                    Log4KeysLogger log4KeysLogger3 = this.j;
                    Object[] objArr4 = new Object[1];
                    u((ViewConfiguration.getScrollBarSize() >> 8) + 52, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 8848), 332 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr4);
                    log4KeysLogger3.info(((String) objArr4[0]).intern());
                }
                this.k = new BleSessionReport(openingTriggerAction);
                com.assaabloy.mobilekeys.api.ble.b.a.e eVarE = this.a.e(((ScanConfiguration) b(676742879, new Object[]{this}, (int) Process.getElapsedCpuTime(), Thread.currentThread().getPriority(), (int) Runtime.getRuntime().freeMemory(), -676742872, (int) Thread.currentThread().getId())).getReaderConnectionParams(), this, this.b, this.g);
                com.assaabloy.mobilekeys.api.ble.b.d.d.b bVarG = d().g();
                Intrinsics.checkNotNullExpressionValue(eVarE, ResidentOffersDataFactory.EMPTY_STRING);
                BleHandover bleHandover = d().d().getBleHandover();
                if (bVarG.c(erVar, eVarE, bleHandover != null ? bleHandover.getBluetoothGattCallback() : null)) {
                    p = (s + 77) % 128;
                    this.l = openingTriggerAction;
                    d().e().e();
                    Intrinsics.checkNotNullExpressionValue(openingType, ResidentOffersDataFactory.EMPTY_STRING);
                    onReaderConnectionOpened(erVar, openingType);
                    return;
                }
                a();
            }
        }
        com.assaabloy.mobilekeys.api.internal.i.d(o(), this);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.b
    public final void b(@NotNull byte[] bArr) {
        int i = s + 47;
        p = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            BleSessionReport bleSessionReport = this.k;
            if (bleSessionReport == null) {
                s = (p + 81) % 128;
                Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                bleSessionReport = null;
            }
            bleSessionReport.fragmentReceived(bArr);
            int i2 = p + 75;
            s = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        throw null;
    }

    private final void b(Object obj) {
        s = (p + 49) % 128;
        com.assaabloy.mobilekeys.api.internal.a.e.e(d().b()).d(obj);
        p = (s + 79) % 128;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        p = (s + 101) % 128;
        int iMyPid = Process.myPid();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        MobileKeys mobileKeys = (MobileKeys) b(-1200716589, new Object[0], (int) Thread.currentThread().getId(), Process.myTid(), iMyPid, 1200716595, elapsedCpuTime);
        Intrinsics.checkNotNull(mobileKeys, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.statistics.h hVarC = ((com.assaabloy.mobilekeys.api.internal.j) mobileKeys).c();
        Intrinsics.checkNotNullExpressionValue(hVarC, ResidentOffersDataFactory.EMPTY_STRING);
        int i = p + 87;
        s = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
        return hVarC;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.a
    public final void b(@Nullable com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar, @NotNull SessionState sessionState) throws Throwable {
        int priority = Thread.currentThread().getPriority();
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        b(1961301956, new Object[]{this, bVar, sessionState}, (int) Process.getElapsedCpuTime(), (int) Process.getElapsedCpuTime(), priority, -1961301947, iMaxMemory);
    }
}
