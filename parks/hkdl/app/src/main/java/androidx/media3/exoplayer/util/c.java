package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.m;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.base.p;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    private static final Object a = new Object();
    private static final Object b = new Object();
    private static boolean c = false;
    private static long d = 0;
    private static String e = "time.android.com";
    private static int f = 1000;
    private static long g = -9223372036854775807L;
    private static long h = -9223372036854775807L;

    public interface b {
        void a(IOException iOException);

        void b();
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.util.c$c, reason: collision with other inner class name */
    private static final class C0025c implements m.b<m.e> {
        private final b a;

        public C0025c(b bVar) {
            this.a = bVar;
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        public m.c i(m.e eVar, long j, long j2, IOException iOException, int i) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(iOException);
            }
            return m.f;
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        public void r(m.e eVar, long j, long j2, boolean z) {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        public void v(m.e eVar, long j, long j2) {
            if (this.a != null) {
                if (c.m()) {
                    this.a.b();
                } else {
                    this.a.a(new IOException(new ConcurrentModificationException()));
                }
            }
        }
    }

    private static final class d implements m.e {
        private d() {
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void a() throws IOException {
            synchronized (c.a) {
                synchronized (c.b) {
                    if (c.c) {
                        return;
                    }
                    long jN = c.n();
                    synchronized (c.b) {
                        long unused = c.h = SystemClock.elapsedRealtime();
                        long unused2 = c.d = jN;
                        boolean unused3 = c.c = true;
                    }
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void c() {
        }
    }

    private static void h(byte b2, byte b3, int i, long j) throws IOException {
        if (b2 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b3 != 4 && b3 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b3));
        }
        if (i != 0 && i <= 15) {
            if (j == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i);
        }
    }

    public static long i() {
        long j;
        synchronized (b) {
            try {
                j = c ? d : -9223372036854775807L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j;
    }

    public static String j() {
        String str;
        synchronized (b) {
            str = e;
        }
        return str;
    }

    public static int k() {
        int i;
        synchronized (b) {
            i = f;
        }
        return i;
    }

    public static void l(m mVar, b bVar) {
        if (m()) {
            if (bVar != null) {
                bVar.b();
            }
        } else {
            if (mVar == null) {
                mVar = new m("SntpClient");
            }
            mVar.n(new d(), new C0025c(bVar), 1);
        }
    }

    public static boolean m() {
        boolean z;
        synchronized (b) {
            try {
                if (h != -9223372036854775807L && g != -9223372036854775807L) {
                    c = c && SystemClock.elapsedRealtime() - h < g;
                }
                z = c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long n() throws IOException {
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(k());
            InetAddress[] allByName = InetAddress.getAllByName(j());
            int length = allByName.length;
            SocketTimeoutException socketTimeoutException = null;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i], 123);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                q(bArr, 40, jCurrentTimeMillis);
                datagramSocket.send(datagramPacket);
                try {
                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                    byte b2 = bArr[0];
                    int i3 = bArr[1] & 255;
                    long jP = p(bArr, 24);
                    long jP2 = p(bArr, 32);
                    long jP3 = p(bArr, 40);
                    h((byte) ((b2 >> 6) & 3), (byte) (b2 & 7), i3, jP3);
                    long j2 = (j + (((jP2 - jP) + (jP3 - j)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j2;
                } catch (SocketTimeoutException e2) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e2;
                    } else {
                        socketTimeoutException.addSuppressed(e2);
                    }
                    int i4 = i2 + 1;
                    if (i2 >= 10) {
                        throw ((SocketTimeoutException) p.s(socketTimeoutException));
                    }
                    i++;
                    i2 = i4;
                }
            }
            throw ((SocketTimeoutException) p.s(socketTimeoutException));
        } catch (Throwable th2) {
            try {
                datagramSocket.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    private static long o(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & BmTrackAnimation.TRACK_MOVE_FORWARD) == 128) {
            i2 = (i2 & 127) + BmTrackAnimation.TRACK_MOVE_FORWARD;
        }
        if ((i3 & BmTrackAnimation.TRACK_MOVE_FORWARD) == 128) {
            i3 = (i3 & 127) + BmTrackAnimation.TRACK_MOVE_FORWARD;
        }
        if ((i4 & BmTrackAnimation.TRACK_MOVE_FORWARD) == 128) {
            i4 = (i4 & 127) + BmTrackAnimation.TRACK_MOVE_FORWARD;
        }
        if ((i5 & BmTrackAnimation.TRACK_MOVE_FORWARD) == 128) {
            i5 = (i5 & 127) + BmTrackAnimation.TRACK_MOVE_FORWARD;
        }
        return (((long) i2) << 24) + (((long) i3) << 16) + (((long) i4) << 8) + ((long) i5);
    }

    private static long p(byte[] bArr, int i) {
        long jO = o(bArr, i);
        long jO2 = o(bArr, i + 4);
        if (jO == 0 && jO2 == 0) {
            return 0L;
        }
        return ((jO - 2208988800L) * 1000) + ((jO2 * 1000) / 4294967296L);
    }

    private static void q(byte[] bArr, int i, long j) {
        if (j == 0) {
            Arrays.fill(bArr, i, i + 8, (byte) 0);
            return;
        }
        long j2 = j / 1000;
        long j3 = j - (j2 * 1000);
        long j4 = j2 + 2208988800L;
        bArr[i] = (byte) (j4 >> 24);
        bArr[i + 1] = (byte) (j4 >> 16);
        bArr[i + 2] = (byte) (j4 >> 8);
        bArr[i + 3] = (byte) j4;
        long j5 = (j3 * 4294967296L) / 1000;
        bArr[i + 4] = (byte) (j5 >> 24);
        bArr[i + 5] = (byte) (j5 >> 16);
        bArr[i + 6] = (byte) (j5 >> 8);
        bArr[i + 7] = (byte) (Math.random() * 255.0d);
    }
}
