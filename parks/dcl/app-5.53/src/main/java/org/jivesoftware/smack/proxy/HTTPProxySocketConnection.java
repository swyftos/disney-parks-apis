package org.jivesoftware.smack.proxy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.util.stringencoder.Base64;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
class HTTPProxySocketConnection implements ProxySocketConnection {
    private static final Pattern RESPONSE_PATTERN = Pattern.compile("HTTP/\\S+\\s(\\d+)\\s(.*)\\s*");
    private final ProxyInfo proxy;

    HTTPProxySocketConnection(ProxyInfo proxyInfo) {
        this.proxy = proxyInfo;
    }

    @Override // org.jivesoftware.smack.proxy.ProxySocketConnection
    public void connect(Socket socket, String str, int i, int i2) throws IOException {
        String string;
        String proxyAddress = this.proxy.getProxyAddress();
        socket.connect(new InetSocketAddress(proxyAddress, this.proxy.getProxyPort()));
        String str2 = "CONNECT " + str + ":" + i;
        String proxyUsername = this.proxy.getProxyUsername();
        if (proxyUsername == null) {
            string = HttpUrl.FRAGMENT_ENCODE_SET;
        } else {
            String proxyPassword = this.proxy.getProxyPassword();
            StringBuilder sb = new StringBuilder();
            sb.append("\r\nProxy-Authorization: Basic ");
            sb.append(Base64.encode(proxyUsername + ":" + proxyPassword));
            string = sb.toString();
        }
        socket.getOutputStream().write((str2 + " HTTP/1.1\r\nHost: " + str + ":" + i + string + "\r\n\r\n").getBytes("UTF-8"));
        InputStream inputStream = socket.getInputStream();
        StringBuilder sb2 = new StringBuilder(100);
        int i3 = 0;
        do {
            int i4 = inputStream.read();
            if (i4 == -1) {
                throw new ProxyException(ProxyInfo.ProxyType.HTTP);
            }
            char c = (char) i4;
            sb2.append(c);
            if (sb2.length() > 1024) {
                throw new ProxyException(ProxyInfo.ProxyType.HTTP, "Received header of >1024 characters from " + proxyAddress + ", cancelling connection");
            }
            i3 = (((i3 == 0 || i3 == 2) && c == '\r') || ((i3 == 1 || i3 == 3) && c == '\n')) ? i3 + 1 : 0;
        } while (i3 != 4);
        if (i3 != 4) {
            throw new ProxyException(ProxyInfo.ProxyType.HTTP, "Never received blank line from " + proxyAddress + ", cancelling connection");
        }
        String line = new BufferedReader(new StringReader(sb2.toString())).readLine();
        if (line == null) {
            throw new ProxyException(ProxyInfo.ProxyType.HTTP, "Empty proxy response from " + proxyAddress + ", cancelling");
        }
        Matcher matcher = RESPONSE_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new ProxyException(ProxyInfo.ProxyType.HTTP, "Unexpected proxy response from " + proxyAddress + ": " + line);
        }
        int i5 = Integer.parseInt(matcher.group(1));
        if (i5 == 200) {
            return;
        }
        throw new ProxyException(ProxyInfo.ProxyType.HTTP, "Error code in proxy response: " + i5);
    }
}
