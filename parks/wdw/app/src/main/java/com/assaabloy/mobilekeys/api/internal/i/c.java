package com.assaabloy.mobilekeys.api.internal.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.SeosResource;
import com.assaabloy.mobilekeys.api.SeosResourceException;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class c implements SeosResource {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int[] e;
    private static int g;
    private static int i;

    @NotNull
    private final Uri a;

    @NotNull
    private final Socket b;

    @NotNull
    private final byte[] c;

    @NotNull
    private final NetworkParameters d;

    private static String $$c(short s, byte b, byte b2) {
        int i2 = b2 * 2;
        int i3 = b + 66;
        int i4 = 4 - (s * 2);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i2 + 1];
        int i5 = -1;
        if (bArr == null) {
            i4++;
            i3 += -i2;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i2) {
                return new String(bArr2, 0);
            }
            byte b3 = bArr[i4];
            i4++;
            i3 += -b3;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        e = new int[]{-1242746467, -41955650, -2117804719, 1677505299, 43230981, -1395666889, 1611031277, -1530352223, 188441385, -55086059, 2100367801, -1483158740, 1006532932, 1567037632, -842123114, 1203033281, -1388014633, 2076616733};
    }

    public /* synthetic */ c(NetworkParameters networkParameters, Uri uri) {
        this(networkParameters, uri, (byte) 0);
    }

    private static void f(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        char c;
        n nVar = new n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = e;
        Class cls = Integer.TYPE;
        char c2 = '0';
        int i5 = 16;
        int i10 = 0;
        if (iArr2 != null) {
            $10 = ($11 + 7) % 128;
            int length = iArr2.length;
            i3 = 451735595;
            int[] iArr3 = new int[length];
            int i11 = 0;
            c = 1;
            while (i11 < length) {
                try {
                    int i12 = i4;
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        int scrollBarSize = 2217 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int maxKeyCode = 20 - (KeyEvent.getMaxKeyCode() >> 16);
                        char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i10) + 1);
                        byte b = (byte) i10;
                        byte b2 = (byte) (b + 2);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, maxKeyCode, cIndexOf, -1131886286, false, $$c(b, b2, (byte) (b2 - 2)), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = i12;
                    i5 = i5;
                    c2 = '0';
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
        } else {
            i3 = 451735595;
            c = 1;
        }
        int i13 = i4;
        int i14 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = e;
        if (iArr5 != null) {
            $10 = ($11 + 95) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i15 = 0;
            while (i15 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i15])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 2);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 2218, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1131886286, false, $$c(b3, b4, (byte) (b4 - 2)), new Class[]{cls});
                }
                iArr6[i15] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i15++;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        $10 = ($11 + 107) % 128;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i17 = iArr[i16];
            char c3 = (char) (i17 >> 16);
            cArr3[0] = c3;
            char c4 = (char) i17;
            cArr3[c] = c4;
            char c5 = (char) (iArr[i16 + 1] >> 16);
            cArr3[i13] = c5;
            char c10 = (char) iArr[i16 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i18 = 0;
            while (i18 < i14) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i13] = nVar;
                objArr4[c] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - Color.green(0), 18 - (Process.myTid() >> 22), (char) (ViewConfiguration.getTouchSlop() >> 8), -1545368315, false, $$c(b5, b10, b10), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                i14 = 16;
            }
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            i14 = 16;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[c] = (char) i23;
            cArr3[i13] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[c];
            cArr2[(i24 * 2) + 2] = cArr3[i13];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            int i25 = i13;
            Object[] objArr5 = new Object[i25];
            objArr5[c] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b11 = (byte) 0;
                byte b12 = (byte) (b11 + 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 18 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), -898472669, false, $$c(b11, b12, (byte) (b12 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i13 = i25;
        }
    }

    static void init$0() {
        $$a = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
        $$b = 228;
    }

    @Override // com.assaabloy.mobilekeys.api.SeosResource, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        int i2 = i + 7;
        g = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                this.b.close();
                throw null;
            }
            this.b.close();
            i = (g + 19) % 128;
        } catch (IOException e2) {
            Object[] objArr = new Object[1];
            f(new int[]{-1300185460, 897848723, -1137603759, -1813179044, -1903119730, 520885266, 620652977, -1123804225, 209741148, 50862915, 736896834, 1870514037}, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 21, objArr);
            throw new SeosResourceException(((String) objArr[0]).intern(), e2);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.SeosResource
    public final void open() throws Exception {
        try {
            Socket socket = this.b;
            StringBuilder sb = new StringBuilder();
            String host = this.a.getHost();
            Intrinsics.checkNotNull(host);
            sb.append(host);
            sb.append(this.a.getPath());
            socket.connect(new InetSocketAddress(sb.toString(), this.a.getPort()), this.d.connectionTimeout());
            int i2 = g + 11;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Exception e2) {
            if (!(e2 instanceof IOException) && !(e2 instanceof SocketTimeoutException)) {
                throw e2;
            }
            Object[] objArr = new Object[1];
            f(new int[]{-1300185460, 897848723, -1137603759, -1813179044, -206812293, 254870721, 1035048326, 1943906094, -902557480, -253863948, -739996332, 1136797028}, (KeyEvent.getMaxKeyCode() >> 16) + 21, objArr);
            throw new SeosResourceException(((String) objArr[0]).intern(), e2);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.SeosResource
    @Nullable
    public final ApduCommand read() throws Exception {
        int i2 = g + 111;
        i = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                this.b.getInputStream().read(this.c);
                throw null;
            }
            int i3 = this.b.getInputStream().read(this.c);
            if (i3 != -1) {
                return ApduCommand.parse(ArraysKt.copyOfRange(this.c, 0, i3));
            }
            int i4 = i + 13;
            g = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 18 / 0;
            }
            return null;
        } catch (Exception e2) {
            if (!(e2 instanceof IOException) && !(e2 instanceof SocketTimeoutException)) {
                throw e2;
            }
            Object[] objArr = new Object[1];
            f(new int[]{-1300185460, 897848723, -1137603759, -1813179044, 1840915423, 1863734814, 662951837, -1551754686, -698316291, -714916602, 209741148, 50862915, 736896834, 1870514037}, 26 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr);
            throw new SeosResourceException(((String) objArr[0]).intern(), e2);
        }
    }

    @Override // com.assaabloy.mobilekeys.api.SeosResource
    public final void write(@NotNull ApduResult apduResult) throws Throwable {
        int i2 = g + 95;
        i = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(apduResult, ResidentOffersDataFactory.EMPTY_STRING);
                this.b.getOutputStream().write(apduResult.toBytes());
            } else {
                Intrinsics.checkNotNullParameter(apduResult, ResidentOffersDataFactory.EMPTY_STRING);
                this.b.getOutputStream().write(apduResult.toBytes());
                int i3 = 31 / 0;
            }
        } catch (IOException e2) {
            Object[] objArr = new Object[1];
            f(new int[]{-1300185460, 897848723, -1137603759, -1813179044, 2127022445, 1150225177, -2099410318, 1334529837, 455352322, 882381166, -902557480, -253863948, -739996332, 1136797028}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 24, objArr);
            throw new SeosResourceException(((String) objArr[0]).intern(), e2);
        }
    }

    private c(@NotNull NetworkParameters networkParameters, @NotNull Uri uri, byte b) throws SocketException {
        Intrinsics.checkNotNullParameter(networkParameters, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(uri, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = networkParameters;
        this.a = uri;
        Socket socket = new Socket();
        socket.setSoTimeout(networkParameters.packetTimeout());
        this.b = socket;
        this.c = new byte[1048576];
    }
}
