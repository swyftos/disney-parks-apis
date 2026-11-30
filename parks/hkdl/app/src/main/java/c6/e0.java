package c6;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e0 extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f10881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final DatagramPacket f10882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f10883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f10884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MulticastSocket f10885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InetAddress f10886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10888m;

    public static final class a extends h {
        public a(Throwable th, int i6) {
            super(th, i6);
        }
    }

    public e0() {
        this(2000);
    }

    public int b() {
        DatagramSocket datagramSocket = this.f10884i;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    @Override // c6.g
    public void close() {
        this.f10883h = null;
        MulticastSocket multicastSocket = this.f10885j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) com.google.common.base.p.s(this.f10886k));
            } catch (IOException unused) {
            }
            this.f10885j = null;
        }
        DatagramSocket datagramSocket = this.f10884i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f10884i = null;
        }
        this.f10886k = null;
        this.f10888m = 0;
        if (this.f10887l) {
            this.f10887l = false;
            r();
        }
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f10883h;
    }

    @Override // c6.g
    public long open(k kVar) throws a {
        Uri uri = kVar.f10896a;
        this.f10883h = uri;
        String str = (String) com.google.common.base.p.s(uri.getHost());
        int port = this.f10883h.getPort();
        s(kVar);
        try {
            this.f10886k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f10886k, port);
            if (this.f10886k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f10885j = multicastSocket;
                multicastSocket.joinGroup(this.f10886k);
                this.f10884i = this.f10885j;
            } else {
                this.f10884i = new DatagramSocket(inetSocketAddress);
            }
            this.f10884i.setSoTimeout(this.f10880e);
            this.f10887l = true;
            t(kVar);
            return -1L;
        } catch (IOException e7) {
            throw new a(e7, 2001);
        } catch (SecurityException e8) {
            throw new a(e8, 2006);
        }
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        if (this.f10888m == 0) {
            try {
                ((DatagramSocket) com.google.common.base.p.s(this.f10884i)).receive(this.f10882g);
                int length = this.f10882g.getLength();
                this.f10888m = length;
                q(length);
            } catch (SocketTimeoutException e7) {
                throw new a(e7, 2002);
            } catch (IOException e8) {
                throw new a(e8, 2001);
            }
        }
        int length2 = this.f10882g.getLength();
        int i8 = this.f10888m;
        int iMin = Math.min(i8, i7);
        System.arraycopy(this.f10881f, length2 - i8, bArr, i6, iMin);
        this.f10888m -= iMin;
        return iMin;
    }

    public e0(int i6) {
        this(i6, 8000);
    }

    public e0(int i6, int i7) {
        super(true);
        this.f10880e = i7;
        byte[] bArr = new byte[i6];
        this.f10881f = bArr;
        this.f10882g = new DatagramPacket(bArr, 0, i6);
    }
}
