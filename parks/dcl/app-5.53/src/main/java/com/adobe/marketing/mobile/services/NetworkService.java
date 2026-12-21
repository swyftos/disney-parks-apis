package com.adobe.marketing.mobile.services;

import android.net.ConnectivityManager;
import com.adobe.marketing.mobile.internal.util.NetworkUtils;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class NetworkService implements Networking {
    private static final String REQUEST_HEADER_KEY_LANGUAGE = "Accept-Language";
    private static final String REQUEST_HEADER_KEY_USER_AGENT = "User-Agent";
    private static final int SEC_TO_MS_MULTIPLIER = 1000;
    private static final String TAG = "NetworkService";
    private static final int THREAD_POOL_CORE_SIZE = 0;
    private static final int THREAD_POOL_KEEP_ALIVE_TIME = 60;
    private static final int THREAD_POOL_MAXIMUM_SIZE = 32;
    private final ExecutorService executorService;

    NetworkService() {
        this.executorService = new ThreadPoolExecutor(0, THREAD_POOL_MAXIMUM_SIZE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
    }

    NetworkService(ExecutorService executorService) {
        this.executorService = executorService;
    }

    @Override // com.adobe.marketing.mobile.services.Networking
    public void connectAsync(final NetworkRequest networkRequest, final NetworkCallback networkCallback) {
        String message;
        ConnectivityManager connectivityManager = ServiceProvider.getInstance().getAppContextService().getConnectivityManager();
        if (connectivityManager == null) {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "ConnectivityManager instance is null. Unable to the check the network condition.", new Object[0]);
        } else if (!NetworkUtils.isInternetAvailable(connectivityManager)) {
            Log.trace(ServiceConstants.LOG_TAG, TAG, "The Android device is offline.", new Object[0]);
            networkCallback.call(null);
            return;
        }
        try {
            this.executorService.submit(new Runnable() { // from class: com.adobe.marketing.mobile.services.NetworkService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NetworkService.m387$r8$lambda$QDKVkSvVdZg57S8ZkK2K014NFk(this.f$0, networkRequest, networkCallback);
                }
            });
        } catch (Exception e) {
            String str = TAG;
            String url = networkRequest.getUrl();
            if (e.getLocalizedMessage() != null) {
                message = e.getLocalizedMessage();
            } else {
                message = e.getMessage();
            }
            Log.warning(ServiceConstants.LOG_TAG, str, String.format("Failed to send request for (%s) [%s]", url, message), new Object[0]);
            if (networkCallback != null) {
                networkCallback.call(null);
            }
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-QDKVkSvVdZg57S8ZkK2K014NFk, reason: not valid java name */
    public static /* synthetic */ void m387$r8$lambda$QDKVkSvVdZg57S8ZkK2K014NFk(NetworkService networkService, NetworkRequest networkRequest, NetworkCallback networkCallback) {
        HttpConnecting httpConnectingDoConnection = networkService.doConnection(networkRequest);
        if (networkCallback != null) {
            networkCallback.call(httpConnectingDoConnection);
        } else if (httpConnectingDoConnection != null) {
            httpConnectingDoConnection.close();
        }
    }

    private HttpConnecting doConnection(NetworkRequest networkRequest) {
        String message;
        HttpConnecting httpConnectingConnect = null;
        if (networkRequest.getUrl() == null || !networkRequest.getUrl().contains("https")) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Invalid URL (%s), only HTTPS protocol is supported", networkRequest.getUrl()), new Object[0]);
            return null;
        }
        Map<String, String> defaultHeaders = getDefaultHeaders();
        if (networkRequest.getHeaders() != null) {
            defaultHeaders.putAll(networkRequest.getHeaders());
        }
        try {
            URL url = new URL(networkRequest.getUrl());
            String protocol = url.getProtocol();
            if (protocol == null || !"https".equalsIgnoreCase(protocol)) {
                return null;
            }
            try {
                HttpConnectionHandler httpConnectionHandler = new HttpConnectionHandler(url);
                if (!httpConnectionHandler.setCommand(networkRequest.getMethod())) {
                    return null;
                }
                httpConnectionHandler.setRequestProperty(defaultHeaders);
                httpConnectionHandler.setConnectTimeout(networkRequest.getConnectTimeout() * 1000);
                httpConnectionHandler.setReadTimeout(networkRequest.getReadTimeout() * 1000);
                httpConnectingConnect = httpConnectionHandler.connect(networkRequest.getBody());
                return httpConnectingConnect;
            } catch (IOException | SecurityException e) {
                String str = TAG;
                String url2 = networkRequest.getUrl();
                if (e.getLocalizedMessage() != null) {
                    message = e.getLocalizedMessage();
                } else {
                    message = e.getMessage();
                }
                Log.warning(ServiceConstants.LOG_TAG, str, String.format("Could not create a connection to URL (%s) [%s]", url2, message), new Object[0]);
                return null;
            }
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not connect, invalid URL (%s) [%s]!!", networkRequest.getUrl(), e), new Object[0]);
            return httpConnectingConnect;
        } catch (MalformedURLException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not connect, invalid URL (%s) [%s]!!", networkRequest.getUrl(), e2), new Object[0]);
            return httpConnectingConnect;
        }
    }

    private Map<String, String> getDefaultHeaders() {
        HashMap map = new HashMap();
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService != null) {
            String defaultUserAgent = deviceInfoService.getDefaultUserAgent();
            if (!isNullOrEmpty(defaultUserAgent)) {
                map.put(REQUEST_HEADER_KEY_USER_AGENT, defaultUserAgent);
            }
            String localeString = deviceInfoService.getLocaleString();
            if (!isNullOrEmpty(localeString)) {
                map.put("Accept-Language", localeString);
            }
        }
        return map;
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
