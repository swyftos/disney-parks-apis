package androidx.media3.datasource;

import N0.C0574a;
import P0.a;
import P0.g;
import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class UdpDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f9956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f9957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f9958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f9959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f9960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f9961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9963m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i5) {
            super(th, i5);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws UdpDataSourceException {
        if (i6 == 0) {
            return 0;
        }
        if (this.f9963m == 0) {
            try {
                ((DatagramSocket) C0574a.e(this.f9959i)).receive(this.f9957g);
                int length = this.f9957g.getLength();
                this.f9963m = length;
                p(length);
            } catch (SocketTimeoutException e5) {
                throw new UdpDataSourceException(e5, 2002);
            } catch (IOException e6) {
                throw new UdpDataSourceException(e6, 2001);
            }
        }
        int length2 = this.f9957g.getLength();
        int i7 = this.f9963m;
        int iMin = Math.min(i7, i6);
        System.arraycopy(this.f9956f, length2 - i7, bArr, i5, iMin);
        this.f9963m -= iMin;
        return iMin;
    }

    @Override // P0.d
    public void close() {
        this.f9958h = null;
        MulticastSocket multicastSocket = this.f9960j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) C0574a.e(this.f9961k));
            } catch (IOException unused) {
            }
            this.f9960j = null;
        }
        DatagramSocket datagramSocket = this.f9959i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f9959i = null;
        }
        this.f9961k = null;
        this.f9963m = 0;
        if (this.f9962l) {
            this.f9962l = false;
            q();
        }
    }

    @Override // P0.d
    public Uri getUri() {
        return this.f9958h;
    }

    @Override // P0.d
    public long h(g gVar) throws UdpDataSourceException {
        Uri uri = gVar.f3635a;
        this.f9958h = uri;
        String str = (String) C0574a.e(uri.getHost());
        int port = this.f9958h.getPort();
        r(gVar);
        try {
            this.f9961k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f9961k, port);
            if (this.f9961k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f9960j = multicastSocket;
                multicastSocket.joinGroup(this.f9961k);
                this.f9959i = this.f9960j;
            } else {
                this.f9959i = new DatagramSocket(inetSocketAddress);
            }
            this.f9959i.setSoTimeout(this.f9955e);
            this.f9962l = true;
            s(gVar);
            return -1L;
        } catch (IOException e5) {
            throw new UdpDataSourceException(e5, 2001);
        } catch (SecurityException e6) {
            throw new UdpDataSourceException(e6, 2006);
        }
    }

    public UdpDataSource(int i5) {
        this(i5, 8000);
    }

    public UdpDataSource(int i5, int i6) {
        super(true);
        this.f9955e = i6;
        byte[] bArr = new byte[i5];
        this.f9956f = bArr;
        this.f9957g = new DatagramPacket(bArr, 0, i5);
    }
}
