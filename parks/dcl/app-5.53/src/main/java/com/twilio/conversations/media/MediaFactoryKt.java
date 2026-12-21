package com.twilio.conversations.media;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.conversations.MediaCategory;
import com.twilio.conversations.MediaUploadListenerBuilder;
import com.twilio.twilsock.util.ProxyInfo;
import com.twilio.twilsock.util.SslContextKt;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.android.Android;
import io.ktor.client.engine.android.AndroidEngineConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation;
import io.ktor.http.ContentType;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.pool.ObjectPool;
import io.ktor.utils.io.streams.InputKt;
import java.io.InputStream;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: mediaFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aH\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001aI\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\u0019\b\u0002\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0080\bø\u0001\u0000\u001a,\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0014\u0010\u001d\u001a\u00020\u0018*\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"createMediaClient", "Lcom/twilio/conversations/media/MediaClient;", "serviceUrl", "", "mediaSetUrl", "productId", "token", "certificates", "maxActiveUploads", "", "httpConnectionTimeout", "useProxy", "", "createMediaUploadItem", "Lcom/twilio/conversations/media/MediaUploadItem;", "inputStream", "Ljava/io/InputStream;", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE, "Lcom/twilio/conversations/MediaCategory;", "filename", "listenerBuilder", "Lkotlin/Function1;", "Lcom/twilio/conversations/MediaUploadListenerBuilder;", "", "Lkotlin/ExtensionFunctionType;", "createHttpClient", "Lio/ktor/client/HttpClient;", "useCertificates", "setupProxy", "Lio/ktor/client/engine/android/AndroidEngineConfig;", "convo-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MediaFactoryKt {
    public static final MediaClient createMediaClient(String str, String str2, String str3, String str4, String str5, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "serviceUrl");
        Intrinsics.checkNotNullParameter(str2, "mediaSetUrl");
        Intrinsics.checkNotNullParameter(str3, "productId");
        Intrinsics.checkNotNullParameter(str4, "token");
        Intrinsics.checkNotNullParameter(str5, "certificates");
        return new MediaClient(new MediaTransportImpl(str4, str, str2, str3, createHttpClient$default(i2, str5, false, z, 4, null)), i, 0L, 4, null);
    }

    public static /* synthetic */ MediaUploadItem createMediaUploadItem$default(InputStream inputStream, String str, MediaCategory mediaCategory, String str2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            function1 = new Function1<MediaUploadListenerBuilder, Unit>() { // from class: com.twilio.conversations.media.MediaFactoryKt.createMediaUploadItem.1
                public final void invoke(MediaUploadListenerBuilder mediaUploadListenerBuilder) {
                    Intrinsics.checkNotNullParameter(mediaUploadListenerBuilder, "<this>");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((MediaUploadListenerBuilder) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(mediaCategory, AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str3, "filename");
        Intrinsics.checkNotNullParameter(function1, "listenerBuilder");
        Input inputAsInput$default = InputKt.asInput$default(inputStream, (ObjectPool) null, 1, (Object) null);
        MediaUploadListenerBuilder mediaUploadListenerBuilder = new MediaUploadListenerBuilder();
        function1.invoke(mediaUploadListenerBuilder);
        return new MediaUploadItem(inputAsInput$default, str, mediaCategory, str3, mediaUploadListenerBuilder.build());
    }

    public static final MediaUploadItem createMediaUploadItem(InputStream inputStream, String str, MediaCategory mediaCategory, String str2, Function1<? super MediaUploadListenerBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(mediaCategory, AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "filename");
        Intrinsics.checkNotNullParameter(function1, "listenerBuilder");
        Input inputAsInput$default = InputKt.asInput$default(inputStream, (ObjectPool) null, 1, (Object) null);
        MediaUploadListenerBuilder mediaUploadListenerBuilder = new MediaUploadListenerBuilder();
        function1.invoke(mediaUploadListenerBuilder);
        return new MediaUploadItem(inputAsInput$default, str, mediaCategory, str2, mediaUploadListenerBuilder.build());
    }

    public static /* synthetic */ HttpClient createHttpClient$default(int i, String str, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return createHttpClient(i, str, z, z2);
    }

    public static final HttpClient createHttpClient(final int i, final String str, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(str, "certificates");
        return HttpClientKt.HttpClient(Android.INSTANCE, new Function1() { // from class: com.twilio.conversations.media.MediaFactoryKt$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return MediaFactoryKt.createHttpClient$lambda$4(i, z, z2, str, (HttpClientConfig) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHttpClient$lambda$4(final int i, final boolean z, final boolean z2, final String str, HttpClientConfig httpClientConfig) {
        Intrinsics.checkNotNullParameter(str, "$certificates");
        Intrinsics.checkNotNullParameter(httpClientConfig, "$this$HttpClient");
        httpClientConfig.setExpectSuccess(true);
        httpClientConfig.engine(new Function1() { // from class: com.twilio.conversations.media.MediaFactoryKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MediaFactoryKt.createHttpClient$lambda$4$lambda$1(i, z, z2, str, (AndroidEngineConfig) obj);
            }
        });
        httpClientConfig.install(ContentNegotiation.Plugin, new Function1() { // from class: com.twilio.conversations.media.MediaFactoryKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return MediaFactoryKt.createHttpClient$lambda$4$lambda$3((ContentNegotiation.Config) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHttpClient$lambda$4$lambda$1(int i, boolean z, boolean z2, final String str, AndroidEngineConfig androidEngineConfig) {
        Intrinsics.checkNotNullParameter(str, "$certificates");
        Intrinsics.checkNotNullParameter(androidEngineConfig, "$this$engine");
        androidEngineConfig.setConnectTimeout(i);
        androidEngineConfig.setSocketTimeout(i);
        if (z) {
            androidEngineConfig.setSslManager(new Function1() { // from class: com.twilio.conversations.media.MediaFactoryKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return MediaFactoryKt.createHttpClient$lambda$4$lambda$1$lambda$0(str, (HttpsURLConnection) obj);
                }
            });
        }
        setupProxy(androidEngineConfig, z2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHttpClient$lambda$4$lambda$1$lambda$0(String str, HttpsURLConnection httpsURLConnection) {
        Intrinsics.checkNotNullParameter(str, "$certificates");
        Intrinsics.checkNotNullParameter(httpsURLConnection, "it");
        httpsURLConnection.setSSLSocketFactory(SslContextKt.SslContext(InternalUtilsKt.splitCertificates(str)).getSocketFactory());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHttpClient$lambda$4$lambda$3(ContentNegotiation.Config config) {
        Intrinsics.checkNotNullParameter(config, "$this$install");
        JsonSupportKt.json$default(config, JsonKt.Json$default((Json) null, new Function1() { // from class: com.twilio.conversations.media.MediaFactoryKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MediaFactoryKt.createHttpClient$lambda$4$lambda$3$lambda$2((JsonBuilder) obj);
            }
        }, 1, (Object) null), (ContentType) null, 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHttpClient$lambda$4$lambda$3$lambda$2(JsonBuilder jsonBuilder) {
        Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    private static final void setupProxy(AndroidEngineConfig androidEngineConfig, boolean z) {
        androidEngineConfig.setProxy(Proxy.NO_PROXY);
        if (z) {
            ProxyInfo proxyInfo = new ProxyInfo();
            if (proxyInfo.getHost() == null) {
                TwilioLogger.i$default(TwilioLoggerKt.getLogger(androidEngineConfig), "Proxy info is not set", (Throwable) null, 2, (Object) null);
                return;
            }
            TwilioLogger.i$default(TwilioLoggerKt.getLogger(androidEngineConfig), "AndroidEngineConfig: Using proxy: " + proxyInfo.getHost() + ':' + proxyInfo.getPort(), (Throwable) null, 2, (Object) null);
            if (proxyInfo.getUser() != null) {
                Authenticator.setDefault(new ProxyAuthenticator(proxyInfo));
            }
            androidEngineConfig.setProxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyInfo.getHost(), proxyInfo.getPort())));
        }
    }
}
