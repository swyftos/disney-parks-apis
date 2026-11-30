package com.assaabloy.mobilekeys.api.ble.b.c.e.a;

import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.ParcelUuid;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.b.c.e.a;
import com.assaabloy.mobilekeys.api.ble.util.AdvertisementErrorCodeUtils;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.d;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.mobilekeys.common.tools.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.m;
import com.e.b.q;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class c extends a implements com.assaabloy.mobilekeys.api.internal.e.b<Object> {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final Log4KeysLogger d;
    private static int f;
    private static int g;
    private static int h;
    private static final long i;
    private static long j;
    private static int k;
    private static int m;

    @Nullable
    private BluetoothLeAdvertiser a;

    @NotNull
    private List<? extends AdvertiseCallback> b;

    @NotNull
    private List<? extends AdvertiseCallback> c;

    @NotNull
    private final d<Object> e;

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public final class e extends AdvertiseCallback {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int c;
        private static long d;
        private static char e;
        private static int f;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r6, byte r7, int r8) {
            /*
                int r7 = r7 * 4
                int r7 = 4 - r7
                int r6 = r6 * 2
                int r0 = 1 - r6
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.e.a.c.e.$$a
                int r8 = r8 + 112
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L17
                r4 = r8
                r3 = r2
                r8 = r7
                goto L2d
            L17:
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                int r3 = r3 + 1
                r4 = r1[r8]
                r5 = r8
                r8 = r7
                r7 = r5
            L2d:
                int r4 = -r4
                int r7 = r7 + 1
                int r8 = r8 + r4
                r5 = r8
                r8 = r7
                r7 = r5
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.e.a.c.e.$$c(byte, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            c = 0;
            f = 1;
            d = -2500944480745431730L;
            a = 739601799;
            e = (char) 28039;
        }

        public e() {
        }

        private static void g(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str3 != null) {
                $10 = ($11 + 39) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            h hVar = new h();
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int length2 = charArray3.length;
            char[] cArr3 = new char[length2];
            int i2 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, length);
            System.arraycopy(charArray3, 0, cArr3, 0, length2);
            cArr2[0] = (char) (cArr2[0] ^ c2);
            int i3 = 2;
            cArr3[2] = (char) (cArr3[2] + ((char) i));
            int length3 = charArray2.length;
            char[] cArr4 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                $11 = ($10 + 15) % 128;
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - (ViewConfiguration.getEdgeSlop() >> 16), 16 - Color.green(i2), (char) (((Process.getThreadPriority(i2) + 20) >> 6) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b = (byte) i2;
                        byte b2 = b;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - View.MeasureSpec.getMode(i2), (ExpandableListView.getPackedPositionForGroup(i2) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i2) == 0L ? 0 : -1)) + 18, (char) (AndroidCharacter.getMirror('0') - '0'), 1884845281, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i4 = cArr2[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                    objArr4[1] = Integer.valueOf(i4);
                    objArr4[i2] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(i2) + 2139;
                        int longPressTimeout = 20 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int i5 = i2;
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5));
                        byte b3 = (byte) i5;
                        byte b4 = b3;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(bitsPerPixel, longPressTimeout, cIndexOf, -668933860, false, $$c(b3, b4, b4), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i10 = cArr2[iIntValue2] * 32718;
                    int i11 = i3;
                    Object[] objArr5 = new Object[i11];
                    objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                    objArr5[0] = Integer.valueOf(i10);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 2041, 20 - Color.blue(0), (char) (KeyEvent.getMaxKeyCode() >> 16), 1325999519, false, $$c(b5, b10, (byte) (b10 | 9)), new Class[]{cls, cls});
                    }
                    cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr2[iIntValue2] = c3;
                    int i12 = hVar.d;
                    cArr4[i12] = (char) (((((long) (c3 ^ charArray2[i12])) ^ (d ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) a) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) e) ^ (-5063132714524906105L)))));
                    hVar.d = i12 + 1;
                    i3 = i11;
                    i2 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr4);
        }

        static void init$0() {
            $$a = new byte[]{24, -42, 58, -116};
            $$b = 232;
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public final void onStartFailure(int i) throws Throwable {
            c = (f + 47) % 128;
            Log4KeysLogger log4KeysLoggerR = c.r();
            Object[] objArr = new Object[1];
            g((-1052278825) - (ViewConfiguration.getDoubleTapTimeout() >> 16), "냉\ue224ﾡ擶", "鯳勱ꈧ词㽲췰씕୴펅뗛庮㻿\uec3e风〄㼡䓲竲\uf64aソ鞆猉ქ㵛\ud80b◪䴯", (char) (7337 - View.resolveSizeAndState(0, 0, 0)), "ퟍ䝿꧁欜", objArr);
            log4KeysLoggerR.error(((String) objArr[0]).intern(), AdvertisementErrorCodeUtils.asString(i));
            c.a(c.this);
            int i2 = f + 95;
            c = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 15 / 0;
            }
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public final void onStartSuccess(@Nullable AdvertiseSettings advertiseSettings) throws Throwable {
            Log4KeysLogger log4KeysLoggerR;
            Object obj;
            int i = f + 93;
            c = i % 128;
            if (i % 2 != 0) {
                c.d(c.this);
                log4KeysLoggerR = c.r();
                Object[] objArr = new Object[1];
                g(653445952 / (ViewConfiguration.getScrollBarFadeDuration() >>> 109), "냉\ue224ﾡ擶", "貂宐퓒涗푏良黾ᱛ⩡诙鬆ᣙ哓棞㺨휉䳥졚\ue68f䫵揧\ue57c\ue277", (char) (KeyEvent.getMaxKeyCode() % 58), "䃲\uf2cb쌦뮢", objArr);
                obj = objArr[0];
            } else {
                c.d(c.this);
                log4KeysLoggerR = c.r();
                Object[] objArr2 = new Object[1];
                g(653445952 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "냉\ue224ﾡ擶", "貂宐퓒涗푏良黾ᱛ⩡诙鬆ᣙ哓棞㺨휉䳥졚\ue68f䫵揧\ue57c\ue277", (char) (KeyEvent.getMaxKeyCode() >> 16), "䃲\uf2cb쌦뮢", objArr2);
                obj = objArr2[0];
            }
            log4KeysLoggerR.debug(((String) obj).intern());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(short r6, byte r7, byte r8) {
        /*
            int r6 = 108 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.e.a.c.$$d
            int r8 = r8 * 2
            int r1 = r8 + 1
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.e.a.c.$$f(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        k = 0;
        m = 1;
        f = 0;
        h = 1;
        q();
        new b((byte) 0);
        try {
            Object[] objArr = {b.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(705 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getPressedStateDuration() >> 16) + 42, (char) (AndroidCharacter.getMirror('0') + 4722), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            i = TimeUnit.MINUTES.toMillis(10L);
            k = (m + 31) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context, @NotNull com.assaabloy.mobilekeys.api.internal.e.h hVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar2, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.e eVar) {
        super(hVar, context, dVar, dVar2, eVar);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar2, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.b = CollectionsKt.emptyList();
        this.c = CollectionsKt.emptyList();
        this.e = new d<>(hVar, this, i);
    }

    public static final /* synthetic */ void a(c cVar) {
        int i2 = h + 41;
        f = i2 % 128;
        int i3 = i2 % 2;
        cVar.h();
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        int i5 = f + 81;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Object c(Object[] objArr, int i2, int i3, int i4, int i5, int i10, int i11) throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        int i12 = ~i11;
        int i13 = ~i5;
        int i14 = (~(i12 | i13)) | (~(i11 | i5)) | (~(i2 | i5));
        int i15 = ~i2;
        int i16 = (~(i15 | i5)) | i11;
        int i17 = (~(i5 | i11 | i2)) | (~(i13 | i15));
        int i18 = i11 + i2 + i3 + ((-373584967) * i10) + ((-1711780345) * i4);
        int i19 = i18 * i18;
        int i20 = (i11 * 1075882953) + 1902575616 + (1075882953 * i2) + ((-462509112) * i14) + (925018224 * i16) + (462509112 * i17) + (1538392064 * i3) + ((-375259136) * i10) + ((-1109524480) * i4) + (585564160 * i19);
        int i21 = ((i11 * 235012993) - 778813113) + (i2 * 235012993) + (i14 * (-632)) + (i16 * 1264) + (i17 * 632) + (i3 * 235013625) + (i10 * 915899377) + (i4 * (-1709701169)) + (i19 * 1974403072);
        if (i20 + (i21 * i21 * (-848756736)) != 1) {
            return d(objArr);
        }
        c cVar = (c) objArr[0];
        int i22 = h + 105;
        f = i22 % 128;
        if (i22 % 2 != 0) {
            log4KeysLogger = d;
            Object[] objArr2 = new Object[1];
            w("즉Խ짚㽬켔陒ᤵ瘵薕\udad3䶠쫎共⺯耆鵋Ⲩ紐㑢凨\uf84a솓棧⑰럻ᑾ", 1 / View.resolveSizeAndState(0, 1, 1), objArr2);
            obj = objArr2[0];
        } else {
            log4KeysLogger = d;
            Object[] objArr3 = new Object[1];
            w("즉Խ짚㽬켔陒ᤵ瘵薕\udad3䶠쫎共⺯耆鵋Ⲩ紐㑢凨\uf84a솓棧⑰럻ᑾ", View.resolveSizeAndState(0, 0, 0) + 1, objArr3);
            obj = objArr3[0];
        }
        log4KeysLogger.debug(((String) obj).intern());
        for (AdvertiseCallback advertiseCallback : cVar.c) {
            BluetoothLeAdvertiser bluetoothLeAdvertiserT = cVar.t();
            if (bluetoothLeAdvertiserT != null) {
                bluetoothLeAdvertiserT.stopAdvertising(advertiseCallback);
                f = (h + 75) % 128;
            }
        }
        super.f();
        h = (f + 87) % 128;
        return null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        c cVar = (c) objArr[0];
        int i2 = h + 67;
        f = i2 % 128;
        int i3 = i2 % 2;
        cVar.i();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    static void init$0() {
        $$d = new byte[]{31, 35, 35, -21};
        $$e = 232;
    }

    static void q() {
        j = -2861539331623700508L;
        g = -2108220286;
    }

    public static final /* synthetic */ Log4KeysLogger r() {
        int i2 = h + 35;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return d;
        }
        throw null;
    }

    private final void s() throws Throwable {
        boolean z;
        com.assaabloy.mobilekeys.api.ble.b.c.e.d dVarK = k();
        List<Integer> listJ = dVarK.j();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listJ, 10));
        Iterator<T> it = listJ.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(dVarK.k()).setConnectable(true).setTxPowerLevel(dVarK.m()).build();
            UUID uuidB = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(dVarK.b(), iIntValue);
            AdvertiseData.Builder builder = new AdvertiseData.Builder();
            if (StringUtils.isEmpty(dVarK.d())) {
                z = false;
            } else {
                f = (h + 85) % 128;
                z = true;
            }
            AdvertiseData.Builder builderAddServiceUuid = builder.setIncludeDeviceName(z).setIncludeTxPowerLevel(true).addServiceUuid(new ParcelUuid(uuidB));
            e eVar = new e();
            byte[] bArrB = com.assaabloy.mobilekeys.api.ble.b.a.d.a.e.b(dVarK.h(), dVarK.f());
            builderAddServiceUuid.addManufacturerData(dVarK.g(), bArrB);
            AdvertiseData advertiseDataBuild = builderAddServiceUuid.build();
            Log4KeysLogger log4KeysLogger = d;
            Object[] objArr = new Object[1];
            x((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 26, false, "ﾾ\u0019\u001bﾾ\u0015\u0007\u0012\u0006ﾾ\uffff\u0002\u0014\u0003\u0010\u0012\u0007\u0011\u0003ﾾ\u0002\uffff\u0012\uffffﾾ\u0019\u001b\ufff1\u0012\uffff\u0010\u0012\u0007\f\u0005ﾾ\uffff\u0002\u0014\u0003\u0010\u0012\u0007\u0011\u0007\f\u0005ﾾ\u0011\u0003\u0010\u0014\u0007\u0001\u0003", 55 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 140, objArr);
            log4KeysLogger.debug(((String) objArr[0]).intern(), uuidB.toString(), HexUtils.toHex(bArrB));
            BluetoothLeAdvertiser bluetoothLeAdvertiserT = t();
            Intrinsics.checkNotNull(bluetoothLeAdvertiserT);
            bluetoothLeAdvertiserT.startAdvertising(advertiseSettingsBuild, advertiseDataBuild, eVar);
            arrayList.add(eVar);
        }
        this.c = arrayList;
    }

    private final BluetoothLeAdvertiser t() throws Throwable {
        if (this.a == null) {
            int i2 = f + 39;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                c().getAdapter().getBluetoothLeAdvertiser();
                throw null;
            }
            BluetoothLeAdvertiser bluetoothLeAdvertiser = c().getAdapter().getBluetoothLeAdvertiser();
            if (bluetoothLeAdvertiser == null) {
                Object[] objArr = new Object[1];
                w("뙐涣똒\u0eebぽﻔ⢨襉煮뉋簦㖴⻠䙰놈戽即ᖔץ껈螂ꤍ夭\udb18젥糧\uaad8ݲ粴づ︱뎊", (ViewConfiguration.getLongPressTimeout() >> 16) + 1, objArr);
                throw new IllegalStateException(((String) objArr[0]).intern());
            }
            this.a = bluetoothLeAdvertiser;
            f = (h + 107) % 128;
        }
        return this.a;
    }

    private final void u() throws Throwable {
        int i2 = (int) Runtime.getRuntime().totalMemory();
        c(new Object[]{this}, -361354345, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(), i2, (int) Runtime.getRuntime().totalMemory(), 361354346);
    }

    private static void w(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i3 = $10 + 77;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                charArray = str.toCharArray();
                int i4 = 18 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(j ^ (-8505602535158831873L), charArray, i2);
        int i5 = 4;
        qVar.b = 4;
        while (true) {
            int i10 = qVar.b;
            if (i10 >= cArrA.length) {
                objArr[0] = new String(cArrA, i5, cArrA.length - 4);
                return;
            }
            int i11 = i10 - 4;
            qVar.e = i11;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i10] ^ cArrA[i10 % 4]), Long.valueOf(i11), Long.valueOf(j)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 1982;
                    int iLastIndexOf = 18 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    String str$$f = $$f(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, iLastIndexOf, edgeSlop, 1999382606, false, str$$f, new Class[]{cls, cls, cls});
                }
                cArrA[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 1;
                    byte b5 = (byte) (b4 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2080 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) (56877 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), 1600006126, false, $$f(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $11 = ($10 + 1) % 128;
                i5 = i5;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ba  */
    private static void x(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        int i10;
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c = charArray[i12];
            mVar.e = c;
            char c2 = (char) (i4 + c);
            cArr[i12] = c2;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(g);
                objArr2[i11] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iIndexOf = 1273 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i11);
                    int longPressTimeout = 19 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    i10 = 224540892;
                    char c3 = (char) (TypedValue.complexToFloat(i11) > 0.0f ? 1 : (TypedValue.complexToFloat(i11) == 0.0f ? 0 : -1));
                    byte b2 = (byte) i11;
                    String str$$f = $$f((byte) 6, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, longPressTimeout, c3, 852698796, false, str$$f, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int i13 = 1162 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int iMyTid = (Process.myTid() >> 22) + 19;
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i11) + 4787);
                    byte length = (byte) $$d.length;
                    byte b3 = (byte) (length - 4);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i13, iMyTid, cLastIndexOf, -1425669691, false, $$f(length, b3, b3), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = 0;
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
        if (i2 > 0) {
            mVar.c = i2;
            char[] cArr2 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            int i14 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i3 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr2, i15, cArr, 0, i3 - i15);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr3 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i3) {
                    break;
                }
                int i17 = $10 + 55;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    cArr3[i16] = cArr[(i3 * i16) >>> 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1161;
                        int i18 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                        char cResolveOpacity = (char) (4786 - Drawable.resolveOpacity(0, 0));
                        byte length2 = (byte) $$d.length;
                        byte b4 = (byte) (length2 - 4);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, i18, cResolveOpacity, -1425669691, false, $$f(length2, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr3[i16] = cArr[(i3 - i16) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE4 == null) {
                        int size = 1161 - View.MeasureSpec.getSize(0);
                        int iResolveOpacity = 19 - Drawable.resolveOpacity(0, 0);
                        char cRgb = (char) ((-16772430) - Color.rgb(0, 0, 0));
                        byte length3 = (byte) $$d.length;
                        byte b5 = (byte) (length3 - 4);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(size, iResolveOpacity, cRgb, -1425669691, false, $$f(length3, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            $10 = ($11 + 65) % 128;
            cArr = cArr3;
        }
        String str2 = new String(cArr);
        int i19 = $11 + 123;
        $10 = i19 % 128;
        if (i19 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private final void y() throws Throwable {
        AdvertiseCallback advertiseCallback;
        BluetoothLeAdvertiser bluetoothLeAdvertiserT;
        h = (f + 69) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        w("즉Խ짚㽬켔陒ᤵ瘵薕\udad3䶠쫎共⺯耆鵋Ⲩ紐㑢凨\uf84a솓棧⑰럻ᑾ", 1 - View.resolveSize(0, 0), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            int i2 = h + 109;
            f = i2 % 128;
            if (i2 % 2 != 0) {
                advertiseCallback = (AdvertiseCallback) it.next();
                bluetoothLeAdvertiserT = t();
                int i3 = 50 / 0;
                if (bluetoothLeAdvertiserT != null) {
                    h = (f + 61) % 128;
                    bluetoothLeAdvertiserT.stopAdvertising(advertiseCallback);
                    f = (h + 87) % 128;
                }
            } else {
                advertiseCallback = (AdvertiseCallback) it.next();
                bluetoothLeAdvertiserT = t();
                if (bluetoothLeAdvertiserT != null) {
                    h = (f + 61) % 128;
                    bluetoothLeAdvertiserT.stopAdvertising(advertiseCallback);
                    f = (h + 87) % 128;
                }
            }
        }
        super.o();
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.a
    public final boolean g() throws Throwable {
        d<Object> dVar;
        long j2;
        int i2 = f + 25;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            dVar = this.e;
            j2 = dVar.a;
            dVar.b = null;
            dVar.d = false;
        } else {
            dVar = this.e;
            j2 = dVar.a;
            dVar.b = null;
            dVar.d = true;
        }
        dVar.c.c(dVar, j2);
        s();
        k();
        h = (f + 25) % 128;
        return true;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.a
    public final boolean j() throws Throwable {
        int i2 = f + 15;
        h = i2 % 128;
        boolean z = false;
        if (i2 % 2 == 0) {
            d<Object> dVar = this.e;
            dVar.d = false;
            dVar.c.d(dVar);
            int i3 = (int) Runtime.getRuntime().totalMemory();
            c(new Object[]{this}, -361354345, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(), i3, (int) Runtime.getRuntime().totalMemory(), 361354346);
            y();
        } else {
            d<Object> dVar2 = this.e;
            dVar2.d = false;
            dVar2.c.d(dVar2);
            int i4 = (int) Runtime.getRuntime().totalMemory();
            c(new Object[]{this}, -361354345, (int) Runtime.getRuntime().totalMemory(), new Random().nextInt(), i4, (int) Runtime.getRuntime().totalMemory(), 361354346);
            y();
            z = true;
        }
        h = (f + 95) % 128;
        return z;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.e.a
    public final boolean n() {
        f = (h + 13) % 128;
        boolean zIsBleEnabled = BleSupportHelper.isBleEnabled(l(), true);
        int i2 = f + 49;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return zIsBleEnabled;
        }
        throw null;
    }

    public static final /* synthetic */ void d(c cVar) throws Throwable {
        int iMyTid = Process.myTid();
        c(new Object[]{cVar}, -485099936, (int) Process.getStartUptimeMillis(), new Random().nextInt(), iMyTid, (int) Runtime.getRuntime().maxMemory(), 485099936);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.b
    public final void c(@Nullable Object obj) throws Throwable {
        h = (f + 89) % 128;
        Log4KeysLogger log4KeysLogger = d;
        Object[] objArr = new Object[1];
        x(4 - (ViewConfiguration.getKeyRepeatDelay() >> 16), false, "\u000e\rￇ\uffc8\u000e\r\uffef\u0014\u000b\u0012\u0000\u0013\b", Color.green(0) + 13, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 138, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        if (a()) {
            Object[] objArr2 = new Object[1];
            x(View.resolveSize(0, 0) + 7, true, "\f\n\ufff9\f\u000b�\n\uffff\u0006\u0001\u000b\u0001\f\n�\u000e￼\ufff9ﾸ", 18 - ExpandableListView.getPackedPositionChild(0L), 146 - Color.red(0), objArr2);
            log4KeysLogger.debug(((String) objArr2[0]).intern());
            e();
            f = (h + 107) % 128;
        }
    }
}
