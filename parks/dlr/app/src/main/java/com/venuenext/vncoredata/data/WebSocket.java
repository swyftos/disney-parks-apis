package com.venuenext.vncoredata.data;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.http.Requests;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.URI;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.NameValuePair;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class WebSocket implements HybiParser.Client {
    private static final String TAG = "WebSocketClient";
    private static TrustManager[] sTrustManagers;
    private List<BasicNameValuePair> mExtraHeaders;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private Listener mListener;
    private HybiParser mParser;
    private final Object mSendLock;
    private Socket mSocket;
    private final Object mSocketLock;
    private Thread mThread;
    private URI mURI;

    public interface Listener {
        void onConnect();

        void onDisconnect(int i, String str);

        void onError(Exception exc);

        void onMessage(String str);

        void onMessage(byte[] bArr);

        void onSuccessfulDisconnect();

        void onUnseccessfullDisconnect(Exception exc);
    }

    public WebSocket(URI uri, Listener listener, List<BasicNameValuePair> list) {
        this.mSendLock = new Object();
        this.mSocketLock = new Object();
        this.mURI = uri;
        this.mListener = listener;
        this.mExtraHeaders = list;
        this.mParser = new HybiParser(this);
        HandlerThread handlerThread = new HandlerThread("websocket-thread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String createSecret() {
        byte[] bArr = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) (new SecureRandom().nextInt() * n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER);
        }
        return Base64.encodeToString(bArr, 0).trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String createSecretValidation(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update((str + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes());
            return Base64.encodeToString(messageDigest.digest(), 0).trim();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SSLSocketFactory getSSLSocketFactory() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, sTrustManagers, null);
        return sSLContext.getSocketFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Header parseHeader(String str) {
        return BasicLineParser.parseHeader(str, new BasicLineParser());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StatusLine parseStatusLine(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return BasicLineParser.parseStatusLine(str, new BasicLineParser());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String readLine(HybiParser.HappyDataInputStream happyDataInputStream) throws IOException {
        int i = happyDataInputStream.read();
        if (i == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder(Utils.Str.EMPTY_STRING);
        while (i != 10) {
            if (i != 13) {
                sb.append((char) i);
            }
            i = happyDataInputStream.read();
            if (i == -1) {
                return null;
            }
        }
        return sb.toString();
    }

    public static void setTrustManagers(TrustManager[] trustManagerArr) {
        sTrustManagers = trustManagerArr;
    }

    public void connect() {
        Thread thread = this.mThread;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(new Runnable() { // from class: com.venuenext.vncoredata.data.WebSocket.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String strCreateSecret = WebSocket.this.createSecret();
                        boolean zEquals = WebSocket.this.mURI.getScheme().equals("wss");
                        String str = Constants.HTTPS_SCHEME;
                        boolean z = zEquals || WebSocket.this.mURI.getScheme().equals(Constants.HTTPS_SCHEME);
                        int i = z ? n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER : 80;
                        int port = WebSocket.this.mURI.getPort() != -1 ? WebSocket.this.mURI.getPort() : i;
                        String str2 = port != i ? ":" + port : Utils.Str.EMPTY_STRING;
                        String path = TextUtils.isEmpty(WebSocket.this.mURI.getPath()) ? Constants.SEPARATOR : WebSocket.this.mURI.getPath();
                        if (!TextUtils.isEmpty(WebSocket.this.mURI.getQuery())) {
                            path = path + "?" + WebSocket.this.mURI.getQuery();
                        }
                        if (!z) {
                            str = Constants.HTTP_SCHEME;
                        }
                        String str3 = String.format("%s://%s:%d%s", str, WebSocket.this.mURI.getHost(), Integer.valueOf(port), WebSocket.this.mURI.getPath());
                        String authorizationHeader = User.getInstance().getAppAuthProvider().getAuthorizationHeader(HybridContentServer.WebRequestMethodType.GET, str3, null, null);
                        SocketFactory sSLSocketFactory = z ? WebSocket.this.getSSLSocketFactory() : SocketFactory.getDefault();
                        WebSocket webSocket = WebSocket.this;
                        webSocket.mSocket = sSLSocketFactory.createSocket(webSocket.mURI.getHost(), port);
                        PrintWriter printWriter = new PrintWriter(WebSocket.this.mSocket.getOutputStream());
                        printWriter.print("GET " + path + " HTTP/1.1\r\n");
                        printWriter.print("User-Agent: " + Requests.getInstance().getAgent() + "\r\n");
                        printWriter.print("VNSession-Id: " + Requests.getInstance().getSessionId() + "\r\n");
                        printWriter.print("Upgrade: websocket\r\n");
                        printWriter.print("Connection: Upgrade\r\n");
                        printWriter.print("Host: " + WebSocket.this.mURI.getHost() + str2 + "\r\n");
                        StringBuilder sb = new StringBuilder();
                        sb.append("Origin: ");
                        sb.append(str3);
                        sb.append("\r\n");
                        printWriter.print(sb.toString());
                        printWriter.print("Pragma: no-cache\r\n");
                        printWriter.print("Cache-Control: no-cache\r\n");
                        printWriter.print("Sec-WebSocket-Key: " + strCreateSecret + "\r\n");
                        printWriter.print("Sec-WebSocket-Version: 13\r\n");
                        printWriter.print("Authorization: " + authorizationHeader + "\r\n");
                        if (WebSocket.this.mExtraHeaders != null) {
                            for (NameValuePair nameValuePair : WebSocket.this.mExtraHeaders) {
                                printWriter.print(String.format("%s: %s\r\n", nameValuePair.getName(), nameValuePair.getValue()));
                            }
                        }
                        printWriter.print("\r\n");
                        printWriter.flush();
                        HybiParser.HappyDataInputStream happyDataInputStream = new HybiParser.HappyDataInputStream(WebSocket.this.mSocket.getInputStream());
                        WebSocket webSocket2 = WebSocket.this;
                        StatusLine statusLine = webSocket2.parseStatusLine(webSocket2.readLine(happyDataInputStream));
                        if (statusLine == null) {
                            throw new HttpException("Received no reply from server.");
                        }
                        if (statusLine.getStatusCode() != 101) {
                            throw new HttpResponseException(statusLine.getStatusCode(), statusLine.getReasonPhrase());
                        }
                        boolean z2 = false;
                        while (true) {
                            String line = WebSocket.this.readLine(happyDataInputStream);
                            if (TextUtils.isEmpty(line)) {
                                if (!z2) {
                                    throw new HttpException("No Sec-WebSocket-Accept header.");
                                }
                                WebSocket.this.onConnect();
                                WebSocket.this.mParser.start(happyDataInputStream);
                                break;
                            }
                            Header header = WebSocket.this.parseHeader(line);
                            if (header.getName().equals("Sec-WebSocket-Accept")) {
                                if (!WebSocket.this.createSecretValidation(strCreateSecret).equals(header.getValue().trim())) {
                                    throw new HttpException("Bad Sec-WebSocket-Accept header value.");
                                }
                                z2 = true;
                            }
                        }
                        WebSocket.this.mThread = null;
                    } catch (EOFException e) {
                        VenueNextLog.d(this, "WebSocket EOF!" + e);
                    } catch (SSLException e2) {
                        VenueNextLog.e(this, "Websocket SSL error!", e2);
                        WebSocket.this.onDisconnect(0, "SSL");
                    } catch (Exception e3) {
                        VenueNextLog.e(WebSocket.TAG, e3);
                        WebSocket.this.onError(e3);
                    }
                }
            }, "websocket-connect-thread");
            this.mThread = thread2;
            thread2.start();
        }
    }

    public void disconnect() {
        this.mHandler.post(new Runnable() { // from class: com.venuenext.vncoredata.data.WebSocket.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (WebSocket.this.mSocketLock) {
                        try {
                            if (WebSocket.this.mSocket == null) {
                                VenueNextLog.i(WebSocket.TAG, "Socket disconnected");
                            } else {
                                if (!WebSocket.this.mSocket.isClosed()) {
                                    WebSocket.this.mSocket.close();
                                }
                                WebSocket.this.mSocket = null;
                                WebSocket.this.onSuccessfullDisconnect();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    VenueNextLog.e(WebSocket.TAG, "Error while disconnecting", (Exception) e);
                    WebSocket.this.onUnsuccessfullDisconnect(e);
                }
            }
        });
    }

    public Listener getListener() {
        return this.mListener;
    }

    public void onConnect() {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onConnect();
        }
    }

    @Override // com.venuenext.vncoredata.data.HybiParser.Client
    public void onDisconnect(int i, String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onDisconnect(i, str);
        }
    }

    public void onError(Exception exc) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onError(exc);
        }
    }

    @Override // com.venuenext.vncoredata.data.HybiParser.Client
    public void onMessage(String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMessage(str);
        }
    }

    @Override // com.venuenext.vncoredata.data.HybiParser.Client
    public void onPong(String str) {
    }

    public void onSuccessfullDisconnect() {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onSuccessfulDisconnect();
        }
    }

    public void onUnsuccessfullDisconnect(Exception exc) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onUnseccessfullDisconnect(exc);
        }
    }

    public void send(String str) {
        sendFrame(this.mParser.frame(str));
    }

    @Override // com.venuenext.vncoredata.data.HybiParser.Client
    public void sendFrame(final byte[] bArr) {
        this.mHandler.post(new Runnable() { // from class: com.venuenext.vncoredata.data.WebSocket.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (WebSocket.this.mSendLock) {
                        try {
                            if (WebSocket.this.mSocket == null) {
                                throw new IllegalStateException("Socket not connected");
                            }
                            OutputStream outputStream = WebSocket.this.mSocket.getOutputStream();
                            outputStream.write(bArr);
                            outputStream.flush();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    WebSocket.this.onError(e);
                } catch (IllegalStateException e2) {
                    WebSocket.this.onError(e2);
                }
            }
        });
    }

    public void send(byte[] bArr) {
        sendFrame(this.mParser.frame(bArr));
    }

    @Override // com.venuenext.vncoredata.data.HybiParser.Client
    public void onMessage(byte[] bArr) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMessage(bArr);
        }
    }

    public WebSocket(Handler handler, Socket socket) {
        this.mSendLock = new Object();
        this.mSocketLock = new Object();
        this.mHandler = handler;
        this.mSocket = socket;
    }
}
