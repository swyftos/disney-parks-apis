package expo.modules.filesystem.next;

import android.webkit.URLUtil;
import com.appdynamics.eumagent.runtime.networkrequests.OkHttp3;
import expo.modules.interfaces.filesystem.Permission;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", "", "expo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$5"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3", f = "FileSystemNextModule.kt", i = {0, 0, 0, 0, 0}, l = {276}, m = "invokeSuspend", n = {"to", "url", "client", "$this$await$iv", "$completion$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
@SourceDebugExtension({"SMAP\nAsyncFunctionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncFunctionBuilder.kt\nexpo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$5\n+ 2 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n+ 3 FileSystemNextModule.kt\nexpo/modules/filesystem/next/FileSystemNextModule\n+ 4 OkHttpExtensions.kt\nexpo/modules/kotlin/devtools/OkHttpExtensionsKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,269:1\n18#2:270\n36#3,4:271\n41#3,25:289\n33#4:275\n34#4:285\n46#4:286\n314#5,9:276\n323#5,2:287\n*S KotlinDebug\n*F\n+ 1 AsyncFunctionBuilder.kt\nexpo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$5\n+ 2 FileSystemNextModule.kt\nexpo/modules/filesystem/next/FileSystemNextModule\n*L\n37#1:270\n39#2:275\n39#2:285\n39#2:286\n39#2:276,9\n39#2:287,2\n*E\n"})
public final class FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    public FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
        FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3 fileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3 = new FileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3(continuation);
        fileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3.L$0 = objArr;
        return fileSystemNextModule$definition$lambda$40$$inlined$Coroutine$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UnableToDownloadException, MalformedURLException, DestinationAlreadyExistsException {
        FileSystemPath fileSystemPath;
        URI uri;
        File file;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = (Object[]) this.L$0;
            Object obj2 = objArr[0];
            FileSystemPath fileSystemPath2 = (FileSystemPath) objArr[1];
            URI uri2 = (URI) obj2;
            fileSystemPath2.validatePermission(Permission.WRITE);
            Request.Builder builder = new Request.Builder();
            URL url = uri2.toURL();
            Intrinsics.checkNotNullExpressionValue(url, "toURL(...)");
            Request.Builder builderUrl = builder.url(url);
            OkHttp3.Request.Builder.build.Enter(builderUrl);
            Request requestBuild = builderUrl.build();
            OkHttpClient okHttpClient = new OkHttpClient();
            this.L$0 = fileSystemPath2;
            this.L$1 = uri2;
            this.L$2 = okHttpClient;
            this.L$3 = requestBuild;
            this.L$4 = this;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            okHttpClient.newCall(requestBuild).enqueue(new Callback() { // from class: expo.modules.filesystem.next.FileSystemNextModule$definition$lambda$40$lambda$2$$inlined$await$1
                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    cancellableContinuationImpl.resumeWith(Result.m337constructorimpl(response));
                }

                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (cancellableContinuationImpl.isCancelled()) {
                        return;
                    }
                    CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m337constructorimpl(ResultKt.createFailure(e)));
                }
            });
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
            fileSystemPath = fileSystemPath2;
            uri = uri2;
            obj = result;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uri = (URI) this.L$1;
            fileSystemPath = (FileSystemPath) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Response response = (Response) obj;
        if (!response.isSuccessful()) {
            throw new UnableToDownloadException("response has status: " + response.code());
        }
        String strGuessFileName = URLUtil.guessFileName(uri.toString(), response.headers().get("content-disposition"), response.headers().get("content-type"));
        if (fileSystemPath instanceof FileSystemDirectory) {
            file = new File(fileSystemPath.getFile(), strGuessFileName);
        } else {
            file = fileSystemPath.getFile();
        }
        if (file.exists()) {
            throw new DestinationAlreadyExistsException();
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new UnableToDownloadException("response body is null");
        }
        InputStream inputStreamByteStream = responseBodyBody.byteStream();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ByteStreamsKt.copyTo$default(inputStreamByteStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamByteStream, null);
                return file.getPath();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(inputStreamByteStream, th3);
                throw th4;
            }
        }
    }
}
