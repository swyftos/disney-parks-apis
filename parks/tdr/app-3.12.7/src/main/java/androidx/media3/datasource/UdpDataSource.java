package androidx.media3.datasource;

import M0.C1466a;
import O0.a;
import O0.g;
import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class UdpDataSource extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f19307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f19308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f19309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f19310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f19311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f19312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f19313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f19314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19315m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws UdpDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f19315m == 0) {
            try {
                ((DatagramSocket) C1466a.e(this.f19311i)).receive(this.f19309g);
                int length = this.f19309g.getLength();
                this.f19315m = length;
                p(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSourceException(e10, 2002);
            } catch (IOException e11) {
                throw new UdpDataSourceException(e11, 2001);
            }
        }
        int length2 = this.f19309g.getLength();
        int i12 = this.f19315m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f19308f, length2 - i12, bArr, i10, iMin);
        this.f19315m -= iMin;
        return iMin;
    }

    @Override // O0.d
    public void close() {
        this.f19310h = null;
        MulticastSocket multicastSocket = this.f19312j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) C1466a.e(this.f19313k));
            } catch (IOException unused) {
            }
            this.f19312j = null;
        }
        DatagramSocket datagramSocket = this.f19311i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f19311i = null;
        }
        this.f19313k = null;
        this.f19315m = 0;
        if (this.f19314l) {
            this.f19314l = false;
            q();
        }
    }

    @Override // O0.d
    public Uri getUri() {
        return this.f19310h;
    }

    @Override // O0.d
    public long i(g gVar) throws UdpDataSourceException {
        Uri uri = gVar.f9376a;
        this.f19310h = uri;
        String str = (String) C1466a.e(uri.getHost());
        int port = this.f19310h.getPort();
        r(gVar);
        try {
            this.f19313k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f19313k, port);
            if (this.f19313k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f19312j = multicastSocket;
                multicastSocket.joinGroup(this.f19313k);
                this.f19311i = this.f19312j;
            } else {
                this.f19311i = new DatagramSocket(inetSocketAddress);
            }
            this.f19311i.setSoTimeout(this.f19307e);
            this.f19314l = true;
            s(gVar);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSourceException(e10, 2001);
        } catch (SecurityException e11) {
            throw new UdpDataSourceException(e11, 2006);
        }
    }

    public UdpDataSource(int i10) {
        this(i10, 8000);
    }

    public UdpDataSource(int i10, int i11) {
        super(true);
        this.f19307e = i11;
        byte[] bArr = new byte[i10];
        this.f19308f = bArr;
        this.f19309g = new DatagramPacket(bArr, 0, i10);
    }
}
