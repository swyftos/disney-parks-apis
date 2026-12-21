package io.ktor.client.plugins.logging;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "io.ktor.client.plugins.logging.Logging$setupResponseLogging$observer$1", f = "Logging.kt", i = {0, 0, 1, 3, 5}, l = {222, 225, 226, 225, 226, 225, 226}, m = "invokeSuspend", n = {"logger", "log", "logger", "logger", "logger"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0"})
final class Logging$setupResponseLogging$observer$1 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ Logging this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Logging$setupResponseLogging$observer$1(Logging logging, Continuation<? super Logging$setupResponseLogging$observer$1> continuation) {
        super(2, continuation);
        this.this$0 = logging;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Logging$setupResponseLogging$observer$1 logging$setupResponseLogging$observer$1 = new Logging$setupResponseLogging$observer$1(this.this$0, continuation);
        logging$setupResponseLogging$observer$1.L$0 = obj;
        return logging$setupResponseLogging$observer$1;
    }

    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return create(httpResponse, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d3 A[PHI: r1
  0x00d3: PHI (r1v16 io.ktor.client.plugins.logging.HttpClientCallLogger) = 
  (r1v11 io.ktor.client.plugins.logging.HttpClientCallLogger)
  (r1v18 io.ktor.client.plugins.logging.HttpClientCallLogger)
 binds: [B:29:0x00d0, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc A[PHI: r1
  0x00fc: PHI (r1v19 io.ktor.client.plugins.logging.HttpClientCallLogger) = 
  (r1v10 io.ktor.client.plugins.logging.HttpClientCallLogger)
  (r1v21 io.ktor.client.plugins.logging.HttpClientCallLogger)
 binds: [B:35:0x00f9, B:12:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00dc, code lost:
    
        if (r1.closeResponseLog(r8) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0105, code lost:
    
        if (r1.closeResponseLog(r8) == r0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpClientCallLogger httpClientCallLogger;
        StringBuilder sb;
        String string;
        String string2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                HttpResponse httpResponse = (HttpResponse) this.L$0;
                if (this.this$0.getLevel() != LogLevel.NONE && !httpResponse.getCall().getAttributes().contains(LoggingKt.DisableLogging)) {
                    httpClientCallLogger = (HttpClientCallLogger) httpResponse.getCall().getAttributes().get(LoggingKt.ClientCallLogger);
                    sb = new StringBuilder();
                    try {
                        ContentType contentType = HttpMessagePropertiesKt.contentType(httpResponse);
                        ByteReadChannel content = httpResponse.getContent();
                        this.L$0 = httpClientCallLogger;
                        this.L$1 = sb;
                        this.label = 1;
                        if (LoggingUtilsKt.logResponseBody(sb, contentType, content, this) != coroutine_suspended) {
                            String string3 = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "log.toString()");
                            string2 = StringsKt.trim(string3).toString();
                            this.L$0 = httpClientCallLogger;
                            this.L$1 = null;
                            this.label = 2;
                            if (httpClientCallLogger.logResponseBody(string2, this) != coroutine_suspended) {
                                this.L$0 = null;
                                this.label = 3;
                            }
                        }
                        break;
                    } catch (Throwable unused) {
                        String string4 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "log.toString()");
                        string = StringsKt.trim(string4).toString();
                        this.L$0 = httpClientCallLogger;
                        this.L$1 = null;
                        this.label = 4;
                        if (httpClientCallLogger.logResponseBody(string, this) != coroutine_suspended) {
                            this.L$0 = null;
                            this.label = 5;
                        }
                        break;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                StringBuilder sb2 = (StringBuilder) this.L$1;
                HttpClientCallLogger httpClientCallLogger2 = (HttpClientCallLogger) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    sb = sb2;
                    httpClientCallLogger = httpClientCallLogger2;
                    String string5 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string5, "log.toString()");
                    string2 = StringsKt.trim(string5).toString();
                    this.L$0 = httpClientCallLogger;
                    this.L$1 = null;
                    this.label = 2;
                    if (httpClientCallLogger.logResponseBody(string2, this) != coroutine_suspended) {
                        this.L$0 = null;
                        this.label = 3;
                    }
                    break;
                } catch (Throwable unused2) {
                    sb = sb2;
                    httpClientCallLogger = httpClientCallLogger2;
                    String string6 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string6, "log.toString()");
                    string = StringsKt.trim(string6).toString();
                    this.L$0 = httpClientCallLogger;
                    this.L$1 = null;
                    this.label = 4;
                    if (httpClientCallLogger.logResponseBody(string, this) != coroutine_suspended) {
                        this.L$0 = null;
                        this.label = 5;
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                httpClientCallLogger = (HttpClientCallLogger) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
                break;
            case 3:
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                httpClientCallLogger = (HttpClientCallLogger) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 5;
                break;
            case 6:
                Throwable th = (Throwable) this.L$1;
                HttpClientCallLogger httpClientCallLogger3 = (HttpClientCallLogger) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = th;
                this.L$1 = null;
                this.label = 7;
                if (httpClientCallLogger3.closeResponseLog(this) != coroutine_suspended) {
                    throw th;
                }
                return coroutine_suspended;
            case 7:
                Throwable th2 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                throw th2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
