package com.disney.wdpro.media_player_lib.cache.http;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.media_player_lib.cache.file.DiskUsage;
import com.disney.wdpro.media_player_lib.cache.file.FileNameGenerator;
import com.disney.wdpro.media_player_lib.cache.file.Md5FileNameGenerator;
import com.disney.wdpro.media_player_lib.cache.file.TotalSizeLruDiskUsage;
import com.disney.wdpro.media_player_lib.cache.headers.EmptyHeadersInjector;
import com.disney.wdpro.media_player_lib.cache.headers.HeaderInjector;
import com.disney.wdpro.media_player_lib.cache.https.HttpsTrustManager;
import com.disney.wdpro.media_player_lib.cache.https.SecureHttpsServer;
import com.disney.wdpro.media_player_lib.cache.sourcestorage.SourceInfoStorage;
import com.disney.wdpro.media_player_lib.cache.sourcestorage.SourceInfoStorageFactory;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLServerSocketFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HttpProxyCacheServer {
    private final Object clientsLock;
    private final Map<String, HttpProxyCacheServerClients> clientsMap;
    private final Config config;
    private final ServerSocket serverSocket;
    private final ExecutorService socketProcessor;
    private final Thread waitConnectionThread;

    public static final class Builder {
        private File cacheRoot;
        private DiskUsage diskUsage = new TotalSizeLruDiskUsage(536870912);
        private FileNameGenerator fileNameGenerator = new Md5FileNameGenerator();
        private HeaderInjector headerInjector = new EmptyHeadersInjector();
        private SourceInfoStorage sourceInfoStorage;

        public Builder(Context context) {
            this.sourceInfoStorage = SourceInfoStorageFactory.newSourceInfoStorage(context);
            this.cacheRoot = StorageUtils.getIndividualCacheDirectory(context);
        }

        private Config buildConfig() {
            return new Config(this.cacheRoot, this.fileNameGenerator, this.diskUsage, this.sourceInfoStorage, this.headerInjector);
        }

        public HttpProxyCacheServer build(Context context) {
            return new HttpProxyCacheServer(buildConfig(), context);
        }

        public Builder cacheDirectory(File file) {
            this.cacheRoot = (File) Preconditions.checkNotNull(file);
            return this;
        }

        public Builder maxCacheSize(long j) {
            this.diskUsage = new TotalSizeLruDiskUsage(j);
            return this;
        }
    }

    private final class SocketProcessorRunnable implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final Socket socket;

        public SocketProcessorRunnable(Socket socket) {
            this.socket = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HttpProxyCacheServer.this.processSocket(this.socket);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private final class WaitRequestsRunnable implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final CountDownLatch startSignal;

        public WaitRequestsRunnable(CountDownLatch countDownLatch) {
            this.startSignal = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.startSignal.countDown();
            HttpProxyCacheServer.this.waitForRequest();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private HttpProxyCacheServer(Config config, Context context) {
        this.clientsLock = new Object();
        this.socketProcessor = Executors.newFixedThreadPool(8);
        this.clientsMap = new ConcurrentHashMap();
        SSLServerSocketFactory sSLServerSocketFactoryCreateSSLServerSocketFactory = SecureHttpsServer.createSSLServerSocketFactory(context);
        this.config = (Config) Preconditions.checkNotNull(config);
        try {
            this.serverSocket = sSLServerSocketFactoryCreateSSLServerSocketFactory.createServerSocket(0);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new WaitRequestsRunnable(countDownLatch));
            this.waitConnectionThread = thread;
            thread.start();
            countDownLatch.await();
            HttpsTrustManager.allowAllSSL();
        } catch (IOException | AssertionError | InterruptedException e) {
            this.socketProcessor.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    private void closeSocket(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket", e));
        }
    }

    private void closeSocketInput(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
            Logger.debug("Releasing input stream… Socket is closed by client.");
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket input stream", e));
        }
    }

    private void closeSocketOutput(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException unused) {
            Logger.warn("Failed to close socket on proxy side: {}. It seems client have already closed connection.");
        }
    }

    private HttpProxyCacheServerClients getClients(String str) {
        HttpProxyCacheServerClients httpProxyCacheServerClients;
        synchronized (this.clientsLock) {
            try {
                httpProxyCacheServerClients = this.clientsMap.get(str);
                if (httpProxyCacheServerClients == null) {
                    httpProxyCacheServerClients = new HttpProxyCacheServerClients(str, this.config);
                    this.clientsMap.put(str, httpProxyCacheServerClients);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return httpProxyCacheServerClients;
    }

    private int getClientsCount() {
        int clientsCount;
        synchronized (this.clientsLock) {
            try {
                Iterator<HttpProxyCacheServerClients> it = this.clientsMap.values().iterator();
                clientsCount = 0;
                while (it.hasNext()) {
                    clientsCount += it.next().getClientsCount();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return clientsCount;
    }

    private void onError(Throwable th) {
        Logger.error("HttpProxyCacheServer error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processSocket(Socket socket) {
        StringBuilder sb;
        try {
            try {
                try {
                    GetRequest getRequest = GetRequest.read(socket.getInputStream());
                    Logger.debug("Request to cache proxy:" + getRequest);
                    getClients(ProxyCacheUtils.decode(getRequest.uri)).processRequest(getRequest, socket);
                    releaseSocket(socket);
                    Logger.debug("Opened connections: " + getClientsCount());
                } catch (ProxyCacheException | IOException e) {
                    onError(new ProxyCacheException("Error processing request", e));
                    releaseSocket(socket);
                    sb = new StringBuilder();
                    sb.append("Opened connections: ");
                    sb.append(getClientsCount());
                    Logger.debug(sb.toString());
                }
            } catch (SocketException unused) {
                Logger.debug("Closing socket… Socket is closed by client.");
                releaseSocket(socket);
                sb = new StringBuilder();
                sb.append("Opened connections: ");
                sb.append(getClientsCount());
                Logger.debug(sb.toString());
            }
        } catch (Throwable th) {
            releaseSocket(socket);
            Logger.debug("Opened connections: " + getClientsCount());
            throw th;
        }
    }

    private void releaseSocket(Socket socket) {
        closeSocketInput(socket);
        closeSocketOutput(socket);
        closeSocket(socket);
    }

    private void touchFileSafely(File file) {
        try {
            this.config.diskUsage.touch(file);
        } catch (IOException unused) {
            Logger.error("Error touching file " + file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitForRequest() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket socketAccept = this.serverSocket.accept();
                Logger.debug("Accept new socket " + socketAccept);
                this.socketProcessor.submit(new SocketProcessorRunnable(socketAccept));
            } catch (IOException e) {
                onError(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    public File getCacheFile(String str) {
        Config config = this.config;
        return new File(config.cacheRoot, config.fileNameGenerator.generate(str));
    }

    public File getCacheRoot() {
        return this.config.cacheRoot;
    }

    public String getProxyUrl(String str) {
        return getProxyUrl(str, true);
    }

    public String getProxyUrl(String str, boolean z) {
        if (!z || !getCacheFile(str).exists()) {
            return ProxyCacheUtils.encode(str);
        }
        File cacheFile = getCacheFile(str);
        touchFileSafely(cacheFile);
        return Uri.fromFile(cacheFile).toString();
    }

    public File getTempCacheFile(String str) {
        return new File(this.config.cacheRoot, this.config.fileNameGenerator.generate(str) + ".download");
    }
}
