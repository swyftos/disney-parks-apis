package com.disney.wdpro.httpclient;

import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 ]2\u00020\u0001:\u0004^_`KB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006JU\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010#\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000e0 2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000e\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'JU\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0002¢\u0006\u0004\b(\u0010\u0015J3\u0010,\u001a\u00020+\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00102J)\u00105\u001a\u0002002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002¢\u0006\u0004\b5\u00106J%\u00109\u001a\u00020+2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u0004\u0018\u00010\u001d2\u0006\u0010*\u001a\u00020)2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b;\u0010<J5\u0010=\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010*\u001a\u00020)2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u00020+2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020)2\u0006\u0010D\u001a\u00020CH\u0014¢\u0006\u0004\bE\u0010FJ#\u0010I\u001a\u00020)2\u0006\u0010D\u001a\u00020C2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0005¢\u0006\u0004\bI\u0010JJU\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0016¢\u0006\u0004\bK\u0010\u0015R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u001d\u0010R\u001a\u0004\u0018\u00010M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010O\u001a\u0004\bX\u0010YR\u0014\u0010[\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/disney/wdpro/httpclient/t;", "Lcom/disney/wdpro/httpclient/o;", "Lorg/chromium/net/e;", "cronetEngine", "<init>", "(Lorg/chromium/net/e;)V", "()V", "T", "Lcom/disney/wdpro/httpclient/c0;", "request", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "", "Lcom/disney/wdpro/httpclient/d0;", "requestInterceptors", "Lcom/disney/wdpro/httpclient/f0;", "responseInterceptors", "Lcom/disney/wdpro/httpclient/e0;", "x", "(Lcom/disney/wdpro/httpclient/c0;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/httpclient/t$d;", "cronetResponse", "Ljava/lang/Class;", "returnType", "s", "(Lcom/disney/wdpro/httpclient/t$d;Lcom/disney/wdpro/httpclient/h;Ljava/lang/Class;)Ljava/lang/Object;", "errorPayloadClass", "", "q", "(Lcom/disney/wdpro/httpclient/t$d;Ljava/lang/Class;)Ljava/lang/Object;", "", "", "cronetHeaders", "g", "(Ljava/util/Map;)Ljava/util/Map;", "header", "v", "(Ljava/lang/String;)Ljava/lang/String;", "y", "Ljava/net/HttpURLConnection;", "connection", "", "A", "(Lcom/disney/wdpro/httpclient/c0;Lcom/disney/wdpro/httpclient/j;Ljava/net/HttpURLConnection;)V", "", "statusCode", "", "o", "(I)Z", "n", "response", "m", "(Ljava/util/List;Lcom/disney/wdpro/httpclient/e0;)Z", "Ljava/io/IOException;", "exception", "l", "(Ljava/util/List;Ljava/io/IOException;)V", "t", "(Ljava/net/HttpURLConnection;Ljava/lang/Class;)Ljava/lang/Object;", "u", "(Ljava/net/HttpURLConnection;Lcom/disney/wdpro/httpclient/h;Ljava/lang/Class;)Ljava/lang/Object;", "Ljava/io/InputStream;", "inputStream", "f", "(Ljava/io/InputStream;Ljava/net/HttpURLConnection;)V", "Ljava/net/URL;", "url", "p", "(Ljava/net/URL;)Ljava/net/HttpURLConnection;", "Ljava/net/Proxy;", "proxy", "h", "(Ljava/net/URL;Ljava/net/Proxy;)Ljava/net/HttpURLConnection;", "a", "Lorg/chromium/net/e;", "Ljava/net/URLStreamHandlerFactory;", "urlFactory$delegate", "Lkotlin/Lazy;", "j", "()Ljava/net/URLStreamHandlerFactory;", "urlFactory", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/ExecutorService;", "Lcom/google/gson/Gson;", "gson$delegate", "i", "()Lcom/google/gson/Gson;", "gson", "useCronet", "Z", "Companion", "b", "c", "d", "http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHttpUrlConnectionClientAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUrlConnectionClientAdapter.kt\ncom/disney/wdpro/httpclient/HttpUrlConnectionClientAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,732:1\n1#2:733\n1#2:754\n1869#3,2:734\n1869#3,2:736\n1869#3,2:738\n1869#3,2:740\n1869#3,2:742\n1869#3,2:744\n1869#3,2:746\n1869#3,2:748\n774#3:750\n865#3,2:751\n2756#3:753\n1761#3,3:755\n1869#3,2:758\n*S KotlinDebug\n*F\n+ 1 HttpUrlConnectionClientAdapter.kt\ncom/disney/wdpro/httpclient/HttpUrlConnectionClientAdapter\n*L\n629#1:754\n165#1:734,2\n207#1:736,2\n238#1:738,2\n250#1:740,2\n512#1:742,2\n529#1:744,2\n542#1:746,2\n550#1:748,2\n628#1:750\n628#1:751,2\n629#1:753\n630#1:755,3\n642#1:758,2\n*E\n"})
public class t extends o {
    private static final int DEFAULT_READ_TIMEOUT = 60000;

    @NotNull
    private static final String HTTP_ERROR = "HTTP Error";

    @Nullable
    private final org.chromium.net.e cronetEngine;

    @Nullable
    private final ExecutorService executor;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy gson;

    /* JADX INFO: renamed from: urlFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy urlFactory;
    private final boolean useCronet;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/httpclient/t$a;", "Lorg/chromium/net/h0;", "", "data", "<init>", "([B)V", "", "b", "()J", "Lorg/chromium/net/i0;", "uploadDataSink", "Ljava/nio/ByteBuffer;", "byteBuffer", "", "c", "(Lorg/chromium/net/i0;Ljava/nio/ByteBuffer;)V", "l", "(Lorg/chromium/net/i0;)V", "[B", "", "position", "I", "http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a extends org.chromium.net.h0 {

        @NotNull
        private final byte[] data;
        private int position;

        public a(@NotNull byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "data");
            this.data = bArr;
        }

        public long b() {
            return this.data.length;
        }

        public void c(@NotNull org.chromium.net.i0 uploadDataSink, @NotNull ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(uploadDataSink, "uploadDataSink");
            Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
            int length = this.data.length - this.position;
            if (length == 0) {
                uploadDataSink.a(false);
                return;
            }
            int iMin = Math.min(length, byteBuffer.remaining());
            byteBuffer.put(this.data, this.position, iMin);
            this.position += iMin;
            uploadDataSink.a(false);
        }

        public void l(@NotNull org.chromium.net.i0 uploadDataSink) {
            Intrinsics.checkNotNullParameter(uploadDataSink, "uploadDataSink");
            this.position = 0;
            uploadDataSink.c();
        }
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010'\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/httpclient/t$c;", "Lorg/chromium/net/j0$b;", "<init>", "()V", "Lorg/chromium/net/j0;", "request", "Lorg/chromium/net/k0;", "info", "", "newLocationUrl", "", "d", "(Lorg/chromium/net/j0;Lorg/chromium/net/k0;Ljava/lang/String;)V", "e", "(Lorg/chromium/net/j0;Lorg/chromium/net/k0;)V", "Ljava/nio/ByteBuffer;", "byteBuffer", "c", "(Lorg/chromium/net/j0;Lorg/chromium/net/k0;Ljava/nio/ByteBuffer;)V", "f", "Lorg/chromium/net/f;", ResortConfigurationModel.ERROR_KEY, "b", "(Lorg/chromium/net/j0;Lorg/chromium/net/k0;Lorg/chromium/net/f;)V", "", "timeoutMillis", "Lcom/disney/wdpro/httpclient/t$d;", "g", "(J)Lcom/disney/wdpro/httpclient/t$d;", "Ljava/util/concurrent/CountDownLatch;", "latch", "Ljava/util/concurrent/CountDownLatch;", "Ljava/io/ByteArrayOutputStream;", "responseBody", "Ljava/io/ByteArrayOutputStream;", "response", "Lcom/disney/wdpro/httpclient/t$d;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failure", "Ljava/lang/Exception;", "http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttpUrlConnectionClientAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUrlConnectionClientAdapter.kt\ncom/disney/wdpro/httpclient/HttpUrlConnectionClientAdapter$CronetCallbackHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,732:1\n1#2:733\n*E\n"})
    private static final class c extends org.chromium.net.j0.b {

        @Nullable
        private Exception failure;

        @Nullable
        private d response;

        @NotNull
        private final CountDownLatch latch = new CountDownLatch(1);

        @NotNull
        private final ByteArrayOutputStream responseBody = new ByteArrayOutputStream();

        public void b(@NotNull org.chromium.net.j0 request, @NotNull org.chromium.net.k0 info, @NotNull org.chromium.net.f error) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
            this.failure = error;
            this.latch.countDown();
        }

        public void c(@NotNull org.chromium.net.j0 request, @NotNull org.chromium.net.k0 info, @NotNull ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
            byteBuffer.flip();
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            try {
                this.responseBody.write(bArr);
                byteBuffer.clear();
                request.c(byteBuffer);
            } catch (IOException e) {
                this.failure = e;
                this.latch.countDown();
            }
        }

        public void d(@NotNull org.chromium.net.j0 request, @NotNull org.chromium.net.k0 info, @NotNull String newLocationUrl) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(newLocationUrl, "newLocationUrl");
            request.b();
        }

        public void e(@NotNull org.chromium.net.j0 request, @NotNull org.chromium.net.k0 info) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(info, "info");
            d dVar = new d();
            dVar.h(info.c());
            Map<String, ? extends List<String>> mapA = info.a();
            Intrinsics.checkNotNullExpressionValue(mapA, "getAllHeaders(...)");
            dVar.f(mapA);
            dVar.g(info.e());
            this.response = dVar;
            request.c(ByteBuffer.allocateDirect(32768));
        }

        public void f(@NotNull org.chromium.net.j0 request, @NotNull org.chromium.net.k0 info) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(info, "info");
            d dVar = this.response;
            if (dVar != null) {
                dVar.e(this.responseBody.toByteArray());
            }
            this.latch.countDown();
        }

        @NotNull
        public final d g(long timeoutMillis) throws Exception {
            if (!this.latch.await(timeoutMillis, TimeUnit.MILLISECONDS)) {
                throw new IOException("Cronet timed out after " + timeoutMillis + "ms");
            }
            Exception exc = this.failure;
            if (exc != null) {
                throw exc;
            }
            d dVar = this.response;
            if (dVar != null) {
                return dVar;
            }
            throw new IOException("Cronet returned no response");
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR4\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\r0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/httpclient/t$d;", "", "<init>", "()V", "", "statusCode", "I", "d", "()I", "h", "(I)V", "", "", "", "headers", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "f", "(Ljava/util/Map;)V", "negotiatedProtocol", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "", "body", "[B", "a", "()[B", "e", "([B)V", "http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class d {

        @Nullable
        private byte[] body;

        @NotNull
        private Map<String, ? extends List<String>> headers = MapsKt.emptyMap();

        @Nullable
        private String negotiatedProtocol;
        private int statusCode;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        @NotNull
        public final Map<String, List<String>> b() {
            return this.headers;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getNegotiatedProtocol() {
            return this.negotiatedProtocol;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        public final void e(@Nullable byte[] bArr) {
            this.body = bArr;
        }

        public final void f(@NotNull Map<String, ? extends List<String>> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.headers = map;
        }

        public final void g(@Nullable String str) {
            this.negotiatedProtocol = str;
        }

        public final void h(int i) {
            this.statusCode = i;
        }
    }

    @Inject
    public t(@Nullable org.chromium.net.e eVar) {
        this.cronetEngine = eVar;
        this.urlFactory = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.httpclient.p
            public final Object invoke() {
                return t.z(this.a);
            }
        });
        this.executor = eVar != null ? Executors.newCachedThreadPool() : null;
        this.gson = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.httpclient.q
            public final Object invoke() {
                return t.k();
            }
        });
        this.useCronet = eVar != null;
    }

    private final <T> void A(c0<T> request, j encoder, HttpURLConnection connection) throws IOException {
        Object objF = request.f();
        if (objF == null) {
            return;
        }
        connection.setDoOutput(true);
        OutputStream outputStream = connection.getOutputStream();
        try {
            encoder.a(objF, outputStream);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStream, th);
                throw th2;
            }
        }
    }

    private final void f(InputStream inputStream, HttpURLConnection connection) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    private final Map<String, List<String>> g(Map<String, ? extends List<String>> cronetHeaders) {
        if (cronetHeaders == null) {
            return MapsKt.emptyMap();
        }
        HashMap map = new HashMap(cronetHeaders.size());
        for (Map.Entry<String, ? extends List<String>> entry : cronetHeaders.entrySet()) {
            map.put(v(entry.getKey()), new ArrayList(entry.getValue()));
        }
        return map;
    }

    private final Gson i() {
        return (Gson) this.gson.getValue();
    }

    private final URLStreamHandlerFactory j() {
        return (URLStreamHandlerFactory) this.urlFactory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson k() {
        return new Gson();
    }

    private final void l(List<? extends f0> responseInterceptors, IOException exception) {
        Iterator<T> it = responseInterceptors.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).interceptException(exception);
        }
    }

    private final boolean m(List<? extends f0> responseInterceptors, e0<?> response) throws u {
        ArrayList arrayList = new ArrayList();
        for (Object obj : responseInterceptors) {
            if (((f0) obj).interceptResponse(response.d())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).intercept(response);
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((f0) it2.next()).shouldRetryRequest()) {
                return true;
            }
        }
        return false;
    }

    private final boolean n(int statusCode) {
        return 300 <= statusCode && statusCode < 400;
    }

    private final boolean o(int statusCode) {
        return 200 <= statusCode && statusCode < 300;
    }

    private final Object q(d cronetResponse, final Class<?> errorPayloadClass) {
        Object obj;
        Object objFromJson;
        try {
            Result.Companion companion = Result.Companion;
            byte[] body = cronetResponse.getBody();
            if (body == null) {
                return null;
            }
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            String str = new String(body, charsetForName);
            if (h0.class.isAssignableFrom(errorPayloadClass)) {
                try {
                    Gson gsonI = i();
                    Object objFromJson2 = gsonI == null ? gsonI.fromJson(str, errorPayloadClass) : GsonInstrumentation.fromJson(gsonI, str, errorPayloadClass);
                    str = HTTP_ERROR;
                    objFromJson = Result.constructor-impl(objFromJson2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    objFromJson = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.exceptionOrNull-impl(objFromJson);
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.httpclient.s
                    public final Object invoke() {
                        return t.r(this.a, errorPayloadClass);
                    }
                };
                if (Result.isFailure-impl(objFromJson)) {
                    objFromJson = function0;
                }
                if ((objFromJson instanceof h0) && com.google.common.base.y.b(((h0) objFromJson).getErrorMessage())) {
                    ((h0) objFromJson).setErrorMessage(str);
                }
            } else {
                Gson gsonI2 = i();
                objFromJson = gsonI2 == null ? gsonI2.fromJson(str, errorPayloadClass) : GsonInstrumentation.fromJson(gsonI2, str, errorPayloadClass);
            }
            obj = Result.constructor-impl(objFromJson);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Result.exceptionOrNull-impl(obj);
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r(t tVar, Class cls) {
        Gson gsonI = tVar.i();
        return gsonI == null ? gsonI.fromJson("{}", cls) : GsonInstrumentation.fromJson(gsonI, "{}", cls);
    }

    private final <T> T s(d cronetResponse, h decoder, Class<T> returnType) throws IOException {
        byte[] body = cronetResponse.getBody();
        if (body == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(body);
        try {
            T t = (T) decoder.decode(byteArrayInputStream, returnType);
            CloseableKt.closeFinally(byteArrayInputStream, (Throwable) null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayInputStream, th);
                throw th2;
            }
        }
    }

    private final Object t(HttpURLConnection connection, Class<?> errorPayloadClass) throws Throwable {
        Object objFromJson;
        InputStream inputStream = null;
        try {
            InputStream errorStream = connection.getErrorStream();
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(errorStream);
                if (h0.class.isAssignableFrom(errorPayloadClass)) {
                    String strF = rb0.d.f(inputStreamReader);
                    try {
                        Gson gsonI = i();
                        Object objFromJson2 = gsonI == null ? gsonI.fromJson(strF, errorPayloadClass) : GsonInstrumentation.fromJson(gsonI, strF, errorPayloadClass);
                        strF = connection.getResponseMessage();
                        objFromJson = objFromJson2;
                    } catch (JsonParseException unused) {
                        Gson gsonI2 = i();
                        objFromJson = gsonI2 == null ? gsonI2.fromJson("{}", errorPayloadClass) : GsonInstrumentation.fromJson(gsonI2, "{}", errorPayloadClass);
                    }
                    if ((objFromJson instanceof h0) && com.google.common.base.y.b(((h0) objFromJson).getErrorMessage())) {
                        ((h0) objFromJson).setErrorMessage(strF);
                    }
                } else {
                    Gson gsonI3 = i();
                    objFromJson = gsonI3 == null ? gsonI3.fromJson(inputStreamReader, errorPayloadClass) : GsonInstrumentation.fromJson(gsonI3, inputStreamReader, errorPayloadClass);
                }
                try {
                    f(errorStream, connection);
                    return objFromJson;
                } catch (IOException unused2) {
                    return objFromJson;
                }
            } catch (Exception unused3) {
                inputStream = errorStream;
                try {
                    f(inputStream, connection);
                } catch (IOException unused4) {
                }
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = errorStream;
                try {
                    f(inputStream, connection);
                } catch (IOException unused5) {
                }
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final <T> T u(HttpURLConnection connection, h decoder, Class<T> returnType) throws Throwable {
        InputStream inputStream;
        try {
            inputStream = connection.getInputStream();
            try {
                T t = (T) decoder.decode(inputStream, returnType);
                f(inputStream, connection);
                return t;
            } catch (Throwable th) {
                th = th;
                f(inputStream, connection);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    private final String v(String header) {
        String lowerCase = header.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = (String) MapsKt.mapOf(new Pair[]{TuplesKt.to("etag", "ETag"), TuplesKt.to("te", "TE"), TuplesKt.to("www-authenticate", "WWW-Authenticate"), TuplesKt.to("x-xss-protection", "X-XSS-Protection"), TuplesKt.to("x-dns-prefetch-control", "X-DNS-Prefetch-Control")}).get(lowerCase);
        return str != null ? str : CollectionsKt.joinToString$default(StringsKt.split$default(lowerCase, new char[]{'-'}, false, 0, 6, (Object) null), SelfEncodeAnalyticsUtils.DEFAULT_EMPTY_VALUE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.httpclient.r
            public final Object invoke(Object obj) {
                return t.w((String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence w(String str) {
        Intrinsics.checkNotNullParameter(str, "part");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) CharsKt.titlecase(str.charAt(0)));
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    private final <T> e0<T> x(c0<T> request, h decoder, j encoder, List<? extends d0> requestInterceptors, List<? extends f0> responseInterceptors) throws IOException {
        e0<?> e0Var;
        boolean zM;
        do {
            try {
                if (l.h() != l.c.NONE) {
                    request.h();
                    request.d();
                    request.i();
                }
                Iterator<T> it = requestInterceptors.iterator();
                while (it.hasNext()) {
                    ((d0) it.next()).intercept(request);
                }
                c cVar = new c();
                org.chromium.net.e eVar = this.cronetEngine;
                Intrinsics.checkNotNull(eVar);
                String string = request.i().toString();
                ExecutorService executorService = this.executor;
                Intrinsics.checkNotNull(executorService);
                org.chromium.net.j0.a aVarB = eVar.b(string, cVar, executorService);
                aVarB.c(request.d().name());
                Map<String, String> mapC = request.c();
                Intrinsics.checkNotNull(mapC);
                for (Map.Entry<String, String> entry : mapC.entrySet()) {
                    aVarB.a(entry.getKey(), entry.getValue());
                }
                Object objF = request.f();
                if (objF != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    encoder.a(objF, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    String str = mapC.get("Content-Type");
                    if (str == null || str.length() == 0) {
                        aVarB.a("Content-Type", "application/json");
                    }
                    Intrinsics.checkNotNull(byteArray);
                    aVarB.e(new a(byteArray), this.executor);
                }
                if (request.a() != null || request.e() != null) {
                    aVarB.d(3);
                }
                if (l.h().ordinal() >= l.c.HEADERS.ordinal()) {
                    Gson gsonI = i();
                    if (gsonI == null) {
                        gsonI.toJson(mapC);
                    } else {
                        GsonInstrumentation.toJson(gsonI, mapC);
                    }
                }
                Iterator<T> it2 = responseInterceptors.iterator();
                while (it2.hasNext()) {
                    ((f0) it2.next()).responseBodyStart();
                }
                aVarB.b().d();
                Integer numE = request.e();
                d dVarG = cVar.g(numE != null ? numE.intValue() : DEFAULT_READ_TIMEOUT);
                int statusCode = dVarG.getStatusCode();
                if (l.h() != l.c.NONE) {
                    dVarG.getNegotiatedProtocol();
                    request.i();
                    dVarG.b().get("alt-svc");
                }
                if (!o(statusCode) && !n(statusCode)) {
                    Class<?> clsB = request.b();
                    Intrinsics.checkNotNullExpressionValue(clsB, "getErrorPayloadClass(...)");
                    e0Var = new e0<>(q(dVarG, clsB), statusCode, g(dVarG.b()));
                    zM = m(responseInterceptors, e0Var);
                    if (zM) {
                        request.j();
                    }
                    Iterator<T> it3 = responseInterceptors.iterator();
                    while (it3.hasNext()) {
                        ((f0) it3.next()).responseBodyEnd();
                    }
                }
                Class<T> clsG = request.g();
                Intrinsics.checkNotNullExpressionValue(clsG, "getResponsePayloadClass(...)");
                e0<T> e0Var2 = new e0<>(s(dVarG, decoder, clsG), statusCode, g(dVarG.b()));
                m(responseInterceptors, e0Var2);
                Iterator<T> it4 = responseInterceptors.iterator();
                while (it4.hasNext()) {
                    ((f0) it4.next()).responseBodyEnd();
                }
                return e0Var2;
            } catch (IOException e) {
                l(responseInterceptors, e);
                throw e;
            } catch (Exception e2) {
                IOException iOException = new IOException("Cronet request failed", e2);
                l(responseInterceptors, iOException);
                throw iOException;
            }
        } while (zM);
        throw new i0(e0Var.d(), HTTP_ERROR, e0Var.c(), e0Var.b());
    }

    private final <T> e0<T> y(c0<T> request, h decoder, j encoder, List<? extends d0> requestInterceptors, List<? extends f0> responseInterceptors) throws IOException {
        e0<?> e0Var;
        boolean zM;
        HttpURLConnection httpURLConnectionP = null;
        do {
            try {
                try {
                    if (l.h() != l.c.NONE) {
                        request.h();
                        request.d();
                        request.i();
                    }
                    Iterator<T> it = requestInterceptors.iterator();
                    while (it.hasNext()) {
                        ((d0) it.next()).intercept(request);
                    }
                    URL urlI = request.i();
                    Intrinsics.checkNotNullExpressionValue(urlI, "getUrl(...)");
                    httpURLConnectionP = p(urlI);
                    Integer numA = request.a();
                    if (numA != null) {
                        httpURLConnectionP.setConnectTimeout(numA.intValue());
                    }
                    Integer numE = request.e();
                    if (numE != null) {
                        httpURLConnectionP.setReadTimeout(numE.intValue());
                    }
                    httpURLConnectionP.setRequestMethod(request.d().name());
                    Map<String, String> mapC = request.c();
                    Intrinsics.checkNotNull(mapC);
                    for (Map.Entry<String, String> entry : mapC.entrySet()) {
                        httpURLConnectionP.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    if (l.h().ordinal() >= l.c.HEADERS.ordinal()) {
                        Gson gsonI = i();
                        Map<String, List<String>> requestProperties = httpURLConnectionP.getRequestProperties();
                        if (gsonI == null) {
                            gsonI.toJson(requestProperties);
                        } else {
                            GsonInstrumentation.toJson(gsonI, requestProperties);
                        }
                    }
                    A(request, encoder, httpURLConnectionP);
                    Iterator<T> it2 = responseInterceptors.iterator();
                    while (it2.hasNext()) {
                        ((f0) it2.next()).responseBodyStart();
                    }
                    int responseCode = httpURLConnectionP.getResponseCode();
                    if (!o(responseCode) && !n(responseCode)) {
                        Class<?> clsB = request.b();
                        Intrinsics.checkNotNullExpressionValue(clsB, "getErrorPayloadClass(...)");
                        e0Var = new e0<>(t(httpURLConnectionP, clsB), responseCode, httpURLConnectionP.getHeaderFields());
                        zM = m(responseInterceptors, e0Var);
                        if (zM) {
                            request.j();
                        }
                        Iterator<T> it3 = responseInterceptors.iterator();
                        while (it3.hasNext()) {
                            ((f0) it3.next()).responseBodyEnd();
                        }
                    }
                    Class<T> clsG = request.g();
                    Intrinsics.checkNotNullExpressionValue(clsG, "getResponsePayloadClass(...)");
                    e0<T> e0Var2 = new e0<>(u(httpURLConnectionP, decoder, clsG), responseCode, httpURLConnectionP.getHeaderFields());
                    m(responseInterceptors, e0Var2);
                    Iterator<T> it4 = responseInterceptors.iterator();
                    while (it4.hasNext()) {
                        ((f0) it4.next()).responseBodyEnd();
                    }
                    try {
                        httpURLConnectionP.disconnect();
                    } catch (Exception unused) {
                    }
                    return e0Var2;
                } catch (IOException e) {
                    l(responseInterceptors, e);
                    throw e;
                }
            } catch (Throwable th) {
                if (httpURLConnectionP != null) {
                    try {
                        httpURLConnectionP.disconnect();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } while (zM);
        httpURLConnectionP.disconnect();
        Object objC = e0Var.c();
        int iD = e0Var.d();
        String responseMessage = httpURLConnectionP.getResponseMessage();
        if (responseMessage == null) {
            responseMessage = HTTP_ERROR;
        }
        Map<String, List<String>> headerFields = httpURLConnectionP.getHeaderFields();
        if (headerFields == null) {
            headerFields = MapsKt.emptyMap();
        }
        throw new i0(iD, responseMessage, objC, headerFields);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final URLStreamHandlerFactory z(t tVar) {
        URLStreamHandlerFactory uRLStreamHandlerFactoryA;
        org.chromium.net.e eVar = tVar.cronetEngine;
        if (eVar != null && (uRLStreamHandlerFactoryA = eVar.a()) != null) {
            return uRLStreamHandlerFactoryA;
        }
        org.chromium.net.i iVar = tVar.cronetEngine;
        org.chromium.net.i iVar2 = iVar instanceof org.chromium.net.i ? iVar : null;
        if (iVar2 != null) {
            return new eq0.k(iVar2);
        }
        return null;
    }

    @Override // com.disney.wdpro.httpclient.o
    @NotNull
    public <T> e0<T> a(@NotNull c0<T> request, @NotNull h decoder, @NotNull j encoder, @NotNull List<? extends d0> requestInterceptors, @NotNull List<? extends f0> responseInterceptors) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(requestInterceptors, "requestInterceptors");
        Intrinsics.checkNotNullParameter(responseInterceptors, "responseInterceptors");
        return this.useCronet ? x(request, decoder, encoder, requestInterceptors, responseInterceptors) : y(request, decoder, encoder, requestInterceptors, responseInterceptors);
    }

    @JvmOverloads
    @NotNull
    protected final HttpURLConnection h(@NotNull URL url, @Nullable Proxy proxy) throws IOException {
        URLStreamHandlerFactory uRLStreamHandlerFactoryJ;
        URLStreamHandler uRLStreamHandlerCreateURLStreamHandler;
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.useCronet && (uRLStreamHandlerFactoryJ = j()) != null && (uRLStreamHandlerCreateURLStreamHandler = uRLStreamHandlerFactoryJ.createURLStreamHandler(url.getProtocol())) != null) {
            url = new URL((URL) null, url.toString(), uRLStreamHandlerCreateURLStreamHandler);
        }
        URLConnection uRLConnectionOpenConnectionWithProxy = proxy != null ? URLConnectionInstrumentation.openConnectionWithProxy(url.openConnection(proxy)) : URLConnectionInstrumentation.openConnection(url.openConnection());
        Intrinsics.checkNotNull(uRLConnectionOpenConnectionWithProxy, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) uRLConnectionOpenConnectionWithProxy;
    }

    @NotNull
    protected HttpURLConnection p(@NotNull URL url) throws IOException {
        Intrinsics.checkNotNullParameter(url, "url");
        return h(url, null);
    }

    public t() {
        this(null);
    }
}
