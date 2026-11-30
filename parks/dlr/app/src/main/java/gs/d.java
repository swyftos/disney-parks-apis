package gs;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lgs/d;", "Lgs/c;", "Lokhttp3/OkHttpClient;", "fwDownloadHttpClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lokhttp3/OkHttpClient;Lcom/disney/wdpro/analytics/o;)V", StringUtils.EMPTY, "downloadPath", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/OkHttpClient;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeMbpFirmwareNetworkDatasource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpFirmwareNetworkDatasource.kt\ncom/disney/wdpro/hawkeye/domain/mbp/update/datasource/HawkeyeMbpFirmwareNetworkDatasourceImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,39:1\n27#2,5:40\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpFirmwareNetworkDatasource.kt\ncom/disney/wdpro/hawkeye/domain/mbp/update/datasource/HawkeyeMbpFirmwareNetworkDatasourceImpl\n*L\n21#1:40,5\n*E\n"})
public final class d implements c {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OkHttpClient fwDownloadHttpClient;

    public d(@NotNull OkHttpClient okHttpClient, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(okHttpClient, "fwDownloadHttpClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.fwDownloadHttpClient = okHttpClient;
        this.crashHelper = oVar;
    }

    @Override // gs.c
    @Nullable
    public Object a(@NotNull String str, @NotNull Continuation<? super Result<byte[]>> continuation) {
        InputStream inputStreamByteStream;
        o oVar = this.crashHelper;
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            Request requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
            OkHttpClient okHttpClient = this.fwDownloadHttpClient;
            Response responseExecute = (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
            if (!responseExecute.isSuccessful()) {
                throw new IOException("Download failed, status code was: " + responseExecute.code());
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null && (inputStreamByteStream = responseBodyBody.byteStream()) != null) {
                try {
                    byte[] bytes = ByteStreamsKt.readBytes(inputStreamByteStream);
                    CloseableKt.closeFinally(inputStreamByteStream, (Throwable) null);
                    if (bytes != null) {
                        return new Result.Success(bytes);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamByteStream, th);
                        throw th2;
                    }
                }
            }
            throw new IllegalArgumentException("The body of the response was empty.");
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
