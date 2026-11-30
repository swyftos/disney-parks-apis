package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.zip.Adler32;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class j implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final String a;

    @NotNull
    private static final String c;

    @NotNull
    private static final String d;

    @NotNull
    private static final String f;
    private static final int g;
    private static final int h;

    @NotNull
    private static final String[] i;

    @NotNull
    private static final String j;
    private static final short k;
    private static int l;
    private static char[] m;
    private static int n;
    private static int[] o;
    private static int r;
    private static int s;
    private static int t;

    @NotNull
    private final Log4KeysLogger b;

    @NotNull
    private final Context e;

    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long a;
        private static char[] b;
        private static int c;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, short r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.j.d.$$c
                int r7 = r7 + 110
                int r8 = r8 + 4
                int r6 = r6 * 3
                int r1 = r6 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L14
                r7 = r6
                r3 = r0
                r4 = r2
                r0 = r8
                goto L2a
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                int r8 = r8 + 1
                if (r3 != r6) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r3 = r0[r8]
                r5 = r0
                r0 = r8
                r8 = r3
                r3 = r5
            L2a:
                int r8 = -r8
                int r7 = r7 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.d.$$e(short, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            c = 1;
            b = new char[]{31543, 9944, 49392, 25316, 3304, 44770, 18567, 60042, 38035, 14001, 53391, 29366, 7244, 48705, 22621, 64102, 42106, 18046, 57344, 41153, 64802, 6965, 47389, 55051, 29969, 37743, 12611, 20337, 60761, 2912, 43348, 51112, 26034, 33719, 8586, 32643, 40321, 48951, 58061, 1240, 42747, 51437, 27382, 35980, 11979, 20625, 62136, 5354, 46741, 55375, 31301, 40005, 15978, 3689, 21440, 46549, 6122, 31165, 56292, 15773, 40839, 57728, 17342, 42424, 2030, 26974, 52050, 11586, 36712, 53617, 13100, 38152, 63259, 22787, 47932, 7457, 32555, 49369, 8836, 33991, 59108, 18680, 43765, 3221, 28291, 45202, 4748, 29880, 54859, 14419, 39500, 64637, 24167, 62637, 43353, 20313, 7655, 16461, 42576, 1144, 27263, 51246, 11781, 35842, 61971, 20602, 46641, 5162, 31430, 55511, 16075, 40191, 49847, 8427, 34438, 58517, 19085, 43186, 3747, 27796, 54101, 12619, 38731, 62845, 23400, 47468, 7962, 62706, 6520, 17617, 41668, 251, 28332, 52469, 10892, 34966, 63121, 21679, 45737, 4351, 32335, 56387, 14931, 39033, 50784, 9277, 33305, 57354, 19986, 44077, 2608, 26682, 55240, 13717, 37825, 61938, 24570, 48629, 7048, 31122, 42896, 1437, 25522, 49478};
            a = -8469054792584550090L;
        }

        private d() {
        }

        public static Object[] a(int i, int i2) throws Throwable {
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            try {
                Object[] objArr3 = new Object[1];
                e(18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 36765), MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                e(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19, (char) (21621 - Color.blue(0)), 19 - View.resolveSizeAndState(0, 0, 0), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int i4 = (~Thread.activeCount()) | 848808899;
                        int i5 = i2 + 1674263908 + (i4 * 495) + (((~i4) | 813697729) * 495);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        ((int[]) objArr[3])[0] = i11 ^ (i11 << 5);
                        break;
                    }
                    String str2 = strArr[i3];
                    Object[] objArr5 = new Object[1];
                    e(16 - View.combineMeasuredStates(0, 0), (char) (Color.red(0) + 19349), 37 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        int i12 = (c + 21) % 128;
                        d = i12;
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                        int i13 = (~((-959838121) | i)) | 807405224;
                        int i14 = i2 + 559098084 + (i13 * 992) + ((i13 | (~((~i) | (-79691780)))) * (-496)) + (((-232124676) | i) * 496) + 16;
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        c = (i12 + 87) % 128;
                        break;
                    }
                    i3++;
                    d = (c + 73) % 128;
                }
            } catch (Exception unused) {
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                int id = (int) Thread.currentThread().getId();
                int i17 = ~id;
                int i18 = i2 + 889676300 + (((~((-673461581) | i17)) | (~((-54251865) | id))) * 1900) + (((~(i17 | 54251864)) | (~(id | 673461580))) * (-950)) + (((~(id | 54251864)) | (~(i17 | 673461580))) * 950) + 16;
                int i19 = (i18 << 13) ^ i18;
                int i20 = i19 ^ (i19 >>> 17);
                ((int[]) objArr[3])[0] = i20 ^ (i20 << 5);
            }
            if (i != ((int[]) objArr[1])[0]) {
                d = (c + 11) % 128;
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 1915;
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                    char c2 = (char) (51164 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    f(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, keyRepeatDelay, c2, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = -19489954;
                long j2 = -574;
                long j3 = -1;
                long j4 = j ^ j3;
                long j5 = i;
                long j10 = j5 ^ j3;
                long j11 = ((jLongValue ^ j3) | j5) ^ j3;
                long j12 = (j2 * j) + (j2 * jLongValue) + (((long) 1150) * (((j4 | j10) ^ j3) | j11)) + (((long) (-575)) * (j11 | ((j10 | jLongValue) ^ j3))) + (((long) 575) * ((j3 ^ (j10 | j)) | ((j4 | j5) ^ j3))) + ((long) 368688777);
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i21 = ~iElapsedRealtime;
                int i22 = ((int) (j12 >> 32)) & (1687905420 + (((~(1887015936 | i21)) | (-970724949)) * (-90)) + (((~(1887015936 | iElapsedRealtime)) | 811078656) * (-45)) + (((~(iElapsedRealtime | 970724948)) | 1887015936 | (~(i21 | (-970724949)))) * 45));
                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                int i23 = ~((-1493636024) | (~startUptimeMillis));
                if ((i22 | (((int) j12) & (((4752392 | i23 | (~(1493636023 | startUptimeMillis))) * (-338)) + 169082085 + (((~(startUptimeMillis | 1498388415)) | i23) * 338)))) == 1) {
                    c = (d + 87) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int priority = Thread.currentThread().getPriority();
                    int i24 = i2 + (-1876831460) + (((~(250470835 | priority)) | 77595043) * (-502)) + ((~((~priority) | 1055779323)) * (-502)) + (((~(priority | (-978184281))) | 250470835) * 502) + 16;
                    int i25 = (i24 << 13) ^ i24;
                    int i26 = i25 ^ (i25 >>> 17);
                    ((int[]) objArr2[3])[0] = i26 ^ (i26 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int iMyTid = Process.myTid();
                    int i27 = ~iMyTid;
                    int i28 = i2 + 236095902 + (((~((-765760240) | i27)) | 38046794) * (-865)) + ((~(iMyTid | 765760239)) * 865) + (((~(38046794 | i27)) | (~(i27 | 765760239))) * 865);
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                    ((int[]) objArr2[3])[0] = i30 ^ (i30 << 5);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    e(40 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 64133), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 53, objArr7);
                    File file = new File(((String) objArr7[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr8 = new Object[1];
                            e(2 - ExpandableListView.getPackedPositionChild(0L), (char) View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getFadingEdgeLength() >> 16) + 93, objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                str = null;
                            } else {
                                c = (d + 77) % 128;
                                fileReader.close();
                                bufferedReader.close();
                                str = line;
                            }
                        } catch (Throwable th2) {
                            fileReader.close();
                            bufferedReader.close();
                            throw th2;
                        }
                    } else {
                        str = null;
                    }
                } catch (Exception unused2) {
                }
                try {
                    Object[] objArr9 = new Object[1];
                    e(31 - View.MeasureSpec.getSize(0), (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 59659), View.MeasureSpec.makeMeasureSpec(0, 0) + 96, objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            e(1 - (ViewConfiguration.getEdgeSlop() >> 16), (char) Color.red(0), 127 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr10);
                            zEquals = line2.equals(((String) objArr10[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                            d = (c + 19) % 128;
                        } catch (Throwable th3) {
                            fileReader2.close();
                            bufferedReader2.close();
                            throw th3;
                        }
                    } else {
                        zEquals = false;
                    }
                } catch (Exception unused3) {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        e(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 36, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 60820), View.resolveSizeAndState(0, 0, 0) + 128, objArr11);
                        File file3 = new File(((String) objArr11[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr12 = new Object[1];
                                e(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) View.resolveSize(0, 0), 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr12);
                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                fileReader3.close();
                                bufferedReader3.close();
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        } else {
                            zEquals2 = false;
                        }
                    } catch (Exception unused4) {
                    }
                    if (zEquals2) {
                        c = (d + 7) % 128;
                        if (str != null) {
                            Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                            int priority2 = Thread.currentThread().getPriority();
                            int i31 = i2 + (-1185500365) + (((~(priority2 | 201441130)) | 526272314) * 191) + (((~((~priority2) | 201441130)) | 324943888) * 191) + 16;
                            int i32 = i31 ^ (i31 << 13);
                            int i33 = i32 ^ (i32 >>> 17);
                            ((int[]) objArr13[3])[0] = i33 ^ (i33 << 5);
                            return objArr13;
                        }
                    }
                }
                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i34 = ~i;
                int i35 = i2 + (-1368450312) + (((-38102693) | i34) * 494) + (((~(i34 | 354062336)) | (-56616613)) * 494);
                int i36 = i35 ^ (i35 << 13);
                int i37 = i36 ^ (i36 >>> 17);
                return objArr14;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0179  */
        /* JADX WARN: Code duplicated, block: B:36:0x017a  */
        private static void e(int i, char c2, int i2, Object[] objArr) throws Throwable {
            Throwable cause;
            char c3;
            int i3;
            com.e.b.o oVar = new com.e.b.o();
            long[] jArr = new long[i];
            oVar.a = 0;
            while (true) {
                int i4 = oVar.a;
                if (i4 >= i) {
                    break;
                }
                $11 = ($10 + 119) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(b[i2 + i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        c3 = 1;
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        i3 = 2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1216, 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (Process.myPid() >> 22), 1794125508, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                    } else {
                        c3 = 1;
                        i3 = 2;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i4;
                    long j2 = a;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[i3] = Long.valueOf(j2);
                    objArr3[c3] = Long.valueOf(j);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int i5 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2098;
                        int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                        char mode = (char) (View.MeasureSpec.getMode(0) + 60986);
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 1);
                        String str$$e = $$e(b4, b5, (byte) (-b5));
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i5, iIndexOf, mode, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i4] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[i3];
                    objArr4[c3] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 2386, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 17, (char) (4679 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - Color.blue(0), ExpandableListView.getPackedPositionChild(0L) + 18, (char) (4679 - View.resolveSize(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            String str = new String(cArr);
            int i11 = $10 + 105;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            objArr[0] = str;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void f(byte r6, short r7, int r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.j.d.$$a
                int r6 = r6 * 3
                int r6 = 4 - r6
                int r8 = r8 * 3
                int r1 = r8 + 1
                int r7 = r7 * 4
                int r7 = r7 + 99
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r7
                r7 = r6
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L26:
                int r3 = r3 + 1
                r4 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L30:
                int r6 = r6 + r0
                int r7 = r7 + 1
                r0 = r7
                r7 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.d.f(byte, short, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{75, 92, 28, -102};
            $$b = 169;
        }

        static void init$1() {
            $$c = new byte[]{70, -21, -62, -77};
            $$d = 248;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r6, short r7, int r8) {
        /*
            int r8 = r8 + 4
            int r7 = 120 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.j.$$c
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2a
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            r4 = r0[r8]
            int r3 = r3 + 1
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.$$g(int, short, int):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        r = 0;
        s = 1;
        l = 0;
        t = 1;
        e();
        d();
        new d((byte) 0);
        Object[] objArr = new Object[1];
        q(new int[]{-1108041144, 119224721, -2079727923, -1325741466}, 7 - Drawable.resolveOpacity(0, 0), objArr);
        c = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        q(new int[]{-67996930, -1136630938, 900960394, -84606601, -1272192158, 1901982048}, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 10, objArr2);
        d = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        q(new int[]{-67996930, -1136630938, 900960394, -84606601, 1893848943, 2086699781, -706830782, -838414201}, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 16, objArr3);
        a = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        q(new int[]{-67996930, -1136630938, 900960394, -84606601, 160516416, -625062223, -219815630, 29945714}, 14 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr4);
        f = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        q(new int[]{229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709}, 11 - View.resolveSizeAndState(0, 0, 0), objArr5);
        j = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        q(new int[]{1036092443, -653723331, -619229299, 1215350777, 829989081, 1154498764, 901537668, -411292979}, Gravity.getAbsoluteGravity(0, 0) + 14, objArr6);
        String strIntern = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        p(14 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), true, "￥\r\ufff9\uffff\u0013\b\ufffa\u0003\u0007\u0013\uffff\u0001\ufff5\ufff5", AndroidCharacter.getMirror('0') - '\"', 186 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        p(10 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), true, "\u0013\b\ufffa\u0003\u0007\u0013\uffff\u0001\ufff5\ufff5￦\r\ufff9\uffff", 13 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 186 - (Process.myPid() >> 22), objArr8);
        i = new String[]{strIntern, strIntern2, ((String) objArr8[0]).intern()};
        h = 512;
        g = 32767;
        k = (short) 134;
        int i2 = r + 1;
        s = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public j(@NotNull Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = context;
        try {
            Object[] objArr = {j.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - ExpandableListView.getPackedPositionGroup(0L), 42 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (4769 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        SharedPreferences sharedPreferences = (SharedPreferences) objArr[0];
        int i2 = t + 61;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(d);
            editorEdit.remove(a);
            editorEdit.remove(f);
            return Boolean.valueOf(editorEdit.commit());
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.remove(d);
        editorEdit2.remove(a);
        editorEdit2.remove(f);
        editorEdit2.commit();
        throw null;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i2, int i3, int i4, int i5, int i10, int i11) {
        int i12 = ~i10;
        int i13 = ~i2;
        int i14 = (~(i12 | i5)) | (~(i12 | i13));
        int i15 = ~i5;
        int i16 = (~(i2 | i15 | i10)) | i14;
        int i17 = ~(i13 | i15);
        int i18 = i5 + i10 + i3 + ((-1228711472) * i11) + ((-141981132) * i4);
        int i19 = i18 * i18;
        int i20 = (((-639131287) * i5) - 2072313856) + (1118068377 * i10) + (i16 * (-1268883816)) + ((-1757199664) * i14) + ((-1268883816) * i17) + ((-1908015104) * i3) + ((-287309824) * i11) + ((-1573388288) * i4) + ((-2138374144) * i19);
        int i21 = ((i5 * (-646461497)) - 273503129) + (i10 * (-646460521)) + (i16 * 488) + (i14 * (-976)) + (i17 * 488) + (i3 * (-646461009)) + (i11 * 1623110960) + (i4 * (-2035004020)) + (i19 * 33882112);
        return i20 + ((i21 * i21) * (-1051394048)) != 1 ? d(objArr) : a(objArr);
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        byte[] bArrD;
        byte[][] bArr = (byte[][]) objArr[0];
        SharedPreferences sharedPreferences = (SharedPreferences) objArr[1];
        b bVar = (b) objArr[2];
        t = (l + 31) % 128;
        long jD = d(bArr);
        Object[] objArr2 = new Object[1];
        q(new int[]{229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 10, objArr2);
        String string = sharedPreferences.getString(((String) objArr2[0]).intern(), null);
        Object[] objArr3 = new Object[1];
        q(new int[]{796364976, -917463560, -1060732563, -1419645874, -491948345, 51407565}, 10 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr3);
        String string2 = sharedPreferences.getString(((String) objArr3[0]).intern(), null);
        if (string2 != null) {
            Object[] objArr4 = new Object[1];
            q(new int[]{796364976, -917463560, -1060732563, -1419645874, 467857273, -1213944087, -405154581, 900353831}, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 16, objArr4);
            String string3 = sharedPreferences.getString(((String) objArr4[0]).intern(), null);
            e.c cVar = e.c.a;
            bArrD = bVar.d(new e(string2, cVar, string3, cVar, string));
            l = (t + 97) % 128;
        } else {
            bArrD = null;
        }
        String strB = bVar.b(string);
        e eVarA = bVar.a(bArr, strB);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Object[] objArr5 = new Object[1];
        p(TextUtils.getTrimmedLength(r14) + 4, true, "\ufff8\uffff￼\ufff9\u0006\u0000\ufff8\u0007\u0006\f\u0006", 10 - TextUtils.lastIndexOf(r14, '0', 0, 0), Process.getGidForName(r14) + 220, objArr5);
        String strIntern = ((String) objArr5[0]).intern();
        e.c cVar2 = e.c.d;
        editorEdit.putString(strIntern, eVarA.c(cVar2));
        Object[] objArr6 = new Object[1];
        p(TextUtils.indexOf((CharSequence) r14, '0', 0) + 12, true, "￤\u0003\ufffb\n\t\u000f\t\ufffb\u0002\uffff￼\t\ufffb\ufff9\u0004\u0005", 16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 216, objArr6);
        editorEdit.putString(((String) objArr6[0]).intern(), eVarA.a(cVar2));
        Object[] objArr7 = new Object[1];
        q(new int[]{229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709}, TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 11, objArr7);
        editorEdit.putString(((String) objArr7[0]).intern(), strB);
        Object[] objArr8 = new Object[1];
        q(new int[]{-67996930, -1136630938, 1531826382, -128380154, -2086150225, -1786259432, 429177772, 1266859649, 1394000876, -483198847}, 18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr8);
        editorEdit.putLong(((String) objArr8[0]).intern(), jD);
        if (bArrD != null) {
            e eVarD = bVar.d(bArrD, strB);
            Object[] objArr9 = new Object[1];
            q(new int[]{796364976, -917463560, -1060732563, -1419645874, -491948345, 51407565}, 11 - Color.green(0), objArr9);
            editorEdit.putString(((String) objArr9[0]).intern(), (String) e.b(1436003024, new Object[]{eVarD}, (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority(), new Random().nextInt(), -1436003023));
            Object[] objArr10 = new Object[1];
            q(new int[]{796364976, -917463560, -1060732563, -1419645874, 467857273, -1213944087, -405154581, 900353831}, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 16, objArr10);
            editorEdit.putString(((String) objArr10[0]).intern(), (String) e.b(1860699291, new Object[]{eVarD}, (int) Thread.currentThread().getId(), (int) Runtime.getRuntime().freeMemory(), (int) Thread.currentThread().getId(), new Random().nextInt(), -1860699287));
            t = (l + 75) % 128;
        }
        boolean zCommit = editorEdit.commit();
        int i2 = t + 103;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(zCommit);
        }
        throw null;
    }

    static void e() {
        m = new char[]{31653, 31552, 31554, 31556, 31561, 31557, 31583, 31586, 31585, 31554, 31559, 31562, 31557, 31554, 31562, 31594, 31601, 31570, 31559, 31562, 31557, 31559, 31567};
    }

    static void init$0() {
        $$a = new byte[]{88, 25, -75, 98};
        $$b = 209;
    }

    static void init$1() {
        $$d = new byte[]{75, SeosApduFactory.INS_REMOVE, 82, -20, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 64, 10, 11, -10, 18, 1, -8, 16, -57, 62, -52, 64, 17, 3, -58, 56, 23, 5, -13, 5, 6, 15, 8, 15, -70, 68, 7, -8, 12, 8, -2, 11, -1, 25, -1, SeosApduFactory.INS_RESPONSE, 56, 20, -2, -54, 57, 15, -2, -50, 57, -47, 56, -46, 59, -49, 56, -46, 60, -60, 70};
        $$e = 10;
    }

    static void init$2() {
        $$c = new byte[]{15, -17, 118, -113};
        $$f = 152;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x015a  */
    /* JADX WARN: Code duplicated, block: B:39:0x015b  */
    private static void p(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        int i5;
        Throwable cause;
        int i10;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            char c2 = charArray[i12];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(n);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int gidForName = 1273 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 19;
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    i10 = 224540892;
                    byte b = (byte) i11;
                    String str$$g = $$g(b, (byte) (b | 18), (byte) (-1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, keyRepeatDelay, maximumFlingVelocity, 852698796, false, str$$g, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int i13 = i11;
                    byte b2 = (byte) i13;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i11) + 1161, View.resolveSizeAndState(i13, i13, i13) + 19, (char) (4786 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), -1425669691, false, $$g(b2, (byte) (b2 | 16), (byte) (-1)), new Class[]{Object.class, Object.class});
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
            $10 = ($11 + 103) % 128;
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
                cArr3[i16] = cArr[(i3 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b3 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19, (char) (4786 - View.combineMeasuredStates(0, 0)), -1425669691, false, $$g(b3, (byte) (b3 | 16), (byte) (-1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        String str2 = new String(cArr);
        $11 = ($10 + 119) % 128;
        objArr[0] = str2;
    }

    private static void q(int[] iArr, int i2, Object[] objArr) throws Throwable {
        char c2;
        int i3;
        char c3;
        char c4;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = o;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr2 != null) {
            i3 = 451735595;
            $10 = ($11 + 89) % 128;
            int length = iArr2.length;
            c2 = 1;
            int[] iArr3 = new int[length];
            int i11 = 0;
            c3 = '0';
            while (i11 < length) {
                i4 = i4;
                int i12 = $10 + 57;
                $11 = i12 % 128;
                if (i12 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            byte b = (byte) i10;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 2216, 20 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), -1131886286, false, $$g(b, (byte) (b | 52), (byte) (-1)), new Class[]{cls});
                        }
                        iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i5 = i5;
                        i11 = i10;
                        i10 = i11;
                        cArr = cArr;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    char[] cArr3 = cArr;
                    int i13 = i5;
                    int i14 = i10;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i11])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        byte b2 = (byte) i14;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2265 - AndroidCharacter.getMirror('0'), (CdmaCellLocation.convertQuartSecToDecDegrees(i14) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i14) == 0.0d ? 0 : -1)) + 20, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), -1131886286, false, $$g(b2, (byte) (b2 | 52), (byte) (-1)), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i11++;
                    i5 = i13;
                    cArr = cArr3;
                    i10 = 0;
                }
            }
            iArr2 = iArr3;
        } else {
            c2 = 1;
            i3 = 451735595;
            c3 = '0';
        }
        char[] cArr4 = cArr;
        int i15 = i4;
        int i16 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = o;
        int i17 = 17;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            $10 = ($11 + 5) % 128;
            int i18 = 0;
            while (i18 < length3) {
                int i19 = $10 + i17;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i18])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        byte b3 = (byte) 0;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(0) + 2217, ImageFormat.getBitsPerPixel(0) + 21, (char) ('0' - AndroidCharacter.getMirror(c3)), -1131886286, false, $$g(b3, (byte) (b3 | 52), (byte) (-1)), new Class[]{cls});
                    }
                    iArr6[i18] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                } else {
                    iArr5 = iArr5;
                    i17 = i17;
                    Object[] objArr5 = {Integer.valueOf(iArr5[i18])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE4 == null) {
                        byte b4 = (byte) 0;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 2217, (ViewConfiguration.getEdgeSlop() >> 16) + 20, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), -1131886286, false, $$g(b4, (byte) (b4 | 52), (byte) (-1)), new Class[]{cls});
                    }
                    iArr6[i18] = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    i18++;
                }
                i17 = i17;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        int i20 = i17;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i21 = nVar.d;
            if (i21 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $11 = ($10 + 9) % 128;
            int i22 = iArr[i21];
            char c5 = (char) (i22 >> 16);
            cArr4[0] = c5;
            char c10 = (char) i22;
            cArr4[c2] = c10;
            char c11 = (char) (iArr[i21 + 1] >> 16);
            cArr4[i15] = c11;
            char c12 = (char) iArr[i21 + 1];
            cArr4[3] = c12;
            nVar.e = (c5 << 16) + c10;
            nVar.b = (c11 << 16) + c12;
            com.e.b.n.a(iArr4);
            int i23 = 0;
            while (i23 < i16) {
                int i24 = nVar.e ^ iArr4[i23];
                nVar.e = i24;
                int iD = com.e.b.n.d(i24);
                Object[] objArr6 = new Object[4];
                objArr6[3] = nVar;
                objArr6[i15] = nVar;
                objArr6[c2] = Integer.valueOf(iD);
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE5 == null) {
                    byte b5 = (byte) 0;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1199, 18 - View.resolveSize(0, 0), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), -1545368315, false, $$g(b5, (byte) (b5 | 54), (byte) (-1)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i23++;
                i16 = 16;
            }
            int i25 = nVar.e;
            int i26 = nVar.b;
            nVar.e = i26;
            nVar.b = i25;
            int i27 = i25 ^ iArr4[16];
            nVar.b = i27;
            int i28 = i26 ^ iArr4[i20];
            nVar.e = i28;
            cArr4[0] = (char) (i28 >>> 16);
            cArr4[c2] = (char) i28;
            cArr4[i15] = (char) (i27 >>> 16);
            cArr4[3] = (char) i27;
            com.e.b.n.a(iArr4);
            int i29 = nVar.d;
            cArr2[i29 * 2] = cArr4[0];
            cArr2[(i29 * 2) + 1] = cArr4[c2];
            cArr2[(i29 * 2) + 2] = cArr4[i15];
            cArr2[(i29 * 2) + 3] = cArr4[3];
            int i30 = i15;
            Object[] objArr7 = new Object[i30];
            objArr7[c2] = nVar;
            objArr7[0] = nVar;
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE6 == null) {
                i16 = 16;
                c4 = c3;
                byte b10 = (byte) 0;
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 1199, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c4, 0, 0) + 19, (char) KeyEvent.normalizeMetaState(0), -898472669, false, $$g(b10, (byte) (b10 | 53), (byte) (-1)), new Class[]{Object.class, Object.class});
            } else {
                c4 = c3;
                i16 = 16;
            }
            ((Method) objE6).invoke(null, objArr7);
            i15 = i30;
            c3 = c4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void u(short r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.j.$$a
            int r8 = r8 + 97
            int r6 = r6 * 3
            int r6 = 1 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r6
            r4 = r2
            goto L26
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r7]
        L26:
            int r3 = -r3
            int r8 = r8 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.u(short, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void v(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.q.j.$$d
            int r6 = r6 + 4
            int r1 = r5 + 1
            int r7 = r7 * 2
            int r7 = r7 + 97
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L12
            r4 = r5
            r3 = r2
            goto L26
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r6 = r6 + 1
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L22:
            r4 = r0[r6]
            int r3 = r3 + 1
        L26:
            int r7 = r7 + r4
            int r7 = r7 + (-5)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.v(short, byte, short, java.lang.Object[]):void");
    }

    private static void w(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        double d2;
        int i2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr = m;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            d2 = 0.0d;
            char[] cArr2 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1933, 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1)), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1365535612, false, $$g(b, b2, (byte) (b2 - 1)), new Class[]{cls});
                    }
                    cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    bArr = bArr;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        } else {
            d2 = 0.0d;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr2 != null) {
            char[] cArr4 = new char[i5];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i13 = sVar.e;
                if (i13 >= i5) {
                    break;
                }
                if (bArr2[i13] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 1659, KeyEvent.getDeadChar(0, 0) + 19, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), 1956421081, false, $$g(b3, b4, (byte) (b4 - 3)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i13]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = (byte) (b5 + 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1621, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d2 ? 0 : -1)), -1206098790, false, $$g(b5, b10, (byte) (b10 - 4)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(420 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), 55 - View.getDefaultSize(0, 0), (char) Color.alpha(0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i11;
            System.arraycopy(cArr5, 0, cArr3, i14, i11);
            System.arraycopy(cArr5, i11, cArr3, 0, i14);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                cArr6[i15] = cArr3[(i5 - i15) - 1];
                sVar.e = i15 + 1;
            }
            cArr3 = cArr6;
        }
        if (i10 > 0) {
            sVar.e = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i5) {
                    break;
                }
                cArr3[i16] = (char) (cArr3[i16] - iArr[2]);
                sVar.e = i16 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:105:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:109:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:111:0x0ac5  */
    /* JADX WARN: Code duplicated, block: B:121:0x0be4  */
    /* JADX WARN: Code duplicated, block: B:123:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:129:0x0c3e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:135:0x0cfc  */
    /* JADX WARN: Code duplicated, block: B:140:0x0d5e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0db8  */
    /* JADX WARN: Code duplicated, block: B:147:0x0e32  */
    /* JADX WARN: Code duplicated, block: B:150:0x0ebc  */
    /* JADX WARN: Code duplicated, block: B:160:0x0fdd  */
    /* JADX WARN: Code duplicated, block: B:164:0x105c  */
    /* JADX WARN: Code duplicated, block: B:169:0x10bb  */
    /* JADX WARN: Code duplicated, block: B:173:0x1109  */
    /* JADX WARN: Code duplicated, block: B:174:0x1173  */
    /* JADX WARN: Code duplicated, block: B:177:0x1455  */
    /* JADX WARN: Code duplicated, block: B:179:0x148b  */
    /* JADX WARN: Code duplicated, block: B:181:0x1499  */
    /* JADX WARN: Code duplicated, block: B:183:0x14c0  */
    /* JADX WARN: Code duplicated, block: B:185:0x14e4  */
    /* JADX WARN: Code duplicated, block: B:187:0x14f1  */
    /* JADX WARN: Code duplicated, block: B:190:0x1500  */
    /* JADX WARN: Code duplicated, block: B:191:0x1502  */
    /* JADX WARN: Code duplicated, block: B:193:0x1505  */
    /* JADX WARN: Code duplicated, block: B:195:0x1535  */
    /* JADX WARN: Code duplicated, block: B:197:0x1543  */
    /* JADX WARN: Code duplicated, block: B:200:0x157b  */
    /* JADX WARN: Code duplicated, block: B:209:0x15cb  */
    /* JADX WARN: Code duplicated, block: B:211:0x15f0  */
    /* JADX WARN: Code duplicated, block: B:213:0x1621  */
    /* JADX WARN: Code duplicated, block: B:217:0x162a  */
    /* JADX WARN: Code duplicated, block: B:77:0x067d  */
    /* JADX WARN: Code duplicated, block: B:78:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x077b  */
    /* JADX WARN: Code duplicated, block: B:82:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:92:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:95:0x0911 A[Catch: all -> 0x1691, TryCatch #0 {all -> 0x1691, blocks: (B:93:0x08f0, B:95:0x0911, B:96:0x094f, B:16:0x01e9, B:18:0x0203, B:19:0x023a), top: B:235:0x01e9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0962  */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x1578, code lost:
    
        if (((java.lang.Boolean) c(new java.lang.Object[]{r2}, new java.util.Random().nextInt(), (int) android.os.Process.getStartElapsedRealtime(), android.os.Process.myTid(), 1848432884, -1848432883, (int) java.lang.Thread.currentThread().getId())).booleanValue() != false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x15aa, code lost:
    
        if (((java.lang.Boolean) c(new java.lang.Object[]{r2}, new java.util.Random().nextInt(), (int) android.os.Process.getStartElapsedRealtime(), android.os.Process.myTid(), 1848432884, -1848432883, (int) java.lang.Thread.currentThread().getId())).booleanValue() != false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x15ac, code lost:
    
        com.assaabloy.mobilekeys.api.internal.q.j.l = (com.assaabloy.mobilekeys.api.internal.q.j.t + 117) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x15b6, code lost:
    
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x15b7, code lost:
    
        r0 = com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
        r1 = com.assaabloy.mobilekeys.api.internal.q.j.t + 5;
        com.assaabloy.mobilekeys.api.internal.q.j.l = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x15c5, code lost:
    
        if ((r1 % 2) != 0) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x15c7, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x15ca, code lost:
    
        throw null;
     */
    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 6122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.b():com.assaabloy.mobilekeys.api.internal.q.e.d$d");
    }

    private final byte[] c(SharedPreferences sharedPreferences, b bVar) throws Throwable {
        String string;
        String string2;
        byte[] bArrD;
        int i2 = l + 45;
        t = i2 % 128;
        if (i2 % 2 != 0) {
            string = sharedPreferences.getString(d, null);
            string2 = sharedPreferences.getString(a, null);
            bArrD = d(string, bVar, string2, sharedPreferences.getString(j, null));
            if (bArrD == null) {
            }
            return bArrD;
        }
        string = sharedPreferences.getString(d, null);
        string2 = sharedPreferences.getString(a, null);
        bArrD = d(string, bVar, string2, sharedPreferences.getString(j, null));
        int i3 = 74 / 0;
        if (bArrD != null) {
            return bArrD;
        }
        l = (t + 11) % 128;
        String[] strArr = i;
        int length = strArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = t + 11;
            l = i5 % 128;
            if (i5 % 2 == 0) {
                bArrD = d(string, bVar, string2, strArr[i4]);
                if (bArrD != null) {
                    break;
                }
            } else {
                bArrD = d(string, bVar, string2, strArr[i4]);
                int i10 = 7 / 0;
                if (bArrD != null) {
                    return bArrD;
                }
            }
        }
        return bArrD;
    }

    private static boolean e(SharedPreferences sharedPreferences) {
        return ((Boolean) c(new Object[]{sharedPreferences}, new Random().nextInt(), (int) Process.getStartElapsedRealtime(), Process.myTid(), 1848432884, -1848432883, (int) Thread.currentThread().getId())).booleanValue();
    }

    @NotNull
    private static b a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        l lVar = new l(sharedPreferences);
        t = (l + 113) % 128;
        return lVar;
    }

    private static boolean a(byte[][] bArr, SharedPreferences sharedPreferences, b bVar) {
        return ((Boolean) c(new Object[]{bArr, sharedPreferences, bVar}, (int) Thread.currentThread().getId(), Thread.activeCount(), (int) Thread.currentThread().getId(), -420223838, 420223838, Process.myUid())).booleanValue();
    }

    @NotNull
    private b c() {
        v vVar = new v(new a(this.e));
        l = (t + 61) % 128;
        return vVar;
    }

    private static long d(byte[][] bArr) {
        Adler32 adler32 = new Adler32();
        adler32.reset();
        for (byte[] bArr2 : bArr) {
            t = (l + 5) % 128;
            adler32.update(bArr2, 0, bArr2.length);
        }
        long value = adler32.getValue();
        t = (l + 97) % 128;
        return value;
    }

    private final byte[] d(String str, b bVar, String str2, String str3) throws Throwable {
        try {
            e.c cVar = e.c.a;
            byte[] bArrD = bVar.d(new e(str, cVar, str2, cVar, str3));
            l = (t + 121) % 128;
            return bArrD;
        } catch (ApiException e) {
            Log4KeysLogger log4KeysLogger = this.b;
            Object[] objArr = new Object[1];
            p(2 - ImageFormat.getBitsPerPixel(0), true, "\u0000\u0002￡\u0001\u0002\t\u0006\ufffe\u0003ﾽ\n\u0002\u0011\u0010\u0016\u0010\u0002\t\u0006\u0003ﾽ\u0016\u0000\ufffe\u0004\u0002\tﾽ\u0004\u000b\u0006\u0011\r\u0016\u000f", 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 210, objArr);
            log4KeysLogger.error(((String) objArr[0]).intern(), (Throwable) e);
            return null;
        }
    }

    static void d() {
        n = -2108220218;
        o = new int[]{1069114680, -2097172019, -16835110, 1474766992, 520967174, 867732391, -1538344848, -21831307, 596736617, 1954985177, 698899653, 285034334, 76467807, 1533055232, -1901052987, -198376544, -685570169, -242848533};
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d A[SYNTHETIC] */
    private final byte[][] b(byte[] bArr) throws Throwable {
        byte[] bArr2;
        byte[] byteArray;
        int length;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        try {
            byte[] bArr3 = new byte[h];
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, (int) k);
            int length2 = bArrCopyOfRange.length;
            for (int i4 = 0; i4 < length2; i4++) {
                bArr3[i4] = bArrCopyOfRange[i4];
            }
            arrayList.add(bArr3);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, k + 1, bArr.length);
            com.assaabloy.mobilekeys.api.internal.q.d.b bVar = new com.assaabloy.mobilekeys.api.internal.q.d.b(bArrCopyOfRange2);
            try {
                com.assaabloy.mobilekeys.api.internal.q.d.d dVarD = bVar.d();
                while (dVarD != null) {
                    int i5 = l + 63;
                    t = i5 % 128;
                    if (i5 % 2 == 0) {
                        if (dVarD.e() != 50) {
                            break;
                        }
                        bArr2 = new byte[g];
                        FluentOutputStream fluentOutputStream = new FluentOutputStream();
                        byte[] bArrB = dVarD.b();
                        fluentOutputStream.write((byte) 97);
                        fluentOutputStream.writeLength(bArrB.length, 2);
                        fluentOutputStream.write(bArrB);
                        byteArray = fluentOutputStream.toByteArray();
                        length = byteArray.length;
                        i2 = 0;
                        while (i2 < length) {
                            i3 = l + 37;
                            t = i3 % 128;
                            if (i3 % 2 == 0) {
                                bArr2[i2] = byteArray[i2];
                                i2 += 20;
                            } else {
                                bArr2[i2] = byteArray[i2];
                                i2++;
                            }
                        }
                        arrayList.add(bArr2);
                        dVarD = bVar.d();
                        l = (t + 7) % 128;
                    } else {
                        if (dVarD.e() != 97) {
                            break;
                        }
                        bArr2 = new byte[g];
                        FluentOutputStream fluentOutputStream2 = new FluentOutputStream();
                        byte[] bArrB2 = dVarD.b();
                        fluentOutputStream2.write((byte) 97);
                        fluentOutputStream2.writeLength(bArrB2.length, 2);
                        fluentOutputStream2.write(bArrB2);
                        byteArray = fluentOutputStream2.toByteArray();
                        length = byteArray.length;
                        i2 = 0;
                        while (i2 < length) {
                            i3 = l + 37;
                            t = i3 % 128;
                            if (i3 % 2 == 0) {
                                bArr2[i2] = byteArray[i2];
                                i2 += 20;
                            } else {
                                bArr2[i2] = byteArray[i2];
                                i2++;
                            }
                        }
                        arrayList.add(bArr2);
                        dVarD = bVar.d();
                        l = (t + 7) % 128;
                    }
                }
            } catch (IOException unused) {
                Log4KeysLogger log4KeysLogger = this.b;
                Object[] objArr = new Object[1];
                p(67 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\f\n\u0015\u0004\u0017\f\u0011\nￃ\u0017\u0012ￃ\t\f\u000f\b\u0016\u001c\u0016\u0017\b\u0010ￃ\t\u0012\u0015\u0010\u0004\u0017\uffd1ￃ\ufff0\f\n\u0015\u0004\u0017\b\u0007ￃ\u0017\u0012ￃ\u001e ￃ\u0013\u0004\n\b\u0016\uffd1ￃ\ufff6\f\u001d\bￃ\u0012\tￃ\u0007\t\u0016ￃ\u001e ￨\u0015\u0015\u0012\u0015ￃ\u001a\u000b\f\u000f\bￃ\u0010", 80 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 204 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr);
                log4KeysLogger.error(((String) objArr[0]).intern(), Integer.valueOf(arrayList.size()), Integer.valueOf(bArrCopyOfRange2.length));
            }
        } catch (Exception e) {
            Log4KeysLogger log4KeysLogger2 = this.b;
            Object[] objArr2 = new Object[1];
            p(28 - Color.argb(0, 0, 0, 0), false, "\u0007\f\u0005ﾾ\u0012\rﾾ\f\u0003\u0015ﾾ\u0004\u0007\n\u0003\u0011\u0017\u0011\u0012\u0003\u000bﾾ\u0004\r\u0010\u000b\uffff\u0012￣\u0010\u0010\r\u0010ﾾ\u0015\u0006\u0007\n\u0003ﾾ\u000b\u0007\u0005\u0010\uffff\u0012", View.combineMeasuredStates(0, 0) + 46, View.MeasureSpec.makeMeasureSpec(0, 0) + 208, objArr2);
            log4KeysLogger2.error(((String) objArr2[0]).intern(), (Throwable) e);
        }
        return (byte[][]) arrayList.toArray(new byte[0][]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0068, code lost:
    
        return a(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0069, code lost:
    
        r7 = c();
        com.assaabloy.mobilekeys.api.internal.q.j.t = (com.assaabloy.mobilekeys.api.internal.q.j.l + 49) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0074, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0032, code lost:
    
        if (r8.getString(((java.lang.String) r4[0]).intern(), null) != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0054, code lost:
    
        if (r8.getString(((java.lang.String) r4[0]).intern(), null) != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0056, code lost:
    
        r7 = (com.assaabloy.mobilekeys.api.internal.q.j.l + 95) % 128;
        com.assaabloy.mobilekeys.api.internal.q.j.t = r7;
        com.assaabloy.mobilekeys.api.internal.q.j.l = (r7 + 57) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.assaabloy.mobilekeys.api.internal.q.b b(android.content.SharedPreferences r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = com.assaabloy.mobilekeys.api.internal.q.j.t
            int r0 = r0 + 97
            int r1 = r0 % 128
            com.assaabloy.mobilekeys.api.internal.q.j.l = r1
            int r0 = r0 % 2
            r1 = 6
            r2 = 0
            r3 = 0
            r4 = 1
            r5 = 49
            if (r0 == 0) goto L35
            int[] r0 = new int[r1]
            r0 = {x0076: FILL_ARRAY_DATA , data: [229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709} // fill-array
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            r6 = 1073741824(0x40000000, float:2.0)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r1 = r5 / r1
            java.lang.Object[] r4 = new java.lang.Object[r4]
            q(r0, r1, r4)
            r0 = r4[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r0 = r8.getString(r0, r2)
            if (r0 == 0) goto L69
            goto L56
        L35:
            int[] r0 = new int[r1]
            r0 = {x0086: FILL_ARRAY_DATA , data: [229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709} // fill-array
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            r6 = 0
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r1 = r1 + 10
            java.lang.Object[] r4 = new java.lang.Object[r4]
            q(r0, r1, r4)
            r0 = r4[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r0 = r8.getString(r0, r2)
            if (r0 == 0) goto L69
        L56:
            int r7 = com.assaabloy.mobilekeys.api.internal.q.j.l
            int r7 = r7 + 95
            int r7 = r7 % 128
            com.assaabloy.mobilekeys.api.internal.q.j.t = r7
            int r7 = r7 + 57
            int r7 = r7 % 128
            com.assaabloy.mobilekeys.api.internal.q.j.l = r7
            com.assaabloy.mobilekeys.api.internal.q.b r7 = a(r8)
            return r7
        L69:
            com.assaabloy.mobilekeys.api.internal.q.b r7 = r7.c()
            int r8 = com.assaabloy.mobilekeys.api.internal.q.j.l
            int r8 = r8 + r5
            int r8 = r8 % 128
            com.assaabloy.mobilekeys.api.internal.q.j.t = r8
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.q.j.b(android.content.SharedPreferences):com.assaabloy.mobilekeys.api.internal.q.b");
    }

    private static SharedPreferences b(Context context) {
        l = (t + 65) % 128;
        SharedPreferences sharedPreferences = context.getSharedPreferences(c, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        t = (l + 71) % 128;
        return sharedPreferences;
    }
}
