package com.appdynamics.eumagent.runtime.p000private;

import com.appdynamics.eumagent.runtime.HttpRequestTracker;
import com.appdynamics.eumagent.runtime.Instrumentation;
import com.appdynamics.eumagent.runtime.NetworkRequestCallback;
import com.appdynamics.eumagent.runtime.ServerCorrelationHeaders;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ay {
    private final am a;
    private final NetworkRequestCallback b;

    public ay(am amVar, NetworkRequestCallback networkRequestCallback) {
        this.a = amVar;
        this.b = networkRequestCallback;
    }

    private HttpRequestTracker a(URL url, HttpRequest httpRequest) {
        if (url == null) {
            ADLog.logVerbose("Created DummyHttpRequestTracker since url is null");
            return new ax();
        }
        ba baVar = new ba(this.a, url, this.b);
        baVar.withInstrumentationSource("AppDynamics.HttpClient");
        ADLog.log(1, "Created HttpRequestTracker for [%s]", url);
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntity entity = ((HttpEntityEnclosingRequest) httpRequest).getEntity();
            if (entity == null) {
                baVar.withRequestContentLength(0L);
            } else {
                long contentLength = entity.getContentLength();
                Long lValueOf = contentLength >= 0 ? Long.valueOf(contentLength) : null;
                if (lValueOf != null) {
                    baVar.withRequestContentLength(lValueOf);
                }
            }
        }
        if (Instrumentation.initializationStarted) {
            for (Map.Entry<String, List<String>> entry : ServerCorrelationHeaders.generate().entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    httpRequest.addHeader(entry.getKey(), it.next());
                }
            }
        }
        return baVar;
    }

    private static URL a(HttpUriRequest httpUriRequest) {
        try {
            URI uri = httpUriRequest.getURI();
            if (uri == null) {
                ADLog.logAppError("HttpUriRequest has null url, not tracking");
                return null;
            }
            return uri.toURL();
        } catch (MalformedURLException e) {
            if (ADLog.isInfoLoggingEnabled()) {
                ADLog.logAppError("Error constructing URL from URI (" + httpUriRequest.getURI() + ")", e);
            }
            return null;
        }
    }

    private static void a(HttpRequestTracker httpRequestTracker, HttpResponse httpResponse) {
        StatusLine statusLine = httpResponse.getStatusLine();
        int statusCode = statusLine.getStatusCode();
        if (statusCode >= 400) {
            httpRequestTracker.withStatusLine(statusLine.getReasonPhrase());
        }
        httpRequestTracker.withResponseCode(statusCode);
        Header[] allHeaders = httpResponse.getAllHeaders();
        if (allHeaders != null) {
            HashMap map = new HashMap();
            for (Header header : allHeaders) {
                map.put(header.getName(), Collections.singletonList(header.getValue()));
            }
            httpRequestTracker.withResponseHeaderFields(map);
        }
        HttpEntity entity = httpResponse.getEntity();
        if (entity == null) {
            httpRequestTracker.withResponseContentLength(0L);
        } else {
            long contentLength = entity.getContentLength();
            Long lValueOf = contentLength >= 0 ? Long.valueOf(contentLength) : null;
            if (lValueOf != null) {
                httpRequestTracker.withResponseContentLength(lValueOf);
            }
        }
        httpRequestTracker.reportDone();
    }

    static class a implements ResponseHandler {
        HttpResponse a;
        private final ResponseHandler b;

        a(ResponseHandler responseHandler) {
            this.b = responseHandler;
        }

        @Override // org.apache.http.client.ResponseHandler
        public final Object handleResponse(HttpResponse httpResponse) {
            this.a = httpResponse;
            return this.b.handleResponse(httpResponse);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:13:0x0018 A[Catch: MalformedURLException -> 0x0010, URISyntaxException -> 0x0013, TRY_LEAVE, TryCatch #0 {MalformedURLException -> 0x0010, blocks: (B:4:0x0005, B:6:0x000b, B:13:0x0018, B:21:0x0035, B:23:0x003b, B:24:0x0045), top: B:36:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0023 A[Catch: URISyntaxException -> 0x0013, MalformedURLException -> 0x0031, TRY_LEAVE, TryCatch #1 {MalformedURLException -> 0x0031, blocks: (B:14:0x001d, B:16:0x0023, B:27:0x004d), top: B:37:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045 A[Catch: MalformedURLException -> 0x0010, URISyntaxException -> 0x0013, TRY_LEAVE, TryCatch #0 {MalformedURLException -> 0x0010, blocks: (B:4:0x0005, B:6:0x000b, B:13:0x0018, B:21:0x0035, B:23:0x003b, B:24:0x0045), top: B:36:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[Catch: URISyntaxException -> 0x0013, MalformedURLException -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #1 {MalformedURLException -> 0x0031, blocks: (B:14:0x001d, B:16:0x0023, B:27:0x004d), top: B:37:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    private static URL a(HttpHost httpHost, HttpRequest httpRequest) {
        URI uri;
        String uri2;
        if (httpRequest == null) {
            uri2 = null;
            if (uri2 != null) {
                uri = new URI(uri2);
                if (!uri.isAbsolute()) {
                    uri = new URI(httpHost.toURI()).resolve(uri);
                }
            } else if (httpHost == null) {
                ADLog.logAppError("No URI found");
                uri = null;
            } else {
                ADLog.logAppError("No URI found");
                uri = null;
            }
            if (uri != null) {
                return uri.toURL();
            }
            return null;
        }
        try {
            try {
                RequestLine requestLine = httpRequest.getRequestLine();
                if (requestLine != null) {
                    uri2 = requestLine.getUri();
                } else {
                    uri2 = null;
                }
                if (uri2 != null) {
                    uri = new URI(uri2);
                    try {
                        if (!uri.isAbsolute()) {
                            uri = new URI(httpHost.toURI()).resolve(uri);
                        }
                    } catch (MalformedURLException e) {
                        e = e;
                    }
                } else if (httpHost == null && httpHost.toURI() != null) {
                    uri = new URI(httpHost.toURI());
                } else {
                    ADLog.logAppError("No URI found");
                    uri = null;
                }
                if (uri != null) {
                    return uri.toURL();
                }
                return null;
            } catch (MalformedURLException e2) {
                e = e2;
                uri = null;
            }
        } catch (URISyntaxException e3) {
            if (!ADLog.isInfoLoggingEnabled()) {
                return null;
            }
            ADLog.logAppError("Error constructing URL from host (" + httpHost + ") and request (" + httpRequest + ")", e3);
            return null;
        }
        if (!ADLog.isInfoLoggingEnabled()) {
            return null;
        }
        ADLog.logAppError("Error constructing URL from URI (" + uri + ")", e);
        return null;
    }

    public final HttpResponse a(HttpClient httpClient, HttpUriRequest httpUriRequest) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpUriRequest), httpUriRequest);
        try {
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            a(httpRequestTrackerA, httpResponseExecute);
            return httpResponseExecute;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final HttpResponse a(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpUriRequest), httpUriRequest);
        try {
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            a(httpRequestTrackerA, httpResponseExecute);
            return httpResponseExecute;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final HttpResponse a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpHost, httpRequest), httpRequest);
        try {
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            a(httpRequestTrackerA, httpResponseExecute);
            return httpResponseExecute;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final HttpResponse a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpHost, httpRequest), httpRequest);
        try {
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            a(httpRequestTrackerA, httpResponseExecute);
            return httpResponseExecute;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final Object a(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpUriRequest), httpUriRequest);
        a aVar = new a(responseHandler);
        try {
            httpClient.execute(httpUriRequest, aVar);
            a(httpRequestTrackerA, aVar.a);
            return aVar.a;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final Object a(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, HttpContext httpContext) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpUriRequest), httpUriRequest);
        a aVar = new a(responseHandler);
        try {
            httpClient.execute(httpUriRequest, aVar, httpContext);
            a(httpRequestTrackerA, aVar.a);
            return aVar.a;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final Object a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpHost, httpRequest), httpRequest);
        a aVar = new a(responseHandler);
        try {
            httpClient.execute(httpHost, httpRequest, aVar);
            a(httpRequestTrackerA, aVar.a);
            return aVar.a;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }

    public final Object a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, HttpContext httpContext) throws co {
        HttpRequestTracker httpRequestTrackerA = a(a(httpHost, httpRequest), httpRequest);
        a aVar = new a(responseHandler);
        try {
            httpClient.execute(httpHost, httpRequest, aVar, httpContext);
            a(httpRequestTrackerA, aVar.a);
            return aVar.a;
        } catch (Throwable th) {
            httpRequestTrackerA.withThrowable(th).reportDone();
            throw new co(th);
        }
    }
}
