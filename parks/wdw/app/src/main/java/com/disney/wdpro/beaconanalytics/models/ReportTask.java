package com.disney.wdpro.beaconanalytics.models;

import com.disney.wdpro.bookingservices.api.BookingApiClientImpl;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\rB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/beaconanalytics/models/ReportTask;", "", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/beaconanalytics/models/ReportTask$Request;", "request", "", "doInBackground", "(Lcom/disney/wdpro/beaconanalytics/models/ReportTask$Request;)V", "execute", "Lkotlinx/coroutines/l0;", "Request", "beacon-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ReportTask {

    @NotNull
    private final l0 dispatcher;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/beaconanalytics/models/ReportTask$Request;", "", "url", "Ljava/net/URL;", "jsonString", "", "<init>", "(Ljava/net/URL;Ljava/lang/String;)V", "getUrl", "()Ljava/net/URL;", "bytes", "", "getBytes", "()[B", "toString", "beacon-analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Request {

        @NotNull
        private final String jsonString;

        @NotNull
        private final URL url;

        public Request(@NotNull URL url, @NotNull String str) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(str, "jsonString");
            this.url = url;
            this.jsonString = str;
        }

        @NotNull
        public final byte[] getBytes() throws UnsupportedEncodingException {
            String str = this.jsonString;
            Charset charsetForName = Charset.forName(CheckoutConstants.UTF_8);
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }

        @NotNull
        public final URL getUrl() {
            return this.url;
        }

        @NotNull
        public String toString() {
            return "url: " + this.url + ", body: " + this.jsonString;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.beaconanalytics.models.ReportTask$execute$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.beaconanalytics.models.ReportTask$execute$1", f = "ReportTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Request request, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportTask.this.new AnonymousClass1(this.$request, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReportTask.this.doInBackground(this.$request);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReportTask() {
        l0 l0Var = null;
        this(l0Var, 1, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInBackground(Request request) {
        HttpURLConnection httpURLConnection = null;
        try {
            byte[] bytes = request.getBytes();
            URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(request.getUrl().openConnection());
            httpURLConnection = uRLConnectionOpenConnection instanceof HttpURLConnection ? (HttpURLConnection) uRLConnectionOpenConnection : null;
            if (httpURLConnection != null) {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection.setRequestProperty("Content-Type", BookingApiClientImpl.APPLICATION_JSON);
                httpURLConnection.setUseCaches(false);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bytes);
                outputStream.close();
                if (httpURLConnection.getResponseCode() != 200) {
                    httpURLConnection.getResponseCode();
                    request.toString();
                }
            }
        } catch (Exception unused) {
            Objects.toString(request);
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    public final void execute(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        i.d(q0.a(this.dispatcher), (CoroutineContext) null, (r0) null, new AnonymousClass1(request, null), 3, (Object) null);
    }

    public ReportTask(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        this.dispatcher = l0Var;
    }

    public /* synthetic */ ReportTask(l0 l0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? g1.b() : l0Var);
    }
}
