package org.jivesoftware.smack.proxy;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jivesoftware.smack.util.OutputStreamUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Socks5ProxySocketConnection implements ProxySocketConnection {
    private final ProxyInfo proxy;

    Socks5ProxySocketConnection(ProxyInfo proxyInfo) {
        this.proxy = proxyInfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x007f, code lost:
    
        if (r9[1] == 0) goto L12;
     */
    @Override // org.jivesoftware.smack.proxy.ProxySocketConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void connect(Socket socket, String str, int i, int i2) throws IOException {
        String proxyAddress = this.proxy.getProxyAddress();
        int proxyPort = this.proxy.getProxyPort();
        String proxyUsername = this.proxy.getProxyUsername();
        String proxyPassword = this.proxy.getProxyPassword();
        socket.connect(new InetSocketAddress(proxyAddress, proxyPort), i2);
        DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
        OutputStream outputStream = socket.getOutputStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(5);
        byteArrayOutputStream.write(2);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(2);
        OutputStreamUtil.writeResetAndFlush(byteArrayOutputStream, outputStream);
        byte[] bArr = new byte[2];
        dataInputStream.readFully(bArr);
        int i3 = bArr[1] & 255;
        if (i3 != 0) {
            if (i3 == 2 && proxyUsername != null && proxyPassword != null) {
                byteArrayOutputStream.write(1);
                Charset charset = StandardCharsets.UTF_8;
                byte[] bytes = proxyUsername.getBytes(charset);
                OutputStreamUtil.writeByteSafe(byteArrayOutputStream, bytes.length, "Username to long");
                byteArrayOutputStream.write(bytes);
                byte[] bytes2 = proxyPassword.getBytes(charset);
                OutputStreamUtil.writeByteSafe(byteArrayOutputStream, bytes2.length, "Password to long");
                byteArrayOutputStream.write(bytes2);
                OutputStreamUtil.writeResetAndFlush(byteArrayOutputStream, outputStream);
                byte[] bArr2 = new byte[2];
                dataInputStream.readFully(bArr2);
            }
            throw new ProxyException(ProxyInfo.ProxyType.SOCKS5, "fail in SOCKS5 proxy");
        }
        byteArrayOutputStream.write(5);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(0);
        byte[] bytes3 = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes3.length;
        byteArrayOutputStream.write(3);
        OutputStreamUtil.writeByteSafe(byteArrayOutputStream, length, "Hostname too long");
        byteArrayOutputStream.write(bytes3);
        byteArrayOutputStream.write(i >>> 8);
        byteArrayOutputStream.write(i & 255);
        OutputStreamUtil.writeResetAndFlush(byteArrayOutputStream, outputStream);
        int i4 = 4;
        byte[] bArr3 = new byte[4];
        dataInputStream.readFully(bArr3);
        if (bArr3[1] != 0) {
            throw new ProxyException(ProxyInfo.ProxyType.SOCKS5, "server returns " + ((int) bArr3[1]));
        }
        int i5 = bArr3[3] & 255;
        if (i5 != 1) {
            if (i5 == 3) {
                i4 = dataInputStream.readByte() & 255;
            } else {
                if (i5 != 4) {
                    throw new IOException("Unknown ATYP value: " + i5);
                }
                i4 = 16;
            }
        }
        dataInputStream.readFully(new byte[i4 + 2]);
    }
}
