package com.assaabloy.mobilekeys.api.internal.q;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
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
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.zip.Adler32;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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
                e(18 - MotionEvent.axisFromString(""), (char) (TextUtils.indexOf("", "", 0, 0) + 36765), MotionEvent.axisFromString("") + 1, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                e(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 19, (char) (21621 - Color.blue(0)), 19 - View.resolveSizeAndState(0, 0, 0), objArr4);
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
                    e(40 - TextUtils.getOffsetAfter("", 0), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 64133), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 53, objArr7);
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
                    e(31 - View.MeasureSpec.getSize(0), (char) (TextUtils.getOffsetAfter("", 0) + 59659), View.MeasureSpec.makeMeasureSpec(0, 0) + 96, objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            e(1 - (ViewConfiguration.getEdgeSlop() >> 16), (char) Color.red(0), 127 - TextUtils.getOffsetAfter("", 0), objArr10);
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
                        e(TextUtils.indexOf("", "", 0, 0) + 36, (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 60820), View.resolveSizeAndState(0, 0, 0) + 128, objArr11);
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
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1216, 18 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (Process.myPid() >> 22), 1794125508, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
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
                        int iIndexOf = 18 - TextUtils.indexOf((CharSequence) "", '0', 0);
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
        q(new int[]{-67996930, -1136630938, 900960394, -84606601, 1893848943, 2086699781, -706830782, -838414201}, TextUtils.lastIndexOf("", '0', 0) + 16, objArr3);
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
        p(14 - TextUtils.getOffsetBefore("", 0), true, "￥\r\ufff9\uffff\u0013\b\ufffa\u0003\u0007\u0013\uffff\u0001\ufff5\ufff5", AndroidCharacter.getMirror('0') - '\"', 186 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        p(10 - TextUtils.indexOf("", "", 0, 0), true, "\u0013\b\ufffa\u0003\u0007\u0013\uffff\u0001\ufff5\ufff5￦\r\ufff9\uffff", 13 - TextUtils.indexOf((CharSequence) "", '0'), 186 - (Process.myPid() >> 22), objArr8);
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
        Intrinsics.checkNotNullParameter(context, "");
        this.e = context;
        try {
            Object[] objArr = {j.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - ExpandableListView.getPackedPositionGroup(0L), 42 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (4769 - Process.getGidForName("")), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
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
            q(new int[]{796364976, -917463560, -1060732563, -1419645874, 467857273, -1213944087, -405154581, 900353831}, TextUtils.indexOf("", "", 0, 0) + 16, objArr4);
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
        q(new int[]{229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709}, TextUtils.getCapsMode("", 0, 0) + 11, objArr7);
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
                    int gidForName = 1273 - Process.getGidForName("");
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
                            objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 2216, 20 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (Process.getGidForName("") + 1), -1131886286, false, $$g(b, (byte) (b | 52), (byte) (-1)), new Class[]{cls});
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
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString("") + 1199, 18 - View.resolveSize(0, 0), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), -1545368315, false, $$g(b5, (byte) (b5 | 54), (byte) (-1)), new Class[]{Object.class, cls, Object.class, Object.class});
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
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 1199, TextUtils.indexOf("", c4, 0, 0) + 19, (char) KeyEvent.normalizeMetaState(0), -898472669, false, $$g(b10, (byte) (b10 | 53), (byte) (-1)), new Class[]{Object.class, Object.class});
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
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getDoubleTapTimeout() >> 16) + 1621, KeyEvent.keyCodeFromString("") + 18, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d2 ? 0 : -1)), -1206098790, false, $$g(b5, b10, (byte) (b10 - 4)), new Class[]{cls, cls});
                    }
                    cArr4[i13] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(420 - Process.getGidForName(""), 55 - View.getDefaultSize(0, 0), (char) Color.alpha(0), 1458970566, false, "w", new Class[]{Object.class, Object.class});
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
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        Object[] objArr;
        int i2;
        char c2;
        char c3;
        Context applicationContext;
        Object obj;
        Object[] objArr2;
        Object[] objArr3;
        int i3;
        int i4;
        Object[] objArr4;
        int i5;
        SharedPreferences sharedPreferencesB;
        Object objE;
        long j2;
        char c4;
        char c5;
        char c10;
        Object objE2;
        Object objE3;
        Object objE4;
        Object[] objArr5;
        int i10;
        int i11;
        Object[] objArr6;
        Object objE5;
        long j3;
        Context applicationContext2;
        Context context;
        Object[] objArr7;
        String str;
        Object[] objArr8;
        Object objE6;
        Object objE7;
        int i12;
        int i13;
        Object[] objArr9;
        Object objE8;
        long j4;
        Object[] objArr10;
        Object objE9;
        Object objE10;
        int i14;
        int i15;
        Object[] objArr11;
        char c11;
        String str2;
        int i16;
        int i17;
        int i18;
        b bVarB;
        byte[] bArrC;
        byte[][] bArrB;
        boolean z;
        int i19;
        int i20;
        int i21;
        char c12;
        char c13;
        Integer num = 0;
        Object[] objArr12 = new Object[1];
        p(10 - TextUtils.getCapsMode("", 0, 0), false, "\u0016\u0010\u0011\u0002\n￠\t\f\u0000\b\ufffe\u000b\u0001\u000f\f\u0006\u0001ￋ\f\u0010ￋ\ufff0", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 209, objArr12);
        String strIntern = ((String) objArr12[0]).intern();
        Object[] objArr13 = new Object[1];
        p(6 - Color.alpha(0), true, "\ufffe\f\t\ufffa\u0005\ufffe\ufffe\u0006\u0002\r\u0005\ufffa\ufffe￫�", 15 - (ViewConfiguration.getJumpTapTimeout() >> 16), 213 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr13);
        String strIntern2 = ((String) objArr13[0]).intern();
        Object[] objArr14 = new Object[1];
        p(11 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), false, "\uffff\f\u0005ￌ\ufff1\u0017\u0011\u0012\u0003\u000b\b\uffff\u0014\uffffￌ\n", ExpandableListView.getPackedPositionType(0L) + 16, (-16777008) - Color.rgb(0, 0, 0), objArr14);
        String strIntern3 = ((String) objArr14[0]).intern();
        Object[] objArr15 = new Object[1];
        q(new int[]{1788437749, -41406871, 1589566924, 984885893, 1168513641, 99070620, 776478488, -722937400}, View.MeasureSpec.getSize(0) + 16, objArr15);
        String strIntern4 = ((String) objArr15[0]).intern();
        Object objE11 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
        if (objE11 == null) {
            int iRed = 1293 - Color.red(0);
            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 19;
            char c14 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte b = (byte) 0;
            Object[] objArr16 = new Object[1];
            u(b, (byte) (b - 1), (byte) $$a.length, objArr16);
            objE11 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, iResolveSizeAndState, c14, 844058451, false, (String) objArr16[0], null);
        }
        long j5 = ((Field) objE11).getLong(null);
        Class cls = Integer.TYPE;
        if (j5 == -1 || j5 + 1953 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
            try {
                Object[] objArr17 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 2043261013};
                Object objE12 = com.assaabloy.mobilekeys.api.internal.e.e(1971195958);
                if (objE12 == null) {
                    int iRed2 = 1293 - Color.red(0);
                    int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 19;
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 - 1);
                    Object[] objArr18 = new Object[1];
                    u(b2, b3, (byte) (-b3), objArr18);
                    objE12 = com.assaabloy.mobilekeys.api.internal.e.a(iRed2, iResolveSizeAndState2, cNormalizeMetaState, -753260241, false, (String) objArr18[0], new Class[]{cls, cls});
                }
                objArr = (Object[]) ((Method) objE12).invoke(null, objArr17);
                Object objE13 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
                if (objE13 == null) {
                    int gidForName = 1292 - Process.getGidForName("");
                    int i22 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    char size = (char) View.MeasureSpec.getSize(0);
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    Object[] objArr19 = new Object[1];
                    u(b4, b5, (byte) (b5 + 1), objArr19);
                    objE13 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName, i22, size, 899096927, false, (String) objArr19[0], null);
                }
                ((Field) objE13).set(null, objArr);
                try {
                    Long lValueOf = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE14 = com.assaabloy.mobilekeys.api.internal.e.e(-1809090998);
                    if (objE14 == null) {
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1293;
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 19;
                        char c15 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                        byte b10 = (byte) 0;
                        Object[] objArr20 = new Object[1];
                        u(b10, (byte) (b10 - 1), (byte) $$a.length, objArr20);
                        objE14 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, maxKeyCode, c15, 844058451, false, (String) objArr20[0], null);
                    }
                    ((Field) objE14).set(null, lValueOf);
                    i2 = 1;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            Object objE15 = com.assaabloy.mobilekeys.api.internal.e.e(-1812785082);
            if (objE15 == null) {
                int i23 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1293;
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 19;
                char cMyPid = (char) (Process.myPid() >> 22);
                byte b11 = (byte) 0;
                c12 = 0;
                byte b12 = (byte) (b11 - 1);
                c13 = 2;
                Object[] objArr21 = new Object[1];
                u(b11, b12, (byte) (b12 + 1), objArr21);
                objE15 = com.assaabloy.mobilekeys.api.internal.e.a(i23, absoluteGravity, cMyPid, 899096927, false, (String) objArr21[0], null);
            } else {
                c12 = 0;
                c13 = 2;
            }
            Object[] objArr22 = (Object[]) ((Field) objE15).get(null);
            objArr = new Object[3];
            int[] iArr = new int[1];
            objArr[c12] = iArr;
            int[] iArr2 = new int[1];
            objArr[1] = iArr2;
            objArr[c13] = new int[1];
            int i24 = ((int[]) objArr22[c12])[c12];
            int i25 = ((int[]) objArr22[1])[c12];
            iArr[c12] = i24;
            iArr2[c12] = i25;
            int iMyTid = Process.myTid();
            int i26 = (((~((-42401861) | iMyTid)) * 521) - 58560576) + (((~((~iMyTid) | (-42401861))) | (-1071631864)) * 521) + 2043261013;
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr[c13])[c12] = i28 ^ (i28 << 5);
            num = num;
            i2 = 1;
        }
        Object obj2 = objArr[i2];
        int i29 = ((int[]) obj2)[0];
        Object obj3 = objArr[0];
        int i30 = ((int[]) obj3)[0];
        if (i30 != i29) {
            throw new RuntimeException(String.valueOf(i30));
        }
        Object[] objArr23 = {new int[i2], new int[i2], new int[i2]};
        int i31 = ((int[]) objArr[2])[0];
        int i32 = ((int[]) obj3)[0];
        int i33 = ((int[]) obj2)[0];
        ((int[]) objArr23[0])[0] = i32;
        ((int[]) objArr23[1])[0] = i33;
        int iIdentityHashCode = System.identityHashCode(this);
        int i34 = ~iIdentityHashCode;
        int i35 = i31 + (-353305942) + (((~(352273832 | i34)) | (~((-3687849) | iIdentityHashCode))) * (-831)) + ((~(939481021 | iIdentityHashCode)) * (-1662)) + (((~(iIdentityHashCode | (-352273833))) | (~(i34 | (-935793174))) | (~(935793173 | iIdentityHashCode))) * 831);
        int i36 = (i35 << 13) ^ i35;
        int i37 = i36 ^ (i36 >>> 17);
        ((int[]) objArr23[2])[0] = i37 ^ (i37 << 5);
        Object objE16 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
        if (objE16 == null) {
            int packedPositionType = 1105 - ExpandableListView.getPackedPositionType(r14);
            int i38 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 17;
            char offsetAfter = (char) (TextUtils.getOffsetAfter("", 0) + 3186);
            byte b13 = (byte) 0;
            byte b14 = (byte) (b13 - 1);
            Object[] objArr24 = new Object[1];
            u(b13, b14, (byte) (-b14), objArr24);
            objE16 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, i38, offsetAfter, -334464736, false, (String) objArr24[0], null);
        }
        long j10 = ((Field) objE16).getLong(null);
        try {
            if (j10 != -1) {
                c2 = '%';
                if (j10 + 2013 >= ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object objE17 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                    if (objE17 == null) {
                        int keyRepeatDelay2 = 1105 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int iAxisFromString = 17 - MotionEvent.axisFromString("");
                        char c16 = (char) ((SystemClock.elapsedRealtimeNanos() > r14 ? 1 : (SystemClock.elapsedRealtimeNanos() == r14 ? 0 : -1)) + 3185);
                        byte b15 = (byte) 0;
                        c3 = '\b';
                        Object[] objArr25 = new Object[1];
                        u(b15, (byte) (b15 - 1), (byte) $$a.length, objArr25);
                        objE17 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay2, iAxisFromString, c16, -319111259, false, (String) objArr25[0], null);
                    } else {
                        c3 = '\b';
                    }
                    Object[] objArr26 = (Object[]) ((Field) objE17).get(null);
                    objArr3 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i39 = ((int[]) objArr26[0])[0];
                    int i40 = ((int[]) objArr26[1])[0];
                    String str3 = (String) objArr26[2];
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i41 = ~(1040128685 | iIdentityHashCode2);
                    int i42 = ((((-1420185332) + ((2031624 | i41) * (-476))) + (i41 * 952)) + ((~((~iIdentityHashCode2) | 1040128685)) * 476)) - 1072821546;
                    int i43 = (i42 << 13) ^ i42;
                    int i44 = i43 ^ (i43 >>> 17);
                    ((int[]) objArr3[3])[0] = i44 ^ (i44 << 5);
                    objArr2 = objArr23;
                }
                i3 = ((int[]) objArr3[1])[0];
                i4 = ((int[]) objArr3[0])[0];
                if (i4 == i3) {
                    objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i45 = ((int[]) objArr3[3])[0];
                    int i46 = ((int[]) objArr3[0])[0];
                    int i47 = ((int[]) objArr3[1])[0];
                    String str4 = (String) objArr3[2];
                    int iMyUid = Process.myUid();
                    int i48 = ~iMyUid;
                    int i49 = i45 + ((((-601251924) + (((~((-27392751) | i48)) | (~((-700320695) | iMyUid))) * (-370))) + ((((~(iMyUid | (-27392751))) | (~(i48 | (-700320695)))) | (-700447743)) * (-370))) - 1467627150);
                    int i50 = (i49 << 13) ^ i49;
                    int i51 = i50 ^ (i50 >>> 17);
                    i5 = 0;
                    ((int[]) objArr4[3])[0] = i51 ^ (i51 << 5);
                } else {
                    Toast.makeText((Context) null, i4 / (((i4 - 1) * i4) % 2), 0).show();
                    objArr4 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i52 = ((int[]) objArr3[3])[0];
                    int i53 = ((int[]) objArr3[0])[0];
                    int i54 = ((int[]) objArr3[1])[0];
                    String str5 = (String) objArr3[2];
                    int iNextInt = new Random().nextInt();
                    int i55 = ~iNextInt;
                    int i56 = i52 + 1961262522 + ((~(27224854 | i55)) * 979) + ((iNextInt | 754938299) * (-979)) + (((~(iNextInt | 27224854)) | (~(i55 | 754938299))) * 979);
                    int i57 = (i56 << 13) ^ i56;
                    int i58 = i57 ^ (i57 >>> 17);
                    i5 = 0;
                    ((int[]) objArr4[3])[0] = i58 ^ (i58 << 5);
                }
                sharedPreferencesB = b(this.e);
                objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE == null) {
                    int iArgb = Color.argb(i5, i5, i5, i5) + 1217;
                    int i59 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                    char cRgb = (char) (Color.rgb(i5, i5, i5) + 16777216);
                    byte b16 = (byte) i5;
                    byte b17 = (byte) (b16 - 1);
                    Object[] objArr27 = new Object[1];
                    u(b16, b17, (byte) (b17 + 1), objArr27);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, i59, cRgb, 1663354293, false, (String) objArr27[i5], null);
                }
                j2 = ((Field) objE).getLong(null);
                if (j2 != -1 || j2 + 1946 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    c4 = 7;
                    c5 = '\t';
                    c10 = 5;
                    Object[] objArr28 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -1606654368};
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                    if (objE2 == null) {
                        int iMyPid = (Process.myPid() >> 22) + 1217;
                        int i60 = (ExpandableListView.getPackedPositionForChild(0, 0) > r14 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r14 ? 0 : -1)) + 20;
                        char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        byte b18 = (byte) 0;
                        byte b19 = (byte) (b18 - 1);
                        Object[] objArr29 = new Object[1];
                        u(b18, b19, (byte) (-b19), objArr29);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, i60, threadPriority, -1463968880, false, (String) objArr29[0], new Class[]{cls, cls, cls});
                    }
                    Object[] objArr30 = (Object[]) ((Method) objE2).invoke(null, objArr28);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE3 == null) {
                        int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1218;
                        int i61 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        byte b20 = (byte) 0;
                        Object[] objArr31 = new Object[1];
                        u(b20, (byte) (b20 - 1), (byte) $$a.length, objArr31);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i61, touchSlop, 1662870441, false, (String) objArr31[0], null);
                    }
                    ((Field) objE3).set(null, objArr30);
                    try {
                        Long lValueOf2 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                        if (objE4 == null) {
                            int i62 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1217;
                            int gidForName2 = 18 - Process.getGidForName("");
                            char c17 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            byte b21 = (byte) 0;
                            byte b22 = (byte) (b21 - 1);
                            Object[] objArr32 = new Object[1];
                            u(b21, b22, (byte) (b22 + 1), objArr32);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i62, gidForName2, c17, 1663354293, false, (String) objArr32[0], null);
                        }
                        ((Field) objE4).set(null, lValueOf2);
                        objArr5 = objArr30;
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                } else {
                    Object objE18 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                    if (objE18 == null) {
                        int longPressTimeout = 1217 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int touchSlop2 = (ViewConfiguration.getTouchSlop() >> 8) + 19;
                        char cAlpha = (char) Color.alpha(0);
                        byte b23 = (byte) 0;
                        c4 = 7;
                        c5 = '\t';
                        c10 = 5;
                        Object[] objArr33 = new Object[1];
                        u(b23, (byte) (b23 - 1), (byte) $$a.length, objArr33);
                        objE18 = com.assaabloy.mobilekeys.api.internal.e.a(longPressTimeout, touchSlop2, cAlpha, 1662870441, false, (String) objArr33[0], null);
                    } else {
                        c4 = 7;
                        c5 = '\t';
                        c10 = 5;
                    }
                    Object[] objArr34 = (Object[]) ((Field) objE18).get(null);
                    objArr5 = new Object[10];
                    objArr5[4] = new int[]{i};
                    objArr5[c3] = new int[]{i};
                    objArr5[c5] = new int[1];
                    int i63 = ((int[]) objArr34[4])[0];
                    int i64 = ((int[]) objArr34[c3])[0];
                    String str6 = (String) objArr34[c10];
                    String str7 = (String) objArr34[3];
                    String str8 = (String) objArr34[c4];
                    String str9 = (String) objArr34[1];
                    String str10 = (String) objArr34[0];
                    String str11 = (String) objArr34[6];
                    String str12 = (String) objArr34[2];
                    objArr5[c10] = str6;
                    objArr5[3] = str7;
                    objArr5[c4] = str8;
                    objArr5[1] = str9;
                    objArr5[0] = str10;
                    objArr5[6] = str11;
                    objArr5[2] = str12;
                    int i65 = ~System.identityHashCode(this);
                    int i66 = (((-1219484365) + (((~((-14955867) | i65)) | (-973413161)) * (-983))) + (((~(i65 | (-973413161))) | 973146656) * 983)) - 1606654368;
                    int i67 = (i66 << 13) ^ i66;
                    int i68 = i67 ^ (i67 >>> 17);
                    ((int[]) objArr5[c5])[0] = i68 ^ (i68 << 5);
                }
                i10 = ((int[]) objArr5[c3])[0];
                i11 = ((int[]) objArr5[4])[0];
                if (i11 == i10) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((String) objArr5[c10]);
                    arrayList.add((String) objArr5[3]);
                    arrayList.add((String) objArr5[c4]);
                    arrayList.add((String) objArr5[1]);
                    arrayList.add((String) objArr5[0]);
                    arrayList.add((String) objArr5[6]);
                    arrayList.add((String) objArr5[2]);
                    throw new RuntimeException(String.valueOf(i11));
                }
                objArr6 = new Object[10];
                objArr6[4] = new int[]{i};
                objArr6[c3] = new int[]{i};
                objArr6[c5] = new int[1];
                int i69 = ((int[]) objArr5[c5])[0];
                int i70 = ((int[]) objArr5[4])[0];
                int i71 = ((int[]) objArr5[c3])[0];
                String str13 = (String) objArr5[c10];
                String str14 = (String) objArr5[3];
                String str15 = (String) objArr5[c4];
                String str16 = (String) objArr5[1];
                String str17 = (String) objArr5[0];
                String str18 = (String) objArr5[6];
                String str19 = (String) objArr5[2];
                objArr6[c10] = str13;
                objArr6[3] = str14;
                objArr6[c4] = str15;
                objArr6[1] = str16;
                objArr6[0] = str17;
                objArr6[6] = str18;
                objArr6[2] = str19;
                int iIdentityHashCode3 = System.identityHashCode(this);
                int i72 = i69 + (-1199608106) + (((~((~iIdentityHashCode3) | (-143927921))) | (~(968835070 | iIdentityHashCode3))) * (-302)) + ((~((-143927921) | iIdentityHashCode3)) * (-604)) + (((~(iIdentityHashCode3 | 824907150)) | 805373194) * 302);
                int i73 = (i72 << 13) ^ i72;
                int i74 = i73 ^ (i73 >>> 17);
                ((int[]) objArr6[c5])[0] = i74 ^ (i74 << 5);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                if (objE5 == null) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                    char absoluteGravity2 = (char) (Gravity.getAbsoluteGravity(0, 0) + 3186);
                    byte b24 = (byte) 0;
                    byte b25 = (byte) (b24 - 1);
                    Object[] objArr35 = new Object[1];
                    u(b24, b25, (byte) (b25 + 1), objArr35);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, minimumFlingVelocity, absoluteGravity2, -335408735, false, (String) objArr35[0], null);
                }
                j3 = ((Field) objE5).getLong(null);
                if (j3 != -1 || j3 + 1946 < ((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr36 = new Object[1];
                    q(new int[]{-589526085, 1921921946, 1198803297, -780765408, -1897036364, 558270145, 118213947, -1204516623, 1670067307, 1602343276, 91158331, 1636381632, 325062289, -472263424}, 27 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr36);
                    Class<?> cls2 = Class.forName(((String) objArr36[0]).intern());
                    Object[] objArr37 = new Object[1];
                    q(new int[]{-135183252, 545958613, -1985070324, 1767263187, -946230415, 360195413, 1464084476, 1379902178, 112778697, -1315309278}, 18 - KeyEvent.keyCodeFromString(""), objArr37);
                    applicationContext2 = (Context) cls2.getMethod(((String) objArr37[0]).intern(), null).invoke(null, null);
                    if (applicationContext2 != null) {
                        if ((applicationContext2 instanceof ContextWrapper) || ((ContextWrapper) applicationContext2).getBaseContext() != null) {
                            applicationContext2 = applicationContext2.getApplicationContext();
                        } else {
                            applicationContext2 = null;
                        }
                    }
                    Object[] objArr38 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -1654495626};
                    Object[] objArr39 = new Object[1];
                    p(43 - Color.blue(0), false, "\u000f\rￎ\u0001\u0013\u0013\u0001\u0001\u0002\f\u000f\u0019ￎ\u0013\u0005\u000f\u0013ￎ\u0001\u0003\u0003\u0005\u0013\u0013ￎ\u0004\u000f\r\u0001\t\u000eￎ\uffef\u0014\u0010ￄ￢\u0015\t\f\u0004\u0005\u0012\u0003", Color.argb(0, 0, 0, 0) + 44, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 206, objArr39);
                    Class<?> cls3 = Class.forName(((String) objArr39[0]).intern());
                    byte[] bArr = $$d;
                    byte b26 = (byte) (bArr[c2] - 1);
                    context = applicationContext2;
                    objArr7 = objArr6;
                    Object[] objArr40 = new Object[1];
                    v(b26, (byte) (b26 | 39), (byte) (-bArr[22]), objArr40);
                    String str20 = (String) objArr40[0];
                    str = strIntern;
                    Object[] objArr41 = new Object[1];
                    w(new int[]{0, 23, 73, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr41);
                    objArr8 = (Object[]) cls3.getMethod(str20, Class.forName((String) objArr41[0]), cls, cls, cls).invoke(null, objArr38);
                    if (context != null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                        if (objE6 == null) {
                            int i75 = 1105 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            int edgeSlop = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                            char cAlpha2 = (char) (3186 - Color.alpha(0));
                            byte b27 = (byte) 0;
                            byte b28 = (byte) (b27 - 1);
                            Object[] objArr42 = new Object[1];
                            u(b27, b28, (byte) (b28 + 4), objArr42);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i75, edgeSlop, cAlpha2, -319531486, false, (String) objArr42[0], null);
                        }
                        ((Field) objE6).set(null, objArr8);
                        try {
                            Long lValueOf3 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                            objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                            if (objE7 == null) {
                                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 1105;
                                int iMyPid2 = (Process.myPid() >> 22) + 18;
                                char cRgb2 = (char) (Color.rgb(0, 0, 0) + 16780402);
                                byte b29 = (byte) 0;
                                byte b30 = (byte) (b29 - 1);
                                Object[] objArr43 = new Object[1];
                                u(b29, b30, (byte) (b30 + 1), objArr43);
                                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, iMyPid2, cRgb2, -335408735, false, (String) objArr43[0], null);
                            }
                            ((Field) objE7).set(null, lValueOf3);
                        } catch (Exception unused3) {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    t = (l + 7) % 128;
                    Object objE19 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE19 == null) {
                        int i76 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1105;
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(r14) + 19;
                        char longPressTimeout2 = (char) (3186 - (ViewConfiguration.getLongPressTimeout() >> 16));
                        byte b31 = (byte) 0;
                        byte b32 = (byte) (b31 - 1);
                        Object[] objArr44 = new Object[1];
                        u(b31, b32, (byte) (b32 + 4), objArr44);
                        objE19 = com.assaabloy.mobilekeys.api.internal.e.a(i76, packedPositionChild, longPressTimeout2, -319531486, false, (String) objArr44[0], null);
                    }
                    Object[] objArr45 = (Object[]) ((Field) objE19).get(null);
                    objArr8 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i77 = ((int[]) objArr45[0])[0];
                    int i78 = ((int[]) objArr45[1])[0];
                    String str21 = (String) objArr45[2];
                    int i79 = ~System.identityHashCode(this);
                    int i80 = ((688873846 + ((~((-1949705) | i79)) * (-783))) + (((~(i79 | (-171821417))) | (-899534862)) * 783)) - 1654495626;
                    int i81 = (i80 << 13) ^ i80;
                    int i82 = i81 ^ (i81 >>> 17);
                    ((int[]) objArr8[3])[0] = i82 ^ (i82 << 5);
                    objArr7 = objArr6;
                    str = strIntern;
                }
                i12 = ((int[]) objArr8[1])[0];
                i13 = ((int[]) objArr8[0])[0];
                if (i13 == i12) {
                    t = (l + 71) % 128;
                    objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i83 = ((int[]) objArr8[3])[0];
                    int i84 = ((int[]) objArr8[0])[0];
                    int i85 = ((int[]) objArr8[1])[0];
                    String str22 = (String) objArr8[2];
                    int iIdentityHashCode4 = System.identityHashCode(this);
                    int i86 = ~iIdentityHashCode4;
                    int i87 = i83 + (-601251924) + (((~((-119563144) | i86)) | (~((-608150302) | iIdentityHashCode4))) * (-370)) + (((~(iIdentityHashCode4 | (-119563144))) | (~(i86 | (-608150302))) | (-658498464)) * (-370)) + 1168704192;
                    int i88 = (i87 << 13) ^ i87;
                    int i89 = i88 ^ (i88 >>> 17);
                    ((int[]) objArr9[3])[0] = i89 ^ (i89 << 5);
                } else {
                    int[] iArr3 = new int[i13];
                    int i90 = i13 - 1;
                    iArr3[i90] = 1;
                    Toast.makeText((Context) null, iArr3[((i13 * i90) % 2) - 1], 1).show();
                    objArr9 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i91 = ((int[]) objArr8[3])[0];
                    int i92 = ((int[]) objArr8[0])[0];
                    int i93 = ((int[]) objArr8[1])[0];
                    String str23 = (String) objArr8[2];
                    int iMyTid2 = Process.myTid();
                    int i94 = ~iMyTid2;
                    int i95 = i91 + 1485193520 + ((~((-8115057) | i94)) * 979) + ((iMyTid2 | 719598388) * (-979)) + (((~(iMyTid2 | (-8115057))) | (~(i94 | 719598388))) * 979);
                    int i96 = (i95 << 13) ^ i95;
                    int i97 = i96 ^ (i96 >>> 17);
                    ((int[]) objArr9[3])[0] = i97 ^ (i97 << 5);
                }
                objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE8 == null) {
                    int i98 = 1106 - (SystemClock.elapsedRealtimeNanos() > r14 ? 1 : (SystemClock.elapsedRealtimeNanos() == r14 ? 0 : -1));
                    int iIndexOf2 = 17 - TextUtils.indexOf((CharSequence) "", '0');
                    char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                    byte b33 = (byte) 0;
                    byte b34 = (byte) (b33 - 1);
                    Object[] objArr46 = new Object[1];
                    u(b33, b34, (byte) (b34 + 3), objArr46);
                    objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i98, iIndexOf2, scrollBarFadeDuration, -320442717, false, (String) objArr46[0], null);
                }
                j4 = ((Field) objE8).getLong(null);
                if (j4 != -1 || j4 + 1875 < ((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue()) {
                    Object[] objArr47 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1023384685};
                    byte b35 = (byte) ($$e | 33);
                    byte[] bArr2 = $$d;
                    Object[] objArr48 = new Object[1];
                    v(b35, (byte) (b35 - 4), bArr2[c2], objArr48);
                    Class<?> cls4 = Class.forName((String) objArr48[0]);
                    byte b36 = bArr2[c2];
                    Object[] objArr49 = new Object[1];
                    v((byte) (b36 - 1), bArr2[2], (byte) (b36 - 1), objArr49);
                    objArr10 = (Object[]) cls4.getMethod((String) objArr49[0], cls, cls).invoke(null, objArr47);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE9 == null) {
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                        int i99 = 19 - (Process.getElapsedCpuTime() > r14 ? 1 : (Process.getElapsedCpuTime() == r14 ? 0 : -1));
                        char cLastIndexOf = (char) (3185 - TextUtils.lastIndexOf("", '0', 0, 0));
                        byte b37 = (byte) 0;
                        byte b38 = (byte) (b37 - 1);
                        Object[] objArr50 = new Object[1];
                        u(b37, b38, (byte) (b38 & 8), objArr50);
                        objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec2, i99, cLastIndexOf, -323822119, false, (String) objArr50[0], null);
                    }
                    ((Field) objE9).set(null, objArr10);
                    try {
                        Long lValueOf4 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                        objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                        if (objE10 == null) {
                            int deadChar = 1105 - KeyEvent.getDeadChar(0, 0);
                            int mode = 18 - View.MeasureSpec.getMode(0);
                            char cKeyCodeFromString = (char) (KeyEvent.keyCodeFromString("") + 3186);
                            byte b39 = (byte) 0;
                            byte b40 = (byte) (b39 - 1);
                            Object[] objArr51 = new Object[1];
                            u(b39, b40, (byte) (b40 + 3), objArr51);
                            objE10 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, mode, cKeyCodeFromString, -320442717, false, (String) objArr51[0], null);
                        }
                        ((Field) objE10).set(null, lValueOf4);
                    } catch (Exception unused4) {
                        throw new RuntimeException();
                    }
                } else {
                    l = (t + 109) % 128;
                    Object objE20 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                    if (objE20 == null) {
                        int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0') + 1106;
                        int i100 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 17;
                        char packedPositionChild2 = (char) (ExpandableListView.getPackedPositionChild(r14) + 3187);
                        byte b41 = (byte) 0;
                        byte b42 = (byte) (b41 - 1);
                        Object[] objArr52 = new Object[1];
                        u(b41, b42, (byte) (b42 & 8), objArr52);
                        objE20 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf3, i100, packedPositionChild2, -323822119, false, (String) objArr52[0], null);
                    }
                    Object[] objArr53 = (Object[]) ((Field) objE20).get(null);
                    objArr10 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i101 = ((int[]) objArr53[0])[0];
                    int i102 = ((int[]) objArr53[1])[0];
                    String str24 = (String) objArr53[2];
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i103 = ~startUptimeMillis;
                    int i104 = 2108874898 + ((startUptimeMillis | 202161895) * (-859)) + (((~(startUptimeMillis | (-201328294))) | (~(202161895 | i103))) * 859) + (((~((-525551550) | i103)) | 324223256) * 859) + 1023384685;
                    int i105 = (i104 << 13) ^ i104;
                    int i106 = i105 ^ (i105 >>> 17);
                    ((int[]) objArr10[3])[0] = i106 ^ (i106 << 5);
                }
                i14 = ((int[]) objArr10[1])[0];
                i15 = ((int[]) objArr10[0])[0];
                if (i15 == i14) {
                    objArr11 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i107 = ((int[]) objArr10[3])[0];
                    int i108 = ((int[]) objArr10[0])[0];
                    int i109 = ((int[]) objArr10[1])[0];
                    String str25 = (String) objArr10[2];
                    int iIdentityHashCode5 = System.identityHashCode(this);
                    int i110 = ~((-143852547) | iIdentityHashCode5);
                    int i111 = i107 + 1348005516 + ((787032 | i110) * (-476)) + (i110 * 952) + ((~((~iIdentityHashCode5) | (-143852547))) * 476);
                    int i112 = (i111 << 13) ^ i111;
                    int i113 = i112 ^ (i112 >>> 17);
                    ((int[]) objArr11[3])[0] = i113 ^ (i113 << 5);
                    c11 = 0;
                } else {
                    new ArrayList().add((String) objArr10[2]);
                    int[] iArr4 = new int[i15];
                    int i114 = i15 - 1;
                    iArr4[i114] = 1;
                    Toast.makeText((Context) null, iArr4[((i15 * i114) % 2) - 1], 1).show();
                    objArr11 = new Object[]{new int[]{i}, new int[]{i}, str, new int[1]};
                    int i115 = ((int[]) objArr10[3])[0];
                    int i116 = ((int[]) objArr10[0])[0];
                    int i117 = ((int[]) objArr10[1])[0];
                    String str26 = (String) objArr10[2];
                    int iNextInt2 = new Random().nextInt(723621823);
                    int i118 = ~iNextInt2;
                    int i119 = i115 + ((((~((-135921675) | i118)) | (~(459275647 | iNextInt2))) * 988) - 849678528) + (((~(iNextInt2 | (-404359472))) | 268437797 | (~(i118 | 459275647))) * 988);
                    int i120 = (i119 << 13) ^ i119;
                    int i121 = i120 ^ (i120 >>> 17);
                    c11 = 0;
                    ((int[]) objArr11[3])[0] = i121 ^ (i121 << 5);
                }
                str2 = f;
                int i122 = ((int[]) objArr2[2])[c11];
                int i123 = i122 * i122;
                int i124 = -(267596279 * i122);
                int i125 = (i123 & i124) + (i123 | i124);
                int i126 = -(i122 * 1237867041);
                int i127 = (i125 ^ i126) + ((i126 & i125) << 1);
                int i128 = (i127 & (-1443983216)) + ((-1443983216) | i127);
                int i129 = i128 >> 17;
                int i130 = ((((i129 | (-65535)) << 1) - (i129 ^ (-65535))) / 32768) + 1;
                int i131 = (-(((i128 ^ i130) + ((i130 & i128) << 1)) ^ ((((i128 >> 20) - 8191) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1))) + 4;
                int i132 = i131 >> 17;
                int i133 = ((((i132 | (-65535)) << 1) - ((-65535) ^ i132)) / 32768) + 1;
                int i134 = 1230096 / ((i131 & (-((i133 & 1) + (i133 | 1)))) * 1046);
                int i135 = ((int[]) objArr4[3])[0];
                int i136 = i135 * i135;
                int i137 = -(1161236377 * i135);
                int i138 = (i136 & i137) + (i136 | i137);
                int i139 = -(i135 * 2121274487);
                int i140 = ((i138 | i139) << 1) - (i139 ^ i138);
                int i141 = ((i140 | 477962304) << 1) - (477962304 ^ i140);
                int i142 = -(((i141 - (~((((i141 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1))) - 1) ^ ((((i141 >> 29) - 15) / 8) + 1));
                int i143 = (i142 & 6) + (i142 | 6);
                int i144 = i143 >> 16;
                int i145 = (((i144 ^ (-131071)) + ((i144 & (-131071)) << 1)) / 65536) + 1;
                int i146 = i134 + (1400700 / ((i143 & (-((i145 ^ 1) + ((i145 & 1) << 1)))) * 350));
                int i147 = ((int[]) objArr7[c5])[0];
                int i148 = i147 * i147;
                int i149 = -(39289178 * i147);
                int i150 = ((i148 | i149) << 1) - (i148 ^ i149);
                int i151 = -(i147 * 355416524);
                int i152 = (((i150 | i151) << 1) - (i151 ^ i150)) - (-1378230889);
                int i153 = i152 >> 22;
                int i154 = ((i153 ^ (-2047)) + ((i153 & (-2047)) << 1)) / 1024;
                int i155 = ((i154 | 1) << 1) - (i154 ^ 1);
                int i156 = (i152 & i155) + (i155 | i152);
                int i157 = i152 >> 15;
                int i158 = -(i156 ^ (((((-262143) ^ i157) + ((i157 & (-262143)) << 1)) / 131072) + 1));
                int i159 = (i158 ^ 3) + ((i158 & 3) << 1);
                int i160 = i159 >> 26;
                int i161 = (((i160 & SignalFilter.MIN_RSSI) + (i160 | SignalFilter.MIN_RSSI)) / 64) + 1;
                int i162 = i146 + (77604 / (((-((i161 ^ 1) + ((i161 & 1) << 1))) & i159) * 29));
                int i163 = ((int[]) objArr9[3])[0];
                int i164 = i163 * i163;
                int i165 = -(1879079533 * i163);
                int i166 = ((i164 | i165) << 1) - (i164 ^ i165);
                int i167 = -(i163 * 913963283);
                int i168 = ((i166 | i167) << 1) - (i167 ^ i166);
                int i169 = ((i168 | 310841344) << 1) - (310841344 ^ i168);
                int i170 = i169 >> 18;
                int i171 = ((i170 ^ (-32767)) + ((i170 & (-32767)) << 1)) / 16384;
                int i172 = (i171 ^ 1) + ((i171 & 1) << 1);
                int i173 = (i169 & i172) + (i172 | i169);
                int i174 = i169 >> 16;
                int i175 = ((i174 ^ (-131071)) + ((i174 & (-131071)) << 1)) / 65536;
                int i176 = -((((i175 | 1) << 1) - (i175 ^ 1)) ^ i173);
                int i177 = ((i176 | 2) << 1) - (i176 ^ 2);
                int i178 = i177 >> 27;
                int i179 = ((i178 & (-63)) + (i178 | (-63))) / 32;
                int i180 = (i179 ^ 1) + ((i179 & 1) << 1);
                i16 = i162 + (711000 / ((i177 & (-((i180 ^ 1) + ((i180 & 1) << 1)))) * 1975));
                int i181 = ((int[]) objArr11[3])[0];
                int i182 = i181 * i181;
                int i183 = -(1620051077 * i181);
                int i184 = ((i182 | i183) << 1) - (i182 ^ i183);
                int i185 = -(i181 * 1411454251);
                int i186 = (i184 & i185) + (i185 | i184);
                int i187 = (i186 & 33355328) + (33355328 | i186);
                int i188 = i187 >> 22;
                int i189 = ((i188 & (-2047)) + (i188 | (-2047))) / 1024;
                int i190 = (i187 - (~((i189 ^ 1) + ((i189 & 1) << 1)))) - 1;
                int i191 = ((i187 >> 18) - 32767) / 16384;
                int i192 = -(i190 ^ (((i191 | 1) << 1) - (i191 ^ 1)));
                i17 = (i192 & 5) + (i192 | 5);
                int i193 = ((i17 >> 16) - 131071) / 65536;
                i18 = ((i193 | 1) << 1) - (i193 ^ 1);
                if (sharedPreferencesB.getInt(str2, i16 + ((-19110200) / (((-((i18 ^ 1) + ((i18 & 1) << 1))) & i17) * 1880))) > 0) {
                    return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
                }
                bVarB = b(sharedPreferencesB);
                Log4KeysLogger log4KeysLogger = this.b;
                Object[] objArr54 = new Object[1];
                p(((byte) KeyEvent.getModifierMetaStateMask()) + 13, false, "\u001a\u0015ￆ\uffe7￪￬ￆ\u0016\u0007\r\u000b\u0019\ufff3\u000f\r\u0018\u0007\u001a\u000f\u0014\rￆ", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 22, 200 - TextUtils.getOffsetAfter("", 0), objArr54);
                log4KeysLogger.warn(((String) objArr54[0]).intern());
                bArrC = c(sharedPreferencesB, bVarB);
                if (bArrC == null) {
                    i21 = t + 45;
                    l = i21 % 128;
                    if (i21 % 2 != 0) {
                        Log4KeysLogger log4KeysLogger2 = this.b;
                        Object[] objArr55 = new Object[1];
                        q(new int[]{2030486125, -539547881, -804171821, 1212198663, -821673594, 828929725, 2038121251, -684803297, 1761156609, -1165306993, -1245348792, 1284247523, -531937887, -1916424848, 1185756563, 207008714, -67996930, -1136630938, 900960394, -84606601, 1220303778, 1320358630, 841633193, 362642333, 193394343, 919023053, 1185756563, 207008714, 1211672670, -1703590669, -209455304, 360061562}, 34 >> (KeyEvent.getMaxKeyCode() << 97), objArr55);
                        log4KeysLogger2.error(((String) objArr55[0]).intern());
                        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                    }
                    Log4KeysLogger log4KeysLogger3 = this.b;
                    Object[] objArr56 = new Object[1];
                    q(new int[]{2030486125, -539547881, -804171821, 1212198663, -821673594, 828929725, 2038121251, -684803297, 1761156609, -1165306993, -1245348792, 1284247523, -531937887, -1916424848, 1185756563, 207008714, -67996930, -1136630938, 900960394, -84606601, 1220303778, 1320358630, 841633193, 362642333, 193394343, 919023053, 1185756563, 207008714, 1211672670, -1703590669, -209455304, 360061562}, 63 - (KeyEvent.getMaxKeyCode() >> 16), objArr56);
                    log4KeysLogger3.error(((String) objArr56[0]).intern());
                    return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                }
                bArrB = b(bArrC);
                if (Arrays.equals(new byte[0][], bArrB)) {
                    z = false;
                } else {
                    i20 = l + 109;
                    t = i20 % 128;
                    if (i20 % 2 == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z) {
                    Log4KeysLogger log4KeysLogger4 = this.b;
                    Object[] objArr57 = new Object[1];
                    p(AndroidCharacter.getMirror('0') - 3, false, "\u000b\t\u0014\u0003\u0016\u0007ￂ\u0016\u0011ￂ\u0010\u0007\u0019ￂ\b\u000b\u000e\u0007\u0015\u001b\u0015\u0016\u0007\u000fￎￂ\r\u0007\u0007\u0012\u000b\u0010\tￂ\u0011\u000e\u0006ￂ\b\u0011\u0014\u000f\u0003\u0016\uffd0\uffef\u000b\t\u0014\u0003\u0016\u000b\u0011\u0010ￂ\b\u0003\u000b\u000e\u0007\u0006ￂ\u0016\u0011ￂ\u000f", 66 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 204 - TextUtils.getTrimmedLength(""), objArr57);
                    log4KeysLogger4.error(((String) objArr57[0]).intern());
                    return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                }
                if (((Boolean) c(new Object[]{bArrB, sharedPreferencesB, bVarB}, (int) Thread.currentThread().getId(), Thread.activeCount(), (int) Thread.currentThread().getId(), -420223838, 420223838, Process.myUid())).booleanValue()) {
                    Log4KeysLogger log4KeysLogger5 = this.b;
                    Object[] objArr58 = new Object[1];
                    q(new int[]{2030486125, -539547881, -804171821, 1212198663, -821673594, 828929725, 2038121251, -684803297, 1761156609, -1165306993, -1648759131, -1380040379, -1592243123, 1878285231, 1193176444, 692714665, 1621879707, -857013018, -1629144998, -139985890, 441282500, 1957106650, 23712235, -1496309651, -1350437516, 756059828, -1305384257, -1371783949, -432567262, -2077659082, 746901795, -2114102311}, 62 - (SystemClock.uptimeMillis() > r14 ? 1 : (SystemClock.uptimeMillis() == r14 ? 0 : -1)), objArr58);
                    log4KeysLogger5.error(((String) objArr58[0]).intern());
                    return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                }
                i19 = t + 17;
                l = i19 % 128;
                if (i19 % 2 != 0) {
                    int i194 = 79 / 0;
                }
            } else {
                c2 = '%';
            }
            Object[] objArr59 = {applicationContext, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(obj, this)).intValue()), -1072821546};
            byte b43 = (byte) ($$e << 2);
            byte[] bArr3 = $$d;
            Context context2 = applicationContext;
            Object[] objArr60 = new Object[1];
            v(b43, bArr3[24], bArr3[c2], objArr60);
            Class<?> cls5 = Class.forName((String) objArr60[0]);
            byte b44 = (byte) (bArr3[c2] - 1);
            byte b45 = (byte) (-bArr3[r12]);
            Object[] objArr61 = new Object[1];
            v(b44, (byte) (b44 | 39), b45, objArr61);
            String str27 = (String) objArr61[0];
            objArr2 = objArr23;
            Object[] objArr62 = new Object[1];
            w(new int[]{0, 23, 73, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr62);
            objArr3 = (Object[]) cls5.getMethod(str27, Class.forName((String) objArr62[0]), cls, cls).invoke(null, objArr59);
            if (context2 != null) {
                l = (t + 67) % 128;
                Object objE21 = com.assaabloy.mobilekeys.api.internal.e.e(1251903164);
                if (objE21 == null) {
                    int gidForName3 = 1104 - Process.getGidForName("");
                    int iIndexOf4 = 17 - TextUtils.indexOf((CharSequence) "", '0');
                    char capsMode = (char) (3186 - TextUtils.getCapsMode("", 0, 0));
                    byte b46 = (byte) 0;
                    Object[] objArr63 = new Object[1];
                    u(b46, (byte) (b46 - 1), (byte) $$a.length, objArr63);
                    objE21 = com.assaabloy.mobilekeys.api.internal.e.a(gidForName3, iIndexOf4, capsMode, -319111259, false, (String) objArr63[0], null);
                }
                ((Field) objE21).set(null, objArr3);
                try {
                    Long lValueOf5 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    Object objE22 = com.assaabloy.mobilekeys.api.internal.e.e(1249132601);
                    if (objE22 == null) {
                        int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 1105;
                        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0) + 18;
                        char scrollBarSize = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 3186);
                        byte b47 = (byte) 0;
                        byte b48 = (byte) (b47 - 1);
                        Object[] objArr64 = new Object[1];
                        u(b47, b48, (byte) (-b48), objArr64);
                        objE22 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates2, iMakeMeasureSpec3, scrollBarSize, -334464736, false, (String) objArr64[0], null);
                    }
                    ((Field) objE22).set(null, lValueOf5);
                } catch (Exception unused5) {
                    throw new RuntimeException();
                }
            }
            i3 = ((int[]) objArr3[1])[0];
            i4 = ((int[]) objArr3[0])[0];
            if (i4 == i3) {
                objArr4 = new Object[]{new int[]{i46}, new int[]{i47}, str4, new int[1]};
                int i410 = ((int[]) objArr3[3])[0];
                int i411 = ((int[]) objArr3[0])[0];
                int i412 = ((int[]) objArr3[1])[0];
                String str28 = (String) objArr3[2];
                int iMyUid2 = Process.myUid();
                int i413 = ~iMyUid2;
                int i414 = i410 + ((((-601251924) + (((~((-27392751) | i413)) | (~((-700320695) | iMyUid2))) * (-370))) + ((((~(iMyUid2 | (-27392751))) | (~(i413 | (-700320695)))) | (-700447743)) * (-370))) - 1467627150);
                int i510 = (i414 << 13) ^ i414;
                int i511 = i510 ^ (i510 >>> 17);
                i5 = 0;
                ((int[]) objArr4[3])[0] = i511 ^ (i511 << 5);
            } else {
                Toast.makeText((Context) null, i4 / (((i4 - 1) * i4) % 2), 0).show();
                objArr4 = new Object[]{new int[]{i53}, new int[]{i54}, str5, new int[1]};
                int i512 = ((int[]) objArr3[3])[0];
                int i513 = ((int[]) objArr3[0])[0];
                int i514 = ((int[]) objArr3[1])[0];
                String str29 = (String) objArr3[2];
                int iNextInt3 = new Random().nextInt();
                int i515 = ~iNextInt3;
                int i516 = i512 + 1961262522 + ((~(27224854 | i515)) * 979) + ((iNextInt3 | 754938299) * (-979)) + (((~(iNextInt3 | 27224854)) | (~(i515 | 754938299))) * 979);
                int i517 = (i516 << 13) ^ i516;
                int i518 = i517 ^ (i517 >>> 17);
                i5 = 0;
                ((int[]) objArr4[3])[0] = i518 ^ (i518 << 5);
            }
            sharedPreferencesB = b(this.e);
            objE = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
            if (objE == null) {
                int iArgb2 = Color.argb(i5, i5, i5, i5) + 1217;
                int i519 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                char cRgb3 = (char) (Color.rgb(i5, i5, i5) + 16777216);
                byte b110 = (byte) i5;
                byte b111 = (byte) (b110 - 1);
                Object[] objArr210 = new Object[1];
                u(b110, b111, (byte) (b111 + 1), objArr210);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb2, i519, cRgb3, 1663354293, false, (String) objArr210[i5], null);
            }
            j2 = ((Field) objE).getLong(null);
            if (j2 != -1) {
                c4 = 7;
                c5 = '\t';
                c10 = 5;
                Object[] objArr211 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -1606654368};
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE2 == null) {
                    int iMyPid3 = (Process.myPid() >> 22) + 1217;
                    int i610 = (ExpandableListView.getPackedPositionForChild(0, 0) > r14 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r14 ? 0 : -1)) + 20;
                    char threadPriority2 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b112 = (byte) 0;
                    byte b113 = (byte) (b112 - 1);
                    Object[] objArr212 = new Object[1];
                    u(b112, b113, (byte) (-b113), objArr212);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid3, i610, threadPriority2, -1463968880, false, (String) objArr212[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr310 = (Object[]) ((Method) objE2).invoke(null, objArr211);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE3 == null) {
                    int iIndexOf5 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1218;
                    int i611 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char touchSlop3 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b210 = (byte) 0;
                    Object[] objArr311 = new Object[1];
                    u(b210, (byte) (b210 - 1), (byte) $$a.length, objArr311);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf5, i611, touchSlop3, 1662870441, false, (String) objArr311[0], null);
                }
                ((Field) objE3).set(null, objArr310);
                Long lValueOf6 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE4 == null) {
                    int i612 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1217;
                    int gidForName4 = 18 - Process.getGidForName("");
                    char c18 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte b211 = (byte) 0;
                    byte b212 = (byte) (b211 - 1);
                    Object[] objArr312 = new Object[1];
                    u(b211, b212, (byte) (b212 + 1), objArr312);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i612, gidForName4, c18, 1663354293, false, (String) objArr312[0], null);
                }
                ((Field) objE4).set(null, lValueOf6);
                objArr5 = objArr310;
            } else {
                c4 = 7;
                c5 = '\t';
                c10 = 5;
                Object[] objArr213 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -1606654368};
                objE2 = com.assaabloy.mobilekeys.api.internal.e.e(249143945);
                if (objE2 == null) {
                    int iMyPid4 = (Process.myPid() >> 22) + 1217;
                    int i613 = (ExpandableListView.getPackedPositionForChild(0, 0) > r14 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == r14 ? 0 : -1)) + 20;
                    char threadPriority3 = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b114 = (byte) 0;
                    byte b115 = (byte) (b114 - 1);
                    Object[] objArr214 = new Object[1];
                    u(b114, b115, (byte) (-b115), objArr214);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid4, i613, threadPriority3, -1463968880, false, (String) objArr214[0], new Class[]{cls, cls, cls});
                }
                Object[] objArr313 = (Object[]) ((Method) objE2).invoke(null, objArr213);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-981902672);
                if (objE3 == null) {
                    int iIndexOf6 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1218;
                    int i614 = 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    char touchSlop4 = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    byte b213 = (byte) 0;
                    Object[] objArr314 = new Object[1];
                    u(b213, (byte) (b213 - 1), (byte) $$a.length, objArr314);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf6, i614, touchSlop4, 1662870441, false, (String) objArr314[0], null);
                }
                ((Field) objE3).set(null, objArr313);
                Long lValueOf7 = Long.valueOf(((Long) Class.forName(strIntern).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-985596756);
                if (objE4 == null) {
                    int i615 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1217;
                    int gidForName5 = 18 - Process.getGidForName("");
                    char c19 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte b214 = (byte) 0;
                    byte b215 = (byte) (b214 - 1);
                    Object[] objArr315 = new Object[1];
                    u(b214, b215, (byte) (b215 + 1), objArr315);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i615, gidForName5, c19, 1663354293, false, (String) objArr315[0], null);
                }
                ((Field) objE4).set(null, lValueOf7);
                objArr5 = objArr313;
            }
            i10 = ((int[]) objArr5[c3])[0];
            i11 = ((int[]) objArr5[4])[0];
            if (i11 == i10) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add((String) objArr5[c10]);
                arrayList2.add((String) objArr5[3]);
                arrayList2.add((String) objArr5[c4]);
                arrayList2.add((String) objArr5[1]);
                arrayList2.add((String) objArr5[0]);
                arrayList2.add((String) objArr5[6]);
                arrayList2.add((String) objArr5[2]);
                throw new RuntimeException(String.valueOf(i11));
            }
            objArr6 = new Object[10];
            objArr6[4] = new int[]{i70};
            objArr6[c3] = new int[]{i71};
            objArr6[c5] = new int[1];
            int i616 = ((int[]) objArr5[c5])[0];
            int i710 = ((int[]) objArr5[4])[0];
            int i711 = ((int[]) objArr5[c3])[0];
            String str110 = (String) objArr5[c10];
            String str111 = (String) objArr5[3];
            String str112 = (String) objArr5[c4];
            String str113 = (String) objArr5[1];
            String str114 = (String) objArr5[0];
            String str115 = (String) objArr5[6];
            String str116 = (String) objArr5[2];
            objArr6[c10] = str110;
            objArr6[3] = str111;
            objArr6[c4] = str112;
            objArr6[1] = str113;
            objArr6[0] = str114;
            objArr6[6] = str115;
            objArr6[2] = str116;
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i712 = i616 + (-1199608106) + (((~((~iIdentityHashCode6) | (-143927921))) | (~(968835070 | iIdentityHashCode6))) * (-302)) + ((~((-143927921) | iIdentityHashCode6)) * (-604)) + (((~(iIdentityHashCode6 | 824907150)) | 805373194) * 302);
            int i713 = (i712 << 13) ^ i712;
            int i714 = i713 ^ (i713 >>> 17);
            ((int[]) objArr6[c5])[0] = i714 ^ (i714 << 5);
            objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
            if (objE5 == null) {
                int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                int minimumFlingVelocity2 = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18;
                char absoluteGravity3 = (char) (Gravity.getAbsoluteGravity(0, 0) + 3186);
                byte b216 = (byte) 0;
                byte b217 = (byte) (b216 - 1);
                Object[] objArr316 = new Object[1];
                u(b216, b217, (byte) (b217 + 1), objArr316);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec4, minimumFlingVelocity2, absoluteGravity3, -335408735, false, (String) objArr316[0], null);
            }
            j3 = ((Field) objE5).getLong(null);
            if (j3 != -1) {
                Object[] objArr317 = new Object[1];
                q(new int[]{-589526085, 1921921946, 1198803297, -780765408, -1897036364, 558270145, 118213947, -1204516623, 1670067307, 1602343276, 91158331, 1636381632, 325062289, -472263424}, 27 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr317);
                Class<?> cls6 = Class.forName(((String) objArr317[0]).intern());
                Object[] objArr318 = new Object[1];
                q(new int[]{-135183252, 545958613, -1985070324, 1767263187, -946230415, 360195413, 1464084476, 1379902178, 112778697, -1315309278}, 18 - KeyEvent.keyCodeFromString(""), objArr318);
                applicationContext2 = (Context) cls6.getMethod(((String) objArr318[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if (applicationContext2 instanceof ContextWrapper) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    }
                }
                Object[] objArr319 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -1654495626};
                Object[] objArr320 = new Object[1];
                p(43 - Color.blue(0), false, "\u000f\rￎ\u0001\u0013\u0013\u0001\u0001\u0002\f\u000f\u0019ￎ\u0013\u0005\u000f\u0013ￎ\u0001\u0003\u0003\u0005\u0013\u0013ￎ\u0004\u000f\r\u0001\t\u000eￎ\uffef\u0014\u0010ￄ￢\u0015\t\f\u0004\u0005\u0012\u0003", Color.argb(0, 0, 0, 0) + 44, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 206, objArr320);
                Class<?> cls7 = Class.forName(((String) objArr320[0]).intern());
                byte[] bArr4 = $$d;
                byte b218 = (byte) (bArr4[c2] - 1);
                context = applicationContext2;
                objArr7 = objArr6;
                Object[] objArr410 = new Object[1];
                v(b218, (byte) (b218 | 39), (byte) (-bArr4[22]), objArr410);
                String str210 = (String) objArr410[0];
                str = strIntern;
                Object[] objArr411 = new Object[1];
                w(new int[]{0, 23, 73, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr411);
                objArr8 = (Object[]) cls7.getMethod(str210, Class.forName((String) objArr411[0]), cls, cls, cls).invoke(null, objArr319);
                if (context != null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE6 == null) {
                        int i715 = 1105 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int edgeSlop2 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char cAlpha3 = (char) (3186 - Color.alpha(0));
                        byte b219 = (byte) 0;
                        byte b220 = (byte) (b219 - 1);
                        Object[] objArr412 = new Object[1];
                        u(b219, b220, (byte) (b220 + 4), objArr412);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i715, edgeSlop2, cAlpha3, -319531486, false, (String) objArr412[0], null);
                    }
                    ((Field) objE6).set(null, objArr8);
                    Long lValueOf8 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE7 == null) {
                        int iCombineMeasuredStates3 = View.combineMeasuredStates(0, 0) + 1105;
                        int iMyPid5 = (Process.myPid() >> 22) + 18;
                        char cRgb4 = (char) (Color.rgb(0, 0, 0) + 16780402);
                        byte b221 = (byte) 0;
                        byte b310 = (byte) (b221 - 1);
                        Object[] objArr413 = new Object[1];
                        u(b221, b310, (byte) (b310 + 1), objArr413);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates3, iMyPid5, cRgb4, -335408735, false, (String) objArr413[0], null);
                    }
                    ((Field) objE7).set(null, lValueOf8);
                }
            } else {
                Object[] objArr3110 = new Object[1];
                q(new int[]{-589526085, 1921921946, 1198803297, -780765408, -1897036364, 558270145, 118213947, -1204516623, 1670067307, 1602343276, 91158331, 1636381632, 325062289, -472263424}, 27 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr3110);
                Class<?> cls8 = Class.forName(((String) objArr3110[0]).intern());
                Object[] objArr3111 = new Object[1];
                q(new int[]{-135183252, 545958613, -1985070324, 1767263187, -946230415, 360195413, 1464084476, 1379902178, 112778697, -1315309278}, 18 - KeyEvent.keyCodeFromString(""), objArr3111);
                applicationContext2 = (Context) cls8.getMethod(((String) objArr3111[0]).intern(), null).invoke(null, null);
                if (applicationContext2 != null) {
                    if (applicationContext2 instanceof ContextWrapper) {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    } else {
                        applicationContext2 = applicationContext2.getApplicationContext();
                    }
                }
                Object[] objArr3112 = {applicationContext2, Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), num, -1654495626};
                Object[] objArr321 = new Object[1];
                p(43 - Color.blue(0), false, "\u000f\rￎ\u0001\u0013\u0013\u0001\u0001\u0002\f\u000f\u0019ￎ\u0013\u0005\u000f\u0013ￎ\u0001\u0003\u0003\u0005\u0013\u0013ￎ\u0004\u000f\r\u0001\t\u000eￎ\uffef\u0014\u0010ￄ￢\u0015\t\f\u0004\u0005\u0012\u0003", Color.argb(0, 0, 0, 0) + 44, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 206, objArr321);
                Class<?> cls9 = Class.forName(((String) objArr321[0]).intern());
                byte[] bArr5 = $$d;
                byte b2110 = (byte) (bArr5[c2] - 1);
                context = applicationContext2;
                objArr7 = objArr6;
                Object[] objArr414 = new Object[1];
                v(b2110, (byte) (b2110 | 39), (byte) (-bArr5[22]), objArr414);
                String str211 = (String) objArr414[0];
                str = strIntern;
                Object[] objArr415 = new Object[1];
                w(new int[]{0, 23, 73, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", objArr415);
                objArr8 = (Object[]) cls9.getMethod(str211, Class.forName((String) objArr415[0]), cls, cls, cls).invoke(null, objArr3112);
                if (context != null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1250979643);
                    if (objE6 == null) {
                        int i716 = 1105 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int edgeSlop3 = 18 - (ViewConfiguration.getEdgeSlop() >> 16);
                        char cAlpha4 = (char) (3186 - Color.alpha(0));
                        byte b2111 = (byte) 0;
                        byte b222 = (byte) (b2111 - 1);
                        Object[] objArr416 = new Object[1];
                        u(b2111, b222, (byte) (b222 + 4), objArr416);
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(i716, edgeSlop3, cAlpha4, -319531486, false, (String) objArr416[0], null);
                    }
                    ((Field) objE6).set(null, objArr8);
                    Long lValueOf9 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                    objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1248209080);
                    if (objE7 == null) {
                        int iCombineMeasuredStates4 = View.combineMeasuredStates(0, 0) + 1105;
                        int iMyPid6 = (Process.myPid() >> 22) + 18;
                        char cRgb5 = (char) (Color.rgb(0, 0, 0) + 16780402);
                        byte b223 = (byte) 0;
                        byte b311 = (byte) (b223 - 1);
                        Object[] objArr417 = new Object[1];
                        u(b223, b311, (byte) (b311 + 1), objArr417);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates4, iMyPid6, cRgb5, -335408735, false, (String) objArr417[0], null);
                    }
                    ((Field) objE7).set(null, lValueOf9);
                }
            }
            i12 = ((int[]) objArr8[1])[0];
            i13 = ((int[]) objArr8[0])[0];
            if (i13 == i12) {
                t = (l + 71) % 128;
                objArr9 = new Object[]{new int[]{i84}, new int[]{i85}, str22, new int[1]};
                int i810 = ((int[]) objArr8[3])[0];
                int i811 = ((int[]) objArr8[0])[0];
                int i812 = ((int[]) objArr8[1])[0];
                String str212 = (String) objArr8[2];
                int iIdentityHashCode7 = System.identityHashCode(this);
                int i813 = ~iIdentityHashCode7;
                int i814 = i810 + (-601251924) + (((~((-119563144) | i813)) | (~((-608150302) | iIdentityHashCode7))) * (-370)) + (((~(iIdentityHashCode7 | (-119563144))) | (~(i813 | (-608150302))) | (-658498464)) * (-370)) + 1168704192;
                int i815 = (i814 << 13) ^ i814;
                int i816 = i815 ^ (i815 >>> 17);
                ((int[]) objArr9[3])[0] = i816 ^ (i816 << 5);
            } else {
                int[] iArr5 = new int[i13];
                int i910 = i13 - 1;
                iArr5[i910] = 1;
                Toast.makeText((Context) null, iArr5[((i13 * i910) % 2) - 1], 1).show();
                objArr9 = new Object[]{new int[]{i92}, new int[]{i93}, str23, new int[1]};
                int i911 = ((int[]) objArr8[3])[0];
                int i912 = ((int[]) objArr8[0])[0];
                int i913 = ((int[]) objArr8[1])[0];
                String str213 = (String) objArr8[2];
                int iMyTid3 = Process.myTid();
                int i914 = ~iMyTid3;
                int i915 = i911 + 1485193520 + ((~((-8115057) | i914)) * 979) + ((iMyTid3 | 719598388) * (-979)) + (((~(iMyTid3 | (-8115057))) | (~(i914 | 719598388))) * 979);
                int i916 = (i915 << 13) ^ i915;
                int i917 = i916 ^ (i916 >>> 17);
                ((int[]) objArr9[3])[0] = i917 ^ (i917 << 5);
            }
            objE8 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
            if (objE8 == null) {
                int i918 = 1106 - (SystemClock.elapsedRealtimeNanos() > r14 ? 1 : (SystemClock.elapsedRealtimeNanos() == r14 ? 0 : -1));
                int iIndexOf7 = 17 - TextUtils.indexOf((CharSequence) "", '0');
                char scrollBarFadeDuration2 = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3186);
                byte b312 = (byte) 0;
                byte b313 = (byte) (b312 - 1);
                Object[] objArr418 = new Object[1];
                u(b312, b313, (byte) (b313 + 3), objArr418);
                objE8 = com.assaabloy.mobilekeys.api.internal.e.a(i918, iIndexOf7, scrollBarFadeDuration2, -320442717, false, (String) objArr418[0], null);
            }
            j4 = ((Field) objE8).getLong(null);
            if (j4 != -1) {
                Object[] objArr419 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1023384685};
                byte b314 = (byte) ($$e | 33);
                byte[] bArr6 = $$d;
                Object[] objArr420 = new Object[1];
                v(b314, (byte) (b314 - 4), bArr6[c2], objArr420);
                Class<?> cls10 = Class.forName((String) objArr420[0]);
                byte b315 = bArr6[c2];
                Object[] objArr421 = new Object[1];
                v((byte) (b315 - 1), bArr6[2], (byte) (b315 - 1), objArr421);
                objArr10 = (Object[]) cls10.getMethod((String) objArr421[0], cls, cls).invoke(null, objArr419);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE9 == null) {
                    int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                    int i919 = 19 - (Process.getElapsedCpuTime() > r14 ? 1 : (Process.getElapsedCpuTime() == r14 ? 0 : -1));
                    char cLastIndexOf2 = (char) (3185 - TextUtils.lastIndexOf("", '0', 0, 0));
                    byte b316 = (byte) 0;
                    byte b317 = (byte) (b316 - 1);
                    Object[] objArr510 = new Object[1];
                    u(b316, b317, (byte) (b317 & 8), objArr510);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec5, i919, cLastIndexOf2, -323822119, false, (String) objArr510[0], null);
                }
                ((Field) objE9).set(null, objArr10);
                Long lValueOf10 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE10 == null) {
                    int deadChar2 = 1105 - KeyEvent.getDeadChar(0, 0);
                    int mode2 = 18 - View.MeasureSpec.getMode(0);
                    char cKeyCodeFromString2 = (char) (KeyEvent.keyCodeFromString("") + 3186);
                    byte b318 = (byte) 0;
                    byte b49 = (byte) (b318 - 1);
                    Object[] objArr511 = new Object[1];
                    u(b318, b49, (byte) (b49 + 3), objArr511);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar2, mode2, cKeyCodeFromString2, -320442717, false, (String) objArr511[0], null);
                }
                ((Field) objE10).set(null, lValueOf10);
            } else {
                Object[] objArr4110 = {Integer.valueOf(((Integer) Class.forName(strIntern3).getMethod(strIntern4, Object.class).invoke(null, this)).intValue()), 1023384685};
                byte b319 = (byte) ($$e | 33);
                byte[] bArr7 = $$d;
                Object[] objArr422 = new Object[1];
                v(b319, (byte) (b319 - 4), bArr7[c2], objArr422);
                Class<?> cls11 = Class.forName((String) objArr422[0]);
                byte b3110 = bArr7[c2];
                Object[] objArr423 = new Object[1];
                v((byte) (b3110 - 1), bArr7[2], (byte) (b3110 - 1), objArr423);
                objArr10 = (Object[]) cls11.getMethod((String) objArr423[0], cls, cls).invoke(null, objArr4110);
                objE9 = com.assaabloy.mobilekeys.api.internal.e.e(1255597248);
                if (objE9 == null) {
                    int iMakeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(0, 0) + 1105;
                    int i9110 = 19 - (Process.getElapsedCpuTime() > r14 ? 1 : (Process.getElapsedCpuTime() == r14 ? 0 : -1));
                    char cLastIndexOf3 = (char) (3185 - TextUtils.lastIndexOf("", '0', 0, 0));
                    byte b3111 = (byte) 0;
                    byte b3112 = (byte) (b3111 - 1);
                    Object[] objArr512 = new Object[1];
                    u(b3111, b3112, (byte) (b3112 & 8), objArr512);
                    objE9 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec6, i9110, cLastIndexOf3, -323822119, false, (String) objArr512[0], null);
                }
                ((Field) objE9).set(null, objArr10);
                Long lValueOf11 = Long.valueOf(((Long) Class.forName(str).getDeclaredMethod(strIntern2, null).invoke(null, null)).longValue());
                objE10 = com.assaabloy.mobilekeys.api.internal.e.e(1250056122);
                if (objE10 == null) {
                    int deadChar3 = 1105 - KeyEvent.getDeadChar(0, 0);
                    int mode3 = 18 - View.MeasureSpec.getMode(0);
                    char cKeyCodeFromString3 = (char) (KeyEvent.keyCodeFromString("") + 3186);
                    byte b3113 = (byte) 0;
                    byte b410 = (byte) (b3113 - 1);
                    Object[] objArr513 = new Object[1];
                    u(b3113, b410, (byte) (b410 + 3), objArr513);
                    objE10 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar3, mode3, cKeyCodeFromString3, -320442717, false, (String) objArr513[0], null);
                }
                ((Field) objE10).set(null, lValueOf11);
            }
            i14 = ((int[]) objArr10[1])[0];
            i15 = ((int[]) objArr10[0])[0];
            if (i15 == i14) {
                objArr11 = new Object[]{new int[]{i108}, new int[]{i109}, str25, new int[1]};
                int i1010 = ((int[]) objArr10[3])[0];
                int i1011 = ((int[]) objArr10[0])[0];
                int i1012 = ((int[]) objArr10[1])[0];
                String str214 = (String) objArr10[2];
                int iIdentityHashCode8 = System.identityHashCode(this);
                int i1110 = ~((-143852547) | iIdentityHashCode8);
                int i1111 = i1010 + 1348005516 + ((787032 | i1110) * (-476)) + (i1110 * 952) + ((~((~iIdentityHashCode8) | (-143852547))) * 476);
                int i1112 = (i1111 << 13) ^ i1111;
                int i1113 = i1112 ^ (i1112 >>> 17);
                ((int[]) objArr11[3])[0] = i1113 ^ (i1113 << 5);
                c11 = 0;
            } else {
                new ArrayList().add((String) objArr10[2]);
                int[] iArr6 = new int[i15];
                int i1114 = i15 - 1;
                iArr6[i1114] = 1;
                Toast.makeText((Context) null, iArr6[((i15 * i1114) % 2) - 1], 1).show();
                objArr11 = new Object[]{new int[]{i116}, new int[]{i117}, str26, new int[1]};
                int i1115 = ((int[]) objArr10[3])[0];
                int i1116 = ((int[]) objArr10[0])[0];
                int i1117 = ((int[]) objArr10[1])[0];
                String str215 = (String) objArr10[2];
                int iNextInt4 = new Random().nextInt(723621823);
                int i1118 = ~iNextInt4;
                int i1119 = i1115 + ((((~((-135921675) | i1118)) | (~(459275647 | iNextInt4))) * 988) - 849678528) + (((~(iNextInt4 | (-404359472))) | 268437797 | (~(i1118 | 459275647))) * 988);
                int i1210 = (i1119 << 13) ^ i1119;
                int i1211 = i1210 ^ (i1210 >>> 17);
                c11 = 0;
                ((int[]) objArr11[3])[0] = i1211 ^ (i1211 << 5);
            }
            str2 = f;
            int i1212 = ((int[]) objArr2[2])[c11];
            int i1213 = i1212 * i1212;
            int i1214 = -(267596279 * i1212);
            int i1215 = (i1213 & i1214) + (i1213 | i1214);
            int i1216 = -(i1212 * 1237867041);
            int i1217 = (i1215 ^ i1216) + ((i1216 & i1215) << 1);
            int i1218 = (i1217 & (-1443983216)) + ((-1443983216) | i1217);
            int i1219 = i1218 >> 17;
            int i1310 = ((((i1219 | (-65535)) << 1) - (i1219 ^ (-65535))) / 32768) + 1;
            int i1311 = (-(((i1218 ^ i1310) + ((i1310 & i1218) << 1)) ^ ((((i1218 >> 20) - 8191) / RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) + 1))) + 4;
            int i1312 = i1311 >> 17;
            int i1313 = ((((i1312 | (-65535)) << 1) - ((-65535) ^ i1312)) / 32768) + 1;
            int i1314 = 1230096 / ((i1311 & (-((i1313 & 1) + (i1313 | 1)))) * 1046);
            int i1315 = ((int[]) objArr4[3])[0];
            int i1316 = i1315 * i1315;
            int i1317 = -(1161236377 * i1315);
            int i1318 = (i1316 & i1317) + (i1316 | i1317);
            int i1319 = -(i1315 * 2121274487);
            int i1410 = ((i1318 | i1319) << 1) - (i1319 ^ i1318);
            int i1411 = ((i1410 | 477962304) << 1) - (477962304 ^ i1410);
            int i1412 = -(((i1411 - (~((((i1411 >> 26) + SignalFilter.MIN_RSSI) / 64) + 1))) - 1) ^ ((((i1411 >> 29) - 15) / 8) + 1));
            int i1413 = (i1412 & 6) + (i1412 | 6);
            int i1414 = i1413 >> 16;
            int i1415 = (((i1414 ^ (-131071)) + ((i1414 & (-131071)) << 1)) / 65536) + 1;
            int i1416 = i1314 + (1400700 / ((i1413 & (-((i1415 ^ 1) + ((i1415 & 1) << 1)))) * 350));
            int i1417 = ((int[]) objArr7[c5])[0];
            int i1418 = i1417 * i1417;
            int i1419 = -(39289178 * i1417);
            int i1510 = ((i1418 | i1419) << 1) - (i1418 ^ i1419);
            int i1511 = -(i1417 * 355416524);
            int i1512 = (((i1510 | i1511) << 1) - (i1511 ^ i1510)) - (-1378230889);
            int i1513 = i1512 >> 22;
            int i1514 = ((i1513 ^ (-2047)) + ((i1513 & (-2047)) << 1)) / 1024;
            int i1515 = ((i1514 | 1) << 1) - (i1514 ^ 1);
            int i1516 = (i1512 & i1515) + (i1515 | i1512);
            int i1517 = i1512 >> 15;
            int i1518 = -(i1516 ^ (((((-262143) ^ i1517) + ((i1517 & (-262143)) << 1)) / 131072) + 1));
            int i1519 = (i1518 ^ 3) + ((i1518 & 3) << 1);
            int i1610 = i1519 >> 26;
            int i1611 = (((i1610 & SignalFilter.MIN_RSSI) + (i1610 | SignalFilter.MIN_RSSI)) / 64) + 1;
            int i1612 = i1416 + (77604 / (((-((i1611 ^ 1) + ((i1611 & 1) << 1))) & i1519) * 29));
            int i1613 = ((int[]) objArr9[3])[0];
            int i1614 = i1613 * i1613;
            int i1615 = -(1879079533 * i1613);
            int i1616 = ((i1614 | i1615) << 1) - (i1614 ^ i1615);
            int i1617 = -(i1613 * 913963283);
            int i1618 = ((i1616 | i1617) << 1) - (i1617 ^ i1616);
            int i1619 = ((i1618 | 310841344) << 1) - (310841344 ^ i1618);
            int i1710 = i1619 >> 18;
            int i1711 = ((i1710 ^ (-32767)) + ((i1710 & (-32767)) << 1)) / 16384;
            int i1712 = (i1711 ^ 1) + ((i1711 & 1) << 1);
            int i1713 = (i1619 & i1712) + (i1712 | i1619);
            int i1714 = i1619 >> 16;
            int i1715 = ((i1714 ^ (-131071)) + ((i1714 & (-131071)) << 1)) / 65536;
            int i1716 = -((((i1715 | 1) << 1) - (i1715 ^ 1)) ^ i1713);
            int i1717 = ((i1716 | 2) << 1) - (i1716 ^ 2);
            int i1718 = i1717 >> 27;
            int i1719 = ((i1718 & (-63)) + (i1718 | (-63))) / 32;
            int i1810 = (i1719 ^ 1) + ((i1719 & 1) << 1);
            i16 = i1612 + (711000 / ((i1717 & (-((i1810 ^ 1) + ((i1810 & 1) << 1)))) * 1975));
            int i1811 = ((int[]) objArr11[3])[0];
            int i1812 = i1811 * i1811;
            int i1813 = -(1620051077 * i1811);
            int i1814 = ((i1812 | i1813) << 1) - (i1812 ^ i1813);
            int i1815 = -(i1811 * 1411454251);
            int i1816 = (i1814 & i1815) + (i1815 | i1814);
            int i1817 = (i1816 & 33355328) + (33355328 | i1816);
            int i1818 = i1817 >> 22;
            int i1819 = ((i1818 & (-2047)) + (i1818 | (-2047))) / 1024;
            int i195 = (i1817 - (~((i1819 ^ 1) + ((i1819 & 1) << 1)))) - 1;
            int i196 = ((i1817 >> 18) - 32767) / 16384;
            int i197 = -(i195 ^ (((i196 | 1) << 1) - (i196 ^ 1)));
            i17 = (i197 & 5) + (i197 | 5);
            int i198 = ((i17 >> 16) - 131071) / 65536;
            i18 = ((i198 | 1) << 1) - (i198 ^ 1);
            if (sharedPreferencesB.getInt(str2, i16 + ((-19110200) / (((-((i18 ^ 1) + ((i18 & 1) << 1))) & i17) * 1880))) > 0) {
                return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
            }
            bVarB = b(sharedPreferencesB);
            Log4KeysLogger log4KeysLogger6 = this.b;
            Object[] objArr514 = new Object[1];
            p(((byte) KeyEvent.getModifierMetaStateMask()) + 13, false, "\u001a\u0015ￆ\uffe7￪￬ￆ\u0016\u0007\r\u000b\u0019\ufff3\u000f\r\u0018\u0007\u001a\u000f\u0014\rￆ", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 22, 200 - TextUtils.getOffsetAfter("", 0), objArr514);
            log4KeysLogger6.warn(((String) objArr514[0]).intern());
            bArrC = c(sharedPreferencesB, bVarB);
            if (bArrC == null) {
                i21 = t + 45;
                l = i21 % 128;
                if (i21 % 2 != 0) {
                    Log4KeysLogger log4KeysLogger7 = this.b;
                    Object[] objArr515 = new Object[1];
                    q(new int[]{2030486125, -539547881, -804171821, 1212198663, -821673594, 828929725, 2038121251, -684803297, 1761156609, -1165306993, -1245348792, 1284247523, -531937887, -1916424848, 1185756563, 207008714, -67996930, -1136630938, 900960394, -84606601, 1220303778, 1320358630, 841633193, 362642333, 193394343, 919023053, 1185756563, 207008714, 1211672670, -1703590669, -209455304, 360061562}, 34 >> (KeyEvent.getMaxKeyCode() << 97), objArr515);
                    log4KeysLogger7.error(((String) objArr515[0]).intern());
                    return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
                }
                Log4KeysLogger log4KeysLogger8 = this.b;
                Object[] objArr516 = new Object[1];
                q(new int[]{2030486125, -539547881, -804171821, 1212198663, -821673594, 828929725, 2038121251, -684803297, 1761156609, -1165306993, -1245348792, 1284247523, -531937887, -1916424848, 1185756563, 207008714, -67996930, -1136630938, 900960394, -84606601, 1220303778, 1320358630, 841633193, 362642333, 193394343, 919023053, 1185756563, 207008714, 1211672670, -1703590669, -209455304, 360061562}, 63 - (KeyEvent.getMaxKeyCode() >> 16), objArr516);
                log4KeysLogger8.error(((String) objArr516[0]).intern());
                return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
            }
            bArrB = b(bArrC);
            if (Arrays.equals(new byte[0][], bArrB)) {
                i20 = l + 109;
                t = i20 % 128;
                if (i20 % 2 == 0) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                Log4KeysLogger log4KeysLogger9 = this.b;
                Object[] objArr517 = new Object[1];
                p(AndroidCharacter.getMirror('0') - 3, false, "\u000b\t\u0014\u0003\u0016\u0007ￂ\u0016\u0011ￂ\u0010\u0007\u0019ￂ\b\u000b\u000e\u0007\u0015\u001b\u0015\u0016\u0007\u000fￎￂ\r\u0007\u0007\u0012\u000b\u0010\tￂ\u0011\u000e\u0006ￂ\b\u0011\u0014\u000f\u0003\u0016\uffd0\uffef\u000b\t\u0014\u0003\u0016\u000b\u0011\u0010ￂ\b\u0003\u000b\u000e\u0007\u0006ￂ\u0016\u0011ￂ\u000f", 66 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 204 - TextUtils.getTrimmedLength(""), objArr517);
                log4KeysLogger9.error(((String) objArr517[0]).intern());
                return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
            }
            if (((Boolean) c(new Object[]{bArrB, sharedPreferencesB, bVarB}, (int) Thread.currentThread().getId(), Thread.activeCount(), (int) Thread.currentThread().getId(), -420223838, 420223838, Process.myUid())).booleanValue()) {
                Log4KeysLogger log4KeysLogger10 = this.b;
                Object[] objArr518 = new Object[1];
                q(new int[]{2030486125, -539547881, -804171821, 1212198663, -821673594, 828929725, 2038121251, -684803297, 1761156609, -1165306993, -1648759131, -1380040379, -1592243123, 1878285231, 1193176444, 692714665, 1621879707, -857013018, -1629144998, -139985890, 441282500, 1957106650, 23712235, -1496309651, -1350437516, 756059828, -1305384257, -1371783949, -432567262, -2077659082, 746901795, -2114102311}, 62 - (SystemClock.uptimeMillis() > r14 ? 1 : (SystemClock.uptimeMillis() == r14 ? 0 : -1)), objArr518);
                log4KeysLogger10.error(((String) objArr518[0]).intern());
                return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.a;
            }
            i19 = t + 17;
            l = i19 % 128;
            if (i19 % 2 != 0) {
                int i199 = 79 / 0;
            }
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
        c3 = '\b';
        Object[] objArr65 = new Object[1];
        q(new int[]{-589526085, 1921921946, 1198803297, -780765408, -1897036364, 558270145, 118213947, -1204516623, 1670067307, 1602343276, 91158331, 1636381632, 325062289, -472263424}, TextUtils.indexOf((CharSequence) "", '0') + 27, objArr65);
        Class<?> cls12 = Class.forName(((String) objArr65[0]).intern());
        Object[] objArr66 = new Object[1];
        q(new int[]{-135183252, 545958613, -1985070324, 1767263187, -946230415, 360195413, 1464084476, 1379902178, 112778697, -1315309278}, 18 - View.resolveSize(0, 0), objArr66);
        applicationContext = (Context) cls12.getMethod(((String) objArr66[0]).intern(), null).invoke(null, null);
        if (applicationContext == null) {
            obj = null;
        } else {
            if (applicationContext instanceof ContextWrapper) {
                int i200 = l + 1;
                t = i200 % 128;
                if (i200 % 2 == 0) {
                    ((ContextWrapper) applicationContext).getBaseContext();
                    throw null;
                }
                if (((ContextWrapper) applicationContext).getBaseContext() == null) {
                    applicationContext = null;
                    obj = null;
                }
            }
            obj = null;
            applicationContext = applicationContext.getApplicationContext();
        }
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
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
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
            p(2 - ImageFormat.getBitsPerPixel(0), true, "\u0000\u0002￡\u0001\u0002\t\u0006\ufffe\u0003ﾽ\n\u0002\u0011\u0010\u0016\u0010\u0002\t\u0006\u0003ﾽ\u0016\u0000\ufffe\u0004\u0002\tﾽ\u0004\u000b\u0006\u0011\r\u0016\u000f", 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), TextUtils.lastIndexOf("", '0') + 210, objArr);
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
                p(67 - TextUtils.getOffsetAfter("", 0), false, "\f\n\u0015\u0004\u0017\f\u0011\nￃ\u0017\u0012ￃ\t\f\u000f\b\u0016\u001c\u0016\u0017\b\u0010ￃ\t\u0012\u0015\u0010\u0004\u0017\uffd1ￃ\ufff0\f\n\u0015\u0004\u0017\b\u0007ￃ\u0017\u0012ￃ\u001e ￃ\u0013\u0004\n\b\u0016\uffd1ￃ\ufff6\f\u001d\bￃ\u0012\tￃ\u0007\t\u0016ￃ\u001e ￨\u0015\u0015\u0012\u0015ￃ\u001a\u000b\f\u000f\bￃ\u0010", 80 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 204 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr);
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
    */
    private final b b(SharedPreferences sharedPreferences) throws Throwable {
        int i2 = t + 97;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = new Object[1];
            q(new int[]{229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709}, 49 / (ViewConfiguration.getScrollFriction() > 2.0f ? 1 : (ViewConfiguration.getScrollFriction() == 2.0f ? 0 : -1)), objArr);
        } else {
            Object[] objArr2 = new Object[1];
            q(new int[]{229923702, 2122281038, -1142076921, 1214012546, -1699974115, 1241122709}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 10, objArr2);
        }
    }

    private static SharedPreferences b(Context context) {
        l = (t + 65) % 128;
        SharedPreferences sharedPreferences = context.getSharedPreferences(c, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        t = (l + 71) % 128;
        return sharedPreferences;
    }
}
