package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ggddgg extends SSLSocketFactory {

    /* JADX INFO: renamed from: b04340434д0434дд, reason: contains not printable characters */
    public static int f1229b043404340434 = 7;

    /* JADX INFO: renamed from: b0434д04340434дд, reason: contains not printable characters */
    public static int f1230b043404340434 = 2;

    /* JADX INFO: renamed from: b0434дд0434дд, reason: contains not printable characters */
    private static final String f1231b04340434;

    /* JADX INFO: renamed from: bд043404340434дд, reason: contains not printable characters */
    public static int f1232b043404340434 = 0;

    /* JADX INFO: renamed from: bдд04340434дд, reason: contains not printable characters */
    public static int f1233b04340434 = 1;

    /* JADX INFO: renamed from: bд0434д0434дд, reason: contains not printable characters */
    private SSLSocketFactory f1234b04340434;

    static {
        if (((m1320b044B044B044B() + f1233b04340434) * m1320b044B044B044B()) % f1230b043404340434 != m1319b044B044B044B()) {
            int i = f1229b043404340434;
            if ((i * (f1233b04340434 + i)) % f1230b043404340434 != 0) {
                f1229b043404340434 = m1320b044B044B044B();
                f1232b043404340434 = 36;
            }
            f1229b043404340434 = 30;
            f1232b043404340434 = m1320b044B044B044B();
        }
        f1231b04340434 = kkmkkk.m1514b041D041D041D(ggddgg.class);
    }

    public ggddgg() throws Exception {
        Class cls = Character.TYPE;
        try {
            try {
                SSLContext sSLContext = SSLContext.getInstance((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("D֭֮\u0015\u001a\u001b,ֳִ\u001b !2ֹ", (char) 128, (char) 223, (char) 3), String.class, cls, cls, cls).invoke(null, "6/7", (char) 128, (char) 223, (char) 3));
                sSLContext.init(null, null, null);
                this.f1234b04340434 = sSLContext.getSocketFactory();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (GeneralSecurityException unused) {
            try {
                kkmkkk.mkmkkk.e(f1231b04340434, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("xբգINO`ըթOTUfծ", 'a', (char) 179, (char) 3), String.class, cls, cls, cls).invoke(null, "i\u0011\f\u000e\u007f\t<\u0006\u007f\u0013@\u0010\u0012Cxqy", 'a', (char) 179, (char) 3));
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: b044B044Bыы044Bы044B, reason: contains not printable characters */
    public static int m1316b044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: b044Bы044Bы044Bы044B, reason: contains not printable characters */
    public static int m1317b044B044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bы044B044Bы044Bы044B, reason: contains not printable characters */
    private Socket m1318b044B044B044B044B(Socket socket) throws Exception {
        Class cls = Character.TYPE;
        if (((m1320b044B044B044B() + m1317b044B044B044B044B()) * m1320b044B044B044B()) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = 59;
            f1232b043404340434 = 43;
        }
        if (socket == null || !(socket instanceof SSLSocket)) {
            return socket;
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) socket;
            int i = f1229b043404340434;
            if ((i * (f1233b04340434 + i)) % m1316b044B044B044B044B() != 0) {
                f1229b043404340434 = m1320b044B044B044B();
                f1232b043404340434 = 3;
            }
            try {
                sSLSocket.setEnabledProtocols(new String[]{(String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("XǇ$'&5ǂǁǀ\u001d \u001f.ƻ", (char) 215, (char) 3), String.class, cls, cls).invoke(null, "\u007fv|\u001fXTW", 'T', (char) 2)});
                return socket;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (IllegalArgumentException unused) {
            try {
                kkmkkk.mkmkkk.w(f1231b04340434, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u000eϸY\\[jϳϲϱRUTcϬ", 'T', (char) 2), String.class, cls, cls).invoke(null, "JAGi#\u001f!\u001b\u000eA8>`\u001a\u0016\u0019\u0006FVH\u0002OOS}PQKJHJK;9", (char) 215, (char) 3));
                return socket;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: bы044Bыы044Bы044B, reason: contains not printable characters */
    public static int m1319b044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: bыы044Bы044Bы044B, reason: contains not printable characters */
    public static int m1320b044B044B044B() {
        return 32;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f1234b04340434;
        int i2 = f1229b043404340434;
        if (((f1233b04340434 + i2) * i2) % m1316b044B044B044B044B() != f1232b043404340434) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = m1320b044B044B044B();
        }
        if (((m1320b044B044B044B() + f1233b04340434) * m1320b044B044B044B()) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = 47;
        }
        return m1318b044B044B044B044B(sSLSocketFactory.createSocket(str, i));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        return m1318b044B044B044B044B(this.f1234b04340434.createSocket(str, i, inetAddress, i2));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        int i2 = f1229b043404340434;
        if (((f1233b04340434 + i2) * i2) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = m1320b044B044B044B();
        }
        SSLSocketFactory sSLSocketFactory = this.f1234b04340434;
        if (((f1229b043404340434 + m1317b044B044B044B044B()) * f1229b043404340434) % f1230b043404340434 != m1319b044B044B044B()) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = m1320b044B044B044B();
        }
        return m1318b044B044B044B044B(sSLSocketFactory.createSocket(inetAddress, i));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        Socket socketCreateSocket = this.f1234b04340434.createSocket(inetAddress, i, inetAddress2, i2);
        int i3 = f1229b043404340434;
        if (((f1233b04340434 + i3) * i3) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = 88;
        }
        return m1318b044B044B044B044B(socketCreateSocket);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.f1234b04340434;
        int i2 = f1229b043404340434;
        if ((i2 * (m1317b044B044B044B044B() + i2)) % f1230b043404340434 != 0) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = m1320b044B044B044B();
        }
        return m1318b044B044B044B044B(sSLSocketFactory.createSocket(socket, str, i, z));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        if (((m1320b044B044B044B() + f1233b04340434) * m1320b044B044B044B()) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = 20;
            f1232b043404340434 = m1320b044B044B044B();
        }
        SSLSocketFactory sSLSocketFactory = this.f1234b04340434;
        int i = f1229b043404340434;
        if (((f1233b04340434 + i) * i) % f1230b043404340434 != m1319b044B044B044B()) {
            f1229b043404340434 = m1320b044B044B044B();
            f1233b04340434 = m1320b044B044B044B();
        }
        return sSLSocketFactory.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        SSLSocketFactory sSLSocketFactory = this.f1234b04340434;
        int i = f1229b043404340434;
        if (((f1233b04340434 + i) * i) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = 6;
        }
        String[] supportedCipherSuites = sSLSocketFactory.getSupportedCipherSuites();
        int i2 = f1229b043404340434;
        if (((f1233b04340434 + i2) * i2) % f1230b043404340434 != f1232b043404340434) {
            f1229b043404340434 = m1320b044B044B044B();
            f1232b043404340434 = 41;
        }
        return supportedCipherSuites;
    }
}
