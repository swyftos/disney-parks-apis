package com.assaabloy.mobilekeys.api.ble.b.d.d;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.content.Context;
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
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.m;
import com.e.b.n;
import com.e.b.o;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class d extends com.assaabloy.mobilekeys.api.ble.b.d.d.e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int f;
    private static int h;

    @NotNull
    private final com.assaabloy.mobilekeys.api.ble.b.d.d.b a;

    @Nullable
    private final BluetoothGattCallback b;

    @NotNull
    private final WeakReference<h> d;

    @NotNull
    private final Log4KeysLogger e;

    public static final class a extends com.assaabloy.mobilekeys.api.ble.b.d.c.d {
        private /* synthetic */ d a;
        private /* synthetic */ byte[] d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(BluetoothGatt bluetoothGatt, d dVar, byte[] bArr, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar) {
            super(bluetoothGatt, bVar);
            this.a = dVar;
            this.d = bArr;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
        public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            com.assaabloy.mobilekeys.api.ble.b.d.d.b bVarA = this.a.a();
            byte[] bArr = this.d;
            Intrinsics.checkNotNullExpressionValue(bArr, ResidentOffersDataFactory.EMPTY_STRING);
            bVarA.d(bluetoothGatt, bArr);
        }
    }

    public static final class c extends com.assaabloy.mobilekeys.api.ble.b.d.c.d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static int e;
        private static byte[] f;
        private static short[] g;
        private static int h;
        private static int[] i;
        private static int j;
        private static int k;
        private /* synthetic */ int a;
        private /* synthetic */ int c;
        private /* synthetic */ d d;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, int r6, int r7) {
            /*
                int r5 = r5 + 66
                int r7 = r7 * 3
                int r7 = r7 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.c.$$a
                int r6 = r6 * 4
                int r1 = 1 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L17
                r5 = r6
                r4 = r7
                r3 = r2
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r6) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L23:
                int r3 = r3 + 1
                r4 = r0[r7]
            L27:
                int r7 = r7 + 1
                int r5 = r5 + r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.c.$$c(int, int, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            j = 0;
            k = 1;
            b = -1000137634;
            e = 1280141425;
            h = -1393543583;
            f = new byte[]{39, -35, 43, 42, -39, 41, SeosApduFactory.INS_PUT_DATA, 14, 12, 44, -41, -15, 6, -46, 44, -41, -111, 102, -22, -40, -45, 56, 31, -103, 41, 39, SeosApduFactory.INS_PUT_DATA, -47, 62, -46, -34, 105, -102, 59, -57, 57, SeosApduFactory.INS_PUT_DATA, -46, 52, -42, 59, -28, -41, -42, -47, 34, -38, 1, 40, -62, 15, -23, -34, 63, -47, 13, 8, -112, -41, -42, -47, 34, -38, 1, 40, -61, 39, -34, 63, -47, 13, 8, -112, -41, -42, -47, 34, -38, 1, 40, -61, 39, 59, -28, -41, -42, -47, 34, -38, 1, 40, -62, 15, -11, -46, 52, -42, 33, -46, 42, -33, 33, 56, -60, -46, 42, -38, 36, 46, 61, -16, 35, -46, -44, 32, 63, -59, -46, 42, -38, 36, 46, 61, -16, 35, -46, 33, -46, 42, -33, 33, 56, -60, -46, 42, -38, 36, 46, 61, 14, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, 37, -44, 9, -56, -46, 42, -38, 36, 46, 61, -16, 35, -46, 37, -44, 9, -56, -46, 42, -38, 36, 46, 61, 14, SeosApduFactory.INS_REMOVE, -47, 110, -106, 42, 37, -35, 42, -45, 32, 25, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, 43, 47, -41, 61, 46, 55, -51, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, 57, -106, 46, 33, 46, 25, -103, 41, 39, SeosApduFactory.INS_PUT_DATA, -47, 62, -46, -34, 105, -31, -57, 57, SeosApduFactory.INS_PUT_DATA, 46, -39, 33, -63, 45, 41, 9, -7, 35, -46, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, -14, -35, 63, -61, 33, SeosApduFactory.INS_PUT_DATA, 37, -46, -35, 63, -46, -42, 47, -47, -39, 46, 33, 14, 38, 37, -41, -15, 6, -106, 46, 33, 46, 25, -103, 41, 39, SeosApduFactory.INS_PUT_DATA, -47, 62, -46, -34, 105, -31, -57, 57, SeosApduFactory.INS_PUT_DATA, 39, -35, 43, 42, -39, 41, SeosApduFactory.INS_PUT_DATA, 14, 12, 44, -41, -15, -56, 61, -46, -41, 36, -63, 14, -13, 35, -46, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44};
            i = new int[]{1436866419, 1993208406, -676229175, -359538014, -1334640015, 204498087, 568065528, 792688186, -1976207027, -378292344, 1119976497, 33793699, 1980730127, -29085335, -1247350037, -1840212597, -1908235547, -97463508};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(BluetoothGatt bluetoothGatt, d dVar, int i2, int i3, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar) {
            super(bluetoothGatt, bVar);
            this.d = dVar;
            this.a = i2;
            this.c = i3;
        }

        public static Object[] c(Context context, int i2, int i3) {
            char c;
            int i4 = 0;
            if (context == null) {
                Object[] objArr = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                int i5 = ~startElapsedRealtime;
                int i10 = i3 + (-157689972) + (((-140099673) | startElapsedRealtime) * (-676)) + (((~(579220903 | i5)) | 140099672) * 676) + (((~(startElapsedRealtime | 719320575)) | (~(i5 | (-148492542))) | 8392869) * 676);
                int i11 = i10 ^ (i10 << 13);
                int i12 = i11 ^ (i11 >>> 17);
                ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                return objArr;
            }
            try {
                try {
                    Object[] objArr2 = new Object[1];
                    l((byte) View.getDefaultSize(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 524460573, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2010221454, (short) KeyEvent.normalizeMetaState(0), (ViewConfiguration.getPressedStateDuration() >> 16) - 55, objArr2);
                    Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                    Object[] objArr4 = new Object[1];
                    l((byte) (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 524460534, ImageFormat.getBitsPerPixel(0) + 2010221492, (short) View.MeasureSpec.getSize(0), (-62) - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr4);
                    try {
                        Object[] objArr5 = {((String) objArr4[0]).intern()};
                        c = 3;
                        try {
                            Object[] objArr6 = new Object[1];
                            l((byte) ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 524460572, (ViewConfiguration.getEdgeSlop() >> 16) + 2010221454, (short) KeyEvent.normalizeMetaState(0), (-55) - Color.alpha(0), objArr6);
                            objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                            char c2 = '0';
                            Object[] objArr7 = new Object[1];
                            l((byte) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 524460534, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2010221521, (short) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 62, objArr7);
                            try {
                                Object[] objArr8 = {((String) objArr7[0]).intern()};
                                Object[] objArr9 = new Object[1];
                                l((byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 524460574 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 2010221454 - (ViewConfiguration.getScrollBarSize() >> 8), (short) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.alpha(0) - 55, objArr9);
                                objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                                try {
                                    Object[] objArr10 = new Object[1];
                                    m(new int[]{560362620, 1999940394, 1003813724, -1506489552, 1737811433, -390892463, 1057657444, -785215522, 599309037, 1307418413, 2007701313, 316956452}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 24, objArr10);
                                    Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                                    Object[] objArr11 = new Object[1];
                                    l((byte) (Process.myTid() >> 22), View.MeasureSpec.getSize(0) + 524460570, 2010221550 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (short) ExpandableListView.getPackedPositionType(0L), (-76) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr11);
                                    Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                                    try {
                                        Object[] objArr12 = new Object[1];
                                        m(new int[]{560362620, 1999940394, 1003813724, -1506489552, 1737811433, -390892463, 1057657444, -785215522, 599309037, 1307418413, 2007701313, 316956452}, Color.red(0) + 23, objArr12);
                                        Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                        Object[] objArr13 = new Object[1];
                                        l((byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), View.resolveSize(0, 0) + 524460570, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2010221568, (short) (ViewConfiguration.getPressedStateDuration() >> 16), (-80) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr13);
                                        try {
                                            Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                            Object[] objArr15 = new Object[1];
                                            l((byte) ExpandableListView.getPackedPositionType(0L), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 524460563, KeyEvent.normalizeMetaState(0) + 2010221580, (short) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (-61) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr15);
                                            Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                            Object[] objArr16 = new Object[1];
                                            l((byte) ((-16777216) - Color.rgb(0, 0, 0)), 524460570 - (Process.myTid() >> 22), 2010221612 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (short) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), (-79) - (Process.myPid() >> 22), objArr16);
                                            Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                            Object[] objArr17 = new Object[1];
                                            l((byte) View.MeasureSpec.makeMeasureSpec(0, 0), Gravity.getAbsoluteGravity(0, 0) + 524460564, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 2010221625, (short) (ViewConfiguration.getPressedStateDuration() >> 16), ExpandableListView.getPackedPositionType(0L) - 63, objArr17);
                                            Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                            Object[] objArr18 = new Object[1];
                                            m(new int[]{-1230887018, 26619563, 1177645353, -1658228619, -132293809, 1238337543}, 10 - View.getDefaultSize(0, 0), objArr18);
                                            Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                            int length = objArr19.length;
                                            int i13 = 0;
                                            while (i13 < length) {
                                                Object obj = objArr19[i13];
                                                Object[] objArr20 = new Object[1];
                                                m(new int[]{2103116492, 1650732089, 1822107374, -1842002380}, Color.red(i4) + 5, objArr20);
                                                try {
                                                    Object[] objArr21 = {((String) objArr20[i4]).intern()};
                                                    Object[] objArr22 = new Object[1];
                                                    l((byte) Color.green(i4), 524460573 - View.MeasureSpec.makeMeasureSpec(i4, i4), 2010221654 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4), (short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (-56) - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i4, i4), objArr22);
                                                    Class<?> cls5 = Class.forName(((String) objArr22[i4]).intern());
                                                    Object[] objArr23 = new Object[1];
                                                    l((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 524460569 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i4), 2010221690 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (short) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2) + 1), (-82) - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i4), objArr23);
                                                    Object objInvoke3 = cls5.getMethod(((String) objArr23[i4]).intern(), String.class).invoke(null, objArr21);
                                                    try {
                                                        Object[] objArr24 = new Object[1];
                                                        m(new int[]{560362620, 1999940394, 1003813724, -1506489552, 1737811433, -390892463, 1057657444, -785215522, 967336402, -839098718, -765359543, 1193286649, -520862437, 2021970332}, (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 28, objArr24);
                                                        Class<?> cls6 = Class.forName(((String) objArr24[i4]).intern());
                                                        int mode = 11 - View.MeasureSpec.getMode(i4);
                                                        int i14 = i4;
                                                        Object[] objArr25 = new Object[1];
                                                        m(new int[]{680279788, -738689133, -1337987319, 1449208400, 577884535, -1348585361}, mode, objArr25);
                                                        try {
                                                            Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i14]).intern(), null).invoke(obj, null))};
                                                            Object[] objArr27 = new Object[1];
                                                            l((byte) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 524460574, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 2010221654, (short) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (-56) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr27);
                                                            Class<?> cls7 = Class.forName(((String) objArr27[i14]).intern());
                                                            Object[] objArr28 = new Object[1];
                                                            l((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 524460570 - (ExpandableListView.getPackedPositionForGroup(i14) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i14) == 0L ? 0 : -1)), Color.alpha(i14) + 2010221700, (short) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), (-74) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr28);
                                                            Object objInvoke4 = cls7.getMethod(((String) objArr28[i14]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                            int i15 = i14;
                                                            while (i15 < 2) {
                                                                Object obj2 = objArr3[i15];
                                                                try {
                                                                    int i16 = i14;
                                                                    Object[] objArr29 = new Object[1];
                                                                    l((byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 524460572 - ExpandableListView.getPackedPositionChild(0L), View.MeasureSpec.makeMeasureSpec(i16, i16) + 2010221718, (short) (ViewConfiguration.getKeyRepeatTimeout() >> 16), View.resolveSize(i16, i16) - 59, objArr29);
                                                                    Class<?> cls8 = Class.forName(((String) objArr29[i16]).intern());
                                                                    Object[] objArr30 = new Object[1];
                                                                    l((byte) (ViewConfiguration.getLongPressTimeout() >> 16), 524460569 - ImageFormat.getBitsPerPixel(0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2010221750, (short) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) - 70, objArr30);
                                                                    if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                        Object[] objArr31 = {new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                                                                        int i17 = ~new Random().nextInt();
                                                                        int i18 = i3 + ((((-1399335346) + (((~((-434069444) | i17)) | (-293644002)) * (-933))) + (((~(i17 | (-293644002))) | 40992) * 933)) - 1298110948);
                                                                        int i19 = (i18 << 13) ^ i18;
                                                                        int i20 = i19 ^ (i19 >>> 17);
                                                                        ((int[]) objArr31[c])[0] = i20 ^ (i20 << 5);
                                                                        return objArr31;
                                                                    }
                                                                    i15++;
                                                                    i14 = 0;
                                                                } catch (Throwable th2) {
                                                                    Throwable cause = th2.getCause();
                                                                    if (cause != null) {
                                                                        throw cause;
                                                                    }
                                                                    throw th2;
                                                                }
                                                            }
                                                            i13++;
                                                            i4 = 0;
                                                            c2 = '0';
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
                                            Object[] objArr32 = new Object[4];
                                            objArr32[0] = new int[]{i2};
                                            objArr32[1] = new int[]{i2};
                                            objArr32[c] = new int[1];
                                            objArr32[2] = null;
                                            int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
                                            int i21 = i3 + (-657984918) + (((~(startElapsedRealtime2 | 235192619)) | (-526370172)) * 305) + (((~((~startElapsedRealtime2) | 235192619)) | (-492520826)) * 305);
                                            int i22 = i21 ^ (i21 << 13);
                                            int i23 = i22 ^ (i22 >>> 17);
                                            ((int[]) objArr32[c])[0] = i23 ^ (i23 << 5);
                                            return objArr32;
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
                            th = th10;
                            Throwable cause9 = th.getCause();
                            if (cause9 != null) {
                                throw cause9;
                            }
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                c = 3;
            }
        }

        static void init$0() {
            $$a = new byte[]{31, -41, 1, -40};
            $$b = 54;
        }

        private static void l(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            int i5;
            int i10;
            long j2;
            long j3;
            int i11;
            int i12;
            int i13;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            char c = 2;
            try {
                int i14 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
                int i15 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1142;
                    int windowTouchSlop = 19 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    byte b3 = (byte) ($$b & 235);
                    byte b4 = (byte) ($$a[2] - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, windowTouchSlop, scrollBarSize, -1683136635, false, $$c(b3, b4, b4), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                boolean z = iIntValue == -1;
                if (z) {
                    byte[] bArr = f;
                    if (bArr != null) {
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        i10 = 0;
                        while (i15 < length) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 1349;
                                int threadPriority = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                                char threadPriority2 = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 40574);
                                byte b5 = (byte) ($$a[c] - 1);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, threadPriority, threadPriority2, 174696306, false, $$c((byte) 35, b5, b5), new Class[]{cls});
                            }
                            bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i15++;
                            i14 = i14;
                            c = 2;
                        }
                        bArr = bArr2;
                    } else {
                        i10 = 0;
                    }
                    i5 = i14;
                    j2 = 0;
                    j3 = -4629929882874451924L;
                    if (bArr != null) {
                        byte[] bArr3 = f;
                        Object[] objArr4 = new Object[2];
                        objArr4[i5] = Integer.valueOf(b);
                        objArr4[i10] = Integer.valueOf(i3);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            int maxKeyCode = 1142 - (KeyEvent.getMaxKeyCode() >> 16);
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                            char threadPriority3 = (char) ((Process.getThreadPriority(i10) + 20) >> 6);
                            byte b10 = (byte) ($$b & 235);
                            byte b11 = (byte) ($$a[2] - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, doubleTapTimeout, threadPriority3, -1683136635, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                        $10 = ($11 + 113) % 128;
                    } else {
                        iIntValue = (short) (((short) (((long) g[i3 + ((int) (((long) b) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                    }
                } else {
                    i5 = 1;
                    i10 = 0;
                    j2 = 0;
                    j3 = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i16 = ((i3 + iIntValue) - 2) + ((int) (((long) b) ^ j3));
                    if (z) {
                        i11 = i5;
                    } else {
                        $11 = ($10 + 71) % 128;
                        i11 = i10;
                    }
                    lVar.c = i16 + i11;
                    int i17 = h;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i17);
                    objArr5[i5] = Integer.valueOf(i2);
                    objArr5[i10] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2159;
                        int packedPositionChild2 = 19 - ExpandableListView.getPackedPositionChild(j2);
                        char c2 = (char) (9701 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)));
                        byte b12 = (byte) ($$b & 232);
                        byte b13 = (byte) ($$a[2] - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, packedPositionChild2, c2, 936435359, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = f;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        int i18 = i10;
                        while (i18 < length2) {
                            int i19 = $11 + 57;
                            $10 = i19 % 128;
                            if (i19 % 2 != 0) {
                                bArr5[i18] = (byte) (((long) bArr4[i18]) ^ j3);
                                i18 <<= 1;
                            } else {
                                bArr5[i18] = (byte) (((long) bArr4[i18]) ^ j3);
                                i18++;
                            }
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i12 = i5;
                        i13 = i12;
                    } else {
                        i12 = i10;
                        i13 = i5;
                    }
                    while (true) {
                        lVar.e = i13;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i12 != 0) {
                            byte[] bArr6 = f;
                            int i20 = lVar.c;
                            lVar.c = i20 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i20]) ^ j3)) + s)) ^ b2));
                        } else {
                            short[] sArr = g;
                            int i21 = lVar.c;
                            lVar.c = i21 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i21]) ^ j3)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i13 = lVar.e + 1;
                    }
                }
                objArr[i10] = sb.toString();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        private static void m(int[] iArr, int i2, Object[] objArr) throws Throwable {
            int i3;
            int i4;
            long j2;
            n nVar = new n();
            char[] cArr = new char[4];
            int i5 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = i;
            int i10 = 451735595;
            Class cls = Integer.TYPE;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i11 = 0;
                while (i11 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                        if (objE == null) {
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 2218;
                            int packedPositionType = 20 - ExpandableListView.getPackedPositionType(0L);
                            char cMyTid = (char) (Process.myTid() >> 22);
                            byte b2 = (byte) ($$b & 11);
                            byte b3 = (byte) (b2 - 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionChild, packedPositionType, cMyTid, -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i11++;
                        i10 = i10;
                        i5 = i5;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                i3 = i5;
                i4 = i10;
                j2 = 0;
                $10 = ($11 + 5) % 128;
                iArr2 = iArr3;
            } else {
                i3 = 2;
                i4 = 451735595;
                j2 = 0;
            }
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = i;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i12 = 0;
                while (i12 < length3) {
                    int i13 = $10 + 37;
                    $11 = i13 % 128;
                    if (i13 % 2 == 0) {
                        Object[] objArr3 = {Integer.valueOf(iArr5[i12])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE2 == null) {
                            int absoluteGravity = 2217 - Gravity.getAbsoluteGravity(0, 0);
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 20;
                            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(j2);
                            byte b4 = (byte) ($$b & 11);
                            byte b5 = (byte) (b4 - 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, iIndexOf, packedPositionGroup, -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i12 %= 0;
                    } else {
                        cArr = cArr;
                        iArr5 = iArr5;
                        Object[] objArr4 = {Integer.valueOf(iArr5[i12])};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                        if (objE3 == null) {
                            int iMakeMeasureSpec = 2217 - View.MeasureSpec.makeMeasureSpec(0, 0);
                            int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20;
                            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                            byte b10 = (byte) ($$b & 11);
                            byte b11 = (byte) (b10 - 2);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iIndexOf2, cResolveOpacity, -1131886286, false, $$c(b10, b11, b11), new Class[]{cls});
                        }
                        iArr6[i12] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                        i12++;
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
                int i14 = nVar.d;
                if (i14 >= iArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                int i15 = iArr[i14];
                char c2 = (char) (i15 >> 16);
                cArr3[c] = c2;
                char c3 = (char) i15;
                byte b12 = 1;
                cArr3[1] = c3;
                int i16 = 16;
                char c4 = (char) (iArr[i14 + 1] >> 16);
                cArr3[i3] = c4;
                char c5 = (char) iArr[i14 + 1];
                cArr3[3] = c5;
                nVar.e = (c2 << 16) + c3;
                nVar.b = (c4 << 16) + c5;
                n.a(iArr4);
                int i17 = 0;
                while (i17 < i16) {
                    int i18 = $11 + 59;
                    $10 = i18 % 128;
                    if (i18 % 2 != 0) {
                        int i19 = nVar.e ^ iArr4[i17];
                        nVar.e = i19;
                        int iD = n.d(i19);
                        Object[] objArr5 = new Object[4];
                        objArr5[3] = nVar;
                        objArr5[i3] = nVar;
                        objArr5[b12] = Integer.valueOf(iD);
                        objArr5[0] = nVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                        if (objE4 == null) {
                            int iIndexOf3 = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1200;
                            int threadPriority = 18 - ((Process.getThreadPriority(0) + 20) >> 6);
                            char cMyPid = (char) (Process.myPid() >> 22);
                            byte b13 = (byte) ($$a[i3] - b12);
                            byte b14 = b13;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, threadPriority, cMyPid, -1545368315, false, $$c(b13, b14, b14), new Class[]{Object.class, cls, Object.class, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        nVar.e = nVar.b;
                        nVar.b = iIntValue;
                        i17 += 116;
                    } else {
                        b12 = b12;
                        int i20 = nVar.e ^ iArr4[i17];
                        nVar.e = i20;
                        int iD2 = n.d(i20);
                        Object[] objArr6 = new Object[4];
                        objArr6[3] = nVar;
                        objArr6[i3] = nVar;
                        objArr6[b12] = Integer.valueOf(iD2);
                        objArr6[0] = nVar;
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                        if (objE5 == null) {
                            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> i16) + 1199;
                            int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 18;
                            char cMyPid2 = (char) (Process.myPid() >> 22);
                            byte b15 = (byte) ($$a[i3] - 1);
                            byte b16 = b15;
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, iResolveOpacity, cMyPid2, -1545368315, false, $$c(b15, b16, b16), new Class[]{Object.class, cls, Object.class, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                        nVar.e = nVar.b;
                        nVar.b = iIntValue2;
                        i17++;
                        i16 = i16;
                    }
                    b12 = b12;
                }
                byte b17 = b12;
                int i21 = nVar.e;
                int i22 = nVar.b;
                nVar.e = i22;
                nVar.b = i21;
                int i23 = i21 ^ iArr4[i16];
                nVar.b = i23;
                int i24 = i22 ^ iArr4[17];
                nVar.e = i24;
                cArr3[0] = (char) (i24 >>> 16);
                cArr3[b17] = (char) i24;
                cArr3[i3] = (char) (i23 >>> 16);
                cArr3[3] = (char) i23;
                n.a(iArr4);
                int i25 = nVar.d;
                cArr2[i25 * 2] = cArr3[0];
                cArr2[(i25 * 2) + 1] = cArr3[b17];
                cArr2[(i25 * 2) + 2] = cArr3[i3];
                cArr2[(i25 * 2) + 3] = cArr3[3];
                Object[] objArr7 = new Object[i3];
                objArr7[b17] = nVar;
                objArr7[0] = nVar;
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE6 == null) {
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1199;
                    int trimmedLength = 18 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    i3 = 2;
                    byte b18 = $$a[2];
                    byte b19 = (byte) (b18 - 1);
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, trimmedLength, jumpTapTimeout, -898472669, false, $$c(b18, b19, b19), new Class[]{Object.class, Object.class});
                } else {
                    i3 = 2;
                }
                ((Method) objE6).invoke(null, objArr7);
                c = 0;
            }
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
        public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
            k = (j + 53) % 128;
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            this.d.a().d(bluetoothGatt, this.a);
            int i2 = j + 75;
            k = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.b.d.d.d$d, reason: collision with other inner class name */
    public static final class C0095d extends com.assaabloy.mobilekeys.api.ble.b.d.c.d {
        private /* synthetic */ d a;
        private /* synthetic */ int b;
        private /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0095d(BluetoothGatt bluetoothGatt, d dVar, int i, int i2, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar) {
            super(bluetoothGatt, bVar);
            this.a = dVar;
            this.e = i;
            this.b = i2;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
        public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            this.a.a().c(bluetoothGatt, this.e, this.b);
        }
    }

    public static final class e extends com.assaabloy.mobilekeys.api.ble.b.d.c.d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$f = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static char b;
        private static int d;
        private static long e;
        private static int j;
        private /* synthetic */ d c;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$g(short r7, short r8, int r9) {
            /*
                int r9 = 121 - r9
                int r7 = r7 + 4
                int r8 = r8 * 3
                int r8 = 1 - r8
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.e.$$c
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L13
                r3 = r9
                r4 = r2
                r9 = r7
                goto L28
            L13:
                r3 = r2
            L14:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                int r7 = r7 + 1
                if (r4 != r8) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r6
            L28:
                int r7 = r7 + r3
                r3 = r9
                r9 = r7
                r7 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.e.$$g(short, short, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a = 0;
            j = 1;
            e = -5063132714524906105L;
            d = 739601799;
            b = (char) 41982;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(BluetoothGatt bluetoothGatt, d dVar, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar) {
            super(bluetoothGatt, bVar);
            this.c = dVar;
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] b(android.content.Context r27, int r28, int r29, int r30) {
            /*
                Method dump skipped, instruction units count: 1475
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.e.b(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            char[] charArray3;
            String str4 = ResidentOffersDataFactory.EMPTY_STRING;
            if (str3 != null) {
                $10 = ($11 + 89) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            if (str2 != null) {
                $10 = ($11 + 93) % 128;
                charArray2 = str2.toCharArray();
            } else {
                charArray2 = str2;
            }
            char[] cArr2 = charArray2;
            int i2 = 2;
            int i3 = 0;
            if (str != null) {
                int i4 = $10 + 39;
                $11 = i4 % 128;
                if (i4 % 2 == 0) {
                    charArray3 = str.toCharArray();
                    int i5 = 25 / 0;
                } else {
                    charArray3 = str.toCharArray();
                }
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
            cArr4[0] = (char) (cArr4[0] ^ c);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length3 = cArr2.length;
            char[] cArr6 = new char[length3];
            hVar.d = 0;
            while (hVar.d < length3) {
                try {
                    Object[] objArr2 = {hVar};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 841, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16, (char) (59308 - View.combineMeasuredStates(i3, i3)), -1275604324, false, "s", new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {hVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                    if (objE2 == null) {
                        byte b2 = (byte) (-1);
                        byte b3 = (byte) (b2 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1199, 18 - Drawable.resolveOpacity(i3, i3), (char) View.MeasureSpec.getSize(i3), 1884845281, false, $$g(b2, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    int i10 = cArr4[hVar.d % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[i2] = Integer.valueOf(cArr5[iIntValue]);
                    objArr4[1] = Integer.valueOf(i10);
                    objArr4[i3] = hVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                    Class cls = Integer.TYPE;
                    if (objE3 == null) {
                        byte b4 = (byte) (-1);
                        byte b5 = (byte) (b4 + 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - (ViewConfiguration.getPressedStateDuration() >> 16), Process.getGidForName(str4) + 21, (char) (TextUtils.lastIndexOf(str4, '0', i3) + 1), -668933860, false, $$g(b4, b5, (byte) (b5 | 9)), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                    int i11 = cArr4[iIntValue2] * 32718;
                    char c2 = cArr5[iIntValue];
                    int i12 = i2;
                    Object[] objArr5 = new Object[i12];
                    objArr5[1] = Integer.valueOf(c2);
                    objArr5[0] = Integer.valueOf(i11);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                    if (objE4 == null) {
                        byte b10 = (byte) (-1);
                        byte b11 = (byte) (b10 + 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (Process.myTid() >> 22) + 20, (char) (ViewConfiguration.getTouchSlop() >> 8), 1325999519, false, $$g(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    char c3 = hVar.e;
                    cArr4[iIntValue2] = c3;
                    int i13 = hVar.d;
                    cArr6[i13] = (char) (((((long) (c3 ^ cArr2[i13])) ^ (e ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) d) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) b) ^ (-5063132714524906105L)))));
                    hVar.d = i13 + 1;
                    i2 = i12;
                    str4 = str4;
                    i3 = 0;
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

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(byte r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.e.$$a
                int r7 = r7 + 98
                int r6 = r6 * 2
                int r1 = r6 + 1
                int r8 = r8 * 3
                int r8 = 3 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2d
            L15:
                r3 = r2
            L16:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L27:
                r3 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r3
                r3 = r5
            L2d:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.e.g(byte, byte, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{91, 89, 91, -81};
            $$b = 175;
        }

        static void init$1() {
            $$c = new byte[]{42, 38, 105, -54};
            $$f = 136;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
        public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
            j = (a + 85) % 128;
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            this.c.a().d(bluetoothGatt);
            int i = a + 117;
            j = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    public static final class f extends com.assaabloy.mobilekeys.api.ble.b.d.c.d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$f = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static int c;
        private /* synthetic */ d d;
        private /* synthetic */ int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$g(int r6, short r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.f.$$c
                int r6 = r6 * 2
                int r6 = r6 + 102
                int r8 = r8 + 4
                int r7 = r7 * 4
                int r1 = 1 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L18
                r6 = r7
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2f
            L18:
                r3 = r2
            L19:
                int r8 = r8 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                int r3 = r3 + 1
                r4 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L2f:
                int r8 = -r8
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.f.$$g(int, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a = 0;
            c = 1;
            b = -2108220382;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(BluetoothGatt bluetoothGatt, d dVar, int i, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar) {
            super(bluetoothGatt, bVar);
            this.d = dVar;
            this.e = i;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0456  */
        /* JADX WARN: Code duplicated, block: B:52:0x0460 A[Catch: Exception -> 0x045e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x045e, blocks: (B:48:0x041c, B:52:0x0460, B:54:0x049e, B:56:0x04a6, B:57:0x04ac, B:53:0x046a), top: B:86:0x041c, inners: #4 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x04e8  */
        /* JADX WARN: Code duplicated, block: B:62:0x04ea A[Catch: Exception -> 0x04e8, TRY_LEAVE, TryCatch #6 {Exception -> 0x04e8, blocks: (B:59:0x04af, B:62:0x04ea, B:64:0x0528, B:66:0x0530, B:67:0x0536, B:63:0x04f4), top: B:93:0x04af, inners: #8 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x04af A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] b(int i, int i2) throws Throwable {
            float f;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            FileReader fileReader2;
            BufferedReader bufferedReader2;
            c = (a + 39) % 128;
            float f2 = 0.0f;
            try {
                Object[] objArr3 = new Object[1];
                f((ViewConfiguration.getTapTimeout() >> 16) + 9, false, "\uffdd\t\b\b\uffff�\u000e\uffff\ufffe\u0003\r\uffde\uffff￼\u000f\u0001\u0001\uffff\f", ExpandableListView.getPackedPositionChild(0L) + 20, 240 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                f((Process.myTid() >> 22) + 12, false, "\u0000\uffdf\b\u000b\uffdd\ufffe\ufffb\u000e\u0000\u0000\ufffe\u000b\u0010\ufffa\u0002\r\u0002\u0007", 18 - Color.alpha(0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 241, objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        f = f2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = i2 + ((~(i | 195251559)) * 420) + 817628304 + (((~(195251559 | (~i))) | 195037477) * 420);
                        int i5 = (i4 << 13) ^ i4;
                        int i10 = i5 ^ (i5 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    int i11 = 6 - (AudioTrack.getMinVolume() > f2 ? 1 : (AudioTrack.getMinVolume() == f2 ? 0 : -1));
                    int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 17;
                    int i12 = 234 - (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1));
                    f = f2;
                    try {
                        Object[] objArr5 = new Object[1];
                        f(i11, false, "ￎ￤\u0005\u0002\u0015\u0007\u0001\u000e\u0004\u0012\u000f\t\u0004ￎ\u000f\u0013", iAxisFromString, i12, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            c = (a + 83) % 128;
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                            int iMyPid = Process.myPid();
                            int i13 = ~iMyPid;
                            int i14 = i2 + (-1328965368) + (((-83886210) | i13) * (-369)) + (((~((-820510503) | i13)) | (-92797058)) * (-369)) + (((~(iMyPid | 820510502)) | (-904396712) | (~(i13 | (-8910849)))) * 369) + 16;
                            int i15 = (i14 << 13) ^ i14;
                            int i16 = i15 ^ (i15 >>> 17);
                            ((int[]) objArr[3])[0] = i16 ^ (i16 << 5);
                            break;
                        }
                        i3++;
                        f2 = f;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                        int i17 = ~i;
                        int i18 = i2 + 1564972066 + ((i | 499343039) * (-859)) + (((~(499343039 | i17)) | (~((-226494118) | i))) * 859) + (((~((-228370406) | i17)) | 1876288) * 859) + 16;
                        int i19 = (i18 << 13) ^ i18;
                        int i20 = i19 ^ (i19 >>> 17);
                    }
                }
            } catch (Exception unused2) {
                f = f2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                a = (c + 89) % 128;
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int iIndexOf = 1914 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    int iResolveSize = View.resolveSize(0, 0) + 19;
                    char jumpTapTimeout = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 51163);
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 - 1);
                    Object[] objArr6 = new Object[1];
                    g(b2, b3, (byte) (b3 + 1), objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, iResolveSize, jumpTapTimeout, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = -1139091869;
                long j2 = -375;
                long j3 = (j2 * j) + (j2 * jLongValue);
                long j4 = 376;
                long elapsedCpuTime = (int) Process.getElapsedCpuTime();
                long j5 = -1;
                long j10 = j ^ j5;
                long j11 = (j | jLongValue) ^ j5;
                long j12 = j3 + ((elapsedCpuTime | ((j10 | (jLongValue ^ j5)) ^ j5) | j11) * j4) + (((long) (-376)) * ((((elapsedCpuTime ^ j5) | j) ^ j5) | j11)) + (j4 * (jLongValue | ((j10 | elapsedCpuTime) ^ j5))) + ((long) 1488290692);
                int iNextInt = new Random().nextInt();
                int i21 = ((int) (j12 >> 32)) & (1684820802 + (((~((-1676065677) | iNextInt)) | 562041092) * (-140)) + ((~((-1114024585) | iNextInt)) * 70) + (((~(iNextInt | (-1181675209))) | 629691716) * 70));
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i22 = (~(1473769935 | iElapsedRealtime)) | 2624544;
                if ((i21 | (((int) j12) & ((-1537497691) + (i22 * 992) + ((i22 | (~((~iElapsedRealtime) | (-1439850955)))) * (-496)) + ((iElapsedRealtime | 36543525) * 496)))) == 1) {
                    c = (a + 77) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int priority = Thread.currentThread().getPriority();
                    int i23 = ~priority;
                    int i24 = i2 + 2085736733 + (((~(i23 | (-168826807))) | 167772580 | (~((-895486026) | priority))) * 717) + (((~(priority | (-168826807))) | (~(i23 | (-895486026))) | 167772580) * 717) + 16;
                    int i25 = (i24 << 13) ^ i24;
                    int i26 = i25 ^ (i25 >>> 17);
                    ((int[]) objArr2[3])[0] = i26 ^ (i26 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i27 = ~i;
                    int i28 = i2 + (-884919944) + (((~((-242116121) | i27)) | 485597324) * (-90)) + (((~((-242116121) | i)) | (-520087197)) * (-45)) + (((~(i27 | 485597324)) | (-242116121) | (~((-485597325) | i))) * 45);
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    int i31 = c + 105;
                    a = i31 % 128;
                    if (i31 % 2 == 0) {
                        return objArr2;
                    }
                    throw null;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    f((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 5, false, "\u000f\ufffe\u0000\u0002\u000fￌ\u0010\u0016\u0010ￌ\b\u0002\u000f\u000b\u0002\tￌ\u0001\u0002\uffff\u0012\u0004ￌ\u0011\u000f\ufffe\u0000\u0006\u000b\u0004ￌ\u0000\u0012\u000f\u000f\u0002\u000b\u0011￼\u0011", 40 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), ImageFormat.getBitsPerPixel(0) + 238, objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    try {
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                f(4 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)), false, "\uffff\u0000\u0001", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 2, 249 - Drawable.resolveOpacity(0, 0), objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                f((SystemClock.uptimeMillis() > r4 ? 1 : (SystemClock.uptimeMillis() == r4 ? 0 : -1)) + 28, true, "\n\u0000\uffff\f\u0003�\u0003\u0001\uffff\u0010\u0012\u0004ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\u0001\r\u0010\u000eￍ\u0002\u0003", 31 - Color.alpha(0), (Process.myTid() >> 22) + 236, objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        f(1 - Drawable.resolveOpacity(0, 0), false, "\u0000", (ViewConfiguration.getGlobalActionKeyTimeout() > r4 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r4 ? 0 : -1)), (SystemClock.elapsedRealtime() > r4 ? 1 : (SystemClock.elapsedRealtime() == r4 ? 0 : -1)) + 186, objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    c = (a + 5) % 128;
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        f(KeyEvent.getDeadChar(0, 0) + 17, false, "\u0010\uffff\u0001\u0007\f\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005�\r\fￍ\u0011\u0017\u0011ￍ\t\u0003\u0010\f\u0003\nￍ\u0002\u0003\u0000\u0013\u0005ￍ\u0012", 36 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 236, objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                f(1 - (ViewConfiguration.getLongPressTimeout() >> 16), false, "\u0000", (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)) + 1, 187 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th3) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th3;
                                            }
                                        } else {
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                    if (zEquals2 && str != null) {
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                                        int iNextInt2 = new Random().nextInt();
                                        int i32 = i2 + (-56088080) + (((~(iNextInt2 | 147884391)) | (-579829054)) * (-668)) + ((147884391 | (~((-579829054) | iNextInt2))) * 1336) + ((iNextInt2 | (-571438105)) * 668) + 16;
                                        int i33 = i32 ^ (i32 << 13);
                                        int i34 = i33 ^ (i33 >>> 17);
                                        ((int[]) objArr13[3])[0] = i34 ^ (i34 << 5);
                                        return objArr13;
                                    }
                                }
                                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
                                int i35 = ~(new Random().nextInt(884802994) | 537520406);
                                int i36 = i2 + (((727708824 | i35) * (-658)) - 2067664956) + ((i35 | 190190728) * 658);
                                int i37 = i36 ^ (i36 << 13);
                                int i38 = i37 ^ (i37 >>> 17);
                                ((int[]) objArr14[3])[0] = i38 ^ (i38 << 5);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        c = (a + 61) % 128;
                        Object[] objArr15 = new Object[1];
                        f((SystemClock.uptimeMillis() > r4 ? 1 : (SystemClock.uptimeMillis() == r4 ? 0 : -1)) + 28, true, "\n\u0000\uffff\f\u0003�\u0003\u0001\uffff\u0010\u0012\u0004ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\u0001\r\u0010\u000eￍ\u0002\u0003", 31 - Color.alpha(0), (Process.myTid() >> 22) + 236, objArr15);
                        file2 = new File(((String) objArr15[0]).intern());
                        if (file2.canRead()) {
                            c = (a + 5) % 128;
                            zEquals = false;
                        } else {
                            fileReader2 = new FileReader(file2);
                            bufferedReader2 = new BufferedReader(fileReader2);
                            String line4 = bufferedReader2.readLine();
                            Object[] objArr16 = new Object[1];
                            f(1 - Drawable.resolveOpacity(0, 0), false, "\u0000", (ViewConfiguration.getGlobalActionKeyTimeout() > r4 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == r4 ? 0 : -1)), (SystemClock.elapsedRealtime() > r4 ? 1 : (SystemClock.elapsedRealtime() == r4 ? 0 : -1)) + 186, objArr16);
                            zEquals = line4.equals(((String) objArr16[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        }
                    } catch (Exception unused4) {
                    }
                } catch (Exception unused5) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    f(KeyEvent.getDeadChar(0, 0) + 17, false, "\u0010\uffff\u0001\u0007\f\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005�\r\fￍ\u0011\u0017\u0011ￍ\t\u0003\u0010\f\u0003\nￍ\u0002\u0003\u0000\u0013\u0005ￍ\u0012", 36 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 236, objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        f(1 - (ViewConfiguration.getLongPressTimeout() >> 16), false, "\u0000", (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)) + 1, 187 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int iNextInt3 = new Random().nextInt();
                        int i39 = i2 + (-56088080) + (((~(iNextInt3 | 147884391)) | (-579829054)) * (-668)) + ((147884391 | (~((-579829054) | iNextInt3))) * 1336) + ((iNextInt3 | (-571438105)) * 668) + 16;
                        int i310 = i39 ^ (i39 << 13);
                        int i311 = i310 ^ (i310 >>> 17);
                        ((int[]) objArr19[3])[0] = i311 ^ (i311 << 5);
                        return objArr19;
                    }
                }
                Object[] objArr110 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int i312 = ~(new Random().nextInt(884802994) | 537520406);
                int i313 = i2 + (((727708824 | i312) * (-658)) - 2067664956) + ((i312 | 190190728) * 658);
                int i314 = i313 ^ (i313 << 13);
                int i315 = i314 ^ (i314 >>> 17);
                ((int[]) objArr110[3])[0] = i315 ^ (i315 << 5);
                return objArr110;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        /* JADX WARN: Code duplicated, block: B:46:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:47:0x01d1  */
        private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            int i4;
            int i5 = $11 + 95;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            char[] charArray = str != null ? str.toCharArray() : str;
            m mVar = new m();
            char[] cArr = new char[i2];
            mVar.d = 0;
            while (true) {
                int i10 = mVar.d;
                if (i10 >= i2) {
                    break;
                }
                char c2 = charArray[i10];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr[i10] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int fadingEdgeLength = 1274 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int iMyPid = (Process.myPid() >> 22) + 19;
                        char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        byte b2 = (byte) ($$f - 2);
                        i4 = 224540892;
                        byte b3 = b2;
                        String str$$g = $$g(b2, b3, (byte) (b3 - 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, iMyPid, maximumFlingVelocity, 852698796, false, str$$g, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        int i11 = 1161 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 19;
                        char scrollBarSize = (char) (4786 - (ViewConfiguration.getScrollBarSize() >> 8));
                        byte b4 = (byte) ($$f - 1);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i11, packedPositionGroup, scrollBarSize, -1425669691, false, $$g(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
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
                mVar.c = i;
                char[] cArr2 = new char[i2];
                System.arraycopy(cArr, 0, cArr2, 0, i2);
                int i12 = mVar.c;
                System.arraycopy(cArr2, 0, cArr, i2 - i12, i12);
                int i13 = mVar.c;
                System.arraycopy(cArr2, i13, cArr, 0, i2 - i13);
            }
            if (z) {
                int i14 = $10 + 119;
                $11 = i14 % 128;
                int i15 = i14 % 2;
                char[] cArr3 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i16 = mVar.d;
                    if (i16 >= i2) {
                        break;
                    }
                    int i17 = $11 + 97;
                    $10 = i17 % 128;
                    if (i17 % 2 != 0) {
                        cArr3[i16] = cArr[i2 % i16];
                        Object[] objArr4 = {mVar, mVar};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE3 == null) {
                            int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1161;
                            int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                            char fadingEdgeLength2 = (char) (4786 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                            byte b10 = (byte) ($$f - 1);
                            byte b11 = (byte) (b10 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, packedPositionChild, fadingEdgeLength2, -1425669691, false, $$g(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE3).invoke(null, objArr4);
                    } else {
                        cArr3[i16] = cArr[(i2 - i16) - 1];
                        Object[] objArr5 = {mVar, mVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                        if (objE4 == null) {
                            int iRgb = (-16776055) - Color.rgb(0, 0, 0);
                            int i18 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                            char mode = (char) (View.MeasureSpec.getMode(0) + 4786);
                            byte b12 = (byte) ($$f - 1);
                            byte b13 = (byte) (b12 - 1);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, i18, mode, -1425669691, false, $$g(b12, b13, (byte) (b13 - 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    }
                }
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
        }

        private static void g(short s, short s2, byte b2, Object[] objArr) {
            int i = s2 + 4;
            int i2 = b2 * 3;
            byte[] bArr = $$a;
            int i3 = 99 - (s * 4);
            byte[] bArr2 = new byte[i2 + 1];
            int i4 = -1;
            if (bArr == null) {
                i3 += i2;
            }
            while (true) {
                i4++;
                bArr2[i4] = (byte) i3;
                if (i4 == i2) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                } else {
                    i++;
                    i3 += bArr[i];
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{102, 79, -15, 122};
            $$b = 135;
        }

        static void init$1() {
            $$c = new byte[]{100, 45, -127, -123};
            $$f = 2;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
        public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
            a = (c + 27) % 128;
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            this.d.a().e(bluetoothGatt, this.e);
            int i = c + 117;
            a = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            int r8 = r8 * 2
            int r8 = 104 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.$$a
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L19
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2e
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            int r6 = r6 + 1
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2e:
            int r6 = r6 + r3
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        f = 1;
        c = -2108220229;
    }

    public d(@NotNull h hVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar, @Nullable BluetoothGattCallback bluetoothGattCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = bVar;
        this.b = bluetoothGattCallback;
        this.d = new WeakReference<>(hVar);
        try {
            Object[] objArr = {d.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.e = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - Color.red(0), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 43, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 4769), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a8  */
    private static void g(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        char[] charArray = str != null ? str.toCharArray() : str;
        m mVar = new m();
        char[] cArr = new char[i2];
        mVar.d = 0;
        while (true) {
            int i5 = mVar.d;
            if (i5 >= i2) {
                break;
            }
            $10 = ($11 + 123) % 128;
            char c2 = charArray[i5];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr[i5] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(c)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i10 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1273;
                    int i11 = 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    i4 = 224540892;
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, i11, touchSlop, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i4 = 224540892;
                }
                cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(0) + 1161, 19 - ExpandableListView.getPackedPositionType(0L), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 4786), -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
            mVar.c = i;
            char[] cArr2 = new char[i2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            int i12 = mVar.c;
            System.arraycopy(cArr2, 0, cArr, i2 - i12, i12);
            int i13 = mVar.c;
            System.arraycopy(cArr2, i13, cArr, 0, i2 - i13);
        }
        if (z) {
            char[] cArr3 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i14 = mVar.d;
                if (i14 >= i2) {
                    break;
                }
                int i15 = $11 + 53;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    cArr3[i14] = cArr[0];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (ViewConfiguration.getTapTimeout() >> 16) + 19, (char) (4786 - KeyEvent.normalizeMetaState(0)), -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr3[i14] = cArr[(i2 - i14) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1161, 20 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (4786 - View.resolveSize(0, 0)), -1425669691, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    static void init$0() {
        $$a = new byte[]{87, 87, 8, -84};
        $$b = 110;
    }

    @NotNull
    public final com.assaabloy.mobilekeys.api.ble.b.d.d.b a() {
        int i = f + 17;
        h = i % 128;
        if (i % 2 == 0) {
            return this.a;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.e, android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic) throws Throwable {
        BluetoothGattCallback bluetoothGattCallback;
        h = (f + 111) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, ResidentOffersDataFactory.EMPTY_STRING);
        super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
        if (this.a.d() != SessionState.HANDOVER || (bluetoothGattCallback = this.b) == null) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            h hVar = this.d.get();
            if (hVar != null) {
                hVar.c(new a(bluetoothGatt, this, value, this.a));
                return;
            }
            int i = h + 39;
            f = i % 128;
            if (i % 2 == 0) {
                int i2 = 7 / 0;
                return;
            }
            return;
        }
        int i3 = h + 81;
        int i4 = i3 % 128;
        f = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (bluetoothGattCallback != null) {
            int i5 = i4 + 45;
            h = i5 % 128;
            if (i5 % 2 == 0) {
                bluetoothGattCallback.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            } else {
                bluetoothGattCallback.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
                int i10 = 10 / 0;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r0 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.d.d.d.f = (r1 + 45) % 128;
        r0.onCharacteristicWrite(r3, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        com.assaabloy.mobilekeys.api.ble.b.d.d.d.f = (r1 + 101) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r0 != null) goto L12;
     */
    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.e, android.bluetooth.BluetoothGattCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCharacteristicWrite(@org.jetbrains.annotations.NotNull android.bluetooth.BluetoothGatt r3, @org.jetbrains.annotations.NotNull android.bluetooth.BluetoothGattCharacteristic r4, int r5) throws java.lang.Throwable {
        /*
            r2 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.onCharacteristicWrite(r3, r4, r5)
            com.assaabloy.mobilekeys.api.ble.b.d.d.b r0 = r2.a
            com.assaabloy.mobilekeys.api.ble.SessionState r0 = r0.d()
            com.assaabloy.mobilekeys.api.ble.SessionState r1 = com.assaabloy.mobilekeys.api.ble.SessionState.HANDOVER
            if (r0 != r1) goto L3f
            android.bluetooth.BluetoothGattCallback r0 = r2.b
            if (r0 == 0) goto L3f
            int r2 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.f
            int r2 = r2 + 31
            int r1 = r2 % 128
            com.assaabloy.mobilekeys.api.ble.b.d.d.d.h = r1
            int r2 = r2 % 2
            if (r2 == 0) goto L2c
            r2 = 70
            int r2 = r2 / 0
            if (r0 == 0) goto L38
            goto L2e
        L2c:
            if (r0 == 0) goto L38
        L2e:
            int r1 = r1 + 45
            int r1 = r1 % 128
            com.assaabloy.mobilekeys.api.ble.b.d.d.d.f = r1
            r0.onCharacteristicWrite(r3, r4, r5)
            return
        L38:
            int r1 = r1 + 101
            int r1 = r1 % 128
            com.assaabloy.mobilekeys.api.ble.b.d.d.d.f = r1
            return
        L3f:
            java.lang.ref.WeakReference<com.assaabloy.mobilekeys.api.internal.e.h> r4 = r2.d
            java.lang.Object r4 = r4.get()
            com.assaabloy.mobilekeys.api.internal.e.h r4 = (com.assaabloy.mobilekeys.api.internal.e.h) r4
            if (r4 == 0) goto L54
            com.assaabloy.mobilekeys.api.ble.b.d.d.b r5 = r2.a
            com.assaabloy.mobilekeys.api.ble.b.d.d.d$b r0 = new com.assaabloy.mobilekeys.api.ble.b.d.d.d$b
            r0.<init>(r3, r2, r5)
            r4.c(r0)
            return
        L54:
            int r2 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.f
            int r2 = r2 + 49
            int r3 = r2 % 128
            com.assaabloy.mobilekeys.api.ble.b.d.d.d.h = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L61
            return
        L61:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.onCharacteristicWrite(android.bluetooth.BluetoothGatt, android.bluetooth.BluetoothGattCharacteristic, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00d3, code lost:
    
        r5 = r5 + 23;
        r0 = r5 % 128;
        com.assaabloy.mobilekeys.api.ble.b.d.d.d.f = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00db, code lost:
    
        if ((r5 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00dd, code lost:
    
        r2 = r20.b;
        r5 = 37 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00e2, code lost:
    
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e5, code lost:
    
        r2 = r20.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00e7, code lost:
    
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00e9, code lost:
    
        r2.onConnectionStateChange(r21, r22, r23);
        com.assaabloy.mobilekeys.api.ble.b.d.d.d.f = (com.assaabloy.mobilekeys.api.ble.b.d.d.d.h + 87) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00f4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f5, code lost:
    
        r0 = r0 + 77;
        com.assaabloy.mobilekeys.api.ble.b.d.d.d.h = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00fd, code lost:
    
        if ((r0 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0101, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x00ce, code lost:
    
        if (r23 == 0) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00d1, code lost:
    
        if (r23 == 0) goto L10;
     */
    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.e, android.bluetooth.BluetoothGattCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onConnectionStateChange(@org.jetbrains.annotations.NotNull android.bluetooth.BluetoothGatt r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.onConnectionStateChange(android.bluetooth.BluetoothGatt, int, int):void");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.e, android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(@NotNull BluetoothGatt bluetoothGatt, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, int i) throws Throwable {
        BluetoothGattCallback bluetoothGattCallback;
        int i2 = h + 49;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, ResidentOffersDataFactory.EMPTY_STRING);
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            this.a.d();
            SessionState sessionState = SessionState.CONNECTING;
            throw null;
        }
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattDescriptor, ResidentOffersDataFactory.EMPTY_STRING);
        super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
        if (this.a.d() != SessionState.HANDOVER || (bluetoothGattCallback = this.b) == null) {
            h hVar = this.d.get();
            if (hVar != null) {
                hVar.c(new e(bluetoothGatt, this, this.a));
                return;
            }
            return;
        }
        if (bluetoothGattCallback != null) {
            int i3 = h + 39;
            f = i3 % 128;
            if (i3 % 2 != 0) {
                bluetoothGattCallback.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            } else {
                bluetoothGattCallback.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
                int i4 = 50 / 0;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.e, android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(@NotNull BluetoothGatt bluetoothGatt, int i, int i2) throws Throwable {
        BluetoothGattCallback bluetoothGattCallback;
        int i3 = h + 33;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            super.onMtuChanged(bluetoothGatt, i, i2);
            this.a.d();
            SessionState sessionState = SessionState.CONNECTING;
            throw null;
        }
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        super.onMtuChanged(bluetoothGatt, i, i2);
        if (this.a.d() == SessionState.HANDOVER && (bluetoothGattCallback = this.b) != null) {
            int i4 = (f + 49) % 128;
            h = i4;
            if (bluetoothGattCallback != null) {
                f = (i4 + 103) % 128;
                bluetoothGattCallback.onMtuChanged(bluetoothGatt, i, i2);
                return;
            }
            return;
        }
        h hVar = this.d.get();
        if (hVar == null) {
            f = (h + 111) % 128;
            return;
        }
        hVar.c(new c(bluetoothGatt, this, i, i2, this.a));
        int i5 = f + 121;
        h = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 5 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.e, android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(@NotNull BluetoothGatt bluetoothGatt, int i) throws Throwable {
        BluetoothGattCallback bluetoothGattCallback;
        f = (h + 47) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        super.onServicesDiscovered(bluetoothGatt, i);
        if (this.a.d() != SessionState.HANDOVER || (bluetoothGattCallback = this.b) == null) {
            h hVar = this.d.get();
            if (hVar != null) {
                hVar.c(new f(bluetoothGatt, this, i, this.a));
                return;
            }
            return;
        }
        if (bluetoothGattCallback != null) {
            h = (f + 9) % 128;
            bluetoothGattCallback.onServicesDiscovered(bluetoothGatt, i);
            int i2 = h + 11;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }
    }

    public static final class b extends com.assaabloy.mobilekeys.api.ble.b.d.c.d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int[] a;
        private static long c;
        private static int d;
        private static char[] e;
        private static int h;
        private /* synthetic */ d b;

        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        /* JADX WARN: Code duplicated, block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, byte r6, byte r7) {
            /*
                int r6 = r6 + 66
                int r5 = r5 * 3
                int r5 = 4 - r5
                int r7 = r7 * 4
                int r0 = r7 + 1
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L15
                r6 = r5
                r4 = r7
                r3 = r2
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r7) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                return r5
            L21:
                int r3 = r3 + 1
                r4 = r1[r5]
            L25:
                int r5 = r5 + 1
                int r6 = r6 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.b.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            h = 1;
            e = new char[]{62633, 33576, 7073, 37436, 10899, 41311, 14732, 45152, 18672, 51052, 24533, 54852, 28367, 59064, 32097, 62900, 35862, 1181, 37663, 11219, 41587, 15012, 45359, 18837, 49181, 22753, 53490, 28541, 59371, 32305, 63133, 36124, 1517, 40042, 5374, 41837, 15306, 45661, 62592, 33652, 7042, 37390, 10951, 41278, 14786, 45124, 18685, 51069, 24533, 54850, 28370, 59045, 32099, 62870, 35885, 1236, 37686, 11155, 41583, 15075, 45424, 18892, 49239, 22681, 53379, 28456, 59321, 32276, 63112, 62626, 33575, 7091, 37423, 10884, 41240, 14747, 45099, 18672, 51062, 24521, 54873, 28382, 59055, 32059, 62971, 35872, 1158, 37657, 11145, 41582, 15081, 45419, 62628, 33580, 7075, 37389, 10890, 41234, 14740, 45156, 18676, 51068, 24554, 54860, 28373, 59040, 32040, 62896, 35857, 62628, 33580, 7075, 37389, 10890, 41234, 14740, 45156, 18676, 51068, 24558, 54851, 28381, 59054, 62626, 33575, 7091, 37423, 10884, 41240, 14747, 45099, 18672, 51062, 24521, 54873, 28382, 59055, 32059, 62971, 35859, 1156, 37721, 11181, 41578, 15090, 45428, 18884, 49236, 22748, 53390, 28451, 59325, 32270, 62619, 33639, 7138, 37485, 10962, 62633, 33576, 7073, 37436, 10949, 41218, 14746, 45158, 18662, 51051, 24526, 54873, 28354, 59119, 32044, 62896, 35857, 1181, 37721, 11198, 41582, 15075, 45419, 18892, 49237, 22736, 53412, 28460, 59311, 32260, 63145, 36116, 1504, 40061, 5368, 41839, 15314, 41878, 54302, 19601, 50470, 32183, 63024, 28345, 59222, 8143, 36936, 2288, 11426, 23335, 50099, 18991, 62084, 31000, 57755, 26667, 37104, 8054, 34761, 3673, 46814, 16047, 42299, 11771, 21523, 56452, 19289, 62382, 31330, 58102, 26993, 37316, 6215, 32972, 2229, 46888, 55563, 44698, 13865, 49048, 1827, 36008, 5122, 40395, 25949, 60100, 29282, 62628, 33580, 7097, 37432, 10905, 41232, 14731, 45152, 18640, 51068, 24533, 54873, 28370, 59047, 32038, 62902, 35842, 1181, 37650, 62633, 33576, 7073, 37436, 10949, 41218, 14746, 45158, 18662, 51051, 24526, 54873, 28354, 59119, 32044, 62896, 35857, 1181, 37721, 11173, 41534, 15009, 45350, 18918, 49238, 22731, 53427, 28452, 59325, 32264, 63116, 36116, 1527, 40044};
            c = -4523276173616839863L;
            a = new int[]{568258262, -201704948, -36886192, 1184233562, 598663735, -1300291519, -31545381, 5664420, 1341453406, -920792360, -204343907, -309985832, -347388338, 1424655510, 1813662698, 1558274661, -2086657809, -1744214052};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(BluetoothGatt bluetoothGatt, d dVar, com.assaabloy.mobilekeys.api.ble.b.d.d.b bVar) {
            super(bluetoothGatt, bVar);
            this.b = dVar;
        }

        /* JADX WARN: Code duplicated, block: B:43:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:44:0x01c4  */
        private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            o oVar = new o();
            long[] jArr = new long[i];
            oVar.a = 0;
            while (true) {
                int i3 = oVar.a;
                if (i3 >= i) {
                    break;
                }
                try {
                    Object[] objArr2 = {Integer.valueOf(e[i2 + i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b = (byte) 0;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1216 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 18 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1794125508, false, $$c(b, (byte) (b | 44), b), new Class[]{cls});
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    Object[] objArr3 = {l, Long.valueOf(i3), Long.valueOf(c), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int i4 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2099;
                        int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                        char doubleTapTimeout = (char) (60986 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                        byte b2 = (byte) 0;
                        String str$$c = $$c(b2, (byte) (b2 | 45), b2);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i4, packedPositionChild, doubleTapTimeout, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i3] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {oVar, oVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 17 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
            int i5 = $10 + 123;
            while (true) {
                $11 = i5 % 128;
                int i10 = oVar.a;
                if (i10 >= i) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i11 = $10 + 25;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    cArr[i10] = (char) jArr[i10];
                    Object[] objArr5 = {oVar, oVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(0L) + 2386, (ViewConfiguration.getWindowTouchSlop() >> 8) + 17, (char) (4679 - Color.red(0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                    throw null;
                }
                cArr[i10] = (char) jArr[i10];
                Object[] objArr6 = {oVar, oVar};
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - View.MeasureSpec.getSize(0), View.getDefaultSize(0, 0) + 17, (char) (4679 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                i5 = $10 + 107;
            }
        }

        private static void g(int[] iArr, int i, Object[] objArr) throws Throwable {
            int i2;
            n nVar = new n();
            char[] cArr = new char[4];
            int i3 = 2;
            char[] cArr2 = new char[iArr.length * 2];
            int[] iArr2 = a;
            Class cls = Integer.TYPE;
            int i4 = 16;
            int i5 = 0;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i10 = 0;
                i2 = 451735595;
                while (i10 < length) {
                    int i11 = $11 + 57;
                    int i12 = i3;
                    $10 = i11 % 128;
                    if (i11 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                            if (objE == null) {
                                byte b = (byte) i5;
                                byte b2 = (byte) (b + 2);
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(i5) + 2218, (ViewConfiguration.getTapTimeout() >> 16) + 20, (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), -1131886286, false, $$c(b, b2, (byte) (b2 - 2)), new Class[]{cls});
                            }
                            iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        i4 = i4;
                        Object[] objArr3 = {Integer.valueOf(iArr2[i10])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = (byte) (b3 + 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 2217, 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ExpandableListView.getPackedPositionType(0L), -1131886286, false, $$c(b3, b4, (byte) (b4 - 2)), new Class[]{cls});
                        }
                        iArr3[i10] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                        i10++;
                    }
                    i3 = i12;
                    i4 = i4;
                    i5 = 0;
                }
                iArr2 = iArr3;
            } else {
                i2 = 451735595;
            }
            int i13 = i3;
            int i14 = i4;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = a;
            char c2 = '0';
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i15 = 0;
                while (i15 < length3) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i15])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE3 == null) {
                        int scrollDefaultDelay = 2217 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int i16 = 21 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2));
                        byte b5 = (byte) 0;
                        byte b10 = (byte) (b5 + 2);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, i16, cIndexOf, -1131886286, false, $$c(b5, b10, (byte) (b10 - 2)), new Class[]{cls});
                    }
                    iArr6[i15] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    i15++;
                    $10 = ($11 + 23) % 128;
                    c2 = c2;
                    cArr = cArr;
                    iArr5 = iArr5;
                }
                iArr5 = iArr6;
            }
            char[] cArr3 = cArr;
            char c3 = c2;
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            $11 = ($10 + 97) % 128;
            while (true) {
                int i17 = nVar.d;
                if (i17 >= iArr.length) {
                    String str = new String(cArr2, 0, i);
                    $11 = ($10 + 109) % 128;
                    objArr[0] = str;
                    return;
                }
                int i18 = iArr[i17];
                char c4 = (char) (i18 >> 16);
                cArr3[0] = c4;
                char c5 = (char) i18;
                cArr3[1] = c5;
                char c10 = (char) (iArr[i17 + 1] >> 16);
                cArr3[i13] = c10;
                char c11 = (char) iArr[i17 + 1];
                cArr3[3] = c11;
                nVar.e = (c4 << 16) + c5;
                nVar.b = (c10 << 16) + c11;
                n.a(iArr4);
                int i19 = 0;
                while (i19 < i14) {
                    int i20 = nVar.e ^ iArr4[i19];
                    nVar.e = i20;
                    int iD = n.d(i20);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i13] = nVar;
                    objArr5[1] = Integer.valueOf(iD);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        byte b11 = (byte) 0;
                        byte b12 = b11;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 1199, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1545368315, false, $$c(b11, b12, b12), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i19++;
                    i14 = 16;
                }
                int i21 = nVar.e;
                int i22 = nVar.b;
                nVar.e = i22;
                nVar.b = i21;
                i14 = 16;
                int i23 = i21 ^ iArr4[16];
                nVar.b = i23;
                int i24 = i22 ^ iArr4[17];
                nVar.e = i24;
                cArr3[0] = (char) (i24 >>> 16);
                cArr3[1] = (char) i24;
                cArr3[i13] = (char) (i23 >>> 16);
                cArr3[3] = (char) i23;
                n.a(iArr4);
                int i25 = nVar.d;
                cArr2[i25 * 2] = cArr3[0];
                cArr2[(i25 * 2) + 1] = cArr3[1];
                cArr2[(i25 * 2) + 2] = cArr3[i13];
                cArr2[(i25 * 2) + 3] = cArr3[3];
                int i26 = i13;
                Object[] objArr6 = new Object[i26];
                objArr6[1] = nVar;
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE5 == null) {
                    byte b13 = (byte) 0;
                    byte b14 = (byte) (b13 + 1);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - ((byte) KeyEvent.getModifierMetaStateMask()), 18 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (char) (AndroidCharacter.getMirror(c3) - '0'), -898472669, false, $$c(b13, b14, (byte) (b14 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE5).invoke(null, objArr6);
                i13 = i26;
            }
        }

        static void init$0() {
            $$a = new byte[]{106, 80, 18, 39};
            $$b = 216;
        }

        @Override // com.assaabloy.mobilekeys.api.ble.b.d.c.d
        public final void a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
            int i = d + 55;
            h = i % 128;
            if (i % 2 != 0) {
                Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
                this.b.a().d(bluetoothGatt);
            } else {
                Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
                this.b.a().d(bluetoothGatt);
                int i2 = 31 / 0;
            }
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] a(android.content.Context r25, int r26, int r27) {
            /*
                Method dump skipped, instruction units count: 1478
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.b.a(android.content.Context, int, int):java.lang.Object[]");
        }
    }
}
